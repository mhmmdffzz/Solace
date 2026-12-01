package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0016J\u0006\u0010\u001a\u001a\u00020\u0016J\u0006\u0010\u001b\u001a\u00020\u0016J\u000e\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0014J\u0006\u0010\u001e\u001a\u00020\u0016J\b\u0010\u001f\u001a\u00020\u0016H\u0002J\u0018\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020$H\u0002R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopRadioPlayer;",
         "",
         "<init>",
         "()V",
         "lock",
         "mutableState",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/music/bitchord/desktop/DesktopRadioPlaybackState;",
         "state",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getState",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "executor",
         "Ljava/util/concurrent/ExecutorService;",
         "kotlin.jvm.PlatformType",
         "current",
         "Lcom/music/bitchord/desktop/DesktopRadioPlayer$Session;",
         "released",
         "",
         "gain",
         "",
         "start",
         "",
         "station",
         "Lcom/music/bitchord/desktop/DesktopRadioStation;",
         "play",
         "pause",
         "stop",
         "setVolume",
         "volume",
         "release",
         "cancelLocked",
         "runSession",
         "session",
         "scale",
         "bytes",
         "",
         "Session",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopRadioPlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopRadioPlayer.kt\ncom/music/bitchord/desktop/DesktopRadioPlayer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"
)
public final class DesktopRadioPlayer {
   @NotNull
   private final Object lock = new Object();
   @NotNull
   private final MutableStateFlow<DesktopRadioPlaybackState> mutableState = StateFlowKt.MutableStateFlow(
      new DesktopRadioPlaybackState(null, false, false, null, 15, null)
   );
   @NotNull
   private final StateFlow<DesktopRadioPlaybackState> state = FlowKt.asStateFlow(this.mutableState);
   private final ExecutorService executor = Executors.newSingleThreadExecutor(DesktopRadioPlayer::executor$lambda$0);
   @Nullable
   private DesktopRadioPlayer.Session current;
   private boolean released;
   private volatile float gain = 1.0F;
   public static final int $stable = 8;

   @NotNull
   public final StateFlow<DesktopRadioPlaybackState> getState() {
      return this.state;
   }

