package com.music.bitchord.ui.player;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.music.bitchord.data.lyrics.LyricLine;
import com.music.bitchord.data.lyrics.LyricsSource;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.playback.PlaybackPosition;
import com.music.bitchord.sharedui.resources.Array0_commonMainKt;
import com.music.bitchord.sharedui.resources.Res;
import com.music.bitchord.sharedui.resources.String0_commonMainKt;
import com.music.bitchord.ui.LyricsProviderState;
import com.music.bitchord.ui.haptics.Haptics;
import com.music.bitchord.ui.haptics.Haptics_jvmKt;
import dev.chrisbanes.haze.HazeKt;
import dev.chrisbanes.haze.HazeState;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.compose.resources.StringArrayResourcesKt;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000|\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0095\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\u00132\u0006\u0010\u0014\u001a\u00020\u00072\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00030\u00132\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00012\b\b\u0002\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00072\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010!2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010!2\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010!2\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010!H\u0007¢\u0006\u0002\u0010%\u001a#\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u00072\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030)H\u0007¢\u0006\u0002\u0010*\u001a\u0085\u0001\u0010+\u001a\u00020\u00032\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00072\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00030\u00132\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00030\u00132\u0018\u00102\u001a\u0014\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u0003032\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00030)2\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0007¢\u0006\u0002\u00105\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u00066²\u0006\n\u00107\u001a\u00020.X\u008a\u0084\u0002²\u0006\n\u00108\u001a\u00020\u0007X\u008a\u008e\u0002",
   d2 = {
         "SIDE_COLUMN_CENTRE_RAISE",
         "",
         "LyricsSidePanel",
         "",
         "song",
         "Lcom/music/bitchord/data/model/Song;",
         "isPlaying",
         "",
         "position",
         "Lcom/music/bitchord/playback/PlaybackPosition;",
         "lyrics",
         "",
         "Lcom/music/bitchord/data/lyrics/LyricLine;",
         "lyricsSource",
         "Lcom/music/bitchord/data/lyrics/LyricsSource;",
         "lyricsProviderStates",
         "",
         "Lcom/music/bitchord/ui/LyricsProviderState;",
         "onSelectLyricsProvider",
         "Lkotlin/Function1;",
         "lyricsUnavailable",
         "onSeek",
         "",
         "onLineMeaning",
         "",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "centreRaise",
         "windowed",
         "showLyricsToggles",
         "placeholderAlign",
         "Landroidx/compose/ui/Alignment;",
         "playerTranslateToggle",
         "Landroidx/compose/runtime/MutableState;",
         "playerShowingTranslation",
         "playerRomanizeToggle",
         "playerShowingRomanization",
         "(Lcom/music/bitchord/data/model/Song;ZLcom/music/bitchord/playback/PlaybackPosition;Ljava/util/List;Lcom/music/bitchord/data/lyrics/LyricsSource;Ljava/util/Map;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;FZZLandroidx/compose/ui/Alignment;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/Composer;III)V",
         "PlayerEscapeLayer",
         "enabled",
         "onBack",
         "Lkotlin/Function0;",
         "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "QueueSidePanel",
         "queue",
         "queueIndex",
         "",
         "autoplayEnabled",
         "onJumpTo",
         "onRemove",
         "onMove",
         "Lkotlin/Function2;",
         "onClear",
         "(Ljava/util/List;IZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "sharedUi",
         "lyricsOffsetMs",
         "showLyricsProviders"
   }
)
@SourceDebugExtension(
   "SMAP\nPlayerSidePanels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerSidePanels.kt\ncom/music/bitchord/ui/player/PlayerSidePanelsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,257:1\n1128#2,6:258\n1128#2,6:264\n1128#2,6:270\n1128#2,6:276\n1128#2,6:282\n1128#2,6:288\n1128#2,6:294\n1128#2,6:300\n1128#2,6:370\n1128#2,6:380\n1128#2,6:390\n1128#2,6:396\n70#3:306\n67#3,9:307\n70#3:338\n67#3,9:339\n77#3:379\n77#3:389\n81#4,6:316\n88#4,6:331\n81#4,6:348\n88#4,6:363\n96#4:378\n96#4:388\n391#5,9:322\n400#5:337\n391#5,9:354\n400#5:369\n401#5,2:376\n401#5,2:386\n85#6:402\n85#6:403\n117#6,2:404\n*S KotlinDebug\n*F\n+ 1 PlayerSidePanels.kt\ncom/music/bitchord/ui/player/PlayerSidePanelsKt\n*L\n107#1:258,6\n111#1:264,6\n124#1:270,6\n130#1:276,6\n133#1:282,6\n139#1:288,6\n143#1:294,6\n144#1:300,6\n156#1:370,6\n216#1:380,6\n200#1:390,6\n201#1:396,6\n146#1:306\n146#1:307,9\n147#1:338\n147#1:339,9\n147#1:379\n146#1:389\n146#1:316,6\n146#1:331,6\n147#1:348,6\n147#1:363,6\n147#1:378\n146#1:388\n146#1:322,9\n146#1:337\n147#1:354,9\n147#1:369\n147#1:376,2\n146#1:386,2\n105#1:402\n144#1:403\n144#1:404,2\n*E\n"
)
public final class PlayerSidePanelsKt {
   private static final float SIDE_COLUMN_CENTRE_RAISE = 0.46F;

