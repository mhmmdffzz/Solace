package com.music.bitchord.desktop;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical;
import androidx.compose.foundation.layout.Arrangement.Vertical;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.Alignment.Horizontal;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import com.music.bitchord.data.model.LikeStatus;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.ui.LyricsProviderState;
import com.music.bitchord.ui.icons.BitChordIcons;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0092\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a]\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\u0010\u000e\u001a\u0085\u0003\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00052\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00052\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001e2:\b\u0002\u0010 \u001a4\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u0001\u0018\u00010!2\b\b\u0002\u0010&\u001a\u00020'2\u0016\b\u0002\u0010(\u001a\u0010\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001e2\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tH\u0001¢\u0006\u0002\u0010+\u001aç\u0004\u0010,\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u00052\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\b\u00103\u001a\u0004\u0018\u00010'2\u0006\u00104\u001a\u00020\u00052\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u0014\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001e2\u0014\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001e2\u0014\u0010=\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0004\u0012\u00020\u00010\u001e2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00052\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00052\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001e2:\b\u0002\u0010 \u001a4\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u0001\u0018\u00010!2\b\b\u0002\u0010&\u001a\u00020'2\u0016\b\u0002\u0010(\u001a\u0010\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001e2\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0001¢\u0006\u0002\u0010@\u001a\u001f\u0010A\u001a\u00020\u001f2\b\u0010B\u001a\u0004\u0018\u00010'2\u0006\u0010C\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010D\u001aU\u0010E\u001a\u00020\u00012\u0006\u0010F\u001a\u00020\u001f2\u0006\u0010G\u001a\u00020\u001f26\u0010H\u001a2\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00010!H\u0003¢\u0006\u0002\u0010I\u001a)\u0010J\u001a\u00020\u00012\u0006\u0010K\u001a\u00020'2\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00010\u001eH\u0003¢\u0006\u0002\u0010M\u001a+\u0010N\u001a\u00020\u00012\u0006\u0010O\u001a\u00020\u001f2\u0006\u0010P\u001a\u00020\u00052\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u0010R\u001a\u0010\u0010S\u001a\u00020\u001f2\u0006\u0010T\u001a\u00020'H\u0002\u001a[\u0010X\u001a\u00020\u00012\u0006\u0010Y\u001a\u00020\u00052\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0001¢\u0006\u0002\u0010^\u001a.\u0010d\u001a\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u0011\u0010e\u001a\r\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\bfH\u0003¢\u0006\u0002\u0010g\u001a\u0015\u0010h\u001a\u00020\u00012\u0006\u0010i\u001a\u00020aH\u0001¢\u0006\u0002\u0010j\u001a'\u0010k\u001a\u00020\u00052\u0006\u0010l\u001a\u00020m2\u0006\u0010n\u001a\u00020o2\u0006\u0010p\u001a\u00020oH\u0002¢\u0006\u0004\bq\u0010r\u001a\u001f\u0010s\u001a\u00020\u00052\u0006\u0010l\u001a\u00020m2\u0006\u0010p\u001a\u00020oH\u0002¢\u0006\u0004\bt\u0010u\u001a/\u0010v\u001a\u00020w2\u0006\u0010l\u001a\u00020m2\u0006\u0010n\u001a\u00020o2\u0006\u0010p\u001a\u00020o2\u0006\u0010x\u001a\u00020\u0005H\u0002¢\u0006\u0004\by\u0010z\u001a#\u0010|\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u001f2\f\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u0010~\u001a\u000e\u0010\u007f\u001a\u00020\u0001H\u0003¢\u0006\u0003\u0010\u0080\u0001\u001ak\u0010\u0081\u0001\u001a\u00020\u00012\b\u0010\u0082\u0001\u001a\u00030\u0083\u00012\u0006\u0010O\u001a\u00020\u001f2\f\b\u0002\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u00012\t\b\u0002\u0010\u0086\u0001\u001a\u00020\u001f2\t\b\u0002\u0010\u0087\u0001\u001a\u00020\u00052\b\b\u0002\u0010P\u001a\u00020\u00052\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u00052\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a'\u0010\u008b\u0001\u001a\u00020\u00012\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0003\u0010\u008c\u0001\"\u000e\u0010U\u001a\u00020'X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010V\u001a\u00020'X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010W\u001a\u00020'X\u0082T¢\u0006\u0002\n\u0000\"\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020a0`X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bb\u0010c\"\u000e\u0010{\u001a\u00020'X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u008d\u0001²\u0006\u000b\u0010\u008e\u0001\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\u000b\u0010\u008f\u0001\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\u000b\u0010\u0090\u0001\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\u000b\u0010\u0091\u0001\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\f\u0010l\u001a\u0004\u0018\u00010mX\u008a\u008e\u0002²\u0006\n\u0010n\u001a\u00020oX\u008a\u008e\u0002²\u0006\n\u0010p\u001a\u00020oX\u008a\u008e\u0002²\u0006\r\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\u000b\u0010\u0093\u0001\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\u000b\u0010\u0093\u0001\u001a\u00020\u0005X\u008a\u0084\u0002",
   d2 = {
         "DesktopSongMenuAnchor",
         "",
         "song",
         "Lcom/music/bitchord/data/model/Song;",
         "liked",
         "",
         "actions",
         "Lcom/music/bitchord/desktop/DesktopSongActions;",
         "onToggleLike",
         "Lkotlin/Function0;",
         "onRevertToOriginal",
         "onUpgradeQuality",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "(Lcom/music/bitchord/data/model/Song;ZLcom/music/bitchord/desktop/DesktopSongActions;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "DesktopSongMenuFor",
         "onDismiss",
         "fromPlayer",
         "onShowLyrics",
         "onShowQueue",
         "onTranslate",
         "showingTranslation",
         "translateEnabled",
         "onRomanize",
         "showingRomanization",
         "romanizeEnabled",
         "lyricsProviders",
         "",
         "Lcom/music/bitchord/desktop/DesktopLyricsProviderRow;",
         "onSelectLyricsProvider",
         "Lkotlin/Function1;",
         "",
         "onSearchLyrics",
         "Lkotlin/Function2;",
         "Lkotlin/ParameterName;",
         "name",
         "title",
         "artist",
         "lyricsOffsetMs",
         "",
         "onSetLyricsOffset",
         "onListenTogether",
         "onRemoveFromPlaylist",
         "(Lcom/music/bitchord/data/model/Song;ZLcom/music/bitchord/desktop/DesktopSongActions;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZZLkotlin/jvm/functions/Function0;ZZLjava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;IIII)V",
         "DesktopSongMenu",
         "signedIn",
         "likeStatus",
         "Lcom/music/bitchord/data/model/LikeStatus;",
         "downloaded",
         "downloadInProgress",
         "onRemoveDownload",
         "sleepTimerMinutes",
         "sleepAfterTrack",
         "onToggleDislike",
         "onAddToPlaylist",
         "onDownload",
         "onStartRadio",
         "onPlayNext",
         "onAddToQueue",
         "onOpenAlbum",
         "onOpenArtist",
         "onSleepTimer",
         "onSleepAfterTrack",
         "onShare",
         "(Lcom/music/bitchord/data/model/Song;ZLcom/music/bitchord/data/model/LikeStatus;ZZLkotlin/jvm/functions/Function0;Ljava/lang/Integer;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZZLkotlin/jvm/functions/Function0;ZZLjava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;IIIIII)V",
         "sleepTimerLabel",
         "minutes",
         "afterTrack",
         "(Ljava/lang/Integer;Z)Ljava/lang/String;",
         "DesktopLyricsSearchForm",
         "initialTitle",
         "initialArtist",
         "onSearch",
         "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V",
         "DesktopLyricsOffsetControl",
         "currentMs",
         "onChange",
         "(ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V",
         "DesktopOffsetStepper",
         "label",
         "enabled",
         "onClick",
         "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "formatLyricsOffset",
         "offsetMs",
         "LYRICS_OFFSET_STEP_MS",
         "MIN_LYRICS_OFFSET_MS",
         "MAX_LYRICS_OFFSET_MS",
         "DesktopAppleCollectionMenu",
         "playlist",
         "onPlay",
         "onShuffle",
         "onOpen",
         "onFind",
         "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "LocalDesktopMenuSlot",
         "Landroidx/compose/runtime/ProvidableCompositionLocal;",
         "Lcom/music/bitchord/desktop/DesktopMenuSlot;",
         "getLocalDesktopMenuSlot",
         "()Landroidx/compose/runtime/ProvidableCompositionLocal;",
         "DesktopMenuSurface",
         "content",
         "Landroidx/compose/runtime/Composable;",
         "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V",
         "DesktopMenuOverlay",
         "slot",
         "(Lcom/music/bitchord/desktop/DesktopMenuSlot;Landroidx/compose/runtime/Composer;I)V",
         "fitsBelow",
         "anchor",
         "Landroidx/compose/ui/unit/IntRect;",
         "window",
         "Landroidx/compose/ui/unit/IntSize;",
         "card",
         "fitsBelow-OBdi1-4",
         "(Landroidx/compose/ui/unit/IntRect;JJ)Z",
         "fitsAbove",
         "fitsAbove-O0kMr_c",
         "(Landroidx/compose/ui/unit/IntRect;J)Z",
         "menuPlacement",
         "Landroidx/compose/ui/unit/IntOffset;",
         "placeAbove",
         "menuPlacement-rPKYCbE",
         "(Landroidx/compose/ui/unit/IntRect;JJZ)J",
         "MENU_MARGIN",
         "DesktopMenuHeader",
         "onBack",
         "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "DesktopMenuDivider",
         "(Landroidx/compose/runtime/Composer;I)V",
         "DesktopMenuRow",
         "icon",
         "Landroidx/compose/ui/graphics/vector/ImageVector;",
         "tint",
         "Landroidx/compose/ui/graphics/Color;",
         "value",
         "selected",
         "busy",
         "DesktopMenuRow-NZt02no",
         "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Landroidx/compose/ui/graphics/Color;Ljava/lang/String;ZZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V",
         "DesktopMoreButton",
         "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "desktopApp",
         "open",
         "pickingSleepTimer",
         "pickingLyricsProvider",
         "pickingLyricsOffset",
         "above",
         "hovered"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopSongMenuUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSongMenuUi.kt\ncom/music/bitchord/desktop/DesktopSongMenuUiKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 13 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 14 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 15 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 16 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,957:1\n1128#2,6:958\n1128#2,6:996\n1128#2,6:1002\n1128#2,6:1013\n1128#2,6:1019\n1128#2,6:1025\n1128#2,6:1031\n1128#2,6:1037\n1128#2,6:1043\n1128#2,6:1049\n1128#2,6:1055\n1128#2,6:1061\n1128#2,6:1067\n1128#2,6:1073\n1128#2,6:1079\n1128#2,6:1085\n1128#2,6:1091\n1128#2,6:1097\n1128#2,6:1103\n1128#2,6:1109\n1128#2,6:1115\n1128#2,6:1121\n1128#2,6:1127\n1128#2,6:1133\n1128#2,6:1139\n1128#2,6:1145\n1128#2,6:1151\n1128#2,6:1157\n1128#2,6:1196\n1128#2,6:1202\n1128#2,6:1239\n1128#2,6:1315\n1128#2,6:1321\n1128#2,6:1362\n1128#2,6:1413\n1128#2,6:1420\n1128#2,6:1426\n1128#2,6:1432\n1128#2,6:1438\n1128#2,6:1444\n1128#2,6:1450\n1128#2,6:1456\n1128#2,6:1462\n1128#2,6:1468\n1128#2,6:1474\n1128#2,6:1513\n1128#2,6:1519\n1128#2,6:1525\n1128#2,6:1532\n1128#2,6:1634\n1128#2,6:1685\n1128#2,6:1780\n1128#2,6:1786\n1128#2,6:1793\n1128#2,6:1800\n1128#2,6:1806\n1128#2,6:1812\n1128#2,6:1819\n1128#2,6:1826\n1128#2,6:1834\n1128#2,6:1840\n1128#2,6:1846\n1128#2,6:1852\n1128#2,6:1858\n1128#2,6:1870\n1128#2,6:1876\n1128#2,6:1882\n1128#2,6:1888\n70#3:964\n67#3,9:965\n77#3:1011\n70#3:1377\n68#3,8:1378\n77#3:1411\n70#3:1480\n67#3,9:1481\n77#3:1579\n70#3:1693\n68#3,8:1694\n77#3:1767\n81#4,6:974\n88#4,6:989\n96#4:1010\n81#4,6:1174\n88#4,6:1189\n81#4,6:1217\n88#4,6:1232\n96#4:1247\n96#4:1251\n81#4,6:1264\n88#4,6:1279\n81#4,6:1293\n88#4,6:1308\n96#4:1329\n81#4,6:1340\n88#4,6:1355\n96#4:1370\n96#4:1374\n81#4,6:1386\n88#4,6:1401\n96#4:1410\n81#4,6:1490\n88#4,6:1505\n81#4,6:1550\n88#4,6:1565\n96#4:1574\n96#4:1578\n81#4,6:1604\n88#4,6:1619\n96#4:1630\n81#4,6:1654\n88#4,6:1669\n96#4:1683\n81#4,6:1702\n88#4,6:1717\n81#4,6:1736\n88#4,6:1751\n96#4:1762\n96#4:1766\n391#5,9:980\n400#5:995\n401#5,2:1008\n391#5,9:1180\n400#5:1195\n391#5,9:1223\n400#5:1238\n401#5,2:1245\n401#5,2:1249\n391#5,9:1270\n400#5:1285\n391#5,9:1299\n400#5:1314\n401#5,2:1327\n391#5,9:1346\n400#5:1361\n401#5,2:1368\n401#5,2:1372\n391#5,9:1392\n400#5,3:1407\n391#5,9:1496\n400#5:1511\n391#5,9:1556\n400#5,3:1571\n401#5,2:1576\n391#5,9:1610\n400#5:1625\n401#5,2:1628\n391#5,9:1660\n400#5:1675\n401#5,2:1681\n391#5,9:1708\n400#5:1723\n391#5,9:1742\n400#5:1757\n401#5,2:1760\n401#5,2:1764\n1#6:1012\n122#7:1163\n122#7:1164\n122#7:1253\n122#7:1254\n122#7:1286\n122#7:1376\n122#7:1419\n122#7:1512\n122#7:1531\n122#7:1538\n122#7:1539\n122#7:1592\n122#7:1593\n122#7:1626\n122#7:1627\n122#7:1632\n127#7:1633\n122#7:1640\n122#7:1641\n122#7:1642\n122#7:1643\n122#7:1676\n122#7:1677\n122#7:1678\n122#7:1679\n122#7:1680\n122#7:1691\n122#7:1692\n122#7:1724\n127#7:1758\n122#7:1759\n87#8:1165\n85#8,8:1166\n94#8:1252\n87#8:1255\n85#8,8:1256\n94#8:1375\n87#8:1540\n84#8,9:1541\n94#8:1575\n99#9:1208\n97#9,8:1209\n106#9:1248\n99#9,6:1287\n106#9:1330\n99#9:1331\n97#9,8:1332\n106#9:1371\n99#9:1594\n96#9,9:1595\n106#9:1631\n99#9:1644\n96#9,9:1645\n106#9:1684\n99#9:1725\n95#9,10:1726\n106#9:1763\n75#10:1412\n59#11:1580\n59#11:1582\n59#11:1584\n54#11:1586\n59#11:1588\n90#12:1581\n90#12:1583\n90#12:1585\n85#12:1587\n90#12:1589\n80#12:1591\n32#13:1590\n85#14:1768\n117#14,2:1769\n85#14:1771\n117#14,2:1772\n85#14:1774\n117#14,2:1775\n85#14:1777\n117#14,2:1778\n85#14:1864\n117#14,2:1865\n85#14:1867\n117#14,2:1868\n85#14:1899\n117#14,2:1900\n85#14:1902\n117#14,2:1903\n85#14:1905\n117#14,2:1906\n85#14:1908\n117#14,2:1909\n85#14:1911\n85#14:1912\n2068#15:1792\n2069#15:1799\n2068#15:1818\n2069#15:1825\n296#15,2:1832\n66#16,5:1894\n*S KotlinDebug\n*F\n+ 1 DesktopSongMenuUi.kt\ncom/music/bitchord/desktop/DesktopSongMenuUiKt\n*L\n128#1:958,6\n130#1:996,6\n139#1:1002,6\n235#1:1013,6\n236#1:1019,6\n253#1:1025,6\n254#1:1031,6\n255#1:1037,6\n258#1:1043,6\n268#1:1049,6\n269#1:1055,6\n243#1:1061,6\n240#1:1067,6\n241#1:1073,6\n242#1:1079,6\n244#1:1085,6\n245#1:1091,6\n246#1:1097,6\n247#1:1103,6\n248#1:1109,6\n249#1:1115,6\n250#1:1121,6\n251#1:1127,6\n328#1:1133,6\n329#1:1139,6\n330#1:1145,6\n572#1:1151,6\n573#1:1157,6\n582#1:1196,6\n589#1:1202,6\n598#1:1239,6\n623#1:1315,6\n633#1:1321,6\n639#1:1362,6\n742#1:1413,6\n746#1:1420,6\n758#1:1426,6\n759#1:1432,6\n774#1:1438,6\n775#1:1444,6\n776#1:1450,6\n779#1:1456,6\n782#1:1462,6\n783#1:1468,6\n794#1:1474,6\n801#1:1513,6\n802#1:1519,6\n803#1:1525,6\n806#1:1532,6\n887#1:1634,6\n933#1:1685,6\n342#1:1780,6\n348#1:1786,6\n368#1:1793,6\n376#1:1800,6\n378#1:1806,6\n382#1:1812,6\n389#1:1819,6\n399#1:1826,6\n519#1:1834,6\n526#1:1840,6\n535#1:1846,6\n538#1:1852,6\n547#1:1858,6\n684#1:1870,6\n685#1:1876,6\n687#1:1882,6\n688#1:1888,6\n129#1:964\n129#1:965,9\n129#1:1011\n650#1:1377\n650#1:1378,8\n650#1:1411\n791#1:1480\n791#1:1481,9\n791#1:1579\n935#1:1693\n935#1:1694,8\n935#1:1767\n129#1:974,6\n129#1:989,6\n129#1:1010\n574#1:1174,6\n574#1:1189,6\n594#1:1217,6\n594#1:1232,6\n594#1:1247\n574#1:1251\n612#1:1264,6\n612#1:1279,6\n618#1:1293,6\n618#1:1308,6\n618#1:1329\n638#1:1340,6\n638#1:1355,6\n638#1:1370\n612#1:1374\n650#1:1386,6\n650#1:1401,6\n650#1:1410\n791#1:1490,6\n791#1:1505,6\n799#1:1550,6\n799#1:1565,6\n799#1:1574\n791#1:1578\n847#1:1604,6\n847#1:1619,6\n847#1:1630\n889#1:1654,6\n889#1:1669,6\n889#1:1683\n935#1:1702,6\n935#1:1717,6\n945#1:1736,6\n945#1:1751,6\n945#1:1762\n935#1:1766\n129#1:980,9\n129#1:995\n129#1:1008,2\n574#1:1180,9\n574#1:1195\n594#1:1223,9\n594#1:1238\n594#1:1245,2\n574#1:1249,2\n612#1:1270,9\n612#1:1285\n618#1:1299,9\n618#1:1314\n618#1:1327,2\n638#1:1346,9\n638#1:1361\n638#1:1368,2\n612#1:1372,2\n650#1:1392,9\n650#1:1407,3\n791#1:1496,9\n791#1:1511\n799#1:1556,9\n799#1:1571,3\n791#1:1576,2\n847#1:1610,9\n847#1:1625\n847#1:1628,2\n889#1:1660,9\n889#1:1675\n889#1:1681,2\n935#1:1708,9\n935#1:1723\n945#1:1742,9\n945#1:1757\n945#1:1760,2\n935#1:1764,2\n577#1:1163\n578#1:1164\n615#1:1253\n616#1:1254\n621#1:1286\n652#1:1376\n745#1:1419\n798#1:1512\n804#1:1531\n807#1:1538\n810#1:1539\n850#1:1592\n852#1:1593\n855#1:1626\n856#1:1627\n869#1:1632\n870#1:1633\n892#1:1640\n893#1:1641\n897#1:1642\n898#1:1643\n902#1:1676\n908#1:1677\n911#1:1678\n924#1:1679\n925#1:1680\n937#1:1691\n938#1:1692\n945#1:1724\n949#1:1758\n950#1:1759\n574#1:1165\n574#1:1166,8\n574#1:1252\n612#1:1255\n612#1:1256,8\n612#1:1375\n799#1:1540\n799#1:1541,9\n799#1:1575\n594#1:1208\n594#1:1209,8\n594#1:1248\n618#1:1287,6\n618#1:1330\n638#1:1331\n638#1:1332,8\n638#1:1371\n847#1:1594\n847#1:1595,9\n847#1:1631\n889#1:1644\n889#1:1645,9\n889#1:1684\n945#1:1725\n945#1:1726,10\n945#1:1763\n739#1:1412\n819#1:1580\n822#1:1582\n827#1:1584\n836#1:1586\n838#1:1588\n819#1:1581\n822#1:1583\n827#1:1585\n836#1:1587\n838#1:1589\n838#1:1591\n838#1:1590\n128#1:1768\n128#1:1769,2\n328#1:1771\n328#1:1772,2\n329#1:1774\n329#1:1775,2\n330#1:1777\n330#1:1778,2\n572#1:1864\n572#1:1865,2\n573#1:1867\n573#1:1868,2\n742#1:1899\n742#1:1900,2\n776#1:1902\n776#1:1903,2\n779#1:1905\n779#1:1906,2\n782#1:1908\n782#1:1909,2\n888#1:1911\n934#1:1912\n352#1:1792\n352#1:1799\n384#1:1818\n384#1:1825\n518#1:1832,2\n759#1:1894,5\n*E\n"
)
public final class DesktopSongMenuUiKt {
   private static final int LYRICS_OFFSET_STEP_MS = 100;
   private static final int MIN_LYRICS_OFFSET_MS = -5000;
   private static final int MAX_LYRICS_OFFSET_MS = 5000;
   @NotNull
   private static final ProvidableCompositionLocal<DesktopMenuSlot> LocalDesktopMenuSlot = CompositionLocalKt.staticCompositionLocalOf(
      DesktopSongMenuUiKt::LocalDesktopMenuSlot$lambda$0
   );
   private static final int MENU_MARGIN = 12;

   @FunctionKeyMeta(key = 1624272500, startOffset = 5245, endOffset = 6003)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopSongMenuAnchor(
      @NotNull Song song,
      boolean liked,
      @NotNull DesktopSongActions actions,
      @NotNull Function0<Unit> onToggleLike,
      @Nullable Function0<Unit> onRevertToOriginal,
      @Nullable Function0<Unit> onUpgradeQuality,
      @Nullable Modifier modifier,
      @Nullable Composer $composer,
      int $changed,
      int var9
   ) {
      Intrinsics.checkNotNullParameter(song, "song");
      Intrinsics.checkNotNullParameter(actions, "actions");
      Intrinsics.checkNotNullParameter(onToggleLike, "onToggleLike");
      $composer = $composer.startRestartGroup(1624272500);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopSongMenuAnchor)N(song,liked,actions,onToggleLike,onRevertToOriginal,onUpgradeQuality,modifier)127@5502L48,128@5555L446:DesktopSongMenuUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(liked) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(actions) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onToggleLike) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onRevertToOriginal) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onUpgradeQuality) ? 131072 : 65536;
      }

      if ((var9 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(modifier) ? 1048576 : 524288;
      }

      if ($composer.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
         if ((var9 & 64) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1624272500, $dirty, -1, "com.music.bitchord.desktop.DesktopSongMenuAnchor (DesktopSongMenuUi.kt:126)");
         }

         String modifier$iv = song.getVideoId();
         ComposerKt.sourceInformationMarkerStart($composer, 1852752324, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer propagateMinConstraints$iv = $composer;
         boolean invalid$iv = $composer.changed(modifier$iv);
         int $i$f$cache = 0;
         Object it$iv = propagateMinConstraints$iv.rememberedValue();
         int var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var19/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuAnchor$open$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            propagateMinConstraints$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         MutableState contentAlignment$iv = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState open$delegate = contentAlignment$iv;
         Modifier var56 = modifier;
         Composer var59 = $composer;
         $i$f$cache = 14 & $dirty >> 18;
         it$iv = 0;
         ComposerKt.sourceInformationMarkerStart(
            var59, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$ivx = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, propagateMinConstraints$ivx);
         Modifier var64 = var56;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var59;
         int $changed$iv$iv = 112 & $i$f$cache << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var64);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = $composer$iv$iv;
         int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$iv.startReusableNode();
         if ($composer$iv$iv$iv.getInserting()) {
            $composer$iv$iv$iv.createNode(factory$iv$iv$iv);
         } else {
            $composer$iv$iv$iv.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$iv);
         int var32/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var35/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $i$f$cache >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$DesktopSongMenuAnchor_u24lambda_u243 = BoxScopeInstance.INSTANCE;
         int var39/* $VF was: $i$a$-Box-DesktopSongMenuUiKt$DesktopSongMenuAnchor$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 2111229237, "C129@5607L15,129@5579L44:DesktopSongMenuUi.kt#crriy5");
         ComposerKt.sourceInformationMarkerStart($composerx, 1315030653, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer $this$cache$iv = $composerx;
         boolean invalid$ivx = $composerx.changed(open$delegate);
         int $i$f$cachex = 0;
         Object it$ivx = $this$cache$iv.rememberedValue();
         int var44/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var10000 = it$ivx;
         } else {
            int var45/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuAnchor$1$1 */ = 0;
            Object value$iv = DesktopSongMenuUiKt::DesktopSongMenuAnchor$lambda$3$0$0;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         Function0 var47 = (Function0)var10000;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         DesktopMoreButton(var47, null, $composerx, 0, 2);
         if (!DesktopSongMenuAnchor$lambda$1(open$delegate)) {
            $composerx.startReplaceGroup(2111629012);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(2111289779);
            ComposerKt.sourceInformation($composerx, "138@5954L16,131@5656L329");
            Song var74 = song;
            boolean var10001 = liked;
            DesktopSongActions var10002 = actions;
            Function0 var10003 = onToggleLike;
            Function0 var10004 = onRevertToOriginal;
            Function0 var10005 = onUpgradeQuality;
            ComposerKt.sourceInformationMarkerStart($composerx, 1315041758, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
            $this$cache$iv = $composerx;
            invalid$ivx = $composerx.changed(open$delegate);
            $i$f$cachex = 0;
            it$ivx = $this$cache$iv.rememberedValue();
            var44/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            Object var10006;
            if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
               var10006 = it$ivx;
            } else {
               Function0 var48 = onUpgradeQuality;
               Function0 var49 = onRevertToOriginal;
               Function0 var50 = onToggleLike;
               DesktopSongActions var51 = actions;
               boolean var52 = liked;
               Song var53 = song;
               int var70/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuAnchor$1$2 */ = 0;
               Function0 var54 = DesktopSongMenuUiKt::DesktopSongMenuAnchor$lambda$3$1$0;
               var74 = var53;
               var10001 = var52;
               var10002 = var51;
               var10003 = var50;
               var10004 = var49;
               var10005 = var48;
               Object value$iv = var54;
               $this$cache$iv.updateRememberedValue(value$iv);
               var10006 = value$iv;
            }

            var47 = (Function0)var10006;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            DesktopSongMenuFor(
               var74,
               var10001,
               var10002,
               var10003,
               var10004,
               var10005,
               var47,
               false,
               null,
               null,
               null,
               false,
               false,
               null,
               false,
               false,
               null,
               null,
               null,
               0,
               null,
               null,
               null,
               $composerx,
               14 & $dirty | 112 & $dirty | 896 & $dirty | 7168 & $dirty | 57344 & $dirty | 458752 & $dirty,
               0,
               0,
               8388480
            );
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var59);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var75 = $composer.endRestartGroup();
      if (var75 != null) {
         var75.updateScope(DesktopSongMenuUiKt::DesktopSongMenuAnchor$lambda$4);
      }
   }

   @FunctionKeyMeta(key = -896432762, startOffset = 6111, endOffset = 12187)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopSongMenuFor(
      @NotNull Song song,
      boolean liked,
      @NotNull DesktopSongActions actions,
      @NotNull Function0<Unit> onToggleLike,
      @Nullable Function0<Unit> onRevertToOriginal,
      @Nullable Function0<Unit> onUpgradeQuality,
      @NotNull Function0<Unit> onDismiss,
      boolean fromPlayer,
      @Nullable Function0<Unit> onShowLyrics,
      @Nullable Function0<Unit> onShowQueue,
      @Nullable Function0<Unit> onTranslate,
      boolean showingTranslation,
      boolean translateEnabled,
      @Nullable Function0<Unit> onRomanize,
      boolean showingRomanization,
      boolean romanizeEnabled,
      @Nullable List<DesktopLyricsProviderRow> lyricsProviders,
      @Nullable Function1<? super String, Unit> onSelectLyricsProvider,
      @Nullable Function2<? super String, ? super String, Unit> onSearchLyrics,
      int lyricsOffsetMs,
      @Nullable Function1<? super Integer, Unit> onSetLyricsOffset,
      @Nullable Function0<Unit> onListenTogether,
      @Nullable Function0<Unit> onRemoveFromPlaylist,
      @Nullable Composer $composer,
      int $changed,
      int $changed1,
      int $changed2,
      int var27
   ) {
      Intrinsics.checkNotNullParameter(song, "song");
      Intrinsics.checkNotNullParameter(actions, "actions");
      Intrinsics.checkNotNullParameter(onToggleLike, "onToggleLike");
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(-896432762);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopSongMenuFor)N(song,liked,actions,onToggleLike,onRevertToOriginal,onUpgradeQuality,onDismiss,fromPlayer,onShowLyrics,onShowQueue,onTranslate,showingTranslation,translateEnabled,onRomanize,showingRomanization,romanizeEnabled,lyricsProviders,onSelectLyricsProvider,onSearchLyrics,lyricsOffsetMs,onSetLyricsOffset,onListenTogether,onRemoveFromPlaylist)242@10596L43,239@10404L33,240@10465L42,241@10530L37,243@10664L39,244@10726L37,245@10788L39,246@10851L42,247@10918L43,248@10986L37,249@11053L40,250@11113L34,222@9608L2577:DesktopSongMenuUi.kt#crriy5"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      int $dirty2 = $changed2;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(liked) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(actions) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onToggleLike) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onRevertToOriginal) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onUpgradeQuality) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 1048576 : 524288;
      }

      if ((var27 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(fromPlayer) ? 8388608 : 4194304;
      }

      if ((var27 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changedInstance(onShowLyrics) ? 67108864 : 33554432;
      }

      if ((var27 & 512) != 0) {
         $dirty |= 805306368;
      } else if (($changed & 805306368) == 0) {
         $dirty |= $composer.changedInstance(onShowQueue) ? 536870912 : 268435456;
      }

      if ((var27 & 1024) != 0) {
         $dirty1 |= 6;
      } else if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changedInstance(onTranslate) ? 4 : 2;
      }

      if ((var27 & 2048) != 0) {
         $dirty1 |= 48;
      } else if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changed(showingTranslation) ? 32 : 16;
      }

      if ((var27 & 4096) != 0) {
         $dirty1 |= 384;
      } else if (($changed1 & 384) == 0) {
         $dirty1 |= $composer.changed(translateEnabled) ? 256 : 128;
      }

      if ((var27 & 8192) != 0) {
         $dirty1 |= 3072;
      } else if (($changed1 & 3072) == 0) {
         $dirty1 |= $composer.changedInstance(onRomanize) ? 2048 : 1024;
      }

      if ((var27 & 16384) != 0) {
         $dirty1 |= 24576;
      } else if (($changed1 & 24576) == 0) {
         $dirty1 |= $composer.changed(showingRomanization) ? 16384 : 8192;
      }

      if ((var27 & 32768) != 0) {
         $dirty1 |= 196608;
      } else if (($changed1 & 196608) == 0) {
         $dirty1 |= $composer.changed(romanizeEnabled) ? 131072 : 65536;
      }

      if ((var27 & 65536) != 0) {
         $dirty1 |= 1572864;
      } else if (($changed1 & 1572864) == 0) {
         $dirty1 |= $composer.changedInstance(lyricsProviders) ? 1048576 : 524288;
      }

      if ((var27 & 131072) != 0) {
         $dirty1 |= 12582912;
      } else if (($changed1 & 12582912) == 0) {
         $dirty1 |= $composer.changedInstance(onSelectLyricsProvider) ? 8388608 : 4194304;
      }

      if ((var27 & 262144) != 0) {
         $dirty1 |= 100663296;
      } else if (($changed1 & 100663296) == 0) {
         $dirty1 |= $composer.changedInstance(onSearchLyrics) ? 67108864 : 33554432;
      }

      if ((var27 & 524288) != 0) {
         $dirty1 |= 805306368;
      } else if (($changed1 & 805306368) == 0) {
         $dirty1 |= $composer.changed(lyricsOffsetMs) ? 536870912 : 268435456;
      }

      if ((var27 & 1048576) != 0) {
         $dirty2 |= 6;
      } else if (($changed2 & 6) == 0) {
         $dirty2 |= $composer.changedInstance(onSetLyricsOffset) ? 4 : 2;
      }

      if ((var27 & 2097152) != 0) {
         $dirty2 |= 48;
      } else if (($changed2 & 48) == 0) {
         $dirty2 |= $composer.changedInstance(onListenTogether) ? 32 : 16;
      }

      if ((var27 & 4194304) != 0) {
         $dirty2 |= 384;
      } else if (($changed2 & 384) == 0) {
         $dirty2 |= $composer.changedInstance(onRemoveFromPlaylist) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 306783379) != 306783378 || ($dirty2 & 147) != 146, $dirty & 1)) {
         if ((var27 & 128) != 0) {
            fromPlayer = false;
         }

         if ((var27 & 256) != 0) {
            onShowLyrics = null;
         }

         if ((var27 & 512) != 0) {
            onShowQueue = null;
         }

         if ((var27 & 1024) != 0) {
            onTranslate = null;
         }

         if ((var27 & 2048) != 0) {
            showingTranslation = false;
         }

         if ((var27 & 4096) != 0) {
            translateEnabled = true;
         }

         if ((var27 & 8192) != 0) {
            onRomanize = null;
         }

         if ((var27 & 16384) != 0) {
            showingRomanization = false;
         }

         if ((var27 & 32768) != 0) {
            romanizeEnabled = true;
         }

         if ((var27 & 65536) != 0) {
            lyricsProviders = CollectionsKt.emptyList();
         }

         if ((var27 & 131072) != 0) {
            onSelectLyricsProvider = null;
         }

         if ((var27 & 262144) != 0) {
            onSearchLyrics = null;
         }

         if ((var27 & 524288) != 0) {
            lyricsOffsetMs = 0;
         }

         if ((var27 & 1048576) != 0) {
            onSetLyricsOffset = null;
         }

         if ((var27 & 2097152) != 0) {
            onListenTogether = null;
         }

         if ((var27 & 4194304) != 0) {
            onRemoveFromPlaylist = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-896432762, $dirty, $dirty1, "com.music.bitchord.desktop.DesktopSongMenuFor (DesktopSongMenuUi.kt:220)");
         }

         Function0 close = onDismiss;
         boolean var32 = actions.getSignedIn();
         LikeStatus var33 = liked ? LikeStatus.LIKE : (actions.getDisliked() ? LikeStatus.DISLIKE : LikeStatus.INDIFFERENT);
         boolean var34 = actions.getDownloaded();
         boolean var35 = actions.getDownloadInProgress();
         Integer var36 = actions.getSleepTimerMinutes();
         boolean var37 = actions.getSleepAfterTrack();
         Function0 var447;
         if (onRevertToOriginal == null) {
            $composer.startReplaceGroup(482197602);
            $composer.endReplaceGroup();
            var447 = null;
         } else {
            $composer.startReplaceGroup(482197603);
            ComposerKt.sourceInformation($composer, "*234@10112L17");
            Function0 var41 = onRevertToOriginal;
            Function0 it = var41;
            int var43/* $VF was: $i$a$-let-DesktopSongMenuUiKt$DesktopSongMenuFor$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer, -914594447, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
            Composer var44 = $composer;
            boolean invalid$iv = $composer.changed(it) | ($dirty & 3670016) == 1048576;
            int $i$f$cache = 0;
            Object it$iv = var44.rememberedValue();
            int var48/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var447 = (Function0)it$iv;
            } else {
               int var49/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuFor$1$1 */ = 0;
               Object value$iv = DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$0$0$0;
               var44.updateRememberedValue(value$iv);
               var447 = (Function0)value$iv;
            }

            Function0 var51 = var447;
            ComposerKt.sourceInformationMarkerEnd($composer);
            Function0 var40 = var51;
            Function0 var39 = var40;
            $composer.endReplaceGroup();
            var447 = var39;
         }

         Function0 var38 = var447;
         if (onUpgradeQuality == null) {
            $composer.startReplaceGroup(482269026);
            $composer.endReplaceGroup();
            var447 = null;
         } else {
            $composer.startReplaceGroup(482269027);
            ComposerKt.sourceInformation($composer, "*235@10184L17");
            Function0 var90 = onUpgradeQuality;
            Function0 it = var90;
            int var99/* $VF was: $i$a$-let-DesktopSongMenuUiKt$DesktopSongMenuFor$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer, -1177239517, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
            Composer var105 = $composer;
            boolean invalid$iv = $composer.changed(it) | ($dirty & 3670016) == 1048576;
            int $i$f$cache = 0;
            Object it$iv = var105.rememberedValue();
            int var169/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var447 = (Function0)it$iv;
            } else {
               int var188/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuFor$2$1 */ = 0;
               Object value$iv = DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$1$0$0;
               var105.updateRememberedValue(value$iv);
               var447 = (Function0)value$iv;
            }

            Function0 var52 = var447;
            ComposerKt.sourceInformationMarkerEnd($composer);
            Function0 var87 = var52;
            Function0 var85 = var87;
            $composer.endReplaceGroup();
            var447 = var85;
         }

         Function0 var84 = var447;
         Function0 var88 = onShowLyrics;
         if (var88 == null) {
            $composer.startReplaceGroup(483301698);
            $composer.endReplaceGroup();
            var447 = null;
         } else {
            $composer.startReplaceGroup(483301699);
            ComposerKt.sourceInformation($composer, "*252@11225L17");
            Function0 var100 = var88;
            Function0 it = var100;
            int var113/* $VF was: $i$a$-let-DesktopSongMenuUiKt$DesktopSongMenuFor$3 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer, -1047731312, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
            Composer var132 = $composer;
            boolean invalid$iv = $composer.changed(it) | ($dirty & 3670016) == 1048576;
            int $i$f$cache = 0;
            Object it$iv = var132.rememberedValue();
            int var208/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var447 = (Function0)it$iv;
            } else {
               int var226/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuFor$3$1 */ = 0;
               Object value$iv = DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$2$0$0;
               var132.updateRememberedValue(value$iv);
               var447 = (Function0)value$iv;
            }

            Function0 $i$f$cachex = var447;
            ComposerKt.sourceInformationMarkerEnd($composer);
            Function0 var95 = $i$f$cachex;
            Function0 var91 = var95;
            $composer.endReplaceGroup();
            var447 = var91;
         }

         Function0 var86 = var447;
         Function0 var92 = onShowQueue;
         if (var92 == null) {
            $composer.startReplaceGroup(483363202);
            $composer.endReplaceGroup();
            var447 = null;
         } else {
            $composer.startReplaceGroup(483363203);
            ComposerKt.sourceInformation($composer, "*253@11287L17");
            Function0 var107 = var92;
            Function0 it = var107;
            int var133/* $VF was: $i$a$-let-DesktopSongMenuUiKt$DesktopSongMenuFor$4 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer, -888335354, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
            Composer var152 = $composer;
            boolean invalid$iv = $composer.changed(it) | ($dirty & 3670016) == 1048576;
            int $i$f$cache = 0;
            Object it$iv = var152.rememberedValue();
            int var227/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var447 = (Function0)it$iv;
            } else {
               int var244/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuFor$4$1 */ = 0;
               Object value$iv = DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$3$0$0;
               var152.updateRememberedValue(value$iv);
               var447 = (Function0)value$iv;
            }

            Function0 it$ivx = var447;
            ComposerKt.sourceInformationMarkerEnd($composer);
            Function0 var101 = it$ivx;
            Function0 var96 = var101;
            $composer.endReplaceGroup();
            var447 = var96;
         }

         var88 = var447;
         Function0 var97 = onTranslate;
         if (var97 == null) {
            $composer.startReplaceGroup(483424706);
            $composer.endReplaceGroup();
            var447 = null;
         } else {
            $composer.startReplaceGroup(483424707);
            ComposerKt.sourceInformation($composer, "*254@11349L17");
            Function0 var115 = var97;
            Function0 it = var115;
            int var153/* $VF was: $i$a$-let-DesktopSongMenuUiKt$DesktopSongMenuFor$5 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer, 549924353, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
            Composer var172 = $composer;
            boolean invalid$iv = $composer.changed(it) | ($dirty & 3670016) == 1048576;
            int $i$f$cache = 0;
            Object it$iv = var172.rememberedValue();
            int var245/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var447 = (Function0)it$iv;
            } else {
               int var262/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuFor$5$1 */ = 0;
               Object value$iv = DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$4$0$0;
               var172.updateRememberedValue(value$iv);
               var447 = (Function0)value$iv;
            }

            Function0 var56 = var447;
            ComposerKt.sourceInformationMarkerEnd($composer);
            Function0 var108 = var56;
            Function0 var102 = var108;
            $composer.endReplaceGroup();
            var447 = var102;
         }

         var92 = var447;
         Function0 var103 = onRomanize;
         if (var103 == null) {
            $composer.startReplaceGroup(483577474);
            $composer.endReplaceGroup();
            var447 = null;
         } else {
            $composer.startReplaceGroup(483577475);
            ComposerKt.sourceInformation($composer, "*257@11503L17");
            Function0 var135 = var103;
            Function0 it = var135;
            int var173/* $VF was: $i$a$-let-DesktopSongMenuUiKt$DesktopSongMenuFor$6 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer, 1203330707, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
            Composer var192 = $composer;
            boolean invalid$iv = $composer.changed(it) | ($dirty & 3670016) == 1048576;
            int $i$f$cache = 0;
            Object it$iv = var192.rememberedValue();
            int var263/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var447 = (Function0)it$iv;
            } else {
               int var267/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuFor$6$1 */ = 0;
               Object value$iv = DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$5$0$0;
               var192.updateRememberedValue(value$iv);
               var447 = (Function0)value$iv;
            }

            Function0 var57 = var447;
            ComposerKt.sourceInformationMarkerEnd($composer);
            Function0 var116 = var57;
            Function0 var109 = var116;
            $composer.endReplaceGroup();
            var447 = var109;
         }

         var97 = var447;
         Function0 var110 = onListenTogether;
         if (var110 == null) {
            $composer.startReplaceGroup(484122082);
            $composer.endReplaceGroup();
            var447 = null;
         } else {
            $composer.startReplaceGroup(484122083);
            ComposerKt.sourceInformation($composer, "*267@12052L17");
            Function0 var155 = var110;
            Function0 it = var155;
            int var193/* $VF was: $i$a$-let-DesktopSongMenuUiKt$DesktopSongMenuFor$7 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer, 212846631, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
            Composer var212 = $composer;
            boolean invalid$iv = $composer.changed(it) | ($dirty & 3670016) == 1048576;
            int $i$f$cache = 0;
            Object it$iv = var212.rememberedValue();
            int var268/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var447 = (Function0)it$iv;
            } else {
               int var271/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuFor$7$1 */ = 0;
               Object value$iv = DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$6$0$0;
               var212.updateRememberedValue(value$iv);
               var447 = (Function0)value$iv;
            }

            Function0 value$iv = var447;
            ComposerKt.sourceInformationMarkerEnd($composer);
            Function0 var136 = value$iv;
            Function0 var117 = var136;
            $composer.endReplaceGroup();
            var447 = var117;
         }

         var103 = var447;
         Function0 var118 = onRemoveFromPlaylist;
         if (var118 == null) {
            $composer.startReplaceGroup(484201442);
            $composer.endReplaceGroup();
            var447 = null;
         } else {
            $composer.startReplaceGroup(484201443);
            ComposerKt.sourceInformation($composer, "*268@12132L17");
            Function0 var175 = var118;
            Function0 it = var175;
            int var213/* $VF was: $i$a$-let-DesktopSongMenuUiKt$DesktopSongMenuFor$8 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer, 787694437, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
            Composer var231 = $composer;
            boolean invalid$iv = $composer.changed(it) | ($dirty & 3670016) == 1048576;
            int $i$f$cache = 0;
            Object it$iv = var231.rememberedValue();
            int var272/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var447 = (Function0)it$iv;
            } else {
               int var274/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuFor$8$1 */ = 0;
               Object value$iv = DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$7$0$0;
               var231.updateRememberedValue(value$iv);
               var447 = (Function0)value$iv;
            }

            Function0 var59 = var447;
            ComposerKt.sourceInformationMarkerEnd($composer);
            Function0 var156 = var59;
            Function0 var137 = var156;
            $composer.endReplaceGroup();
            var447 = var137;
         }

         var110 = var447;
         Song var462 = song;
         boolean var10001 = var32;
         LikeStatus var10002 = var33;
         boolean var10003 = var34;
         boolean var10004 = var35;
         ComposerKt.sourceInformationMarkerStart($composer, 1816685777, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer var138 = $composer;
         boolean invalid$iv = ($dirty & 896) == 256 | $composer.changedInstance(song) | ($dirty & 3670016) == 1048576;
         int $i$f$cache = 0;
         Object it$iv = var138.rememberedValue();
         int var214/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10005;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10005 = (Function0)it$iv;
         } else {
            boolean var64 = var35;
            boolean var63 = var34;
            LikeStatus var62 = var33;
            boolean var61 = var32;
            Song var60 = song;
            int var232/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuFor$9 */ = 0;
            Function0 var65 = DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$8$0;
            var462 = var60;
            var10001 = var61;
            var10002 = var62;
            var10003 = var63;
            var10004 = var64;
            Object value$iv = var65;
            var138.updateRememberedValue(value$iv);
            var10005 = (Function0)value$iv;
         }

         var118 = var10005;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10005 = var118;
         Integer var10006 = var36;
         boolean var10007 = var37;
         Function0 var10008 = var38;
         Function0 var10009 = var84;
         Function0 var10010 = onToggleLike;
         ComposerKt.sourceInformationMarkerStart($composer, 1816679623, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         var138 = $composer;
         invalid$iv = ($dirty & 896) == 256 | $composer.changedInstance(song);
         $i$f$cache = 0;
         it$iv = var138.rememberedValue();
         var214/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10011;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10011 = (Function0)it$iv;
         } else {
            Function0 var70 = onToggleLike;
            Function0 var69 = var84;
            Function0 var68 = var38;
            boolean var67 = var37;
            Integer var66 = var36;
            Function0 var331 = var118;
            boolean var320 = var10004;
            boolean var309 = var10003;
            LikeStatus var298 = var10002;
            boolean var287 = var10001;
            Song var276 = var462;
            int var233/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuFor$10 */ = 0;
            Function0 var71 = DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$9$0;
            var462 = var276;
            var10001 = var287;
            var10002 = var298;
            var10003 = var309;
            var10004 = var320;
            var10005 = var331;
            var10006 = var66;
            var10007 = var67;
            var10008 = var68;
            var10009 = var69;
            var10010 = var70;
            Object value$iv = var71;
            var138.updateRememberedValue(value$iv);
            var10011 = (Function0)value$iv;
         }

         var118 = var10011;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10011 = var118;
         ComposerKt.sourceInformationMarkerStart($composer, 1816681584, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         var138 = $composer;
         invalid$iv = ($dirty & 896) == 256 | $composer.changedInstance(song) | ($dirty & 3670016) == 1048576;
         $i$f$cache = 0;
         it$iv = var138.rememberedValue();
         var214/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10012;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10012 = (Function0)it$iv;
         } else {
            Function0 var392 = var118;
            Function0 var382 = var10010;
            Function0 var372 = var10009;
            Function0 var362 = var10008;
            boolean var352 = var10007;
            Integer var342 = var10006;
            Function0 var332 = var10005;
            boolean var321 = var10004;
            boolean var310 = var10003;
            LikeStatus var299 = var10002;
            boolean var288 = var10001;
            Song var277 = var462;
            int var234/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuFor$11 */ = 0;
            Function0 var72 = DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$10$0;
            var462 = var277;
            var10001 = var288;
            var10002 = var299;
            var10003 = var310;
            var10004 = var321;
            var10005 = var332;
            var10006 = var342;
            var10007 = var352;
            var10008 = var362;
            var10009 = var372;
            var10010 = var382;
            var10011 = var392;
            Object value$iv = var72;
            var138.updateRememberedValue(value$iv);
            var10012 = (Function0)value$iv;
         }

         var118 = var10012;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10012 = var118;
         ComposerKt.sourceInformationMarkerStart($composer, 1816683659, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         var138 = $composer;
         invalid$iv = ($dirty & 896) == 256 | $composer.changedInstance(song) | ($dirty & 3670016) == 1048576;
         $i$f$cache = 0;
         it$iv = var138.rememberedValue();
         var214/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10013;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10013 = (Function0)it$iv;
         } else {
            Function0 var402 = var118;
            Function0 var393 = var10011;
            Function0 var383 = var10010;
            Function0 var373 = var10009;
            Function0 var363 = var10008;
            boolean var353 = var10007;
            Integer var343 = var10006;
            Function0 var333 = var10005;
            boolean var322 = var10004;
            boolean var311 = var10003;
            LikeStatus var300 = var10002;
            boolean var289 = var10001;
            Song var278 = var462;
            int var235/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuFor$12 */ = 0;
            Function0 var73 = DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$11$0;
            var462 = var278;
            var10001 = var289;
            var10002 = var300;
            var10003 = var311;
            var10004 = var322;
            var10005 = var333;
            var10006 = var343;
            var10007 = var353;
            var10008 = var363;
            var10009 = var373;
            var10010 = var383;
            var10011 = var393;
            var10012 = var402;
            Object value$iv = var73;
            var138.updateRememberedValue(value$iv);
            var10013 = (Function0)value$iv;
         }

         var118 = var10013;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10013 = var118;
         ComposerKt.sourceInformationMarkerStart($composer, 1816687949, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         var138 = $composer;
         invalid$iv = ($dirty & 896) == 256 | $composer.changedInstance(song) | ($dirty & 3670016) == 1048576;
         $i$f$cache = 0;
         it$iv = var138.rememberedValue();
         var214/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10014;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10014 = (Function0)it$iv;
         } else {
            Function0 var411 = var118;
            Function0 var403 = var10012;
            Function0 var394 = var10011;
            Function0 var384 = var10010;
            Function0 var374 = var10009;
            Function0 var364 = var10008;
            boolean var354 = var10007;
            Integer var344 = var10006;
            Function0 var334 = var10005;
            boolean var323 = var10004;
            boolean var312 = var10003;
            LikeStatus var301 = var10002;
            boolean var290 = var10001;
            Song var279 = var462;
            int var236/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuFor$13 */ = 0;
            Function0 var74 = DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$12$0;
            var462 = var279;
            var10001 = var290;
            var10002 = var301;
            var10003 = var312;
            var10004 = var323;
            var10005 = var334;
            var10006 = var344;
            var10007 = var354;
            var10008 = var364;
            var10009 = var374;
            var10010 = var384;
            var10011 = var394;
            var10012 = var403;
            var10013 = var411;
            Object value$iv = var74;
            var138.updateRememberedValue(value$iv);
            var10014 = (Function0)value$iv;
         }

         var118 = var10014;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10014 = var118;
         ComposerKt.sourceInformationMarkerStart($composer, 1816689931, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         var138 = $composer;
         invalid$iv = ($dirty & 896) == 256 | $composer.changedInstance(song) | ($dirty & 3670016) == 1048576;
         $i$f$cache = 0;
         it$iv = var138.rememberedValue();
         var214/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10015;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10015 = (Function0)it$iv;
         } else {
            Function0 var419 = var118;
            Function0 var412 = var10013;
            Function0 var404 = var10012;
            Function0 var395 = var10011;
            Function0 var385 = var10010;
            Function0 var375 = var10009;
            Function0 var365 = var10008;
            boolean var355 = var10007;
            Integer var345 = var10006;
            Function0 var335 = var10005;
            boolean var324 = var10004;
            boolean var313 = var10003;
            LikeStatus var302 = var10002;
            boolean var291 = var10001;
            Song var280 = var462;
            int var237/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuFor$14 */ = 0;
            Function0 var75 = DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$13$0;
            var462 = var280;
            var10001 = var291;
            var10002 = var302;
            var10003 = var313;
            var10004 = var324;
            var10005 = var335;
            var10006 = var345;
            var10007 = var355;
            var10008 = var365;
            var10009 = var375;
            var10010 = var385;
            var10011 = var395;
            var10012 = var404;
            var10013 = var412;
            var10014 = var419;
            Object value$iv = var75;
            var138.updateRememberedValue(value$iv);
            var10015 = (Function0)value$iv;
         }

         var118 = var10015;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10015 = var118;
         ComposerKt.sourceInformationMarkerStart($composer, 1816691917, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         var138 = $composer;
         invalid$iv = ($dirty & 896) == 256 | $composer.changedInstance(song) | ($dirty & 3670016) == 1048576;
         $i$f$cache = 0;
         it$iv = var138.rememberedValue();
         var214/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10016;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10016 = (Function0)it$iv;
         } else {
            Function0 var426 = var118;
            Function0 var420 = var10014;
            Function0 var413 = var10013;
            Function0 var405 = var10012;
            Function0 var396 = var10011;
            Function0 var386 = var10010;
            Function0 var376 = var10009;
            Function0 var366 = var10008;
            boolean var356 = var10007;
            Integer var346 = var10006;
            Function0 var336 = var10005;
            boolean var325 = var10004;
            boolean var314 = var10003;
            LikeStatus var303 = var10002;
            boolean var292 = var10001;
            Song var281 = var462;
            int var238/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuFor$15 */ = 0;
            Function0 var76 = DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$14$0;
            var462 = var281;
            var10001 = var292;
            var10002 = var303;
            var10003 = var314;
            var10004 = var325;
            var10005 = var336;
            var10006 = var346;
            var10007 = var356;
            var10008 = var366;
            var10009 = var376;
            var10010 = var386;
            var10011 = var396;
            var10012 = var405;
            var10013 = var413;
            var10014 = var420;
            var10015 = var426;
            Object value$iv = var76;
            var138.updateRememberedValue(value$iv);
            var10016 = (Function0)value$iv;
         }

         var118 = var10016;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10016 = var118;
         ComposerKt.sourceInformationMarkerStart($composer, 1816693936, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         var138 = $composer;
         invalid$iv = ($dirty & 896) == 256 | ($dirty & 3670016) == 1048576;
         $i$f$cache = 0;
         it$iv = var138.rememberedValue();
         var214/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10017;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10017 = (Function1)it$iv;
         } else {
            Function0 var432 = var118;
            Function0 var427 = var10015;
            Function0 var421 = var10014;
            Function0 var414 = var10013;
            Function0 var406 = var10012;
            Function0 var397 = var10011;
            Function0 var387 = var10010;
            Function0 var377 = var10009;
            Function0 var367 = var10008;
            boolean var357 = var10007;
            Integer var347 = var10006;
            Function0 var337 = var10005;
            boolean var326 = var10004;
            boolean var315 = var10003;
            LikeStatus var304 = var10002;
            boolean var293 = var10001;
            Song var282 = var462;
            int var239/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuFor$16 */ = 0;
            Function1 var77 = DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$15$0;
            var462 = var282;
            var10001 = var293;
            var10002 = var304;
            var10003 = var315;
            var10004 = var326;
            var10005 = var337;
            var10006 = var347;
            var10007 = var357;
            var10008 = var367;
            var10009 = var377;
            var10010 = var387;
            var10011 = var397;
            var10012 = var406;
            var10013 = var414;
            var10014 = var421;
            var10015 = var427;
            var10016 = var432;
            Object value$iv = var77;
            var138.updateRememberedValue(value$iv);
            var10017 = (Function1)value$iv;
         }

         Function1 var126 = var10017;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10017 = var126;
         ComposerKt.sourceInformationMarkerStart($composer, 1816696081, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         var138 = $composer;
         invalid$iv = ($dirty & 896) == 256 | ($dirty & 3670016) == 1048576;
         $i$f$cache = 0;
         it$iv = var138.rememberedValue();
         var214/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10018;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10018 = (Function1)it$iv;
         } else {
            Function1 var437 = var126;
            Function0 var433 = var10016;
            Function0 var428 = var10015;
            Function0 var422 = var10014;
            Function0 var415 = var10013;
            Function0 var407 = var10012;
            Function0 var398 = var10011;
            Function0 var388 = var10010;
            Function0 var378 = var10009;
            Function0 var368 = var10008;
            boolean var358 = var10007;
            Integer var348 = var10006;
            Function0 var338 = var10005;
            boolean var327 = var10004;
            boolean var316 = var10003;
            LikeStatus var305 = var10002;
            boolean var294 = var10001;
            Song var283 = var462;
            int var240/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuFor$17 */ = 0;
            Function1 var78 = DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$16$0;
            var462 = var283;
            var10001 = var294;
            var10002 = var305;
            var10003 = var316;
            var10004 = var327;
            var10005 = var338;
            var10006 = var348;
            var10007 = var358;
            var10008 = var368;
            var10009 = var378;
            var10010 = var388;
            var10011 = var398;
            var10012 = var407;
            var10013 = var415;
            var10014 = var422;
            var10015 = var428;
            var10016 = var433;
            var10017 = var437;
            Object value$iv = var78;
            var138.updateRememberedValue(value$iv);
            var10018 = (Function1)value$iv;
         }

         Function1 var127 = var10018;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10018 = var127;
         ComposerKt.sourceInformationMarkerStart($composer, 1816698251, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         var138 = $composer;
         invalid$iv = ($dirty & 896) == 256 | ($dirty & 3670016) == 1048576;
         $i$f$cache = 0;
         it$iv = var138.rememberedValue();
         var214/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10019;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10019 = (Function1)it$iv;
         } else {
            Function1 var441 = var127;
            Function1 var438 = var10017;
            Function0 var434 = var10016;
            Function0 var429 = var10015;
            Function0 var423 = var10014;
            Function0 var416 = var10013;
            Function0 var408 = var10012;
            Function0 var399 = var10011;
            Function0 var389 = var10010;
            Function0 var379 = var10009;
            Function0 var369 = var10008;
            boolean var359 = var10007;
            Integer var349 = var10006;
            Function0 var339 = var10005;
            boolean var328 = var10004;
            boolean var317 = var10003;
            LikeStatus var306 = var10002;
            boolean var295 = var10001;
            Song var284 = var462;
            int var241/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuFor$18 */ = 0;
            Function1 var79 = DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$17$0;
            var462 = var284;
            var10001 = var295;
            var10002 = var306;
            var10003 = var317;
            var10004 = var328;
            var10005 = var339;
            var10006 = var349;
            var10007 = var359;
            var10008 = var369;
            var10009 = var379;
            var10010 = var389;
            var10011 = var399;
            var10012 = var408;
            var10013 = var416;
            var10014 = var423;
            var10015 = var429;
            var10016 = var434;
            var10017 = var438;
            var10018 = var441;
            Object value$iv = var79;
            var138.updateRememberedValue(value$iv);
            var10019 = (Function1)value$iv;
         }

         Function1 var128 = var10019;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10019 = var128;
         ComposerKt.sourceInformationMarkerStart($composer, 1816700398, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         var138 = $composer;
         invalid$iv = ($dirty & 896) == 256 | ($dirty & 3670016) == 1048576;
         $i$f$cache = 0;
         it$iv = var138.rememberedValue();
         var214/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10020;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10020 = (Function0)it$iv;
         } else {
            Function1 var444 = var128;
            Function1 var442 = var10018;
            Function1 var439 = var10017;
            Function0 var435 = var10016;
            Function0 var430 = var10015;
            Function0 var424 = var10014;
            Function0 var417 = var10013;
            Function0 var409 = var10012;
            Function0 var400 = var10011;
            Function0 var390 = var10010;
            Function0 var380 = var10009;
            Function0 var370 = var10008;
            boolean var360 = var10007;
            Integer var350 = var10006;
            Function0 var340 = var10005;
            boolean var329 = var10004;
            boolean var318 = var10003;
            LikeStatus var307 = var10002;
            boolean var296 = var10001;
            Song var285 = var462;
            int var242/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuFor$19 */ = 0;
            Function0 var80 = DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$18$0;
            var462 = var285;
            var10001 = var296;
            var10002 = var307;
            var10003 = var318;
            var10004 = var329;
            var10005 = var340;
            var10006 = var350;
            var10007 = var360;
            var10008 = var370;
            var10009 = var380;
            var10010 = var390;
            var10011 = var400;
            var10012 = var409;
            var10013 = var417;
            var10014 = var424;
            var10015 = var430;
            var10016 = var435;
            var10017 = var439;
            var10018 = var442;
            var10019 = var444;
            Object value$iv = var80;
            var138.updateRememberedValue(value$iv);
            var10020 = (Function0)value$iv;
         }

         var118 = var10020;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10020 = var118;
         ComposerKt.sourceInformationMarkerStart($composer, 1816702312, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         var138 = $composer;
         invalid$iv = ($dirty & 896) == 256 | $composer.changedInstance(song) | ($dirty & 3670016) == 1048576;
         $i$f$cache = 0;
         it$iv = var138.rememberedValue();
         var214/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10021;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10021 = it$iv;
         } else {
            Function0 var446 = var118;
            Function1 var445 = var10019;
            Function1 var443 = var10018;
            Function1 var440 = var10017;
            Function0 var436 = var10016;
            Function0 var431 = var10015;
            Function0 var425 = var10014;
            Function0 var418 = var10013;
            Function0 var410 = var10012;
            Function0 var401 = var10011;
            Function0 var391 = var10010;
            Function0 var381 = var10009;
            Function0 var371 = var10008;
            boolean var361 = var10007;
            Integer var351 = var10006;
            Function0 var341 = var10005;
            boolean var330 = var10004;
            boolean var319 = var10003;
            LikeStatus var308 = var10002;
            boolean var297 = var10001;
            Song var286 = var462;
            int var243/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenuFor$20 */ = 0;
            Function0 var81 = DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$19$0;
            var462 = var286;
            var10001 = var297;
            var10002 = var308;
            var10003 = var319;
            var10004 = var330;
            var10005 = var341;
            var10006 = var351;
            var10007 = var361;
            var10008 = var371;
            var10009 = var381;
            var10010 = var391;
            var10011 = var401;
            var10012 = var410;
            var10013 = var418;
            var10014 = var425;
            var10015 = var431;
            var10016 = var436;
            var10017 = var440;
            var10018 = var443;
            var10019 = var445;
            var10020 = var446;
            Object value$iv = var81;
            var138.updateRememberedValue(value$iv);
            var10021 = value$iv;
         }

         var118 = (Function0)var10021;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DesktopSongMenu(
            var462,
            var10001,
            var10002,
            var10003,
            var10004,
            var10005,
            var10006,
            var10007,
            var10008,
            var10009,
            var10010,
            var10011,
            var10012,
            var10013,
            var10014,
            var10015,
            var10016,
            var10017,
            var10018,
            var10019,
            var10020,
            var118,
            fromPlayer,
            var86,
            var88,
            var92,
            showingTranslation,
            translateEnabled,
            var97,
            showingRomanization,
            romanizeEnabled,
            lyricsProviders,
            onSelectLyricsProvider,
            onSearchLyrics,
            lyricsOffsetMs,
            onSetLyricsOffset,
            var103,
            var110,
            close,
            $composer,
            14 & $dirty,
            14 & $dirty >> 9,
            896 & $dirty >> 15 | 3670016 & $dirty1 << 15 | 29360128 & $dirty1 << 15 | 1879048192 & $dirty1 << 15,
            14 & $dirty1 >> 15
               | 112 & $dirty1 >> 15
               | 896 & $dirty1 >> 15
               | 7168 & $dirty1 >> 15
               | 57344 & $dirty1 >> 15
               | 458752 & $dirty2 << 15
               | 234881024 & $dirty << 6,
            0,
            0
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var83 = $composer.endRestartGroup();
      if (var83 != null) {
         var83.updateScope(DesktopSongMenuUiKt::DesktopSongMenuFor$lambda$20);
      }
   }

   @FunctionKeyMeta(key = 1276640316, startOffset = 12287, endOffset = 26022)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopSongMenu(
      @NotNull Song song,
      boolean signedIn,
      @NotNull LikeStatus likeStatus,
      boolean downloaded,
      boolean downloadInProgress,
      @NotNull Function0<Unit> onRemoveDownload,
      @Nullable Integer sleepTimerMinutes,
      boolean sleepAfterTrack,
      @Nullable Function0<Unit> onRevertToOriginal,
      @Nullable Function0<Unit> onUpgradeQuality,
      @NotNull Function0<Unit> onToggleLike,
      @NotNull Function0<Unit> onToggleDislike,
      @NotNull Function0<Unit> onAddToPlaylist,
      @NotNull Function0<Unit> onDownload,
      @NotNull Function0<Unit> onStartRadio,
      @NotNull Function0<Unit> onPlayNext,
      @NotNull Function0<Unit> onAddToQueue,
      @Nullable Function1<? super String, Unit> onOpenAlbum,
      @Nullable Function1<? super String, Unit> onOpenArtist,
      @NotNull Function1<? super Integer, Unit> onSleepTimer,
      @NotNull Function0<Unit> onSleepAfterTrack,
      @NotNull Function0<Unit> onShare,
      boolean fromPlayer,
      @Nullable Function0<Unit> onShowLyrics,
      @Nullable Function0<Unit> onShowQueue,
      @Nullable Function0<Unit> onTranslate,
      boolean showingTranslation,
      boolean translateEnabled,
      @Nullable Function0<Unit> onRomanize,
      boolean showingRomanization,
      boolean romanizeEnabled,
      @Nullable List<DesktopLyricsProviderRow> lyricsProviders,
      @Nullable Function1<? super String, Unit> onSelectLyricsProvider,
      @Nullable Function2<? super String, ? super String, Unit> onSearchLyrics,
      int lyricsOffsetMs,
      @Nullable Function1<? super Integer, Unit> onSetLyricsOffset,
      @Nullable Function0<Unit> onListenTogether,
      @Nullable Function0<Unit> onRemoveFromPlaylist,
      @NotNull Function0<Unit> onDismiss,
      @Nullable Composer $composer,
      int $changed,
      int $changed1,
      int $changed2,
      int $changed3,
      int var44,
      int var45
   ) {
      Intrinsics.checkNotNullParameter(song, "song");
      Intrinsics.checkNotNullParameter(likeStatus, "likeStatus");
      Intrinsics.checkNotNullParameter(onRemoveDownload, "onRemoveDownload");
      Intrinsics.checkNotNullParameter(onToggleLike, "onToggleLike");
      Intrinsics.checkNotNullParameter(onToggleDislike, "onToggleDislike");
      Intrinsics.checkNotNullParameter(onAddToPlaylist, "onAddToPlaylist");
      Intrinsics.checkNotNullParameter(onDownload, "onDownload");
      Intrinsics.checkNotNullParameter(onStartRadio, "onStartRadio");
      Intrinsics.checkNotNullParameter(onPlayNext, "onPlayNext");
      Intrinsics.checkNotNullParameter(onAddToQueue, "onAddToQueue");
      Intrinsics.checkNotNullParameter(onSleepTimer, "onSleepTimer");
      Intrinsics.checkNotNullParameter(onSleepAfterTrack, "onSleepAfterTrack");
      Intrinsics.checkNotNullParameter(onShare, "onShare");
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(1276640316);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopSongMenu)N(song,signedIn,likeStatus,downloaded,downloadInProgress,onRemoveDownload,sleepTimerMinutes,sleepAfterTrack,onRevertToOriginal,onUpgradeQuality,onToggleLike,onToggleDislike,onAddToPlaylist,onDownload,onStartRadio,onPlayNext,onAddToQueue,onOpenAlbum,onOpenArtist,onSleepTimer,onSleepAfterTrack,onShare,fromPlayer,onShowLyrics,onShowQueue,onTranslate,showingTranslation,translateEnabled,onRomanize,showingRomanization,romanizeEnabled,lyricsProviders,onSelectLyricsProvider,onSearchLyrics,lyricsOffsetMs,onSetLyricsOffset,onListenTogether,onRemoveFromPlaylist,onDismiss)327@14763L34,328@14831L34,329@14897L34,336@15269L10751,336@15227L10793:DesktopSongMenuUi.kt#crriy5"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      int $dirty2 = $changed2;
      int $dirty3 = $changed3;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(signedIn) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(likeStatus.ordinal()) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(downloaded) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(downloadInProgress) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onRemoveDownload) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(sleepTimerMinutes) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(sleepAfterTrack) ? 8388608 : 4194304;
      }

      if (($changed & 100663296) == 0) {
         $dirty |= $composer.changedInstance(onRevertToOriginal) ? 67108864 : 33554432;
      }

      if (($changed & 805306368) == 0) {
         $dirty |= $composer.changedInstance(onUpgradeQuality) ? 536870912 : 268435456;
      }

      if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changedInstance(onToggleLike) ? 4 : 2;
      }

      if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changedInstance(onToggleDislike) ? 32 : 16;
      }

      if (($changed1 & 384) == 0) {
         $dirty1 |= $composer.changedInstance(onAddToPlaylist) ? 256 : 128;
      }

      if (($changed1 & 3072) == 0) {
         $dirty1 |= $composer.changedInstance(onDownload) ? 2048 : 1024;
      }

      if (($changed1 & 24576) == 0) {
         $dirty1 |= $composer.changedInstance(onStartRadio) ? 16384 : 8192;
      }

      if (($changed1 & 196608) == 0) {
         $dirty1 |= $composer.changedInstance(onPlayNext) ? 131072 : 65536;
      }

      if (($changed1 & 1572864) == 0) {
         $dirty1 |= $composer.changedInstance(onAddToQueue) ? 1048576 : 524288;
      }

      if (($changed1 & 12582912) == 0) {
         $dirty1 |= $composer.changedInstance(onOpenAlbum) ? 8388608 : 4194304;
      }

      if (($changed1 & 100663296) == 0) {
         $dirty1 |= $composer.changedInstance(onOpenArtist) ? 67108864 : 33554432;
      }

      if (($changed1 & 805306368) == 0) {
         $dirty1 |= $composer.changedInstance(onSleepTimer) ? 536870912 : 268435456;
      }

      if (($changed2 & 6) == 0) {
         $dirty2 |= $composer.changedInstance(onSleepAfterTrack) ? 4 : 2;
      }

      if (($changed2 & 48) == 0) {
         $dirty2 |= $composer.changedInstance(onShare) ? 32 : 16;
      }

      if ((var44 & 4194304) != 0) {
         $dirty2 |= 384;
      } else if (($changed2 & 384) == 0) {
         $dirty2 |= $composer.changed(fromPlayer) ? 256 : 128;
      }

      if ((var44 & 8388608) != 0) {
         $dirty2 |= 3072;
      } else if (($changed2 & 3072) == 0) {
         $dirty2 |= $composer.changedInstance(onShowLyrics) ? 2048 : 1024;
      }

      if ((var44 & 16777216) != 0) {
         $dirty2 |= 24576;
      } else if (($changed2 & 24576) == 0) {
         $dirty2 |= $composer.changedInstance(onShowQueue) ? 16384 : 8192;
      }

      if ((var44 & 33554432) != 0) {
         $dirty2 |= 196608;
      } else if (($changed2 & 196608) == 0) {
         $dirty2 |= $composer.changedInstance(onTranslate) ? 131072 : 65536;
      }

      if ((var44 & 67108864) != 0) {
         $dirty2 |= 1572864;
      } else if (($changed2 & 1572864) == 0) {
         $dirty2 |= $composer.changed(showingTranslation) ? 1048576 : 524288;
      }

      if ((var44 & 134217728) != 0) {
         $dirty2 |= 12582912;
      } else if (($changed2 & 12582912) == 0) {
         $dirty2 |= $composer.changed(translateEnabled) ? 8388608 : 4194304;
      }

      if ((var44 & 268435456) != 0) {
         $dirty2 |= 100663296;
      } else if (($changed2 & 100663296) == 0) {
         $dirty2 |= $composer.changedInstance(onRomanize) ? 67108864 : 33554432;
      }

      if ((var44 & 536870912) != 0) {
         $dirty2 |= 805306368;
      } else if (($changed2 & 805306368) == 0) {
         $dirty2 |= $composer.changed(showingRomanization) ? 536870912 : 268435456;
      }

      if ((var44 & 1073741824) != 0) {
         $dirty3 |= 6;
      } else if (($changed3 & 6) == 0) {
         $dirty3 |= $composer.changed(romanizeEnabled) ? 4 : 2;
      }

      if ((var45 & 1) != 0) {
         $dirty3 |= 48;
      } else if (($changed3 & 48) == 0) {
         $dirty3 |= $composer.changedInstance(lyricsProviders) ? 32 : 16;
      }

      if ((var45 & 2) != 0) {
         $dirty3 |= 384;
      } else if (($changed3 & 384) == 0) {
         $dirty3 |= $composer.changedInstance(onSelectLyricsProvider) ? 256 : 128;
      }

      if ((var45 & 4) != 0) {
         $dirty3 |= 3072;
      } else if (($changed3 & 3072) == 0) {
         $dirty3 |= $composer.changedInstance(onSearchLyrics) ? 2048 : 1024;
      }

      if ((var45 & 8) != 0) {
         $dirty3 |= 24576;
      } else if (($changed3 & 24576) == 0) {
         $dirty3 |= $composer.changed(lyricsOffsetMs) ? 16384 : 8192;
      }

      if ((var45 & 16) != 0) {
         $dirty3 |= 196608;
      } else if (($changed3 & 196608) == 0) {
         $dirty3 |= $composer.changedInstance(onSetLyricsOffset) ? 131072 : 65536;
      }

      if ((var45 & 32) != 0) {
         $dirty3 |= 1572864;
      } else if (($changed3 & 1572864) == 0) {
         $dirty3 |= $composer.changedInstance(onListenTogether) ? 1048576 : 524288;
      }

      if ((var45 & 64) != 0) {
         $dirty3 |= 12582912;
      } else if (($changed3 & 12582912) == 0) {
         $dirty3 |= $composer.changedInstance(onRemoveFromPlaylist) ? 8388608 : 4194304;
      }

      if (($changed3 & 100663296) == 0) {
         $dirty3 |= $composer.changedInstance(onDismiss) ? 67108864 : 33554432;
      }

      if ($composer.shouldExecute(
         ($dirty & 306783379) != 306783378 || ($dirty1 & 306783379) != 306783378 || ($dirty2 & 306783379) != 306783378 || ($dirty3 & 38347923) != 38347922,
         $dirty & 1
      )) {
         if ((var44 & 4194304) != 0) {
            fromPlayer = false;
         }

         if ((var44 & 8388608) != 0) {
            onShowLyrics = null;
         }

         if ((var44 & 16777216) != 0) {
            onShowQueue = null;
         }

         if ((var44 & 33554432) != 0) {
            onTranslate = null;
         }

         if ((var44 & 67108864) != 0) {
            showingTranslation = false;
         }

         if ((var44 & 134217728) != 0) {
            translateEnabled = true;
         }

         if ((var44 & 268435456) != 0) {
            onRomanize = null;
         }

         if ((var44 & 536870912) != 0) {
            showingRomanization = false;
         }

         if ((var44 & 1073741824) != 0) {
            romanizeEnabled = true;
         }

         if ((var45 & 1) != 0) {
            lyricsProviders = CollectionsKt.emptyList();
         }

         if ((var45 & 2) != 0) {
            onSelectLyricsProvider = null;
         }

         if ((var45 & 4) != 0) {
            onSearchLyrics = null;
         }

         if ((var45 & 8) != 0) {
            lyricsOffsetMs = 0;
         }

         if ((var45 & 16) != 0) {
            onSetLyricsOffset = null;
         }

         if ((var45 & 32) != 0) {
            onListenTogether = null;
         }

         if ((var45 & 64) != 0) {
            onRemoveFromPlaylist = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1276640316, $dirty, $dirty1, "com.music.bitchord.desktop.DesktopSongMenu (DesktopSongMenuUi.kt:326)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -1509223714, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer pickingLyricsOffset$delegate = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = pickingLyricsOffset$delegate.rememberedValue();
         int var56/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var57/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenu$pickingSleepTimer$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            pickingLyricsOffset$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState pickingLyricsProvider$delegate = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState pickingSleepTimer$delegate = pickingLyricsProvider$delegate;
         ComposerKt.sourceInformationMarkerStart($composer, -1509221538, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer var64 = $composer;
         boolean invalid$ivx = false;
         it$iv = 0;
         var56/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var64.rememberedValue();
         int var76/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (var56/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var58/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenu$pickingLyricsProvider$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            var64.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var56/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         MutableState var62 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         pickingLyricsProvider$delegate = var62;
         ComposerKt.sourceInformationMarkerStart($composer, -1509219426, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer var68 = $composer;
         it$iv = false;
         var56/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         var76/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var68.rememberedValue();
         int var79/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (var76/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ == Composer.Companion.getEmpty()) {
            int var59/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenu$pickingLyricsOffset$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            var68.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var76/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
         }

         MutableState var65 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState pickingLyricsOffset$delegatex = var65;
         invalid$iv = likeStatus == LikeStatus.LIKE;
         invalid$ivx = likeStatus == LikeStatus.DISLIKE;
         it$iv = song.getLocalUri() != null;
         DesktopMenuSurface(
            onDismiss,
            ComposableLambdaKt.rememberComposableLambda(1543464476, true, DesktopSongMenuUiKt::DesktopSongMenu$lambda$9, $composer, 54),
            $composer,
            48 | 14 & $dirty3 >> 24
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var83 = $composer.endRestartGroup();
      if (var83 != null) {
         var83.updateScope(DesktopSongMenuUiKt::DesktopSongMenu$lambda$10);
      }
   }

   private static final String sleepTimerLabel(Integer minutes, boolean afterTrack) {
      return afterTrack ? "End of track" : (minutes != null ? minutes + " min" : "");
   }

   @FunctionKeyMeta(key = -1778768533, startOffset = 26526, endOffset = 27815)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DesktopLyricsSearchForm(
      String initialTitle, String initialArtist, Function2<? super String, ? super String, Unit> onSearch, Composer $composer, int $changed
   ) {
      $composer = $composer.startRestartGroup(-1778768533);
      ComposerKt.sourceInformation(
         $composer, "C(DesktopLyricsSearchForm)N(initialTitle,initialArtist,onSearch)571@26684L41,572@26744L42,573@26791L1022:DesktopSongMenuUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(initialTitle) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(initialArtist) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onSearch) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1778768533, $dirty, -1, "com.music.bitchord.desktop.DesktopLyricsSearchForm (DesktopSongMenuUi.kt:570)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, 428692, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer modifier$iv = $composer;
         boolean invalid$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv = modifier$iv.rememberedValue();
         int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var13/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopLyricsSearchForm$title$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(initialTitle, null, 2, null);
            modifier$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState artist$delegate = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState title$delegate = artist$delegate;
         ComposerKt.sourceInformationMarkerStart($composer, 430613, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer var79 = $composer;
         boolean invalid$ivx = (boolean)0;
         it$iv = 0;
         var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var79.rememberedValue();
         int var91/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var93/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopLyricsSearchForm$artist$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(initialArtist, null, 2, null);
            var79.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         MutableState var75 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         artist$delegate = var75;
         Modifier var118 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 12;
         invalid$iv = (boolean)0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         int $this$dp$ivx = 6;
         invalid$iv = (boolean)0;
         Modifier var78 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var118, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
         );
         invalid$iv = (boolean)10;
         invalid$ivx = (boolean)0;
         Vertical var83 = Arrangement.INSTANCE.spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */(invalid$iv));
         it$iv = $composer;
         byte var90 = 54;
         var91/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            (Composer)it$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(var83, horizontalAlignment$iv, (Composer)it$iv, 14 & var90 >> 3 | 112 & var90 >> 3);
         Modifier var95 = var78;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = (Composer)it$iv;
         int $changed$iv$iv = 112 & var90 << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var95);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = $composer$iv$iv;
         int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$iv.startReusableNode();
         if ($composer$iv$iv$iv.getInserting()) {
            $composer$iv$iv$iv.createNode(factory$iv$iv$iv);
         } else {
            $composer$iv$iv$iv.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$iv);
         int var28/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var31/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & var90 >> 6;
         Composer $composerx = $composer$iv;
         ColumnScope $this$DesktopLyricsSearchForm_u24lambda_u246 = ColumnScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Column-DesktopSongMenuUiKt$DesktopLyricsSearchForm$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -1425594715, "C581@27052L14,579@26978L254,588@27316L15,586@27241L260,593@27510L297:DesktopSongMenuUi.kt#crriy5"
         );
         String modifier$ivx = DesktopLyricsSearchForm$lambda$1(title$delegate);
         Modifier horizontalArrangement$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         String var119 = modifier$ivx;
         ComposerKt.sourceInformationMarkerStart($composerx, 369656623, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer $composer$ivx = $composerx;
         boolean invalid$ivxx = (boolean)0;
         int $i$f$cachex = 0;
         Object it$ivx = $composer$ivx.rememberedValue();
         int var42/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         Object var124;
         if (it$ivx == Composer.Companion.getEmpty()) {
            String var43 = modifier$ivx;
            int var44/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopLyricsSearchForm$1$1 */ = 0;
            var124 = DesktopSongMenuUiKt::DesktopLyricsSearchForm$lambda$6$0$0;
            var119 = var43;
            Object value$iv = var124;
            $composer$ivx.updateRememberedValue(value$iv);
            var124 = (Function1)value$iv;
         } else {
            var124 = (Function1)it$ivx;
         }

         Function1 verticalAlignment$iv = var124;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         OutlinedTextFieldKt.OutlinedTextField(
            var119,
            verticalAlignment$iv,
            horizontalArrangement$iv,
            false,
            false,
            null,
            ComposableSingletons$DesktopSongMenuUiKt.INSTANCE.getLambda$_493993989$desktopApp/* $VF was: getLambda$-493993989$desktopApp */(),
            null,
            null,
            null,
            null,
            null,
            null,
            false,
            null,
            null,
            null,
            true,
            0,
            0,
            null,
            null,
            null,
            $composerx,
            1573296,
            12582912,
            0,
            8257464
         );
         modifier$ivx = DesktopLyricsSearchForm$lambda$4(artist$delegate);
         horizontalArrangement$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         String var120 = modifier$ivx;
         ComposerKt.sourceInformationMarkerStart($composerx, 369665072, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         $composer$ivx = $composerx;
         invalid$ivxx = (boolean)0;
         $i$f$cachex = 0;
         it$ivx = $composer$ivx.rememberedValue();
         var42/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (it$ivx == Composer.Companion.getEmpty()) {
            String var110 = modifier$ivx;
            int var111/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopLyricsSearchForm$1$2 */ = 0;
            var124 = DesktopSongMenuUiKt::DesktopLyricsSearchForm$lambda$6$1$0;
            var120 = var110;
            Object value$iv = var124;
            $composer$ivx.updateRememberedValue(value$iv);
            var124 = (Function1)value$iv;
         } else {
            var124 = (Function1)it$ivx;
         }

         verticalAlignment$iv = var124;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         OutlinedTextFieldKt.OutlinedTextField(
            var120,
            verticalAlignment$iv,
            horizontalArrangement$iv,
            false,
            false,
            null,
            ComposableSingletons$DesktopSongMenuUiKt.INSTANCE.getLambda$773775282$desktopApp(),
            null,
            null,
            null,
            null,
            null,
            null,
            false,
            null,
            null,
            null,
            true,
            0,
            0,
            null,
            null,
            null,
            $composerx,
            1573296,
            12582912,
            0,
            8257464
         );
         Modifier var97 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         androidx.compose.foundation.layout.Arrangement.Horizontal var99 = Arrangement.INSTANCE.getEnd();
         $composer$ivx = $composerx;
         invalid$ivxx = (boolean)54;
         $i$f$cachex = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$ivx = Alignment.Companion.getTop();
         it$ivx = RowKt.rowMeasurePolicy(var99, verticalAlignment$ivx, $composer$ivx, 14 & invalid$ivxx >> 3 | 112 & invalid$ivxx >> 3);
         Modifier var109 = var97;
         MeasurePolicy var112 = (MeasurePolicy)it$ivx;
         Composer var114 = $composer$ivx;
         int $changed$iv$ivx = 112 & invalid$ivxx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(var114, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var114, 0));
         CompositionLocalMap localMap$iv$ivx = var114.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier(var114, var109);
         Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$ivx = var114;
         int $changed$iv$iv$ivx = 6 | 896 & $changed$iv$ivx << 6;
         int $i$f$ReusableComposeNodex = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$ivx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$ivx.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$ivx.startReusableNode();
         if ($composer$iv$iv$ivx.getInserting()) {
            $composer$iv$iv$ivx.createNode(factory$iv$iv$ivx);
         } else {
            $composer$iv$iv$ivx.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivx);
         int var57/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, var112, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var60/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxx = 6 | 112 & invalid$ivxx >> 6;
         Composer $composerxx = $composer$ivxx;
         RowScope $this$DesktopLyricsSearchForm_u24lambda_u246_u242 = RowScopeInstance.INSTANCE;
         int var64/* $VF was: $i$a$-Row-DesktopSongMenuUiKt$DesktopLyricsSearchForm$1$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1789897014, "C597@27650L41,597@27629L168:DesktopSongMenuUi.kt#crriy5");
         ComposerKt.sourceInformationMarkerStart($composerxx, -219355506, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer $this$cache$iv = $composerxx;
         boolean invalid$ivxxx = ($dirty & 896) == 256;
         int $i$f$cachexx = 0;
         Object it$ivxx = $this$cache$iv.rememberedValue();
         int var69/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         Object var121;
         if (!invalid$ivxxx && it$ivxx != Composer.Companion.getEmpty()) {
            var121 = it$ivxx;
         } else {
            int var70/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopLyricsSearchForm$1$3$1 */ = 0;
            Object value$iv = DesktopSongMenuUiKt::DesktopLyricsSearchForm$lambda$6$2$0$0;
            $this$cache$iv.updateRememberedValue(value$iv);
            var121 = value$iv;
         }

         Function0 var72 = (Function0)var121;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ButtonKt.TextButton(
            var72,
            null,
            !StringsKt.isBlank(DesktopLyricsSearchForm$lambda$1(title$delegate)),
            null,
            null,
            null,
            null,
            null,
            null,
            ComposableSingletons$DesktopSongMenuUiKt.INSTANCE.getLambda$1009698754$desktopApp(),
            $composerxx,
            805306368,
            506
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var114);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd((Composer)it$iv);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var122 = $composer.endRestartGroup();
      if (var122 != null) {
         var122.updateScope(DesktopSongMenuUiKt::DesktopLyricsSearchForm$lambda$7);
      }
   }

   @FunctionKeyMeta(key = -1377823193, startOffset = 28136, endOffset = 29466)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DesktopLyricsOffsetControl(int currentMs, Function1<? super Integer, Unit> onChange, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1377823193);
      ComposerKt.sourceInformation($composer, "C(DesktopLyricsOffsetControl)N(currentMs,onChange)611@28214L1250:DesktopSongMenuUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(currentMs) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onChange) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1377823193, $dirty, -1, "com.music.bitchord.desktop.DesktopLyricsOffsetControl (DesktopSongMenuUi.kt:610)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 6;
         $i$f$getDp = 0;
         Modifier var79 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         $i$f$getDp = 8;
         int $i$f$getDpx = 0;
         Vertical var82 = Arrangement.INSTANCE.spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp));
         Composer $composer$iv = $composer;
         byte $changed$iv = 54;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            var82, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var79;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = $composer$iv;
         int $changed$iv$iv = 112 & $changed$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, modifier$iv$iv);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = $composer$iv$iv;
         int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$iv.startReusableNode();
         if ($composer$iv$iv$iv.getInserting()) {
            $composer$iv$iv$iv.createNode(factory$iv$iv$iv);
         } else {
            $composer$iv$iv$iv.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$iv);
         int var25/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var28/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$DesktopLyricsOffsetControl_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Column-DesktopSongMenuUiKt$DesktopLyricsOffsetControl$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1216527824, "C617@28400L782:DesktopSongMenuUi.kt#crriy5");
         Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         androidx.compose.ui.Alignment.Vertical horizontalArrangement$iv = Alignment.Companion.getCenterVertically();
         int $this$dp$ivx = 8;
         int $i$f$getDpxx = 0;
         HorizontalOrVertical verticalAlignment$iv = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         Modifier var86 = modifier$iv;
         androidx.compose.foundation.layout.Arrangement.Horizontal var88 = verticalAlignment$iv;
         androidx.compose.ui.Alignment.Vertical $i$f$Row = horizontalArrangement$iv;
         Composer measurePolicy$ivx = $composerx;
         short modifier$iv$ivx = 438;
         int $i$f$Rowx = 0;
         ComposerKt.sourceInformationMarkerStart(
            measurePolicy$ivx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$ivxx = RowKt.rowMeasurePolicy(var88, $i$f$Row, measurePolicy$ivx, 14 & modifier$iv$ivx >> 3 | 112 & modifier$iv$ivx >> 3);
         Modifier $changed$iv$ivx = var86;
         MeasurePolicy $i$f$Layoutx = measurePolicy$ivxx;
         Composer compositeKeyHash$iv$ivx = measurePolicy$ivx;
         int localMap$iv$ivx = 112 & modifier$iv$ivx << 3;
         int $i$f$Layoutxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            compositeKeyHash$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(compositeKeyHash$iv$ivx, 0));
         CompositionLocalMap localMap$iv$ivxx = compositeKeyHash$iv$ivx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier(compositeKeyHash$iv$ivx, $changed$iv$ivx);
         Function0 $i$f$ReusableComposeNodex = ComposeUiNode.Companion.getConstructor();
         Composer $this$Layout_u24lambda_u240$iv$ivx = compositeKeyHash$iv$ivx;
         int var53/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 6 | 896 & localMap$iv$ivx << 6;
         int $i$f$ReusableComposeNodexx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $this$Layout_u24lambda_u240$iv$ivx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($this$Layout_u24lambda_u240$iv$ivx.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $this$Layout_u24lambda_u240$iv$ivx.startReusableNode();
         if ($this$Layout_u24lambda_u240$iv$ivx.getInserting()) {
            $this$Layout_u24lambda_u240$iv$ivx.createNode($i$f$ReusableComposeNodex);
         } else {
            $this$Layout_u24lambda_u240$iv$ivx.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */($this$Layout_u24lambda_u240$iv$ivx);
         int var56/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, $i$f$Layoutx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changedxx = 14 & var53/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ >> 6;
         Composer $composer$ivxx = $this$Layout_u24lambda_u240$iv$ivx;
         int var59/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int var60/* $VF was: $i$a$-Row-DesktopSongMenuUiKt$DesktopLyricsOffsetControl$1$2 */ = 6 | 112 & modifier$iv$ivx >> 6;
         Composer $this$cache$iv = $composer$ivxx;
         RowScope $this$DesktopLyricsOffsetControl_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
         int var63/* $VF was: $i$a$-Row-DesktopSongMenuUiKt$DesktopLyricsOffsetControl$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $this$cache$iv, 498784272, "C622@28660L75,622@28590L145,629@28940L10,625@28748L266,632@29097L75,632@29027L145:DesktopSongMenuUi.kt#crriy5"
         );
         String var137 = "−";
         boolean var141 = currentMs > -5000;
         ComposerKt.sourceInformationMarkerStart($this$cache$iv, -122455784, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer it$iv = $this$cache$iv;
         boolean invalid$iv = ($dirty & 112) == 32 | ($dirty & 14) == 4;
         int $i$f$cache = 0;
         Object it$ivx = it$iv.rememberedValue();
         int var68/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$ivx != Composer.Companion.getEmpty()) {
            var10002 = it$ivx;
         } else {
            boolean var69 = var141;
            String var70 = "−";
            int var71/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopLyricsOffsetControl$1$1$1 */ = 0;
            Function0 var72 = DesktopSongMenuUiKt::DesktopLyricsOffsetControl$lambda$0$0$0$0;
            var137 = var70;
            var141 = var69;
            Object value$iv = var72;
            it$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function0 var74 = (Function0)var10002;
         ComposerKt.sourceInformationMarkerEnd($this$cache$iv);
         DesktopOffsetStepper(var137, var141, var74, $this$cache$iv, 6);
         String var135 = formatLyricsOffset(currentMs);
         Modifier var117 = RowScope.weight$default($this$DesktopLyricsOffsetControl_u24lambda_u240_u240, Modifier.Companion, 1.0F, false, 2, null);
         invalid$iv = (boolean)TextAlign.Companion.getCenter_e0LSkKk/* $VF was: getCenter-e0LSkKk */();
         TextStyle var123 = MaterialTheme.INSTANCE.getTypography($this$cache$iv, MaterialTheme.$stable).getTitleMedium();
         long var75 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var135,
            var117,
            var75,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            TextAlign.box_impl/* $VF was: box-impl */(invalid$iv),
            0L,
            0,
            false,
            0,
            0,
            null,
            var123,
            $this$cache$iv,
            384,
            0,
            130040
         );
         String var138 = "+";
         boolean var142 = currentMs < 5000;
         ComposerKt.sourceInformationMarkerStart($this$cache$iv, -122441800, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         it$iv = $this$cache$iv;
         boolean invalid$ivx = ($dirty & 112) == 32 | ($dirty & 14) == 4;
         $i$f$cache = 0;
         it$ivx = it$iv.rememberedValue();
         var68/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var10002 = it$ivx;
         } else {
            boolean var130 = var142;
            String var131 = "+";
            int var132/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopLyricsOffsetControl$1$1$2 */ = 0;
            Function0 var133 = DesktopSongMenuUiKt::DesktopLyricsOffsetControl$lambda$0$0$1$0;
            var138 = var131;
            var142 = var130;
            Object value$iv = var133;
            it$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         var74 = (Function0)var10002;
         ComposerKt.sourceInformationMarkerEnd($this$cache$iv);
         DesktopOffsetStepper(var138, var142, var74, $this$cache$iv, 6);
         ComposerKt.sourceInformationMarkerEnd($this$cache$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $this$Layout_u24lambda_u240$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($this$Layout_u24lambda_u240$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(compositeKeyHash$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(measurePolicy$ivx);
         if (currentMs == 0) {
            $composerx.startReplaceGroup(1217544561);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(1217307194);
            ComposerKt.sourceInformation($composerx, "637@29225L223");
            modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            androidx.compose.foundation.layout.Arrangement.Horizontal var85 = Arrangement.INSTANCE.getCenter();
            Composer var87 = $composerx;
            $i$f$getDpxx = 54;
            int $i$f$Rowxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               var87, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            androidx.compose.ui.Alignment.Vertical verticalAlignment$ivx = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$ivxxx = RowKt.rowMeasurePolicy(var85, verticalAlignment$ivx, var87, 14 & $i$f$getDpxx >> 3 | 112 & $i$f$getDpxx >> 3);
            Modifier var93 = modifier$iv;
            MeasurePolicy var94 = measurePolicy$ivxxx;
            Composer var95 = var87;
            int var96 = 112 & $i$f$getDpxx << 3;
            int $i$f$Layoutxxx = 0;
            ComposerKt.sourceInformationMarkerStart(var95, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$ivxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var95, 0));
            CompositionLocalMap localMap$iv$ivxxx = var95.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier(var95, var93);
            Function0 var101 = ComposeUiNode.Companion.getConstructor();
            Composer var102 = var95;
            int var103 = 6 | 896 & var96 << 6;
            int $i$f$ReusableComposeNodexxx = 0;
            ComposerKt.sourceInformationMarkerStart(var102, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var102.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var102.startReusableNode();
            if (var102.getInserting()) {
               var102.createNode(var101);
            } else {
               var102.useNode();
            }

            $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */(var102);
            var53/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, var94, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */(
               $this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
            $i$f$ReusableComposeNodexx = 14 & var103 >> 6;
            $this$Layout_u24lambda_u240$iv$ivxx = var102;
            var56/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
            ComposerKt.sourceInformationMarkerStart($this$Layout_u24lambda_u240$iv$ivxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            $changedxx = 6 | 112 & $i$f$getDpxx >> 6;
            $composer$ivxx = $this$Layout_u24lambda_u240$iv$ivxx;
            RowScope $this$DesktopLyricsOffsetControl_u24lambda_u240_u241 = RowScopeInstance.INSTANCE;
            var60/* $VF was: $i$a$-Row-DesktopSongMenuUiKt$DesktopLyricsOffsetControl$1$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1648182843, "C638@29337L15,638@29316L118:DesktopSongMenuUi.kt#crriy5");
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, -362474239, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
            $this$cache$iv = $composer$ivxx;
            boolean invalid$ivxx = ($dirty & 112) == 32;
            var63/* $VF was: $i$a$-Row-DesktopSongMenuUiKt$DesktopLyricsOffsetControl$1$1 */ = 0;
            Object it$ivxx = $this$cache$iv.rememberedValue();
            invalid$ivx = (boolean)0;
            Object var139;
            if (!invalid$ivxx && it$ivxx != Composer.Companion.getEmpty()) {
               var139 = it$ivxx;
            } else {
               $i$f$cache = 0;
               it$ivx = DesktopSongMenuUiKt::DesktopLyricsOffsetControl$lambda$0$1$0$0;
               $this$cache$iv.updateRememberedValue(it$ivx);
               var139 = it$ivx;
            }

            Function0 var129 = (Function0)var139;
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            ButtonKt.TextButton(
               var129,
               null,
               false,
               null,
               null,
               null,
               null,
               null,
               null,
               ComposableSingletons$DesktopSongMenuUiKt.INSTANCE.getLambda$_614557963$desktopApp/* $VF was: getLambda$-614557963$desktopApp */(),
               $composer$ivxx,
               805306368,
               510
            );
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            ComposerKt.sourceInformationMarkerEnd($this$Layout_u24lambda_u240$iv$ivxx);
            var102.endNode();
            ComposerKt.sourceInformationMarkerEnd(var102);
            ComposerKt.sourceInformationMarkerEnd(var95);
            ComposerKt.sourceInformationMarkerEnd(var87);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var140 = $composer.endRestartGroup();
      if (var140 != null) {
         var140.updateScope(DesktopSongMenuUiKt::DesktopLyricsOffsetControl$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -153147876, startOffset = 29573, endOffset = 30114)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DesktopOffsetStepper(String label, boolean enabled, Function0<Unit> onClick, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-153147876);
      ComposerKt.sourceInformation($composer, "C(DesktopOffsetStepper)N(label,enabled,onClick)649@29658L454:DesktopSongMenuUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(label) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(enabled) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-153147876, $dirty, -1, "com.music.bitchord.desktop.DesktopOffsetStepper (DesktopSongMenuUi.kt:648)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 38;
         int $i$f$getDp = 0;
         Modifier var38 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
                  RoundedCornerShapeKt.getCircleShape()
               ),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), enabled ? 0.08F : 0.03F, 0.0F, 0.0F, 0.0F, 14, null
               ),
               null,
               2,
               null
            ),
            enabled,
            null,
            null,
            null,
            onClick,
            14,
            null
         );
         Alignment var39 = Alignment.Companion.getCenter();
         Composer $composer$iv = $composer;
         byte $changed$iv = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var39, propagateMinConstraints$iv);
         Modifier modifier$iv$iv = var38;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = $composer$iv;
         int $changed$iv$iv = 112 & $changed$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, modifier$iv$iv);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = $composer$iv$iv;
         int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$iv.startReusableNode();
         if ($composer$iv$iv$iv.getInserting()) {
            $composer$iv$iv$iv.createNode(factory$iv$iv$iv);
         } else {
            $composer$iv$iv$iv.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$iv);
         int var26/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var29/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$DesktopOffsetStepper_u24lambda_u240 = BoxScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Box-DesktopSongMenuUiKt$DesktopOffsetStepper$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -702274309, "C659@30006L10,657@29940L166:DesktopSongMenuUi.kt#crriy5");
         TextStyle var34 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleLarge();
         long var35 = enabled ? Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */() : DesktopAppKt.getDesktopSecondary();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            label, null, var35, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var34, $composerx, 14 & $dirty, 0, 131066
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var40 = $composer.endRestartGroup();
      if (var40 != null) {
         var40.updateScope(DesktopSongMenuUiKt::DesktopOffsetStepper$lambda$1);
      }
   }

   private static final String formatLyricsOffset(int offsetMs) {
      Locale var1 = Locale.getDefault();
      String var2 = "%+.1f s";
      Object[] var3 = new Object[]{offsetMs / 1000.0F};
      var3 = var3;
      String var10000 = String.format(var1, var2, Arrays.copyOf(var3, var3.length));
      Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
      return var10000;
   }

   @FunctionKeyMeta(key = 812894128, startOffset = 30503, endOffset = 31126)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopAppleCollectionMenu(
      boolean playlist,
      @NotNull Function0<Unit> onPlay,
      @NotNull Function0<Unit> onShuffle,
      @NotNull Function0<Unit> onOpen,
      @NotNull Function0<Unit> onFind,
      @NotNull Function0<Unit> onDismiss,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(onPlay, "onPlay");
      Intrinsics.checkNotNullParameter(onShuffle, "onShuffle");
      Intrinsics.checkNotNullParameter(onOpen, "onOpen");
      Intrinsics.checkNotNullParameter(onFind, "onFind");
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(812894128);
      ComposerKt.sourceInformation(
         $composer, "C(DesktopAppleCollectionMenu)N(playlist,onPlay,onShuffle,onOpen,onFind,onDismiss)682@30722L402,682@30692L432:DesktopSongMenuUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(playlist) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onPlay) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onShuffle) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onOpen) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onFind) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(812894128, $dirty, -1, "com.music.bitchord.desktop.DesktopAppleCollectionMenu (DesktopSongMenuUi.kt:681)");
         }

         DesktopMenuSurface(
            onDismiss,
            ComposableLambdaKt.rememberComposableLambda(1851246992, true, DesktopSongMenuUiKt::DesktopAppleCollectionMenu$lambda$0, $composer, 54),
            $composer,
            48 | 14 & $dirty >> 15
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(DesktopSongMenuUiKt::DesktopAppleCollectionMenu$lambda$1);
      }
   }

   @NotNull
   public static final ProvidableCompositionLocal<DesktopMenuSlot> getLocalDesktopMenuSlot() {
      return LocalDesktopMenuSlot;
   }

   @FunctionKeyMeta(key = -424840678, startOffset = 32819, endOffset = 33805)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[_]]")
   private static final void DesktopMenuSurface(
      Function0<Unit> onDismiss, Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed
   ) {
      $composer = $composer.startRestartGroup(-424840678);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopMenuSurface)N(onDismiss,content)738@32936L7,741@33142L43,745@33270L367,742@33190L454,757@33684L61,757@33673L72,758@33773L30,758@33750L53:DesktopSongMenuUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(content) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-424840678, $dirty, -1, "com.music.bitchord.desktop.DesktopMenuSurface (DesktopSongMenuUi.kt:737)");
         }

         CompositionLocal anchor$delegate = LocalDesktopMenuSlot;
         Composer placed = $composer;
         int $changed$iv = 6;
         int $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart(placed, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object invalid$iv = placed.consume(anchor$delegate);
         ComposerKt.sourceInformationMarkerEnd(placed);
         DesktopMenuSlot slot = (DesktopMenuSlot)invalid$iv;
         ComposerKt.sourceInformationMarkerStart($composer, -249988059, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer var23 = $composer;
         boolean invalid$ivx = false;
         int $i$f$cache = 0;
         Object it$iv = var23.rememberedValue();
         int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var13/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopMenuSurface$anchor$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            var23.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState var19 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState anchor$delegatex = var19;
         Modifier var50 = Modifier.Companion;
         int $this$dp$iv = 0;
         $changed$iv = 0;
         var50 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var50, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         ComposerKt.sourceInformationMarkerStart($composer, -249983639, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer var25 = $composer;
         invalid$ivx = false;
         $i$f$cache = 0;
         it$iv = var25.rememberedValue();
         var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var55;
         if (it$iv == Composer.Companion.getEmpty()) {
            Modifier var16 = var50;
            int var43/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopMenuSurface$1 */ = 0;
            var55 = DesktopSongMenuUiKt::DesktopMenuSurface$lambda$3$0;
            var50 = var16;
            Object value$iv = var55;
            var25.updateRememberedValue(value$iv);
            var55 = (Function1)value$iv;
         } else {
            var55 = (Function1)it$iv;
         }

         Function1 var21 = var55;
         ComposerKt.sourceInformationMarkerEnd($composer);
         BoxKt.Box(OnGloballyPositionedModifierKt.onGloballyPositioned(var50, var21), $composer, 6);
         IntRect placedx = DesktopMenuSurface$lambda$1(anchor$delegatex);
         ComposerKt.sourceInformationMarkerStart($composer, -249970697, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer var30 = $composer;
         boolean invalid$ivxx = $composer.changed(placedx) | $composer.changed(slot) | ($dirty & 14) == 4 | ($dirty & 112) == 32;
         it$iv = 0;
         var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var30.rememberedValue();
         int var44/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var52;
         if (!invalid$ivxx && var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
            var52 = var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         } else {
            int var46/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopMenuSurface$2 */ = 0;
            Object value$iv = DesktopSongMenuUiKt::DesktopMenuSurface$lambda$4$0;
            var30.updateRememberedValue(value$iv);
            var52 = value$iv;
         }

         Function0 var26 = (Function0)var52;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.SideEffect(var26, $composer, 0);
         Unit var53 = Unit.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, -249967880, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer var31 = $composer;
         invalid$ivxx = $composer.changed(slot);
         it$iv = 0;
         var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var31.rememberedValue();
         var44/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivxx && var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
            var55 = var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         } else {
            Unit var49 = var53;
            int var47/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopMenuSurface$3 */ = 0;
            var55 = DesktopSongMenuUiKt::DesktopMenuSurface$lambda$5$0;
            var53 = var49;
            Object value$iv = var55;
            var31.updateRememberedValue(value$iv);
            var55 = (Function1)value$iv;
         }

         Function1 var27 = var55;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.DisposableEffect(var53, var27, $composer, 6);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var54 = $composer.endRestartGroup();
      if (var54 != null) {
         var54.updateScope(DesktopSongMenuUiKt::DesktopMenuSurface$lambda$6);
      }
   }

   @FunctionKeyMeta(key = 318994143, startOffset = 34085, endOffset = 36344)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopMenuOverlay(@NotNull DesktopMenuSlot slot, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(slot, "slot");
      $composer = $composer.startRestartGroup(318994143);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopMenuOverlay)N(slot)773@34281L39,774@34338L39,775@34396L41,778@34625L50,781@34879L52,782@34974L176,782@34936L214,793@35383L15,790@35307L1035:DesktopSongMenuUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(slot) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(318994143, $dirty, -1, "com.music.bitchord.desktop.DesktopMenuOverlay (DesktopSongMenuUi.kt:768)");
         }

         Function2 var10000 = slot.getDraw();
         if (var10000 == null) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var201 = $composer.endRestartGroup();
            if (var201 != null) {
               var201.updateScope(DesktopSongMenuUiKt::DesktopMenuOverlay$lambda$0);
            }

            return;
         }

         Function2 draw = var10000;
         final IntRect anchor = slot.getAnchor();
         int opening = slot.getOpening();
         Function0 onDismiss = slot.getOnDismiss();
         ComposerKt.sourceInformationMarkerStart($composer, 1610699718, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer window$delegate = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = window$delegate.rememberedValue();
         int var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var186;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var15/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopMenuOverlay$outside$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            window$delegate.updateRememberedValue(value$iv);
            var186 = value$iv;
         } else {
            var186 = it$iv;
         }

         MutableInteractionSource inside = (MutableInteractionSource)var186;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource outside = inside;
         ComposerKt.sourceInformationMarkerStart($composer, 1610701542, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer var88 = $composer;
         boolean invalid$ivx = false;
         it$iv = 0;
         var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var88.rememberedValue();
         int var108/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var16/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopMenuOverlay$inside$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            var88.updateRememberedValue(value$iv);
            var186 = value$iv;
         } else {
            var186 = var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         MutableInteractionSource var86 = (MutableInteractionSource)var186;
         ComposerKt.sourceInformationMarkerEnd($composer);
         inside = var86;
         ComposerKt.sourceInformationMarkerStart($composer, 1610703400, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer var92 = $composer;
         it$iv = false;
         var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         var108/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var92.rememberedValue();
         int var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (var108/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ == Composer.Companion.getEmpty()) {
            int var17/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopMenuOverlay$window$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(
               IntSize.box_impl/* $VF was: box-impl */(IntSize.Companion.getZero_YbymL2g/* $VF was: getZero-YbymL2g */()), null, 2, null
            );
            var92.updateRememberedValue(value$iv);
            var186 = value$iv;
         } else {
            var186 = var108/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
         }

         MutableState var89 = (MutableState)var186;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState window$delegatex = var89;
         ComposerKt.sourceInformationMarkerStart($composer, 1610710737, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         it$iv = $composer;
         boolean invalid$ivxx = $composer.changed(opening);
         var108/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = (int)it$iv.rememberedValue();
         int var121/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (!invalid$ivxx && var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ != Composer.Companion.getEmpty()) {
            var186 = var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */;
         } else {
            int var18/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopMenuOverlay$card$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(
               IntSize.box_impl/* $VF was: box-impl */(IntSize.Companion.getZero_YbymL2g/* $VF was: getZero-YbymL2g */()), null, 2, null
            );
            it$iv.updateRememberedValue(value$iv);
            var186 = value$iv;
         }

         MutableState var93 = (MutableState)var186;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState card$delegate = var93;
         ComposerKt.sourceInformationMarkerStart($composer, 1610718867, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer var104 = $composer;
         boolean invalid$ivxxx = $composer.changed(opening);
         var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         var121/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = (int)var104.rememberedValue();
         int var127/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         if (!invalid$ivxxx && var121/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ != Composer.Companion.getEmpty()) {
            var186 = var121/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */;
         } else {
            int var19/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopMenuOverlay$above$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            var104.updateRememberedValue(value$iv);
            var186 = value$iv;
         }

         MutableState var98 = (MutableState)var186;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState above$delegate = var98;
         Integer var191 = opening;
         Function1 var10001 = IntSize.box_impl/* $VF was: box-impl */(DesktopMenuOverlay$lambda$7(card$delegate));
         Indication var10002 = IntSize.box_impl/* $VF was: box-impl */(DesktopMenuOverlay$lambda$4(window$delegatex));
         ComposerKt.sourceInformationMarkerStart($composer, 1610722031, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer var105 = $composer;
         invalid$ivxxx = $composer.changed(above$delegate) | $composer.changed(card$delegate) | $composer.changed(anchor);
         var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         var121/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = (int)var105.rememberedValue();
         var127/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         Object var10003;
         if (!invalid$ivxxx && var121/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ != Composer.Companion.getEmpty()) {
            var10003 = var121/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */;
         } else {
            IntSize var82 = var10002;
            IntSize var81 = var10001;
            Integer var80 = var191;
            int var132/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopMenuOverlay$1 */ = 0;
            Function2 var83 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           if (DesktopSongMenuUiKt.DesktopMenuOverlay$lambda$10(above$delegate) == null
                              && !IntSize.equals_impl0/* $VF was: equals-impl0 */(
                                 DesktopSongMenuUiKt.DesktopMenuOverlay$lambda$7(card$delegate),
                                 IntSize.Companion.getZero_YbymL2g/* $VF was: getZero-YbymL2g */()
                              )
                              && !IntSize.equals_impl0/* $VF was: equals-impl0 */(
                                 DesktopSongMenuUiKt.DesktopMenuOverlay$lambda$4(window$delegate),
                                 IntSize.Companion.getZero_YbymL2g/* $VF was: getZero-YbymL2g */()
                              )) {
                              DesktopSongMenuUiKt.DesktopMenuOverlay$lambda$11(
                                 above$delegate,
                                 Boxing.boxBoolean(
                                    !DesktopSongMenuUiKt.fitsBelow_OBdi1_4/* $VF was: fitsBelow-OBdi1-4 */(
                                          anchor,
                                          DesktopSongMenuUiKt.DesktopMenuOverlay$lambda$4(window$delegate),
                                          DesktopSongMenuUiKt.DesktopMenuOverlay$lambda$7(card$delegate)
                                       )
                                       && DesktopSongMenuUiKt.fitsAbove_O0kMr_c/* $VF was: fitsAbove-O0kMr_c */(
                                          anchor, DesktopSongMenuUiKt.DesktopMenuOverlay$lambda$7(card$delegate)
                                       )
                                 )
                              );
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
               }
            );
            var191 = var80;
            var10001 = var81;
            var10002 = var82;
            Object value$iv = var83;
            var105.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         Function2 var99 = (Function2)var10003;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var191, var10001, var10002, var99, $composer, 0);
         boolean settled = DesktopMenuOverlay$lambda$10(above$delegate) != null
            && !IntSize.equals_impl0/* $VF was: equals-impl0 */(
               DesktopMenuOverlay$lambda$7(card$delegate), IntSize.Companion.getZero_YbymL2g/* $VF was: getZero-YbymL2g */()
            );
         long var192;
         if (settled) {
            long var203 = DesktopMenuOverlay$lambda$4(window$delegatex);
            long var214 = DesktopMenuOverlay$lambda$7(card$delegate);
            Boolean var216 = DesktopMenuOverlay$lambda$10(above$delegate);
            Intrinsics.checkNotNull(var216);
            var192 = menuPlacement_rPKYCbE/* $VF was: menuPlacement-rPKYCbE */(anchor, var203, var214, var216);
         } else {
            var192 = IntOffset.Companion.getZero_nOcc_ac/* $VF was: getZero-nOcc-ac */();
         }

         long placed = var192;
         Modifier var193 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         ComposerKt.sourceInformationMarkerStart($composer, 1610734958, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer var124 = $composer;
         boolean invalid$ivxxxx = false;
         int $i$f$cachex = 0;
         Object it$ivx = var124.rememberedValue();
         int var21/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
         if (it$ivx == Composer.Companion.getEmpty()) {
            Modifier var185 = var193;
            int var22/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopMenuOverlay$2 */ = 0;
            var10001 = DesktopSongMenuUiKt::DesktopMenuOverlay$lambda$13$0;
            var193 = var185;
            Object value$iv = var10001;
            var124.updateRememberedValue(value$iv);
            var10001 = (Function1)value$iv;
         } else {
            var10001 = (Function1)it$ivx;
         }

         Function1 var118 = var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var119 = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
            OnRemeasuredModifierKt.onSizeChanged(var193, var118), outside, null, false, null, null, onDismiss, 28, null
         );
         Composer var134 = $composer;
         it$ivx = 0;
         var21/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var134, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         invalid$ivxxxx = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, invalid$ivxxxx);
         Modifier var139 = var119;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var134;
         int $changed$iv$iv = 112 & it$ivx << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var139);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = $composer$iv$iv;
         int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$iv.startReusableNode();
         if ($composer$iv$iv$iv.getInserting()) {
            $composer$iv$iv$iv.createNode(factory$iv$iv$iv);
         } else {
            $composer$iv$iv$iv.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$iv);
         int var36/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var39/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & it$ivx >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$DesktopMenuOverlay_u24lambda_u2414 = BoxScopeInstance.INSTANCE;
         int var43/* $VF was: $i$a$-Box-DesktopSongMenuUiKt$DesktopMenuOverlay$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, 873128870, "C800@35695L10,801@35737L35,802@35804L13,804@35888L23,805@35996L2,810@36272L21,798@35642L694:DesktopSongMenuUi.kt#crriy5"
         );
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         Modifier var194 = Modifier.Companion;
         ComposerKt.sourceInformationMarkerStart($composerx, 1829283203, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer var149 = $composerx;
         boolean invalid$ivxxxxx = $composerx.changed(placed);
         int $i$f$cachexx = 0;
         Object it$ivxx = var149.rememberedValue();
         int var50/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
         if (!invalid$ivxxxxx && it$ivxx != Composer.Companion.getEmpty()) {
            var10001 = (Function1)it$ivxx;
         } else {
            Modifier var51 = var194;
            int var52/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopMenuOverlay$3$1 */ = 0;
            var10001 = DesktopSongMenuUiKt::DesktopMenuOverlay$lambda$14$0$0;
            var194 = var51;
            Object value$iv = var10001;
            var149.updateRememberedValue(value$iv);
            var10001 = (Function1)value$iv;
         }

         Function1 var140 = var10001;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Modifier var195 = OffsetKt.offset(var194, var140);
         ComposerKt.sourceInformationMarkerStart($composerx, 1829284572, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer var150 = $composerx;
         invalid$ivxxxxx = $composerx.changed(settled);
         $i$f$cachexx = 0;
         it$ivxx = var150.rememberedValue();
         var50/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
         if (!invalid$ivxxxxx && it$ivxx != Composer.Companion.getEmpty()) {
            var10001 = (Function1)it$ivxx;
         } else {
            Modifier var174 = var195;
            int var177/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopMenuOverlay$3$2 */ = 0;
            var10001 = DesktopSongMenuUiKt::DesktopMenuOverlay$lambda$14$1$0;
            var195 = var174;
            Object value$iv = var10001;
            var150.updateRememberedValue(value$iv);
            var10001 = (Function1)value$iv;
         }

         Function1 var141 = var10001;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Modifier var196 = GraphicsLayerModifierKt.graphicsLayer(var195, var141);
         ComposerKt.sourceInformationMarkerStart($composerx, 1829286694, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer var151 = $composerx;
         invalid$ivxxxxx = $composerx.changed(card$delegate);
         $i$f$cachexx = 0;
         it$ivxx = var151.rememberedValue();
         var50/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
         if (!invalid$ivxxxxx && it$ivxx != Composer.Companion.getEmpty()) {
            var10001 = (Function1)it$ivxx;
         } else {
            Modifier var175 = var196;
            int var178/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopMenuOverlay$3$3 */ = 0;
            var10001 = DesktopSongMenuUiKt::DesktopMenuOverlay$lambda$14$2$0;
            var196 = var175;
            Object value$iv = var10001;
            var151.updateRememberedValue(value$iv);
            var10001 = (Function1)value$iv;
         }

         Function1 var142 = var10001;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Modifier var197 = OnRemeasuredModifierKt.onSizeChanged(var196, var142);
         $this$dp$iv = 232;
         $i$f$getDp = 0;
         float var212 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 300;
         $i$f$getDp = 0;
         Modifier var198 = DesktopAppKt.desktopMenuGlass(
            SizeKt.widthIn_VpY3zN4/* $VF was: widthIn-VpY3zN4 */(var197, var212, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
            shape,
            $composerx,
            0
         );
         MutableInteractionSource var213 = inside;
         var10002 = null;
         boolean var217 = false;
         Object var10004 = null;
         Object var10005 = null;
         ComposerKt.sourceInformationMarkerStart($composerx, 1829292827, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer var154 = $composerx;
         invalid$ivxxxxx = false;
         $i$f$cachexx = 0;
         it$ivxx = var154.rememberedValue();
         var50/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
         Object var10006;
         if (it$ivxx == Composer.Companion.getEmpty()) {
            Object var54 = null;
            Object var55 = null;
            boolean var56 = false;
            Object var57 = null;
            MutableInteractionSource var58 = inside;
            Modifier var176 = var198;
            int var179/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopMenuOverlay$3$4 */ = 0;
            Function0 var59 = DesktopSongMenuUiKt::DesktopMenuOverlay$lambda$14$3$0;
            var198 = var176;
            var213 = var58;
            var10002 = (Indication)var57;
            var217 = var56;
            var10004 = var55;
            var10005 = var54;
            Object value$iv = var59;
            var154.updateRememberedValue(value$iv);
            var10006 = value$iv;
         } else {
            var10006 = it$ivxx;
         }

         Function0 var145 = (Function0)var10006;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Modifier var199 = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
            var198, var213, var10002, var217, (String)var10004, (Role)var10005, var145, 28, null
         );
         $this$dp$iv = 6;
         $i$f$getDp = 0;
         Modifier var200 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var199, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 1, null
         );
         $this$dp$iv = 460;
         $i$f$getDp = 0;
         Modifier var148 = ScrollKt.verticalScroll$default(
            SizeKt.heightIn_VpY3zN4$default/* $VF was: heightIn-VpY3zN4$default */(
               var200, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 1, null
            ),
            ScrollKt.rememberScrollState(0, $composerx, 0, 1),
            false,
            null,
            false,
            14,
            null
         );
         Composer var165 = $composerx;
         it$ivxx = 0;
         var50/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var165, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, var165, 14 & it$ivxx >> 3 | 112 & it$ivxx >> 3
         );
         Modifier var184 = var148;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = var165;
         int $changed$iv$ivx = 112 & it$ivxx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, var184);
         Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$ivx = $composer$iv$ivx;
         int $changed$iv$iv$ivx = 6 | 896 & $changed$iv$ivx << 6;
         int $i$f$ReusableComposeNodex = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$ivx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$ivx.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$ivx.startReusableNode();
         if ($composer$iv$iv$ivx.getInserting()) {
            $composer$iv$iv$ivx.createNode(factory$iv$iv$ivx);
         } else {
            $composer$iv$iv$ivx.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivx);
         int var72/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivx = $composer$iv$iv$ivx;
         int var75/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & it$ivxx >> 6;
         Composer $composerxx = $composer$ivx;
         ColumnScope $this$DesktopMenuOverlay_u24lambda_u2414_u244 = ColumnScopeInstance.INSTANCE;
         int var79/* $VF was: $i$a$-Column-DesktopSongMenuUiKt$DesktopMenuOverlay$3$5 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -158032198, "C812@36320L6:DesktopSongMenuUi.kt#crriy5");
         draw.invoke($composerxx, 0);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var165);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var134);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var202 = $composer.endRestartGroup();
      if (var202 != null) {
         var202.updateScope(DesktopSongMenuUiKt::DesktopMenuOverlay$lambda$15);
      }
   }

   private static final boolean fitsBelow_OBdi1_4/* $VF was: fitsBelow-OBdi1-4 */(IntRect anchor, long window, long card) {
      int var10000 = anchor.getBottom() + 12;
      long var5/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = card;
      int var7/* $VF was: $i$f$getHeight-impl */ = 0;
      long value$iv$iv = var5/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
      int $i$f$unpackInt2 = 0;
      var10000 = var10000 + (int)(value$iv$iv & 4294967295L) + 12;
      var5/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = window;
      var7/* $VF was: $i$f$getHeight-impl */ = 0;
      value$iv$iv = var5/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
      $i$f$unpackInt2 = 0;
      return var10000 <= (int)(value$iv$iv & 4294967295L);
   }

   private static final boolean fitsAbove_O0kMr_c/* $VF was: fitsAbove-O0kMr_c */(IntRect anchor, long card) {
      int var10000 = anchor.getTop();
      long var3/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = card;
      int var5/* $VF was: $i$f$getHeight-impl */ = 0;
      long value$iv$iv = var3/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
      int $i$f$unpackInt2 = 0;
      return var10000 - (int)(value$iv$iv & 4294967295L) - 12 >= 12;
   }

   private static final long menuPlacement_rPKYCbE/* $VF was: menuPlacement-rPKYCbE */(IntRect anchor, long window, long card, boolean placeAbove) {
      int below = anchor.getBottom() + 12;
      int var10000 = anchor.getTop();
      long var8/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = card;
      int var10/* $VF was: $i$f$getHeight-impl */ = 0;
      long value$iv$iv = var8/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
      int $i$f$unpackInt2 = 0;
      int above = var10000 - (int)(value$iv$iv & 4294967295L) - 12;
      int y = placeAbove && fitsAbove_O0kMr_c/* $VF was: fitsAbove-O0kMr_c */(anchor, card)
         ? above
         : (fitsBelow_OBdi1_4/* $VF was: fitsBelow-OBdi1-4 */(anchor, window, card) ? below : 12);
      var10000 = anchor.getLeft();
      long var18/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$ivx */ = window;
      int var12/* $VF was: $i$f$getWidth-impl */ = 0;
      long value$iv$ivx = var18/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$ivx */;
      int $i$f$unpackInt1 = 0;
      int var10002 = (int)(value$iv$ivx >> 32);
      long var19/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$ivxx */ = card;
      var12/* $VF was: $i$f$getWidth-impl */ = 0;
      long value$iv$ivxx = var19/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$ivxx */;
      $i$f$unpackInt1 = 0;
      int x = RangesKt.coerceIn(var10000, 12, RangesKt.coerceAtLeast(var10002 - (int)(value$iv$ivxx >> 32) - 12, 12));
      var10/* $VF was: $i$f$getHeight-impl */ = x;
      value$iv$iv = window;
      $i$f$unpackInt2 = 0;
      long value$iv$ivxxx = value$iv$iv;
      int $i$f$unpackInt2x = 0;
      int var10001 = (int)(value$iv$ivxxx & 4294967295L);
      value$iv$iv = card;
      $i$f$unpackInt2 = 0;
      value$iv$ivxxx = value$iv$iv;
      $i$f$unpackInt2x = 0;
      int y$iv = RangesKt.coerceAtMost(y, RangesKt.coerceAtLeast(var10001 - (int)(value$iv$ivxxx & 4294967295L) - 12, 12));
      var12/* $VF was: $i$f$getWidth-impl */ = 0;
      $i$f$unpackInt2 = var10/* $VF was: $i$f$getHeight-impl */;
      int val2$iv$iv = y$iv;
      $i$f$unpackInt1 = 0;
      return IntOffset.constructor_impl/* $VF was: constructor-impl */((long)$i$f$unpackInt2 << 32 | val2$iv$iv & 4294967295L);
   }

   @FunctionKeyMeta(key = -1770907114, startOffset = 37574, endOffset = 38223)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DesktopMenuHeader(String title, Function0<Unit> onBack, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1770907114);
      ComposerKt.sourceInformation($composer, "C(DesktopMenuHeader)N(title,onBack)846@37637L584:DesktopSongMenuUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onBack) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1770907114, $dirty, -1, "com.music.bitchord.desktop.DesktopMenuHeader (DesktopSongMenuUi.kt:845)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 32;
         int $i$f$getDp = 0;
         var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            SizeKt.heightIn_VpY3zN4$default/* $VF was: heightIn-VpY3zN4$default */(
               var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 2, null
            ),
            false,
            null,
            null,
            null,
            onBack,
            15,
            null
         );
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         Modifier var42 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 2, null
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         short $changed$iv = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var42;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = $composer$iv;
         int $changed$iv$iv = 112 & $changed$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, modifier$iv$iv);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = $composer$iv$iv;
         int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$iv.startReusableNode();
         if ($composer$iv$iv$iv.getInserting()) {
            $composer$iv$iv$iv.createNode(factory$iv$iv$iv);
         } else {
            $composer$iv$iv$iv.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$iv);
         int var25/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var28/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$DesktopMenuHeader_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Row-DesktopSongMenuUiKt$DesktopMenuHeader$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 386629439, "C854@37877L121,855@38007L29,858@38104L10,856@38045L170:DesktopSongMenuUi.kt#crriy5");
         ImageVector $this$dp$ivx = BitChordIcons.INSTANCE.getChevronLeft();
         String $i$f$getDpx = DesktopStrings.INSTANCE.get("back", "Back");
         long var35 = DesktopAppKt.getDesktopSecondary();
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 15;
         int $i$f$getDpxx = 0;
         Modifier var39 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */($this$dp$ivx, $i$f$getDpx, var39, var35, $composerx, 3456, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivxxx = 10;
         int $i$f$getDpxxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)), $composerx, 6
         );
         TextStyle var46 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodyMedium();
         FontWeight var48 = FontWeight.Companion.getSemiBold();
         var35 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            title, null, var35, null, 0L, null, var48, null, 0L, null, null, 0L, 0, false, 0, 0, null, var46, $composerx, 1573248 | 14 & $dirty, 0, 131002
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var53 = $composer.endRestartGroup();
      if (var53 != null) {
         var53.updateScope(DesktopSongMenuUiKt::DesktopMenuHeader$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -2042351609, startOffset = 38245, endOffset = 38406)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DesktopMenuDivider(Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-2042351609);
      ComposerKt.sourceInformation($composer, "C(DesktopMenuDivider)867@38276L128:DesktopSongMenuUi.kt#crriy5");
      if ($composer.shouldExecute($changed != 0, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2042351609, $changed, -1, "com.music.bitchord.desktop.DesktopMenuDivider (DesktopSongMenuUi.kt:866)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 5;
         int $i$f$getDp = 0;
         var10000 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 1, null
         );
         double $this$dp$ivx = 0.5;
         int $i$f$getDpx = 0;
         DividerKt.HorizontalDivider_9IZ8Weo/* $VF was: HorizontalDivider-9IZ8Weo */(
            var10000, Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$ivx), DesktopSurfacesKt.getDesktopCardEdge(), $composer, 54, 0
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var8 = $composer.endRestartGroup();
      if (var8 != null) {
         var8.updateScope(DesktopSongMenuUiKt::DesktopMenuDivider$lambda$0);
      }
   }

   @FunctionKeyMeta(key = -1715551881, startOffset = 38449, endOffset = 40289)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
      ImageVector icon,
      String label,
      Color tint,
      String value,
      boolean selected,
      boolean enabled,
      boolean busy,
      Function0<Unit> onClick,
      Composer $composer,
      int $changed,
      int var10
   ) {
      $composer = $composer.startRestartGroup(-1715551881);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopMenuRow)N(icon,label,tint:c#ui.graphics.Color,value,selected,enabled,busy,onClick)886@38698L39,887@38769L25,888@38799L1488:DesktopSongMenuUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(icon) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(label) ? 32 : 16;
      }

      if ((var10 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(tint) ? 256 : 128;
      }

      if ((var10 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(value) ? 2048 : 1024;
      }

      if ((var10 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(selected) ? 16384 : 8192;
      }

      if ((var10 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(enabled) ? 131072 : 65536;
      }

      if ((var10 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(busy) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
         if ((var10 & 4) != 0) {
            tint = null;
         }

         if ((var10 & 8) != 0) {
            value = "";
         }

         if ((var10 & 16) != 0) {
            selected = false;
         }

         if ((var10 & 32) != 0) {
            enabled = true;
         }

         if ((var10 & 64) != 0) {
            busy = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1715551881, $dirty, -1, "com.music.bitchord.desktop.DesktopMenuRow (DesktopSongMenuUi.kt:885)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, 622092030, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer modifier$iv = $composer;
         boolean invalid$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv = modifier$iv.rememberedValue();
         int var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var19/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopMenuRow$interaction$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            modifier$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableInteractionSource hovered$delegate = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource interaction = hovered$delegate;
         State hovered$delegatex = HoverInteractionKt.collectIsHoveredAsState(interaction, $composer, 6);
         Modifier var85 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 5;
         invalid$iv = (boolean)0;
         var85 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var85, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 2, null
         );
         int $this$dp$ivx = 7;
         invalid$iv = (boolean)0;
         var85 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            HoverableKt.hoverable(
               BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
                  ClipKt.clip(
                     var85,
                     RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                        Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
                     )
                  ),
                  DesktopMenuRow_NZt02no$lambda$1(hovered$delegatex) && enabled
                     ? DesktopSurfacesKt.getDesktopRowHover()
                     : Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */(),
                  null,
                  2,
                  null
               ),
               interaction,
               enabled
            ),
            enabled,
            null,
            null,
            null,
            onClick,
            14,
            null
         );
         int $this$dp$ivxx = 32;
         invalid$iv = (boolean)0;
         var85 = SizeKt.heightIn_VpY3zN4$default/* $VF was: heightIn-VpY3zN4$default */(
            var85, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 0.0F, 2, null
         );
         int $this$dp$ivxxx = 9;
         invalid$iv = (boolean)0;
         Modifier var60 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var85, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx), 0.0F, 2, null
         );
         androidx.compose.ui.Alignment.Vertical var66 = Alignment.Companion.getCenterVertically();
         it$iv = $composer;
         short var68 = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            (Composer)it$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var66, (Composer)it$iv, 14 & var68 >> 3 | 112 & var68 >> 3);
         Modifier modifier$iv$iv = var60;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = (Composer)it$iv;
         int $changed$iv$iv = 112 & var68 << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, modifier$iv$iv);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = $composer$iv$iv;
         int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$iv.startReusableNode();
         if ($composer$iv$iv$iv.getInserting()) {
            $composer$iv$iv$iv.createNode(factory$iv$iv$iv);
         } else {
            $composer$iv$iv$iv.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$iv);
         int var34/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var37/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & var68 >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$DesktopMenuRow_NZt02no_u24lambda_u242 = RowScopeInstance.INSTANCE;
         int var41/* $VF was: $i$a$-Row-DesktopSongMenuUiKt$DesktopMenuRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1824854252, "C910@39659L29,914@39789L10,911@39697L272:DesktopSongMenuUi.kt#crriy5");
         if (busy) {
            $composerx.startReplaceGroup(1824836829);
            ComposerKt.sourceInformation($composerx, "901@39309L90");
            var85 = Modifier.Companion;
            int $this$dp$ivxxxx = 15;
            int $i$f$getDp = 0;
            var85 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var85, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx));
            long var10001 = DesktopAccentKt.getDesktopAccent();
            $this$dp$ivxxxx = 2;
            $i$f$getDp = 0;
            ProgressIndicatorKt.CircularProgressIndicator_4lLiAd8/* $VF was: CircularProgressIndicator-4lLiAd8 */(
               var85, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx), 0L, 0, 0.0F, $composerx, 390, 56
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(1824972764);
            ComposerKt.sourceInformation($composerx, "903@39429L211");
            long var44 = tint != null
               ? tint.unbox_impl/* $VF was: unbox-impl */()
               : (
                  enabled
                     ? Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                        Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.82F, 0.0F, 0.0F, 0.0F, 14, null
                     )
                     : DesktopAppKt.getDesktopSecondary()
               );
            var85 = Modifier.Companion;
            int $this$dp$ivxxxx = 16;
            int $i$f$getDp = 0;
            Modifier var48 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var85, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(icon, null, var48, var44, $composerx, 432 | 14 & $dirty, 0);
            $composerx.endReplaceGroup();
         }

         var85 = Modifier.Companion;
         int $this$dp$ivxxxx = 11;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var85, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)), $composerx, 6
         );
         Modifier var73 = RowScope.weight$default($this$DesktopMenuRow_NZt02no_u24lambda_u242, Modifier.Companion, 1.0F, false, 2, null);
         TextStyle var79 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodyMedium();
         long var49 = tint != null
            ? tint.unbox_impl/* $VF was: unbox-impl */()
            : (enabled ? Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */() : DesktopAppKt.getDesktopSecondary());
         int $this$dp$ivxxxxx = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            label,
            var73,
            var49,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            $this$dp$ivxxxxx,
            false,
            1,
            0,
            null,
            var79,
            $composerx,
            14 & $dirty >> 3,
            24960,
            110584
         );
         if (!StringsKt.isBlank(value)) {
            $composerx.startReplaceGroup(1825551038);
            ComposerKt.sourceInformation($composerx, "920@40050L10,920@40016L81");
            TextStyle var74 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodySmall();
            long var51 = DesktopAppKt.getDesktopSecondary();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               value, null, var51, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var74, $composerx, 384 | 14 & $dirty >> 9, 0, 131066
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(1825638799);
            $composerx.endReplaceGroup();
         }

         if (selected) {
            $composerx.startReplaceGroup(1825666296);
            ComposerKt.sourceInformation($composerx, "923@40144L28,924@40185L86");
            var85 = Modifier.Companion;
            $this$dp$ivxxxx = 8;
            $i$f$getDp = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var85, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)), $composerx, 6
            );
            ImageVector var76 = BitChordIcons.INSTANCE.getCheck();
            long var84 = DesktopAccentKt.getDesktopAccent();
            var85 = Modifier.Companion;
            $this$dp$ivxxxxx = 15;
            int $i$f$getDpx = 0;
            Modifier var81 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var85, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var76, null, var81, var84, $composerx, 432, 0);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(1825811407);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd((Composer)it$iv);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var95 = $composer.endRestartGroup();
      if (var95 != null) {
         var95.updateScope(DesktopSongMenuUiKt::DesktopMenuRow_NZt02no$lambda$3);
      }
   }

   @FunctionKeyMeta(key = 737419465, startOffset = 40397, endOffset = 41331)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopMoreButton(
      @NotNull Function0<Unit> onClick, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var4
   ) {
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(737419465);
      ComposerKt.sourceInformation($composer, "C(DesktopMoreButton)N(onClick,modifier)932@40495L39,933@40566L25,934@40596L733:DesktopSongMenuUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 4 : 2;
      }

      if ((var4 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(modifier) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if ((var4 & 2) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(737419465, $dirty, -1, "com.music.bitchord.desktop.DesktopMoreButton (DesktopSongMenuUi.kt:931)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -9494800, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer modifier$iv = $composer;
         boolean invalid$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv = modifier$iv.rememberedValue();
         int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var13/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopMoreButton$interaction$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            modifier$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableInteractionSource hovered$delegate = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource interaction = hovered$delegate;
         State hovered$delegatex = HoverInteractionKt.collectIsHoveredAsState(interaction, $composer, 6);
         int $this$dp$iv = 34;
         invalid$iv = (boolean)0;
         Modifier var88 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(modifier, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         int $this$dp$ivx = 17;
         invalid$iv = (boolean)0;
         Modifier var77 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            HoverableKt.hoverable$default(
               BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
                  ClipKt.clip(
                     var88,
                     RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                        Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
                     )
                  ),
                  DesktopMoreButton$lambda$1(hovered$delegatex)
                     ? Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                        Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.12F, 0.0F, 0.0F, 0.0F, 14, null
                     )
                     : Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */(),
                  null,
                  2,
                  null
               ),
               interaction,
               false,
               2,
               null
            ),
            false,
            null,
            null,
            null,
            onClick,
            15,
            null
         );
         Alignment var80 = Alignment.Companion.getCenter();
         it$iv = $composer;
         byte var83 = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            (Composer)it$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var80, propagateMinConstraints$iv);
         Modifier modifier$iv$iv = var77;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = (Composer)it$iv;
         int $changed$iv$iv = 112 & var83 << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, modifier$iv$iv);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = $composer$iv$iv;
         int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$iv.startReusableNode();
         if ($composer$iv$iv$iv.getInserting()) {
            $composer$iv$iv$iv.createNode(factory$iv$iv$iv);
         } else {
            $composer$iv$iv$iv.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$iv);
         int var28/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var31/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & var83 >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$DesktopMoreButton_u24lambda_u242 = BoxScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Box-DesktopSongMenuUiKt$DesktopMoreButton$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 439630607, "C944@40986L337:DesktopSongMenuUi.kt#crriy5");
         int $this$dp$ivxx = 3;
         int $i$f$getDp = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var86 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
         Composer $composer$ivx = $composerx;
         int $changed$ivx = 48;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Modifier modifier$ivx = Modifier.Companion;
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(var86, verticalAlignment$iv, $composer$ivx, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3);
         Modifier modifier$iv$ivx = modifier$ivx;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = $composer$ivx;
         int $changed$iv$ivx = 112 & $changed$ivx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, modifier$iv$ivx);
         Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$ivx = $composer$iv$ivx;
         int $changed$iv$iv$ivx = 6 | 896 & $changed$iv$ivx << 6;
         int $i$f$ReusableComposeNodex = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$ivx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$ivx.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$ivx.startReusableNode();
         if ($composer$iv$iv$ivx.getInserting()) {
            $composer$iv$iv$ivx.createNode(factory$iv$iv$ivx);
         } else {
            $composer$iv$iv$ivx.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivx);
         int var56/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var59/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerxx = $composer$ivxx;
         RowScope $this$DesktopMoreButton_u24lambda_u242_u240 = RowScopeInstance.INSTANCE;
         int var63/* $VF was: $i$a$-Row-DesktopSongMenuUiKt$DesktopMoreButton$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 2017392227, "C:DesktopSongMenuUi.kt#crriy5");
         $composerxx.startReplaceGroup(-489112160);
         ComposerKt.sourceInformation($composerxx, "*946@41084L215");
         byte var64 = 3;

         for (int it = 0; it < var64; it++) {
            int var67/* $VF was: $i$a$-repeat-DesktopSongMenuUiKt$DesktopMoreButton$1$1$1 */ = 0;
            var88 = Modifier.Companion;
            double $this$dp$ivxxx = 3.5;
            int $i$f$getDpx = 0;
            var88 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var88, Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$ivxxx));
            int $this$dp$ivxxxx = 2;
            int $i$f$getDpxx = 0;
            BoxKt.Box(
               BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
                  ClipKt.clip(
                     var88,
                     RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                        Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)
                     )
                  ),
                  Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.75F, 0.0F, 0.0F, 0.0F, 14, null
                  ),
                  null,
                  2,
                  null
               ),
               $composerxx,
               0
            );
         }

         $composerxx.endReplaceGroup();
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd((Composer)it$iv);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var91 = $composer.endRestartGroup();
      if (var91 != null) {
         var91.updateScope(DesktopSongMenuUiKt::DesktopMoreButton$lambda$3);
      }
   }

   private static final Unit DesktopSongMenuAnchor$lambda$3$0$0(MutableState $open$delegate) {
      DesktopSongMenuAnchor$lambda$2($open$delegate, true);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuAnchor$lambda$3$1$0(MutableState $open$delegate) {
      DesktopSongMenuAnchor$lambda$2($open$delegate, false);
      return Unit.INSTANCE;
   }

   private static final boolean DesktopSongMenuAnchor$lambda$1(MutableState<Boolean> $open$delegate) {
      State $this$getValue$iv = $open$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopSongMenuAnchor$lambda$2(MutableState<Boolean> $open$delegate, boolean var1) {
      MutableState $this$setValue$iv = $open$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit DesktopSongMenuAnchor$lambda$4(
      Song $song,
      boolean $liked,
      DesktopSongActions $actions,
      Function0 $onToggleLike,
      Function0 $onRevertToOriginal,
      Function0 $onUpgradeQuality,
      Modifier $modifier,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      DesktopSongMenuAnchor(
         $song,
         $liked,
         $actions,
         $onToggleLike,
         $onRevertToOriginal,
         $onUpgradeQuality,
         $modifier,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$0$0$0(Function0 $it, Function0 $close) {
      $it.invoke();
      $close.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$1$0$0(Function0 $it, Function0 $close) {
      $it.invoke();
      $close.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$2$0$0(Function0 $it, Function0 $close) {
      $it.invoke();
      $close.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$3$0$0(Function0 $it, Function0 $close) {
      $it.invoke();
      $close.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$4$0$0(Function0 $it, Function0 $close) {
      $it.invoke();
      $close.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$5$0$0(Function0 $it, Function0 $close) {
      $it.invoke();
      $close.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$6$0$0(Function0 $it, Function0 $close) {
      $it.invoke();
      $close.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$7$0$0(Function0 $it, Function0 $close) {
      $it.invoke();
      $close.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$8$0(DesktopSongActions $actions, Song $song, Function0 $close) {
      $actions.getOnRemoveDownload().invoke($song);
      $close.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$9$0(DesktopSongActions $actions, Song $song) {
      $actions.getOnToggleDislike().invoke($song);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$10$0(DesktopSongActions $actions, Song $song, Function0 $close) {
      $actions.getOnAddToPlaylist().invoke($song);
      $close.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$11$0(DesktopSongActions $actions, Song $song, Function0 $close) {
      $actions.getOnDownload().invoke($song);
      $close.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$12$0(DesktopSongActions $actions, Song $song, Function0 $close) {
      $actions.getOnStartRadio().invoke($song);
      $close.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$13$0(DesktopSongActions $actions, Song $song, Function0 $close) {
      $actions.getOnPlayNext().invoke($song);
      $close.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$14$0(DesktopSongActions $actions, Song $song, Function0 $close) {
      $actions.getOnAddToQueue().invoke($song);
      $close.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$15$0(DesktopSongActions $actions, Function0 $close, String id) {
      Intrinsics.checkNotNullParameter(id, "id");
      $actions.getOnOpenAlbum().invoke(id);
      $close.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$16$0(DesktopSongActions $actions, Function0 $close, String id) {
      Intrinsics.checkNotNullParameter(id, "id");
      $actions.getOnOpenArtist().invoke(id);
      $close.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$17$0(DesktopSongActions $actions, Function0 $close, Integer it) {
      $actions.getOnSleepTimer().invoke(it);
      $close.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$18$0(DesktopSongActions $actions, Function0 $close) {
      $actions.getOnSleepAfterTrack().invoke();
      $close.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$19$0(DesktopSongActions $actions, Song $song, Function0 $close) {
      $actions.getOnShare().invoke($song);
      $close.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenuFor$lambda$20(
      Song $song,
      boolean $liked,
      DesktopSongActions $actions,
      Function0 $onToggleLike,
      Function0 $onRevertToOriginal,
      Function0 $onUpgradeQuality,
      Function0 $onDismiss,
      boolean $fromPlayer,
      Function0 $onShowLyrics,
      Function0 $onShowQueue,
      Function0 $onTranslate,
      boolean $showingTranslation,
      boolean $translateEnabled,
      Function0 $onRomanize,
      boolean $showingRomanization,
      boolean $romanizeEnabled,
      List $lyricsProviders,
      Function1 $onSelectLyricsProvider,
      Function2 $onSearchLyrics,
      int $lyricsOffsetMs,
      Function1 $onSetLyricsOffset,
      Function0 $onListenTogether,
      Function0 $onRemoveFromPlaylist,
      int $$changed,
      int $$changed1,
      int $$changed2,
      int $$default,
      Composer $composer,
      int $force
   ) {
      DesktopSongMenuFor(
         $song,
         $liked,
         $actions,
         $onToggleLike,
         $onRevertToOriginal,
         $onUpgradeQuality,
         $onDismiss,
         $fromPlayer,
         $onShowLyrics,
         $onShowQueue,
         $onTranslate,
         $showingTranslation,
         $translateEnabled,
         $onRomanize,
         $showingRomanization,
         $romanizeEnabled,
         $lyricsProviders,
         $onSelectLyricsProvider,
         $onSearchLyrics,
         $lyricsOffsetMs,
         $onSetLyricsOffset,
         $onListenTogether,
         $onRemoveFromPlaylist,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         RecomposeScopeImplKt.updateChangedFlags($$changed2),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenu$lambda$9$0$0(MutableState $pickingLyricsProvider$delegate) {
      DesktopSongMenu$lambda$5($pickingLyricsProvider$delegate, false);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenu$lambda$9$1$0(Function2 $onSearchLyrics, String title, String artist) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(artist, "artist");
      $onSearchLyrics.invoke(title, artist);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenu$lambda$9$2$0$0(Function1 $onSelectLyricsProvider, DesktopLyricsProviderRow $provider) {
      if ($onSelectLyricsProvider != null) {
         $onSelectLyricsProvider.invoke($provider.getLabel());
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenu$lambda$9$3$0(MutableState $pickingLyricsOffset$delegate) {
      DesktopSongMenu$lambda$8($pickingLyricsOffset$delegate, false);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenu$lambda$9$4$0(Function1 $onSetLyricsOffset, int it) {
      $onSetLyricsOffset.invoke(it);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenu$lambda$9$5$0(MutableState $pickingSleepTimer$delegate) {
      DesktopSongMenu$lambda$2($pickingSleepTimer$delegate, false);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenu$lambda$9$6$0$0(Function1 $onSleepTimer, int $minutes) {
      $onSleepTimer.invoke($minutes);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenu$lambda$9$7$0(Function1 $onSleepTimer) {
      $onSleepTimer.invoke(null);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenu$lambda$9$16$0(MutableState $pickingLyricsProvider$delegate) {
      DesktopSongMenu$lambda$5($pickingLyricsProvider$delegate, true);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenu$lambda$9$17$0(MutableState $pickingLyricsOffset$delegate) {
      DesktopSongMenu$lambda$8($pickingLyricsOffset$delegate, true);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenu$lambda$9$18$0(Function1 $onOpenAlbum, String $albumId) {
      $onOpenAlbum.invoke($albumId);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenu$lambda$9$19$0(Function1 $onOpenArtist, String $artistId) {
      $onOpenArtist.invoke($artistId);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenu$lambda$9$20$0(MutableState $pickingSleepTimer$delegate) {
      DesktopSongMenu$lambda$2($pickingSleepTimer$delegate, true);
      return Unit.INSTANCE;
   }

   private static final boolean DesktopSongMenu$lambda$1(MutableState<Boolean> $pickingSleepTimer$delegate) {
      State $this$getValue$iv = $pickingSleepTimer$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopSongMenu$lambda$2(MutableState<Boolean> $pickingSleepTimer$delegate, boolean var1) {
      MutableState $this$setValue$iv = $pickingSleepTimer$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final boolean DesktopSongMenu$lambda$4(MutableState<Boolean> $pickingLyricsProvider$delegate) {
      State $this$getValue$iv = $pickingLyricsProvider$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopSongMenu$lambda$5(MutableState<Boolean> $pickingLyricsProvider$delegate, boolean var1) {
      MutableState $this$setValue$iv = $pickingLyricsProvider$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final boolean DesktopSongMenu$lambda$7(MutableState<Boolean> $pickingLyricsOffset$delegate) {
      State $this$getValue$iv = $pickingLyricsOffset$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopSongMenu$lambda$8(MutableState<Boolean> $pickingLyricsOffset$delegate, boolean var1) {
      MutableState $this$setValue$iv = $pickingLyricsOffset$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   @FunctionKeyMeta(key = 1543464476, startOffset = 15269, endOffset = 26020)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopSongMenu$lambda$9(
      Function2 $onSearchLyrics,
      Song $song,
      List $lyricsProviders,
      Function1 $onSetLyricsOffset,
      int $lyricsOffsetMs,
      boolean $sleepAfterTrack,
      Function0 $onSleepAfterTrack,
      Integer $sleepTimerMinutes,
      Function1 $onSleepTimer,
      Function0 $onRevertToOriginal,
      Function0 $onUpgradeQuality,
      boolean $signedIn,
      boolean $isOffline,
      boolean $liked,
      Function0 $onToggleLike,
      boolean $disliked,
      Function0 $onToggleDislike,
      Function0 $onAddToPlaylist,
      Function0 $onRemoveFromPlaylist,
      boolean $downloadInProgress,
      Function0 $onDownload,
      boolean $downloaded,
      Function0 $onRemoveDownload,
      Function0 $onStartRadio,
      boolean $fromPlayer,
      Function0 $onPlayNext,
      Function0 $onAddToQueue,
      Function0 $onShowQueue,
      Function0 $onListenTogether,
      Function0 $onShowLyrics,
      Function0 $onTranslate,
      Function0 $onRomanize,
      Function1 $onSelectLyricsProvider,
      Function1 $onOpenAlbum,
      Function1 $onOpenArtist,
      Function0 $onShare,
      MutableState $pickingLyricsProvider$delegate,
      MutableState $pickingLyricsOffset$delegate,
      MutableState $pickingSleepTimer$delegate,
      boolean $showingTranslation,
      boolean $translateEnabled,
      boolean $showingRomanization,
      boolean $romanizeEnabled,
      Composer $composer,
      int $changed
   ) {
      ComposerKt.sourceInformation($composer, "C464@21597L105,541@25608L20,546@25842L28,542@25637L233:DesktopSongMenuUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1543464476, $changed, -1, "com.music.bitchord.desktop.DesktopSongMenu.<anonymous> (DesktopSongMenuUi.kt:340)");
         }

         if (DesktopSongMenu$lambda$4($pickingLyricsProvider$delegate)) {
            $composer.startReplaceGroup(-569355094);
            ComposerKt.sourceInformation($composer, "341@15620L33,341@15546L107,342@15666L20,*367@17048L50,359@16574L524");
            String var298 = DesktopStrings.INSTANCE.get("d_lyrics_provider", "Lyrics provider");
            ComposerKt.sourceInformationMarkerStart($composer, 1505655581, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
            Composer var110 = $composer;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = var110.rememberedValue();
            int var174/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var312;
            if (it$iv == Composer.Companion.getEmpty()) {
               String var233 = var298;
               int var189/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenu$1$1 */ = 0;
               Function0 var244 = DesktopSongMenuUiKt::DesktopSongMenu$lambda$9$0$0;
               var298 = var233;
               Object value$iv = var244;
               var110.updateRememberedValue(value$iv);
               var312 = value$iv;
            } else {
               var312 = it$iv;
            }

            Function0 var92 = (Function0)var312;
            ComposerKt.sourceInformationMarkerEnd($composer);
            DesktopMenuHeader(var298, var92, $composer, 48);
            DesktopMenuDivider($composer, 0);
            if ($onSearchLyrics != null) {
               $composer.startReplaceGroup(-569203132);
               ComposerKt.sourceInformation($composer, "347@15897L50,344@15745L221,349@15983L20");
               var298 = $song.getTitle();
               String var313 = $song.getArtist();
               ComposerKt.sourceInformationMarkerStart($composer, 1505664462, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
               var110 = $composer;
               invalid$iv = $composer.changed($onSearchLyrics);
               $i$f$cache = 0;
               it$iv = var110.rememberedValue();
               var174/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var321;
               if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                  var321 = it$iv;
               } else {
                  String var245 = var313;
                  String var234 = var298;
                  int var190/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenu$1$2 */ = 0;
                  Function2 var252 = DesktopSongMenuUiKt::DesktopSongMenu$lambda$9$1$0;
                  var298 = var234;
                  var313 = var245;
                  Object value$iv = var252;
                  var110.updateRememberedValue(value$iv);
                  var321 = value$iv;
               }

               Function2 var93 = (Function2)var321;
               ComposerKt.sourceInformationMarkerEnd($composer);
               DesktopLyricsSearchForm(var298, var313, var93, $composer, 0);
               DesktopMenuDivider($composer, 0);
               $composer.endReplaceGroup();
            } else {
               $composer.startReplaceGroup(-568924442);
               $composer.endReplaceGroup();
            }

            Iterable $this$forEach$iv = $lyricsProviders;
            int $i$f$forEach = 0;

            for (Object element$iv : $this$forEach$iv) {
               it$iv = (DesktopLyricsProviderRow)element$iv;
               var174/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               String status = ((DesktopLyricsProviderRow)it$iv).getCurrent()
                  ? DesktopStrings.INSTANCE.get("d_found", "Found")
                  : (
                     ((DesktopLyricsProviderRow)it$iv).getState() == LyricsProviderState.FOUND
                        ? DesktopStrings.INSTANCE.get("d_found", "Found")
                        : (
                           ((DesktopLyricsProviderRow)it$iv).getState() == LyricsProviderState.NOT_FOUND
                              ? DesktopStrings.INSTANCE.get("d_not_found", "Not found")
                              : (
                                 ((DesktopLyricsProviderRow)it$iv).getState() == LyricsProviderState.FETCHING
                                    ? DesktopStrings.INSTANCE.get("d_searching", "Searching…")
                                    : ""
                              )
                        )
                  );
               ImageVector var300 = BitChordIcons.INSTANCE.getMusicNote();
               String var314 = ((DesktopLyricsProviderRow)it$iv).getLabel();
               Object var322 = null;
               String var329 = status;
               boolean var336 = ((DesktopLyricsProviderRow)it$iv).getCurrent();
               boolean var343 = !((DesktopLyricsProviderRow)it$iv).getCurrent()
                  && ((DesktopLyricsProviderRow)it$iv).getState() != LyricsProviderState.NOT_FOUND;
               boolean var350 = false;
               ComposerKt.sourceInformationMarkerStart($composer, 613086011, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
               Composer var203 = $composer;
               boolean invalid$ivx = $composer.changed($onSelectLyricsProvider) | $composer.changed(it$iv);
               int $i$f$cachex = 0;
               Object it$ivx = var203.rememberedValue();
               int var213/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
               Object var357;
               if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
                  var357 = it$ivx;
               } else {
                  boolean var214 = false;
                  boolean var215 = var343;
                  boolean var216 = var336;
                  String var217 = status;
                  Object var218 = null;
                  String var219 = var314;
                  ImageVector var220 = var300;
                  int var221/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenu$1$3$1 */ = 0;
                  Function0 var222 = DesktopSongMenuUiKt::DesktopSongMenu$lambda$9$2$0$0;
                  var300 = var220;
                  var314 = var219;
                  var322 = var218;
                  var329 = var217;
                  var336 = var216;
                  var343 = var215;
                  var350 = var214;
                  Object value$iv = var222;
                  var203.updateRememberedValue(value$iv);
                  var357 = value$iv;
               }

               Function0 var67 = (Function0)var357;
               ComposerKt.sourceInformationMarkerEnd($composer);
               DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
                  var300, var314, (Color)var322, var329, var336, var343, var350, var67, $composer, 0, 68
               );
            }

            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            return Unit.INSTANCE;
         }

         $composer.startReplaceGroup(-567790586);
         $composer.endReplaceGroup();
         if (DesktopSongMenu$lambda$7($pickingLyricsOffset$delegate) && $onSetLyricsOffset != null) {
            $composer.startReplaceGroup(-567528047);
            ComposerKt.sourceInformation($composer, "375@17500L31,375@17430L101,376@17544L20,377@17620L25,377@17577L68");
            String var296 = DesktopStrings.INSTANCE.get("d_lyrics_offset", "Lyrics offset");
            ComposerKt.sourceInformationMarkerStart($composer, 1505715739, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
            Composer var108 = $composer;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = var108.rememberedValue();
            int var172/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var310;
            if (it$iv == Composer.Companion.getEmpty()) {
               String var231 = var296;
               int var187/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenu$1$4 */ = 0;
               Function0 var242 = DesktopSongMenuUiKt::DesktopSongMenu$lambda$9$3$0;
               var296 = var231;
               Object value$iv = var242;
               var108.updateRememberedValue(value$iv);
               var310 = value$iv;
            } else {
               var310 = it$iv;
            }

            Function0 var90 = (Function0)var310;
            ComposerKt.sourceInformationMarkerEnd($composer);
            DesktopMenuHeader(var296, var90, $composer, 48);
            DesktopMenuDivider($composer, 0);
            int var297 = $lyricsOffsetMs;
            ComposerKt.sourceInformationMarkerStart($composer, 1505719573, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
            var108 = $composer;
            invalid$iv = $composer.changed($onSetLyricsOffset);
            $i$f$cache = 0;
            it$iv = var108.rememberedValue();
            var172/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var310 = it$iv;
            } else {
               int var232 = $lyricsOffsetMs;
               int var188/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenu$1$5 */ = 0;
               Function1 var243 = DesktopSongMenuUiKt::DesktopSongMenu$lambda$9$4$0;
               var297 = var232;
               Object value$iv = var243;
               var108.updateRememberedValue(value$iv);
               var310 = value$iv;
            }

            Function1 var91 = (Function1)var310;
            ComposerKt.sourceInformationMarkerEnd($composer);
            DesktopLyricsOffsetControl(var297, var91, $composer, 0);
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            return Unit.INSTANCE;
         }

         $composer.startReplaceGroup(-567261850);
         $composer.endReplaceGroup();
         if (DesktopSongMenu$lambda$1($pickingSleepTimer$delegate)) {
            $composer.startReplaceGroup(-567197029);
            ComposerKt.sourceInformation($composer, "381@17803L29,381@17739L93,382@17845L20,390@18266L246");
            String var293 = DesktopStrings.INSTANCE.get("sleep_timer", "Sleep timer");
            ComposerKt.sourceInformationMarkerStart($composer, 1505725433, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
            Composer var105 = $composer;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = var105.rememberedValue();
            int var169/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var306;
            if (it$iv == Composer.Companion.getEmpty()) {
               String var229 = var293;
               int var182/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenu$1$6 */ = 0;
               Function0 var240 = DesktopSongMenuUiKt::DesktopSongMenu$lambda$9$5$0;
               var293 = var229;
               Object value$iv = var240;
               var105.updateRememberedValue(value$iv);
               var306 = value$iv;
            } else {
               var306 = it$iv;
            }

            Function0 var87 = (Function0)var306;
            ComposerKt.sourceInformationMarkerEnd($composer);
            DesktopMenuHeader(var293, var87, $composer, 48);
            DesktopMenuDivider($composer, 0);
            $composer.startReplaceGroup(1505728985);
            ComposerKt.sourceInformation($composer, "*388@18214L25,384@17941L298");
            Iterable $this$forEach$iv = DesktopSleepTimer.INSTANCE.getPresets();
            int $i$f$forEach = 0;

            for (Object element$iv : $this$forEach$iv) {
               it$iv = ((Number)element$iv).intValue();
               var169/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               ImageVector var294 = BitChordIcons.INSTANCE.getClock();
               DesktopStrings var307 = DesktopStrings.INSTANCE;
               Object[] var183 = new Object[]{Integer.valueOf((int)it$iv)};
               String var308 = var307.format("d_count_minutes", var183, it$iv + " minutes");
               Object var319 = null;
               Object var327 = null;
               int var184 = (int)it$iv;
               boolean var334 = $sleepTimerMinutes != null && $sleepTimerMinutes == var184 && !$sleepAfterTrack;
               boolean var341 = false;
               boolean var348 = false;
               ComposerKt.sourceInformationMarkerStart($composer, -758326742, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
               Composer var197 = $composer;
               boolean invalid$ivx = $composer.changed($onSleepTimer) | $composer.changed((int)it$iv);
               int $i$f$cachex = 0;
               Object it$ivx = var197.rememberedValue();
               int var56/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
               Object var355;
               if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
                  var355 = it$ivx;
               } else {
                  boolean var57 = false;
                  boolean var58 = false;
                  boolean var59 = var334;
                  Object var60 = null;
                  Object var61 = null;
                  String var62 = var308;
                  ImageVector var63 = var294;
                  int var64/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenu$1$7$1 */ = 0;
                  Function0 var65 = DesktopSongMenuUiKt::DesktopSongMenu$lambda$9$6$0$0;
                  var294 = var63;
                  var308 = var62;
                  var319 = var61;
                  var327 = var60;
                  var334 = var59;
                  var341 = var58;
                  var348 = var57;
                  Object value$iv = var65;
                  var197.updateRememberedValue(value$iv);
                  var355 = value$iv;
               }

               Function0 var185 = (Function0)var355;
               ComposerKt.sourceInformationMarkerEnd($composer);
               DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
                  var294, var308, (Color)var319, (String)var327, var334, var341, var348, var185, $composer, 0, 108
               );
            }

            $composer.endReplaceGroup();
            DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
               BitChordIcons.INSTANCE.getClock(),
               DesktopStrings.INSTANCE.get("d_end_of_this_track", "End of this track"),
               null,
               null,
               $sleepAfterTrack,
               false,
               false,
               $onSleepAfterTrack,
               $composer,
               0,
               108
            );
            if ($sleepTimerMinutes == null && !$sleepAfterTrack) {
               $composer.startReplaceGroup(-566219258);
               $composer.endReplaceGroup();
            } else {
               $composer.startReplaceGroup(-566381667);
               ComposerKt.sourceInformation($composer, "397@18593L20,398@18708L22,398@18630L100");
               DesktopMenuDivider($composer, 0);
               ImageVector var295 = BitChordIcons.INSTANCE.getClock();
               String var309 = DesktopStrings.INSTANCE.get("d_turn_off", "Turn off");
               Object var320 = null;
               Object var328 = null;
               boolean var335 = false;
               boolean var342 = false;
               boolean var349 = false;
               ComposerKt.sourceInformationMarkerStart($composer, 1505754386, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
               var105 = $composer;
               invalid$iv = $composer.changed($onSleepTimer);
               $i$f$cache = 0;
               it$iv = var105.rememberedValue();
               var169/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var356;
               if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                  var356 = it$iv;
               } else {
                  boolean var273 = false;
                  boolean var268 = false;
                  boolean var263 = false;
                  Object var258 = null;
                  Object var251 = null;
                  String var241 = var309;
                  ImageVector var230 = var295;
                  int var186/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenu$1$8 */ = 0;
                  Function0 var278 = DesktopSongMenuUiKt::DesktopSongMenu$lambda$9$7$0;
                  var295 = var230;
                  var309 = var241;
                  var320 = var251;
                  var328 = var258;
                  var335 = var263;
                  var342 = var268;
                  var349 = var273;
                  Object value$iv = var278;
                  var105.updateRememberedValue(value$iv);
                  var356 = value$iv;
               }

               var87 = (Function0)var356;
               ComposerKt.sourceInformationMarkerEnd($composer);
               DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
                  var295, var309, (Color)var320, (String)var328, var335, var342, var349, var87, $composer, 0, 124
               );
               $composer.endReplaceGroup();
            }

            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            return Unit.INSTANCE;
         }

         $composer.startReplaceGroup(-566171642);
         $composer.endReplaceGroup();
         Function0 var10000 = $onRevertToOriginal;
         if ($onRevertToOriginal == null) {
            var10000 = $onUpgradeQuality;
         }

         Function0 albumId = var10000;
         if (albumId == null) {
            $composer.startReplaceGroup(-566066863);
            $composer.endReplaceGroup();
            var10000 = null;
         } else {
            $composer.startReplaceGroup(-566066862);
            ComposerKt.sourceInformation($composer, "*405@18915L269,410@19197L20");
            Function0 artistId = albumId;
            Function0 action = artistId;
            int var48/* $VF was: $i$a$-let-DesktopSongMenuUiKt$DesktopSongMenu$1$9 */ = 0;
            DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
               $onRevertToOriginal != null ? BitChordIcons.INSTANCE.getUndo() : BitChordIcons.INSTANCE.getAudioLines(),
               $onRevertToOriginal != null ? "Revert to original" : "Upgrade quality",
               null,
               null,
               false,
               false,
               false,
               action,
               $composer,
               0,
               124
            );
            DesktopMenuDivider($composer, 0);
            $composer.endReplaceGroup();
         }

         if ($signedIn && !$isOffline) {
            $composer.startReplaceGroup(-565683485);
            ComposerKt.sourceInformation($composer, "414@19279L280,420@19572L294");
            DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
               $liked ? BitChordIcons.INSTANCE.getStarFilled() : BitChordIcons.INSTANCE.getStar(),
               $liked ? "Remove from liked" : "Like",
               $liked ? Color.box_impl/* $VF was: box-impl */(DesktopAccentKt.getDesktopAccent()) : null,
               null,
               false,
               false,
               false,
               $onToggleLike,
               $composer,
               0,
               120
            );
            DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
               $disliked ? BitChordIcons.INSTANCE.getThumbDown() : BitChordIcons.INSTANCE.getThumbDown(),
               $disliked ? "Undo dislike" : "Dislike",
               $disliked ? Color.box_impl/* $VF was: box-impl */(DesktopAccentKt.getDesktopAccent()) : null,
               null,
               false,
               false,
               false,
               $onToggleDislike,
               $composer,
               0,
               120
            );
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-565096314);
            $composer.endReplaceGroup();
         }

         if (!$isOffline) {
            $composer.startReplaceGroup(-565067081);
            ComposerKt.sourceInformation($composer, "428@19915L119");
            DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
               BitChordIcons.INSTANCE.getListPlus(),
               DesktopStrings.INSTANCE.get("add_to_playlist", "Add to playlist"),
               null,
               null,
               false,
               false,
               false,
               $onAddToPlaylist,
               $composer,
               0,
               124
            );
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-564929658);
            $composer.endReplaceGroup();
         }

         if ($onRemoveFromPlaylist == null) {
            $composer.startReplaceGroup(-564725865);
            $composer.endReplaceGroup();
            var10000 = null;
         } else {
            $composer.startReplaceGroup(-564725864);
            ComposerKt.sourceInformation($composer, "*433@20261L178");
            albumId = $onRemoveFromPlaylist;
            Function0 it = albumId;
            int var113/* $VF was: $i$a$-let-DesktopSongMenuUiKt$DesktopSongMenu$1$10 */ = 0;
            DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
               BitChordIcons.INSTANCE.getMinus(),
               DesktopStrings.INSTANCE.get("d_remove_from_playlist", "Remove from playlist"),
               null,
               null,
               false,
               false,
               false,
               it,
               $composer,
               0,
               124
            );
            $composer.endReplaceGroup();
         }

         if (!$signedIn && $isOffline) {
            $composer.startReplaceGroup(-564471354);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(1505811280);
            ComposerKt.sourceInformation($composer, "439@20486L20");
            DesktopMenuDivider($composer, 0);
            $composer.endReplaceGroup();
         }

         if ($downloadInProgress) {
            $composer.startReplaceGroup(1505822361);
            ComposerKt.sourceInformation($composer, "445@20826L221");
            DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
               BitChordIcons.INSTANCE.getDownload(),
               DesktopStrings.INSTANCE.get("cancel_download", "Cancel download"),
               null,
               null,
               false,
               false,
               true,
               $onDownload,
               $composer,
               1572864,
               60
            );
            $composer.endReplaceGroup();
         } else if ($downloaded) {
            $composer.startReplaceGroup(1505830375);
            ComposerKt.sourceInformation($composer, "451@21074L299");
            DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
               BitChordIcons.INSTANCE.getCheck(),
               DesktopStrings.INSTANCE.get("saved_to_downloads", "Saved to Downloads"),
               Color.box_impl/* $VF was: box-impl */(DesktopAccentKt.getDesktopAccent()),
               DesktopStrings.INSTANCE.get("delete", "Delete"),
               false,
               false,
               false,
               $onRemoveDownload,
               $composer,
               0,
               112
            );
            $composer.endReplaceGroup();
         } else if (!$isOffline) {
            $composer.startReplaceGroup(1505840686);
            ComposerKt.sourceInformation($composer, "458@21400L178");
            DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
               BitChordIcons.INSTANCE.getDownload(),
               DesktopStrings.INSTANCE.get("download", "Download"),
               null,
               null,
               false,
               false,
               false,
               $onDownload,
               $composer,
               0,
               124
            );
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-563398010);
            $composer.endReplaceGroup();
         }

         DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
            BitChordIcons.INSTANCE.getRadio(),
            DesktopStrings.INSTANCE.get("start_radio", "Start radio"),
            null,
            null,
            false,
            false,
            false,
            $onStartRadio,
            $composer,
            0,
            124
         );
         if (!$fromPlayer) {
            $composer.startReplaceGroup(-563042099);
            ComposerKt.sourceInformation($composer, "469@21953L103,470@22069L109");
            DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
               BitChordIcons.INSTANCE.getListStart(),
               DesktopStrings.INSTANCE.get("play_next", "Play next"),
               null,
               null,
               false,
               false,
               false,
               $onPlayNext,
               $composer,
               0,
               124
            );
            DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
               BitChordIcons.INSTANCE.getListEnd(),
               DesktopStrings.INSTANCE.get("add_to_queue", "Add to queue"),
               null,
               null,
               false,
               false,
               false,
               $onAddToQueue,
               $composer,
               0,
               124
            );
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-562802810);
            $composer.endReplaceGroup();
         }

         if ($onShowQueue == null) {
            $composer.startReplaceGroup(-562586710);
            $composer.endReplaceGroup();
            var10000 = null;
         } else {
            $composer.startReplaceGroup(-562586709);
            ComposerKt.sourceInformation($composer, "*476@22420L95");
            albumId = $onShowQueue;
            Function0 it = albumId;
            int var114/* $VF was: $i$a$-let-DesktopSongMenuUiKt$DesktopSongMenu$1$11 */ = 0;
            DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
               BitChordIcons.INSTANCE.getQueue(),
               DesktopStrings.INSTANCE.get("d_view_queue", "View queue"),
               null,
               null,
               false,
               false,
               false,
               it,
               $composer,
               0,
               124
            );
            $composer.endReplaceGroup();
         }

         if ($onListenTogether == null) {
            $composer.startReplaceGroup(-562356163);
            $composer.endReplaceGroup();
            var10000 = null;
         } else {
            $composer.startReplaceGroup(-562356162);
            ComposerKt.sourceInformation($composer, "*480@22652L108");
            albumId = $onListenTogether;
            Function0 it = albumId;
            int var115/* $VF was: $i$a$-let-DesktopSongMenuUiKt$DesktopSongMenu$1$12 */ = 0;
            DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
               BitChordIcons.INSTANCE.getHeadphones(),
               DesktopStrings.INSTANCE.get("listen_together", "Listen together"),
               null,
               null,
               false,
               false,
               false,
               it,
               $composer,
               0,
               124
            );
            $composer.endReplaceGroup();
         }

         if ($onShowLyrics == null && $onTranslate == null && $onRomanize == null && $onSelectLyricsProvider == null && $onSetLyricsOffset == null) {
            $composer.startReplaceGroup(-560026202);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-561633955);
            ComposerKt.sourceInformation($composer, "491@23328L20");
            DesktopMenuDivider($composer, 0);
            if ($onShowLyrics == null) {
               $composer.startReplaceGroup(-561621153);
               $composer.endReplaceGroup();
               var10000 = null;
            } else {
               $composer.startReplaceGroup(-561621152);
               ComposerKt.sourceInformation($composer, "*493@23397L98");
               albumId = $onShowLyrics;
               Function0 it = albumId;
               int var116/* $VF was: $i$a$-let-DesktopSongMenuUiKt$DesktopSongMenu$1$13 */ = 0;
               DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
                  BitChordIcons.INSTANCE.getLyrics(),
                  DesktopStrings.INSTANCE.get("d_view_lyrics", "View lyrics"),
                  null,
                  null,
                  false,
                  false,
                  false,
                  it,
                  $composer,
                  0,
                  124
               );
               $composer.endReplaceGroup();
            }

            if ($onTranslate == null) {
               $composer.startReplaceGroup(-561456481);
               $composer.endReplaceGroup();
               var10000 = null;
            } else {
               $composer.startReplaceGroup(-561456480);
               ComposerKt.sourceInformation($composer, "*496@23557L290");
               albumId = $onTranslate;
               Function0 it = albumId;
               int var117/* $VF was: $i$a$-let-DesktopSongMenuUiKt$DesktopSongMenu$1$14 */ = 0;
               ImageVector var133 = BitChordIcons.INSTANCE.getLanguages();
               String invalid$iv = DesktopStrings.INSTANCE.get("d_translate", "Translate");
               DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
                  var133, invalid$iv, null, null, $showingTranslation, $translateEnabled, false, it, $composer, 0, 76
               );
               $composer.endReplaceGroup();
            }

            if ($onRomanize == null) {
               $composer.startReplaceGroup(-561108475);
               $composer.endReplaceGroup();
               var10000 = null;
            } else {
               $composer.startReplaceGroup(-561108474);
               ComposerKt.sourceInformation($composer, "*505@23908L284");
               albumId = $onRomanize;
               Function0 it = albumId;
               int var118/* $VF was: $i$a$-let-DesktopSongMenuUiKt$DesktopSongMenu$1$15 */ = 0;
               ImageVector var134 = BitChordIcons.INSTANCE.getGlobe();
               String var149 = DesktopStrings.INSTANCE.get("d_romanize", "Romanize");
               DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
                  var134, var149, null, null, $showingRomanization, $romanizeEnabled, false, it, $composer, 0, 76
               );
               $composer.endReplaceGroup();
            }

            if ($onSelectLyricsProvider != null && !$lyricsProviders.isEmpty()) {
               $composer.startReplaceGroup(-560710589);
               ComposerKt.sourceInformation($composer, "518@24564L32,514@24305L291");
               ImageVector var286 = BitChordIcons.INSTANCE.getMusicNote();
               String var10001 = DesktopStrings.INSTANCE.get("d_lyrics_provider", "Lyrics provider");
               Iterable var101 = $lyricsProviders;
               Object var70 = null;
               String var69 = var10001;
               ImageVector var68 = var286;
               int $i$f$firstOrNull = 0;
               Iterator var135 = var101.iterator();

               while (true) {
                  if (!var135.hasNext()) {
                     var10000 = null;
                     break;
                  }

                  Object element$iv = var135.next();
                  DesktopLyricsProviderRow it = (DesktopLyricsProviderRow)element$iv;
                  int var51/* $VF was: $i$a$-firstOrNull-DesktopSongMenuUiKt$DesktopSongMenu$1$16 */ = 0;
                  if (it.getCurrent()) {
                     var10000 = (Function0)element$iv;
                     break;
                  }
               }

               Object var71 = var10000;
               ImageVector var288 = var68;
               var10001 = var69;
               Object var10002 = var70;
               DesktopLyricsProviderRow var82 = (DesktopLyricsProviderRow)var71;
               String var83 = var82 != null ? var82.getLabel() : null;
               String var10003 = var83;
               if (var83 == null) {
                  var10003 = "";
               }

               boolean var10004 = false;
               boolean var10005 = false;
               boolean var10006 = false;
               ComposerKt.sourceInformationMarkerStart($composer, 1505941788, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
               Composer var102 = $composer;
               boolean invalid$iv = false;
               int $i$f$cache = 0;
               Object it$iv = var102.rememberedValue();
               int var164/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var10007;
               if (it$iv == Composer.Companion.getEmpty()) {
                  boolean var74 = false;
                  boolean var73 = false;
                  boolean var72 = false;
                  String var253 = var10003;
                  var70 = var70;
                  var69 = var69;
                  var68 = var68;
                  int var177/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenu$1$17 */ = 0;
                  Function0 var75 = DesktopSongMenuUiKt::DesktopSongMenu$lambda$9$16$0;
                  var288 = var68;
                  var10001 = var69;
                  var10002 = var70;
                  var10003 = var253;
                  var10004 = var72;
                  var10005 = var73;
                  var10006 = var74;
                  Object value$iv = var75;
                  var102.updateRememberedValue(value$iv);
                  var10007 = value$iv;
               } else {
                  var10007 = it$iv;
               }

               albumId = (Function0)var10007;
               ComposerKt.sourceInformationMarkerEnd($composer);
               DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
                  var288, var10001, (Color)var10002, var10003, var10004, var10005, var10006, albumId, $composer, 12582912, 116
               );
               $composer.endReplaceGroup();
            } else {
               $composer.startReplaceGroup(-560400186);
               $composer.endReplaceGroup();
            }

            if ($onSetLyricsOffset != null) {
               $composer.startReplaceGroup(-560346525);
               ComposerKt.sourceInformation($composer, "525@24933L30,521@24672L291");
               ImageVector var289 = BitChordIcons.INSTANCE.getSliders();
               String var302 = DesktopStrings.INSTANCE.get("d_lyrics_offset", "Lyrics offset");
               Object var315 = null;
               String var323 = $lyricsOffsetMs != 0 ? formatLyricsOffset($lyricsOffsetMs) : "";
               boolean var330 = false;
               boolean var337 = false;
               boolean var344 = false;
               ComposerKt.sourceInformationMarkerStart($composer, 1505953594, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
               Composer var103 = $composer;
               boolean invalid$iv = false;
               int $i$f$cache = 0;
               Object it$iv = var103.rememberedValue();
               int var165/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var351;
               if (it$iv == Composer.Companion.getEmpty()) {
                  boolean var269 = false;
                  boolean var264 = false;
                  boolean var259 = false;
                  String var254 = var323;
                  Object var247 = null;
                  String var236 = var302;
                  ImageVector var225 = var289;
                  int var178/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenu$1$18 */ = 0;
                  Function0 var274 = DesktopSongMenuUiKt::DesktopSongMenu$lambda$9$17$0;
                  var289 = var225;
                  var302 = var236;
                  var315 = var247;
                  var323 = var254;
                  var330 = var259;
                  var337 = var264;
                  var344 = var269;
                  Object value$iv = var274;
                  var103.updateRememberedValue(value$iv);
                  var351 = value$iv;
               } else {
                  var351 = it$iv;
               }

               albumId = (Function0)var351;
               ComposerKt.sourceInformationMarkerEnd($composer);
               DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
                  var289, var302, (Color)var315, var323, var330, var337, var344, albumId, $composer, 12582912, 116
               );
               $composer.endReplaceGroup();
            } else {
               $composer.startReplaceGroup(-560036122);
               $composer.endReplaceGroup();
            }

            $composer.endReplaceGroup();
         }

         String albumIdx = $song.getAlbumId();
         String artistId = $song.getArtistId();
         if (albumIdx != null && $onOpenAlbum != null || artistId != null && $onOpenArtist != null) {
            $composer.startReplaceGroup(-559840047);
            ComposerKt.sourceInformation($composer, "532@25175L20");
            DesktopMenuDivider($composer, 0);
            if (albumIdx != null && $onOpenAlbum != null) {
               $composer.startReplaceGroup(-559759106);
               ComposerKt.sourceInformation($composer, "534@25350L24,534@25270L104");
               ImageVector var290 = BitChordIcons.INSTANCE.getAlbum();
               String var303 = DesktopStrings.INSTANCE.get("open_album", "Open album");
               Object var316 = null;
               Object var324 = null;
               boolean var331 = false;
               boolean var338 = false;
               boolean var345 = false;
               ComposerKt.sourceInformationMarkerStart($composer, 1505966932, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
               Composer var138 = $composer;
               boolean invalid$iv = $composer.changed($onOpenAlbum) | $composer.changed(albumIdx);
               int $i$f$cache = 0;
               Object it$iv = var138.rememberedValue();
               int var193/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var352;
               if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                  var352 = it$iv;
               } else {
                  boolean var270 = false;
                  boolean var265 = false;
                  boolean var260 = false;
                  Object var255 = null;
                  Object var248 = null;
                  String var237 = var303;
                  ImageVector var226 = var290;
                  int var53/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenu$1$19 */ = 0;
                  Function0 var275 = DesktopSongMenuUiKt::DesktopSongMenu$lambda$9$18$0;
                  var290 = var226;
                  var303 = var237;
                  var316 = var248;
                  var324 = var255;
                  var331 = var260;
                  var338 = var265;
                  var345 = var270;
                  Object value$iv = var275;
                  var138.updateRememberedValue(value$iv);
                  var352 = value$iv;
               }

               Function0 var122 = (Function0)var352;
               ComposerKt.sourceInformationMarkerEnd($composer);
               DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
                  var290, var303, (Color)var316, (String)var324, var331, var338, var345, var122, $composer, 0, 124
               );
               $composer.endReplaceGroup();
            } else {
               $composer.startReplaceGroup(-559628410);
               $composer.endReplaceGroup();
            }

            if (artistId != null && $onOpenArtist != null) {
               $composer.startReplaceGroup(-559565511);
               ComposerKt.sourceInformation($composer, "537@25548L26,537@25465L109");
               ImageVector var291 = BitChordIcons.INSTANCE.getPerson();
               String var304 = DesktopStrings.INSTANCE.get("open_artist", "Open artist");
               Object var317 = null;
               Object var325 = null;
               boolean var332 = false;
               boolean var339 = false;
               boolean var346 = false;
               ComposerKt.sourceInformationMarkerStart($composer, 1505973270, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
               Composer var139 = $composer;
               boolean invalid$iv = $composer.changed($onOpenArtist) | $composer.changed(artistId);
               int $i$f$cache = 0;
               Object it$iv = var139.rememberedValue();
               int var194/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var353;
               if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                  var353 = it$iv;
               } else {
                  boolean var271 = false;
                  boolean var266 = false;
                  boolean var261 = false;
                  Object var256 = null;
                  Object var249 = null;
                  String var238 = var304;
                  ImageVector var227 = var291;
                  int var204/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenu$1$20 */ = 0;
                  Function0 var276 = DesktopSongMenuUiKt::DesktopSongMenu$lambda$9$19$0;
                  var291 = var227;
                  var304 = var238;
                  var317 = var249;
                  var325 = var256;
                  var332 = var261;
                  var339 = var266;
                  var346 = var271;
                  Object value$iv = var276;
                  var139.updateRememberedValue(value$iv);
                  var353 = value$iv;
               }

               Function0 var123 = (Function0)var353;
               ComposerKt.sourceInformationMarkerEnd($composer);
               DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
                  var291, var304, (Color)var317, (String)var325, var332, var339, var346, var123, $composer, 0, 124
               );
               $composer.endReplaceGroup();
            } else {
               $composer.startReplaceGroup(-559430010);
               $composer.endReplaceGroup();
            }

            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-559420090);
            $composer.endReplaceGroup();
         }

         DesktopMenuDivider($composer, 0);
         ImageVector var292 = BitChordIcons.INSTANCE.getClock();
         String var305 = DesktopStrings.INSTANCE.get("sleep_timer", "Sleep timer");
         Object var318 = null;
         String var326 = sleepTimerLabel($sleepTimerMinutes, $sleepAfterTrack);
         boolean var333 = false;
         boolean var340 = false;
         boolean var347 = false;
         ComposerKt.sourceInformationMarkerStart($composer, 1505982680, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer var140 = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = var140.rememberedValue();
         int var195/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var354;
         if (it$iv == Composer.Companion.getEmpty()) {
            boolean var272 = false;
            boolean var267 = false;
            boolean var262 = false;
            String var257 = var326;
            Object var250 = null;
            String var239 = var305;
            ImageVector var228 = var292;
            int var205/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopSongMenu$1$21 */ = 0;
            Function0 var277 = DesktopSongMenuUiKt::DesktopSongMenu$lambda$9$20$0;
            var292 = var228;
            var305 = var239;
            var318 = var250;
            var326 = var257;
            var333 = var262;
            var340 = var267;
            var347 = var272;
            Object value$iv = var277;
            var140.updateRememberedValue(value$iv);
            var354 = value$iv;
         } else {
            var354 = it$iv;
         }

         Function0 var124 = (Function0)var354;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
            var292, var305, (Color)var318, var326, var333, var340, var347, var124, $composer, 12582912, 116
         );
         if (!$isOffline) {
            $composer.startReplaceGroup(-559121777);
            ComposerKt.sourceInformation($composer, "548@25909L95");
            DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
               BitChordIcons.INSTANCE.getArrowUpRight(),
               DesktopStrings.INSTANCE.get("share", "Share"),
               null,
               null,
               false,
               false,
               false,
               $onShare,
               $composer,
               0,
               124
            );
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-559007418);
            $composer.endReplaceGroup();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopSongMenu$lambda$10(
      Song $song,
      boolean $signedIn,
      LikeStatus $likeStatus,
      boolean $downloaded,
      boolean $downloadInProgress,
      Function0 $onRemoveDownload,
      Integer $sleepTimerMinutes,
      boolean $sleepAfterTrack,
      Function0 $onRevertToOriginal,
      Function0 $onUpgradeQuality,
      Function0 $onToggleLike,
      Function0 $onToggleDislike,
      Function0 $onAddToPlaylist,
      Function0 $onDownload,
      Function0 $onStartRadio,
      Function0 $onPlayNext,
      Function0 $onAddToQueue,
      Function1 $onOpenAlbum,
      Function1 $onOpenArtist,
      Function1 $onSleepTimer,
      Function0 $onSleepAfterTrack,
      Function0 $onShare,
      boolean $fromPlayer,
      Function0 $onShowLyrics,
      Function0 $onShowQueue,
      Function0 $onTranslate,
      boolean $showingTranslation,
      boolean $translateEnabled,
      Function0 $onRomanize,
      boolean $showingRomanization,
      boolean $romanizeEnabled,
      List $lyricsProviders,
      Function1 $onSelectLyricsProvider,
      Function2 $onSearchLyrics,
      int $lyricsOffsetMs,
      Function1 $onSetLyricsOffset,
      Function0 $onListenTogether,
      Function0 $onRemoveFromPlaylist,
      Function0 $onDismiss,
      int $$changed,
      int $$changed1,
      int $$changed2,
      int $$changed3,
      int $$default,
      int $$default1,
      Composer $composer,
      int $force
   ) {
      DesktopSongMenu(
         $song,
         $signedIn,
         $likeStatus,
         $downloaded,
         $downloadInProgress,
         $onRemoveDownload,
         $sleepTimerMinutes,
         $sleepAfterTrack,
         $onRevertToOriginal,
         $onUpgradeQuality,
         $onToggleLike,
         $onToggleDislike,
         $onAddToPlaylist,
         $onDownload,
         $onStartRadio,
         $onPlayNext,
         $onAddToQueue,
         $onOpenAlbum,
         $onOpenArtist,
         $onSleepTimer,
         $onSleepAfterTrack,
         $onShare,
         $fromPlayer,
         $onShowLyrics,
         $onShowQueue,
         $onTranslate,
         $showingTranslation,
         $translateEnabled,
         $onRomanize,
         $showingRomanization,
         $romanizeEnabled,
         $lyricsProviders,
         $onSelectLyricsProvider,
         $onSearchLyrics,
         $lyricsOffsetMs,
         $onSetLyricsOffset,
         $onListenTogether,
         $onRemoveFromPlaylist,
         $onDismiss,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         RecomposeScopeImplKt.updateChangedFlags($$changed2),
         RecomposeScopeImplKt.updateChangedFlags($$changed3),
         $$default,
         $$default1
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopLyricsSearchForm$lambda$6$0$0(MutableState $title$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      DesktopLyricsSearchForm$lambda$2($title$delegate, it);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopLyricsSearchForm$lambda$6$1$0(MutableState $artist$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      DesktopLyricsSearchForm$lambda$5($artist$delegate, it);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopLyricsSearchForm$lambda$6$2$0$0(Function2 $onSearch, MutableState $title$delegate, MutableState $artist$delegate) {
      $onSearch.invoke(
         StringsKt.trim(DesktopLyricsSearchForm$lambda$1($title$delegate)).toString(),
         StringsKt.trim(DesktopLyricsSearchForm$lambda$4($artist$delegate)).toString()
      );
      return Unit.INSTANCE;
   }

   private static final String DesktopLyricsSearchForm$lambda$1(MutableState<String> $title$delegate) {
      State $this$getValue$iv = $title$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DesktopLyricsSearchForm$lambda$2(MutableState<String> $title$delegate, String var1) {
      MutableState $this$setValue$iv = $title$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final String DesktopLyricsSearchForm$lambda$4(MutableState<String> $artist$delegate) {
      State $this$getValue$iv = $artist$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DesktopLyricsSearchForm$lambda$5(MutableState<String> $artist$delegate, String var1) {
      MutableState $this$setValue$iv = $artist$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit DesktopLyricsSearchForm$lambda$7(
      String $initialTitle, String $initialArtist, Function2 $onSearch, int $$changed, Composer $composer, int $force
   ) {
      DesktopLyricsSearchForm($initialTitle, $initialArtist, $onSearch, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopLyricsOffsetControl$lambda$0$0$0$0(Function1 $onChange, int $currentMs) {
      $onChange.invoke($currentMs - 100);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopLyricsOffsetControl$lambda$0$0$1$0(Function1 $onChange, int $currentMs) {
      $onChange.invoke($currentMs + 100);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopLyricsOffsetControl$lambda$0$1$0$0(Function1 $onChange) {
      $onChange.invoke(0);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopLyricsOffsetControl$lambda$1(int $currentMs, Function1 $onChange, int $$changed, Composer $composer, int $force) {
      DesktopLyricsOffsetControl($currentMs, $onChange, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopOffsetStepper$lambda$1(String $label, boolean $enabled, Function0 $onClick, int $$changed, Composer $composer, int $force) {
      DesktopOffsetStepper($label, $enabled, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleCollectionMenu$lambda$0$0$0(Function0 $onDismiss, Function0 $onPlay) {
      $onDismiss.invoke();
      $onPlay.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleCollectionMenu$lambda$0$1$0(Function0 $onDismiss, Function0 $onShuffle) {
      $onDismiss.invoke();
      $onShuffle.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleCollectionMenu$lambda$0$2$0(Function0 $onDismiss, Function0 $onFind) {
      $onDismiss.invoke();
      $onFind.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleCollectionMenu$lambda$0$3$0(Function0 $onDismiss, Function0 $onOpen) {
      $onDismiss.invoke();
      $onOpen.invoke();
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1851246992, startOffset = 30722, endOffset = 31124)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleCollectionMenu$lambda$0(
      Function0 $onDismiss, Function0 $onPlay, Function0 $onShuffle, boolean $playlist, Function0 $onFind, Function0 $onOpen, Composer $composer, int $changed
   ) {
      ComposerKt.sourceInformation(
         $composer,
         "C683@30775L25,683@30732L68,684@30858L28,684@30809L77,685@30895L20,686@31011L25,686@30924L112,687@31093L25,687@31045L73:DesktopSongMenuUi.kt#crriy5"
      );
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1851246992, $changed, -1, "com.music.bitchord.desktop.DesktopAppleCollectionMenu.<anonymous> (DesktopSongMenuUi.kt:683)");
         }

         ImageVector var10000 = BitChordIcons.INSTANCE.getPlay();
         String var10001 = "Play";
         Object var10002 = null;
         Object var10003 = null;
         boolean var10004 = false;
         boolean var10005 = false;
         boolean var10006 = false;
         ComposerKt.sourceInformationMarkerStart($composer, 931900489, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changed($onDismiss) | $composer.changed($onPlay);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10007;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10007 = it$iv;
         } else {
            boolean var22 = false;
            boolean var21 = false;
            boolean var20 = false;
            Object var19 = null;
            Object var18 = null;
            String var17 = "Play";
            ImageVector var16 = var10000;
            int var14/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopAppleCollectionMenu$1$1 */ = 0;
            Function0 var23 = DesktopSongMenuUiKt::DesktopAppleCollectionMenu$lambda$0$0$0;
            var10000 = var16;
            var10001 = var17;
            var10002 = var18;
            var10003 = var19;
            var10004 = var20;
            var10005 = var21;
            var10006 = var22;
            Object value$iv = var23;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10007 = value$iv;
         }

         Function0 var8 = (Function0)var10007;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
            var10000, var10001, (Color)var10002, (String)var10003, var10004, var10005, var10006, var8, $composer, 48, 124
         );
         var10000 = BitChordIcons.INSTANCE.getShuffle();
         var10001 = "Shuffle";
         var10002 = null;
         var10003 = null;
         var10004 = false;
         var10005 = false;
         var10006 = false;
         ComposerKt.sourceInformationMarkerStart($composer, 931903148, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         $this$cache$iv = $composer;
         invalid$iv = $composer.changed($onDismiss) | $composer.changed($onShuffle);
         $i$f$cache = 0;
         it$iv = $this$cache$iv.rememberedValue();
         var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10007 = it$iv;
         } else {
            boolean var66 = false;
            boolean var63 = false;
            boolean var60 = false;
            Object var57 = null;
            Object var54 = null;
            String var51 = "Shuffle";
            ImageVector var48 = var10000;
            int var42/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopAppleCollectionMenu$1$2 */ = 0;
            Function0 var69 = DesktopSongMenuUiKt::DesktopAppleCollectionMenu$lambda$0$1$0;
            var10000 = var48;
            var10001 = var51;
            var10002 = var54;
            var10003 = var57;
            var10004 = var60;
            var10005 = var63;
            var10006 = var66;
            Object value$iv = var69;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10007 = value$iv;
         }

         var8 = (Function0)var10007;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
            var10000, var10001, (Color)var10002, (String)var10003, var10004, var10005, var10006, var8, $composer, 48, 124
         );
         DesktopMenuDivider($composer, 0);
         var10000 = BitChordIcons.INSTANCE.getAlbum();
         var10001 = $playlist ? "Go to Playlist" : "Go to Album";
         var10002 = null;
         var10003 = null;
         var10004 = false;
         var10005 = false;
         var10006 = false;
         ComposerKt.sourceInformationMarkerStart($composer, 931908041, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         $this$cache$iv = $composer;
         invalid$iv = $composer.changed($onDismiss) | $composer.changed($onFind);
         $i$f$cache = 0;
         it$iv = $this$cache$iv.rememberedValue();
         var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10007 = it$iv;
         } else {
            boolean var67 = false;
            boolean var64 = false;
            boolean var61 = false;
            Object var58 = null;
            Object var55 = null;
            String var52 = var10001;
            ImageVector var49 = var10000;
            int var43/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopAppleCollectionMenu$1$3 */ = 0;
            Function0 var70 = DesktopSongMenuUiKt::DesktopAppleCollectionMenu$lambda$0$2$0;
            var10000 = var49;
            var10001 = var52;
            var10002 = var55;
            var10003 = var58;
            var10004 = var61;
            var10005 = var64;
            var10006 = var67;
            Object value$iv = var70;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10007 = value$iv;
         }

         var8 = (Function0)var10007;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
            var10000, var10001, (Color)var10002, (String)var10003, var10004, var10005, var10006, var8, $composer, 0, 124
         );
         var10000 = BitChordIcons.INSTANCE.getListMusic();
         var10001 = "Open";
         var10002 = null;
         var10003 = null;
         var10004 = false;
         var10005 = false;
         var10006 = false;
         ComposerKt.sourceInformationMarkerStart($composer, 931910665, "CC(remember):DesktopSongMenuUi.kt#9igjgp");
         $this$cache$iv = $composer;
         invalid$iv = $composer.changed($onDismiss) | $composer.changed($onOpen);
         $i$f$cache = 0;
         it$iv = $this$cache$iv.rememberedValue();
         var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10007 = it$iv;
         } else {
            boolean var68 = false;
            boolean var65 = false;
            boolean var62 = false;
            Object var59 = null;
            Object var56 = null;
            String var53 = "Open";
            ImageVector var50 = var10000;
            int var44/* $VF was: $i$a$-cache-DesktopSongMenuUiKt$DesktopAppleCollectionMenu$1$4 */ = 0;
            Function0 var71 = DesktopSongMenuUiKt::DesktopAppleCollectionMenu$lambda$0$3$0;
            var10000 = var50;
            var10001 = var53;
            var10002 = var56;
            var10003 = var59;
            var10004 = var62;
            var10005 = var65;
            var10006 = var68;
            Object value$iv = var71;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10007 = value$iv;
         }

         var8 = (Function0)var10007;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
            var10000, var10001, (Color)var10002, (String)var10003, var10004, var10005, var10006, var8, $composer, 48, 124
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleCollectionMenu$lambda$1(
      boolean $playlist,
      Function0 $onPlay,
      Function0 $onShuffle,
      Function0 $onOpen,
      Function0 $onFind,
      Function0 $onDismiss,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      DesktopAppleCollectionMenu(
         $playlist, $onPlay, $onShuffle, $onOpen, $onFind, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final DesktopMenuSlot LocalDesktopMenuSlot$lambda$0() {
      throw new IllegalStateException("A desktop menu has to be drawn inside DesktopFrame, which provides its overlay".toString());
   }

   private static final Unit DesktopMenuSurface$lambda$3$0(MutableState $anchor$delegate, LayoutCoordinates coords) {
      Intrinsics.checkNotNullParameter(coords, "coords");
      LayoutCoordinates var10000 = coords.getParentLayoutCoordinates();
      if (var10000 != null) {
         Rect var4 = LayoutCoordinatesKt.boundsInWindow$default(var10000, false, 1, null);
         if (var4 != null) {
            Rect bounds = var4;
            int var3/* $VF was: $i$a$-let-DesktopSongMenuUiKt$DesktopMenuSurface$1$1$1 */ = 0;
            DesktopMenuSurface$lambda$2(
               $anchor$delegate, new IntRect((int)bounds.getLeft(), (int)bounds.getTop(), (int)bounds.getRight(), (int)bounds.getBottom())
            );
         }
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopMenuSurface$lambda$4$0(IntRect $placed, DesktopMenuSlot $slot, Function0 $onDismiss, Function2 $content) {
      if ($placed != null) {
         $slot.open($placed, $onDismiss, $content);
      }

      return Unit.INSTANCE;
   }

   private static final DisposableEffectResult DesktopMenuSurface$lambda$5$0(DesktopMenuSlot $slot, DisposableEffectScope $this$DisposableEffect) {
      Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
      int $i$f$onDispose = 0;
      return new DesktopSongMenuUiKt$DesktopMenuSurface$lambda$5$0$$inlined$onDispose$1($slot);
   }

   private static final IntRect DesktopMenuSurface$lambda$1(MutableState<IntRect> $anchor$delegate) {
      State $this$getValue$iv = $anchor$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (IntRect)$this$getValue$iv.getValue();
   }

   private static final void DesktopMenuSurface$lambda$2(MutableState<IntRect> $anchor$delegate, IntRect var1) {
      MutableState $this$setValue$iv = $anchor$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit DesktopMenuSurface$lambda$6(Function0 $onDismiss, Function2 $content, int $$changed, Composer $composer, int $force) {
      DesktopMenuSurface($onDismiss, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopMenuOverlay$lambda$13$0(MutableState $window$delegate, IntSize it) {
      DesktopMenuOverlay$lambda$5($window$delegate, it.unbox_impl/* $VF was: unbox-impl */());
      return Unit.INSTANCE;
   }

   private static final IntOffset DesktopMenuOverlay$lambda$14$0$0(long $placed, Density $this$offset) {
      Intrinsics.checkNotNullParameter($this$offset, "$this$offset");
      return IntOffset.box_impl/* $VF was: box-impl */($placed);
   }

   private static final Unit DesktopMenuOverlay$lambda$14$1$0(boolean $settled, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha($settled ? 1.0F : 0.0F);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopMenuOverlay$lambda$14$2$0(MutableState $card$delegate, IntSize it) {
      DesktopMenuOverlay$lambda$8($card$delegate, it.unbox_impl/* $VF was: unbox-impl */());
      return Unit.INSTANCE;
   }

   private static final Unit DesktopMenuOverlay$lambda$14$3$0() {
      return Unit.INSTANCE;
   }

   private static final Unit DesktopMenuOverlay$lambda$0(DesktopMenuSlot $slot, int $$changed, Composer $composer, int $force) {
      DesktopMenuOverlay($slot, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final long DesktopMenuOverlay$lambda$4(MutableState<IntSize> $window$delegate) {
      State $this$getValue$iv = $window$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((IntSize)$this$getValue$iv.getValue()).unbox_impl/* $VF was: unbox-impl */();
   }

   private static final void DesktopMenuOverlay$lambda$5(MutableState<IntSize> $window$delegate, long var1) {
      MutableState $this$setValue$iv = $window$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = IntSize.box_impl/* $VF was: box-impl */(var1/* $VF was: <set-?> */);
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final long DesktopMenuOverlay$lambda$7(MutableState<IntSize> $card$delegate) {
      State $this$getValue$iv = $card$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((IntSize)$this$getValue$iv.getValue()).unbox_impl/* $VF was: unbox-impl */();
   }

   private static final void DesktopMenuOverlay$lambda$8(MutableState<IntSize> $card$delegate, long var1) {
      MutableState $this$setValue$iv = $card$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = IntSize.box_impl/* $VF was: box-impl */(var1/* $VF was: <set-?> */);
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Boolean DesktopMenuOverlay$lambda$10(MutableState<Boolean> $above$delegate) {
      State $this$getValue$iv = $above$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopMenuOverlay$lambda$11(MutableState<Boolean> $above$delegate, Boolean var1) {
      MutableState $this$setValue$iv = $above$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit DesktopMenuOverlay$lambda$15(DesktopMenuSlot $slot, int $$changed, Composer $composer, int $force) {
      DesktopMenuOverlay($slot, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopMenuHeader$lambda$1(String $title, Function0 $onBack, int $$changed, Composer $composer, int $force) {
      DesktopMenuHeader($title, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopMenuDivider$lambda$0(int $$changed, Composer $composer, int $force) {
      DesktopMenuDivider($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final boolean DesktopMenuRow_NZt02no$lambda$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit DesktopMenuRow_NZt02no$lambda$3(
      ImageVector $icon,
      String $label,
      Color $tint,
      String $value,
      boolean $selected,
      boolean $enabled,
      boolean $busy,
      Function0 $onClick,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      DesktopMenuRow_NZt02no/* $VF was: DesktopMenuRow-NZt02no */(
         $icon, $label, $tint, $value, $selected, $enabled, $busy, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final boolean DesktopMoreButton$lambda$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit DesktopMoreButton$lambda$3(Function0 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      DesktopMoreButton($onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }
}
