package com.music.bitchord.data.innertube.potoken;

import com.metrolist.innertubex.extraction.TokenProvider;
import com.metrolist.innertubex.extraction.TokenProviderCapabilities;
import com.metrolist.innertubex.extraction.strategy.PoTokenProviderKind;
import com.music.bitchord.data.TrackLog;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 %2\u00020\u0001:\u0001%B5\u0012\u001c\u0010\u0002\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ \u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u001cJ\u000e\u0010\u001d\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001fJ\u000e\u0010 \u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010\u001fJ&\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010!\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010\"J\u0006\u0010#\u001a\u00020$R&\u0010\u0002\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&",
   d2 = {
         "Lcom/music/bitchord/data/innertube/potoken/PoTokenGenerator;",
         "",
         "createMinter",
         "Lkotlin/Function1;",
         "Lkotlin/coroutines/Continuation;",
         "Lcom/music/bitchord/data/innertube/potoken/PoTokenMinter;",
         "available",
         "Lkotlin/Function0;",
         "",
         "<init>",
         "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V",
         "Lkotlin/jvm/functions/Function1;",
         "TAG",
         "",
         "webViewBadImpl",
         "webPoTokenGenLock",
         "Lkotlinx/coroutines/sync/Mutex;",
         "webPoTokenSessionId",
         "webPoTokenStreamingPot",
         "webPoTokenGenerator",
         "minterScope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "pendingMinter",
         "Lkotlinx/coroutines/Deferred;",
         "getWebClientPoToken",
         "Lcom/music/bitchord/data/innertube/potoken/PoTokenResult;",
         "videoId",
         "sessionId",
         "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "close",
         "",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "clearGenerator",
         "forceRecreate",
         "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "asTokenProvider",
         "Lcom/metrolist/innertubex/extraction/TokenProvider;",
         "Companion",
         "shared"
   }
)
@SourceDebugExtension(
   "SMAP\nPoTokenGenerator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PoTokenGenerator.kt\ncom/music/bitchord/data/innertube/potoken/PoTokenGenerator\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,218:1\n117#2,10:219\n117#2,7:229\n125#2,2:237\n1#3:236\n*S KotlinDebug\n*F\n+ 1 PoTokenGenerator.kt\ncom/music/bitchord/data/innertube/potoken/PoTokenGenerator\n*L\n103#1:219,10\n126#1:229,7\n126#1:237,2\n*E\n"
)
public final class PoTokenGenerator {
   @NotNull
   private static final PoTokenGenerator.Companion Companion = new PoTokenGenerator.Companion(null);
   @NotNull
   private final Function1<Continuation<? super PoTokenMinter>, Object> createMinter;
   @NotNull
   private final Function0<Boolean> available;
   @NotNull
   private final String TAG;
   private boolean webViewBadImpl;
   @NotNull
   private final Mutex webPoTokenGenLock;
   @Nullable
   private String webPoTokenSessionId;
   @Nullable
   private String webPoTokenStreamingPot;
   @Nullable
   private PoTokenMinter webPoTokenGenerator;
   @NotNull
   private final CoroutineScope minterScope;
   @Nullable
   private Deferred<? extends PoTokenMinter> pendingMinter;
   @Deprecated
   public static final long POTOKEN_TIMEOUT_MS = 8000L;

