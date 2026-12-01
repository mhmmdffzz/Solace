package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.ImageBitmapKt;
import java.io.InputStream;
import java.net.URI;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.stream.Stream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J%\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u001f\u001a\u00020\u001bH\u0002J\u0006\u0010 \u001a\u00020\u001bJ\u001a\u0010!\u001a\u0004\u0018\u00010\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0086@¢\u0006\u0002\u0010\"J\u0012\u0010'\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0016\u001a\u00020\u0014H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\r0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006(",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopArtworkCache;",
         "",
         "<init>",
         "()V",
         "budgetBytes",
         "",
         "getBudgetBytes$desktopApp",
         "()J",
         "images",
         "Lcom/music/bitchord/desktop/DesktopByteBudgetLru;",
         "Landroidx/compose/ui/graphics/ImageBitmap;",
         "DISK_BUDGET_BYTES",
         "directory",
         "Ljava/nio/file/Path;",
         "getDirectory",
         "()Ljava/nio/file/Path;",
         "directory$delegate",
         "Lkotlin/Lazy;",
         "paths",
         "Ljava/util/concurrent/ConcurrentHashMap;",
         "",
         "fileFor",
         "url",
         "readDisk",
         "",
         "writeDisk",
         "Lkotlin/Result;",
         "",
         "bytes",
         "writeDisk-gIAlu-s",
         "(Ljava/lang/String;[B)Ljava/lang/Object;",
         "trimDisk",
         "clear",
         "load",
         "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "IN_FLIGHT",
         "",
         "slots",
         "Lkotlinx/coroutines/sync/Semaphore;",
         "fetch",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopArtwork.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopArtwork.kt\ncom/music/bitchord/desktop/DesktopArtworkCache\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,230:1\n113#2,2:231\n1#3:233\n1#3:234\n1221#4:235\n2068#4,2:236\n*S KotlinDebug\n*F\n+ 1 DesktopArtwork.kt\ncom/music/bitchord/desktop/DesktopArtworkCache\n*L\n86#1:231,2\n86#1:233\n122#1:235\n123#1:236,2\n*E\n"
)
public final class DesktopArtworkCache {
   @NotNull
   public static final DesktopArtworkCache INSTANCE = new DesktopArtworkCache();
   private static final long budgetBytes = RangesKt.coerceIn(Runtime.getRuntime().maxMemory() / 12, 8388608L, 12582912L);
   @NotNull
   private static final DesktopByteBudgetLru<ImageBitmap> images = new DesktopByteBudgetLru<>(budgetBytes, DesktopArtworkCache::images$lambda$0);
   private static final long DISK_BUDGET_BYTES = 134217728L;
   @NotNull
   private static final Lazy directory$delegate = LazyKt.lazy(DesktopArtworkCache::directory_delegate$lambda$0);
   @NotNull
   private static final ConcurrentHashMap<String, Path> paths = new ConcurrentHashMap<>();
   private static final int IN_FLIGHT = 12;
   @NotNull
   private static final Semaphore slots = SemaphoreKt.Semaphore$default(12, 0, 2, null);
   public static final int $stable = 8;

   private DesktopArtworkCache() {
   }

   public final long getBudgetBytes$desktopApp() {
      return budgetBytes;
   }

   private final Path getDirectory() {
      Lazy var1 = directory$delegate;
      Object var10000 = var1.getValue();
      Intrinsics.checkNotNullExpressionValue(var10000, "getValue(...)");
      return (Path)var10000;
   }

