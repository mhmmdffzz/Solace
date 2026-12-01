package com.music.bitchord.desktop;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import com.music.bitchord.data.canvas.CanvasArtwork;
import com.music.bitchord.data.lyrics.LyricLine;
import com.music.bitchord.data.lyrics.LyricsTranslation;
import com.music.bitchord.data.lyrics.LyricsTranslation.Result;
import com.music.bitchord.data.lyrics.LyricsTranslation.RomanizationResult;
import com.music.bitchord.data.lyrics.LyricsTranslation.Result.SameLanguage;
import com.music.bitchord.data.lyrics.LyricsTranslation.Result.Translated;
import com.music.bitchord.data.lyrics.LyricsTranslation.Result.Unavailable;
import com.music.bitchord.data.lyrics.LyricsTranslation.RomanizationResult.AlreadyRomanized;
import com.music.bitchord.data.lyrics.LyricsTranslation.RomanizationResult.Romanized;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.ui.player.AudioOutputDevice;
import com.music.bitchord.ui.player.CanvasVideoSpec;
import com.music.bitchord.ui.player.LyricsRomanizationResult;
import com.music.bitchord.ui.player.LyricsTranslationResult;
import com.music.bitchord.ui.player.OutputFormatUi;
import com.music.bitchord.ui.player.PartyUi;
import com.music.bitchord.ui.player.PlayerHost;
import com.music.bitchord.ui.player.SystemVolume;
import dev.chrisbanes.haze.HazeState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0017¢\u0006\u0002\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0002\u0010\u0019J\u0013\u0010+\u001a\b\u0012\u0004\u0012\u00020,0*H\u0017¢\u0006\u0002\u0010-J!\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00110/2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00110/H\u0017¢\u0006\u0002\u00101J\u0017\u00102\u001a\u00020\u00112\b\u00103\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0002\u00105J,\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u00182\f\u0010D\u001a\b\u0012\u0004\u0012\u00020E0*2\u0006\u0010F\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010GJ,\u0010H\u001a\u00020I2\u0006\u0010C\u001a\u00020\u00182\f\u0010D\u001a\b\u0012\u0004\u0012\u00020E0*2\u0006\u0010F\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010GJ\u0010\u0010L\u001a\u00020\u00112\u0006\u0010M\u001a\u00020\u0018H\u0016J+\u0010X\u001a\u00020\u00112\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\\2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00110/H\u0017¢\u0006\u0002\u0010]R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR&\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00110 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020&X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00180*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u00106\u001a\b\u0012\u0004\u0012\u0002070\u001b¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u001eR\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020;0:X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020?0:X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010=R\u0019\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u001b¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\u001eRD\u0010N\u001a*\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00110/¢\u0006\f\bO\u0012\b\bP\u0012\u0004\b\b(Q\u0012\u0004\u0012\u00020\u0011\u0018\u00010 ¢\u0006\u0002\bRX\u0086\u000e¢\u0006\u0010\n\u0002\u0010W\u001a\u0004\bS\u0010T\"\u0004\bU\u0010V¨\u0006^²\u0006\n\u0010_\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010`\u001a\u000204X\u008a\u0084\u0002",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopPlayerHost;",
         "Lcom/music/bitchord/ui/player/PlayerHost;",
         "<init>",
         "()V",
         "scope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "settings",
         "Lcom/music/bitchord/desktop/DesktopPlayerSettings;",
         "getSettings",
         "()Lcom/music/bitchord/desktop/DesktopPlayerSettings;",
         "cachedCanvas",
         "Lcom/music/bitchord/data/canvas/CanvasArtwork;",
         "song",
         "Lcom/music/bitchord/data/model/Song;",
         "canvasFor",
         "(Lcom/music/bitchord/data/model/Song;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "CanvasVideo",
         "",
         "spec",
         "Lcom/music/bitchord/ui/player/CanvasVideoSpec;",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "(Lcom/music/bitchord/ui/player/CanvasVideoSpec;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V",
         "rememberRemoteArtworkUrl",
         "",
         "(Lcom/music/bitchord/data/model/Song;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;",
         "volumeLevel",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "getVolumeLevel",
         "()Lkotlinx/coroutines/flow/MutableStateFlow;",
         "onVolumeChange",
         "Lkotlin/Function1;",
         "getOnVolumeChange",
         "()Lkotlin/jvm/functions/Function1;",
         "setOnVolumeChange",
         "(Lkotlin/jvm/functions/Function1;)V",
         "volume",
         "Lcom/music/bitchord/ui/player/SystemVolume;",
         "getVolume",
         "()Lcom/music/bitchord/ui/player/SystemVolume;",
         "listed",
         "",
         "rememberAudioOutputs",
         "Lcom/music/bitchord/ui/player/AudioOutputDevice;",
         "(Landroidx/compose/runtime/Composer;I)Ljava/util/List;",
         "rememberOutputPicker",
         "Lkotlin/Function0;",
         "onOpen",
         "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function0;",
         "selectAudioOutput",
         "id",
         "",
         "(Ljava/lang/Integer;)V",
         "pipeline",
         "Lcom/music/bitchord/desktop/DesktopAudioPipeline;",
         "getPipeline",
         "outputFormat",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "Lcom/music/bitchord/ui/player/OutputFormatUi;",
         "getOutputFormat",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "party",
         "Lcom/music/bitchord/ui/player/PartyUi;",
         "getParty",
         "translateLyrics",
         "Lcom/music/bitchord/ui/player/LyricsTranslationResult;",
         "trackId",
         "lines",
         "Lcom/music/bitchord/data/lyrics/LyricLine;",
         "targetLanguageTag",
         "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "romanizeLyrics",
         "Lcom/music/bitchord/ui/player/LyricsRomanizationResult;",
         "messages",
         "getMessages",
         "showMessage",
         "message",
         "pipelineDialog",
         "Lkotlin/ParameterName;",
         "name",
         "onDismiss",
         "Landroidx/compose/runtime/Composable;",
         "getPipelineDialog",
         "()Lkotlin/jvm/functions/Function3;",
         "setPipelineDialog",
         "(Lkotlin/jvm/functions/Function3;)V",
         "Lkotlin/jvm/functions/Function3;",
         "AudioPipelineDialog",
         "hazeState",
         "Ldev/chrisbanes/haze/HazeState;",
         "isPlaying",
         "",
         "(Ldev/chrisbanes/haze/HazeState;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "desktopApp",
         "selected",
         "changes"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopPlayerHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopPlayerHost.kt\ncom/music/bitchord/desktop/DesktopPlayerHost\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 7 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 8 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,277:1\n1128#2,6:278\n1128#2,3:284\n1131#2,3:298\n1739#3:287\n1814#3,3:288\n1749#3:291\n1782#3,3:292\n231#3,2:295\n1785#3:297\n1#4:301\n85#5:302\n85#5:303\n49#6:304\n51#6:308\n49#6:309\n51#6:313\n45#7:305\n49#7:307\n45#7:310\n49#7:312\n105#8:306\n105#8:311\n*S KotlinDebug\n*F\n+ 1 DesktopPlayerHost.kt\ncom/music/bitchord/desktop/DesktopPlayerHost\n*L\n89#1:278,6\n90#1:284,3\n90#1:298,3\n91#1:287\n91#1:288,3\n93#1:291\n93#1:292,3\n97#1:295,2\n93#1:297\n87#1:302\n88#1:303\n121#1:304\n121#1:308\n125#1:309\n125#1:313\n121#1:305\n121#1:307\n125#1:310\n125#1:312\n121#1:306\n125#1:311\n*E\n"
)
public final class DesktopPlayerHost implements PlayerHost {
   @NotNull
   public static final DesktopPlayerHost INSTANCE = new DesktopPlayerHost();
   @NotNull
   private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getDefault()));
   @NotNull
   private static final DesktopPlayerSettings settings = DesktopPlayerSettings.INSTANCE;
   @NotNull
   private static final MutableStateFlow<Float> volumeLevel = StateFlowKt.MutableStateFlow(1.0F);
   @NotNull
   private static volatile Function1<? super Float, Unit> onVolumeChange = DesktopPlayerHost::onVolumeChange$lambda$0;
   @NotNull
   private static final SystemVolume volume = new SystemVolume() {
      private final StateFlow<Float> level = FlowKt.asStateFlow(DesktopPlayerHost.INSTANCE.getVolumeLevel());

      @Override
      public StateFlow<Float> getLevel() {
         return this.level;
      }

      @Override
      public void set(float level) {
         DesktopPlayerHost.INSTANCE.getOnVolumeChange().invoke(RangesKt.coerceIn(level, 0.0F, 1.0F));
      }

      @Override
      public void refresh() {
      }
   };
   @NotNull
   private static volatile List<String> listed = CollectionsKt.emptyList();
   @NotNull
   private static final MutableStateFlow<DesktopAudioPipeline> pipeline = StateFlowKt.MutableStateFlow(
      new DesktopAudioPipeline(null, null, null, null, null, null, null, null, null, 0, false, false, 4095, null)
   );
   @NotNull
   private static final StateFlow<OutputFormatUi> outputFormat;
   @NotNull
   private static final StateFlow<PartyUi> party;
   @NotNull
   private static final MutableStateFlow<String> messages = StateFlowKt.MutableStateFlow(null);
   @Nullable
   private static volatile Function3<? super Function0<Unit>, ? super Composer, ? super Integer, Unit> pipelineDialog;
   public static final int $stable = 8;

   private DesktopPlayerHost() {
   }

   @NotNull
   public DesktopPlayerSettings getSettings() {
      return settings;
   }

   @Nullable
   @Override
   public CanvasArtwork cachedCanvas(@NotNull Song song) {
      Intrinsics.checkNotNullParameter(song, "song");
      DesktopCanvasArtwork var10000 = DesktopCanvasClient.INSTANCE.cached(song);
      return var10000 != null ? DesktopCanvasVideoKt.toShared(var10000) : null;
   }

   @Nullable
   @Override
   public Object canvasFor(@NotNull final Song song, @NotNull Continuation<? super CanvasArtwork> $completion) {
      Continuation $continuation;
      label25: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label25;
            }
         }

         $continuation = new ContinuationImpl($completion) {
            Object L$0;
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return DesktopPlayerHost.this.canvasFor(null, this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            CoroutineContext var7 = Dispatchers.getIO();
            Function2 var10001 = (Function2)(new Function2<CoroutineScope, Continuation<? super DesktopCanvasArtwork>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  Object var10000;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        var10000 = DesktopCanvasClient.INSTANCE;
                        Song var10001 = song;
                        Continuation var10002 = this;
                        this.label = 1;
                        var10000 = (DesktopCanvasClient)var10000.lookup(var10001, var10002);
                        if (var10000 == var2) {
                           return var2;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure($result);
                        var10000 = (DesktopCanvasClient)$result;
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  return var10000;
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                  return new <anonymous constructor>($completionx);
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super DesktopCanvasArtwork> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            });
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(song);
            $continuation.label = 1;
            var10000 = BuildersKt.withContext(var7, var10001, $continuation);
            if (var10000 == var5) {
               return var5;
            }
            break;
         case 1:
            song = (Song)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return (DesktopCanvasArtwork)var10000 != null ? DesktopCanvasVideoKt.toShared((DesktopCanvasArtwork)var10000) : null;
   }

   @FunctionKeyMeta(key = 849052769, startOffset = 2745, endOffset = 2840)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @Override
   public void CanvasVideo(@NotNull CanvasVideoSpec spec, @NotNull Modifier modifier, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(spec, "spec");
      Intrinsics.checkNotNullParameter(modifier, "modifier");
      $composer = $composer.startRestartGroup(849052769);
      ComposerKt.sourceInformation($composer, "C(CanvasVideo)N(spec,modifier)61@2806L34:DesktopPlayerHost.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= (($changed & 8) == 0 ? $composer.changed(spec) : $composer.changedInstance(spec)) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(modifier) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(849052769, $dirty, -1, "com.music.bitchord.desktop.DesktopPlayerHost.CanvasVideo (DesktopPlayerHost.kt:61)");
         }

         DesktopCanvasVideoKt.DesktopCanvasVideo(spec, modifier, $composer, CanvasVideoSpec.$stable | 14 & $dirty | 112 & $dirty);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(DesktopPlayerHost::CanvasVideo$lambda$0);
      }
   }

   @FunctionKeyMeta(key = -377286979, startOffset = 2959, endOffset = 3030)
   @Composable
   @Nullable
   @Override
   public String rememberRemoteArtworkUrl(@Nullable Song song, @Nullable Composer $composer, int $changed) {
      $composer.startReplaceGroup(-377286979);
      ComposerKt.sourceInformation($composer, "C(rememberRemoteArtworkUrl)N(song):DesktopPlayerHost.kt#crriy5");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-377286979, $changed, -1, "com.music.bitchord.desktop.DesktopPlayerHost.rememberRemoteArtworkUrl (DesktopPlayerHost.kt:65)");
      }

      String var4 = song != null ? song.getThumbnailUrl() : null;
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      $composer.endReplaceGroup();
      return var4;
   }

   @NotNull
   public final MutableStateFlow<Float> getVolumeLevel() {
      return volumeLevel;
   }

   @NotNull
   public final Function1<Float, Unit> getOnVolumeChange() {
      return onVolumeChange;
   }

   public final void setOnVolumeChange(@NotNull Function1<? super Float, Unit> var1) {
      Intrinsics.checkNotNullParameter(var1/* $VF was: <set-?> */, "<set-?>");
      onVolumeChange = var1/* $VF was: <set-?> */;
   }

   @NotNull
   @Override
   public SystemVolume getVolume() {
      return volume;
   }

   @FunctionKeyMeta(key = -1514455712, startOffset = 3745, endOffset = 4695)
   @Composable
   @NotNull
   @Override
   public List<AudioOutputDevice> rememberAudioOutputs(@Nullable Composer $composer, int $changed) {
      $composer.startReplaceGroup(-1514455712);
      ComposerKt.sourceInformation($composer, "C(rememberAudioOutputs)86@3852L16,87@3920L16,88@3959L53,89@4028L661:DesktopPlayerHost.kt#crriy5");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1514455712, $changed, -1, "com.music.bitchord.desktop.DesktopPlayerHost.rememberAudioOutputs (DesktopPlayerHost.kt:85)");
      }

      State selected$delegate = SnapshotStateKt.collectAsState(DesktopAudioDevices.INSTANCE.getSelected(), null, $composer, 0, 1);
      State changes$delegate = SnapshotStateKt.collectAsState(DesktopAudioDevices.INSTANCE.getChanges(), null, $composer, 0, 1);
      int var6 = rememberAudioOutputs$lambda$1(changes$delegate);
      ComposerKt.sourceInformationMarkerStart($composer, 601981013, "CC(remember):DesktopPlayerHost.kt#9igjgp");
      Composer $this$cache$iv = $composer;
      boolean invalid$iv = $composer.changed(var6);
      int $i$f$cache = 0;
      Object it$iv = $this$cache$iv.rememberedValue();
      int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var10000;
      if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
         var10000 = it$iv;
      } else {
         int var13/* $VF was: $i$a$-cache-DesktopPlayerHost$rememberAudioOutputs$devices$1 */ = 0;
         Object value$iv = DesktopAudioDevices.INSTANCE.available();
         $this$cache$iv.updateRememberedValue(value$iv);
         var10000 = value$iv;
      }

      List var7 = (List)var10000;
      ComposerKt.sourceInformationMarkerEnd($composer);
      List devices = var7;
      String var39 = rememberAudioOutputs$lambda$0(selected$delegate);
      ComposerKt.sourceInformationMarkerStart($composer, 601983829, "CC(remember):DesktopPlayerHost.kt#9igjgp");
      Composer var41 = $composer;
      boolean invalid$ivx = $composer.changed(var39) | $composer.changed(devices);
      it$iv = 0;
      var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var41.rememberedValue();
      int var46/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
      if (!invalid$ivx && var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
         var10000 = var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
      } else {
         int var14/* $VF was: $i$a$-cache-DesktopPlayerHost$rememberAudioOutputs$1 */ = 0;
         Collection var57 = CollectionsKt.listOf("");
         Iterable $this$mapIndexed$iv = devices;
         Collection var16 = var57;
         int $i$f$map = 0;
         Iterable $this$mapIndexedTo$iv$iv = $this$mapIndexed$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
         int $i$f$mapTo = 0;

         for (Object item$iv$iv : $this$mapIndexedTo$iv$iv) {
            DesktopAudioDevice item$iv$ivx = (DesktopAudioDevice)item$iv$iv;
            Collection var24 = destination$iv$iv;
            int var25/* $VF was: $i$a$-map-DesktopPlayerHost$rememberAudioOutputs$1$ids$1 */ = 0;
            var24.add(item$iv$ivx.getId());
         }

         List ids = CollectionsKt.plus(var16, (Iterable & List)destination$iv$iv);
         listed = ids;
         $this$mapIndexed$iv = ids;
         $i$f$map = 0;
         $this$mapIndexedTo$iv$iv = $this$mapIndexed$iv;
         destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
         $i$f$mapTo = 0;
         int index$iv$iv = 0;

         for (Object item$iv$iv : $this$mapIndexedTo$iv$iv) {
            int var56 = index$iv$iv++;
            if (var56 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            String id = (String)item$iv$iv;
            int index = var56;
            var16 = destination$iv$iv;
            int var29/* $VF was: $i$a$-mapIndexed-DesktopPlayerHost$rememberAudioOutputs$1$1 */ = 0;
            String var58;
            if (Intrinsics.areEqual(id, "")) {
               var58 = DesktopStrings.INSTANCE.get("d_system_default", "System default");
            } else {
               Iterable $this$first$iv = devices;
               int $i$f$first = 0;
               Iterator var32 = $this$first$iv.iterator();

               Object element$iv;
               DesktopAudioDevice it;
               do {
                  if (!var32.hasNext()) {
                     throw new NoSuchElementException("Collection contains no element matching the predicate.");
                  }

                  element$iv = var32.next();
                  it = (DesktopAudioDevice)element$iv;
                  int var35/* $VF was: $i$a$-first-DesktopPlayerHost$rememberAudioOutputs$1$1$name$1 */ = 0;
               } while (!Intrinsics.areEqual(it.getId(), id));

               var58 = ((DesktopAudioDevice)element$iv).getName();
            }

            String name = var58;
            var16.add(
               new AudioOutputDevice(
                  index, name, DesktopPlayerHostKt.access$kindOf(name), Intrinsics.areEqual(id, rememberAudioOutputs$lambda$0(selected$delegate))
               )
            );
         }

         Object value$iv = (List)destination$iv$iv;
         var41.updateRememberedValue(value$iv);
         var10000 = value$iv;
      }

      List var40 = (List)var10000;
      ComposerKt.sourceInformationMarkerEnd($composer);
      List var38 = var40;
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      $composer.endReplaceGroup();
      return var38;
   }

   @FunctionKeyMeta(key = 685222765, startOffset = 4726, endOffset = 4791)
   @Composable
   @NotNull
   @Override
   public Function0<Unit> rememberOutputPicker(@NotNull Function0<Unit> onOpen, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(onOpen, "onOpen");
      $composer.startReplaceGroup(685222765);
      ComposerKt.sourceInformation($composer, "C(rememberOutputPicker)N(onOpen):DesktopPlayerHost.kt#crriy5");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(685222765, $changed, -1, "com.music.bitchord.desktop.DesktopPlayerHost.rememberOutputPicker (DesktopPlayerHost.kt:109)");
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      $composer.endReplaceGroup();
      return onOpen;
   }

   @Override
   public void selectAudioOutput(@Nullable Integer id) {
      String var10000;
      label11: {
         if (id != null) {
            int it = id.intValue();
            int var4/* $VF was: $i$a$-let-DesktopPlayerHost$selectAudioOutput$device$1 */ = 0;
            var10000 = CollectionsKt.getOrNull(listed, it);
            if (var10000 != null) {
               break label11;
            }
         }

         var10000 = "";
      }

      String device = var10000;
      DesktopAudioDevices.INSTANCE.select(device);
   }

   @NotNull
   public final MutableStateFlow<DesktopAudioPipeline> getPipeline() {
      return pipeline;
   }

   @NotNull
   @Override
   public StateFlow<OutputFormatUi> getOutputFormat() {
      return outputFormat;
   }

   @NotNull
   @Override
   public StateFlow<PartyUi> getParty() {
      return party;
   }

   @Nullable
   @Override
   public Object translateLyrics(
      @NotNull String trackId,
      @NotNull List<LyricLine> lines,
      @NotNull String targetLanguageTag,
      @NotNull Continuation<? super LyricsTranslationResult> $completion
   ) {
      Continuation $continuation;
      label32: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label32;
            }
         }

         $continuation = new ContinuationImpl($completion) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return DesktopPlayerHost.this.translateLyrics(null, null, null, this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            LyricsTranslation var12 = LyricsTranslation.INSTANCE;
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(trackId);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(lines);
            $continuation.L$2 = SpillingKt.nullOutSpilledVariable(targetLanguageTag);
            $continuation.label = 1;
            var10000 = var12.translate(trackId, lines, targetLanguageTag, $continuation);
            if (var10000 == var8) {
               return var8;
            }
            break;
         case 1:
            targetLanguageTag = (String)$continuation.L$2;
            lines = (List)$continuation.L$1;
            trackId = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Result result = (Result)var10000;
      LyricsTranslationResult var13;
      if (result instanceof Translated) {
         var13 = new com.music.bitchord.ui.player.LyricsTranslationResult.Translated(((Translated)result).getLines());
      } else if (result instanceof SameLanguage) {
         var13 = new com.music.bitchord.ui.player.LyricsTranslationResult.SameLanguage(((SameLanguage)result).getLanguage());
      } else {
         if (!Intrinsics.areEqual(result, Unavailable.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
         }

         var13 = com.music.bitchord.ui.player.LyricsTranslationResult.Unavailable.INSTANCE;
      }

      return var13;
   }

   @Nullable
   @Override
   public Object romanizeLyrics(
      @NotNull String trackId,
      @NotNull List<LyricLine> lines,
      @NotNull String targetLanguageTag,
      @NotNull Continuation<? super LyricsRomanizationResult> $completion
   ) {
      Continuation $continuation;
      label32: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label32;
            }
         }

         $continuation = new ContinuationImpl($completion) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return DesktopPlayerHost.this.romanizeLyrics(null, null, null, this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            LyricsTranslation var12 = LyricsTranslation.INSTANCE;
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(trackId);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(lines);
            $continuation.L$2 = SpillingKt.nullOutSpilledVariable(targetLanguageTag);
            $continuation.label = 1;
            var10000 = var12.romanize(trackId, lines, targetLanguageTag, $continuation);
            if (var10000 == var8) {
               return var8;
            }
            break;
         case 1:
            targetLanguageTag = (String)$continuation.L$2;
            lines = (List)$continuation.L$1;
            trackId = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      RomanizationResult result = (RomanizationResult)var10000;
      LyricsRomanizationResult var13;
      if (result instanceof Romanized) {
         var13 = new com.music.bitchord.ui.player.LyricsRomanizationResult.Romanized(((Romanized)result).getLines());
      } else if (Intrinsics.areEqual(result, AlreadyRomanized.INSTANCE)) {
         var13 = com.music.bitchord.ui.player.LyricsRomanizationResult.AlreadyRomanized.INSTANCE;
      } else {
         if (!Intrinsics.areEqual(result, com.music.bitchord.data.lyrics.LyricsTranslation.RomanizationResult.Unavailable.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
         }

         var13 = com.music.bitchord.ui.player.LyricsRomanizationResult.Unavailable.INSTANCE;
      }

      return var13;
   }

   @NotNull
   public final MutableStateFlow<String> getMessages() {
      return messages;
   }

   @Override
   public void showMessage(@NotNull String message) {
      Intrinsics.checkNotNullParameter(message, "message");
      messages.setValue(message);
   }

   @Nullable
   public final Function3<Function0<Unit>, Composer, Integer, Unit> getPipelineDialog() {
      return (Function3<Function0<Unit>, Composer, Integer, Unit>)pipelineDialog;
   }

   public final void setPipelineDialog(@Nullable Function3<? super Function0<Unit>, ? super Composer, ? super Integer, Unit> var1) {
      pipelineDialog = var1/* $VF was: <set-?> */;
   }

   @FunctionKeyMeta(key = -534367416, startOffset = 7249, endOffset = 7387)
   @Composable
   @Override
   public void AudioPipelineDialog(
      @NotNull HazeState hazeState, boolean isPlaying, @NotNull Function0<Unit> onDismiss, @Nullable Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter(hazeState, "hazeState");
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(-534367416);
      ComposerKt.sourceInformation($composer, "C(AudioPipelineDialog)N(hazeState,isPlaying,onDismiss):DesktopPlayerHost.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(this) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1153) != 1152, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-534367416, $dirty, -1, "com.music.bitchord.desktop.DesktopPlayerHost.AudioPipelineDialog (DesktopPlayerHost.kt:169)");
         }

         Function3 var7 = pipelineDialog;
         if (var7 == null) {
            $composer.startReplaceGroup(2104190824);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(1868992441);
            ComposerKt.sourceInformation($composer, "170@7364L17");
            var7.invoke(onDismiss, $composer, 14 & $dirty >> 6);
            $composer.endReplaceGroup();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(DesktopPlayerHost::AudioPipelineDialog$lambda$0);
      }
   }

   private static final Unit CanvasVideo$lambda$0(
      DesktopPlayerHost $tmp0_rcvr, CanvasVideoSpec $spec, Modifier $modifier, int $$changed, Composer $composer, int $force
   ) {
      $tmp0_rcvr.CanvasVideo($spec, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit onVolumeChange$lambda$0(float it) {
      volumeLevel.setValue(it);
      return Unit.INSTANCE;
   }

   private static final String rememberAudioOutputs$lambda$0(State<String> $selected$delegate) {
      State $this$getValue$iv = $selected$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final int rememberAudioOutputs$lambda$1(State<Integer> $changes$delegate) {
      State $this$getValue$iv = $changes$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   private static final Unit AudioPipelineDialog$lambda$0(
      DesktopPlayerHost $tmp0_rcvr, HazeState $hazeState, boolean $isPlaying, Function0 $onDismiss, int $$changed, Composer $composer, int $force
   ) {
      $tmp0_rcvr.AudioPipelineDialog($hazeState, $isPlaying, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   static {
      Flow $this$map$iv = pipeline;
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      outputFormat = FlowKt.stateIn(
         new DesktopPlayerHost$special$$inlined$map$1($this$unsafeTransform$iv$iv),
         scope,
         SharingStarted.Companion.getEagerly(),
         new OutputFormatUi(null, false, 3, null)
      );
      $this$map$iv = DesktopListenTogether.INSTANCE.getState();
      $i$f$map = 0;
      $this$unsafeTransform$iv$iv = $this$map$iv;
      $i$f$unsafeTransform = 0;
      $i$f$unsafeFlow = 0;
      party = FlowKt.stateIn(
         new DesktopPlayerHost$special$$inlined$map$2($this$unsafeTransform$iv$iv),
         scope,
         SharingStarted.Companion.getEagerly(),
         new PartyUi(false, false, null, null, null, 31, null)
      );
   }
}