   // $VF: Extended synchronized range to monitorexit
   public final void start(@NotNull DesktopRadioStation station) {
      Intrinsics.checkNotNullParameter(station, "station");
      synchronized (this.lock) {
         int var3/* $VF was: $i$a$-synchronized-DesktopRadioPlayer$start$1 */ = 0;
         if (!this.released) {
            this.cancelLocked();
            DesktopRadioPlayer.Session session = new DesktopRadioPlayer.Session();
            this.current = session;
            this.mutableState.setValue(new DesktopRadioPlaybackState(station, false, true, null, 10, null));
            this.executor.execute(DesktopRadioPlayer::start$lambda$0$0);
         }

         Unit var6 = Unit.INSTANCE;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final void play() {
      synchronized (this.lock) {
         int var2/* $VF was: $i$a$-synchronized-DesktopRadioPlayer$play$1 */ = 0;
         if (!this.released && this.current == null) {
            DesktopRadioStation var10000 = this.mutableState.getValue().getStation();
            if (var10000 != null) {
               DesktopRadioStation it = var10000;
               int var4/* $VF was: $i$a$-let-DesktopRadioPlayer$play$1$1 */ = 0;
               this.start(it);
            }
         }

         Unit var6 = Unit.INSTANCE;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final void pause() {
      synchronized (this.lock) {
         int var2/* $VF was: $i$a$-synchronized-DesktopRadioPlayer$pause$1 */ = 0;
         this.cancelLocked();
         this.mutableState.setValue(DesktopRadioPlaybackState.copy$default(this.mutableState.getValue(), null, false, false, null, 1, null));
         Unit var5 = Unit.INSTANCE;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final void stop() {
      synchronized (this.lock) {
         int var2/* $VF was: $i$a$-synchronized-DesktopRadioPlayer$stop$1 */ = 0;
         this.cancelLocked();
         this.mutableState.setValue(new DesktopRadioPlaybackState(null, false, false, null, 15, null));
         Unit var5 = Unit.INSTANCE;
      }
   }

   public final void setVolume(float volume) {
      this.gain = Float.isNaN(volume) ? 0.0F : RangesKt.coerceIn(volume, 0.0F, 1.0F);
   }

   // $VF: Extended synchronized range to monitorexit
   public final void release() {
      synchronized (this.lock) {
         int var2/* $VF was: $i$a$-synchronized-DesktopRadioPlayer$release$1 */ = 0;
         this.released = true;
         this.cancelLocked();
         this.mutableState.setValue(new DesktopRadioPlaybackState(null, false, false, null, 15, null));
         this.executor.shutdown();
         Unit var5 = Unit.INSTANCE;
      }
   }

   private final void cancelLocked() {
      if (this.current != null) {
         DesktopRadioPlayer.Session it = this.current;
         int var2/* $VF was: $i$a$-let-DesktopRadioPlayer$cancelLocked$1 */ = 0;
         it.setCancelled(true);
         DesktopRadioPlayer var3 = this;

         DesktopRadioPlayer $this$cancelLocked_u24lambda_u240_u240;
         try {
            $this$cancelLocked_u24lambda_u240_u240 = var3;
            int var5/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$cancelLocked$1$1 */ = 0;
            SourceDataLine var10000 = it.getLine();
            Unit var8;
            if (var10000 != null) {
               var10000.close();
               var8 = Unit.INSTANCE;
            } else {
               var8 = null;
            }

            $this$cancelLocked_u24lambda_u240_u240 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(var8);
         } catch (Throwable var6) {
            $this$cancelLocked_u24lambda_u240_u240 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var6));
         }

         Result.box_impl/* $VF was: box-impl */($this$cancelLocked_u24lambda_u240_u240);
      }

      this.current = null;
   }

   // $VF: Extended synchronized range to monitorexit
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private final void runSession(DesktopRadioPlayer.Session session, DesktopRadioStation station) {
      if (!session.getCancelled()) {
         DesktopAudioDecoder decoder = new DesktopAudioDecoder();
         Object line = null;
         Object failure = null;
         boolean var64 = false /* VF: Semaphore variable */;

         label2068: {
            label2069: {
               label2070: {
                  label2071: {
                     label2072: {
                        label2073: {
                           label2074: {
                              label2075: {
                                 label2076: {
                                    label2077: {
                                       label2078: {
                                          label2079: {
                                             label2080: {
                                                try {
                                                   SourceDataLine output;
                                                   label2106: {
                                                      var64 = true;
                                                      if (session.getCancelled()) {
                                                         var64 = false;
                                                         break label2070;
                                                      }

                                                      Object opened = DesktopRadioClient.INSTANCE
                                                         .resolveStream_IoAF18A/* $VF was: resolveStream-IoAF18A */(station);
                                                      ResultKt.throwOnFailure(opened);
                                                      DesktopStream stream = (DesktopStream)opened;
                                                      if (session.getCancelled()) {
                                                         var64 = false;
                                                         break label2071;
                                                      }

                                                      opened = DesktopAudioDecoder.open_yxL6bBk$default/* $VF was: open-yxL6bBk$default */(
                                                         decoder,
                                                         stream.getUrl(),
                                                         null,
                                                         new DesktopPcmFormat(44100, 2, 2, false, 8, null),
                                                         false,
                                                         stream.getTransport(),
                                                         10,
                                                         null
                                                      );
                                                      if (session.getCancelled()) {
                                                         var64 = false;
                                                         break label2072;
                                                      }

                                                      DesktopPcmFormat pcm = (DesktopPcmFormat)opened;
                                                      ResultKt.throwOnFailure(pcm);
                                                      pcm = decoder.getOutputFormat();
                                                      AudioFormat format = new AudioFormat(pcm.getSampleRate(), 16, pcm.getChannels(), true, false);
                                                      if (session.getCancelled()) {
                                                         var64 = false;
                                                         break label2073;
                                                      }

                                                      output = AudioSystem.getSourceDataLine(format);
                                                      line = output;
                                                      if (session.getCancelled()) {
                                                         var64 = false;
                                                         break label2074;
                                                      }

                                                      output.open(format);
                                                      if (session.getCancelled()) {
                                                         var64 = false;
                                                         break label2075;
                                                      }

                                                      Object var303 = $this$runSession_u24lambda_u244.lock;
                                                      synchronized (var303) {
                                                         int var13/* $VF was: $i$a$-synchronized-DesktopRadioPlayer$runSession$1 */ = 0;
                                                         if (!session.getCancelled() && $this$runSession_u24lambda_u244.current == session) {
                                                            session.setLine(output);
                                                            output.start();
                                                            Unit var350 = Unit.INSTANCE;
                                                            break label2106;
                                                         }
                                                      }

                                                      var64 = false;
                                                      break label2069;
                                                   }

                                                   if (session.getCancelled()) {
                                                      var64 = false;
                                                      break label2076;
                                                   }

                                                   while (!session.getCancelled()) {
                                                      byte[] bytes = decoder.read();
                                                      if (session.getCancelled()) {
                                                         var64 = false;
                                                         break label2077;
                                                      }

                                                      if (bytes == null) {
                                                         throw new IllegalStateException("The live stream disconnected. Press Play to reconnect.".toString());
                                                      }

                                                      if (bytes.length != 0) {
                                                         label2084: {
                                                            $this$runSession_u24lambda_u244.scale(bytes);
                                                            int var322 = (int)$this$runSession_u24lambda_u244.lock;
                                                            synchronized (var322) {
                                                               int var381/* $VF was: $i$a$-synchronized-DesktopRadioPlayer$runSession$2 */ = 0;
                                                               if (session.getCancelled() || $this$runSession_u24lambda_u244.current != session) {
                                                                  break label2084;
                                                               }

                                                               if ($this$runSession_u24lambda_u244.mutableState.getValue().isLoading()) {
                                                                  $this$runSession_u24lambda_u244.mutableState
                                                                     .setValue(
                                                                        DesktopRadioPlaybackState.copy$default(
                                                                           $this$runSession_u24lambda_u244.mutableState.getValue(),
                                                                           null,
                                                                           true,
                                                                           false,
                                                                           null,
                                                                           9,
                                                                           null
                                                                        )
                                                                     );
                                                               }

                                                               Unit var382 = Unit.INSTANCE;
                                                            }

                                                            var322 = 0;

                                                            while (var322 < bytes.length) {
                                                               if (session.getCancelled()) {
                                                                  var64 = false;
                                                                  break label2078;
                                                               }

                                                               int written = output.write(bytes, var322, bytes.length - var322);
                                                               if (session.getCancelled()) {
                                                                  var64 = false;
                                                                  break label2079;
                                                               }

                                                               boolean var383 = written > 0 && written <= bytes.length - var322;
                                                               if (!var383) {
                                                                  int var414/* $VF was: $i$a$-check-DesktopRadioPlayer$runSession$3 */ = 0;
                                                                  String var415 = "Radio audio output stopped";
                                                                  throw new IllegalStateException(var415.toString());
                                                               }

                                                               var322 += written;
                                                            }
                                                            continue;
                                                         }

                                                         var64 = false;
                                                         break label2068;
                                                      }
                                                   }

                                                   var64 = false;
                                                } catch (Throwable error) {
                                                   String var213 = error.getMessage();
                                                   String var504 = var213;
                                                   if (var213 == null) {
                                                      var504 = "Radio playback failed";
                                                   }

                                                   failure = var504;
                                                   var64 = false;
                                                   break label2080;
                                                } finally {
                                                   if (var64) {
                                                      try {
                                                         int var9/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */ = 0;
                                                         SourceDataLine var10000 = (SourceDataLine)line;
                                                         Unit var501;
                                                         if ((SourceDataLine)line != null) {
                                                            var10000.close();
                                                            var501 = Unit.INSTANCE;
                                                         } else {
                                                            var501 = null;
                                                         }

                                                         Object var233 = Result.constructor_impl/* $VF was: constructor-impl */(var501);
                                                      } catch (Throwable var152) {
                                                         Object $this$runSession_u24lambda_u243 = Result.constructor_impl/* $VF was: constructor-impl */(
                                                            ResultKt.createFailure(var152)
                                                         );
                                                      }

                                                      Object var260;
                                                      try {
                                                         int var10/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$closed$1 */ = 0;
                                                         decoder.close();
                                                         var260 = Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
                                                      } catch (Throwable var151) {
                                                         var260 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var151));
                                                      }

                                                      Object closed = var260;
                                                      Throwable var234 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(closed);
                                                      String var503;
                                                      if (var234 != null) {
                                                         var260 = var234;
                                                         Throwable it = (Throwable)var260;
                                                         int var11/* $VF was: $i$a$-let-DesktopRadioPlayer$runSession$5 */ = 0;
                                                         var503 = it.getMessage();
                                                         if (var503 == null) {
                                                            var503 = "Radio cleanup failed";
                                                         }

                                                         String var20 = var503;
                                                         var503 = var20;
                                                      } else {
                                                         var503 = null;
                                                      }

                                                      failure = var503;
                                                      var234 = (Throwable)this.lock;
                                                      synchronized (var234) {
                                                         int var287/* $VF was: $i$a$-synchronized-DesktopRadioPlayer$runSession$6 */ = 0;
                                                         if (!session.getCancelled() && this.current == session) {
                                                            this.current = null;
                                                            this.mutableState
                                                               .setValue(
                                                                  DesktopRadioPlaybackState.copy$default(
                                                                     this.mutableState.getValue(), null, false, false, (String)failure, 1, null
                                                                  )
                                                               );
                                                         }

                                                         Unit var288 = Unit.INSTANCE;
                                                      }
                                                   }
                                                }

                                                DesktopRadioPlayer var209 = this;

                                                try {
                                                   DesktopRadioPlayer $this$runSession_u24lambda_u243 = var209;
                                                   int var242/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */ = 0;
                                                   Unit var522;
                                                   if (line != null) {
                                                      line.close();
                                                      var522 = Unit.INSTANCE;
                                                   } else {
                                                      var522 = null;
                                                   }

                                                   $this$runSession_u24lambda_u243 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(
                                                      var522
                                                   );
                                                } catch (Throwable var176) {
                                                   Object var219 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var176));
                                                }

                                                DesktopRadioPlayer var222 = this;

                                                DesktopRadioPlayer $this$runSession_u24lambda_u244;
                                                try {
                                                   $this$runSession_u24lambda_u244 = var222;
                                                   int var267/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$closed$1 */ = 0;
                                                   decoder.close();
                                                   $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(
                                                      Unit.INSTANCE
                                                   );
                                                } catch (Throwable var175) {
                                                   $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(
                                                      ResultKt.createFailure(var175)
                                                   );
                                                }

                                                Object closed = $this$runSession_u24lambda_u244;
                                                Throwable var223 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(closed);
                                                String var524;
                                                if (var223 != null) {
                                                   $this$runSession_u24lambda_u244 = var223;
                                                   Throwable it = $this$runSession_u24lambda_u244;
                                                   int var290/* $VF was: $i$a$-let-DesktopRadioPlayer$runSession$5 */ = 0;
                                                   var524 = it.getMessage();
                                                   if (var524 == null) {
                                                      var524 = "Radio cleanup failed";
                                                   }

                                                   String var478 = var524;
                                                   var524 = var478;
                                                } else {
                                                   var524 = null;
                                                }

                                                failure = var524;
                                                Object var224 = this.lock;
                                                synchronized (var224) {
                                                   int var269/* $VF was: $i$a$-synchronized-DesktopRadioPlayer$runSession$6 */ = 0;
                                                   if (!session.getCancelled() && this.current == session) {
                                                      this.current = null;
                                                      this.mutableState
                                                         .setValue(
                                                            DesktopRadioPlaybackState.copy$default(
                                                               this.mutableState.getValue(), null, false, false, (String)failure, 1, null
                                                            )
                                                         );
                                                   }

                                                   Unit var270 = Unit.INSTANCE;
                                                   return;
                                                }
                                             }

                                             try {
                                                int var236/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */ = 0;
                                                SourceDataLine var505 = (SourceDataLine)line;
                                                Unit var506;
                                                if ((SourceDataLine)line != null) {
                                                   var505.close();
                                                   var506 = Unit.INSTANCE;
                                                } else {
                                                   var506 = null;
                                                }

                                                Object var215 = Result.constructor_impl/* $VF was: constructor-impl */(var506);
                                             } catch (Throwable var174) {
                                                Object var214 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var174));
                                             }

                                             try {
                                                int var263/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$closed$1 */ = 0;
                                                decoder.close();
                                                Object closed = Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
                                             } catch (Throwable var173) {
                                                Object closed = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var173));
                                             }

                                             Object var216 = this.lock;
                                             synchronized (var216) {
                                                int var264/* $VF was: $i$a$-synchronized-DesktopRadioPlayer$runSession$6 */ = 0;
                                                if (!session.getCancelled() && this.current == session) {
                                                   this.current = null;
                                                   this.mutableState
                                                      .setValue(
                                                         DesktopRadioPlaybackState.copy$default(
                                                            this.mutableState.getValue(), null, false, false, (String)failure, 1, null
                                                         )
                                                      );
                                                }

                                                Unit var265 = Unit.INSTANCE;
                                                return;
                                             }
                                          }

                                          DesktopRadioPlayer var384 = this;

                                          try {
                                             DesktopRadioPlayer $this$runSession_u24lambda_u243 = var384;
                                             int var440/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */ = 0;
                                             Unit var510;
                                             if (line != null) {
                                                line.close();
                                                var510 = Unit.INSTANCE;
                                             } else {
                                                var510 = null;
                                             }

                                             $this$runSession_u24lambda_u243 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(
                                                var510
                                             );
                                          } catch (Throwable var172) {
                                             Object var416 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var172));
                                          }

                                          DesktopRadioPlayer var419 = this;

                                          DesktopRadioPlayer $this$runSession_u24lambda_u244;
                                          try {
                                             $this$runSession_u24lambda_u244 = var419;
                                             int var458/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$closed$1 */ = 0;
                                             decoder.close();
                                             $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(
                                                Unit.INSTANCE
                                             );
                                          } catch (Throwable var171) {
                                             $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(
                                                ResultKt.createFailure(var171)
                                             );
                                          }

                                          Object closed = $this$runSession_u24lambda_u244;
                                          Throwable var420 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(closed);
                                          String var512;
                                          if (var420 != null) {
                                             $this$runSession_u24lambda_u244 = var420;
                                             Throwable it = $this$runSession_u24lambda_u244;
                                             int var468/* $VF was: $i$a$-let-DesktopRadioPlayer$runSession$5 */ = 0;
                                             var512 = it.getMessage();
                                             if (var512 == null) {
                                                var512 = "Radio cleanup failed";
                                             }

                                             String var474 = var512;
                                             var512 = var474;
                                          } else {
                                             var512 = null;
                                          }

                                          failure = var512;
                                          Object var421 = this.lock;
                                          synchronized (var421) {
                                             int var460/* $VF was: $i$a$-synchronized-DesktopRadioPlayer$runSession$6 */ = 0;
                                             if (!session.getCancelled() && this.current == session) {
                                                this.current = null;
                                                this.mutableState
                                                   .setValue(
                                                      DesktopRadioPlaybackState.copy$default(
                                                         this.mutableState.getValue(), null, false, false, (String)failure, 1, null
                                                      )
                                                   );
                                             }

                                             Unit var461 = Unit.INSTANCE;
                                          }

                                          return;
                                       }

                                       DesktopRadioPlayer var353 = this;

                                       try {
                                          DesktopRadioPlayer $this$runSession_u24lambda_u243 = var353;
                                          int var422/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */ = 0;
                                          Unit var513;
                                          if (line != null) {
                                             line.close();
                                             var513 = Unit.INSTANCE;
                                          } else {
                                             var513 = null;
                                          }

                                          $this$runSession_u24lambda_u243 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(var513);
                                       } catch (Throwable var170) {
                                          Object var386 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var170));
                                       }

                                       DesktopRadioPlayer var389 = this;

                                       DesktopRadioPlayer $this$runSession_u24lambda_u244;
                                       try {
                                          $this$runSession_u24lambda_u244 = var389;
                                          int var445/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$closed$1 */ = 0;
                                          decoder.close();
                                          $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(
                                             Unit.INSTANCE
                                          );
                                       } catch (Throwable var169) {
                                          $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(
                                             ResultKt.createFailure(var169)
                                          );
                                       }

                                       Object closed = $this$runSession_u24lambda_u244;
                                       Throwable var390 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(closed);
                                       String var515;
                                       if (var390 != null) {
                                          $this$runSession_u24lambda_u244 = var390;
                                          Throwable it = $this$runSession_u24lambda_u244;
                                          int var462/* $VF was: $i$a$-let-DesktopRadioPlayer$runSession$5 */ = 0;
                                          var515 = it.getMessage();
                                          if (var515 == null) {
                                             var515 = "Radio cleanup failed";
                                          }

                                          String var475 = var515;
                                          var515 = var475;
                                       } else {
                                          var515 = null;
                                       }

                                       failure = var515;
                                       Object var391 = this.lock;
                                       synchronized (var391) {
                                          int var447/* $VF was: $i$a$-synchronized-DesktopRadioPlayer$runSession$6 */ = 0;
                                          if (!session.getCancelled() && this.current == session) {
                                             this.current = null;
                                             this.mutableState
                                                .setValue(
                                                   DesktopRadioPlaybackState.copy$default(
                                                      this.mutableState.getValue(), null, false, false, (String)failure, 1, null
                                                   )
                                                );
                                          }

                                          Unit var448 = Unit.INSTANCE;
                                       }

                                       return;
                                    }

                                    DesktopRadioPlayer var324 = this;

                                    try {
                                       DesktopRadioPlayer $this$runSession_u24lambda_u243 = var324;
                                       int var392/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */ = 0;
                                       Unit var519;
                                       if (line != null) {
                                          line.close();
                                          var519 = Unit.INSTANCE;
                                       } else {
                                          var519 = null;
                                       }

                                       $this$runSession_u24lambda_u243 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(var519);
                                    } catch (Throwable var168) {
                                       Object var355 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var168));
                                    }

                                    DesktopRadioPlayer var358 = this;

                                    DesktopRadioPlayer $this$runSession_u24lambda_u244;
                                    try {
                                       $this$runSession_u24lambda_u244 = var358;
                                       int var429/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$closed$1 */ = 0;
                                       decoder.close();
                                       $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(
                                          Unit.INSTANCE
                                       );
                                    } catch (Throwable var167) {
                                       $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(
                                          ResultKt.createFailure(var167)
                                       );
                                    }

                                    Object closed = $this$runSession_u24lambda_u244;
                                    Throwable var359 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(closed);
                                    String var521;
                                    if (var359 != null) {
                                       $this$runSession_u24lambda_u244 = var359;
                                       Throwable it = $this$runSession_u24lambda_u244;
                                       int var454/* $VF was: $i$a$-let-DesktopRadioPlayer$runSession$5 */ = 0;
                                       var521 = it.getMessage();
                                       if (var521 == null) {
                                          var521 = "Radio cleanup failed";
                                       }

                                       String var477 = var521;
                                       var521 = var477;
                                    } else {
                                       var521 = null;
                                    }

                                    failure = var521;
                                    Object var360 = this.lock;
                                    synchronized (var360) {
                                       int var431/* $VF was: $i$a$-synchronized-DesktopRadioPlayer$runSession$6 */ = 0;
                                       if (!session.getCancelled() && this.current == session) {
                                          this.current = null;
                                          this.mutableState
                                             .setValue(
                                                DesktopRadioPlaybackState.copy$default(
                                                   this.mutableState.getValue(), null, false, false, (String)failure, 1, null
                                                )
                                             );
                                       }

                                       Unit var432 = Unit.INSTANCE;
                                    }

                                    return;
                                 }