   public PoTokenGenerator(
      @NotNull Function1<? super Continuation<? super PoTokenMinter>, ? extends Object> createMinter, @NotNull Function0<Boolean> available
   ) {
      Intrinsics.checkNotNullParameter(createMinter, "createMinter");
      Intrinsics.checkNotNullParameter(available, "available");
      super();
      this.createMinter = createMinter;
      this.available = available;
      this.TAG = "PoTokenGenerator";
      this.webPoTokenGenLock = MutexKt.Mutex$default(false, 1, null);
      this.minterScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null));
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Nullable
   public final Object getWebClientPoToken(
      @NotNull final String videoId, @NotNull final String sessionId, @NotNull Continuation<? super PoTokenResult> $completion
   ) {
      Continuation $continuation;
      label95: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label95;
            }
         }

         $continuation = new ContinuationImpl($completion) {
            Object L$0;
            Object L$1;
            Object L$2;
            boolean Z$0;
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return PoTokenGenerator.this.getWebClientPoToken(null, null, this);
            }
         };
      }

      Exception e;
      TrackLog var10000;
      String var10001;
      String var10002;
      label89: {
         label124: {
            Object $result = $continuation.result;
            Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            boolean supported;
            Object var26;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  supported = this.available.invoke();
                  TrackLog.d$default(TrackLog.INSTANCE, this.TAG, "WebView state: supported=" + supported + ", badImpl=" + this.webViewBadImpl, null, 4, null);
                  if (!supported || this.webViewBadImpl) {
                     TrackLog.d$default(
                        TrackLog.INSTANCE, this.TAG, "WebView not available: supported=" + supported + ", badImpl=" + this.webViewBadImpl, null, 4, null
                     );
                     return null;
                  }

                  try {
                     Function2 var27 = (Function2)(new Function2<CoroutineScope, Continuation<? super PoTokenResult>, Object>(null) {
                        int label;

                        @Override
                        public final Object invokeSuspend(Object $result) {
                           Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           Object var10000;
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);
                                 var10000 = PoTokenGenerator.this;
                                 String var10001 = videoId;
                                 String var10002 = sessionId;
                                 Continuation var10004 = this;
                                 this.label = 1;
                                 var10000 = (PoTokenGenerator)var10000.getWebClientPoToken(var10001, var10002, false, var10004);
                                 if (var10000 == var2) {
                                    return var2;
                                 }
                                 break;
                              case 1:
                                 ResultKt.throwOnFailure($result);
                                 var10000 = (PoTokenGenerator)$result;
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

                        public final Object invoke(CoroutineScope p1, Continuation<? super PoTokenResult> p2) {
                           return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                        }
                     });
                     $continuation.L$0 = SpillingKt.nullOutSpilledVariable(videoId);
                     $continuation.L$1 = SpillingKt.nullOutSpilledVariable(sessionId);
                     $continuation.Z$0 = supported;
                     $continuation.label = 1;
                     var26 = TimeoutKt.withTimeout(8000L, var27, $continuation);
                  } catch (TimeoutCancellationException ex) {
                     TrackLog.w$default(TrackLog.INSTANCE, this.TAG, "poToken generation timed out after 8000ms; proceeding without PoToken", null, 4, null);
                     $continuation.L$0 = SpillingKt.nullOutSpilledVariable(videoId);
                     $continuation.L$1 = SpillingKt.nullOutSpilledVariable(sessionId);
                     $continuation.L$2 = SpillingKt.nullOutSpilledVariable(ex);
                     $continuation.Z$0 = supported;
                     $continuation.label = 2;
                     if (this.clearGenerator($continuation) == var9) {
                        return var9;
                     }

                     return null;
                  } catch (CancellationException ex) {
                     throw ex;
                  } catch (BadWebViewException ex) {
                     TrackLog.e$default(TrackLog.INSTANCE, this.TAG, "Could not obtain PO token because WebView is unavailable", null, 4, null);
                     this.webViewBadImpl = true;
                     return null;
                  } catch (Exception var17) {
                     e = var17;
                     var10000 = TrackLog.INSTANCE;
                     var10001 = this.TAG;
                     var10002 = Reflection.getOrCreateKotlinClass(var17.getClass()).getSimpleName();
                     if (var10002 != null) {
                        break label89;
                     }
                     break label124;
                  }

                  if (var26 == var9) {
                     return var9;
                  }
                  break;
               case 1:
                  supported = $continuation.Z$0;
                  sessionId = (String)$continuation.L$1;
                  videoId = (String)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                     var26 = $result;
                     break;
                  } catch (TimeoutCancellationException var18) {
                     TrackLog.w$default(TrackLog.INSTANCE, this.TAG, "poToken generation timed out after 8000ms; proceeding without PoToken", null, 4, null);
                     $continuation.L$0 = SpillingKt.nullOutSpilledVariable(videoId);
                     $continuation.L$1 = SpillingKt.nullOutSpilledVariable(sessionId);
                     $continuation.L$2 = SpillingKt.nullOutSpilledVariable(var18);
                     $continuation.Z$0 = supported;
                     $continuation.label = 2;
                     if (this.clearGenerator($continuation) == var9) {
                        return var9;
                     }

                     return null;
                  } catch (CancellationException var19) {
                     throw var19;
                  } catch (BadWebViewException var20) {
                     TrackLog.e$default(TrackLog.INSTANCE, this.TAG, "Could not obtain PO token because WebView is unavailable", null, 4, null);
                     this.webViewBadImpl = true;
                     return null;
                  } catch (Exception var21) {
                     e = var21;
                     var10000 = TrackLog.INSTANCE;
                     var10001 = this.TAG;
                     var10002 = Reflection.getOrCreateKotlinClass(var21.getClass()).getSimpleName();
                     if (var10002 != null) {
                        break label89;
                     }
                     break label124;
                  }
               case 2:
                  supported = $continuation.Z$0;
                  e = (TimeoutCancellationException)$continuation.L$2;
                  sessionId = (String)$continuation.L$1;
                  videoId = (String)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  return null;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               return (PoTokenResult)var26;
            } catch (TimeoutCancellationException var10) {
               TrackLog.w$default(TrackLog.INSTANCE, this.TAG, "poToken generation timed out after 8000ms; proceeding without PoToken", null, 4, null);
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(videoId);
               $continuation.L$1 = SpillingKt.nullOutSpilledVariable(sessionId);
               $continuation.L$2 = SpillingKt.nullOutSpilledVariable(var10);
               $continuation.Z$0 = supported;
               $continuation.label = 2;
               if (this.clearGenerator($continuation) == var9) {
                  return var9;
               }

               return null;
            } catch (CancellationException var11) {
               throw var11;
            } catch (BadWebViewException var12) {
               TrackLog.e$default(TrackLog.INSTANCE, this.TAG, "Could not obtain PO token because WebView is unavailable", null, 4, null);
               this.webViewBadImpl = true;
               return null;
            } catch (Exception var13) {
               e = var13;
               var10000 = TrackLog.INSTANCE;
               var10001 = this.TAG;
               var10002 = Reflection.getOrCreateKotlinClass(var13.getClass()).getSimpleName();
               if (var10002 != null) {
                  break label89;
               }
            }
         }

         var10002 = "unknown";
      }

      TrackLog.e$default(var10000, var10001, "PO token generation failed type=" + var10002, null, 4, null);
      throw e;
   }

   @Nullable
   public final Object close(@NotNull Continuation<? super Unit> $completion) {
      Object var10000 = this.clearGenerator($completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   private final Object clearGenerator(Continuation<? super Unit> $completion) {
      Continuation $continuation;
      label83: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label83;
            }
         }

         $continuation = new ContinuationImpl($completion) {
            Object L$0;
            int I$0;
            int label;

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return PoTokenGenerator.this.clearGenerator(this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            $this$withLock_u24default$iv = this.webPoTokenGenLock;
            owner$iv = null;
            int $i$f$withLock = 0;
            $continuation.L$0 = $this$withLock_u24default$iv;
            $continuation.I$0 = $i$f$withLock;
            $continuation.label = 1;
            if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var11) {
               return var11;
            }
            break;
         }
         case 1: {
            int $i$f$withLock = $continuation.I$0;
            owner$iv = null;
            $this$withLock_u24default$iv = (Mutex)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      try {
         int var5/* $VF was: $i$a$-withLock$default-PoTokenGenerator$clearGenerator$2 */ = 0;

         try {
            if (this.webPoTokenGenerator != null) {
               this.webPoTokenGenerator.close();
            }
         } catch (Exception error) {
            TrackLog var10000 = TrackLog.INSTANCE;
            String var10001 = this.TAG;
            String var10002 = Reflection.getOrCreateKotlinClass(error.getClass()).getSimpleName();
            if (var10002 == null) {
               var10002 = "unknown";
            }

            TrackLog.e$default(var10000, var10001, "PO token WebView cleanup failed type=" + var10002, null, 4, null);
         }

         this.webPoTokenGenerator = null;
         this.webPoTokenStreamingPot = null;
         this.webPoTokenSessionId = null;
         final Deferred loading = this.pendingMinter;
         this.pendingMinter = null;
         if (loading != null) {
            BuildersKt.launch$default(
               this.minterScope,
               null,
               null,
               (Function2)(
                  new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                     Object L$1;
                     int I$0;
                     int label;

                     // $VF: Handled exception range with multiple entry points by splitting it
                     // $VF: Duplicated exception handlers to handle obfuscated exceptions
                     @Override
                     public final Object invokeSuspend(Object $result) {
                        CoroutineScope $this$launch = (CoroutineScope)this.L$0;
                        Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        Object var10000;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              CoroutineScope var3x = $this$launch;
                              Deferred var4 = loading;

                              try {
                                 CoroutineScope $this$invokeSuspend_u24lambda_u240 = var3x;
                                 int var16/* $VF was: $i$a$-runCatching-PoTokenGenerator$clearGenerator$2$1$1 */ = 0;
                                 this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                                 this.L$1 = SpillingKt.nullOutSpilledVariable($this$invokeSuspend_u24lambda_u240);
                                 this.I$0 = var16/* $VF was: $i$a$-runCatching-PoTokenGenerator$clearGenerator$2$1$1 */;
                                 this.label = 1;
                                 var10000 = var4.await(this);
                              } catch (Throwable var9) {
                                 Object var12 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var9));
                                 return Unit.INSTANCE;
                              }

                              if (var10000 == var7) {
                                 return var7;
                              }
                              break;
                           case 1:
                              int var6/* $VF was: $i$a$-runCatching-PoTokenGenerator$clearGenerator$2$1$1 */ = this.I$0;
                              CoroutineScope $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)this.L$1;

                              try {
                                 ResultKt.throwOnFailure($result);
                                 var10000 = $result;
                                 break;
                              } catch (Throwable var10) {
                                 $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)Result.constructor_impl/* $VF was: constructor-impl */(
                                    ResultKt.createFailure(var10)
                                 );
                                 return Unit.INSTANCE;
                              }
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        try {
                           ((PoTokenMinter)var10000).close();
                           Object var15 = Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
                        } catch (Throwable var8) {
                           Object var14 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var8));
                        }

                        return Unit.INSTANCE;
                     }

                     @Override
                     public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                        Function2 var3 = new <anonymous constructor>($completionx);
                        var3.L$0 = value;
                        return (Continuation<Unit>)var3;
                     }

                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                     }
                  }
               ),
               3,
               null
            );
         }

         Unit var8 = Unit.INSTANCE;
      } finally {
         $this$withLock_u24default$iv.unlock(owner$iv);
      }

      return Unit.INSTANCE;
   }

   private final Object getWebClientPoToken(String param1, String param2, boolean param3, Continuation<? super PoTokenResult> param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 4
      // 002: instanceof com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3
      // 005: ifeq 029
      // 008: aload 4
      // 00a: checkcast com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3
      // 00d: astore 21
      // 00f: aload 21
      // 011: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.label I
      // 014: ldc -2147483648
      // 016: iand
      // 017: ifeq 029
      // 01a: aload 21
      // 01c: dup
      // 01d: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.label I
      // 020: ldc -2147483648
      // 022: isub
      // 023: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.label I
      // 026: goto 035
      // 029: new com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3
      // 02c: dup
      // 02d: aload 0
      // 02e: aload 4
      // 030: invokespecial com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.<init> (Lcom/music/bitchord/data/innertube/potoken/PoTokenGenerator;Lkotlin/coroutines/Continuation;)V
      // 033: astore 21
      // 035: aload 21
      // 037: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.result Ljava/lang/Object;
      // 03a: astore 20
      // 03c: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 03f: astore 22
      // 041: aload 21
      // 043: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.label I
      // 046: tableswitch 1539 0 6 42 117 352 737 914 1259 1438
      // 070: aload 20
      // 072: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 075: aload 0
      // 076: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.webPoTokenGenLock Lkotlinx/coroutines/sync/Mutex;
      // 079: astore 6
      // 07b: aconst_null
      // 07c: astore 7
      // 07e: bipush 0
      // 07f: istore 8
      // 081: aload 6
      // 083: aload 7
      // 085: aload 21
      // 087: aload 21
      // 089: aload 1
      // 08a: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$0 Ljava/lang/Object;
      // 08d: aload 21
      // 08f: aload 2
      // 090: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$1 Ljava/lang/Object;
      // 093: aload 21
      // 095: aload 6
      // 097: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$2 Ljava/lang/Object;
      // 09a: aload 21
      // 09c: iload 3
      // 09d: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.Z$0 Z
      // 0a0: aload 21
      // 0a2: iload 8
      // 0a4: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$0 I
      // 0a7: aload 21
      // 0a9: bipush 1
      // 0aa: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.label I
      // 0ad: invokeinterface kotlinx/coroutines/sync/Mutex.lock (Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 3
      // 0b2: dup
      // 0b3: aload 22
      // 0b5: if_acmpne 0ee
      // 0b8: aload 22
      // 0ba: areturn
      // 0bb: aload 21
      // 0bd: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$0 I
      // 0c0: istore 8
      // 0c2: aload 21
      // 0c4: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.Z$0 Z
      // 0c7: istore 3
      // 0c8: aconst_null
      // 0c9: astore 7
      // 0cb: aload 21
      // 0cd: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$2 Ljava/lang/Object;
      // 0d0: checkcast kotlinx/coroutines/sync/Mutex
      // 0d3: astore 6
      // 0d5: aload 21
      // 0d7: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$1 Ljava/lang/Object;
      // 0da: checkcast java/lang/String
      // 0dd: astore 2
      // 0de: aload 21
      // 0e0: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$0 Ljava/lang/Object;
      // 0e3: checkcast java/lang/String
      // 0e6: astore 1
      // 0e7: aload 20
      // 0e9: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 0ec: aload 20
      // 0ee: pop
      // 0ef: nop
      // 0f0: bipush 0
      // 0f1: istore 9
      // 0f3: iload 3
      // 0f4: ifne 11e
      // 0f7: aload 0
      // 0f8: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.webPoTokenGenerator Lcom/music/bitchord/data/innertube/potoken/PoTokenMinter;
      // 0fb: ifnull 11e
      // 0fe: aload 0
      // 0ff: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.webPoTokenGenerator Lcom/music/bitchord/data/innertube/potoken/PoTokenMinter;
      // 102: dup
      // 103: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 106: invokeinterface com/music/bitchord/data/innertube/potoken/PoTokenMinter.isExpired ()Z 1
      // 10b: ifne 11e
      // 10e: aload 0
      // 10f: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.webPoTokenGenerator Lcom/music/bitchord/data/innertube/potoken/PoTokenMinter;
      // 112: dup
      // 113: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 116: invokeinterface com/music/bitchord/data/innertube/potoken/PoTokenMinter.isDead ()Z 1
      // 11b: ifeq 122
      // 11e: bipush 1
      // 11f: goto 123
      // 122: bipush 0
      // 123: istore 10
      // 125: iload 10
      // 127: ifne 26b
      // 12a: aload 0
      // 12b: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.webPoTokenSessionId Ljava/lang/String;
      // 12e: aload 2
      // 12f: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 132: ifne 26b
      // 135: aload 0
      // 136: astore 11
      // 138: nop
      // 139: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 13c: pop
      // 13d: aload 11
      // 13f: checkcast com/music/bitchord/data/innertube/potoken/PoTokenGenerator
      // 142: astore 12
      // 144: bipush 0
      // 145: istore 13
      // 147: aload 12
      // 149: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.webPoTokenGenerator Lcom/music/bitchord/data/innertube/potoken/PoTokenMinter;
      // 14c: dup
      // 14d: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 150: aload 2
      // 151: aload 21
      // 153: aload 21
      // 155: aload 1
      // 156: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$0 Ljava/lang/Object;
      // 159: aload 21
      // 15b: aload 2
      // 15c: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$1 Ljava/lang/Object;
      // 15f: aload 21
      // 161: aload 6
      // 163: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$2 Ljava/lang/Object;
      // 166: aload 21
      // 168: aload 12
      // 16a: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 16d: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$3 Ljava/lang/Object;
      // 170: aload 21
      // 172: iload 3
      // 173: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.Z$0 Z
      // 176: aload 21
      // 178: iload 8
      // 17a: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$0 I
      // 17d: aload 21
      // 17f: iload 9
      // 181: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$1 I
      // 184: aload 21
      // 186: iload 10
      // 188: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$2 I
      // 18b: aload 21
      // 18d: iload 13
      // 18f: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$3 I
      // 192: aload 21
      // 194: bipush 2
      // 195: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.label I
      // 198: invokeinterface com/music/bitchord/data/innertube/potoken/PoTokenMinter.generatePoToken (Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 3
      // 19d: dup
      // 19e: aload 22
      // 1a0: if_acmpne 1f9
      // 1a3: aload 22
      // 1a5: areturn
      // 1a6: aload 21
      // 1a8: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$3 I
      // 1ab: istore 13
      // 1ad: aload 21
      // 1af: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$2 I
      // 1b2: istore 10
      // 1b4: aload 21
      // 1b6: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$1 I
      // 1b9: istore 9
      // 1bb: aload 21
      // 1bd: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$0 I
      // 1c0: istore 8
      // 1c2: aload 21
      // 1c4: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.Z$0 Z
      // 1c7: istore 3
      // 1c8: aload 21
      // 1ca: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$3 Ljava/lang/Object;
      // 1cd: checkcast com/music/bitchord/data/innertube/potoken/PoTokenGenerator
      // 1d0: astore 12
      // 1d2: aconst_null
      // 1d3: astore 7
      // 1d5: aload 21
      // 1d7: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$2 Ljava/lang/Object;
      // 1da: checkcast kotlinx/coroutines/sync/Mutex
      // 1dd: astore 6
      // 1df: aload 21
      // 1e1: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$1 Ljava/lang/Object;
      // 1e4: checkcast java/lang/String
      // 1e7: astore 2
      // 1e8: aload 21
      // 1ea: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$0 Ljava/lang/Object;
      // 1ed: checkcast java/lang/String
      // 1f0: astore 1
      // 1f1: nop
      // 1f2: aload 20
      // 1f4: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 1f7: aload 20
      // 1f9: checkcast java/lang/String
      // 1fc: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 1ff: astore 12
      // 201: goto 214
      // 204: astore 13
      // 206: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 209: pop
      // 20a: aload 13
      // 20c: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 20f: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 212: astore 12
      // 214: aload 12
      // 216: astore 11
      // 218: aload 11
      // 21a: invokestatic kotlin/Result.exceptionOrNull-impl (Ljava/lang/Object;)Ljava/lang/Throwable;
      // 21d: dup
      // 21e: ifnull 23d
      // 221: astore 12
      // 223: aload 12
      // 225: astore 13
      // 227: bipush 0
      // 228: istore 14
      // 22a: getstatic com/music/bitchord/data/TrackLog.INSTANCE Lcom/music/bitchord/data/TrackLog;
      // 22d: aload 0
      // 22e: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.TAG Ljava/lang/String;
      // 231: ldc_w "Re-minting the streaming PO token failed; rebuilding the page"
      // 234: aconst_null
      // 235: bipush 4
      // 236: aconst_null
      // 237: invokestatic com/music/bitchord/data/TrackLog.e$default (Lcom/music/bitchord/data/TrackLog;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V
      // 23a: goto 23e
      // 23d: pop
      // 23e: aload 11
      // 240: astore 11
      // 242: aload 11
      // 244: invokestatic kotlin/Result.isFailure-impl (Ljava/lang/Object;)Z
      // 247: ifeq 24e
      // 24a: aconst_null
      // 24b: goto 250
      // 24e: aload 11
      // 250: checkcast java/lang/String
      // 253: astore 15
      // 255: aload 15
      // 257: ifnonnull 260
      // 25a: bipush 1
      // 25b: istore 10
      // 25d: goto 26b
      // 260: aload 0
      // 261: aload 15
      // 263: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.webPoTokenStreamingPot Ljava/lang/String;
      // 266: aload 0
      // 267: aload 2
      // 268: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.webPoTokenSessionId Ljava/lang/String;
      // 26b: iload 10
      // 26d: ifeq 487
      // 270: getstatic com/music/bitchord/data/TrackLog.INSTANCE Lcom/music/bitchord/data/TrackLog;
      // 273: aload 0
      // 274: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.TAG Ljava/lang/String;
      // 277: iload 3
      // 278: ifeq 27f
      // 27b: bipush 1
      // 27c: goto 280
      // 27f: bipush 0
      // 280: invokedynamic makeConcatWithConstants (Z)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "Creating new PoTokenWebView (forceRecreate=\u0001)" ]
      // 285: aconst_null
      // 286: bipush 4
      // 287: aconst_null
      // 288: invokestatic com/music/bitchord/data/TrackLog.d$default (Lcom/music/bitchord/data/TrackLog;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V
      // 28b: aload 0
      // 28c: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.webPoTokenGenerator Lcom/music/bitchord/data/innertube/potoken/PoTokenMinter;
      // 28f: dup
      // 290: ifnull 29b
      // 293: invokeinterface com/music/bitchord/data/innertube/potoken/PoTokenMinter.close ()V 1
      // 298: goto 29c
      // 29b: pop
      // 29c: aload 0
      // 29d: aconst_null
      // 29e: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.webPoTokenGenerator Lcom/music/bitchord/data/innertube/potoken/PoTokenMinter;
      // 2a1: aload 0
      // 2a2: aconst_null
      // 2a3: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.webPoTokenStreamingPot Ljava/lang/String;
      // 2a6: aload 0
      // 2a7: aconst_null
      // 2a8: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.webPoTokenSessionId Ljava/lang/String;
      // 2ab: nop
      // 2ac: aload 0
      // 2ad: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.pendingMinter Lkotlinx/coroutines/Deferred;
      // 2b0: dup
      // 2b1: ifnonnull 2dd
      // 2b4: pop
      // 2b5: aload 0
      // 2b6: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.minterScope Lkotlinx/coroutines/CoroutineScope;
      // 2b9: aconst_null
      // 2ba: aconst_null
      // 2bb: new com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$4$newGenerator$1
      // 2be: dup
      // 2bf: aload 0
      // 2c0: aconst_null
      // 2c1: invokespecial com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$4$newGenerator$1.<init> (Lcom/music/bitchord/data/innertube/potoken/PoTokenGenerator;Lkotlin/coroutines/Continuation;)V
      // 2c4: checkcast kotlin/jvm/functions/Function2
      // 2c7: bipush 3
      // 2c8: aconst_null
      // 2c9: invokestatic kotlinx/coroutines/BuildersKt.async$default (Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Deferred;
      // 2cc: astore 12
      // 2ce: aload 12
      // 2d0: astore 13
      // 2d2: bipush 0
      // 2d3: istore 14
      // 2d5: aload 0
      // 2d6: aload 13
      // 2d8: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.pendingMinter Lkotlinx/coroutines/Deferred;
      // 2db: aload 12
      // 2dd: aload 21
      // 2df: aload 21
      // 2e1: aload 1
      // 2e2: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$0 Ljava/lang/Object;
      // 2e5: aload 21
      // 2e7: aload 2
      // 2e8: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$1 Ljava/lang/Object;
      // 2eb: aload 21
      // 2ed: aload 6
      // 2ef: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$2 Ljava/lang/Object;
      // 2f2: aload 21
      // 2f4: aconst_null
      // 2f5: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$3 Ljava/lang/Object;
      // 2f8: aload 21
      // 2fa: iload 3
      // 2fb: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.Z$0 Z
      // 2fe: aload 21
      // 300: iload 8
      // 302: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$0 I
      // 305: aload 21
      // 307: iload 9
      // 309: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$1 I
      // 30c: aload 21
      // 30e: iload 10
      // 310: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$2 I
      // 313: aload 21
      // 315: bipush 3
      // 316: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.label I
      // 319: invokeinterface kotlinx/coroutines/Deferred.await (Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 2
      // 31e: dup
      // 31f: aload 22
      // 321: if_acmpne 369
      // 324: aload 22
      // 326: areturn
      // 327: aload 21
      // 329: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$2 I
      // 32c: istore 10
      // 32e: aload 21
      // 330: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$1 I
      // 333: istore 9
      // 335: aload 21
      // 337: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$0 I
      // 33a: istore 8
      // 33c: aload 21
      // 33e: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.Z$0 Z
      // 341: istore 3
      // 342: aconst_null
      // 343: astore 7
      // 345: aload 21
      // 347: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$2 Ljava/lang/Object;
      // 34a: checkcast kotlinx/coroutines/sync/Mutex
      // 34d: astore 6
      // 34f: aload 21
      // 351: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$1 Ljava/lang/Object;
      // 354: checkcast java/lang/String
      // 357: astore 2
      // 358: aload 21
      // 35a: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$0 Ljava/lang/Object;
      // 35d: checkcast java/lang/String
      // 360: astore 1
      // 361: nop
      // 362: aload 20
      // 364: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 367: aload 20
      // 369: checkcast com/music/bitchord/data/innertube/potoken/PoTokenMinter
      // 36c: astore 11
      // 36e: goto 380
      // 371: astore 12
      // 373: aload 12
      // 375: athrow
      // 376: astore 12
      // 378: aload 0
      // 379: aconst_null
      // 37a: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.pendingMinter Lkotlinx/coroutines/Deferred;
      // 37d: aload 12
      // 37f: athrow
      // 380: aload 11
      // 382: astore 15
      // 384: aload 0
      // 385: aconst_null
      // 386: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.pendingMinter Lkotlinx/coroutines/Deferred;
      // 389: nop
      // 38a: aload 15
      // 38c: aload 2
      // 38d: aload 21
      // 38f: aload 21
      // 391: aload 1
      // 392: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$0 Ljava/lang/Object;
      // 395: aload 21
      // 397: aload 2
      // 398: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$1 Ljava/lang/Object;
      // 39b: aload 21
      // 39d: aload 6
      // 39f: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$2 Ljava/lang/Object;
      // 3a2: aload 21
      // 3a4: aload 15
      // 3a6: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$3 Ljava/lang/Object;
      // 3a9: aload 21
      // 3ab: iload 3
      // 3ac: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.Z$0 Z
      // 3af: aload 21
      // 3b1: iload 8
      // 3b3: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$0 I
      // 3b6: aload 21
      // 3b8: iload 9
      // 3ba: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$1 I
      // 3bd: aload 21
      // 3bf: iload 10
      // 3c1: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$2 I
      // 3c4: aload 21
      // 3c6: bipush 4
      // 3c7: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.label I
      // 3ca: invokeinterface com/music/bitchord/data/innertube/potoken/PoTokenMinter.generatePoToken (Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 3
      // 3cf: dup
      // 3d0: aload 22
      // 3d2: if_acmpne 424
      // 3d5: aload 22
      // 3d7: areturn
      // 3d8: aload 21
      // 3da: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$2 I
      // 3dd: istore 10
      // 3df: aload 21
      // 3e1: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$1 I
      // 3e4: istore 9
      // 3e6: aload 21
      // 3e8: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.I$0 I
      // 3eb: istore 8
      // 3ed: aload 21
      // 3ef: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.Z$0 Z
      // 3f2: istore 3
      // 3f3: aload 21
      // 3f5: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$3 Ljava/lang/Object;
      // 3f8: checkcast com/music/bitchord/data/innertube/potoken/PoTokenMinter
      // 3fb: astore 15
      // 3fd: aconst_null
      // 3fe: astore 7
      // 400: aload 21
      // 402: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$2 Ljava/lang/Object;
      // 405: checkcast kotlinx/coroutines/sync/Mutex
      // 408: astore 6
      // 40a: aload 21
      // 40c: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$1 Ljava/lang/Object;
      // 40f: checkcast java/lang/String
      // 412: astore 2
      // 413: aload 21
      // 415: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$0 Ljava/lang/Object;
      // 418: checkcast java/lang/String
      // 41b: astore 1
      // 41c: nop
      // 41d: aload 20
      // 41f: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 422: aload 20
      // 424: checkcast java/lang/String
      // 427: astore 12
      // 429: goto 462
      // 42c: astore 13
      // 42e: aload 0
      // 42f: astore 14
      // 431: nop
      // 432: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 435: pop
      // 436: aload 14
      // 438: astore 16
      // 43a: bipush 0
      // 43b: istore 17
      // 43d: aload 15
      // 43f: invokeinterface com/music/bitchord/data/innertube/potoken/PoTokenMinter.close ()V 1
      // 444: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 447: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 44a: astore 16
      // 44c: goto 45f
      // 44f: astore 17
      // 451: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 454: pop
      // 455: aload 17
      // 457: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 45a: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 45d: astore 16
      // 45f: aload 13
      // 461: athrow
      // 462: aload 12
      // 464: astore 11
      // 466: aload 0
      // 467: aload 15
      // 469: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.webPoTokenGenerator Lcom/music/bitchord/data/innertube/potoken/PoTokenMinter;
      // 46c: aload 0
      // 46d: aload 11
      // 46f: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.webPoTokenStreamingPot Ljava/lang/String;
      // 472: aload 0
      // 473: aload 2
      // 474: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.webPoTokenSessionId Ljava/lang/String;
      // 477: getstatic com/music/bitchord/data/TrackLog.INSTANCE Lcom/music/bitchord/data/TrackLog;
      // 47a: aload 0
      // 47b: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.TAG Ljava/lang/String;
      // 47e: ldc_w "Streaming PO token generated"
      // 481: aconst_null
      // 482: bipush 4
      // 483: aconst_null
      // 484: invokestatic com/music/bitchord/data/TrackLog.d$default (Lcom/music/bitchord/data/TrackLog;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V
      // 487: new kotlin/Triple
      // 48a: dup
      // 48b: aload 0
      // 48c: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.webPoTokenGenerator Lcom/music/bitchord/data/innertube/potoken/PoTokenMinter;
      // 48f: dup
      // 490: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 493: aload 0
      // 494: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.webPoTokenStreamingPot Ljava/lang/String;
      // 497: dup
      // 498: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 49b: iload 10
      // 49d: ifeq 4a4
      // 4a0: bipush 1
      // 4a1: goto 4a5
      // 4a4: bipush 0
      // 4a5: invokestatic kotlin/coroutines/jvm/internal/Boxing.boxBoolean (Z)Ljava/lang/Boolean;
      // 4a8: invokespecial kotlin/Triple.<init> (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
      // 4ab: astore 18
      // 4ad: aload 6
      // 4af: aload 7
      // 4b1: invokeinterface kotlinx/coroutines/sync/Mutex.unlock (Ljava/lang/Object;)V 2
      // 4b6: goto 4c7
      // 4b9: astore 19
      // 4bb: aload 6
      // 4bd: aload 7
      // 4bf: invokeinterface kotlinx/coroutines/sync/Mutex.unlock (Ljava/lang/Object;)V 2
      // 4c4: aload 19
      // 4c6: athrow
      // 4c7: aload 18
      // 4c9: nop
      // 4ca: astore 5
      // 4cc: aload 5
      // 4ce: invokevirtual kotlin/Triple.component1 ()Ljava/lang/Object;
      // 4d1: checkcast com/music/bitchord/data/innertube/potoken/PoTokenMinter
      // 4d4: astore 6
      // 4d6: aload 5
      // 4d8: invokevirtual kotlin/Triple.component2 ()Ljava/lang/Object;
      // 4db: checkcast java/lang/String
      // 4de: astore 7
      // 4e0: aload 5
      // 4e2: invokevirtual kotlin/Triple.component3 ()Ljava/lang/Object;
      // 4e5: checkcast java/lang/Boolean
      // 4e8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 4eb: istore 8
      // 4ed: nop
      // 4ee: aload 6
      // 4f0: aload 1
      // 4f1: aload 21
      // 4f3: aload 21
      // 4f5: aload 1
      // 4f6: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$0 Ljava/lang/Object;
      // 4f9: aload 21
      // 4fb: aload 2
      // 4fc: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$1 Ljava/lang/Object;
      // 4ff: aload 21
      // 501: aload 6
      // 503: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 506: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$2 Ljava/lang/Object;
      // 509: aload 21
      // 50b: aload 7
      // 50d: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$3 Ljava/lang/Object;
      // 510: aload 21
      // 512: iload 3
      // 513: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.Z$0 Z
      // 516: aload 21
      // 518: iload 8
      // 51a: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.Z$1 Z
      // 51d: aload 21
      // 51f: bipush 5
      // 520: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.label I
      // 523: invokeinterface com/music/bitchord/data/innertube/potoken/PoTokenMinter.generatePoToken (Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 3
      // 528: dup
      // 529: aload 22
      // 52b: if_acmpne 56c
      // 52e: aload 22
      // 530: areturn
      // 531: aload 21
      // 533: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.Z$1 Z
      // 536: istore 8
      // 538: aload 21
      // 53a: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.Z$0 Z
      // 53d: istore 3
      // 53e: aload 21
      // 540: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$3 Ljava/lang/Object;
      // 543: checkcast java/lang/String
      // 546: astore 7
      // 548: aload 21
      // 54a: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$2 Ljava/lang/Object;
      // 54d: checkcast com/music/bitchord/data/innertube/potoken/PoTokenMinter
      // 550: astore 6
      // 552: aload 21
      // 554: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$1 Ljava/lang/Object;
      // 557: checkcast java/lang/String
      // 55a: astore 2
      // 55b: aload 21
      // 55d: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$0 Ljava/lang/Object;
      // 560: checkcast java/lang/String
      // 563: astore 1
      // 564: nop
      // 565: aload 20
      // 567: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 56a: aload 20
      // 56c: checkcast java/lang/String
      // 56f: astore 10
      // 571: goto 629
      // 574: astore 11
      // 576: iload 8
      // 578: ifeq 57e
      // 57b: aload 11
      // 57d: athrow
      // 57e: getstatic com/music/bitchord/data/TrackLog.INSTANCE Lcom/music/bitchord/data/TrackLog;
      // 581: aload 0
      // 582: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.TAG Ljava/lang/String;
      // 585: ldc_w "PO-token generation failed; recreating WebView"
      // 588: aconst_null
      // 589: bipush 4
      // 58a: aconst_null
      // 58b: invokestatic com/music/bitchord/data/TrackLog.e$default (Lcom/music/bitchord/data/TrackLog;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V
      // 58e: aload 0
      // 58f: aload 1
      // 590: aload 2
      // 591: bipush 1
      // 592: aload 21
      // 594: aload 21
      // 596: aload 1
      // 597: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 59a: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$0 Ljava/lang/Object;
      // 59d: aload 21
      // 59f: aload 2
      // 5a0: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 5a3: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$1 Ljava/lang/Object;
      // 5a6: aload 21
      // 5a8: aload 6
      // 5aa: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 5ad: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$2 Ljava/lang/Object;
      // 5b0: aload 21
      // 5b2: aload 7
      // 5b4: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 5b7: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$3 Ljava/lang/Object;
      // 5ba: aload 21
      // 5bc: aload 11
      // 5be: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 5c1: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$4 Ljava/lang/Object;
      // 5c4: aload 21
      // 5c6: iload 3
      // 5c7: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.Z$0 Z
      // 5ca: aload 21
      // 5cc: iload 8
      // 5ce: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.Z$1 Z
      // 5d1: aload 21
      // 5d3: bipush 6
      // 5d5: putfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.label I
      // 5d8: invokespecial com/music/bitchord/data/innertube/potoken/PoTokenGenerator.getWebClientPoToken (Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 5db: dup
      // 5dc: aload 22
      // 5de: if_acmpne 628
      // 5e1: aload 22
      // 5e3: areturn
      // 5e4: aload 21
      // 5e6: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.Z$1 Z
      // 5e9: istore 8
      // 5eb: aload 21
      // 5ed: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.Z$0 Z
      // 5f0: istore 3
      // 5f1: aload 21
      // 5f3: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$4 Ljava/lang/Object;
      // 5f6: checkcast java/lang/Throwable
      // 5f9: astore 11
      // 5fb: aload 21
      // 5fd: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$3 Ljava/lang/Object;
      // 600: checkcast java/lang/String
      // 603: astore 7
      // 605: aload 21
      // 607: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$2 Ljava/lang/Object;
      // 60a: checkcast com/music/bitchord/data/innertube/potoken/PoTokenMinter
      // 60d: astore 6
      // 60f: aload 21
      // 611: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$1 Ljava/lang/Object;
      // 614: checkcast java/lang/String
      // 617: astore 2
      // 618: aload 21
      // 61a: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator$getWebClientPoToken$3.L$0 Ljava/lang/Object;
      // 61d: checkcast java/lang/String
      // 620: astore 1
      // 621: aload 20
      // 623: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 626: aload 20
      // 628: areturn
      // 629: aload 10
      // 62b: astore 9
      // 62d: getstatic com/music/bitchord/data/TrackLog.INSTANCE Lcom/music/bitchord/data/TrackLog;
      // 630: aload 0
      // 631: getfield com/music/bitchord/data/innertube/potoken/PoTokenGenerator.TAG Ljava/lang/String;
      // 634: ldc_w "PO token generated successfully"
      // 637: aconst_null
      // 638: bipush 4
      // 639: aconst_null
      // 63a: invokestatic com/music/bitchord/data/TrackLog.d$default (Lcom/music/bitchord/data/TrackLog;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V
      // 63d: new com/music/bitchord/data/innertube/potoken/PoTokenResult
      // 640: dup
      // 641: aload 7
      // 643: aload 9
      // 645: invokespecial com/music/bitchord/data/innertube/potoken/PoTokenResult.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 648: areturn
      // 649: new java/lang/IllegalStateException
      // 64c: dup
      // 64d: ldc "call to 'resume' before 'invoke' with coroutine"
      // 64f: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 652: athrow
      // try (125 -> 171): 217 java/lang/Throwable
      // try (209 -> 216): 217 java/lang/Throwable
      // try (297 -> 354): 392 java/util/concurrent/CancellationException
      // try (385 -> 391): 392 java/util/concurrent/CancellationException
      // try (297 -> 354): 395 java/lang/Throwable
      // try (385 -> 391): 395 java/lang/Throwable
      // try (406 -> 438): 480 java/lang/Throwable
      // try (473 -> 479): 480 java/lang/Throwable
      // try (483 -> 495): 496 java/lang/Throwable
      // try (92 -> 171): 546 null
      // try (209 -> 354): 546 null
      // try (385 -> 438): 546 null
      // try (473 -> 542): 546 null
      // try (546 -> 547): 546 null
      // try (568 -> 595): 629 java/lang/Throwable
      // try (622 -> 628): 629 java/lang/Throwable
   }

   @NotNull
   public final TokenProvider asTokenProvider() {
      return new TokenProvider() {
         private final TokenProviderCapabilities capabilities = new TokenProviderCapabilities(SetsKt.setOf(PoTokenProviderKind.WEB_BOTGUARD), true);

         @Override
         public TokenProviderCapabilities getCapabilities() {
            return this.capabilities;
         }

         @Override
         public Object getPoToken(
            String videoId, String visitorData, String cookie, Continuation<? super com.metrolist.innertubex.extraction.PoTokenResult> $completion
         ) {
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
                  Object L$1;
                  Object L$2;
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     this.result = $result;
                     this.label |= Integer.MIN_VALUE;
                     return getPoToken(null, null, null, this);
                  }
               };
            }

            Object $result = $continuation.result;
            Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  PoTokenGenerator var12 = PoTokenGenerator.this;
                  $continuation.L$0 = SpillingKt.nullOutSpilledVariable(videoId);
                  $continuation.L$1 = visitorData;
                  $continuation.L$2 = SpillingKt.nullOutSpilledVariable(cookie);
                  $continuation.label = 1;
                  var10000 = (PoTokenResult)var12.getWebClientPoToken(videoId, visitorData, $continuation);
                  if (var10000 == var9) {
                     return var9;
                  }
                  break;
               case 1:
                  cookie = (String)$continuation.L$2;
                  visitorData = (String)$continuation.L$1;
                  videoId = (String)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  var10000 = (PoTokenResult)$result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            var10000 = var10000;
            com.metrolist.innertubex.extraction.PoTokenResult var14;
            if (var10000 != null) {
               PoTokenResult token = var10000;
               int var6/* $VF was: $i$a$-let-PoTokenGenerator$asTokenProvider$1$getPoToken$2 */ = 0;
               var14 = new com.metrolist.innertubex.extraction.PoTokenResult(token.getPlayerRequestPoToken(), token.getStreamingDataPoToken(), visitorData);
            } else {
               var14 = null;
            }

            return var14;
         }

         @Override
         public Object close(Continuation<? super Unit> $completion) {
            Object var10000 = PoTokenGenerator.this.close($completion);
            return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
         }
      };
   }

   private static final boolean _init_$lambda$0() {
      return true;
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006",
      d2 = {"Lcom/music/bitchord/data/innertube/potoken/PoTokenGenerator$Companion;", "", "<init>", "()V", "POTOKEN_TIMEOUT_MS", "", "shared"}
   )
   private static final class Companion {
      private Companion() {
      }
   }
}
