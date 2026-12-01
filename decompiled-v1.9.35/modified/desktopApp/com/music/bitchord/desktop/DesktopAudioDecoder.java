package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.bytedeco.ffmpeg.avcodec.AVCodec;
import org.bytedeco.ffmpeg.avcodec.AVCodecContext;
import org.bytedeco.ffmpeg.avcodec.AVCodecParameters;
import org.bytedeco.ffmpeg.avcodec.AVPacket;
import org.bytedeco.ffmpeg.avformat.AVFormatContext;
import org.bytedeco.ffmpeg.avformat.AVIOContext;
import org.bytedeco.ffmpeg.avformat.AVInputFormat;
import org.bytedeco.ffmpeg.avformat.AVStream;
import org.bytedeco.ffmpeg.avformat.Read_packet_Pointer_BytePointer_int;
import org.bytedeco.ffmpeg.avformat.Seek_Pointer_long_int;
import org.bytedeco.ffmpeg.avutil.AVChannelLayout;
import org.bytedeco.ffmpeg.avutil.AVDictionary;
import org.bytedeco.ffmpeg.avutil.AVDictionaryEntry;
import org.bytedeco.ffmpeg.avutil.AVFrame;
import org.bytedeco.ffmpeg.avutil.AVRational;
import org.bytedeco.ffmpeg.global.avcodec;
import org.bytedeco.ffmpeg.global.avformat;
import org.bytedeco.ffmpeg.global.avutil;
import org.bytedeco.ffmpeg.global.swresample;
import org.bytedeco.ffmpeg.swresample.SwrContext;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b#\b\u0001\u0018\u0000 e2\u00020\u0001:\u0001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010=\u001a\b\u0012\u0004\u0012\u00020?0>2\u0006\u0010@\u001a\u00020A2\u0014\b\u0002\u0010B\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020A0C2\u0006\u0010D\u001a\u00020&2\b\b\u0002\u0010E\u001a\u00020\u001c2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010A¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u0004\u0018\u00010\u000f2\u0006\u0010J\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010KJ\u0018\u0010L\u001a\u00020*2\u0006\u0010J\u001a\u00020\u00052\u0006\u0010M\u001a\u00020\u000fH\u0002J\"\u0010N\u001a\u0002092\b\u0010O\u001a\u0004\u0018\u00010A2\u0006\u0010P\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u0005H\u0002J$\u0010Q\u001a\u00020\u00052\u0006\u0010@\u001a\u00020A2\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020A0CH\u0002J\u0010\u0010R\u001a\u00020A2\u0006\u0010S\u001a\u00020\u000fH\u0002J\u0018\u0010T\u001a\u00020\t2\u0006\u0010P\u001a\u00020\u00072\u0006\u0010U\u001a\u00020&H\u0002J\b\u0010V\u001a\u0004\u0018\u00010\u0018J\n\u0010W\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010X\u001a\u00020?2\u0006\u0010Y\u001a\u00020\u000fH\u0002J \u0010]\u001a\u00020\u001c2\u0006\u0010J\u001a\u00020\u00052\u0006\u0010^\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020\u0007H\u0002J\u0012\u0010_\u001a\u0004\u0018\u00010\u00182\u0006\u0010`\u001a\u00020\rH\u0002J\u0018\u0010a\u001a\u00020?2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010U\u001a\u00020&H\u0002J\u0010\u0010b\u001a\u00020\u001c2\u0006\u0010c\u001a\u00020*H\u0016J\b\u0010d\u001a\u00020?H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020&@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R$\u0010+\u001a\u0004\u0018\u00010*2\b\u0010%\u001a\u0004\u0018\u00010*@BX\u0086\u000e¢\u0006\n\n\u0002\u0010.\u001a\u0004\b,\u0010-R\u001e\u0010/\u001a\u00020*2\u0006\u0010%\u001a\u00020*@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R$\u00102\u001a\u0004\u0018\u00010*2\b\u0010%\u001a\u0004\u0018\u00010*@RX\u0096\u000e¢\u0006\n\n\u0002\u0010.\u001a\u0004\b3\u0010-R\u000e\u00104\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00107\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0004\n\u0002\u0010.R\u000e\u00108\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010:\u001a\u0004\u0018\u0001092\b\u0010%\u001a\u0004\u0018\u000109@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u001e\u0010Z\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000f@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\\¨\u0006f",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopAudioDecoder;",
         "Lcom/music/bitchord/desktop/DesktopSampleSource;",
         "<init>",
         "()V",
         "format",
         "Lorg/bytedeco/ffmpeg/avformat/AVFormatContext;",
         "codec",
         "Lorg/bytedeco/ffmpeg/avcodec/AVCodecContext;",
         "resampler",
         "Lorg/bytedeco/ffmpeg/swresample/SwrContext;",
         "packet",
         "Lorg/bytedeco/ffmpeg/avcodec/AVPacket;",
         "frame",
         "Lorg/bytedeco/ffmpeg/avutil/AVFrame;",
         "streamIndex",
         "",
         "streamTimeBase",
         "",
         "outputBuffer",
         "Lorg/bytedeco/javacpp/BytePointer;",
         "outputBufferSamples",
         "outputPlanes",
         "Lorg/bytedeco/javacpp/PointerPointer;",
         "scratch",
         "",
         "samples",
         "",
         "drained",
         "",
         "rangeSource",
         "Lcom/music/bitchord/desktop/DesktopRangeStream;",
         "avio",
         "Lorg/bytedeco/ffmpeg/avformat/AVIOContext;",
         "readPacket",
         "Lorg/bytedeco/ffmpeg/avformat/Read_packet_Pointer_BytePointer_int;",
         "seekPacket",
         "Lorg/bytedeco/ffmpeg/avformat/Seek_Pointer_long_int;",
         "value",
         "Lcom/music/bitchord/desktop/DesktopPcmFormat;",
         "outputFormat",
         "getOutputFormat",
         "()Lcom/music/bitchord/desktop/DesktopPcmFormat;",
         "",
         "durationUs",
         "getDurationUs",
         "()Ljava/lang/Long;",
         "Ljava/lang/Long;",
         "positionUs",
         "getPositionUs",
         "()J",
         "landedUs",
         "getLandedUs",
         "streamStartUs",
         "downmixMakeup",
         "",
         "trimBeforeUs",
         "landingPending",
         "Lcom/music/bitchord/desktop/DesktopStreamFormat;",
         "measuredFormat",
         "getMeasuredFormat",
         "()Lcom/music/bitchord/desktop/DesktopStreamFormat;",
         "open",
         "Lkotlin/Result;",
         "",
         "url",
         "",
         "headers",
         "",
         "requested",
         "windowed",
         "transport",
         "open-yxL6bBk",
         "(Ljava/lang/String;Ljava/util/Map;Lcom/music/bitchord/desktop/DesktopPcmFormat;ZLjava/lang/String;)Ljava/lang/Object;",
         "bestRendition",
         "container",
         "(Lorg/bytedeco/ffmpeg/avformat/AVFormatContext;)Ljava/lang/Integer;",
         "renditionBitrate",
         "index",
         "measure",
         "codecName",
         "context",
         "windowedContext",
         "describe",
         "status",
         "buildResampler",
         "target",
         "read",
         "readSamples",
         "applyDownmixMakeup",
         "count",
         "sampleCount",
         "getSampleCount",
         "()I",
         "pump",
         "pkt",
         "convert",
         "decoded",
         "ensureOutputCapacity",
         "seek",
         "micros",
         "close",
         "Companion",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopAudioDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopAudioDecoder.kt\ncom/music/bitchord/desktop/DesktopAudioDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,605:1\n1#2:606\n777#3:607\n873#3,2:608\n*S KotlinDebug\n*F\n+ 1 DesktopAudioDecoder.kt\ncom/music/bitchord/desktop/DesktopAudioDecoder\n*L\n257#1:607\n257#1:608,2\n*E\n"
)
public final class DesktopAudioDecoder implements DesktopSampleSource {
   @NotNull
   public static final DesktopAudioDecoder.Companion Companion = new DesktopAudioDecoder.Companion(null);
   @Nullable
   private AVFormatContext format;
   @Nullable
   private AVCodecContext codec;
   @Nullable
   private SwrContext resampler;
   @Nullable
   private AVPacket packet;
   @Nullable
   private AVFrame frame;
   private int streamIndex = -1;
   private double streamTimeBase = 1.0;
   @Nullable
   private BytePointer outputBuffer;
   private int outputBufferSamples;
   @Nullable
   private PointerPointer<BytePointer> outputPlanes;
   @NotNull
   private byte[] scratch = new byte[0];
   @NotNull
   private float[] samples = new float[0];
   private boolean drained;
   @Nullable
   private DesktopRangeStream rangeSource;
   @Nullable
   private AVIOContext avio;
   @Nullable
   private Read_packet_Pointer_BytePointer_int readPacket;
   @Nullable
   private Seek_Pointer_long_int seekPacket;
   @NotNull
   private DesktopPcmFormat outputFormat = new DesktopPcmFormat(44100, 2, 2, false, 8, null);
   @Nullable
   private Long durationUs;
   private long positionUs;
   @Nullable
   private Long landedUs;
   private long streamStartUs;
   private float downmixMakeup = 1.0F;
   @Nullable
   private Long trimBeforeUs;
   private boolean landingPending;
   @Nullable
   private DesktopStreamFormat measuredFormat;
   private int sampleCount;
   public static final int $stable = 8;
   public static final int IO_BUFFER_BYTES = 65536;
   public static final long MAX_SEEK_TRIM_US = 30000000L;
   public static final float DOWNMIX_MAKEUP_GAIN = 2.0F;
   public static final float DOWNMIX_CEILING = 0.98F;
   public static final int SEEK_CUR = 1;
   public static final int SEEK_END = 2;
   private static boolean networkReady;

