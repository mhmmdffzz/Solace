package com.music.bitchord.playback.smart;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000~\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002\u001a$\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\r2\b\b\u0002\u0010\u0019\u001a\u00020\rH\u0000\u001a$\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\r2\b\b\u0002\u0010\u001d\u001a\u00020\u00012\b\b\u0002\u0010\u001e\u001a\u00020\u0001H\u0002\u001a\u0012\u0010\u001f\u001a\u00020\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002\u001a\u0012\u0010 \u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002\u001a\u0018\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0002\u001a(\u0010&\u001a\u00020'2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010(\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u0001H\u0002\u001a\u001c\u0010*\u001a\u00020\u00132\b\u0010+\u001a\u0004\u0018\u00010\u00152\b\u0010,\u001a\u0004\u0018\u00010\u0015H\u0002\u001a\u0018\u0010-\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u00012\u0006\u0010/\u001a\u00020\u0001H\u0002\u001a \u00100\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\r012\u0006\u00102\u001a\u00020\rH\u0002\u001a\u001f\u00103\u001a\u0004\u0018\u00010\u000e2\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\rH\u0002¢\u0006\u0002\u00104\u001a\u0018\u00105\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\rH\u0002\u001a\u0010\u00106\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#H\u0002\u001a9\u00107\u001a\u0004\u0018\u00010\u00012\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u0001092\u0006\u0010:\u001a\u00020\u00012\b\b\u0002\u0010;\u001a\u00020\u00012\b\b\u0002\u0010<\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010=\u001a9\u0010>\u001a\u0004\u0018\u00010\u00012\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u0001092\u0006\u0010:\u001a\u00020\u00012\b\b\u0002\u0010;\u001a\u00020\u00012\b\b\u0002\u0010<\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010=\u001a0\u0010?\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\u0006\u0010:\u001a\u00020\u00012\u0006\u0010@\u001a\u00020\u00012\u0006\u0010A\u001a\u00020\u00132\u0006\u0010<\u001a\u00020\u0001H\u0002\u001a\u000e\u0010C\u001a\u00020\u00012\u0006\u0010D\u001a\u00020\u0001\u001a\u0018\u0010E\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010F\u001a\u00020\u0001\u001a \u0010G\u001a\u00020\u001b2\u0006\u0010H\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020#2\u0006\u0010I\u001a\u00020\u0001H\u0002\u001a\u0010\u0010J\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#H\u0002\u001aB\u0010O\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010D\u001a\u00020\u00012\u0006\u0010I\u001a\u00020\u00012\u0006\u0010P\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020\u00012\u0006\u0010R\u001a\u00020\u0013H\u0002\u001a\u001e\u0010S\u001a\b\u0012\u0004\u0012\u00020\u000e092\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0002\u001a-\u0010b\u001a\u0004\u0018\u00010\u00012\f\u0010c\u001a\b\u0012\u0004\u0012\u00020d092\u0006\u0010e\u001a\u00020\u00012\u0006\u0010f\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010g\u001a\u001d\u0010h\u001a\u0004\u0018\u00010\u00012\f\u0010c\u001a\b\u0012\u0004\u0012\u00020d09H\u0002¢\u0006\u0002\u0010i\u001a\u0016\u0010j\u001a\u00020\u00012\f\u0010c\u001a\b\u0012\u0004\u0012\u00020d09H\u0002\u001a7\u0010k\u001a\u0004\u0018\u00010\u00012\f\u0010c\u001a\b\u0012\u0004\u0012\u00020d092\b\u0010l\u001a\u0004\u0018\u00010\u00012\u0006\u0010m\u001a\u00020\u00012\u0006\u0010n\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010o\u001aH\u0010p\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010q\u001a\u00020\u00012\u0006\u0010r\u001a\u00020\u00012\u0006\u0010s\u001a\u00020\u00012\u0006\u0010t\u001a\u00020\u00012\u0006\u0010u\u001a\u00020\u000eH\u0002\u001a8\u0010v\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010q\u001a\u00020\u00012\u0006\u0010w\u001a\u00020\u0001H\u0002\u001a%\u0010x\u001a\u0004\u0018\u00010\u00012\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u0001092\u0006\u0010:\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010y\u001a\u001f\u0010z\u001a\u0004\u0018\u00010\u00012\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010F\u001a\u00020\u0001¢\u0006\u0002\u0010{\u001a\u000e\u0010|\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#\u001a5\u0010}\u001a\u00020~2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010\u007f\u001a\u00020\u00012\t\b\u0002\u0010\u0080\u0001\u001a\u00020\u00012\b\b\u0002\u0010R\u001a\u00020\u0013\u001a3\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010D\u001a\u00020\u00012\u0006\u0010I\u001a\u00020\u00012\u0006\u0010R\u001a\u00020\u0013H\u0002\u001a\u001a\u0010\u0082\u0001\u001a\u00020\u00012\u0007\u0010\u0083\u0001\u001a\u00020\u00012\u0006\u0010R\u001a\u00020\u0013H\u0002\u001a\u001a\u0010\u0084\u0001\u001a\u00020\u00012\u0007\u0010\u0083\u0001\u001a\u00020\u00012\u0006\u0010R\u001a\u00020\u0013H\u0002\u001a\u0012\u0010\u0085\u0001\u001a\u00020\u00012\u0007\u0010\u0086\u0001\u001a\u00020\u0001H\u0002\u001a\u0017\u0010\u0091\u0001\u001a\u00020\u00012\f\u0010c\u001a\b\u0012\u0004\u0012\u00020d09H\u0002\u001a3\u0010\u0092\u0001\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\b\u0010\u0093\u0001\u001a\u00030\u0094\u00012\u0006\u0010(\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u0001H\u0002\u001a#\u0010\u0095\u0001\u001a\u00020\u00012\u0007\u0010\u0096\u0001\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u00012\u0007\u0010\u0097\u0001\u001a\u00020\u0001H\u0002\u001a\"\u0010\u0098\u0001\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\u0007\u0010\u0099\u0001\u001a\u00020\u00012\u0006\u0010;\u001a\u00020\u0001H\u0002\u001a>\u0010\u009a\u0001\u001a\u00030\u009b\u00012\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\f\b\u0002\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0094\u00012\t\b\u0002\u0010\u009c\u0001\u001a\u00020\u00012\t\b\u0002\u0010\u009d\u0001\u001a\u00020'H\u0002\u001a\u0010\u0010¡\u0001\u001a\u00020\u00012\u0007\u0010¢\u0001\u001a\u00020\u0001\u001a6\u0010£\u0001\u001a\u00020\u001b2\u0006\u0010D\u001a\u00020\u00012\u0007\u0010¤\u0001\u001a\u00020\u00012\u0007\u0010¥\u0001\u001a\u00020\u00012\u0007\u0010¦\u0001\u001a\u00020\u00012\b\b\u0002\u0010\u001c\u001a\u00020\rH\u0002\u001a\u001b\u0010§\u0001\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020#2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002\u001a\u008b\u0001\u0010¨\u0001\u001a\u00020\u001b2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020#2\u000b\b\u0002\u0010©\u0001\u001a\u0004\u0018\u00010\u00152\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00152\t\b\u0002\u0010«\u0001\u001a\u00020\u00012\b\b\u0002\u0010\u007f\u001a\u00020\u00012\t\b\u0002\u0010¥\u0001\u001a\u00020\u00012\t\b\u0002\u0010¦\u0001\u001a\u00020\u00012\n\b\u0002\u0010¬\u0001\u001a\u00030\u00ad\u00012\t\b\u0002\u0010®\u0001\u001a\u00020\u00132\b\b\u0002\u0010R\u001a\u00020\u00132\b\b\u0002\u0010P\u001a\u00020\u000e\u001a\u0011\u0010¯\u0001\u001a\u00020\u001b2\u0006\u0010H\u001a\u00020\u001bH\u0002\u001a\u008d\u0001\u0010°\u0001\u001a\u00020\u001b2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020#2\u000b\b\u0002\u0010©\u0001\u001a\u0004\u0018\u00010\u00152\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00152\t\b\u0002\u0010«\u0001\u001a\u00020\u00012\b\b\u0002\u0010\u007f\u001a\u00020\u00012\t\b\u0002\u0010¥\u0001\u001a\u00020\u00012\t\b\u0002\u0010¦\u0001\u001a\u00020\u00012\n\b\u0002\u0010¬\u0001\u001a\u00030\u00ad\u00012\t\b\u0002\u0010®\u0001\u001a\u00020\u00132\b\b\u0002\u0010R\u001a\u00020\u00132\b\b\u0002\u0010P\u001a\u00020\u000eH\u0002\u001aU\u0010²\u0001\u001a\u00020\u001b2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020#2\u000b\b\u0002\u0010©\u0001\u001a\u0004\u0018\u00010\u00152\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00152\t\b\u0002\u0010³\u0001\u001a\u00020\u00012\t\b\u0002\u0010¥\u0001\u001a\u00020\u00012\b\b\u0002\u0010R\u001a\u00020\u0013\u001a!\u0010´\u0001\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\u0006\u0010e\u001a\u00020\u00012\u0006\u0010F\u001a\u00020\u0001H\u0002\u001a \u0010µ\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010\"\u001a\u00020#2\u0006\u0010e\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010{\u001a=\u0010¶\u0001\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\u0007\u0010·\u0001\u001a\u00020\r2\u0007\u0010¸\u0001\u001a\u00020\u00012\u0007\u0010¹\u0001\u001a\u00020\u00012\u0007\u0010º\u0001\u001a\u00020\u00012\u0006\u0010I\u001a\u00020\u0001H\u0002\u001aF\u0010»\u0001\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010Q\u001a\u00020\u00012\u0007\u0010·\u0001\u001a\u00020\r2\u0006\u0010D\u001a\u00020\u00012\u0006\u0010I\u001a\u00020\u00012\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0094\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010%\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010B\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010K\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010L\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010M\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010N\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010T\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010U\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010V\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010W\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010X\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010Y\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010Z\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010[\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\\\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010]\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010^\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010_\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010`\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010a\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000f\u0010\u0087\u0001\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000f\u0010\u0088\u0001\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000\"\u000f\u0010\u0089\u0001\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000f\u0010\u008a\u0001\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000\"\u000f\u0010\u008b\u0001\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000f\u0010\u008c\u0001\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000f\u0010\u008d\u0001\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000f\u0010\u008e\u0001\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000f\u0010\u008f\u0001\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000f\u0010\u0090\u0001\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000\"\u000f\u0010\u009e\u0001\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010\u009f\u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010 \u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010±\u0001\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006¼\u0001",
   d2 = {
         "AUTO_TRANSITION_MAX_BEATS",
         "",
         "AUTO_MIN_SECONDS",
         "AUTO_FAST_TRACK_MIN_SECONDS",
         "AUTO_TRANSITION_MAX_SECONDS",
         "AUTO_FALLBACK_SECONDS",
         "MIX_WINDOW_SECONDS",
         "CONTEXT_GAP_MAX_SECONDS",
         "CONTEXT_GAP_MIN_SECONDS",
         "MIN_SMART_DURATION_SECONDS",
         "MIN_INCOMING_CLEARANCE_SECONDS",
         "KEY_INDEX",
         "",
         "",
         "",
         "SPOKEN_TEXT",
         "Lkotlin/text/Regex;",
         "LIVE_TEXT",
         "isSpokenOrLive",
         "",
         "track",
         "Lcom/music/bitchord/playback/smart/TransitionTrackInfo;",
         "isSpokenOrLiveForTest",
         "title",
         "artist",
         "album",
         "blocked",
         "Lcom/music/bitchord/playback/smart/TransitionPlan;",
         "reason",
         "transitionStart",
         "transitionEnd",
         "trackDurationSeconds",
         "itemText",
         "isUnmixablePair",
         "analysis",
         "Lcom/music/bitchord/playback/smart/TrackAnalysis;",
         "nextAnalysis",
         "KICK_PRESENT",
         "fallbackVariantFor",
         "Lcom/music/bitchord/playback/smart/FilterTransitionVariant;",
         "exitAt",
         "beatSeconds",
         "sameAlbum",
         "left",
         "right",
         "normalizedTempoRatio",
         "currentBpm",
         "nextBpm",
         "splitKey",
         "Lkotlin/Pair;",
         "key",
         "keyDistance",
         "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Integer;",
         "harmonicallyCompatible",
         "trustedKey",
         "nearestTimedValue",
         "values",
         "",
         "target",
         "tolerance",
         "minimum",
         "(Ljava/util/List;DDD)Ljava/lang/Double;",
         "timedValueNearOrBefore",
         "alignedTransitionStart",
         "end",
         "preferEarlier",
         "MAX_INCOMING_SKIP_FRACTION",
         "latestIncomingCue",
         "length",
         "incomingCuePoint",
         "latest",
         "capIncomingSkip",
         "plan",
         "nextLength",
         "incomingStartPoint",
         "PHRASE_BARS_SHORT",
         "PHRASE_BARS_LONG",
         "BEATS_PER_BAR",
         "MAX_PHRASE_OVERLAP_SECONDS",
         "phraseBarPlan",
         "phraseBars",
         "mixAnchor",
         "advanced",
         "autoPhraseBars",
         "AUTO_PHRASE_TEMPO_GAP",
         "AUTO_PHRASE_MAX_SECONDS",
         "MIN_FADE_BEATS",
         "MAX_FADE_BEATS",
         "MAX_OVERLAP_SECONDS",
         "ARRANGEMENT_OVERLAP_BEATS",
         "HANDOFF_FRACTION",
         "BED_POSITION",
         "DEFAULT_BASS_SWAP_FRACTION",
         "MAX_BASS_SWAP_FRACTION",
         "MIN_BASS_STRUCTURE_SCORE",
         "BASS_SWAP_MAX_SECONDS",
         "FILTER_SWEEP",
         "MIN_CLEARANCE_SECONDS",
         "averageEnergy",
         "curve",
         "Lcom/music/bitchord/playback/smart/EnergySample;",
         "from",
         "until",
         "(Ljava/util/List;DD)Ljava/lang/Double;",
         "lowEnergyReference",
         "(Ljava/util/List;)Ljava/lang/Double;",
         "lowEnergyResolution",
         "lowEnergyChange",
         "reference",
         "at",
         "windowSeconds",
         "(Ljava/util/List;Ljava/lang/Double;DD)Ljava/lang/Double;",
         "bassSwapFractionFor",
         "incomingCueTime",
         "outgoingBeatSeconds",
         "incomingBeatSeconds",
         "overlapSeconds",
         "overlapBeats",
         "plannedVocalOverlap",
         "incomingPlaybackRate",
         "nearestAtOrBefore",
         "(Ljava/util/List;D)Ljava/lang/Double;",
         "incomingMixInPoint",
         "(Lcom/music/bitchord/playback/smart/TrackAnalysis;D)Ljava/lang/Double;",
         "incomingAudibleStart",
         "planWsolaTransition",
         "Lcom/music/bitchord/playback/smart/WsolaPlanResult;",
         "duration",
         "nextDuration",
         "phraseSwitch",
         "incomingRateFor",
         "mediaRatio",
         "outgoingRateFor",
         "roundRate",
         "rate",
         "VOCAL_CONFLICT_PROBABILITY",
         "MAX_ADVANCED_BEATS",
         "CALM_MAX_SECONDS",
         "ENERGY_WINDOW_BEATS",
         "CALM_ENERGY",
         "VOCAL_REROUTE_OVERLAP",
         "VOCAL_SAFE_FALLBACK_THRESHOLD",
         "VOCAL_MASK_MISSING_PROTECTION",
         "VOCAL_REROUTE_GAIN",
         "MAX_REROUTE_CANDIDATES",
         "meanEnergy",
         "energyScale",
         "traits",
         "Lcom/music/bitchord/playback/smart/PairTraits;",
         "wholeBars",
         "seconds",
         "maximum",
         "onDownbeatBefore",
         "time",
         "adaptiveOverlap",
         "Lcom/music/bitchord/playback/smart/Overlap;",
         "energy",
         "filterVariant",
         "ECHO_REPEATS",
         "FILTER_ECHO_AT",
         "MAX_ECHO_SECONDS",
         "echoTailSeconds",
         "echoSeconds",
         "standardTransition",
         "playbackTime",
         "fadeSeconds",
         "minFadeSeconds",
         "analysisReadyForTrack",
         "planTransition",
         "currentTrack",
         "nextTrack",
         "currentTime",
         "mode",
         "Lcom/music/bitchord/playback/smart/CrossfadeMode;",
         "albumSequential",
         "settleIncomingCue",
         "planTransitionInner",
         "SKIP_BEAT_LEAD_SECONDS",
         "planSkipMix",
         "requestedStart",
         "skipJoinBeat",
         "nextBeatOnGrid",
         "contextualStart",
         "mixOutType",
         "plannedStart",
         "mixEnd",
         "maximumOverlap",
         "mixPlan",
         "shared"
   }
)
@SourceDebugExtension(
   "SMAP\nTransitionPlanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransitionPlanner.kt\ncom/music/bitchord/playback/smart/TransitionPlannerKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Collections.kt\nkotlin/collections/CollectionsKt__CollectionsKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,2128:1\n777#2:2129\n873#2,2:2130\n777#2:2133\n873#2,2:2134\n2622#2,14:2136\n777#2:2150\n873#2,2:2151\n296#2,2:2153\n296#2,2:2155\n296#2,2:2157\n1739#2:2166\n1814#2,3:2167\n777#2:2170\n873#2,2:2171\n3774#2,10:2173\n777#2:2183\n873#2,2:2184\n1795#2,10:2186\n2068#2:2196\n2069#2:2198\n1805#2:2199\n777#2:2200\n873#2,2:2201\n296#2,2:2203\n296#2,2:2205\n1#3:2132\n1#3:2197\n404#4,7:2159\n2107#5,14:2207\n*S KotlinDebug\n*F\n+ 1 TransitionPlanner.kt\ncom/music/bitchord/playback/smart/TransitionPlannerKt\n*L\n284#1:2129\n284#1:2130,2\n389#1:2133\n389#1:2134,2\n390#1:2136,14\n398#1:2150\n398#1:2151,2\n447#1:2153,2\n468#1:2155,2\n500#1:2157,2\n769#1:2166\n769#1:2167,3\n769#1:2170\n769#1:2171,2\n777#1:2173,10\n778#1:2183\n778#1:2184,2\n838#1:2186,10\n838#1:2196\n838#1:2198\n838#1:2199\n901#1:2200\n901#1:2201,2\n946#1:2203,2\n949#1:2205,2\n838#1:2197\n755#1:2159,7\n1738#1:2207,14\n*E\n"
)
public final class TransitionPlannerKt {
   private static final double AUTO_TRANSITION_MAX_BEATS = 16.0;
   private static final double AUTO_MIN_SECONDS = 4.0;
   private static final double AUTO_FAST_TRACK_MIN_SECONDS = 6.0;
   private static final double AUTO_TRANSITION_MAX_SECONDS = 16.0;
   private static final double AUTO_FALLBACK_SECONDS = 8.0;
   private static final double MIX_WINDOW_SECONDS = 30.0;
   private static final double CONTEXT_GAP_MAX_SECONDS = 32.0;
   private static final double CONTEXT_GAP_MIN_SECONDS = 3.0;
   private static final double MIN_SMART_DURATION_SECONDS = 45.0;
   private static final double MIN_INCOMING_CLEARANCE_SECONDS = 5.0;
   @NotNull
   private static final Map<String, Integer> KEY_INDEX;
   @NotNull
   private static final Regex SPOKEN_TEXT = new Regex("\\b(podcast|episode|audiobook|concert)\\b", RegexOption.IGNORE_CASE);
   @NotNull
   private static final Regex LIVE_TEXT = new Regex(
      "[(\\[]\\s*(?:[^)\\]]*\\s)?live(?:\\s+(?:at|from|in|on|version|session|recording|performance|edit)\\b[^)\\]]*)?\\s*[)\\]]|[-–—]\\s*live(?:\\s+(?:at|from|in|on|version|session|recording|performance|edit)\\b.*)?\\s*$|^\\s*live\\s*(?::|\\s(?:at|from|in|on)\\b)",
      RegexOption.IGNORE_CASE
   );
   private static final double KICK_PRESENT = 0.5;
   public static final double MAX_INCOMING_SKIP_FRACTION = 0.25;
   public static final int PHRASE_BARS_SHORT = 8;
   public static final int PHRASE_BARS_LONG = 16;
   private static final int BEATS_PER_BAR = 4;
   private static final double MAX_PHRASE_OVERLAP_SECONDS = 64.0;
   private static final double AUTO_PHRASE_TEMPO_GAP = 0.03;
   private static final double AUTO_PHRASE_MAX_SECONDS = 48.0;
   private static final int MIN_FADE_BEATS = 4;
   private static final int MAX_FADE_BEATS = 16;
   private static final double MAX_OVERLAP_SECONDS = 16.0;
   public static final int ARRANGEMENT_OVERLAP_BEATS = 8;
   public static final double HANDOFF_FRACTION = 0.5;
   public static final double BED_POSITION = 0.5;
   private static final double DEFAULT_BASS_SWAP_FRACTION = 0.7;
   private static final double MAX_BASS_SWAP_FRACTION = 0.85;
   private static final double MIN_BASS_STRUCTURE_SCORE = 0.25;
   private static final double BASS_SWAP_MAX_SECONDS = 6.0;
   public static final double FILTER_SWEEP = 1.0;
   private static final double MIN_CLEARANCE_SECONDS = 5.0;
   private static final double VOCAL_CONFLICT_PROBABILITY = 0.62;
   private static final int MAX_ADVANCED_BEATS = 48;
   private static final double CALM_MAX_SECONDS = 32.0;
   private static final int ENERGY_WINDOW_BEATS = 8;
   private static final double CALM_ENERGY = 0.7;
   private static final double VOCAL_REROUTE_OVERLAP = 0.3;
   private static final double VOCAL_SAFE_FALLBACK_THRESHOLD = 0.18;
   private static final double VOCAL_MASK_MISSING_PROTECTION = 0.55;
   private static final double VOCAL_REROUTE_GAIN = 0.5;
   private static final int MAX_REROUTE_CANDIDATES = 3;
   public static final int ECHO_REPEATS = 5;
   public static final double FILTER_ECHO_AT = 0.5;
   public static final double MAX_ECHO_SECONDS = 1.0;
   private static final double SKIP_BEAT_LEAD_SECONDS = 1.5;

