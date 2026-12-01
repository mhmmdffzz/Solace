package com.music.bitchord.desktop;

import androidx.compose.ui.window.Application_desktopKt;
import coil3.ImageLoader;
import coil3.PlatformContext;
import coil3.SingletonImageLoader;
import coil3.ImageLoader.Builder;
import coil3.SingletonImageLoader.Factory;
import com.music.bitchord.data.DebugLog;
import com.music.bitchord.data.TrackLog;
import com.music.bitchord.data.innertube.InnerTubeXResolver;
import com.music.bitchord.data.innertube.StreamResolver;
import com.music.bitchord.data.innertube.potoken.PoTokenGenerator;
import com.music.bitchord.data.innertube.potoken.PoTokenMinter;
import com.music.bitchord.data.lyrics.LyricsTranslation;
import com.music.bitchord.ui.AppUi;
import com.music.bitchord.ui.player.PlayerPlatform;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\b\u0010\u0002\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b",
   d2 = {"main", "", "desktopMain", "MIN_WINDOW_WIDTH_DP", "", "MIN_WINDOW_HEIGHT_DP", "COIL_MEMORY_CACHE_BYTES", "", "desktopApp"}
)
@SourceDebugExtension(
   "SMAP\nMain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Main.kt\ncom/music/bitchord/desktop/MainKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,203:1\n1#2:204\n*E\n"
)
public final class MainKt {
   private static final double MIN_WINDOW_WIDTH_DP = 900.0;
   private static final double MIN_WINDOW_HEIGHT_DP = 600.0;
   private static final long COIL_MEMORY_CACHE_BYTES = 12582912L;

   public static final void main() {
      SingletonImageLoader.setSafe(new Factory() {
         @Override
         public ImageLoader newImageLoader(PlatformContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Builder(context).memoryCache(new coil3.memory.MemoryCache.Builder().maxSizeBytes(12582912L).build()).build();
         }
      });
      DesktopWindowVisibility.INSTANCE.install();
      PlayerPlatform.INSTANCE.install(DesktopPlayerHost.INSTANCE);
      AppUi.INSTANCE.install(DesktopAppUiHost.INSTANCE);
      DebugLog.INSTANCE.setSink(MainKt::main$lambda$0);
      LyricsTranslation.INSTANCE.setCacheDir(DesktopMediaCache.INSTANCE.getDirectory().toFile());
      TrackLog.INSTANCE.setEcho(MainKt::main$lambda$1);
      StreamResolver.INSTANCE.setMaxKbps(MainKt::main$lambda$2);
      if (DesktopYtDlpResolver.INSTANCE.getEnabled()) {
         InnerTubeXResolver.INSTANCE.setAutoPrewarm(false);
      }

      InnerTubeXResolver var10000 = InnerTubeXResolver.INSTANCE;
      File var10001 = DesktopMediaCache.INSTANCE.getDirectory().toFile();
      Intrinsics.checkNotNullExpressionValue(var10001, "toFile(...)");
      var10000.init(
         var10001,
         DesktopInnerTubeXStore.INSTANCE,
         new PoTokenGenerator(
               (Function1<? super Continuation<? super PoTokenMinter>, ? extends Object>)(new Function1<Continuation<? super PoTokenMinter>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     Object var10000x;
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           var10000x = DesktopPoTokenWebView.Companion;
                           Continuation var10001x = this;
                           this.label = 1;
                           var10000x = (DesktopPoTokenWebView.Companion)var10000x.getNewPoTokenGenerator(var10001x);
                           if (var10000x == var2) {
                              return var2;
                           }
                           break;
                        case 1:
                           ResultKt.throwOnFailure($result);
                           var10000x = (DesktopPoTokenWebView.Companion)$result;
                           break;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     return var10000x;
                  }

                  @Override
                  public final Continuation<Unit> create(Continuation<?> $completion) {
                     return new <anonymous constructor>($completion);
                  }

                  public final Object invoke(Continuation<? super PoTokenMinter> p1) {
                     return ((<unrepresentable>)this.create(p1)).invokeSuspend(Unit.INSTANCE);
                  }
               }), MainKt::main$lambda$3
            )
            .asTokenProvider()
      );
      DesktopPresence.INSTANCE.install();
      desktopMain();
   }

   private static final void desktopMain() {
      Application_desktopKt.application$default(false, ComposableSingletons$MainKt.INSTANCE.getLambda$867522999$desktopApp(), 1, null);
   }

   private static final void main$lambda$0(char level, String tag, String message, Throwable error) {
      DesktopTrackLog var10000;
      String var10001;
      char var10002;
      String var10003;
      String var10004;
      label11: {
         Intrinsics.checkNotNullParameter(tag, "tag");
         Intrinsics.checkNotNullParameter(message, "message");
         var10000 = DesktopTrackLog.INSTANCE;
         var10001 = tag;
         var10002 = level;
         var10003 = message;
         if (error != null) {
            Throwable it = error;
            String var9 = message;
            char var8 = level;
            String var7 = tag;
            DesktopTrackLog var6 = DesktopTrackLog.INSTANCE;
            int var5/* $VF was: $i$a$-let-MainKt$main$2$1 */ = 0;
            String var10 = " (" + it.getMessage() + ")";
            var10000 = var6;
            var10001 = var7;
            var10002 = var8;
            var10003 = var9;
            var10004 = var10;
            if (var10 != null) {
               break label11;
            }
         }

         var10004 = "";
      }

      var10000.log(var10001 + "/" + var10002 + ": " + var10003 + var10004);
   }

   private static final Unit main$lambda$1(char level, String tag, String message, Throwable error) {
      DesktopTrackLog var10000;
      String var10001;
      char var10002;
      String var10003;
      String var10004;
      label11: {
         Intrinsics.checkNotNullParameter(tag, "tag");
         Intrinsics.checkNotNullParameter(message, "message");
         var10000 = DesktopTrackLog.INSTANCE;
         var10001 = tag;
         var10002 = level;
         var10003 = message;
         if (error != null) {
            Throwable it = error;
            String var9 = message;
            char var8 = level;
            String var7 = tag;
            DesktopTrackLog var6 = DesktopTrackLog.INSTANCE;
            int var5/* $VF was: $i$a$-let-MainKt$main$3$1 */ = 0;
            String var10 = " (" + it.getMessage() + ")";
            var10000 = var6;
            var10001 = var7;
            var10002 = var8;
            var10003 = var9;
            var10004 = var10;
            if (var10 != null) {
               break label11;
            }
         }

         var10004 = "";
      }

      var10000.log(var10001 + "/" + var10002 + ": " + var10003 + var10004);
      return Unit.INSTANCE;
   }

   private static final int main$lambda$2() {
      Integer var10000 = DesktopStreamClient.INSTANCE.getCeiling$desktopApp().get();
      return var10000 != null ? var10000 : DesktopSourceRegistry.INSTANCE.ceiling$desktopApp(null).getMaxKbps();
   }

   private static final boolean main$lambda$3() {
      return DesktopPoTokenWebView.Companion.getAvailable();
   }
}
