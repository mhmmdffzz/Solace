package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.bytedeco.ffmpeg.avcodec.AVCodec;
import org.bytedeco.ffmpeg.avcodec.AVCodecContext;
import org.bytedeco.ffmpeg.avcodec.AVCodecParameters;
import org.bytedeco.ffmpeg.avcodec.AVPacket;
import org.bytedeco.ffmpeg.avformat.AVFormatContext;
import org.bytedeco.ffmpeg.avformat.AVStream;
import org.bytedeco.ffmpeg.avutil.AVDictionary;
import org.bytedeco.ffmpeg.avutil.AVFrame;
import org.bytedeco.ffmpeg.avutil.AVRational;
import org.bytedeco.ffmpeg.global.avcodec;
import org.bytedeco.ffmpeg.global.avformat;
import org.bytedeco.ffmpeg.global.avutil;
import org.bytedeco.ffmpeg.global.swscale;
import org.bytedeco.ffmpeg.swscale.SwsContext;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.DoublePointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.PointerPointer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0001\u0018\u0000 62\u00020\u0001:\u00016B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010)\u001a\u00020*2\u0014\b\u0002\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*0,¢\u0006\u0004\b-\u0010.J\u000e\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202J\u0012\u00103\u001a\u0004\u0018\u00010\u000f2\u0006\u00104\u001a\u00020\u0003H\u0002J\u0006\u00105\u001a\u00020(R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#¨\u00067",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopCanvasDecoder;",
         "",
         "maxEdge",
         "",
         "<init>",
         "(I)V",
         "format",
         "Lorg/bytedeco/ffmpeg/avformat/AVFormatContext;",
         "codec",
         "Lorg/bytedeco/ffmpeg/avcodec/AVCodecContext;",
         "packet",
         "Lorg/bytedeco/ffmpeg/avcodec/AVPacket;",
         "frame",
         "Lorg/bytedeco/ffmpeg/avutil/AVFrame;",
         "scaler",
         "Lorg/bytedeco/ffmpeg/swscale/SwsContext;",
         "buffer",
         "Lorg/bytedeco/javacpp/BytePointer;",
         "view",
         "Ljava/nio/ByteBuffer;",
         "planes",
         "Lorg/bytedeco/javacpp/PointerPointer;",
         "strides",
         "Lorg/bytedeco/javacpp/IntPointer;",
         "scalerFormat",
         "sourceWidth",
         "sourceHeight",
         "streamIndex",
         "value",
         "",
         "frameIntervalMillis",
         "getFrameIntervalMillis",
         "()J",
         "width",
         "getWidth",
         "()I",
         "height",
         "getHeight",
         "open",
         "Lkotlin/Result;",
         "",
         "url",
         "",
         "headers",
         "",
         "open-gIAlu-s",
         "(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;",
         "nextFrame",
         "",
         "into",
         "",
         "scalerFor",
         "pixelFormat",
         "close",
         "Companion",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopCanvasDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCanvasDecoder.kt\ncom/music/bitchord/desktop/DesktopCanvasDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,259:1\n1#2:260\n777#3:261\n873#3,2:262\n777#3:264\n873#3,2:265\n2622#3,14:267\n2168#3,14:281\n*S KotlinDebug\n*F\n+ 1 DesktopCanvasDecoder.kt\ncom/music/bitchord/desktop/DesktopCanvasDecoder\n*L\n100#1:261\n100#1:262,2\n106#1:264\n106#1:265,2\n106#1:267,14\n107#1:281,14\n*E\n"
)
public final class DesktopCanvasDecoder {
   @NotNull
   public static final DesktopCanvasDecoder.Companion Companion = new DesktopCanvasDecoder.Companion(null);
   private final int maxEdge;
   @Nullable
   private AVFormatContext format;
   @Nullable
   private AVCodecContext codec;
   @Nullable
   private AVPacket packet;
   @Nullable
   private AVFrame frame;
   @Nullable
   private SwsContext scaler;
   @Nullable
   private BytePointer buffer;
   @Nullable
   private ByteBuffer view;
   @Nullable
   private PointerPointer<BytePointer> planes;
   @Nullable
   private IntPointer strides;
   private int scalerFormat;
   private int sourceWidth;
   private int sourceHeight;
   private int streamIndex;
   private long frameIntervalMillis;
   private int width;
   private int height;
   public static final int $stable = 8;
   @NotNull
   private static final <unrepresentable> variants = new LinkedHashMap<String, String>() {
      @Override
      protected boolean removeEldestEntry(Entry<String, String> eldest) {
         Intrinsics.checkNotNullParameter(eldest, "eldest");
         return this.size() > 64;
      }
   };
   public static final int MAX_EDGE = 540;
   public static final long MIN_INTERVAL_MS = 33L;

