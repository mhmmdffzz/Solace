package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.innertube.InnerTubeXResolver;
import com.music.bitchord.data.model.Song;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\bJ\b\u0010\u001e\u001a\u00020\u0005H\u0002J\b\u0010\u001f\u001a\u00020\u0019H\u0002J&\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0086@¢\u0006\u0004\b'\u0010(J \u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u0005H\u0002J\u0016\u0010-\u001a\u0004\u0018\u00010\u0005*\u00020.2\u0006\u0010/\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\nR\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001b¨\u00060",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopYtDlpResolver;",
         "",
         "<init>",
         "()V",
         "BUNDLED_EXE",
         "",
         "KEY_ENABLED",
         "supported",
         "",
         "getSupported",
         "()Z",
         "enabledPref",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "enabledSetting",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getEnabledSetting",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "enabled",
         "getEnabled",
         "setEnabled",
         "",
         "value",
         "json",
         "Lkotlinx/serialization/json/Json;",
         "toolHome",
         "Ljava/nio/file/Path;",
         "getToolHome",
         "()Ljava/nio/file/Path;",
         "toolHome$delegate",
         "Lkotlin/Lazy;",
         "exePath",
         "unpackBundled",
         "resolve",
         "Lkotlin/Result;",
         "Lcom/music/bitchord/desktop/DesktopStream;",
         "song",
         "Lcom/music/bitchord/data/model/Song;",
         "maxKbps",
         "",
         "resolve-0E7RQCE",
         "(Lcom/music/bitchord/data/model/Song;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "query",
         "exe",
         "videoId",
         "selector",
         "string",
         "Lkotlinx/serialization/json/JsonObject;",
         "key",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopYtDlpResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopYtDlpResolver.kt\ncom/music/bitchord/desktop/DesktopYtDlpResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,180:1\n1#2:181\n1#2:193\n139#3,10:182\n221#3:192\n222#3:194\n149#3:195\n128#4,2:196\n*S KotlinDebug\n*F\n+ 1 DesktopYtDlpResolver.kt\ncom/music/bitchord/desktop/DesktopYtDlpResolver\n*L\n125#1:193\n125#1:182,10\n125#1:192\n125#1:194\n125#1:195\n174#1:196,2\n*E\n"
)
public final class DesktopYtDlpResolver {
   @NotNull
   public static final DesktopYtDlpResolver INSTANCE = new DesktopYtDlpResolver();
   @NotNull
   private static final String BUNDLED_EXE = "/yt-dlp/yt-dlp.exe";
   @NotNull
   public static final String KEY_ENABLED = "ytdlp_extractor";
   @NotNull
   private static final MutableStateFlow<Boolean> enabledPref = StateFlowKt.MutableStateFlow(new DesktopPersistence().boolean("ytdlp_extractor", true));
   @NotNull
   private static final StateFlow<Boolean> enabledSetting = enabledPref;
   @NotNull
   private static final Json json = JsonKt.Json$default(null, DesktopYtDlpResolver::json$lambda$0, 1, null);
   @NotNull
   private static final Lazy toolHome$delegate = LazyKt.lazy(DesktopYtDlpResolver::toolHome_delegate$lambda$0);
   public static final int $stable = 8;

   private DesktopYtDlpResolver() {
   }

   public final boolean getSupported() {
      String var10000 = System.getProperty("bitchord.ytdlp", "");
      Intrinsics.checkNotNullExpressionValue(var10000, "getProperty(...)");
      return !StringsKt.isBlank(var10000) || this.getClass().getResource("/yt-dlp/yt-dlp.exe") != null;
   }

   @NotNull
   public final StateFlow<Boolean> getEnabledSetting() {
      return enabledSetting;
   }

   public final boolean getEnabled() {
      return this.getSupported() && enabledPref.getValue();
   }