                                 DesktopRadioPlayer var305 = this;

                                 try {
                                    DesktopRadioPlayer $this$runSession_u24lambda_u243 = var305;
                                    int var361/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */ = 0;
                                    Unit var525;
                                    if (line != null) {
                                       line.close();
                                       var525 = Unit.INSTANCE;
                                    } else {
                                       var525 = null;
                                    }

                                    $this$runSession_u24lambda_u243 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(var525);
                                 } catch (Throwable var166) {
                                    Object var326 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var166));
                                 }

                                 DesktopRadioPlayer var329 = this;

                                 DesktopRadioPlayer $this$runSession_u24lambda_u244;
                                 try {
                                    $this$runSession_u24lambda_u244 = var329;
                                    int var397/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$closed$1 */ = 0;
                                    decoder.close();
                                    $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
                                 } catch (Throwable var165) {
                                    $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(
                                       ResultKt.createFailure(var165)
                                    );
                                 }

                                 Object closed = $this$runSession_u24lambda_u244;
                                 Throwable var330 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(closed);
                                 String var527;
                                 if (var330 != null) {
                                    $this$runSession_u24lambda_u244 = var330;
                                    Throwable it = $this$runSession_u24lambda_u244;
                                    int var433/* $VF was: $i$a$-let-DesktopRadioPlayer$runSession$5 */ = 0;
                                    var527 = it.getMessage();
                                    if (var527 == null) {
                                       var527 = "Radio cleanup failed";
                                    }

                                    String var479 = var527;
                                    var527 = var479;
                                 } else {
                                    var527 = null;
                                 }

                                 failure = var527;
                                 Object var331 = this.lock;
                                 synchronized (var331) {
                                    int var399/* $VF was: $i$a$-synchronized-DesktopRadioPlayer$runSession$6 */ = 0;
                                    if (!session.getCancelled() && this.current == session) {
                                       this.current = null;
                                       this.mutableState
                                          .setValue(
                                             DesktopRadioPlaybackState.copy$default(this.mutableState.getValue(), null, false, false, (String)failure, 1, null)
                                          );
                                    }

                                    Unit var400 = Unit.INSTANCE;
                                 }

                                 return;
                              }

                              DesktopRadioPlayer var307 = this;

                              try {
                                 DesktopRadioPlayer $this$runSession_u24lambda_u243 = var307;
                                 int var366/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */ = 0;
                                 Unit var528;
                                 if (line != null) {
                                    line.close();
                                    var528 = Unit.INSTANCE;
                                 } else {
                                    var528 = null;
                                 }

                                 $this$runSession_u24lambda_u243 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(var528);
                              } catch (Throwable var164) {
                                 Object var332 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var164));
                              }

                              DesktopRadioPlayer var335 = this;

                              DesktopRadioPlayer $this$runSession_u24lambda_u244;
                              try {
                                 $this$runSession_u24lambda_u244 = var335;
                                 int var401/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$closed$1 */ = 0;
                                 decoder.close();
                                 $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
                              } catch (Throwable var163) {
                                 $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(
                                    ResultKt.createFailure(var163)
                                 );
                              }

                              Object closed = $this$runSession_u24lambda_u244;
                              Throwable var336 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(closed);
                              String var530;
                              if (var336 != null) {
                                 $this$runSession_u24lambda_u244 = var336;
                                 Throwable it = $this$runSession_u24lambda_u244;
                                 int var434/* $VF was: $i$a$-let-DesktopRadioPlayer$runSession$5 */ = 0;
                                 var530 = it.getMessage();
                                 if (var530 == null) {
                                    var530 = "Radio cleanup failed";
                                 }

                                 String var480 = var530;
                                 var530 = var480;
                              } else {
                                 var530 = null;
                              }

                              failure = var530;
                              Object var337 = this.lock;
                              synchronized (var337) {
                                 int var403/* $VF was: $i$a$-synchronized-DesktopRadioPlayer$runSession$6 */ = 0;
                                 if (!session.getCancelled() && this.current == session) {
                                    this.current = null;
                                    this.mutableState
                                       .setValue(
                                          DesktopRadioPlaybackState.copy$default(this.mutableState.getValue(), null, false, false, (String)failure, 1, null)
                                       );
                                 }

                                 Unit var404 = Unit.INSTANCE;
                              }

                              return;
                           }

                           DesktopRadioPlayer var309 = this;

                           try {
                              DesktopRadioPlayer $this$runSession_u24lambda_u243 = var309;
                              int var371/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */ = 0;
                              Unit var531;
                              if (line != null) {
                                 line.close();
                                 var531 = Unit.INSTANCE;
                              } else {
                                 var531 = null;
                              }

                              $this$runSession_u24lambda_u243 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(var531);
                           } catch (Throwable var162) {
                              Object var338 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var162));
                           }

                           DesktopRadioPlayer var341 = this;

                           DesktopRadioPlayer $this$runSession_u24lambda_u244;
                           try {
                              $this$runSession_u24lambda_u244 = var341;
                              int var405/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$closed$1 */ = 0;
                              decoder.close();
                              $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
                           } catch (Throwable var161) {
                              $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(
                                 ResultKt.createFailure(var161)
                              );
                           }

                           Object closed = $this$runSession_u24lambda_u244;
                           Throwable var342 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(closed);
                           String var533;
                           if (var342 != null) {
                              $this$runSession_u24lambda_u244 = var342;
                              Throwable it = $this$runSession_u24lambda_u244;
                              int var435/* $VF was: $i$a$-let-DesktopRadioPlayer$runSession$5 */ = 0;
                              var533 = it.getMessage();
                              if (var533 == null) {
                                 var533 = "Radio cleanup failed";
                              }

                              String var481 = var533;
                              var533 = var481;
                           } else {
                              var533 = null;
                           }

                           failure = var533;
                           Object var343 = this.lock;
                           synchronized (var343) {
                              int var407/* $VF was: $i$a$-synchronized-DesktopRadioPlayer$runSession$6 */ = 0;
                              if (!session.getCancelled() && this.current == session) {
                                 this.current = null;
                                 this.mutableState
                                    .setValue(
                                       DesktopRadioPlaybackState.copy$default(this.mutableState.getValue(), null, false, false, (String)failure, 1, null)
                                    );
                              }

                              Unit var408 = Unit.INSTANCE;
                           }

                           return;
                        }

                        DesktopRadioPlayer var291 = this;

                        try {
                           DesktopRadioPlayer $this$runSession_u24lambda_u243 = var291;
                           int var344/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */ = 0;
                           $this$runSession_u24lambda_u243 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(null);
                        } catch (Throwable var160) {
                           Object var311 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var160));
                        }

                        DesktopRadioPlayer var314 = this;

                        DesktopRadioPlayer $this$runSession_u24lambda_u244;
                        try {
                           $this$runSession_u24lambda_u244 = var314;
                           int var376/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$closed$1 */ = 0;
                           decoder.close();
                           $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
                        } catch (Throwable var159) {
                           $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(
                              ResultKt.createFailure(var159)
                           );
                        }

                        Object closed = $this$runSession_u24lambda_u244;
                        Throwable var315 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(closed);
                        String var535;
                        if (var315 != null) {
                           $this$runSession_u24lambda_u244 = var315;
                           Throwable it = $this$runSession_u24lambda_u244;
                           int var409/* $VF was: $i$a$-let-DesktopRadioPlayer$runSession$5 */ = 0;
                           var535 = it.getMessage();
                           if (var535 == null) {
                              var535 = "Radio cleanup failed";
                           }

                           String var482 = var535;
                           var535 = var482;
                        } else {
                           var535 = null;
                        }

                        failure = var535;
                        Object var316 = this.lock;
                        synchronized (var316) {
                           int var378/* $VF was: $i$a$-synchronized-DesktopRadioPlayer$runSession$6 */ = 0;
                           if (!session.getCancelled() && this.current == session) {
                              this.current = null;
                              this.mutableState
                                 .setValue(DesktopRadioPlaybackState.copy$default(this.mutableState.getValue(), null, false, false, (String)failure, 1, null));
                           }

                           Unit var379 = Unit.INSTANCE;
                        }

                        return;
                     }

                     DesktopRadioPlayer var247 = this;

                     try {
                        DesktopRadioPlayer $this$runSession_u24lambda_u243 = var247;
                        int var293/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */ = 0;
                        $this$runSession_u24lambda_u243 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(null);
                     } catch (Throwable var158) {
                        Object var271 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var158));
                     }

                     DesktopRadioPlayer var274 = this;

                     DesktopRadioPlayer $this$runSession_u24lambda_u244;
                     try {
                        $this$runSession_u24lambda_u244 = var274;
                        int var317/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$closed$1 */ = 0;
                        decoder.close();
                        $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
                     } catch (Throwable var157) {
                        $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(
                           ResultKt.createFailure(var157)
                        );
                     }

                     Object closed = $this$runSession_u24lambda_u244;
                     Throwable var275 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(closed);
                     String var537;
                     if (var275 != null) {
                        $this$runSession_u24lambda_u244 = var275;
                        Throwable it = $this$runSession_u24lambda_u244;
                        int var349/* $VF was: $i$a$-let-DesktopRadioPlayer$runSession$5 */ = 0;
                        var537 = it.getMessage();
                        if (var537 == null) {
                           var537 = "Radio cleanup failed";
                        }

                        String var483 = var537;
                        var537 = var483;
                     } else {
                        var537 = null;
                     }

                     failure = var537;
                     Object var276 = this.lock;
                     synchronized (var276) {
                        int var319/* $VF was: $i$a$-synchronized-DesktopRadioPlayer$runSession$6 */ = 0;
                        if (!session.getCancelled() && this.current == session) {
                           this.current = null;
                           this.mutableState
                              .setValue(DesktopRadioPlaybackState.copy$default(this.mutableState.getValue(), null, false, false, (String)failure, 1, null));
                        }

                        Unit var320 = Unit.INSTANCE;
                     }

                     return;
                  }

                  DesktopRadioPlayer var225 = this;

                  try {
                     DesktopRadioPlayer $this$runSession_u24lambda_u243 = var225;
                     int var277/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */ = 0;
                     $this$runSession_u24lambda_u243 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(null);
                  } catch (Throwable var156) {
                     Object var249 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var156));
                  }

                  DesktopRadioPlayer var252 = this;

                  DesktopRadioPlayer $this$runSession_u24lambda_u244;
                  try {
                     $this$runSession_u24lambda_u244 = var252;
                     int var298/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$closed$1 */ = 0;
                     decoder.close();
                     $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
                  } catch (Throwable var155) {
                     $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(
                        ResultKt.createFailure(var155)
                     );
                  }

                  Object closed = $this$runSession_u24lambda_u244;
                  Throwable var253 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(closed);
                  String var539;
                  if (var253 != null) {
                     $this$runSession_u24lambda_u244 = var253;
                     Throwable it = $this$runSession_u24lambda_u244;
                     int var321/* $VF was: $i$a$-let-DesktopRadioPlayer$runSession$5 */ = 0;
                     var539 = it.getMessage();
                     if (var539 == null) {
                        var539 = "Radio cleanup failed";
                     }

                     String var484 = var539;
                     var539 = var484;
                  } else {
                     var539 = null;
                  }

                  failure = var539;
                  Object var254 = this.lock;
                  synchronized (var254) {
                     int var300/* $VF was: $i$a$-synchronized-DesktopRadioPlayer$runSession$6 */ = 0;
                     if (!session.getCancelled() && this.current == session) {
                        this.current = null;
                        this.mutableState
                           .setValue(DesktopRadioPlaybackState.copy$default(this.mutableState.getValue(), null, false, false, (String)failure, 1, null));
                     }

                     Unit var301 = Unit.INSTANCE;
                  }

                  return;
               }

               DesktopRadioPlayer var211 = this;

               try {
                  DesktopRadioPlayer $this$runSession_u24lambda_u243 = var211;
                  int var255/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */ = 0;
                  $this$runSession_u24lambda_u243 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(null);
               } catch (Throwable var154) {
                  Object var227 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var154));
               }

               DesktopRadioPlayer var230 = this;

               DesktopRadioPlayer $this$runSession_u24lambda_u244;
               try {
                  $this$runSession_u24lambda_u244 = var230;
                  int var282/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$closed$1 */ = 0;
                  decoder.close();
                  $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
               } catch (Throwable var153) {
                  $this$runSession_u24lambda_u244 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var153));
               }

               Object closed = $this$runSession_u24lambda_u244;
               Throwable var231 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(closed);
               String var541;
               if (var231 != null) {
                  $this$runSession_u24lambda_u244 = var231;
                  Throwable it = $this$runSession_u24lambda_u244;
                  int var302/* $VF was: $i$a$-let-DesktopRadioPlayer$runSession$5 */ = 0;
                  var541 = it.getMessage();
                  if (var541 == null) {
                     var541 = "Radio cleanup failed";
                  }

                  String var485 = var541;
                  var541 = var485;
               } else {
                  var541 = null;
               }

               failure = var541;
               Object var232 = this.lock;
               synchronized (var232) {
                  int var284/* $VF was: $i$a$-synchronized-DesktopRadioPlayer$runSession$6 */ = 0;
                  if (!session.getCancelled() && this.current == session) {
                     this.current = null;
                     this.mutableState
                        .setValue(DesktopRadioPlaybackState.copy$default(this.mutableState.getValue(), null, false, false, (String)failure, 1, null));
                  }

                  Unit var285 = Unit.INSTANCE;
               }

               return;
            }

            DesktopRadioPlayer closed = this;
            DesktopRadioPlayer $this$runSession_u24lambda_u243 = closed;
            int var16/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */ = 0;
            Unit var507;
            if (line != null) {
               line.close();
               var507 = Unit.INSTANCE;
            } else {
               var507 = null;
            }

            $this$runSession_u24lambda_u243 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(var507);
            $this$runSession_u24lambda_u243 = this;
            DesktopRadioPlayer $this$runSession_u24lambda_u244 = $this$runSession_u24lambda_u243;
            int var17/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$closed$1 */ = 0;
            decoder.close();
            var16/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */ = (int)Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
            Object closedx = var16/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */;
            Throwable var412 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(closedx);
            String var509;
            if (var412 != null) {
               Throwable var438 = var412;
               Throwable it = var438;
               int var18/* $VF was: $i$a$-let-DesktopRadioPlayer$runSession$5 */ = 0;
               String var508 = it.getMessage();
               if (var508 == null) {
                  var508 = "Radio cleanup failed";
               }

               String var473 = var508;
               var509 = var473;
            } else {
               var509 = null;
            }

            failure = var509;
            $this$runSession_u24lambda_u243 = (DesktopRadioPlayer)this.lock;
            var16/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */ = (int)$this$runSession_u24lambda_u243;
            synchronized (var16/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */){} // $VF: monitorenter 
            var17/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$closed$1 */ = 0;
            if (!session.getCancelled() && this.current == session) {
               this.current = null;
               this.mutableState.setValue(DesktopRadioPlaybackState.copy$default(this.mutableState.getValue(), null, false, false, (String)failure, 1, null));
            }

            Unit var457 = Unit.INSTANCE;
            // $VF: monitorexit
            return;
         }

         DesktopRadioPlayer var427 = this;
         DesktopRadioPlayer $this$runSession_u24lambda_u243 = var427;
         int var463/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */ = 0;
         Unit var516;
         if (line != null) {
            line.close();
            var516 = Unit.INSTANCE;
         } else {
            var516 = null;
         }

         $this$runSession_u24lambda_u243 = (DesktopRadioPlayer)Result.constructor_impl/* $VF was: constructor-impl */(var516);
         $this$runSession_u24lambda_u243 = this;
         DesktopRadioPlayer $this$runSession_u24lambda_u244 = $this$runSession_u24lambda_u243;
         int var469/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$closed$1 */ = 0;
         decoder.close();
         var463/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */ = (int)Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
         Object closed = var463/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */;
         Throwable var452 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(closed);
         String var518;
         if (var452 != null) {
            Throwable var466 = var452;
            Throwable it = var466;
            int var19/* $VF was: $i$a$-let-DesktopRadioPlayer$runSession$5 */ = 0;
            String var517 = it.getMessage();
            if (var517 == null) {
               var517 = "Radio cleanup failed";
            }

            String var476 = var517;
            var518 = var476;
         } else {
            var518 = null;
         }

         failure = var518;
         $this$runSession_u24lambda_u243 = (DesktopRadioPlayer)this.lock;
         var463/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */ = (int)$this$runSession_u24lambda_u243;
         synchronized (var463/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$4 */){} // $VF: monitorenter 
         var469/* $VF was: $i$a$-runCatching-DesktopRadioPlayer$runSession$closed$1 */ = 0;
         if (!session.getCancelled() && this.current == session) {
            this.current = null;
            this.mutableState.setValue(DesktopRadioPlaybackState.copy$default(this.mutableState.getValue(), null, false, false, (String)failure, 1, null));
         }

         Unit var472 = Unit.INSTANCE;
         // $VF: monitorexit
      }
   }

   private final void scale(byte[] bytes) {
      float volume = this.gain;
      if (volume != 1.0F) {
         if (volume == 0.0F) {
            ArraysKt.fill$default(bytes, (byte)0, 0, 0, 6, null);
         } else {
            IntProgression var3 = RangesKt.step(RangesKt.until((int)0, (int)(bytes.length - 1)), 2);
            int index = var3.getFirst();
            int var5 = var3.getLast();
            int var6 = var3.getStep();
            if (var6 > 0 && index <= var5 || var6 < 0 && var5 <= index) {
               while (true) {
                  int sample = bytes[index] & 255 | bytes[index + 1] << 8;
                  int scaled = RangesKt.coerceIn((int)(sample * volume), -32768, 32767);
                  bytes[index] = (byte)scaled;
                  bytes[index + 1] = (byte)(scaled >> 8);
                  if (index == var5) {
                     break;
                  }

                  index += var6;
               }
            }
         }
      }
   }

   private static final Thread executor$lambda$0(Runnable task) {
      Thread var1 = new Thread(task, "desktop-radio");
      Thread $this$executor_u24lambda_u240_u240 = var1;
      int var3/* $VF was: $i$a$-apply-DesktopRadioPlayer$executor$1$1 */ = 0;
      $this$executor_u24lambda_u240_u240.setDaemon(true);
      return var1;
   }

   private static final void start$lambda$0$0(DesktopRadioPlayer this$0, DesktopRadioPlayer.Session $session, DesktopRadioStation $station) {
      this$0.runSession($session, $station);
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopRadioPlayer$Session;",
            "",
            "<init>",
            "()V",
            "cancelled",
            "",
            "getCancelled",
            "()Z",
            "setCancelled",
            "(Z)V",
            "line",
            "Ljavax/sound/sampled/SourceDataLine;",
            "getLine",
            "()Ljavax/sound/sampled/SourceDataLine;",
            "setLine",
            "(Ljavax/sound/sampled/SourceDataLine;)V",
            "desktopApp"
      }
   )
   private static final class Session {
      private volatile boolean cancelled;
      @Nullable
      private SourceDataLine line;

      public Session() {
      }

      public final boolean getCancelled() {
         return this.cancelled;
      }

      public final void setCancelled(boolean var1) {
         this.cancelled = var1/* $VF was: <set-?> */;
      }

      @Nullable
      public final SourceDataLine getLine() {
         return this.line;
      }

      public final void setLine(@Nullable SourceDataLine var1) {
         this.line = var1/* $VF was: <set-?> */;
      }
   }
}
