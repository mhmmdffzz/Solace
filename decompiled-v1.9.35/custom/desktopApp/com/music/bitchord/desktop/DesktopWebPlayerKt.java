package com.music.bitchord.desktop;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteractionKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.Arrangement.Horizontal;
import androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.Alignment.Vertical;
import androidx.compose.ui.draw.BlurKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ColorMatrix;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.ColorFilter.Companion;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import com.music.bitchord.data.lyrics.LyricLine;
import com.music.bitchord.data.lyrics.LyricsSource;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.data.settings.MixBlend;
import com.music.bitchord.playback.PlaybackPosition;
import com.music.bitchord.ui.LyricsProviderState;
import com.music.bitchord.ui.icons.BitChordIcons;
import com.music.bitchord.ui.player.ArtworkMeshBackdropKt;
import com.music.bitchord.ui.player.MeshGradientKt;
import com.music.bitchord.ui.player.MeshPalette;
import com.music.bitchord.ui.player.MixPulse;
import com.music.bitchord.ui.player.PlayerControlsKt;
import com.music.bitchord.ui.player.PlayerSidePanelsKt;
import com.music.bitchord.ui.player.PlayerTurntableKt;
import com.music.bitchord.ui.player.ThinSliderKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000ä\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0094\u0005\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100'2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100'2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00100'2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100'2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00100.2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00100'2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00100'2\u0011\u00101\u001a\r\u0012\u0004\u0012\u00020\u00100'¢\u0006\u0002\b22\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u00100.2\u001a\u00105\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u000104\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u0010062\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u0012082\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020\u00142\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u00100.2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u00100.2\u0018\u0010>\u001a\u0014\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u0010062\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00100'2\u000e\u0010@\u001a\n\u0012\u0004\u0012\u00020A\u0018\u0001082\b\u0010B\u001a\u0004\u0018\u00010C2\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020F0E2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u00100.2\u0006\u0010H\u001a\u00020\u00142\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u00100.2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00140K2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00140K2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00140K2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00140K2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00140K2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00140K2\u0006\u0010Q\u001a\u00020\u00142\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00100'2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00100'2\b\b\u0002\u0010T\u001a\u00020UH\u0001¢\u0006\u0002\u0010V\u001a3\u0010`\u001a\u00020\u00102\b\u0010a\u001a\u0004\u0018\u0001042\u0006\u0010b\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010%2\b\b\u0002\u0010T\u001a\u00020UH\u0003¢\u0006\u0002\u0010c\u001a;\u0010g\u001a\u00020\u00102\b\u0010a\u001a\u0004\u0018\u0001042\u0006\u0010h\u001a\u00020:2\u0006\u0010i\u001a\u00020\u001c2\b\b\u0002\u0010T\u001a\u00020U2\b\b\u0002\u0010j\u001a\u00020\u0014H\u0003¢\u0006\u0002\u0010k\u001a\u0098\u0001\u0010l\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u00142\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100'2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00100'2\u0011\u00101\u001a\r\u0012\u0004\u0012\u00020\u00100'¢\u0006\u0002\b22\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u00100.2\u001a\u00105\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u000104\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u0010062\u0006\u0010m\u001a\u00020^2\b\b\u0002\u0010T\u001a\u00020UH\u0003¢\u0006\u0004\bn\u0010o\u001a[\u0010p\u001a\u00020\u00102\u0006\u0010q\u001a\u0002042\u0006\u0010r\u001a\u00020\u00012\u0006\u0010s\u001a\u00020t2\u0006\u0010u\u001a\u00020t2\b\b\u0002\u0010v\u001a\u00020w2\b\b\u0002\u0010x\u001a\u00020\u00142\f\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00100'2\b\b\u0002\u0010T\u001a\u00020UH\u0003¢\u0006\u0004\bz\u0010{\u001as\u0010|\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b2\u0006\u0010}\u001a\u00020~2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00100'2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00100.2\b\b\u0002\u0010T\u001a\u00020UH\u0003¢\u0006\u0002\u0010\u007f\u001a\u009a\u0001\u0010\u0080\u0001\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100'2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100'2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00100'2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100'2\u0006\u0010m\u001a\u00020^2\b\b\u0002\u0010T\u001a\u00020UH\u0003¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001\u001aX\u0010\u0083\u0001\u001a\u00020\u00102\b\u0010\u0084\u0001\u001a\u00030\u0085\u00012\u0007\u0010\u0086\u0001\u001a\u00020^2\u0007\u0010\u0087\u0001\u001a\u00020^2\u0007\u0010\u0088\u0001\u001a\u00020\u00012\t\u0010\u0089\u0001\u001a\u0004\u0018\u0001042\u0006\u0010x\u001a\u00020\u00142\f\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00100'H\u0003¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001\u001aS\u0010\u008c\u0001\u001a\u00020\u00102\b\u0010\u0084\u0001\u001a\u00030\u0085\u00012\t\u0010\u0089\u0001\u001a\u0004\u0018\u0001042\u0007\u0010\u0087\u0001\u001a\u00020^2\f\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00100'2\b\b\u0002\u0010T\u001a\u00020U2\t\b\u0002\u0010\u008d\u0001\u001a\u00020\u0014H\u0003¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a<\u0010\u0090\u0001\u001a\u00020\u00102\b\u0010\u0084\u0001\u001a\u00030\u0085\u00012\t\u0010\u0089\u0001\u001a\u0004\u0018\u0001042\f\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00100'2\b\b\u0002\u0010T\u001a\u00020UH\u0003¢\u0006\u0003\u0010\u0091\u0001\u001aE\u0010\u0092\u0001\u001a\u00020\u00102\u0007\u0010\u0093\u0001\u001a\u00020\u001c2\u0013\u0010\u0094\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00100.2\b\b\u0002\u0010T\u001a\u00020U2\t\b\u0002\u0010\u0095\u0001\u001a\u00020\u0001H\u0001¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0012\u0010\u0098\u0001\u001a\u0002042\u0007\u0010\u0099\u0001\u001a\u00020\u0019H\u0000\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0005\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u0016\u0010\u0007\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\b\u0010\u0003\"\u0016\u0010\t\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\n\u0010\u0003\"\u0016\u0010\u000b\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\f\u0010\u0003\"\u0016\u0010\r\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u000e\u0010\u0003\"\u001c\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010X0KX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u0010Z\"\u000e\u0010[\u001a\u00020\u001cX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\\\u001a\u00020:X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010]\u001a\u00020^X\u0082\u0004¢\u0006\u0004\n\u0002\u0010_\"\u000e\u0010d\u001a\u00020:X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010e\u001a\u00020fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u009a\u0001²\u0006\u000b\u0010\u009b\u0001\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\u000b\u0010\u009c\u0001\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\u000e\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009e\u0001X\u008a\u0084\u0002²\u0006\r\u0010\u009f\u0001\u001a\u0004\u0018\u00010XX\u008a\u008e\u0002²\u0006\u000b\u0010 \u0001\u001a\u00020:X\u008a\u008e\u0002²\u0006\u000b\u0010¡\u0001\u001a\u00020\u001cX\u008a\u0084\u0002²\u0006\u000b\u0010¢\u0001\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\u000b\u0010£\u0001\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\u000e\u0010¤\u0001\u001a\u0005\u0018\u00010¥\u0001X\u008a\u0084\u0002²\u0006\u000e\u0010¦\u0001\u001a\u0005\u0018\u00010¥\u0001X\u008a\u008e\u0002²\u0006\u000e\u0010§\u0001\u001a\u0005\u0018\u00010¥\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010¨\u0001\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\u000b\u0010©\u0001\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\r\u0010ª\u0001\u001a\u0004\u0018\u00010\u001cX\u008a\u008e\u0002²\u0006\u000b\u0010«\u0001\u001a\u00020\u001cX\u008a\u0084\u0002²\u0006\u000b\u0010¨\u0001\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\u000b\u0010¬\u0001\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\u000b\u0010\u00ad\u0001\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010¡\u0001\u001a\u00020\u001cX\u008a\u0084\u0002²\u0006\u000b\u0010¨\u0001\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\u000b\u0010\u00ad\u0001\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010\u0088\u0001\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010¨\u0001\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\u000b\u0010®\u0001\u001a\u00020\u001cX\u008a\u0084\u0002²\u0006\u0017\u0010¯\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00100.X\u008a\u0084\u0002",
   d2 = {
         "WebPrimary",
         "Landroidx/compose/ui/graphics/Color;",
         "getWebPrimary",
         "()J",
         "J",
         "WebSecondary",
         "getWebSecondary",
         "WebTertiary",
         "getWebTertiary",
         "WebQuaternary",
         "getWebQuaternary",
         "WebQuinary",
         "getWebQuinary",
         "WebPageQuaternary",
         "getWebPageQuaternary",
         "DesktopWebPlayer",
         "",
         "song",
         "Lcom/music/bitchord/data/model/Song;",
         "isPlaying",
         "",
         "isLoading",
         "position",
         "Lcom/music/bitchord/playback/PlaybackPosition;",
         "durationMs",
         "",
         "transitionWindow",
         "Lkotlin/ranges/ClosedFloatingPointRange;",
         "",
         "previousEnabled",
         "nextEnabled",
         "shuffleEnabled",
         "repeatMode",
         "Lcom/music/bitchord/desktop/DesktopRepeatMode;",
         "liked",
         "signedIn",
         "canvas",
         "Lcom/music/bitchord/desktop/DesktopCanvasArtwork;",
         "onToggleLike",
         "Lkotlin/Function0;",
         "onPlayPause",
         "onPrevious",
         "onNext",
         "onToggleShuffle",
         "onCycleRepeat",
         "onSeek",
         "Lkotlin/Function1;",
         "onOpenTrackInfo",
         "onOpenMenu",
         "menu",
         "Landroidx/compose/runtime/Composable;",
         "onOpenAlbum",
         "",
         "onOpenArtist",
         "Lkotlin/Function2;",
         "queue",
         "",
         "queueIndex",
         "",
         "autoplayEnabled",
         "onJumpTo",
         "onRemoveFromQueue",
         "onMoveInQueue",
         "onClearQueue",
         "lyrics",
         "Lcom/music/bitchord/data/lyrics/LyricLine;",
         "lyricsSource",
         "Lcom/music/bitchord/data/lyrics/LyricsSource;",
         "lyricsProviderStates",
         "",
         "Lcom/music/bitchord/ui/LyricsProviderState;",
         "onSelectLyricsProvider",
         "lyricsUnavailable",
         "onLineMeaning",
         "playerLyricsToggle",
         "Landroidx/compose/runtime/MutableState;",
         "playerQueueToggle",
         "playerTranslateToggle",
         "playerShowingTranslation",
         "playerRomanizeToggle",
         "playerShowingRomanization",
         "fullScreen",
         "onToggleFullScreen",
         "onDismiss",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "(Lcom/music/bitchord/data/model/Song;ZZLcom/music/bitchord/playback/PlaybackPosition;JLkotlin/ranges/ClosedFloatingPointRange;ZZZLcom/music/bitchord/desktop/DesktopRepeatMode;ZZLcom/music/bitchord/desktop/DesktopCanvasArtwork;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/util/List;IZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Ljava/util/List;Lcom/music/bitchord/data/lyrics/LyricsSource;Ljava/util/Map;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;IIIIIII)V",
         "webPlayerPanelState",
         "Lcom/music/bitchord/desktop/WebPanel;",
         "getWebPlayerPanelState",
         "()Landroidx/compose/runtime/MutableState;",
         "PLAYER_LYRICS_CENTRE_RAISE",
         "DECK_TURN_MILLIS",
         "QUEUE_MASK_BOTTOM",
         "Landroidx/compose/ui/unit/Dp;",
         "F",
         "WebArtwork",
         "url",
         "paused",
         "(Ljava/lang/String;ZLcom/music/bitchord/desktop/DesktopCanvasArtwork;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "COVER_DISSOLVE_MS",
         "COVER_DISSOLVE_EASING",
         "Landroidx/compose/animation/core/CubicBezierEasing;",
         "WebArtworkImage",
         "px",
         "maxAlpha",
         "saturated",
         "(Ljava/lang/String;IFLandroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V",
         "WebInfo",
         "topMargin",
         "WebInfo-tJlDC5Y",
         "(Lcom/music/bitchord/data/model/Song;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;FLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "WebLink",
         "text",
         "color",
         "fontSize",
         "Landroidx/compose/ui/unit/TextUnit;",
         "lineHeight",
         "fontWeight",
         "Landroidx/compose/ui/text/font/FontWeight;",
         "enabled",
         "onClick",
         "WebLink-vWwED3c",
         "(Ljava/lang/String;JJJLandroidx/compose/ui/text/font/FontWeight;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "WebScrubber",
         "mixPulse",
         "Lcom/music/bitchord/ui/player/MixPulse;",
         "(Lcom/music/bitchord/playback/PlaybackPosition;JLkotlin/ranges/ClosedFloatingPointRange;Lcom/music/bitchord/ui/player/MixPulse;Lcom/music/bitchord/data/model/Song;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "WebTransport",
         "WebTransport-Kp3ePZc",
         "(ZZZZZLcom/music/bitchord/desktop/DesktopRepeatMode;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;FLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;III)V",
         "WebTransportButton",
         "icon",
         "Landroidx/compose/ui/graphics/vector/ImageVector;",
         "size",
         "iconSize",
         "tint",
         "contentDescription",
         "WebTransportButton-LFFoFBE",
         "(Landroidx/compose/ui/graphics/vector/ImageVector;FFJLjava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "WebCornerButton",
         "pressed",
         "WebCornerButton-osbwsH8",
         "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;FLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V",
         "WebCircleButton",
         "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "WebVolumeSlider",
         "value",
         "onValueChange",
         "trackColor",
         "WebVolumeSlider-ww6aTOc",
         "(FLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V",
         "webTime",
         "ms",
         "desktopApp",
         "legacyMesh",
         "lyricsClassic",
         "mixBlend",
         "Lcom/music/bitchord/data/settings/MixBlend;",
         "panel",
         "columnHeightPx",
         "scale",
         "turntableOn",
         "reduceAnimation",
         "bitmap",
         "Landroidx/compose/ui/graphics/ImageBitmap;",
         "shown",
         "outgoing",
         "hovered",
         "overHit",
         "scrub",
         "focus",
         "isPressed",
         "bg",
         "currentValue",
         "currentChange"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopWebPlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopWebPlayer.kt\ncom/music/bitchord/desktop/DesktopWebPlayerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 13 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 14 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 15 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 16 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 17 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 18 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 19 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 20 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,1103:1\n1128#2,6:1104\n1128#2,6:1110\n1128#2,6:1116\n1128#2,6:1122\n1128#2,6:1165\n1128#2,6:1171\n1128#2,6:1177\n1128#2,6:1218\n1128#2,6:1224\n1128#2,6:1307\n1128#2,6:1313\n1128#2,6:1319\n1128#2,6:1325\n1128#2,6:1331\n1128#2,6:1337\n1128#2,3:1343\n1131#2,3:1347\n1128#2,6:1382\n1128#2,6:1453\n1128#2,6:1492\n1128#2,6:1498\n1128#2,6:1553\n1128#2,6:1559\n1128#2,6:1565\n1128#2,6:1605\n1128#2,6:1718\n1128#2,6:1759\n1128#2,6:1766\n1128#2,6:1824\n1128#2,6:1830\n1128#2,6:1871\n1128#2,6:1913\n1128#2,6:1957\n1128#2,6:1963\n1128#2,6:1969\n1128#2,6:1999\n1128#2,6:2034\n1128#2,6:2076\n1128#2,6:2082\n1128#2,6:2088\n1128#2,6:2126\n1128#2,6:2132\n1128#2,6:2188\n70#3:1128\n67#3,9:1129\n77#3:1164\n70#3:1185\n67#3,9:1186\n70#3:1230\n67#3,9:1231\n77#3:1265\n70#3:1267\n67#3,9:1268\n77#3:1302\n77#3:1306\n70#3:1350\n67#3,9:1351\n77#3:1391\n70#3:1513\n67#3,9:1514\n77#3:1548\n70#3:1611\n68#3,8:1612\n70#3:1645\n67#3,9:1646\n77#3:1680\n77#3:1684\n70#3:1686\n67#3,9:1687\n77#3:1775\n70#3:1836\n68#3,8:1837\n77#3:1870\n70#3:1878\n68#3,8:1879\n77#3:1912\n70#3:1920\n68#3,8:1921\n77#3:1955\n70#3:2094\n67#3,9:2095\n70#3:2138\n67#3,9:2139\n77#3:2173\n77#3:2177\n81#4,6:1138\n88#4,6:1153\n96#4:1163\n81#4,6:1195\n88#4,6:1210\n81#4,6:1240\n88#4,6:1255\n96#4:1264\n81#4,6:1277\n88#4,6:1292\n96#4:1301\n96#4:1305\n81#4,6:1360\n88#4,6:1375\n96#4:1390\n81#4,6:1399\n88#4,6:1414\n81#4,6:1431\n88#4,6:1446\n81#4,6:1470\n88#4,6:1485\n96#4:1506\n96#4:1510\n81#4,6:1523\n88#4,6:1538\n96#4:1547\n96#4:1551\n81#4,6:1582\n88#4,6:1597\n81#4,6:1620\n88#4,6:1635\n81#4,6:1655\n88#4,6:1670\n96#4:1679\n96#4:1683\n81#4,6:1696\n88#4,6:1711\n81#4,6:1733\n88#4,6:1748\n96#4:1757\n96#4:1774\n96#4:1778\n81#4,6:1788\n88#4,6:1803\n96#4:1822\n81#4,6:1845\n88#4,6:1860\n96#4:1869\n81#4,6:1887\n88#4,6:1902\n96#4:1911\n81#4,6:1929\n88#4,6:1944\n96#4:1954\n81#4,6:2012\n88#4,6:2027\n81#4,6:2050\n88#4,6:2065\n96#4:2074\n81#4,6:2104\n88#4,6:2119\n81#4,6:2148\n88#4,6:2163\n96#4:2172\n96#4:2176\n96#4:2180\n391#5,9:1144\n400#5:1159\n401#5,2:1161\n391#5,9:1201\n400#5:1216\n391#5,9:1246\n400#5,3:1261\n391#5,9:1283\n400#5,3:1298\n401#5,2:1303\n391#5,9:1366\n400#5:1381\n401#5,2:1388\n391#5,9:1405\n400#5:1420\n391#5,9:1437\n400#5:1452\n391#5,9:1476\n400#5:1491\n401#5,2:1504\n401#5,2:1508\n391#5,9:1529\n400#5,3:1544\n401#5,2:1549\n391#5,9:1588\n400#5:1603\n391#5,9:1626\n400#5:1641\n391#5,9:1661\n400#5,3:1676\n401#5,2:1681\n391#5,9:1702\n400#5:1717\n391#5,9:1739\n400#5,3:1754\n401#5,2:1772\n401#5,2:1776\n391#5,9:1794\n400#5:1809\n401#5,2:1820\n391#5,9:1851\n400#5,3:1866\n391#5,9:1893\n400#5,3:1908\n391#5,9:1935\n400#5:1950\n401#5,2:1952\n391#5,9:2018\n400#5:2033\n391#5,9:2056\n400#5,3:2071\n391#5,9:2110\n400#5:2125\n391#5,9:2154\n400#5,3:2169\n401#5,2:2174\n401#5,2:2178\n122#6:1160\n122#6:1183\n122#6:1184\n122#6:1217\n122#6:1266\n122#6:1392\n122#6:1512\n122#6:1571\n122#6:1604\n122#6:1642\n122#6:1685\n122#6:1765\n122#6:1780\n122#6:1781\n122#6:1810\n122#6:1811\n122#6:1812\n122#6:1813\n122#6:1814\n122#6:1815\n122#6:1816\n122#6:1817\n122#6:1818\n122#6:1819\n122#6:1877\n122#6:1919\n122#6:1951\n122#6:1956\n122#6:1987\n122#6:1990\n122#6:1992\n122#6:1995\n122#6:1997\n122#6:2005\n122#6:2182\n122#6:2183\n122#6:2184\n122#6:2185\n122#6:2186\n122#6:2187\n122#6:2200\n122#6:2228\n122#6:2261\n122#6:2269\n122#6:2279\n1#7:1346\n99#8,6:1393\n99#8:1459\n95#8,10:1460\n106#8:1507\n106#8:1552\n99#8:1724\n97#8,8:1725\n106#8:1758\n99#8,6:1782\n106#8:1823\n99#8,6:2006\n106#8:2181\n87#9:1421\n84#9,9:1422\n94#9:1511\n87#9:1572\n84#9,9:1573\n94#9:1779\n87#9:2040\n84#9,9:2041\n94#9:2075\n66#10:1643\n49#10:1644\n66#10:1986\n52#10:1988\n66#10:1989\n66#10:1991\n66#10:1993\n66#10:1994\n66#10:1996\n66#10:2212\n66#10:2213\n52#10:2214\n59#11:1975\n90#12:1976\n70#12:1978\n70#12:1981\n70#12:2230\n53#12,3:2233\n53#12,3:2237\n60#12:2241\n53#12,3:2244\n60#12:2248\n53#12,3:2251\n53#12,3:2255\n60#12:2259\n70#12:2263\n53#12,3:2266\n70#12:2271\n53#12,3:2274\n61#13:1977\n61#13:1980\n61#13:2229\n57#13:2240\n57#13:2247\n57#13:2258\n61#13:2262\n61#13:2270\n22#14:1979\n22#14:1982\n22#14:2231\n22#14:2242\n22#14:2249\n22#14:2260\n22#14:2264\n22#14:2272\n78#15:1983\n111#15,2:1984\n75#16:1998\n85#17:2194\n85#17:2195\n85#17:2196\n85#17:2197\n117#17,2:2198\n85#17:2201\n85#17:2202\n85#17:2203\n85#17:2204\n85#17:2205\n117#17,2:2206\n85#17:2208\n117#17,2:2209\n85#17:2211\n85#17:2215\n85#17:2216\n117#17,2:2217\n85#17:2219\n85#17:2220\n85#17:2221\n85#17:2222\n85#17:2223\n85#17:2224\n85#17:2225\n85#17:2226\n85#17:2227\n85#17:2277\n85#17:2278\n33#18:2232\n30#19:2236\n30#19:2250\n30#19:2265\n30#19:2273\n33#20:2243\n33#20:2254\n*S KotlinDebug\n*F\n+ 1 DesktopWebPlayer.kt\ncom/music/bitchord/desktop/DesktopWebPlayerKt\n*L\n184#1:1104,6\n191#1:1110,6\n195#1:1116,6\n201#1:1122,6\n437#1:1165,6\n438#1:1171,6\n448#1:1177,6\n472#1:1218,6\n480#1:1224,6\n531#1:1307,6\n532#1:1313,6\n537#1:1319,6\n538#1:1325,6\n539#1:1331,6\n540#1:1337,6\n550#1:1343,3\n550#1:1347,3\n573#1:1382,6\n611#1:1453,6\n620#1:1492,6\n638#1:1498,6\n680#1:1553,6\n715#1:1559,6\n717#1:1565,6\n731#1:1605,6\n796#1:1718,6\n820#1:1759,6\n831#1:1766,6\n931#1:1824,6\n949#1:1830,6\n972#1:1871,6\n1008#1:1913,6\n1040#1:1957,6\n1057#1:1963,6\n1072#1:1969,6\n236#1:1999,6\n247#1:2034,6\n298#1:2076,6\n299#1:2082,6\n304#1:2088,6\n337#1:2126,6\n339#1:2132,6\n394#1:2188,6\n208#1:1128\n208#1:1129,9\n208#1:1164\n446#1:1185\n446#1:1186,9\n475#1:1230\n475#1:1231,9\n475#1:1265\n488#1:1267\n488#1:1268,9\n488#1:1302\n446#1:1306\n554#1:1350\n554#1:1351,9\n554#1:1391\n656#1:1513\n656#1:1514,9\n656#1:1548\n726#1:1611\n726#1:1612,8\n750#1:1645\n750#1:1646,9\n750#1:1680\n726#1:1684\n788#1:1686\n788#1:1687,9\n788#1:1775\n944#1:1836\n944#1:1837,8\n944#1:1870\n984#1:1878\n984#1:1879,8\n984#1:1912\n1010#1:1920\n1010#1:1921,8\n1010#1:1955\n300#1:2094\n300#1:2095,9\n334#1:2138\n334#1:2139,9\n334#1:2173\n300#1:2177\n208#1:1138,6\n208#1:1153,6\n208#1:1163\n446#1:1195,6\n446#1:1210,6\n475#1:1240,6\n475#1:1255,6\n475#1:1264\n488#1:1277,6\n488#1:1292,6\n488#1:1301\n446#1:1305\n554#1:1360,6\n554#1:1375,6\n554#1:1390\n597#1:1399,6\n597#1:1414,6\n602#1:1431,6\n602#1:1446,6\n614#1:1470,6\n614#1:1485,6\n614#1:1506\n602#1:1510\n656#1:1523,6\n656#1:1538,6\n656#1:1547\n597#1:1551\n725#1:1582,6\n725#1:1597,6\n726#1:1620,6\n726#1:1635,6\n750#1:1655,6\n750#1:1670,6\n750#1:1679\n726#1:1683\n788#1:1696,6\n788#1:1711,6\n792#1:1733,6\n792#1:1748,6\n792#1:1757\n788#1:1774\n725#1:1778\n858#1:1788,6\n858#1:1803,6\n858#1:1822\n944#1:1845,6\n944#1:1860,6\n944#1:1869\n984#1:1887,6\n984#1:1902,6\n984#1:1911\n1010#1:1929,6\n1010#1:1944,6\n1010#1:1954\n237#1:2012,6\n237#1:2027,6\n244#1:2050,6\n244#1:2065,6\n244#1:2074\n300#1:2104,6\n300#1:2119,6\n334#1:2148,6\n334#1:2163,6\n334#1:2172\n300#1:2176\n237#1:2180\n208#1:1144,9\n208#1:1159\n208#1:1161,2\n446#1:1201,9\n446#1:1216\n475#1:1246,9\n475#1:1261,3\n488#1:1283,9\n488#1:1298,3\n446#1:1303,2\n554#1:1366,9\n554#1:1381\n554#1:1388,2\n597#1:1405,9\n597#1:1420\n602#1:1437,9\n602#1:1452\n614#1:1476,9\n614#1:1491\n614#1:1504,2\n602#1:1508,2\n656#1:1529,9\n656#1:1544,3\n597#1:1549,2\n725#1:1588,9\n725#1:1603\n726#1:1626,9\n726#1:1641\n750#1:1661,9\n750#1:1676,3\n726#1:1681,2\n788#1:1702,9\n788#1:1717\n792#1:1739,9\n792#1:1754,3\n788#1:1772,2\n725#1:1776,2\n858#1:1794,9\n858#1:1809\n858#1:1820,2\n944#1:1851,9\n944#1:1866,3\n984#1:1893,9\n984#1:1908,3\n1010#1:1935,9\n1010#1:1950\n1010#1:1952,2\n237#1:2018,9\n237#1:2033\n244#1:2056,9\n244#1:2071,3\n300#1:2110,9\n300#1:2125\n334#1:2154,9\n334#1:2169,3\n300#1:2174,2\n237#1:2178,2\n216#1:1160\n453#1:1183\n454#1:1184\n471#1:1217\n491#1:1266\n600#1:1392\n656#1:1512\n725#1:1571\n729#1:1604\n753#1:1642\n788#1:1685\n830#1:1765\n861#1:1780\n863#1:1781\n869#1:1810\n870#1:1811\n878#1:1812\n879#1:1813\n888#1:1814\n889#1:1815\n901#1:1816\n902#1:1817\n910#1:1818\n911#1:1819\n986#1:1877\n1012#1:1919\n1019#1:1951\n1039#1:1956\n227#1:1987\n229#1:1990\n230#1:1992\n233#1:1995\n234#1:1997\n240#1:2005\n374#1:2182\n376#1:2183\n385#1:2184\n387#1:2185\n392#1:2186\n395#1:2187\n472#1:2200\n1073#1:2228\n1093#1:2261\n1094#1:2269\n419#1:2279\n597#1:1393,6\n614#1:1459\n614#1:1460,10\n614#1:1507\n597#1:1552\n792#1:1724\n792#1:1725,8\n792#1:1758\n858#1:1782,6\n858#1:1823\n237#1:2006,6\n237#1:2181\n602#1:1421\n602#1:1422,9\n602#1:1511\n725#1:1572\n725#1:1573,9\n725#1:1779\n244#1:2040\n244#1:2041,9\n244#1:2075\n753#1:1643\n753#1:1644\n227#1:1986\n227#1:1988\n229#1:1989\n230#1:1991\n231#1:1993\n233#1:1994\n234#1:1996\n767#1:2212\n768#1:2213\n773#1:2214\n247#1:1975\n247#1:1976\n341#1:1978\n347#1:1981\n1074#1:2230\n1075#1:2233,3\n1078#1:2237,3\n1079#1:2241\n1079#1:2244,3\n1082#1:2248\n1086#1:2251,3\n1087#1:2255,3\n1092#1:2259\n1093#1:2263\n1093#1:2266,3\n1094#1:2271\n1094#1:2274,3\n341#1:1977\n347#1:1980\n1074#1:2229\n1079#1:2240\n1082#1:2247\n1092#1:2258\n1093#1:2262\n1094#1:2270\n341#1:1979\n347#1:1982\n1074#1:2231\n1079#1:2242\n1082#1:2249\n1092#1:2260\n1093#1:2264\n1094#1:2272\n236#1:1983\n236#1:1984,2\n235#1:1998\n181#1:2194\n182#1:2195\n183#1:2196\n187#1:2197\n187#1:2198,2\n430#1:2201\n435#1:2202\n436#1:2203\n532#1:2204\n537#1:2205\n537#1:2206,2\n538#1:2208\n538#1:2209,2\n681#1:2211\n716#1:2215\n717#1:2216\n717#1:2217,2\n719#1:2219\n932#1:2220\n933#1:2221\n934#1:2222\n939#1:2223\n973#1:2224\n974#1:2225\n979#1:2226\n1009#1:2227\n1035#1:2277\n1036#1:2278\n1075#1:2232\n1078#1:2236\n1086#1:2250\n1093#1:2265\n1094#1:2273\n1079#1:2243\n1087#1:2254\n*E\n"
)
public final class DesktopWebPlayerKt {
   private static final long WebPrimary = ColorKt.Color(3959422975L);
   private static final long WebSecondary = ColorKt.Color(2751463423L);
   private static final long WebTertiary = ColorKt.Color(1728053247);
   private static final long WebQuaternary = ColorKt.Color(788529151);
   private static final long WebQuinary = ColorKt.Color(452984831);
   private static final long WebPageQuaternary = ColorKt.Color(452984831);
   @NotNull
   private static final MutableState<WebPanel> webPlayerPanelState = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
   private static final float PLAYER_LYRICS_CENTRE_RAISE = 0.12F;
   private static final int DECK_TURN_MILLIS = 4800;
   private static final float QUEUE_MASK_BOTTOM;
   private static final int COVER_DISSOLVE_MS = 600;
   @NotNull
   private static final CubicBezierEasing COVER_DISSOLVE_EASING = new CubicBezierEasing(0.4F, 0.0F, 0.2F, 1.0F);

   public static final long getWebPrimary() {
      return WebPrimary;
   }

   public static final long getWebSecondary() {
      return WebSecondary;
   }

   public static final long getWebTertiary() {
      return WebTertiary;
   }

   public static final long getWebQuaternary() {
      return WebQuaternary;
   }

   public static final long getWebQuinary() {
      return WebQuinary;
   }

   public static final long getWebPageQuaternary() {
      return WebPageQuaternary;
   }

   @FunctionKeyMeta(key = 485498071, startOffset = 5822, endOffset = 19178)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   public static final void DesktopWebPlayer(
      @NotNull Song song,
      boolean isPlaying,
      boolean isLoading,
      @NotNull PlaybackPosition position,
      long durationMs,
      @Nullable ClosedFloatingPointRange<Float> transitionWindow,
      boolean previousEnabled,
      boolean nextEnabled,
      boolean shuffleEnabled,
      @NotNull DesktopRepeatMode repeatMode,
      boolean liked,
      boolean signedIn,
      @Nullable DesktopCanvasArtwork canvas,
      @NotNull Function0<Unit> onToggleLike,
      @NotNull Function0<Unit> onPlayPause,
      @NotNull Function0<Unit> onPrevious,
      @NotNull Function0<Unit> onNext,
      @NotNull Function0<Unit> onToggleShuffle,
      @NotNull Function0<Unit> onCycleRepeat,
      @NotNull Function1<? super Long, Unit> onSeek,
      @NotNull Function0<Unit> onOpenTrackInfo,
      @NotNull Function0<Unit> onOpenMenu,
      @NotNull Function2<? super Composer, ? super Integer, Unit> menu,
      @NotNull Function1<? super String, Unit> onOpenAlbum,
      @NotNull Function2<? super String, ? super String, Unit> onOpenArtist,
      @NotNull List<Song> queue,
      int queueIndex,
      boolean autoplayEnabled,
      @NotNull Function1<? super Integer, Unit> onJumpTo,
      @NotNull Function1<? super Integer, Unit> onRemoveFromQueue,
      @NotNull Function2<? super Integer, ? super Integer, Unit> onMoveInQueue,
      @NotNull Function0<Unit> onClearQueue,
      @Nullable List<LyricLine> lyrics,
      @Nullable LyricsSource lyricsSource,
      @NotNull Map<LyricsSource, ? extends LyricsProviderState> lyricsProviderStates,
      @NotNull Function1<? super LyricsSource, Unit> onSelectLyricsProvider,
      boolean lyricsUnavailable,
      @NotNull Function1<? super String, Unit> onLineMeaning,
      @NotNull final MutableState<Boolean> playerLyricsToggle,
      @NotNull final MutableState<Boolean> playerQueueToggle,
      @NotNull MutableState<Boolean> playerTranslateToggle,
      @NotNull MutableState<Boolean> playerShowingTranslation,
      @NotNull MutableState<Boolean> playerRomanizeToggle,
      @NotNull MutableState<Boolean> playerShowingRomanization,
      boolean fullScreen,
      @NotNull Function0<Unit> onToggleFullScreen,
      @NotNull Function0<Unit> onDismiss,
      @Nullable Modifier modifier,
      @Nullable Composer $composer,
      int $changed,
      int $changed1,
      int $changed2,
      int $changed3,
      int $changed4,
      int var55,
      int var56
   ) {
      Intrinsics.checkNotNullParameter(song, "song");
      Intrinsics.checkNotNullParameter(position, "position");
      Intrinsics.checkNotNullParameter(repeatMode, "repeatMode");
      Intrinsics.checkNotNullParameter(onToggleLike, "onToggleLike");
      Intrinsics.checkNotNullParameter(onPlayPause, "onPlayPause");
      Intrinsics.checkNotNullParameter(onPrevious, "onPrevious");
      Intrinsics.checkNotNullParameter(onNext, "onNext");
      Intrinsics.checkNotNullParameter(onToggleShuffle, "onToggleShuffle");
      Intrinsics.checkNotNullParameter(onCycleRepeat, "onCycleRepeat");
      Intrinsics.checkNotNullParameter(onSeek, "onSeek");
      Intrinsics.checkNotNullParameter(onOpenTrackInfo, "onOpenTrackInfo");
      Intrinsics.checkNotNullParameter(onOpenMenu, "onOpenMenu");
      Intrinsics.checkNotNullParameter(menu, "menu");
      Intrinsics.checkNotNullParameter(onOpenAlbum, "onOpenAlbum");
      Intrinsics.checkNotNullParameter(onOpenArtist, "onOpenArtist");
      Intrinsics.checkNotNullParameter(queue, "queue");
      Intrinsics.checkNotNullParameter(onJumpTo, "onJumpTo");
      Intrinsics.checkNotNullParameter(onRemoveFromQueue, "onRemoveFromQueue");
      Intrinsics.checkNotNullParameter(onMoveInQueue, "onMoveInQueue");
      Intrinsics.checkNotNullParameter(onClearQueue, "onClearQueue");
      Intrinsics.checkNotNullParameter(lyricsProviderStates, "lyricsProviderStates");
      Intrinsics.checkNotNullParameter(onSelectLyricsProvider, "onSelectLyricsProvider");
      Intrinsics.checkNotNullParameter(onLineMeaning, "onLineMeaning");
      Intrinsics.checkNotNullParameter(playerLyricsToggle, "playerLyricsToggle");
      Intrinsics.checkNotNullParameter(playerQueueToggle, "playerQueueToggle");
      Intrinsics.checkNotNullParameter(playerTranslateToggle, "playerTranslateToggle");
      Intrinsics.checkNotNullParameter(playerShowingTranslation, "playerShowingTranslation");
      Intrinsics.checkNotNullParameter(playerRomanizeToggle, "playerRomanizeToggle");
      Intrinsics.checkNotNullParameter(playerShowingRomanization, "playerShowingRomanization");
      Intrinsics.checkNotNullParameter(onToggleFullScreen, "onToggleFullScreen");
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(485498071);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopWebPlayer)N(song,isPlaying,isLoading,position,durationMs,transitionWindow,previousEnabled,nextEnabled,shuffleEnabled,repeatMode,liked,signedIn,canvas,onToggleLike,onPlayPause,onPrevious,onNext,onToggleShuffle,onCycleRepeat,onSeek,onOpenTrackInfo,onOpenMenu,menu,onOpenAlbum,onOpenArtist,queue,queueIndex,autoplayEnabled,onJumpTo,onRemoveFromQueue,onMoveInQueue,onClearQueue,lyrics,lyricsSource,lyricsProviderStates,onSelectLyricsProvider,lyricsUnavailable,onLineMeaning,playerLyricsToggle,playerQueueToggle,playerTranslateToggle,playerShowingTranslation,playerRomanizeToggle,playerShowingRomanization,fullScreen,onToggleFullScreen,onDismiss,modifier)180@7884L16,181@7966L16,182@8039L16,183@8092L12,183@8075L59,185@8248L16,190@8500L16,190@8457L59,194@8707L138,194@8666L179,200@8890L135,200@8850L175,207@9031L10145:DesktopWebPlayer.kt#crriy5"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      int $dirty2 = $changed2;
      int $dirty3 = $changed3;
      int $dirty4 = $changed4;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(isPlaying) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(isLoading) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(position) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(durationMs) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(transitionWindow) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(previousEnabled) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(nextEnabled) ? 8388608 : 4194304;
      }

      if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(shuffleEnabled) ? 67108864 : 33554432;
      }

      if (($changed & 805306368) == 0) {
         $dirty |= $composer.changed(repeatMode.ordinal()) ? 536870912 : 268435456;
      }

      if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changed(liked) ? 4 : 2;
      }

      if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changed(signedIn) ? 32 : 16;
      }

      if (($changed1 & 384) == 0) {
         $dirty1 |= $composer.changed(canvas) ? 256 : 128;
      }

      if (($changed1 & 3072) == 0) {
         $dirty1 |= $composer.changedInstance(onToggleLike) ? 2048 : 1024;
      }

      if (($changed1 & 24576) == 0) {
         $dirty1 |= $composer.changedInstance(onPlayPause) ? 16384 : 8192;
      }

      if (($changed1 & 196608) == 0) {
         $dirty1 |= $composer.changedInstance(onPrevious) ? 131072 : 65536;
      }

      if (($changed1 & 1572864) == 0) {
         $dirty1 |= $composer.changedInstance(onNext) ? 1048576 : 524288;
      }

      if (($changed1 & 12582912) == 0) {
         $dirty1 |= $composer.changedInstance(onToggleShuffle) ? 8388608 : 4194304;
      }

      if (($changed1 & 100663296) == 0) {
         $dirty1 |= $composer.changedInstance(onCycleRepeat) ? 67108864 : 33554432;
      }

      if (($changed1 & 805306368) == 0) {
         $dirty1 |= $composer.changedInstance(onSeek) ? 536870912 : 268435456;
      }

      if (($changed2 & 6) == 0) {
         $dirty2 |= $composer.changedInstance(onOpenTrackInfo) ? 4 : 2;
      }

      if (($changed2 & 48) == 0) {
         $dirty2 |= $composer.changedInstance(onOpenMenu) ? 32 : 16;
      }

      if (($changed2 & 384) == 0) {
         $dirty2 |= $composer.changedInstance(menu) ? 256 : 128;
      }

      if (($changed2 & 3072) == 0) {
         $dirty2 |= $composer.changedInstance(onOpenAlbum) ? 2048 : 1024;
      }

      if (($changed2 & 24576) == 0) {
         $dirty2 |= $composer.changedInstance(onOpenArtist) ? 16384 : 8192;
      }

      if (($changed2 & 196608) == 0) {
         $dirty2 |= $composer.changedInstance(queue) ? 131072 : 65536;
      }

      if (($changed2 & 1572864) == 0) {
         $dirty2 |= $composer.changed(queueIndex) ? 1048576 : 524288;
      }

      if (($changed2 & 12582912) == 0) {
         $dirty2 |= $composer.changed(autoplayEnabled) ? 8388608 : 4194304;
      }

      if (($changed2 & 100663296) == 0) {
         $dirty2 |= $composer.changedInstance(onJumpTo) ? 67108864 : 33554432;
      }

      if (($changed2 & 805306368) == 0) {
         $dirty2 |= $composer.changedInstance(onRemoveFromQueue) ? 536870912 : 268435456;
      }

      if (($changed3 & 6) == 0) {
         $dirty3 |= $composer.changedInstance(onMoveInQueue) ? 4 : 2;
      }

      if (($changed3 & 48) == 0) {
         $dirty3 |= $composer.changedInstance(onClearQueue) ? 32 : 16;
      }

      if (($changed3 & 384) == 0) {
         $dirty3 |= $composer.changedInstance(lyrics) ? 256 : 128;
      }

      if (($changed3 & 3072) == 0) {
         $dirty3 |= $composer.changed(lyricsSource == null ? -1 : lyricsSource.ordinal()) ? 2048 : 1024;
      }

      if (($changed3 & 24576) == 0) {
         $dirty3 |= $composer.changedInstance(lyricsProviderStates) ? 16384 : 8192;
      }

      if (($changed3 & 196608) == 0) {
         $dirty3 |= $composer.changedInstance(onSelectLyricsProvider) ? 131072 : 65536;
      }

      if (($changed3 & 1572864) == 0) {
         $dirty3 |= $composer.changed(lyricsUnavailable) ? 1048576 : 524288;
      }

      if (($changed3 & 12582912) == 0) {
         $dirty3 |= $composer.changedInstance(onLineMeaning) ? 8388608 : 4194304;
      }

      if (($changed3 & 100663296) == 0) {
         $dirty3 |= $composer.changed(playerLyricsToggle) ? 67108864 : 33554432;
      }

      if (($changed3 & 805306368) == 0) {
         $dirty3 |= $composer.changed(playerQueueToggle) ? 536870912 : 268435456;
      }

      if (($changed4 & 6) == 0) {
         $dirty4 |= $composer.changed(playerTranslateToggle) ? 4 : 2;
      }

      if (($changed4 & 48) == 0) {
         $dirty4 |= $composer.changed(playerShowingTranslation) ? 32 : 16;
      }

      if (($changed4 & 384) == 0) {
         $dirty4 |= $composer.changed(playerRomanizeToggle) ? 256 : 128;
      }

      if (($changed4 & 3072) == 0) {
         $dirty4 |= $composer.changed(playerShowingRomanization) ? 2048 : 1024;
      }

      if (($changed4 & 24576) == 0) {
         $dirty4 |= $composer.changed(fullScreen) ? 16384 : 8192;
      }

      if (($changed4 & 196608) == 0) {
         $dirty4 |= $composer.changedInstance(onToggleFullScreen) ? 131072 : 65536;
      }

      if (($changed4 & 1572864) == 0) {
         $dirty4 |= $composer.changedInstance(onDismiss) ? 1048576 : 524288;
      }

      if ((var56 & 65536) != 0) {
         $dirty4 |= 12582912;
      } else if (($changed4 & 12582912) == 0) {
         $dirty4 |= $composer.changed(modifier) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(
         ($dirty & 306783379) != 306783378
            || ($dirty1 & 306783379) != 306783378
            || ($dirty2 & 306783379) != 306783378
            || ($dirty3 & 306783379) != 306783378
            || ($dirty4 & 4793491) != 4793490,
         $dirty & 1
      )) {
         if ((var56 & 65536) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(485498071, $dirty, $dirty1, "com.music.bitchord.desktop.DesktopWebPlayer (DesktopWebPlayer.kt:179)");
         }

         State legacyMesh$delegate = SnapshotStateKt.collectAsState(DesktopPlayerSettings.INSTANCE.getLegacyMeshGradient(), null, $composer, 0, 1);
         State lyricsClassic$delegate = SnapshotStateKt.collectAsState(DesktopAppearanceSettings.INSTANCE.getLyricsClassic(), null, $composer, 0, 1);
         State mixBlend$delegate = SnapshotStateKt.collectAsState(DesktopPlayerSettings.INSTANCE.getSmartMixBlend(), null, $composer, 0, 1);
         ComposerKt.sourceInformationMarkerStart($composer, -1587716381, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer modifier$iv = $composer;
         boolean invalid$iv = $composer.changed(mixBlend$delegate);
         int $i$f$cache = 0;
         Object it$iv = modifier$iv.rememberedValue();
         int var71/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var72/* $VF was: $i$a$-cache-DesktopWebPlayerKt$DesktopWebPlayer$mixPulse$1 */ = 0;
            Object value$iv = DesktopWebPlayerKt::DesktopWebPlayer$lambda$3$0;
            modifier$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         Function0 panel$delegate = (Function0)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MixPulse mixPulse = ThinSliderKt.rememberMixPulse(panel$delegate, true, true, $composer, 432, 0);
         SnapshotStateKt.collectAsState(DesktopStrings.INSTANCE.getLanguage(), null, $composer, 0, 1);
         final MutableState panel$delegatex = webPlayerPanelState;
         boolean var138 = DesktopWebPlayer$lambda$4(panel$delegatex) != null;
         ComposerKt.sourceInformationMarkerStart($composer, -1587703321, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer var108 = $composer;
         boolean invalid$ivx = false;
         it$iv = 0;
         var71/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var108.rememberedValue();
         int var124/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var10001;
         if (var71/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            boolean var100 = var138;
            int var128/* $VF was: $i$a$-cache-DesktopWebPlayerKt$DesktopWebPlayer$1 */ = 0;
            Function0 var101 = DesktopWebPlayerKt::DesktopWebPlayer$lambda$6$0;
            var138 = var100;
            Object value$iv = var101;
            var108.updateRememberedValue(value$iv);
            var10001 = value$iv;
         } else {
            var10001 = var71/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         Function0 var104 = (Function0)var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         PlayerSidePanelsKt.PlayerEscapeLayer(var138, var104, $composer, 48);
         Object var139 = playerLyricsToggle.getValue();
         ComposerKt.sourceInformationMarkerStart($composer, -1587696575, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer var109 = $composer;
         invalid$ivx = ($dirty3 & 234881024) == 67108864;
         it$iv = 0;
         var71/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var109.rememberedValue();
         var124/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && var71/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
            var10001 = var71/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         } else {
            Object var136 = var139;
            int var129/* $VF was: $i$a$-cache-DesktopWebPlayerKt$DesktopWebPlayer$2 */ = 0;
            Function2 var142 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        if ((Boolean)playerLyricsToggle.getValue()) {
                           playerLyricsToggle.setValue(Boxing.boxBoolean(false));
                           DesktopWebPlayerKt.DesktopWebPlayer$lambda$5(panel$delegate, WebPanel.LYRICS);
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
            });
            var139 = var136;
            Object value$iv = var142;
            var109.updateRememberedValue(value$iv);
            var10001 = value$iv;
         }

         Function2 var105 = (Function2)var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var139, var105, $composer, 0);
         var139 = playerQueueToggle.getValue();
         ComposerKt.sourceInformationMarkerStart($composer, -1587690722, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer var110 = $composer;
         invalid$ivx = ($dirty3 & 1879048192) == 536870912;
         it$iv = 0;
         var71/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var110.rememberedValue();
         var124/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && var71/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
            var10001 = var71/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         } else {
            Object var137 = var139;
            int var130/* $VF was: $i$a$-cache-DesktopWebPlayerKt$DesktopWebPlayer$3 */ = 0;
            Function2 var144 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        if ((Boolean)playerQueueToggle.getValue()) {
                           playerQueueToggle.setValue(Boxing.boxBoolean(false));
                           DesktopWebPlayerKt.DesktopWebPlayer$lambda$5(panel$delegate, WebPanel.QUEUE);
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
            });
            var139 = var137;
            Object value$iv = var144;
            var110.updateRememberedValue(value$iv);
            var10001 = value$iv;
         }

         Function2 var106 = (Function2)var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var139, var106, $composer, 0);
         Modifier var107 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            SizeKt.fillMaxSize$default(modifier, 0.0F, 1, null), Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), null, 2, null
         );
         it$iv = $composer;
         var71/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         var124/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            (Composer)it$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         invalid$ivx = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, invalid$ivx);
         Modifier var134 = var107;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = (Composer)it$iv;
         int $changed$iv$iv = 112 & var71/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var134);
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
         int var87/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var90/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & var71/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$DesktopWebPlayer_u24lambda_u249 = BoxScopeInstance.INSTANCE;
         int var94/* $VF was: $i$a$-Box-DesktopWebPlayerKt$DesktopWebPlayer$4 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1110924629, "C224@9717L9453,224@9674L9496:DesktopWebPlayer.kt#crriy5");
         if (DesktopWebPlayer$lambda$0(legacyMesh$delegate)) {
            $composerx.startReplaceGroup(1110652572);
            ComposerKt.sourceInformation($composerx, "210@9173L40,209@9123L341");
            MeshPalette var95 = MeshGradientKt.rememberArtworkColors(song.getThumbnailUrl(), null, $composerx, 0, 2);
            String var96 = song.getVideoId();
            int $this$dp$iv = 84;
            int $i$f$getDp = 0;
            float var99 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
            Modifier var135 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
            MeshGradientKt.MeshGradientBackground_0vH8DBg/* $VF was: MeshGradientBackground-0vH8DBg */(
               var95, var135, var96, 3000, true, true, var99, false, $composerx, 1797168, 128
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(1111001880);
            ComposerKt.sourceInformation($composerx, "220@9538L51,219@9494L161");
            ArtworkMeshBackdropKt.ArtworkMeshBackdrop__LbBlnk/* $VF was: ArtworkMeshBackdrop--LbBlnk */(
               ArtworkMeshBackdropKt.rememberArtworkMesh(song.getThumbnailUrl(), null, 600, $composerx, 384, 2),
               SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null),
               0.0F,
               0L,
               0.0F,
               $composerx,
               48,
               28
            );
            $composerx.endReplaceGroup();
         }

         BoxWithConstraintsKt.BoxWithConstraints(
            SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null),
            null,
            false,
            ComposableLambdaKt.rememberComposableLambda(-1927527045, true, DesktopWebPlayerKt::DesktopWebPlayer$lambda$9$0, $composerx, 54),
            $composerx,
            3078,
            6
         );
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

      ScopeUpdateScope var141 = $composer.endRestartGroup();
      if (var141 != null) {
         var141.updateScope(DesktopWebPlayerKt::DesktopWebPlayer$lambda$10);
      }
   }

   @NotNull
   public static final MutableState<WebPanel> getWebPlayerPanelState() {
      return webPlayerPanelState;
   }

   @FunctionKeyMeta(key = -468898936, startOffset = 20418, endOffset = 24100)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void WebArtwork(
      String url, final boolean paused, DesktopCanvasArtwork canvas, Modifier modifier, Composer $composer, int $changed, int var6
   ) {
      $composer = $composer.startRestartGroup(-468898936);
      ComposerKt.sourceInformation(
         $composer,
         "C(WebArtwork)N(url,paused,canvas,modifier)429@20545L194,434@20802L16,435@20884L16,436@20920L27,437@21005L241,437@20952L294,447@21300L56,445@21251L2847:DesktopWebPlayer.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(url) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(paused) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(canvas) ? 256 : 128;
      }

      if ((var6 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(modifier) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if ((var6 & 8) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-468898936, $dirty, -1, "com.music.bitchord.desktop.WebArtwork (DesktopWebPlayer.kt:428)");
         }

         State scale$delegate = AnimateAsStateKt.animateFloatAsState(
            paused ? 0.92F : 1.0F,
            AnimationSpecKt.tween$default(450, 0, new CubicBezierEasing(0.34F, 1.3F, 0.64F, 1.0F), 2, null),
            0.0F,
            "webArtScale",
            null,
            $composer,
            3120,
            20
         );
         final State turntableOn$delegate = SnapshotStateKt.collectAsState(DesktopAppearanceSettings.INSTANCE.getTurntableArt(), null, $composer, 0, 1);
         final State reduceAnimation$delegate = SnapshotStateKt.collectAsState(DesktopPlayerSettings.INSTANCE.getReduceAnimation(), null, $composer, 0, 1);
         ComposerKt.sourceInformationMarkerStart($composer, 359704675, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer contentAlignment$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = contentAlignment$iv.rememberedValue();
         int var17/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var18/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebArtwork$deckTurn$1 */ = 0;
            Object value$iv = AnimatableKt.Animatable$default(0.0F, 0.0F, 2, null);
            contentAlignment$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         Animatable modifier$iv = (Animatable)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final Animatable deckTurn = modifier$iv;
         Modifier var159 = WebArtwork$lambda$1(turntableOn$delegate);
         Function1 var10001 = paused;
         Boolean var10002 = WebArtwork$lambda$2(reduceAnimation$delegate);
         ComposerKt.sourceInformationMarkerStart($composer, 359707609, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         contentAlignment$iv = $composer;
         invalid$iv = $composer.changed(turntableOn$delegate)
            | ($dirty & 112) == 32
            | $composer.changed(reduceAnimation$delegate)
            | $composer.changedInstance(deckTurn);
         $i$f$cache = 0;
         it$iv = contentAlignment$iv.rememberedValue();
         var17/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10003;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10003 = it$iv;
         } else {
            Boolean var77 = var10002;
            Boolean var76 = var10001;
            Boolean var75 = var159;
            int var103/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebArtwork$1 */ = 0;
            Function2 var78 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  int label;

                  // $VF: Irreducible bytecode was duplicated to produce valid code
                  @Override
                  public final Object invokeSuspend(Object $result) {
                     Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           if (!DesktopWebPlayerKt.WebArtwork$lambda$1(turntableOn$delegate)
                              || paused
                              || DesktopWebPlayerKt.WebArtwork$lambda$2(reduceAnimation$delegate)) {
                              return Unit.INSTANCE;
                           }
                           break;
                        case 1:
                           ResultKt.throwOnFailure($result);
                           Animatable var10000x = deckTurn;
                           Float var10001x = Boxing.boxFloat(0.0F);
                           Continuation var10002x = this;
                           this.label = 2;
                           if (var10000x.snapTo(var10001x, var10002x) == var2) {
                              return var2;
                           }
                           break;
                        case 2:
                           ResultKt.throwOnFailure($result);
                           break;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     Animatable var4;
                     Float var6x;
                     Continuation var8;
                     do {
                        var4 = deckTurn;
                        var6x = Boxing.boxFloat(360.0F);
                        AnimationSpec var7 = AnimationSpecKt.tween$default(4800, 0, EasingKt.getLinearEasing(), 2, null);
                        Continuation var10005 = this;
                        this.label = 1;
                        if (Animatable.animateTo$default(var4, var6x, var7, null, null, var10005, 12, null) == var2) {
                           return var2;
                        }

                        var4 = deckTurn;
                        var6x = Boxing.boxFloat(0.0F);
                        var8 = this;
                        this.label = 2;
                     } while (var4.snapTo(var6x, var8) != var2);

                     return var2;
                  }

                  @Override
                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     return new <anonymous constructor>((boolean)$completion);
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                  }
               }
            );
            var159 = var75;
            var10001 = var76;
            var10002 = var77;
            Object value$iv = var78;
            contentAlignment$iv.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         Function2 var80 = (Function2)var10003;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var159, var10001, var10002, var80, $composer, 112 & $dirty);
         var159 = modifier;
         ComposerKt.sourceInformationMarkerStart($composer, 359716864, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         contentAlignment$iv = $composer;
         invalid$iv = $composer.changed(turntableOn$delegate) | $composer.changed(scale$delegate);
         $i$f$cache = 0;
         it$iv = contentAlignment$iv.rememberedValue();
         var17/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10001 = (Function1)it$iv;
         } else {
            Modifier var158 = modifier;
            int var104/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebArtwork$2 */ = 0;
            var10001 = DesktopWebPlayerKt::WebArtwork$lambda$5$0;
            var159 = var158;
            Object value$iv = var10001;
            contentAlignment$iv.updateRememberedValue(value$iv);
            var10001 = (Function1)value$iv;
         }

         Function1 var81 = var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var159 = GraphicsLayerModifierKt.graphicsLayer(var159, var81);
         int $this$dp$iv = 10;
         int $i$f$getDp = 0;
         float var170 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         RoundedCornerShape var175;
         if (WebArtwork$lambda$1(turntableOn$delegate)) {
            var175 = RoundedCornerShapeKt.getCircleShape();
         } else {
            int $this$dp$ivx = 10;
            int $i$f$getDpx = 0;
            var175 = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
            );
         }

         Modifier var84 = ShadowKt.shadow_s4CzXII/* $VF was: shadow-s4CzXII */(
            var159,
            var170,
            var175,
            !WebArtwork$lambda$1(turntableOn$delegate),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.1F, 0.0F, 0.0F, 0.0F, 14, null
            ),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.1F, 0.0F, 0.0F, 0.0F, 14, null
            )
         );
         Composer var95 = $composer;
         it$iv = 0;
         var17/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var95, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
         invalid$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, invalid$iv);
         Modifier var107 = var84;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var95;
         int $changed$iv$iv = 112 & it$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var107);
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
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$WebArtwork_u24lambda_u246 = BoxScopeInstance.INSTANCE;
         int var39/* $VF was: $i$a$-Box-DesktopWebPlayerKt$WebArtwork$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1842095077, "C471@22525L62,461@22102L496:DesktopWebPlayer.kt#crriy5");
         var159 = $this$WebArtwork_u24lambda_u246.matchParentSize(Modifier.Companion)
            .then(WebArtwork$lambda$1(turntableOn$delegate) ? ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.getCircleShape()) : Modifier.Companion);
         int $this$dp$ivx = 20;
         int $i$f$getDpx = 0;
         var159 = BlurKt.blur_F8QBwvs$default/* $VF was: blur-F8QBwvs$default */(
            var159, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), null, 2, null
         );
         ComposerKt.sourceInformationMarkerStart($composerx, 2018799168, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer var113 = $composerx;
         boolean invalid$ivx = (boolean)0;
         int $i$f$cachex = 0;
         Object it$ivx = var113.rememberedValue();
         int var45/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (it$ivx == Composer.Companion.getEmpty()) {
            Modifier var46 = var159;
            int var47/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebArtwork$3$1 */ = 0;
            var10001 = DesktopWebPlayerKt::WebArtwork$lambda$6$0$0;
            var159 = var46;
            Object value$iv = var10001;
            var113.updateRememberedValue(value$iv);
            var10001 = (Function1)value$iv;
         } else {
            var10001 = (Function1)it$ivx;
         }

         Function1 var108 = var10001;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Modifier modifier$ivx = GraphicsLayerModifierKt.graphicsLayer(var159, var108);
         WebArtworkImage(url, 60, 0.4F, modifier$ivx, true, $composerx, 25008 | 14 & $dirty, 0);
         if (!WebArtwork$lambda$1(turntableOn$delegate)) {
            $composerx.startReplaceGroup(-1841006265);
            ComposerKt.sourceInformation($composerx, "487@23249L833");
            var159 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
            int $this$dp$ivxx = 10;
            $this$dp$ivx = 0;
            modifier$ivx = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  var159,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)
                  )
               ),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.07F, 0.0F, 0.0F, 0.0F, 14, null
               ),
               null,
               2,
               null
            );
            Composer var119 = $composerx;
            byte var122 = 0;
            it$ivx = 0;
            ComposerKt.sourceInformationMarkerStart(
               var119, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$ivxx = Alignment.Companion.getTopStart();
            boolean propagateMinConstraints$iv = false;
            MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivxx, propagateMinConstraints$iv);
            Modifier var133 = modifier$ivx;
            MeasurePolicy var138 = measurePolicy$ivx;
            Composer var139 = var119;
            int var140 = 112 & var122 << 3;
            int $i$f$Layoutx = 0;
            ComposerKt.sourceInformationMarkerStart(var139, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var139, 0));
            CompositionLocalMap localMap$iv$ivx = var139.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier(var139, var133);
            Function0 var145 = ComposeUiNode.Companion.getConstructor();
            Composer var146 = var139;
            int var147 = 6 | 896 & var140 << 6;
            int $i$f$ReusableComposeNodex = 0;
            ComposerKt.sourceInformationMarkerStart(var146, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var146.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var146.startReusableNode();
            if (var146.getInserting()) {
               var146.createNode(var145);
            } else {
               var146.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */(var146);
            int var150/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, var138, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */(
               $this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
            int var151 = 14 & var147 >> 6;
            Composer $composer$ivx = var146;
            int var153/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int var154 = 6 | 112 & var122 >> 6;
            Composer var155 = $composer$ivx;
            BoxScope $this$WebArtwork_u24lambda_u246_u243 = BoxScopeInstance.INSTANCE;
            int var157/* $VF was: $i$a$-Box-DesktopWebPlayerKt$WebArtwork$3$4 */ = 0;
            ComposerKt.sourceInformationMarkerStart(var155, -2003642512, "C493@23465L86:DesktopWebPlayer.kt#crriy5");
            WebArtworkImage(url, 600, 1.0F, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), false, var155, 3504 | 14 & $dirty, 16);
            if (canvas == null) {
               var155.startReplaceGroup(-2003378239);
               var155.endReplaceGroup();
               var159 = null;
            } else {
               var155.startReplaceGroup(-2003378238);
               ComposerKt.sourceInformation(var155, "*497@23766L284");
               DesktopCanvasArtwork it = canvas;
               int var70/* $VF was: $i$a$-let-DesktopWebPlayerKt$WebArtwork$3$4$1 */ = 0;
               String var71 = it.getUrl();
               String var72 = it.getFallbackUrl();
               boolean var73 = !paused;
               Modifier var74 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
               DesktopCanvasKt.DesktopCanvasView(var71, var74, var73, null, var72, 0, true, var155, 1572912, 40);
               var155.endReplaceGroup();
            }

            ComposerKt.sourceInformationMarkerEnd(var155);
            ComposerKt.sourceInformationMarkerEnd($composer$ivx);
            var146.endNode();
            ComposerKt.sourceInformationMarkerEnd(var146);
            ComposerKt.sourceInformationMarkerEnd(var139);
            ComposerKt.sourceInformationMarkerEnd(var119);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1841620189);
            ComposerKt.sourceInformation($composerx, "479@22869L30,474@22638L499,485@23150L69");
            var159 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
            ComposerKt.sourceInformationMarkerStart($composerx, 2018810144, "CC(remember):DesktopWebPlayer.kt#9igjgp");
            Composer var109 = $composerx;
            boolean invalid$ivxx = $composerx.changedInstance(deckTurn);
            invalid$ivx = (boolean)0;
            $i$f$cachex = (int)var109.rememberedValue();
            it$ivx = 0;
            if (!invalid$ivxx && $i$f$cachex != Composer.Companion.getEmpty()) {
               var10001 = $i$f$cachex;
            } else {
               Modifier var129 = var159;
               var45/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
               var10001 = DesktopWebPlayerKt::WebArtwork$lambda$6$1$0;
               var159 = var129;
               Object value$iv = var10001;
               var109.updateRememberedValue(value$iv);
               var10001 = (Function1)value$iv;
            }

            Function1 var134 = var10001;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            modifier$ivx = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(var159, var134), RoundedCornerShapeKt.getCircleShape()),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.07F, 0.0F, 0.0F, 0.0F, 14, null
               ),
               null,
               2,
               null
            );
            Composer var118 = $composerx;
            byte var121 = 0;
            it$ivx = 0;
            ComposerKt.sourceInformationMarkerStart(
               var118, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$ivxx = Alignment.Companion.getTopStart();
            invalid$ivxx = false;
            MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivxx, invalid$ivxx);
            Modifier var132 = modifier$ivx;
            MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
            Composer $composer$iv$ivx = var118;
            int $changed$iv$ivx = 112 & var121 << 3;
            int $i$f$Layoutx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
            CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, var132);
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
            int var61/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */(
               $this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
            int $changed$ivx = 14 & $changed$iv$iv$ivx >> 6;
            Composer $composer$ivx = $composer$iv$iv$ivx;
            int var64/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxx = 6 | 112 & var121 >> 6;
            Composer $composerxx = $composer$ivx;
            BoxScope $this$WebArtwork_u24lambda_u246_u242 = BoxScopeInstance.INSTANCE;
            int var68/* $VF was: $i$a$-Box-DesktopWebPlayerKt$WebArtwork$3$3 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, -1130496628, "C483@23037L86:DesktopWebPlayer.kt#crriy5");
            WebArtworkImage(url, 600, 1.0F, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), false, $composerxx, 3504 | 14 & $dirty, 16);
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd(var118);
            PlayerTurntableKt.TurntableDeck(!paused, WebArtwork$lambda$2(reduceAnimation$delegate), $composerx, 0);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var95);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var167 = $composer.endRestartGroup();
      if (var167 != null) {
         var167.updateScope(DesktopWebPlayerKt::WebArtwork$lambda$7);
      }
   }

   @FunctionKeyMeta(key = 1619970022, startOffset = 24641, endOffset = 26641)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void WebArtworkImage(
      String url, int px, final float maxAlpha, Modifier modifier, boolean saturated, Composer $composer, int $changed, int var7
   ) {
      $composer = $composer.startRestartGroup(1619970022);
      ComposerKt.sourceInformation(
         $composer,
         "C(WebArtworkImage)N(url,px,maxAlpha,modifier,saturated)530@24801L47,531@24929L116,531@24867L178,536@25222L47,537@25290L47,538@25354L27,539@25409L317,539@25386L340,553@25887L752:DesktopWebPlayer.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(url) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(px) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(maxAlpha) ? 256 : 128;
      }

      if ((var7 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(modifier) ? 2048 : 1024;
      }

      if ((var7 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(saturated) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if ((var7 & 8) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var7 & 16) != 0) {
            saturated = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1619970022, $dirty, -1, "com.music.bitchord.desktop.WebArtworkImage (DesktopWebPlayer.kt:529)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, 2013035157, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer shown$delegate = $composer;
         boolean invalid$iv = ($dirty & 14) == 4 | ($dirty & 112) == 32;
         int $i$f$cache = 0;
         Object it$iv = shown$delegate.rememberedValue();
         int var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var16/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebArtworkImage$sized$1 */ = 0;
            Object value$iv = url != null ? DesktopArtworkKt.desktopArtworkAt(url, px) : null;
            shown$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         String bitmap$delegate = (String)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final String sized = bitmap$delegate;
         var10000 = null;
         Function1 var10001 = sized;
         ComposerKt.sourceInformationMarkerStart($composer, 2013039322, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer var64 = $composer;
         boolean invalid$ivx = $composer.changed(sized);
         it$iv = 0;
         var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var64.rememberedValue();
         int var84/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var10002;
         if (!invalid$ivx && var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
            var10002 = var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         } else {
            String var58 = sized;
            Object var57 = null;
            int var91/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebArtworkImage$bitmap$2 */ = 0;
            Function2 var59 = (Function2)(new Function2<ProduceStateScope<ImageBitmap>, Continuation<? super Unit>, Object>(null) {
               Object L$1;
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  ProduceStateScope var5;
                  ImageBitmap var8;
                  label18: {
                     ProduceStateScope $this$produceState = (ProduceStateScope)this.L$0;
                     Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     ProduceStateScope var3x;
                     Object var10000x;
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           var5 = $this$produceState;
                           if (sized == null) {
                              var8 = null;
                              break label18;
                           }

                           var3x = $this$produceState;
                           CoroutineContext var6 = Dispatchers.getIO();
                           Function2 var10001x = (Function2)(new Function2<CoroutineScope, Continuation<? super ImageBitmap>, Object>(null) {
                              int label;

                              @Override
                              public final Object invokeSuspend(Object $result) {
                                 Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                 Object var10000;
                                 switch (this.label) {
                                    case 0:
                                       ResultKt.throwOnFailure($result);
                                       var10000 = DesktopArtworkCache.INSTANCE;
                                       String var10001 = sized;
                                       Continuation var10002 = this;
                                       this.label = 1;
                                       var10000 = (DesktopArtworkCache)var10000.load(var10001, var10002);
                                       if (var10000 == var2) {
                                          return var2;
                                       }
                                       break;
                                    case 1:
                                       ResultKt.throwOnFailure($result);
                                       var10000 = (DesktopArtworkCache)$result;
                                       break;
                                    default:
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 return var10000;
                              }

                              @Override
                              public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                 return new <anonymous constructor>($completion);
                              }

                              public final Object invoke(CoroutineScope p1, Continuation<? super ImageBitmap> p2) {
                                 return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                              }
                           });
                           Continuation var10002x = this;
                           this.L$0 = SpillingKt.nullOutSpilledVariable($this$produceState);
                           this.L$1 = var3x;
                           this.label = 1;
                           var10000x = BuildersKt.withContext(var6, var10001x, var10002x);
                           if (var10000x == var4) {
                              return var4;
                           }
                           break;
                        case 1:
                           var3x = (ProduceStateScope)this.L$1;
                           ResultKt.throwOnFailure($result);
                           var10000x = $result;
                           break;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var5 = var3x;
                     var8 = (ImageBitmap)var10000x;
                  }

                  var5.setValue(var8);
                  return Unit.INSTANCE;
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  Function2 var3 = new <anonymous constructor>($completion);
                  var3.L$0 = value;
                  return (Continuation<Unit>)var3;
               }

               public final Object invoke(ProduceStateScope<ImageBitmap> p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            });
            var10000 = var57;
            var10001 = var58;
            Object value$iv = var59;
            var64.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function2 var62 = (Function2)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final State bitmap$delegatex = SnapshotStateKt.produceState(var10000, var10001, var62, $composer, 6);
         ComposerKt.sourceInformationMarkerStart($composer, 2013048629, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer var68 = $composer;
         it$iv = false;
         var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         var84/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var68.rememberedValue();
         int var92/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (var84/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ == Composer.Companion.getEmpty()) {
            int var98/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebArtworkImage$shown$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            var68.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var84/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
         }

         MutableState var65 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState shown$delegatex = var65;
         ComposerKt.sourceInformationMarkerStart($composer, 2013050805, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         it$iv = $composer;
         boolean invalid$ivxx = false;
         var84/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         var92/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = (int)it$iv.rememberedValue();
         int var100/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (var92/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ == Composer.Companion.getEmpty()) {
            int var19/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebArtworkImage$outgoing$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            it$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var92/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */;
         }

         MutableState var69 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState outgoing$delegate = var69;
         ComposerKt.sourceInformationMarkerStart($composer, 2013052833, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer var80 = $composer;
         boolean invalid$ivxxx = false;
         var92/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         var100/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = (int)var80.rememberedValue();
         int var106/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         if (var100/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ == Composer.Companion.getEmpty()) {
            int var20/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebArtworkImage$alpha$1 */ = 0;
            Object value$iv = AnimatableKt.Animatable$default(0.0F, 0.0F, 2, null);
            var80.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var100/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */;
         }

         Animatable var74 = (Animatable)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final Animatable alpha = var74;
         Modifier var132 = WebArtworkImage$lambda$2(bitmap$delegatex);
         ComposerKt.sourceInformationMarkerStart($composer, 2013054883, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer var81 = $composer;
         invalid$ivxxx = $composer.changed(bitmap$delegatex) | $composer.changedInstance(alpha) | ($dirty & 896) == 256;
         var92/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         var100/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = (int)var81.rememberedValue();
         var106/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         if (!invalid$ivxxx && var100/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ != Composer.Companion.getEmpty()) {
            var10001 = var100/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */;
         } else {
            ImageBitmap var127 = var132;
            int var111/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebArtworkImage$1 */ = 0;
            var10001 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     label32: {
                        Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              if (DesktopWebPlayerKt.WebArtworkImage$lambda$2(bitmap$delegate) == null) {
                                 return Unit.INSTANCE;
                              }

                              if (DesktopWebPlayerKt.WebArtworkImage$lambda$4(shown$delegate) != null
                                 && DesktopWebPlayerKt.WebArtworkImage$lambda$4(shown$delegate) != DesktopWebPlayerKt.WebArtworkImage$lambda$2(bitmap$delegate)
                                 )
                               {
                                 DesktopWebPlayerKt.WebArtworkImage$lambda$8(outgoing$delegate, DesktopWebPlayerKt.WebArtworkImage$lambda$4(shown$delegate));
                              }

                              DesktopWebPlayerKt.WebArtworkImage$lambda$5(shown$delegate, DesktopWebPlayerKt.WebArtworkImage$lambda$2(bitmap$delegate));
                              Animatable var10000 = alpha;
                              Float var10001 = Boxing.boxFloat(0.0F);
                              Continuation var10002 = this;
                              this.label = 1;
                              if (var10000.snapTo(var10001, var10002) == var2) {
                                 return var2;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              break;
                           case 2:
                              ResultKt.throwOnFailure($result);
                              break label32;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        Animatable var3 = alpha;
                        Float var4 = Boxing.boxFloat(maxAlpha);
                        AnimationSpec var5 = AnimationSpecKt.tween$default(600, 0, DesktopWebPlayerKt.COVER_DISSOLVE_EASING, 2, null);
                        Continuation var10005 = this;
                        this.label = 2;
                        if (Animatable.animateTo$default(var3, var4, var5, null, null, var10005, 12, null) == var2) {
                           return var2;
                        }
                     }

                     if (DesktopWebPlayerKt.WebArtworkImage$lambda$7(outgoing$delegate) != null) {
                        DesktopWebPlayerKt.WebArtworkImage$lambda$8(outgoing$delegate, null);
                     }

                     return Unit.INSTANCE;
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
            var132 = var127;
            Object value$iv = var10001;
            var81.updateRememberedValue(value$iv);
            var10001 = (Function2)value$iv;
         }

         Function2 var75 = var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var132, var75, $composer, 0);
         if (saturated) {
            $composer.startReplaceGroup(-2019467685);
            ComposerKt.sourceInformation($composer, "549@25769L81");
            ComposerKt.sourceInformationMarkerStart($composer, 2013066167, "CC(remember):DesktopWebPlayer.kt#9igjgp");
            Composer var96 = $composer;
            boolean invalid$ivxxxx = false;
            var106/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
            Object it$ivx = var96.rememberedValue();
            int var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
            if (it$ivx == Composer.Companion.getEmpty()) {
               int var22/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebArtworkImage$filter$1 */ = 0;
               var132 = ColorFilter.Companion;
               float[] measurePolicy$iv$iv = ColorMatrix.constructor_impl$default/* $VF was: constructor-impl$default */(null, 1, null);
               float[] $composer$iv$iv = measurePolicy$iv$iv;
               Companion $changed$iv$iv = var132;
               int var26/* $VF was: $i$a$-apply-DesktopWebPlayerKt$WebArtworkImage$filter$1$1 */ = 0;
               ColorMatrix.setToSaturation_impl/* $VF was: setToSaturation-impl */($composer$iv$iv, 2.0F);
               Object value$iv = $changed$iv$iv.colorMatrix_jHG_Opc/* $VF was: colorMatrix-jHG-Opc */(measurePolicy$iv$iv);
               var96.updateRememberedValue(value$iv);
               var132 = (ColorFilter)value$iv;
            } else {
               var132 = (ColorFilter)it$ivx;
            }

            ColorFilter var89 = var132;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ColorFilter var82 = var89;
            $composer.endReplaceGroup();
            var132 = var82;
         } else {
            $composer.startReplaceGroup(-2019367896);
            $composer.endReplaceGroup();
            var132 = null;
         }

         ColorFilter filter = var132;
         Modifier var83 = modifier;
         Composer var104 = $composer;
         var106/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 14 & $dirty >> 9;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            var104, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         Modifier var117 = var83;
         MeasurePolicy var118 = measurePolicy$iv;
         Composer var119 = var104;
         int var120 = 112 & var106/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(var119, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var119, 0));
         CompositionLocalMap localMap$iv$iv = var119.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(var119, var117);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = var119;
         int $changed$iv$iv$iv = 6 | 896 & var120 << 6;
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
         int var35/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var118, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var38/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & var106/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$WebArtworkImage_u24lambda_u2412 = BoxScopeInstance.INSTANCE;
         int var42/* $VF was: $i$a$-Box-DesktopWebPlayerKt$WebArtworkImage$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 996228241, "C:DesktopWebPlayer.kt#crriy5");
         if (WebArtworkImage$lambda$4(shown$delegatex) == null) {
            $composerx.startReplaceGroup(996227775);
            ComposerKt.sourceInformation($composerx, "555@25944L75");
            BoxKt.Box(
               BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
                  $this$WebArtworkImage_u24lambda_u2412.matchParentSize(Modifier.Companion),
                  Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.06F, 0.0F, 0.0F, 0.0F, 14, null
                  ),
                  null,
                  2,
                  null
               ),
               $composerx,
               0
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(996322914);
            $composerx.endReplaceGroup();
         }

         ImageBitmap var43 = WebArtworkImage$lambda$7(outgoing$delegate);
         if (var43 == null) {
            $composerx.startReplaceGroup(996349914);
            $composerx.endReplaceGroup();
            var132 = null;
         } else {
            $composerx.startReplaceGroup(996349915);
            ComposerKt.sourceInformation($composerx, "*558@26066L235");
            ImageBitmap it = var43;
            int var45/* $VF was: $i$a$-let-DesktopWebPlayerKt$WebArtworkImage$2$1 */ = 0;
            ContentScale var46 = ContentScale.Companion.getCrop();
            Modifier $this$cache$iv = $this$WebArtworkImage_u24lambda_u2412.matchParentSize(Modifier.Companion);
            ImageKt.Image_5h_nEew/* $VF was: Image-5h-nEew */(it, null, $this$cache$iv, null, var46, 0.0F, filter, 0, $composerx, 24624, 168);
            $composerx.endReplaceGroup();
         }

         var43 = WebArtworkImage$lambda$4(shown$delegatex);
         if (var43 == null) {
            $composerx.startReplaceGroup(996628015);
            $composerx.endReplaceGroup();
            var132 = null;
         } else {
            $composerx.startReplaceGroup(996628016);
            ComposerKt.sourceInformation($composerx, "*572@26580L28,567@26345L278");
            ImageBitmap it = var43;
            int var124/* $VF was: $i$a$-let-DesktopWebPlayerKt$WebArtworkImage$2$2 */ = 0;
            ContentScale var125 = ContentScale.Companion.getCrop();
            var132 = $this$WebArtworkImage_u24lambda_u2412.matchParentSize(Modifier.Companion);
            ComposerKt.sourceInformationMarkerStart($composerx, 1571463328, "CC(remember):DesktopWebPlayer.kt#9igjgp");
            Composer var126 = $composerx;
            boolean invalid$ivxxxx = $composerx.changedInstance(alpha);
            int $i$f$cachex = 0;
            Object it$ivx = var126.rememberedValue();
            int var51/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
            if (!invalid$ivxxxx && it$ivx != Composer.Companion.getEmpty()) {
               var10001 = (Function1)it$ivx;
            } else {
               Modifier var52 = var132;
               int var53/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebArtworkImage$2$2$1 */ = 0;
               var10001 = DesktopWebPlayerKt::WebArtworkImage$lambda$12$1$0$0;
               var132 = var52;
               Object value$iv = var10001;
               var126.updateRememberedValue(value$iv);
               var10001 = (Function1)value$iv;
            }

            Function1 var55 = var10001;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            Modifier var56 = GraphicsLayerModifierKt.graphicsLayer(var132, var55);
            ImageKt.Image_5h_nEew/* $VF was: Image-5h-nEew */(it, null, var56, null, var125, 0.0F, filter, 0, $composerx, 24624, 168);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var119);
         ComposerKt.sourceInformationMarkerEnd(var104);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var139 = $composer.endRestartGroup();
      if (var139 != null) {
         var139.updateScope(DesktopWebPlayerKt::WebArtworkImage$lambda$13);
      }
   }

   @FunctionKeyMeta(key = 504099336, startOffset = 26888, endOffset = 29914)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   private static final void WebInfo_tJlDC5Y/* $VF was: WebInfo-tJlDC5Y */(
      Song song,
      boolean liked,
      boolean signedIn,
      Function0<Unit> onToggleLike,
      Function0<Unit> onOpenMenu,
      Function2<? super Composer, ? super Integer, Unit> menu,
      Function1<? super String, Unit> onOpenAlbum,
      Function2<? super String, ? super String, Unit> onOpenArtist,
      float topMargin,
      Modifier modifier,
      Composer $composer,
      int $changed,
      int var12
   ) {
      $composer = $composer.startRestartGroup(504099336);
      ComposerKt.sourceInformation(
         $composer,
         "C(WebInfo)N(song,liked,signedIn,onToggleLike,onOpenMenu,menu,onOpenAlbum,onOpenArtist,topMargin:c#ui.unit.Dp,modifier)596@27194L2718:DesktopWebPlayer.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(liked) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(signedIn) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onToggleLike) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onOpenMenu) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(menu) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onOpenAlbum) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onOpenArtist) ? 8388608 : 4194304;
      }

      if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(topMargin) ? 67108864 : 33554432;
      }

      if ((var12 & 512) != 0) {
         $dirty |= 805306368;
      } else if (($changed & 805306368) == 0) {
         $dirty |= $composer.changed(modifier) ? 536870912 : 268435456;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378, $dirty & 1)) {
         if ((var12 & 512) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(504099336, $dirty, -1, "com.music.bitchord.desktop.WebInfo (DesktopWebPlayer.kt:595)");
         }

         Modifier var14 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(modifier, 0.0F, topMargin, 0.0F, 0.0F, 13, null);
         Vertical var15 = Alignment.Companion.getCenterVertically();
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         HorizontalOrVertical var16 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         Modifier var131 = var14;
         Horizontal var132 = var16;
         Vertical verticalAlignment$iv = var15;
         Composer $composer$iv = $composer;
         short $changed$iv = 432;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var132, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         Modifier modifier$iv$iv = var131;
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
         int var37/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var40/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$WebInfo_tJlDC5Y_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var44/* $VF was: $i$a$-Row-DesktopWebPlayerKt$WebInfo$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1338281300, "C601@27375L1652,655@29600L306:DesktopWebPlayer.kt#crriy5");
         Modifier modifier$iv = RowScope.weight$default($this$WebInfo_tJlDC5Y_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer $composer$ivxx = $composerx;
         int $changed$ivxx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         Modifier modifier$iv$ivx = modifier$iv;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = $composer$ivxx;
         int $changed$iv$ivx = 112 & $changed$ivxx << 3;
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
         int var65/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var68/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         ColumnScope $this$WebInfo_tJlDC5Y_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var72/* $VF was: $i$a$-Column-DesktopWebPlayerKt$WebInfo$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -561747610, "C610@27760L34,603@27486L323,613@27902L1115:DesktopWebPlayer.kt#crriy5");
         String var10000 = song.getTitle();
         long var10001 = WebPrimary;
         long var10002 = TextUnitKt.getSp(17);
         long var10003 = TextUnitKt.getSp(22);
         FontWeight var10004 = FontWeight.Companion.getSemiBold();
         boolean var10005 = song.getAlbumId() != null;
         ComposerKt.sourceInformationMarkerStart($composerxx, -295208284, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer horizontalArrangement$iv = $composerxx;
         boolean invalid$iv = $composer.changedInstance(song) | ($dirty & 3670016) == 1048576;
         int $i$f$cache = 0;
         Object it$iv = horizontalArrangement$iv.rememberedValue();
         int var77/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10006;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10006 = it$iv;
         } else {
            boolean var78 = var10005;
            FontWeight var79 = var10004;
            long var80 = var10003;
            long var82 = var10002;
            long var84 = var10001;
            String var86 = var10000;
            int var87/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebInfo$1$1$1 */ = 0;
            Function0 var88 = DesktopWebPlayerKt::WebInfo_tJlDC5Y$lambda$0$0$0$0;
            var10000 = var86;
            var10001 = var84;
            var10002 = var82;
            var10003 = var80;
            var10004 = var79;
            var10005 = var78;
            Object value$iv = var88;
            horizontalArrangement$iv.updateRememberedValue(value$iv);
            var10006 = value$iv;
         }

         Function0 modifier$ivx = (Function0)var10006;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         WebLink_vWwED3c/* $VF was: WebLink-vWwED3c */(var10000, var10001, var10002, var10003, var10004, var10005, modifier$ivx, null, $composerxx, 28080, 128);
         Vertical var164 = Alignment.Companion.getCenterVertically();
         Composer var165 = $composerxx;
         it$iv = 384;
         var77/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var165, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Modifier modifier$ivxx = Modifier.Companion;
         Horizontal horizontalArrangement$ivx = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivxx = RowKt.rowMeasurePolicy(horizontalArrangement$ivx, var164, var165, 14 & it$iv >> 3 | 112 & it$iv >> 3);
         Modifier var169 = modifier$ivxx;
         MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
         Composer $composer$iv$ivxx = var165;
         int $changed$iv$ivxx = 112 & it$iv << 3;
         int $i$f$Layoutxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxx, 0));
         CompositionLocalMap localMap$iv$ivxx = $composer$iv$ivxx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier($composer$iv$ivxx, var169);
         Function0 factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$ivxx = $composer$iv$ivxx;
         int $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivxx << 6;
         int $i$f$ReusableComposeNodexx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$ivxx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$ivxx.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$ivxx.startReusableNode();
         if ($composer$iv$iv$ivxx.getInserting()) {
            $composer$iv$iv$ivxx.createNode(factory$iv$iv$ivxx);
         } else {
            $composer$iv$iv$ivxx.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivxx);
         int var103/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivxx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
         Composer $composer$ivxxxx = $composer$iv$iv$ivxx;
         int var106/* $VF was: $i$a$-Layout-RowKt$Row$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxxx = 6 | 112 & it$iv >> 6;
         Composer $composerxxx = $composer$ivxxxx;
         RowScope $this$WebInfo_tJlDC5Y_u24lambda_u240_u240_u241 = RowScopeInstance.INSTANCE;
         int var110/* $VF was: $i$a$-Row-DesktopWebPlayerKt$WebInfo$1$1$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, -1459532522, "C619@28171L44,614@27972L328:DesktopWebPlayer.kt#crriy5");
         var10000 = song.getArtist();
         var10001 = WebSecondary;
         var10002 = TextUnitKt.getSp(15);
         var10003 = TextUnitKt.getSp(20);
         var10004 = null;
         var10005 = false;
         ComposerKt.sourceInformationMarkerStart($composerxxx, -739812974, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer $this$cache$iv = $composerxxx;
         boolean invalid$ivx = ($dirty & 29360128) == 8388608 | $composer.changedInstance(song);
         int $i$f$cachex = 0;
         Object it$ivx = $this$cache$iv.rememberedValue();
         int var115/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var10006 = it$ivx;
         } else {
            boolean var116 = false;
            Object var117 = null;
            long var118 = var10003;
            long var120 = var10002;
            long var122 = var10001;
            String var124 = var10000;
            int var125/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebInfo$1$1$2$1 */ = 0;
            Function0 var126 = DesktopWebPlayerKt::WebInfo_tJlDC5Y$lambda$0$0$1$0$0;
            var10000 = var124;
            var10001 = var122;
            var10002 = var120;
            var10003 = var118;
            var10004 = (FontWeight)var117;
            var10005 = var116;
            Object value$iv = var126;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10006 = value$iv;
         }

         Function0 album = (Function0)var10006;
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         WebLink_vWwED3c/* $VF was: WebLink-vWwED3c */(
            var10000,
            var10001,
            var10002,
            var10003,
            var10004,
            var10005,
            album,
            $this$WebInfo_tJlDC5Y_u24lambda_u240_u240_u241.weight(Modifier.Companion, 1.0F, false),
            $composerxxx,
            3504,
            48
         );
         String albumx = song.getAlbumName();
         CharSequence var171 = albumx;
         if (var171 != null && !StringsKt.isBlank(var171)) {
            $composerxxx.startReplaceGroup(-1459132747);
            ComposerKt.sourceInformation($composerxxx, "624@28410L228,637@28928L34,631@28659L326");
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               " — ",
               null,
               WebSecondary,
               null,
               TextUnitKt.getSp(15),
               null,
               null,
               null,
               0L,
               null,
               null,
               TextUnitKt.getSp(20),
               0,
               false,
               1,
               0,
               null,
               null,
               $composerxxx,
               24966,
               24624,
               243690
            );
            var10000 = albumx;
            var10001 = WebSecondary;
            var10002 = TextUnitKt.getSp(15);
            var10003 = TextUnitKt.getSp(20);
            var10004 = null;
            var10005 = song.getAlbumId() != null;
            ComposerKt.sourceInformationMarkerStart($composerxxx, -739788760, "CC(remember):DesktopWebPlayer.kt#9igjgp");
            Composer var173 = $composerxxx;
            boolean invalid$ivxx = $composer.changedInstance(song) | ($dirty & 3670016) == 1048576;
            it$ivx = 0;
            var115/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var173.rememberedValue();
            int var183/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
            if (!invalid$ivxx && var115/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ != Composer.Companion.getEmpty()) {
               var10006 = var115/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
            } else {
               boolean var177 = var10005;
               Object var178 = null;
               long var179 = var10003;
               long var180 = var10002;
               long var181 = var10001;
               String var182 = albumx;
               int var185/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebInfo$1$1$2$2 */ = 0;
               Function0 var184 = DesktopWebPlayerKt::WebInfo_tJlDC5Y$lambda$0$0$1$1$0;
               var10000 = var182;
               var10001 = var181;
               var10002 = var180;
               var10003 = var179;
               var10004 = (FontWeight)var178;
               var10005 = var177;
               Object value$iv = var184;
               var173.updateRememberedValue(value$iv);
               var10006 = value$iv;
            }

            Function0 var172 = (Function0)var10006;
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            WebLink_vWwED3c/* $VF was: WebLink-vWwED3c */(var10000, var10001, var10002, var10003, var10004, var10005, var172, null, $composerxxx, 3504, 144);
            $composerxxx.endReplaceGroup();
         } else {
            $composerxxx.startReplaceGroup(-1458541732);
            $composerxxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd(var165);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         if (signedIn) {
            $composerx.startReplaceGroup(1339877582);
            ComposerKt.sourceInformation($composerx, "643@29064L400");
            WebCircleButton(
               liked ? BitChordIcons.INSTANCE.getStarFilled() : BitChordIcons.INSTANCE.getStar(),
               liked
                  ? DesktopStrings.INSTANCE.get("d_remove_from_favourites", "Remove from Favourites")
                  : DesktopStrings.INSTANCE.get("d_favourite", "Favourite"),
               onToggleLike,
               null,
               $composerx,
               896 & $dirty >> 3,
               8
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(1340285046);
            $composerx.endReplaceGroup();
         }

         Modifier var189 = Modifier.Companion;
         int $this$dp$ivx = 32;
         int $i$f$getDpx = 0;
         modifier$iv = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var189, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         $composer$ivxx = $composerx;
         $changed$ivxx = 6;
         $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         modifier$iv$ivx = modifier$iv;
         measurePolicy$iv$ivx = measurePolicy$ivx;
         $composer$iv$ivx = $composer$ivxx;
         $changed$iv$ivx = 112 & $changed$ivxx << 3;
         $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, modifier$iv$ivx);
         factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         $composer$iv$iv$ivx = $composer$iv$ivx;
         $changed$iv$iv$ivx = 6 | 896 & $changed$iv$ivx << 6;
         $i$f$ReusableComposeNodex = 0;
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

         $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivx);
         var65/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         $composer$ivxxx = $composer$iv$iv$ivx;
         var68/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         $changedxx = 6 | 112 & $changed$ivxx >> 6;
         $composerxx = $composer$ivxxx;
         BoxScope $this$WebInfo_tJlDC5Y_u24lambda_u240_u241 = BoxScopeInstance.INSTANCE;
         var72/* $VF was: $i$a$-Column-DesktopWebPlayerKt$WebInfo$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1019610607, "C656@29640L237,662@29890L6:DesktopWebPlayer.kt#crriy5");
         WebCircleButton(
            BitChordIcons.INSTANCE.getEllipsis(),
            DesktopStrings.INSTANCE.get("d_more", "More"),
            onOpenMenu,
            SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null),
            $composerxx,
            3072 | 896 & $dirty >> 6,
            0
         );
         menu.invoke($composerxx, 14 & $dirty >> 15);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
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

      ScopeUpdateScope var190 = $composer.endRestartGroup();
      if (var190 != null) {
         var190.updateScope(DesktopWebPlayerKt::WebInfo_tJlDC5Y$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -398966610, startOffset = 30034, endOffset = 30875)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void WebLink_vWwED3c/* $VF was: WebLink-vWwED3c */(
      String text,
      long color,
      long fontSize,
      long lineHeight,
      FontWeight fontWeight,
      boolean enabled,
      Function0<Unit> onClick,
      Modifier modifier,
      Composer $composer,
      int $changed,
      int var13
   ) {
      $composer = $composer.startRestartGroup(-398966610);
      ComposerKt.sourceInformation(
         $composer,
         "C(WebLink)N(text,color:c#ui.graphics.Color,fontSize:c#ui.unit.TextUnit,lineHeight:c#ui.unit.TextUnit,fontWeight,enabled,onClick,modifier)679@30296L39,680@30367L25,681@30397L476:DesktopWebPlayer.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(text) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(color) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(fontSize) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(lineHeight) ? 2048 : 1024;
      }

      if ((var13 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(fontWeight) ? 16384 : 8192;
      }

      if ((var13 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(enabled) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 1048576 : 524288;
      }

      if ((var13 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(modifier) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
         if ((var13 & 16) != 0) {
            fontWeight = FontWeight.Companion.getNormal();
         }

         if ((var13 & 32) != 0) {
            enabled = true;
         }

         if ((var13 & 128) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-398966610, $dirty, -1, "com.music.bitchord.desktop.WebLink (DesktopWebPlayer.kt:678)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -1154814443, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var21/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var22/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebLink$interaction$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            $this$cache$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableInteractionSource hovered$delegate = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource interaction = hovered$delegate;
         State hovered$delegatex = HoverInteractionKt.collectIsHoveredAsState(interaction, $composer, 6);
         int var25 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextDecoration var26 = WebLink_vWwED3c$lambda$1(hovered$delegatex) && enabled ? TextDecoration.Companion.getUnderline() : null;
         Modifier var27 = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
            HoverableKt.hoverable(modifier, interaction, enabled), interaction, null, enabled, null, null, onClick, 24, null
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            text,
            var27,
            color,
            null,
            fontSize,
            null,
            fontWeight,
            null,
            0L,
            var26,
            null,
            lineHeight,
            var25,
            false,
            1,
            0,
            null,
            null,
            $composer,
            14 & $dirty | 896 & $dirty << 3 | 57344 & $dirty << 6 | 3670016 & $dirty << 6,
            24960 | 112 & $dirty >> 6,
            239016
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var29 = $composer.endRestartGroup();
      if (var29 != null) {
         var29.updateScope(DesktopWebPlayerKt::WebLink_vWwED3c$lambda$2);
      }
   }

   @FunctionKeyMeta(key = 715781529, startOffset = 31204, endOffset = 36712)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void WebScrubber(
      PlaybackPosition position,
      final long durationMs,
      ClosedFloatingPointRange<Float> transitionWindow,
      MixPulse mixPulse,
      Song song,
      boolean isLoading,
      Function0<Unit> onOpenTrackInfo,
      final Function1<? super Long, Unit> onSeek,
      Modifier modifier,
      Composer $composer,
      int $changed,
      int var12
   ) {
      $composer = $composer.startRestartGroup(715781529);
      ComposerKt.sourceInformation(
         $composer,
         "C(WebScrubber)N(position,durationMs,transitionWindow,mixPulse,song,isLoading,onOpenTrackInfo,onSeek,modifier)714@31521L39,715@31589L25,716@31632L41,718@31724L124,724@31911L4799:DesktopWebPlayer.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(position) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(durationMs) ? 32 : 16;
      }

      if ((var12 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(transitionWindow) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(mixPulse) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(song) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(isLoading) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onOpenTrackInfo) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onSeek) ? 8388608 : 4194304;
      }

      if ((var12 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(modifier) ? 67108864 : 33554432;
      }

      if ($composer.shouldExecute(($dirty & 38347923) != 38347922, $dirty & 1)) {
         if ((var12 & 4) != 0) {
            transitionWindow = null;
         }

         if ((var12 & 256) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(715781529, $dirty, -1, "com.music.bitchord.desktop.WebScrubber (DesktopWebPlayer.kt:713)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, 671292192, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer scrub$delegate = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = scrub$delegate.rememberedValue();
         int var20/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var21/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebScrubber$hitHover$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            scrub$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableInteractionSource overHit$delegate = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource hitHover = overHit$delegate;
         State overHit$delegatex = HoverInteractionKt.collectIsHoveredAsState(hitHover, $composer, 6);
         ComposerKt.sourceInformationMarkerStart($composer, 671295746, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer var129 = $composer;
         it$iv = false;
         var20/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object it$ivx = var129.rememberedValue();
         int var22/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (it$ivx == Composer.Companion.getEmpty()) {
            int var23/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebScrubber$scrub$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            var129.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$ivx;
         }

         MutableState var127 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState scrub$delegatex = var127;
         invalid$iv = WebScrubber$lambda$3(scrub$delegatex) != null;
         State focus$delegate = AnimateAsStateKt.animateFloatAsState(
            !WebScrubber$lambda$1(overHit$delegatex) && !invalid$iv ? 0.0F : 1.0F,
            AnimationSpecKt.tween$default(120, 0, null, 6, null),
            0.0F,
            "webScrubFocus",
            null,
            $composer,
            3120,
            20
         );
         it$iv = ColorKt.lerp_jxsXWHM/* $VF was: lerp-jxsXWHM */(WebSecondary, WebPrimary, WebScrubber$lambda$5(focus$delegate));
         it$ivx = 14;
         var22/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Modifier var137 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            modifier, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */(it$ivx), 0.0F, 0.0F, 13, null
         );
         Composer $composer$iv = $composer;
         int $changed$iv = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var137;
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
         int var41/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var44/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$WebScrubber_u24lambda_u246 = ColumnScopeInstance.INSTANCE;
         int var48/* $VF was: $i$a$-Column-DesktopWebPlayerKt$WebScrubber$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 307049623, "C730@32127L833,725@31959L2774,787@34742L1962:DesktopWebPlayer.kt#crriy5");
         Modifier var260 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         var260 = HoverableKt.hoverable$default(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var260, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
            hitHover,
            false,
            2,
            null
         );
         Function1 var10001 = durationMs;
         ComposerKt.sourceInformationMarkerStart($composerx, 1672474276, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer var146 = $composerx;
         boolean invalid$ivx = ($dirty & 29360128) == 8388608 | ($dirty & 112) == 32;
         int $i$f$cachex = 0;
         Object it$ivxx = var146.rememberedValue();
         int var54/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         Object var10002;
         if (!invalid$ivx && it$ivxx != Composer.Companion.getEmpty()) {
            var10002 = it$ivxx;
         } else {
            Long var55 = var10001;
            Modifier var56 = var260;
            int var57/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebScrubber$1$1 */ = 0;
            PointerInputEventHandler var58 = new PointerInputEventHandler() {
               @Override
               public final Object invoke(final PointerInputScope $this$pointerInput, Continuation<? super Unit> $completion) {
                  Object var10000x = ForEachGestureKt.awaitEachGesture(
                     $this$pointerInput,
                     (Function2<? super AwaitPointerEventScope, ? super Continuation<? super Unit>, ? extends Object>)(
                        new Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object>(null) {
                           Object L$1;
                           int label;

                           // $VF: Irreducible bytecode was duplicated to produce valid code
                           @Override
                           public final Object invokeSuspend(Object $result) {
                              AwaitPointerEventScope $this$awaitEachGesture = (AwaitPointerEventScope)this.L$0;
                              Object var14 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              PointerInputChange down;
                              Iterator it;
                              switch (this.label) {
                                 case 0:
                                    ResultKt.throwOnFailure($result);
                                    Continuation var10003 = this;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.label = 1;
                                    Object var53 = TapGestureDetectorKt.awaitFirstDown$default($this$awaitEachGesture, false, null, var10003, 3, null);
                                    if (var53 == var14) {
                                       return var14;
                                    }

                                    down = (PointerInputChange)var53;
                                    down.consume();
                                    MutableState var54 = scrub$delegate;
                                    PointerInputScope var62 = $this$pointerInput;
                                    long var17/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */();
                                    int var22/* $VF was: $i$f$getX-impl */ = 0;
                                    long value$iv$iv = var17/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
                                    int $i$f$unpackFloat1 = 0;
                                    int bits$iv$iv$iv = (int)(value$iv$iv >> 32);
                                    int $i$f$floatFromBits = 0;
                                    DesktopWebPlayerKt.WebScrubber$lambda$4(
                                       var54, Boxing.boxFloat(<unrepresentable>.invoke$fraction(var62, Float.intBitsToFloat(bits$iv$iv$iv)))
                                    );
                                    Continuation var65 = this;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.L$1 = down;
                                    this.label = 2;
                                    Object var55x = AwaitPointerEventScope.awaitPointerEvent$default($this$awaitEachGesture, null, var65, 1, null);
                                    if (var55x == var14) {
                                       return var14;
                                    }

                                    PointerEvent var18 = (PointerEvent)var55x;
                                    Iterable var29 = var18.getChanges();
                                    boolean var33 = false;
                                    it = var29.iterator();
                                    break;
                                 case 1:
                                    ResultKt.throwOnFailure($result);
                                    down = (PointerInputChange)$result;
                                    down.consume();
                                    MutableState var10000x = scrub$delegate;
                                    PointerInputScope var10001x = $this$pointerInput;
                                    long var15 = down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */();
                                    boolean var6 = false;
                                    long var26 = var15;
                                    boolean var37 = false;
                                    int var10 = (int)(var26 >> 32);
                                    boolean $i$f$unpackFloat1 = false;
                                    DesktopWebPlayerKt.WebScrubber$lambda$4(
                                       var10000x, Boxing.boxFloat(<unrepresentable>.invoke$fraction(var10001x, Float.intBitsToFloat(var10)))
                                    );
                                    Continuation var10002x = this;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.L$1 = down;
                                    this.label = 2;
                                    Object var52 = AwaitPointerEventScope.awaitPointerEvent$default($this$awaitEachGesture, null, var10002x, 1, null);
                                    if (var52 == var14) {
                                       return var14;
                                    }

                                    PointerEvent var16 = (PointerEvent)var52;
                                    Iterable var27 = var16.getChanges();
                                    boolean var32 = false;
                                    it = var27.iterator();
                                    break;
                                 case 2:
                                    down = (PointerInputChange)this.L$1;
                                    ResultKt.throwOnFailure($result);
                                    PointerEvent event = (PointerEvent)$result;
                                    Iterable $this$firstOrNull$iv = event.getChanges();
                                    boolean var8 = false;
                                    it = $this$firstOrNull$iv.iterator();
                                    break;
                                 default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              label73:
                              while (true) {
                                 while (true) {
                                    if (it.hasNext()) {
                                       Object element$iv = it.next();
                                       PointerInputChange it = (PointerInputChange)element$iv;
                                       int var49/* $VF was: $i$a$-firstOrNull-DesktopWebPlayerKt$WebScrubber$1$1$1$1$change$1 */ = 0;
                                       if (!PointerId.equals_impl0/* $VF was: equals-impl0 */(
                                          it.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */(), down.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */()
                                       )) {
                                          continue;
                                       }

                                       PointerInputChange var58x = (PointerInputChange)element$iv;
                                       if ((PointerInputChange)element$iv == null) {
                                          break label73;
                                       }

                                       PointerInputChange var20 = var58x;
                                       if (!var20.getPressed()) {
                                          break label73;
                                       }

                                       var20.consume();
                                       MutableState var59 = scrub$delegate;
                                       PointerInputScope var64 = $this$pointerInput;
                                       long var24 = var20.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */();
                                       boolean var35 = false;
                                       long var40 = var24;
                                       boolean var48 = false;
                                       var49/* $VF was: $i$a$-firstOrNull-DesktopWebPlayerKt$WebScrubber$1$1$1$1$change$1 */ = (int)(var40 >> 32);
                                       boolean var51 = false;
                                       DesktopWebPlayerKt.WebScrubber$lambda$4(
                                          var59,
                                          Boxing.boxFloat(
                                             <unrepresentable>.invoke$fraction(
                                                var64,
                                                Float.intBitsToFloat(var49/* $VF was: $i$a$-firstOrNull-DesktopWebPlayerKt$WebScrubber$1$1$1$1$change$1 */)
                                             )
                                          )
                                       );
                                       break;
                                    }

                                    PointerInputChange var56x = (PointerInputChange)null;
                                    if ((PointerInputChange)null == null) {
                                       break label73;
                                    }

                                    PointerInputChange change = var56x;
                                    if (!change.getPressed()) {
                                       break label73;
                                    }

                                    change.consume();
                                    MutableState var57 = scrub$delegate;
                                    PointerInputScope var63 = $this$pointerInput;
                                    long var23/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = change.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */();
                                    int var34/* $VF was: $i$f$getX-impl */ = 0;
                                    long value$iv$iv = var23/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
                                    int $i$f$unpackFloat1 = 0;
                                    int bits$iv$iv$iv = (int)(value$iv$iv >> 32);
                                    int $i$f$floatFromBits = 0;
                                    DesktopWebPlayerKt.WebScrubber$lambda$4(
                                       var57, Boxing.boxFloat(<unrepresentable>.invoke$fraction(var63, Float.intBitsToFloat(bits$iv$iv$iv)))
                                    );
                                    break;
                                 }

                                 Continuation var66 = this;
                                 this.L$0 = $this$awaitEachGesture;
                                 this.L$1 = down;
                                 this.label = 2;
                                 Object var60 = AwaitPointerEventScope.awaitPointerEvent$default($this$awaitEachGesture, null, var66, 1, null);
                                 if (var60 == var14) {
                                    return var14;
                                 }

                                 PointerEvent event = (PointerEvent)var60;
                                 Iterable $this$firstOrNull$iv = event.getChanges();
                                 int $i$f$firstOrNull = 0;
                                 it = $this$firstOrNull$iv.iterator();
                              }

                              Float var61 = DesktopWebPlayerKt.WebScrubber$lambda$3(scrub$delegate);
                              if (var61 != null) {
                                 Float var21 = var61;
                                 Function1 var25 = onSeek;
                                 long var31 = durationMs;
                                 float it = var21.floatValue();
                                 int var44/* $VF was: $i$a$-let-DesktopWebPlayerKt$WebScrubber$1$1$1$1$1 */ = 0;
                                 var25.invoke(Boxing.boxLong((long)(it * (float)var31)));
                              }

                              DesktopWebPlayerKt.WebScrubber$lambda$4(scrub$delegate, null);
                              return Unit.INSTANCE;
                           }

                           @Override
                           public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                              Function2 var3 = new <anonymous constructor>($completionx);
                              var3.L$0 = value;
                              return (Continuation<Unit>)var3;
                           }

                           public final Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> p2) {
                              return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                           }
                        }
                     ),
                     $completion
                  );
                  return var10000x == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000x : Unit.INSTANCE;
               }

               private static final float invoke$fraction(PointerInputScope $this_pointerInput, float x) {
                  long var2/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = $this_pointerInput.getSize_YbymL2g/* $VF was: getSize-YbymL2g */();
                  int var4/* $VF was: $i$f$getWidth-impl */ = 0;
                  long value$iv$iv = var2/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
                  int $i$f$unpackInt1 = 0;
                  return RangesKt.coerceIn(x / RangesKt.coerceAtLeast((int)(value$iv$iv >> 32), 1.0F), 0.0F, 1.0F);
               }
            };
            var260 = var56;
            var10001 = var55;
            Object value$iv = var58;
            var146.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         PointerInputEventHandler var142 = (PointerInputEventHandler)var10002;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Modifier var143 = SuspendingPointerInputFilterKt.pointerInput(var260, var10001, var142);
         Alignment var147 = Alignment.Companion.getCenter();
         Composer var152 = $composerx;
         it$ivxx = 48;
         var54/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var152, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         invalid$ivx = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(var147, invalid$ivx);
         Modifier var160 = var143;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = var152;
         int $changed$iv$ivx = 112 & it$ivxx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, var160);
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
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var75/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & it$ivxx >> 6;
         Composer $composerxx = $composer$ivxx;
         BoxScope $this$WebScrubber_u24lambda_u246_u241 = BoxScopeInstance.INSTANCE;
         int var79/* $VF was: $i$a$-Box-DesktopWebPlayerKt$WebScrubber$1$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 958567918, "C749@33035L1688:DesktopWebPlayer.kt#crriy5");
         var260 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$ivx = 4;
         int $i$f$getDpx = 0;
         float var182 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
         $i$f$getDpx = 4;
         int $i$f$getDpxx = 0;
         float var186 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
         float other$iv = WebScrubber$lambda$5(focus$delegate);
         int var83/* $VF was: $i$f$times-u2uoSUM */ = 0;
         float var187 = Dp.constructor_impl/* $VF was: constructor-impl */(var186 * other$iv);
         $i$f$getDpxx = 0;
         Modifier var183 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            ClipKt.clip(
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var260, Dp.constructor_impl/* $VF was: constructor-impl */(var182 + var187)),
               RoundedCornerShapeKt.RoundedCornerShape(50)
            ),
            WebQuaternary,
            null,
            2,
            null
         );
         Composer var200 = $composerxx;
         Object it$ivxxx = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            var200, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = (boolean)0;
         MeasurePolicy measurePolicy$ivxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         Modifier var87 = var183;
         Object value$iv = measurePolicy$ivxx;
         Composer modifier$iv = var200;
         int value$ivx = 112 & it$ivxxx << 3;
         int $i$f$Layoutxx = 0;
         ComposerKt.sourceInformationMarkerStart(modifier$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(modifier$iv, 0));
         CompositionLocalMap localMap$iv$ivxx = modifier$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier(modifier$iv, var87);
         Function0 it$ivxxxx = ComposeUiNode.Companion.getConstructor();
         Composer var96 = modifier$iv;
         int var97/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebScrubber$1$3$3 */ = 6 | 896 & value$ivx << 6;
         int $i$f$ReusableComposeNodexx = 0;
         ComposerKt.sourceInformationMarkerStart(var96, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!(var96.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         var96.startReusableNode();
         if (var96.getInserting()) {
            var96.createNode(it$ivxxxx);
         } else {
            var96.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */(var96);
         int var100/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, (MeasurePolicy)value$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         int $this$Layout_u24lambda_u240$iv$ivxxx = 14 & var97/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebScrubber$1$3$3 */ >> 6;
         Composer $composer$ivxxx = var96;
         int var103/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $composer$ivxxxx = 6 | 112 & it$ivxxx >> 6;
         Composer var105 = $composer$ivxxx;
         BoxScope $this$WebScrubber_u24lambda_u246_u241_u240 = BoxScopeInstance.INSTANCE;
         int var107/* $VF was: $i$a$-Box-DesktopWebPlayerKt$WebScrubber$1$2$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(var105, 530526103, "C764@33862L646,764@33815L693,779@34525L184:DesktopWebPlayer.kt#crriy5");
         Float var263 = WebScrubber$lambda$3(scrub$delegatex);
         float base = RangesKt.coerceIn(var263 != null ? var263 : (durationMs > 0L ? (float)position.getPositionMs() / (float)durationMs : 0.0F), 0.0F, 1.0F);
         float fill = base + (1.0F - base) * mixPulse.getCover();
         BoxWithConstraintsKt.BoxWithConstraints(
            $this$WebScrubber_u24lambda_u246_u241_u240.matchParentSize(Modifier.Companion),
            null,
            false,
            ComposableLambdaKt.rememberComposableLambda(838721089, true, DesktopWebPlayerKt::WebScrubber$lambda$6$1$0$0, var105, 54),
            var105,
            3072,
            6
         );
         BoxKt.Box(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               SizeKt.fillMaxWidth(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0F, 1, null), fill), (long)it$iv, null, 2, null
            ),
            var105,
            0
         );
         ComposerKt.sourceInformationMarkerEnd(var105);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         var96.endNode();
         ComposerKt.sourceInformationMarkerEnd(var96);
         ComposerKt.sourceInformationMarkerEnd(modifier$iv);
         ComposerKt.sourceInformationMarkerEnd(var200);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var152);
         var260 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         $this$dp$iv = 2;
         $i$f$getDp = 0;
         Modifier var145 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var260, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 0.0F, 13, null
         );
         Composer var153 = $composerx;
         it$ivxx = 6;
         var54/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var153, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
         invalid$ivx = false;
         measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, invalid$ivx);
         var160 = var145;
         measurePolicy$iv$ivx = measurePolicy$ivx;
         $composer$iv$ivx = var153;
         $changed$iv$ivx = 112 & it$ivxx << 3;
         $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, var160);
         factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         $composer$iv$iv$ivx = $composer$iv$ivx;
         $changed$iv$iv$ivx = 6 | 896 & $changed$iv$ivx << 6;
         $i$f$ReusableComposeNodex = 0;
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

         $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivx);
         var72/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         $composer$ivxx = $composer$iv$iv$ivx;
         var75/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         $changedxx = 6 | 112 & it$ivxx >> 6;
         $composerxx = $composer$ivxx;
         $this$WebScrubber_u24lambda_u246_u241 = BoxScopeInstance.INSTANCE;
         var79/* $VF was: $i$a$-Box-DesktopWebPlayerKt$WebScrubber$1$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, 712870652, "C795@35159L31,791@34972L870,819@36145L26,813@35855L331,830@36648L31,823@36343L351:DesktopWebPlayer.kt#crriy5"
         );
         Float var265 = WebScrubber$lambda$3(scrub$delegatex);
         float shown = RangesKt.coerceIn(var265 != null ? var265 : (durationMs > 0L ? (float)position.getPositionMs() / (float)durationMs : 0.0F), 0.0F, 1.0F);
         var260 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         ComposerKt.sourceInformationMarkerStart($composerxx, -392636699, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer var189 = $composerxx;
         propagateMinConstraints$iv = ($dirty & 7168) == 2048;
         var83/* $VF was: $i$f$times-u2uoSUM */ = 0;
         it$ivxxx = var189.rememberedValue();
         $i$f$Box = 0;
         if (!propagateMinConstraints$iv && it$ivxxx != Composer.Companion.getEmpty()) {
            var10001 = (Function1)it$ivxxx;
         } else {
            Modifier var210 = var260;
            int var213/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebScrubber$1$3$1 */ = 0;
            var10001 = DesktopWebPlayerKt::WebScrubber$lambda$6$2$0$0;
            var260 = var210;
            value$iv = var10001;
            var189.updateRememberedValue(value$iv);
            var10001 = (Function1)value$iv;
         }

         Function1 var220 = var10001;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         Modifier var221 = GraphicsLayerModifierKt.graphicsLayer(var260, var220);
         Horizontal var190 = Arrangement.INSTANCE.getSpaceBetween();
         Composer var202 = $composerxx;
         it$ivxxx = 48;
         $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            var202, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$ivxxx = RowKt.rowMeasurePolicy(var190, verticalAlignment$iv, var202, 14 & it$ivxxx >> 3 | 112 & it$ivxxx >> 3);
         value$iv = var221;
         MeasurePolicy var224 = measurePolicy$ivxxx;
         Composer var227 = var202;
         compositeKeyHash$iv$ivxx = 112 & it$ivxxx << 3;
         int $i$f$Layoutxxx = 0;
         ComposerKt.sourceInformationMarkerStart(var227, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$ivxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var227, 0));
         CompositionLocalMap localMap$iv$ivxxx = var227.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxxx = ComposedModifierKt.materializeModifier(var227, (Modifier)value$iv);
         Function0 var239 = ComposeUiNode.Companion.getConstructor();
         Composer var241 = var227;
         int var243 = 6 | 896 & compositeKeyHash$iv$ivxx << 6;
         var100/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(var241, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!(var241.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         var241.startReusableNode();
         if (var241.getInserting()) {
            var241.createNode(var239);
         } else {
            var241.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxxxx = Updater.constructor_impl/* $VF was: constructor-impl */(var241);
         int var246/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxx, var224, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxx, localMap$iv$ivxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxx, compositeKeyHash$iv$ivxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
         );
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxx, materialized$iv$ivxxx, ComposeUiNode.Companion.getSetModifier());
         var103/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 14 & var243 >> 6;
         Composer $composer$ivxxxxx = var241;
         int var249/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int var250 = 6 | 112 & it$ivxxx >> 6;
         Composer var251 = $composer$ivxxxxx;
         RowScope $this$WebScrubber_u24lambda_u246_u242_u241 = RowScopeInstance.INSTANCE;
         int var253/* $VF was: $i$a$-Row-DesktopWebPlayerKt$WebScrubber$1$3$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart(var251, -893161145, "C798@35290L254,805@35561L267:DesktopWebPlayer.kt#crriy5");
         String var110 = webTime((long)(shown * (float)durationMs));
         long var111 = WebTertiary;
         long var113 = TextUnitKt.getSp(11);
         long var115 = TextUnitKt.getSp(14);
         FontWeight var117 = FontWeight.Companion.getMedium();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var110, null, var111, null, var113, null, var117, null, 0L, null, null, var115, 0, false, 0, 0, null, null, var251, 1597824, 48, 260010
         );
         var110 = "-" + webTime((long)((1.0F - shown) * (float)durationMs));
         var111 = WebTertiary;
         var113 = TextUnitKt.getSp(11);
         var115 = TextUnitKt.getSp(14);
         var117 = FontWeight.Companion.getMedium();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var110, null, var111, null, var113, null, var117, null, 0L, null, null, var115, 0, false, 0, 0, null, null, var251, 1597824, 48, 260010
         );
         ComposerKt.sourceInformationMarkerEnd(var251);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxx);
         var241.endNode();
         ComposerKt.sourceInformationMarkerEnd(var241);
         ComposerKt.sourceInformationMarkerEnd(var227);
         ComposerKt.sourceInformationMarkerEnd(var202);
         String var222 = DesktopStrings.INSTANCE.get("d_mixing", "Mixing");
         long var118 = WebSecondary;
         long var120 = TextUnitKt.getSp(11);
         long var122 = TextUnitKt.getSp(14);
         FontWeight var218 = FontWeight.Companion.getMedium();
         var260 = $this$WebScrubber_u24lambda_u246_u241.align(Modifier.Companion, Alignment.Companion.getCenter());
         ComposerKt.sourceInformationMarkerStart($composerxx, -392605152, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer var230 = $composerxx;
         boolean invalid$ivxx = ($dirty & 7168) == 2048;
         int $i$f$cachexx = 0;
         Object it$ivxxxxx = var230.rememberedValue();
         int var238/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (!invalid$ivxx && it$ivxxxxx != Composer.Companion.getEmpty()) {
            var10001 = (Function1)it$ivxxxxx;
         } else {
            Modifier var211 = var260;
            var97/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebScrubber$1$3$3 */ = 0;
            var10001 = DesktopWebPlayerKt::WebScrubber$lambda$6$2$2$0;
            var260 = var211;
            Object value$ivxx = var10001;
            var230.updateRememberedValue(value$ivxx);
            var10001 = (Function1)value$ivxx;
         }

         Function1 var228 = var10001;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         Modifier var225 = GraphicsLayerModifierKt.graphicsLayer(var260, var228);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var222, var225, var118, null, var120, null, var218, null, 0L, null, null, var122, 0, false, 0, 0, null, null, $composerxx, 1597824, 48, 260008
         );
         var260 = $this$WebScrubber_u24lambda_u246_u241.align(Modifier.Companion, Alignment.Companion.getCenter());
         $i$f$getDpx = 8;
         propagateMinConstraints$iv = (boolean)0;
         var260 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var260, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx), 0.0F, 2, null
         );
         ComposerKt.sourceInformationMarkerStart($composerxx, -392589051, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer var199 = $composerxx;
         boolean invalid$ivxxx = ($dirty & 7168) == 2048;
         it$ivxxx = 0;
         $i$f$Box = (int)var199.rememberedValue();
         int var215/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         if (!invalid$ivxxx && $i$f$Box != Composer.Companion.getEmpty()) {
            var10001 = $i$f$Box;
         } else {
            Modifier var212 = var260;
            int var219/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebScrubber$1$3$4 */ = 0;
            var10001 = DesktopWebPlayerKt::WebScrubber$lambda$6$2$3$0;
            var260 = var212;
            Object value$ivxx = var10001;
            var199.updateRememberedValue(value$ivxx);
            var10001 = (Function1)value$ivxx;
         }

         Function1 var192 = var10001;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         Modifier var223 = GraphicsLayerModifierKt.graphicsLayer(var260, var192);
         PlayerControlsKt.PlaybackQualityLabel(
            song, isLoading, var223, onOpenTrackInfo, $composerxx, 14 & $dirty >> 12 | 112 & $dirty >> 12 | 7168 & $dirty >> 9, 0
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var153);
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

      ScopeUpdateScope var270 = $composer.endRestartGroup();
      if (var270 != null) {
         var270.updateScope(DesktopWebPlayerKt::WebScrubber$lambda$7);
      }
   }

   @FunctionKeyMeta(key = -1300874274, startOffset = 36948, endOffset = 39614)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void WebTransport_Kp3ePZc/* $VF was: WebTransport-Kp3ePZc */(
      boolean isPlaying,
      boolean isLoading,
      boolean previousEnabled,
      boolean nextEnabled,
      boolean shuffleEnabled,
      DesktopRepeatMode repeatMode,
      Function0<Unit> onPlayPause,
      Function0<Unit> onPrevious,
      Function0<Unit> onNext,
      Function0<Unit> onToggleShuffle,
      Function0<Unit> onCycleRepeat,
      float topMargin,
      Modifier modifier,
      Composer $composer,
      int $changed,
      int $changed1,
      int var16
   ) {
      $composer = $composer.startRestartGroup(-1300874274);
      ComposerKt.sourceInformation(
         $composer,
         "C(WebTransport)N(isPlaying,isLoading,previousEnabled,nextEnabled,shuffleEnabled,repeatMode,onPlayPause,onPrevious,onNext,onToggleShuffle,onCycleRepeat,topMargin:c#ui.unit.Dp,modifier)857@37341L2271:DesktopWebPlayer.kt#crriy5"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(isPlaying) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(isLoading) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(previousEnabled) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(nextEnabled) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(shuffleEnabled) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(repeatMode.ordinal()) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onPlayPause) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onPrevious) ? 8388608 : 4194304;
      }

      if (($changed & 100663296) == 0) {
         $dirty |= $composer.changedInstance(onNext) ? 67108864 : 33554432;
      }

      if (($changed & 805306368) == 0) {
         $dirty |= $composer.changedInstance(onToggleShuffle) ? 536870912 : 268435456;
      }

      if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changedInstance(onCycleRepeat) ? 4 : 2;
      }

      if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changed(topMargin) ? 32 : 16;
      }

      if ((var16 & 4096) != 0) {
         $dirty1 |= 384;
      } else if (($changed1 & 384) == 0) {
         $dirty1 |= $composer.changed(modifier) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 147) != 146, $dirty & 1)) {
         if ((var16 & 4096) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1300874274, $dirty, $dirty1, "com.music.bitchord.desktop.WebTransport (DesktopWebPlayer.kt:856)");
         }

         Modifier var10000 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(modifier, 0.0F, topMargin, 0.0F, 0.0F, 13, null);
         int $this$dp$iv = 315;
         int $i$f$getDp = 0;
         var10000 = SizeKt.fillMaxWidth$default(
            SizeKt.widthIn_VpY3zN4$default/* $VF was: widthIn-VpY3zN4$default */(
               var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 1, null
            ),
            0.0F,
            1,
            null
         );
         $this$dp$iv = 52;
         $i$f$getDp = 0;
         Modifier var51 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         Horizontal var53 = Arrangement.INSTANCE.getSpaceBetween();
         Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         short $changed$iv = 432;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var53, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         Modifier modifier$iv$iv = var51;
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
         int var39/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var42/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$WebTransport_Kp3ePZc_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var46/* $VF was: $i$a$-Row-DesktopWebPlayerKt$WebTransport$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, 74922369, "C866@37622L342,875@37973L321,885@38378L484,898@38871L301,907@39181L425:DesktopWebPlayer.kt#crriy5"
         );
         ImageVector var73 = BitChordIcons.INSTANCE.getTransportShuffle();
         int $this$dp$ivx = 36;
         int $i$f$getDpx = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
         $this$dp$ivx = 30;
         $i$f$getDpx = 0;
         WebTransportButton_LFFoFBE/* $VF was: WebTransportButton-LFFoFBE */(
            var73,
            var10001,
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx),
            shuffleEnabled ? WebPrimary : WebTertiary,
            DesktopStrings.INSTANCE.get("shuffle", "Shuffle"),
            true,
            onToggleShuffle,
            $composerx,
            197040 | 3670016 & $dirty >> 9
         );
         ImageVector var74 = BitChordIcons.INSTANCE.getTransportPrevious();
         $this$dp$ivx = 48;
         $i$f$getDpx = 0;
         var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
         $this$dp$ivx = 40;
         $i$f$getDpx = 0;
         WebTransportButton_LFFoFBE/* $VF was: WebTransportButton-LFFoFBE */(
            var74,
            var10001,
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx),
            WebPrimary,
            DesktopStrings.INSTANCE.get("widget_previous", "Previous"),
            previousEnabled,
            onPrevious,
            $composerx,
            3504 | 458752 & $dirty << 9 | 3670016 & $dirty >> 3
         );
         ImageVector var75 = !isPlaying && !isLoading ? BitChordIcons.INSTANCE.getTransportPlay() : BitChordIcons.INSTANCE.getTransportPause();
         $this$dp$ivx = 56;
         $i$f$getDpx = 0;
         var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
         $this$dp$ivx = 48;
         $i$f$getDpx = 0;
         WebTransportButton_LFFoFBE/* $VF was: WebTransportButton-LFFoFBE */(
            var75,
            var10001,
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx),
            WebPrimary,
            !isPlaying && !isLoading ? DesktopStrings.INSTANCE.get("play", "Play") : DesktopStrings.INSTANCE.get("pause", "Pause"),
            true,
            onPlayPause,
            $composerx,
            200112 | 3670016 & $dirty
         );
         ImageVector var76 = BitChordIcons.INSTANCE.getTransportNext();
         $this$dp$ivx = 48;
         $i$f$getDpx = 0;
         var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
         $this$dp$ivx = 40;
         $i$f$getDpx = 0;
         WebTransportButton_LFFoFBE/* $VF was: WebTransportButton-LFFoFBE */(
            var76,
            var10001,
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx),
            WebPrimary,
            DesktopStrings.INSTANCE.get("widget_next", "Next"),
            nextEnabled,
            onNext,
            $composerx,
            3504 | 458752 & $dirty << 6 | 3670016 & $dirty >> 6
         );
         ImageVector var77 = repeatMode == DesktopRepeatMode.ONE ? BitChordIcons.INSTANCE.getTransportRepeatOne() : BitChordIcons.INSTANCE.getTransportRepeat();
         $this$dp$ivx = 36;
         $i$f$getDpx = 0;
         var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
         $this$dp$ivx = 30;
         $i$f$getDpx = 0;
         WebTransportButton_LFFoFBE/* $VF was: WebTransportButton-LFFoFBE */(
            var77,
            var10001,
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx),
            repeatMode != DesktopRepeatMode.OFF ? WebPrimary : WebTertiary,
            repeatMode.menuLabel(),
            true,
            onCycleRepeat,
            $composerx,
            197040 | 3670016 & $dirty1 << 18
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

      ScopeUpdateScope var78 = $composer.endRestartGroup();
      if (var78 != null) {
         var78.updateScope(DesktopWebPlayerKt::WebTransport_Kp3ePZc$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -693840573, startOffset = 39718, endOffset = 40942)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void WebTransportButton_LFFoFBE/* $VF was: WebTransportButton-LFFoFBE */(
      ImageVector icon,
      float size,
      float iconSize,
      long tint,
      String contentDescription,
      boolean enabled,
      Function0<Unit> onClick,
      Composer $composer,
      int $changed
   ) {
      $composer = $composer.startRestartGroup(-693840573);
      ComposerKt.sourceInformation(
         $composer,
         "C(WebTransportButton)N(icon,size:c#ui.unit.Dp,iconSize:c#ui.unit.Dp,tint:c#ui.graphics.Color,contentDescription,enabled,onClick)930@39920L39,931@39991L25,932@40050L25,933@40090L144,938@40252L128,948@40517L127,943@40385L555:DesktopWebPlayer.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(icon) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(size) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(iconSize) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(tint) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(contentDescription) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(enabled) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 1048576 : 524288;
      }

      if ($composer.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-693840573, $dirty, -1, "com.music.bitchord.desktop.WebTransportButton (DesktopWebPlayer.kt:929)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -1060853270, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer isPressed$delegate = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = isPressed$delegate.rememberedValue();
         int var17/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var18/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebTransportButton$interaction$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            isPressed$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableInteractionSource hovered$delegate = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource interaction = hovered$delegate;
         State hovered$delegatex = HoverInteractionKt.collectIsHoveredAsState(interaction, $composer, 6);
         State isPressed$delegatex = PressInteractionKt.collectIsPressedAsState(interaction, $composer, 6);
         State bg$delegate = SingleValueAnimationKt.animateColorAsState_euL9pac/* $VF was: animateColorAsState-euL9pac */(
            WebTransportButton_LFFoFBE$lambda$1(hovered$delegatex) && enabled
               ? WebQuinary
               : Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */(),
            AnimationSpecKt.tween$default(100, 0, null, 6, null),
            "transportBg",
            null,
            $composer,
            432,
            8
         );
         State scale$delegate = AnimateAsStateKt.animateFloatAsState(
            WebTransportButton_LFFoFBE$lambda$2(isPressed$delegatex) && enabled ? 0.9F : 1.0F,
            AnimationSpecKt.tween$default(100, 0, null, 6, null),
            0.0F,
            "transportScale",
            null,
            $composer,
            3120,
            20
         );
         Modifier var63 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            ClipKt.clip(SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, size), RoundedCornerShapeKt.getCircleShape()),
            WebTransportButton_LFFoFBE$lambda$3(bg$delegate),
            null,
            2,
            null
         );
         ComposerKt.sourceInformationMarkerStart($composer, -1060834078, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer var53 = $composer;
         boolean invalid$ivx = $composer.changed(scale$delegate) | ($dirty & 458752) == 131072;
         int $i$f$cachex = 0;
         Object it$ivx = var53.rememberedValue();
         int var21/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var65;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var65 = (Function1)it$ivx;
         } else {
            Modifier var45 = var63;
            int var22/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebTransportButton$1 */ = 0;
            var65 = DesktopWebPlayerKt::WebTransportButton_LFFoFBE$lambda$5$0;
            var63 = var45;
            Object value$iv = var65;
            var53.updateRememberedValue(value$iv);
            var65 = (Function1)value$iv;
         }

         it$iv = var65;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var52 = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
            HoverableKt.hoverable(GraphicsLayerModifierKt.graphicsLayer(var63, (Function1<? super GraphicsLayerScope, Unit>)it$iv), interaction, enabled),
            interaction,
            null,
            enabled,
            null,
            null,
            onClick,
            24,
            null
         );
         Alignment var54 = Alignment.Companion.getCenter();
         Composer var58 = $composer;
         it$ivx = 48;
         var21/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var58, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         invalid$ivx = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var54, invalid$ivx);
         Modifier var62 = var52;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var58;
         int $changed$iv$iv = 112 & it$ivx << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var62);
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
         BoxScope $this$WebTransportButton_LFFoFBE_u24lambda_u246 = BoxScopeInstance.INSTANCE;
         int var43/* $VF was: $i$a$-Box-DesktopWebPlayerKt$WebTransportButton$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 456544951, "C957@40855L79:DesktopWebPlayer.kt#crriy5");
         Modifier var44 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, iconSize);
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(icon, contentDescription, var44, tint, $composerx, 14 & $dirty | 112 & $dirty >> 9 | 7168 & $dirty, 0);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var58);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var64 = $composer.endRestartGroup();
      if (var64 != null) {
         var64.updateScope(DesktopWebPlayerKt::WebTransportButton_LFFoFBE$lambda$7);
      }
   }

   @FunctionKeyMeta(key = -1031610735, startOffset = 41061, endOffset = 42038)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void WebCornerButton_osbwsH8/* $VF was: WebCornerButton-osbwsH8 */(
      ImageVector icon,
      String contentDescription,
      float iconSize,
      Function0<Unit> onClick,
      Modifier modifier,
      boolean pressed,
      Composer $composer,
      int $changed,
      int var8
   ) {
      $composer = $composer.startRestartGroup(-1031610735);
      ComposerKt.sourceInformation(
         $composer,
         "C(WebCornerButton)N(icon,contentDescription,iconSize:c#ui.unit.Dp,onClick,modifier,pressed)971@41272L39,972@41343L25,973@41383L130,978@41530L138,983@41673L363:DesktopWebPlayer.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(icon) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(contentDescription) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(iconSize) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if ((var8 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(modifier) ? 16384 : 8192;
      }

      if ((var8 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(pressed) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         if ((var8 & 16) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var8 & 32) != 0) {
            pressed = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1031610735, $dirty, -1, "com.music.bitchord.desktop.WebCornerButton (DesktopWebPlayer.kt:970)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, 759535832, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer bg$delegate = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = bg$delegate.rememberedValue();
         int var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var17/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebCornerButton$interaction$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            bg$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableInteractionSource hovered$delegate = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource interaction = hovered$delegate;
         State hovered$delegatex = HoverInteractionKt.collectIsHoveredAsState(interaction, $composer, 6);
         State bg$delegatex = SingleValueAnimationKt.animateColorAsState_euL9pac/* $VF was: animateColorAsState-euL9pac */(
            WebCornerButton_osbwsH8$lambda$1(hovered$delegatex) ? WebQuinary : Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */(),
            AnimationSpecKt.tween$default(100, 0, null, 6, null),
            "cornerBg",
            null,
            $composer,
            432,
            8
         );
         State tint$delegate = SingleValueAnimationKt.animateColorAsState_euL9pac/* $VF was: animateColorAsState-euL9pac */(
            !WebCornerButton_osbwsH8$lambda$1(hovered$delegatex) && !pressed ? WebSecondary : WebPrimary,
            AnimationSpecKt.tween$default(100, 0, null, 6, null),
            "cornerTint",
            null,
            $composer,
            432,
            8
         );
         $i$f$cache = 32;
         it$iv = 0;
         Modifier var50 = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
            HoverableKt.hoverable$default(
               BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
                  ClipKt.clip(
                     SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(modifier, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$cache)),
                     RoundedCornerShapeKt.getCircleShape()
                  ),
                  WebCornerButton_osbwsH8$lambda$2(bg$delegatex),
                  null,
                  2,
                  null
               ),
               interaction,
               false,
               2,
               null
            ),
            interaction,
            null,
            false,
            null,
            null,
            onClick,
            28,
            null
         );
         it$iv = Alignment.Companion.getCenter();
         Composer var55 = $composer;
         byte $changed$iv = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            var55, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)it$iv, propagateMinConstraints$iv);
         Modifier modifier$iv$iv = var50;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var55;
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
         int var34/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var37/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$WebCornerButton_osbwsH8_u24lambda_u244 = BoxScopeInstance.INSTANCE;
         int var41/* $VF was: $i$a$-Box-DesktopWebPlayerKt$WebCornerButton$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 457856861, "C992@41951L79:DesktopWebPlayer.kt#crriy5");
         long var42 = WebCornerButton_osbwsH8$lambda$3(tint$delegate);
         Modifier var44 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, iconSize);
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(icon, contentDescription, var44, var42, $composerx, 14 & $dirty | 112 & $dirty, 0);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var55);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var56 = $composer.endRestartGroup();
      if (var56 != null) {
         var56.updateScope(DesktopWebPlayerKt::WebCornerButton_osbwsH8$lambda$5);
      }
   }

   @FunctionKeyMeta(key = -265893522, startOffset = 42207, endOffset = 42879)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void WebCircleButton(
      ImageVector icon, String contentDescription, Function0<Unit> onClick, Modifier modifier, Composer $composer, int $changed, int var6
   ) {
      $composer = $composer.startRestartGroup(-265893522);
      ComposerKt.sourceInformation(
         $composer, "C(WebCircleButton)N(icon,contentDescription,onClick,modifier)1007@42370L39,1008@42441L25,1009@42471L406:DesktopWebPlayer.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(icon) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(contentDescription) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
      }

      if ((var6 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(modifier) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if ((var6 & 8) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-265893522, $dirty, -1, "com.music.bitchord.desktop.WebCircleButton (DesktopWebPlayer.kt:1006)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -2120598923, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer modifier$iv = $composer;
         boolean invalid$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv = modifier$iv.rememberedValue();
         int var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var15/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebCircleButton$interaction$1 */ = 0;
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
         int $this$dp$iv = 32;
         invalid$iv = (boolean)0;
         Modifier var46 = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
            HoverableKt.hoverable$default(
               BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
                  ClipKt.clip(
                     SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(modifier, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
                     RoundedCornerShapeKt.getCircleShape()
                  ),
                  WebCircleButton$lambda$1(hovered$delegatex) ? WebQuaternary : WebQuinary,
                  null,
                  2,
                  null
               ),
               interaction,
               false,
               2,
               null
            ),
            interaction,
            null,
            false,
            null,
            null,
            onClick,
            28,
            null
         );
         Alignment var48 = Alignment.Companion.getCenter();
         it$iv = $composer;
         byte var51 = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            (Composer)it$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var48, propagateMinConstraints$iv);
         Modifier modifier$iv$iv = var46;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = (Composer)it$iv;
         int $changed$iv$iv = 112 & var51 << 3;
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
         int var30/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var33/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & var51 >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$WebCircleButton_u24lambda_u242 = BoxScopeInstance.INSTANCE;
         int var37/* $VF was: $i$a$-Box-DesktopWebPlayerKt$WebCircleButton$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -706499191, "C1018@42789L82:DesktopWebPlayer.kt#crriy5");
         long var38 = WebPrimary;
         Modifier var54 = Modifier.Companion;
         int $this$dp$ivx = 18;
         int $i$f$getDp = 0;
         Modifier var42 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var54, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(icon, contentDescription, var42, var38, $composerx, 3456 | 14 & $dirty | 112 & $dirty, 0);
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

      ScopeUpdateScope var55 = $composer.endRestartGroup();
      if (var55 != null) {
         var55.updateScope(DesktopWebPlayerKt::WebCircleButton$lambda$3);
      }
   }

   @FunctionKeyMeta(key = 157817582, startOffset = 43110, endOffset = 45914)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void WebVolumeSlider_ww6aTOc/* $VF was: WebVolumeSlider-ww6aTOc */(
      float value,
      @NotNull Function1<? super Float, Unit> onValueChange,
      @Nullable Modifier modifier,
      long trackColor,
      @Nullable Composer $composer,
      int $changed,
      int var7
   ) {
      Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
      $composer = $composer.startRestartGroup(157817582);
      ComposerKt.sourceInformation(
         $composer,
         "C(WebVolumeSlider)N(value,onValueChange,modifier,trackColor:c#ui.graphics.Color)1034@43287L27,1035@43340L35,1039@43486L725,1056@44244L618,1071@44870L1042,1036@43380L2532:DesktopWebPlayer.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(value) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onValueChange) ? 32 : 16;
      }

      if ((var7 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(modifier) ? 256 : 128;
      }

      if ((var7 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(trackColor) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if ((var7 & 4) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var7 & 8) != 0) {
            trackColor = WebQuaternary;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(157817582, $dirty, -1, "com.music.bitchord.desktop.WebVolumeSlider (DesktopWebPlayer.kt:1033)");
         }

         final State currentValue$delegate = SnapshotStateKt.rememberUpdatedState(value, $composer, 14 & $dirty);
         final State currentChange$delegate = SnapshotStateKt.rememberUpdatedState(onValueChange, $composer, 14 & $dirty >> 3);
         int $this$dp$iv = 96;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 16;
         $i$f$getDp = 0;
         Modifier var10000 = SizeKt.size_VpY3zN4/* $VF was: size-VpY3zN4 */(modifier, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         Unit var50 = Unit.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, 1338853699, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer var28 = $composer;
         boolean invalid$iv = $composer.changed(currentChange$delegate);
         int $i$f$cache = 0;
         Object it$iv = var28.rememberedValue();
         int var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            Unit var20 = var50;
            Modifier var19 = var10000;
            int var17/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebVolumeSlider$1 */ = 0;
            PointerInputEventHandler var21 = new PointerInputEventHandler() {
               @Override
               public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> $completion) {
                  Object var10000x = ForEachGestureKt.awaitEachGesture(
                     $this$pointerInput,
                     (Function2<? super AwaitPointerEventScope, ? super Continuation<? super Unit>, ? extends Object>)(
                        new Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object>(null) {
                           Object L$1;
                           int label;

                           // $VF: Irreducible bytecode was duplicated to produce valid code
                           @Override
                           public final Object invokeSuspend(Object $result) {
                              AwaitPointerEventScope $this$awaitEachGesture = (AwaitPointerEventScope)this.L$0;
                              Object var14 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              PointerInputChange down;
                              Iterator value$iv$iv;
                              switch (this.label) {
                                 case 0:
                                    ResultKt.throwOnFailure($result);
                                    Continuation var10003 = this;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.label = 1;
                                    Object var47 = TapGestureDetectorKt.awaitFirstDown$default($this$awaitEachGesture, false, null, var10003, 2, null);
                                    if (var47 == var14) {
                                       return var14;
                                    }

                                    down = (PointerInputChange)var47;
                                    State var52 = currentChange$delegate;
                                    long var17/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */();
                                    int var21/* $VF was: $i$f$getX-impl */ = 0;
                                    long value$iv$ivx = var17/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
                                    int $i$f$unpackFloat1 = 0;
                                    int bits$iv$iv$iv = (int)(value$iv$ivx >> 32);
                                    int $i$f$floatFromBits = 0;
                                    invokeSuspend$set($this$awaitEachGesture, var52, Float.intBitsToFloat(bits$iv$iv$iv));
                                    down.consume();
                                    Continuation var55 = this;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.L$1 = down;
                                    this.label = 2;
                                    var47 = AwaitPointerEventScope.awaitPointerEvent$default($this$awaitEachGesture, null, var55, 1, null);
                                    if (var47 == var14) {
                                       return var14;
                                    }

                                    PointerEvent var18 = (PointerEvent)var47;
                                    Iterable var27 = var18.getChanges();
                                    boolean var30 = false;
                                    value$iv$iv = var27.iterator();
                                    break;
                                 case 1:
                                    ResultKt.throwOnFailure($result);
                                    down = (PointerInputChange)$result;
                                    State var10001x = currentChange$delegate;
                                    long var15 = down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */();
                                    boolean var6 = false;
                                    long var24 = var15;
                                    boolean var34 = false;
                                    int element$iv = (int)(var24 >> 32);
                                    boolean $i$f$unpackFloat1 = false;
                                    invokeSuspend$set($this$awaitEachGesture, var10001x, Float.intBitsToFloat(element$iv));
                                    down.consume();
                                    Continuation var10002x = this;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.L$1 = down;
                                    this.label = 2;
                                    Object var10000x = AwaitPointerEventScope.awaitPointerEvent$default($this$awaitEachGesture, null, var10002x, 1, null);
                                    if (var10000x == var14) {
                                       return var14;
                                    }

                                    PointerEvent var16 = (PointerEvent)var10000x;
                                    Iterable var25 = var16.getChanges();
                                    boolean var29 = false;
                                    value$iv$iv = var25.iterator();
                                    break;
                                 case 2:
                                    down = (PointerInputChange)this.L$1;
                                    ResultKt.throwOnFailure($result);
                                    PointerEvent event = (PointerEvent)$result;
                                    Iterable $this$firstOrNull$iv = event.getChanges();
                                    boolean var8 = false;
                                    value$iv$iv = $this$firstOrNull$iv.iterator();
                                    break;
                                 default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              while (true) {
                                 while (true) {
                                    if (value$iv$iv.hasNext()) {
                                       Object element$iv = value$iv$iv.next();
                                       PointerInputChange it = (PointerInputChange)element$iv;
                                       int var44/* $VF was: $i$a$-firstOrNull-DesktopWebPlayerKt$WebVolumeSlider$1$1$1$change$1 */ = 0;
                                       if (!PointerId.equals_impl0/* $VF was: equals-impl0 */(
                                          it.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */(), down.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */()
                                       )) {
                                          continue;
                                       }

                                       PointerInputChange var50x = (PointerInputChange)element$iv;
                                       if ((PointerInputChange)element$iv == null) {
                                          return Unit.INSTANCE;
                                       }

                                       PointerInputChange var20x = var50x;
                                       if (!var20x.getPressed()) {
                                          return Unit.INSTANCE;
                                       }

                                       var20x.consume();
                                       State var54 = currentChange$delegate;
                                       long var23 = var20x.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */();
                                       boolean var32 = false;
                                       long var37 = var23;
                                       boolean var43 = false;
                                       var44/* $VF was: $i$a$-firstOrNull-DesktopWebPlayerKt$WebVolumeSlider$1$1$1$change$1 */ = (int)(var37 >> 32);
                                       boolean var46 = false;
                                       invokeSuspend$set(
                                          $this$awaitEachGesture,
                                          var54,
                                          Float.intBitsToFloat(var44/* $VF was: $i$a$-firstOrNull-DesktopWebPlayerKt$WebVolumeSlider$1$1$1$change$1 */)
                                       );
                                       break;
                                    }

                                    PointerInputChange var49 = (PointerInputChange)null;
                                    if ((PointerInputChange)null == null) {
                                       return Unit.INSTANCE;
                                    }

                                    PointerInputChange change = var49;
                                    if (!change.getPressed()) {
                                       return Unit.INSTANCE;
                                    }

                                    change.consume();
                                    State var53 = currentChange$delegate;
                                    long var22/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = change.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */();
                                    int var31/* $VF was: $i$f$getX-impl */ = 0;
                                    long value$iv$iv = var22/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
                                    int $i$f$unpackFloat1 = 0;
                                    int bits$iv$iv$iv = (int)(value$iv$iv >> 32);
                                    int $i$f$floatFromBits = 0;
                                    invokeSuspend$set($this$awaitEachGesture, var53, Float.intBitsToFloat(bits$iv$iv$iv));
                                    break;
                                 }

                                 Continuation var56 = this;
                                 this.L$0 = $this$awaitEachGesture;
                                 this.L$1 = down;
                                 this.label = 2;
                                 Object var51 = AwaitPointerEventScope.awaitPointerEvent$default($this$awaitEachGesture, null, var56, 1, null);
                                 if (var51 == var14) {
                                    return var14;
                                 }

                                 PointerEvent event = (PointerEvent)var51;
                                 Iterable $this$firstOrNull$iv = event.getChanges();
                                 int $i$f$firstOrNull = 0;
                                 value$iv$iv = $this$firstOrNull$iv.iterator();
                              }
                           }

                           @Override
                           public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                              Function2 var3 = new <anonymous constructor>($completionx);
                              var3.L$0 = value;
                              return (Continuation<Unit>)var3;
                           }

                           public final Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> p2) {
                              return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                           }

                           private static final void invokeSuspend$set(
                              AwaitPointerEventScope $this$awaitEachGesture, State<? extends Function1<? super Float, Unit>> currentChange$delegatex, float x
                           ) {
                              Function1 var10000x = DesktopWebPlayerKt.WebVolumeSlider_ww6aTOc$lambda$1(currentChange$delegate);
                              long var3/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = $this$awaitEachGesture.getSize_YbymL2g/* $VF was: getSize-YbymL2g */();
                              int var5/* $VF was: $i$f$getWidth-impl */ = 0;
                              long value$iv$iv = var3/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
                              int $i$f$unpackInt1 = 0;
                              var10000x.invoke(RangesKt.coerceIn(x / RangesKt.coerceAtLeast((int)(value$iv$iv >> 32), 1.0F), 0.0F, 1.0F));
                           }
                        }
                     ),
                     $completion
                  );
                  return var10000x == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000x : Unit.INSTANCE;
               }
            };
            var10000 = var19;
            var50 = var20;
            Object value$iv = var21;
            var28.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         PointerInputEventHandler var24 = (PointerInputEventHandler)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10000 = SuspendingPointerInputFilterKt.pointerInput(var10000, var50, var24);
         Unit var51 = Unit.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, 1338877848, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer var29 = $composer;
         invalid$iv = $composer.changed(currentChange$delegate) | $composer.changed(currentValue$delegate);
         $i$f$cache = 0;
         it$iv = var29.rememberedValue();
         var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            Unit var45 = var51;
            Modifier var43 = var10000;
            int var39/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebVolumeSlider$2 */ = 0;
            PointerInputEventHandler var46 = new PointerInputEventHandler() {
               @Override
               public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> $completion) {
                  Object var10000 = $this$pointerInput.awaitPointerEventScope(
                     (Function2)(
                        new Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object>(null) {
                           int label;

                           // $VF: Irreducible bytecode was duplicated to produce valid code
                           @Override
                           public final Object invokeSuspend(Object $result) {
                              AwaitPointerEventScope $this$awaitPointerEventScope = (AwaitPointerEventScope)this.L$0;
                              Object var21 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              State var5;
                              State var6;
                              Iterator var8;
                              switch (this.label) {
                                 case 0:
                                    ResultKt.throwOnFailure($result);
                                    Continuation var10002 = this;
                                    this.L$0 = $this$awaitPointerEventScope;
                                    this.label = 1;
                                    Object var10000x = AwaitPointerEventScope.awaitPointerEvent$default($this$awaitPointerEventScope, null, var10002, 1, null);
                                    if (var10000x == var21) {
                                       return var21;
                                    }

                                    PointerEvent var22 = (PointerEvent)var10000x;
                                    Iterable var24 = var22.getChanges();
                                    var5 = currentChange$delegate;
                                    var6 = currentValue$delegate;
                                    boolean var26 = false;
                                    var8 = var24.iterator();
                                    break;
                                 case 1:
                                    ResultKt.throwOnFailure($result);
                                    PointerEvent event = (PointerEvent)$result;
                                    Iterable $this$forEach$iv = event.getChanges();
                                    var5 = currentChange$delegate;
                                    var6 = currentValue$delegate;
                                    boolean $i$f$forEach = false;
                                    var8 = $this$forEach$iv.iterator();
                                    break;
                                 default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              while (true) {
                                 while (!var8.hasNext()) {
                                    Continuation var29 = this;
                                    this.L$0 = $this$awaitPointerEventScope;
                                    this.label = 1;
                                    Object var28 = AwaitPointerEventScope.awaitPointerEvent$default($this$awaitPointerEventScope, null, var29, 1, null);
                                    if (var28 == var21) {
                                       return var21;
                                    }

                                    PointerEvent event = (PointerEvent)var28;
                                    Iterable var25 = event.getChanges();
                                    var5 = currentChange$delegate;
                                    var6 = currentValue$delegate;
                                    int $i$f$forEach = 0;
                                    var8 = var25.iterator();
                                 }

                                 Object element$iv = var8.next();
                                 PointerInputChange change = (PointerInputChange)element$iv;
                                 int var11/* $VF was: $i$a$-forEach-DesktopWebPlayerKt$WebVolumeSlider$2$1$1$1 */ = 0;
                                 if (!change.isConsumed()) {
                                    long var12/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = change.getScrollDelta_F1C5BW0/* $VF was: getScrollDelta-F1C5BW0 */();
                                    int var14/* $VF was: $i$f$getY-impl */ = 0;
                                    long value$iv$iv = var12/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
                                    int $i$f$unpackFloat2 = 0;
                                    int bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
                                    int $i$f$floatFromBits = 0;
                                    float delta = Float.intBitsToFloat(bits$iv$iv$iv);
                                    if (delta != 0.0F) {
                                       DesktopWebPlayerKt.WebVolumeSlider_ww6aTOc$lambda$1(var5)
                                          .invoke(
                                             Boxing.boxFloat(
                                                RangesKt.coerceIn(DesktopWebPlayerKt.WebVolumeSlider_ww6aTOc$lambda$0(var6) - delta / 400.0F, 0.0F, 1.0F)
                                             )
                                          );
                                       change.consume();
                                    }
                                 }
                              }
                           }

                           @Override
                           public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                              Function2 var3 = new <anonymous constructor>($completionx);
                              var3.L$0 = value;
                              return (Continuation<Unit>)var3;
                           }

                           public final Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> p2) {
                              return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                           }
                        }
                     ),
                     $completion
                  );
                  return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
               }
            };
            var10000 = var43;
            var51 = var45;
            Object value$iv = var46;
            var29.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         PointerInputEventHandler var25 = (PointerInputEventHandler)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10000 = SuspendingPointerInputFilterKt.pointerInput(var10000, var51, var25);
         ComposerKt.sourceInformationMarkerStart($composer, 1338898304, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer var30 = $composer;
         invalid$iv = ($dirty & 7168) == 2048 | ($dirty & 14) == 4;
         $i$f$cache = 0;
         it$iv = var30.rememberedValue();
         var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var53;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var53 = (Function1)it$iv;
         } else {
            Modifier var44 = var10000;
            int var40/* $VF was: $i$a$-cache-DesktopWebPlayerKt$WebVolumeSlider$3 */ = 0;
            var53 = DesktopWebPlayerKt::WebVolumeSlider_ww6aTOc$lambda$4$0;
            var10000 = var44;
            Object value$iv = var53;
            var30.updateRememberedValue(value$iv);
            var53 = (Function1)value$iv;
         }

         Function1 var26 = var53;
         ComposerKt.sourceInformationMarkerEnd($composer);
         CanvasKt.Canvas(var10000, var26, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var49 = $composer.endRestartGroup();
      if (var49 != null) {
         var49.updateScope(DesktopWebPlayerKt::WebVolumeSlider_ww6aTOc$lambda$5);
      }
   }

   @NotNull
   public static final String webTime(long ms) {
      long total = RangesKt.coerceAtLeast(ms, 0L) / 1000L;
      return total / 60 + ":" + StringsKt.padStart(String.valueOf(total % 60), 2, '0');
   }

   private static final MixBlend DesktopWebPlayer$lambda$3$0(State $mixBlend$delegate) {
      return DesktopWebPlayer$lambda$2($mixBlend$delegate);
   }

   private static final Unit DesktopWebPlayer$lambda$6$0(MutableState $panel$delegate) {
      DesktopWebPlayer$lambda$5($panel$delegate, null);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopWebPlayer$lambda$9$0$3$0$0(MutableIntState $columnHeightPx$delegate, IntSize it) {
      long var2/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = it.unbox_impl/* $VF was: unbox-impl */();
      int var4/* $VF was: $i$f$getHeight-impl */ = 0;
      long value$iv$iv = var2/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
      int $i$f$unpackInt2 = 0;
      DesktopWebPlayer$lambda$9$0$2($columnHeightPx$delegate, (int)(value$iv$iv & 4294967295L));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopWebPlayer$lambda$9$0$3$2$3$0(Animatable $fade, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha(((Number)$fade.getValue()).floatValue());
      return Unit.INSTANCE;
   }

   private static final Unit DesktopWebPlayer$lambda$9$0$3$2$4$0$0(GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setCompositingStrategy_aDBOjCE/* $VF was: setCompositingStrategy-aDBOjCE */(
         CompositingStrategy.Companion.getOffscreen__NrFUSI/* $VF was: getOffscreen--NrFUSI */()
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopWebPlayer$lambda$9$0$3$2$4$1$0(ContentDrawScope $this$drawWithContent) {
      Intrinsics.checkNotNullParameter($this$drawWithContent, "$this$drawWithContent");
      $this$drawWithContent.drawContent();
      long var2/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$drawWithContent.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      int var4/* $VF was: $i$f$getHeight-impl */ = 0;
      long value$iv$iv = var2/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
      int $i$f$unpackFloat2 = 0;
      int bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
      int $i$f$floatFromBits = 0;
      float fadeTop = Float.intBitsToFloat(bits$iv$iv$iv) - $this$drawWithContent.toPx_0680j_4/* $VF was: toPx-0680j_4 */(QUEUE_MASK_BOTTOM);
      DrawScope var10000 = $this$drawWithContent;
      androidx.compose.ui.graphics.Brush.Companion var10001 = Brush.Companion;
      Pair[] var10 = new Pair[]{
         TuplesKt.to(0.0F, Color.box_impl/* $VF was: box-impl */(Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */())),
         TuplesKt.to(1.0F, Color.box_impl/* $VF was: box-impl */(Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */()))
      };
      var2/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$drawWithContent.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      var4/* $VF was: $i$f$getHeight-impl */ = 0;
      value$iv$iv = var2/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
      $i$f$unpackFloat2 = 0;
      bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
      $i$f$floatFromBits = 0;
      DrawScope.drawRect_AsUm42w$default/* $VF was: drawRect-AsUm42w$default */(
         var10000,
         androidx.compose.ui.graphics.Brush.Companion.verticalGradient_8A_3gB4$default/* $VF was: verticalGradient-8A-3gB4$default */(
            var10001, var10, fadeTop, Float.intBitsToFloat(bits$iv$iv$iv), 0, 8, null
         ),
         0L,
         0L,
         0.0F,
         null,
         null,
         BlendMode.Companion.getDstIn_0nO6VwU/* $VF was: getDstIn-0nO6VwU */(),
         62,
         null
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopWebPlayer$lambda$9$0$4$0(MutableState $panel$delegate) {
      DesktopWebPlayer$lambda$5($panel$delegate, DesktopWebPlayer$lambda$4($panel$delegate) == WebPanel.LYRICS ? null : WebPanel.LYRICS);
      return Unit.INSTANCE;
   }

   private static final int DesktopWebPlayer$lambda$9$0$1(MutableIntState $columnHeightPx$delegate) {
      IntState $this$getValue$iv = $columnHeightPx$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return $this$getValue$iv.getIntValue();
   }

   private static final void DesktopWebPlayer$lambda$9$0$2(MutableIntState $columnHeightPx$delegate, int var1) {
      MutableIntState $this$setValue$iv = $columnHeightPx$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      int value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setIntValue(value$iv);
   }

   @FunctionKeyMeta(key = -1927527045, startOffset = 9717, endOffset = 19170)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopWebPlayer$lambda$9$0(
      Function0 $onDismiss,
      boolean $fullScreen,
      Function0 $onToggleFullScreen,
      Song $song,
      boolean $isPlaying,
      DesktopCanvasArtwork $canvas,
      boolean $liked,
      boolean $signedIn,
      Function0 $onToggleLike,
      Function0 $onOpenMenu,
      Function2 $menu,
      Function1 $onOpenAlbum,
      Function2 $onOpenArtist,
      PlaybackPosition $position,
      long $durationMs,
      ClosedFloatingPointRange $transitionWindow,
      MixPulse $mixPulse,
      boolean $isLoading,
      Function0 $onOpenTrackInfo,
      Function1 $onSeek,
      boolean $previousEnabled,
      boolean $nextEnabled,
      boolean $shuffleEnabled,
      DesktopRepeatMode $repeatMode,
      Function0 $onPlayPause,
      Function0 $onPrevious,
      Function0 $onNext,
      Function0 $onToggleShuffle,
      Function0 $onCycleRepeat,
      MutableState $panel$delegate,
      List $lyrics,
      LyricsSource $lyricsSource,
      Map $lyricsProviderStates,
      Function1 $onSelectLyricsProvider,
      boolean $lyricsUnavailable,
      Function1 $onLineMeaning,
      MutableState $playerTranslateToggle,
      MutableState $playerShowingTranslation,
      MutableState $playerRomanizeToggle,
      MutableState $playerShowingRomanization,
      State $lyricsClassic$delegate,
      List $queue,
      int $queueIndex,
      boolean $autoplayEnabled,
      Function1 $onJumpTo,
      Function1 $onRemoveFromQueue,
      Function2 $onMoveInQueue,
      Function0 $onClearQueue,
      BoxWithConstraintsScope $this$BoxWithConstraints,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation(
         $composer, "C234@10439L7,235@10481L33,236@10527L7183,370@17788L317,377@18118L535,393@18977L67,388@18666L494:DesktopWebPlayer.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1927527045, $dirty, -1, "com.music.bitchord.desktop.DesktopWebPlayer.<anonymous>.<anonymous> (DesktopWebPlayer.kt:226)");
         }

         float gap = $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */();
         float other$iv = 0.32F;
         int var56/* $VF was: $i$f$times-u2uoSUM */ = 0;
         Comparable var10000 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(gap * other$iv));
         gap = $this$BoxWithConstraints.getMaxHeight_D9Ej5fM/* $VF was: getMaxHeight-D9Ej5fM */();
         int $this$dp$iv = 330;
         var56/* $VF was: $i$f$times-u2uoSUM */ = 0;
         other$iv = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         var56/* $VF was: $i$f$times-u2uoSUM */ = 0;
         Dp var10001 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(gap - other$iv));
         int $this$dp$ivx = 720;
         int $i$f$getDp = 0;
         var10000 = ComparisonsKt.minOf(
            var10000, var10001, Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx))
         );
         int $this$dp$ivxx = 200;
         int $i$f$getDpx = 0;
         float art = RangesKt.coerceAtLeast(var10000, Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)))
            .unbox_impl/* $VF was: unbox-impl */();
         other$iv = $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */();
         float other$ivx = 0.07F;
         int var57/* $VF was: $i$f$times-u2uoSUMx */ = 0;
         var10000 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(other$iv * other$ivx));
         int $this$dp$ivxxx = 48;
         var56/* $VF was: $i$f$times-u2uoSUM */ = 0;
         var10001 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
         int $this$dp$ivxxxx = 144;
         var56/* $VF was: $i$f$times-u2uoSUM */ = 0;
         gap = RangesKt.coerceIn(var10000, var10001, Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)))
            .unbox_impl/* $VF was: unbox-impl */();
         float var174 = $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */();
         float other$ivxx = 0.09F;
         int var58/* $VF was: $i$f$times-u2uoSUMxx */ = 0;
         var10000 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var174 * other$ivxx));
         var56/* $VF was: $i$f$times-u2uoSUM */ = 24;
         var57/* $VF was: $i$f$times-u2uoSUMx */ = 0;
         var10001 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var56/* $VF was: $i$f$times-u2uoSUM */));
         var56/* $VF was: $i$f$times-u2uoSUM */ = 144;
         var57/* $VF was: $i$f$times-u2uoSUMx */ = 0;
         other$iv = RangesKt.coerceIn(
               var10000,
               var10001,
               Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var56/* $VF was: $i$f$times-u2uoSUM */))
            )
            .unbox_impl/* $VF was: unbox-impl */();
         float var181 = $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */();
         float other$ivxxx = 0.38F;
         int var59/* $VF was: $i$f$times-u2uoSUMxxx */ = 0;
         float panelWidth = Dp.constructor_impl/* $VF was: constructor-impl */(var181 * other$ivxxx);
         float var184 = $this$BoxWithConstraints.getMaxHeight_D9Ej5fM/* $VF was: getMaxHeight-D9Ej5fM */();
         float other$ivxxxx = 0.032F;
         int var60/* $VF was: $i$f$times-u2uoSUMxxxx */ = 0;
         var10000 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var184 * other$ivxxxx));
         var58/* $VF was: $i$f$times-u2uoSUMxx */ = 20;
         var59/* $VF was: $i$f$times-u2uoSUMxxx */ = 0;
         var10001 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var58/* $VF was: $i$f$times-u2uoSUMxx */));
         var58/* $VF was: $i$f$times-u2uoSUMxx */ = 32;
         var59/* $VF was: $i$f$times-u2uoSUMxxx */ = 0;
         float infoTop = RangesKt.coerceIn(
               var10000,
               var10001,
               Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var58/* $VF was: $i$f$times-u2uoSUMxx */))
            )
            .unbox_impl/* $VF was: unbox-impl */();
         float var191 = $this$BoxWithConstraints.getMaxHeight_D9Ej5fM/* $VF was: getMaxHeight-D9Ej5fM */();
         float other$ivxxxxx = 0.016F;
         int var61/* $VF was: $i$f$times-u2uoSUMxxxxx */ = 0;
         var10000 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var191 * other$ivxxxxx));
         var59/* $VF was: $i$f$times-u2uoSUMxxx */ = 8;
         var60/* $VF was: $i$f$times-u2uoSUMxxxx */ = 0;
         var10001 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var59/* $VF was: $i$f$times-u2uoSUMxxx */));
         var59/* $VF was: $i$f$times-u2uoSUMxxx */ = 16;
         var60/* $VF was: $i$f$times-u2uoSUMxxxx */ = 0;
         float transportTop = RangesKt.coerceIn(
               var10000,
               var10001,
               Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var59/* $VF was: $i$f$times-u2uoSUMxxx */))
            )
            .unbox_impl/* $VF was: unbox-impl */();
         CompositionLocal var198 = CompositionLocalsKt.getLocalDensity();
         Composer var200 = $composer;
         int $changed$iv = 0;
         int $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart(var200, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object $this$dp$ivxxxxx = var200.consume(var198);
         ComposerKt.sourceInformationMarkerEnd(var200);
         Density density = (Density)$this$dp$ivxxxxx;
         ComposerKt.sourceInformationMarkerStart($composer, -1222561188, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer var210 = $composer;
         boolean invalid$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv = var210.rememberedValue();
         int var66/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var337;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var67/* $VF was: $i$a$-cache-DesktopWebPlayerKt$DesktopWebPlayer$4$1$columnHeightPx$2 */ = 0;
            Object value$iv = SnapshotIntStateKt.mutableIntStateOf(0);
            var210.updateRememberedValue(value$iv);
            var337 = value$iv;
         } else {
            var337 = it$iv;
         }

         MutableIntState var201 = (MutableIntState)var337;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableIntState columnHeightPx$delegate = var201;
         Modifier var338 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         var61/* $VF was: $i$f$times-u2uoSUMxxxxx */ = 64;
         $changed$iv = 0;
         Modifier var203 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var338, other$iv, Dp.constructor_impl/* $VF was: constructor-impl */(var61/* $VF was: $i$f$times-u2uoSUMxxxxx */)
         );
         Horizontal var212 = Arrangement.INSTANCE.spacedBy_D5KLDUw/* $VF was: spacedBy-D5KLDUw */(gap, Alignment.Companion.getCenterHorizontally());
         Vertical var220 = Alignment.Companion.getCenterVertically();
         Composer var225 = $composer;
         it$iv = 384;
         var66/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var225, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var212, var220, var225, 14 & it$iv >> 3 | 112 & it$iv >> 3);
         Modifier invalid$ivx = var203;
         MeasurePolicy $i$f$cachex = measurePolicy$iv;
         Composer it$ivx = var225;
         int var71/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 112 & it$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(it$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(it$ivx, 0));
         CompositionLocalMap localMap$iv$iv = it$ivx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(it$ivx, invalid$ivx);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = it$ivx;
         int $changed$iv$iv$iv = 6 | 896 & var71/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ << 6;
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
         int var81/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, $i$f$cachex, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var84/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$DesktopWebPlayer_u24lambda_u249_u240_u243 = RowScopeInstance.INSTANCE;
         int var88/* $VF was: $i$a$-Row-DesktopWebPlayerKt$DesktopWebPlayer$4$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1916683593, "C246@10971L30,243@10859L2208:DesktopWebPlayer.kt#crriy5");
         var338 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, art);
         ComposerKt.sourceInformationMarkerStart($composerx, -1031663051, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer verticalArrangement$iv = $composerx;
         boolean invalid$ivxx = false;
         int $i$f$cachexx = 0;
         Object it$ivxx = verticalArrangement$iv.rememberedValue();
         int var93/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         Object var356;
         if (it$ivxx == Composer.Companion.getEmpty()) {
            Modifier var94 = var338;
            int var95/* $VF was: $i$a$-cache-DesktopWebPlayerKt$DesktopWebPlayer$4$1$1$1 */ = 0;
            var356 = DesktopWebPlayerKt::DesktopWebPlayer$lambda$9$0$3$0$0;
            var338 = var94;
            Object value$iv = var356;
            verticalArrangement$iv.updateRememberedValue(value$iv);
            var356 = (Function1)value$iv;
         } else {
            var356 = (Function1)it$ivxx;
         }

         Function1 modifier$iv = var356;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Modifier var275 = OnRemeasuredModifierKt.onSizeChanged(var338, modifier$iv);
         androidx.compose.ui.Alignment.Horizontal var250 = Alignment.Companion.getCenterHorizontally();
         Composer var252 = $composerx;
         it$ivxx = 384;
         var93/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var252, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(verticalArrangement$ivx, var250, var252, 14 & it$ivxx >> 3 | 112 & it$ivxx >> 3);
         Modifier var270 = var275;
         MeasurePolicy $i$f$Box = measurePolicy$ivx;
         Composer measurePolicy$ivxx = var252;
         int modifier$ivx = 112 & it$ivxx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            measurePolicy$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(measurePolicy$ivxx, 0));
         CompositionLocalMap localMap$iv$ivx = measurePolicy$ivxx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier(measurePolicy$ivxx, var270);
         Function0 $composer$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $changed$iv$iv = measurePolicy$ivxx;
         int $i$f$Layoutxx = 6 | 896 & modifier$ivx << 6;
         int $i$f$ReusableComposeNodex = 0;
         ComposerKt.sourceInformationMarkerStart(
            $changed$iv$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($changed$iv$iv.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $changed$iv$iv.startReusableNode();
         if ($changed$iv$iv.getInserting()) {
            $changed$iv$iv.createNode($composer$iv$iv);
         } else {
            $changed$iv$iv.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */($changed$iv$iv);
         int var110/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, $i$f$Box, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int factory$iv$iv$ivx = 14 & $i$f$Layoutxx >> 6;
         Composer $composer$ivx = $changed$iv$iv;
         int var113/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $i$f$ReusableComposeNodexx = 6 | 112 & it$ivxx >> 6;
         Composer $this$Layout_u24lambda_u240$iv$ivxx = $composer$ivx;
         ColumnScope $this$DesktopWebPlayer_u24lambda_u249_u240_u243_u241 = ColumnScopeInstance.INSTANCE;
         int var117/* $VF was: $i$a$-Column-DesktopWebPlayerKt$DesktopWebPlayer$4$1$1$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $this$Layout_u24lambda_u240$iv$ivxx, 7472500, "C249@11115L244,255@11380L499,267@11900L478,278@12399L650:DesktopWebPlayer.kt#crriy5"
         );
         WebArtwork(
            $song.getThumbnailUrl(),
            !$isPlaying,
            $canvas,
            AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), 1.0F, false, 2, null),
            $this$Layout_u24lambda_u240$iv$ivxx,
            3072,
            0
         );
         WebInfo_tJlDC5Y/* $VF was: WebInfo-tJlDC5Y */(
            $song,
            $liked,
            $signedIn,
            $onToggleLike,
            $onOpenMenu,
            $menu,
            $onOpenAlbum,
            $onOpenArtist,
            infoTop,
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null),
            $this$Layout_u24lambda_u240$iv$ivxx,
            805306368,
            0
         );
         WebScrubber(
            $position,
            $durationMs,
            $transitionWindow,
            $mixPulse,
            $song,
            $isLoading,
            $onOpenTrackInfo,
            $onSeek,
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null),
            $this$Layout_u24lambda_u240$iv$ivxx,
            100663296,
            0
         );
         WebTransport_Kp3ePZc/* $VF was: WebTransport-Kp3ePZc */(
            $isPlaying,
            $isLoading,
            $previousEnabled,
            $nextEnabled,
            $shuffleEnabled,
            $repeatMode,
            $onPlayPause,
            $onPrevious,
            $onNext,
            $onToggleShuffle,
            $onCycleRepeat,
            transportTop,
            null,
            $this$Layout_u24lambda_u240$iv$ivxx,
            0,
            0,
            4096
         );
         ComposerKt.sourceInformationMarkerEnd($this$Layout_u24lambda_u240$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $changed$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($changed$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(measurePolicy$ivxx);
         ComposerKt.sourceInformationMarkerEnd(var252);
         WebPanel var276 = DesktopWebPlayer$lambda$4($panel$delegate);
         if (var276 == null) {
            $composerx.startReplaceGroup(-1914399298);
            $composerx.endReplaceGroup();
            Object var346 = null;
         } else {
            $composerx.startReplaceGroup(-1914399297);
            ComposerKt.sourceInformation($composerx, "");
            WebPanel which = var276;
            $i$f$cachexx = 0;
            $composerx.startMovableGroup(1035696973, which);
            ComposerKt.sourceInformation($composerx, "297@13319L27,298@13392L34,298@13371L55,303@13672L22,299@13451L4205");
            ComposerKt.sourceInformationMarkerStart($composerx, 1035694129, "CC(remember):DesktopWebPlayer.kt#9igjgp");
            it$ivxx = $composerx;
            boolean invalid$ivxxx = false;
            int $i$f$cachexxx = 0;
            Object it$ivxxx = it$ivxx.rememberedValue();
            int var277/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
            Object var340;
            if (it$ivxxx == Composer.Companion.getEmpty()) {
               int var281/* $VF was: $i$a$-cache-DesktopWebPlayerKt$DesktopWebPlayer$4$1$1$3$fade$1 */ = 0;
               Object value$iv = AnimatableKt.Animatable$default(0.0F, 0.0F, 2, null);
               it$ivxx.updateRememberedValue(value$iv);
               var340 = value$iv;
            } else {
               var340 = it$ivxxx;
            }

            Animatable var286 = (Animatable)var340;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            final Animatable fade = var286;
            Unit var341 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composerx, 1035696472, "CC(remember):DesktopWebPlayer.kt#9igjgp");
            it$ivxx = $composerx;
            invalid$ivxxx = $composerx.changedInstance(fade);
            int $i$f$cachexxxx = 0;
            it$ivxxx = it$ivxx.rememberedValue();
            int var278/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
            Object var358;
            if (!invalid$ivxxx && it$ivxxx != Composer.Companion.getEmpty()) {
               var358 = (Function2)it$ivxxx;
            } else {
               Unit var292 = var341;
               int var283/* $VF was: $i$a$-cache-DesktopWebPlayerKt$DesktopWebPlayer$4$1$1$3$1 */ = 0;
               var358 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           Animatable var10000x = fade;
                           Float var10001x = Boxing.boxFloat(1.0F);
                           AnimationSpec var10002 = AnimationSpecKt.tween$default(250, 0, null, 6, null);
                           Continuation var10005 = this;
                           this.label = 1;
                           if (Animatable.animateTo$default(var10000x, var10001x, var10002, null, null, var10005, 12, null) == var2) {
                              return var2;
                           }
                           break;
                        case 1:
                           ResultKt.throwOnFailure($result);
                           break;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     return Unit.INSTANCE;
                  }

                  @Override
                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     return new <anonymous constructor>($completion);
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                  }
               });
               var341 = var292;
               localMap$iv$ivx = var358;
               it$ivxx.updateRememberedValue(localMap$iv$ivx);
               var358 = localMap$iv$ivx;
            }

            Function2 var287 = var358;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            EffectsKt.LaunchedEffect(var341, var287, $composerx, 6);
            Modifier var342 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, panelWidth);
            Density var288 = density;
            Modifier var293 = var342;
            int var257/* $VF was: $i$a$-with-DesktopWebPlayerKt$DesktopWebPlayer$4$1$1$3$2 */ = 0;
            Modifier var343 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(
               var293,
               Dp.box_impl/* $VF was: box-impl */(var288.toDp_u2uoSUM/* $VF was: toDp-u2uoSUM */(DesktopWebPlayer$lambda$9$0$1(columnHeightPx$delegate)))
                  .unbox_impl/* $VF was: unbox-impl */()
            );
            ComposerKt.sourceInformationMarkerStart($composerx, 1035705420, "CC(remember):DesktopWebPlayer.kt#9igjgp");
            it$ivxx = $composerx;
            invalid$ivxxx = $composerx.changedInstance(fade);
            int $i$f$cachexxxxx = 0;
            it$ivxxx = it$ivxx.rememberedValue();
            int var279/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
            Object var360;
            if (!invalid$ivxxx && it$ivxxx != Composer.Companion.getEmpty()) {
               var360 = (Function1)it$ivxxx;
            } else {
               Modifier var294 = var343;
               int var284/* $VF was: $i$a$-cache-DesktopWebPlayerKt$DesktopWebPlayer$4$1$1$3$3 */ = 0;
               var360 = DesktopWebPlayerKt::DesktopWebPlayer$lambda$9$0$3$2$3$0;
               var343 = var294;
               localMap$iv$ivx = var360;
               it$ivxx.updateRememberedValue(localMap$iv$ivx);
               var360 = localMap$iv$ivx;
            }

            Function1 var289 = var360;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            Modifier var290 = GraphicsLayerModifierKt.graphicsLayer(var343, var289);
            Composer var269 = $composerx;
            it$ivxxx = 0;
            int $i$f$Boxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               var269, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            invalid$ivxxx = false;
            MeasurePolicy measurePolicy$ivxxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, invalid$ivxxx);
            localMap$iv$ivx = var290;
            MeasurePolicy var298 = measurePolicy$ivxxx;
            Composer var299 = var269;
            int var300 = 112 & it$ivxxx << 3;
            $i$f$Layoutxx = 0;
            ComposerKt.sourceInformationMarkerStart(var299, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            $i$f$ReusableComposeNodex = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var299, 0));
            CompositionLocalMap localMap$iv$ivxx = var299.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier(var299, localMap$iv$ivx);
            Function0 var305 = ComposeUiNode.Companion.getConstructor();
            $composer$ivx = var299;
            var113/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 6 | 896 & var300 << 6;
            $i$f$ReusableComposeNodexx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
            );
            if (!($composer$ivx.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            $composer$ivx.startReusableNode();
            if ($composer$ivx.getInserting()) {
               $composer$ivx.createNode(var305);
            } else {
               $composer$ivx.useNode();
            }

            $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$ivx);
            int var310/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, var298, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$ivxx, $i$f$ReusableComposeNodex, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */(
               $this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
            var117/* $VF was: $i$a$-Column-DesktopWebPlayerKt$DesktopWebPlayer$4$1$1$2 */ = 14 & var113/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ >> 6;
            Composer $composer$ivxx = $composer$ivx;
            int var119/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxx = 6 | 112 & it$ivxxx >> 6;
            BoxScope $this$DesktopWebPlayer_u24lambda_u249_u240_u243_u242_u244 = BoxScopeInstance.INSTANCE;
            int var123/* $VF was: $i$a$-Box-DesktopWebPlayerKt$DesktopWebPlayer$4$1$1$3$4 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerx, 1851271194, "C:DesktopWebPlayer.kt#crriy5");
            switch (which) {
               case LYRICS:
                  $composerx.startReplaceGroup(1851274727);
                  ComposerKt.sourceInformation($composerx, "306@13818L1880");
                  Modifier var314 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
                  boolean var317 = !DesktopWebPlayer$lambda$1($lyricsClassic$delegate);
                  Alignment var320 = Alignment.Companion.getCenter();
                  PlayerSidePanelsKt.LyricsSidePanel(
                     $song,
                     $isPlaying,
                     $position,
                     $lyrics,
                     $lyricsSource,
                     $lyricsProviderStates,
                     $onSelectLyricsProvider,
                     $lyricsUnavailable,
                     $onSeek,
                     $onLineMeaning,
                     var314,
                     0.12F,
                     var317,
                     false,
                     var320,
                     $playerTranslateToggle,
                     $playerShowingTranslation,
                     $playerRomanizeToggle,
                     $playerShowingRomanization,
                     $composerx,
                     0,
                     27702,
                     0
                  );
                  $composerx.endReplaceGroup();
                  break;
               case QUEUE:
                  $composerx.startReplaceGroup(-494409026);
                  ComposerKt.sourceInformation($composerx, "336@15909L55,338@16114L796,333@15749L1851");
                  Modifier var344 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
                  ComposerKt.sourceInformationMarkerStart($composerx, -494405702, "CC(remember):DesktopWebPlayer.kt#9igjgp");
                  Composer contentAlignment$ivx = $composerx;
                  boolean invalid$ivxxxx = false;
                  int $i$f$cachexxxxxx = 0;
                  Object it$ivxxxx = contentAlignment$ivx.rememberedValue();
                  int var129/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
                  if (it$ivxxxx == Composer.Companion.getEmpty()) {
                     Modifier var130 = var344;
                     int var131/* $VF was: $i$a$-cache-DesktopWebPlayerKt$DesktopWebPlayer$4$1$1$3$4$1 */ = 0;
                     var360 = DesktopWebPlayerKt::DesktopWebPlayer$lambda$9$0$3$2$4$0$0;
                     var344 = var130;
                     Object value$iv = var360;
                     contentAlignment$ivx.updateRememberedValue(value$iv);
                     var360 = (Function1)value$iv;
                  } else {
                     var360 = (Function1)it$ivxxxx;
                  }

                  Function1 modifier$ivxx = var360;
                  ComposerKt.sourceInformationMarkerEnd($composerx);
                  Modifier var345 = GraphicsLayerModifierKt.graphicsLayer(var344, modifier$ivxx);
                  ComposerKt.sourceInformationMarkerStart($composerx, -494398401, "CC(remember):DesktopWebPlayer.kt#9igjgp");
                  contentAlignment$ivx = $composerx;
                  invalid$ivxxxx = false;
                  $i$f$cachexxxxxx = 0;
                  it$ivxxxx = contentAlignment$ivx.rememberedValue();
                  var129/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
                  if (it$ivxxxx == Composer.Companion.getEmpty()) {
                     Modifier var327 = var345;
                     int var329/* $VF was: $i$a$-cache-DesktopWebPlayerKt$DesktopWebPlayer$4$1$1$3$4$2 */ = 0;
                     var360 = DesktopWebPlayerKt::DesktopWebPlayer$lambda$9$0$3$2$4$1$0;
                     var345 = var327;
                     Object value$iv = var360;
                     contentAlignment$ivx.updateRememberedValue(value$iv);
                     var360 = (Function1)value$iv;
                  } else {
                     var360 = (Function1)it$ivxxxx;
                  }

                  modifier$ivxx = var360;
                  ComposerKt.sourceInformationMarkerEnd($composerx);
                  Modifier var313 = DrawModifierKt.drawWithContent(var345, modifier$ivxx);
                  Composer var322 = $composerx;
                  it$ivxxxx = 0;
                  var129/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
                  ComposerKt.sourceInformationMarkerStart(
                     var322, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
                  );
                  Alignment contentAlignment$ivxx = Alignment.Companion.getTopStart();
                  invalid$ivxxxx = false;
                  MeasurePolicy measurePolicy$ivxxxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivxx, invalid$ivxxxx);
                  Modifier modifier$iv$iv = var313;
                  MeasurePolicy measurePolicy$iv$iv = measurePolicy$ivxxxx;
                  Composer $composer$iv$ivx = var322;
                  int $changed$iv$ivx = 112 & it$ivxxxx << 3;
                  int $i$f$Layoutxxx = 0;
                  ComposerKt.sourceInformationMarkerStart(
                     $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
                  );
                  int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
                  CompositionLocalMap localMap$iv$ivxxx = $composer$iv$ivx.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$ivxxx = ComposedModifierKt.materializeModifier($composer$iv$ivx, modifier$iv$iv);
                  Function0 factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
                  Composer $composer$iv$iv$ivx = $composer$iv$ivx;
                  int $changed$iv$iv$ivx = 6 | 896 & $changed$iv$ivx << 6;
                  int $i$f$ReusableComposeNodexxx = 0;
                  ComposerKt.sourceInformationMarkerStart(
                     $composer$iv$iv$ivx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
                  );
                  if (!($composer$iv$iv$ivx.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer$iv$iv$ivx.startReusableNode();
                  if ($composer$iv$iv$ivx.getInserting()) {
                     $composer$iv$iv$ivx.createNode(factory$iv$iv$ivxx);
                  } else {
                     $composer$iv$iv$ivx.useNode();
                  }

                  Composer $this$Layout_u24lambda_u240$iv$ivxxx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivx);
                  int var145/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxx */ = 0;
                  Updater.set_impl/* $VF was: set-impl */(
                     $this$Layout_u24lambda_u240$iv$ivxxx, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy()
                  );
                  Updater.set_impl/* $VF was: set-impl */(
                     $this$Layout_u24lambda_u240$iv$ivxxx, localMap$iv$ivxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
                  );
                  Updater.init_impl/* $VF was: init-impl */(
                     $this$Layout_u24lambda_u240$iv$ivxxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
                  );
                  Updater.reconcile_impl/* $VF was: reconcile-impl */(
                     $this$Layout_u24lambda_u240$iv$ivxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
                  );
                  Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, materialized$iv$ivxxx, ComposeUiNode.Companion.getSetModifier());
                  int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
                  Composer $composer$ivxxx = $composer$iv$iv$ivx;
                  int var148/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
                  ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                  int $changedxxx = 6 | 112 & it$ivxxxx >> 6;
                  BoxScope $this$DesktopWebPlayer_u24lambda_u249_u240_u243_u242_u244_u242 = BoxScopeInstance.INSTANCE;
                  int var152/* $VF was: $i$a$-Box-DesktopWebPlayerKt$DesktopWebPlayer$4$1$1$3$4$3 */ = 0;
                  ComposerKt.sourceInformationMarkerStart($composerx, -719285151, "C352@16984L582:DesktopWebPlayer.kt#crriy5");
                  PlayerSidePanelsKt.QueueSidePanel(
                     $queue,
                     $queueIndex,
                     $autoplayEnabled,
                     $onJumpTo,
                     $onRemoveFromQueue,
                     $onMoveInQueue,
                     $onClearQueue,
                     SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null),
                     $composerx,
                     12582912,
                     0
                  );
                  ComposerKt.sourceInformationMarkerEnd($composerx);
                  ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
                  $composer$iv$iv$ivx.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
                  ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
                  ComposerKt.sourceInformationMarkerEnd(var322);
                  $composerx.endReplaceGroup();
                  break;
               default:
                  $composerx.startReplaceGroup(-494470903);
                  $composerx.endReplaceGroup();
                  throw new NoWhenBranchMatchedException();
            }

            ComposerKt.sourceInformationMarkerEnd($composerx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            $composer$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$ivx);
            ComposerKt.sourceInformationMarkerEnd(var299);
            ComposerKt.sourceInformationMarkerEnd(var269);
            $composerx.endMovableGroup();
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(it$ivx);
         ComposerKt.sourceInformationMarkerEnd(var225);
         ImageVector var347 = BitChordIcons.INSTANCE.getClose();
         String var365 = DesktopStrings.INSTANCE.get("d_close", "Close");
         var61/* $VF was: $i$f$times-u2uoSUMxxxxx */ = 20;
         $changed$iv = 0;
         float var10002 = Dp.constructor_impl/* $VF was: constructor-impl */(var61/* $VF was: $i$f$times-u2uoSUMxxxxx */);
         Modifier var10004 = $this$BoxWithConstraints.align(Modifier.Companion, Alignment.Companion.getTopStart());
         var61/* $VF was: $i$f$times-u2uoSUMxxxxx */ = 20;
         $changed$iv = 0;
         float var10005 = Dp.constructor_impl/* $VF was: constructor-impl */(var61/* $VF was: $i$f$times-u2uoSUMxxxxx */);
         var61/* $VF was: $i$f$times-u2uoSUMxxxxx */ = 16;
         $changed$iv = 0;
         WebCornerButton_osbwsH8/* $VF was: WebCornerButton-osbwsH8 */(
            var347,
            var365,
            var10002,
            $onDismiss,
            PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var10004, var10005, Dp.constructor_impl/* $VF was: constructor-impl */(var61/* $VF was: $i$f$times-u2uoSUMxxxxx */), 0.0F, 0.0F, 12, null
            ),
            false,
            $composer,
            384,
            32
         );
         ImageVector var348 = $fullScreen ? BitChordIcons.INSTANCE.getMinimize() : BitChordIcons.INSTANCE.getMaximize();
         String var366 = $fullScreen
            ? DesktopStrings.INSTANCE.get("d_exit_fullscreen", "Exit fullscreen")
            : DesktopStrings.INSTANCE.get("d_fullscreen", "Fullscreen");
         var61/* $VF was: $i$f$times-u2uoSUMxxxxx */ = 18;
         $changed$iv = 0;
         var10002 = Dp.constructor_impl/* $VF was: constructor-impl */(var61/* $VF was: $i$f$times-u2uoSUMxxxxx */);
         Modifier var208 = $this$BoxWithConstraints.align(Modifier.Companion, Alignment.Companion.getTopEnd());
         invalid$iv = (boolean)20;
         $i$f$cache = 0;
         float var217 = Dp.constructor_impl/* $VF was: constructor-impl */(invalid$iv);
         $i$f$cache = 16;
         it$iv = 0;
         float var222 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$cache);
         WebCornerButton_osbwsH8/* $VF was: WebCornerButton-osbwsH8 */(
            var348,
            var366,
            var10002,
            $onToggleFullScreen,
            PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(var208, 0.0F, var222, var217, 0.0F, 9, null),
            false,
            $composer,
            384,
            32
         );
         ImageVector var209 = DesktopWebPlayer$lambda$4($panel$delegate) == WebPanel.LYRICS
            ? BitChordIcons.INSTANCE.getLyrics()
            : BitChordIcons.INSTANCE.getLyricsOff();
         String var218 = DesktopStrings.INSTANCE.get("open_lyrics", "Lyrics");
         $i$f$cache = 18;
         it$iv = 0;
         float var223 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$cache);
         boolean var229 = DesktopWebPlayer$lambda$4($panel$delegate) == WebPanel.LYRICS;
         var338 = $this$BoxWithConstraints.align(Modifier.Companion, Alignment.Companion.getBottomEnd());
         var66/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 20;
         int $i$f$getDpxx = 0;
         float var10003 = Dp.constructor_impl/* $VF was: constructor-impl */(var66/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */);
         var66/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 20;
         int $i$f$getDpxxx = 0;
         it$iv = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var338, 0.0F, 0.0F, var10003, Dp.constructor_impl/* $VF was: constructor-impl */(var66/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */), 3, null
         );
         ImageVector var350 = var209;
         String var367 = var218;
         var10002 = var223;
         ComposerKt.sourceInformationMarkerStart($composer, -1222289282, "CC(remember):DesktopWebPlayer.kt#9igjgp");
         Composer var242 = $composer;
         boolean invalid$ivxxx = false;
         int $i$f$cachexxx = 0;
         Object it$ivxxx = var242.rememberedValue();
         var71/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var370;
         if (it$ivxxx == Composer.Companion.getEmpty()) {
            float var155 = var223;
            String var154 = var218;
            ImageVector var153 = var209;
            $i$f$Layout = 0;
            Function0 var156 = DesktopWebPlayerKt::DesktopWebPlayer$lambda$9$0$4$0;
            var350 = var153;
            var367 = var154;
            var10002 = var155;
            Object value$iv = var156;
            var242.updateRememberedValue(value$iv);
            var370 = value$iv;
         } else {
            var370 = it$ivxxx;
         }

         Function0 var237 = (Function0)var370;
         ComposerKt.sourceInformationMarkerEnd($composer);
         WebCornerButton_osbwsH8/* $VF was: WebCornerButton-osbwsH8 */(var350, var367, var10002, var237, (Modifier)it$iv, var229, $composer, 3456, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final boolean DesktopWebPlayer$lambda$0(State<Boolean> $legacyMesh$delegate) {
      State $this$getValue$iv = $legacyMesh$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean DesktopWebPlayer$lambda$1(State<Boolean> $lyricsClassic$delegate) {
      State $this$getValue$iv = $lyricsClassic$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final MixBlend DesktopWebPlayer$lambda$2(State<MixBlend> $mixBlend$delegate) {
      State $this$getValue$iv = $mixBlend$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (MixBlend)$this$getValue$iv.getValue();
   }

   private static final WebPanel DesktopWebPlayer$lambda$4(MutableState<WebPanel> $panel$delegate) {
      State $this$getValue$iv = $panel$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (WebPanel)$this$getValue$iv.getValue();
   }

   private static final void DesktopWebPlayer$lambda$5(MutableState<WebPanel> $panel$delegate, WebPanel var1) {
      MutableState $this$setValue$iv = $panel$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit DesktopWebPlayer$lambda$10(
      Song $song,
      boolean $isPlaying,
      boolean $isLoading,
      PlaybackPosition $position,
      long $durationMs,
      ClosedFloatingPointRange $transitionWindow,
      boolean $previousEnabled,
      boolean $nextEnabled,
      boolean $shuffleEnabled,
      DesktopRepeatMode $repeatMode,
      boolean $liked,
      boolean $signedIn,
      DesktopCanvasArtwork $canvas,
      Function0 $onToggleLike,
      Function0 $onPlayPause,
      Function0 $onPrevious,
      Function0 $onNext,
      Function0 $onToggleShuffle,
      Function0 $onCycleRepeat,
      Function1 $onSeek,
      Function0 $onOpenTrackInfo,
      Function0 $onOpenMenu,
      Function2 $menu,
      Function1 $onOpenAlbum,
      Function2 $onOpenArtist,
      List $queue,
      int $queueIndex,
      boolean $autoplayEnabled,
      Function1 $onJumpTo,
      Function1 $onRemoveFromQueue,
      Function2 $onMoveInQueue,
      Function0 $onClearQueue,
      List $lyrics,
      LyricsSource $lyricsSource,
      Map $lyricsProviderStates,
      Function1 $onSelectLyricsProvider,
      boolean $lyricsUnavailable,
      Function1 $onLineMeaning,
      MutableState $playerLyricsToggle,
      MutableState $playerQueueToggle,
      MutableState $playerTranslateToggle,
      MutableState $playerShowingTranslation,
      MutableState $playerRomanizeToggle,
      MutableState $playerShowingRomanization,
      boolean $fullScreen,
      Function0 $onToggleFullScreen,
      Function0 $onDismiss,
      Modifier $modifier,
      int $$changed,
      int $$changed1,
      int $$changed2,
      int $$changed3,
      int $$changed4,
      int $$default,
      int $$default1,
      Composer $composer,
      int $force
   ) {
      DesktopWebPlayer(
         $song,
         $isPlaying,
         $isLoading,
         $position,
         $durationMs,
         $transitionWindow,
         $previousEnabled,
         $nextEnabled,
         $shuffleEnabled,
         $repeatMode,
         $liked,
         $signedIn,
         $canvas,
         $onToggleLike,
         $onPlayPause,
         $onPrevious,
         $onNext,
         $onToggleShuffle,
         $onCycleRepeat,
         $onSeek,
         $onOpenTrackInfo,
         $onOpenMenu,
         $menu,
         $onOpenAlbum,
         $onOpenArtist,
         $queue,
         $queueIndex,
         $autoplayEnabled,
         $onJumpTo,
         $onRemoveFromQueue,
         $onMoveInQueue,
         $onClearQueue,
         $lyrics,
         $lyricsSource,
         $lyricsProviderStates,
         $onSelectLyricsProvider,
         $lyricsUnavailable,
         $onLineMeaning,
         $playerLyricsToggle,
         $playerQueueToggle,
         $playerTranslateToggle,
         $playerShowingTranslation,
         $playerRomanizeToggle,
         $playerShowingRomanization,
         $fullScreen,
         $onToggleFullScreen,
         $onDismiss,
         $modifier,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         RecomposeScopeImplKt.updateChangedFlags($$changed2),
         RecomposeScopeImplKt.updateChangedFlags($$changed3),
         RecomposeScopeImplKt.updateChangedFlags($$changed4),
         $$default,
         $$default1
      );
      return Unit.INSTANCE;
   }

   private static final Unit WebArtwork$lambda$5$0(State $turntableOn$delegate, State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      if (!WebArtwork$lambda$1($turntableOn$delegate)) {
         $this$graphicsLayer.setScaleX(WebArtwork$lambda$0($scale$delegate));
         $this$graphicsLayer.setScaleY(WebArtwork$lambda$0($scale$delegate));
      }

      return Unit.INSTANCE;
   }

   private static final Unit WebArtwork$lambda$6$0$0(GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      int $this$dp$iv = 8;
      int $i$f$getDp = 0;
      $this$graphicsLayer.setTranslationY(
         $this$graphicsLayer.toPx_0680j_4/* $VF was: toPx-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv))
      );
      $this$graphicsLayer.setScaleX(0.96F);
      $this$graphicsLayer.setScaleY(0.96F);
      return Unit.INSTANCE;
   }

   private static final Unit WebArtwork$lambda$6$1$0(Animatable $deckTurn, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setRotationZ(((Number)$deckTurn.getValue()).floatValue());
      return Unit.INSTANCE;
   }

   private static final float WebArtwork$lambda$0(State<Float> $scale$delegate) {
      State $this$getValue$iv = $scale$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final boolean WebArtwork$lambda$1(State<Boolean> $turntableOn$delegate) {
      State $this$getValue$iv = $turntableOn$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean WebArtwork$lambda$2(State<Boolean> $reduceAnimation$delegate) {
      State $this$getValue$iv = $reduceAnimation$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit WebArtwork$lambda$7(
      String $url, boolean $paused, DesktopCanvasArtwork $canvas, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force
   ) {
      WebArtwork($url, $paused, $canvas, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit WebArtworkImage$lambda$12$1$0$0(Animatable $alpha, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha(((Number)$alpha.getValue()).floatValue());
      return Unit.INSTANCE;
   }

   private static final ImageBitmap WebArtworkImage$lambda$2(State<? extends ImageBitmap> $bitmap$delegate) {
      State $this$getValue$iv = $bitmap$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (ImageBitmap)$this$getValue$iv.getValue();
   }

   private static final ImageBitmap WebArtworkImage$lambda$4(MutableState<ImageBitmap> $shown$delegate) {
      State $this$getValue$iv = $shown$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (ImageBitmap)$this$getValue$iv.getValue();
   }

   private static final void WebArtworkImage$lambda$5(MutableState<ImageBitmap> $shown$delegate, ImageBitmap var1) {
      MutableState $this$setValue$iv = $shown$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final ImageBitmap WebArtworkImage$lambda$7(MutableState<ImageBitmap> $outgoing$delegate) {
      State $this$getValue$iv = $outgoing$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (ImageBitmap)$this$getValue$iv.getValue();
   }

   private static final void WebArtworkImage$lambda$8(MutableState<ImageBitmap> $outgoing$delegate, ImageBitmap var1) {
      MutableState $this$setValue$iv = $outgoing$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit WebArtworkImage$lambda$13(
      String $url, int $px, float $maxAlpha, Modifier $modifier, boolean $saturated, int $$changed, int $$default, Composer $composer, int $force
   ) {
      WebArtworkImage($url, $px, $maxAlpha, $modifier, $saturated, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit WebInfo_tJlDC5Y$lambda$0$0$0$0(Song $song, Function1 $onOpenAlbum) {
      String var10000 = $song.getAlbumId();
      if (var10000 != null) {
         $onOpenAlbum.invoke(var10000);
      }

      return Unit.INSTANCE;
   }

   private static final Unit WebInfo_tJlDC5Y$lambda$0$0$1$0$0(Function2 $onOpenArtist, Song $song) {
      $onOpenArtist.invoke($song.getArtistId(), $song.getArtist());
      return Unit.INSTANCE;
   }

   private static final Unit WebInfo_tJlDC5Y$lambda$0$0$1$1$0(Song $song, Function1 $onOpenAlbum) {
      String var10000 = $song.getAlbumId();
      if (var10000 != null) {
         $onOpenAlbum.invoke(var10000);
      }

      return Unit.INSTANCE;
   }

   private static final Unit WebInfo_tJlDC5Y$lambda$1(
      Song $song,
      boolean $liked,
      boolean $signedIn,
      Function0 $onToggleLike,
      Function0 $onOpenMenu,
      Function2 $menu,
      Function1 $onOpenAlbum,
      Function2 $onOpenArtist,
      float $topMargin,
      Modifier $modifier,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      WebInfo_tJlDC5Y/* $VF was: WebInfo-tJlDC5Y */(
         $song,
         $liked,
         $signedIn,
         $onToggleLike,
         $onOpenMenu,
         $menu,
         $onOpenAlbum,
         $onOpenArtist,
         $topMargin,
         $modifier,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final boolean WebLink_vWwED3c$lambda$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit WebLink_vWwED3c$lambda$2(
      String $text,
      long $color,
      long $fontSize,
      long $lineHeight,
      FontWeight $fontWeight,
      boolean $enabled,
      Function0 $onClick,
      Modifier $modifier,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      WebLink_vWwED3c/* $VF was: WebLink-vWwED3c */(
         $text,
         $color,
         $fontSize,
         $lineHeight,
         $fontWeight,
         $enabled,
         $onClick,
         $modifier,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 838721089, startOffset = 33862, endOffset = 34508)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit WebScrubber$lambda$6$1$0$0(
      ClosedFloatingPointRange $transitionWindow, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C:DesktopWebPlayer.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               838721089, $dirty, -1, "com.music.bitchord.desktop.WebScrubber.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopWebPlayer.kt:765)"
            );
         }

         if ($transitionWindow == null) {
            $composer.startReplaceGroup(-1779707820);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-1779707819);
            ComposerKt.sourceInformation($composer, "");
            ClosedFloatingPointRange window = $transitionWindow;
            int var6/* $VF was: $i$a$-let-DesktopWebPlayerKt$WebScrubber$1$2$1$1$1 */ = 0;
            float to = $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */();
            float other$iv = RangesKt.coerceIn(((Number)window.getStart()).floatValue(), 0.0F, 1.0F);
            int var9/* $VF was: $i$f$times-u2uoSUM */ = 0;
            float from = Dp.constructor_impl/* $VF was: constructor-impl */(to * other$iv);
            other$iv = $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */();
            float other$ivx = RangesKt.coerceIn(((Number)window.getEndInclusive()).floatValue(), 0.0F, 1.0F);
            int var11/* $VF was: $i$f$times-u2uoSUMx */ = 0;
            to = Dp.constructor_impl/* $VF was: constructor-impl */(other$iv * other$ivx);
            if (Dp.compareTo_0680j_4/* $VF was: compareTo-0680j_4 */(to, from) > 0) {
               $composer.startReplaceGroup(-716019729);
               ComposerKt.sourceInformation($composer, "769@34144L298");
               Modifier var10000 = SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0F, 1, null);
               other$iv = to;
               float var16/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = from;
               var11/* $VF was: $i$f$times-u2uoSUMx */ = 0;
               BoxKt.Box(
                  BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
                     OffsetKt.offset_VpY3zN4$default/* $VF was: offset-VpY3zN4$default */(
                        SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(
                           var10000,
                           Dp.constructor_impl/* $VF was: constructor-impl */(other$iv - var16/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */)
                        ),
                        from,
                        0.0F,
                        2,
                        null
                     ),
                     WebTertiary,
                     null,
                     2,
                     null
                  ),
                  $composer,
                  0
               );
               $composer.endReplaceGroup();
            } else {
               $composer.startReplaceGroup(-715679535);
               $composer.endReplaceGroup();
            }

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

   private static final Unit WebScrubber$lambda$6$2$0$0(MixPulse $mixPulse, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha(1.0F - $mixPulse.getCover());
      return Unit.INSTANCE;
   }

   private static final Unit WebScrubber$lambda$6$2$2$0(MixPulse $mixPulse, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha($mixPulse.getCover());
      return Unit.INSTANCE;
   }

   private static final Unit WebScrubber$lambda$6$2$3$0(MixPulse $mixPulse, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha(1.0F - $mixPulse.getCover());
      return Unit.INSTANCE;
   }

   private static final boolean WebScrubber$lambda$1(State<Boolean> $overHit$delegate) {
      State $this$getValue$iv = $overHit$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Float WebScrubber$lambda$3(MutableState<Float> $scrub$delegate) {
      State $this$getValue$iv = $scrub$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Float)$this$getValue$iv.getValue();
   }

   private static final void WebScrubber$lambda$4(MutableState<Float> $scrub$delegate, Float var1) {
      MutableState $this$setValue$iv = $scrub$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final float WebScrubber$lambda$5(State<Float> $focus$delegate) {
      State $this$getValue$iv = $focus$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final Unit WebScrubber$lambda$7(
      PlaybackPosition $position,
      long $durationMs,
      ClosedFloatingPointRange $transitionWindow,
      MixPulse $mixPulse,
      Song $song,
      boolean $isLoading,
      Function0 $onOpenTrackInfo,
      Function1 $onSeek,
      Modifier $modifier,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      WebScrubber(
         $position,
         $durationMs,
         $transitionWindow,
         $mixPulse,
         $song,
         $isLoading,
         $onOpenTrackInfo,
         $onSeek,
         $modifier,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit WebTransport_Kp3ePZc$lambda$1(
      boolean $isPlaying,
      boolean $isLoading,
      boolean $previousEnabled,
      boolean $nextEnabled,
      boolean $shuffleEnabled,
      DesktopRepeatMode $repeatMode,
      Function0 $onPlayPause,
      Function0 $onPrevious,
      Function0 $onNext,
      Function0 $onToggleShuffle,
      Function0 $onCycleRepeat,
      float $topMargin,
      Modifier $modifier,
      int $$changed,
      int $$changed1,
      int $$default,
      Composer $composer,
      int $force
   ) {
      WebTransport_Kp3ePZc/* $VF was: WebTransport-Kp3ePZc */(
         $isPlaying,
         $isLoading,
         $previousEnabled,
         $nextEnabled,
         $shuffleEnabled,
         $repeatMode,
         $onPlayPause,
         $onPrevious,
         $onNext,
         $onToggleShuffle,
         $onCycleRepeat,
         $topMargin,
         $modifier,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit WebTransportButton_LFFoFBE$lambda$5$0(boolean $enabled, State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setScaleX(WebTransportButton_LFFoFBE$lambda$4($scale$delegate));
      $this$graphicsLayer.setScaleY(WebTransportButton_LFFoFBE$lambda$4($scale$delegate));
      $this$graphicsLayer.setAlpha($enabled ? 1.0F : 0.4F);
      return Unit.INSTANCE;
   }

   private static final boolean WebTransportButton_LFFoFBE$lambda$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean WebTransportButton_LFFoFBE$lambda$2(State<Boolean> $isPressed$delegate) {
      State $this$getValue$iv = $isPressed$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final long WebTransportButton_LFFoFBE$lambda$3(State<Color> $bg$delegate) {
      State $this$getValue$iv = $bg$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Color)$this$getValue$iv.getValue()).unbox_impl/* $VF was: unbox-impl */();
   }

   private static final float WebTransportButton_LFFoFBE$lambda$4(State<Float> $scale$delegate) {
      State $this$getValue$iv = $scale$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final Unit WebTransportButton_LFFoFBE$lambda$7(
      ImageVector $icon,
      float $size,
      float $iconSize,
      long $tint,
      String $contentDescription,
      boolean $enabled,
      Function0 $onClick,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      WebTransportButton_LFFoFBE/* $VF was: WebTransportButton-LFFoFBE */(
         $icon, $size, $iconSize, $tint, $contentDescription, $enabled, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final boolean WebCornerButton_osbwsH8$lambda$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final long WebCornerButton_osbwsH8$lambda$2(State<Color> $bg$delegate) {
      State $this$getValue$iv = $bg$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Color)$this$getValue$iv.getValue()).unbox_impl/* $VF was: unbox-impl */();
   }

   private static final long WebCornerButton_osbwsH8$lambda$3(State<Color> $tint$delegate) {
      State $this$getValue$iv = $tint$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Color)$this$getValue$iv.getValue()).unbox_impl/* $VF was: unbox-impl */();
   }

   private static final Unit WebCornerButton_osbwsH8$lambda$5(
      ImageVector $icon,
      String $contentDescription,
      float $iconSize,
      Function0 $onClick,
      Modifier $modifier,
      boolean $pressed,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      WebCornerButton_osbwsH8/* $VF was: WebCornerButton-osbwsH8 */(
         $icon, $contentDescription, $iconSize, $onClick, $modifier, $pressed, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final boolean WebCircleButton$lambda$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit WebCircleButton$lambda$3(
      ImageVector $icon, String $contentDescription, Function0 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force
   ) {
      WebCircleButton($icon, $contentDescription, $onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit WebVolumeSlider_ww6aTOc$lambda$4$0(long $trackColor, float $value, DrawScope $this$Canvas) {
      Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
      int $this$dp$iv = 4;
      int $i$f$getDp = 0;
      float trackHeight = $this$Canvas.toPx_0680j_4/* $VF was: toPx-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
      long var21/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      int var8/* $VF was: $i$f$getHeight-impl */ = 0;
      long value$iv$iv = var21/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
      int $i$f$unpackFloat2 = 0;
      int bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
      int $i$f$floatFromBits = 0;
      float top = (Float.intBitsToFloat(bits$iv$iv$iv) - trackHeight) / 2.0F;
      float x$iv = trackHeight / 2.0F;
      float y$iv = x$iv;
      int $i$f$CornerRadius = 0;
      float var45 = x$iv;
      float val2$iv$iv = y$iv;
      $i$f$floatFromBits = 0;
      long v1$iv$iv = Float.floatToRawIntBits(var45);
      long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
      long radius = CornerRadius.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);
      float var24 = 0.0F;
      float y$ivx = top;
      $i$f$CornerRadius = 0;
      float var46 = var24;
      float val2$iv$ivx = y$ivx;
      $i$f$floatFromBits = 0;
      v1$iv$iv = Float.floatToRawIntBits(var46);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivx);
      long var10002 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);
      long var25/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      $i$f$CornerRadius = 0;
      long value$iv$ivx = var25/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */;
      $i$f$floatFromBits = 0;
      int bits$iv$iv$ivx = (int)(value$iv$ivx >> 32);
      int $i$f$floatFromBitsx = 0;
      float var26 = Float.intBitsToFloat(bits$iv$iv$ivx);
      float height$iv = trackHeight;
      $i$f$CornerRadius = 0;
      float var48 = var26;
      float val2$iv$ivxx = height$iv;
      $i$f$floatFromBits = 0;
      v1$iv$iv = Float.floatToRawIntBits(var48);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivxx);
      DrawScope.drawRoundRect_u_Aw5IA$default/* $VF was: drawRoundRect-u-Aw5IA$default */(
         $this$Canvas,
         $trackColor,
         var10002,
         Size.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L),
         radius,
         null,
         0.0F,
         null,
         0,
         240,
         null
      );
      value$iv$iv = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      $i$f$unpackFloat2 = 0;
      long value$iv$ivxx = value$iv$iv;
      int $i$f$unpackFloat1 = 0;
      $i$f$floatFromBitsx = (int)(value$iv$ivxx >> 32);
      int $i$f$floatFromBitsxx = 0;
      float fill = Float.intBitsToFloat($i$f$floatFromBitsx) * RangesKt.coerceIn($value, 0.0F, 1.0F);
      if (fill > 0.0F) {
         long var10001 = WebPrimary;
         float var32 = 0.0F;
         float y$ivxx = top;
         $i$f$unpackFloat2 = 0;
         float var62 = var32;
         float val2$iv$ivxxx = y$ivxx;
         int $i$f$packFloats = 0;
         long v1$iv$ivx = Float.floatToRawIntBits(var62);
         long v2$iv$ivx = Float.floatToRawIntBits(val2$iv$ivxxx);
         var10002 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivx << 32 | v2$iv$ivx & 4294967295L);
         float var33 = RangesKt.coerceAtLeast(fill, trackHeight);
         float height$ivx = trackHeight;
         $i$f$unpackFloat2 = 0;
         float var63 = var33;
         float val2$iv$ivxxxx = height$ivx;
         int $i$f$packFloatsx = 0;
         long v1$iv$ivxx = Float.floatToRawIntBits(var63);
         v2$iv$ivx = Float.floatToRawIntBits(val2$iv$ivxxxx);
         DrawScope.drawRoundRect_u_Aw5IA$default/* $VF was: drawRoundRect-u-Aw5IA$default */(
            $this$Canvas,
            var10001,
            var10002,
            Size.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxx << 32 | v2$iv$ivx & 4294967295L),
            radius,
            null,
            0.0F,
            null,
            0,
            240,
            null
         );
      }

      float var109 = trackHeight / 2.0F;
      long var40/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivxx */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      bits$iv$iv$iv = 0;
      long value$iv$ivxxx = var40/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivxx */;
      $i$f$floatFromBitsx = 0;
      int bits$iv$iv$ivxx = (int)(value$iv$ivxxx >> 32);
      int $i$f$floatFromBitsxxx = 0;
      float thumbX = RangesKt.coerceIn(fill, var109, Float.intBitsToFloat(bits$iv$iv$ivxx) - trackHeight / 2.0F);
      long var110 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
         Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.25F, 0.0F, 0.0F, 0.0F, 14, null
      );
      $i$f$CornerRadius = 7;
      $i$f$unpackFloat2 = 0;
      float var113 = $this$Canvas.toPx_0680j_4/* $VF was: toPx-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$CornerRadius));
      float var42 = thumbX;
      long var53/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivxxx */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      $i$f$floatFromBits = 0;
      v1$iv$iv = var53/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivxxx */;
      int $i$f$unpackFloat2x = 0;
      $i$f$floatFromBitsxxx = (int)(v1$iv$iv & 4294967295L);
      int $i$f$floatFromBitsxxxx = 0;
      float y$ivxx = Float.intBitsToFloat($i$f$floatFromBitsxxx) / 2.0F;
      bits$iv$iv$iv = 0;
      float var75 = var42;
      float val2$iv$ivxxx = y$ivxx;
      $i$f$floatFromBitsx = 0;
      v2$iv$iv = Float.floatToRawIntBits(var75);
      long v2$iv$ivx = Float.floatToRawIntBits(val2$iv$ivxxx);
      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
         $this$Canvas,
         var110,
         var113,
         Offset.constructor_impl/* $VF was: constructor-impl */(v2$iv$iv << 32 | v2$iv$ivx & 4294967295L),
         0.0F,
         null,
         null,
         0,
         120,
         null
      );
      long var111 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
      $i$f$CornerRadius = 6;
      $i$f$unpackFloat2 = 0;
      float var114 = $this$Canvas.toPx_0680j_4/* $VF was: toPx-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$CornerRadius));
      float var44 = thumbX;
      long var56/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivxxxx */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      $i$f$floatFromBits = 0;
      v1$iv$iv = var56/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivxxxx */;
      int $i$f$unpackFloat2xx = 0;
      $i$f$floatFromBitsxxx = (int)(v1$iv$iv & 4294967295L);
      $i$f$floatFromBitsxxxx = 0;
      float y$ivxxx = Float.intBitsToFloat($i$f$floatFromBitsxxx) / 2.0F;
      bits$iv$iv$iv = 0;
      float var77 = var44;
      float val2$iv$ivxxxx = y$ivxxx;
      $i$f$floatFromBitsx = 0;
      v2$iv$iv = Float.floatToRawIntBits(var77);
      long v2$iv$ivxx = Float.floatToRawIntBits(val2$iv$ivxxxx);
      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
         $this$Canvas,
         var111,
         var114,
         Offset.constructor_impl/* $VF was: constructor-impl */(v2$iv$iv << 32 | v2$iv$ivxx & 4294967295L),
         0.0F,
         null,
         null,
         0,
         120,
         null
      );
      return Unit.INSTANCE;
   }

   private static final float WebVolumeSlider_ww6aTOc$lambda$0(State<Float> $currentValue$delegate) {
      State $this$getValue$iv = $currentValue$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final Function1<Float, Unit> WebVolumeSlider_ww6aTOc$lambda$1(State<? extends Function1<? super Float, Unit>> $currentChange$delegate) {
      State $this$getValue$iv = $currentChange$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Function1<Float, Unit>)$this$getValue$iv.getValue();
   }

   private static final Unit WebVolumeSlider_ww6aTOc$lambda$5(
      float $value, Function1 $onValueChange, Modifier $modifier, long $trackColor, int $$changed, int $$default, Composer $composer, int $force
   ) {
      WebVolumeSlider_ww6aTOc/* $VF was: WebVolumeSlider-ww6aTOc */(
         $value, $onValueChange, $modifier, $trackColor, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   static {
      int $this$dp$iv = 80;
      int $i$f$getDp = 0;
      QUEUE_MASK_BOTTOM = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
   }
}