   public final void setEnabled(boolean value) {
      DesktopPersistence persistence = new DesktopPersistence();
      persistence.saveBoolean("ytdlp_extractor", value);
      DesktopYtDlpResolver var3 = this;

      try {
         DesktopYtDlpResolver $this$setEnabled_u24lambda_u240 = var3;
         int var5/* $VF was: $i$a$-runCatching-DesktopYtDlpResolver$setEnabled$1 */ = 0;
         persistence.getPreferences$desktopApp().flush();
         $this$setEnabled_u24lambda_u240 = (DesktopYtDlpResolver)Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
      } catch (Throwable var6) {
         Object $this$setEnabled_u24lambda_u240 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var6));
      }

      enabledPref.setValue(value);
      InnerTubeXResolver.INSTANCE.setAutoPrewarm(!this.getEnabled());
   }

   private final Path getToolHome() {
      Lazy var1 = toolHome$delegate;
      Object var10000 = var1.getValue();
      Intrinsics.checkNotNullExpressionValue(var10000, "getValue(...)");
      return (Path)var10000;
   }

   private final String exePath() {
      String it = System.getProperty("bitchord.ytdlp", "");
      int var2/* $VF was: $i$a$-let-DesktopYtDlpResolver$exePath$1 */ = 0;
      Intrinsics.checkNotNull(it);
      return !StringsKt.isBlank(it) ? it : this.unpackBundled().toString();
   }

   private final Path unpackBundled() {
      String name = StringsKt.substringAfterLast$default("/yt-dlp/yt-dlp.exe", '/', null, 2, null);
      Path target = this.getToolHome().resolve(name);
      InputStream var10000 = this.getClass().getResourceAsStream("/yt-dlp/yt-dlp.exe");
      if (var10000 == null) {
         throw new IllegalStateException("/yt-dlp/yt-dlp.exe is missing from this build".toString());
      }

      InputStream stream = var10000;
      var var4 = stream;
      Throwable var5 = null;

      try {
         InputStream input = var4;
         int var7/* $VF was: $i$a$-use-DesktopYtDlpResolver$unpackBundled$1 */ = 0;
         URL var22 = INSTANCE.getClass().getResource("/yt-dlp/yt-dlp.exe");
         URLConnection connection = var22 != null ? var22.openConnection() : null;
         long expected = connection != null ? connection.getContentLengthLong() : -1L;
         long builtAt = connection != null ? connection.getLastModified() : 0L;
         if (Files.exists(target) && expected > 0L && Files.size(target) == expected && Files.getLastModifiedTime(target).toMillis() >= builtAt) {
            Intrinsics.checkNotNull(target);
            return target;
         }

         Path partial = INSTANCE.getToolHome().resolve(name + ".partial");
         CopyOption[] var14 = new CopyOption[]{StandardCopyOption.REPLACE_EXISTING};
         Files.copy(input, partial, var14);
         var14 = new CopyOption[]{StandardCopyOption.REPLACE_EXISTING};
         Files.move(partial, target, var14);
         boolean var20 = target.toFile().setExecutable(true);
      } catch (Throwable var18) {
         var5 = var18;
         throw var18;
      } finally {
         CloseableKt.closeFinally(var4, var5);
      }

      Intrinsics.checkNotNull(target);
      return target;
   }

   @Nullable
   public final Object resolve_0E7RQCE/* $VF was: resolve-0E7RQCE */(
      @NotNull Song param1, int param2, @NotNull Continuation<? super Result<DesktopStream>> param3
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 3
      // 001: instanceof com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1
      // 004: ifeq 029
      // 007: aload 3
      // 008: checkcast com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1
      // 00b: astore 34
      // 00d: aload 34
      // 00f: getfield com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.label I
      // 012: ldc_w -2147483648
      // 015: iand
      // 016: ifeq 029
      // 019: aload 34
      // 01b: dup
      // 01c: getfield com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.label I
      // 01f: ldc_w -2147483648
      // 022: isub
      // 023: putfield com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.label I
      // 026: goto 034
      // 029: new com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1
      // 02c: dup
      // 02d: aload 0
      // 02e: aload 3
      // 02f: invokespecial com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.<init> (Lcom/music/bitchord/desktop/DesktopYtDlpResolver;Lkotlin/coroutines/Continuation;)V
      // 032: astore 34
      // 034: aload 34
      // 036: getfield com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.result Ljava/lang/Object;
      // 039: astore 33
      // 03b: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 03e: astore 35
      // 040: aload 34
      // 042: getfield com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.label I
      // 045: tableswitch 794 0 1 23 178
      // 05c: aload 33
      // 05e: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 061: aload 0
      // 062: astore 4
      // 064: nop
      // 065: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 068: pop
      // 069: aload 4
      // 06b: checkcast com/music/bitchord/desktop/DesktopYtDlpResolver
      // 06e: astore 5
      // 070: bipush 0
      // 071: istore 6
      // 073: iload 2
      // 074: ldc_w 2147483647
      // 077: if_icmpge 083
      // 07a: iload 2
      // 07b: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "bestaudio[abr<=\u0001]/bestaudio/best" ]
      // 080: goto 086
      // 083: ldc_w "bestaudio/best"
      // 086: astore 7
      // 088: aload 5
      // 08a: astore 8
      // 08c: nop
      // 08d: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 090: pop
      // 091: aload 8
      // 093: astore 9
      // 095: bipush 0
      // 096: istore 10
      // 098: invokestatic kotlinx/coroutines/Dispatchers.getIO ()Lkotlinx/coroutines/CoroutineDispatcher;
      // 09b: checkcast kotlin/coroutines/CoroutineContext
      // 09e: new com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$2$output$1$1
      // 0a1: dup
      // 0a2: aload 9
      // 0a4: aload 1
      // 0a5: aload 7
      // 0a7: aconst_null
      // 0a8: invokespecial com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$2$output$1$1.<init> (Lcom/music/bitchord/desktop/DesktopYtDlpResolver;Lcom/music/bitchord/data/model/Song;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
      // 0ab: checkcast kotlin/jvm/functions/Function2
      // 0ae: aload 34
      // 0b0: aload 34
      // 0b2: aload 1
      // 0b3: putfield com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.L$0 Ljava/lang/Object;
      // 0b6: aload 34
      // 0b8: aload 5
      // 0ba: putfield com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.L$1 Ljava/lang/Object;
      // 0bd: aload 34
      // 0bf: aload 7
      // 0c1: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 0c4: putfield com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.L$2 Ljava/lang/Object;
      // 0c7: aload 34
      // 0c9: aload 9
      // 0cb: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 0ce: putfield com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.L$3 Ljava/lang/Object;
      // 0d1: aload 34
      // 0d3: iload 2
      // 0d4: putfield com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.I$0 I
      // 0d7: aload 34
      // 0d9: iload 6
      // 0db: putfield com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.I$1 I
      // 0de: aload 34
      // 0e0: iload 10
      // 0e2: putfield com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.I$2 I
      // 0e5: aload 34
      // 0e7: bipush 1
      // 0e8: putfield com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.label I
      // 0eb: invokestatic kotlinx/coroutines/BuildersKt.withContext (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 0ee: dup
      // 0ef: aload 35
      // 0f1: if_acmpne 13a
      // 0f4: aload 35
      // 0f6: areturn
      // 0f7: aload 34
      // 0f9: getfield com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.I$2 I
      // 0fc: istore 10
      // 0fe: aload 34
      // 100: getfield com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.I$1 I
      // 103: istore 6
      // 105: aload 34
      // 107: getfield com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.I$0 I
      // 10a: istore 2
      // 10b: aload 34
      // 10d: getfield com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.L$3 Ljava/lang/Object;
      // 110: checkcast com/music/bitchord/desktop/DesktopYtDlpResolver
      // 113: astore 9
      // 115: aload 34
      // 117: getfield com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.L$2 Ljava/lang/Object;
      // 11a: checkcast java/lang/String
      // 11d: astore 7
      // 11f: aload 34
      // 121: getfield com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.L$1 Ljava/lang/Object;
      // 124: checkcast com/music/bitchord/desktop/DesktopYtDlpResolver
      // 127: astore 5
      // 129: aload 34
      // 12b: getfield com/music/bitchord/desktop/DesktopYtDlpResolver$resolve$1.L$0 Ljava/lang/Object;
      // 12e: checkcast com/music/bitchord/data/model/Song
      // 131: astore 1
      // 132: nop
      // 133: aload 33
      // 135: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 138: aload 33
      // 13a: checkcast java/lang/String
      // 13d: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 140: astore 9
      // 142: goto 155
      // 145: astore 10
      // 147: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 14a: pop
      // 14b: aload 10
      // 14d: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 150: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 153: astore 9
      // 155: aload 9
      // 157: astore 8
      // 159: aload 8
      // 15b: invokestatic kotlin/Result.exceptionOrNull-impl (Ljava/lang/Object;)Ljava/lang/Throwable;
      // 15e: dup
      // 15f: ifnonnull 168
      // 162: pop
      // 163: aload 8
      // 165: goto 190
      // 168: astore 9
      // 16a: bipush 0
      // 16b: istore 10
      // 16d: aload 9
      // 16f: instanceof java/util/concurrent/CancellationException
      // 172: ifeq 178
      // 175: aload 9
      // 177: athrow
      // 178: new java/lang/IllegalStateException
      // 17b: dup
      // 17c: aload 1
      // 17d: invokevirtual com/music/bitchord/data/model/Song.getVideoId ()Ljava/lang/String;
      // 180: aload 9
      // 182: invokevirtual java/lang/Throwable.getMessage ()Ljava/lang/String;
      // 185: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "yt-dlp failed for \u0001: \u0001" ]
      // 18a: aload 9
      // 18c: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 18f: athrow
      // 190: checkcast java/lang/String
      // 193: astore 11
      // 195: getstatic com/music/bitchord/desktop/DesktopYtDlpResolver.json Lkotlinx/serialization/json/Json;
      // 198: aload 11
      // 19a: invokevirtual kotlinx/serialization/json/Json.parseToJsonElement (Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
      // 19d: invokestatic kotlinx/serialization/json/JsonElementKt.getJsonObject (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonObject;
      // 1a0: astore 8
      // 1a2: aload 5
      // 1a4: aload 8
      // 1a6: ldc_w "url"
      // 1a9: invokespecial com/music/bitchord/desktop/DesktopYtDlpResolver.string (Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;
      // 1ac: dup
      // 1ad: ifnonnull 1bc
      // 1b0: pop
      // 1b1: new java/lang/IllegalStateException
      // 1b4: dup
      // 1b5: ldc_w "yt-dlp returned no URL"
      // 1b8: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 1bb: athrow
      // 1bc: astore 9
      // 1be: aload 8
      // 1c0: ldc_w "http_headers"
      // 1c3: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 1c6: astore 12
      // 1c8: aload 12
      // 1ca: instanceof kotlinx/serialization/json/JsonObject
      // 1cd: ifeq 1d8
      // 1d0: aload 12
      // 1d2: checkcast kotlinx/serialization/json/JsonObject
      // 1d5: goto 1d9
      // 1d8: aconst_null
      // 1d9: astore 13
      // 1db: aload 13
      // 1dd: ifnull 297
      // 1e0: aload 13
      // 1e2: checkcast java/util/Map
      // 1e5: astore 14
      // 1e7: nop
      // 1e8: bipush 0
      // 1e9: istore 15
      // 1eb: aload 14
      // 1ed: astore 16
      // 1ef: new java/util/ArrayList
      // 1f2: dup
      // 1f3: invokespecial java/util/ArrayList.<init> ()V
      // 1f6: checkcast java/util/Collection
      // 1f9: astore 17
      // 1fb: bipush 0
      // 1fc: istore 18
      // 1fe: aload 16
      // 200: astore 19
      // 202: bipush 0
      // 203: istore 20
      // 205: aload 19
      // 207: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 20c: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 211: astore 21
      // 213: aload 21
      // 215: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 21a: ifeq 287
      // 21d: aload 21
      // 21f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 224: checkcast java/util/Map$Entry
      // 227: astore 22
      // 229: aload 22
      // 22b: astore 23
      // 22d: bipush 0
      // 22e: istore 24
      // 230: aload 23
      // 232: astore 25
      // 234: bipush 0
      // 235: istore 26
      // 237: aload 25
      // 239: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 23e: checkcast java/lang/String
      // 241: astore 27
      // 243: aload 25
      // 245: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 24a: checkcast kotlinx/serialization/json/JsonElement
      // 24d: astore 28
      // 24f: aload 28
      // 251: invokestatic kotlinx/serialization/json/JsonElementKt.getJsonPrimitive (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
      // 254: invokestatic kotlinx/serialization/json/JsonElementKt.getContentOrNull (Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/String;
      // 257: dup
      // 258: ifnull 26a
      // 25b: astore 29
      // 25d: bipush 0
      // 25e: istore 30
      // 260: aload 27
      // 262: aload 29
      // 264: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
      // 267: goto 26c
      // 26a: pop
      // 26b: aconst_null
      // 26c: dup
      // 26d: ifnull 282
      // 270: astore 31
      // 272: bipush 0
      // 273: istore 32
      // 275: aload 17
      // 277: aload 31
      // 279: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 27e: pop
      // 27f: goto 283
      // 282: pop
      // 283: nop
      // 284: goto 213
      // 287: nop
      // 288: aload 17
      // 28a: checkcast java/util/List
      // 28d: nop
      // 28e: checkcast java/lang/Iterable
      // 291: invokestatic kotlin/collections/MapsKt.toMap (Ljava/lang/Iterable;)Ljava/util/Map;
      // 294: goto 298
      // 297: aconst_null
      // 298: dup
      // 299: ifnonnull 2a0
      // 29c: pop
      // 29d: invokestatic kotlin/collections/MapsKt.emptyMap ()Ljava/util/Map;
      // 2a0: astore 10
      // 2a2: aload 5
      // 2a4: aload 8
      // 2a6: ldc_w "acodec"
      // 2a9: invokespecial com/music/bitchord/desktop/DesktopYtDlpResolver.string (Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;
      // 2ac: dup
      // 2ad: ifnull 2d5
      // 2b0: astore 14
      // 2b2: aload 14
      // 2b4: astore 15
      // 2b6: bipush 0
      // 2b7: istore 16
      // 2b9: aload 15
      // 2bb: ldc_w "none"
      // 2be: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 2c1: ifne 2c8
      // 2c4: bipush 1
      // 2c5: goto 2c9
      // 2c8: bipush 0
      // 2c9: ifeq 2d1
      // 2cc: aload 14
      // 2ce: goto 2d7
      // 2d1: aconst_null
      // 2d2: goto 2d7
      // 2d5: pop
      // 2d6: aconst_null
      // 2d7: astore 13
      // 2d9: aload 5
      // 2db: aload 8
      // 2dd: ldc_w "abr"
      // 2e0: invokespecial com/music/bitchord/desktop/DesktopYtDlpResolver.string (Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;
      // 2e3: dup
      // 2e4: ifnull 2ee
      // 2e7: invokestatic kotlin/text/StringsKt.toDoubleOrNull (Ljava/lang/String;)Ljava/lang/Double;
      // 2ea: dup
      // 2eb: ifnonnull 305
      // 2ee: pop
      // 2ef: aload 5
      // 2f1: aload 8
      // 2f3: ldc_w "tbr"
      // 2f6: invokespecial com/music/bitchord/desktop/DesktopYtDlpResolver.string (Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;
      // 2f9: dup
      // 2fa: ifnull 303
      // 2fd: invokestatic kotlin/text/StringsKt.toDoubleOrNull (Ljava/lang/String;)Ljava/lang/Double;
      // 300: goto 305
      // 303: pop
      // 304: aconst_null
      // 305: astore 14
      // 307: aload 14
      // 309: ifnull 31a
      // 30c: aload 14
      // 30e: invokevirtual java/lang/Double.doubleValue ()D
      // 311: invokestatic kotlin/math/MathKt.roundToInt (D)I
      // 314: invokestatic kotlin/coroutines/jvm/internal/Boxing.boxInt (I)Ljava/lang/Integer;
      // 317: goto 31b
      // 31a: aconst_null
      // 31b: astore 12
      // 31d: new com/music/bitchord/desktop/DesktopStream
      // 320: dup
      // 321: aload 9
      // 323: new com/music/bitchord/desktop/DesktopStreamFormat
      // 326: dup
      // 327: aload 13
      // 329: aload 12
      // 32b: aconst_null
      // 32c: aconst_null
      // 32d: aconst_null
      // 32e: bipush 28
      // 330: aconst_null
      // 331: invokespecial com/music/bitchord/desktop/DesktopStreamFormat.<init> (Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
      // 334: aload 10
      // 336: ldc_w "youtube"
      // 339: bipush 0
      // 33a: aconst_null
      // 33b: aconst_null
      // 33c: bipush 1
      // 33d: bipush 112
      // 33f: aconst_null
      // 340: invokespecial com/music/bitchord/desktop/DesktopStream.<init> (Ljava/lang/String;Lcom/music/bitchord/desktop/DesktopStreamFormat;Ljava/util/Map;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
      // 343: nop
      // 344: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 347: astore 5
      // 349: goto 35c
      // 34c: astore 6
      // 34e: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 351: pop
      // 352: aload 6
      // 354: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 357: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 35a: astore 5
      // 35c: aload 5
      // 35e: areturn
      // 35f: new java/lang/IllegalStateException
      // 362: dup
      // 363: ldc_w "call to 'resume' before 'invoke' with coroutine"
      // 366: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 369: athrow
      // try (54 -> 99): 137 java/lang/Throwable
      // try (129 -> 136): 137 java/lang/Throwable
      // try (36 -> 99): 373 java/lang/Throwable
      // try (129 -> 372): 373 java/lang/Throwable
   }

   private final String query(String exe, String videoId, String selector) {
      String[] stdout = new String[]{exe, "-j", "--no-playlist", "--no-warnings", "-f", selector, "https://www.youtube.com/watch?v=" + videoId};
      Process process = new ProcessBuilder(stdout).redirectErrorStream(false).start();
      StringBuilder stdoutx = new StringBuilder();
      StringBuilder stderr = new StringBuilder();
      Thread outThread = new Thread(DesktopYtDlpResolver::query$lambda$0);
      Thread errThread = new Thread(DesktopYtDlpResolver::query$lambda$1);
      outThread.setDaemon(true);
      errThread.setDaemon(true);
      outThread.start();
      errThread.start();
      boolean finished = process.waitFor(45L, TimeUnit.SECONDS);
      if (!finished) {
         process.destroyForcibly();
         throw new IllegalStateException("yt-dlp timed out");
      }

      outThread.join(2000L);
      errThread.join(2000L);
      String var10000 = stdoutx.toString();
      Intrinsics.checkNotNullExpressionValue(var10000, "toString(...)");
      String out = var10000;
      if (process.exitValue() == 0 && !StringsKt.isBlank(out)) {
         Sequence $this$first$iv = StringsKt.lineSequence(out);
         int $i$f$first = 0;

         for (Object element$iv : $this$first$iv) {
            String it = (String)element$iv;
            int var16/* $VF was: $i$a$-first-DesktopYtDlpResolver$query$1 */ = 0;
            if (!StringsKt.isBlank(it)) {
               return (String)element$iv;
            }
         }

         throw new NoSuchElementException("Sequence contains no element matching the predicate.");
      } else {
         int var10002 = process.exitValue();
         String var10003 = stderr.toString();
         Intrinsics.checkNotNullExpressionValue(var10003, "toString(...)");
         throw new IllegalStateException("yt-dlp exit " + var10002 + ": " + StringsKt.take(StringsKt.trim(var10003).toString(), 300));
      }
   }

   private final String string(JsonObject $this$string, String key) {
      Object var3 = $this$string.get((Object)key);
      return (var3 instanceof JsonPrimitive ? (JsonPrimitive)var3 : null) != null
         ? JsonElementKt.getContentOrNull(var3 instanceof JsonPrimitive ? (JsonPrimitive)var3 : null)
         : null;
   }

   private static final Unit json$lambda$0(JsonBuilder $this$Json) {
      Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
      $this$Json.setIgnoreUnknownKeys(true);
      return Unit.INSTANCE;
   }

   private static final Path toolHome_delegate$lambda$0() {
      String var8;
      label21: {
         var8 = System.getenv("XDG_DATA_HOME");
         if (var8 != null) {
            String var3 = var8;
            String it = var3;
            int var5/* $VF was: $i$a$-takeIf-DesktopYtDlpResolver$toolHome$2$base$1 */ = 0;
            var8 = !StringsKt.isBlank(it) ? var3 : null;
            if (var8 != null) {
               break label21;
            }
         }

         var8 = System.getProperty("user.home") + "/.local/share";
      }

      String base = var8;
      String[] var1 = new String[]{"bitchord", "tools"};
      Path var6 = Path.of(base, var1);
      Path it = var6;
      int var7/* $VF was: $i$a$-also-DesktopYtDlpResolver$toolHome$2$1 */ = 0;
      Files.createDirectories(it);
      return var6;
   }

   private static final Unit query$lambda$0$0$0(StringBuilder $stdout, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      $stdout.append(it).append('\n');
      return Unit.INSTANCE;
   }

   private static final Unit query$lambda$1$0$0(StringBuilder $stderr, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      $stderr.append(it).append('\n');
      return Unit.INSTANCE;
   }

   private static final void query$lambda$0(Process $process, StringBuilder $stdout) {
      DesktopYtDlpResolver $this$query_u24lambda_u240_u240 = INSTANCE;

      try {
         int var4/* $VF was: $i$a$-runCatching-DesktopYtDlpResolver$query$outThread$1$1 */ = 0;
         InputStream var10000 = $process.getInputStream();
         Intrinsics.checkNotNullExpressionValue(var10000, "getInputStream(...)");
         InputStream var5 = var10000;
         Charset var6 = Charsets.UTF_8;
         Reader var7 = new InputStreamReader(var5, var6);
         short var8 = 8192;
         TextStreamsKt.forEachLine(
            var7 instanceof BufferedReader ? (BufferedReader)var7 : new BufferedReader(var7, var8), DesktopYtDlpResolver::query$lambda$0$0$0
         );
         Object var10 = Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
      } catch (Throwable var9) {
         Object $this$query_u24lambda_u240_u240x = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var9));
      }
   }

   private static final void query$lambda$1(Process $process, StringBuilder $stderr) {
      DesktopYtDlpResolver $this$query_u24lambda_u241_u240 = INSTANCE;

      try {
         int var4/* $VF was: $i$a$-runCatching-DesktopYtDlpResolver$query$errThread$1$1 */ = 0;
         InputStream var10000 = $process.getErrorStream();
         Intrinsics.checkNotNullExpressionValue(var10000, "getErrorStream(...)");
         InputStream var5 = var10000;
         Charset var6 = Charsets.UTF_8;
         Reader var7 = new InputStreamReader(var5, var6);
         short var8 = 8192;
         TextStreamsKt.forEachLine(
            var7 instanceof BufferedReader ? (BufferedReader)var7 : new BufferedReader(var7, var8), DesktopYtDlpResolver::query$lambda$1$0$0
         );
         Object var10 = Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
      } catch (Throwable var9) {
         Object $this$query_u24lambda_u241_u240x = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var9));
      }
   }
}