   @NotNull
   public final DesktopPcmFormat getOutputFormat() {
      return this.outputFormat;
   }

   @Nullable
   public final Long getDurationUs() {
      return this.durationUs;
   }

   public final long getPositionUs() {
      return this.positionUs;
   }

   @Nullable
   @Override
   public Long getLandedUs() {
      return this.landedUs;
   }

   @Nullable
   public final DesktopStreamFormat getMeasuredFormat() {
      return this.measuredFormat;
   }

   @NotNull
   public final Object open_yxL6bBk/* $VF was: open-yxL6bBk */(
      @NotNull String url, @NotNull Map<String, String> headers, @NotNull DesktopPcmFormat requested, boolean windowed, @Nullable String transport
   ) {
      Intrinsics.checkNotNullParameter(url, "url");
      Intrinsics.checkNotNullParameter(headers, "headers");
      Intrinsics.checkNotNullParameter(requested, "requested");
      DesktopAudioDecoder var6 = this;

      DesktopAudioDecoder $this$open_yxL6bBk_u24lambda_u240;
      try {
         $this$open_yxL6bBk_u24lambda_u240 = var6;
         int var8/* $VF was: $i$a$-runCatching-DesktopAudioDecoder$open$1 */ = 0;
         avutil.av_log_set_level(16);
         Companion.ensureNetwork();
         AVDictionary options = new AVDictionary(null);
         if (!headers.isEmpty()) {
            String block = CollectionsKt.joinToString$default(
               headers.entrySet(), "", null, null, 0, null, DesktopAudioDecoder::open_yxL6bBk$lambda$0$0, 30, null
            );
            avutil.av_dict_set(options, "headers", block, 0);
            String var10000 = (String)headers.get("User-Agent");
            if (var10000 != null) {
               String it = var10000;
               int var12/* $VF was: $i$a$-let-DesktopAudioDecoder$open$1$1 */ = 0;
               avutil.av_dict_set(options, "user_agent", it, 0);
            }
         }

         avutil.av_dict_set(options, "reconnect", "1", 0);
         avutil.av_dict_set(options, "reconnect_streamed", "1", 0);
         avutil.av_dict_set(options, "reconnect_on_network_error", "1", 0);
         avutil.av_dict_set(options, "reconnect_delay_max", "5", 0);
         avutil.av_dict_set(options, "rw_timeout", "15000000", 0);
         AVFormatContext opened = windowed ? $this$open_yxL6bBk_u24lambda_u240.windowedContext(url, headers) : new AVFormatContext(null);
         String var48;
         if (transport != null) {
            var48 = transport.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var48, "toLowerCase(...)");
         } else {
            var48 = null;
         }

         String status = var48;
         AVInputFormat inputFormat = Intrinsics.areEqual(status, "hls")
            ? avformat.av_find_input_format("hls")
            : (Intrinsics.areEqual(status, "dash") ? avformat.av_find_input_format("dash") : null);
         int statusx = avformat.avformat_open_input(opened, windowed ? null : url, inputFormat, options);
         if (statusx < 0) {
            int var38/* $VF was: $i$a$-check-DesktopAudioDecoder$open$1$2 */ = 0;
            String var39 = "could not open stream (" + $this$open_yxL6bBk_u24lambda_u240.describe(statusx) + ")";
            throw new IllegalStateException(var39.toString());
         }

         $this$open_yxL6bBk_u24lambda_u240.format = opened;
         if (avformat.avformat_find_stream_info(opened, (AVDictionary)null) < 0) {
            int var36/* $VF was: $i$a$-check-DesktopAudioDecoder$open$1$3 */ = 0;
            String var37 = "no stream info";
            throw new IllegalStateException(var37.toString());
         }

         Integer var10001 = $this$open_yxL6bBk_u24lambda_u240.bestRendition(opened);
         $this$open_yxL6bBk_u24lambda_u240.streamIndex = var10001 != null ? var10001 : avformat.av_find_best_stream(opened, 1, -1, -1, (AVCodec)null, 0);
         if ($this$open_yxL6bBk_u24lambda_u240.streamIndex < 0) {
            int var34/* $VF was: $i$a$-check-DesktopAudioDecoder$open$1$4 */ = 0;
            String var35 = "no audio stream";
            throw new IllegalStateException(var35.toString());
         }

         int i = 0;

         for (int var32 = opened.nb_streams(); i < var32; i++) {
            if (i != $this$open_yxL6bBk_u24lambda_u240.streamIndex) {
               opened.streams(i).discard(48);
            }
         }

         AVStream stream = opened.streams($this$open_yxL6bBk_u24lambda_u240.streamIndex);
         AVRational timeBase = stream.time_base();
         $this$open_yxL6bBk_u24lambda_u240.streamTimeBase = (double)timeBase.num() / timeBase.den();
         Long decoder = stream.start_time();
         long it = decoder.longValue();
         DesktopAudioDecoder var18 = $this$open_yxL6bBk_u24lambda_u240;
         int var19/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$open$1$5 */ = 0;
         Boolean var51 = it != avutil.AV_NOPTS_VALUE;
         DesktopAudioDecoder var49 = var18;
         Long parameters = var51 ? decoder : null;
         long var53;
         if (parameters != null) {
            long itx = parameters.longValue();
            var18 = var18;
            int var23/* $VF was: $i$a$-let-DesktopAudioDecoder$open$1$6 */ = 0;
            Long var52 = (long)(itx * $this$open_yxL6bBk_u24lambda_u240.streamTimeBase * 1000000L);
            var49 = var18;
            var53 = var52.longValue();
         } else {
            var53 = 0L;
         }

         var49.streamStartUs = var53;
         AVCodecParameters parametersx = stream.codecpar();
         AVCodec var50 = avcodec.avcodec_find_decoder(parametersx.codec_id());
         if (var50 == null) {
            throw new IllegalStateException("no decoder for stream".toString());
         }

         AVCodec decoderx = var50;
         AVCodecContext context = avcodec.avcodec_alloc_context3(decoderx);
         if (avcodec.avcodec_parameters_to_context(context, parametersx) < 0) {
            var19/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$open$1$5 */ = 0;
            String var46 = "bad codec parameters";
            throw new IllegalStateException(var46.toString());
         }

         context.pkt_timebase(timeBase);
         if (avcodec.avcodec_open2(context, decoderx, (AVDictionary)null) < 0) {
            var19/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$open$1$5 */ = 0;
            String var44 = "decoder refused to open";
            throw new IllegalStateException(var44.toString());
         }

         $this$open_yxL6bBk_u24lambda_u240.codec = context;
         $this$open_yxL6bBk_u24lambda_u240.durationUs = opened.duration() != avutil.AV_NOPTS_VALUE && opened.duration() > 0L
            ? opened.duration()
            : (stream.duration() > 0L ? (long)(stream.duration() * $this$open_yxL6bBk_u24lambda_u240.streamTimeBase * 1000000L) : null);
         $this$open_yxL6bBk_u24lambda_u240.outputFormat = DesktopPcmFormat.copy$default(requested, context.sample_rate(), 0, 0, false, 14, null);
         $this$open_yxL6bBk_u24lambda_u240.downmixMakeup = context.ch_layout().nb_channels() > 2
               && $this$open_yxL6bBk_u24lambda_u240.outputFormat.getChannels() == 2
            ? 2.0F
            : 1.0F;
         BytePointer var10002 = decoderx.name();
         String var54 = var10002 != null ? var10002.getString() : null;
         Intrinsics.checkNotNull(context);
         $this$open_yxL6bBk_u24lambda_u240.measuredFormat = $this$open_yxL6bBk_u24lambda_u240.measure(var54, context, opened);
         $this$open_yxL6bBk_u24lambda_u240.resampler = $this$open_yxL6bBk_u24lambda_u240.buildResampler(context, $this$open_yxL6bBk_u24lambda_u240.outputFormat);
         $this$open_yxL6bBk_u24lambda_u240.packet = avcodec.av_packet_alloc();
         $this$open_yxL6bBk_u24lambda_u240.frame = avutil.av_frame_alloc();
         $this$open_yxL6bBk_u24lambda_u240.drained = false;
         $this$open_yxL6bBk_u24lambda_u240 = (DesktopAudioDecoder)Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
      } catch (Throwable var25) {
         $this$open_yxL6bBk_u24lambda_u240 = (DesktopAudioDecoder)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var25));
      }

      Object var26 = $this$open_yxL6bBk_u24lambda_u240;
      if (Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var26) != null) {
         int var28/* $VF was: $i$a$-onFailure-DesktopAudioDecoder$open$2 */ = 0;
         this.close();
      }

      return var26;
   }

   private final Integer bestRendition(AVFormatContext container) {
      Iterable $this$filter$iv = RangesKt.until((int)0, (int)container.nb_streams());
      int $i$f$filter = 0;
      Iterable $this$filterTo$iv$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         int i = ((Number)element$iv$iv).intValue();
         int var11/* $VF was: $i$a$-filter-DesktopAudioDecoder$bestRendition$audio$1 */ = 0;
         AVCodecParameters parameters = container.streams(i).codecpar();
         if (parameters.codec_type() == 1 && avcodec.avcodec_find_decoder(parameters.codec_id()) != null) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List audio = (List)destination$iv$iv;
      if (audio.size() < 2) {
         return null;
      }

      boolean atmosFirst = DesktopCodecs.INSTANCE.getSupportsDolbyAtmos() && DesktopAddonSettings.INSTANCE.getDolbyAtmosEnabled();
      Iterable var10000 = audio;
      Comparator var14 = new DesktopAudioDecoder$bestRendition$$inlined$compareBy$1(container, atmosFirst);
      Comparator var15 = new DesktopAudioDecoder$bestRendition$$inlined$thenBy$1(var14, container);
      return CollectionsKt.maxWithOrNull(var10000, new DesktopAudioDecoder$bestRendition$$inlined$thenBy$2<>(var15, this, container));
   }

   private final long renditionBitrate(AVFormatContext container, int index) {
      AVStream stream = container.streams(index);
      Long var5 = stream.codecpar().bit_rate();
      long it = var5.longValue();
      int var8/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$renditionBitrate$1 */ = 0;
      Long var4 = it > 0L ? var5 : null;
      if (var4 != null) {
         it = var4.longValue();
         var8/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$renditionBitrate$1 */ = 0;
         return it;
      }

      AVDictionaryEntry var9 = avutil.av_dict_get(stream.metadata(), "variant_bitrate", null, 0);
      if (var9 != null) {
         BytePointer var10 = var9.value();
         if (var10 != null) {
            String var11 = var10.getString();
            if (var11 != null) {
               Long var7 = StringsKt.toLongOrNull(var11);
               if (var7 != null) {
                  return var7;
               }
            }
         }
      }

      return 0L;
   }

   private final DesktopStreamFormat measure(String codecName, AVCodecContext context, AVFormatContext container) {
      Integer lossless = context.ch_layout().nb_channels();
      int it = lossless.intValue();
      int var7/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$measure$channels$1 */ = 0;
      Integer channels = it > 0 ? lossless : null;
      boolean losslessx = new DesktopStreamFormat(codecName, null, null, null, null, 30, null).isLossless();
      Integer var8 = context.bits_per_raw_sample();
      int itx = var8.intValue();
      int var10/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$measure$depth$1 */ = 0;
      Integer var10000 = itx > 0 ? var8 : null;
      if ((itx > 0 ? var8 : null) == null) {
         Integer var27 = avutil.av_get_bytes_per_sample(context.sample_fmt());
         var10/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$measure$depth$1 */ = var27.intValue();
         int var11/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$measure$depth$2 */ = 0;
         var10000 = (var10/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$measure$depth$1 */ > 0 ? var27 : null) != null
            ? var10/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$measure$depth$1 */ > 0 ? var27 : null * 8
            : null;
      }

      Integer depth = var10000;
      Long var28 = context.bit_rate();
      long itxx = var28.longValue();
      int var12/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$measure$bits$1 */ = 0;
      Long var50 = itxx > 0L ? var28 : null;
      if ((itxx > 0L ? var28 : null) == null) {
         Long var29 = container.bit_rate();
         long itxxx = var29.longValue();
         var12/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$measure$bits$1 */ = 0;
         var50 = itxxx > 0L ? var29 : null;
      }

      Long bits = var50;
      String var51 = codecName;
      Integer var10001;
      if (bits != null) {
         long var36 = bits.longValue();
         String var13 = codecName;
         var12/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$measure$bits$1 */ = 0;
         int var14 = (int)(var36 / 1000);
         Integer var30 = var14;
         var10/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$measure$depth$1 */ = var30.intValue();
         var13 = var13;
         int var40/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$measure$2 */ = 0;
         boolean var46 = var10/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$measure$depth$1 */ > 0;
         var51 = var13;
         var10001 = var46 ? var30 : null;
      } else {
         var10001 = null;
      }

      var8 = context.sample_rate();
      itx = var8.intValue();
      Integer var47 = var10001;
      String var44 = var51;
      var10/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$measure$depth$1 */ = 0;
      Boolean var15 = itx > 0;
      String var52 = var44;
      var10001 = var47;
      Integer var10002 = var15 ? var8 : null;
      Integer var10003;
      if (depth != null) {
         var8 = depth;
         itx = var8.intValue();
         Integer var49 = var10002;
         var47 = var47;
         var44 = var44;
         var10/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$measure$depth$1 */ = 0;
         boolean var16 = losslessx;
         var52 = var44;
         var10001 = var47;
         var10002 = var49;
         var10003 = var16 ? var8 : null;
      } else {
         var10003 = null;
      }

      Integer var17 = channels;
      Integer var18 = var10003;
      Integer var19 = var10002;
      Integer var20 = var10001;
      String var21 = var52;
      return new DesktopStreamFormat(var21, var20, var19, var18, var17);
   }

   private final AVFormatContext windowedContext(String url, Map<String, String> headers) {
      final DesktopRangeStream source = new DesktopRangeStream(url, headers, 0, 4, null);
      final byte[] scratch = new byte[65536];
      var read = new Read_packet_Pointer_BytePointer_int() {
         @Override
         public int call(Pointer opaque, BytePointer buffer, int size) {
            if (buffer == null) {
               return avutil.AVERROR_EOF;
            }

            int taken = source.read(scratch, Math.min(size, scratch.length));
            if (taken <= 0) {
               return avutil.AVERROR_EOF;
            }

            buffer.put(scratch, 0, taken);
            return taken;
         }
      };
      var seek = new Seek_Pointer_long_int() {
         @Override
         public long call(Pointer opaque, long offset, int whence) {
            if (whence == 65536) {
               return source.getLength();
            }

            long target = switch (whence) {
               case 1 -> source.position() + offset;
               case 2 -> source.getLength() + offset;
               default -> offset;
            };
            source.seek(target);
            return target;
         }
      };
      BytePointer buffer = new BytePointer(avutil.av_malloc(65536L));
      AVIOContext io = avformat.avio_alloc_context(buffer, 65536, 0, null, read, null, seek);
      AVFormatContext context = avformat.avformat_alloc_context();
      context.pb(io);
      this.rangeSource = source;
      this.readPacket = read;
      this.seekPacket = seek;
      this.avio = io;
      Intrinsics.checkNotNull(context);
      return context;
   }

   private final String describe(int status) {
      byte[] text = new byte[256];
      avutil.av_strerror(status, text, text.length);
      String message = StringsKt.trim(StringsKt.substringBefore$default(new String(text, Charsets.UTF_8), '\u0000', null, 2, null)).toString();
      CharSequence var4 = message;
      CharSequence var10000;
      if (StringsKt.isBlank(var4)) {
         int var5/* $VF was: $i$a$-ifBlank-DesktopAudioDecoder$describe$1 */ = 0;
         var10000 = "error " + status;
      } else {
         var10000 = var4;
      }

      return (String)var10000;
   }

   private final SwrContext buildResampler(AVCodecContext context, DesktopPcmFormat target) {
      AVChannelLayout outLayout = new AVChannelLayout();
      avutil.av_channel_layout_default(outLayout, target.getChannels());
      SwrContext swr = new SwrContext(null);
      int status = swresample.swr_alloc_set_opts2(
         swr,
         outLayout,
         DesktopAudioDecoderKt.sampleFormat(target),
         target.getSampleRate(),
         context.ch_layout(),
         context.sample_fmt(),
         context.sample_rate(),
         0,
         null
      );
      if (status < 0) {
         int var8/* $VF was: $i$a$-check-DesktopAudioDecoder$buildResampler$1 */ = 0;
         String var9 = "could not configure resampler";
         throw new IllegalStateException(var9.toString());
      } else if (swresample.swr_init(swr) < 0) {
         int var6/* $VF was: $i$a$-check-DesktopAudioDecoder$buildResampler$2 */ = 0;
         String var7 = "resampler refused these formats";
         throw new IllegalStateException(var7.toString());
      } else {
         return swr;
      }
   }

   @Nullable
   public final byte[] read() {
      if (this.codec == null) {
         return null;
      }

      AVCodecContext context = this.codec;
      if (this.format == null) {
         return null;
      }

      AVFormatContext container = this.format;
      if (this.packet == null) {
         return null;
      }

      AVPacket pkt = this.packet;
      if (this.frame == null) {
         return null;
      }

      AVFrame decoded = this.frame;

      while (true) {
         int received = avcodec.avcodec_receive_frame(context, decoded);
         if (received == 0) {
            byte[] var10000 = this.convert(decoded);
            if (var10000 == null) {
               return null;
            }

            byte[] block = var10000;
            if (block.length != 0) {
               return block;
            }
         } else {
            if (received == avutil.AVERROR_EOF) {
               return null;
            }

            if (!this.pump(container, pkt, context)) {
               return null;
            }
         }
      }
   }

   @Nullable
   @Override
   public float[] readSamples() {
      byte[] var10000 = this.read();
      if (var10000 == null) {
         return null;
      }

      byte[] block = var10000;
      int count = block.length / 4;
      if (this.samples.length < count) {
         this.samples = new float[count];
      }

      for (int index = 0; index < count; index++) {
         int at = index * 4;
         this.samples[index] = Float.intBitsToFloat(block[at] & 255 | (block[at + 1] & 255) << 8 | (block[at + 2] & 255) << 16 | block[at + 3] << 24);
      }

      if (this.downmixMakeup != 1.0F) {
         this.applyDownmixMakeup(count);
      }

      this.sampleCount = count;
      return this.samples;
   }

   private final void applyDownmixMakeup(int count) {
      float peak = 0.0F;

      for (int index = 0; index < count; index++) {
         float level = Math.abs(this.samples[index]);
         if (level > peak) {
            peak = level;
         }
      }

      if (!(peak <= 0.0F)) {
         float gain = peak * this.downmixMakeup > 0.98F ? 0.98F / peak : this.downmixMakeup;

         for (int index = 0; index < count; index++) {
            float[] var5 = this.samples;
            int var6 = index;
            var5[var6] *= gain;
         }
      }
   }

   @Override
   public int getSampleCount() {
      return this.sampleCount;
   }

   private final boolean pump(AVFormatContext container, AVPacket pkt, AVCodecContext context) {
      if (this.drained) {
         return false;
      }

      int read = avformat.av_read_frame(container, pkt);
      if (read < 0) {
         avcodec.avcodec_send_packet(context, null);
         this.drained = true;
         return true;
      }

      if (pkt.stream_index() == this.streamIndex) {
         avcodec.avcodec_send_packet(context, pkt);
      }

      avcodec.av_packet_unref(pkt);
      return true;
   }

   private final byte[] convert(AVFrame decoded) {
      if (this.resampler == null) {
         return null;
      }

      SwrContext swr = this.resampler;
      DesktopPcmFormat target = this.outputFormat;
      int capacity = RangesKt.coerceAtLeast(swresample.swr_get_out_samples(swr, decoded.nb_samples()), decoded.nb_samples());
      this.ensureOutputCapacity(capacity, target);
      if (this.outputPlanes == null) {
         return null;
      }

      PointerPointer planes = this.outputPlanes;
      int produced = swresample.swr_convert(swr, planes, capacity, decoded.data(), decoded.nb_samples());
      if (produced <= 0) {
         return new byte[0];
      }

      Long skip = decoded.best_effort_timestamp();
      long it = skip.longValue();
      int var13/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$convert$stamp$1 */ = 0;
      long stamp = (it != avutil.AV_NOPTS_VALUE ? skip : null) != null ? it != avutil.AV_NOPTS_VALUE ? skip : null : decoded.pts();
      Long frameUs = stamp != avutil.AV_NOPTS_VALUE ? (long)(stamp * this.streamTimeBase * 1000000L) - this.streamStartUs : null;
      if (frameUs != null) {
         this.positionUs = frameUs;
      }

      int skipx = 0;
      Long trimTo = this.trimBeforeUs;
      if (trimTo != null) {
         if (frameUs != null && trimTo - frameUs <= 30000000L) {
            skipx = (int)RangesKt.coerceIn((trimTo - frameUs) * target.getSampleRate() / 1000000L, 0L, produced);
            if (skipx < produced) {
               this.trimBeforeUs = null;
            }
         } else {
            this.trimBeforeUs = null;
         }
      }

      if (skipx >= produced) {
         return new byte[0];
      }

      if (this.landingPending) {
         this.landingPending = false;
         this.landedUs = frameUs != null ? frameUs + skipx * 1000000L / RangesKt.coerceAtLeast(target.getSampleRate(), 1) : null;
      }

      int bytes = (produced - skipx) * target.getFrameBytes();
      if (this.scratch.length < bytes) {
         this.scratch = new byte[bytes];
      }

      if (this.outputBuffer == null) {
         return null;
      }

      BytePointer buffer = this.outputBuffer;
      buffer.position((long)skipx * target.getFrameBytes());
      buffer.limit((long)produced * target.getFrameBytes());
      buffer.get(this.scratch, 0, bytes);
      byte[] var10000 = Arrays.copyOf(this.scratch, bytes);
      Intrinsics.checkNotNullExpressionValue(var10000, "copyOf(...)");
      return var10000;
   }

   private final void ensureOutputCapacity(int samples, DesktopPcmFormat target) {
      if (this.outputBuffer == null || samples > this.outputBufferSamples) {
         if (this.outputBuffer != null) {
            this.outputBuffer.deallocate();
         }

         long bytes = (long)samples * target.getFrameBytes();
         BytePointer buffer = new BytePointer(bytes);
         this.outputBuffer = buffer;
         this.outputBufferSamples = samples;
         PointerPointer var6 = new PointerPointer(1L);
         PointerPointer $this$ensureOutputCapacity_u24lambda_u240 = var6;
         DesktopAudioDecoder var9 = this;
         int var8/* $VF was: $i$a$-apply-DesktopAudioDecoder$ensureOutputCapacity$1 */ = 0;
         $this$ensureOutputCapacity_u24lambda_u240.put(0L, buffer);
         var9.outputPlanes = var6;
      }
   }

   @Override
   public boolean seek(long micros) {
      if (this.format == null) {
         return false;
      }

      AVFormatContext container = this.format;
      if (this.codec == null) {
         return false;
      }

      AVCodecContext context = this.codec;
      long target = (long)((micros + this.streamStartUs) / 1000000.0 / this.streamTimeBase);
      if (avformat.av_seek_frame(container, this.streamIndex, target, 1) < 0) {
         return false;
      }

      avcodec.avcodec_flush_buffers(context);
      this.drained = false;
      this.positionUs = micros;
      Long var7 = micros;
      long it = var7.longValue();
      DesktopAudioDecoder var11 = this;
      int var10/* $VF was: $i$a$-takeIf-DesktopAudioDecoder$seek$1 */ = 0;
      boolean var12 = it > 0L;
      var11.trimBeforeUs = var12 ? var7 : null;
      this.landingPending = true;
      this.landedUs = null;
      return true;
   }

   @Override
   public void close() {
      if (this.frame != null) {
         AVFrame it = this.frame;
         int var2/* $VF was: $i$a$-let-DesktopAudioDecoder$close$1 */ = 0;
         avutil.av_frame_free(it);
      }

      if (this.packet != null) {
         AVPacket it = this.packet;
         int var8/* $VF was: $i$a$-let-DesktopAudioDecoder$close$2 */ = 0;
         avcodec.av_packet_free(it);
      }

      if (this.resampler != null) {
         SwrContext it = this.resampler;
         int var9/* $VF was: $i$a$-let-DesktopAudioDecoder$close$3 */ = 0;
         swresample.swr_free(it);
      }

      if (this.codec != null) {
         AVCodecContext it = this.codec;
         int var10/* $VF was: $i$a$-let-DesktopAudioDecoder$close$4 */ = 0;
         avcodec.avcodec_free_context(it);
      }

      if (this.format != null) {
         AVFormatContext it = this.format;
         int var11/* $VF was: $i$a$-let-DesktopAudioDecoder$close$5 */ = 0;
         avformat.avformat_close_input(it);
      }

      if (this.outputBuffer != null) {
         this.outputBuffer.deallocate();
      }

      this.frame = null;
      this.packet = null;
      this.resampler = null;
      this.codec = null;
      this.format = null;
      this.outputBuffer = null;
      this.outputPlanes = null;
      this.outputBufferSamples = 0;
      this.measuredFormat = null;
      if (this.avio != null) {
         AVIOContext it = this.avio;
         int var12/* $VF was: $i$a$-let-DesktopAudioDecoder$close$6 */ = 0;
         avutil.av_free(it.buffer());
         it.buffer(null);
         avformat.avio_context_free(it);
      }

      this.avio = null;
      if (this.readPacket != null) {
         this.readPacket.deallocate();
      }

      if (this.seekPacket != null) {
         this.seekPacket.deallocate();
      }

      this.readPacket = null;
      this.seekPacket = null;
      this.rangeSource = null;
   }

   private static final CharSequence open_yxL6bBk$lambda$0$0(Entry var0) {
      Intrinsics.checkNotNullParameter(var0, "<destruct>");
      String name = (String)var0.getKey();
      String value = (String)var0.getValue();
      return name + ": " + value + "\r\n";
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0011\u001a\u00020\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012",
      d2 = {
            "Lcom/music/bitchord/desktop/DesktopAudioDecoder$Companion;",
            "",
            "<init>",
            "()V",
            "ensureNetworkReady",
            "",
            "IO_BUFFER_BYTES",
            "",
            "MAX_SEEK_TRIM_US",
            "",
            "DOWNMIX_MAKEUP_GAIN",
            "",
            "DOWNMIX_CEILING",
            "SEEK_CUR",
            "SEEK_END",
            "networkReady",
            "",
            "ensureNetwork",
            "desktopApp"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public final void ensureNetworkReady() {
         this.ensureNetwork();
      }

      public final void ensureNetwork() {
         if (!DesktopAudioDecoder.networkReady) {
            avformat.avformat_network_init();
            DesktopAudioDecoder.networkReady = true;
         }
      }
   }
}
