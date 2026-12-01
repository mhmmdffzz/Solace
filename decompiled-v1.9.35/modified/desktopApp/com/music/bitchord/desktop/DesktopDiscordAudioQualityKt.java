package com.music.bitchord.desktop;

import com.music.bitchord.data.NerdStats;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006",
   d2 = {"desktopDiscordAudioQualityLine", "", "format", "Lcom/music/bitchord/desktop/DesktopStreamFormat;", "DISCORD_TEXT_LIMIT", "", "desktopApp"}
)
@SourceDebugExtension(
   "SMAP\nDesktopDiscordAudioQuality.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopDiscordAudioQuality.kt\ncom/music/bitchord/desktop/DesktopDiscordAudioQualityKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n1#2:48\n*E\n"
)
public final class DesktopDiscordAudioQualityKt {
   private static final int DISCORD_TEXT_LIMIT = 128;

   @Nullable
   public static final String desktopDiscordAudioQualityLine(@Nullable DesktopStreamFormat format) {
      if (format == null) {
         return null;
      }

      String var10000;
      if (format.isDolbyAtmos()) {
         var10000 = "◗◖ Dolby Atmos";
      } else if (format.isHiRes()) {
         var10000 = "Hi-Res Lossless";
      } else {
         if (!format.isLossless()) {
            return null;
         }

         var10000 = "Lossless";
      }

      String quality = var10000;
      List var2 = CollectionsKt.createListBuilder();
      List $this$desktopDiscordAudioQualityLine_u24lambda_u240 = var2;
      int var4/* $VF was: $i$a$-buildList-DesktopDiscordAudioQualityKt$desktopDiscordAudioQualityLine$1 */ = 0;
      $this$desktopDiscordAudioQualityLine_u24lambda_u240.add(quality);
      var10000 = format.getCodecLabel$desktopApp();
      if (var10000 != null) {
         String p0 = var10000;
         int var6/* $VF was: $i$a$-let-DesktopDiscordAudioQualityKt$desktopDiscordAudioQualityLine$1$1 */ = 0;
         $this$desktopDiscordAudioQualityLine_u24lambda_u240.add(p0);
      }

      Integer var33 = format.getKbps();
      if (var33 != null) {
         Integer var12 = var33;
         int it = var12.intValue();
         int var7/* $VF was: $i$a$-takeIf-DesktopDiscordAudioQualityKt$desktopDiscordAudioQualityLine$1$2 */ = 0;
         Integer var34 = it > 0 ? var12 : null;
         if ((it > 0 ? var12 : null) != null) {
            it = var34.intValue();
            var7/* $VF was: $i$a$-takeIf-DesktopDiscordAudioQualityKt$desktopDiscordAudioQualityLine$1$2 */ = 0;
            $this$desktopDiscordAudioQualityLine_u24lambda_u240.add(it + " kbps");
         }
      }

      Integer var35 = format.getBitDepth();
      if (var35 != null) {
         Integer var13 = var35;
         int it = var13.intValue();
         int var25/* $VF was: $i$a$-takeIf-DesktopDiscordAudioQualityKt$desktopDiscordAudioQualityLine$1$4 */ = 0;
         Integer var36 = it > 0 ? var13 : null;
         if ((it > 0 ? var13 : null) != null) {
            it = var36.intValue();
            var25/* $VF was: $i$a$-takeIf-DesktopDiscordAudioQualityKt$desktopDiscordAudioQualityLine$1$4 */ = 0;
            $this$desktopDiscordAudioQualityLine_u24lambda_u240.add(it + "-bit");
         }
      }

      Integer var37 = format.getSampleRateHz();
      if (var37 != null) {
         Integer var14 = var37;
         int it = var14.intValue();
         int var27/* $VF was: $i$a$-takeIf-DesktopDiscordAudioQualityKt$desktopDiscordAudioQualityLine$1$6 */ = 0;
         Integer var38 = it > 0 ? var14 : null;
         if ((it > 0 ? var14 : null) != null) {
            it = var38.intValue();
            var27/* $VF was: $i$a$-takeIf-DesktopDiscordAudioQualityKt$desktopDiscordAudioQualityLine$1$6 */ = 0;
            Locale var8 = Locale.ROOT;
            String var9 = "%.1f";
            Object[] var10 = new Object[]{it / 1000.0F};
            var10 = var10;
            var10000 = String.format(var8, var9, Arrays.copyOf(var10, var10.length));
            Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
            String khz = StringsKt.removeSuffix(var10000, ".0");
            String var10001 = NerdStats.INSTANCE.megahertzLabel(it);
            if (var10001 == null) {
               var10001 = khz + " kHz";
            }

            $this$desktopDiscordAudioQualityLine_u24lambda_u240.add(var10001);
         }
      }

      Integer var40 = format.getChannels();
      if (var40 != null) {
         Integer var15 = var40;
         int it = var15.intValue();
         int var29/* $VF was: $i$a$-takeIf-DesktopDiscordAudioQualityKt$desktopDiscordAudioQualityLine$1$8 */ = 0;
         Integer var41 = it > 0 ? var15 : null;
         if ((it > 0 ? var15 : null) != null) {
            it = var41.intValue();
            var29/* $VF was: $i$a$-takeIf-DesktopDiscordAudioQualityKt$desktopDiscordAudioQualityLine$1$8 */ = 0;

            $this$desktopDiscordAudioQualityLine_u24lambda_u240.add(switch (it) {
               case 1 -> "Mono";
               case 2 -> "Stereo";
               default -> it + " ch";
            });
         }
      }

      return StringsKt.trimEnd(StringsKt.take(CollectionsKt.joinToString$default(CollectionsKt.build(var2), " · ", null, null, 0, null, null, 62, null), 128))
         .toString();
   }
}