   @FunctionKeyMeta(key = 166141821, startOffset = 2387, endOffset = 10006)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void LyricsSidePanel(
      @NotNull Song song,
      boolean isPlaying,
      @NotNull PlaybackPosition position,
      @Nullable List<LyricLine> lyrics,
      @Nullable LyricsSource lyricsSource,
      @NotNull Map<LyricsSource, ? extends LyricsProviderState> lyricsProviderStates,
      @NotNull Function1<? super LyricsSource, Unit> onSelectLyricsProvider,
      boolean lyricsUnavailable,
      @NotNull Function1<? super Long, Unit> onSeek,
      @Nullable Function1<? super String, Unit> onLineMeaning,
      @Nullable Modifier modifier,
      float centreRaise,
      boolean windowed,
      boolean showLyricsToggles,
      @Nullable Alignment placeholderAlign,
      @Nullable final MutableState<Boolean> playerTranslateToggle,
      @Nullable final MutableState<Boolean> playerShowingTranslation,
      @Nullable final MutableState<Boolean> playerRomanizeToggle,
      @Nullable final MutableState<Boolean> playerShowingRomanization,
      @Nullable Composer $composer,
      int $changed,
      int $changed1,
      int var22
   ) {
      Intrinsics.checkNotNullParameter(song, "song");
      Intrinsics.checkNotNullParameter(position, "position");
      Intrinsics.checkNotNullParameter(lyricsProviderStates, "lyricsProviderStates");
      Intrinsics.checkNotNullParameter(onSelectLyricsProvider, "onSelectLyricsProvider");
      Intrinsics.checkNotNullParameter(onSeek, "onSeek");
      $composer = $composer.startRestartGroup(166141821);
      ComposerKt.sourceInformation(
         $composer,
         "C(LyricsSidePanel)N(song,isPlaying,position,lyrics,lyricsSource,lyricsProviderStates,onSelectLyricsProvider,lyricsUnavailable,onSeek,onLineMeaning,modifier,centreRaise,windowed,showLyricsToggles,placeholderAlign,playerTranslateToggle,playerShowingTranslation,playerRomanizeToggle,playerShowingRomanization)103@4672L17,104@4746L29,105@4801L31,106@4871L90,109@4991L51,110@5071L102,113@5202L241,123@5633L167,123@5588L212,129@5858L86,129@5805L139,132@5993L166,132@5949L210,138@6218L88,138@6164L142,142@6393L24,143@6449L34,145@6489L3515:PlayerSidePanels.kt#weqrxu"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(isPlaying) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(position) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(lyrics) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(lyricsSource == null ? -1 : lyricsSource.ordinal()) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(lyricsProviderStates) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onSelectLyricsProvider) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(lyricsUnavailable) ? 8388608 : 4194304;
      }

      if (($changed & 100663296) == 0) {
         $dirty |= $composer.changedInstance(onSeek) ? 67108864 : 33554432;
      }

      if ((var22 & 512) != 0) {
         $dirty |= 805306368;
      } else if (($changed & 805306368) == 0) {
         $dirty |= $composer.changedInstance(onLineMeaning) ? 536870912 : 268435456;
      }