   private static final boolean isSpokenOrLive(TransitionTrackInfo track) {
      if (track == null) {
         return false;
      } else {
         return SPOKEN_TEXT.containsMatchIn(itemText(track))
            ? true
            : LIVE_TEXT.containsMatchIn(track.getTitle()) || LIVE_TEXT.containsMatchIn(track.getAlbum());
      }
   }

   public static final boolean isSpokenOrLiveForTest(@NotNull String title, @NotNull String artist, @NotNull String album) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(artist, "artist");
      Intrinsics.checkNotNullParameter(album, "album");
      return isSpokenOrLive(new TransitionTrackInfo("t", 0L, title, artist, album, null, 32, null));
   }

   private static final TransitionPlan blocked(String reason, double transitionStart, double transitionEnd) {
      return new TransitionPlan(
         false,
         false,
         true,
         reason,
         transitionStart,
         transitionEnd,
         0.0,
         null,
         0.0,
         0.0,
         0.0,
         0.0,
         0.0,
         0.0,
         0.0,
         0,
         false,
         0.0,
         0.0,
         0.0,
         0.0,
         null,
         0.0,
         0.0,
         0.0,
         0.0,
         false,
         0.0,
         null,
         536870851,
         null
      );
   }

   private static final double trackDurationSeconds(TransitionTrackInfo track) {
      return track != null && track.getDurationMs() > 0L ? track.getDurationMs() / 1000.0 : 0.0;
   }

   private static final String itemText(TransitionTrackInfo track) {
      String var10000;
      if (track == null) {
         var10000 = "";
      } else {
         String[] $this$filter$iv = new String[]{track.getTitle(), track.getArtist(), track.getAlbum()};
         Iterable var10 = CollectionsKt.listOf($this$filter$iv);
         int $i$f$filter = 0;
         Iterable $this$filterTo$iv$iv = var10;
         var destination$iv$iv = new ArrayList();
         int $i$f$filterTo = 0;

         for (Object element$iv$iv : $this$filterTo$iv$iv) {
            String it = (String)element$iv$iv;
            int var9/* $VF was: $i$a$-filter-TransitionPlannerKt$itemText$1 */ = 0;
            if (!StringsKt.isBlank(it)) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         var10000 = CollectionsKt.joinToString$default((Iterable & List)destination$iv$iv, " ", null, null, 0, null, null, 62, null);
      }

      return var10000;
   }

   private static final boolean isUnmixablePair(TrackAnalysis analysis, TrackAnalysis nextAnalysis) {
      double currentBpm = TransitionPolicyKt.orZero(analysis.getBpm());
      double nextBpm = TransitionPolicyKt.orZero(nextAnalysis.getBpm());
      if (currentBpm <= 0.0 || nextBpm <= 0.0) {
         return false;
      }

      if (TransitionPolicyKt.stretchReachable(currentBpm, nextBpm)) {
         return false;
      }

      String left = trustedKey(analysis);
      String right = trustedKey(nextAnalysis);
      boolean keyClash = left.length() > 0 && right.length() > 0 && !harmonicallyCompatible(left, right);
      boolean vocalConflict = analysis.getVocalProbability() >= 0.62 && nextAnalysis.getVocalProbability() >= 0.62;
      return keyClash || vocalConflict;
   }

   private static final FilterTransitionVariant fallbackVariantFor(TrackAnalysis analysis, TrackAnalysis nextAnalysis, double exitAt, double beatSeconds) {
      double var10000 = 8;
      Double var9 = beatSeconds;
      double outReference = var9.doubleValue();
      double var18 = var10000;
      int var12/* $VF was: $i$a$-takeIf-TransitionPlannerKt$fallbackVariantFor$window$1 */ = 0;
      boolean var20 = outReference > 0.0;
      double window = var18 * ((var20 ? var9 : null) != null ? var20 ? var9 : null : 0.5);
      double entry = incomingStartPoint(nextAnalysis);
      Double var23 = lowEnergyReference(analysis.getLowEnergyCurve());
      if (var23 != null) {
         outReference = var23;
         var23 = lowEnergyReference(nextAnalysis.getLowEnergyCurve());
         if (var23 == null) {
            return FilterTransitionVariant.SWEEP;
         }

         double var22 = var23;
         var23 = averageEnergy(analysis.getLowEnergyCurve(), exitAt - window, exitAt);
         if (var23 != null) {
            double out = var23;
            var23 = averageEnergy(nextAnalysis.getLowEnergyCurve(), entry, entry + window);
            if (var23 == null) {
               return FilterTransitionVariant.SWEEP;
            }

            double into = var23;
            return out / outReference >= 0.5 && into / var22 >= 0.5 ? FilterTransitionVariant.BASS_HANDOFF : FilterTransitionVariant.SWEEP;
         } else {
            return FilterTransitionVariant.SWEEP;
         }
      } else {
         return FilterTransitionVariant.SWEEP;
      }
   }

   private static final boolean sameAlbum(TransitionTrackInfo left, TransitionTrackInfo right) {
      if (left != null && right != null) {
         return !StringsKt.isBlank(left.getAlbumId()) && Intrinsics.areEqual(left.getAlbumId(), right.getAlbumId())
            ? true
            : !StringsKt.isBlank(left.getAlbum())
               && Intrinsics.areEqual(left.getAlbum(), right.getAlbum())
               && Intrinsics.areEqual(left.getArtist(), right.getArtist());
      } else {
         return false;
      }
   }

   private static final double normalizedTempoRatio(double currentBpm, double nextBpm) {
      if (!(currentBpm <= 0.0) && !(nextBpm <= 0.0)) {
         double ratio = nextBpm / currentBpm;

         while (ratio > 1.5) {
            ratio /= 2;
         }

         while (ratio < 0.67) {
            ratio *= 2;
         }

         return ratio;
      } else {
         return 1.0;
      }
   }

   private static final Pair<Integer, String> splitKey(String key) {
      CharSequence var10000 = StringsKt.trim(key).toString();
      char[] var2 = new char[]{' '};
      List parts = StringsKt.split$default(var10000, var2, false, 0, 6, null);
      return TuplesKt.to(KEY_INDEX.get(CollectionsKt.firstOrNull(parts)), CollectionsKt.getOrNull(parts, 1));
   }

   private static final Integer keyDistance(String left, String right) {
      Pair var2 = splitKey(left);
      Integer leftIndex = (Integer)var2.component1();
      String leftMode = (String)var2.component2();
      Pair var5 = splitKey(right);
      Integer rightIndex = (Integer)var5.component1();
      String rightMode = (String)var5.component2();
      if (leftIndex != null && rightIndex != null) {
         int pitchDistance = Math.min((leftIndex - rightIndex + 12) % 12, (rightIndex - leftIndex + 12) % 12);
         return pitchDistance + (leftMode != null && rightMode != null && !Intrinsics.areEqual(leftMode, rightMode) ? 1 : 0);
      } else {
         return null;
      }
   }

   private static final boolean harmonicallyCompatible(String left, String right) {
      Pair var2 = splitKey(left);
      Integer leftIndex = (Integer)var2.component1();
      String leftMode = (String)var2.component2();
      Pair var5 = splitKey(right);
      Integer rightIndex = (Integer)var5.component1();
      String rightMode = (String)var5.component2();
      if (leftIndex != null && rightIndex != null) {
         int distance = Math.min((leftIndex - rightIndex + 12) % 12, (rightIndex - leftIndex + 12) % 12);
         return leftMode != null && rightMode != null && !Intrinsics.areEqual(leftMode, rightMode) ? distance <= 1 : distance <= 2 || distance == 5;
      } else {
         return false;
      }
   }

   private static final String trustedKey(TrackAnalysis analysis) {
      return !StringsKt.isBlank(analysis.getKey()) && !(analysis.getKeyConfidence() < 0.25) ? analysis.getKey() : "";
   }

   private static final Double nearestTimedValue(List<Double> values, double target, double tolerance, double minimum) {
      Iterable $this$minByOrNull$iv = values;
      int $i$f$filter = 0;
      Iterable iterator$iv = $this$minByOrNull$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : iterator$iv) {
         double it = ((Number)element$iv$iv).doubleValue();
         int var18/* $VF was: $i$a$-filter-TransitionPlannerKt$nearestTimedValue$1 */ = 0;
         if (Math.abs(it) <= Double.MAX_VALUE && it >= minimum && Math.abs(it - target) <= tolerance) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$minByOrNull$iv = (Iterable & List)destination$iv$iv;
      $i$f$filter = 0;
      Iterator iterator$ivx = $this$minByOrNull$iv.iterator();
      Object var10000;
      if (!iterator$ivx.hasNext()) {
         var10000 = null;
      } else {
         Object minElem$iv = iterator$ivx.next();
         if (!iterator$ivx.hasNext()) {
            var10000 = minElem$iv;
         } else {
            double it = ((Number)minElem$iv).doubleValue();
            int var26/* $VF was: $i$a$-minByOrNull-TransitionPlannerKt$nearestTimedValue$2 */ = 0;
            double minValue$iv = Math.abs(it - target);

            do {
               Object e$iv = iterator$ivx.next();
               double itx = ((Number)e$iv).doubleValue();
               int var20/* $VF was: $i$a$-minByOrNull-TransitionPlannerKt$nearestTimedValue$2x */ = 0;
               double v$iv = Math.abs(itx - target);
               if (Double.compare(minValue$iv, v$iv) > 0) {
                  minElem$iv = e$iv;
                  minValue$iv = v$iv;
               }
            } while (iterator$ivx.hasNext());

            var10000 = minElem$iv;
         }
      }

      return (Double)var10000;
   }

   private static final Double timedValueNearOrBefore(List<Double> values, double target, double tolerance, double minimum) {
      Iterable $this$filter$iv = values;
      int $i$f$filter = 0;
      Iterable $this$filterTo$iv$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         double it = ((Number)element$iv$iv).doubleValue();
         int var16/* $VF was: $i$a$-filter-TransitionPlannerKt$timedValueNearOrBefore$1 */ = 0;
         if (Math.abs(it) <= Double.MAX_VALUE && it >= minimum && it <= target && target - it <= tolerance) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      return CollectionsKt.maxOrNull(destination$iv$iv);
   }

   private static final double alignedTransitionStart(TrackAnalysis analysis, double target, double end, boolean preferEarlier, double minimum) {
      Double var11 = TransitionPolicyKt.orZero(analysis.getBeatInterval());
      double it = var11.doubleValue();
      int var14/* $VF was: $i$a$-takeIf-TransitionPlannerKt$alignedTransitionStart$interval$1 */ = 0;
      double interval = (it > 0.0 ? var11 : null) != null
         ? it > 0.0 ? var11 : null
         : (TransitionPolicyKt.orZero(analysis.getBpm()) > 0.0 ? 60 / analysis.getBpm() : 0.0);
      double phraseTolerance = Math.max(1.0, interval * 4);
      it = Math.max(0.75, interval * 2);
      Double phrase = preferEarlier
         ? timedValueNearOrBefore(analysis.getPhraseBoundaries(), target, phraseTolerance, minimum)
         : nearestTimedValue(analysis.getPhraseBoundaries(), target, phraseTolerance, minimum);
      Double downbeat = preferEarlier
         ? timedValueNearOrBefore(analysis.getDownbeats(), target, it, minimum)
         : nearestTimedValue(analysis.getDownbeats(), target, it, minimum);
      return TransitionPolicyKt.clamp(phrase != null ? phrase : (downbeat != null ? downbeat : target), minimum, end);
   }

   public static final double latestIncomingCue(double length) {
      return Math.abs(length) <= Double.MAX_VALUE && length > 0.0 ? length * 0.25 : Double.POSITIVE_INFINITY;
   }

   public static final double incomingCuePoint(@NotNull TrackAnalysis analysis, double latest) {
      Intrinsics.checkNotNullParameter(analysis, "analysis");
      Iterable $this$firstOrNull$iv = TransitionPolicyKt.rankMixInCandidates(analysis);
      int $i$f$firstOrNull = 0;
      Iterator analyzedMixIn = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (analyzedMixIn.hasNext()) {
            Object element$iv = analyzedMixIn.next();
            RankedMixCandidate it = (RankedMixCandidate)element$iv;
            int var9/* $VF was: $i$a$-firstOrNull-TransitionPlannerKt$incomingCuePoint$1 */ = 0;
            if (!(it.getTime() <= latest)) {
               continue;
            }

            var10000 = element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      RankedMixCandidate interval = (RankedMixCandidate)var10000;
      if (interval != null) {
         RankedMixCandidate it = interval;
         int var25/* $VF was: $i$a$-let-TransitionPlannerKt$incomingCuePoint$2 */ = 0;
         return it.getTime();
      }

      Double var23 = TransitionPolicyKt.orZero(analysis.getBeatInterval());
      double it = var23.doubleValue();
      int var28/* $VF was: $i$a$-takeIf-TransitionPlannerKt$incomingCuePoint$interval$1 */ = 0;
      double intervalx = (it > 0.0 ? var23 : null) != null
         ? it > 0.0 ? var23 : null
         : (TransitionPolicyKt.orZero(analysis.getBpm()) > 0.0 ? 60 / analysis.getBpm() : 0.0);
      List downbeats = analysis.getDownbeats();
      double analyzedMixInx = analysis.getMixInTime();
      if (Math.abs(analyzedMixInx) <= Double.MAX_VALUE && analyzedMixInx > 0.0) {
         Double var10002 = nearestTimedValue$default(downbeats, analyzedMixInx, Math.max(0.5, intervalx * 2), 0.0, 8, null);
         return incomingCuePoint$within(latest, downbeats, var10002 != null ? var10002 : analyzedMixInx);
      }

      double duration = 0.0;
      Double $this$firstOrNull$ivx = TransitionPolicyKt.orZero(analysis.getIntroEndTime());
      double itx = $this$firstOrNull$ivx.doubleValue();
      int var16/* $VF was: $i$a$-takeIf-TransitionPlannerKt$incomingCuePoint$pickup$1 */ = 0;
      Double var43 = itx != 0.0 ? $this$firstOrNull$ivx : null;
      double var44;
      if ((itx != 0.0 ? $this$firstOrNull$ivx : null) != null) {
         var44 = var43;
      } else {
         Double var45 = analysis.getAudibleStartTime();
         if (var45 == null) {
            var45 = analysis.getPickupTime();
         }

         Double var34 = TransitionPolicyKt.orZero(var45);
         double itxx = var34.doubleValue();
         int var17/* $VF was: $i$a$-takeIf-TransitionPlannerKt$incomingCuePoint$pickup$2 */ = 0;
         var44 = (itxx != 0.0 ? var34 : null) != null ? itxx != 0.0 ? var34 : null : TransitionPolicyKt.orZero(analysis.getFirstBeat());
      }

      double phrases = var44;
      double pickup = Math.max(duration, phrases);
      $this$firstOrNull$ivx = TransitionPolicyKt.orZero(analysis.getDuration());
      itx = $this$firstOrNull$ivx.doubleValue();
      var16/* $VF was: $i$a$-takeIf-TransitionPlannerKt$incomingCuePoint$pickup$1 */ = 0;
      duration = (itx != 0.0 ? $this$firstOrNull$ivx : null) != null ? itx != 0.0 ? $this$firstOrNull$ivx : null : 300.0;
      if (pickup > 0.0 && pickup < duration - 10) {
         Iterable $this$firstOrNull$ivxx = downbeats;
         int $i$f$firstOrNullx = 0;

         label139: {
            for (Object element$iv : $this$firstOrNull$ivxx) {
               double itxx = ((Number)element$iv).doubleValue();
               int var19/* $VF was: $i$a$-firstOrNull-TransitionPlannerKt$incomingCuePoint$3 */ = 0;
               if (itxx >= pickup) {
                  var46 = element$iv;
                  break label139;
               }
            }

            var46 = null;
         }

         Double var30 = (Double)var46;
         if (var30 != null) {
            itx = var30.doubleValue();
            var16/* $VF was: $i$a$-takeIf-TransitionPlannerKt$incomingCuePoint$pickup$1 */ = 0;
            return incomingCuePoint$within(latest, downbeats, itx);
         }
      }

      List phrasesx = analysis.getPhraseBoundaries();
      if (phrasesx.size() > 1 && ((Number)phrasesx.get(1)).doubleValue() > 4.0) {
         return incomingCuePoint$within(latest, downbeats, ((Number)phrasesx.get(1)).doubleValue());
      } else {
         return downbeats.size() >= 8
            ? incomingCuePoint$within(latest, downbeats, TransitionPolicyKt.orZero(((Number)downbeats.get(Math.min(8, downbeats.size() - 1))).doubleValue()))
            : incomingCuePoint$within(latest, downbeats, pickup);
      }
   }

   private static final TransitionPlan capIncomingSkip(TransitionPlan plan, TrackAnalysis nextAnalysis, double nextLength) {
      double latest = latestIncomingCue(nextLength);
      if (plan.getIncomingCueTime() <= latest) {
         return plan;
      }

      Double var9 = TransitionPolicyKt.orZero(nextAnalysis.getBeatInterval());
      double it = var9.doubleValue();
      int var12/* $VF was: $i$a$-takeIf-TransitionPlannerKt$capIncomingSkip$beat$1 */ = 0;
      double beat = (it > 0.0 ? var9 : null) != null
         ? it > 0.0 ? var9 : null
         : (TransitionPolicyKt.orZero(nextAnalysis.getBpm()) > 0.0 ? 60 / nextAnalysis.getBpm() : 0.0);
      double over = plan.getIncomingCueTime() - latest;
      it = beat > 0.0 ? Math.ceil(over / (4 * beat)) * 4 * beat : over;
      double cue = Math.max(0.0, plan.getIncomingCueTime() - it);
      double moved = plan.getIncomingCueTime() - cue;
      return TransitionPlan.copy$default(
         plan,
         false,
         false,
         false,
         null,
         0.0,
         0.0,
         0.0,
         null,
         cue,
         Math.max(cue, plan.getIncomingHandoffTime() - moved),
         0.0,
         0.0,
         0.0,
         0.0,
         0.0,
         0,
         false,
         0.0,
         0.0,
         0.0,
         0.0,
         null,
         0.0,
         0.0,
         0.0,
         0.0,
         false,
         0.0,
         null,
         536870143,
         null
      );
   }

   private static final double incomingStartPoint(TrackAnalysis analysis) {
      Double[] $this$firstOrNull$iv = new Double[]{analysis.getAudibleStartTime(), analysis.getPickupTime(), analysis.getFirstBeat()};
      Iterable var8 = CollectionsKt.listOfNotNull($this$firstOrNull$iv);
      int $i$f$firstOrNull = 0;
      Iterator var3 = var8.iterator();

      Object var10000;
      while (true) {
         if (var3.hasNext()) {
            Object element$iv = var3.next();
            double it = ((Number)element$iv).doubleValue();
            int var7/* $VF was: $i$a$-firstOrNull-TransitionPlannerKt$incomingStartPoint$1 */ = 0;
            if (!(Math.abs(it) <= Double.MAX_VALUE) || !(it >= 0.0)) {
               continue;
            }

            var10000 = element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      return (Double)var10000 != null ? (Double)var10000 : 0.0;
   }

   private static final TransitionPlan phraseBarPlan(
      TrackAnalysis analysis, TrackAnalysis nextAnalysis, double length, double nextLength, int phraseBars, double mixAnchor, boolean advanced
   ) {
      double outgoingBpm = TransitionPolicyKt.orZero(analysis.getBpm());
      if (!(outgoingBpm < 40.0) && !(outgoingBpm > 220.0)) {
         Double requestedOverlap = TransitionPolicyKt.orZero(analysis.getBeatInterval());
         double it = requestedOverlap.doubleValue();
         int var18/* $VF was: $i$a$-takeIf-TransitionPlannerKt$phraseBarPlan$beatSeconds$1 */ = 0;
         double beatSeconds = (it > 0.0 ? requestedOverlap : null) != null ? it > 0.0 ? requestedOverlap : null : 60.0 / outgoingBpm;
         if (beatSeconds <= 0.0) {
            return null;
         }

         int overlapBeats = phraseBars * 4;
         double requestedOverlapx = overlapBeats * beatSeconds;
         if (!(requestedOverlapx <= 0.0) && !(requestedOverlapx > 64.0)) {
            Double var20 = TransitionPolicyKt.orZero(analysis.getContentEndTime());
            double itx = var20.doubleValue();
            int var23/* $VF was: $i$a$-takeIf-TransitionPlannerKt$phraseBarPlan$contentEnd$1 */ = 0;
            double contentEnd = (itx != 0.0 ? var20 : null) != null ? itx != 0.0 ? var20 : null : length;
            double anchor = RangesKt.coerceAtMost(Math.min(mixAnchor, contentEnd), length);
            boolean gridTrusted = TransitionPolicyKt.orZero(analysis.getBeatConfidence()) >= 0.2;
            double mixEnd = gridTrusted ? onDownbeatBefore(analysis, anchor, 4 * beatSeconds) : anchor;
            if (mixEnd <= 0.0) {
               return null;
            }

            double latestStart = mixEnd - requestedOverlapx;
            if (latestStart < 5.0) {
               return null;
            }

            double transitionStart = gridTrusted ? alignedTransitionStart(analysis, latestStart, mixEnd - 0.05, true, 5.0) : latestStart;
            double transitionEnd = transitionStart + requestedOverlapx;
            if (transitionEnd > length + 0.05) {
               return null;
            }

            double overlapSeconds = transitionEnd - transitionStart;
            if (overlapSeconds <= 0.0) {
               return null;
            }

            TransitionPolicyVerdict policy = TransitionPolicyKt.assessTransitionTier(analysis, nextAnalysis, advanced);
            boolean beatmatched = policy.getTier() == TransitionTier.BEATMATCHED;
            double nextBpm = TransitionPolicyKt.orZero(nextAnalysis.getBpm());
            double alignedIncomingBpm = TransitionPolicyKt.alignTempoOctave(outgoingBpm, nextBpm);
            boolean tempoFar = nextBpm > 0.0 && !TransitionPolicyKt.stretchReachable(outgoingBpm, nextBpm);
            double mediaRatio = nextBpm > 0.0 && !tempoFar ? roundRate(1.0 / normalizedTempoRatio(outgoingBpm, nextBpm)) : 1.0;
            double incomingPlaybackRate = incomingRateFor(mediaRatio, advanced);
            double outgoingPlaybackRate = outgoingRateFor(mediaRatio, advanced);
            double incomingBeatSeconds = alignedIncomingBpm > 0.0 ? 60.0 / alignedIncomingBpm : beatSeconds;
            double audibleStart = incomingStartPoint(nextAnalysis);
            double incomingDropTime = incomingCuePoint(nextAnalysis, latestIncomingCue(nextLength));
            double finalIncomingCueTime = audibleStart;
            double incomingHandoffTime = nextLength > 0.0
               ? RangesKt.coerceAtLeast(Math.min(incomingDropTime, nextLength - 5.0), finalIncomingCueTime)
               : incomingDropTime;
            double incomingResume = finalIncomingCueTime + overlapSeconds * incomingPlaybackRate;
            if (nextLength > 0.0 && incomingResume + 5.0 > nextLength) {
               return null;
            }

            double vocalOverlap = plannedVocalOverlap(analysis, nextAnalysis, transitionStart, transitionEnd, finalIncomingCueTime, incomingPlaybackRate);
            double bassSwapFraction = bassSwapFractionFor(
               analysis, nextAnalysis, transitionStart, finalIncomingCueTime, beatSeconds, incomingBeatSeconds, overlapSeconds, overlapBeats
            );
            boolean hasBassContent = !analysis.getLowEnergyCurve().isEmpty() || !nextAnalysis.getLowEnergyCurve().isEmpty();
            boolean var62 = beatmatched || hasBassContent;
            double var63 = beatmatched ? 0.0 : 1.0;
            FilterTransitionVariant var65 = FilterTransitionVariant.SWEEP;
            double var66 = gridTrusted ? beatSeconds : 0.0;
            TransitionStyle var68 = beatmatched ? TransitionStyle.DJ_BLEND : TransitionStyle.DJ_FILTER;
            return new TransitionPlan(
               false,
               true,
               false,
               "smart-phrase-bars",
               transitionStart,
               transitionEnd,
               overlapSeconds,
               var68,
               finalIncomingCueTime,
               incomingHandoffTime,
               incomingPlaybackRate,
               outgoingPlaybackRate,
               0.0,
               overlapSeconds,
               audibleStart,
               overlapBeats,
               var62,
               0.5,
               0.5,
               bassSwapFraction,
               var63,
               var65,
               vocalOverlap,
               outgoingBpm,
               alignedIncomingBpm,
               var66,
               false,
               0.0,
               null,
               268435461,
               null
            );
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static final List<Integer> autoPhraseBars(TrackAnalysis analysis, TrackAnalysis nextAnalysis) {
      double outgoingBpm = TransitionPolicyKt.orZero(analysis.getBpm());
      double nextBpm = TransitionPolicyKt.orZero(nextAnalysis.getBpm());
      boolean closeInTempo = outgoingBpm > 0.0 && nextBpm > 0.0 && Math.abs(normalizedTempoRatio(outgoingBpm, nextBpm) - 1.0) <= 0.03;
      boolean longFits = outgoingBpm > 0.0 && 64 * (60.0 / outgoingBpm) <= 48.0;
      PairTraits traits = new PairTraits(analysis, nextAnalysis);
      boolean calm = closeInTempo && !traits.getKeyClash() && !traits.getVocalConflict();
      List var10000;
      if (calm && longFits) {
         Integer[] var10 = new Integer[]{16, 8};
         var10000 = CollectionsKt.listOf(var10);
      } else {
         var10000 = CollectionsKt.listOf(8);
      }

      return var10000;
   }

   private static final Double averageEnergy(List<EnergySample> curve, double from, double until) {
      if (until <= from) {
         return null;
      }

      List sum = curve;
      Comparable key$iv = from;
      int fromIndex$iv = 0;
      int toIndex$iv = sum.size();
      int $i$f$binarySearchBy = 0;
      int it = CollectionsKt.binarySearch(sum, fromIndex$iv, toIndex$iv, new TransitionPlannerKt$averageEnergy$$inlined$binarySearchBy$default$1(key$iv));
      fromIndex$iv = 0;
      int index = it >= 0 ? it : -it - 1;
      double sumx = 0.0;
      fromIndex$iv = 0;

      while (index < curve.size() && ((EnergySample)curve.get(index)).getTime() < until) {
         EnergySample point = (EnergySample)curve.get(index++);
         if (Math.abs(point.getTime()) <= Double.MAX_VALUE && Math.abs(point.getEnergy()) <= Double.MAX_VALUE && point.getEnergy() >= 0.0) {
            sumx += point.getEnergy();
            fromIndex$iv++;
         }
      }

      return fromIndex$iv > 0 ? sumx / fromIndex$iv : null;
   }

   private static final Double lowEnergyReference(List<EnergySample> curve) {
      Iterable $this$map$iv = curve;
      int $i$f$map = 0;
      Iterable reference = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : reference) {
         EnergySample var9 = (EnergySample)item$iv$iv;
         Collection var12 = destination$iv$iv;
         int var10/* $VF was: $i$a$-map-TransitionPlannerKt$lowEnergyReference$energies$1 */ = 0;
         var12.add(var9.getEnergy());
      }

      $this$map$iv = (Iterable & List)destination$iv$iv;
      $i$f$map = 0;
      reference = $this$map$iv;
      destination$iv$iv = new ArrayList();
      $i$f$mapTo = 0;

      for (Object element$iv$iv : reference) {
         double it = ((Number)element$iv$iv).doubleValue();
         int var11/* $VF was: $i$a$-filter-TransitionPlannerKt$lowEnergyReference$energies$2 */ = 0;
         if (Math.abs(it) <= Double.MAX_VALUE && it >= 0.0) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List energies = CollectionsKt.sorted((Iterable & List)destination$iv$iv);
      if (energies.isEmpty()) {
         return null;
      }

      double upperDecile = ((Number)energies.get((int)(CollectionsKt.getLastIndex(energies) * 0.9))).doubleValue();
      Double var10000 = CollectionsKt.lastOrNull(energies);
      double var20 = (var10000 != null ? var10000 : 0.0) * 0.25;
      double referencex = Math.max(upperDecile, var20);
      Double var21 = referencex;
      double it = var21.doubleValue();
      int var26/* $VF was: $i$a$-takeIf-TransitionPlannerKt$lowEnergyReference$1 */ = 0;
      return it > 1.0E-9 ? var21 : null;
   }

   private static final double lowEnergyResolution(List<EnergySample> curve) {
      Iterable $this$zipWithNext$iv = curve;
      int $i$f$zipWithNext = 0;
      Iterator iterator$iv = $this$zipWithNext$iv.iterator();
      List var10000;
      if (!iterator$iv.hasNext()) {
         var10000 = CollectionsKt.emptyList();
      } else {
         List result$iv = new ArrayList();
         Object current$iv = iterator$iv.next();

         while (iterator$iv.hasNext()) {
            Object next$iv = iterator$iv.next();
            EnergySample element$iv$iv = (EnergySample)next$iv;
            EnergySample it = (EnergySample)current$iv;
            List var12 = result$iv;
            int var10/* $VF was: $i$a$-zipWithNext-TransitionPlannerKt$lowEnergyResolution$gaps$1 */ = 0;
            var12.add(element$iv$iv.getTime() - it.getTime());
            current$iv = next$iv;
         }

         var10000 = result$iv;
      }

      $this$zipWithNext$iv = var10000;
      $i$f$zipWithNext = 0;
      Iterable var15 = $this$zipWithNext$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : var15) {
         double it = ((Number)element$iv$iv).doubleValue();
         int var11/* $VF was: $i$a$-filter-TransitionPlannerKt$lowEnergyResolution$gaps$2 */ = 0;
         if (Math.abs(it) <= Double.MAX_VALUE && it > 0.0) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List gaps = CollectionsKt.sorted((Iterable & List)destination$iv$iv);
      Double var21 = CollectionsKt.getOrNull(gaps, gaps.size() / 2);
      return var21 != null ? var21 : 0.0;
   }

   private static final Double lowEnergyChange(List<EnergySample> curve, Double reference, double at, double windowSeconds) {
      if (!curve.isEmpty() && reference != null && !(windowSeconds <= 0.0)) {
         Double var10000 = averageEnergy(curve, at - windowSeconds, at);
         if (var10000 != null) {
            double before = var10000;
            var10000 = averageEnergy(curve, at, at + windowSeconds);
            if (var10000 != null) {
               double after = var10000;
               return RangesKt.coerceIn(after / reference, 0.0, 1.5) - RangesKt.coerceIn(before / reference, 0.0, 1.5);
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static final double bassSwapFractionFor(
      TrackAnalysis analysis,
      TrackAnalysis nextAnalysis,
      double transitionStart,
      double incomingCueTime,
      double outgoingBeatSeconds,
      double incomingBeatSeconds,
      double overlapSeconds,
      int overlapBeats
   ) {
      if (overlapSeconds <= 0.0) {
         return 0.7;
      }

      double latestFraction = RangesKt.coerceIn(Math.min(0.85, 6.0 / overlapSeconds), 0.0, 1.0);
      double prior = Math.min(0.7, latestFraction);
      if (overlapBeats < 2) {
         return prior;
      }

      double earliestFraction = Math.min(0.5, latestFraction);
      int earliestBeat = RangesKt.coerceIn((int)Math.ceil(earliestFraction * overlapBeats - 1.0E-9), 1, overlapBeats - 1);
      int latestBeat = RangesKt.coerceIn((int)Math.floor(latestFraction * overlapBeats + 1.0E-9), earliestBeat, overlapBeats - 1);
      List candidates = CollectionsKt.toList(new IntRange(earliestBeat, latestBeat));
      Iterable var10000 = candidates;
      Comparator incomingReference = new TransitionPlannerKt$bassSwapFractionFor$$inlined$compareBy$1(overlapBeats, prior);
      Integer var58 = CollectionsKt.minWithOrNull(var10000, new TransitionPlannerKt$bassSwapFractionFor$$inlined$thenBy$1<>(incomingReference));
      if (var58 == null) {
         return prior;
      }

      int fallbackBeat = var58;
      Double outgoingReference = lowEnergyReference(analysis.getLowEnergyCurve());
      Double var51 = lowEnergyReference(nextAnalysis.getLowEnergyCurve());
      double outgoingWindow = Math.max(outgoingBeatSeconds, lowEnergyResolution(analysis.getLowEnergyCurve()) * 1.1);
      double incomingWindow = Math.max(incomingBeatSeconds, lowEnergyResolution(nextAnalysis.getLowEnergyCurve()) * 1.1);
      Iterable chosenBeat = candidates;
      boolean $i$f$mapNotNull = false;
      Iterable $this$mapNotNullTo$iv$iv = chosenBeat;
      var it = new ArrayList();
      int var34/* $VF was: $i$a$-takeIf-TransitionPlannerKt$bassSwapFractionFor$chosenBeat$1 */ = 0;
      Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
      boolean $i$f$forEach = false;

      @Metadata(
         mv = {2, 3, 0},
         k = 1,
         xi = 48,
         d1 = "\u0000'\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\"\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016",
         d2 = {
               "com/music/bitchord/playback/smart/TransitionPlannerKt$bassSwapFractionFor$BassCandidate",
               "",
               "beat",
               "",
               "score",
               "",
               "<init>",
               "(ID)V",
               "getBeat",
               "()I",
               "getScore",
               "()D",
               "component1",
               "component2",
               "copy",
               "(ID)Lcom/music/bitchord/playback/smart/TransitionPlannerKt$bassSwapFractionFor$BassCandidate;",
               "equals",
               "",
               "other",
               "hashCode",
               "toString",
               "",
               "shared"
         }
      )
      final class BassCandidate {
         private final int beat;
         private final double score;

         public BassCandidate(int beat, double score) {
            this.beat = beat;
            this.score = score;
         }

         public final int getBeat() {
            return this.beat;
         }

         public final double getScore() {
            return this.score;
         }

         public final int component1() {
            return this.beat;
         }

         public final double component2() {
            return this.score;
         }

         public final BassCandidate copy(int beat, double score) {
            return new BassCandidate(beat, score);
         }

         @Override
         public String toString() {
            return "BassCandidate(beat=" + this.beat + ", score=" + this.score + ")";
         }

         @Override
         public int hashCode() {
            int result = Integer.hashCode(this.beat);
            return result * 31 + Double.hashCode(this.score);
         }

         @Override
         public boolean equals(Object other) {
            if (this == other) {
               return true;
            } else if (!(other instanceof BassCandidate var2)) {
               return false;
            } else {
               return this.beat != var2.beat ? false : Double.compare(this.score, var2.score) == 0;
            }
         }
      }

      for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
         Object element$iv$iv = element$iv$iv$iv;
         int var40/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
         int beat = ((Number)element$iv$iv).intValue();
         int var42/* $VF was: $i$a$-mapNotNull-TransitionPlannerKt$bassSwapFractionFor$strongest$1 */ = 0;
         double outgoingAt = transitionStart + beat * outgoingBeatSeconds;
         double incomingAt = incomingCueTime + beat * incomingBeatSeconds;
         Double incomingChange = lowEnergyChange(nextAnalysis.getLowEnergyCurve(), var51, incomingAt, incomingWindow);
         Double outgoingChange = lowEnergyChange(analysis.getLowEnergyCurve(), outgoingReference, outgoingAt, outgoingWindow);
         BassCandidate var59 = incomingChange == null && outgoingChange == null
            ? null
            : new BassCandidate(beat, (incomingChange != null ? incomingChange : 0.0) - (outgoingChange != null ? outgoingChange : 0.0));
         if (var59 != null) {
            Object it$iv$iv = var59;
            int var50/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
            it.add(it$iv$iv);
         }
      }

      label57: {
         var10000 = it;
         Comparator var52 = new TransitionPlannerKt$bassSwapFractionFor$$inlined$compareBy$2();
         Comparator var53 = new TransitionPlannerKt$bassSwapFractionFor$$inlined$thenBy$2(var52);
         BassCandidate strongest = CollectionsKt.maxWithOrNull(
            var10000, new TransitionPlannerKt$bassSwapFractionFor$$inlined$thenBy$3<>(var53, overlapBeats, prior)
         );
         if (strongest != null) {
            BassCandidate var55 = strongest;
            BassCandidate itx = var55;
            var34/* $VF was: $i$a$-takeIf-TransitionPlannerKt$bassSwapFractionFor$chosenBeat$1 */ = 0;
            BassCandidate var61 = itx.getScore() >= 0.25 ? var55 : null;
            if (var61 != null) {
               var62 = var61.getBeat();
               break label57;
            }
         }

         var62 = fallbackBeat;
      }

      int chosenBeatx = var62;
      return (double)chosenBeatx / overlapBeats;
   }

   private static final double plannedVocalOverlap(
      TrackAnalysis analysis, TrackAnalysis nextAnalysis, double transitionStart, double transitionEnd, double incomingCueTime, double incomingPlaybackRate
   ) {
      double outgoingSpan = transitionEnd - transitionStart;
      if (!(outgoingSpan <= 0.0) && Math.abs(outgoingSpan) <= Double.MAX_VALUE) {
         Double var14 = incomingPlaybackRate;
         double it = var14.doubleValue();
         int var17/* $VF was: $i$a$-takeIf-TransitionPlannerKt$plannedVocalOverlap$rate$1 */ = 0;
         Double var10000 = Math.abs(it) <= Double.MAX_VALUE && it > 0.0 ? var14 : null;
         double rate = var10000 != null ? var10000 : 1.0;
         var10000 = TransitionPolicyKt.simultaneousVocalFraction(analysis, nextAnalysis, transitionStart, transitionEnd, incomingCueTime, rate);
         return var10000 != null ? var10000 : 0.0;
      } else {
         return 0.0;
      }
   }

   private static final Double nearestAtOrBefore(List<Double> values, double target) {
      Iterable $this$filter$iv = values;
      int $i$f$filter = 0;
      Iterable $this$filterTo$iv$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         double it = ((Number)element$iv$iv).doubleValue();
         int var12/* $VF was: $i$a$-filter-TransitionPlannerKt$nearestAtOrBefore$1 */ = 0;
         if (Math.abs(it) <= Double.MAX_VALUE && it >= 0.0 && it <= target) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      return CollectionsKt.maxOrNull(destination$iv$iv);
   }

   @Nullable
   public static final Double incomingMixInPoint(@NotNull TrackAnalysis analysis, double latest) {
      Intrinsics.checkNotNullParameter(analysis, "analysis");
      Double var6 = TransitionPolicyKt.orZero(analysis.getBeatInterval());
      double it = var6.doubleValue();
      int var9/* $VF was: $i$a$-takeIf-TransitionPlannerKt$incomingMixInPoint$beatSeconds$1 */ = 0;
      double beatSeconds = (it > 0.0 ? var6 : null) != null
         ? it > 0.0 ? var6 : null
         : (TransitionPolicyKt.orZero(analysis.getBpm()) > 0.0 ? 60 / analysis.getBpm() : 0.0);
      double tolerance = Math.max(0.5, beatSeconds * 2);
      Double[] $this$firstOrNull$iv = new Double[2];
      Iterable itx = TransitionPolicyKt.rankMixInCandidates(analysis);
      byte var19 = 0;
      Double[] var18 = $this$firstOrNull$iv;
      int $i$f$firstOrNull = 0;
      Iterator var14 = itx.iterator();

      Object var10000;
      while (true) {
         if (var14.hasNext()) {
            Object element$iv = var14.next();
            RankedMixCandidate itxx = (RankedMixCandidate)element$iv;
            int var17/* $VF was: $i$a$-firstOrNull-TransitionPlannerKt$incomingMixInPoint$target$1 */ = 0;
            if (!(itxx.getTime() <= latest)) {
               continue;
            }

            var10000 = (Double)element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      Object var20 = var10000;
      var18[var19] = (RankedMixCandidate)var20 != null ? ((RankedMixCandidate)var20).getTime() : null;
      $this$firstOrNull$iv[1] = analysis.getMixInTime();
      Iterable var22 = CollectionsKt.listOfNotNull($this$firstOrNull$iv);
      int $i$f$firstOrNullx = 0;
      Iterator var24 = var22.iterator();

      while (true) {
         if (var24.hasNext()) {
            Object element$iv = var24.next();
            double itxx = ((Number)element$iv).doubleValue();
            int var29/* $VF was: $i$a$-firstOrNull-TransitionPlannerKt$incomingMixInPoint$target$2 */ = 0;
            if (!(Math.abs(itxx) <= Double.MAX_VALUE) || !(itxx > 0.0) || !(itxx <= latest)) {
               continue;
            }

            var10000 = element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      var10000 = (Double)var10000;
      if ((Double)var10000 == null) {
         return null;
      }

      it = var10000;
      var10000 = TransitionPolicyKt.nearestValue(analysis.getDownbeats(), it, tolerance);
      if (var10000 != null) {
         Double var23 = var10000;
         double itxx = var23.doubleValue();
         int var28/* $VF was: $i$a$-takeIf-TransitionPlannerKt$incomingMixInPoint$1 */ = 0;
         var10000 = itxx <= latest ? var23 : null;
         if ((itxx <= latest ? var23 : null) != null) {
            return var10000;
         }
      }

      return it;
   }

   public static final double incomingAudibleStart(@NotNull TrackAnalysis analysis) {
      Intrinsics.checkNotNullParameter(analysis, "analysis");
      return TransitionPolicyKt.audibleStartOf(analysis);
   }

   @NotNull
   public static final WsolaPlanResult planWsolaTransition(
      @NotNull TrackAnalysis analysis, @NotNull TrackAnalysis nextAnalysis, double duration, double nextDuration, boolean advanced
   ) {
      Intrinsics.checkNotNullParameter(analysis, "analysis");
      Intrinsics.checkNotNullParameter(nextAnalysis, "nextAnalysis");
      TransitionPolicyVerdict policy = TransitionPolicyKt.assessTransitionTier(analysis, nextAnalysis, advanced);
      if (policy.getTier() != TransitionTier.BEATMATCHED) {
         WsolaPlanResult.Refused var66 = new WsolaPlanResult.Refused;
         String var10002 = CollectionsKt.firstOrNull(policy.getReasons());
         if (var10002 == null) {
            var10002 = "policy";
         }

         var66./* $VF: Unable to resugar constructor */<init>(var10002);
         return var66;
      } else {
         double outgoingBpm = TransitionPolicyKt.orZero(analysis.getBpm());
         double incomingBpm = TransitionPolicyKt.alignTempoOctave(outgoingBpm, TransitionPolicyKt.orZero(nextAnalysis.getBpm()));
         double stretchRatio = outgoingBpm / incomingBpm;
         double outgoingLength = Math.max(TransitionPolicyKt.orZero(duration), TransitionPolicyKt.orZero(analysis.getDuration()));
         double incomingLength = Math.max(TransitionPolicyKt.orZero(nextDuration), TransitionPolicyKt.orZero(nextAnalysis.getDuration()));
         if (!(outgoingLength <= 0.0) && !(incomingLength <= 0.0)) {
            double incomingBeatSeconds = 60 / incomingBpm;
            double outgoingBeatSeconds = 60 / outgoingBpm;
            Double incomingDropTime = incomingMixInPoint(nextAnalysis, latestIncomingCue(incomingLength));
            if (incomingDropTime != null && Math.abs(incomingDropTime) <= Double.MAX_VALUE && !(incomingDropTime < 0.0)) {
               Double var26 = TransitionPolicyKt.orZero(analysis.getContentEndTime());
               double it = var26.doubleValue();
               int var29/* $VF was: $i$a$-takeIf-TransitionPlannerKt$planWsolaTransition$storedContentEnd$1 */ = 0;
               double storedContentEnd = (it != 0.0 ? var26 : null) != null ? it != 0.0 ? var26 : null : outgoingLength;
               Double unshiftedOverlapEnd = TransitionPolicyKt.audibleTailEnd(analysis, storedContentEnd);
               double itx = unshiftedOverlapEnd.doubleValue();
               int var31/* $VF was: $i$a$-takeIf-TransitionPlannerKt$planWsolaTransition$contentEnd$1 */ = 0;
               double contentEnd = (itx >= 5.0 ? unshiftedOverlapEnd : null) != null ? itx >= 5.0 ? unshiftedOverlapEnd : null : storedContentEnd;
               MixOutAnchor mixOutAnchor = TransitionPolicyKt.resolveMixOutAnchor(analysis, contentEnd, outgoingLength);
               double unshiftedOverlapEndx = Math.min(outgoingLength, mixOutAnchor.getTime());
               double outgoingArrangementOverlap = Intrinsics.areEqual(mixOutAnchor.getType(), "content_end") ? Math.min(8 * outgoingBeatSeconds, 12.0) : 0.0;
               double overlapEndTarget = Math.max(5.0, unshiftedOverlapEndx - outgoingArrangementOverlap);
               double audibleStart = incomingAudibleStart(nextAnalysis);
               double availableFadeBeats = Math.max(0.0, incomingDropTime - audibleStart) / incomingBeatSeconds;
               int cappedByOverlap = (int)Math.floor(Math.floor(16.0 / incomingBeatSeconds) / 4) * 4;
               if (cappedByOverlap < 4) {
                  return new WsolaPlanResult.Refused("overlap-too-long");
               }

               int fadeBeats = Math.min(16, Math.min(cappedByOverlap, (int)Math.floor(availableFadeBeats / 4) * 4));
               if (fadeBeats < 4) {
                  fadeBeats = 4;
               }

               boolean fadeVocalClash;
               for (fadeVocalClash = planWsolaTransition$clashOver(
                     overlapEndTarget, outgoingBeatSeconds, audibleStart, incomingDropTime, incomingBeatSeconds, analysis, nextAnalysis, fadeBeats
                  );
                  fadeVocalClash && fadeBeats > 4;
                  fadeVocalClash = planWsolaTransition$clashOver(
                     overlapEndTarget, outgoingBeatSeconds, audibleStart, incomingDropTime, incomingBeatSeconds, analysis, nextAnalysis, fadeBeats
                  )
               ) {
                  fadeBeats -= 4;
               }

               int coverableBeats = (int)Math.floor(Math.max(0.0, incomingDropTime - audibleStart) / incomingBeatSeconds);
               int overlapBeats = Math.min(fadeBeats, coverableBeats);
               if (overlapBeats < 1) {
                  return new WsolaPlanResult.Refused("incoming-no-intro");
               }

               double outgoingOverlapSeconds = overlapBeats * outgoingBeatSeconds;
               double overlapSeconds = overlapBeats * incomingBeatSeconds;
               double requestedIncomingHandoff = incomingDropTime + 8 * incomingBeatSeconds;
               double maxIncomingHandoff = incomingLength - 5.0;
               if (maxIncomingHandoff < incomingDropTime) {
                  return new WsolaPlanResult.Refused("incoming-too-short");
               }

               double incomingHandoffTime = Math.min(requestedIncomingHandoff, maxIncomingHandoff);
               double incomingCueTime = incomingHandoffTime - overlapSeconds;
               if (incomingCueTime < audibleStart - 0.05) {
                  return new WsolaPlanResult.Refused("incoming-no-runway");
               }

               double startTarget = overlapEndTarget - outgoingOverlapSeconds;
               Double var10000 = nearestAtOrBefore(analysis.getDownbeats(), startTarget);
               double transitionStart = var10000 != null ? var10000 : startTarget;
               if (transitionStart < 5.0) {
                  return new WsolaPlanResult.Refused("outgoing-too-short");
               }

               double transitionEnd = transitionStart + outgoingOverlapSeconds;
               if (transitionEnd > outgoingLength + 0.05) {
                  return new WsolaPlanResult.Refused("outgoing-overlap-overruns");
               }

               double incomingResumeTime = incomingCueTime + overlapSeconds;
               return incomingResumeTime + 5.0 > incomingLength
                  ? new WsolaPlanResult.Refused("incoming-too-short")
                  : new WsolaPlanResult.Planned(
                     policy.getTier(),
                     policy.getBeatConfidence(),
                     mixOutAnchor.getType(),
                     fadeVocalClash,
                     transitionStart,
                     transitionEnd,
                     overlapSeconds,
                     overlapBeats,
                     overlapBeats,
                     0.5,
                     0.5,
                     bassSwapFractionFor(
                        analysis, nextAnalysis, transitionStart, incomingCueTime, outgoingBeatSeconds, incomingBeatSeconds, overlapSeconds, overlapBeats
                     ),
                     1.0,
                     outgoingBpm,
                     incomingBpm,
                     stretchRatio,
                     incomingCueTime,
                     incomingDropTime,
                     incomingHandoffTime,
                     incomingResumeTime
                  );
            } else {
               return new WsolaPlanResult.Refused("incoming-mix-in");
            }
         } else {
            return new WsolaPlanResult.Refused("missing-duration");
         }
      }
   }

   private static final TransitionPlan phraseSwitch(TrackAnalysis analysis, TrackAnalysis nextAnalysis, double length, double nextLength, boolean advanced) {
      if (!harmonicallyCompatible(trustedKey(analysis), trustedKey(nextAnalysis))) {
         return null;
      }

      WsolaPlanResult var9 = planWsolaTransition(analysis, nextAnalysis, length, nextLength, advanced);
      WsolaPlanResult.Planned var10000 = var9 instanceof WsolaPlanResult.Planned ? (WsolaPlanResult.Planned)var9 : null;
      if ((var9 instanceof WsolaPlanResult.Planned ? (WsolaPlanResult.Planned)var9 : null) == null) {
         return null;
      }

      WsolaPlanResult.Planned planned = var10000;
      double overlap = planned.getStretchRatio();
      if (0.9 <= overlap ? !(overlap <= 1.25) : true) {
         return null;
      }

      overlap = planned.getTransitionEnd() - planned.getTransitionStart();
      double renderedIncomingRate = incomingRateFor(planned.getStretchRatio(), advanced);
      double var12 = planned.getTransitionStart();
      double var14 = planned.getTransitionEnd();
      double var16 = planned.getIncomingCueTime();
      double var18 = planned.getIncomingHandoffTime();
      double var20 = outgoingRateFor(planned.getStretchRatio(), advanced);
      double var22 = incomingAudibleStart(nextAnalysis);
      int var24 = planned.getBeats();
      double var25 = planned.getHandoffFraction();
      double var27 = planned.getBedPosition();
      double var29 = planned.getBassSwapFraction();
      double var31 = plannedVocalOverlap(
         analysis, nextAnalysis, planned.getTransitionStart(), planned.getTransitionEnd(), planned.getIncomingCueTime(), renderedIncomingRate
      );
      double var33 = planned.getOutgoingBpm();
      double var35 = planned.getIncomingBpm();
      double var37 = 60 / planned.getOutgoingBpm();
      TransitionStyle var39 = TransitionStyle.DJ_BLEND;
      return new TransitionPlan(
         false,
         true,
         false,
         null,
         var12,
         var14,
         overlap,
         var39,
         var16,
         var18,
         renderedIncomingRate,
         var20,
         0.0,
         overlap,
         var22,
         var24,
         true,
         var25,
         var27,
         var29,
         0.0,
         null,
         var31,
         var33,
         var35,
         var37,
         false,
         0.0,
         null,
         404750349,
         null
      );
   }

   private static final double incomingRateFor(double mediaRatio, boolean advanced) {
      return roundRate(TransitionPolicyKt.clamp(mediaRatio, 0.9, 1.25));
   }

   private static final double outgoingRateFor(double mediaRatio, boolean advanced) {
      return 1.0;
   }

   private static final double roundRate(double rate) {
      return MathKt.roundToInt(rate * 10000) / 10000.0;
   }

   private static final double meanEnergy(List<EnergySample> curve) {
      double sum = 0.0;
      int count = 0;

      for (EnergySample point : curve) {
         if (Math.abs(point.getEnergy()) <= Double.MAX_VALUE && point.getEnergy() >= 0.0) {
            sum += point.getEnergy();
            count++;
         }
      }

      return count > 0 ? sum / count : 0.0;
   }

   private static final double energyScale(TrackAnalysis analysis, TrackAnalysis nextAnalysis, PairTraits traits, double exitAt, double beatSeconds) {
      if (!(beatSeconds <= 0.0) && !(traits.getOutgoingMeanEnergy() <= 0.0) && !(traits.getIncomingMeanEnergy() <= 0.0)) {
         double window = 8 * beatSeconds;
         double entry = incomingStartPoint(nextAnalysis);
         Double var10000 = averageEnergy(analysis.getEnergyCurve(), exitAt - window, exitAt);
         if (var10000 != null) {
            double out = var10000;
            var10000 = averageEnergy(nextAnalysis.getEnergyCurve(), entry, entry + window);
            if (var10000 == null) {
               return 1.0;
            }

            double into = var10000;
            double outLevel = out / traits.getOutgoingMeanEnergy();
            double inLevel = into / traits.getIncomingMeanEnergy();
            return outLevel < 0.7 && inLevel < 0.7 ? 2.0 : 1.0;
         } else {
            return 1.0;
         }
      } else {
         return 1.0;
      }
   }

   private static final double wholeBars(double seconds, double beatSeconds, double maximum) {
      if (beatSeconds <= 0.0) {
         return seconds;
      }

      double bar = 4 * beatSeconds;
      double bars = Math.rint(seconds / bar);
      if (bars * bar > maximum + 1.0E-6) {
         bars = Math.floor(maximum / bar + 1.0E-6);
      }

      return bars >= 1.0 ? bars * bar : seconds;
   }

   private static final double onDownbeatBefore(TrackAnalysis analysis, double time, double tolerance) {
      Double var10000 = timedValueNearOrBefore$default(analysis.getDownbeats(), time, tolerance, 0.0, 8, null);
      return var10000 != null ? var10000 : time;
   }

   private static final Overlap adaptiveOverlap(
      TrackAnalysis analysis, TrackAnalysis nextAnalysis, PairTraits traits, double energy, FilterTransitionVariant filterVariant
   ) {
      double currentBpm = TransitionPolicyKt.orZero(analysis.getBpm());
      double nextBpm = TransitionPolicyKt.orZero(nextAnalysis.getBpm());
      if (!(currentBpm <= 0.0) && !(nextBpm <= 0.0)) {
         double ratio = normalizedTempoRatio(currentBpm, nextBpm);
         int var10000;
         if (traits == null) {
            Integer distance = keyDistance(trustedKey(analysis), trustedKey(nextAnalysis));
            boolean vocalConflict = analysis.getVocalProbability() >= 0.62 && nextAnalysis.getVocalProbability() >= 0.62;
            var10000 = vocalConflict || !(Math.abs(1 - ratio) > 0.07) && (distance == null || distance <= 4) ? 8 : 16;
         } else {
            if (traits.getTempoFar()) {
               switch (filterVariant) {
                  case SWEEP:
                     var10000 = 12;
                     break;
                  case BASS_HANDOFF:
                  case ECHO_RIDE:
                     var10000 = 8;
                     break;
                  default:
                     throw new NoWhenBranchMatchedException();
               }
            } else {
               var10000 = !traits.getKeyClash() && !traits.getVocalConflict() ? 32 : 8;
            }

            int base = var10000;
            var10000 = RangesKt.coerceIn(MathKt.roundToInt(base * energy), 4, 48);
         }

         int transitionBeats = var10000;
         double beatSeconds = 60 / currentBpm;
         double minimumOverlap = currentBpm >= 140.0 ? 6.0 : 4.0;
         double maximumOverlap = traits != null && energy > 1.0 ? 32.0 : 16.0;
         double overlap = TransitionPolicyKt.clamp(transitionBeats * beatSeconds, minimumOverlap, maximumOverlap);
         Overlap var26 = new Overlap;
         double var10002 = traits != null ? wholeBars(overlap, beatSeconds, maximumOverlap) : overlap;
         double var10004;
         if (traits != null) {
            var10004 = traits.getTempoFar() ? 1.0 : roundRate(1 / ratio);
         } else {
            double var21 = 1 / ratio;
            var10004 = (0.9 <= var21 ? var21 <= 1.25 : false) ? roundRate(1 / ratio) : 1.0;
         }

         var26./* $VF: Unable to resugar constructor */<init>(var10002, transitionBeats, var10004);
         return var26;
      } else {
         return new Overlap(8.0, 0, 1.0);
      }
   }

   public static final double echoTailSeconds(double echoSeconds) {
      return echoSeconds * 5;
   }

   private static final TransitionPlan standardTransition(double length, double playbackTime, double fadeSeconds, double minFadeSeconds, String reason) {
      double fade = TransitionPolicyKt.clamp(fadeSeconds, minFadeSeconds, 12.0);
      double transitionStart = Math.max(0.0, length - fade);
      boolean started = playbackTime >= transitionStart;
      TransitionStyle var14 = TransitionStyle.EQUAL_POWER;
      String var15 = started ? reason : "before-" + reason + "-window";
      return new TransitionPlan(
         started,
         true,
         false,
         var15,
         transitionStart,
         length,
         fade,
         var14,
         0.0,
         0.0,
         0.0,
         0.0,
         0.0,
         0.0,
         0.0,
         0,
         false,
         0.0,
         0.0,
         0.0,
         0.0,
         null,
         0.0,
         0.0,
         0.0,
         0.0,
         false,
         0.0,
         null,
         536870660,
         null
      );
   }

   private static final boolean analysisReadyForTrack(TrackAnalysis analysis, TransitionTrackInfo track) {
      if (StringsKt.isBlank(analysis.getStatus())) {
         return true;
      }

      if (!Intrinsics.areEqual(analysis.getStatus(), "ready")) {
         return false;
      }

      if (!StringsKt.isBlank(analysis.getTrackId())) {
         CharSequence var2 = track != null ? track.getId() : null;
         if (var2 != null && !StringsKt.isBlank(var2) && !Intrinsics.areEqual(analysis.getTrackId(), track.getId())) {
            return false;
         }
      }

      return true;
   }

   @NotNull
   public static final TransitionPlan planTransition(
      @NotNull TrackAnalysis analysis,
      @NotNull TrackAnalysis nextAnalysis,
      @Nullable TransitionTrackInfo currentTrack,
      @Nullable TransitionTrackInfo nextTrack,
      double currentTime,
      double duration,
      double fadeSeconds,
      double minFadeSeconds,
      @NotNull CrossfadeMode mode,
      boolean albumSequential,
      boolean advanced,
      int phraseBars
   ) {
      Intrinsics.checkNotNullParameter(analysis, "analysis");
      Intrinsics.checkNotNullParameter(nextAnalysis, "nextAnalysis");
      Intrinsics.checkNotNullParameter(mode, "mode");
      TransitionPlan plan = planTransitionInner(
         analysis, nextAnalysis, currentTrack, nextTrack, currentTime, duration, fadeSeconds, minFadeSeconds, mode, albumSequential, advanced, phraseBars
      );
      return settleIncomingCue(plan);
   }

   private static final TransitionPlan settleIncomingCue(TransitionPlan plan) {
      return !plan.getBlocked() && !(plan.getIncomingCueTime() <= 30.0)
         ? TransitionPlan.copy$default(
            plan,
            false,
            false,
            false,
            null,
            0.0,
            0.0,
            0.0,
            null,
            30.0,
            0.0,
            0.0,
            0.0,
            0.0,
            0.0,
            0.0,
            0,
            false,
            0.0,
            0.0,
            0.0,
            0.0,
            null,
            0.0,
            0.0,
            0.0,
            0.0,
            false,
            0.0,
            null,
            536870655,
            null
         )
         : plan;
   }

   private static final TransitionPlan planTransitionInner(
      TrackAnalysis analysis,
      TrackAnalysis nextAnalysis,
      TransitionTrackInfo currentTrack,
      TransitionTrackInfo nextTrack,
      double currentTime,
      double duration,
      double fadeSeconds,
      double minFadeSeconds,
      CrossfadeMode mode,
      boolean albumSequential,
      boolean advanced,
      int phraseBars
   ) {
      double length = Math.max(TransitionPolicyKt.orZero(duration), trackDurationSeconds(currentTrack));
      double playbackTime = Math.max(0.0, TransitionPolicyKt.orZero(currentTime));
      if (length <= 0.0) {
         return blocked$default("no-duration", 0.0, 0.0, 6, null);
      }

      double standardFade = TransitionPolicyKt.clamp(fadeSeconds, minFadeSeconds, 12.0);
      if (mode != CrossfadeMode.SMART) {
         return standardTransition$default(length, playbackTime, standardFade, minFadeSeconds, null, 16, null);
      }

      if (length < 45.0) {
         return blocked("short-duration-guard", length, length);
      }

      Double var25 = TransitionPolicyKt.orZero(analysis.getContentEndTime());
      double it = var25.doubleValue();
      int var28/* $VF was: $i$a$-takeIf-TransitionPlannerKt$planTransitionInner$storedContentEnd$1 */ = 0;
      double storedContentEnd = (it != 0.0 ? var25 : null) != null ? it != 0.0 ? var25 : null : length;
      Double var27 = TransitionPolicyKt.audibleTailEnd(analysis, storedContentEnd);
      double itx = var27.doubleValue();
      int var30/* $VF was: $i$a$-takeIf-TransitionPlannerKt$planTransitionInner$analyzedContentEnd$1 */ = 0;
      double analyzedContentEnd = (itx >= 5.0 ? var27 : null) != null ? itx >= 5.0 ? var27 : null : storedContentEnd;
      it = analyzedContentEnd > 0.0 && analyzedContentEnd <= length ? analyzedContentEnd : length;
      List rankedMixOuts = TransitionPolicyKt.rankMixOutCandidates(analysis, it, length);
      RankedMixCandidate var55 = CollectionsKt.firstOrNull(rankedMixOuts);
      MixOutAnchor var10000;
      if (var55 != null) {
         RankedMixCandidate itxx = var55;
         int var34/* $VF was: $i$a$-let-TransitionPlannerKt$planTransitionInner$mixOutAnchor$1 */ = 0;
         var10000 = new MixOutAnchor(itxx.getTime(), itxx.getType(), itxx.getDiscardedMusicSeconds());
      } else {
         var10000 = new MixOutAnchor(it, "content_end", 0.0);
      }

      MixOutAnchor mixOutAnchor = var10000;
      boolean hasInteriorMixOut = mixOutAnchor.getTime() < it - 1;
      if (albumSequential && sameAlbum(currentTrack, nextTrack) && !hasInteriorMixOut) {
         double transitionStart = Math.max(0.0, length - 0.45);
         boolean started = playbackTime >= transitionStart;
         TransitionStyle var60 = TransitionStyle.GAPLESS;
         String var61 = started ? "same-album-gapless" : "before-gapless-window";
         return new TransitionPlan(
            started,
            true,
            false,
            var61,
            transitionStart,
            length,
            0.12,
            var60,
            0.0,
            0.0,
            0.0,
            0.0,
            0.0,
            0.0,
            0.0,
            0,
            false,
            0.0,
            0.0,
            0.0,
            0.0,
            null,
            0.0,
            0.0,
            0.0,
            0.0,
            false,
            0.0,
            null,
            536870660,
            null
         );
      }

      if (isSpokenOrLive(currentTrack) || isSpokenOrLive(nextTrack)) {
         return blocked$default("blocked-speech-or-live", 0.0, 0.0, 6, null);
      }

      if (analysisReadyForTrack(analysis, currentTrack) && analysisReadyForTrack(nextAnalysis, nextTrack)) {
         double preferredMixAnchor = Math.min(length, mixOutAnchor.getTime());
         double mixAnchor = playbackTime >= preferredMixAnchor - 0.05 && preferredMixAnchor < it - 1 ? it : preferredMixAnchor;
         TransitionPolicyVerdict policy = TransitionPolicyKt.assessTransitionTier(analysis, nextAnalysis, advanced);
         if (policy.getTier() == TransitionTier.PLAIN_CROSSFADE) {
            double transitionStart = Math.max(0.0, mixAnchor - standardFade);
            boolean started = playbackTime >= transitionStart;
            double var69 = mixAnchor - transitionStart;
            TransitionStyle var79 = TransitionStyle.EQUAL_POWER;
            double var87 = incomingStartPoint(nextAnalysis);
            List var98 = policy.getReasons();
            String var103 = started ? "smart-plain-crossfade" : "before-plain-crossfade-window";
            return new TransitionPlan(
               started,
               true,
               false,
               var103,
               transitionStart,
               mixAnchor,
               var69,
               var79,
               var87,
               0.0,
               0.0,
               0.0,
               0.0,
               0.0,
               0.0,
               0,
               false,
               0.0,
               0.0,
               0.0,
               0.0,
               null,
               0.0,
               0.0,
               0.0,
               0.0,
               false,
               0.0,
               var98,
               268434948,
               null
            );
         }

         double nextLength = Math.max(TransitionPolicyKt.orZero(nextAnalysis.getDuration()), trackDurationSeconds(nextTrack));
         if (isUnmixablePair(analysis, nextAnalysis)) {
            double transitionStart = Math.max(0.0, mixAnchor - standardFade);
            double incomingCueTime = incomingStartPoint(nextAnalysis);
            boolean started = playbackTime >= transitionStart;
            double var93 = mixAnchor - transitionStart;
            TransitionStyle var102 = TransitionStyle.EQUAL_POWER;
            double var105 = plannedVocalOverlap(analysis, nextAnalysis, transitionStart, mixAnchor, incomingCueTime, 1.0);
            List var108 = CollectionsKt.plus(policy.getReasons(), "unmixable-pair");
            String var109 = started ? "smart-unmixable-crossfade" : "before-unmixable-crossfade";
            return new TransitionPlan(
               started,
               true,
               false,
               var109,
               transitionStart,
               mixAnchor,
               var93,
               var102,
               incomingCueTime,
               incomingCueTime,
               0.0,
               0.0,
               0.0,
               0.0,
               0.0,
               0,
               false,
               0.0,
               0.0,
               0.0,
               0.0,
               null,
               var105,
               0.0,
               0.0,
               0.0,
               false,
               0.0,
               var108,
               264240132,
               null
            );
         }

         switch (phraseBars) {
            case 8:
            case 16:
               TransitionPlan traits = phraseBarPlan(analysis, nextAnalysis, length, nextLength, phraseBars, mixAnchor, advanced);
               if (traits != null) {
                  TransitionPlan plan = traits;
                  int var41/* $VF was: $i$a$-let-TransitionPlannerKt$planTransitionInner$1 */ = 0;
                  if (playbackTime < plan.getTransitionEnd()) {
                     boolean started = playbackTime >= plan.getTransitionStart();
                     List $i$f$minByOrNull = policy.getReasons();
                     String itxx = started ? "smart-phrase-" + phraseBars + "-bar" : "before-phrase-" + phraseBars + "-bar";
                     return capIncomingSkip(
                        TransitionPlan.copy$default(
                           plan,
                           started,
                           false,
                           false,
                           itxx,
                           0.0,
                           0.0,
                           0.0,
                           null,
                           0.0,
                           0.0,
                           0.0,
                           0.0,
                           0.0,
                           0.0,
                           0.0,
                           0,
                           false,
                           0.0,
                           0.0,
                           0.0,
                           0.0,
                           null,
                           0.0,
                           0.0,
                           0.0,
                           0.0,
                           false,
                           0.0,
                           $i$f$minByOrNull,
                           268435446,
                           null
                        ),
                        nextAnalysis,
                        nextLength
                     );
                  }
               } else {
                  var10000 = null;
               }
         }

         if (policy.getTier() == TransitionTier.BEATMATCHED) {
            double lockRate = roundRate(
               1.0 / normalizedTempoRatio(TransitionPolicyKt.orZero(analysis.getBpm()), TransitionPolicyKt.orZero(nextAnalysis.getBpm()))
            );
            Iterator var70 = autoPhraseBars(analysis, nextAnalysis).iterator();

            while (var70.hasNext()) {
               int bars = ((Number)var70.next()).intValue();
               TransitionPlan var111 = phraseBarPlan(analysis, nextAnalysis, length, nextLength, bars, mixAnchor, advanced);
               if (var111 != null) {
                  TransitionPlan phrase = var111;
                  if (!(Math.abs(phrase.getIncomingPlaybackRate() - lockRate) > 0.001)
                     && !(playbackTime >= phrase.getTransitionEnd())
                     && !(phrase.getVocalOverlap() > 0.3)) {
                     boolean started = playbackTime >= phrase.getTransitionStart();
                     List var94 = policy.getReasons();
                     String var45 = started ? "smart-auto-phrase-" + bars + "-bar" : "before-auto-phrase-" + bars + "-bar";
                     return capIncomingSkip(
                        TransitionPlan.copy$default(
                           phrase,
                           started,
                           false,
                           false,
                           var45,
                           0.0,
                           0.0,
                           0.0,
                           null,
                           0.0,
                           0.0,
                           0.0,
                           0.0,
                           0.0,
                           0.0,
                           0.0,
                           0,
                           false,
                           0.0,
                           0.0,
                           0.0,
                           0.0,
                           null,
                           0.0,
                           0.0,
                           0.0,
                           0.0,
                           false,
                           0.0,
                           var94,
                           268435446,
                           null
                        ),
                        nextAnalysis,
                        nextLength
                     );
                  }
               }
            }
         }

         TransitionPlan var64 = phraseSwitch(analysis, nextAnalysis, length, nextLength, advanced);
         if (var64 != null) {
            TransitionPlan var71 = var64;
            TransitionPlan itxx = var71;
            int var81/* $VF was: $i$a$-takeIf-TransitionPlannerKt$planTransitionInner$2 */ = 0;
            TransitionPlan primary = playbackTime < itxx.getTransitionEnd() ? var71 : null;
            if (primary != null) {
               itxx = primary;
               var81/* $VF was: $i$a$-takeIf-TransitionPlannerKt$planTransitionInner$2 */ = 0;
               boolean started = playbackTime >= itxx.getTransitionStart();
               List var97 = policy.getReasons();
               String var101 = started ? "smart-phrase-switch" : "before-phrase-switch";
               return capIncomingSkip(
                  TransitionPlan.copy$default(
                     itxx,
                     started,
                     false,
                     false,
                     var101,
                     0.0,
                     0.0,
                     0.0,
                     null,
                     0.0,
                     0.0,
                     0.0,
                     0.0,
                     0.0,
                     0.0,
                     0.0,
                     0,
                     false,
                     0.0,
                     0.0,
                     0.0,
                     0.0,
                     null,
                     0.0,
                     0.0,
                     0.0,
                     0.0,
                     false,
                     0.0,
                     var97,
                     268435446,
                     null
                  ),
                  nextAnalysis,
                  nextLength
               );
            }
         }

         PairTraits traits = advanced ? new PairTraits(analysis, nextAnalysis) : null;
         TransitionPlan primary = mixPlan(analysis, nextAnalysis, mixAnchor, mixOutAnchor.getType(), length, nextLength, traits);
         label242:
         if (traits != null && primary.getVocalOverlap() > 0.3 && playbackTime < primary.getTransitionStart()) {
            Sequence var82 = SequencesKt.filter(
               SequencesKt.map(
                  SequencesKt.take(SequencesKt.filter(CollectionsKt.asSequence(rankedMixOuts), TransitionPlannerKt::planTransitionInner$lambda$6), 3),
                  TransitionPlannerKt::planTransitionInner$lambda$7
               ),
               TransitionPlannerKt::planTransitionInner$lambda$8
            );
            int $i$f$minByOrNull = 0;
            Iterator iterator$iv = var82.iterator();
            Object var113;
            if (!iterator$iv.hasNext()) {
               var113 = null;
            } else {
               Object minElem$iv = iterator$iv.next();
               if (!iterator$iv.hasNext()) {
                  var113 = minElem$iv;
               } else {
                  TransitionPlan itxx = (TransitionPlan)minElem$iv;
                  int var48/* $VF was: $i$a$-minByOrNull-TransitionPlannerKt$planTransitionInner$plan$4 */ = 0;
                  double minValue$iv = itxx.getVocalOverlap();

                  do {
                     Object e$iv = iterator$iv.next();
                     TransitionPlan itxxx = (TransitionPlan)e$iv;
                     int var51/* $VF was: $i$a$-minByOrNull-TransitionPlannerKt$planTransitionInner$plan$4x */ = 0;
                     double v$iv = itxxx.getVocalOverlap();
                     if (Double.compare(minValue$iv, v$iv) > 0) {
                        minElem$iv = e$iv;
                        minValue$iv = v$iv;
                     }
                  } while (iterator$iv.hasNext());

                  var113 = minElem$iv;
               }
            }

            TransitionPlan var76 = (TransitionPlan)var113;
            if (var76 != null) {
               TransitionPlan var90 = var76;
               TransitionPlan itxx = var90;
               int var100/* $VF was: $i$a$-takeIf-TransitionPlannerKt$planTransitionInner$plan$5 */ = 0;
               TransitionPlan var83 = itxx.getVocalOverlap() <= primary.getVocalOverlap() * 0.5 ? var90 : null;
               if (var83 != null) {
                  var112 = var83;
                  break label242;
               }
            }

            var112 = primary;
         } else {
            var112 = primary;
         }

         TransitionPlan plan = var112;
         boolean started = playbackTime >= plan.getTransitionStart();
         List var84 = policy.getReasons();
         String var91 = started ? plan.getReason() : "before-" + plan.getReason();
         return capIncomingSkip(
            TransitionPlan.copy$default(
               plan,
               started,
               false,
               false,
               var91,
               0.0,
               0.0,
               0.0,
               null,
               0.0,
               0.0,
               0.0,
               0.0,
               0.0,
               0.0,
               0.0,
               0,
               false,
               0.0,
               0.0,
               0.0,
               0.0,
               null,
               0.0,
               0.0,
               0.0,
               0.0,
               false,
               0.0,
               var84,
               268435446,
               null
            ),
            nextAnalysis,
            nextLength
         );
      } else {
         return standardTransition(length, playbackTime, standardFade, minFadeSeconds, "smart-analysis-fallback");
      }
   }

   @NotNull
   public static final TransitionPlan planSkipMix(
      @NotNull TrackAnalysis analysis,
      @NotNull TrackAnalysis nextAnalysis,
      @Nullable TransitionTrackInfo currentTrack,
      @Nullable TransitionTrackInfo nextTrack,
      double requestedStart,
      double fadeSeconds,
      boolean advanced
   ) {
      Intrinsics.checkNotNullParameter(analysis, "analysis");
      Intrinsics.checkNotNullParameter(nextAnalysis, "nextAnalysis");
      double length = Math.max(TransitionPolicyKt.orZero(analysis.getDuration()), trackDurationSeconds(currentTrack));
      double nextLength = Math.max(TransitionPolicyKt.orZero(nextAnalysis.getDuration()), trackDurationSeconds(nextTrack));
      if (length <= 0.0) {
         return blocked$default("no-duration", 0.0, 0.0, 6, null);
      }

      if (!isSpokenOrLive(currentTrack) && !isSpokenOrLive(nextTrack)) {
         double from = RangesKt.coerceIn(TransitionPolicyKt.orZero(requestedStart), 0.0, RangesKt.coerceAtLeast(length - 1.0, 0.0));
         double asked = TransitionPolicyKt.clamp(TransitionPolicyKt.orZero(fadeSeconds), 4.0, 16.0);
         TransitionPolicyVerdict policy = TransitionPolicyKt.assessTransitionTier(analysis, nextAnalysis, advanced);
         boolean smart = policy.getTier() != TransitionTier.PLAIN_CROSSFADE
            && length >= 45.0
            && analysisReadyForTrack(analysis, currentTrack)
            && analysisReadyForTrack(nextAnalysis, nextTrack);
         if (!smart) {
            double overlap = Math.min(asked, length - from);
            double var30 = from + overlap;
            TransitionStyle var31 = TransitionStyle.EQUAL_POWER;
            double var24 = Math.min(incomingStartPoint(nextAnalysis), latestIncomingCue(nextLength));
            Double var10000 = nextAnalysis.getAudibleStartTime();
            double var33;
            if (var10000 != null) {
               var33 = var10000;
            } else {
               Double var34 = nextAnalysis.getPickupTime();
               var33 = var34 != null ? var34 : 0.0;
            }

            double var26 = var33;
            List var32 = policy.getReasons();
            return new TransitionPlan(
               true,
               true,
               false,
               "skip-plain",
               from,
               var30,
               overlap,
               var31,
               var24,
               0.0,
               0.0,
               0.0,
               0.0,
               overlap,
               var26,
               0,
               false,
               0.0,
               0.0,
               0.0,
               0.0,
               null,
               0.0,
               0.0,
               0.0,
               0.0,
               false,
               0.0,
               var32,
               268410372,
               null
            );
         } else {
            PairTraits traits = advanced ? new PairTraits(analysis, nextAnalysis) : null;
            TransitionPlan base = mixPlan(analysis, nextAnalysis, from + asked, "skip", length, nextLength, traits);
            if (base.getBlocked()) {
               return base;
            }

            double overlap = base.getFadeSeconds();
            double start = skipJoinBeat(analysis, from, RangesKt.coerceAtLeast(length - overlap, from));
            double var25 = start + overlap;
            List var27 = policy.getReasons();
            String var28 = "skip-" + base.getReason();
            return capIncomingSkip(
               TransitionPlan.copy$default(
                  base,
                  true,
                  false,
                  false,
                  var28,
                  start,
                  var25,
                  0.0,
                  null,
                  0.0,
                  0.0,
                  0.0,
                  0.0,
                  0.0,
                  overlap,
                  0.0,
                  0,
                  false,
                  0.0,
                  0.0,
                  0.0,
                  0.0,
                  null,
                  0.0,
                  0.0,
                  0.0,
                  0.0,
                  false,
                  0.0,
                  var27,
                  268427206,
                  null
               ),
               nextAnalysis,
               nextLength
            );
         }
      } else {
         return blocked$default("blocked-speech-or-live", 0.0, 0.0, 6, null);
      }
   }

   private static final double skipJoinBeat(TrackAnalysis analysis, double from, double latest) {
      double horizon = Math.min(latest, from + 1.5);
      if (horizon <= from) {
         return from;
      }

      Double var10000 = skipJoinBeat$atOrAfter(from, horizon, analysis.getDownbeats());
      double var11;
      if (var10000 != null) {
         var11 = var10000;
      } else {
         Double var12 = skipJoinBeat$atOrAfter(from, horizon, analysis.getPhraseBoundaries());
         if (var12 != null) {
            var11 = var12;
         } else {
            var12 = nextBeatOnGrid(analysis, from);
            if (var12 != null) {
               Double var7 = var12;
               double it = var7.doubleValue();
               int var10/* $VF was: $i$a$-takeIf-TransitionPlannerKt$skipJoinBeat$1 */ = 0;
               var12 = it <= horizon ? var7 : null;
            } else {
               var12 = null;
            }

            var11 = var12 != null ? var12 : from;
         }
      }

      return var11;
   }

   private static final Double nextBeatOnGrid(TrackAnalysis analysis, double from) {
      Double var6 = TransitionPolicyKt.orZero(analysis.getBeatInterval());
      double it = var6.doubleValue();
      int var9/* $VF was: $i$a$-takeIf-TransitionPlannerKt$nextBeatOnGrid$interval$1 */ = 0;
      double interval = (it > 0.0 ? var6 : null) != null
         ? it > 0.0 ? var6 : null
         : (TransitionPolicyKt.orZero(analysis.getBpm()) > 0.0 ? 60 / analysis.getBpm() : 0.0);
      if (interval <= 0.0) {
         return null;
      }

      double anchor = TransitionPolicyKt.orZero(analysis.getFirstBeat());
      it = RangesKt.coerceAtLeast(Math.ceil((from - anchor) / interval), 0.0);
      return anchor + it * interval;
   }

   private static final double contextualStart(
      TrackAnalysis analysis, String mixOutType, double plannedStart, double mixEnd, double maximumOverlap, double nextLength
   ) {
      if (Intrinsics.areEqual(mixOutType, "skip")) {
         return plannedStart;
      } else {
         double[] floor = new double[]{maximumOverlap * 2, mixEnd * 0.4, nextLength > 0.0 ? nextLength * 0.4 : 32.0};
         double cap = ComparisonsKt.minOf(32.0, floor);
         double floorx = Math.max(0.0, mixEnd - cap);
         if (plannedStart - floorx < 3.0) {
            return plannedStart;
         } else {
            Double var10000 = TransitionPolicyKt.vocalGapOpening(analysis, plannedStart, floorx);
            if (var10000 != null) {
               double opening = var10000;
               return plannedStart - opening >= 3.0 ? opening : plannedStart;
            } else {
               return plannedStart;
            }
         }
      }
   }

   private static final TransitionPlan mixPlan(
      TrackAnalysis analysis, TrackAnalysis nextAnalysis, double mixAnchor, String mixOutType, double length, double nextLength, PairTraits traits
   ) {
      double currentBpm = TransitionPolicyKt.orZero(analysis.getBpm());
      double nextBpm = TransitionPolicyKt.orZero(nextAnalysis.getBpm());
      double gridBeatSeconds = (traits != null ? traits.getOutgoingGrid() : false) ? 60 / currentBpm : 0.0;
      FilterTransitionVariant filterVariant = traits != null
         ? fallbackVariantFor(analysis, nextAnalysis, mixAnchor, currentBpm > 0.0 ? 60 / currentBpm : 0.0)
         : FilterTransitionVariant.SWEEP;
      double energy = traits != null ? energyScale(analysis, nextAnalysis, traits, mixAnchor, gridBeatSeconds) : 1.0;
      Overlap var19 = adaptiveOverlap(analysis, nextAnalysis, traits, energy, filterVariant);
      double overlap = var19.component1();
      int transitionBeats = var19.component2();
      double incomingPlaybackRate = var19.component3();
      double handoffBpm = currentBpm > 0.0 ? currentBpm : nextBpm;
      boolean sameBeatBlend = currentBpm > 0.0
            && nextBpm > 0.0
            && Math.abs(1 - normalizedTempoRatio(currentBpm, nextBpm)) <= 0.05
            && (TransitionPolicyKt.orZero(analysis.getBeatConfidence()) >= 0.2 || TransitionPolicyKt.orZero(nextAnalysis.getBeatConfidence()) >= 0.2)
         || (traits != null ? traits.getPhaseLockable() : false);
      double outgoingArrangementOverlap = sameBeatBlend && Intrinsics.areEqual(mixOutType, "content_end") ? Math.min(480 / currentBpm, 12.0) : 0.0;
      double arrangementEnd = Math.max(0.0, mixAnchor - outgoingArrangementOverlap);
      double mixEnd = gridBeatSeconds > 0.0 ? onDownbeatBefore(analysis, arrangementEnd, 4 * gridBeatSeconds) : arrangementEnd;
      double maxBeats = traits != null ? 48.0 : 16.0;

      double fallbackMaxSeconds = switch (filterVariant) {
         case SWEEP -> 8.0;
         case BASS_HANDOFF -> 7.0;
         case ECHO_RIDE -> 7.0;
         default -> throw new NoWhenBranchMatchedException();
      };
      double maxSeconds = traits != null && !sameBeatBlend ? fallbackMaxSeconds : (traits != null && energy > 1.0 ? 32.0 : 16.0);
      double var112 = handoffBpm > 0.0 ? maxBeats * 60 / handoffBpm : maxSeconds;
      double[] handoffBeats = new double[]{maxSeconds, mixEnd * 0.4, nextLength > 0.0 ? nextLength * 0.4 : maxSeconds};
      double maximumOverlap = ComparisonsKt.minOf(var112, handoffBeats);
      int handoffBeatsx = sameBeatBlend ? 8 : 4;
      double beatSeconds = handoffBpm > 0.0 ? 60 / handoffBpm : 0.5;
      double handoffSeconds = handoffBpm > 0.0 ? TransitionPolicyKt.clamp(handoffBeatsx * 60 / handoffBpm, 2.0, sameBeatBlend ? 6.0 : 5.0) : 4.0;
      Double var113 = nextAnalysis.getAudibleStartTime();
      if (var113 == null) {
         var113 = nextAnalysis.getPickupTime();
      }

      Double analyzedPickup = var113;
      double pickupSeconds = analyzedPickup != null && Math.abs(analyzedPickup) <= Double.MAX_VALUE && analyzedPickup >= 0.0 ? analyzedPickup : 0.0;
      double incomingDropTime = incomingCuePoint(nextAnalysis, latestIncomingCue(nextLength));
      double alignedIncomingBpm = TransitionPolicyKt.alignTempoOctave(currentBpm, nextBpm);
      double requestedIncomingHandoff = sameBeatBlend && alignedIncomingBpm > 0.0 ? incomingDropTime + 480 / alignedIncomingBpm : incomingDropTime;
      double maxIncomingHandoff = nextLength - 5.0;
      double incomingHandoffTime = maxIncomingHandoff >= incomingDropTime ? Math.min(requestedIncomingHandoff, maxIncomingHandoff) : incomingDropTime;
      double rawIncomingCueTime = incomingStartPoint(nextAnalysis);
      double analyzedIncomingHandoff = nextAnalysis.getMixInTime();
      boolean hasIncomingPreroll = Math.abs(analyzedIncomingHandoff) <= Double.MAX_VALUE && analyzedIncomingHandoff > rawIncomingCueTime + 0.5;
      double incomingCueTime = hasIncomingPreroll ? rawIncomingCueTime : incomingHandoffTime;
      double introPreroll = Math.max(0.0, (hasIncomingPreroll ? incomingHandoffTime - incomingCueTime : 0.0) / Math.max(0.8, incomingPlaybackRate));
      double finalIncomingCueTime = 0.0;
      double transitionStart = 0.0;
      double plannedStart = 0.0;
      boolean cuesFromHandoff = false;
      if (sameBeatBlend && beatSeconds > 0.0) {
         double introDropTime = incomingHandoffTime / Math.max(0.8, incomingPlaybackRate);
         double clamped = TransitionPolicyKt.clamp(introDropTime, Math.min(12.0, maximumOverlap), maximumOverlap);
         double totalOverlap = traits != null ? wholeBars(clamped, beatSeconds, maximumOverlap) : clamped;
         double targetStart = Math.max(0.0, mixEnd - totalOverlap);
         double earliestTransitionStart = Math.max(0.0, mixEnd - maximumOverlap);
         plannedStart = alignedTransitionStart(analysis, targetStart, mixEnd - 0.05, true, earliestTransitionStart);
         cuesFromHandoff = true;
      } else {
         double desiredOverlap = Math.max(overlap, introPreroll + handoffSeconds * 0.42);
         double clamped = TransitionPolicyKt.clamp(desiredOverlap, Math.min(handoffSeconds, maximumOverlap), maximumOverlap);
         double actualOverlap = traits != null ? wholeBars(clamped, beatSeconds, maximumOverlap) : clamped;
         double targetStart = Math.max(0.0, mixEnd - actualOverlap);
         double earliestTransitionStart = Math.max(0.0, mixEnd - maximumOverlap);
         plannedStart = alignedTransitionStart(analysis, targetStart, mixEnd - 0.05, desiredOverlap > overlap + 0.5, earliestTransitionStart);
         cuesFromHandoff = hasIncomingPreroll;
      }

      transitionStart = contextualStart(analysis, mixOutType, plannedStart, mixEnd, maximumOverlap, nextLength);
      finalIncomingCueTime = cuesFromHandoff ? Math.max(0.0, incomingHandoffTime - (mixEnd - transitionStart) * incomingPlaybackRate) : incomingCueTime;
      double alignedOverlap = mixEnd - transitionStart;
      int renderedBeats = transitionStart < plannedStart - 0.01 && gridBeatSeconds > 0.0
         ? Math.max(4, (int)Math.rint(alignedOverlap / gridBeatSeconds))
         : transitionBeats;
      boolean hasBassContent = !analysis.getLowEnergyCurve().isEmpty() || !nextAnalysis.getLowEnergyCurve().isEmpty();
      double measuredVocalOverlap = plannedVocalOverlap(analysis, nextAnalysis, transitionStart, mixEnd, finalIncomingCueTime, incomingPlaybackRate);
      double vocalOverlap = Math.max(
         measuredVocalOverlap,
         (traits != null ? !traits.getVocalConflict() : true) || !analysis.getVocalActivityMask().isEmpty() && !nextAnalysis.getVocalActivityMask().isEmpty()
            ? 0.0
            : 0.55
      );
      boolean vocalSafeFallback = !sameBeatBlend && vocalOverlap >= 0.18;
      double echoSeconds = 0.0;
      FilterTransitionVariant resolvedFilterVariant = vocalSafeFallback ? FilterTransitionVariant.SWEEP : filterVariant;
      double var88 = incomingRateFor(incomingPlaybackRate, traits != null);
      double var90 = outgoingRateFor(incomingPlaybackRate, traits != null);
      boolean var92 = sameBeatBlend || hasBassContent;
      TransitionStyle var93 = sameBeatBlend ? TransitionStyle.DJ_BLEND : TransitionStyle.DJ_FILTER;
      double var94 = sameBeatBlend ? 0.0 : 1.0;
      FilterTransitionVariant var96 = sameBeatBlend ? FilterTransitionVariant.SWEEP : resolvedFilterVariant;
      return new TransitionPlan(
         false,
         true,
         false,
         "smart-duration",
         transitionStart,
         mixEnd,
         alignedOverlap,
         var93,
         finalIncomingCueTime,
         incomingHandoffTime,
         var88,
         var90,
         0.0,
         alignedOverlap,
         pickupSeconds,
         renderedBeats,
         var92,
         0.0,
         0.0,
         0.0,
         var94,
         var96,
         vocalOverlap,
         0.0,
         0.0,
         gridBeatSeconds,
         false,
         echoSeconds,
         null,
         294518789,
         null
      );
   }

   private static final double incomingCuePoint$within(double $latest, List<Double> downbeats, double time) {
      double var10000;
      if (time <= $latest) {
         var10000 = time;
      } else {
         Double var5 = nearestAtOrBefore(downbeats, $latest);
         var10000 = var5 != null ? var5 : $latest;
      }

      return var10000;
   }

   private static final boolean planWsolaTransition$clashOver(
      double overlapEndTarget,
      double outgoingBeatSeconds,
      double audibleStart,
      Double incomingDropTime,
      double incomingBeatSeconds,
      TrackAnalysis $analysis,
      TrackAnalysis $nextAnalysis,
      int beats
   ) {
      double outStart = overlapEndTarget - beats * outgoingBeatSeconds;
      double inStart = Math.max(audibleStart, incomingDropTime - beats * incomingBeatSeconds);
      Double outVocal = TransitionPolicyKt.vocalActivityBetween($analysis, outStart, overlapEndTarget);
      Double inVocal = TransitionPolicyKt.vocalActivityBetween($nextAnalysis, inStart, incomingDropTime);
      Double simultaneous = TransitionPolicyKt.simultaneousVocalFraction(
         $analysis, $nextAnalysis, outStart, overlapEndTarget, inStart, outgoingBeatSeconds > 0.0 ? incomingBeatSeconds / outgoingBeatSeconds : 1.0
      );
      if (simultaneous != null && simultaneous > 0.05) {
         return true;
      }

      if (TransitionPolicyKt.isVocalClash(outVocal, inVocal)) {
         return true;
      }

      if (beats > 8 && outVocal != null && outVocal >= 0.6) {
         Double deepVocal = TransitionPolicyKt.vocalActivityBetween($analysis, outStart, overlapEndTarget - 8 * outgoingBeatSeconds);
         if (deepVocal != null && deepVocal >= 0.6) {
            return true;
         }
      }

      return false;
   }

   private static final boolean planTransitionInner$lambda$6(double $mixAnchor, double $length, RankedMixCandidate it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return Math.abs(it.getTime() - $mixAnchor) > 1.0 && it.getTime() <= $length;
   }

   private static final TransitionPlan planTransitionInner$lambda$7(
      TrackAnalysis $analysis, TrackAnalysis $nextAnalysis, double $length, double $nextLength, PairTraits $traits, RankedMixCandidate it
   ) {
      Intrinsics.checkNotNullParameter(it, "it");
      return mixPlan($analysis, $nextAnalysis, it.getTime(), it.getType(), $length, $nextLength, $traits);
   }

   private static final boolean planTransitionInner$lambda$8(double $playbackTime, TransitionPlan it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return $playbackTime < it.getTransitionStart();
   }

   private static final boolean skipJoinBeat$atOrAfter$lambda$0(double $from, double $horizon, double it) {
      return $from <= it ? it <= $horizon : false;
   }

   private static final Double skipJoinBeat$atOrAfter(double $from, double horizon, List<Double> values) {
      return SequencesKt.minOrNull(SequencesKt.filter(CollectionsKt.asSequence(values), TransitionPlannerKt::skipJoinBeat$atOrAfter$lambda$0));
   }

   static {
      Pair[] var0 = new Pair[]{
         TuplesKt.to("C", 0),
         TuplesKt.to("C♯", 1),
         TuplesKt.to("D♭", 1),
         TuplesKt.to("D", 2),
         TuplesKt.to("D♯", 3),
         TuplesKt.to("E♭", 3),
         TuplesKt.to("E", 4),
         TuplesKt.to("F", 5),
         TuplesKt.to("F♯", 6),
         TuplesKt.to("G♭", 6),
         TuplesKt.to("G", 7),
         TuplesKt.to("G♯", 8),
         TuplesKt.to("A♭", 8),
         TuplesKt.to("A", 9),
         TuplesKt.to("A♯", 10),
         TuplesKt.to("B♭", 10),
         TuplesKt.to("B", 11)
      };
      KEY_INDEX = MapsKt.mapOf(var0);
   }
}