   public DesktopCanvasDecoder(int maxEdge) {
      this.maxEdge = maxEdge;
      this.scalerFormat = -1;
      this.streamIndex = -1;
      this.frameIntervalMillis = 40L;
   }

   public final long getFrameIntervalMillis() {
      return this.frameIntervalMillis;
   }

   public final int getWidth() {
      return this.width;
   }

   public final int getHeight() {
      return this.height;
   }

   // $VF: Extended synchronized range to monitorexit
   @NotNull
   public final Object open_gIAlu_s/* $VF was: open-gIAlu-s */(@NotNull String url, @NotNull Map<String, String> headers) {
      Intrinsics.checkNotNullParameter(url, "url");
      Intrinsics.checkNotNullParameter(headers, "headers");
      DesktopCanvasDecoder var3 = this;

      DesktopCanvasDecoder $this$open_gIAlu_s_u24lambda_u240;
      try {
         $this$open_gIAlu_s_u24lambda_u240 = var3;
         int var5/* $VF was: $i$a$-runCatching-DesktopCanvasDecoder$open$1 */ = 0;
         DesktopAudioDecoder.Companion.ensureNetworkReady();
         AVDictionary options = new AVDictionary(null);
         if (!headers.isEmpty()) {
            avutil.av_dict_set(
               options,
               "headers",
               CollectionsKt.joinToString$default(headers.entrySet(), "", null, null, 0, null, DesktopCanvasDecoder::open_gIAlu_s$lambda$0$0, 30, null),
               0
            );
         }

         avutil.av_dict_set(options, "rw_timeout", "15000000", 0);
         String var10000;
         if (StringsKt.endsWith(StringsKt.substringBefore$default(url, '?', null, 2, null), ".m3u8", true)) {
            String key = $this$open_gIAlu_s_u24lambda_u240.maxEdge + "|" + url;
            synchronized (variants) {
               int var9/* $VF was: $i$a$-synchronized-DesktopCanvasDecoder$open$1$source$1 */ = 0;
               String var37 = (String)variants.get((Object)key);
               var10000 = var37;
            }

            if (var10000 == null) {
               label238: {
                  String var30 = DesktopCanvasSourcesKt.canvasGet(url, headers);
                  if (var30 != null) {
                     String it = var30;
                     int var12/* $VF was: $i$a$-let-DesktopCanvasDecoder$open$1$source$2 */ = 0;
                     String var38 = DesktopCanvasDecoderKt.selectCanvasVariant(url, it, $this$open_gIAlu_s_u24lambda_u240.maxEdge);
                     if (var38 != null) {
                        String context = var38;
                        it = context;
                        var12/* $VF was: $i$a$-let-DesktopCanvasDecoder$open$1$source$2 */ = 0;
                        synchronized (variants) {
                           int var14/* $VF was: $i$a$-synchronized-DesktopCanvasDecoder$open$1$source$3$1 */ = 0;
                           variants.put(key, it);
                           Unit var74 = Unit.INSTANCE;
                        }

                        var10000 = context;
                        break label238;
                     }
                  }

                  var10000 = null;
               }

               if (var10000 == null) {
                  var10000 = url;
               }
            }
         } else {
            var10000 = url;
         }

         String source = var10000;
         AVFormatContext opened = new AVFormatContext(null);
         if (avformat.avformat_open_input(opened, source, null, options) < 0) {
            int var91/* $VF was: $i$a$-check-DesktopCanvasDecoder$open$1$2 */ = 0;
            String var92 = "could not open the clip";
            throw new IllegalStateException(var92.toString());
         }

         $this$open_gIAlu_s_u24lambda_u240.format = opened;
         if (avformat.avformat_find_stream_info(opened, (AVDictionary)null) < 0) {
            int var89/* $VF was: $i$a$-check-DesktopCanvasDecoder$open$1$3 */ = 0;
            String var90 = "no stream info";
            throw new IllegalStateException(var90.toString());
         }

         $this$open_gIAlu_s_u24lambda_u240.streamIndex = avformat.av_find_best_stream(opened, 0, -1, -1, (AVCodec)null, 0);
         if ($this$open_gIAlu_s_u24lambda_u240.streamIndex < 0) {
            int var87/* $VF was: $i$a$-check-DesktopCanvasDecoder$open$1$4 */ = 0;
            String var88 = "no video stream";
            throw new IllegalStateException(var88.toString());
         }

         Iterable $this$filter$iv = RangesKt.until((int)0, (int)opened.nb_streams());
         int $i$f$filter = 0;
         Iterable var39 = $this$filter$iv;
         var destination$iv$iv = new ArrayList();
         int $i$f$filterTo = 0;

         for (Object element$iv$iv : var39) {
            int i = ((Number)element$iv$iv).intValue();
            int var15/* $VF was: $i$a$-filter-DesktopCanvasDecoder$open$1$renditions$1 */ = 0;
            AVCodecParameters p = opened.streams(i).codecpar();
            if (p.codec_type() == 0 && p.width() > 0 && p.height() > 0) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         List renditions = (List)destination$iv$iv;
         if (renditions.size() > 1) {
            Iterable var32 = renditions;
            DesktopCanvasDecoder var20 = $this$open_gIAlu_s_u24lambda_u240;
            int $i$f$filterx = 0;
            Iterable var45 = var32;
            var destination$iv$ivx = new ArrayList();
            int $i$f$filterTox = 0;

            for (Object element$iv$iv : var45) {
               int it = ((Number)element$iv$iv).intValue();
               int var93/* $VF was: $i$a$-filter-DesktopCanvasDecoder$open$1$5 */ = 0;
               if (open_gIAlu_s$lambda$0$edge(opened, it) >= $this$open_gIAlu_s_u24lambda_u240.maxEdge) {
                  destination$iv$ivx.add(element$iv$iv);
               }
            }

            var var33 = (Iterable & List)destination$iv$ivx;
            var20 = var20;
            int $i$f$minByOrNull = 0;
            Iterator iterator$iv = var33.iterator();
            Object var98;
            if (!iterator$iv.hasNext()) {
               var98 = null;
            } else {
               Object minElem$iv = iterator$iv.next();
               if (!iterator$iv.hasNext()) {
                  var98 = minElem$iv;
               } else {
                  $i$f$filterTox = ((Number)minElem$iv).intValue();
                  int var69/* $VF was: $i$a$-minByOrNull-DesktopCanvasDecoder$open$1$6 */ = 0;
                  $i$f$filterTox = open_gIAlu_s$lambda$0$edge(opened, $i$f$filterTox);

                  do {
                     Object e$iv = iterator$iv.next();
                     int p0 = ((Number)e$iv).intValue();
                     int var83/* $VF was: $i$a$-minByOrNull-DesktopCanvasDecoder$open$1$6x */ = 0;
                     p0 = open_gIAlu_s$lambda$0$edge(opened, p0);
                     if ($i$f$filterTox > p0) {
                        minElem$iv = e$iv;
                        $i$f$filterTox = p0;
                     }
                  } while (iterator$iv.hasNext());

                  var98 = minElem$iv;
               }
            }

            DesktopCanvasDecoder var99 = var20;
            Integer var102 = (Integer)var98;
            int var103;
            if ((Integer)var98 != null) {
               var103 = var102;
            } else {
               Iterable var34 = renditions;
               var20 = var20;
               int $i$f$maxByOrThrow = 0;
               Iterator iterator$ivx = var34.iterator();
               if (!iterator$ivx.hasNext()) {
                  throw new NoSuchElementException();
               }

               Object maxElem$iv = iterator$ivx.next();
               if (!iterator$ivx.hasNext()) {
                  var98 = maxElem$iv;
               } else {
                  $i$f$filterTox = ((Number)maxElem$iv).intValue();
                  int var71/* $VF was: $i$a$-maxByOrThrow-DesktopCanvasDecoder$open$1$7 */ = 0;
                  $i$f$filterTox = open_gIAlu_s$lambda$0$edge(opened, $i$f$filterTox);

                  do {
                     Object e$iv = iterator$ivx.next();
                     int p0 = ((Number)e$iv).intValue();
                     int var84/* $VF was: $i$a$-maxByOrThrow-DesktopCanvasDecoder$open$1$7x */ = 0;
                     p0 = open_gIAlu_s$lambda$0$edge(opened, p0);
                     if ($i$f$filterTox < p0) {
                        maxElem$iv = e$iv;
                        $i$f$filterTox = p0;
                     }
                  } while (iterator$ivx.hasNext());

                  var98 = maxElem$iv;
               }

               var99 = var20;
               var103 = ((Number)var98).intValue();
            }

            var99.streamIndex = var103;
            int i = 0;

            for (int var35 = opened.nb_streams(); i < var35; i++) {
               if (i != $this$open_gIAlu_s_u24lambda_u240.streamIndex) {
                  opened.streams(i).discard(48);
               }
            }
         }

         AVStream stream = opened.streams($this$open_gIAlu_s_u24lambda_u240.streamIndex);
         AVCodecParameters parameters = stream.codecpar();
         AVCodec var101 = avcodec.avcodec_find_decoder(parameters.codec_id());
         if (var101 == null) {
            throw new IllegalStateException("no decoder for this clip".toString());
         }

         AVCodec decoder = var101;
         AVCodecContext context = avcodec.avcodec_alloc_context3(decoder);
         if (avcodec.avcodec_parameters_to_context(context, parameters) < 0) {
            int var65/* $VF was: $i$a$-check-DesktopCanvasDecoder$open$1$8 */ = 0;
            String var66 = "bad codec parameters";
            throw new IllegalStateException(var66.toString());
         }

         if (avcodec.avcodec_open2(context, decoder, (AVDictionary)null) < 0) {
            int var63/* $VF was: $i$a$-check-DesktopCanvasDecoder$open$1$9 */ = 0;
            String var64 = "decoder refused to open";
            throw new IllegalStateException(var64.toString());
         }

         $this$open_gIAlu_s_u24lambda_u240.codec = context;
         $this$open_gIAlu_s_u24lambda_u240.sourceWidth = context.width();
         $this$open_gIAlu_s_u24lambda_u240.sourceHeight = context.height();
         if ($this$open_gIAlu_s_u24lambda_u240.sourceWidth <= 0 || $this$open_gIAlu_s_u24lambda_u240.sourceHeight <= 0) {
            int var61/* $VF was: $i$a$-check-DesktopCanvasDecoder$open$1$10 */ = 0;
            String var62 = "the clip has no size";
            throw new IllegalStateException(var62.toString());
         }

         double scale = Math.min(
            1.0,
            (double)$this$open_gIAlu_s_u24lambda_u240.maxEdge
               / Math.max($this$open_gIAlu_s_u24lambda_u240.sourceWidth, $this$open_gIAlu_s_u24lambda_u240.sourceHeight)
         );
         $this$open_gIAlu_s_u24lambda_u240.width = (int)($this$open_gIAlu_s_u24lambda_u240.sourceWidth * scale) / 2 * 2;
         $this$open_gIAlu_s_u24lambda_u240.height = (int)($this$open_gIAlu_s_u24lambda_u240.sourceHeight * scale) / 2 * 2;
         AVRational rate = stream.avg_frame_rate();
         if (rate.num() > 0 && rate.den() > 0) {
            $this$open_gIAlu_s_u24lambda_u240.frameIntervalMillis = RangesKt.coerceIn(1000L * rate.den() / rate.num(), 33L, 200L);
         }

         int size = avutil.av_image_get_buffer_size(28, $this$open_gIAlu_s_u24lambda_u240.width, $this$open_gIAlu_s_u24lambda_u240.height, 1);
         $this$open_gIAlu_s_u24lambda_u240.buffer = new BytePointer(size);
         $this$open_gIAlu_s_u24lambda_u240.view = $this$open_gIAlu_s_u24lambda_u240.buffer != null
            ? $this$open_gIAlu_s_u24lambda_u240.buffer.asByteBuffer()
            : null;
         $this$open_gIAlu_s_u24lambda_u240.planes = new PointerPointer<>(4L);
         $this$open_gIAlu_s_u24lambda_u240.strides = new IntPointer(4L);
         if (avutil.av_image_fill_arrays(
               $this$open_gIAlu_s_u24lambda_u240.planes,
               $this$open_gIAlu_s_u24lambda_u240.strides,
               $this$open_gIAlu_s_u24lambda_u240.buffer,
               28,
               $this$open_gIAlu_s_u24lambda_u240.width,
               $this$open_gIAlu_s_u24lambda_u240.height,
               1
            )
            < 0) {
            int var94/* $VF was: $i$a$-check-DesktopCanvasDecoder$open$1$11 */ = 0;
            String var95 = "could not lay out the frame buffer";
            throw new IllegalStateException(var95.toString());
         }

         $this$open_gIAlu_s_u24lambda_u240.packet = avcodec.av_packet_alloc();
         $this$open_gIAlu_s_u24lambda_u240.frame = avutil.av_frame_alloc();
         $this$open_gIAlu_s_u24lambda_u240 = (DesktopCanvasDecoder)Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
      } catch (Throwable var25) {
         $this$open_gIAlu_s_u24lambda_u240 = (DesktopCanvasDecoder)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var25));
      }