   private final Path fileFor(String url) {
      DesktopArtworkCache var2 = this;

      DesktopArtworkCache $this$fileFor_u24lambda_u240;
      try {
         $this$fileFor_u24lambda_u240 = var2;
         int var4/* $VF was: $i$a$-runCatching-DesktopArtworkCache$fileFor$1 */ = 0;
         ConcurrentMap $this$getOrPut$iv = paths;
         Object key$iv = url;
         int $i$f$getOrPut = 0;
         Object var10000 = $this$getOrPut$iv.get(key$iv);
         if (var10000 == null) {
            int var8/* $VF was: $i$a$-getOrPut-DesktopArtworkCache$fileFor$1$1 */ = 0;
            MessageDigest var16 = MessageDigest.getInstance("SHA-256");
            String var9 = url;
            Charset var10001 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
            byte[] var18 = var9.getBytes(var10001);
            Intrinsics.checkNotNullExpressionValue(var18, "getBytes(...)");
            byte[] var17 = var16.digest(var18);
            Intrinsics.checkNotNullExpressionValue(var17, "digest(...)");
            String digest = ArraysKt.joinToString$default((byte[])var17, "", null, null, 0, null, DesktopArtworkCache::fileFor$lambda$0$0$0, 30, null);
            Object default$iv = $this$fileFor_u24lambda_u240.getDirectory().resolve(digest + ".img");
            int var12/* $VF was: $i$a$-let-MapsKt__MapsJVMKt$getOrPut$1$iv */ = 0;
            var10000 = $this$getOrPut$iv.putIfAbsent(key$iv, default$iv);
            if (var10000 == null) {
               var10000 = default$iv;
            }
         }

         $this$fileFor_u24lambda_u240 = (DesktopArtworkCache)Result.constructor_impl/* $VF was: constructor-impl */((Path)var10000);
      } catch (Throwable var13) {
         $this$fileFor_u24lambda_u240 = (DesktopArtworkCache)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var13));
      }

      Object var14 = $this$fileFor_u24lambda_u240;
      return (Path)(Result.isFailure_impl/* $VF was: isFailure-impl */(var14) ? null : var14);
   }

   private final byte[] readDisk(String url) {
      DesktopArtworkCache var2 = this;

      DesktopArtworkCache $this$readDisk_u24lambda_u240;
      try {
         $this$readDisk_u24lambda_u240 = var2;
         int var4/* $VF was: $i$a$-runCatching-DesktopArtworkCache$readDisk$1 */ = 0;
         Path var10000 = $this$readDisk_u24lambda_u240.fileFor(url);
         byte[] var15;
         if (var10000 == null) {
            var15 = null;
         } else {
            Path file = var10000;
            if (!Files.isReadable(file)) {
               var15 = null;
            } else {
               byte[] bytes = Files.readAllBytes(file);
               Intrinsics.checkNotNull(bytes);
               if (bytes.length == 0) {
                  var15 = null;
               } else {
                  try {
                     int var9/* $VF was: $i$a$-runCatching-DesktopArtworkCache$readDisk$1$1 */ = 0;
                     Object var14 = Result.constructor_impl/* $VF was: constructor-impl */(
                        Files.setLastModifiedTime(file, FileTime.fromMillis(System.currentTimeMillis()))
                     );
                  } catch (Throwable var10) {
                     Object $this$readDisk_u24lambda_u240_u240 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var10));
                  }

                  var15 = bytes;
               }
            }
         }

         $this$readDisk_u24lambda_u240 = (DesktopArtworkCache)Result.constructor_impl/* $VF was: constructor-impl */(var15);
      } catch (Throwable var11) {
         $this$readDisk_u24lambda_u240 = (DesktopArtworkCache)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var11));
      }

      Object var12 = $this$readDisk_u24lambda_u240;
      return (byte[])(Result.isFailure_impl/* $VF was: isFailure-impl */(var12) ? null : var12);
   }

   private final Object writeDisk_gIAlu_s/* $VF was: writeDisk-gIAlu-s */(String url, byte[] bytes) {
      DesktopArtworkCache var3 = this;

      DesktopArtworkCache $this$writeDisk_gIAlu_s_u24lambda_u240;
      try {
         $this$writeDisk_gIAlu_s_u24lambda_u240 = var3;
         int var5/* $VF was: $i$a$-runCatching-DesktopArtworkCache$writeDisk$1 */ = 0;
         Path var10000 = $this$writeDisk_gIAlu_s_u24lambda_u240.fileFor(url);
         if (var10000 != null) {
            Path file = var10000;
            Files.write(file, bytes);
            $this$writeDisk_gIAlu_s_u24lambda_u240.trimDisk();
         }

         $this$writeDisk_gIAlu_s_u24lambda_u240 = (DesktopArtworkCache)Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
      } catch (Throwable var7) {
         $this$writeDisk_gIAlu_s_u24lambda_u240 = (DesktopArtworkCache)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var7));
      }

      return $this$writeDisk_gIAlu_s_u24lambda_u240;
   }

   private final void trimDisk() {
      DesktopArtworkCache var2 = this;

      DesktopArtworkCache $this$trimDisk_u24lambda_u240;
      try {
         $this$trimDisk_u24lambda_u240 = var2;
         int var4/* $VF was: $i$a$-runCatching-DesktopArtworkCache$trimDisk$files$1 */ = 0;
         var var5 = Files.list($this$trimDisk_u24lambda_u240.getDirectory());
         Throwable element$iv = null;

         List var44;
         try {
            Stream stream = (Stream)var5;
            int var8/* $VF was: $i$a$-use-DesktopArtworkCache$trimDisk$files$1$1 */ = 0;
            var44 = stream.filter(DesktopArtworkCache::trimDisk$lambda$0$0$0).toList();
         } catch (Throwable var29) {
            element$iv = var29;
            throw var29;
         } finally {
            AutoCloseableKt.closeFinally(var5, element$iv);
         }

         $this$trimDisk_u24lambda_u240 = (DesktopArtworkCache)Result.constructor_impl/* $VF was: constructor-impl */(var44);
      } catch (Throwable var31) {
         $this$trimDisk_u24lambda_u240 = (DesktopArtworkCache)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var31));
      }

      Object var32 = $this$trimDisk_u24lambda_u240;
      List var34 = CollectionsKt.emptyList();
      List files = (List)(Result.isFailure_impl/* $VF was: isFailure-impl */(var32) ? var34 : var32);
      long total = 0L;
      Intrinsics.checkNotNull(files);
      Iterable var35 = files;
      long var38 = 0L;

      for (Object var45 : var35) {
         Path var47 = (Path)var45;
         long var14 = var38;
         int var9/* $VF was: $i$a$-sumOfLong-DesktopArtworkCache$trimDisk$total$1 */ = 0;
         DesktopArtworkCache $this$trimDisk_u24lambda_u241_u240 = INSTANCE;

         Object var11;
         try {
            int var12/* $VF was: $i$a$-runCatching-DesktopArtworkCache$trimDisk$total$1$1 */ = 0;
            var11 = (Number)Result.constructor_impl/* $VF was: constructor-impl */(Files.size(var47));
         } catch (Throwable var28) {
            var11 = (Number)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var28));
         }

         Object var53 = var11;
         var11 = 0L;
         long var16 = ((Number)(Result.isFailure_impl/* $VF was: isFailure-impl */(var53) ? var11 : var53)).longValue();
         var38 = var14 + var16;
      }

      total = var38;
      if (total > 134217728L) {
         Iterable $this$sortedBy$iv = files;
         int $i$f$sortedBy = 0;
         Iterable var37 = CollectionsKt.sortedWith($this$sortedBy$iv, new DesktopArtworkCache$trimDisk$$inlined$sortedBy$1());
         int $i$f$forEach = 0;

         for (Object element$iv : var37) {
            Path file = (Path)element$iv;
            int var48/* $VF was: $i$a$-forEach-DesktopArtworkCache$trimDisk$2 */ = 0;
            if (total <= 134217728L) {
               return;
            }

            DesktopArtworkCache $this$trimDisk_u24lambda_u243_u240 = INSTANCE;

            Object var54;
            try {
               int var59/* $VF was: $i$a$-runCatching-DesktopArtworkCache$trimDisk$2$size$1 */ = 0;
               var54 = (Number)Result.constructor_impl/* $VF was: constructor-impl */(Files.size(file));
            } catch (Throwable var27) {
               var54 = (Number)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var27));
            }

            Object var50 = var54;
            var54 = 0L;
            long size = ((Number)(Result.isFailure_impl/* $VF was: isFailure-impl */(var50) ? var54 : var50)).longValue();
            DesktopArtworkCache $this$trimDisk_u24lambda_u243_u241 = INSTANCE;

            try {
               int var60/* $VF was: $i$a$-runCatching-DesktopArtworkCache$trimDisk$2$1 */ = 0;
               var54 = (Number)Result.constructor_impl/* $VF was: constructor-impl */(Files.deleteIfExists(file));
            } catch (Throwable var26) {
               var54 = (Number)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var26));
            }

            Object var52 = var54;
            Boolean var57 = false;
            if ((Boolean)(Result.isFailure_impl/* $VF was: isFailure-impl */(var52) ? var57 : var52)) {
               total -= size;
            }
         }
      }
   }

   public final void clear() {
      images.clear();
      paths.clear();
      DesktopArtworkCache var1 = this;

      try {
         DesktopArtworkCache $this$clear_u24lambda_u240 = var1;
         int var3/* $VF was: $i$a$-runCatching-DesktopArtworkCache$clear$1 */ = 0;
         var var4 = Files.list($this$clear_u24lambda_u240.getDirectory());
         Throwable var5 = null;

         try {
            Stream stream = (Stream)var4;
            int var7/* $VF was: $i$a$-use-DesktopArtworkCache$clear$1$1 */ = 0;
            stream.filter(DesktopArtworkCache::clear$lambda$0$0$0).forEach(DesktopArtworkCache::clear$lambda$0$0$2);
            Unit var16 = Unit.INSTANCE;
         } catch (Throwable var11) {
            var5 = var11;
            throw var11;
         } finally {
            AutoCloseableKt.closeFinally(var4, var5);
         }

         Object var15 = Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
      } catch (Throwable var13) {
         Object $this$clear_u24lambda_u240 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var13));
      }
   }

   @Nullable
   public final Object load(@Nullable final String url, @NotNull Continuation<? super ImageBitmap> $completion) {
      CharSequence var3 = url;
      if (var3 == null || StringsKt.isBlank(var3)) {
         return null;
      } else {
         ImageBitmap var10000 = images.get(url);
         if (var10000 != null) {
            ImageBitmap it = var10000;
            int var5/* $VF was: $i$a$-let-DesktopArtworkCache$load$2 */ = 0;
            return it;
         } else {
            return BuildersKt.withContext(Dispatchers.getIO(), (Function2)(new Function2<CoroutineScope, Continuation<? super ImageBitmap>, Object>(null) {
               Object L$1;
               Object L$2;
               int I$0;
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  byte[] var10000x;
                  label79: {
                     CoroutineScope $this$invokeSuspend_u24lambda_u241 = (CoroutineScope)this.L$0;
                     Object var10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     Semaphore $this$withPermit$iv;
                     String it;
                     switch (this.label) {
                        case 0: {
                           ResultKt.throwOnFailure($result);
                           var10000x = DesktopArtworkCache.INSTANCE.readDisk(url);
                           if (var10000x != null) {
                              break label79;
                           }

                           $this$withPermit$iv = DesktopArtworkCache.slots;
                           it = url;
                           int $i$f$withPermit = 0;
                           Continuation var10001 = this;
                           this.L$0 = $this$invokeSuspend_u24lambda_u241;
                           this.L$1 = $this$withPermit$iv;
                           this.L$2 = it;
                           this.I$0 = $i$f$withPermit;
                           this.label = 1;
                           if ($this$withPermit$iv.acquire(var10001) == var10) {
                              return var10;
                           }
                           break;
                        }
                        case 1: {
                           int $i$f$withPermit = this.I$0;
                           it = (String)this.L$2;
                           $this$withPermit$iv = (Semaphore)this.L$1;
                           ResultKt.throwOnFailure($result);
                           break;
                        }
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     byte[] var9;
                     try {
                        int var8/* $VF was: $i$a$-withPermit-DesktopArtworkCache$load$3$encoded$1 */ = 0;
                        var9 = DesktopArtworkCache.INSTANCE.fetch(it);
                     } finally {
                        $this$withPermit$iv.release();
                     }

                     var10000x = var9;
                     if (var9 == null) {
                        return null;
                     }
                  }

                  byte[] encoded = var10000x;

                  Object var16;
                  try {
                     int var18/* $VF was: $i$a$-runCatching-DesktopArtworkCache$load$3$1 */ = 0;
                     var16 = (String)Result.constructor_impl/* $VF was: constructor-impl */(ImageBitmapKt.decodeToImageBitmap(encoded));
                  } catch (Throwable var13) {
                     var16 = (String)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var13));
                  }

                  ImageBitmap var4 = var16;
                  ImageBitmap var22 = Result.isFailure_impl/* $VF was: isFailure-impl */(var4) ? null : var4;
                  ImageBitmap var23;
                  if (var22 != null) {
                     var4 = var22;
                     var16 = url;
                     ImageBitmap it = var4;
                     int var21/* $VF was: $i$a$-also-DesktopArtworkCache$load$3$2 */ = 0;
                     DesktopArtworkCache.images.put(var16, it);
                     var23 = var4;
                  } else {
                     var23 = null;
                  }

                  return var23;
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                  Function2 var3x = new <anonymous constructor>($completionx);
                  var3x.L$0 = value;
                  return (Continuation<Unit>)var3x;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super ImageBitmap> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            }), $completion);
         }
      }
   }

   private final byte[] fetch(String url) {
      DesktopArtworkCache var3 = this;

      DesktopArtworkCache $this$fetch_u24lambda_u240;
      try {
         $this$fetch_u24lambda_u240 = var3;
         int var5/* $VF was: $i$a$-runCatching-DesktopArtworkCache$fetch$bytes$1 */ = 0;
         URLConnection var6 = new URI(url).toURL().openConnection();
         URLConnection $this$fetch_u24lambda_u240_u240 = var6;
         int var8/* $VF was: $i$a$-apply-DesktopArtworkCache$fetch$bytes$1$1 */ = 0;
         $this$fetch_u24lambda_u240_u240.setConnectTimeout(10000);
         $this$fetch_u24lambda_u240_u240.setReadTimeout(10000);
         var var18 = var6.getInputStream();
         Throwable var19 = null;

         try {
            InputStream stream = var18;
            int var9/* $VF was: $i$a$-use-DesktopArtworkCache$fetch$bytes$1$2 */ = 0;
            Intrinsics.checkNotNull(stream);
            var21 = ByteStreamsKt.readBytes(stream);
         } catch (Throwable var13) {
            var19 = var13;
            throw var13;
         } finally {
            CloseableKt.closeFinally(var18, var19);
         }

         $this$fetch_u24lambda_u240 = (DesktopArtworkCache)Result.constructor_impl/* $VF was: constructor-impl */(var21);
      } catch (Throwable var15) {
         $this$fetch_u24lambda_u240 = (DesktopArtworkCache)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var15));
      }

      Object var16 = $this$fetch_u24lambda_u240;
      byte[] var10000 = (byte[])(Result.isFailure_impl/* $VF was: isFailure-impl */(var16) ? null : var16);
      if (var10000 == null) {
         return null;
      }

      byte[] bytes = var10000;
      if (bytes.length != 0) {
         this.writeDisk_gIAlu_s/* $VF was: writeDisk-gIAlu-s */(url, bytes);
      }

      return bytes;
   }

   private static final long images$lambda$0(ImageBitmap it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return (long)it.getWidth() * it.getHeight() * 4L;
   }

   private static final Path directory_delegate$lambda$0() {
      String var13;
      label30: {
         var13 = System.getenv("XDG_CACHE_HOME");
         if (var13 != null) {
            String var3 = var13;
            String p0 = var3;
            int var5/* $VF was: $i$a$-takeIf-DesktopArtworkCache$directory$2$state$1 */ = 0;
            var13 = !StringsKt.isBlank(p0) ? var3 : null;
            if (var13 != null) {
               break label30;
            }
         }

         var13 = System.getProperty("user.home") + "/.cache";
      }

      String state = var13;
      String[] var1 = new String[]{"bitchord", "artwork"};
      Path var8 = Path.of(state, var1);
      Path it = var8;
      int var9/* $VF was: $i$a$-also-DesktopArtworkCache$directory$2$1 */ = 0;
      DesktopArtworkCache $this$directory_delegate_u24lambda_u240_u240_u240 = INSTANCE;

      try {
         int var6/* $VF was: $i$a$-runCatching-DesktopArtworkCache$directory$2$1$1 */ = 0;
         Object var12 = Result.constructor_impl/* $VF was: constructor-impl */(Files.createDirectories(it));
      } catch (Throwable var7) {
         Object var11 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var7));
      }

      return var8;
   }

   private static final CharSequence fileFor$lambda$0$0$0(byte var0) {
      String var1 = "%02x";
      Object[] var2 = new Object[]{byte};
      var2 = var2;
      String var10000 = String.format(var1, Arrays.copyOf(var2, var2.length));
      Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
      return var10000;
   }

   private static final boolean trimDisk$lambda$0$0$0(Function1 $tmp0, Object p0) {
      return (Boolean)$tmp0.invoke(p0);
   }

   private static final boolean clear$lambda$0$0$0(Function1 $tmp0, Object p0) {
      return (Boolean)$tmp0.invoke(p0);
   }

   private static final Unit clear$lambda$0$0$1(DesktopArtworkCache $this_runCatching, Path file) {
      try {
         int var4/* $VF was: $i$a$-runCatching-DesktopArtworkCache$clear$1$1$2$1 */ = 0;
         Object var6 = Result.constructor_impl/* $VF was: constructor-impl */(Files.deleteIfExists(file));
      } catch (Throwable var5) {
         Object $this$clear_u24lambda_u240_u240_u241_u240 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var5));
      }

      return Unit.INSTANCE;
   }

   private static final void clear$lambda$0$0$2(Function1 $tmp0, Object p0) {
      $tmp0.invoke(p0);
   }
}
