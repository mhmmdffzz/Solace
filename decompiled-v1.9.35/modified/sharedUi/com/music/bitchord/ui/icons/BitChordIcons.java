package com.music.bitchord.ui.icons;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.graphics.vector.ImageVector.Builder;
import androidx.compose.ui.unit.Dp;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u00005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0007\n\u0002\b-\n\u0002\u0010 \n\u0003\b°\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u000b\"\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\rH\u0002¢\u0006\u0002\u0010\u000eJ1\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\r2\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u000b\"\u00020\tH\u0002¢\u0006\u0002\u0010\u0011JG\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u000b\"\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0002\u0010\u0016J\u000e\u00108\u001a\u00020\u00072\u0006\u00109\u001a\u00020\rJ\u0010\u0010<\u001a\u00020\u00072\u0006\u00109\u001a\u00020\rH\u0002J\u0019\u0010µ\u0001\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001d\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001e\u0010\u001aR\u001b\u0010 \u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b!\u0010\u001aR\u001b\u0010#\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b$\u0010\u001aR\u001b\u0010&\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u001c\u001a\u0004\b'\u0010\u001aR\u001b\u0010)\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u001c\u001a\u0004\b*\u0010\u001aR\u001b\u0010,\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u001c\u001a\u0004\b-\u0010\u001aR\u001b\u0010/\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u001c\u001a\u0004\b0\u0010\u001aR\u001b\u00102\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u001c\u001a\u0004\b3\u0010\u001aR\u001b\u00105\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\u001c\u001a\u0004\b6\u0010\u001aR\u0014\u0010:\u001a\b\u0012\u0004\u0012\u00020\t0;X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010=\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b?\u0010\u001c\u001a\u0004\b>\u0010\u001aR\u001b\u0010@\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010\u001c\u001a\u0004\bA\u0010\u001aR\u001b\u0010C\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bE\u0010\u001c\u001a\u0004\bD\u0010\u001aR\u001b\u0010F\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bH\u0010\u001c\u001a\u0004\bG\u0010\u001aR\u001b\u0010I\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bK\u0010\u001c\u001a\u0004\bJ\u0010\u001aR\u001b\u0010L\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bN\u0010\u001c\u001a\u0004\bM\u0010\u001aR\u001b\u0010O\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010\u001c\u001a\u0004\bP\u0010\u001aR\u001b\u0010R\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bT\u0010\u001c\u001a\u0004\bS\u0010\u001aR\u001b\u0010U\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bW\u0010\u001c\u001a\u0004\bV\u0010\u001aR\u001b\u0010X\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010\u001c\u001a\u0004\bY\u0010\u001aR\u001b\u0010[\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b]\u0010\u001c\u001a\u0004\b\\\u0010\u001aR\u001b\u0010^\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b`\u0010\u001c\u001a\u0004\b_\u0010\u001aR\u001b\u0010a\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bc\u0010\u001c\u001a\u0004\bb\u0010\u001aR\u001b\u0010d\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bf\u0010\u001c\u001a\u0004\be\u0010\u001aR\u001b\u0010g\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bi\u0010\u001c\u001a\u0004\bh\u0010\u001aR\u001b\u0010j\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bl\u0010\u001c\u001a\u0004\bk\u0010\u001aR\u001b\u0010m\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bo\u0010\u001c\u001a\u0004\bn\u0010\u001aR\u001b\u0010p\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\br\u0010\u001c\u001a\u0004\bq\u0010\u001aR\u001b\u0010s\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bu\u0010\u001c\u001a\u0004\bt\u0010\u001aR\u001b\u0010v\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bx\u0010\u001c\u001a\u0004\bw\u0010\u001aR\u001b\u0010y\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b{\u0010\u001c\u001a\u0004\bz\u0010\u001aR\u001b\u0010|\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b~\u0010\u001c\u001a\u0004\b}\u0010\u001aR\u001d\u0010\u007f\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010\u001c\u001a\u0005\b\u0080\u0001\u0010\u001aR\u001e\u0010\u0082\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010\u001c\u001a\u0005\b\u0083\u0001\u0010\u001aR\u001e\u0010\u0085\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010\u001c\u001a\u0005\b\u0086\u0001\u0010\u001aR\u001e\u0010\u0088\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010\u001c\u001a\u0005\b\u0089\u0001\u0010\u001aR\u001e\u0010\u008b\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010\u001c\u001a\u0005\b\u008c\u0001\u0010\u001aR\u001e\u0010\u008e\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010\u001c\u001a\u0005\b\u008f\u0001\u0010\u001aR\u001e\u0010\u0091\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010\u001c\u001a\u0005\b\u0092\u0001\u0010\u001aR\u001e\u0010\u0094\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0096\u0001\u0010\u001c\u001a\u0005\b\u0095\u0001\u0010\u001aR\u001e\u0010\u0097\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0099\u0001\u0010\u001c\u001a\u0005\b\u0098\u0001\u0010\u001aR\u001e\u0010\u009a\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u009c\u0001\u0010\u001c\u001a\u0005\b\u009b\u0001\u0010\u001aR\u001e\u0010\u009d\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u009f\u0001\u0010\u001c\u001a\u0005\b\u009e\u0001\u0010\u001aR\u001e\u0010 \u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¢\u0001\u0010\u001c\u001a\u0005\b¡\u0001\u0010\u001aR\u001e\u0010£\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¥\u0001\u0010\u001c\u001a\u0005\b¤\u0001\u0010\u001aR\u001e\u0010¦\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¨\u0001\u0010\u001c\u001a\u0005\b§\u0001\u0010\u001aR\u001e\u0010©\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b«\u0001\u0010\u001c\u001a\u0005\bª\u0001\u0010\u001aR\u001e\u0010¬\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b®\u0001\u0010\u001c\u001a\u0005\b\u00ad\u0001\u0010\u001aR\u001e\u0010¯\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b±\u0001\u0010\u001c\u001a\u0005\b°\u0001\u0010\u001aR\u001e\u0010²\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b´\u0001\u0010\u001c\u001a\u0005\b³\u0001\u0010\u001aR\u000f\u0010¶\u0001\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010·\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¹\u0001\u0010\u001c\u001a\u0005\b¸\u0001\u0010\u001aR\u001e\u0010º\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¼\u0001\u0010\u001c\u001a\u0005\b»\u0001\u0010\u001aR\u001e\u0010½\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¿\u0001\u0010\u001c\u001a\u0005\b¾\u0001\u0010\u001aR\u001e\u0010À\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÂ\u0001\u0010\u001c\u001a\u0005\bÁ\u0001\u0010\u001aR\u001e\u0010Ã\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÅ\u0001\u0010\u001c\u001a\u0005\bÄ\u0001\u0010\u001aR\u001e\u0010Æ\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÈ\u0001\u0010\u001c\u001a\u0005\bÇ\u0001\u0010\u001aR\u001e\u0010É\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bË\u0001\u0010\u001c\u001a\u0005\bÊ\u0001\u0010\u001aR\u001e\u0010Ì\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÎ\u0001\u0010\u001c\u001a\u0005\bÍ\u0001\u0010\u001aR\u001e\u0010Ï\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÑ\u0001\u0010\u001c\u001a\u0005\bÐ\u0001\u0010\u001aR\u001e\u0010Ò\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÔ\u0001\u0010\u001c\u001a\u0005\bÓ\u0001\u0010\u001aR\u001e\u0010Õ\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b×\u0001\u0010\u001c\u001a\u0005\bÖ\u0001\u0010\u001aR\u001e\u0010Ø\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÚ\u0001\u0010\u001c\u001a\u0005\bÙ\u0001\u0010\u001aR\u001e\u0010Û\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÝ\u0001\u0010\u001c\u001a\u0005\bÜ\u0001\u0010\u001aR\u001e\u0010Þ\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bà\u0001\u0010\u001c\u001a\u0005\bß\u0001\u0010\u001aR\u001e\u0010á\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bã\u0001\u0010\u001c\u001a\u0005\bâ\u0001\u0010\u001aR\u001e\u0010ä\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bæ\u0001\u0010\u001c\u001a\u0005\bå\u0001\u0010\u001aR\u001e\u0010ç\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bé\u0001\u0010\u001c\u001a\u0005\bè\u0001\u0010\u001aR\u001e\u0010ê\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bì\u0001\u0010\u001c\u001a\u0005\bë\u0001\u0010\u001aR\u001e\u0010í\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bï\u0001\u0010\u001c\u001a\u0005\bî\u0001\u0010\u001aR\u001e\u0010ð\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bò\u0001\u0010\u001c\u001a\u0005\bñ\u0001\u0010\u001aR\u001e\u0010ó\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bõ\u0001\u0010\u001c\u001a\u0005\bô\u0001\u0010\u001aR\u001e\u0010ö\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bø\u0001\u0010\u001c\u001a\u0005\b÷\u0001\u0010\u001aR\u001e\u0010ù\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bû\u0001\u0010\u001c\u001a\u0005\bú\u0001\u0010\u001aR\u001e\u0010ü\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bþ\u0001\u0010\u001c\u001a\u0005\bý\u0001\u0010\u001aR\u001e\u0010ÿ\u0001\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0081\u0002\u0010\u001c\u001a\u0005\b\u0080\u0002\u0010\u001aR\u001e\u0010\u0082\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0084\u0002\u0010\u001c\u001a\u0005\b\u0083\u0002\u0010\u001aR\u001e\u0010\u0085\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0087\u0002\u0010\u001c\u001a\u0005\b\u0086\u0002\u0010\u001aR\u001e\u0010\u0088\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u008a\u0002\u0010\u001c\u001a\u0005\b\u0089\u0002\u0010\u001aR\u001e\u0010\u008b\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u008d\u0002\u0010\u001c\u001a\u0005\b\u008c\u0002\u0010\u001aR\u001e\u0010\u008e\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0090\u0002\u0010\u001c\u001a\u0005\b\u008f\u0002\u0010\u001aR\u001e\u0010\u0091\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0093\u0002\u0010\u001c\u001a\u0005\b\u0092\u0002\u0010\u001aR\u001e\u0010\u0094\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0096\u0002\u0010\u001c\u001a\u0005\b\u0095\u0002\u0010\u001aR\u001e\u0010\u0097\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0099\u0002\u0010\u001c\u001a\u0005\b\u0098\u0002\u0010\u001aR\u001e\u0010\u009a\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u009c\u0002\u0010\u001c\u001a\u0005\b\u009b\u0002\u0010\u001aR\u001e\u0010\u009d\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u009f\u0002\u0010\u001c\u001a\u0005\b\u009e\u0002\u0010\u001aR\u001e\u0010 \u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¢\u0002\u0010\u001c\u001a\u0005\b¡\u0002\u0010\u001aR\u001e\u0010£\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¥\u0002\u0010\u001c\u001a\u0005\b¤\u0002\u0010\u001aR\u001e\u0010¦\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¨\u0002\u0010\u001c\u001a\u0005\b§\u0002\u0010\u001aR\u001e\u0010©\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b«\u0002\u0010\u001c\u001a\u0005\bª\u0002\u0010\u001aR\u001e\u0010¬\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b®\u0002\u0010\u001c\u001a\u0005\b\u00ad\u0002\u0010\u001aR\u001e\u0010¯\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b±\u0002\u0010\u001c\u001a\u0005\b°\u0002\u0010\u001aR\u001e\u0010²\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b´\u0002\u0010\u001c\u001a\u0005\b³\u0002\u0010\u001aR\u001e\u0010µ\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b·\u0002\u0010\u001c\u001a\u0005\b¶\u0002\u0010\u001aR\u001e\u0010¸\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bº\u0002\u0010\u001c\u001a\u0005\b¹\u0002\u0010\u001aR\u001e\u0010»\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b½\u0002\u0010\u001c\u001a\u0005\b¼\u0002\u0010\u001aR\u001e\u0010¾\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÀ\u0002\u0010\u001c\u001a\u0005\b¿\u0002\u0010\u001aR\u001e\u0010Á\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÃ\u0002\u0010\u001c\u001a\u0005\bÂ\u0002\u0010\u001aR\u001e\u0010Ä\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÆ\u0002\u0010\u001c\u001a\u0005\bÅ\u0002\u0010\u001aR\u001e\u0010Ç\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÉ\u0002\u0010\u001c\u001a\u0005\bÈ\u0002\u0010\u001aR\u001e\u0010Ê\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÌ\u0002\u0010\u001c\u001a\u0005\bË\u0002\u0010\u001aR\u001e\u0010Í\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÏ\u0002\u0010\u001c\u001a\u0005\bÎ\u0002\u0010\u001aR\u001e\u0010Ð\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÒ\u0002\u0010\u001c\u001a\u0005\bÑ\u0002\u0010\u001aR\u001e\u0010Ó\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÕ\u0002\u0010\u001c\u001a\u0005\bÔ\u0002\u0010\u001aR\u001e\u0010Ö\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bØ\u0002\u0010\u001c\u001a\u0005\b×\u0002\u0010\u001aR\u001e\u0010Ù\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÛ\u0002\u0010\u001c\u001a\u0005\bÚ\u0002\u0010\u001aR\u001e\u0010Ü\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÞ\u0002\u0010\u001c\u001a\u0005\bÝ\u0002\u0010\u001aR\u001e\u0010ß\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bá\u0002\u0010\u001c\u001a\u0005\bà\u0002\u0010\u001aR\u001e\u0010â\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bä\u0002\u0010\u001c\u001a\u0005\bã\u0002\u0010\u001aR\u001e\u0010å\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bç\u0002\u0010\u001c\u001a\u0005\bæ\u0002\u0010\u001aR\u001e\u0010è\u0002\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bê\u0002\u0010\u001c\u001a\u0005\bé\u0002\u0010\u001a¨\u0006ë\u0002",
   d2 = {
         "Lcom/music/bitchord/ui/icons/BitChordIcons;",
         "",
         "<init>",
         "()V",
         "stroke",
         "Landroidx/compose/ui/graphics/SolidColor;",
         "lucide",
         "Landroidx/compose/ui/graphics/vector/ImageVector;",
         "name",
         "",
         "pathData",
         "",
         "strokeWidth",
         "",
         "(Ljava/lang/String;[Ljava/lang/String;F)Landroidx/compose/ui/graphics/vector/ImageVector;",
         "glyph",
         "viewport",
         "(Ljava/lang/String;F[Ljava/lang/String;)Landroidx/compose/ui/graphics/vector/ImageVector;",
         "AppleBand",
         "apple",
         "alpha",
         "fill",
         "(Ljava/lang/String;[Ljava/lang/String;FFF)Landroidx/compose/ui/graphics/vector/ImageVector;",
         "TRANSPORT_BOX",
         "Queue",
         "getQueue",
         "()Landroidx/compose/ui/graphics/vector/ImageVector;",
         "Queue$delegate",
         "Lkotlin/Lazy;",
         "Lyrics",
         "getLyrics",
         "Lyrics$delegate",
         "LyricsOff",
         "getLyricsOff",
         "LyricsOff$delegate",
         "TransportPlay",
         "getTransportPlay",
         "TransportPlay$delegate",
         "TransportPause",
         "getTransportPause",
         "TransportPause$delegate",
         "TransportNext",
         "getTransportNext",
         "TransportNext$delegate",
         "TransportPrevious",
         "getTransportPrevious",
         "TransportPrevious$delegate",
         "TransportShuffle",
         "getTransportShuffle",
         "TransportShuffle$delegate",
         "TransportRepeat",
         "getTransportRepeat",
         "TransportRepeat$delegate",
         "TransportRepeatOne",
         "getTransportRepeatOne",
         "TransportRepeatOne$delegate",
         "TransportVolume",
         "level",
         "volumeArcs",
         "",
         "volume",
         "Star",
         "getStar",
         "Star$delegate",
         "StarFilled",
         "getStarFilled",
         "StarFilled$delegate",
         "Close",
         "getClose",
         "Close$delegate",
         "Ellipsis",
         "getEllipsis",
         "Ellipsis$delegate",
         "Check",
         "getCheck",
         "Check$delegate",
         "Plus",
         "getPlus",
         "Plus$delegate",
         "Minus",
         "getMinus",
         "Minus$delegate",
         "ChevronRight",
         "getChevronRight",
         "ChevronRight$delegate",
         "ChevronLeft",
         "getChevronLeft",
         "ChevronLeft$delegate",
         "ChevronDown",
         "getChevronDown",
         "ChevronDown$delegate",
         "ChevronsUpDown",
         "getChevronsUpDown",
         "ChevronsUpDown$delegate",
         "ArrowUpRight",
         "getArrowUpRight",
         "ArrowUpRight$delegate",
         "ArrowUp",
         "getArrowUp",
         "ArrowUp$delegate",
         "ArrowDown",
         "getArrowDown",
         "ArrowDown$delegate",
         "Search",
         "getSearch",
         "Search$delegate",
         "Explore",
         "getExplore",
         "Explore$delegate",
         "Menu",
         "getMenu",
         "Menu$delegate",
         "CogIcon",
         "getCogIcon",
         "CogIcon$delegate",
         "Sliders",
         "getSliders",
         "Sliders$delegate",
         "ListMusic",
         "getListMusic",
         "ListMusic$delegate",
         "ListStart",
         "getListStart",
         "ListStart$delegate",
         "ListEnd",
         "getListEnd",
         "ListEnd$delegate",
         "ListPlus",
         "getListPlus",
         "ListPlus$delegate",
         "Loader",
         "getLoader",
         "Loader$delegate",
         "Maximize",
         "getMaximize",
         "Maximize$delegate",
         "Minimize",
         "getMinimize",
         "Minimize$delegate",
         "Maximize2",
         "getMaximize2",
         "Maximize2$delegate",
         "Users",
         "getUsers",
         "Users$delegate",
         "Shuffle",
         "getShuffle",
         "Shuffle$delegate",
         "Repeat",
         "getRepeat",
         "Repeat$delegate",
         "RepeatOff",
         "getRepeatOff",
         "RepeatOff$delegate",
         "SkipForward",
         "getSkipForward",
         "SkipForward$delegate",
         "Ruler",
         "getRuler",
         "Ruler$delegate",
         "Infinity",
         "getInfinity",
         "Infinity$delegate",
         "LyricsQuote",
         "getLyricsQuote",
         "LyricsQuote$delegate",
         "Play",
         "getPlay",
         "Play$delegate",
         "Home",
         "getHome",
         "Home$delegate",
         "TabExplore",
         "getTabExplore",
         "TabExplore$delegate",
         "TabLibrary",
         "getTabLibrary",
         "TabLibrary$delegate",
         "TabSearch",
         "getTabSearch",
         "TabSearch$delegate",
         "fontGlyph",
         "NOTE_PATH",
         "MusicNote",
         "getMusicNote",
         "MusicNote$delegate",
         "Playlist",
         "getPlaylist",
         "Playlist$delegate",
         "Download",
         "getDownload",
         "Download$delegate",
         "Clock",
         "getClock",
         "Clock$delegate",
         "Pin",
         "getPin",
         "Pin$delegate",
         "Performance",
         "getPerformance",
         "Performance$delegate",
         "FrameRate",
         "getFrameRate",
         "FrameRate$delegate",
         "Library",
         "getLibrary",
         "Library$delegate",
         "GridView",
         "getGridView",
         "GridView$delegate",
         "ListView",
         "getListView",
         "ListView$delegate",
         "Moon",
         "getMoon",
         "Moon$delegate",
         "FastForward",
         "getFastForward",
         "FastForward$delegate",
         "Ban",
         "getBan",
         "Ban$delegate",
         "Blur",
         "getBlur",
         "Blur$delegate",
         "Languages",
         "getLanguages",
         "Languages$delegate",
         "HardDrive",
         "getHardDrive",
         "HardDrive$delegate",
         "Trash",
         "getTrash",
         "Trash$delegate",
         "Picture",
         "getPicture",
         "Picture$delegate",
         "Folder",
         "getFolder",
         "Folder$delegate",
         "Funnel",
         "getFunnel",
         "Funnel$delegate",
         "EyeOff",
         "getEyeOff",
         "EyeOff$delegate",
         "Monitor",
         "getMonitor",
         "Monitor$delegate",
         "Brush",
         "getBrush",
         "Brush$delegate",
         "Wallpaper",
         "getWallpaper",
         "Wallpaper$delegate",
         "Sun",
         "getSun",
         "Sun$delegate",
         "Disc",
         "getDisc",
         "Disc$delegate",
         "Palette",
         "getPalette",
         "Palette$delegate",
         "Film",
         "getFilm",
         "Film$delegate",
         "VolumeMute",
         "getVolumeMute",
         "VolumeMute$delegate",
         "BarChart",
         "getBarChart",
         "BarChart$delegate",
         "Pencil",
         "getPencil",
         "Pencil$delegate",
         "Archive",
         "getArchive",
         "Archive$delegate",
         "AudioLines",
         "getAudioLines",
         "AudioLines$delegate",
         "AudioWaveform",
         "getAudioWaveform",
         "AudioWaveform$delegate",
         "SlidersVertical",
         "getSlidersVertical",
         "SlidersVertical$delegate",
         "Speaker",
         "getSpeaker",
         "Speaker$delegate",
         "Activity",
         "getActivity",
         "Activity$delegate",
         "Puzzle",
         "getPuzzle",
         "Puzzle$delegate",
         "CirclePlay",
         "getCirclePlay",
         "CirclePlay$delegate",
         "ChevronUp",
         "getChevronUp",
         "ChevronUp$delegate",
         "Calendar",
         "getCalendar",
         "Calendar$delegate",
         "Radio",
         "getRadio",
         "Radio$delegate",
         "Mic",
         "getMic",
         "Mic$delegate",
         "Album",
         "getAlbum",
         "Album$delegate",
         "Person",
         "getPerson",
         "Person$delegate",
         "PersonCircle",
         "getPersonCircle",
         "PersonCircle$delegate",
         "Ratio",
         "getRatio",
         "Ratio$delegate",
         "Clapperboard",
         "getClapperboard",
         "Clapperboard$delegate",
         "Sparkles",
         "getSparkles",
         "Sparkles$delegate",
         "Equalizer",
         "getEqualizer",
         "Equalizer$delegate",
         "Grip",
         "getGrip",
         "Grip$delegate",
         "Stop",
         "getStop",
         "Stop$delegate",
         "Headphones",
         "getHeadphones",
         "Headphones$delegate",
         "Undo",
         "getUndo",
         "Undo$delegate",
         "ThumbDown",
         "getThumbDown",
         "ThumbDown$delegate",
         "Lock",
         "getLock",
         "Lock$delegate",
         "Link",
         "getLink",
         "Link$delegate",
         "Globe",
         "getGlobe",
         "Globe$delegate",
         "Copy",
         "getCopy",
         "Copy$delegate",
         "LockOpen",
         "getLockOpen",
         "LockOpen$delegate",
         "sharedUi"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nBitChordIcons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitChordIcons.kt\ncom/music/bitchord/ui/icons/BitChordIcons\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1163:1\n122#2:1164\n122#2:1165\n122#2:1166\n122#2:1167\n122#2:1171\n122#2:1172\n2077#3,3:1168\n*S KotlinDebug\n*F\n+ 1 BitChordIcons.kt\ncom/music/bitchord/ui/icons/BitChordIcons\n*L\n41#1:1164\n66#1:1165\n99#1:1166\n236#1:1167\n600#1:1171\n625#1:1172\n245#1:1168,3\n*E\n"
)
public final class BitChordIcons {
   @NotNull
   public static final BitChordIcons INSTANCE = new BitChordIcons();
   @NotNull
   private static final SolidColor stroke = new SolidColor(Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), null);
   private static final float AppleBand = 0.625F;
   private static final float TRANSPORT_BOX = 28.0F;
   @NotNull
   private static final Lazy Queue$delegate = LazyKt.lazy(BitChordIcons::Queue_delegate$lambda$0);
   @NotNull
   private static final Lazy Lyrics$delegate = LazyKt.lazy(BitChordIcons::Lyrics_delegate$lambda$0);
   @NotNull
   private static final Lazy LyricsOff$delegate = LazyKt.lazy(BitChordIcons::LyricsOff_delegate$lambda$0);
   @NotNull
   private static final Lazy TransportPlay$delegate = LazyKt.lazy(BitChordIcons::TransportPlay_delegate$lambda$0);
   @NotNull
   private static final Lazy TransportPause$delegate = LazyKt.lazy(BitChordIcons::TransportPause_delegate$lambda$0);
   @NotNull
   private static final Lazy TransportNext$delegate = LazyKt.lazy(BitChordIcons::TransportNext_delegate$lambda$0);
   @NotNull
   private static final Lazy TransportPrevious$delegate = LazyKt.lazy(BitChordIcons::TransportPrevious_delegate$lambda$0);
   @NotNull
   private static final Lazy TransportShuffle$delegate = LazyKt.lazy(BitChordIcons::TransportShuffle_delegate$lambda$0);
   @NotNull
   private static final Lazy TransportRepeat$delegate = LazyKt.lazy(BitChordIcons::TransportRepeat_delegate$lambda$0);
   @NotNull
   private static final Lazy TransportRepeatOne$delegate = LazyKt.lazy(BitChordIcons::TransportRepeatOne_delegate$lambda$0);
   @NotNull
   private static final List<String> volumeArcs;
   @NotNull
   private static final Lazy Star$delegate = LazyKt.lazy(BitChordIcons::Star_delegate$lambda$0);
   @NotNull
   private static final Lazy StarFilled$delegate = LazyKt.lazy(BitChordIcons::StarFilled_delegate$lambda$0);
   @NotNull
   private static final Lazy Close$delegate = LazyKt.lazy(BitChordIcons::Close_delegate$lambda$0);
   @NotNull
   private static final Lazy Ellipsis$delegate = LazyKt.lazy(BitChordIcons::Ellipsis_delegate$lambda$0);
   @NotNull
   private static final Lazy Check$delegate = LazyKt.lazy(BitChordIcons::Check_delegate$lambda$0);
   @NotNull
   private static final Lazy Plus$delegate = LazyKt.lazy(BitChordIcons::Plus_delegate$lambda$0);
   @NotNull
   private static final Lazy Minus$delegate = LazyKt.lazy(BitChordIcons::Minus_delegate$lambda$0);
   @NotNull
   private static final Lazy ChevronRight$delegate = LazyKt.lazy(BitChordIcons::ChevronRight_delegate$lambda$0);
   @NotNull
   private static final Lazy ChevronLeft$delegate = LazyKt.lazy(BitChordIcons::ChevronLeft_delegate$lambda$0);
   @NotNull
   private static final Lazy ChevronDown$delegate = LazyKt.lazy(BitChordIcons::ChevronDown_delegate$lambda$0);
   @NotNull
   private static final Lazy ChevronsUpDown$delegate = LazyKt.lazy(BitChordIcons::ChevronsUpDown_delegate$lambda$0);
   @NotNull
   private static final Lazy ArrowUpRight$delegate = LazyKt.lazy(BitChordIcons::ArrowUpRight_delegate$lambda$0);
   @NotNull
   private static final Lazy ArrowUp$delegate = LazyKt.lazy(BitChordIcons::ArrowUp_delegate$lambda$0);
   @NotNull
   private static final Lazy ArrowDown$delegate = LazyKt.lazy(BitChordIcons::ArrowDown_delegate$lambda$0);
   @NotNull
   private static final Lazy Search$delegate = LazyKt.lazy(BitChordIcons::Search_delegate$lambda$0);
   @NotNull
   private static final Lazy Explore$delegate = LazyKt.lazy(BitChordIcons::Explore_delegate$lambda$0);
   @NotNull
   private static final Lazy Menu$delegate = LazyKt.lazy(BitChordIcons::Menu_delegate$lambda$0);
   @NotNull
   private static final Lazy CogIcon$delegate = LazyKt.lazy(BitChordIcons::CogIcon_delegate$lambda$0);
   @NotNull
   private static final Lazy Sliders$delegate = LazyKt.lazy(BitChordIcons::Sliders_delegate$lambda$0);
   @NotNull
   private static final Lazy ListMusic$delegate = LazyKt.lazy(BitChordIcons::ListMusic_delegate$lambda$0);
   @NotNull
   private static final Lazy ListStart$delegate = LazyKt.lazy(BitChordIcons::ListStart_delegate$lambda$0);
   @NotNull
   private static final Lazy ListEnd$delegate = LazyKt.lazy(BitChordIcons::ListEnd_delegate$lambda$0);
   @NotNull
   private static final Lazy ListPlus$delegate = LazyKt.lazy(BitChordIcons::ListPlus_delegate$lambda$0);
   @NotNull
   private static final Lazy Loader$delegate = LazyKt.lazy(BitChordIcons::Loader_delegate$lambda$0);
   @NotNull
   private static final Lazy Maximize$delegate = LazyKt.lazy(BitChordIcons::Maximize_delegate$lambda$0);
   @NotNull
   private static final Lazy Minimize$delegate = LazyKt.lazy(BitChordIcons::Minimize_delegate$lambda$0);
   @NotNull
   private static final Lazy Maximize2$delegate = LazyKt.lazy(BitChordIcons::Maximize2_delegate$lambda$0);
   @NotNull
   private static final Lazy Users$delegate = LazyKt.lazy(BitChordIcons::Users_delegate$lambda$0);
   @NotNull
   private static final Lazy Shuffle$delegate = LazyKt.lazy(BitChordIcons::Shuffle_delegate$lambda$0);
   @NotNull
   private static final Lazy Repeat$delegate = LazyKt.lazy(BitChordIcons::Repeat_delegate$lambda$0);
   @NotNull
   private static final Lazy RepeatOff$delegate = LazyKt.lazy(BitChordIcons::RepeatOff_delegate$lambda$0);
   @NotNull
   private static final Lazy SkipForward$delegate = LazyKt.lazy(BitChordIcons::SkipForward_delegate$lambda$0);
   @NotNull
   private static final Lazy Ruler$delegate = LazyKt.lazy(BitChordIcons::Ruler_delegate$lambda$0);
   @NotNull
   private static final Lazy Infinity$delegate = LazyKt.lazy(BitChordIcons::Infinity_delegate$lambda$0);
   @NotNull
   private static final Lazy LyricsQuote$delegate = LazyKt.lazy(BitChordIcons::LyricsQuote_delegate$lambda$0);
   @NotNull
   private static final Lazy Play$delegate = LazyKt.lazy(BitChordIcons::Play_delegate$lambda$0);
   @NotNull
   private static final Lazy Home$delegate = LazyKt.lazy(BitChordIcons::Home_delegate$lambda$0);
   @NotNull
   private static final Lazy TabExplore$delegate = LazyKt.lazy(BitChordIcons::TabExplore_delegate$lambda$0);
   @NotNull
   private static final Lazy TabLibrary$delegate = LazyKt.lazy(BitChordIcons::TabLibrary_delegate$lambda$0);
   @NotNull
   private static final Lazy TabSearch$delegate = LazyKt.lazy(BitChordIcons::TabSearch_delegate$lambda$0);
   @NotNull
   private static final String NOTE_PATH = "M9.732 19.241c1.077 0 2.688-.79 2.688-2.922V9.617c0-.388.074-.469.418-.542l3.347-.732a.48.48 0 0 0 .403-.484V5.105c0-.388-.315-.637-.689-.563l-3.764.82c-.47.102-.725.359-.725.769l.014 8.144c.037.36-.132.594-.454.66l-1.164.241c-1.465.308-2.154 1.055-2.154 2.16 0 1.122.864 1.905 2.08 1.905";
   @NotNull
   private static final Lazy MusicNote$delegate = LazyKt.lazy(BitChordIcons::MusicNote_delegate$lambda$0);
   @NotNull
   private static final Lazy Playlist$delegate = LazyKt.lazy(BitChordIcons::Playlist_delegate$lambda$0);
   @NotNull
   private static final Lazy Download$delegate = LazyKt.lazy(BitChordIcons::Download_delegate$lambda$0);
   @NotNull
   private static final Lazy Clock$delegate = LazyKt.lazy(BitChordIcons::Clock_delegate$lambda$0);
   @NotNull
   private static final Lazy Pin$delegate = LazyKt.lazy(BitChordIcons::Pin_delegate$lambda$0);
   @NotNull
   private static final Lazy Performance$delegate = LazyKt.lazy(BitChordIcons::Performance_delegate$lambda$0);
   @NotNull
   private static final Lazy FrameRate$delegate = LazyKt.lazy(BitChordIcons::FrameRate_delegate$lambda$0);
   @NotNull
   private static final Lazy Library$delegate = LazyKt.lazy(BitChordIcons::Library_delegate$lambda$0);
   @NotNull
   private static final Lazy GridView$delegate = LazyKt.lazy(BitChordIcons::GridView_delegate$lambda$0);
   @NotNull
   private static final Lazy ListView$delegate = LazyKt.lazy(BitChordIcons::ListView_delegate$lambda$0);
   @NotNull
   private static final Lazy Moon$delegate = LazyKt.lazy(BitChordIcons::Moon_delegate$lambda$0);
   @NotNull
   private static final Lazy FastForward$delegate = LazyKt.lazy(BitChordIcons::FastForward_delegate$lambda$0);
   @NotNull
   private static final Lazy Ban$delegate = LazyKt.lazy(BitChordIcons::Ban_delegate$lambda$0);
   @NotNull
   private static final Lazy Blur$delegate = LazyKt.lazy(BitChordIcons::Blur_delegate$lambda$0);
   @NotNull
   private static final Lazy Languages$delegate = LazyKt.lazy(BitChordIcons::Languages_delegate$lambda$0);
   @NotNull
   private static final Lazy HardDrive$delegate = LazyKt.lazy(BitChordIcons::HardDrive_delegate$lambda$0);
   @NotNull
   private static final Lazy Trash$delegate = LazyKt.lazy(BitChordIcons::Trash_delegate$lambda$0);
   @NotNull
   private static final Lazy Picture$delegate = LazyKt.lazy(BitChordIcons::Picture_delegate$lambda$0);
   @NotNull
   private static final Lazy Folder$delegate = LazyKt.lazy(BitChordIcons::Folder_delegate$lambda$0);
   @NotNull
   private static final Lazy Funnel$delegate = LazyKt.lazy(BitChordIcons::Funnel_delegate$lambda$0);
   @NotNull
   private static final Lazy EyeOff$delegate = LazyKt.lazy(BitChordIcons::EyeOff_delegate$lambda$0);
   @NotNull
   private static final Lazy Monitor$delegate = LazyKt.lazy(BitChordIcons::Monitor_delegate$lambda$0);
   @NotNull
   private static final Lazy Brush$delegate = LazyKt.lazy(BitChordIcons::Brush_delegate$lambda$0);
   @NotNull
   private static final Lazy Wallpaper$delegate = LazyKt.lazy(BitChordIcons::Wallpaper_delegate$lambda$0);
   @NotNull
   private static final Lazy Sun$delegate = LazyKt.lazy(BitChordIcons::Sun_delegate$lambda$0);
   @NotNull
   private static final Lazy Disc$delegate = LazyKt.lazy(BitChordIcons::Disc_delegate$lambda$0);
   @NotNull
   private static final Lazy Palette$delegate = LazyKt.lazy(BitChordIcons::Palette_delegate$lambda$0);
   @NotNull
   private static final Lazy Film$delegate = LazyKt.lazy(BitChordIcons::Film_delegate$lambda$0);
   @NotNull
   private static final Lazy VolumeMute$delegate = LazyKt.lazy(BitChordIcons::VolumeMute_delegate$lambda$0);
   @NotNull
   private static final Lazy BarChart$delegate = LazyKt.lazy(BitChordIcons::BarChart_delegate$lambda$0);
   @NotNull
   private static final Lazy Pencil$delegate = LazyKt.lazy(BitChordIcons::Pencil_delegate$lambda$0);
   @NotNull
   private static final Lazy Archive$delegate = LazyKt.lazy(BitChordIcons::Archive_delegate$lambda$0);
   @NotNull
   private static final Lazy AudioLines$delegate = LazyKt.lazy(BitChordIcons::AudioLines_delegate$lambda$0);
   @NotNull
   private static final Lazy AudioWaveform$delegate = LazyKt.lazy(BitChordIcons::AudioWaveform_delegate$lambda$0);
   @NotNull
   private static final Lazy SlidersVertical$delegate = LazyKt.lazy(BitChordIcons::SlidersVertical_delegate$lambda$0);
   @NotNull
   private static final Lazy Speaker$delegate = LazyKt.lazy(BitChordIcons::Speaker_delegate$lambda$0);
   @NotNull
   private static final Lazy Activity$delegate = LazyKt.lazy(BitChordIcons::Activity_delegate$lambda$0);
   @NotNull
   private static final Lazy Puzzle$delegate = LazyKt.lazy(BitChordIcons::Puzzle_delegate$lambda$0);
   @NotNull
   private static final Lazy CirclePlay$delegate = LazyKt.lazy(BitChordIcons::CirclePlay_delegate$lambda$0);
   @NotNull
   private static final Lazy ChevronUp$delegate = LazyKt.lazy(BitChordIcons::ChevronUp_delegate$lambda$0);
   @NotNull
   private static final Lazy Calendar$delegate = LazyKt.lazy(BitChordIcons::Calendar_delegate$lambda$0);
   @NotNull
   private static final Lazy Radio$delegate = LazyKt.lazy(BitChordIcons::Radio_delegate$lambda$0);
   @NotNull
   private static final Lazy Mic$delegate = LazyKt.lazy(BitChordIcons::Mic_delegate$lambda$0);
   @NotNull
   private static final Lazy Album$delegate = LazyKt.lazy(BitChordIcons::Album_delegate$lambda$0);
   @NotNull
   private static final Lazy Person$delegate = LazyKt.lazy(BitChordIcons::Person_delegate$lambda$0);
   @NotNull
   private static final Lazy PersonCircle$delegate = LazyKt.lazy(BitChordIcons::PersonCircle_delegate$lambda$0);
   @NotNull
   private static final Lazy Ratio$delegate = LazyKt.lazy(BitChordIcons::Ratio_delegate$lambda$0);
   @NotNull
   private static final Lazy Clapperboard$delegate = LazyKt.lazy(BitChordIcons::Clapperboard_delegate$lambda$0);
   @NotNull
   private static final Lazy Sparkles$delegate = LazyKt.lazy(BitChordIcons::Sparkles_delegate$lambda$0);
   @NotNull
   private static final Lazy Equalizer$delegate = LazyKt.lazy(BitChordIcons::Equalizer_delegate$lambda$0);
   @NotNull
   private static final Lazy Grip$delegate = LazyKt.lazy(BitChordIcons::Grip_delegate$lambda$0);
   @NotNull
   private static final Lazy Stop$delegate = LazyKt.lazy(BitChordIcons::Stop_delegate$lambda$0);
   @NotNull
   private static final Lazy Headphones$delegate = LazyKt.lazy(BitChordIcons::Headphones_delegate$lambda$0);
   @NotNull
   private static final Lazy Undo$delegate = LazyKt.lazy(BitChordIcons::Undo_delegate$lambda$0);
   @NotNull
   private static final Lazy ThumbDown$delegate = LazyKt.lazy(BitChordIcons::ThumbDown_delegate$lambda$0);
   @NotNull
   private static final Lazy Lock$delegate = LazyKt.lazy(BitChordIcons::Lock_delegate$lambda$0);
   @NotNull
   private static final Lazy Link$delegate = LazyKt.lazy(BitChordIcons::Link_delegate$lambda$0);
   @NotNull
   private static final Lazy Globe$delegate = LazyKt.lazy(BitChordIcons::Globe_delegate$lambda$0);
   @NotNull
   private static final Lazy Copy$delegate = LazyKt.lazy(BitChordIcons::Copy_delegate$lambda$0);
   @NotNull
   private static final Lazy LockOpen$delegate = LazyKt.lazy(BitChordIcons::LockOpen_delegate$lambda$0);
   public static final int $stable = 8;

   private BitChordIcons() {
   }

   private final ImageVector lucide(String name, String[] pathData, float strokeWidth) {
      int $this$dp$iv = 24;
      int $i$f$getDp = 0;
      float var10003 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 24;
      $i$f$getDp = 0;
      Builder var11 = new Builder(name, var10003, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 24.0F, 24.0F, 0L, 0, false, 224, null);
      Builder $this$lucide_u24lambda_u240 = var11;
      int var6/* $VF was: $i$a$-apply-BitChordIcons$lucide$1 */ = 0;
      int var7 = 0;

      for (int var8 = pathData.length; var7 < var8; var7++) {
         String d = pathData[var7];
         Builder.addPath_oIyEayM$default/* $VF was: addPath-oIyEayM$default */(
            $this$lucide_u24lambda_u240,
            VectorKt.addPathNodes(d),
            0,
            null,
            null,
            0.0F,
            stroke,
            0.0F,
            strokeWidth,
            StrokeCap.Companion.getRound_KaPHkGw/* $VF was: getRound-KaPHkGw */(),
            StrokeJoin.Companion.getRound_LxFBmk8/* $VF was: getRound-LxFBmk8 */(),
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            15454,
            null
         );
      }

      return var11.build();
   }

   private final ImageVector glyph(String name, float viewport, String... pathData) {
      int $this$dp$iv = 24;
      int $i$f$getDp = 0;
      float var10003 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 24;
      $i$f$getDp = 0;
      Builder var11 = new Builder(name, var10003, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), viewport, viewport, 0L, 0, false, 224, null);
      Builder $this$glyph_u24lambda_u240 = var11;
      int var6/* $VF was: $i$a$-apply-BitChordIcons$glyph$1 */ = 0;
      int var7 = 0;

      for (int var8 = pathData.length; var7 < var8; var7++) {
         String d = pathData[var7];
         Builder.addPath_oIyEayM$default/* $VF was: addPath-oIyEayM$default */(
            $this$glyph_u24lambda_u240, VectorKt.addPathNodes(d), 0, null, stroke, 0.0F, null, 0.0F, 0.0F, 0, 0, 0.0F, 0.0F, 0.0F, 0.0F, 16374, null
         );
      }

      return var11.build();
   }

   private final ImageVector apple(String name, String[] pathData, float viewport, float alpha, float fill) {
      int $this$dp$iv = 24;
      int $i$f$getDp = 0;
      float var10003 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 24;
      $i$f$getDp = 0;
      Builder var13 = new Builder(name, var10003, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), viewport, viewport, 0L, 0, false, 224, null);
      Builder $this$apple_u24lambda_u240 = var13;
      int var8/* $VF was: $i$a$-apply-BitChordIcons$apple$1 */ = 0;
      if (fill > 0.0F) {
         float scale = 0.625F / fill;
         Builder.addGroup$default($this$apple_u24lambda_u240, null, 0.0F, viewport / 2.0F, viewport / 2.0F, scale, scale, 0.0F, 0.0F, null, 451, null);
      }

      int var16 = 0;

      for (int var10 = pathData.length; var16 < var10; var16++) {
         String d = pathData[var16];
         Builder.addPath_oIyEayM$default/* $VF was: addPath-oIyEayM$default */(
            $this$apple_u24lambda_u240, VectorKt.addPathNodes(d), 0, null, stroke, alpha, null, 0.0F, 0.0F, 0, 0, 0.0F, 0.0F, 0.0F, 0.0F, 16358, null
         );
      }

      return var13.build();
   }

   @NotNull
   public final ImageVector getQueue() {
      Lazy var1 = Queue$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getLyrics() {
      Lazy var1 = Lyrics$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getLyricsOff() {
      Lazy var1 = LyricsOff$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getTransportPlay() {
      Lazy var1 = TransportPlay$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getTransportPause() {
      Lazy var1 = TransportPause$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getTransportNext() {
      Lazy var1 = TransportNext$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getTransportPrevious() {
      Lazy var1 = TransportPrevious$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getTransportShuffle() {
      Lazy var1 = TransportShuffle$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getTransportRepeat() {
      Lazy var1 = TransportRepeat$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getTransportRepeatOne() {
      Lazy var1 = TransportRepeatOne$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector TransportVolume(float level) {
      return this.volume(level);
   }

   private final ImageVector volume(float level) {
      int lit = level <= 0.0F ? 0 : (level < 0.33333334F ? 1 : (level < 0.6666667F ? 2 : 3));
      String var10002 = "bc_transport_volume_" + lit;
      int $this$dp$iv = 24;
      int $i$f$getDp = 0;
      float var10003 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 24;
      $i$f$getDp = 0;
      Builder var16 = new Builder(var10002, var10003, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 64.0F, 64.0F, 0L, 0, false, 224, null);
      Builder $this$volume_u24lambda_u240 = var16;
      int var5/* $VF was: $i$a$-apply-BitChordIcons$volume$1 */ = 0;
      Builder.addPath_oIyEayM$default/* $VF was: addPath-oIyEayM$default */(
         $this$volume_u24lambda_u240,
         VectorKt.addPathNodes(
            "M25.477 51.06c1.4129 0 2.431 -1.0389 2.431 -2.431v-33.141c0 -1.3921 -1.0181 -2.5349 -2.4726 -2.5349 -1.0181 0 -1.7038 0.4363 -2.805 1.4752l-9.2046 8.6644c-0.1454 0.1246 -0.3117 0.187 -0.5194 0.187h-6.2126c-2.9297 0 -4.5088 1.5999 -4.5088 4.7374v8.0411c0 3.1167 1.5791 4.7166 4.5088 4.7166h6.2126c0.2078 0 0.374 0.0623 0.5195 0.187l9.2046 8.7475c0.9973 0.935 1.8285 1.3506 2.8466 1.3506z"
         ),
         0,
         null,
         stroke,
         0.0F,
         null,
         0.0F,
         0.0F,
         0,
         0,
         0.0F,
         0.0F,
         0.0F,
         0.0F,
         16374,
         null
      );
      Iterable $this$forEachIndexed$iv = volumeArcs;
      int $i$f$forEachIndexed = 0;
      int index$iv = 0;

      for (Object item$iv : $this$forEachIndexed$iv) {
         int var11 = index$iv++;
         if (var11 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         String arc = (String)item$iv;
         int index = var11;
         int var14/* $VF was: $i$a$-forEachIndexed-BitChordIcons$volume$1$1 */ = 0;
         Builder.addPath_oIyEayM$default/* $VF was: addPath-oIyEayM$default */(
            $this$volume_u24lambda_u240,
            VectorKt.addPathNodes(arc),
            0,
            null,
            stroke,
            index < lit ? 1.0F : 0.25F,
            null,
            0.0F,
            0.0F,
            0,
            0,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            16358,
            null
         );
      }

      return var16.build();
   }

   @NotNull
   public final ImageVector getStar() {
      Lazy var1 = Star$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getStarFilled() {
      Lazy var1 = StarFilled$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getClose() {
      Lazy var1 = Close$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getEllipsis() {
      Lazy var1 = Ellipsis$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getCheck() {
      Lazy var1 = Check$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getPlus() {
      Lazy var1 = Plus$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getMinus() {
      Lazy var1 = Minus$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getChevronRight() {
      Lazy var1 = ChevronRight$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getChevronLeft() {
      Lazy var1 = ChevronLeft$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getChevronDown() {
      Lazy var1 = ChevronDown$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getChevronsUpDown() {
      Lazy var1 = ChevronsUpDown$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getArrowUpRight() {
      Lazy var1 = ArrowUpRight$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getArrowUp() {
      Lazy var1 = ArrowUp$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getArrowDown() {
      Lazy var1 = ArrowDown$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getSearch() {
      Lazy var1 = Search$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getExplore() {
      Lazy var1 = Explore$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getMenu() {
      Lazy var1 = Menu$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getCogIcon() {
      Lazy var1 = CogIcon$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getSliders() {
      Lazy var1 = Sliders$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getListMusic() {
      Lazy var1 = ListMusic$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getListStart() {
      Lazy var1 = ListStart$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getListEnd() {
      Lazy var1 = ListEnd$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getListPlus() {
      Lazy var1 = ListPlus$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getLoader() {
      Lazy var1 = Loader$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getMaximize() {
      Lazy var1 = Maximize$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getMinimize() {
      Lazy var1 = Minimize$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getMaximize2() {
      Lazy var1 = Maximize2$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getUsers() {
      Lazy var1 = Users$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getShuffle() {
      Lazy var1 = Shuffle$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getRepeat() {
      Lazy var1 = Repeat$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getRepeatOff() {
      Lazy var1 = RepeatOff$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getSkipForward() {
      Lazy var1 = SkipForward$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getRuler() {
      Lazy var1 = Ruler$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getInfinity() {
      Lazy var1 = Infinity$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getLyricsQuote() {
      Lazy var1 = LyricsQuote$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getPlay() {
      Lazy var1 = Play$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getHome() {
      Lazy var1 = Home$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getTabExplore() {
      Lazy var1 = TabExplore$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getTabLibrary() {
      Lazy var1 = TabLibrary$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getTabSearch() {
      Lazy var1 = TabSearch$delegate;
      return (ImageVector)var1.getValue();
   }

   private final ImageVector fontGlyph(String name, String pathData) {
      int $this$dp$iv = 24;
      int $i$f$getDp = 0;
      float var10003 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 24;
      $i$f$getDp = 0;
      return Builder.addPath_oIyEayM$default/* $VF was: addPath-oIyEayM$default */(
            new Builder(name, var10003, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 512.0F, 512.0F, 0L, 0, false, 224, null),
            VectorKt.addPathNodes(pathData),
            0,
            null,
            stroke,
            0.0F,
            null,
            0.0F,
            0.0F,
            0,
            0,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            16374,
            null
         )
         .build();
   }

   @NotNull
   public final ImageVector getMusicNote() {
      Lazy var1 = MusicNote$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getPlaylist() {
      Lazy var1 = Playlist$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getDownload() {
      Lazy var1 = Download$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getClock() {
      Lazy var1 = Clock$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getPin() {
      Lazy var1 = Pin$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getPerformance() {
      Lazy var1 = Performance$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getFrameRate() {
      Lazy var1 = FrameRate$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getLibrary() {
      Lazy var1 = Library$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getGridView() {
      Lazy var1 = GridView$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getListView() {
      Lazy var1 = ListView$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getMoon() {
      Lazy var1 = Moon$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getFastForward() {
      Lazy var1 = FastForward$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getBan() {
      Lazy var1 = Ban$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getBlur() {
      Lazy var1 = Blur$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getLanguages() {
      Lazy var1 = Languages$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getHardDrive() {
      Lazy var1 = HardDrive$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getTrash() {
      Lazy var1 = Trash$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getPicture() {
      Lazy var1 = Picture$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getFolder() {
      Lazy var1 = Folder$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getFunnel() {
      Lazy var1 = Funnel$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getEyeOff() {
      Lazy var1 = EyeOff$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getMonitor() {
      Lazy var1 = Monitor$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getBrush() {
      Lazy var1 = Brush$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getWallpaper() {
      Lazy var1 = Wallpaper$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getSun() {
      Lazy var1 = Sun$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getDisc() {
      Lazy var1 = Disc$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getPalette() {
      Lazy var1 = Palette$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getFilm() {
      Lazy var1 = Film$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getVolumeMute() {
      Lazy var1 = VolumeMute$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getBarChart() {
      Lazy var1 = BarChart$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getPencil() {
      Lazy var1 = Pencil$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getArchive() {
      Lazy var1 = Archive$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getAudioLines() {
      Lazy var1 = AudioLines$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getAudioWaveform() {
      Lazy var1 = AudioWaveform$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getSlidersVertical() {
      Lazy var1 = SlidersVertical$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getSpeaker() {
      Lazy var1 = Speaker$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getActivity() {
      Lazy var1 = Activity$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getPuzzle() {
      Lazy var1 = Puzzle$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getCirclePlay() {
      Lazy var1 = CirclePlay$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getChevronUp() {
      Lazy var1 = ChevronUp$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getCalendar() {
      Lazy var1 = Calendar$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getRadio() {
      Lazy var1 = Radio$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getMic() {
      Lazy var1 = Mic$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getAlbum() {
      Lazy var1 = Album$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getPerson() {
      Lazy var1 = Person$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getPersonCircle() {
      Lazy var1 = PersonCircle$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getRatio() {
      Lazy var1 = Ratio$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getClapperboard() {
      Lazy var1 = Clapperboard$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getSparkles() {
      Lazy var1 = Sparkles$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getEqualizer() {
      Lazy var1 = Equalizer$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getGrip() {
      Lazy var1 = Grip$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getStop() {
      Lazy var1 = Stop$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getHeadphones() {
      Lazy var1 = Headphones$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getUndo() {
      Lazy var1 = Undo$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getThumbDown() {
      Lazy var1 = ThumbDown$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getLock() {
      Lazy var1 = Lock$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getLink() {
      Lazy var1 = Link$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getGlobe() {
      Lazy var1 = Globe$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getCopy() {
      Lazy var1 = Copy$delegate;
      return (ImageVector)var1.getValue();
   }

   @NotNull
   public final ImageVector getLockOpen() {
      Lazy var1 = LockOpen$delegate;
      return (ImageVector)var1.getValue();
   }

   private static final ImageVector Queue_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M2.634 5.537a.906.906 0 1 0 0-1.813.906.906 0 1 0 0 1.813m3.192-.325h9.865a.576.576 0 0 0 .585-.578.58.58 0 0 0-.585-.585H5.826a.574.574 0 0 0-.585.585c0 .325.253.578.585.578M2.634 9.906c.506 0 .91-.404.91-.91a.906.906 0 0 0-.91-.91.906.906 0 0 0-.91.91c0 .506.405.91.91.91m3.192-.325h9.865a.582.582 0 1 0 0-1.162H5.826a.57.57 0 0 0-.585.577c0 .325.253.585.585.585m-3.192 4.694a.91.91 0 1 0-.001-1.82.91.91 0 0 0 0 1.82zm3.192-.332h9.865a.576.576 0 0 0 .585-.577.58.58 0 0 0-.585-.585H5.826a.574.574 0 0 0-.585.585c0 .324.253.577.585.577"
      };
      return var10000.glyph("bc_queue", 18.0F, var0);
   }

   private static final ImageVector Lyrics_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M17.347 62.821c1.254 0 2.21-.572 3.705-1.933L31.78 51.26h18.443C58.943 51.26 64 46.13 64 37.504V14.956C64 6.33 58.944 1.179 50.223 1.179H13.777C5.057 1.179 0 6.322 0 14.956v22.548C0 46.137 5.27 51.26 13.456 51.26h.994v8.327c0 1.97 1.095 3.235 2.897 3.235zm-.108-39.64c0-3.71 2.79-6.37 6.53-6.37 4.18 0 6.89 3.383 6.89 7.694 0 7.102-5.871 11.086-9.19 11.086-.917 0-1.596-.593-1.596-1.43 0-.742.387-1.242 1.403-1.474 2.4-.587 4.629-2.31 5.53-4.606h-.407c-.823.983-2.108 1.318-3.512 1.318-3.417 0-5.648-2.669-5.648-6.217zm16.387 0c0-3.71 2.77-6.37 6.508-6.37 4.18 0 6.912 3.383 6.912 7.694 0 7.102-5.871 11.086-9.179 11.086-.928 0-1.617-.593-1.617-1.43 0-.742.39-1.242 1.392-1.474 2.436-.587 4.654-2.31 5.551-4.606h-.407c-.823.983-2.108 1.318-3.523 1.318-3.405 0-5.637-2.669-5.637-6.217z"
      };
      return var10000.glyph("bc_lyrics_on", 64.0F, var0);
   }

   private static final ImageVector LyricsOff_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M18.53 62.724c1.764 0 3.115-.81 5.257-2.707l9.816-8.638h16.62c8.72 0 13.777-5.152 13.777-13.777V15.053c0-8.625-5.056-13.777-13.777-13.777H13.777C5.057 1.276 0 6.42 0 15.053v22.549c0 8.633 5.27 13.777 13.456 13.777h1.016v6.793c0 2.812 1.511 4.552 4.057 4.552zm1.57-7.16v-8.11c0-1.81-.805-2.485-2.486-2.485h-3.55c-5.165 0-7.654-2.603-7.654-7.654V15.34c0-5.033 2.489-7.632 7.654-7.632h35.872c5.149 0 7.654 2.599 7.654 7.632v21.975c0 5.051-2.505 7.654-7.654 7.654H33.188c-1.835 0-2.702.33-4.012 1.65zm-2.212-32.177c0 3.398 2.156 5.936 5.388 5.936 1.361 0 2.592-.302 3.372-1.263h.385c-.868 2.231-3 3.845-5.303 4.4-.95.243-1.327.737-1.327 1.425 0 .8.658 1.36 1.51 1.36 3.174 0 8.8-3.775 8.8-10.6 0-4.138-2.602-7.336-6.588-7.336-3.576 0-6.237 2.518-6.237 6.078m15.663 0c0 3.398 2.134 5.936 5.387 5.936 1.34 0 2.593-.302 3.373-1.263h.39c-.865 2.231-3.023 3.845-5.308 4.4-.947.243-1.327.737-1.327 1.425 0 .8.636 1.36 1.51 1.36 3.178 0 8.779-3.775 8.779-10.6 0-4.138-2.577-7.336-6.567-7.336-3.577 0-6.237 2.518-6.237 6.078"
      };
      return var10000.glyph("bc_lyrics_off", 64.0F, var0);
   }

   private static final ImageVector TransportPlay_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M8.345 23.287c0.415 0 0.763 -0.15 1.22 -0.407l12.742 -7.404c0.838 -0.481 1.178 -0.855 1.178 -1.46 0 -0.599 -0.34 -0.972 -1.178 -1.462L9.565 5.158c-0.457 -0.265 -0.805 -0.407 -1.22 -0.407 -0.789 0 -1.345 0.606 -1.345 1.57V21.71c0 0.971 0.556 1.577 1.345 1.577z"
      };
      return var10000.glyph("bc_transport_play", 28.0F, var0);
   }

   private static final ImageVector TransportPause_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M11.293 22.772c0.955 0 1.436 -0.481 1.436 -1.436V6.677c0 -0.98 -0.481 -1.427 -1.436 -1.427h-2.457c-0.954 0 -1.436 0.473 -1.436 1.427v14.66c-0.008 0.954 0.473 1.435 1.436 1.435h2.457zm7.87 0c0.954 0 1.427 -0.481 1.427 -1.436V6.677c0 -0.98 -0.473 -1.427 -1.428 -1.427h-2.465c-0.955 0 -1.428 0.473 -1.428 1.427v14.66c0 0.954 0.473 1.435 1.428 1.435h2.465z"
      };
      return var10000.glyph("bc_transport_pause", 28.0F, var0);
   }

   private static final ImageVector TransportNext_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M16.14 20.68c0.365 0 0.672 -0.107 1.038 -0.323l8.508 -4.997c0.623 -0.365 0.938 -0.814 0.938 -1.37 0 -0.564 -0.307 -0.988 -0.938 -1.361l-8.508 -4.997c-0.366 -0.216 -0.68 -0.324 -1.046 -0.324 -0.73 0 -1.337 0.556 -1.337 1.569v4.773c-0.108 -0.399 -0.406 -0.73 -0.904 -1.021L5.382 7.632c-0.357 -0.216 -0.672 -0.324 -1.037 -0.324 -0.73 0 -1.345 0.556 -1.345 1.569v10.235c0 1.013 0.614 1.569 1.345 1.569 0.365 0 0.68 -0.108 1.037 -0.324l8.509 -4.997c0.49 -0.29 0.796 -0.631 0.904 -1.038v4.79c0 1.013 0.615 1.569 1.345 1.569z"
      };
      return var10000.glyph("bc_transport_next", 28.0F, var0);
   }

   private static final ImageVector TransportPrevious_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M11.86 20.68c-0.365 0 -0.672 -0.107 -1.038 -0.323l-8.508 -4.997c-0.623 -0.365 -0.938 -0.814 -0.938 -1.37 0 -0.564 0.307 -0.988 0.938 -1.361l8.508 -4.997c0.366 -0.216 0.68 -0.324 1.046 -0.324 0.73 0 1.337 0.556 1.337 1.569v4.773c0.108 -0.399 0.406 -0.73 0.904 -1.021L22.618 7.632c0.357 -0.216 0.672 -0.324 1.037 -0.324 0.73 0 1.345 0.556 1.345 1.569v10.235c0 1.013 -0.614 1.569 -1.345 1.569 -0.365 0 -0.68 -0.108 -1.037 -0.324l-8.509 -4.997c-0.49 -0.29 -0.796 -0.631 -0.904 -1.038v4.79c0 1.013 -0.615 1.569 -1.345 1.569z"
      };
      return var10000.glyph("bc_transport_previous", 28.0F, var0);
   }

   private static final ImageVector TransportShuffle_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M18.767 20.44a0.81 0.81 0 0 0 0.49 -0.183l2.58 -2.174c0.316 -0.266 0.316 -0.681 0 -0.955l-2.58 -2.183a0.81 0.81 0 0 0 -0.49 -0.183c-0.415 0 -0.673 0.258 -0.673 0.673v1.245h-1.162c-0.739 0 -1.195 -0.233 -1.718 -0.847l-1.527 -1.801 1.527 -1.81c0.54 -0.63 0.946 -0.847 1.677 -0.847h1.203v1.279c0 0.407 0.258 0.664 0.673 0.664a0.801 0.801 0 0 0 0.49 -0.174l2.58 -2.175c0.316 -0.266 0.316 -0.69 0 -0.955l-2.58 -2.183a0.761 0.761 0 0 0 -0.49 -0.183c-0.415 0 -0.673 0.258 -0.673 0.665v1.386h-1.212c-1.228 0 -1.992 0.34 -2.863 1.386l-1.412 1.668 -1.469 -1.751c-0.805 -0.946 -1.569 -1.303 -2.747 -1.303H6.896c-0.53 0 -0.896 0.348 -0.896 0.838s0.365 0.838 0.896 0.838h1.437c0.697 0 1.162 0.225 1.685 0.847l1.519 1.801 -1.52 1.81c-0.53 0.623 -0.954 0.847 -1.643 0.847H6.896c-0.53 0 -0.896 0.348 -0.896 0.838s0.365 0.838 0.896 0.838h1.536c1.179 0 1.901 -0.356 2.706 -1.303l1.478 -1.751 1.444 1.718c0.822 0.98 1.627 1.336 2.822 1.336h1.212v1.412c0 0.415 0.258 0.672 0.673 0.672z"
      };
      return var10000.glyph("bc_transport_shuffle", 28.0F, var0);
   }

   private static final ImageVector TransportRepeat_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M7.545 14.272a0.856 0.856 0 0 0 0.863 -0.855v-0.448c0 -1.004 0.706 -1.677 1.785 -1.677h5.005v1.362c0 0.407 0.258 0.664 0.673 0.664a0.745 0.745 0 0 0 0.49 -0.183l2.581 -2.166c0.316 -0.266 0.316 -0.69 0 -0.955l-2.581 -2.183a0.745 0.745 0 0 0 -0.49 -0.183c-0.415 0 -0.672 0.258 -0.672 0.665v1.294h-4.881c-2.217 0 -3.628 1.254 -3.628 3.213v0.597c0 0.474 0.382 0.855 0.855 0.855zm4.864 5.952c0.407 0 0.664 -0.257 0.664 -0.664v-1.303h4.881c2.225 0 3.628 -1.254 3.628 -3.213v-0.597a0.854 0.854 0 1 0 -1.71 0v0.448c0 1.004 -0.714 1.677 -1.793 1.677h-5.006v-1.353c0 -0.407 -0.257 -0.664 -0.664 -0.664a0.767 0.767 0 0 0 -0.498 0.182l-2.573 2.175c-0.324 0.257 -0.315 0.68 0 0.946l2.573 2.192a0.807 0.807 0 0 0 0.498 0.174z"
      };
      return var10000.glyph("bc_transport_repeat", 28.0F, var0);
   }

   private static final ImageVector TransportRepeatOne_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M20.752 12.313c0.473 0 0.747 -0.257 0.747 -0.771V8.503c0 -0.54 -0.357 -0.904 -0.888 -0.904 -0.44 0 -0.698 0.14 -1.038 0.398l-0.838 0.656c-0.2 0.15 -0.266 0.299 -0.266 0.473 0 0.257 0.19 0.465 0.498 0.465 0.133 0 0.24 -0.042 0.349 -0.125l0.614 -0.514h0.058v2.59c0 0.514 0.274 0.771 0.764 0.771zm-13.207 1.96a0.84 0.84 0 0 0 0.863 -0.856v-0.448c0 -1.004 0.706 -1.677 1.785 -1.677h3.403v1.362c0 0.407 0.258 0.664 0.673 0.664a0.745 0.745 0 0 0 0.49 -0.183l2.581 -2.166c0.316 -0.266 0.316 -0.69 0 -0.955L14.76 7.831a0.745 0.745 0 0 0 -0.49 -0.183c-0.415 0 -0.673 0.258 -0.673 0.665v1.294h-3.278c-2.217 0 -3.628 1.254 -3.628 3.213v0.597c0 0.49 0.374 0.855 0.855 0.855zm4.864 5.951c0.407 0 0.664 -0.257 0.664 -0.664v-1.303h4.881c2.225 0 3.628 -1.254 3.628 -3.213v-0.597a0.838 0.838 0 0 0 -0.855 -0.855 0.833 0.833 0 0 0 -0.855 0.855v0.448c0 1.004 -0.714 1.677 -1.793 1.677h-5.006v-1.353c0 -0.407 -0.257 -0.664 -0.664 -0.664a0.767 0.767 0 0 0 -0.498 0.182l-2.573 2.175c-0.324 0.257 -0.315 0.68 0 0.946l2.573 2.192a0.807 0.807 0 0 0 0.498 0.174z"
      };
      return var10000.glyph("bc_transport_repeat_one", 28.0F, var0);
   }

   private static final ImageVector Star_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M13.559 60.051c1.102 0.86 2.5 0.565 4.166 -0.645l14.218 -10.455L46.19 59.406c1.666 1.21 3.037 1.505 4.166 0.645 1.102 -0.833 1.344 -2.204 0.672 -4.166l-5.618 -16.718 14.353 -10.32c1.666 -1.183 2.338 -2.42 1.908 -3.764 -0.43 -1.29 -1.693 -1.935 -3.763 -1.908l-17.605 0.108 -5.348 -16.8C34.308 4.496 33.34 3.5 31.944 3.5c-1.372 0 -2.34 0.995 -2.984 2.984L23.61 23.283l-17.605 -0.108c-2.07 -0.027 -3.333 0.618 -3.763 1.908 -0.457 1.344 0.242 2.58 1.909 3.763l14.352 10.321 -5.617 16.718c-0.672 1.962 -0.43 3.333 0.672 4.166Zm3.87 -5.321c-0.054 -0.054 -0.027 -0.081 0 -0.242l5.349 -15.374c0.376 -1.049 0.161 -1.882 -0.78 -2.527L8.613 27.341c-0.134 -0.08 -0.161 -0.134 -0.134 -0.215 0.027 -0.08 0.08 -0.08 0.242 -0.08l16.26 0.295c1.103 0.027 1.802 -0.43 2.151 -1.532l4.677 -15.562c0.027 -0.162 0.08 -0.215 0.134 -0.215 0.08 0 0.135 0.053 0.162 0.215l4.676 15.562c0.35 1.102 1.048 1.559 2.15 1.532l16.261 -0.296c0.162 0 0.216 0 0.243 0.081 0.027 0.08 -0.027 0.134 -0.135 0.215l-13.385 9.246c-0.94 0.645 -1.156 1.478 -0.78 2.527l5.35 15.374c0.026 0.161 0.053 0.188 0 0.242 -0.055 0.08 -0.135 0.026 -0.243 -0.054l-12.928 -9.864c-0.86 -0.672 -1.855 -0.672 -2.715 0l-12.928 9.864c-0.107 0.08 -0.188 0.134 -0.242 0.054Z"
      };
      return var10000.glyph("bc_star", 64.0F, var0);
   }

   private static final ImageVector StarFilled_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M13.559 60.051c1.102 0.86 2.5 0.565 4.166 -0.645l14.218 -10.455L46.19 59.406c1.666 1.21 3.037 1.505 4.166 0.645 1.102 -0.833 1.344 -2.204 0.672 -4.166l-5.618 -16.718 14.353 -10.32c1.666 -1.183 2.338 -2.42 1.908 -3.764 -0.43 -1.29 -1.693 -1.935 -3.763 -1.908l-17.605 0.108 -5.348 -16.8C34.308 4.496 33.34 3.5 31.944 3.5c-1.372 0 -2.34 0.995 -2.984 2.984L23.61 23.283l-17.605 -0.108c-2.07 -0.027 -3.333 0.618 -3.763 1.908 -0.457 1.344 0.242 2.58 1.909 3.763l14.352 10.321 -5.617 16.718c-0.672 1.962 -0.43 3.333 0.672 4.166Z"
      };
      return var10000.glyph("bc_star_filled", 64.0F, var0);
   }

   private static final ImageVector Close_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M18 6 6 18", "m6 6 12 12"};
      return lucide$default(var10000, "bc_close", var0, 0.0F, 4, null);
   }

   private static final ImageVector Ellipsis_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M5 11a1 1 0 1 0 0 2a1 1 0 1 0 0 -2z", "M12 11a1 1 0 1 0 0 2a1 1 0 1 0 0 -2z", "M19 11a1 1 0 1 0 0 2a1 1 0 1 0 0 -2z"};
      return lucide$default(var10000, "bc_ellipsis", var0, 0.0F, 4, null);
   }

   private static final ImageVector Check_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M20 6 9 17l-5-5"};
      return lucide$default(var10000, "bc_check", var0, 0.0F, 4, null);
   }

   private static final ImageVector Plus_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M5 12h14", "M12 5v14"};
      return lucide$default(var10000, "bc_plus", var0, 0.0F, 4, null);
   }

   private static final ImageVector Minus_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M5 12h14"};
      return lucide$default(var10000, "bc_minus", var0, 0.0F, 4, null);
   }

   private static final ImageVector ChevronRight_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"m9 18 6-6-6-6"};
      return lucide$default(var10000, "bc_chevron_right", var0, 0.0F, 4, null);
   }

   private static final ImageVector ChevronLeft_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"m15 18-6-6 6-6"};
      return lucide$default(var10000, "bc_chevron_left", var0, 0.0F, 4, null);
   }

   private static final ImageVector ChevronDown_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"m6 9 6 6 6-6"};
      return lucide$default(var10000, "bc_chevron_down", var0, 0.0F, 4, null);
   }

   private static final ImageVector ChevronsUpDown_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"m7 15 5 5 5-5", "m7 9 5-5 5 5"};
      return lucide$default(var10000, "bc_chevrons_up_down", var0, 0.0F, 4, null);
   }

   private static final ImageVector ArrowUpRight_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M7 7h10v10", "M7 17 17 7"};
      return lucide$default(var10000, "bc_arrow_up_right", var0, 0.0F, 4, null);
   }

   private static final ImageVector ArrowUp_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"m5 12 7-7 7 7", "M12 19V5"};
      return lucide$default(var10000, "bc_arrow_up", var0, 0.0F, 4, null);
   }

   private static final ImageVector ArrowDown_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M12 5v14", "m19 12-7 7-7-7"};
      return lucide$default(var10000, "bc_arrow_down", var0, 0.0F, 4, null);
   }

   private static final ImageVector Search_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M17.979 18.553c.476 0 .813-.366.813-.835a.8.8 0 0 0-.235-.586l-3.45-3.457a5.6 5.6 0 0 0 1.158-3.413c0-3.098-2.535-5.633-5.633-5.633C7.542 4.63 5 7.156 5 10.262c0 3.098 2.534 5.632 5.632 5.632a5.6 5.6 0 0 0 3.274-1.055l3.472 3.472a.84.84 0 0 0 .6.242m-7.347-3.875c-2.417 0-4.416-2-4.416-4.416s2-4.417 4.416-4.417 4.417 2 4.417 4.417-2 4.416-4.417 4.416"
      };
      return apple$default(var10000, "bc_search", var0, 0.0F, 0.95F, 0.58F, 4, null);
   }

   private static final ImageVector Explore_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M9.92 11.354c.966 0 1.453-.487 1.453-1.49v-3.4c0-1.004-.487-1.483-1.453-1.483H6.452C5.487 4.981 5 5.46 5 6.464v3.4c0 1.003.487 1.49 1.452 1.49zm7.628 0c.965 0 1.452-.487 1.452-1.49v-3.4c0-1.004-.487-1.483-1.452-1.483h-3.46c-.974 0-1.46.479-1.46 1.483v3.4c0 1.003.486 1.49 1.46 1.49zm-7.65-1.073h-3.43q-.397.002-.396-.418v-3.4q-.002-.41.396-.41h3.43c.265 0 .402.137.402.41v3.4c0 .281-.137.418-.403.418m7.634 0h-3.43c-.273 0-.402-.137-.402-.418v-3.4c0-.273.129-.41.403-.41h3.43q.396 0 .395.41v3.4q.002.42-.396.418m-7.612 8.7c.966 0 1.453-.48 1.453-1.483v-3.407c0-.996-.487-1.483-1.453-1.483H6.452c-.965 0-1.452.487-1.452 1.483v3.407c0 1.004.487 1.483 1.452 1.483zm7.628 0c.965 0 1.452-.48 1.452-1.483v-3.407c0-.996-.487-1.483-1.452-1.483h-3.46c-.974 0-1.46.487-1.46 1.483v3.407c0 1.004.486 1.483 1.46 1.483zm-7.65-1.072h-3.43q-.397 0-.396-.41v-3.4c0-.282.13-.418.396-.418h3.43c.265 0 .402.136.402.418v3.4c0 .273-.137.41-.403.41m7.634 0h-3.43c-.273 0-.402-.137-.402-.41v-3.4c0-.282.129-.418.403-.418h3.43c.265 0 .395.136.395.418v3.4q.002.41-.396.41"
      };
      return apple$default(var10000, "bc_explore", var0, 0.0F, 0.95F, 0.583F, 4, null);
   }

   private static final ImageVector Menu_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M4 5h16", "M4 12h16", "M4 19h16"};
      return lucide$default(var10000, "bc_menu", var0, 0.0F, 4, null);
   }

   private static final ImageVector CogIcon_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M9.671 4.136a2.34 2.34 0 0 1 4.659 0 2.34 2.34 0 0 0 3.319 1.915 2.34 2.34 0 0 1 2.33 4.033 2.34 2.34 0 0 0 0 3.831 2.34 2.34 0 0 1-2.33 4.033 2.34 2.34 0 0 0-3.319 1.915 2.34 2.34 0 0 1-4.659 0 2.34 2.34 0 0 0-3.32-1.915 2.34 2.34 0 0 1-2.33-4.033 2.34 2.34 0 0 0 0-3.831A2.34 2.34 0 0 1 6.35 6.051a2.34 2.34 0 0 0 3.319-1.915",
         "M12 9a3 3 0 1 0 0 6a3 3 0 1 0 0 -6z"
      };
      return lucide$default(var10000, "bc_settings", var0, 0.0F, 4, null);
   }

   private static final ImageVector Sliders_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M14 17H5", "M19 7h-9", "M17 14a3 3 0 1 0 0 6a3 3 0 1 0 0 -6z", "M7 4a3 3 0 1 0 0 6a3 3 0 1 0 0 -6z"};
      return lucide$default(var10000, "bc_settings_2", var0, 0.0F, 4, null);
   }

   private static final ImageVector ListMusic_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M16 5H3", "M11 12H3", "M11 19H3", "M21 16V5", "M18 13a3 3 0 1 0 0 6a3 3 0 1 0 0 -6z"};
      return lucide$default(var10000, "bc_list_music", var0, 0.0F, 4, null);
   }

   private static final ImageVector ListStart_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M3 5h6", "M3 12h13", "M3 19h13", "m16 8-3-3 3-3", "M21 19V7a2 2 0 0 0-2-2h-6"};
      return lucide$default(var10000, "bc_list_start", var0, 0.0F, 4, null);
   }

   private static final ImageVector ListEnd_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M16 5H3", "M16 12H3", "M9 19H3", "m16 16-3 3 3 3", "M21 5v12a2 2 0 0 1-2 2h-6"};
      return lucide$default(var10000, "bc_list_end", var0, 0.0F, 4, null);
   }

   private static final ImageVector ListPlus_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M16 5H3", "M11 12H3", "M16 19H3", "M18 9v6", "M21 12h-6"};
      return lucide$default(var10000, "bc_list_plus", var0, 0.0F, 4, null);
   }

   private static final ImageVector Loader_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M21 12a9 9 0 1 1-6.219-8.56"};
      return lucide$default(var10000, "bc_loader", var0, 0.0F, 4, null);
   }

   private static final ImageVector Maximize_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M8 3H5a2 2 0 0 0-2 2v3", "M21 8V5a2 2 0 0 0-2-2h-3", "M3 16v3a2 2 0 0 0 2 2h3", "M16 21h3a2 2 0 0 0 2-2v-3"};
      return lucide$default(var10000, "bc_maximize", var0, 0.0F, 4, null);
   }

   private static final ImageVector Minimize_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M8 3v3a2 2 0 0 1-2 2H3", "M21 8h-3a2 2 0 0 1-2-2V3", "M3 16h3a2 2 0 0 1 2 2v3", "M16 21v-3a2 2 0 0 1 2-2h3"};
      return lucide$default(var10000, "bc_minimize", var0, 0.0F, 4, null);
   }

   private static final ImageVector Maximize2_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M15 3h6v6", "m21 3-7 7", "m3 21 7-7", "M9 21H3v-6"};
      return var10000.lucide("bc_maximize_2", var0, 2.25F);
   }

   private static final ImageVector Users_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M16 21v-2a4 4 0 0 0-4-4H6a4 4 0 0 0-4 4v2", "M16 3.128a4 4 0 0 1 0 7.744", "M22 21v-2a4 4 0 0 0-3-3.87", "M9 3a4 4 0 1 0 0 8a4 4 0 1 0 0 -8z"
      };
      return lucide$default(var10000, "bc_users", var0, 0.0F, 4, null);
   }

   private static final ImageVector Shuffle_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "m18 14 4 4-4 4",
         "m18 2 4 4-4 4",
         "M2 18h1.973a4 4 0 0 0 3.3-1.7l5.454-8.6a4 4 0 0 1 3.3-1.7H22",
         "M2 6h1.972a4 4 0 0 1 3.6 2.2",
         "M22 18h-6.041a4 4 0 0 1-3.3-1.8l-.359-.45"
      };
      return lucide$default(var10000, "bc_shuffle", var0, 0.0F, 4, null);
   }

   private static final ImageVector Repeat_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"m17 2 4 4-4 4", "M3 11V9a4 4 0 0 1 4-4h14", "m7 22-4-4 4-4", "M21 13v2a4 4 0 0 1-4 4H3"};
      return lucide$default(var10000, "bc_repeat", var0, 0.0F, 4, null);
   }

   private static final ImageVector RepeatOff_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"m2 2 20 20", "m17 2 4 4-4 4", "M3 11V9a4 4 0 0 1 4-4h14", "m7 22-4-4 4-4", "M21 13v2a4 4 0 0 1-4 4H3"};
      return lucide$default(var10000, "bc_repeat_off", var0, 0.0F, 4, null);
   }

   private static final ImageVector SkipForward_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"m5 4 10 8-10 8V4z", "M19 5v14"};
      return lucide$default(var10000, "bc_skip_forward", var0, 0.0F, 4, null);
   }

   private static final ImageVector Ruler_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M21.3 15.3a2.4 2.4 0 0 1 0 3.4l-2.6 2.6a2.4 2.4 0 0 1-3.4 0L2.7 8.7a2.41 2.41 0 0 1 0-3.4l2.6-2.6a2.41 2.41 0 0 1 3.4 0z",
         "m14.5 12.5 2-2",
         "m11.5 9.5 2-2",
         "m8.5 6.5 2-2",
         "m17.5 15.5 2-2"
      };
      return lucide$default(var10000, "bc_ruler", var0, 0.0F, 4, null);
   }

   private static final ImageVector Infinity_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M6 16c5 0 7-8 12-8a4 4 0 0 1 0 8c-5 0-7-8-12-8a4 4 0 1 0 0 8"};
      return lucide$default(var10000, "bc_infinity", var0, 0.0F, 4, null);
   }

   private static final ImageVector LyricsQuote_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M16 3a2 2 0 0 0-2 2v6a2 2 0 0 0 2 2 1 1 0 0 1 1 1v1a2 2 0 0 1-2 2 1 1 0 0 0-1 1v2a1 1 0 0 0 1 1 6 6 0 0 0 6-6V5a2 2 0 0 0-2-2z",
         "M5 3a2 2 0 0 0-2 2v6a2 2 0 0 0 2 2 1 1 0 0 1 1 1v1a2 2 0 0 1-2 2 1 1 0 0 0-1 1v2a1 1 0 0 0 1 1 6 6 0 0 0 6-6V5a2 2 0 0 0-2-2z"
      };
      return lucide$default(var10000, "bc_lyrics_quote", var0, 0.0F, 4, null);
   }

   private static final ImageVector Play_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M5 5a2 2 0 0 1 3.008-1.728l11.997 6.998a2 2 0 0 1 .003 3.458l-12 7A2 2 0 0 1 5 19z"};
      return lucide$default(var10000, "bc_play", var0, 0.0F, 4, null);
   }

   private static final ImageVector Home_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M5.93 20.16a1.94 1.94 0 0 1-1.43-.502c-.334-.335-.502-.794-.502-1.393v-7.142c0-.362.062-.688.177-.953.123-.264.326-.529.6-.75l6.145-5.157c.176-.141.344-.247.52-.318q.263-.105.564-.105c.194 0 .388.035.565.105s.352.177.52.318l6.146 5.158c.273.23.467.476.59.75.124.264.177.59.177.96v7.134c0 .59-.159 1.058-.503 1.393q-.503.503-1.428.503zm12.14-1.172q.334 0 .547-.212a.69.69 0 0 0 .22-.511v-7.142c0-.177-.026-.344-.087-.459a1 1 0 0 0-.265-.353l-6.154-5.149a.8.8 0 0 0-.177-.115.4.4 0 0 0-.15-.035.4.4 0 0 0-.158.035l-.177.115-6.145 5.15a1 1 0 0 0-.274.352 1.1 1.1 0 0 0-.088.468v7.133c0 .203.08.379.23.511a.74.74 0 0 0 .546.212zm-8.323-4.7c0-.176.062-.326.177-.432a.6.6 0 0 1 .423-.159h3.315c.176 0 .326.053.432.16s.159.255.159.431v4.973H9.756v-4.973Z"
      };
      return apple$default(var10000, "bc_home", var0, 0.0F, 0.0F, 0.68F, 12, null);
   }

   private static final ImageVector TabExplore_delegate$lambda$0() {
      return INSTANCE.fontGlyph(
         "bc_tab_explore",
         "M99.5 230.24Q58.5 230.24 58.5 188.24V93.24Q58.5 51.24 99.5 51.24H197.5Q238.5 51.24 238.5 93.24V188.24Q238.5 230.24 197.5 230.24ZM314.5 230.24Q273.5 230.24 273.5 188.24V93.24Q273.5 51.24 314.5 51.24H412.5Q453.5 51.24 453.5 93.24V188.24Q453.5 230.24 412.5 230.24ZM99.5 200.24H196.5Q207.5 200.24 207.5 188.24V93.24Q207.5 81.24 196.5 81.24H99.5Q88.5 81.24 88.5 93.24V188.24Q88.5 200.24 99.5 200.24ZM314.5 200.24H411.5Q422.5 200.24 422.5 188.24V93.24Q422.5 81.24 411.5 81.24H314.5Q303.5 81.24 303.5 93.24V188.24Q303.5 200.24 314.5 200.24ZM99.5 445.24Q58.5 445.24 58.5 403.24V307.24Q58.5 266.24 99.5 266.24H197.5Q238.5 266.24 238.5 307.24V403.24Q238.5 445.24 197.5 445.24ZM314.5 445.24Q273.5 445.24 273.5 403.24V307.24Q273.5 266.24 314.5 266.24H412.5Q453.5 266.24 453.5 307.24V403.24Q453.5 445.24 412.5 445.24ZM99.5 415.24H196.5Q207.5 415.24 207.5 403.24V308.24Q207.5 296.24 196.5 296.24H99.5Q88.5 296.24 88.5 308.24V403.24Q88.5 415.24 99.5 415.24ZM314.5 415.24H411.5Q422.5 415.24 422.5 403.24V308.24Q422.5 296.24 411.5 296.24H314.5Q303.5 296.24 303.5 308.24V403.24Q303.5 415.24 314.5 415.24Z"
      );
   }

   private static final ImageVector TabLibrary_delegate$lambda$0() {
      return INSTANCE.fontGlyph(
         "bc_tab_library",
         "M154 27.24Q156 0.24 185 0.24H322Q352 0.24 353 27.24ZM116 87.24Q121 56.24 150 56.24H356Q385 56.24 390 87.24ZM133 500.24Q66 500.24 66 434.24V187.24Q66 121.24 133 121.24H378Q446 121.24 446 187.24V434.24Q446 500.24 385 500.24Z"
      );
   }

   private static final ImageVector TabSearch_delegate$lambda$0() {
      return INSTANCE.fontGlyph(
         "bc_tab_search",
         "M219 374.24Q151 374.24 102.5 325.74Q54 277.24 54 209.24Q54 141.24 102.5 92.74Q151 44.24 219 44.24Q287 44.24 335.5 92.74Q384 141.24 384 209.24Q384 264.24 350 309.24L451 410.24Q458 417.24 458 427.24Q458 438.24 451 445.24Q444 452.24 434 452.24Q423 452.24 416 445.24L315 343.24Q271 374.24 219 374.24ZM128 300.24Q166 338.24 219 338.24Q272 338.24 310 300.24Q348 262.24 348 209.24Q348 156.24 310 118.24Q272 80.24 219 80.24Q166 80.24 128 118.24Q90 156.24 90 209.24Q90 262.24 128 300.24Z"
      );
   }

   private static final ImageVector MusicNote_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M9.732 19.241c1.077 0 2.688-.79 2.688-2.922V9.617c0-.388.074-.469.418-.542l3.347-.732a.48.48 0 0 0 .403-.484V5.105c0-.388-.315-.637-.689-.563l-3.764.82c-.47.102-.725.359-.725.769l.014 8.144c.037.36-.132.594-.454.66l-1.164.241c-1.465.308-2.154 1.055-2.154 2.16 0 1.122.864 1.905 2.08 1.905"
      };
      return apple$default(var10000, "bc_music_note", var0, 0.0F, 0.0F, 0.613F, 12, null);
   }

   private static final ImageVector Playlist_delegate$lambda$0() {
      int $this$dp$iv = 24;
      int $i$f$getDp = 0;
      float var10003 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 24;
      $i$f$getDp = 0;
      Builder var4 = new Builder(
         "bc_playlist", var10003, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 24.0F, 24.0F, 0L, 0, false, 224, null
      );
      Builder $this$Playlist_delegate_u24lambda_u240_u240 = var4;
      int var2/* $VF was: $i$a$-apply-BitChordIcons$Playlist$2$1 */ = 0;
      Builder.addGroup$default($this$Playlist_delegate_u24lambda_u240_u240, null, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 3.9F, 0.0F, null, 447, null);
      Builder.addPath_oIyEayM$default/* $VF was: addPath-oIyEayM$default */(
         $this$Playlist_delegate_u24lambda_u240_u240,
         VectorKt.addPathNodes(
            "M9.732 19.241c1.077 0 2.688-.79 2.688-2.922V9.617c0-.388.074-.469.418-.542l3.347-.732a.48.48 0 0 0 .403-.484V5.105c0-.388-.315-.637-.689-.563l-3.764.82c-.47.102-.725.359-.725.769l.014 8.144c.037.36-.132.594-.454.66l-1.164.241c-1.465.308-2.154 1.055-2.154 2.16 0 1.122.864 1.905 2.08 1.905"
         ),
         0,
         null,
         stroke,
         0.0F,
         null,
         0.0F,
         0.0F,
         0,
         0,
         0.0F,
         0.0F,
         0.0F,
         0.0F,
         16374,
         null
      );
      $this$Playlist_delegate_u24lambda_u240_u240.clearGroup();
      Builder.addPath_oIyEayM$default/* $VF was: addPath-oIyEayM$default */(
         $this$Playlist_delegate_u24lambda_u240_u240,
         VectorKt.addPathNodes("M4.05 8.1h6.3a.8.8 0 0 1 0 1.6h-6.3a.8.8 0 0 1 0-1.6z"),
         0,
         null,
         stroke,
         0.0F,
         null,
         0.0F,
         0.0F,
         0,
         0,
         0.0F,
         0.0F,
         0.0F,
         0.0F,
         16374,
         null
      );
      Builder.addPath_oIyEayM$default/* $VF was: addPath-oIyEayM$default */(
         $this$Playlist_delegate_u24lambda_u240_u240,
         VectorKt.addPathNodes("M4.05 11.2h6.3a.8.8 0 0 1 0 1.6h-6.3a.8.8 0 0 1 0-1.6z"),
         0,
         null,
         stroke,
         0.0F,
         null,
         0.0F,
         0.0F,
         0,
         0,
         0.0F,
         0.0F,
         0.0F,
         0.0F,
         16374,
         null
      );
      Builder.addPath_oIyEayM$default/* $VF was: addPath-oIyEayM$default */(
         $this$Playlist_delegate_u24lambda_u240_u240,
         VectorKt.addPathNodes("M4.05 14.3h6.3a.8.8 0 0 1 0 1.6h-6.3a.8.8 0 0 1 0-1.6z"),
         0,
         null,
         stroke,
         0.0F,
         null,
         0.0F,
         0.0F,
         0,
         0,
         0.0F,
         0.0F,
         0.0F,
         0.0F,
         16374,
         null
      );
      return var4.build();
   }

   private static final ImageVector Download_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M12 15V3", "M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4", "m7 10 5 5 5-5"};
      return lucide$default(var10000, "bc_download", var0, 0.0F, 4, null);
   }

   private static final ImageVector Clock_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M12 20c4.376 0 8-3.631 8-8 0-4.376-3.631-8-8.008-8C7.624 4 4 7.624 4 12c0 4.369 3.631 8 8 8m0-1.333A6.634 6.634 0 0 1 5.341 12a6.63 6.63 0 0 1 6.651-6.667A6.653 6.653 0 0 1 18.667 12 6.636 6.636 0 0 1 12 18.667m-.008-5.82a.54.54 0 0 0 .55-.549V7.012a.54.54 0 0 0-.55-.541.53.53 0 0 0-.541.54v4.746H7.898a.534.534 0 0 0-.549.541c0 .314.235.55.549.55h4.094z"
      };
      return apple$default(var10000, "bc_clock", var0, 0.0F, 0.0F, 0.667F, 12, null);
   }

   private static final ImageVector Pin_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M12 17v5",
         "M9 10.76a2 2 0 0 1-1.11 1.79l-1.78.9A2 2 0 0 0 5 15.24V16a1 1 0 0 0 1 1h12a1 1 0 0 0 1-1v-.76a2 2 0 0 0-1.11-1.79l-1.78-.9A2 2 0 0 1 15 10.76V7a1 1 0 0 1 1-1 2 2 0 0 0 0-4H8a2 2 0 0 0 0 4 1 1 0 0 1 1 1z"
      };
      return lucide$default(var10000, "bc_pin", var0, 0.0F, 4, null);
   }

   private static final ImageVector Performance_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"m12 14 4-4", "M3.34 19a10 10 0 1 1 17.32 0"};
      return lucide$default(var10000, "bc_performance", var0, 0.0F, 4, null);
   }

   private static final ImageVector FrameRate_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M5 15.5V8.5", "M9.7 18.5V5.5", "M14.3 16.5V7.5", "M19 14.5V9.5"};
      return lucide$default(var10000, "bc_frame_rate", var0, 0.0F, 4, null);
   }

   private static final ImageVector Library_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M5.55 8.73H7.4c.45 0 .8-.13 1.06-.38.25-.26.37-.62.37-1.1V5.5c0-.46-.12-.83-.37-1.08-.26-.26-.6-.39-1.06-.39H5.55c-.45 0-.8.13-1.06.39-.25.25-.37.62-.37 1.08v1.77c0 .47.12.83.37 1.09.26.25.6.38 1.06.38Zm.16-1.14c-.15 0-.26-.04-.34-.12-.07-.07-.1-.2-.1-.35V5.63c0-.15.03-.27.1-.35.08-.07.2-.11.34-.11h1.52c.14 0 .25.04.34.11.08.08.12.2.12.35v1.49c0 .16-.04.28-.12.35a.46.46 0 0 1-.34.12H5.7Zm5.62 1.14h1.84c.46 0 .8-.13 1.06-.38.25-.26.37-.62.37-1.1V5.5c0-.46-.12-.83-.37-1.08a1.4 1.4 0 0 0-1.06-.39h-1.84q-.675 0-1.05.39A1.5 1.5 0 0 0 9.9 5.5v1.77c0 .47.13.83.38 1.09.25.25.6.38 1.05.38Zm.16-1.14c-.15 0-.26-.04-.34-.12-.07-.07-.11-.2-.11-.35V5.63c0-.15.04-.27.11-.35.08-.07.19-.11.34-.11h1.53c.14 0 .25.04.33.11.08.08.11.2.11.35v1.49c0 .16-.04.28-.11.35-.08.08-.2.12-.33.12zm5.63 1.14h1.84c.45 0 .8-.13 1.06-.38.25-.26.38-.62.38-1.1V5.5c0-.46-.13-.83-.38-1.08-.25-.26-.6-.39-1.06-.39h-1.84q-.675 0-1.05.39c-.26.25-.38.62-.38 1.08v1.77c0 .47.12.83.38 1.09.25.25.6.38 1.05.38Zm.16-1.14c-.15 0-.26-.04-.34-.12-.08-.07-.12-.2-.12-.35V5.63c0-.15.04-.27.12-.35.08-.07.2-.11.34-.11h1.52c.14 0 .25.04.33.11.08.08.12.2.12.35v1.49c0 .16-.04.28-.12.35q-.105.12-.33.12zM5.55 14.35H7.4c.45 0 .8-.13 1.06-.38.25-.26.37-.62.37-1.08V11.1c0-.47-.12-.83-.37-1.09-.26-.25-.6-.38-1.06-.38H5.55c-.45 0-.8.13-1.06.38-.25.26-.37.62-.37 1.09v1.78c0 .46.12.82.37 1.08.26.25.6.38 1.06.38Zm.16-1.14c-.15 0-.26-.04-.34-.12-.07-.08-.1-.2-.1-.35v-1.5c0-.15.03-.26.1-.34.08-.08.2-.12.34-.12h1.52c.14 0 .25.04.34.12.08.08.12.2.12.34v1.5c0 .15-.04.27-.12.35a.45.45 0 0 1-.34.12H5.7Zm5.62 1.14h1.84c.46 0 .8-.13 1.06-.38.25-.26.37-.62.37-1.08V11.1c0-.47-.12-.83-.37-1.09a1.4 1.4 0 0 0-1.06-.38h-1.84c-.45 0-.8.13-1.05.38-.25.26-.38.62-.38 1.09v1.78c0 .46.13.82.38 1.08.25.25.6.38 1.05.38Zm.16-1.14c-.15 0-.26-.04-.34-.12a.52.52 0 0 1-.11-.35v-1.5c0-.15.04-.26.11-.34.08-.08.19-.12.34-.12h1.53q.21 0 .33.12c.08.08.11.2.11.34v1.5c0 .15-.04.27-.11.35-.08.08-.2.12-.33.12zm5.63 1.14h1.84c.45 0 .8-.13 1.06-.38.25-.26.38-.62.38-1.08V11.1c0-.47-.13-.83-.38-1.09-.25-.25-.6-.38-1.06-.38h-1.84c-.45 0-.8.13-1.05.38-.26.26-.38.62-.38 1.09v1.78c0 .46.12.82.38 1.08.25.25.6.38 1.05.38Zm.16-1.14c-.15 0-.26-.04-.34-.12s-.12-.2-.12-.35v-1.5c0-.15.04-.26.12-.34s.2-.12.34-.12h1.52q.21 0 .33.12c.08.08.12.2.12.34v1.5c0 .15-.04.27-.12.35q-.105.12-.33.12zM5.55 19.97H7.4c.45 0 .8-.13 1.06-.38.25-.26.37-.62.37-1.1v-1.76c0-.47-.12-.83-.37-1.09-.26-.25-.6-.38-1.06-.38H5.55c-.45 0-.8.13-1.06.38-.25.26-.37.62-.37 1.09v1.77c0 .47.12.83.37 1.09.26.25.6.38 1.06.38m.16-1.15c-.15 0-.26-.04-.34-.11-.07-.08-.1-.2-.1-.35v-1.49c0-.16.03-.28.1-.36.08-.07.2-.11.34-.11h1.52c.14 0 .25.04.34.11q.12.12.12.36v1.49c0 .15-.04.27-.12.35a.46.46 0 0 1-.34.11H5.7Zm5.62 1.15h1.84c.46 0 .8-.13 1.06-.38.25-.26.37-.62.37-1.1v-1.76c0-.47-.12-.83-.37-1.09a1.4 1.4 0 0 0-1.06-.38h-1.84c-.45 0-.8.13-1.05.38-.25.26-.38.62-.38 1.09v1.77c0 .47.13.83.38 1.09.25.25.6.38 1.05.38m.16-1.15c-.15 0-.26-.04-.34-.11a.52.52 0 0 1-.11-.35v-1.49c0-.16.04-.28.11-.36.08-.07.19-.11.34-.11h1.53c.14 0 .25.04.33.11.08.08.11.2.11.36v1.49c0 .15-.04.27-.11.35-.08.07-.2.11-.33.11zm5.63 1.15h1.84c.45 0 .8-.13 1.06-.38.25-.26.38-.62.38-1.1v-1.76c0-.47-.13-.83-.38-1.09-.25-.25-.6-.38-1.06-.38h-1.84c-.45 0-.8.13-1.05.38-.26.26-.38.62-.38 1.09v1.77c0 .47.12.83.38 1.09.25.25.6.38 1.05.38m.16-1.15c-.15 0-.26-.04-.34-.11-.08-.08-.12-.2-.12-.35v-1.49q0-.24.12-.36c.08-.07.2-.11.34-.11h1.52c.14 0 .25.04.33.11q.12.12.12.36v1.49c0 .15-.04.27-.12.35-.07.07-.18.11-.33.11z"
      };
      return apple$default(var10000, "bc_library", var0, 0.0F, 0.0F, 0.664F, 12, null);
   }

   private static final ImageVector GridView_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M4 3h5a1 1 0 0 1 1 1v5a1 1 0 0 1-1 1H4a1 1 0 0 1-1-1V4a1 1 0 0 1 1-1z",
         "M15 3h5a1 1 0 0 1 1 1v5a1 1 0 0 1-1 1h-5a1 1 0 0 1-1-1V4a1 1 0 0 1 1-1z",
         "M15 14h5a1 1 0 0 1 1 1v5a1 1 0 0 1-1 1h-5a1 1 0 0 1-1-1v-5a1 1 0 0 1 1-1z",
         "M4 14h5a1 1 0 0 1 1 1v5a1 1 0 0 1-1 1H4a1 1 0 0 1-1-1v-5a1 1 0 0 1 1-1z"
      };
      return lucide$default(var10000, "bc_grid_view", var0, 0.0F, 4, null);
   }

   private static final ImageVector ListView_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M3 5h.01", "M3 12h.01", "M3 19h.01", "M8 5h13", "M8 12h13", "M8 19h13"};
      return lucide$default(var10000, "bc_list_view", var0, 0.0F, 4, null);
   }

   private static final ImageVector Moon_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M20.985 12.486a9 9 0 1 1-9.473-9.472c.405-.022.617.46.402.803a6 6 0 0 0 8.268 8.268c.344-.215.825-.004.803.401"};
      return lucide$default(var10000, "bc_moon", var0, 0.0F, 4, null);
   }

   private static final ImageVector FastForward_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M12 6a2 2 0 0 1 3.414-1.414l6 6a2 2 0 0 1 0 2.828l-6 6A2 2 0 0 1 12 18z", "M2 6a2 2 0 0 1 3.414-1.414l6 6a2 2 0 0 1 0 2.828l-6 6A2 2 0 0 1 2 18z"
      };
      return lucide$default(var10000, "bc_fast_forward", var0, 0.0F, 4, null);
   }

   private static final ImageVector Ban_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0z", "M4.929 4.929 19.07 19.071"};
      return lucide$default(var10000, "bc_ban", var0, 0.0F, 4, null);
   }

   private static final ImageVector Blur_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M12 3v18", "M5.5 6a10 10 0 0 1 0 12", "M18.5 6a10 10 0 0 0 0 12", "M8.5 9a5 5 0 0 1 0 6", "M15.5 9a5 5 0 0 0 0 6"};
      return lucide$default(var10000, "bc_blur", var0, 0.0F, 4, null);
   }

   private static final ImageVector Languages_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"m5 8 6 6", "m4 14 6-6 2-3", "M2 5h12", "M7 2h1", "m22 22-5-10-5 10", "M14 18h6"};
      return lucide$default(var10000, "bc_languages", var0, 0.0F, 4, null);
   }

   private static final ImageVector HardDrive_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M10 16h.01",
         "M2.212 11.577a2 2 0 0 0-.212.896V18a2 2 0 0 0 2 2h16a2 2 0 0 0 2-2v-5.527a2 2 0 0 0-.212-.896L18.55 5.11A2 2 0 0 0 16.76 4H7.24a2 2 0 0 0-1.79 1.11z",
         "M21.946 12.013H2.054",
         "M6 16h.01"
      };
      return lucide$default(var10000, "bc_hard_drive", var0, 0.0F, 4, null);
   }

   private static final ImageVector Trash_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M3 6h18", "M19 6v14a2 2 0 0 1 -2 2H7a2 2 0 0 1 -2 -2V6", "M8 6V4a2 2 0 0 1 2 -2h4a2 2 0 0 1 2 2v2", "M10 11v6", "M14 11v6"};
      return lucide$default(var10000, "bc_trash", var0, 0.0F, 4, null);
   }

   private static final ImageVector Picture_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M5 3h14a2 2 0 0 1 2 2v14a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-14a2 2 0 0 1 2 -2z",
         "M7 9a2 2 0 1 0 4 0a2 2 0 1 0 -4 0z",
         "m21 15-3.086-3.086a2 2 0 0 0-2.828 0L6 21"
      };
      return lucide$default(var10000, "bc_image", var0, 0.0F, 4, null);
   }

   private static final ImageVector Folder_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M20 20a2 2 0 0 0 2-2V8a2 2 0 0 0-2-2h-7.9a2 2 0 0 1-1.69-.9L9.6 3.9A2 2 0 0 0 7.93 3H4a2 2 0 0 0-2 2v13a2 2 0 0 0 2 2Z"};
      return lucide$default(var10000, "bc_folder", var0, 0.0F, 4, null);
   }

   private static final ImageVector Funnel_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M3 4h18l-7 8v6l-4 2v-8z"};
      return lucide$default(var10000, "bc_funnel", var0, 0.0F, 4, null);
   }

   private static final ImageVector EyeOff_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M10.733 5.076a10.744 10.744 0 0 1 11.205 6.575 1 1 0 0 1 0 .696 10.747 10.747 0 0 1-1.444 2.49",
         "M14.084 14.158a3 3 0 0 1-4.242-4.242",
         "M17.479 17.499a10.75 10.75 0 0 1-15.417-5.151 1 1 0 0 1 0-.696 10.75 10.75 0 0 1 4.446-5.143",
         "m2 2 20 20"
      };
      return lucide$default(var10000, "bc_eye_off", var0, 0.0F, 4, null);
   }

   private static final ImageVector Monitor_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M4 3h16a2 2 0 0 1 2 2v10a2 2 0 0 1 -2 2h-16a2 2 0 0 1 -2 -2v-10a2 2 0 0 1 2 -2z", "M8 21h8", "M12 17v4"};
      return lucide$default(var10000, "bc_monitor", var0, 0.0F, 4, null);
   }

   private static final ImageVector Brush_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "m11 10 3 3",
         "M6.5 21A3.5 3.5 0 1 0 3 17.5a2.62 2.62 0 0 1-.708 1.792A1 1 0 0 0 3 21z",
         "M9.969 17.031 21.378 5.624a1 1 0 0 0-3.002-3.002L6.967 14.031"
      };
      return lucide$default(var10000, "bc_brush", var0, 0.0F, 4, null);
   }

   private static final ImageVector Wallpaper_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M12 17v4",
         "M8 21h8",
         "m9 17 6.1-6.1a2 2 0 0 1 2.81.01L22 15",
         "M6 9a2 2 0 1 0 4 0a2 2 0 1 0 -4 0z",
         "M4 3h16a2 2 0 0 1 2 2v10a2 2 0 0 1 -2 2h-16a2 2 0 0 1 -2 -2v-10a2 2 0 0 1 2 -2z"
      };
      return lucide$default(var10000, "bc_wallpaper", var0, 0.0F, 4, null);
   }

   private static final ImageVector Sun_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M8 12a4 4 0 1 0 8 0a4 4 0 1 0 -8 0z",
         "M12 2v2",
         "M12 20v2",
         "m4.93 4.93 1.41 1.41",
         "m17.66 17.66 1.41 1.41",
         "M2 12h2",
         "M20 12h2",
         "m6.34 17.66-1.41 1.41",
         "m19.07 4.93-1.41 1.41"
      };
      return lucide$default(var10000, "bc_sun", var0, 0.0F, 4, null);
   }

   private static final ImageVector Disc_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0z", "M6 12c0-1.7.7-3.2 1.8-4.2", "M10 12a2 2 0 1 0 4 0a2 2 0 1 0 -4 0z", "M18 12c0 1.7-.7 3.2-1.8 4.2"
      };
      return lucide$default(var10000, "bc_disc_3", var0, 0.0F, 4, null);
   }

   private static final ImageVector Palette_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M12 22a1 1 0 0 1 0-20 10 9 0 0 1 10 9 5 5 0 0 1-5 5h-2.25a1.75 1.75 0 0 0-1.4 2.8l.3.4a1.75 1.75 0 0 1-1.4 2.8z",
         "M13 6.5a0.5 0.5 0 1 0 1 0a0.5 0.5 0 1 0 -1 0z",
         "M17 10.5a0.5 0.5 0 1 0 1 0a0.5 0.5 0 1 0 -1 0z",
         "M6 12.5a0.5 0.5 0 1 0 1 0a0.5 0.5 0 1 0 -1 0z",
         "M8 7.5a0.5 0.5 0 1 0 1 0a0.5 0.5 0 1 0 -1 0z"
      };
      return lucide$default(var10000, "bc_palette", var0, 0.0F, 4, null);
   }

   private static final ImageVector Film_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M5 3h14a2 2 0 0 1 2 2v14a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-14a2 2 0 0 1 2 -2z",
         "M7 3v18",
         "M3 7.5h4",
         "M3 12h18",
         "M3 16.5h4",
         "M17 3v18",
         "M17 7.5h4",
         "M17 16.5h4"
      };
      return lucide$default(var10000, "bc_film", var0, 0.0F, 4, null);
   }

   private static final ImageVector VolumeMute_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M11 4.702a.7.7 0 0 0-1.203-.498L6.413 7.587A1.4 1.4 0 0 1 5.416 8H3a1 1 0 0 0-1 1v6a1 1 0 0 0 1 1h2.416a1.4 1.4 0 0 1 .997.413l3.383 3.384A.7.7 0 0 0 11 19.298z",
         "m16.5 14.5 5-5",
         "m16.5 9.5 5 5"
      };
      return lucide$default(var10000, "bc_volume_x", var0, 0.0F, 4, null);
   }

   private static final ImageVector BarChart_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M3 3v16a2 2 0 0 0 2 2h16", "M18 17V9", "M13 17V5", "M8 17v-3"};
      return lucide$default(var10000, "bc_chart_column", var0, 0.0F, 4, null);
   }

   private static final ImageVector Pencil_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M21.174 6.812a1 1 0 0 0-3.986-3.987L3.842 16.174a2 2 0 0 0-.5.83l-1.321 4.352a.5.5 0 0 0 .623.622l4.353-1.32a2 2 0 0 0 .83-.497z", "m15 5 4 4"
      };
      return lucide$default(var10000, "bc_pencil", var0, 0.0F, 4, null);
   }

   private static final ImageVector Archive_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M3 3h18a1 1 0 0 1 1 1v3a1 1 0 0 1 -1 1h-18a1 1 0 0 1 -1 -1v-3a1 1 0 0 1 1 -1z", "M4 8v11a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V8", "M10 12h4"
      };
      return lucide$default(var10000, "bc_archive", var0, 0.0F, 4, null);
   }

   private static final ImageVector AudioLines_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M2 10v3", "M6 6v11", "M10 3v18", "M14 8v7", "M18 5v13", "M22 10v3"};
      return lucide$default(var10000, "bc_audio_lines", var0, 0.0F, 4, null);
   }

   private static final ImageVector AudioWaveform_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M2 13a2 2 0 0 0 2-2V7a2 2 0 0 1 4 0v13a2 2 0 0 0 4 0V4a2 2 0 0 1 4 0v13a2 2 0 0 0 4 0v-4a2 2 0 0 1 2-2"};
      return lucide$default(var10000, "bc_audio_waveform", var0, 0.0F, 4, null);
   }

   private static final ImageVector SlidersVertical_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M10 8h4", "M12 21v-9", "M12 8V3", "M17 16h4", "M19 12V3", "M19 21v-5", "M3 14h4", "M5 10V3", "M5 21v-7"};
      return lucide$default(var10000, "bc_sliders_vertical", var0, 0.0F, 4, null);
   }

   private static final ImageVector Speaker_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M6 2h12a2 2 0 0 1 2 2v16a2 2 0 0 1 -2 2h-12a2 2 0 0 1 -2 -2v-16a2 2 0 0 1 2 -2z", "M12 6h.01", "M8 14a4 4 0 1 0 8 0a4 4 0 1 0 -8 0z", "M12 14h.01"
      };
      return lucide$default(var10000, "bc_speaker", var0, 0.0F, 4, null);
   }

   private static final ImageVector Activity_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M22 12h-2.48a2 2 0 0 0-1.93 1.46l-2.35 8.36a.25.25 0 0 1-.48 0L9.24 2.18a.25.25 0 0 0-.48 0l-2.35 8.36A2 2 0 0 1 4.49 12H2"
      };
      return lucide$default(var10000, "bc_activity", var0, 0.0F, 4, null);
   }

   private static final ImageVector Puzzle_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M15.39 4.39a1 1 0 0 0 1.68-.474 2.5 2.5 0 1 1 3.014 3.015 1 1 0 0 0-.474 1.68l1.683 1.682a2.414 2.414 0 0 1 0 3.414L19.61 15.39a1 1 0 0 1-1.68-.474 2.5 2.5 0 1 0-3.014 3.015 1 1 0 0 1 .474 1.68l-1.683 1.682a2.414 2.414 0 0 1-3.414 0L8.61 19.61a1 1 0 0 0-1.68.474 2.5 2.5 0 1 1-3.014-3.015 1 1 0 0 0 .474-1.68l-1.683-1.682a2.414 2.414 0 0 1 0-3.414L4.39 8.61a1 1 0 0 1 1.68.474 2.5 2.5 0 1 0 3.014-3.015 1 1 0 0 1-.474-1.68l1.683-1.682a2.414 2.414 0 0 1 3.414 0z"
      };
      return lucide$default(var10000, "bc_puzzle", var0, 0.0F, 4, null);
   }

   private static final ImageVector CirclePlay_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M9 9.003a1 1 0 0 1 1.517-.859l4.997 2.997a1 1 0 0 1 0 1.718l-4.997 2.997A1 1 0 0 1 9 14.996z", "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0z"
      };
      return lucide$default(var10000, "bc_circle_play", var0, 0.0F, 4, null);
   }

   private static final ImageVector ChevronUp_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"m18 15-6-6-6 6"};
      return lucide$default(var10000, "bc_chevron_up", var0, 0.0F, 4, null);
   }

   private static final ImageVector Calendar_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M8 2v3", "M16 2v3", "M5 3h14a2 2 0 0 1 2 2v14a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-14a2 2 0 0 1 2 -2z", "M3 9h18"};
      return lucide$default(var10000, "bc_calendar", var0, 0.0F, 4, null);
   }

   private static final ImageVector Radio_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M16.247 7.761a6 6 0 0 1 0 8.478",
         "M19.075 4.933a10 10 0 0 1 0 14.134",
         "M4.925 19.067a10 10 0 0 1 0-14.134",
         "M7.753 16.239a6 6 0 0 1 0-8.478",
         "M10 12a2 2 0 1 0 4 0a2 2 0 1 0 -4 0z"
      };
      return lucide$default(var10000, "bc_radio", var0, 0.0F, 4, null);
   }

   private static final ImageVector Mic_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M18.39 9.42c1.289-1.282 1.34-2.908.102-4.139-1.23-1.216-2.85-1.186-4.138.103zm-6.08 9.858a.66.66 0 0 0 .667-.667v-4.328l-.051-1.048 2.234-2.072c.842.11 1.728-.235 2.49-1.004l-4.03-4.035c-.776.761-1.098 1.633-.988 2.475l-6.805 7.332c-.278.3-.322.717.022 1.062L4.913 18.2a.31.31 0 0 0 .037.418l.212.22a.31.31 0 0 0 .425.029l1.208-.945c.33.344.755.3 1.048.022l3.8-3.516v4.182a.66.66 0 0 0 .667.667zm-5.053-2.073-.674-.674 6.453-6.84q.186.307.461.593.274.276.571.476z"
      };
      return apple$default(var10000, "bc_mic", var0, 0.0F, 0.0F, 0.62F, 12, null);
   }

   private static final ImageVector Album_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M15.477 3.937c-.044-.61-.396-.937-1.07-.937H9.431c-.675 0-1.027.327-1.07.937h7.115zm1.24 2.013c-.11-.654-.425-1.025-1.159-1.025H8.222c-.741 0-1.057.37-1.167 1.025zm-.3 14.05c1.313 0 2.083-.756 2.083-2.252v-8.37c0-1.496-.778-2.252-2.304-2.252H7.804Q5.502 7.124 5.5 9.38v8.369C5.5 19.244 6.27 20 7.804 20h8.612zm-.023-1.17H7.818c-.733 0-1.137-.392-1.137-1.148V9.437c0-.756.404-1.14 1.137-1.14h8.356c.727 0 1.145.384 1.145 1.14v8.245c0 .756-.418 1.148-.925 1.148"
      };
      return apple$default(var10000, "bc_album", var0, 0.0F, 0.0F, 0.708F, 12, null);
   }

   private static final ImageVector Person_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M6.729 20.011H17.27c1.825 0 2.729-.903 2.729-2.694V6.706c0-1.79-.904-2.695-2.729-2.695H6.73C4.913 4.011 4 4.906 4 6.706v10.611c0 1.8.913 2.694 2.729 2.694m5.275-5.101c-3.085 0-5.31 1.486-6.24 3.372-.243-.235-.365-.574-.365-1.034V6.775c0-.904.478-1.365 1.347-1.365h10.508c.86 0 1.347.461 1.347 1.365v10.473c0 .451-.122.8-.356 1.025-.93-1.886-3.086-3.363-6.24-3.363zm0-1.452c1.66.018 2.964-1.399 2.964-3.259 0-1.747-1.304-3.19-2.964-3.19s-2.98 1.443-2.972 3.19c.009 1.86 1.312 3.233 2.972 3.26z"
      };
      return apple$default(var10000, "bc_person", var0, 0.0F, 0.0F, 0.667F, 12, null);
   }

   private static final ImageVector PersonCircle_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0z", "M9 10a3 3 0 1 0 6 0a3 3 0 1 0 -6 0z", "M7 20.662V19a2 2 0 0 1 2-2h6a2 2 0 0 1 2 2v1.662"
      };
      return lucide$default(var10000, "bc_circle_user", var0, 0.0F, 4, null);
   }

   private static final ImageVector Ratio_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M8 2h8a2 2 0 0 1 2 2v16a2 2 0 0 1 -2 2h-8a2 2 0 0 1 -2 -2v-16a2 2 0 0 1 2 -2z",
         "M4 6h16a2 2 0 0 1 2 2v8a2 2 0 0 1 -2 2h-16a2 2 0 0 1 -2 -2v-8a2 2 0 0 1 2 -2z"
      };
      return lucide$default(var10000, "bc_ratio", var0, 0.0F, 4, null);
   }

   private static final ImageVector Clapperboard_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "m12.296 3.464 3.02 3.956",
         "M20.2 6 3 11l-.9-2.4c-.3-1.1.3-2.2 1.3-2.5l13.5-4c1.1-.3 2.2.3 2.5 1.3z",
         "M3 11h18v8a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z",
         "m6.18 5.276 3.1 3.899"
      };
      return lucide$default(var10000, "bc_clapperboard", var0, 0.0F, 4, null);
   }

   private static final ImageVector Sparkles_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M11.017 2.814a1 1 0 0 1 1.966 0l1.051 5.558a2 2 0 0 0 1.594 1.594l5.558 1.051a1 1 0 0 1 0 1.966l-5.558 1.051a2 2 0 0 0-1.594 1.594l-1.051 5.558a1 1 0 0 1-1.966 0l-1.051-5.558a2 2 0 0 0-1.594-1.594l-5.558-1.051a1 1 0 0 1 0-1.966l5.558-1.051a2 2 0 0 0 1.594-1.594z",
         "M20 2v4",
         "M22 4h-4",
         "M2 20a2 2 0 1 0 4 0a2 2 0 1 0 -4 0z"
      };
      return lucide$default(var10000, "bc_sparkles", var0, 0.0F, 4, null);
   }

   private static final ImageVector Equalizer_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M10 5H3", "M12 19H3", "M14 3v4", "M16 17v4", "M21 12h-9", "M21 19h-5", "M21 5h-7", "M8 10v4", "M8 12H3"};
      return lucide$default(var10000, "bc_equalizer", var0, 0.0F, 4, null);
   }

   private static final ImageVector Grip_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M8 12a1 1 0 1 0 2 0a1 1 0 1 0 -2 0z",
         "M8 5a1 1 0 1 0 2 0a1 1 0 1 0 -2 0z",
         "M8 19a1 1 0 1 0 2 0a1 1 0 1 0 -2 0z",
         "M14 12a1 1 0 1 0 2 0a1 1 0 1 0 -2 0z",
         "M14 5a1 1 0 1 0 2 0a1 1 0 1 0 -2 0z",
         "M14 19a1 1 0 1 0 2 0a1 1 0 1 0 -2 0z"
      };
      return lucide$default(var10000, "bc_grip", var0, 0.0F, 4, null);
   }

   private static final ImageVector Stop_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M8 6h8a2 2 0 0 1 2 2v8a2 2 0 0 1 -2 2h-8a2 2 0 0 1 -2 -2v-8a2 2 0 0 1 2 -2z"};
      return var10000.glyph("bc_stop", 24.0F, var0);
   }

   private static final ImageVector Headphones_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M3 14h3a2 2 0 0 1 2 2v3a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-7a9 9 0 0 1 18 0v7a2 2 0 0 1-2 2h-1a2 2 0 0 1-2-2v-3a2 2 0 0 1 2-2h3"
      };
      return lucide$default(var10000, "bc_headphones", var0, 0.0F, 4, null);
   }

   private static final ImageVector Undo_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M9 14 4 9l5-5", "M4 9h10.5a5.5 5.5 0 0 1 5.5 5.5a5.5 5.5 0 0 1-5.5 5.5H11"};
      return lucide$default(var10000, "bc_undo", var0, 0.0F, 4, null);
   }

   private static final ImageVector ThumbDown_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M9 18.12 10 14H4.17a2 2 0 0 1-1.92-2.56l2.33-8A2 2 0 0 1 6.5 2H20a2 2 0 0 1 2 2v8a2 2 0 0 1-2 2h-2.76a2 2 0 0 0-1.79 1.11L12 22a3.13 3.13 0 0 1-3-3.88Z",
         "M17 14V2"
      };
      return lucide$default(var10000, "bc_thumbdown", var0, 0.0F, 4, null);
   }

   private static final ImageVector Lock_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M5 11h14a2 2 0 0 1 2 2v7a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-7a2 2 0 0 1 2 -2z", "M7 11V7a5 5 0 0 1 10 0v4"};
      return lucide$default(var10000, "bc_lock", var0, 0.0F, 4, null);
   }

   private static final ImageVector Link_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M10 13a5 5 0 0 0 7.54.54l3-3a5 5 0 0 0-7.07-7.07l-1.72 1.71", "M14 11a5 5 0 0 0-7.54-.54l-3 3a5 5 0 0 0 7.07 7.07l1.71-1.71"
      };
      return lucide$default(var10000, "bc_link", var0, 0.0F, 4, null);
   }

   private static final ImageVector Globe_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0z", "M12 2a14.5 14.5 0 0 0 0 20 14.5 14.5 0 0 0 0-20", "M2 12h20"};
      return lucide$default(var10000, "bc_globe", var0, 0.0F, 4, null);
   }

   private static final ImageVector Copy_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{
         "M10 8h10a2 2 0 0 1 2 2v10a2 2 0 0 1 -2 2h-10a2 2 0 0 1 -2 -2v-10a2 2 0 0 1 2 -2z", "M4 16c-1.1 0-2-.9-2-2V4c0-1.1.9-2 2-2h10c1.1 0 2 .9 2 2"
      };
      return lucide$default(var10000, "bc_copy", var0, 0.0F, 4, null);
   }

   private static final ImageVector LockOpen_delegate$lambda$0() {
      BitChordIcons var10000 = INSTANCE;
      String[] var0 = new String[]{"M5 11h14a2 2 0 0 1 2 2v7a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-7a2 2 0 0 1 2 -2z", "M7 11V7a5 5 0 0 1 9.9-1"};
      return lucide$default(var10000, "bc_lock-open", var0, 0.0F, 4, null);
   }

   static {
      String[] var0 = new String[]{
         "M36.864 41.108c0.7065 0.4987 1.7246 0.3532 2.3271 -0.4779 1.6205 -2.1817 2.5971 -5.3815 2.5971 -8.6436 0 -3.2621 -0.9766 -6.4411 -2.5971 -8.6436 -0.6025 -0.8311 -1.5999 -0.9765 -2.3271 -0.4987 -0.8934 0.6234 -1.0181 1.683 -0.3532 2.5765 1.2051 1.6207 1.9323 4.0932 1.9323 6.5658 0 2.4726 -0.7688 4.9451 -1.9531 6.5866 -0.6233 0.8935 -0.5194 1.9116 0.374 2.5349z",
         "M45.154 46.718c0.8102 0.5402 1.8077 0.3325 2.3894 -0.4987 2.7426 -3.8231 4.3426 -8.9137 4.3426 -14.233 0 -5.3399 -1.5583 -10.451 -4.3426 -14.254 -0.6025 -0.8103 -1.5791 -1.0181 -2.3894 -0.4779 -0.7898 0.5402 -0.9145 1.5583 -0.2911 2.4518 2.2647 3.3245 3.6779 7.6878 3.6779 12.28s-1.3923 8.9969 -3.6779 12.28c-0.6025 0.8935 -0.4987 1.9116 0.2911 2.4518z",
         "M53.527 52.39c0.7689 0.5195 1.7872 0.3117 2.3898 -0.5402 3.8438 -5.423 6.0255 -12.446 6.0255 -19.864s-2.2443 -14.42 -6.0255 -19.864c-0.6025 -0.8727 -1.6209 -1.0805 -2.3898 -0.5402 -0.7893 0.561 -0.914 1.5791 -0.3115 2.4518 3.3451 4.9244 5.423 11.241 5.423 17.952 0 6.7113 -1.9945 13.132 -5.423 17.952 -0.6025 0.8727 -0.4779 1.8908 0.3115 2.4518z"
      };
      volumeArcs = CollectionsKt.listOf(var0);
   }
}