      Object var26 = $this$open_gIAlu_s_u24lambda_u240;
      if (Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var26) != null) {
         int var28/* $VF was: $i$a$-onFailure-DesktopCanvasDecoder$open$2 */ = 0;
         this.close();
      }

      return var26;
   }

   public final boolean nextFrame(@NotNull byte[] into) {
      Intrinsics.checkNotNullParameter(into, "into");
      if (this.format == null) {
         return false;
      }

      AVFormatContext container = this.format;
      if (this.codec == null) {
         return false;
      }

      AVCodecContext context = this.codec;
      if (this.packet == null) {
         return false;
      }

      AVPacket pkt = this.packet;
      if (this.frame == null) {
         return false;
      }

      AVFrame decoded = this.frame;
      boolean looped = false;

      while (avcodec.avcodec_receive_frame(context, decoded) != 0) {
         if (avformat.av_read_frame(container, pkt) < 0) {
            if (looped) {
               return false;
            }

            looped = true;
            avformat.av_seek_frame(container, this.streamIndex, 0L, 1);
            avcodec.avcodec_flush_buffers(context);
         } else {
            if (pkt.stream_index() == this.streamIndex) {
               avcodec.avcodec_send_packet(context, pkt);
            }

            avcodec.av_packet_unref(pkt);
         }
      }

      SwsContext var10000 = this.scalerFor(decoded.format());
      if (var10000 == null) {
         return false;
      }

      SwsContext converter = var10000;
      swscale.sws_scale(converter, decoded.data(), decoded.linesize(), 0, this.sourceHeight, this.planes, this.strides);
      if (this.view != null) {
         ByteBuffer pixels = this.view;
         int var9/* $VF was: $i$a$-let-DesktopCanvasDecoder$nextFrame$1 */ = 0;
         pixels.rewind();
         pixels.get(into, 0, Math.min(into.length, this.width * this.height * 4));
      }

      return true;
   }

   private final SwsContext scalerFor(int pixelFormat) {
      if (this.scaler != null) {
         SwsContext it = this.scaler;
         int var4/* $VF was: $i$a$-let-DesktopCanvasDecoder$scalerFor$1 */ = 0;
         if (pixelFormat == this.scalerFormat) {
            return it;
         }
      }

      if (pixelFormat < 0) {
         return null;
      }

      if (this.scaler != null) {
         SwsContext it = this.scaler;
         int var6/* $VF was: $i$a$-let-DesktopCanvasDecoder$scalerFor$2 */ = 0;
         swscale.sws_freeContext(it);
      }

      SwsContext built = swscale.sws_getContext(
         this.sourceWidth, this.sourceHeight, pixelFormat, this.width, this.height, 28, 2, null, null, (DoublePointer)null
      );
      if (built == null) {
         DesktopTrackLog.INSTANCE.log("canvas: no converter for pixel format " + pixelFormat);
         this.scaler = null;
         return null;
      } else {
         this.scaler = built;
         this.scalerFormat = pixelFormat;
         return built;
      }
   }

   public final void close() {
      if (this.frame != null) {
         AVFrame it = this.frame;
         int var2/* $VF was: $i$a$-let-DesktopCanvasDecoder$close$1 */ = 0;
         avutil.av_frame_free(it);
      }

      if (this.packet != null) {
         AVPacket it = this.packet;
         int var7/* $VF was: $i$a$-let-DesktopCanvasDecoder$close$2 */ = 0;
         avcodec.av_packet_free(it);
      }

      if (this.scaler != null) {
         SwsContext it = this.scaler;
         int var8/* $VF was: $i$a$-let-DesktopCanvasDecoder$close$3 */ = 0;
         swscale.sws_freeContext(it);
      }

      if (this.codec != null) {
         AVCodecContext it = this.codec;
         int var9/* $VF was: $i$a$-let-DesktopCanvasDecoder$close$4 */ = 0;
         avcodec.avcodec_free_context(it);
      }

      if (this.format != null) {
         AVFormatContext it = this.format;
         int var10/* $VF was: $i$a$-let-DesktopCanvasDecoder$close$5 */ = 0;
         avformat.avformat_close_input(it);
      }

      if (this.buffer != null) {
         this.buffer.deallocate();
      }

      if (this.strides != null) {
         this.strides.deallocate();
      }

      this.frame = null;
      this.packet = null;
      this.scaler = null;
      this.scalerFormat = -1;
      this.codec = null;
      this.format = null;
      this.buffer = null;
      this.view = null;
      this.planes = null;
      this.strides = null;
      this.streamIndex = -1;
      this.sourceWidth = 0;
      this.sourceHeight = 0;
   }

   private static final CharSequence open_gIAlu_s$lambda$0$0(Entry var0) {
      Intrinsics.checkNotNullParameter(var0, "<destruct>");
      String name = (String)var0.getKey();
      String value = (String)var0.getValue();
      return name + ": " + value + "\r\n";
   }

   private static final int open_gIAlu_s$lambda$0$edge(AVFormatContext opened, int i) {
      AVCodecParameters it = opened.streams(i).codecpar();
      int var3/* $VF was: $i$a$-let-DesktopCanvasDecoder$open$1$edge$1 */ = 0;
      return Math.max(it.width(), it.height());
   }

   public DesktopCanvasDecoder() {
      this(0, 1, null);
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopCanvasDecoder$Companion;",
            "",
            "<init>",
            "()V",
            "variants",
            "com/music/bitchord/desktop/DesktopCanvasDecoder$Companion$variants$1",
            "Lcom/music/bitchord/desktop/DesktopCanvasDecoder$Companion$variants$1;",
            "MAX_EDGE",
            "",
            "MIN_INTERVAL_MS",
            "",
            "desktopApp"
      }
   )
   public static final class Companion {
      private Companion() {
      }
   }
}
