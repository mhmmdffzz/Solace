package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.model.ModelsKt;
import com.music.bitchord.data.model.Song;
import com.my.kizzy.rpc.KizzyRPC;
import com.my.kizzy.rpc.RpcImage;
import com.my.kizzy.rpc.UserInfo;
import com.my.kizzy.rpc.KizzyRPC.Companion;
import com.my.kizzy.rpc.KizzyRPC.StatusDisplayType;
import com.my.kizzy.rpc.KizzyRPC.Type;
import com.my.kizzy.rpc.RpcImage.ExternalImage;
import java.util.Arrays;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Base64.Encoder;
import java.util.Map.Entry;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0013\u001a\u00020\u0014J\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\"\u0010#J\u0006\u0010$\u001a\u00020\u0014J\u000e\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u000eJ\u0016\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020\u0014J2\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u000b2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u0002032\b\u00105\u001a\u0004\u0018\u00010\u000bH\u0002J\"\u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b08072\u0006\u0010/\u001a\u000200H\u0002J\b\u00109\u001a\u00020\u000bH\u0002J\u0010\u0010>\u001a\u00020\u000b2\u0006\u0010/\u001a\u000200H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012R\u001b\u00109\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b:\u0010;R\u000e\u0010?\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020EX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006J",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopDiscordRpc;",
         "",
         "<init>",
         "()V",
         "scope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "rpc",
         "Lcom/my/kizzy/rpc/KizzyRPC;",
         "ipc",
         "Lcom/music/bitchord/desktop/DesktopDiscordIpc;",
         "lastKey",
         "",
         "_localClient",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "localClient",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getLocalClient",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "refreshLocalClient",
         "",
         "_username",
         "username",
         "getUsername",
         "_enabled",
         "enabled",
         "getEnabled",
         "_token",
         "token",
         "getToken",
         "signIn",
         "Lkotlin/Result;",
         "Lcom/my/kizzy/rpc/UserInfo;",
         "candidate",
         "signIn-gIAlu-s",
         "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "signOut",
         "setEnabled",
         "value",
         "onPlaybackStateChanged",
         "state",
         "Lcom/music/bitchord/desktop/DesktopPlaybackState;",
         "speed",
         "",
         "clear",
         "ipcActivity",
         "Lkotlinx/serialization/json/JsonObject;",
         "song",
         "Lcom/music/bitchord/data/model/Song;",
         "title",
         "startMs",
         "",
         "endMs",
         "audioQuality",
         "buttonLabels",
         "",
         "Lkotlin/Pair;",
         "superProperties",
         "getSuperProperties",
         "()Ljava/lang/String;",
         "superProperties$delegate",
         "Lkotlin/Lazy;",
         "watchUrl",
         "KEY_TOKEN",
         "KEY_USERNAME",
         "KEY_ENABLED",
         "APPLICATION_ID",
         "PROJECT_URL",
         "ART_PX",
         "",
         "FALLBACK_ART_URL",
         "CLIENT_VERSION",
         "CLIENT_BUILD",
         "USER_AGENT",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopDiscordRpc.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopDiscordRpc.kt\ncom/music/bitchord/desktop/DesktopDiscordRpc\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,314:1\n1#2:315\n29#3,3:316\n29#3,3:320\n2068#4:319\n2069#4:323\n1419#4,4:326\n610#5:324\n559#5:325\n*S KotlinDebug\n*F\n+ 1 DesktopDiscordRpc.kt\ncom/music/bitchord/desktop/DesktopDiscordRpc\n*L\n227#1:316,3\n247#1:320,3\n246#1:319\n246#1:323\n289#1:326,4\n289#1:324\n289#1:325\n*E\n"
)
public final class DesktopDiscordRpc {
   @NotNull
   public static final DesktopDiscordRpc INSTANCE = new DesktopDiscordRpc();
   @NotNull
   private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getIO()));
   @Nullable
   private static KizzyRPC rpc;
   @Nullable
   private static DesktopDiscordIpc ipc;
   @Nullable
   private static String lastKey;
   @NotNull
   private static final MutableStateFlow<Boolean> _localClient = StateFlowKt.MutableStateFlow(false);
   @NotNull
   private static final StateFlow<Boolean> localClient = _localClient;
   @NotNull
   private static final MutableStateFlow<String> _username = StateFlowKt.MutableStateFlow(new DesktopPersistence().string("discord_username", ""));
   @NotNull
   private static final StateFlow<String> username = _username;
   @NotNull
   private static final MutableStateFlow<Boolean> _enabled = StateFlowKt.MutableStateFlow(new DesktopPersistence().boolean("discord_rpc_enabled", false));
   @NotNull
   private static final StateFlow<Boolean> enabled = _enabled;
   @NotNull
   private static final MutableStateFlow<String> _token = StateFlowKt.MutableStateFlow(new DesktopPersistence().string("discord_token", ""));
   @NotNull
   private static final StateFlow<String> token = _token;
   @NotNull
   private static final Lazy superProperties$delegate = LazyKt.lazy(DesktopDiscordRpc::superProperties_delegate$lambda$0);
   @NotNull
   private static final String KEY_TOKEN = "discord_token";
   @NotNull
   private static final String KEY_USERNAME = "discord_username";
   @NotNull
   private static final String KEY_ENABLED = "discord_rpc_enabled";
   @NotNull
   private static final String APPLICATION_ID = "1411019391843172514";
   @NotNull
   private static final String PROJECT_URL = "https://github.com/kushagrasinghx/BitChord";
   private static final int ART_PX = 480;
   @NotNull
   private static final String FALLBACK_ART_URL = "https://raw.githubusercontent.com/kushagrasinghx/BitChord/main/app/src/main/ic_launcher-playstore.png";
   @NotNull
   private static final String CLIENT_VERSION = "0.0.83";
   @NotNull
   private static final String CLIENT_BUILD = "352675";
   @NotNull
   private static final String USER_AGENT = "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) discord/0.0.83 Chrome/120.0.0.0 Electron/28.2.10 Safari/537.36";
   public static final int $stable = 8;

   private DesktopDiscordRpc() {
   }

   @NotNull
   public final StateFlow<Boolean> getLocalClient() {
      return localClient;
   }

   public final void refreshLocalClient() {
      BuildersKt.launch$default(scope, null, null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
         int label;

         @Override
         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  DesktopDiscordIpc found = DesktopDiscordIpc.Companion.connect("1411019391843172514");
                  if (found != null) {
                     DesktopDiscordIpc var10000 = DesktopDiscordRpc.ipc;
                     if (var10000 != null) {
                        var10000.close();
                     }

                     DesktopDiscordRpc.ipc = found;
                     DesktopDiscordRpc._localClient.setValue(Boxing.boxBoolean(true));
                  } else {
                     DesktopDiscordRpc._localClient.setValue(Boxing.boxBoolean(DesktopDiscordRpc.ipc != null));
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
      }), 3, null);
   }

   @NotNull
   public final StateFlow<String> getUsername() {
      return username;
   }

   @NotNull
   public final StateFlow<Boolean> getEnabled() {
      return enabled;
   }

   @NotNull
   public final StateFlow<String> getToken() {
      return token;
   }

   @Nullable
   public final Object signIn_gIAlu_s/* $VF was: signIn-gIAlu-s */(@NotNull String candidate, @NotNull Continuation<? super Result<UserInfo>> $completion) {
      Continuation $continuation;
      label24: {
         if ($completion instanceof <unrepresentable>) {
            $continuation = (<unrepresentable>)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label24;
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
               Object var10000 = DesktopDiscordRpc.this.signIn_gIAlu_s/* $VF was: signIn-gIAlu-s */(null, this);
               return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Result.box_impl/* $VF was: box-impl */(var10000);
            }
         };
      }

      Object $result = $continuation.result;
      Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            var10000 = KizzyRPC.Companion;
            String var10003 = this.superProperties();
            $continuation.L$0 = candidate;
            $continuation.label = 1;
            var10000 = (Companion)var10000.getUserInfo_BWLJW6A/* $VF was: getUserInfo-BWLJW6A */(
               candidate,
               "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) discord/0.0.83 Chrome/120.0.0.0 Electron/28.2.10 Safari/537.36",
               var10003,
               $continuation
            );
            if (var10000 == var8) {
               return var8;
            }
            break;
         case 1:
            candidate = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = (Companion)((Result)$result).unbox_impl/* $VF was: unbox-impl */();
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Object var3 = var10000;
      if (Result.isSuccess_impl/* $VF was: isSuccess-impl */(var3)) {
         UserInfo user = (UserInfo)var3;
         int var5/* $VF was: $i$a$-onSuccess-DesktopDiscordRpc$signIn$2 */ = 0;
         new DesktopPersistence().saveString("discord_token", candidate);
         new DesktopPersistence().saveString("discord_username", user.getName());
         _token.setValue(candidate);
         _username.setValue(user.getName());
         INSTANCE.setEnabled(true);
      }

      return var3;
   }

   public final void signOut() {
      this.setEnabled(false);
      new DesktopPersistence().saveString("discord_token", "");
      new DesktopPersistence().saveString("discord_username", "");
      _token.setValue("");
      _username.setValue("");
   }

   public final void setEnabled(boolean value) {
      new DesktopPersistence().saveBoolean("discord_rpc_enabled", value);
      _enabled.setValue(value);
      if (!value) {
         this.clear();
      }
   }

   public final void onPlaybackStateChanged(@NotNull DesktopPlaybackState state, final float speed) {
      Intrinsics.checkNotNullParameter(state, "state");
      if (_enabled.getValue()) {
         if (!StringsKt.isBlank(_token.getValue()) || ipc != null) {
            final Song song = state.getSong();
            if (song != null && state.isPlaying()) {
               final long position = state.getPositionMs();
               Long key = state.getDurationMs();
               long it = key.longValue();
               int var12/* $VF was: $i$a$-takeIf-DesktopDiscordRpc$onPlaybackStateChanged$duration$1 */ = 0;
               final long duration = (it > 0L ? key : null) != null ? it > 0L ? key : null : 0L;
               String itx = DesktopDiscordAudioQualityKt.desktopDiscordAudioQualityLine(state.getStreamFormat());
               int var11/* $VF was: $i$a$-takeIf-DesktopDiscordRpc$onPlaybackStateChanged$audioQuality$1 */ = 0;
               final String audioQuality = DesktopDiscordSettings.INSTANCE.getShowAudioQuality().getValue() ? itx : null;
               String keyx = song.getVideoId() + "|" + state.getDurationMs() + "|" + speed + "|" + audioQuality;
               if (!Intrinsics.areEqual(keyx, lastKey)) {
                  lastKey = keyx;
                  BuildersKt.launch$default(
                     scope,
                     null,
                     null,
                     (Function2)(
                        new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                           Object L$1;
                           Object L$2;
                           Object L$3;
                           Object L$4;
                           long J$0;
                           long J$1;
                           long J$2;
                           int I$0;
                           int label;

                           // $VF: Handled exception range with multiple entry points by splitting it
                           // $VF: Duplicated exception handlers to handle obfuscated exceptions
                           @Override
                           public final Object invokeSuspend(Object $result) {
                              CoroutineScope $this$invokeSuspend_u24lambda_u240 = (CoroutineScope)this.L$0;
                              Object var35 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              switch (this.label) {
                                 case 0:
                                    ResultKt.throwOnFailure($result);
                                    long now = System.currentTimeMillis();
                                    long elapsed = (long)((float)position / speed);
                                    long remaining = (long)((float)RangesKt.coerceAtLeast(duration - position, 0L) / speed);
                                    String var72;
                                    if (speed != 1.0F) {
                                       var72 = song.getTitle();
                                       Locale sent = Locale.ROOT;
                                       String var12 = "%.2fx";
                                       Object[] var13 = new Object[]{Boxing.boxFloat(speed)};
                                       var13 = var13;
                                       String var10001 = String.format(sent, var12, Arrays.copyOf(var13, var13.length));
                                       Intrinsics.checkNotNullExpressionValue(var10001, "format(...)");
                                       var72 = var72 + " [" + var10001 + "]";
                                    } else {
                                       var72 = song.getTitle();
                                    }

                                    String title = var72;
                                    DesktopDiscordIpc local = DesktopDiscordRpc.ipc;
                                    if (local != null) {
                                       Song var49 = song;
                                       String var52 = audioQuality;

                                       Object var57;
                                       try {
                                          int var16/* $VF was: $i$a$-runCatching-DesktopDiscordRpc$onPlaybackStateChanged$1$sent$1 */ = 0;
                                          local.setActivity(DesktopDiscordRpc.INSTANCE.ipcActivity(var49, title, now - elapsed, now + remaining, var52));
                                          var57 = Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
                                       } catch (Throwable var37) {
                                          var57 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var37));
                                       }

                                       boolean sent = Result.isSuccess_impl/* $VF was: isSuccess-impl */(var57);
                                       if (sent) {
                                          return Unit.INSTANCE;
                                       }

                                       DesktopDiscordRpc.ipc = null;
                                       DesktopDiscordRpc._localClient.setValue(Boxing.boxBoolean(false));
                                    }

                                    if (StringsKt.isBlank(DesktopDiscordRpc._token.getValue())) {
                                       return Unit.INSTANCE;
                                    }

                                    CoroutineScope var46 = $this$invokeSuspend_u24lambda_u240;
                                    Song var47 = song;
                                    String var50 = audioQuality;

                                    try {
                                       CoroutineScope $this$invokeSuspend_u24lambda_u241 = var46;
                                       int var58/* $VF was: $i$a$-runCatching-DesktopDiscordRpc$onPlaybackStateChanged$1$1 */ = 0;
                                       KizzyRPC var73 = DesktopDiscordRpc.rpc;
                                       if (var73 == null) {
                                          KizzyRPC var17 = new KizzyRPC(
                                             DesktopDiscordRpc._token.getValue(),
                                             DesktopPlatform.INSTANCE.isWindows() ? "Windows" : "Linux",
                                             "Discord Client",
                                             "desktop",
                                             "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) discord/0.0.83 Chrome/120.0.0.0 Electron/28.2.10 Safari/537.36",
                                             DesktopDiscordRpc.INSTANCE.superProperties()
                                          );
                                          KizzyRPC itxx = var17;
                                          int var19/* $VF was: $i$a$-also-DesktopDiscordRpc$onPlaybackStateChanged$1$1$client$1 */ = 0;
                                          DesktopDiscordRpc.rpc = itxx;
                                          var73 = var17;
                                       }

                                       KizzyRPC client = var73;
                                       String var60 = DesktopDiscordSettings.INSTANCE.getActivityName().getValue();
                                       if (StringsKt.isBlank(var60)) {
                                          int var62/* $VF was: $i$a$-ifBlank-DesktopDiscordRpc$onPlaybackStateChanged$1$1$1 */ = 0;
                                          var72 = "BitChord";
                                       } else {
                                          var72 = var60;
                                       }

                                       String var59;
                                       String var63;
                                       label113: {
                                          var59 = var72;
                                          var60 = var47.getArtist();
                                          var63 = DesktopDiscordRpc.INSTANCE.watchUrl(var47);
                                          var72 = ModelsKt.artworkAt(var47, 480);
                                          if (var72 != null) {
                                             String var22 = var72;
                                             String itxx = var22;
                                             int var24/* $VF was: $i$a$-takeIf-DesktopDiscordRpc$onPlaybackStateChanged$1$1$2 */ = 0;
                                             var72 = StringsKt.startsWith$default(itxx, "http", false, 2, null) ? var22 : null;
                                             if (var72 != null) {
                                                break label113;
                                             }
                                          }

                                          var72 = "https://raw.githubusercontent.com/kushagrasinghx/BitChord/main/app/src/main/ic_launcher-playstore.png";
                                       }

                                       Object var31 = null;
                                       byte var32 = 2;
                                       Object var33 = null;
                                       String var34 = var72;
                                       ExternalImage var64 = new ExternalImage(var34, (String)var33, var32, (DefaultConstructorMarker)var31);
                                       var72 = var50;
                                       if (var50 == null) {
                                          var72 = var47.getAlbumName();
                                       }

                                       String var21;
                                       List var25;
                                       label126: {
                                          var21 = var72;
                                          List var66 = DesktopDiscordRpc.INSTANCE.buttonLabels(var47);
                                          List itxx = var66;
                                          int var71/* $VF was: $i$a$-takeIf-DesktopDiscordRpc$onPlaybackStateChanged$1$1$3 */ = 0;
                                          var25 = !itxx.isEmpty() ? var66 : null;
                                          String var69 = DesktopDiscordSettings.INSTANCE.getActivityType().getValue();
                                          switch (var69.hashCode()) {
                                             case -1408959708:
                                                if (var69.equals("competing")) {
                                                   var78 = Type.COMPETING;
                                                   break label126;
                                                }
                                                break;
                                             case -493563858:
                                                if (var69.equals("playing")) {
                                                   var78 = Type.PLAYING;
                                                   break label126;
                                                }
                                                break;
                                             case 545156275:
                                                if (var69.equals("watching")) {
                                                   var78 = Type.WATCHING;
                                                   break label126;
                                                }
                                          }

                                          var78 = Type.LISTENING;
                                       }

                                       Type var67 = var78;
                                       StatusDisplayType var70 = DesktopDiscordSettings.INSTANCE.getUseDetails().getValue()
                                          ? StatusDisplayType.DETAILS
                                          : StatusDisplayType.STATE;
                                       long var26 = now - elapsed;
                                       long var28 = now + remaining;
                                       String var30 = DesktopDiscordSettings.INSTANCE.getStatus().getValue();
                                       RpcImage var10006 = var64;
                                       Long var10011 = Boxing.boxLong(var26);
                                       Long var10012 = Boxing.boxLong(var28);
                                       Long var10018 = Boxing.boxLong(now);
                                       this.L$0 = SpillingKt.nullOutSpilledVariable($this$invokeSuspend_u24lambda_u240);
                                       this.L$1 = SpillingKt.nullOutSpilledVariable(title);
                                       this.L$2 = SpillingKt.nullOutSpilledVariable(local);
                                       this.L$3 = SpillingKt.nullOutSpilledVariable($this$invokeSuspend_u24lambda_u241);
                                       this.L$4 = SpillingKt.nullOutSpilledVariable(client);
                                       this.J$0 = now;
                                       this.J$1 = elapsed;
                                       this.J$2 = remaining;
                                       this.I$0 = var58/* $VF was: $i$a$-runCatching-DesktopDiscordRpc$onPlaybackStateChanged$1$1 */;
                                       this.label = 1;
                                       var72 = (String)KizzyRPC.setActivity$default(
                                          client,
                                          var59,
                                          var60,
                                          null,
                                          title,
                                          var63,
                                          var10006,
                                          null,
                                          var21,
                                          null,
                                          var25,
                                          var10011,
                                          var10012,
                                          var67,
                                          var70,
                                          null,
                                          "1411019391843172514",
                                          var30,
                                          var10018,
                                          this,
                                          16644,
                                          null
                                       );
                                    } catch (Throwable var39) {
                                       Object var53 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var39));
                                       return Unit.INSTANCE;
                                    }

                                    if (var72 == var35) {
                                       return var35;
                                    }
                                    break;
                                 case 1:
                                    int var15/* $VF was: $i$a$-runCatching-DesktopDiscordRpc$onPlaybackStateChanged$1$1 */ = this.I$0;
                                    long remaining = this.J$2;
                                    long elapsed = this.J$1;
                                    long now = this.J$0;
                                    KizzyRPC client = (KizzyRPC)this.L$4;
                                    CoroutineScope $this$invokeSuspend_u24lambda_u241 = (CoroutineScope)this.L$3;
                                    DesktopDiscordIpc local = (DesktopDiscordIpc)this.L$2;
                                    String title = (String)this.L$1;

                                    try {
                                       ResultKt.throwOnFailure($result);
                                       break;
                                    } catch (Throwable var38) {
                                       $this$invokeSuspend_u24lambda_u241 = (CoroutineScope)Result.constructor_impl/* $VF was: constructor-impl */(
                                          ResultKt.createFailure(var38)
                                       );
                                       return Unit.INSTANCE;
                                    }
                                 default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              try {
                                 Object var56 = Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
                              } catch (Throwable var36) {
                                 Object var55 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var36));
                              }

                              return Unit.INSTANCE;
                           }

                           @Override
                           public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                              Function2 var3 = new <anonymous constructor>((long)$completion);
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
            } else {
               this.clear();
            }
         }
      }
   }

   public final void clear() {
      lastKey = null;
      DesktopDiscordRpc var1 = this;

      try {
         DesktopDiscordRpc $this$clear_u24lambda_u240 = var1;
         int var3/* $VF was: $i$a$-runCatching-DesktopDiscordRpc$clear$1 */ = 0;
         Unit var10000;
         if (ipc != null) {
            ipc.setActivity(null);
            var10000 = Unit.INSTANCE;
         } else {
            var10000 = null;
         }

         $this$clear_u24lambda_u240 = (DesktopDiscordRpc)Result.constructor_impl/* $VF was: constructor-impl */(var10000);
      } catch (Throwable var4) {
         Object $this$clear_u24lambda_u240 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var4));
      }

      if (rpc != null) {
         rpc.closeRPC();
      }

      rpc = null;
   }

   private final JsonObject ipcActivity(Song song, String title, long startMs, long endMs, String audioQuality) {
      int $i$f$buildJsonObject = 0;
      JsonObjectBuilder builder$iv = new JsonObjectBuilder();
      JsonObjectBuilder $this$ipcActivity_u24lambda_u240 = builder$iv;
      int var11/* $VF was: $i$a$-buildJsonObject-DesktopDiscordRpc$ipcActivity$1 */ = 0;
      JsonElementBuildersKt.put(
         $this$ipcActivity_u24lambda_u240, "type", DesktopDiscordSettings.INSTANCE.activityNumber(DesktopDiscordSettings.INSTANCE.getActivityType().getValue())
      );
      Object var12 = DesktopDiscordSettings.INSTANCE.getActivityName().getValue();
      String p0 = (String)var12;
      int var14/* $VF was: $i$a$-takeIf-DesktopDiscordRpc$ipcActivity$1$1 */ = 0;
      String var10000 = (String)(!StringsKt.isBlank(p0) ? var12 : null);
      if (var10000 != null) {
         p0 = var10000;
         var14/* $VF was: $i$a$-takeIf-DesktopDiscordRpc$ipcActivity$1$1 */ = 0;
         JsonElementBuildersKt.put($this$ipcActivity_u24lambda_u240, "name", p0);
      }

      JsonElementBuildersKt.put($this$ipcActivity_u24lambda_u240, "details", title);
      JsonElementBuildersKt.put($this$ipcActivity_u24lambda_u240, "state", song.getArtist());
      JsonElementBuildersKt.put($this$ipcActivity_u24lambda_u240, "status_display_type", DesktopDiscordSettings.INSTANCE.getUseDetails().getValue() ? 1 : 2);
      JsonElementBuildersKt.putJsonObject($this$ipcActivity_u24lambda_u240, "timestamps", DesktopDiscordRpc::ipcActivity$lambda$0$1);
      JsonElementBuildersKt.putJsonObject($this$ipcActivity_u24lambda_u240, "assets", DesktopDiscordRpc::ipcActivity$lambda$0$2);
      List labels = INSTANCE.buttonLabels(song);
      if (!labels.isEmpty()) {
         JsonElementBuildersKt.putJsonArray($this$ipcActivity_u24lambda_u240, "buttons", DesktopDiscordRpc::ipcActivity$lambda$0$3);
      }

      return builder$iv.build();
   }

   private final List<Pair<String, String>> buttonLabels(Song song) {
      List var2 = CollectionsKt.createListBuilder();
      List $this$buttonLabels_u24lambda_u240 = var2;
      int var4/* $VF was: $i$a$-buildList-DesktopDiscordRpc$buttonLabels$1 */ = 0;
      DesktopDiscordSettings settings = DesktopDiscordSettings.INSTANCE;
      if (settings.getButton1Visible().getValue()) {
         CharSequence var6 = settings.getButton1Text().getValue();
         CharSequence var10000;
         if (var6.length() == 0) {
            int var7/* $VF was: $i$a$-ifEmpty-DesktopDiscordRpc$buttonLabels$1$text$1 */ = 0;
            var10000 = "Listen on YouTube Music";
         } else {
            var10000 = var6;
         }

         String text = (String)var10000;
         $this$buttonLabels_u24lambda_u240.add(
            TuplesKt.to(settings.resolveVariables(text, song.getTitle(), song.getArtist(), song.getAlbumName()), INSTANCE.watchUrl(song))
         );
      }

      if (settings.getButton2Visible().getValue()) {
         CharSequence var9 = settings.getButton2Text().getValue();
         CharSequence var12;
         if (var9.length() == 0) {
            int var10/* $VF was: $i$a$-ifEmpty-DesktopDiscordRpc$buttonLabels$1$text$2 */ = 0;
            var12 = "Visit BitChord";
         } else {
            var12 = var9;
         }

         String text = (String)var12;
         $this$buttonLabels_u24lambda_u240.add(
            TuplesKt.to(settings.resolveVariables(text, song.getTitle(), song.getArtist(), song.getAlbumName()), "https://github.com/kushagrasinghx/BitChord")
         );
      }

      return CollectionsKt.build(var2);
   }

   private final String getSuperProperties() {
      Lazy var1 = superProperties$delegate;
      Object var10000 = var1.getValue();
      Intrinsics.checkNotNullExpressionValue(var10000, "getValue(...)");
      return (String)var10000;
   }

   private final String superProperties() {
      return this.getSuperProperties();
   }

   private final String watchUrl(Song song) {
      return "https://music.youtube.com/watch?v=" + song.getVideoId();
   }

   private static final Unit ipcActivity$lambda$0$1(long $startMs, long $endMs, JsonObjectBuilder $this$putJsonObject) {
      Intrinsics.checkNotNullParameter($this$putJsonObject, "$this$putJsonObject");
      JsonElementBuildersKt.put($this$putJsonObject, "start", $startMs);
      JsonElementBuildersKt.put($this$putJsonObject, "end", $endMs);
      return Unit.INSTANCE;
   }

   private static final Unit ipcActivity$lambda$0$2(Song $song, String $audioQuality, JsonObjectBuilder $this$putJsonObject) {
      String var12;
      JsonObjectBuilder var10000;
      String var10001;
      label25: {
         Intrinsics.checkNotNullParameter($this$putJsonObject, "$this$putJsonObject");
         var10000 = $this$putJsonObject;
         var10001 = "large_image";
         var12 = ModelsKt.artworkAt($song, 480);
         if (var12 != null) {
            String it = var12;
            String var4 = it;
            String var7 = "large_image";
            JsonObjectBuilder var6 = $this$putJsonObject;
            int var5/* $VF was: $i$a$-takeIf-DesktopDiscordRpc$ipcActivity$1$4$1 */ = 0;
            boolean var8 = StringsKt.startsWith$default(var4, "http", false, 2, null);
            var10000 = var6;
            var10001 = var7;
            var12 = var8 ? it : null;
            if ((var8 ? it : null) != null) {
               break label25;
            }
         }

         var12 = "https://raw.githubusercontent.com/kushagrasinghx/BitChord/main/app/src/main/ic_launcher-playstore.png";
      }

      JsonElementBuildersKt.put(var10000, var10001, var12);
      String var11 = $audioQuality;
      if ($audioQuality == null) {
         var11 = $song.getAlbumName();
      }

      if (var11 != null) {
         String it = var11;
         int var10/* $VF was: $i$a$-let-DesktopDiscordRpc$ipcActivity$1$4$2 */ = 0;
         JsonElementBuildersKt.put($this$putJsonObject, "large_text", it);
      }

      return Unit.INSTANCE;
   }

   private static final Unit ipcActivity$lambda$0$3(List $labels, JsonArrayBuilder $this$putJsonArray) {
      Intrinsics.checkNotNullParameter($this$putJsonArray, "$this$putJsonArray");
      Iterable $this$forEach$iv = $labels;
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         Pair var6 = (Pair)element$iv;
         int var7/* $VF was: $i$a$-forEach-DesktopDiscordRpc$ipcActivity$1$5$1 */ = 0;
         String label = (String)var6.component1();
         String url = (String)var6.component2();
         int $i$f$buildJsonObject = 0;
         JsonObjectBuilder builder$iv = new JsonObjectBuilder();
         JsonObjectBuilder $this$ipcActivity_u24lambda_u240_u243_u240_u240 = builder$iv;
         JsonArrayBuilder var13 = $this$putJsonArray;
         int var14/* $VF was: $i$a$-buildJsonObject-DesktopDiscordRpc$ipcActivity$1$5$1$1 */ = 0;
         JsonElementBuildersKt.put($this$ipcActivity_u24lambda_u240_u243_u240_u240, "label", label);
         JsonElementBuildersKt.put($this$ipcActivity_u24lambda_u240_u243_u240_u240, "url", url);
         var13.add(builder$iv.build());
      }

      return Unit.INSTANCE;
   }

   private static final String superProperties_delegate$lambda$0() {
      Pair[] json = new Pair[]{
         TuplesKt.to("os", DesktopPlatform.INSTANCE.isWindows() ? "Windows" : "Linux"),
         TuplesKt.to("browser", "Discord Client"),
         TuplesKt.to("device", ""),
         TuplesKt.to("system_locale", Locale.getDefault().toString()),
         TuplesKt.to("client_version", "0.0.83"),
         TuplesKt.to("release_channel", "stable"),
         TuplesKt.to("client_build_number", "352675"),
         TuplesKt.to("device_vendor_id", UUID.randomUUID().toString()),
         TuplesKt.to("client_uuid", UUID.randomUUID().toString()),
         TuplesKt.to("client_launch_id", UUID.randomUUID().toString())
      };
      Map fields = MapsKt.mapOf(json);
      Map $this$mapValues$iv = fields;
      int $i$f$mapValues = 0;
      Map $this$mapValuesTo$iv$iv = $this$mapValues$iv;
      Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
      int $i$f$mapValuesTo = 0;
      Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
      Map destination$iv$iv$iv = destination$iv$iv;
      int $i$f$associateByTo = 0;

      for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
         Entry it$iv$iv = (Entry)element$iv$iv$iv;
         Map var13 = destination$iv$iv$iv;
         int var14/* $VF was: $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv */ = 0;
         Object var10001 = it$iv$iv.getKey();
         Entry var15 = (Entry)element$iv$iv$iv;
         Object var20 = var10001;
         Map var19 = var13;
         int var16/* $VF was: $i$a$-mapValues-DesktopDiscordRpc$superProperties$2$json$1 */ = 0;
         String key = (String)var15.getKey();
         String value = (String)var15.getValue();
         JsonPrimitive var21 = Intrinsics.areEqual(key, "client_build_number")
            ? JsonElementKt.JsonPrimitive(Integer.parseInt(value))
            : JsonElementKt.JsonPrimitive(value);
         var19.put(var20, var21);
      }

      Map var22 = destination$iv$iv$iv;
      JsonObject jsonx = new JsonObject(var22);
      Encoder var10000 = Base64.getEncoder();
      String var24 = Json.Default.encodeToString(JsonObject.Companion.serializer(), jsonx);
      byte[] var25 = var24.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(var25, "getBytes(...)");
      return var10000.encodeToString(var25);
   }
}