      if ((var22 & 1024) != 0) {
         $dirty1 |= 6;
      } else if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changed(modifier) ? 4 : 2;
      }

      if ((var22 & 2048) != 0) {
         $dirty1 |= 48;
      } else if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changed(centreRaise) ? 32 : 16;
      }

      if ((var22 & 4096) != 0) {
         $dirty1 |= 384;
      } else if (($changed1 & 384) == 0) {
         $dirty1 |= $composer.changed(windowed) ? 256 : 128;
      }

      if ((var22 & 8192) != 0) {
         $dirty1 |= 3072;
      } else if (($changed1 & 3072) == 0) {
         $dirty1 |= $composer.changed(showLyricsToggles) ? 2048 : 1024;
      }

      if ((var22 & 16384) != 0) {
         $dirty1 |= 24576;
      } else if (($changed1 & 24576) == 0) {
         $dirty1 |= $composer.changed(placeholderAlign) ? 16384 : 8192;
      }

      if ((var22 & 32768) != 0) {
         $dirty1 |= 196608;
      } else if (($changed1 & 196608) == 0) {
         $dirty1 |= $composer.changed(playerTranslateToggle) ? 131072 : 65536;
      }

      if ((var22 & 65536) != 0) {
         $dirty1 |= 1572864;
      } else if (($changed1 & 1572864) == 0) {
         $dirty1 |= $composer.changed(playerShowingTranslation) ? 1048576 : 524288;
      }

      if ((var22 & 131072) != 0) {
         $dirty1 |= 12582912;
      } else if (($changed1 & 12582912) == 0) {
         $dirty1 |= $composer.changed(playerRomanizeToggle) ? 8388608 : 4194304;
      }

      if ((var22 & 262144) != 0) {
         $dirty1 |= 100663296;
      } else if (($changed1 & 100663296) == 0) {
         $dirty1 |= $composer.changed(playerShowingRomanization) ? 67108864 : 33554432;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 38347923) != 38347922, $dirty & 1)) {
         if ((var22 & 512) != 0) {
            onLineMeaning = null;
         }

         if ((var22 & 1024) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var22 & 2048) != 0) {
            centreRaise = 0.46F;
         }

         if ((var22 & 4096) != 0) {
            windowed = false;
         }

         if ((var22 & 8192) != 0) {
            showLyricsToggles = true;
         }

         if ((var22 & 16384) != 0) {
            placeholderAlign = Alignment.Companion.getTopCenter();
         }

         if ((var22 & 32768) != 0) {
            playerTranslateToggle = null;
         }

         if ((var22 & 65536) != 0) {
            playerShowingTranslation = null;
         }

         if ((var22 & 131072) != 0) {
            playerRomanizeToggle = null;
         }

         if ((var22 & 262144) != 0) {
            playerShowingRomanization = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(166141821, $dirty, $dirty1, "com.music.bitchord.ui.player.LyricsSidePanel (PlayerSidePanels.kt:102)");
         }

         Haptics haptics = Haptics_jvmKt.rememberHaptics($composer, 0);
         State lyricsOffsetMs$delegate = FlowExtKt.collectAsStateWithLifecycle(
            PlayerHostKt.getPlayerSettings().getLyricsOffsetMs(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         LyricPlayhead lyricsPlayhead = PlayerLyricsKt.rememberLyricPlayhead(position, $composer, 14 & $dirty >> 6);
         ComposerKt.sourceInformationMarkerStart($composer, 748579607, "CC(remember):PlayerSidePanels.kt#9igjgp");
         Composer lyricsLoadingText = $composer;
         boolean invalid$iv = ($dirty & 234881024) == 67108864 | $composer.changed(lyricsOffsetMs$delegate);
         int $i$f$cache = 0;
         Object it$iv = lyricsLoadingText.rememberedValue();
         int var34/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var35/* $VF was: $i$a$-cache-PlayerSidePanelsKt$LyricsSidePanel$seekToLyric$1 */ = 0;
            Object value$iv = PlayerSidePanelsKt::LyricsSidePanel$lambda$1$0;
            lyricsLoadingText.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         Function1 lyricsLoadingLines = (Function1)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Function1 seekToLyric = lyricsLoadingLines;
         List lyricsLoadingLinesx = StringArrayResourcesKt.stringArrayResource(Array0_commonMainKt.getLyrics_loading_lines(Res.array.INSTANCE), $composer, 0);
         String var114 = song.getVideoId();
         ComposerKt.sourceInformationMarkerStart($composer, 748586019, "CC(remember):PlayerSidePanels.kt#9igjgp");
         it$iv = $composer;
         boolean invalid$ivx = $composer.changed(var114) | $composer.changed(lyricsLoadingLinesx);
         int $i$f$cachex = 0;
         Object it$ivx = it$iv.rememberedValue();
         int var37/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var10000 = it$ivx;
         } else {
            int var38/* $VF was: $i$a$-cache-PlayerSidePanelsKt$LyricsSidePanel$lyricsLoadingText$1 */ = 0;
            String var189 = CollectionsKt.randomOrNull(lyricsLoadingLinesx, Random.Default);
            if (var189 == null) {
               var189 = "";
            }

            Object value$iv = var189;
            it$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         String var116 = (String)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         String lyricsLoadingTextx = var116;
         final LyricsTranslationUi lyricsTranslation = PlayerLyricsKt.rememberLyricsTranslation(
            song.getVideoId(),
            lyrics,
            lyricsSource,
            lyricsUnavailable,
            lyricsLoadingTextx,
            haptics,
            $composer,
            112 & $dirty >> 6 | 896 & $dirty >> 6 | 7168 & $dirty >> 12
         );
         MutableState var191 = playerTranslateToggle != null ? (Boolean)playerTranslateToggle.getValue() : null;
         ComposerKt.sourceInformationMarkerStart($composer, 748604068, "CC(remember):PlayerSidePanels.kt#9igjgp");
         it$iv = $composer;
         invalid$ivx = ($dirty1 & 458752) == 131072 | $composer.changedInstance(lyricsTranslation);
         $i$f$cachex = 0;
         it$ivx = it$iv.rememberedValue();
         var37/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var201;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var201 = (Function2)it$ivx;
         } else {
            Boolean var110 = var191;
            int var160/* $VF was: $i$a$-cache-PlayerSidePanelsKt$LyricsSidePanel$1 */ = 0;
            var201 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        if (playerTranslateToggle != null ? (Boolean)playerTranslateToggle.getValue() : false) {
                           playerTranslateToggle.setValue(Boxing.boxBoolean(false));
                           lyricsTranslation.getToggleTranslation().invoke();
                        }

                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return new <anonymous constructor>($completion);
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            });
            var191 = var110;
            Object value$iv = var201;
            it$iv.updateRememberedValue(value$iv);
            var201 = (Function2)value$iv;
         }

         Function2 var117 = var201;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var191, var117, $composer, 0);
         var191 = lyricsTranslation.getShowingTranslation();
         ComposerKt.sourceInformationMarkerStart($composer, 748611187, "CC(remember):PlayerSidePanels.kt#9igjgp");
         it$iv = $composer;
         invalid$ivx = ($dirty1 & 3670016) == 1048576 | $composer.changedInstance(lyricsTranslation);
         $i$f$cachex = 0;
         it$ivx = it$iv.rememberedValue();
         var37/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var201 = (Function2)it$ivx;
         } else {
            Boolean var186 = var191;
            int var161/* $VF was: $i$a$-cache-PlayerSidePanelsKt$LyricsSidePanel$2 */ = 0;
            var201 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        if (playerShowingTranslation != null) {
                           playerShowingTranslation.setValue(Boxing.boxBoolean(lyricsTranslation.getShowingTranslation()));
                        }

                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return new <anonymous constructor>($completion);
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            });
            var191 = var186;
            Object value$iv = var201;
            it$iv.updateRememberedValue(value$iv);
            var201 = (Function2)value$iv;
         }

         Function2 var118 = var201;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var191, var118, $composer, 0);
         var191 = playerRomanizeToggle != null ? (Boolean)playerRomanizeToggle.getValue() : null;
         ComposerKt.sourceInformationMarkerStart($composer, 748615587, "CC(remember):PlayerSidePanels.kt#9igjgp");
         it$iv = $composer;
         invalid$ivx = ($dirty1 & 29360128) == 8388608 | $composer.changedInstance(lyricsTranslation);
         $i$f$cachex = 0;
         it$ivx = it$iv.rememberedValue();
         var37/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var201 = (Function2)it$ivx;
         } else {
            Boolean var187 = var191;
            int var162/* $VF was: $i$a$-cache-PlayerSidePanelsKt$LyricsSidePanel$3 */ = 0;
            var201 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        if (playerRomanizeToggle != null ? (Boolean)playerRomanizeToggle.getValue() : false) {
                           playerRomanizeToggle.setValue(Boxing.boxBoolean(false));
                           lyricsTranslation.getToggleRomanization().invoke();
                        }

                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return new <anonymous constructor>($completion);
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            });
            var191 = var187;
            Object value$iv = var201;
            it$iv.updateRememberedValue(value$iv);
            var201 = (Function2)value$iv;
         }

         Function2 var119 = var201;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var191, var119, $composer, 0);
         var191 = lyricsTranslation.getShowingRomanization();
         ComposerKt.sourceInformationMarkerStart($composer, 748622709, "CC(remember):PlayerSidePanels.kt#9igjgp");
         it$iv = $composer;
         invalid$ivx = ($dirty1 & 234881024) == 67108864 | $composer.changedInstance(lyricsTranslation);
         $i$f$cachex = 0;
         it$ivx = it$iv.rememberedValue();
         var37/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var201 = (Function2)it$ivx;
         } else {
            Boolean var188 = var191;
            int var163/* $VF was: $i$a$-cache-PlayerSidePanelsKt$LyricsSidePanel$4 */ = 0;
            var201 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        if (playerShowingRomanization != null) {
                           playerShowingRomanization.setValue(Boxing.boxBoolean(lyricsTranslation.getShowingRomanization()));
                        }

                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return new <anonymous constructor>($completion);
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            });
            var191 = var188;
            Object value$iv = var201;
            it$iv.updateRememberedValue(value$iv);
            var201 = (Function2)value$iv;
         }

         Function2 var120 = var201;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var191, var120, $composer, 0);
         ComposerKt.sourceInformationMarkerStart($composer, 748628245, "CC(remember):PlayerSidePanels.kt#9igjgp");
         Composer var134 = $composer;
         boolean invalid$ivxx = false;
         it$ivx = 0;
         var37/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var134.rememberedValue();
         int var164/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (var37/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ == Composer.Companion.getEmpty()) {
            int var171/* $VF was: $i$a$-cache-PlayerSidePanelsKt$LyricsSidePanel$haze$1 */ = 0;
            Object value$iv = new HazeState();
            var134.updateRememberedValue(value$iv);
            var191 = (HazeState)value$iv;
         } else {
            var191 = var37/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
         }

         HazeState var127 = var191;
         ComposerKt.sourceInformationMarkerEnd($composer);
         HazeState haze = var127;
         ComposerKt.sourceInformationMarkerStart($composer, 748630047, "CC(remember):PlayerSidePanels.kt#9igjgp");
         Composer var143 = $composer;
         it$ivx = false;
         var37/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         var164/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = (int)var143.rememberedValue();
         int var173/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (var164/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ == Composer.Companion.getEmpty()) {
            int var40/* $VF was: $i$a$-cache-PlayerSidePanelsKt$LyricsSidePanel$showLyricsProviders$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            var143.updateRememberedValue(value$iv);
            var191 = (MutableState)value$iv;
         } else {
            var191 = var164/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */;
         }

         MutableState var135 = var191;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState showLyricsProviders$delegate = var135;
         Modifier var136 = modifier;
         Composer var159 = $composer;
         var164/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 14 & $dirty1;
         var173/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var159, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         it$ivx = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, (boolean)it$ivx);
         Modifier modifier$iv$iv = var136;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var159;
         int $changed$iv$iv = 112 & var164/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, modifier$iv$iv);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = $composer$iv$iv;
         int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$iv.startReusableNode();
         if ($composer$iv$iv$iv.getInserting()) {
            $composer$iv$iv$iv.createNode(factory$iv$iv$iv);
         } else {
            $composer$iv$iv$iv.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$iv);
         int var54/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var57/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & var164/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$LyricsSidePanel_u24lambda_u2411 = BoxScopeInstance.INSTANCE;
         int var61/* $VF was: $i$a$-Box-PlayerSidePanelsKt$LyricsSidePanel$5 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -762085021, "C146@6513L3154:PlayerSidePanels.kt#weqrxu");
         Modifier modifier$iv = HazeKt.hazeSource$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), haze, 0.0F, null, 6, null);
         Composer $i$f$cachexx = $composerx;
         int $changed$ivx = 6;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $i$f$cachexx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, propagateMinConstraints$iv);
         Modifier value$iv = modifier$iv;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = $i$f$cachexx;
         int $changed$iv$ivx = 112 & $changed$ivx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, value$iv);
         Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$ivx = $composer$iv$ivx;
         int $changed$iv$iv$ivx = 6 | 896 & $changed$iv$ivx << 6;
         int $i$f$ReusableComposeNodex = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$ivx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$ivx.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$ivx.startReusableNode();
         if ($composer$iv$iv$ivx.getInserting()) {
            $composer$iv$iv$ivx.createNode(factory$iv$iv$ivx);
         } else {
            $composer$iv$iv$ivx.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivx);
         int var82/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivx = $composer$iv$iv$ivx;
         int var85/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerxx = $composer$ivx;
         BoxScope $this$LyricsSidePanel_u24lambda_u2411_u240 = BoxScopeInstance.INSTANCE;
         int var89/* $VF was: $i$a$-Box-PlayerSidePanelsKt$LyricsSidePanel$5$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, 910601261, "C155@6957L30,164@7514L372,172@7924L367,180@8307L1350,147@6572L3085:PlayerSidePanels.kt#weqrxu"
         );
         boolean var90 = !lyricsTranslation.getDisplayedLyrics().isEmpty();
         String var197;
         if (lyricsUnavailable) {
            $composerxx.startReplaceGroup(910657122);
            ComposerKt.sourceInformation($composerxx, "150@6744L47");
            String var91 = StringResourcesKt.stringResource(String0_commonMainKt.getLyrics_not_available(Res.string.INSTANCE), $composerxx, 0);
            $composerxx.endReplaceGroup();
            var197 = var91;
         } else {
            $composerxx.startReplaceGroup(910748448);
            $composerxx.endReplaceGroup();
            var197 = lyricsLoadingTextx;
         }

         String var92 = var197;
         String var185 = lyricsTranslation.getStatus();
         boolean var198 = var90;
         String var208 = var92;
         String var10002 = var185;
         ComposerKt.sourceInformationMarkerStart($composerxx, -109163833, "CC(remember):PlayerSidePanels.kt#9igjgp");
         Composer $this$cache$iv = $composerxx;
         boolean invalid$ivxxx = false;
         int $i$f$cachexxx = 0;
         Object it$ivxx = $this$cache$iv.rememberedValue();
         int var97/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         Object var10003;
         if (it$ivxx == Composer.Companion.getEmpty()) {
            String var98 = var185;
            String var99 = var92;
            boolean var100 = var90;
            int var101/* $VF was: $i$a$-cache-PlayerSidePanelsKt$LyricsSidePanel$5$1$1 */ = 0;
            Function0 var102 = PlayerSidePanelsKt::LyricsSidePanel$lambda$11$0$0$0;
            var198 = var100;
            var208 = var99;
            var10002 = var98;
            Object value$ivx = var102;
            $this$cache$iv.updateRememberedValue(value$ivx);
            var10003 = value$ivx;
         } else {
            var10003 = it$ivxx;
         }

         Function0 var104 = (Function0)var10003;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         LandscapePlayerKt.LandscapeLyricsPane_uYRUAWA/* $VF was: LandscapeLyricsPane-uYRUAWA */(
            var198,
            var208,
            var10002,
            var104,
            false,
            null,
            ComposableLambdaKt.rememberComposableLambda(-1358161233, true, PlayerSidePanelsKt::LyricsSidePanel$lambda$11$0$1, $composerxx, 54),
            ComposableLambdaKt.rememberComposableLambda(1004848782, true, PlayerSidePanelsKt::LyricsSidePanel$lambda$11$0$2, $composerxx, 54),
            0.0F,
            false,
            showLyricsToggles,
            false,
            placeholderAlign,
            windowed,
            null,
            ComposableLambdaKt.rememberComposableLambda(360725314, true, PlayerSidePanelsKt::LyricsSidePanel$lambda$11$0$3, $composerxx, 54),
            $composerxx,
            14158848,
            196656 | 14 & $dirty1 >> 9 | 896 & $dirty1 >> 6 | 7168 & $dirty1 << 3,
            17200
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($i$f$cachexx);
         if (LyricsSidePanel$lambda$9(showLyricsProviders$delegate)) {
            $composerx.startReplaceGroup(-759021354);
            ComposerKt.sourceInformation($composerx, "215@9942L31,210@9715L273");
            HazeState var199 = haze;
            LyricsSource var209 = lyricsSource;
            Map var210 = lyricsProviderStates;
            Function1 var211 = onSelectLyricsProvider;
            ComposerKt.sourceInformationMarkerStart($composerx, -163024446, "CC(remember):PlayerSidePanels.kt#9igjgp");
            Composer var181 = $composerx;
            propagateMinConstraints$iv = false;
            int $i$f$cachexxxx = 0;
            $changed$ivx = (int)var181.rememberedValue();
            $i$f$Box = 0;
            Object var10004;
            if ($changed$ivx == Composer.Companion.getEmpty()) {
               Function1 var105 = onSelectLyricsProvider;
               Map var106 = lyricsProviderStates;
               LyricsSource var107 = lyricsSource;
               HazeState var108 = haze;
               int var183/* $VF was: $i$a$-cache-PlayerSidePanelsKt$LyricsSidePanel$5$2 */ = 0;
               Function0 var109 = PlayerSidePanelsKt::LyricsSidePanel$lambda$11$1$0;
               var199 = var108;
               var209 = var107;
               var210 = var106;
               var211 = var105;
               Object value$ivx = var109;
               var181.updateRememberedValue(value$ivx);
               var10004 = value$ivx;
            } else {
               var10004 = $changed$ivx;
            }

            Function0 var177 = (Function0)var10004;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            LyricsProviderSheetKt.LyricsProviderSheet(
               var199, var209, var210, var211, var177, null, $composerx, 24582 | 112 & $dirty >> 9 | 896 & $dirty >> 9 | 7168 & $dirty >> 9, 32
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-758735937);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var159);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var200 = $composer.endRestartGroup();
      if (var200 != null) {
         var200.updateScope(PlayerSidePanelsKt::LyricsSidePanel$lambda$12);
      }
   }

   @FunctionKeyMeta(key = -360784308, startOffset = 10300, endOffset = 10421)
   @Composable
   public static final void PlayerEscapeLayer(boolean enabled, @NotNull Function0<Unit> onBack, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(onBack, "onBack");
      $composer = $composer.startRestartGroup(-360784308);
      ComposerKt.sourceInformation($composer, "C(PlayerEscapeLayer)N(enabled,onBack)229@10366L53:PlayerSidePanels.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(enabled) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onBack) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-360784308, $dirty, -1, "com.music.bitchord.ui.player.PlayerEscapeLayer (PlayerSidePanels.kt:228)");
         }

         PlayerPlatformUi_jvmKt.PlayerBackHandler(enabled, onBack, $composer, 14 & $dirty | 112 & $dirty);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(PlayerSidePanelsKt::PlayerEscapeLayer$lambda$0);
      }
   }

   @FunctionKeyMeta(key = 449416037, startOffset = 10518, endOffset = 11081)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void QueueSidePanel(
      @NotNull List<Song> queue,
      int queueIndex,
      boolean autoplayEnabled,
      @NotNull Function1<? super Integer, Unit> onJumpTo,
      @NotNull Function1<? super Integer, Unit> onRemove,
      @NotNull Function2<? super Integer, ? super Integer, Unit> onMove,
      @NotNull Function0<Unit> onClear,
      @Nullable Modifier modifier,
      @Nullable Composer $composer,
      int $changed,
      int var10
   ) {
      Intrinsics.checkNotNullParameter(queue, "queue");
      Intrinsics.checkNotNullParameter(onJumpTo, "onJumpTo");
      Intrinsics.checkNotNullParameter(onRemove, "onRemove");
      Intrinsics.checkNotNullParameter(onMove, "onMove");
      Intrinsics.checkNotNullParameter(onClear, "onClear");
      $composer = $composer.startRestartGroup(449416037);
      ComposerKt.sourceInformation(
         $composer,
         "C(QueueSidePanel)N(queue,queueIndex,autoplayEnabled,onJumpTo,onRemove,onMove,onClear,modifier)248@10909L24,244@10770L309:PlayerSidePanels.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(queue) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(queueIndex) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(autoplayEnabled) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onJumpTo) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onRemove) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onMove) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onClear) ? 1048576 : 524288;
      }

      if ((var10 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(modifier) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
         if ((var10 & 128) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(449416037, $dirty, -1, "com.music.bitchord.ui.player.QueueSidePanel (PlayerSidePanels.kt:243)");
         }

         PlayerQueueKt.InlineQueue(
            queue,
            queueIndex,
            autoplayEnabled,
            PlayerControlsKt.rememberControlsLocked($composer, 0),
            onJumpTo,
            onRemove,
            onMove,
            onClear,
            null,
            null,
            false,
            null,
            null,
            modifier,
            $composer,
            14 & $dirty | 112 & $dirty | 896 & $dirty | 57344 & $dirty << 3 | 458752 & $dirty << 3 | 3670016 & $dirty << 3 | 29360128 & $dirty << 3,
            7168 & $dirty >> 12,
            7936
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(PlayerSidePanelsKt::QueueSidePanel$lambda$0);
      }
   }

   private static final Unit LyricsSidePanel$lambda$1$0(Function1 $onSeek, State $lyricsOffsetMs$delegate, long lineTimeMs) {
      $onSeek.invoke(PlayerLyricsKt.adjustedLyricsSeekTarget(lineTimeMs, LyricsSidePanel$lambda$0($lyricsOffsetMs$delegate)));
      return Unit.INSTANCE;
   }

   private static final Unit LyricsSidePanel$lambda$11$0$0$0(MutableState $showLyricsProviders$delegate) {
      LyricsSidePanel$lambda$10($showLyricsProviders$delegate, true);
      return Unit.INSTANCE;
   }

   private static final Unit LyricsSidePanel$lambda$11$0$3$0$0$0() {
      return Unit.INSTANCE;
   }

   private static final Unit LyricsSidePanel$lambda$11$0$3$0$1$0() {
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 2025851970, startOffset = 8558, endOffset = 9643)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LyricsSidePanel$lambda$11$0$3$0(
      List $lyrics,
      LyricsTranslationUi $lyricsTranslation,
      Song $song,
      LyricPlayhead $lyricsPlayhead,
      boolean $lyricsUnavailable,
      boolean $isPlaying,
      PlaybackPosition $position,
      Function1 $seekToLyric,
      Function1 $onLineMeaning,
      float $centreRaise,
      boolean $windowed,
      State particleProgress,
      Composer $composer,
      int $changed
   ) {
      ComposerKt.sourceInformation($composer, "CN(particleProgress)199@9336L2,200@9381L2,189@8792L833:PlayerSidePanels.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(particleProgress) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               2025851970, $dirty, -1, "com.music.bitchord.ui.player.LyricsSidePanel.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerSidePanels.kt:189)"
            );
         }

         List var10000 = $lyrics;
         if ($lyrics == null) {
            var10000 = CollectionsKt.emptyList();
         }

         List var10001 = $lyricsTranslation.getSubLines();
         String var10002 = $song.getVideoId();
         LyricPlayhead var10003 = $lyricsPlayhead;
         boolean var10004 = !$lyricsUnavailable;
         boolean var10005 = $isPlaying && $position.getAdvancing();
         boolean var10006 = false;
         Function1 var10007 = $seekToLyric;
         Function1 var10008 = $onLineMeaning;
         boolean var10009 = true;
         ComposerKt.sourceInformationMarkerStart($composer, 1223582980, "CC(remember):PlayerSidePanels.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var20/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10010;
         if (it$iv == Composer.Companion.getEmpty()) {
            boolean var31 = true;
            Function1 var30 = $onLineMeaning;
            Function1 var29 = $seekToLyric;
            boolean var28 = false;
            boolean var27 = var10005;
            boolean var26 = var10004;
            LyricPlayhead var25 = $lyricsPlayhead;
            String var24 = var10002;
            List var23 = var10001;
            List var22 = var10000;
            int var21/* $VF was: $i$a$-cache-PlayerSidePanelsKt$LyricsSidePanel$5$1$4$1$1 */ = 0;
            Function0 var32 = PlayerSidePanelsKt::LyricsSidePanel$lambda$11$0$3$0$0$0;
            var10000 = var22;
            var10001 = var23;
            var10002 = var24;
            var10003 = var25;
            var10004 = var26;
            var10005 = var27;
            var10006 = var28;
            var10007 = var29;
            var10008 = var30;
            var10009 = var31;
            Object value$iv = var32;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10010 = (Function0)value$iv;
         } else {
            var10010 = (Function0)it$iv;
         }

         Function0 var15 = var10010;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10010 = var15;
         ComposerKt.sourceInformationMarkerStart($composer, 1223584420, "CC(remember):PlayerSidePanels.kt#9igjgp");
         $this$cache$iv = $composer;
         invalid$iv = false;
         $i$f$cache = 0;
         it$iv = $this$cache$iv.rememberedValue();
         var20/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10011;
         if (it$iv == Composer.Companion.getEmpty()) {
            Function0 var53 = var15;
            boolean var52 = var10009;
            Function1 var51 = var10008;
            Function1 var50 = var10007;
            boolean var49 = var10006;
            boolean var48 = var10005;
            boolean var47 = var10004;
            LyricPlayhead var46 = var10003;
            String var45 = var10002;
            List var44 = var10001;
            List var43 = var10000;
            int var41/* $VF was: $i$a$-cache-PlayerSidePanelsKt$LyricsSidePanel$5$1$4$1$2 */ = 0;
            Function0 var33 = PlayerSidePanelsKt::LyricsSidePanel$lambda$11$0$3$0$1$0;
            var10000 = var43;
            var10001 = var44;
            var10002 = var45;
            var10003 = var46;
            var10004 = var47;
            var10005 = var48;
            var10006 = var49;
            var10007 = var50;
            var10008 = var51;
            var10009 = var52;
            var10010 = var53;
            Object value$iv = var33;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10011 = value$iv;
         } else {
            var10011 = it$iv;
         }

         var15 = (Function0)var10011;
         ComposerKt.sourceInformationMarkerEnd($composer);
         PlayerLyricsKt.LyricsPanel(
            var10000,
            var10001,
            var10002,
            var10003,
            var10004,
            var10005,
            var10006,
            var10007,
            var10008,
            var10009,
            var10010,
            var15,
            particleProgress,
            null,
            false,
            false,
            null,
            null,
            null,
            $centreRaise,
            $windowed,
            SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null),
            $composer,
            805306368,
            54 | 896 & $dirty << 6,
            48,
            516160
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1358161233, startOffset = 7514, endOffset = 7886)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LyricsSidePanel$lambda$11$0$1(LyricsTranslationUi $lyricsTranslation, List $lyrics, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C165@7536L332:PlayerSidePanels.kt#weqrxu");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1358161233, $changed, -1, "com.music.bitchord.ui.player.LyricsSidePanel.<anonymous>.<anonymous>.<anonymous> (PlayerSidePanels.kt:165)"
            );
         }

         LyricsTranslationUiState var10000 = $lyricsTranslation.getRomanizationState();
         boolean var10001 = $lyricsTranslation.getShowingRomanization();
         Collection var4 = $lyrics;
         PlayerLyricsKt.RomanizationToggleButton(var10000, var10001, var4 != null && !var4.isEmpty(), $lyricsTranslation.getToggleRomanization(), $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1004848782, startOffset = 7924, endOffset = 8291)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LyricsSidePanel$lambda$11$0$2(LyricsTranslationUi $lyricsTranslation, List $lyrics, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C173@7946L327:PlayerSidePanels.kt#weqrxu");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1004848782, $changed, -1, "com.music.bitchord.ui.player.LyricsSidePanel.<anonymous>.<anonymous>.<anonymous> (PlayerSidePanels.kt:173)"
            );
         }

         LyricsTranslationUiState var10000 = $lyricsTranslation.getTranslationState();
         boolean var10001 = $lyricsTranslation.getShowingTranslation();
         Collection var4 = $lyrics;
         PlayerLyricsKt.TranslationToggleButton(var10000, var10001, var4 != null && !var4.isEmpty(), $lyricsTranslation.getToggleTranslation(), $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 360725314, startOffset = 8307, endOffset = 9657)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LyricsSidePanel$lambda$11$0$3(
      LyricsTranslationUi $lyricsTranslation,
      List $lyrics,
      Song $song,
      LyricPlayhead $lyricsPlayhead,
      boolean $lyricsUnavailable,
      boolean $isPlaying,
      PlaybackPosition $position,
      Function1 $seekToLyric,
      Function1 $onLineMeaning,
      float $centreRaise,
      boolean $windowed,
      Modifier panelModifier,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(panelModifier, "panelModifier");
      ComposerKt.sourceInformation($composer, "CN(panelModifier)185@8558L1085,181@8342L1301:PlayerSidePanels.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(panelModifier) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               360725314, $dirty, -1, "com.music.bitchord.ui.player.LyricsSidePanel.<anonymous>.<anonymous>.<anonymous> (PlayerSidePanels.kt:181)"
            );
         }

         PlayerLyricsKt.LyricsTranslationMotion(
            $lyricsTranslation.getTransition(),
            $lyricsTranslation.getReduceMotion(),
            panelModifier,
            ComposableLambdaKt.rememberComposableLambda(2025851970, true, PlayerSidePanelsKt::LyricsSidePanel$lambda$11$0$3$0, $composer, 54),
            $composer,
            3072 | 896 & $dirty << 6,
            0
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit LyricsSidePanel$lambda$11$1$0(MutableState $showLyricsProviders$delegate) {
      LyricsSidePanel$lambda$10($showLyricsProviders$delegate, false);
      return Unit.INSTANCE;
   }

   private static final int LyricsSidePanel$lambda$0(State<Integer> $lyricsOffsetMs$delegate) {
      State $this$getValue$iv = $lyricsOffsetMs$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   private static final boolean LyricsSidePanel$lambda$9(MutableState<Boolean> $showLyricsProviders$delegate) {
      State $this$getValue$iv = $showLyricsProviders$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void LyricsSidePanel$lambda$10(MutableState<Boolean> $showLyricsProviders$delegate, boolean var1) {
      MutableState $this$setValue$iv = $showLyricsProviders$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit LyricsSidePanel$lambda$12(
      Song $song,
      boolean $isPlaying,
      PlaybackPosition $position,
      List $lyrics,
      LyricsSource $lyricsSource,
      Map $lyricsProviderStates,
      Function1 $onSelectLyricsProvider,
      boolean $lyricsUnavailable,
      Function1 $onSeek,
      Function1 $onLineMeaning,
      Modifier $modifier,
      float $centreRaise,
      boolean $windowed,
      boolean $showLyricsToggles,
      Alignment $placeholderAlign,
      MutableState $playerTranslateToggle,
      MutableState $playerShowingTranslation,
      MutableState $playerRomanizeToggle,
      MutableState $playerShowingRomanization,
      int $$changed,
      int $$changed1,
      int $$default,
      Composer $composer,
      int $force
   ) {
      LyricsSidePanel(
         $song,
         $isPlaying,
         $position,
         $lyrics,
         $lyricsSource,
         $lyricsProviderStates,
         $onSelectLyricsProvider,
         $lyricsUnavailable,
         $onSeek,
         $onLineMeaning,
         $modifier,
         $centreRaise,
         $windowed,
         $showLyricsToggles,
         $placeholderAlign,
         $playerTranslateToggle,
         $playerShowingTranslation,
         $playerRomanizeToggle,
         $playerShowingRomanization,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit PlayerEscapeLayer$lambda$0(boolean $enabled, Function0 $onBack, int $$changed, Composer $composer, int $force) {
      PlayerEscapeLayer($enabled, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit QueueSidePanel$lambda$0(
      List $queue,
      int $queueIndex,
      boolean $autoplayEnabled,
      Function1 $onJumpTo,
      Function1 $onRemove,
      Function2 $onMove,
      Function0 $onClear,
      Modifier $modifier,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      QueueSidePanel(
         $queue,
         $queueIndex,
         $autoplayEnabled,
         $onJumpTo,
         $onRemove,
         $onMove,
         $onClear,
         $modifier,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }
}
