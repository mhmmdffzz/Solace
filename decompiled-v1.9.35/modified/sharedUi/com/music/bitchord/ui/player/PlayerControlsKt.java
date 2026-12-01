package com.music.bitchord.ui.player;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.AnimationModifierKt;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical;
import androidx.compose.foundation.layout.Arrangement.Vertical;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons.Rounded;
import androidx.compose.material.icons.rounded.HeadphonesKt;
import androidx.compose.material.icons.rounded.PersonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotLongStateKt;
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
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.ColorFilter.Companion;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.Placeable.PlacementScope;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.TextMeasurerHelperKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.music.bitchord.data.NerdStats;
import com.music.bitchord.data.NerdStats.Snapshot;
import com.music.bitchord.data.listentogether.PartyMember;
import com.music.bitchord.data.model.ArtistCredit;
import com.music.bitchord.data.model.CreditSegment;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.data.settings.AudioQuality;
import com.music.bitchord.data.settings.MixBlend;
import com.music.bitchord.data.settings.SmartAnalysis;
import com.music.bitchord.data.settings.TrackAnalysisState;
import com.music.bitchord.sharedui.resources.Drawable0_commonMainKt;
import com.music.bitchord.sharedui.resources.Res;
import com.music.bitchord.sharedui.resources.String0_commonMainKt;
import com.music.bitchord.sharedui.resources.String1_commonMainKt;
import com.music.bitchord.ui.haptics.Haptic;
import com.music.bitchord.ui.haptics.Haptics;
import com.music.bitchord.ui.haptics.Haptics_jvmKt;
import com.music.bitchord.ui.icons.BitChordIcons;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.compose.resources.ImageResourcesKt;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u008e\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u001a\u001f\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0002\u0010\b\u001a?\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a¯\u0001\u0010\u0016\u001a\u00020\n2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\r2\u0006\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001b2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\r2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\u001b2\b\b\u0002\u0010&\u001a\u00020\u001b2\u001e\b\u0002\u0010'\u001a\u0018\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\n0!¢\u0006\u0002\b)¢\u0006\u0002\b*H\u0001¢\u0006\u0004\b+\u0010,\u001a\u001f\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020/2\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0003¢\u0006\u0002\u00100\u001a9\u00102\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u001b2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\rH\u0007¢\u0006\u0002\u00105\u001a\u001f\u00106\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0001¢\u0006\u0002\u00107\u001aa\u00108\u001a\u00020\n2\u0006\u00109\u001a\u00020\u001b2\u0006\u00103\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020\u001b2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\n0\r2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\n0\r2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\n0\r2\b\b\u0002\u0010?\u001a\u00020\u001bH\u0001¢\u0006\u0002\u0010@\u001a=\u0010F\u001a\u00020\n2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00180\r2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0!2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0001¢\u0006\u0002\u0010J\u001a¯\u0001\u0010K\u001a\u00020\n2\u0006\u0010L\u001a\u00020\u001b2\u0006\u0010M\u001a\u00020\u001b2\u0006\u0010N\u001a\u00020\u001b2\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020\u001b2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\n0\r2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\n0\r2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\n0\r2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\n0\r2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\n0\r2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\n0\r2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\n0\r2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\n0\r2\b\b\u0002\u0010Z\u001a\u00020\u001bH\u0001¢\u0006\u0002\u0010[\u001aU\u0010\\\u001a\u00020\n2\u0006\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\r2\b\b\u0002\u0010`\u001a\u00020\u001b2\b\b\u0002\u0010a\u001a\u00020B2\b\b\u0002\u0010b\u001a\u00020$2\b\b\u0002\u0010c\u001a\u00020dH\u0001¢\u0006\u0004\be\u0010f\u001aS\u0010h\u001a\u00020\n2\u0006\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u00020\u00042\u0006\u0010i\u001a\u00020B2\b\b\u0002\u0010j\u001a\u00020B2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\r2\b\b\u0002\u0010k\u001a\u00020\u001b2\b\b\u0002\u0010c\u001a\u00020dH\u0003¢\u0006\u0004\bl\u0010m\u001a\u0015\u0010v\u001a\u00020B2\u0006\u0010w\u001a\u00020PH\u0002¢\u0006\u0002\u0010x\u001a5\u0010y\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u001c\u0010z\u001a\u0018\u0012\u0004\u0012\u00020{\u0012\u0004\u0012\u00020\n0!¢\u0006\u0002\b)¢\u0006\u0002\b*H\u0003¢\u0006\u0002\u0010|\u001a\r\u0010}\u001a\u00020\nH\u0003¢\u0006\u0002\u0010~\u001a;\u0010\u007f\u001a\u00020\n2\r\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\r2\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\r2\r\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0003¢\u0006\u0003\u0010\u0083\u0001\u001a\u008e\u0001\u0010\u0084\u0001\u001a\u00020\n2\u0006\u0010_\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\r2\n\b\u0002\u0010]\u001a\u0004\u0018\u00010^2\t\b\u0002\u0010\u0085\u0001\u001a\u00020B2\u000b\b\u0002\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00042\u000b\b\u0002\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00042\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u001b2\b\b\u0002\u0010c\u001a\u00020d2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\t\b\u0002\u0010\u0089\u0001\u001a\u00020\u00012\t\b\u0002\u0010\u008a\u0001\u001a\u00020BH\u0003¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a7\u0010\u008d\u0001\u001a\u00020\n2\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00042\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\n0\r2\r\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0001¢\u0006\u0003\u0010\u008f\u0001\u001a\u000f\u0010\u0090\u0001\u001a\u00030\u0091\u0001*\u00030\u0092\u0001H\u0002\u001a\u000f\u0010\u0093\u0001\u001a\u00020\u001bH\u0001¢\u0006\u0003\u0010\u0094\u0001\u001a\u0010\u0010\u0095\u0001\u001a\u00030\u0091\u0001H\u0003¢\u0006\u0003\u0010\u0096\u0001\u001aj\u0010\u0097\u0001\u001a\u00020\n2\b\u0010]\u001a\u0004\u0018\u00010^2\u0006\u0010_\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\r2\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u001b2\b\b\u0002\u0010c\u001a\u00020d2\u000b\b\u0002\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00042\t\b\u0002\u0010\u0085\u0001\u001a\u00020B2\t\b\u0002\u0010\u0089\u0001\u001a\u00020\u0001H\u0003¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a-\u0010\u009a\u0001\u001a\u00020\u0013*\u00020\u00132\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u00042\u0013\u0010\u009c\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0!H\u0000\u001a{\u0010£\u0001\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010¤\u0001\u001a\u00030¥\u00012\u0007\u0010¦\u0001\u001a\u00020$2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010k\u001a\u00020\u001b2\t\b\u0002\u0010§\u0001\u001a\u00020\u00012\u0016\b\u0002\u0010¨\u0001\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\r¢\u0006\u0002\b)2\u0015\b\u0002\u0010©\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\n0!H\u0001¢\u0006\u0006\bª\u0001\u0010«\u0001\u001a-\u0010¬\u0001\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010¤\u0001\u001a\u00030¥\u00012\u0007\u0010¦\u0001\u001a\u00020$H\u0003¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u009f\u0001\u0010¯\u0001\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u000f\u0010°\u0001\u001a\n\u0012\u0005\u0012\u00030²\u00010±\u00012\b\u0010¤\u0001\u001a\u00030¥\u00012\u0007\u0010¦\u0001\u001a\u00020$2@\u0010³\u0001\u001a;\u0012\u0018\u0012\u0016\u0018\u00010\u0004¢\u0006\u000f\bµ\u0001\u0012\n\b¶\u0001\u0012\u0005\b\b(\u009b\u0001\u0012\u0016\u0012\u00140\u0004¢\u0006\u000f\bµ\u0001\u0012\n\b¶\u0001\u0012\u0005\b\b(¶\u0001\u0012\u0004\u0012\u00020\n0´\u00012\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010k\u001a\u00020\u001b2\t\b\u0002\u0010§\u0001\u001a\u00020\u0001H\u0001¢\u0006\u0006\b·\u0001\u0010¸\u0001\u001aw\u0010¹\u0001\u001a\u00020\n2\u000e\u0010w\u001a\n\u0012\u0005\u0012\u00030º\u00010±\u00012\b\u0010¤\u0001\u001a\u00030¥\u00012\u0007\u0010¦\u0001\u001a\u00020$2@\u0010³\u0001\u001a;\u0012\u0018\u0012\u0016\u0018\u00010\u0004¢\u0006\u000f\bµ\u0001\u0012\n\b¶\u0001\u0012\u0005\b\b(\u009b\u0001\u0012\u0016\u0012\u00140\u0004¢\u0006\u000f\bµ\u0001\u0012\n\b¶\u0001\u0012\u0005\b\b(¶\u0001\u0012\u0004\u0012\u00020\n0´\u0001H\u0003¢\u0006\u0006\b»\u0001\u0010¼\u0001\u001a\u001b\u0010½\u0001\u001a\u00020\n2\u0007\u0010¦\u0001\u001a\u00020$H\u0001¢\u0006\u0006\b¾\u0001\u0010¿\u0001\u001a\u001f\u0010À\u0001\u001a\u00020\u0013*\u00020\u00132\u0007\u0010Á\u0001\u001a\u00020BH\u0000¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0012\u0010Ä\u0001\u001a\u00020\u00042\u0007\u0010Å\u0001\u001a\u00020\u0001H\u0002\u001aT\u0010Æ\u0001\u001a\u00020\n2\u0006\u00103\u001a\u00020\u001b2\u0007\u0010Ç\u0001\u001a\u00020\u001b2\u0007\u0010È\u0001\u001a\u00020\u001b2\b\u0010É\u0001\u001a\u00030Ê\u00012\n\u0010Ë\u0001\u001a\u0005\u0018\u00010Ì\u00012\t\u0010Í\u0001\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0003¢\u0006\u0003\u0010Î\u0001\u001ah\u0010Ï\u0001\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0007\u0010Ð\u0001\u001a\u00020\u001b2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010]\u001a\u00020^2\f\b\u0002\u0010Ñ\u0001\u001a\u0005\u0018\u00010Ò\u00012\t\b\u0002\u0010Ó\u0001\u001a\u00020B2\t\b\u0002\u0010Ô\u0001\u001a\u00020B2\u000b\b\u0002\u0010Í\u0001\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001\u001a$\u0010×\u0001\u001a\u00020\n2\t\u0010Í\u0001\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0003¢\u0006\u0003\u0010Ø\u0001\u001a\u001b\u0010Ù\u0001\u001a\u0004\u0018\u00010$2\u000e\u0010Ú\u0001\u001a\t\u0012\u0004\u0012\u00020$0±\u0001H\u0002\u001a\u001a\u0010Û\u0001\u001a\u00020$2\t\u0010Í\u0001\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0003\u0010Ü\u0001\u001aF\u0010Ý\u0001\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010¤\u0001\u001a\u00030¥\u00012\t\b\u0002\u0010Þ\u0001\u001a\u00020\u00182\t\b\u0002\u0010¦\u0001\u001a\u00020$H\u0003¢\u0006\u0006\bß\u0001\u0010à\u0001\u001a\u0016\u0010á\u0001\u001a\u0004\u0018\u00010\u0004*\u00030Ì\u0001H\u0003¢\u0006\u0003\u0010â\u0001\u001a\u0016\u0010ã\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010ä\u0001\u001a\u0004\u0018\u00010\u0004H\u0002\u001a\u0014\u0010å\u0001\u001a\u00020\u0004*\u00030æ\u0001H\u0003¢\u0006\u0003\u0010ç\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00101\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010A\u001a\u00020BX\u0080\u0004¢\u0006\n\n\u0002\u0010E\u001a\u0004\bC\u0010D\"\u000e\u0010g\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010n\u001a\u00020BX\u0082\u0004¢\u0006\u0004\n\u0002\u0010E\"\u0010\u0010o\u001a\u00020BX\u0082\u0004¢\u0006\u0004\n\u0002\u0010E\"\u0010\u0010p\u001a\u00020BX\u0082\u0004¢\u0006\u0004\n\u0002\u0010E\"\u0010\u0010q\u001a\u00020BX\u0082\u0004¢\u0006\u0004\n\u0002\u0010E\"\u0010\u0010r\u001a\u00020BX\u0082\u0004¢\u0006\u0004\n\u0002\u0010E\"\u0010\u0010s\u001a\u00020BX\u0082\u0004¢\u0006\u0004\n\u0002\u0010E\"\u0010\u0010t\u001a\u00020BX\u0082\u0004¢\u0006\u0004\n\u0002\u0010E\"\u0010\u0010u\u001a\u00020BX\u0082\u0004¢\u0006\u0004\n\u0002\u0010E\"\u0010\u0010\u009d\u0001\u001a\u00030\u009e\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000f\u0010\u009f\u0001\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u0011\u0010 \u0001\u001a\u00020BX\u0082\u0004¢\u0006\u0004\n\u0002\u0010E\"\u000f\u0010¡\u0001\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000f\u0010¢\u0001\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006è\u0001²\u0006\u000b\u0010é\u0001\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\u000b\u0010ê\u0001\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\f\u0010ë\u0001\u001a\u00030Ê\u0001X\u008a\u0084\u0002²\u0006\f\u0010ì\u0001\u001a\u00030Ê\u0001X\u008a\u0084\u0002²\u0006\r\u0010í\u0001\u001a\u0004\u0018\u00010\u001bX\u008a\u0084\u0002²\u0006\u000e\u0010Ë\u0001\u001a\u0005\u0018\u00010Ì\u0001X\u008a\u0084\u0002²\u0006\u0012\u0010î\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040ï\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010ð\u0001\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\u000e\u0010Ë\u0001\u001a\u0005\u0018\u00010Ì\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010ñ\u0001\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\f\u0010ò\u0001\u001a\u00030ó\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010ô\u0001\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\u000b\u0010õ\u0001\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\u000b\u0010ö\u0001\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\u000b\u0010÷\u0001\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\f\u0010ø\u0001\u001a\u00030ù\u0001X\u008a\u0084\u0002²\u0006\u000e\u0010Ë\u0001\u001a\u0005\u0018\u00010Ì\u0001X\u008a\u0084\u0002",
   d2 = {
         "SHUFFLE_TAP_WINDOW_MS",
         "",
         "AUTOPLAY_TAP_WINDOW_MS",
         "playbackOriginText",
         "",
         "song",
         "Lcom/music/bitchord/data/model/Song;",
         "playedBy",
         "(Lcom/music/bitchord/data/model/Song;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;",
         "PlaybackOriginCaption",
         "",
         "text",
         "onClick",
         "Lkotlin/Function0;",
         "textAlign",
         "Landroidx/compose/ui/text/style/TextAlign;",
         "contentPadding",
         "Landroidx/compose/foundation/layout/PaddingValues;",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "PlaybackOriginCaption-D30ufTU",
         "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "PlayerScrubber",
         "shown",
         "",
         "durationMs",
         "loading",
         "",
         "mixing",
         "transitionWindow",
         "Lkotlin/ranges/ClosedFloatingPointRange;",
         "slowMixPulse",
         "onScrub",
         "Lkotlin/Function1;",
         "onScrubFinished",
         "timeTint",
         "Landroidx/compose/ui/graphics/Color;",
         "hairlineBar",
         "timesFlankBar",
         "centerLabel",
         "Landroidx/compose/foundation/layout/BoxScope;",
         "Landroidx/compose/runtime/Composable;",
         "Lkotlin/ExtensionFunctionType;",
         "PlayerScrubber-lkKS2i0",
         "(Lkotlin/jvm/functions/Function0;JZZLkotlin/ranges/ClosedFloatingPointRange;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;JZZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V",
         "MixingLabel",
         "pulse",
         "Lcom/music/bitchord/ui/player/MixPulse;",
         "(Lcom/music/bitchord/ui/player/MixPulse;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "MIXING_LABEL_REST",
         "PlaybackQualityLabel",
         "isLoading",
         "onOpenTrackInfo",
         "(Lcom/music/bitchord/data/model/Song;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V",
         "SleeveNerdStats",
         "(Lcom/music/bitchord/data/model/Song;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "TransportRow",
         "isPlaying",
         "previousEnabled",
         "nextEnabled",
         "onPrevious",
         "onPlayPause",
         "onNext",
         "compact",
         "(ZZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V",
         "VOLUME_ROW_HEIGHT",
         "Landroidx/compose/ui/unit/Dp;",
         "getVOLUME_ROW_HEIGHT",
         "()F",
         "F",
         "VolumeRow",
         "value",
         "onValueChange",
         "onValueChangeFinished",
         "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "PlayerActionRow",
         "lyricsOpen",
         "queueOpen",
         "shuffleEnabled",
         "repeatMode",
         "",
         "autoplayEnabled",
         "onToggleLyrics",
         "onToggleQueue",
         "onToggleShuffle",
         "onCycleRepeat",
         "onToggleAutoplay",
         "onOpenOutput",
         "onListenTogether",
         "onOpenListenTogetherMembers",
         "showLyricsAndQueue",
         "(ZZZIZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;III)V",
         "CircleGlyph",
         "icon",
         "Landroidx/compose/ui/graphics/vector/ImageVector;",
         "contentDescription",
         "active",
         "diameter",
         "tint",
         "haptic",
         "Lcom/music/bitchord/ui/haptics/Haptic;",
         "CircleGlyph-gXMAzVA",
         "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZFJLcom/music/bitchord/ui/haptics/Haptic;Landroidx/compose/runtime/Composer;II)V",
         "CIRCLE_GLYPH_SHARE",
         "TransportGlyph",
         "size",
         "touchSize",
         "enabled",
         "TransportGlyph-aC-nel8",
         "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;FFLkotlin/jvm/functions/Function0;ZLcom/music/bitchord/ui/haptics/Haptic;Landroidx/compose/runtime/Composer;II)V",
         "PLAYER_SKIP_ICON_SIZE",
         "PLAYER_SKIP_TOUCH_SIZE",
         "BOTTOM_ACTION_SIZE",
         "PILL_SEGMENT_WIDTH",
         "PILL_SEGMENT_WIDTH_TRIPLE",
         "PILL_HEADPHONES_SIZE",
         "PILL_PARTY_SIZE",
         "PILL_ICON_SIZE",
         "pillWidth",
         "segments",
         "(I)F",
         "Pill",
         "content",
         "Landroidx/compose/foundation/layout/RowScope;",
         "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V",
         "PillDivider",
         "(Landroidx/compose/runtime/Composer;I)V",
         "OutputPartyPill",
         "onOutput",
         "onParty",
         "onOpenMembers",
         "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "PillSegment",
         "iconSize",
         "label",
         "trailingLabel",
         "highlighted",
         "tapWindowMs",
         "width",
         "PillSegment-UvvLjgE",
         "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/vector/ImageVector;FLjava/lang/String;Ljava/lang/String;ZLcom/music/bitchord/ui/haptics/Haptic;ZJFLandroidx/compose/runtime/Composer;III)V",
         "OutputCaption",
         "accountName",
         "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "badge",
         "Lcom/music/bitchord/ui/player/PartyBadge;",
         "Lcom/music/bitchord/ui/player/PartyUi;",
         "rememberControlsLocked",
         "(Landroidx/compose/runtime/Composer;I)Z",
         "rememberPartyBadge",
         "(Landroidx/compose/runtime/Composer;I)Lcom/music/bitchord/ui/player/PartyBadge;",
         "BottomGlyph",
         "BottomGlyph-0vH8DBg",
         "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZLcom/music/bitchord/ui/haptics/Haptic;Ljava/lang/String;FJLandroidx/compose/runtime/Composer;II)V",
         "opensPage",
         "browseId",
         "onOpen",
         "LinkPressShape",
         "Landroidx/compose/foundation/shape/RoundedCornerShape;",
         "MARQUEE_DP_PER_SEC",
         "MARQUEE_GAP",
         "MARQUEE_REST_MS",
         "MARQUEE_ARTIST_STAGGER_MS",
         "MarqueeText",
         "style",
         "Landroidx/compose/ui/text/TextStyle;",
         "color",
         "startDelayMillis",
         "leading",
         "onOverflowChange",
         "MarqueeText-lVb_Clg",
         "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;JLandroidx/compose/ui/Modifier;ZJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V",
         "MarqueeLine",
         "MarqueeLine-XO-JAsU",
         "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;JLandroidx/compose/runtime/Composer;I)V",
         "ArtistCreditsMarquee",
         "credits",
         "",
         "Lcom/music/bitchord/data/model/ArtistCredit;",
         "onOpenArtist",
         "Lkotlin/Function2;",
         "Lkotlin/ParameterName;",
         "name",
         "ArtistCreditsMarquee-8r3B23s",
         "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/ui/text/TextStyle;JLkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZJLandroidx/compose/runtime/Composer;II)V",
         "CreditLine",
         "Lcom/music/bitchord/data/model/CreditSegment;",
         "CreditLine-FNF3uiM",
         "(Ljava/util/List;Landroidx/compose/ui/text/TextStyle;JLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V",
         "ExplicitBadge",
         "ExplicitBadge-ek8zF_U",
         "(JLandroidx/compose/runtime/Composer;I)V",
         "bleedHorizontally",
         "gutter",
         "bleedHorizontally-3ABfNKs",
         "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;",
         "formatTime",
         "ms",
         "LosslessOrStats",
         "stillRacing",
         "losslessRequested",
         "effectiveQuality",
         "Lcom/music/bitchord/data/settings/AudioQuality;",
         "nerdStats",
         "Lcom/music/bitchord/data/NerdStats$Snapshot;",
         "artworkUrl",
         "(ZZZLcom/music/bitchord/data/settings/AudioQuality;Lcom/music/bitchord/data/NerdStats$Snapshot;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "LosslessLabel",
         "animated",
         "iconPainter",
         "Landroidx/compose/ui/graphics/painter/Painter;",
         "iconWidth",
         "iconHeight",
         "LosslessLabel-1tP8Re8",
         "(Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/vector/ImageVector;Landroidx/compose/ui/graphics/painter/Painter;FFLjava/lang/String;Landroidx/compose/runtime/Composer;II)V",
         "DolbyAtmosLabel",
         "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "artworkBadgeColor",
         "colors",
         "rememberArtworkSyncColor",
         "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)J",
         "ShimmerText",
         "baseAlpha",
         "ShimmerText-yrwZFoE",
         "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;FJLandroidx/compose/runtime/Composer;II)V",
         "describe",
         "(Lcom/music/bitchord/data/NerdStats$Snapshot;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;",
         "codecLabel",
         "mimeType",
         "localizedLabel",
         "Lcom/music/bitchord/data/settings/TrackAnalysisState;",
         "(Lcom/music/bitchord/data/settings/TrackAnalysisState;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;",
         "sharedUi",
         "reduceAnimation",
         "mixingShown",
         "wifiQuality",
         "cellularQuality",
         "metered",
         "racingLossless",
         "",
         "showNerdStats",
         "smartFadeOn",
         "smartAnalysis",
         "Lcom/music/bitchord/data/settings/SmartAnalysis;",
         "inParty",
         "discAlpha",
         "alpha",
         "hover",
         "outputFormat",
         "Lcom/music/bitchord/ui/player/OutputFormatUi;"
   }
)
@SourceDebugExtension(
   "SMAP\nPlayerControls.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerControls.kt\ncom/music/bitchord/ui/player/PlayerControlsKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 11 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 12 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 13 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 14 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 15 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 16 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 17 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 18 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 19 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 20 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 21 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 22 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1973:1\n30#2:1974\n30#2:2311\n30#2:3173\n30#2:3177\n30#2:3184\n30#2:3188\n53#3,3:1975\n53#3,3:2312\n80#3:3033\n85#3:3041\n85#3:3049\n80#3:3105\n85#3:3113\n85#3:3115\n60#3:3171\n53#3,3:3174\n53#3,3:3178\n60#3:3182\n53#3,3:3185\n53#3,3:3189\n1128#4,6:1978\n1128#4,6:1984\n1128#4,6:2124\n1128#4,6:2238\n1128#4,6:2288\n1128#4,6:2294\n1128#4,3:2300\n1131#4,3:2308\n1128#4,6:2464\n1128#4,6:2470\n1128#4,6:2511\n1128#4,6:2517\n1128#4,6:2598\n1128#4,6:2604\n1128#4,6:2610\n1128#4,6:2616\n1128#4,6:2658\n1128#4,3:2666\n1131#4,3:2674\n1128#4,3:2677\n1131#4,3:2685\n1128#4,6:2689\n1128#4,6:2695\n1128#4,6:2701\n1128#4,6:2707\n1128#4,6:2748\n1128#4,6:2793\n1128#4,6:2836\n1128#4,6:2883\n1128#4,6:2889\n1128#4,6:2909\n1128#4,6:2915\n1128#4,6:2976\n1128#4,6:3034\n1128#4,6:3042\n1128#4,6:3050\n1128#4,6:3056\n1128#4,6:3062\n1128#4,6:3106\n1128#4,6:3116\n1128#4,6:3122\n1128#4,6:3128\n87#5:1990\n84#5,9:1991\n94#5:2287\n87#5:2315\n84#5,9:2316\n94#5:2350\n81#6,6:2000\n88#6,6:2015\n81#6,6:2029\n88#6,6:2044\n81#6,6:2061\n88#6,6:2076\n96#6:2085\n96#6:2089\n81#6,6:2102\n88#6,6:2117\n81#6,6:2140\n88#6,6:2155\n96#6:2164\n96#6:2168\n81#6,6:2181\n88#6,6:2196\n81#6,6:2212\n88#6,6:2227\n96#6:2236\n81#6,6:2254\n88#6,6:2269\n96#6:2278\n96#6:2282\n96#6:2286\n81#6,6:2325\n88#6,6:2340\n96#6:2349\n81#6,6:2360\n88#6,6:2375\n81#6,6:2391\n88#6,6:2406\n96#6:2417\n96#6:2421\n81#6,6:2433\n88#6,6:2448\n96#6:2461\n81#6,6:2485\n88#6,6:2500\n96#6:2509\n81#6,6:2532\n88#6,6:2547\n96#6:2556\n81#6,6:2571\n88#6,6:2586\n96#6:2595\n81#6,6:2631\n88#6,6:2646\n96#6:2655\n81#6,6:2722\n88#6,6:2737\n96#6:2746\n81#6,6:2765\n88#6,6:2780\n96#6:2790\n81#6,6:2809\n88#6,6:2824\n96#6:2833\n81#6,6:2855\n88#6,6:2870\n96#6:2880\n81#6,6:2953\n88#6,6:2968\n96#6:2984\n81#6,6:3002\n88#6,6:3017\n96#6:3027\n81#6,6:3078\n88#6,6:3093\n96#6:3102\n81#6,6:3144\n88#6,6:3159\n96#6:3168\n391#7,9:2006\n400#7:2021\n391#7,9:2035\n400#7:2050\n391#7,9:2067\n400#7,3:2082\n401#7,2:2087\n391#7,9:2108\n400#7:2123\n391#7,9:2146\n400#7,3:2161\n401#7,2:2166\n391#7,9:2187\n400#7:2202\n391#7,9:2218\n400#7,3:2233\n391#7,9:2260\n400#7,3:2275\n401#7,2:2280\n401#7,2:2284\n391#7,9:2331\n400#7,3:2346\n391#7,9:2366\n400#7:2381\n391#7,9:2397\n400#7:2412\n401#7,2:2415\n401#7,2:2419\n391#7,9:2439\n400#7:2454\n401#7,2:2459\n391#7,9:2491\n400#7,3:2506\n391#7,9:2538\n400#7,3:2553\n391#7,9:2577\n400#7,3:2592\n391#7,9:2637\n400#7,3:2652\n391#7,9:2728\n400#7,3:2743\n391#7,9:2771\n400#7:2786\n401#7,2:2788\n391#7,9:2815\n400#7,3:2830\n391#7,9:2861\n400#7:2876\n401#7,2:2878\n391#7,9:2959\n400#7:2974\n401#7,2:2982\n391#7,9:3008\n400#7:3023\n401#7,2:3025\n391#7,9:3084\n400#7,3:3099\n391#7,9:3150\n400#7,3:3165\n122#8:2022\n122#8:2091\n122#8:2170\n122#8:2351\n122#8:2352\n122#8:2353\n122#8:2413\n122#8:2414\n122#8:2455\n122#8:2456\n122#8:2457\n122#8:2458\n122#8:2463\n122#8:2559\n122#8:2597\n122#8:2688\n122#8:2787\n122#8:2843\n122#8:2844\n122#8:2845\n122#8:2846\n122#8:2847\n122#8:2848\n122#8:2877\n122#8:2882\n122#8:2922\n122#8:2923\n122#8:2946\n122#8:2975\n122#8:2989\n122#8:2990\n122#8:3024\n122#8:3192\n122#8:3193\n122#8:3194\n122#8:3195\n122#8:3196\n122#8:3197\n122#8:3198\n122#8:3199\n122#8:3200\n122#8:3201\n122#8:3202\n99#9,6:2023\n106#9:2090\n99#9:2203\n97#9,8:2204\n106#9:2237\n99#9,6:2354\n106#9:2422\n99#9:2423\n96#9,9:2424\n106#9:2462\n99#9:2561\n96#9,9:2562\n106#9:2596\n99#9:2755\n96#9,9:2756\n106#9:2791\n99#9:2799\n96#9,9:2800\n106#9:2834\n99#9,6:2849\n106#9:2881\n99#9,6:2947\n106#9:2985\n99#9:2991\n95#9,10:2992\n106#9:3028\n99#9:3068\n96#9,9:3069\n106#9:3103\n99#9:3134\n96#9,9:3135\n106#9:3169\n70#10:2051\n67#10,9:2052\n77#10:2086\n70#10:2092\n67#10,9:2093\n70#10:2130\n67#10,9:2131\n77#10:2165\n77#10:2169\n70#10:2171\n67#10,9:2172\n70#10:2244\n67#10,9:2245\n77#10:2279\n77#10:2283\n70#10:2382\n68#10,8:2383\n77#10:2418\n70#10:2476\n68#10,8:2477\n77#10:2510\n70#10:2523\n68#10,8:2524\n77#10:2557\n70#10:2622\n68#10,8:2623\n77#10:2656\n70#10:2713\n68#10,8:2714\n77#10:2747\n49#11:2303\n51#11:2307\n49#11:2669\n51#11:2673\n49#11:2680\n51#11:2684\n45#12:2304\n49#12:2306\n45#12:2670\n49#12:2672\n45#12:2681\n49#12:2683\n105#13:2305\n105#13:2671\n105#13:2682\n68#14:2558\n49#14:2560\n68#14:2935\n49#14:2936\n52#14,9:2937\n66#14:2986\n1#15:2657\n296#16,2:2664\n2068#16:2835\n2069#16:2842\n2198#16,14:2895\n75#17:2754\n75#17:2792\n85#18:2921\n85#18:2924\n85#18:2925\n85#18:2926\n85#18:2927\n85#18:2928\n85#18:2929\n85#18:2930\n85#18:2931\n85#18:2932\n85#18:2933\n85#18:2934\n85#18:2987\n85#18:2988\n85#18:3029\n85#18:3030\n85#18:3031\n32#19:3032\n32#19:3104\n54#20:3040\n54#20:3048\n54#20:3112\n54#20:3114\n57#21:3170\n57#21:3181\n22#22:3172\n22#22:3183\n*S KotlinDebug\n*F\n+ 1 PlayerControls.kt\ncom/music/bitchord/ui/player/PlayerControlsKt\n*L\n167#1:1974\n447#1:2311\n1821#1:3173\n1822#1:3177\n1910#1:3184\n1911#1:3188\n167#1:1975,3\n447#1:2312,3\n1406#1:3033\n1371#1:3041\n1377#1:3049\n1514#1:3105\n1488#1:3113\n1490#1:3115\n1811#1:3171\n1821#1:3174,3\n1822#1:3178,3\n1904#1:3182\n1910#1:3185,3\n1911#1:3189,3\n235#1:1978,6\n268#1:1984,6\n289#1:2124,6\n330#1:2238,6\n351#1:2288,6\n398#1:2294,6\n437#1:2300,3\n437#1:2308,3\n793#1:2464,6\n795#1:2470,6\n844#1:2511,6\n847#1:2517,6\n1017#1:2598,6\n1018#1:2604,6\n1033#1:2610,6\n1041#1:2616,6\n1141#1:2658,6\n1194#1:2666,3\n1194#1:2674,3\n1211#1:2677,3\n1211#1:2685,3\n1246#1:2689,6\n1255#1:2695,6\n1257#1:2701,6\n1265#1:2707,6\n1346#1:2748,6\n1473#1:2793,6\n1564#1:2836,6\n1808#1:2883,6\n1809#1:2889,6\n1901#1:2909,6\n1902#1:2915,6\n680#1:2976,6\n1368#1:3034,6\n1372#1:3042,6\n1382#1:3050,6\n1383#1:3056,6\n1406#1:3062,6\n1485#1:3106,6\n1495#1:3116,6\n1496#1:3122,6\n1514#1:3128,6\n269#1:1990\n269#1:1991,9\n269#1:2287\n451#1:2315\n451#1:2316,9\n451#1:2350\n269#1:2000,6\n269#1:2015,6\n271#1:2029,6\n271#1:2044,6\n277#1:2061,6\n277#1:2076,6\n277#1:2085\n271#1:2089\n281#1:2102,6\n281#1:2117,6\n286#1:2140,6\n286#1:2155,6\n286#1:2164\n281#1:2168\n300#1:2181,6\n300#1:2196,6\n308#1:2212,6\n308#1:2227,6\n308#1:2236\n327#1:2254,6\n327#1:2269,6\n327#1:2278\n300#1:2282\n269#1:2286\n451#1:2325,6\n451#1:2340,6\n451#1:2349\n530#1:2360,6\n530#1:2375,6\n549#1:2391,6\n549#1:2406,6\n549#1:2417\n530#1:2421\n593#1:2433,6\n593#1:2448,6\n593#1:2461\n786#1:2485,6\n786#1:2500,6\n786#1:2509\n840#1:2532,6\n840#1:2547,6\n840#1:2556\n914#1:2571,6\n914#1:2586,6\n914#1:2595\n1023#1:2631,6\n1023#1:2646,6\n1023#1:2655\n1247#1:2722,6\n1247#1:2737,6\n1247#1:2746\n1350#1:2765,6\n1350#1:2780,6\n1350#1:2790\n1475#1:2809,6\n1475#1:2824,6\n1475#1:2833\n1741#1:2855,6\n1741#1:2870,6\n1741#1:2880\n659#1:2953,6\n659#1:2968,6\n659#1:2984\n1057#1:3002,6\n1057#1:3017,6\n1057#1:3027\n1399#1:3078,6\n1399#1:3093,6\n1399#1:3102\n1511#1:3144,6\n1511#1:3159,6\n1511#1:3168\n269#1:2006,9\n269#1:2021\n271#1:2035,9\n271#1:2050\n277#1:2067,9\n277#1:2082,3\n271#1:2087,2\n281#1:2108,9\n281#1:2123\n286#1:2146,9\n286#1:2161,3\n281#1:2166,2\n300#1:2187,9\n300#1:2202\n308#1:2218,9\n308#1:2233,3\n327#1:2260,9\n327#1:2275,3\n300#1:2280,2\n269#1:2284,2\n451#1:2331,9\n451#1:2346,3\n530#1:2366,9\n530#1:2381\n549#1:2397,9\n549#1:2412\n549#1:2415,2\n530#1:2419,2\n593#1:2439,9\n593#1:2454\n593#1:2459,2\n786#1:2491,9\n786#1:2506,3\n840#1:2538,9\n840#1:2553,3\n914#1:2577,9\n914#1:2592,3\n1023#1:2637,9\n1023#1:2652,3\n1247#1:2728,9\n1247#1:2743,3\n1350#1:2771,9\n1350#1:2786\n1350#1:2788,2\n1475#1:2815,9\n1475#1:2830,3\n1741#1:2861,9\n1741#1:2876\n1741#1:2878,2\n659#1:2959,9\n659#1:2974\n659#1:2982,2\n1057#1:3008,9\n1057#1:3023\n1057#1:3025,2\n1399#1:3084,9\n1399#1:3099,3\n1511#1:3150,9\n1511#1:3165,3\n274#1:2022\n284#1:2091\n306#1:2170\n527#1:2351\n528#1:2352\n529#1:2353\n552#1:2413\n553#1:2414\n605#1:2455\n607#1:2456\n612#1:2457\n613#1:2458\n776#1:2463\n899#1:2559\n934#1:2597\n1232#1:2688\n1353#1:2787\n1578#1:2843\n1579#1:2844\n1691#1:2845\n1692#1:2846\n1730#1:2847\n1731#1:2848\n1761#1:2877\n1807#1:2882\n259#1:2922\n260#1:2923\n658#1:2946\n675#1:2975\n1052#1:2989\n1054#1:2990\n1071#1:3024\n579#1:3192\n863#1:3193\n864#1:3194\n866#1:3195\n874#1:3196\n882#1:3197\n891#1:3198\n892#1:3199\n895#1:3200\n1302#1:3201\n1308#1:3202\n271#1:2023,6\n271#1:2090\n308#1:2203\n308#1:2204,8\n308#1:2237\n530#1:2354,6\n530#1:2422\n593#1:2423\n593#1:2424,9\n593#1:2462\n914#1:2561\n914#1:2562,9\n914#1:2596\n1350#1:2755\n1350#1:2756,9\n1350#1:2791\n1475#1:2799\n1475#1:2800,9\n1475#1:2834\n1741#1:2849,6\n1741#1:2881\n659#1:2947,6\n659#1:2985\n1057#1:2991\n1057#1:2992,10\n1057#1:3028\n1399#1:3068\n1399#1:3069,9\n1399#1:3103\n1511#1:3134\n1511#1:3135,9\n1511#1:3169\n277#1:2051\n277#1:2052,9\n277#1:2086\n281#1:2092\n281#1:2093,9\n286#1:2130\n286#1:2131,9\n286#1:2165\n281#1:2169\n300#1:2171\n300#1:2172,9\n327#1:2244\n327#1:2245,9\n327#1:2279\n300#1:2283\n549#1:2382\n549#1:2383,8\n549#1:2418\n786#1:2476\n786#1:2477,8\n786#1:2510\n840#1:2523\n840#1:2524,8\n840#1:2557\n1023#1:2622\n1023#1:2623,8\n1023#1:2656\n1247#1:2713\n1247#1:2714,8\n1247#1:2747\n438#1:2303\n438#1:2307\n1195#1:2669\n1195#1:2673\n1212#1:2680\n1212#1:2684\n438#1:2304\n438#1:2306\n1195#1:2670\n1195#1:2672\n1212#1:2681\n1212#1:2683\n438#1:2305\n1195#1:2671\n1212#1:2682\n899#1:2558\n899#1:2560\n657#1:2935\n657#1:2936\n658#1:2937,9\n810#1:2986\n1175#1:2664,2\n1542#1:2835\n1542#1:2842\n1836#1:2895,14\n1348#1:2754\n1471#1:2792\n231#1:2921\n268#1:2924\n380#1:2925\n381#1:2926\n382#1:2927\n383#1:2928\n394#1:2929\n424#1:2930\n426#1:2931\n427#1:2932\n428#1:2933\n437#1:2934\n782#1:2987\n836#1:2988\n1019#1:3029\n1111#1:3030\n1112#1:3031\n1406#1:3032\n1514#1:3104\n1371#1:3040\n1377#1:3048\n1488#1:3112\n1490#1:3114\n1811#1:3170\n1904#1:3181\n1811#1:3172\n1904#1:3183\n*E\n"
)
public final class PlayerControlsKt {
   private static final long SHUFFLE_TAP_WINDOW_MS = 400L;
   private static final long AUTOPLAY_TAP_WINDOW_MS = 700L;
   private static final float MIXING_LABEL_REST = 0.5F;
   private static final float VOLUME_ROW_HEIGHT;
   private static final float CIRCLE_GLYPH_SHARE = 0.56F;
   private static final float PLAYER_SKIP_ICON_SIZE;
   private static final float PLAYER_SKIP_TOUCH_SIZE;
   private static final float BOTTOM_ACTION_SIZE;
   private static final float PILL_SEGMENT_WIDTH;
   private static final float PILL_SEGMENT_WIDTH_TRIPLE;
   private static final float PILL_HEADPHONES_SIZE;
   private static final float PILL_PARTY_SIZE;
   private static final float PILL_ICON_SIZE;
   @NotNull
   private static final RoundedCornerShape LinkPressShape;
   private static final float MARQUEE_DP_PER_SEC = 26.0F;
   private static final float MARQUEE_GAP;
   private static final long MARQUEE_REST_MS = 5000L;
   public static final long MARQUEE_ARTIST_STAGGER_MS = 3000L;

   @FunctionKeyMeta(key = -1048451142, startOffset = 6288, endOffset = 6651)
   @Composable
   @NotNull
   public static final String playbackOriginText(@NotNull Song song, @Nullable String playedBy, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(song, "song");
      ComposerKt.sourceInformationMarkerStart($composer, -1048451142, "C(playbackOriginText)N(song,playedBy):PlayerControls.kt#weqrxu");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1048451142, $changed, -1, "com.music.bitchord.ui.player.playbackOriginText (PlayerControls.kt:139)");
      }

      String var10000;
      if (playedBy == null) {
         $composer.startReplaceGroup(-1405715573);
         $composer.endReplaceGroup();
         var10000 = null;
      } else {
         $composer.startReplaceGroup(-1405715572);
         ComposerKt.sourceInformation($composer, "*140@6380L40");
         String it = playedBy;
         int var11/* $VF was: $i$a$-let-PlayerControlsKt$playbackOriginText$1 */ = 0;
         StringResource var21 = String1_commonMainKt.getPlayed_by(Res.string.INSTANCE);
         Object[] itx = new Object[]{it};
         String var7 = StringResourcesKt.stringResource(var21, itx, $composer, 0);
         $composer.endReplaceGroup();
         var10000 = var7;
      }

      String var6 = var10000;
      if (var6 == null) {
         $composer.startReplaceGroup(-1405636088);
         ComposerKt.sourceInformation($composer, "");
         String var8 = song.getRadioName();
         if (var8 == null) {
            $composer.startReplaceGroup(-1405636089);
            $composer.endReplaceGroup();
            var10000 = null;
         } else {
            $composer.startReplaceGroup(-1405636088);
            ComposerKt.sourceInformation($composer, "*142@6460L44");
            String it = var8;
            int var13/* $VF was: $i$a$-let-PlayerControlsKt$playbackOriginText$2 */ = 0;
            StringResource var23 = String1_commonMainKt.getPlaying_radio(Res.string.INSTANCE);
            Object[] var14 = new Object[]{it};
            String var9 = StringResourcesKt.stringResource(var23, var14, $composer, 0);
            $composer.endReplaceGroup();
            var10000 = var9;
         }

         String var16 = var10000;
         $composer.endReplaceGroup();
         var10000 = var16;
      } else {
         $composer.startReplaceGroup(1755769428);
         $composer.endReplaceGroup();
         var10000 = var6;
      }

      String var5 = var10000;
      if (var5 == null) {
         $composer.startReplaceGroup(1755774467);
         ComposerKt.sourceInformation($composer, "143@6514L137");
         StringResource var25 = String1_commonMainKt.getPlaying_from(Res.string.INSTANCE);
         Object[] var17 = new Object[1];
         String var10003 = song.getPlaybackSource();
         if (var10003 == null) {
            var10003 = song.getAlbumName();
         }

         String var18 = var10003;
         if (var18 == null) {
            $composer.startReplaceGroup(1755777498);
            ComposerKt.sourceInformation($composer, "145@6612L32");
            String var19 = StringResourcesKt.stringResource(String1_commonMainKt.getQueue(Res.string.INSTANCE), $composer, 0);
            $composer.endReplaceGroup();
            var10003 = var19;
         } else {
            $composer.startReplaceGroup(1755776227);
            $composer.endReplaceGroup();
            var10003 = var18;
         }

         var17[0] = var10003;
         var6 = StringResourcesKt.stringResource(var25, var17, $composer, 0);
         $composer.endReplaceGroup();
         var10000 = var6;
      } else {
         $composer.startReplaceGroup(1755769569);
         $composer.endReplaceGroup();
         var10000 = var5;
      }

      String var4 = var10000;
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var4;
   }

   @FunctionKeyMeta(key = 688217095, startOffset = 6805, endOffset = 7561)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void PlaybackOriginCaption_D30ufTU/* $VF was: PlaybackOriginCaption-D30ufTU */(
      @NotNull String text,
      @NotNull Function0<Unit> onClick,
      int textAlign,
      @NotNull PaddingValues contentPadding,
      @Nullable Modifier modifier,
      @Nullable Composer $composer,
      int $changed,
      int var7
   ) {
      Intrinsics.checkNotNullParameter(text, "text");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
      $composer = $composer.startRestartGroup(688217095);
      ComposerKt.sourceInformation(
         $composer,
         "C(PlaybackOriginCaption)N(text,onClick,textAlign:c#ui.text.style.TextAlign,contentPadding,modifier)163@7108L10,161@7051L508:PlayerControls.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(text) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(textAlign) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(contentPadding) ? 2048 : 1024;
      }

      if ((var7 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(modifier) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if ((var7 & 16) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(688217095, $dirty, -1, "com.music.bitchord.ui.player.PlaybackOriginCaption (PlayerControls.kt:160)");
         }

         TextStyle var10000 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall();
         long var10016 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.55F, 0.0F, 0.0F, 0.0F, 14, null
         );
         float x$iv = 0.0F;
         float y$iv = 1.0F;
         int $i$f$Offset = 0;
         float val1$iv$iv = x$iv;
         float val2$iv$iv = y$iv;
         int $i$f$packFloats = 0;
         long v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv);
         long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
         TextStyle var9 = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
            var10000,
            0L,
            0L,
            null,
            null,
            null,
            null,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            new Shadow(var10016, Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L), 4.0F, null),
            null,
            0,
            0,
            0L,
            null,
            null,
            null,
            0,
            0,
            null,
            16769023,
            null
         );
         long var21 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         $i$f$Offset = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         Modifier var23 = PaddingKt.padding(
            ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(modifier, false, null, null, null, onClick, 15, null), contentPadding
         );
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            text,
            var23,
            var21,
            0L,
            null,
            null,
            null,
            0L,
            null,
            TextAlign.box_impl/* $VF was: box-impl */(textAlign),
            0L,
            $i$f$Offset,
            false,
            1,
            0,
            null,
            var9,
            $composer,
            384 | 14 & $dirty | 1879048192 & $dirty << 21,
            3120,
            54776
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var24 = $composer.endRestartGroup();
      if (var24 != null) {
         var24.updateScope(PlayerControlsKt::PlaybackOriginCaption_D30ufTU$lambda$0);
      }
   }

   @FunctionKeyMeta(key = 1213722619, startOffset = 7714, endOffset = 14134)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   public static final void PlayerScrubber_lkKS2i0/* $VF was: PlayerScrubber-lkKS2i0 */(
      @NotNull Function0<Float> shown,
      long durationMs,
      boolean loading,
      boolean mixing,
      @Nullable ClosedFloatingPointRange<Float> transitionWindow,
      boolean slowMixPulse,
      @NotNull Function1<? super Float, Unit> onScrub,
      @NotNull Function0<Unit> onScrubFinished,
      long timeTint,
      boolean hairlineBar,
      boolean timesFlankBar,
      @Nullable Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> centerLabel,
      @Nullable Composer $composer,
      int $changed,
      int $changed1,
      int var17
   ) {
      Intrinsics.checkNotNullParameter(shown, "shown");
      Intrinsics.checkNotNullParameter(onScrub, "onScrub");
      Intrinsics.checkNotNullParameter(onScrubFinished, "onScrubFinished");
      $composer = $composer.startRestartGroup(1213722619);
      ComposerKt.sourceInformation(
         $composer,
         "C(PlayerScrubber)N(shown,durationMs,loading,mixing,transitionWindow,slowMixPulse,onScrub,onScrubFinished,timeTint:c#ui.graphics.Color,hairlineBar,timesFlankBar,centerLabel)229@9744L29,230@9832L29,234@10039L18,233@10013L116,249@10557L674,267@11396L51,268@11452L2680:PlayerControls.kt#weqrxu"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(shown) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(durationMs) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(loading) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(mixing) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(transitionWindow) ? 16384 : 8192;
      }

      if ((var17 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(slowMixPulse) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onScrub) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onScrubFinished) ? 8388608 : 4194304;
      }

      if ((var17 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(timeTint) ? 67108864 : 33554432;
      }

      if ((var17 & 512) != 0) {
         $dirty |= 805306368;
      } else if (($changed & 805306368) == 0) {
         $dirty |= $composer.changed(hairlineBar) ? 536870912 : 268435456;
      }

      if ((var17 & 1024) != 0) {
         $dirty1 |= 6;
      } else if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changed(timesFlankBar) ? 4 : 2;
      }

      if ((var17 & 2048) != 0) {
         $dirty1 |= 48;
      } else if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changedInstance(centerLabel) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 19) != 18, $dirty & 1)) {
         if ((var17 & 32) != 0) {
            slowMixPulse = false;
         }

         if ((var17 & 256) != 0) {
            timeTint = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         }

         if ((var17 & 512) != 0) {
            hairlineBar = false;
         }

         if ((var17 & 1024) != 0) {
            timesFlankBar = false;
         }

         if ((var17 & 2048) != 0) {
            centerLabel = ComposableSingletons$PlayerControlsKt.INSTANCE.getLambda$1067603557$sharedUi();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1213722619, $dirty, $dirty1, "com.music.bitchord.ui.player.PlayerScrubber (PlayerControls.kt:223)");
         }

         float shownx = ((Number)shown.invoke()).floatValue();
         State mixBlend = FlowExtKt.collectAsStateWithLifecycle(
            PlayerHostKt.getPlayerSettings().getSmartMixBlend(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         State reduceAnimation$delegate = FlowExtKt.collectAsStateWithLifecycle(
            PlayerHostKt.getPlayerSettings().getReduceAnimation(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         ComposerKt.sourceInformationMarkerStart($composer, -1843593235, "CC(remember):PlayerControls.kt#9igjgp");
         Composer timeColor = $composer;
         boolean invalid$iv = $composer.changed(mixBlend);
         int $i$f$cache = 0;
         Object it$iv = timeColor.rememberedValue();
         int var29/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var30/* $VF was: $i$a$-cache-PlayerControlsKt$PlayerScrubber$mixPulse$1 */ = 0;
            Object value$iv = PlayerControlsKt::PlayerScrubber_lkKS2i0$lambda$1$0;
            timeColor.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         Function0 timeStyle = (Function0)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MixPulse mixPulse = ThinSliderKt.rememberMixPulse(
            timeStyle, !PlayerScrubber_lkKS2i0$lambda$0(reduceAnimation$delegate), slowMixPulse, $composer, 896 & $dirty >> 9, 0
         );
         TextStyle var307;
         if (hairlineBar) {
            $composer.startReplaceGroup(-1316637402);
            ComposerKt.sourceInformation($composer, "239@10191L10");
            TextStyle var124 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium();
            long var125 = TextUnitKt.getSp(11);
            long var128 = TextUnitKt.getSp(14);
            FontWeight var131 = FontWeight.Companion.getW500();
            TextStyle var121 = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
               var124,
               0L,
               var125,
               var131,
               null,
               null,
               null,
               "tnum",
               0L,
               null,
               null,
               null,
               0L,
               null,
               null,
               null,
               0,
               0,
               var128,
               null,
               null,
               null,
               0,
               0,
               null,
               16646073,
               null
            );
            $composer.endReplaceGroup();
            var307 = var121;
         } else {
            $composer.startReplaceGroup(-1316469165);
            ComposerKt.sourceInformation($composer, "246@10411L10");
            TextStyle var122 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium();
            $composer.endReplaceGroup();
            var307 = var122;
         }

         TextStyle timeStylex = var307;
         long timeColorx = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(timeTint, hairlineBar ? 0.4F : 0.55F, 0.0F, 0.0F, 0.0F, 14, null);
         Function2 slider = ComposableLambdaKt.rememberComposableLambda(471996502, true, PlayerControlsKt::PlayerScrubber_lkKS2i0$lambda$2, $composer, 54);
         it$iv = formatTime((long)(shownx * (float)durationMs));
         String remaining = "-" + formatTime(durationMs - (long)(shownx * (float)durationMs));
         ComposerKt.sourceInformationMarkerStart($composer, -1843549778, "CC(remember):PlayerControls.kt#9igjgp");
         Composer verticalArrangement$iv = $composer;
         boolean invalid$ivx = false;
         int $i$f$cachex = 0;
         Object it$ivx = verticalArrangement$iv.rememberedValue();
         int var36/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var308;
         if (it$ivx == Composer.Companion.getEmpty()) {
            int var37/* $VF was: $i$a$-cache-PlayerControlsKt$PlayerScrubber$mixingShown$2 */ = 0;
            Object value$iv = SnapshotStateKt.derivedStateOf(PlayerControlsKt::PlayerScrubber_lkKS2i0$lambda$3$0);
            verticalArrangement$iv.updateRememberedValue(value$iv);
            var308 = value$iv;
         } else {
            var308 = it$ivx;
         }

         State var132 = (State)var308;
         ComposerKt.sourceInformationMarkerEnd($composer);
         State mixingShown$delegate = var132;
         Modifier var133 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         Composer var136 = $composer;
         it$ivx = 6;
         var36/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var136, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$iv, var136, 14 & it$ivx >> 3 | 112 & it$ivx >> 3
         );
         Modifier var140 = var133;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var136;
         int $changed$iv$iv = 112 & it$ivx << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var140);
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
         int var51/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var54/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & it$ivx >> 6;
         Composer $composerx = $composer$iv;
         ColumnScope $this$PlayerScrubber_lkKS2i0_u24lambda_u245 = ColumnScopeInstance.INSTANCE;
         int var58/* $VF was: $i$a$-Column-PlayerControlsKt$PlayerScrubber$1 */ = 0;
         $composerx.startReplaceGroup(629434730);
         ComposerKt.sourceInformation($composerx, "C298@12624L8,299@12641L1485:PlayerControls.kt#weqrxu");
         if (timesFlankBar) {
            $composerx.startReplaceGroup(629406147);
            ComposerKt.sourceInformation($composerx, "270@11527L425,280@12048L531");
            Modifier var143 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            androidx.compose.ui.Alignment.Vertical var148 = Alignment.Companion.getCenterVertically();
            int $this$dp$iv = 10;
            int $i$f$getDp = 0;
            HorizontalOrVertical var157 = Arrangement.INSTANCE
               .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
            Modifier var152 = var143;
            androidx.compose.foundation.layout.Arrangement.Horizontal var155 = var157;
            androidx.compose.ui.Alignment.Vertical var159 = var148;
            Composer var161 = $composerx;
            short var163 = 438;
            int $i$f$Row = 0;
            ComposerKt.sourceInformationMarkerStart(
               var161, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(var155, var159, var161, 14 & var163 >> 3 | 112 & var163 >> 3);
            Modifier var169 = var152;
            MeasurePolicy var171 = measurePolicy$ivx;
            Composer var173 = var161;
            int var175 = 112 & var163 << 3;
            int $i$f$Layoutx = 0;
            ComposerKt.sourceInformationMarkerStart(var173, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var173, 0));
            CompositionLocalMap localMap$iv$ivx = var173.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier(var173, var169);
            Function0 var185 = ComposeUiNode.Companion.getConstructor();
            Composer $this$Layout_u24lambda_u240$iv$ivx = var173;
            int var189/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 6 | 896 & var175 << 6;
            int $i$f$ReusableComposeNodex = 0;
            ComposerKt.sourceInformationMarkerStart(
               $this$Layout_u24lambda_u240$iv$ivx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
            );
            if (!($this$Layout_u24lambda_u240$iv$ivx.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            $this$Layout_u24lambda_u240$iv$ivx.startReusableNode();
            if ($this$Layout_u24lambda_u240$iv$ivx.getInserting()) {
               $this$Layout_u24lambda_u240$iv$ivx.createNode(var185);
            } else {
               $this$Layout_u24lambda_u240$iv$ivx.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */($this$Layout_u24lambda_u240$iv$ivx);
            int var195/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, var171, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */(
               $this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
            int var197 = 14 & var189/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ >> 6;
            Composer $composer$ivx = $this$Layout_u24lambda_u240$iv$ivx;
            int var201/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int var203/* $VF was: $i$a$-Box-PlayerControlsKt$PlayerScrubber$1$2 */ = 6 | 112 & var163 >> 6;
            Composer var207 = $composer$ivx;
            RowScope $this$PlayerScrubber_lkKS2i0_u24lambda_u245_u240 = RowScopeInstance.INSTANCE;
            int var217/* $VF was: $i$a$-Row-PlayerControlsKt$PlayerScrubber$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart(var207, 79559926, "C275@11749L58,276@11824L37,277@11878L60:PlayerControls.kt#weqrxu");
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               (String)it$iv, null, timeColorx, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, timeStylex, var207, 0, 0, 65530
            );
            Object it$ivxx = RowScope.weight$default($this$PlayerScrubber_lkKS2i0_u24lambda_u245_u240, Modifier.Companion, 1.0F, false, 2, null);
            Composer var227 = var207;
            int $changed$ivx = 0;
            int $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               var227, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            boolean propagateMinConstraints$iv = false;
            MeasurePolicy measurePolicy$ivxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
            Modifier var252 = (Modifier)it$ivxx;
            MeasurePolicy var255 = measurePolicy$ivxx;
            Composer var258 = var227;
            int compositeKeyHash$iv$ivxx = 112 & $changed$ivx << 3;
            int $i$f$Layoutxx = 0;
            ComposerKt.sourceInformationMarkerStart(var258, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$ivxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var258, 0));
            CompositionLocalMap localMap$iv$ivxx = var258.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier(var258, var252);
            Function0 var276 = ComposeUiNode.Companion.getConstructor();
            Composer var279 = var258;
            int var282 = 6 | 896 & compositeKeyHash$iv$ivxx << 6;
            int $i$f$ReusableComposeNodexx = 0;
            ComposerKt.sourceInformationMarkerStart(var279, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var279.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var279.startReusableNode();
            if (var279.getInserting()) {
               var279.createNode(var276);
            } else {
               var279.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivxxx = Updater.constructor_impl/* $VF was: constructor-impl */(var279);
            int var291/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, var255, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxx, compositeKeyHash$iv$ivxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
            int var294/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 14 & var282 >> 6;
            Composer $composer$ivxx = var279;
            int var300/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int var303 = 6 | 112 & $changed$ivx >> 6;
            Composer var305 = $composer$ivxx;
            BoxScope $this$PlayerScrubber_lkKS2i0_u24lambda_u245_u240_u240 = BoxScopeInstance.INSTANCE;
            int var117/* $VF was: $i$a$-Box-PlayerControlsKt$PlayerScrubber$1$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart(var305, 1221389893, "C276@11851L8:PlayerControls.kt#weqrxu");
            slider.invoke(var305, 6);
            ComposerKt.sourceInformationMarkerEnd(var305);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            var279.endNode();
            ComposerKt.sourceInformationMarkerEnd(var279);
            ComposerKt.sourceInformationMarkerEnd(var258);
            ComposerKt.sourceInformationMarkerEnd(var227);
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               remaining, null, timeColorx, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, timeStylex, var207, 0, 0, 65530
            );
            ComposerKt.sourceInformationMarkerEnd(var207);
            ComposerKt.sourceInformationMarkerEnd($composer$ivx);
            $this$Layout_u24lambda_u240$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($this$Layout_u24lambda_u240$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd(var173);
            ComposerKt.sourceInformationMarkerEnd(var161);
            Modifier var311 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            int $this$dp$ivx = 2;
            int $i$f$getDpx = 0;
            var143 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var311, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 0.0F, 13, null
            );
            Composer var153 = $composerx;
            byte var156 = 6;
            int $i$f$Boxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               var153, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
            boolean propagateMinConstraints$ivx = false;
            MeasurePolicy measurePolicy$ivxxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, propagateMinConstraints$ivx);
            Modifier var164 = var143;
            MeasurePolicy var166 = measurePolicy$ivxxx;
            Composer var168 = var153;
            int var170 = 112 & var156 << 3;
            int $i$f$Layoutxxx = 0;
            ComposerKt.sourceInformationMarkerStart(var168, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$ivxxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var168, 0));
            CompositionLocalMap localMap$iv$ivxxx = var168.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxxx = ComposedModifierKt.materializeModifier(var168, var164);
            Function0 var180 = ComposeUiNode.Companion.getConstructor();
            Composer var182 = var168;
            int var184 = 6 | 896 & var170 << 6;
            int $i$f$ReusableComposeNodexxx = 0;
            ComposerKt.sourceInformationMarkerStart(var182, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var182.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var182.startReusableNode();
            if (var182.getInserting()) {
               var182.createNode(var180);
            } else {
               var182.useNode();
            }

            $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */(var182);
            var189/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, var166, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivxxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */(
               $this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivxxx, ComposeUiNode.Companion.getSetModifier());
            $i$f$ReusableComposeNodex = 14 & var184 >> 6;
            $this$Layout_u24lambda_u240$iv$ivxx = var182;
            var195/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
            ComposerKt.sourceInformationMarkerStart($this$Layout_u24lambda_u240$iv$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            var197 = 6 | 112 & var156 >> 6;
            $composer$ivx = $this$Layout_u24lambda_u240$iv$ivxx;
            BoxScope $this$PlayerScrubber_lkKS2i0_u24lambda_u245_u241 = BoxScopeInstance.INSTANCE;
            var203/* $VF was: $i$a$-Box-PlayerControlsKt$PlayerScrubber$1$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivx, -937926909, "C288@12332L31,285@12199L237:PlayerControls.kt#weqrxu");
            var311 = $this$PlayerScrubber_lkKS2i0_u24lambda_u245_u241.align(Modifier.Companion, Alignment.Companion.getCenter());
            ComposerKt.sourceInformationMarkerStart($composer$ivx, -1277177775, "CC(remember):PlayerControls.kt#9igjgp");
            var207 = $composer$ivx;
            boolean invalid$ivxx = $composer$ivx.changed(mixPulse);
            var217/* $VF was: $i$a$-Row-PlayerControlsKt$PlayerScrubber$1$1 */ = 0;
            it$ivxx = var207.rememberedValue();
            int var228/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
            Object var315;
            if (!invalid$ivxx && it$ivxx != Composer.Companion.getEmpty()) {
               var315 = (Function1)it$ivxx;
            } else {
               Modifier var233 = var311;
               $i$f$Box = 0;
               var315 = PlayerControlsKt::PlayerScrubber_lkKS2i0$lambda$5$1$0$0;
               var311 = var233;
               Object value$iv = var315;
               var207.updateRememberedValue(value$iv);
               var315 = (Function1)value$iv;
            }

            Function1 var246 = var315;
            ComposerKt.sourceInformationMarkerEnd($composer$ivx);
            Modifier var247 = GraphicsLayerModifierKt.graphicsLayer(var311, var246);
            Composer var219 = $composer$ivx;
            byte var224 = 0;
            int $i$f$Boxxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               var219, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$ivxx = Alignment.Companion.getTopStart();
            boolean propagateMinConstraints$ivxx = false;
            MeasurePolicy measurePolicy$ivxxxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivxx, propagateMinConstraints$ivxx);
            Modifier var243 = var247;
            measurePolicy$ivxx = measurePolicy$ivxxxx;
            Composer var253 = var219;
            int var256 = 112 & var224 << 3;
            int $i$f$Layoutxxxx = 0;
            ComposerKt.sourceInformationMarkerStart(var253, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var253, 0));
            CompositionLocalMap localMap$iv$ivxxxx = var253.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxxxx = ComposedModifierKt.materializeModifier(var253, var243);
            Function0 var271 = ComposeUiNode.Companion.getConstructor();
            Composer var274 = var253;
            int var277 = 6 | 896 & var256 << 6;
            int $i$f$ReusableComposeNodexxxx = 0;
            ComposerKt.sourceInformationMarkerStart(var274, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var274.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var274.startReusableNode();
            if (var274.getInserting()) {
               var274.createNode(var271);
            } else {
               var274.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivxxxx = Updater.constructor_impl/* $VF was: constructor-impl */(var274);
            $i$f$ReusableComposeNodexx = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxx, measurePolicy$ivxx, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxxx, localMap$iv$ivxxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxx, materialized$iv$ivxxxx, ComposeUiNode.Companion.getSetModifier());
            int var289 = 14 & var277 >> 6;
            Composer $composer$ivxxx = var274;
            var294/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int var298 = 6 | 112 & var224 >> 6;
            Composer var301 = $composer$ivxxx;
            BoxScope $this$PlayerScrubber_lkKS2i0_u24lambda_u245_u241_u241 = BoxScopeInstance.INSTANCE;
            int var306/* $VF was: $i$a$-Box-PlayerControlsKt$PlayerScrubber$1$2$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart(var301, 203917566, "C290@12405L13:PlayerControls.kt#weqrxu");
            centerLabel.invoke($this$PlayerScrubber_lkKS2i0_u24lambda_u245_u241_u241, var301, 14 & var298 | 112 & $dirty1);
            ComposerKt.sourceInformationMarkerEnd(var301);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
            var274.endNode();
            ComposerKt.sourceInformationMarkerEnd(var274);
            ComposerKt.sourceInformationMarkerEnd(var253);
            ComposerKt.sourceInformationMarkerEnd(var219);
            if (PlayerScrubber_lkKS2i0$lambda$4(mixingShown$delegate)) {
               $composer$ivx.startReplaceGroup(-937666479);
               ComposerKt.sourceInformation($composer$ivx, "293@12492L55");
               MixingLabel(
                  mixPulse, $this$PlayerScrubber_lkKS2i0_u24lambda_u245_u241.align(Modifier.Companion, Alignment.Companion.getCenter()), $composer$ivx, 0, 0
               );
               $composer$ivx.endReplaceGroup();
            } else {
               $composer$ivx.startReplaceGroup(-937575184);
               $composer$ivx.endReplaceGroup();
            }

            ComposerKt.sourceInformationMarkerEnd($composer$ivx);
            ComposerKt.sourceInformationMarkerEnd($this$Layout_u24lambda_u240$iv$ivxx);
            var182.endNode();
            ComposerKt.sourceInformationMarkerEnd(var182);
            ComposerKt.sourceInformationMarkerEnd(var168);
            ComposerKt.sourceInformationMarkerEnd(var153);
            $composerx.endReplaceGroup();
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(630465169);
            $composerx.endReplaceGroup();
            slider.invoke($composerx, 6);
            Modifier var309 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            float var10002;
            if (hairlineBar) {
               int $this$dp$iv = -5;
               int $i$f$getDp = 0;
               var10002 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
            } else {
               int $this$dp$iv = -9;
               int $i$f$getDp = 0;
               var10002 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
            }

            Modifier var142 = OffsetKt.offset_VpY3zN4$default/* $VF was: offset-VpY3zN4$default */(var309, 0.0F, var10002, 1, null);
            Composer $composer$ivx = $composerx;
            byte $changed$ivx = 0;
            int $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            boolean propagateMinConstraints$iv = false;
            MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
            Modifier modifier$iv$iv = var142;
            MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
            Composer $composer$iv$ivx = $composer$ivx;
            int $changed$iv$ivx = 112 & $changed$ivx << 3;
            int $i$f$Layoutx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
            CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, modifier$iv$iv);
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
            int var79/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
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
            int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
            Composer $composer$ivxx = $composer$iv$iv$ivx;
            int var82/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxx = 6 | 112 & $changed$ivx >> 6;
            Composer $composerxx = $composer$ivxx;
            BoxScope $this$PlayerScrubber_lkKS2i0_u24lambda_u245_u242 = BoxScopeInstance.INSTANCE;
            int var86/* $VF was: $i$a$-Box-PlayerControlsKt$PlayerScrubber$1$3 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, -973735512, "C307@13024L462,329@13907L31,326@13792L207:PlayerControls.kt#weqrxu");
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            androidx.compose.foundation.layout.Arrangement.Horizontal contentAlignment$ivx = Arrangement.INSTANCE.getSpaceBetween();
            Composer $composer$ivxxx = $composerxx;
            Object it$ivxx = 54;
            int $i$f$Row = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$ivxx = RowKt.rowMeasurePolicy(
               contentAlignment$ivx, verticalAlignment$iv, $composer$ivxxx, 14 & it$ivxx >> 3 | 112 & it$ivxx >> 3
            );
            Modifier modifier$iv$ivx = modifier$iv;
            MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
            Composer $composer$iv$ivxx = $composer$ivxxx;
            int $changed$iv$ivxx = 112 & it$ivxx << 3;
            int $i$f$Layoutxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxx, 0));
            CompositionLocalMap localMap$iv$ivxx = $composer$iv$ivxx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier($composer$iv$ivxx, modifier$iv$ivx);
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
            int var107/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivxx, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */(
               $this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
            int $changed$ivxxx = 14 & $changed$iv$iv$ivxx >> 6;
            Composer $composer$ivxxxx = $composer$iv$iv$ivxx;
            int var110/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changedxxx = 6 | 112 & it$ivxx >> 6;
            Composer $composerxxx = $composer$ivxxxx;
            RowScope $this$PlayerScrubber_lkKS2i0_u24lambda_u245_u242_u240 = RowScopeInstance.INSTANCE;
            int var114/* $VF was: $i$a$-Row-PlayerControlsKt$PlayerScrubber$1$3$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxxx, -1599309693, "C311@13179L137,316@13333L139:PlayerControls.kt#weqrxu");
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               (String)it$iv, null, timeColorx, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, timeStylex, $composerxxx, 0, 0, 65530
            );
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               remaining, null, timeColorx, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, timeStylex, $composerxxx, 0, 0, 65530
            );
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
            $composer$iv$iv$ivxx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
            var309 = $this$PlayerScrubber_lkKS2i0_u24lambda_u245_u242.matchParentSize(Modifier.Companion);
            ComposerKt.sourceInformationMarkerStart($composerxx, -2109593610, "CC(remember):PlayerControls.kt#9igjgp");
            Composer var210 = $composerxx;
            boolean invalid$ivxx = $composerxx.changed(mixPulse);
            int $i$f$cachexx = 0;
            it$ivxx = var210.rememberedValue();
            $i$f$Row = 0;
            Object var313;
            if (!invalid$ivxx && it$ivxx != Composer.Companion.getEmpty()) {
               var313 = (Function1)it$ivxx;
            } else {
               Modifier var115 = var309;
               int var234/* $VF was: $i$a$-cache-PlayerControlsKt$PlayerScrubber$1$3$2 */ = 0;
               var313 = PlayerControlsKt::PlayerScrubber_lkKS2i0$lambda$5$2$1$0;
               var309 = var115;
               Object value$iv = var313;
               var210.updateRememberedValue(value$iv);
               var313 = (Function1)value$iv;
            }

            Function1 var205 = var313;
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            modifier$iv = GraphicsLayerModifierKt.graphicsLayer(var309, var205);
            $composer$ivxxx = $composerxx;
            it$ivxx = 0;
            $i$f$Row = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$ivxx = Alignment.Companion.getTopStart();
            boolean propagateMinConstraints$ivx = false;
            measurePolicy$ivxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivxx, propagateMinConstraints$ivx);
            modifier$iv$ivx = modifier$iv;
            measurePolicy$iv$ivxx = measurePolicy$ivxx;
            $composer$iv$ivxx = $composer$ivxxx;
            $changed$iv$ivxx = 112 & it$ivxx << 3;
            $i$f$Layoutxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxx, 0));
            localMap$iv$ivxx = $composer$iv$ivxx.getCurrentCompositionLocalMap();
            materialized$iv$ivxx = ComposedModifierKt.materializeModifier($composer$iv$ivxx, modifier$iv$ivx);
            factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$ivxx = $composer$iv$ivxx;
            $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivxx << 6;
            $i$f$ReusableComposeNodexx = 0;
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

            $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivxx);
            var107/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivxx, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */(
               $this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
            $changed$ivxxx = 14 & $changed$iv$iv$ivxx >> 6;
            $composer$ivxxxx = $composer$iv$iv$ivxx;
            var110/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            $changedxxx = 6 | 112 & it$ivxx >> 6;
            $composerxxx = $composer$ivxxxx;
            BoxScope $this$PlayerScrubber_lkKS2i0_u24lambda_u245_u242_u242 = BoxScopeInstance.INSTANCE;
            var114/* $VF was: $i$a$-Row-PlayerControlsKt$PlayerScrubber$1$3$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxxx, 862268473, "C331@13972L13:PlayerControls.kt#weqrxu");
            centerLabel.invoke($this$PlayerScrubber_lkKS2i0_u24lambda_u245_u242_u242, $composerxxx, 14 & $changedxxx | 112 & $dirty1);
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
            $composer$iv$iv$ivxx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
            if (PlayerScrubber_lkKS2i0$lambda$4(mixingShown$delegate)) {
               $composerxx.startReplaceGroup(-972769708);
               ComposerKt.sourceInformation($composerxx, "334@14047L55");
               MixingLabel(
                  mixPulse, $this$PlayerScrubber_lkKS2i0_u24lambda_u245_u242.align(Modifier.Companion, Alignment.Companion.getCenter()), $composerxx, 0, 0
               );
               $composerxx.endReplaceGroup();
            } else {
               $composerxx.startReplaceGroup(-972686101);
               $composerxx.endReplaceGroup();
            }

            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivx);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var136);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var119 = $composer.endRestartGroup();
      if (var119 != null) {
         var119.updateScope(PlayerControlsKt::PlayerScrubber_lkKS2i0$lambda$6);
      }
   }

   @FunctionKeyMeta(key = -181488629, startOffset = 14521, endOffset = 15042)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void MixingLabel(MixPulse pulse, Modifier modifier, Composer $composer, int $changed, int var4) {
      $composer = $composer.startRestartGroup(-181488629);
      ComposerKt.sourceInformation(
         $composer, "C(MixingLabel)N(pulse,modifier)349@14612L33,350@14689L72,351@14793L10,353@14906L10,348@14591L449:PlayerControls.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(pulse) ? 4 : 2;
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
            ComposerKt.traceEventStart(-181488629, $dirty, -1, "com.music.bitchord.ui.player.MixingLabel (PlayerControls.kt:347)");
         }

         String var6 = StringResourcesKt.stringResource(String0_commonMainKt.getMixing(Res.string.INSTANCE), $composer, 0);
         Modifier var10000 = modifier;
         ComposerKt.sourceInformationMarkerStart($composer, 1683092115, "CC(remember):PlayerControls.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = ($dirty & 14) == 4;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var24;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var24 = (Function1)it$iv;
         } else {
            Modifier var16 = modifier;
            int var14/* $VF was: $i$a$-cache-PlayerControlsKt$MixingLabel$1 */ = 0;
            var24 = PlayerControlsKt::MixingLabel$lambda$0$0;
            var10000 = var16;
            Object value$iv = var24;
            $this$cache$iv.updateRememberedValue(value$iv);
            var24 = (Function1)value$iv;
         }

         Function1 var8 = var24;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var7 = GraphicsLayerModifierKt.graphicsLayer(var10000, var8);
         TextStyle var19 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium();
         FontWeight var21 = FontWeight.Companion.getSemiBold();
         long var22 = TextUnitKt.getSp(
            TextUnit.getValue_impl/* $VF was: getValue-impl */(
                  MaterialTheme.INSTANCE
                     .getTypography($composer, MaterialTheme.$stable)
                     .getLabelMedium()
                     .getFontSize_XSAIIZE/* $VF was: getFontSize-XSAIIZE */()
               )
               + 1
         );
         TextStyle var18 = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
            var19, 0L, var22, var21, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777209, null
         );
         long var20 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.85F, 0.0F, 0.0F, 0.0F, 14, null
         );
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var6, var7, var20, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, var18, $composer, 384, 3072, 57336
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var23 = $composer.endRestartGroup();
      if (var23 != null) {
         var23.updateScope(PlayerControlsKt::MixingLabel$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1748722069, startOffset = 15622, endOffset = 17824)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void PlaybackQualityLabel(
      @NotNull Song song,
      boolean isLoading,
      @Nullable Modifier modifier,
      @Nullable Function0<Unit> onOpenTrackInfo,
      @Nullable Composer $composer,
      int $changed,
      int var6
   ) {
      Intrinsics.checkNotNullParameter(song, "song");
      $composer = $composer.startRestartGroup(1748722069);
      ComposerKt.sourceInformation(
         $composer,
         "C(PlaybackQualityLabel)N(song,isLoading,modifier,onOpenTrackInfo)379@15825L29,380@15918L29,381@16000L29,382@16069L29,393@16891L29,397@17143L39,398@17187L635:PlayerControls.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(isLoading) ? 32 : 16;
      }

      if ((var6 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(modifier) ? 256 : 128;
      }

      if ((var6 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onOpenTrackInfo) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if ((var6 & 4) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var6 & 8) != 0) {
            onOpenTrackInfo = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1748722069, $dirty, -1, "com.music.bitchord.ui.player.PlaybackQualityLabel (PlayerControls.kt:378)");
         }

         State wifiQuality$delegate = FlowExtKt.collectAsStateWithLifecycle(
            PlayerHostKt.getPlayerSettings().getAudioQualityWifi(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         State cellularQuality$delegate = FlowExtKt.collectAsStateWithLifecycle(
            PlayerHostKt.getPlayerSettings().getAudioQualityCellular(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         State metered$delegate = FlowExtKt.collectAsStateWithLifecycle(
            PlayerHostKt.getPlayerSettings().getMeteredConnection(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         State nerdStats$delegate = FlowExtKt.collectAsStateWithLifecycle(NerdStats.INSTANCE.getCurrent(), (LifecycleOwner)null, null, null, $composer, 0, 7);
         AudioQuality effectiveQuality = Intrinsics.areEqual(PlaybackQualityLabel$lambda$2(metered$delegate), true)
            ? PlaybackQualityLabel$lambda$1(cellularQuality$delegate)
            : PlaybackQualityLabel$lambda$0(wifiQuality$delegate);
         State racingLossless$delegate = FlowExtKt.collectAsStateWithLifecycle(
            NerdStats.INSTANCE.getRacingLossless(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         ComposerKt.sourceInformationMarkerStart($composer, 1189744284, "CC(remember):PlayerControls.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var20/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var21/* $VF was: $i$a$-cache-PlayerControlsKt$PlaybackQualityLabel$press$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            $this$cache$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableInteractionSource var15 = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource press = var15;
         boolean var10001 = PlaybackQualityLabel$lambda$4(racingLossless$delegate).contains(song.getVideoId());
         boolean var10002 = effectiveQuality == AudioQuality.LOSSLESS;
         Snapshot var10004 = PlaybackQualityLabel$lambda$3(nerdStats$delegate);
         String var10005 = song.getThumbnailUrl();
         Modifier var10007;
         if (onOpenTrackInfo == null) {
            $composer.startReplaceGroup(1189757309);
            $composer.endReplaceGroup();
            var10007 = Modifier.Companion;
         } else {
            $composer.startReplaceGroup(1189758640);
            ComposerKt.sourceInformation($composer, "410@17706L41");
            Modifier var23 = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
               Modifier.Companion,
               press,
               null,
               false,
               StringResourcesKt.stringResource(String0_commonMainKt.getAudio_pipeline(Res.string.INSTANCE), $composer, 0),
               null,
               onOpenTrackInfo,
               20,
               null
            );
            $composer.endReplaceGroup();
            var10007 = var23;
         }

         LosslessOrStats(isLoading, var10001, var10002, effectiveQuality, var10004, var10005, modifier.then(var10007), $composer, 14 & $dirty >> 3, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var25 = $composer.endRestartGroup();
      if (var25 != null) {
         var25.updateScope(PlayerControlsKt::PlaybackQualityLabel$lambda$6);
      }
   }

   @FunctionKeyMeta(key = 242928739, startOffset = 18014, endOffset = 21753)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void SleeveNerdStats(@NotNull Song song, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var4) {
      Intrinsics.checkNotNullParameter(song, "song");
      $composer = $composer.startRestartGroup(242928739);
      ComposerKt.sourceInformation(
         $composer,
         "C(SleeveNerdStats)N(song,modifier)423@18133L29,425@18233L29,426@18318L29,427@18402L29,436@18968L92,438@19061L83,443@19449L10,450@19642L2109:PlayerControls.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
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
            ComposerKt.traceEventStart(242928739, $dirty, -1, "com.music.bitchord.ui.player.SleeveNerdStats (PlayerControls.kt:422)");
         }

         State showNerdStats$delegate = FlowExtKt.collectAsStateWithLifecycle(
            PlayerHostKt.getPlayerSettings().getShowNerdStats(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         if (!SleeveNerdStats$lambda$0(showNerdStats$delegate)) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var85 = $composer.endRestartGroup();
            if (var85 != null) {
               var85.updateScope(PlayerControlsKt::SleeveNerdStats$lambda$1);
            }

            return;
         }

         State nerdStats$delegate = FlowExtKt.collectAsStateWithLifecycle(NerdStats.INSTANCE.getCurrent(), (LifecycleOwner)null, null, null, $composer, 0, 7);
         State smartFadeOn$delegate = FlowExtKt.collectAsStateWithLifecycle(
            PlayerHostKt.getPlayerSettings().getSmartFadeEnabled(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         State smartAnalysis$delegate = FlowExtKt.collectAsStateWithLifecycle(
            PlayerHostKt.getPlayerSettings().getSmartAnalysis(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         ComposerKt.sourceInformationMarkerStart($composer, 1526314815, "CC(remember):PlayerControls.kt#9igjgp");
         Composer x$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = x$iv.rememberedValue();
         int var16/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var17/* $VF was: $i$a$-cache-PlayerControlsKt$SleeveNerdStats$inParty$2 */ = 0;
            Flow $this$map$iv = PlayerPlatform.INSTANCE.getHost().getParty();
            int $i$f$map = 0;
            Flow $this$unsafeTransform$iv$iv = $this$map$iv;
            int $i$f$unsafeTransform = 0;
            int $i$f$unsafeFlow = 0;
            Object value$iv = FlowKt.distinctUntilChanged(new PlayerControlsKt$SleeveNerdStats$lambda$5$$inlined$map$1($this$unsafeTransform$iv$iv));
            x$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         Flow nerdStyle = (Flow)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         State inParty$delegate = FlowExtKt.collectAsStateWithLifecycle(
            nerdStyle, PlayerPlatform.INSTANCE.getHost().getParty().getValue().getInParty(), null, null, null, $composer, 0, 14
         );
         TextStyle var81 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall();
         long var10016 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.55F, 0.0F, 0.0F, 0.0F, 14, null
         );
         float var54 = 0.0F;
         float y$iv = 1.0F;
         $i$f$cache = 0;
         it$iv = var54;
         float val2$iv$iv = y$iv;
         int $i$f$packFloats = 0;
         long v1$iv$iv = Float.floatToRawIntBits((float)it$iv);
         long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
         TextStyle nerdStylex = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
            var81,
            0L,
            0L,
            null,
            null,
            null,
            null,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            new Shadow(var10016, Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L), 4.0F, null),
            null,
            0,
            0,
            0L,
            null,
            null,
            null,
            0,
            0,
            null,
            16769023,
            null
         );
         Horizontal var55 = Alignment.Companion.getCenterHorizontally();
         Modifier var57 = modifier;
         Horizontal var61 = var55;
         Composer var63 = $composer;
         $i$f$packFloats = 384 | 14 & $dirty >> 3;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            var63, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, var61, var63, 14 & $i$f$packFloats >> 3 | 112 & $i$f$packFloats >> 3
         );
         Modifier var71 = var57;
         MeasurePolicy var72 = measurePolicy$iv;
         Composer var73 = var63;
         int $changed$iv$iv = 112 & $i$f$packFloats << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(var73, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var73, 0));
         CompositionLocalMap localMap$iv$iv = var73.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(var73, var71);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = var73;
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
         int var33/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var72, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var36/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $i$f$packFloats >> 6;
         Composer $composerx = $composer$iv;
         ColumnScope $this$SleeveNerdStats_u24lambda_u247 = ColumnScopeInstance.INSTANCE;
         int var40/* $VF was: $i$a$-Column-PlayerControlsKt$SleeveNerdStats$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 84901872, "C:PlayerControls.kt#weqrxu");
         Snapshot var41 = SleeveNerdStats$lambda$2(nerdStats$delegate);
         String var82;
         if (var41 == null) {
            $composerx.startReplaceGroup(84851402);
            $composerx.endReplaceGroup();
            var82 = null;
         } else {
            $composerx.startReplaceGroup(1111115799);
            ComposerKt.sourceInformation($composerx, "454@19766L10");
            String stats = describe(var41, $composerx, 0);
            $composerx.endReplaceGroup();
            var82 = stats;
         }

         String var43 = var82;
         if (var43 == null) {
            $composerx.startReplaceGroup(84872420);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(84872421);
            ComposerKt.sourceInformation($composerx, "*455@19805L267");
            String stats = var43;
            int var44/* $VF was: $i$a$-let-PlayerControlsKt$SleeveNerdStats$2$1 */ = 0;
            long var45 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.65F, 0.0F, 0.0F, 0.0F, 14, null
            );
            int var47 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            int var48 = TextAlign.Companion.getCenter_e0LSkKk/* $VF was: getCenter-e0LSkKk */();
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               stats,
               null,
               var45,
               0L,
               null,
               null,
               null,
               0L,
               null,
               TextAlign.box_impl/* $VF was: box-impl */(var48),
               0L,
               var47,
               false,
               1,
               0,
               null,
               nerdStylex,
               $composerx,
               384,
               3120,
               54778
            );
            $composerx.endReplaceGroup();
         }

         if (SleeveNerdStats$lambda$3(smartFadeOn$delegate)) {
            $composerx.startReplaceGroup(85423384);
            ComposerKt.sourceInformation($composerx, "468@20298L1437");
            String var83;
            if (SleeveNerdStats$lambda$6(inParty$delegate)) {
               $composerx.startReplaceGroup(1111151424);
               ComposerKt.sourceInformation($composerx, "477@20878L51");
               String var74 = StringResourcesKt.stringResource(String0_commonMainKt.getAutomix_stopped_in_party(Res.string.INSTANCE), $composerx, 0);
               $composerx.endReplaceGroup();
               var83 = var74;
            } else if (song.isVideoOrigin()) {
               $composerx.startReplaceGroup(1111155203);
               ComposerKt.sourceInformation($composerx, "479@20996L54");
               String var75 = StringResourcesKt.stringResource(String0_commonMainKt.getAutomix_not_supported_video(Res.string.INSTANCE), $composerx, 0);
               $composerx.endReplaceGroup();
               var83 = var75;
            } else {
               $composerx.startReplaceGroup(1111158027);
               ComposerKt.sourceInformation($composerx, "482@21201L16,483@21262L16,480@21079L222");
               StringResource var84 = String0_commonMainKt.getAutomix_analysis_status(Res.string.INSTANCE);
               Object[] var78 = new Object[]{
                  localizedLabel(SleeveNerdStats$lambda$4(smartAnalysis$delegate).getCurrent(), $composerx, 0),
                  localizedLabel(SleeveNerdStats$lambda$4(smartAnalysis$delegate).getNext(), $composerx, 0)
               };
               String var76 = StringResourcesKt.stringResource(var84, var78, $composerx, 0);
               $composerx.endReplaceGroup();
               var83 = var76;
            }

            var43 = var83;
            long var49 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.5F, 0.0F, 0.0F, 0.0F, 14, null
            );
            int var80 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            int var51 = TextAlign.Companion.getCenter_e0LSkKk/* $VF was: getCenter-e0LSkKk */();
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               var43,
               null,
               var49,
               0L,
               null,
               null,
               null,
               0L,
               null,
               TextAlign.box_impl/* $VF was: box-impl */(var51),
               0L,
               var80,
               false,
               1,
               0,
               null,
               nerdStylex,
               $composerx,
               384,
               3120,
               54778
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(86814261);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var73);
         ComposerKt.sourceInformationMarkerEnd(var63);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var86 = $composer.endRestartGroup();
      if (var86 != null) {
         var86.updateScope(PlayerControlsKt::SleeveNerdStats$lambda$8);
      }
   }

   @FunctionKeyMeta(key = 1552452310, startOffset = 21962, endOffset = 24974)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void TransportRow(
      boolean isPlaying,
      boolean isLoading,
      boolean previousEnabled,
      boolean nextEnabled,
      @NotNull Function0<Unit> onPrevious,
      @NotNull Function0<Unit> onPlayPause,
      @NotNull Function0<Unit> onNext,
      boolean compact,
      @Nullable Composer $composer,
      int $changed,
      int var10
   ) {
      Intrinsics.checkNotNullParameter(onPrevious, "onPrevious");
      Intrinsics.checkNotNullParameter(onPlayPause, "onPlayPause");
      Intrinsics.checkNotNullParameter(onNext, "onNext");
      $composer = $composer.startRestartGroup(1552452310);
      ComposerKt.sourceInformation(
         $composer,
         "C(TransportRow)N(isPlaying,isLoading,previousEnabled,nextEnabled,onPrevious,onPlayPause,onNext,compact)529@23014L1958:PlayerControls.kt#weqrxu"
      );
      int $dirty = $changed;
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
         $dirty |= $composer.changedInstance(onPrevious) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onPlayPause) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onNext) ? 1048576 : 524288;
      }

      if ((var10 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(compact) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
         if ((var10 & 128) != 0) {
            compact = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1552452310, $dirty, -1, "com.music.bitchord.ui.player.TransportRow (PlayerControls.kt:521)");
         }

         float var10000;
         if (compact) {
            int $this$dp$iv = 43;
            int $i$f$getDp = 0;
            var10000 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         } else {
            int $this$dp$iv = 56;
            int $i$f$getDp = 0;
            var10000 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         float playSize = var10000;
         if (compact) {
            int $this$dp$iv = 76;
            int $i$f$getDp = 0;
            var10000 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         } else {
            int $this$dp$iv = 92;
            int $i$f$getDp = 0;
            var10000 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         float playTouch = var10000;
         if (compact) {
            int $this$dp$iv = 46;
            int $i$f$getDp = 0;
            var10000 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         } else {
            var10000 = PLAYER_SKIP_ICON_SIZE;
         }

         float skipSize = var10000;
         Modifier var86 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         androidx.compose.foundation.layout.Arrangement.Horizontal var87 = Arrangement.INSTANCE.getSpaceAround();
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         short $changed$iv = 438;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var87, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         Modifier modifier$iv$iv = var86;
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
         int var35/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var38/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$TransportRow_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var42/* $VF was: $i$a$-Row-PlayerControlsKt$TransportRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 811334230, "C538@23448L42,536@23347L346,567@24737L38,565@24640L326:PlayerControls.kt#weqrxu");
         TransportGlyph_aC_nel8/* $VF was: TransportGlyph-aC-nel8 */(
            BitChordIcons.INSTANCE.getTransportPrevious(),
            StringResourcesKt.stringResource(String1_commonMainKt.getWidget_previous(Res.string.INSTANCE), $composerx, 0),
            skipSize,
            PLAYER_SKIP_TOUCH_SIZE,
            onPrevious,
            previousEnabled,
            Haptic.SkipPrevious,
            $composerx,
            1575936 | 57344 & $dirty | 458752 & $dirty << 9,
            0
         );
         if (isLoading) {
            $composerx.startReplaceGroup(811665433);
            ComposerKt.sourceInformation($composerx, "548@23869L301");
            Modifier modifier$iv = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, playTouch);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            Composer $composer$ivxx = $composerx;
            int $changed$ivxx = 48;
            int $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$iv = false;
            MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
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
            int var63/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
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
            int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
            Composer $composer$ivxxx = $composer$iv$iv$ivx;
            int var66/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxx = 6 | 112 & $changed$ivxx >> 6;
            Composer $composerxx = $composer$ivxxx;
            BoxScope $this$TransportRow_u24lambda_u240_u240 = BoxScopeInstance.INSTANCE;
            int var70/* $VF was: $i$a$-Box-PlayerControlsKt$TransportRow$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, 1949814462, "C549@23954L202:PlayerControls.kt#weqrxu");
            long var71 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
            int $this$dp$iv = 3;
            int $i$f$getDp = 0;
            float var75 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
            Modifier var93 = Modifier.Companion;
            float var10001;
            if (compact) {
               $i$f$getDp = 30;
               int $i$f$getDpx = 0;
               var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
            } else {
               $i$f$getDp = 38;
               int $i$f$getDpx = 0;
               var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
            }

            ProgressIndicatorKt.CircularProgressIndicator_LxG7B9w/* $VF was: CircularProgressIndicator-LxG7B9w */(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var93, var10001), var71, var75, 0L, 0, $composerxx, 432, 24
            );
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(812130123);
            ComposerKt.sourceInformation($composerx, "558@24354L68,556@24200L421");
            TransportGlyph_aC_nel8/* $VF was: TransportGlyph-aC-nel8 */(
               isPlaying ? BitChordIcons.INSTANCE.getTransportPause() : BitChordIcons.INSTANCE.getTransportPlay(),
               StringResourcesKt.stringResource(
                  isPlaying ? String0_commonMainKt.getPause(Res.string.INSTANCE) : String0_commonMainKt.getPlay(Res.string.INSTANCE), $composerx, 0
               ),
               playSize,
               playTouch,
               onPlayPause,
               false,
               isPlaying ? Haptic.Pause : Haptic.Resume,
               $composerx,
               57344 & $dirty >> 3,
               32
            );
            $composerx.endReplaceGroup();
         }

         TransportGlyph_aC_nel8/* $VF was: TransportGlyph-aC-nel8 */(
            BitChordIcons.INSTANCE.getTransportNext(),
            StringResourcesKt.stringResource(String1_commonMainKt.getWidget_next(Res.string.INSTANCE), $composerx, 0),
            skipSize,
            PLAYER_SKIP_TOUCH_SIZE,
            onNext,
            nextEnabled,
            Haptic.SkipNext,
            $composerx,
            1575936 | 57344 & $dirty >> 6 | 458752 & $dirty << 6,
            0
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

      ScopeUpdateScope var94 = $composer.endRestartGroup();
      if (var94 != null) {
         var94.updateScope(PlayerControlsKt::TransportRow$lambda$1);
      }
   }

   public static final float getVOLUME_ROW_HEIGHT() {
      return VOLUME_ROW_HEIGHT;
   }

   @FunctionKeyMeta(key = 1686295374, startOffset = 25181, endOffset = 26556)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void VolumeRow(
      @NotNull Function0<Float> value,
      @NotNull Function1<? super Float, Unit> onValueChange,
      @NotNull Function0<Unit> onValueChangeFinished,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(value, "value");
      Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
      Intrinsics.checkNotNullParameter(onValueChangeFinished, "onValueChangeFinished");
      $composer = $composer.startRestartGroup(1686295374);
      ComposerKt.sourceInformation($composer, "C(VolumeRow)N(value,onValueChange,onValueChangeFinished)592@25464L1090:PlayerControls.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(value) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onValueChange) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onValueChangeFinished) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1686295374, $dirty, -1, "com.music.bitchord.ui.player.VolumeRow (PlayerControls.kt:590)");
         }

         float level = ((Number)value.invoke()).floatValue();
         Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         short $changed$iv = 390;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = modifier$iv;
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
         int var27/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var30/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$VolumeRow_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Row-PlayerControlsKt$VolumeRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1522971535, "C600@25866L200,606@26075L29,607@26113L435:PlayerControls.kt#weqrxu");
         ImageVector $this$dp$iv = BitChordIcons.INSTANCE.TransportVolume(level);
         long var36 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.5F, 0.0F, 0.0F, 0.0F, 14, null
         );
         Modifier var10000 = Modifier.Companion;
         int $this$dp$ivx = 18;
         int $i$f$getDp = 0;
         Modifier $i$f$getDpx = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */($this$dp$iv, null, $i$f$getDpx, var36, $composerx, 3504, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 10;
         int $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
         );
         $i$f$getDpxx = 4;
         int $i$f$getDpxxx = 0;
         float var52 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxx);
         $i$f$getDpxxx = 8;
         int $i$f$getDpxxxx = 0;
         float var55 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxxx);
         long var43 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.92F, 0.0F, 0.0F, 0.0F, 14, null
         );
         long var45 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.64F, 0.0F, 0.0F, 0.0F, 14, null
         );
         long var47 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.18F, 0.0F, 0.0F, 0.0F, 14, null
         );
         Modifier var49 = RowScope.weight$default($this$VolumeRow_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
         ThinSliderKt.ThinSlider_zxzOh9s/* $VF was: ThinSlider-zxzOh9s */(
            level,
            onValueChange,
            var49,
            onValueChangeFinished,
            false,
            null,
            false,
            null,
            var52,
            var55,
            var43,
            var45,
            var47,
            0L,
            $composerx,
            905969664 | 112 & $dirty | 7168 & $dirty << 3,
            438,
            8432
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

      ScopeUpdateScope var58 = $composer.endRestartGroup();
      if (var58 != null) {
         var58.updateScope(PlayerControlsKt::VolumeRow$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -581467007, startOffset = 26956, endOffset = 33575)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void PlayerActionRow(
      boolean lyricsOpen,
      boolean queueOpen,
      boolean shuffleEnabled,
      int repeatMode,
      boolean autoplayEnabled,
      @NotNull Function0<Unit> onToggleLyrics,
      @NotNull Function0<Unit> onToggleQueue,
      @NotNull Function0<Unit> onToggleShuffle,
      @NotNull Function0<Unit> onCycleRepeat,
      @NotNull Function0<Unit> onToggleAutoplay,
      @NotNull Function0<Unit> onOpenOutput,
      @NotNull Function0<Unit> onListenTogether,
      @NotNull Function0<Unit> onOpenListenTogetherMembers,
      boolean showLyricsAndQueue,
      @Nullable Composer $composer,
      int $changed,
      int $changed1,
      int var17
   ) {
      Intrinsics.checkNotNullParameter(onToggleLyrics, "onToggleLyrics");
      Intrinsics.checkNotNullParameter(onToggleQueue, "onToggleQueue");
      Intrinsics.checkNotNullParameter(onToggleShuffle, "onToggleShuffle");
      Intrinsics.checkNotNullParameter(onCycleRepeat, "onCycleRepeat");
      Intrinsics.checkNotNullParameter(onToggleAutoplay, "onToggleAutoplay");
      Intrinsics.checkNotNullParameter(onOpenOutput, "onOpenOutput");
      Intrinsics.checkNotNullParameter(onListenTogether, "onListenTogether");
      Intrinsics.checkNotNullParameter(onOpenListenTogetherMembers, "onOpenListenTogetherMembers");
      $composer = $composer.startRestartGroup(-581467007);
      ComposerKt.sourceInformation(
         $composer,
         "C(PlayerActionRow)N(lyricsOpen,queueOpen,shuffleEnabled,repeatMode,autoplayEnabled,onToggleLyrics,onToggleQueue,onToggleShuffle,onCycleRepeat,onToggleAutoplay,onOpenOutput,onListenTogether,onOpenListenTogetherMembers,showLyricsAndQueue)652@27796L5777,652@27752L5821:PlayerControls.kt#weqrxu"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(lyricsOpen) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(queueOpen) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(shuffleEnabled) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(repeatMode) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(autoplayEnabled) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onToggleLyrics) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onToggleQueue) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onToggleShuffle) ? 8388608 : 4194304;
      }

      if (($changed & 100663296) == 0) {
         $dirty |= $composer.changedInstance(onCycleRepeat) ? 67108864 : 33554432;
      }

      if (($changed & 805306368) == 0) {
         $dirty |= $composer.changedInstance(onToggleAutoplay) ? 536870912 : 268435456;
      }

      if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changedInstance(onOpenOutput) ? 4 : 2;
      }

      if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changedInstance(onListenTogether) ? 32 : 16;
      }

      if (($changed1 & 384) == 0) {
         $dirty1 |= $composer.changedInstance(onOpenListenTogetherMembers) ? 256 : 128;
      }

      if ((var17 & 8192) != 0) {
         $dirty1 |= 3072;
      } else if (($changed1 & 3072) == 0) {
         $dirty1 |= $composer.changed(showLyricsAndQueue) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 1171) != 1170, $dirty & 1)) {
         if ((var17 & 8192) != 0) {
            showLyricsAndQueue = true;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-581467007, $dirty, $dirty1, "com.music.bitchord.ui.player.PlayerActionRow (PlayerControls.kt:651)");
         }

         BoxWithConstraintsKt.BoxWithConstraints(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null),
            null,
            false,
            ComposableLambdaKt.rememberComposableLambda(-439852693, true, PlayerControlsKt::PlayerActionRow$lambda$0, $composer, 54),
            $composer,
            3078,
            6
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(PlayerControlsKt::PlayerActionRow$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1127436116, startOffset = 33951, endOffset = 35395)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void CircleGlyph_gXMAzVA/* $VF was: CircleGlyph-gXMAzVA */(
      @NotNull ImageVector icon,
      @NotNull String contentDescription,
      @NotNull Function0<Unit> onClick,
      boolean active,
      float diameter,
      long tint,
      @Nullable Haptic haptic,
      @Nullable Composer $composer,
      int $changed,
      int var10
   ) {
      Intrinsics.checkNotNullParameter(icon, "icon");
      Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(1127436116);
      ComposerKt.sourceInformation(
         $composer,
         "C(CircleGlyph)N(icon,contentDescription,onClick,active,diameter:c#ui.unit.Dp,tint:c#ui.graphics.Color,haptic)780@34364L17,781@34403L107,790@34681L17,792@34759L39,794@34849L78,785@34515L878:PlayerControls.kt#weqrxu"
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

      if ((var10 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(active) ? 2048 : 1024;
      }

      if ((var10 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(diameter) ? 16384 : 8192;
      }

      if ((var10 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(tint) ? 131072 : 65536;
      }

      if ((var10 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(haptic == null ? -1 : haptic.ordinal()) ? 1048576 : 524288;
      }

      if ($composer.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
         if ((var10 & 8) != 0) {
            active = false;
         }

         if ((var10 & 16) != 0) {
            int $this$dp$iv = 34;
            int $i$f$getDp = 0;
            diameter = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         if ((var10 & 32) != 0) {
            tint = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         }

         if ((var10 & 64) != 0) {
            haptic = Haptic.Tap;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1127436116, $dirty, -1, "com.music.bitchord.ui.player.CircleGlyph (PlayerControls.kt:779)");
         }

         Haptics haptics = Haptics_jvmKt.rememberHaptics($composer, 0);
         State discAlpha$delegate = AnimateAsStateKt.animateFloatAsState(active ? 0.34F : 0.18F, null, 0.0F, "glyphDisc", null, $composer, 3072, 22);
         Modifier var10000 = PlayerHoverKt.playerHoverDisc(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, diameter), RoundedCornerShapeKt.getCircleShape()),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
                  CircleGlyph_gXMAzVA$lambda$0(discAlpha$delegate),
                  0.0F,
                  0.0F,
                  0.0F,
                  14,
                  null
               ),
               null,
               2,
               null
            ),
            0.0F,
            $composer,
            0,
            1
         );
         ComposerKt.sourceInformationMarkerStart($composer, 1134374779, "CC(remember):PlayerControls.kt#9igjgp");
         Composer contentAlignment$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = contentAlignment$iv.rememberedValue();
         int var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var70;
         if (it$iv == Composer.Companion.getEmpty()) {
            Modifier var42 = var10000;
            int var20/* $VF was: $i$a$-cache-PlayerControlsKt$CircleGlyph$1 */ = 0;
            var70 = InteractionSourceKt.MutableInteractionSource();
            var10000 = var42;
            Object value$iv = var70;
            contentAlignment$iv.updateRememberedValue(value$iv);
            var70 = (MutableInteractionSource)value$iv;
         } else {
            var70 = (MutableInteractionSource)it$iv;
         }

         MutableInteractionSource modifier$iv = var70;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var70 = modifier$iv;
         Object var10002 = null;
         boolean var10003 = false;
         Object var10004 = null;
         Object var10005 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 1134377698, "CC(remember):PlayerControls.kt#9igjgp");
         contentAlignment$iv = $composer;
         invalid$iv = $composer.changed(haptics) | ($dirty & 3670016) == 1048576 | ($dirty & 896) == 256;
         $i$f$cache = 0;
         it$iv = contentAlignment$iv.rememberedValue();
         var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10006;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10006 = it$iv;
         } else {
            Object var47 = null;
            Object var46 = null;
            boolean var45 = false;
            Object var44 = null;
            MutableInteractionSource var43 = modifier$iv;
            Modifier var68 = var10000;
            int var65/* $VF was: $i$a$-cache-PlayerControlsKt$CircleGlyph$2 */ = 0;
            Function0 var48 = PlayerControlsKt::CircleGlyph_gXMAzVA$lambda$2$0;
            var10000 = var68;
            var70 = var43;
            var10002 = var44;
            var10003 = var45;
            var10004 = var46;
            var10005 = var47;
            Object value$iv = var48;
            contentAlignment$iv.updateRememberedValue(value$iv);
            var10006 = value$iv;
         }

         Function0 var52 = (Function0)var10006;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var53 = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
            var10000, var70, (Indication)var10002, var10003, (String)var10004, (Role)var10005, var52, 28, null
         );
         Alignment var55 = Alignment.Companion.getCenter();
         Composer var59 = $composer;
         it$iv = 48;
         var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var59, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         invalid$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var55, invalid$iv);
         Modifier var67 = var53;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var59;
         int $changed$iv$iv = 112 & it$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var67);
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
         int var37/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$CircleGlyph_gXMAzVA_u24lambda_u243 = BoxScopeInstance.INSTANCE;
         int var41/* $VF was: $i$a$-Box-PlayerControlsKt$CircleGlyph$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -807620036, "C804@35139L248,800@34990L397:PlayerControls.kt#weqrxu");
         CrossfadeKt.Crossfade(
            icon,
            null,
            AnimationSpecKt.tween$default(180, 0, null, 6, null),
            "playerMenuGlyph",
            ComposableLambdaKt.rememberComposableLambda(-480231761, true, PlayerControlsKt::CircleGlyph_gXMAzVA$lambda$3$0, $composerx, 54),
            $composerx,
            28032 | 14 & $dirty,
            2
         );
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

      ScopeUpdateScope var69 = $composer.endRestartGroup();
      if (var69 != null) {
         var69.updateScope(PlayerControlsKt::CircleGlyph_gXMAzVA$lambda$4);
      }
   }

   @FunctionKeyMeta(key = 95951940, startOffset = 35762, endOffset = 36858)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void TransportGlyph_aC_nel8/* $VF was: TransportGlyph-aC-nel8 */(
      ImageVector icon,
      String contentDescription,
      float size,
      float touchSize,
      Function0<Unit> onClick,
      boolean enabled,
      Haptic haptic,
      Composer $composer,
      int $changed,
      int var9
   ) {
      $composer = $composer.startRestartGroup(95951940);
      ComposerKt.sourceInformation(
         $composer,
         "C(TransportGlyph)N(icon,contentDescription,size:c#ui.unit.Dp,touchSize:c#ui.unit.Dp,onClick,enabled,haptic)833@36036L17,835@36152L109,843@36388L39,846@36513L78,839@36266L590:PlayerControls.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(icon) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(contentDescription) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(size) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= (var9 & 8) == 0 && $composer.changed(touchSize) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 16384 : 8192;
      }

      if ((var9 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(enabled) ? 131072 : 65536;
      }

      if ((var9 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(haptic == null ? -1 : haptic.ordinal()) ? 1048576 : 524288;
      }

      if ($composer.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
         $composer.startDefaults();
         if (($changed & 1) != 0 && !$composer.getDefaultsInvalid()) {
            $composer.skipToGroupEnd();
            if ((var9 & 8) != 0) {
               $dirty &= -7169;
            }
         } else {
            if ((var9 & 8) != 0) {
               touchSize = size;
               $dirty &= -7169;
            }

            if ((var9 & 32) != 0) {
               enabled = true;
            }

            if ((var9 & 64) != 0) {
               haptic = Haptic.Tap;
            }
         }

         $composer.endDefaults();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(95951940, $dirty, -1, "com.music.bitchord.ui.player.TransportGlyph (PlayerControls.kt:832)");
         }

         Haptics haptics = Haptics_jvmKt.rememberHaptics($composer, 0);
         State alpha$delegate = AnimateAsStateKt.animateFloatAsState(enabled ? 1.0F : 0.3F, null, 0.0F, "transportAlpha", null, $composer, 3072, 22);
         Modifier var10000 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, touchSize);
         ComposerKt.sourceInformationMarkerStart($composer, 2015521195, "CC(remember):PlayerControls.kt#9igjgp");
         Composer contentAlignment$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = contentAlignment$iv.rememberedValue();
         int var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var70;
         if (it$iv == Composer.Companion.getEmpty()) {
            Modifier var44 = var10000;
            int var19/* $VF was: $i$a$-cache-PlayerControlsKt$TransportGlyph$1 */ = 0;
            var70 = InteractionSourceKt.MutableInteractionSource();
            var10000 = var44;
            Object value$iv = var70;
            contentAlignment$iv.updateRememberedValue(value$iv);
            var70 = (MutableInteractionSource)value$iv;
         } else {
            var70 = (MutableInteractionSource)it$iv;
         }

         MutableInteractionSource modifier$iv = var70;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var70 = modifier$iv;
         Object var10002 = null;
         boolean var10003 = enabled;
         Object var10004 = null;
         Object var10005 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 2015525234, "CC(remember):PlayerControls.kt#9igjgp");
         contentAlignment$iv = $composer;
         invalid$iv = $composer.changed(haptics) | ($dirty & 3670016) == 1048576 | ($dirty & 57344) == 16384;
         $i$f$cache = 0;
         it$iv = contentAlignment$iv.rememberedValue();
         var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10006;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10006 = it$iv;
         } else {
            Object var49 = null;
            Object var48 = null;
            boolean var47 = enabled;
            Object var46 = null;
            MutableInteractionSource var45 = modifier$iv;
            Modifier var68 = var10000;
            int var65/* $VF was: $i$a$-cache-PlayerControlsKt$TransportGlyph$2 */ = 0;
            Function0 var50 = PlayerControlsKt::TransportGlyph_aC_nel8$lambda$2$0;
            var10000 = var68;
            var70 = var45;
            var10002 = var46;
            var10003 = var47;
            var10004 = var48;
            var10005 = var49;
            Object value$iv = var50;
            contentAlignment$iv.updateRememberedValue(value$iv);
            var10006 = value$iv;
         }

         Function0 var52 = (Function0)var10006;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var53 = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
            var10000, var70, (Indication)var10002, var10003, (String)var10004, (Role)var10005, var52, 24, null
         );
         Alignment var55 = Alignment.Companion.getCenter();
         Composer var59 = $composer;
         it$iv = 48;
         var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var59, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         invalid$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var55, invalid$iv);
         Modifier var67 = var53;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var59;
         int $changed$iv$iv = 112 & it$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var67);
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
         int var33/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var36/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$TransportGlyph_aC_nel8_u24lambda_u243 = BoxScopeInstance.INSTANCE;
         int var40/* $VF was: $i$a$-Box-PlayerControlsKt$TransportGlyph$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 738289397, "C852@36654L196:PlayerControls.kt#weqrxu");
         long var41 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), TransportGlyph_aC_nel8$lambda$0(alpha$delegate), 0.0F, 0.0F, 0.0F, 14, null
         );
         Modifier var43 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, size);
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(icon, contentDescription, var43, var41, $composerx, 14 & $dirty | 112 & $dirty, 0);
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

      ScopeUpdateScope var69 = $composer.endRestartGroup();
      if (var69 != null) {
         var69.updateScope(PlayerControlsKt::TransportGlyph_aC_nel8$lambda$4);
      }
   }

   private static final float pillWidth(int segments) {
      float var1 = PILL_SEGMENT_WIDTH;
      int other$iv = segments;
      int var3/* $VF was: $i$f$times-u2uoSUM */ = 0;
      var1 = Dp.constructor_impl/* $VF was: constructor-impl */(var1 * other$iv);
      other$iv = 1;
      var3/* $VF was: $i$f$times-u2uoSUM */ = 0;
      float var7 = Dp.constructor_impl/* $VF was: constructor-impl */(other$iv);
      var3/* $VF was: $i$f$times-u2uoSUM */ = segments - 1;
      int var4/* $VF was: $i$f$times-u2uoSUMx */ = 0;
      float var8 = Dp.constructor_impl/* $VF was: constructor-impl */(var7 * var3/* $VF was: $i$f$times-u2uoSUM */);
      var3/* $VF was: $i$f$times-u2uoSUM */ = 0;
      return Dp.constructor_impl/* $VF was: constructor-impl */(var1 + var8);
   }

   @FunctionKeyMeta(key = -1849192399, startOffset = 38715, endOffset = 39273)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   private static final void Pill(
      Modifier modifier, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed, int var4
   ) {
      $composer = $composer.startRestartGroup(-1849192399);
      ComposerKt.sourceInformation($composer, "C(Pill)N(modifier,content)913@38814L457:PlayerControls.kt#weqrxu");
      int $dirty = $changed;
      if ((var4 & 1) != 0) {
         $dirty |= 6;
      } else if (($changed & 6) == 0) {
         $dirty |= $composer.changed(modifier) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(content) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if ((var4 & 1) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1849192399, $dirty, -1, "com.music.bitchord.ui.player.Pill (PlayerControls.kt:912)");
         }

         Modifier modifier$iv = AnimationModifierKt.animateContentSize$default(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(modifier, BOTTOM_ACTION_SIZE), RoundedCornerShapeKt.getCircleShape()),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.12F, 0.0F, 0.0F, 0.0F, 14, null
               ),
               null,
               2,
               null
            ),
            AnimationSpecKt.spring$default(0.82F, 400.0F, null, 4, null),
            null,
            2,
            null
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         int $changed$iv = 384 | 7168 & $dirty << 6;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = modifier$iv;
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
         int var29/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         content.invoke(RowScopeInstance.INSTANCE, $composer$ivx, 6 | 112 & $changed$iv >> 6);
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

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(PlayerControlsKt::Pill$lambda$0);
      }
   }

   @FunctionKeyMeta(key = 343927251, startOffset = 39295, endOffset = 39460)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void PillDivider(Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(343927251);
      ComposerKt.sourceInformation($composer, "C(PillDivider)931@39319L139:PlayerControls.kt#weqrxu");
      if ($composer.shouldExecute($changed != 0, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(343927251, $changed, -1, "com.music.bitchord.ui.player.PillDivider (PlayerControls.kt:930)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 1;
         int $i$f$getDp = 0;
         BoxKt.Box(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               SizeKt.fillMaxHeight$default(
                  SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), 0.0F, 1, null
               ),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.2F, 0.0F, 0.0F, 0.0F, 14, null
               ),
               null,
               2,
               null
            ),
            $composer,
            6
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var5 = $composer.endRestartGroup();
      if (var5 != null) {
         var5.updateScope(PlayerControlsKt::PillDivider$lambda$0);
      }
   }

   @FunctionKeyMeta(key = -1499955119, startOffset = 40087, endOffset = 41805)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void OutputPartyPill(Function0<Unit> onOutput, Function0<Unit> onParty, Function0<Unit> onOpenMembers, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1499955119);
      ComposerKt.sourceInformation(
         $composer, "C(OutputPartyPill)N(onOutput,onParty,onOpenMembers)958@40295L20,959@40325L1478,959@40320L1483:PlayerControls.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onOutput) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onParty) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onOpenMembers) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1499955119, $dirty, -1, "com.music.bitchord.ui.player.OutputPartyPill (PlayerControls.kt:957)");
         }

         PartyBadge badge = rememberPartyBadge($composer, 0);
         Pill(null, ComposableLambdaKt.rememberComposableLambda(-1894045374, true, PlayerControlsKt::OutputPartyPill$lambda$0, $composer, 54), $composer, 48, 1);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(PlayerControlsKt::OutputPartyPill$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -660398653, startOffset = 42148, endOffset = 45645)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void PillSegment_UvvLjgE/* $VF was: PillSegment-UvvLjgE */(
      String contentDescription,
      Function0<Unit> onClick,
      ImageVector icon,
      float iconSize,
      String label,
      String trailingLabel,
      boolean highlighted,
      Haptic haptic,
      boolean loading,
      long tapWindowMs,
      float width,
      Composer $composer,
      int $changed,
      int $changed1,
      int var15
   ) {
      $composer = $composer.startRestartGroup(-660398653);
      ComposerKt.sourceInformation(
         $composer,
         "C(PillSegment)N(contentDescription,onClick,icon,iconSize:c#ui.unit.Dp,label,trailingLabel,highlighted,haptic,loading,tapWindowMs,width:c#ui.unit.Dp)1015@42683L17,1016@42719L45,1017@42787L39,1018@42844L32,1032@43492L251,1040@43767L48,1022@43135L2508:PlayerControls.kt#weqrxu"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(contentDescription) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
      }

      if ((var15 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(icon) ? 256 : 128;
      }

      if ((var15 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(iconSize) ? 2048 : 1024;
      }

      if ((var15 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(label) ? 16384 : 8192;
      }

      if ((var15 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(trailingLabel) ? 131072 : 65536;
      }

      if ((var15 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(highlighted) ? 1048576 : 524288;
      }

      if ((var15 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(haptic == null ? -1 : haptic.ordinal()) ? 8388608 : 4194304;
      }

      if ((var15 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(loading) ? 67108864 : 33554432;
      }

      if ((var15 & 512) != 0) {
         $dirty |= 805306368;
      } else if (($changed & 805306368) == 0) {
         $dirty |= $composer.changed(tapWindowMs) ? 536870912 : 268435456;
      }

      if ((var15 & 1024) != 0) {
         $dirty1 |= 6;
      } else if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changed(width) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 3) != 2, $dirty & 1)) {
         if ((var15 & 4) != 0) {
            icon = null;
         }

         if ((var15 & 8) != 0) {
            iconSize = PILL_ICON_SIZE;
         }

         if ((var15 & 16) != 0) {
            label = null;
         }

         if ((var15 & 32) != 0) {
            trailingLabel = null;
         }

         if ((var15 & 64) != 0) {
            highlighted = false;
         }

         if ((var15 & 128) != 0) {
            haptic = Haptic.Tap;
         }

         if ((var15 & 256) != 0) {
            loading = false;
         }

         if ((var15 & 512) != 0) {
            tapWindowMs = 0L;
         }

         if ((var15 & 1024) != 0) {
            width = PILL_SEGMENT_WIDTH;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-660398653, $dirty, $dirty1, "com.music.bitchord.ui.player.PillSegment (PlayerControls.kt:1014)");
         }

         Haptics haptics = Haptics_jvmKt.rememberHaptics($composer, 0);
         ComposerKt.sourceInformationMarkerStart($composer, 1012072592, "CC(remember):PlayerControls.kt#9igjgp");
         Composer hover$delegate = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = hover$delegate.rememberedValue();
         int var25/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var26/* $VF was: $i$a$-cache-PlayerControlsKt$PillSegment$lastTap$1 */ = 0;
            Object value$iv = SnapshotLongStateKt.mutableLongStateOf(-tapWindowMs);
            hover$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableLongState interaction = (MutableLongState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableLongState lastTap = interaction;
         ComposerKt.sourceInformationMarkerStart($composer, 1012074762, "CC(remember):PlayerControls.kt#9igjgp");
         Composer var64 = $composer;
         boolean invalid$ivx = false;
         it$iv = 0;
         var25/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var64.rememberedValue();
         int var78/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (var25/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var82/* $VF was: $i$a$-cache-PlayerControlsKt$PillSegment$interaction$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            var64.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var25/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         MutableInteractionSource var62 = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource interactionx = var62;
         State hover$delegatex = PlayerHoverKt.rememberPlayerHover(interactionx, $composer, 6);
         float segmentAlpha = (highlighted ? 0.14F : 0.0F) + 0.08F * PillSegment_UvvLjgE$lambda$2(hover$delegatex);
         Modifier var97 = HoverableKt.hoverable$default(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(
                  SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, width), BOTTOM_ACTION_SIZE
               ),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), segmentAlpha, 0.0F, 0.0F, 0.0F, 14, null
               ),
               null,
               2,
               null
            ),
            interactionx,
            false,
            2,
            null
         );
         MutableInteractionSource var10001 = interactionx;
         Object var10002 = null;
         boolean var10003 = !loading;
         Object var10004 = null;
         Object var10005 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 1012097534, "CC(remember):PlayerControls.kt#9igjgp");
         it$iv = $composer;
         boolean invalid$ivxx = ($dirty & 1879048192) == 536870912 | $composer.changed(haptics) | ($dirty & 29360128) == 8388608 | ($dirty & 112) == 32;
         var78/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object it$ivx = it$iv.rememberedValue();
         int var28/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         Object var10006;
         if (!invalid$ivxx && it$ivx != Composer.Companion.getEmpty()) {
            var10006 = it$ivx;
         } else {
            Object var58 = null;
            Object var57 = null;
            boolean var56 = var10003;
            Object var55 = null;
            MutableInteractionSource var54 = interactionx;
            Modifier var53 = var97;
            int var29/* $VF was: $i$a$-cache-PlayerControlsKt$PillSegment$1 */ = 0;
            Function0 var59 = PlayerControlsKt::PillSegment_UvvLjgE$lambda$3$0;
            var97 = var53;
            var10001 = var54;
            var10002 = var55;
            var10003 = var56;
            var10004 = var57;
            var10005 = var58;
            Object value$iv = var59;
            it$iv.updateRememberedValue(value$iv);
            var10006 = value$iv;
         }

         Function0 var67 = (Function0)var10006;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var97 = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
            var97, var10001, (Indication)var10002, var10003, (String)var10004, (Role)var10005, var67, 24, null
         );
         boolean var100 = false;
         ComposerKt.sourceInformationMarkerStart($composer, 1012106131, "CC(remember):PlayerControls.kt#9igjgp");
         it$iv = $composer;
         invalid$ivxx = ($dirty & 14) == 4;
         var78/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         it$ivx = it$iv.rememberedValue();
         var28/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (!invalid$ivxx && it$ivx != Composer.Companion.getEmpty()) {
            var10002 = it$ivx;
         } else {
            boolean var94 = false;
            Modifier var93 = var97;
            int var89/* $VF was: $i$a$-cache-PlayerControlsKt$PillSegment$2 */ = 0;
            Function1 var95 = PlayerControlsKt::PillSegment_UvvLjgE$lambda$4$0;
            var97 = var93;
            var100 = var94;
            Object value$iv = var95;
            it$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function1 var68 = (Function1)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var69 = SemanticsModifierKt.semantics$default(var97, var100, var68, 1, null);
         Alignment var73 = Alignment.Companion.getCenter();
         Composer var81 = $composer;
         it$ivx = 48;
         var28/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var81, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         invalid$ivxx = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var73, invalid$ivxx);
         Modifier var92 = var69;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var81;
         int $changed$iv$iv = 112 & it$ivx << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var92);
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
         int var43/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var46/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & it$ivx >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$PillSegment_UvvLjgE_u24lambda_u245 = BoxScopeInstance.INSTANCE;
         int var50/* $VF was: $i$a$-Box-PlayerControlsKt$PillSegment$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1169535067, "C1048@44109L1528,1044@43954L1683:PlayerControls.kt#weqrxu");
         long tint = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), highlighted ? 1.0F : 0.75F, 0.0F, 0.0F, 0.0F, 14, null
         );
         CrossfadeKt.Crossfade(
            loading,
            null,
            AnimationSpecKt.tween$default(200, 0, null, 6, null),
            "pillSegmentLoading",
            ComposableLambdaKt.rememberComposableLambda(1467650504, true, PlayerControlsKt::PillSegment_UvvLjgE$lambda$5$0, $composerx, 54),
            $composerx,
            28032 | 14 & $dirty >> 24,
            2
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var81);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var99 = $composer.endRestartGroup();
      if (var99 != null) {
         var99.updateScope(PlayerControlsKt::PillSegment_UvvLjgE$lambda$6);
      }
   }

   @FunctionKeyMeta(key = -1434544977, startOffset = 46138, endOffset = 49065)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void OutputCaption(
      @Nullable String accountName, @NotNull Function0<Unit> onOpenOutput, @NotNull Function0<Unit> onOpenMembers, @Nullable Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter(onOpenOutput, "onOpenOutput");
      Intrinsics.checkNotNullParameter(onOpenMembers, "onOpenMembers");
      $composer = $composer.startRestartGroup(-1434544977);
      ComposerKt.sourceInformation(
         $composer,
         "C(OutputCaption)N(accountName,onOpenOutput,onOpenMembers)1108@46349L20,1109@46391L36,1110@46485L29,1111@46554L29,1140@48260L58:PlayerControls.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(accountName) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onOpenOutput) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onOpenMembers) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1434544977, $dirty, -1, "com.music.bitchord.ui.player.OutputCaption (PlayerControls.kt:1107)");
         }

         PartyBadge badge = rememberPartyBadge($composer, 0);
         String outputName = AudioOutputLabelsKt.rememberAudioOutputName(accountName, $composer, 14 & $dirty);
         State outputFormat$delegate = FlowExtKt.collectAsStateWithLifecycle(
            PlayerPlatform.INSTANCE.getHost().getOutputFormat(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         State nerdStats$delegate = FlowExtKt.collectAsStateWithLifecycle(NerdStats.INSTANCE.getCurrent(), (LifecycleOwner)null, null, null, $composer, 0, 7);
         boolean routeCarriesHiRes = OutputCaption$lambda$0(outputFormat$delegate).getCarriesHiRes();
         Snapshot var10000 = OutputCaption$lambda$1(nerdStats$delegate);
         boolean streamIsHiRes = var10000 != null ? var10000.isHiRes() : false;
         boolean isHiResOutput = streamIsHiRes && routeCarriesHiRes;
         String var15 = badge.getHostFirstName();
         String var43;
         if (var15 == null) {
            $composer.startReplaceGroup(-1602914120);
            $composer.endReplaceGroup();
            var43 = null;
         } else {
            $composer.startReplaceGroup(-1602914119);
            ComposerKt.sourceInformation($composer, "*1136@48058L50");
            String it = var15;
            int var20/* $VF was: $i$a$-let-PlayerControlsKt$OutputCaption$jamName$1 */ = 0;
            StringResource var44 = String0_commonMainKt.getListen_together_jam(Res.string.INSTANCE);
            Object[] var21 = new Object[]{it};
            String $this$cache$iv = StringResourcesKt.stringResource(var44, var21, $composer, 0);
            $composer.endReplaceGroup();
            var43 = $this$cache$iv;
         }

         String captionModifier = var43;
         String var45;
         if (captionModifier == null) {
            $composer.startReplaceGroup(86842661);
            ComposerKt.sourceInformation($composer, "1137@48122L54");
            var15 = StringResourcesKt.stringResource(String0_commonMainKt.getListen_together_jam_unnamed(Res.string.INSTANCE), $composer, 0);
            $composer.endReplaceGroup();
            var45 = var15;
         } else {
            $composer.startReplaceGroup(86839561);
            $composer.endReplaceGroup();
            var45 = captionModifier;
         }

         String jamName = var45;
         Modifier var46 = SizeKt.fillMaxWidth(Modifier.Companion, 0.65F);
         boolean var10001 = false;
         Object var10002 = null;
         Object var10003 = null;
         Object var10004 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 86847081, "CC(remember):PlayerControls.kt#9igjgp");
         Composer var35 = $composer;
         boolean invalid$iv = $composer.changed(badge) | ($dirty & 896) == 256 | ($dirty & 112) == 32;
         int $i$f$cache = 0;
         Object it$iv = var35.rememberedValue();
         int var40/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10005;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10005 = it$iv;
         } else {
            Object var27 = null;
            Object var26 = null;
            Object var25 = null;
            boolean var24 = false;
            Modifier var23 = var46;
            int var42/* $VF was: $i$a$-cache-PlayerControlsKt$OutputCaption$captionModifier$1 */ = 0;
            Function0 var28 = PlayerControlsKt::OutputCaption$lambda$3$0;
            var46 = var23;
            var10001 = var24;
            var10002 = var25;
            var10003 = var26;
            var10004 = var27;
            Object value$iv = var28;
            var35.updateRememberedValue(value$iv);
            var10005 = value$iv;
         }

         Function0 var32 = (Function0)var10005;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier captionModifierx = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            var46, var10001, (String)var10002, (Role)var10003, (MutableInteractionSource)var10004, var32, 15, null
         );
         if (!badge.getInParty() && isHiResOutput) {
            $composer.startReplaceGroup(-1602591161);
            ComposerKt.sourceInformation($composer, "1144@48448L10,1142@48370L300");
            TextStyle var34 = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
               MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(),
               0L,
               TextUnitKt.getSp(11),
               FontWeight.Companion.getSemiBold(),
               null,
               null,
               null,
               null,
               0L,
               null,
               null,
               null,
               0L,
               null,
               null,
               null,
               TextAlign.Companion.getCenter_e0LSkKk/* $VF was: getCenter-e0LSkKk */(),
               0,
               0L,
               null,
               null,
               null,
               0,
               0,
               null,
               16744441,
               null
            );
            ShimmerText_yrwZFoE/* $VF was: ShimmerText-yrwZFoE */(outputName, captionModifierx, var34, 0.0F, 0L, $composer, 0, 24);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-1602269722);
            ComposerKt.sourceInformation($composer, "1154@48795L10,1152@48692L365");
            var15 = badge.getInParty() ? jamName : outputName;
            TextStyle var36 = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
               MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(),
               0L,
               TextUnitKt.getSp(11),
               null,
               null,
               null,
               null,
               null,
               0L,
               null,
               null,
               null,
               0L,
               null,
               null,
               null,
               0,
               0,
               0L,
               null,
               null,
               null,
               0,
               0,
               null,
               16777213,
               null
            );
            long var37 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.55F, 0.0F, 0.0F, 0.0F, 14, null
            );
            it$iv = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            var40/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = TextAlign.Companion.getCenter_e0LSkKk/* $VF was: getCenter-e0LSkKk */();
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               var15,
               captionModifierx,
               var37,
               0L,
               null,
               null,
               null,
               0L,
               null,
               TextAlign.box_impl/* $VF was: box-impl */(var40/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */),
               0L,
               (int)it$iv,
               false,
               1,
               0,
               null,
               var36,
               $composer,
               384,
               3120,
               54776
            );
            $composer.endReplaceGroup();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var47 = $composer.endRestartGroup();
      if (var47 != null) {
         var47.updateScope(PlayerControlsKt::OutputCaption$lambda$4);
      }
   }

   private static final PartyBadge badge(PartyUi $this$badge) {
      boolean var10000 = $this$badge.getInParty();
      int var10001 = $this$badge.getMembers().size();
      Iterable $this$firstOrNull$iv = $this$badge.getMembers();
      int var10 = var10001;
      boolean var9 = var10000;
      int $i$f$firstOrNull = 0;
      Iterator var4 = $this$firstOrNull$iv.iterator();

      while (true) {
         if (var4.hasNext()) {
            Object element$iv = var4.next();
            PartyMember p0 = (PartyMember)element$iv;
            int var7/* $VF was: $i$a$-firstOrNull-PlayerControlsKt$badge$1 */ = 0;
            if (!p0.isHost()) {
               continue;
            }

            var10000 = (boolean)element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      String var10002;
      label31: {
         Object var11 = var10000;
         var10000 = var9;
         var10001 = var10;
         PartyMember var1 = (PartyMember)var11;
         if (var1 != null) {
            String var15 = var1.getDisplayName();
            if (var15 != null) {
               String var16 = StringsKt.trim(var15).toString();
               if (var16 != null) {
                  String var18 = var16;
                  Regex var20 = new Regex("\\s+");
                  byte var22 = 0;
                  List var17 = var20.split(var18, var22);
                  if (var17 != null) {
                     var18 = CollectionsKt.firstOrNull(var17);
                     if (var18 != null) {
                        String var21 = var18;
                        String var23 = var21;
                        var10 = var10;
                        var9 = var9;
                        int var8/* $VF was: $i$a$-takeIf-PlayerControlsKt$badge$2 */ = 0;
                        boolean var26 = !StringsKt.isBlank(var23);
                        var10000 = var9;
                        var10001 = var10;
                        var10002 = var26 ? var21 : null;
                        break label31;
                     }
                  }
               }
            }
         }

         var10002 = null;
      }

      String var12 = var10002;
      int var13 = var10001;
      boolean var14 = var10000;
      return new PartyBadge(var14, var13, var12);
   }

   @FunctionKeyMeta(key = 1238606568, startOffset = 49919, endOffset = 50210)
   @Composable
   public static final boolean rememberControlsLocked(@Nullable Composer $composer, int $changed) {
      ComposerKt.sourceInformationMarkerStart($composer, 1238606568, "C(rememberControlsLocked)1193@49976L99,1197@50103L90:PlayerControls.kt#weqrxu");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1238606568, $changed, -1, "com.music.bitchord.ui.player.rememberControlsLocked (PlayerControls.kt:1192)");
      }

      ComposerKt.sourceInformationMarkerStart($composer, 594972779, "CC(remember):PlayerControls.kt#9igjgp");
      Composer $this$cache$iv = $composer;
      boolean invalid$iv = false;
      int $i$f$cache = 0;
      Object it$iv = $this$cache$iv.rememberedValue();
      int var8/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var10000;
      if (it$iv == Composer.Companion.getEmpty()) {
         int var9/* $VF was: $i$a$-cache-PlayerControlsKt$rememberControlsLocked$locked$1 */ = 0;
         Flow $this$map$iv = PlayerPlatform.INSTANCE.getHost().getParty();
         int $i$f$map = 0;
         Flow $this$unsafeTransform$iv$iv = $this$map$iv;
         int $i$f$unsafeTransform = 0;
         int $i$f$unsafeFlow = 0;
         Object value$iv = FlowKt.distinctUntilChanged(new PlayerControlsKt$rememberControlsLocked$lambda$0$$inlined$map$1($this$unsafeTransform$iv$iv));
         $this$cache$iv.updateRememberedValue(value$iv);
         var10000 = value$iv;
      } else {
         var10000 = it$iv;
      }

      Flow var3 = (Flow)var10000;
      ComposerKt.sourceInformationMarkerEnd($composer);
      Flow locked = var3;
      boolean var15 = FlowExtKt.collectAsStateWithLifecycle(
            locked, PlayerPlatform.INSTANCE.getHost().getParty().getValue().getControlsLocked(), null, null, null, $composer, 0, 14
         )
         .getValue();
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var15;
   }

   @FunctionKeyMeta(key = 522542610, startOffset = 50486, endOffset = 50762)
   @Composable
   private static final PartyBadge rememberPartyBadge(Composer $composer, int $changed) {
      ComposerKt.sourceInformationMarkerStart($composer, 522542610, "C(rememberPartyBadge)1210@50542L92,1214@50662L83:PlayerControls.kt#weqrxu");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(522542610, $changed, -1, "com.music.bitchord.ui.player.rememberPartyBadge (PlayerControls.kt:1209)");
      }

      ComposerKt.sourceInformationMarkerStart($composer, -347723538, "CC(remember):PlayerControls.kt#9igjgp");
      Composer $this$cache$iv = $composer;
      boolean invalid$iv = false;
      int $i$f$cache = 0;
      Object it$iv = $this$cache$iv.rememberedValue();
      int var8/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var10000;
      if (it$iv == Composer.Companion.getEmpty()) {
         int var9/* $VF was: $i$a$-cache-PlayerControlsKt$rememberPartyBadge$badges$1 */ = 0;
         Flow $this$map$iv = PlayerPlatform.INSTANCE.getHost().getParty();
         int $i$f$map = 0;
         Flow $this$unsafeTransform$iv$iv = $this$map$iv;
         int $i$f$unsafeTransform = 0;
         int $i$f$unsafeFlow = 0;
         Object value$iv = FlowKt.distinctUntilChanged(new PlayerControlsKt$rememberPartyBadge$lambda$0$$inlined$map$1($this$unsafeTransform$iv$iv));
         $this$cache$iv.updateRememberedValue(value$iv);
         var10000 = value$iv;
      } else {
         var10000 = it$iv;
      }

      Flow var3 = (Flow)var10000;
      ComposerKt.sourceInformationMarkerEnd($composer);
      Flow badges = var3;
      PartyBadge var15 = FlowExtKt.collectAsStateWithLifecycle(
            badges, badge(PlayerPlatform.INSTANCE.getHost().getParty().getValue()), null, null, null, $composer, 0, 14
         )
         .getValue();
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var15;
   }

   @FunctionKeyMeta(key = 1848940771, startOffset = 50784, endOffset = 53244)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void BottomGlyph_0vH8DBg/* $VF was: BottomGlyph-0vH8DBg */(
      ImageVector icon,
      String contentDescription,
      Function0<Unit> onClick,
      boolean highlighted,
      Haptic haptic,
      String label,
      float iconSize,
      long tapWindowMs,
      Composer $composer,
      int $changed,
      int var11
   ) {
      $composer = $composer.startRestartGroup(1848940771);
      ComposerKt.sourceInformation(
         $composer,
         "C(BottomGlyph)N(icon,contentDescription,onClick,highlighted,haptic,label,iconSize:c#ui.unit.Dp,tapWindowMs)1241@51672L17,1245@51915L45,1254@52255L39,1256@52345L251,1264@52620L48,1246@51965L1277:PlayerControls.kt#weqrxu"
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

      if ((var11 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(highlighted) ? 2048 : 1024;
      }

      if ((var11 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(haptic == null ? -1 : haptic.ordinal()) ? 16384 : 8192;
      }

      if ((var11 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(label) ? 131072 : 65536;
      }

      if ((var11 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(iconSize) ? 1048576 : 524288;
      }

      if ((var11 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(tapWindowMs) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
         if ((var11 & 8) != 0) {
            highlighted = false;
         }

         if ((var11 & 16) != 0) {
            haptic = Haptic.Tap;
         }

         if ((var11 & 32) != 0) {
            label = null;
         }

         if ((var11 & 64) != 0) {
            int $this$dp$iv = 26;
            int $i$f$getDp = 0;
            iconSize = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         if ((var11 & 128) != 0) {
            tapWindowMs = 0L;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1848940771, $dirty, -1, "com.music.bitchord.ui.player.BottomGlyph (PlayerControls.kt:1240)");
         }

         Haptics haptics = Haptics_jvmKt.rememberHaptics($composer, 0);
         ComposerKt.sourceInformationMarkerStart($composer, -1284343376, "CC(remember):PlayerControls.kt#9igjgp");
         Composer contentAlignment$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = contentAlignment$iv.rememberedValue();
         int var20/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var21/* $VF was: $i$a$-cache-PlayerControlsKt$BottomGlyph$lastTap$1 */ = 0;
            Object value$iv = SnapshotLongStateKt.mutableLongStateOf(-tapWindowMs);
            contentAlignment$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableLongState modifier$iv = (MutableLongState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableLongState lastTap = modifier$iv;
         Modifier var93 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            ClipKt.clip(SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, BOTTOM_ACTION_SIZE), RoundedCornerShapeKt.getCircleShape()),
            highlighted
               ? Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.2F, 0.0F, 0.0F, 0.0F, 14, null
               )
               : Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */(),
            null,
            2,
            null
         );
         ComposerKt.sourceInformationMarkerStart($composer, -1284332502, "CC(remember):PlayerControls.kt#9igjgp");
         contentAlignment$iv = $composer;
         invalid$iv = false;
         $i$f$cache = 0;
         it$iv = contentAlignment$iv.rememberedValue();
         var20/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var96;
         if (it$iv == Composer.Companion.getEmpty()) {
            Modifier var47 = var93;
            int var81/* $VF was: $i$a$-cache-PlayerControlsKt$BottomGlyph$1 */ = 0;
            var96 = InteractionSourceKt.MutableInteractionSource();
            var93 = var47;
            Object value$iv = var96;
            contentAlignment$iv.updateRememberedValue(value$iv);
            var96 = (MutableInteractionSource)value$iv;
         } else {
            var96 = (MutableInteractionSource)it$iv;
         }

         MutableInteractionSource var57 = var96;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var96 = var57;
         Object var10002 = null;
         boolean var10003 = false;
         Object var10004 = null;
         Object var10005 = null;
         ComposerKt.sourceInformationMarkerStart($composer, -1284329410, "CC(remember):PlayerControls.kt#9igjgp");
         contentAlignment$iv = $composer;
         invalid$iv = ($dirty & 29360128) == 8388608 | $composer.changed(haptics) | ($dirty & 57344) == 16384 | ($dirty & 896) == 256;
         $i$f$cache = 0;
         it$iv = contentAlignment$iv.rememberedValue();
         var20/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10006;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10006 = it$iv;
         } else {
            Object var52 = null;
            Object var51 = null;
            boolean var50 = false;
            Object var49 = null;
            MutableInteractionSource var48 = var57;
            Modifier var89 = var93;
            int var83/* $VF was: $i$a$-cache-PlayerControlsKt$BottomGlyph$2 */ = 0;
            Function0 var53 = PlayerControlsKt::BottomGlyph_0vH8DBg$lambda$2$0;
            var93 = var89;
            var96 = var48;
            var10002 = var49;
            var10003 = var50;
            var10004 = var51;
            var10005 = var52;
            Object value$iv = var53;
            contentAlignment$iv.updateRememberedValue(value$iv);
            var10006 = value$iv;
         }

         Function0 var58 = (Function0)var10006;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var93 = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
            var93, var96, (Indication)var10002, var10003, (String)var10004, (Role)var10005, var58, 28, null
         );
         boolean var98 = false;
         ComposerKt.sourceInformationMarkerStart($composer, -1284320813, "CC(remember):PlayerControls.kt#9igjgp");
         contentAlignment$iv = $composer;
         invalid$iv = ($dirty & 112) == 32;
         $i$f$cache = 0;
         it$iv = contentAlignment$iv.rememberedValue();
         var20/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            boolean var91 = false;
            Modifier var90 = var93;
            int var84/* $VF was: $i$a$-cache-PlayerControlsKt$BottomGlyph$3 */ = 0;
            Function1 var92 = PlayerControlsKt::BottomGlyph_0vH8DBg$lambda$3$0;
            var93 = var90;
            var98 = var91;
            Object value$iv = var92;
            contentAlignment$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function1 var59 = (Function1)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var60 = SemanticsModifierKt.semantics$default(var93, var98, var59, 1, null);
         Alignment var64 = Alignment.Companion.getCenter();
         Composer var72 = $composer;
         it$iv = 48;
         var20/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var72, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         invalid$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var64, invalid$iv);
         Modifier var88 = var60;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var72;
         int $changed$iv$iv = 112 & it$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var88);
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
         int var35/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var38/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$BottomGlyph_0vH8DBg_u24lambda_u244 = BoxScopeInstance.INSTANCE;
         int var42/* $VF was: $i$a$-Box-PlayerControlsKt$BottomGlyph$4 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1471872031, "C:PlayerControls.kt#weqrxu");
         long tint = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), highlighted ? 1.0F : 0.75F, 0.0F, 0.0F, 0.0F, 14, null
         );
         if (icon != null) {
            $composerx.startReplaceGroup(-1471775002);
            ComposerKt.sourceInformation($composerx, "1269@52839L179");
            ImageVector var45 = icon;
            Modifier var46 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, iconSize);
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var45, null, var46, tint, $composerx, 48 | 14 & $dirty, 0);
            $composerx.endReplaceGroup();
         } else if (label != null) {
            $composerx.startReplaceGroup(-1471562590);
            ComposerKt.sourceInformation($composerx, "1276@53067L159");
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               label,
               null,
               tint,
               TextUnitKt.getSp(19),
               null,
               FontWeight.Companion.getBold(),
               null,
               0L,
               null,
               null,
               0L,
               0,
               false,
               0,
               0,
               null,
               null,
               $composerx,
               199680 | 14 & $dirty >> 15,
               0,
               131026
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1471386727);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var72);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var95 = $composer.endRestartGroup();
      if (var95 != null) {
         var95.updateScope(PlayerControlsKt::BottomGlyph_0vH8DBg$lambda$5);
      }
   }

   @NotNull
   public static final Modifier opensPage(@NotNull Modifier $this$opensPage, @Nullable String browseId, @NotNull Function1<? super String, Unit> onOpen) {
      Intrinsics.checkNotNullParameter($this$opensPage, "<this>");
      Intrinsics.checkNotNullParameter(onOpen, "onOpen");
      return browseId == null
         ? $this$opensPage
         : ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            ClipKt.clip($this$opensPage, LinkPressShape), false, null, null, null, PlayerControlsKt::opensPage$lambda$0, 15, null
         );
   }

   @FunctionKeyMeta(key = -1832397811, startOffset = 55597, endOffset = 58961)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   public static final void MarqueeText_lVb_Clg/* $VF was: MarqueeText-lVb_Clg */(
      @NotNull String text,
      @NotNull TextStyle style,
      long color,
      @Nullable Modifier modifier,
      boolean enabled,
      long startDelayMillis,
      @Nullable Function2<? super Composer, ? super Integer, Unit> leading,
      @Nullable Function1<? super Boolean, Unit> onOverflowChange,
      @Nullable Composer $composer,
      int $changed,
      int var12
   ) {
      Intrinsics.checkNotNullParameter(text, "text");
      Intrinsics.checkNotNullParameter(style, "style");
      $composer = $composer.startRestartGroup(-1832397811);
      ComposerKt.sourceInformation(
         $composer,
         "C(MarqueeText)N(text,style,color:c#ui.graphics.Color,modifier,enabled,startDelayMillis,leading,onOverflowChange)1345@55858L2,1347@55897L7,1348@55928L22,1349@55955L3004:PlayerControls.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(text) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(style) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(color) ? 256 : 128;
      }

      if ((var12 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(modifier) ? 2048 : 1024;
      }

      if ((var12 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(enabled) ? 16384 : 8192;
      }

      if ((var12 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(startDelayMillis) ? 131072 : 65536;
      }

      if ((var12 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(leading) ? 1048576 : 524288;
      }

      if ((var12 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onOverflowChange) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
         if ((var12 & 8) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var12 & 16) != 0) {
            enabled = true;
         }

         if ((var12 & 32) != 0) {
            startDelayMillis = 0L;
         }

         if ((var12 & 64) != 0) {
            leading = null;
         }

         if ((var12 & 128) != 0) {
            ComposerKt.sourceInformationMarkerStart($composer, 2303343, "CC(remember):PlayerControls.kt#9igjgp");
            Composer textMeasurer = $composer;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = textMeasurer.rememberedValue();
            int var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10000;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var20/* $VF was: $i$a$-cache-PlayerControlsKt$MarqueeText$1 */ = 0;
               Object value$iv = PlayerControlsKt::MarqueeText_lVb_Clg$lambda$0$0;
               textMeasurer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            Function1 density = (Function1)var10000;
            ComposerKt.sourceInformationMarkerEnd($composer);
            onOverflowChange = density;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1832397811, $dirty, -1, "com.music.bitchord.ui.player.MarqueeText (PlayerControls.kt:1346)");
         }

         CompositionLocal var48 = CompositionLocalsKt.getLocalDensity();
         Composer var50 = $composer;
         int $changed$iv = 0;
         int $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart(var50, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object var56 = var50.consume(var48);
         ComposerKt.sourceInformationMarkerEnd(var50);
         Density density = (Density)var56;
         TextMeasurer textMeasurer = TextMeasurerHelperKt.rememberTextMeasurer(0, $composer, 0, 1);
         Modifier var51 = modifier;
         androidx.compose.ui.Alignment.Vertical var55 = Alignment.Companion.getCenterVertically();
         Composer var57 = $composer;
         int $changed$ivx = 384 | 14 & $dirty >> 9;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            var57, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var55, var57, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3);
         Modifier modifier$iv$iv = var51;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var57;
         int $changed$iv$iv = 112 & $changed$ivx << 3;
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
         int var36/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var39/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$MarqueeText_lVb_Clg_u24lambda_u241 = RowScopeInstance.INSTANCE;
         int var43/* $VF was: $i$a$-Row-PlayerControlsKt$MarqueeText$2 */ = 0;
         $composerx.startReplaceGroup(922173615);
         ComposerKt.sourceInformation($composerx, "C1365@56533L2420,1365@56464L2489:PlayerControls.kt#weqrxu");
         if (leading != null) {
            $composerx.startReplaceGroup(922106375);
            ComposerKt.sourceInformation($composerx, "1351@56073L9,1352@56095L28");
            leading.invoke($composerx, 14 & $dirty >> 18);
            Modifier var62 = Modifier.Companion;
            int $this$dp$iv = 6;
            int $i$f$getDp = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var62, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), $composerx, 6
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(922177489);
            $composerx.endReplaceGroup();
         }

         if (!enabled) {
            $composerx.startReplaceGroup(922209574);
            ComposerKt.sourceInformation($composerx, "1355@56170L252");
            int var60 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            Modifier var61 = $this$MarqueeText_lVb_Clg_u24lambda_u241.weight(Modifier.Companion, 1.0F, false);
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               text,
               var61,
               color,
               0L,
               null,
               null,
               null,
               0L,
               null,
               null,
               0L,
               var60,
               false,
               1,
               0,
               null,
               style,
               $composerx,
               14 & $dirty | 896 & $dirty,
               3120 | 3670016 & $dirty << 15,
               55288
            );
            $composerx.endReplaceGroup();
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(922496913);
            $composerx.endReplaceGroup();
            BoxWithConstraintsKt.BoxWithConstraints(
               ClipKt.clipToBounds($this$MarqueeText_lVb_Clg_u24lambda_u241.weight(Modifier.Companion, 1.0F, false)),
               null,
               false,
               ComposableLambdaKt.rememberComposableLambda(-816383033, true, PlayerControlsKt::MarqueeText_lVb_Clg$lambda$1$0, $composerx, 54),
               $composerx,
               3072,
               6
            );
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var57);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var63 = $composer.endRestartGroup();
      if (var63 != null) {
         var63.updateScope(PlayerControlsKt::MarqueeText_lVb_Clg$lambda$2);
      }
   }

   @FunctionKeyMeta(key = 1150655081, startOffset = 59068, endOffset = 59302)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void MarqueeLine_XO_JAsU/* $VF was: MarqueeLine-XO-JAsU */(String text, TextStyle style, long color, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1150655081);
      ComposerKt.sourceInformation($composer, "C(MarqueeLine)N(text,style,color:c#ui.graphics.Color)1421@59136L164:PlayerControls.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(text) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(style) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(color) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1150655081, $dirty, -1, "com.music.bitchord.ui.player.MarqueeLine (PlayerControls.kt:1420)");
         }

         int var7 = TextOverflow.Companion.getClip_gIe3tQ8/* $VF was: getClip-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            text,
            null,
            color,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            var7,
            false,
            1,
            0,
            null,
            style,
            $composer,
            14 & $dirty | 896 & $dirty,
            3504 | 3670016 & $dirty << 15,
            51194
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(PlayerControlsKt::MarqueeLine_XO_JAsU$lambda$0);
      }
   }

   @FunctionKeyMeta(key = -353187563, startOffset = 60803, endOffset = 63770)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void ArtistCreditsMarquee_8r3B23s/* $VF was: ArtistCreditsMarquee-8r3B23s */(
      @NotNull String text,
      @NotNull List<ArtistCredit> credits,
      @NotNull TextStyle style,
      long color,
      @NotNull Function2<? super String, ? super String, Unit> onOpenArtist,
      @Nullable Modifier modifier,
      boolean enabled,
      long startDelayMillis,
      @Nullable Composer $composer,
      int $changed,
      int var12
   ) {
      Intrinsics.checkNotNullParameter(text, "text");
      Intrinsics.checkNotNullParameter(credits, "credits");
      Intrinsics.checkNotNullParameter(style, "style");
      Intrinsics.checkNotNullParameter(onOpenArtist, "onOpenArtist");
      $composer = $composer.startRestartGroup(-353187563);
      ComposerKt.sourceInformation(
         $composer,
         "C(ArtistCreditsMarquee)N(text,credits,style,color:c#ui.graphics.Color,onOpenArtist,modifier,enabled,startDelayMillis)1470@61192L7,1471@61223L22,1472@61265L57,1474@61328L2440:PlayerControls.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(text) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(credits) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(style) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(color) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onOpenArtist) ? 16384 : 8192;
      }

      if ((var12 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(modifier) ? 131072 : 65536;
      }

      if ((var12 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(enabled) ? 1048576 : 524288;
      }

      if ((var12 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(startDelayMillis) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
         if ((var12 & 32) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var12 & 64) != 0) {
            enabled = true;
         }

         if ((var12 & 128) != 0) {
            startDelayMillis = 0L;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-353187563, $dirty, -1, "com.music.bitchord.ui.player.ArtistCreditsMarquee (PlayerControls.kt:1469)");
         }

         CompositionLocal textMeasurer = CompositionLocalsKt.getLocalDensity();
         Composer segments = $composer;
         int $changed$iv = 0;
         int $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart(segments, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object verticalAlignment$iv = segments.consume(textMeasurer);
         ComposerKt.sourceInformationMarkerEnd(segments);
         Density density = (Density)verticalAlignment$iv;
         TextMeasurer textMeasurerx = TextMeasurerHelperKt.rememberTextMeasurer(0, $composer, 0, 1);
         ComposerKt.sourceInformationMarkerStart($composer, -110816818, "CC(remember):PlayerControls.kt#9igjgp");
         Composer var50 = $composer;
         boolean invalid$iv = ($dirty & 14) == 4 | $composer.changed(credits);
         int $i$f$cache = 0;
         Object it$iv = var50.rememberedValue();
         int var22/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var23/* $VF was: $i$a$-cache-PlayerControlsKt$ArtistCreditsMarquee$segments$1 */ = 0;
            Object value$iv = com.music.bitchord.data.model.ArtistCreditsKt.creditSegments(text, credits);
            var50.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         List var48 = (List)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         List segmentsx = var48;
         Modifier var49 = modifier;
         androidx.compose.ui.Alignment.Vertical var53 = Alignment.Companion.getCenterVertically();
         Composer var54 = $composer;
         it$iv = 384 | 14 & $dirty >> 15;
         var22/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var54, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var53, var54, 14 & it$iv >> 3 | 112 & it$iv >> 3);
         Modifier var58 = var49;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var54;
         int $changed$iv$iv = 112 & it$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var58);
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
         Composer $composer$iv = $composer$iv$iv$iv;
         int var40/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$ArtistCreditsMarquee_8r3B23s_u24lambda_u241 = RowScopeInstance.INSTANCE;
         int var44/* $VF was: $i$a$-Row-PlayerControlsKt$ArtistCreditsMarquee$1 */ = 0;
         $composerx.startReplaceGroup(1265880923);
         ComposerKt.sourceInformation($composerx, "C1479@61640L2122,1479@61571L2191:PlayerControls.kt#weqrxu");
         if (!enabled) {
            $composerx.startReplaceGroup(1265826176);
            ComposerKt.sourceInformation($composerx, "1476@61439L90");
            CreditLine_FNF3uiM/* $VF was: CreditLine-FNF3uiM */(
               segmentsx, style, color, onOpenArtist, $composerx, 112 & $dirty >> 3 | 896 & $dirty >> 3 | 7168 & $dirty >> 3
            );
            $composerx.endReplaceGroup();
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(1265957833);
            $composerx.endReplaceGroup();
            BoxWithConstraintsKt.BoxWithConstraints(
               ClipKt.clipToBounds($this$ArtistCreditsMarquee_8r3B23s_u24lambda_u241.weight(Modifier.Companion, 1.0F, false)),
               null,
               false,
               ComposableLambdaKt.rememberComposableLambda(-318716849, true, PlayerControlsKt::ArtistCreditsMarquee_8r3B23s$lambda$1$0, $composerx, 54),
               $composerx,
               3072,
               6
            );
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var54);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var59 = $composer.endRestartGroup();
      if (var59 != null) {
         var59.updateScope(PlayerControlsKt::ArtistCreditsMarquee_8r3B23s$lambda$2);
      }
   }

   @FunctionKeyMeta(key = -887546143, startOffset = 64107, endOffset = 65420)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void CreditLine_FNF3uiM/* $VF was: CreditLine-FNF3uiM */(
      List<CreditSegment> segments, TextStyle style, long color, Function2<? super String, ? super String, Unit> onOpenArtist, Composer $composer, int $changed
   ) {
      $composer = $composer.startRestartGroup(-887546143);
      ComposerKt.sourceInformation($composer, "C(CreditLine)N(segments,style,color:c#ui.graphics.Color,onOpenArtist)*1543@64341L1071:PlayerControls.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(segments) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(style) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(color) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onOpenArtist) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-887546143, $dirty, -1, "com.music.bitchord.ui.player.CreditLine (PlayerControls.kt:1540)");
         }

         Iterable $this$forEach$iv = segments;
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            CreditSegment segment = (CreditSegment)element$iv;
            int var13/* $VF was: $i$a$-forEach-PlayerControlsKt$CreditLine$1 */ = 0;
            ArtistCredit credit = segment.getCredit();
            String var15 = segment.getText();
            int var16 = TextOverflow.Companion.getClip_gIe3tQ8/* $VF was: getClip-gIe3tQ8 */();
            Modifier var10000;
            if (credit == null) {
               $composer.startReplaceGroup(-988328804);
               $composer.endReplaceGroup();
               var10000 = Modifier.Companion;
            } else {
               $composer.startReplaceGroup(-988260232);
               ComposerKt.sourceInformation($composer, "1563@65341L46");
               var10000 = ClipKt.clip(Modifier.Companion, LinkPressShape);
               boolean var10001 = false;
               Object var10002 = null;
               Object var10003 = null;
               Object var10004 = null;
               ComposerKt.sourceInformationMarkerStart($composer, 383784940, "CC(remember):PlayerControls.kt#9igjgp");
               Composer $this$cache$iv = $composer;
               boolean invalid$iv = ($dirty & 7168) == 2048 | $composer.changedInstance(credit);
               int $i$f$cache = 0;
               Object it$iv = $this$cache$iv.rememberedValue();
               int var21/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var10005;
               if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                  var10005 = it$iv;
               } else {
                  Object var22 = null;
                  Object var23 = null;
                  Object var24 = null;
                  boolean var25 = false;
                  Modifier var26 = var10000;
                  int var27/* $VF was: $i$a$-cache-PlayerControlsKt$CreditLine$1$1 */ = 0;
                  Function0 var28 = PlayerControlsKt::CreditLine_FNF3uiM$lambda$0$0$0;
                  var10000 = var26;
                  var10001 = var25;
                  var10002 = var24;
                  var10003 = var23;
                  var10004 = var22;
                  Object value$iv = var28;
                  $this$cache$iv.updateRememberedValue(value$iv);
                  var10005 = value$iv;
               }

               Function0 var30 = (Function0)var10005;
               ComposerKt.sourceInformationMarkerEnd($composer);
               Modifier var31 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
                  var10000, var10001, (String)var10002, (Role)var10003, (MutableInteractionSource)var10004, var30, 15, null
               );
               $composer.endReplaceGroup();
               var10000 = var31;
            }

            Modifier var32 = var10000;
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               var15,
               var32,
               color,
               0L,
               null,
               null,
               null,
               0L,
               null,
               null,
               0L,
               var16,
               false,
               1,
               0,
               null,
               style,
               $composer,
               896 & $dirty,
               3504 | 3670016 & $dirty << 15,
               51192
            );
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var35 = $composer.endRestartGroup();
      if (var35 != null) {
         var35.updateScope(PlayerControlsKt::CreditLine_FNF3uiM$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 328487053, startOffset = 65523, endOffset = 65818)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void ExplicitBadge_ek8zF_U/* $VF was: ExplicitBadge-ek8zF_U */(long color, @Nullable Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(328487053);
      ComposerKt.sourceInformation($composer, "C(ExplicitBadge)N(color:c#ui.graphics.Color)1574@65617L10,1572@65561L255:PlayerControls.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(color) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(328487053, $dirty, -1, "com.music.bitchord.ui.player.ExplicitBadge (PlayerControls.kt:1571)");
         }

         TextStyle var5 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall();
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 1;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         long var10002 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(color, 0.72F, 0.0F, 0.0F, 0.0F, 14, null);
         $this$dp$iv = 2;
         $i$f$getDp = 0;
         var10000 = BorderKt.border_xT4_qwU/* $VF was: border-xT4_qwU */(
            var10000,
            var10001,
            var10002,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         $this$dp$iv = 3;
         $i$f$getDp = 0;
         Modifier var6 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 2, null
         );
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            "E", var6, color, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var5, $composer, 6 | 896 & $dirty << 6, 0, 65528
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var15 = $composer.endRestartGroup();
      if (var15 != null) {
         var15.updateScope(PlayerControlsKt::ExplicitBadge_ek8zF_U$lambda$0);
      }
   }

   @NotNull
   public static final Modifier bleedHorizontally_3ABfNKs/* $VF was: bleedHorizontally-3ABfNKs */(
      @NotNull Modifier $this$bleedHorizontally_u2d3ABfNKs, float gutter
   ) {
      Intrinsics.checkNotNullParameter($this$bleedHorizontally_u2d3ABfNKs, "$this$bleedHorizontally");
      return LayoutModifierKt.layout($this$bleedHorizontally_u2d3ABfNKs, PlayerControlsKt::bleedHorizontally_3ABfNKs$lambda$0);
   }

   private static final String formatTime(long ms) {
      if (ms <= 0L) {
         return "0:00";
      }

      long minutes = TimeUnit.MILLISECONDS.toMinutes(ms);
      long seconds = TimeUnit.MILLISECONDS.toSeconds(ms) % 60;
      String var6 = "%d:%02d";
      Locale var7 = Locale.ROOT;
      Object[] var8 = new Object[]{minutes, seconds};
      var8 = var8;
      String var10000 = String.format(var7, var6, Arrays.copyOf(var8, var8.length));
      Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
      return var10000;
   }

   @FunctionKeyMeta(key = -364550306, startOffset = 67603, endOffset = 72658)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void LosslessOrStats(
      boolean isLoading,
      boolean stillRacing,
      boolean losslessRequested,
      AudioQuality effectiveQuality,
      Snapshot nerdStats,
      String artworkUrl,
      Modifier modifier,
      Composer $composer,
      int $changed,
      int var9
   ) {
      $composer = $composer.startRestartGroup(-364550306);
      ComposerKt.sourceInformation(
         $composer, "C(LosslessOrStats)N(isLoading,stillRacing,losslessRequested,effectiveQuality,nerdStats,artworkUrl,modifier):PlayerControls.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(isLoading) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(stillRacing) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(losslessRequested) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(effectiveQuality.ordinal()) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(nerdStats) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(artworkUrl) ? 131072 : 65536;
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
            ComposerKt.traceEventStart(-364550306, $dirty, -1, "com.music.bitchord.ui.player.LosslessOrStats (PlayerControls.kt:1632)");
         }

         if ((!stillRacing || (nerdStats != null ? nerdStats.isLossless() : false)) && (!isLoading || !losslessRequested || nerdStats != null)) {
            if (nerdStats != null ? nerdStats.isLossless() : false) {
               $composer.startReplaceGroup(1657428900);
               ComposerKt.sourceInformation($composer, "1684@71061L90,1689@71424L47,1681@70911L704");
               String var19 = StringResourcesKt.stringResource(
                  nerdStats.isHiRes() ? String0_commonMainKt.getHi_res_lossless(Res.string.INSTANCE) : String0_commonMainKt.getLossless(Res.string.INSTANCE),
                  $composer,
                  0
               );
               Painter var12 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIc_lossless_badge(Res.drawable.INSTANCE), $composer, 0);
               int $this$dp$iv = 17;
               int $i$f$getDp = 0;
               float var13 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
               $i$f$getDp = 12;
               int $i$f$getDpx = 0;
               float var20 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
               LosslessLabel_1tP8Re8/* $VF was: LosslessLabel-1tP8Re8 */(
                  var19, true, modifier, null, var12, var13, var20, artworkUrl, $composer, 1769520 | 896 & $dirty >> 12 | 29360128 & $dirty << 6, 8
               );
               $composer.endReplaceGroup();
            } else if (nerdStats != null ? nerdStats.isDolbyAtmos() : false) {
               $composer.startReplaceGroup(1854604094);
               ComposerKt.sourceInformation($composer, "1695@71659L96");
               DolbyAtmosLabel(artworkUrl, modifier, $composer, 14 & $dirty >> 15 | 112 & $dirty >> 15, 0);
               $composer.endReplaceGroup();
            } else if (nerdStats != null ? nerdStats.isHiQuality() : false) {
               $composer.startReplaceGroup(1854615569);
               ComposerKt.sourceInformation($composer, "1703@72050L39,1702@72016L147");
               LosslessLabel_1tP8Re8/* $VF was: LosslessLabel-1tP8Re8 */(
                  StringResourcesKt.stringResource(String0_commonMainKt.getHigh_quality(Res.string.INSTANCE), $composer, 0),
                  false,
                  modifier,
                  null,
                  null,
                  0.0F,
                  0.0F,
                  null,
                  $composer,
                  48 | 896 & $dirty >> 12,
                  248
               );
               $composer.endReplaceGroup();
            } else if (effectiveQuality == AudioQuality.LOW && (nerdStats != null ? nerdStats.isLowQuality() : false)) {
               $composer.startReplaceGroup(1854622959);
               ComposerKt.sourceInformation($composer, "1708@72281L37,1707@72247L145");
               LosslessLabel_1tP8Re8/* $VF was: LosslessLabel-1tP8Re8 */(
                  StringResourcesKt.stringResource(String0_commonMainKt.getData_saver(Res.string.INSTANCE), $composer, 0),
                  false,
                  modifier,
                  null,
                  null,
                  0.0F,
                  0.0F,
                  null,
                  $composer,
                  48 | 896 & $dirty >> 12,
                  248
               );
               $composer.endReplaceGroup();
            } else if (effectiveQuality == AudioQuality.MEDIUM && (nerdStats != null ? nerdStats.isMediumQuality() : false)) {
               $composer.startReplaceGroup(1854630483);
               ComposerKt.sourceInformation($composer, "1713@72516L41,1712@72482L149");
               LosslessLabel_1tP8Re8/* $VF was: LosslessLabel-1tP8Re8 */(
                  StringResourcesKt.stringResource(String0_commonMainKt.getMedium_quality(Res.string.INSTANCE), $composer, 0),
                  false,
                  modifier,
                  null,
                  null,
                  0.0F,
                  0.0F,
                  null,
                  $composer,
                  48 | 896 & $dirty >> 12,
                  248
               );
               $composer.endReplaceGroup();
            } else {
               $composer.startReplaceGroup(1659130242);
               $composer.endReplaceGroup();
            }
         } else {
            $composer.startReplaceGroup(1854535504);
            ComposerKt.sourceInformation($composer, "1656@69475L1394");
            String var10000;
            if (nerdStats != null ? nerdStats.isHiQuality() : false) {
               $composer.startReplaceGroup(1657132819);
               ComposerKt.sourceInformation($composer, "1674@70650L49");
               String var11 = StringResourcesKt.stringResource(String0_commonMainKt.getHigh_quality_upgrading(Res.string.INSTANCE), $composer, 0);
               $composer.endReplaceGroup();
               var10000 = var11;
            } else {
               $composer.startReplaceGroup(1657218968);
               ComposerKt.sourceInformation($composer, "1676@70737L44");
               String var18 = StringResourcesKt.stringResource(String1_commonMainKt.getUpgrading_quality(Res.string.INSTANCE), $composer, 0);
               $composer.endReplaceGroup();
               var10000 = var18;
            }

            LosslessLabel_1tP8Re8/* $VF was: LosslessLabel-1tP8Re8 */(
               var10000, false, modifier, null, null, 0.0F, 0.0F, null, $composer, 48 | 896 & $dirty >> 12, 248
            );
            $composer.endReplaceGroup();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var22 = $composer.endRestartGroup();
      if (var22 != null) {
         var22.updateScope(PlayerControlsKt::LosslessOrStats$lambda$0);
      }
   }

   @FunctionKeyMeta(key = -1370023307, startOffset = 72730, endOffset = 74679)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void LosslessLabel_1tP8Re8/* $VF was: LosslessLabel-1tP8Re8 */(
      String text,
      boolean animated,
      Modifier modifier,
      ImageVector icon,
      Painter iconPainter,
      float iconWidth,
      float iconHeight,
      String artworkUrl,
      Composer $composer,
      int $changed,
      int var10
   ) {
      $composer = $composer.startRestartGroup(-1370023307);
      ComposerKt.sourceInformation(
         $composer,
         "C(LosslessLabel)N(text,animated,modifier,icon,iconPainter,iconWidth:c#ui.unit.Dp,iconHeight:c#ui.unit.Dp,artworkUrl)1740@73508L1169:PlayerControls.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(text) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(animated) ? 32 : 16;
      }

      if ((var10 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(modifier) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= (var10 & 8) == 0 && $composer.changed(icon) ? 2048 : 1024;
      }

      if ((var10 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(iconPainter) ? 16384 : 8192;
      }

      if ((var10 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(iconWidth) ? 131072 : 65536;
      }

      if ((var10 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(iconHeight) ? 1048576 : 524288;
      }

      if ((var10 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(artworkUrl) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
         $composer.startDefaults();
         if (($changed & 1) != 0 && !$composer.getDefaultsInvalid()) {
            $composer.skipToGroupEnd();
            if ((var10 & 8) != 0) {
               $dirty &= -7169;
            }
         } else {
            if ((var10 & 4) != 0) {
               modifier = Modifier.Companion;
            }

            if ((var10 & 8) != 0) {
               icon = HeadphonesKt.getHeadphones(Rounded.INSTANCE);
               $dirty &= -7169;
            }

            if ((var10 & 16) != 0) {
               iconPainter = null;
            }

            if ((var10 & 32) != 0) {
               int $this$dp$iv = 13;
               int $i$f$getDp = 0;
               iconWidth = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
            }

            if ((var10 & 64) != 0) {
               int $this$dp$iv = 10;
               int $i$f$getDp = 0;
               iconHeight = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
            }

            if ((var10 & 128) != 0) {
               artworkUrl = null;
            }
         }

         $composer.endDefaults();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1370023307, $dirty, -1, "com.music.bitchord.ui.player.LosslessLabel (PlayerControls.kt:1732)");
         }

         String var50 = artworkUrl;
         MeshPalette var10000;
         if (var50 == null) {
            $composer.startReplaceGroup(710470283);
            $composer.endReplaceGroup();
            var10000 = null;
         } else {
            $composer.startReplaceGroup(710470284);
            ComposerKt.sourceInformation($composer, "*1737@73335L25");
            String it = var50;
            int var18/* $VF was: $i$a$-let-PlayerControlsKt$LosslessLabel$palette$1 */ = 0;
            MeshPalette tint = MeshGradientKt.rememberArtworkColors(it, null, $composer, 0, 2);
            $composer.endReplaceGroup();
            var10000 = tint;
         }

         label174: {
            MeshPalette palette = var10000;
            if (palette != null) {
               List var62 = palette.getColors();
               if (var62 != null) {
                  List p0 = var62;
                  int var54/* $VF was: $i$a$-let-PlayerControlsKt$LosslessLabel$badge$1 */ = 0;
                  var63 = artworkBadgeColor(p0);
                  break label174;
               }
            }

            var63 = null;
         }

         Color badge = var63;
         long tint = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            badge != null ? badge.unbox_impl/* $VF was: unbox-impl */() : Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
            animated ? 0.85F : 0.55F,
            0.0F,
            0.0F,
            0.0F,
            14,
            null
         );
         Modifier var53 = modifier;
         androidx.compose.foundation.layout.Arrangement.Horizontal var55 = Arrangement.INSTANCE.getCenter();
         androidx.compose.ui.Alignment.Vertical var56 = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         int $changed$iv = 432 | 14 & $dirty >> 6;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var55, var56, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         Modifier modifier$iv$iv = var53;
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
         int var36/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var39/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$LosslessLabel_1tP8Re8_u24lambda_u241 = RowScopeInstance.INSTANCE;
         int var43/* $VF was: $i$a$-Row-PlayerControlsKt$LosslessLabel$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1515433475, "C1760@74175L28:PlayerControls.kt#weqrxu");
         if (iconPainter != null) {
            $composerx.startReplaceGroup(-1515419371);
            ComposerKt.sourceInformation($composerx, "1746@73705L212");
            Painter $this$dp$iv = iconPainter;
            Modifier $i$f$getDp = SizeKt.size_VpY3zN4/* $VF was: size-VpY3zN4 */(Modifier.Companion, iconWidth, iconHeight);
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */($this$dp$iv, null, $i$f$getDp, tint, $composerx, 48 | 14 & $dirty >> 12, 0);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1515179400);
            ComposerKt.sourceInformation($composerx, "1753@73947L209");
            Modifier var57 = SizeKt.size_VpY3zN4/* $VF was: size-VpY3zN4 */(Modifier.Companion, iconWidth, iconHeight);
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(icon, null, var57, tint, $composerx, 48 | 14 & $dirty >> 9, 0);
            $composerx.endReplaceGroup();
         }

         Modifier var64 = Modifier.Companion;
         int $this$dp$iv = 4;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var64, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), $composerx, 6
         );
         if (animated) {
            $composerx.startReplaceGroup(-1514906693);
            ComposerKt.sourceInformation($composerx, "1762@74240L54");
            ShimmerText_yrwZFoE/* $VF was: ShimmerText-yrwZFoE */(
               text,
               null,
               null,
               0.0F,
               badge != null ? badge.unbox_impl/* $VF was: unbox-impl */() : Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
               $composerx,
               14 & $dirty,
               14
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1514801448);
            ComposerKt.sourceInformation($composerx, "1766@74397L10,1767@74472L10,1764@74324L337");
            TextStyle var59 = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
               MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelMedium(),
               0L,
               TextUnitKt.getSp(
                  TextUnit.getValue_impl/* $VF was: getValue-impl */(
                        MaterialTheme.INSTANCE
                           .getTypography($composerx, MaterialTheme.$stable)
                           .getLabelMedium()
                           .getFontSize_XSAIIZE/* $VF was: getFontSize-XSAIIZE */()
                     )
                     + 1
               ),
               null,
               null,
               null,
               null,
               null,
               0L,
               null,
               null,
               null,
               0L,
               null,
               null,
               null,
               0,
               0,
               0L,
               null,
               null,
               null,
               0,
               0,
               null,
               16777213,
               null
            );
            $i$f$getDp = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               text, null, tint, 0L, null, null, null, 0L, null, null, 0L, $i$f$getDp, false, 1, 0, null, var59, $composerx, 14 & $dirty, 3120, 55290
            );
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

      ScopeUpdateScope var65 = $composer.endRestartGroup();
      if (var65 != null) {
         var65.updateScope(PlayerControlsKt::LosslessLabel_1tP8Re8$lambda$2);
      }
   }

   @FunctionKeyMeta(key = -1443178241, startOffset = 75012, endOffset = 76700)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DolbyAtmosLabel(String artworkUrl, Modifier modifier, Composer $composer, int $changed, int var4) {
      $composer = $composer.startRestartGroup(-1443178241);
      ComposerKt.sourceInformation(
         $composer,
         "C(DolbyAtmosLabel)N(artworkUrl,modifier)1791@75299L51,1792@75381L292,1802@75703L45,1807@75923L55,1808@76008L683,1801@75678L1020:PlayerControls.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(artworkUrl) ? 4 : 2;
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
            ComposerKt.traceEventStart(-1443178241, $dirty, -1, "com.music.bitchord.ui.player.DolbyAtmosLabel (PlayerControls.kt:1787)");
         }

         MeshPalette var10000;
         if (artworkUrl == null) {
            $composer.startReplaceGroup(-1100229567);
            $composer.endReplaceGroup();
            var10000 = null;
         } else {
            $composer.startReplaceGroup(-1100229566);
            ComposerKt.sourceInformation($composer, "*1788@75133L25");
            String it = artworkUrl;
            int var11/* $VF was: $i$a$-let-PlayerControlsKt$DolbyAtmosLabel$palette$1 */ = 0;
            MeshPalette badge = MeshGradientKt.rememberArtworkColors(it, null, $composer, 0, 2);
            $composer.endReplaceGroup();
            var10000 = badge;
         }

         label73: {
            MeshPalette palette = var10000;
            if (palette != null) {
               List var41 = palette.getColors();
               if (var41 != null) {
                  List p0 = var41;
                  int var28/* $VF was: $i$a$-let-PlayerControlsKt$DolbyAtmosLabel$badge$1 */ = 0;
                  var42 = artworkBadgeColor(p0);
                  break label73;
               }
            }

            var42 = null;
         }

         Color badge = var42;
         long color = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            badge != null ? badge.unbox_impl/* $VF was: unbox-impl */() : Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
            0.85F,
            0.0F,
            0.0F,
            0.0F,
            14,
            null
         );
         InfiniteTransition transition = InfiniteTransitionKt.rememberInfiniteTransition("atmos-shimmer", $composer, 6, 0);
         State progress = InfiniteTransitionKt.animateFloat(
            transition,
            0.0F,
            1.0F,
            AnimationSpecKt.infiniteRepeatable_9IiC70o$default/* $VF was: infiniteRepeatable-9IiC70o$default */(
               AnimationSpecKt.tween$default(3000, 0, EasingKt.getLinearEasing(), 2, null), RepeatMode.Restart, 0L, 4, null
            ),
            "atmos-shimmer-progress",
            $composer,
            25008 | InfiniteTransition.$stable | InfiniteRepeatableSpec.$stable << 9,
            0
         );
         Painter var12 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getImg_dolby_atmos(Res.drawable.INSTANCE), $composer, 0);
         ColorFilter var13 = Companion.tint_xETnrds$default/* $VF was: tint-xETnrds$default */(ColorFilter.Companion, color, 0, 2, null);
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         Modifier var43 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(modifier, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         ComposerKt.sourceInformationMarkerStart($composer, 380176214, "CC(remember):PlayerControls.kt#9igjgp");
         Composer var32 = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = var32.rememberedValue();
         int var20/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var46;
         if (it$iv == Composer.Companion.getEmpty()) {
            Modifier var23 = var43;
            int var21/* $VF was: $i$a$-cache-PlayerControlsKt$DolbyAtmosLabel$1 */ = 0;
            var46 = PlayerControlsKt::DolbyAtmosLabel$lambda$1$0;
            var43 = var23;
            Object value$iv = var46;
            var32.updateRememberedValue(value$iv);
            var46 = (Function1)value$iv;
         } else {
            var46 = (Function1)it$iv;
         }

         Function1 var30 = var46;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var44 = GraphicsLayerModifierKt.graphicsLayer(var43, var30);
         ComposerKt.sourceInformationMarkerStart($composer, 380179562, "CC(remember):PlayerControls.kt#9igjgp");
         Composer var33 = $composer;
         invalid$iv = $composer.changed(progress) | $composer.changed(color);
         $i$f$cache = 0;
         it$iv = var33.rememberedValue();
         var20/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var46 = (Function1)it$iv;
         } else {
            Modifier var40 = var44;
            int var39/* $VF was: $i$a$-cache-PlayerControlsKt$DolbyAtmosLabel$2 */ = 0;
            var46 = PlayerControlsKt::DolbyAtmosLabel$lambda$2$0;
            var44 = var40;
            Object value$iv = var46;
            var33.updateRememberedValue(value$iv);
            var46 = (Function1)value$iv;
         }

         Function1 var31 = var46;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var14 = DrawModifierKt.drawWithContent(var44, var31);
         ImageKt.Image(var12, "Dolby Atmos", var14, null, null, 0.0F, var13, $composer, 48, 56);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var45 = $composer.endRestartGroup();
      if (var45 != null) {
         var45.updateScope(PlayerControlsKt::DolbyAtmosLabel$lambda$3);
      }
   }

   private static final Color artworkBadgeColor(List<Color> colors) {
      Iterable $this$maxByOrNull$iv = colors;
      int $i$f$maxByOrNull = 0;
      Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
      Object var10000;
      if (!iterator$iv.hasNext()) {
         var10000 = null;
      } else {
         Object maxElem$iv = iterator$iv.next();
         if (!iterator$iv.hasNext()) {
            var10000 = (Color)maxElem$iv;
         } else {
            long it = ((Color)maxElem$iv).unbox_impl/* $VF was: unbox-impl */();
            int var9/* $VF was: $i$a$-maxByOrNull-PlayerControlsKt$artworkBadgeColor$brightest$1 */ = 0;
            float maxValue$iv = ColorKt.luminance_8_81llA/* $VF was: luminance-8_81llA */(it);

            do {
               Object e$iv = iterator$iv.next();
               long itx = ((Color)e$iv).unbox_impl/* $VF was: unbox-impl */();
               int var14/* $VF was: $i$a$-maxByOrNull-PlayerControlsKt$artworkBadgeColor$brightest$1x */ = 0;
               float v$iv = ColorKt.luminance_8_81llA/* $VF was: luminance-8_81llA */(itx);
               if (Float.compare(maxValue$iv, v$iv) < 0) {
                  maxElem$iv = e$iv;
                  maxValue$iv = v$iv;
               }
            } while (iterator$iv.hasNext());

            var10000 = (Color)maxElem$iv;
         }
      }

      var10000 = var10000;
      if (var10000 != null) {
         long brightest = var10000.unbox_impl/* $VF was: unbox-impl */();
         return Color.box_impl/* $VF was: box-impl */(
            ColorKt.lerp_jxsXWHM/* $VF was: lerp-jxsXWHM */(brightest, Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.65F)
         );
      } else {
         return null;
      }
   }

   @FunctionKeyMeta(key = -1595513472, startOffset = 77545, endOffset = 77737)
   @Composable
   public static final long rememberArtworkSyncColor(@Nullable String artworkUrl, @Nullable Composer $composer, int $changed) {
      ComposerKt.sourceInformationMarkerStart($composer, -1595513472, "C(rememberArtworkSyncColor)N(artworkUrl):PlayerControls.kt#weqrxu");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1595513472, $changed, -1, "com.music.bitchord.ui.player.rememberArtworkSyncColor (PlayerControls.kt:1848)");
      }

      MeshPalette var10000;
      if (artworkUrl == null) {
         $composer.startReplaceGroup(461309792);
         $composer.endReplaceGroup();
         var10000 = null;
      } else {
         $composer.startReplaceGroup(461309793);
         ComposerKt.sourceInformation($composer, "*1849@77640L25");
         String it = artworkUrl;
         int var7/* $VF was: $i$a$-let-PlayerControlsKt$rememberArtworkSyncColor$palette$1 */ = 0;
         MeshPalette var4 = MeshGradientKt.rememberArtworkColors(it, null, $composer, 0, 2);
         $composer.endReplaceGroup();
         var10000 = var4;
      }

      label24: {
         MeshPalette palette = var10000;
         if (palette != null) {
            List var11 = palette.getColors();
            if (var11 != null) {
               List p0 = var11;
               int var9/* $VF was: $i$a$-let-PlayerControlsKt$rememberArtworkSyncColor$1 */ = 0;
               Color var12 = artworkBadgeColor(p0);
               if (var12 != null) {
                  var13 = var12.unbox_impl/* $VF was: unbox-impl */();
                  break label24;
               }
            }
         }

         var13 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
      }

      long var10 = var13;
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var10;
   }

   @FunctionKeyMeta(key = 817136448, startOffset = 78378, endOffset = 80444)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void ShimmerText_yrwZFoE/* $VF was: ShimmerText-yrwZFoE */(
      String text, Modifier modifier, TextStyle style, float baseAlpha, long color, Composer $composer, int $changed, int var8
   ) {
      $composer = $composer.startRestartGroup(817136448);
      ComposerKt.sourceInformation(
         $composer,
         "C(ShimmerText)N(text,modifier,style,baseAlpha,color:c#ui.graphics.Color)1876@78731L54,1877@78816L295,1900@79776L55,1901@79861L574,1893@79584L858:PlayerControls.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(text) ? 4 : 2;
      }

      if ((var8 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(modifier) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= (var8 & 4) == 0 && $composer.changed(style) ? 256 : 128;
      }

      if ((var8 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(baseAlpha) ? 2048 : 1024;
      }

      if ((var8 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(color) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         $composer.startDefaults();
         ComposerKt.sourceInformation($composer, "1869@78485L10,1871@78590L10");
         if (($changed & 1) != 0 && !$composer.getDefaultsInvalid()) {
            $composer.skipToGroupEnd();
            if ((var8 & 4) != 0) {
               $dirty &= -897;
            }
         } else {
            if ((var8 & 2) != 0) {
               modifier = Modifier.Companion;
            }

            if ((var8 & 4) != 0) {
               TextStyle transition = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium();
               FontWeight progress = FontWeight.Companion.getSemiBold();
               long baseColor = TextUnitKt.getSp(
                  TextUnit.getValue_impl/* $VF was: getValue-impl */(
                        MaterialTheme.INSTANCE
                           .getTypography($composer, MaterialTheme.$stable)
                           .getLabelMedium()
                           .getFontSize_XSAIIZE/* $VF was: getFontSize-XSAIIZE */()
                     )
                     + 1
               );
               style = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
                  transition,
                  0L,
                  baseColor,
                  progress,
                  null,
                  null,
                  null,
                  null,
                  0L,
                  null,
                  null,
                  null,
                  0L,
                  null,
                  null,
                  null,
                  0,
                  0,
                  0L,
                  null,
                  null,
                  null,
                  0,
                  0,
                  null,
                  16777209,
                  null
               );
               $dirty &= -897;
            }

            if ((var8 & 8) != 0) {
               baseAlpha = 0.55F;
            }

            if ((var8 & 16) != 0) {
               color = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
            }
         }

         $composer.endDefaults();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(817136448, $dirty, -1, "com.music.bitchord.ui.player.ShimmerText (PlayerControls.kt:1875)");
         }

         InfiniteTransition transition = InfiniteTransitionKt.rememberInfiniteTransition("lossless-shimmer", $composer, 6, 0);
         State progress = InfiniteTransitionKt.animateFloat(
            transition,
            0.0F,
            1.0F,
            AnimationSpecKt.infiniteRepeatable_9IiC70o$default/* $VF was: infiniteRepeatable-9IiC70o$default */(
               AnimationSpecKt.tween$default(3000, 0, EasingKt.getLinearEasing(), 2, null), RepeatMode.Restart, 0L, 4, null
            ),
            "lossless-shimmer-progress",
            $composer,
            25008 | InfiniteTransition.$stable | InfiniteRepeatableSpec.$stable << 9,
            0
         );
         long baseColor = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(color, baseAlpha, 0.0F, 0.0F, 0.0F, 14, null);
         int var14 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         Modifier var10000 = modifier;
         ComposerKt.sourceInformationMarkerStart($composer, -710843849, "CC(remember):PlayerControls.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var21/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var40;
         if (it$iv == Composer.Companion.getEmpty()) {
            Modifier var24 = modifier;
            int var22/* $VF was: $i$a$-cache-PlayerControlsKt$ShimmerText$1 */ = 0;
            var40 = PlayerControlsKt::ShimmerText_yrwZFoE$lambda$0$0;
            var10000 = var24;
            Object value$iv = var40;
            $this$cache$iv.updateRememberedValue(value$iv);
            var40 = (Function1)value$iv;
         } else {
            var40 = (Function1)it$iv;
         }

         Function1 var16 = var40;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10000 = GraphicsLayerModifierKt.graphicsLayer(var10000, var16);
         ComposerKt.sourceInformationMarkerStart($composer, -710840610, "CC(remember):PlayerControls.kt#9igjgp");
         $this$cache$iv = $composer;
         invalid$iv = $composer.changed(progress) | $composer.changed(baseColor) | ($dirty & 57344) == 16384;
         $i$f$cache = 0;
         it$iv = $this$cache$iv.rememberedValue();
         var21/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var40 = (Function1)it$iv;
         } else {
            Modifier var37 = var10000;
            int var36/* $VF was: $i$a$-cache-PlayerControlsKt$ShimmerText$2 */ = 0;
            var40 = PlayerControlsKt::ShimmerText_yrwZFoE$lambda$1$0;
            var10000 = var37;
            Object value$iv = var40;
            $this$cache$iv.updateRememberedValue(value$iv);
            var40 = (Function1)value$iv;
         }

         var16 = var40;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var15 = DrawModifierKt.drawWithContent(var10000, var16);
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            text,
            var15,
            color,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            var14,
            false,
            1,
            0,
            null,
            style,
            $composer,
            14 & $dirty | 896 & $dirty >> 6,
            3120 | 3670016 & $dirty << 12,
            55288
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var39 = $composer.endRestartGroup();
      if (var39 != null) {
         var39.updateScope(PlayerControlsKt::ShimmerText_yrwZFoE$lambda$2);
      }
   }

   @FunctionKeyMeta(key = -229914827, startOffset = 81138, endOffset = 81851)
   @Composable
   private static final String describe(Snapshot $this$describe, Composer $composer, int $changed) {
      ComposerKt.sourceInformationMarkerStart($composer, -229914827, "C(describe):PlayerControls.kt#weqrxu");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-229914827, $changed, -1, "com.music.bitchord.ui.player.describe (PlayerControls.kt:1932)");
      }

      $composer.startReplaceGroup(-1904814113);
      ComposerKt.sourceInformation($composer, "");
      List var5 = CollectionsKt.createListBuilder();
      List $this$describe_u24lambda_u240 = var5;
      int var7/* $VF was: $i$a$-buildList-PlayerControlsKt$describe$parts$1 */ = 0;
      String var10000 = codecLabel($this$describe.getMimeType());
      if (var10000 != null) {
         String p0 = var10000;
         int var9/* $VF was: $i$a$-let-PlayerControlsKt$describe$parts$1$1 */ = 0;
         $this$describe_u24lambda_u240.add(p0);
      }

      Integer var10 = $this$describe.getBitDepth();
      if (var10 == null) {
         $composer.startReplaceGroup(-1306599289);
         $composer.endReplaceGroup();
      } else {
         $composer.startReplaceGroup(-1306599288);
         ComposerKt.sourceInformation($composer, "*1935@81280L40");
         int it = var10.intValue();
         int var12/* $VF was: $i$a$-let-PlayerControlsKt$describe$parts$1$2 */ = 0;
         StringResource var10001 = String0_commonMainKt.getBit_depth(Res.string.INSTANCE);
         Object[] var13 = new Object[]{it};
         boolean var14 = $this$describe_u24lambda_u240.add(StringResourcesKt.stringResource(var10001, var13, $composer, 0));
         $composer.endReplaceGroup();
      }

      Integer var34 = $this$describe.getSampleRateHz();
      if (var34 != null) {
         int it = var34.intValue();
         int var22/* $VF was: $i$a$-let-PlayerControlsKt$describe$parts$1$3 */ = 0;
         String var36 = NerdStats.INSTANCE.megahertzLabel(it);
         if (var36 == null) {
            String var26 = "%.1f kHz";
            Locale var30 = Locale.ROOT;
            Object[] var32 = new Object[]{it / 1000.0F};
            var32 = var32;
            var36 = String.format(var30, var26, Arrays.copyOf(var32, var32.length));
            Intrinsics.checkNotNullExpressionValue(var36, "format(...)");
         }

         $this$describe_u24lambda_u240.add(var36);
      }

      Integer var35 = $this$describe.getBitrateKbps();
      if (var35 != null) {
         int it = var35.intValue();
         int var23/* $VF was: $i$a$-let-PlayerControlsKt$describe$parts$1$4 */ = 0;
         $this$describe_u24lambda_u240.add(it + " kbps");
      }

      var10 = $this$describe.getChannels();
      if (var10 == null) {
         $composer.startReplaceGroup(-1306367006);
         $composer.endReplaceGroup();
      } else {
         $composer.startReplaceGroup(-1306367005);
         ComposerKt.sourceInformation($composer, "");
         int it = var10.intValue();
         int var24/* $VF was: $i$a$-let-PlayerControlsKt$describe$parts$1$5 */ = 0;

         $this$describe_u24lambda_u240.add(switch (it) {
            case 1 -> {
               $composer.startReplaceGroup(1928326976);
               ComposerKt.sourceInformation($composer, "1941@81573L31");
               String var29 = StringResourcesKt.stringResource(String0_commonMainKt.getMono(Res.string.INSTANCE), $composer, 0);
               $composer.endReplaceGroup();
               yield var29;
            }
            case 2 -> {
               $composer.startReplaceGroup(1928328802);
               ComposerKt.sourceInformation($composer, "1942@81630L33");
               String var28 = StringResourcesKt.stringResource(String1_commonMainKt.getStereo(Res.string.INSTANCE), $composer, 0);
               $composer.endReplaceGroup();
               yield var28;
            }
            default -> {
               $composer.startReplaceGroup(1928330797);
               ComposerKt.sourceInformation($composer, "1943@81692L44");
               StringResource var37 = String0_commonMainKt.getChannel_count(Res.string.INSTANCE);
               Object[] var31 = new Object[]{it};
               String var27 = StringResourcesKt.stringResource(var37, var31, $composer, 0);
               $composer.endReplaceGroup();
               yield var27;
            }
         });
         $composer.endReplaceGroup();
      }

      List var4 = CollectionsKt.build(var5);
      $composer.endReplaceGroup();
      List parts = var4;
      String var16 = CollectionsKt.joinToString$default(parts, " · ", null, null, 0, null, null, 62, null);
      String it = var16;
      var7/* $VF was: $i$a$-buildList-PlayerControlsKt$describe$parts$1 */ = 0;
      String var15 = it.length() > 0 ? var16 : null;
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var15;
   }

   private static final String codecLabel(String mimeType) {
      String var10000;
      if (mimeType == null) {
         var10000 = null;
      } else if (StringsKt.endsWith$default(mimeType, "opus", false, 2, null)) {
         var10000 = "Opus";
      } else if (StringsKt.endsWith$default(mimeType, "mp4a-latm", false, 2, null)) {
         var10000 = "AAC";
      } else if (StringsKt.endsWith$default(mimeType, "vorbis", false, 2, null)) {
         var10000 = "Vorbis";
      } else if (StringsKt.endsWith$default(mimeType, "mpeg", false, 2, null)) {
         var10000 = "MP3";
      } else if (StringsKt.endsWith$default(mimeType, "flac", false, 2, null)) {
         var10000 = "FLAC";
      } else if (StringsKt.endsWith$default(mimeType, "alac", false, 2, null)) {
         var10000 = "ALAC";
      } else {
         String var1 = StringsKt.substringAfter$default(mimeType, '/', null, 2, null);
         Locale var2 = Locale.ROOT;
         Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
         var10000 = var1.toUpperCase(var2);
         Intrinsics.checkNotNullExpressionValue(var10000, "toUpperCase(...)");
      }

      return var10000;
   }

   @FunctionKeyMeta(key = -293459299, startOffset = 82402, endOffset = 82847)
   @Composable
   private static final String localizedLabel(TrackAnalysisState $this$localizedLabel, Composer $composer, int $changed) {
      ComposerKt.sourceInformationMarkerStart($composer, -293459299, "C(localizedLabel):PlayerControls.kt#weqrxu");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-293459299, $changed, -1, "com.music.bitchord.ui.player.localizedLabel (PlayerControls.kt:1965)");
      }
      String var3 = switch ($this$localizedLabel) {
         case ANALYSED -> {
            $composer.startReplaceGroup(1453458409);
            ComposerKt.sourceInformation($composer, "1966@82501L44");
            String var8 = StringResourcesKt.stringResource(String0_commonMainKt.getAnalysis_complete(Res.string.INSTANCE), $composer, 0);
            $composer.endReplaceGroup();
            yield var8;
         }
         case REFINING -> {
            $composer.startReplaceGroup(1453460969);
            ComposerKt.sourceInformation($composer, "1967@82581L44");
            String var7 = StringResourcesKt.stringResource(String0_commonMainKt.getAnalysis_refining(Res.string.INSTANCE), $composer, 0);
            $composer.endReplaceGroup();
            yield var7;
         }
         case ANALYSING -> {
            $composer.startReplaceGroup(1453463564);
            ComposerKt.sourceInformation($composer, "1968@82662L47");
            String var6 = StringResourcesKt.stringResource(String0_commonMainKt.getAnalysis_in_progress(Res.string.INSTANCE), $composer, 0);
            $composer.endReplaceGroup();
            yield var6;
         }
         case WAITING -> {
            $composer.startReplaceGroup(1453466175);
            ComposerKt.sourceInformation($composer, "1969@82744L34");
            String var5 = StringResourcesKt.stringResource(String1_commonMainKt.getWaiting(Res.string.INSTANCE), $composer, 0);
            $composer.endReplaceGroup();
            yield var5;
         }
         case FAILED -> {
            $composer.startReplaceGroup(1453468350);
            ComposerKt.sourceInformation($composer, "1970@82812L33");
            String var4 = StringResourcesKt.stringResource(String0_commonMainKt.getFailed(Res.string.INSTANCE), $composer, 0);
            $composer.endReplaceGroup();
            yield var4;
         }
         default -> {
            $composer.startReplaceGroup(1453457192);
            $composer.endReplaceGroup();
            throw new NoWhenBranchMatchedException();
         }
      };
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var3;
   }

   private static final Unit PlaybackOriginCaption_D30ufTU$lambda$0(
      String $text,
      Function0 $onClick,
      int $textAlign,
      PaddingValues $contentPadding,
      Modifier $modifier,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      PlaybackOriginCaption_D30ufTU/* $VF was: PlaybackOriginCaption-D30ufTU */(
         $text, $onClick, $textAlign, $contentPadding, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final MixBlend PlayerScrubber_lkKS2i0$lambda$1$0(State $mixBlend) {
      return (MixBlend)$mixBlend.getValue();
   }

   private static final boolean PlayerScrubber_lkKS2i0$lambda$3$0(MixPulse $mixPulse) {
      return $mixPulse.getCover() > 0.0F;
   }

   private static final Unit PlayerScrubber_lkKS2i0$lambda$5$1$0$0(MixPulse $mixPulse, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha(1.0F - $mixPulse.getCover());
      return Unit.INSTANCE;
   }

   private static final Unit PlayerScrubber_lkKS2i0$lambda$5$2$1$0(MixPulse $mixPulse, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha(1.0F - $mixPulse.getCover());
      return Unit.INSTANCE;
   }

   private static final boolean PlayerScrubber_lkKS2i0$lambda$0(State<Boolean> $reduceAnimation$delegate) {
      State $this$getValue$iv = $reduceAnimation$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   @FunctionKeyMeta(key = 471996502, startOffset = 10557, endOffset = 11231)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PlayerScrubber_lkKS2i0$lambda$2(
      boolean $hairlineBar,
      float $shown,
      Function1 $onScrub,
      Function0 $onScrubFinished,
      boolean $mixing,
      MixPulse $mixPulse,
      boolean $loading,
      ClosedFloatingPointRange $transitionWindow,
      Composer $composer,
      int $changed
   ) {
      ComposerKt.sourceInformation($composer, "C250@10567L658:PlayerControls.kt#weqrxu");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(471996502, $changed, -1, "com.music.bitchord.ui.player.PlayerScrubber.<anonymous> (PlayerControls.kt:250)");
         }

         float var10000;
         if ($hairlineBar) {
            int $this$dp$iv = 4;
            int $i$f$getDp = 0;
            var10000 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         } else {
            int $this$dp$iv = 7;
            int $i$f$getDp = 0;
            var10000 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         float var10 = var10000;
         if ($hairlineBar) {
            int $this$dp$iv = 8;
            int $i$f$getDp = 0;
            var10000 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         } else {
            int $this$dp$iv = 12;
            int $i$f$getDp = 0;
            var10000 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         float var19 = var10000;
         long var23 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.92F, 0.0F, 0.0F, 0.0F, 14, null
         );
         long var14 = $hairlineBar
            ? Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.64F, 0.0F, 0.0F, 0.0F, 14, null
            )
            : Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.92F, 0.0F, 0.0F, 0.0F, 14, null
            );
         long var16 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), $hairlineBar ? 0.18F : 0.26F, 0.0F, 0.0F, 0.0F, 14, null
         );
         ThinSliderKt.ThinSlider_zxzOh9s/* $VF was: ThinSlider-zxzOh9s */(
            $shown,
            $onScrub,
            null,
            $onScrubFinished,
            $mixing,
            $mixPulse,
            $loading,
            $transitionWindow,
            var10,
            var19,
            var23,
            var14,
            var16,
            0L,
            $composer,
            0,
            6,
            8196
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final boolean PlayerScrubber_lkKS2i0$lambda$4(State<Boolean> $mixingShown$delegate) {
      State $this$getValue$iv = $mixingShown$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit PlayerScrubber_lkKS2i0$lambda$6(
      Function0 $shown,
      long $durationMs,
      boolean $loading,
      boolean $mixing,
      ClosedFloatingPointRange $transitionWindow,
      boolean $slowMixPulse,
      Function1 $onScrub,
      Function0 $onScrubFinished,
      long $timeTint,
      boolean $hairlineBar,
      boolean $timesFlankBar,
      Function3 $centerLabel,
      int $$changed,
      int $$changed1,
      int $$default,
      Composer $composer,
      int $force
   ) {
      PlayerScrubber_lkKS2i0/* $VF was: PlayerScrubber-lkKS2i0 */(
         $shown,
         $durationMs,
         $loading,
         $mixing,
         $transitionWindow,
         $slowMixPulse,
         $onScrub,
         $onScrubFinished,
         $timeTint,
         $hairlineBar,
         $timesFlankBar,
         $centerLabel,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit MixingLabel$lambda$0$0(MixPulse $pulse, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha($pulse.getCover() * $pulse.alpha(1.0F, 0.5F));
      return Unit.INSTANCE;
   }

   private static final Unit MixingLabel$lambda$1(MixPulse $pulse, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      MixingLabel($pulse, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final AudioQuality PlaybackQualityLabel$lambda$0(State<? extends AudioQuality> $wifiQuality$delegate) {
      State $this$getValue$iv = $wifiQuality$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (AudioQuality)$this$getValue$iv.getValue();
   }

   private static final AudioQuality PlaybackQualityLabel$lambda$1(State<? extends AudioQuality> $cellularQuality$delegate) {
      State $this$getValue$iv = $cellularQuality$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (AudioQuality)$this$getValue$iv.getValue();
   }

   private static final Boolean PlaybackQualityLabel$lambda$2(State<Boolean> $metered$delegate) {
      State $this$getValue$iv = $metered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Snapshot PlaybackQualityLabel$lambda$3(State<Snapshot> $nerdStats$delegate) {
      State $this$getValue$iv = $nerdStats$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Snapshot)$this$getValue$iv.getValue();
   }

   private static final Set<String> PlaybackQualityLabel$lambda$4(State<? extends Set<String>> $racingLossless$delegate) {
      State $this$getValue$iv = $racingLossless$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Set<String>)$this$getValue$iv.getValue();
   }

   private static final Unit PlaybackQualityLabel$lambda$6(
      Song $song, boolean $isLoading, Modifier $modifier, Function0 $onOpenTrackInfo, int $$changed, int $$default, Composer $composer, int $force
   ) {
      PlaybackQualityLabel($song, $isLoading, $modifier, $onOpenTrackInfo, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final boolean SleeveNerdStats$lambda$0(State<Boolean> $showNerdStats$delegate) {
      State $this$getValue$iv = $showNerdStats$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit SleeveNerdStats$lambda$1(Song $song, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      SleeveNerdStats($song, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Snapshot SleeveNerdStats$lambda$2(State<Snapshot> $nerdStats$delegate) {
      State $this$getValue$iv = $nerdStats$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Snapshot)$this$getValue$iv.getValue();
   }

   private static final boolean SleeveNerdStats$lambda$3(State<Boolean> $smartFadeOn$delegate) {
      State $this$getValue$iv = $smartFadeOn$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final SmartAnalysis SleeveNerdStats$lambda$4(State<SmartAnalysis> $smartAnalysis$delegate) {
      State $this$getValue$iv = $smartAnalysis$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (SmartAnalysis)$this$getValue$iv.getValue();
   }

   private static final boolean SleeveNerdStats$lambda$6(State<Boolean> $inParty$delegate) {
      State $this$getValue$iv = $inParty$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit SleeveNerdStats$lambda$8(Song $song, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      SleeveNerdStats($song, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit TransportRow$lambda$1(
      boolean $isPlaying,
      boolean $isLoading,
      boolean $previousEnabled,
      boolean $nextEnabled,
      Function0 $onPrevious,
      Function0 $onPlayPause,
      Function0 $onNext,
      boolean $compact,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      TransportRow(
         $isPlaying,
         $isLoading,
         $previousEnabled,
         $nextEnabled,
         $onPrevious,
         $onPlayPause,
         $onNext,
         $compact,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit VolumeRow$lambda$1(
      Function0 $value, Function1 $onValueChange, Function0 $onValueChangeFinished, int $$changed, Composer $composer, int $force
   ) {
      VolumeRow($value, $onValueChange, $onValueChangeFinished, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final FiniteAnimationSpec PlayerActionRow$lambda$0$0$0$0$0(IntSize var0, IntSize var1) {
      return AnimationSpecKt.tween$default(220, 0, null, 6, null);
   }

   private static final ContentTransform PlayerActionRow$lambda$0$0$0$0(AnimatedContentTransitionScope $this$AnimatedContent) {
      Intrinsics.checkNotNullParameter($this$AnimatedContent, "$this$AnimatedContent");
      return $this$AnimatedContent.using(
         AnimatedContentKt.togetherWith(
            EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(180, 140, null, 4, null), 0.0F, 2, null),
            EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(140, 0, null, 6, null), 0.0F, 2, null)
         ),
         AnimatedContentKt.SizeTransform(false, PlayerControlsKt::PlayerActionRow$lambda$0$0$0$0$0)
      );
   }

   @FunctionKeyMeta(key = -371540434, startOffset = 30101, endOffset = 32882)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PlayerActionRow$lambda$0$0$1$0(
      boolean $shuffleEnabled,
      Function0 $onToggleShuffle,
      int $repeatMode,
      Function0 $onCycleRepeat,
      boolean $autoplayEnabled,
      Function0 $onToggleAutoplay,
      RowScope $this$Pill,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$Pill, "$this$Pill");
      ComposerKt.sourceInformation(
         $composer, "C695@30247L148,693@30127L632,704@30784L13,705@30822L1335,726@32182L13,729@32341L151,727@32220L640:PlayerControls.kt#weqrxu"
      );
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -371540434, $changed, -1, "com.music.bitchord.ui.player.PlayerActionRow.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerControls.kt:693)"
            );
         }

         ImageVector var9 = BitChordIcons.INSTANCE.getShuffle();
         String var10 = StringResourcesKt.stringResource(
            $shuffleEnabled ? String1_commonMainKt.getShuffle_on(Res.string.INSTANCE) : String1_commonMainKt.getShuffle_off(Res.string.INSTANCE), $composer, 0
         );
         Haptic var11 = $shuffleEnabled ? Haptic.ToggleOff : Haptic.ToggleOn;
         float var12 = PILL_SEGMENT_WIDTH_TRIPLE;
         PillSegment_UvvLjgE/* $VF was: PillSegment-UvvLjgE */(
            var10, $onToggleShuffle, var9, 0.0F, null, null, $shuffleEnabled, var11, false, 400L, var12, $composer, 805306368, 6, 312
         );
         PillDivider($composer, 0);
         var9 = $repeatMode == 1 ? null : BitChordIcons.INSTANCE.getRepeat();
         var10 = $repeatMode == 1 ? "1" : null;

         String var19 = switch ($repeatMode) {
            case 1 -> {
               $composer.startReplaceGroup(-568038125);
               ComposerKt.sourceInformation($composer, "709@31143L37");
               String var24 = StringResourcesKt.stringResource(String1_commonMainKt.getRepeat_one(Res.string.INSTANCE), $composer, 0);
               $composer.endReplaceGroup();
               yield var24;
            }
            case 2 -> {
               $composer.startReplaceGroup(-568035277);
               ComposerKt.sourceInformation($composer, "710@31232L37");
               String var23 = StringResourcesKt.stringResource(String1_commonMainKt.getRepeat_all(Res.string.INSTANCE), $composer, 0);
               $composer.endReplaceGroup();
               yield var23;
            }
            default -> {
               $composer.startReplaceGroup(-568032781);
               ComposerKt.sourceInformation($composer, "711@31310L37");
               String var13 = StringResourcesKt.stringResource(String1_commonMainKt.getRepeat_off(Res.string.INSTANCE), $composer, 0);
               $composer.endReplaceGroup();
               yield var13;
            }
         };
         boolean var21 = $repeatMode != 0;

         Haptic var25 = switch ($repeatMode) {
            case 0 -> Haptic.ToggleOn;
            case 1 -> Haptic.ToggleOff;
            default -> Haptic.Select;
         };
         float var14 = PILL_SEGMENT_WIDTH_TRIPLE;
         PillSegment_UvvLjgE/* $VF was: PillSegment-UvvLjgE */(
            var19, $onCycleRepeat, var9, 0.0F, var10, null, var21, var25, false, 0L, var14, $composer, 0, 6, 808
         );
         PillDivider($composer, 0);
         var9 = BitChordIcons.INSTANCE.getInfinity();
         var10 = StringResourcesKt.stringResource(
            $autoplayEnabled ? String0_commonMainKt.getAutoplay_on(Res.string.INSTANCE) : String0_commonMainKt.getAutoplay_off(Res.string.INSTANCE),
            $composer,
            0
         );
         var11 = $autoplayEnabled ? Haptic.ToggleOff : Haptic.ToggleOn;
         var12 = PILL_SEGMENT_WIDTH_TRIPLE;
         PillSegment_UvvLjgE/* $VF was: PillSegment-UvvLjgE */(
            var10, $onToggleAutoplay, var9, 0.0F, null, null, $autoplayEnabled, var11, false, 700L, var12, $composer, 805306368, 6, 312
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -418286556, startOffset = 29824, endOffset = 33168)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PlayerActionRow$lambda$0$0$1(
      Function0 $onOpenOutput,
      Function0 $onListenTogether,
      Function0 $onOpenListenTogetherMembers,
      boolean $shuffleEnabled,
      Function0 $onToggleShuffle,
      int $repeatMode,
      Function0 $onCycleRepeat,
      boolean $autoplayEnabled,
      Function0 $onToggleAutoplay,
      AnimatedContentScope $this$AnimatedContent,
      boolean showQueueModes,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$AnimatedContent, "$this$AnimatedContent");
      ComposerKt.sourceInformation($composer, "CN(showQueueModes):PlayerControls.kt#weqrxu");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -418286556, $changed, -1, "com.music.bitchord.ui.player.PlayerActionRow.<anonymous>.<anonymous>.<anonymous> (PlayerControls.kt:688)"
         );
      }

      if (showQueueModes) {
         $composer.startReplaceGroup(-1474514926);
         ComposerKt.sourceInformation($composer, "692@30101L2781,692@30096L2786");
         Pill(
            null,
            ComposableLambdaKt.rememberComposableLambda(-371540434, true, PlayerControlsKt::PlayerActionRow$lambda$0$0$1$0, $composer, 54),
            $composer,
            48,
            1
         );
         $composer.endReplaceGroup();
      } else {
         $composer.startReplaceGroup(-1471599066);
         ComposerKt.sourceInformation($composer, "740@32928L208");
         OutputPartyPill($onOpenOutput, $onListenTogether, $onOpenListenTogetherMembers, $composer, 0);
         $composer.endReplaceGroup();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -439852693, startOffset = 27796, endOffset = 33573)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PlayerActionRow$lambda$0(
      boolean $showLyricsAndQueue,
      boolean $lyricsOpen,
      Function0 $onToggleLyrics,
      boolean $queueOpen,
      Function0 $onToggleQueue,
      Function0 $onOpenOutput,
      Function0 $onListenTogether,
      Function0 $onOpenListenTogetherMembers,
      boolean $shuffleEnabled,
      Function0 $onToggleShuffle,
      int $repeatMode,
      Function0 $onCycleRepeat,
      boolean $autoplayEnabled,
      Function0 $onToggleAutoplay,
      BoxWithConstraintsScope $this$BoxWithConstraints,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C658@28171L5396:PlayerControls.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-439852693, $dirty, -1, "com.music.bitchord.ui.player.PlayerActionRow.<anonymous> (PlayerControls.kt:656)");
         }

         float edgeInset = BOTTOM_ACTION_SIZE;
         int other$iv = 2;
         int var21/* $VF was: $i$f$times-u2uoSUM */ = 0;
         edgeInset = Dp.constructor_impl/* $VF was: constructor-impl */(edgeInset * other$iv);
         float var60/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = pillWidth(3);
         var21/* $VF was: $i$f$times-u2uoSUM */ = 0;
         float widestRow = Dp.constructor_impl/* $VF was: constructor-impl */(edgeInset + var60/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */);
         float var61 = $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */();
         float var66/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$ivx */ = widestRow;
         int var22/* $VF was: $i$f$minus-5rwHm24 */ = 0;
         float var62 = Dp.constructor_impl/* $VF was: constructor-impl */(var61 - var66/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$ivx */);
         var21/* $VF was: $i$f$times-u2uoSUM */ = 4;
         var22/* $VF was: $i$f$minus-5rwHm24 */ = 0;
         Dp var10000 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var62 / var21/* $VF was: $i$f$times-u2uoSUM */));
         other$iv = 0;
         var21/* $VF was: $i$f$times-u2uoSUM */ = 0;
         edgeInset = RangesKt.coerceAtLeast(var10000, Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(other$iv)))
            .unbox_impl/* $VF was: unbox-impl */();
         Modifier var64 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), edgeInset, 0.0F, 2, null
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal var69 = $showLyricsAndQueue
            ? Arrangement.INSTANCE.getSpaceBetween()
            : Arrangement.INSTANCE.getCenter();
         androidx.compose.ui.Alignment.Vertical var71 = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         short $changed$iv = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var69, var71, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         Modifier modifier$iv$iv = var64;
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
         int var40/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var43/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$PlayerActionRow_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
         int var47/* $VF was: $i$a$-Row-PlayerControlsKt$PlayerActionRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1198874841, "C679@29339L425,687@29824L3344,677@29248L3920:PlayerControls.kt#weqrxu");
         if ($showLyricsAndQueue) {
            $composerx.startReplaceGroup(1198763922);
            ComposerKt.sourceInformation($composerx, "669@28825L83,665@28508L713");
            ImageVector var75 = $lyricsOpen ? BitChordIcons.INSTANCE.getLyrics() : BitChordIcons.INSTANCE.getLyricsOff();
            String var10001 = StringResourcesKt.stringResource(
               $lyricsOpen ? String0_commonMainKt.getClose_lyrics(Res.string.INSTANCE) : String0_commonMainKt.getOpen_lyrics(Res.string.INSTANCE),
               $composerx,
               0
            );
            int $this$dp$iv = 20;
            int $i$f$getDp = 0;
            BottomGlyph_0vH8DBg/* $VF was: BottomGlyph-0vH8DBg */(
               var75,
               var10001,
               $onToggleLyrics,
               $lyricsOpen,
               null,
               null,
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv),
               0L,
               $composerx,
               1572864,
               176
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(1199479867);
            $composerx.endReplaceGroup();
         }

         Boolean var76 = $queueOpen;
         Object var77 = null;
         ComposerKt.sourceInformationMarkerStart($composerx, 177243984, "CC(remember):PlayerControls.kt#9igjgp");
         Composer var73 = $composerx;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = var73.rememberedValue();
         int var53/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (it$iv == Composer.Companion.getEmpty()) {
            Object var54 = null;
            Boolean var55 = var76;
            int var56/* $VF was: $i$a$-cache-PlayerControlsKt$PlayerActionRow$1$1$1 */ = 0;
            Function1 var57 = PlayerControlsKt::PlayerActionRow$lambda$0$0$0$0;
            var76 = var55;
            var77 = var54;
            Object value$iv = var57;
            var73.updateRememberedValue(value$iv);
            var10002 = value$iv;
         } else {
            var10002 = it$iv;
         }

         Function1 var72 = (Function1)var10002;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         AnimatedContentKt.AnimatedContent(
            var76,
            (Modifier)var77,
            var72,
            null,
            "playerBottomPill",
            null,
            ComposableLambdaKt.rememberComposableLambda(-418286556, true, PlayerControlsKt::PlayerActionRow$lambda$0$0$1, $composerx, 54),
            $composerx,
            1597824,
            42
         );
         if ($showLyricsAndQueue) {
            $composerx.startReplaceGroup(1203429019);
            ComposerKt.sourceInformation($composerx, "750@33325L34,748@33223L320");
            BottomGlyph_0vH8DBg/* $VF was: BottomGlyph-0vH8DBg */(
               BitChordIcons.INSTANCE.getQueue(),
               StringResourcesKt.stringResource(String1_commonMainKt.getUp_next(Res.string.INSTANCE), $composerx, 0),
               $onToggleQueue,
               $queueOpen,
               $queueOpen ? Haptic.Tap : Haptic.Expand,
               null,
               0.0F,
               0L,
               $composerx,
               0,
               224
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(1203767291);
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

      return Unit.INSTANCE;
   }

   private static final Unit PlayerActionRow$lambda$1(
      boolean $lyricsOpen,
      boolean $queueOpen,
      boolean $shuffleEnabled,
      int $repeatMode,
      boolean $autoplayEnabled,
      Function0 $onToggleLyrics,
      Function0 $onToggleQueue,
      Function0 $onToggleShuffle,
      Function0 $onCycleRepeat,
      Function0 $onToggleAutoplay,
      Function0 $onOpenOutput,
      Function0 $onListenTogether,
      Function0 $onOpenListenTogetherMembers,
      boolean $showLyricsAndQueue,
      int $$changed,
      int $$changed1,
      int $$default,
      Composer $composer,
      int $force
   ) {
      PlayerActionRow(
         $lyricsOpen,
         $queueOpen,
         $shuffleEnabled,
         $repeatMode,
         $autoplayEnabled,
         $onToggleLyrics,
         $onToggleQueue,
         $onToggleShuffle,
         $onCycleRepeat,
         $onToggleAutoplay,
         $onOpenOutput,
         $onListenTogether,
         $onOpenListenTogetherMembers,
         $showLyricsAndQueue,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit CircleGlyph_gXMAzVA$lambda$2$0(Haptics $haptics, Haptic $haptic, Function0 $onClick) {
      $haptics.play($haptic);
      $onClick.invoke();
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -480231761, startOffset = 35139, endOffset = 35387)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit CircleGlyph_gXMAzVA$lambda$3$0(
      float $diameter, String $contentDescription, long $tint, ImageVector glyph, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter(glyph, "glyph");
      ComposerKt.sourceInformation($composer, "CN(glyph)805@35162L215:PlayerControls.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(glyph) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-480231761, $dirty, -1, "com.music.bitchord.ui.player.CircleGlyph.<anonymous>.<anonymous> (PlayerControls.kt:805)");
         }

         Modifier var10000 = Modifier.Companion;
         float var9 = $diameter;
         float other$iv = 0.56F;
         int var11/* $VF was: $i$f$times-u2uoSUM */ = 0;
         Modifier var8 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */(var9 * other$iv));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(glyph, $contentDescription, var8, $tint, $composer, 14 & $dirty, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final float CircleGlyph_gXMAzVA$lambda$0(State<Float> $discAlpha$delegate) {
      State $this$getValue$iv = $discAlpha$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final Unit CircleGlyph_gXMAzVA$lambda$4(
      ImageVector $icon,
      String $contentDescription,
      Function0 $onClick,
      boolean $active,
      float $diameter,
      long $tint,
      Haptic $haptic,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      CircleGlyph_gXMAzVA/* $VF was: CircleGlyph-gXMAzVA */(
         $icon, $contentDescription, $onClick, $active, $diameter, $tint, $haptic, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit TransportGlyph_aC_nel8$lambda$2$0(Haptics $haptics, Haptic $haptic, Function0 $onClick) {
      $haptics.play($haptic);
      $onClick.invoke();
      return Unit.INSTANCE;
   }

   private static final float TransportGlyph_aC_nel8$lambda$0(State<Float> $alpha$delegate) {
      State $this$getValue$iv = $alpha$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final Unit TransportGlyph_aC_nel8$lambda$4(
      ImageVector $icon,
      String $contentDescription,
      float $size,
      float $touchSize,
      Function0 $onClick,
      boolean $enabled,
      Haptic $haptic,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      TransportGlyph_aC_nel8/* $VF was: TransportGlyph-aC-nel8 */(
         $icon,
         $contentDescription,
         $size,
         $touchSize,
         $onClick,
         $enabled,
         $haptic,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit Pill$lambda$0(Modifier $modifier, Function3 $content, int $$changed, int $$default, Composer $composer, int $force) {
      Pill($modifier, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit PillDivider$lambda$0(int $$changed, Composer $composer, int $force) {
      PillDivider($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1894045374, startOffset = 40325, endOffset = 41803)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit OutputPartyPill$lambda$0(
      Function0 $onOutput, PartyBadge $badge, Function0 $onOpenMembers, Function0 $onParty, RowScope $this$Pill, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$Pill, "$this$Pill");
      ComposerKt.sourceInformation($composer, "C963@40471L39,960@40335L218,966@40562L13,967@40584L1213:PlayerControls.kt#weqrxu");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1894045374, $changed, -1, "com.music.bitchord.ui.player.OutputPartyPill.<anonymous> (PlayerControls.kt:960)");
         }

         ImageVector var7 = HeadphonesKt.getHeadphones(Rounded.INSTANCE);
         float var8 = PILL_HEADPHONES_SIZE;
         PillSegment_UvvLjgE/* $VF was: PillSegment-UvvLjgE */(
            StringResourcesKt.stringResource(String0_commonMainKt.getAudio_output(Res.string.INSTANCE), $composer, 0),
            $onOutput,
            var7,
            var8,
            null,
            null,
            false,
            null,
            false,
            0L,
            0.0F,
            $composer,
            3072,
            0,
            2032
         );
         PillDivider($composer, 0);
         var7 = PersonKt.getPerson(Rounded.INSTANCE);
         var8 = PILL_PARTY_SIZE;
         String var21;
         if ($badge.getInParty()) {
            $composer.startReplaceGroup(1775453244);
            ComposerKt.sourceInformation($composer, "977@41202L68");
            StringResource var10000 = String0_commonMainKt.getListen_together_open_count(Res.string.INSTANCE);
            Object[] var11 = new Object[]{$badge.getMembers()};
            String var10 = StringResourcesKt.stringResource(var10000, var11, $composer, 0);
            $composer.endReplaceGroup();
            var21 = var10;
         } else {
            $composer.startReplaceGroup(1775557745);
            ComposerKt.sourceInformation($composer, "979@41308L47");
            String var18 = StringResourcesKt.stringResource(String0_commonMainKt.getListen_together_open(Res.string.INSTANCE), $composer, 0);
            $composer.endReplaceGroup();
            var21 = var18;
         }

         String var9 = var21;
         Function0 var19 = $badge.getInParty() ? $onOpenMembers : $onParty;
         boolean var20 = $badge.getInParty();
         Integer var13 = $badge.getMembers();
         int it = var13.intValue();
         int var15/* $VF was: $i$a$-takeIf-PlayerControlsKt$OutputPartyPill$1$1 */ = 0;
         Integer var22 = $badge.getInParty() ? var13 : null;
         String var12 = var22 != null ? String.valueOf(var22.intValue()) : null;
         PillSegment_UvvLjgE/* $VF was: PillSegment-UvvLjgE */(var9, var19, var7, var8, null, var12, var20, null, false, 0L, 0.0F, $composer, 3072, 0, 1936);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit OutputPartyPill$lambda$1(
      Function0 $onOutput, Function0 $onParty, Function0 $onOpenMembers, int $$changed, Composer $composer, int $force
   ) {
      OutputPartyPill($onOutput, $onParty, $onOpenMembers, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit PillSegment_UvvLjgE$lambda$3$0(MutableLongState $lastTap, long $tapWindowMs, Haptics $haptics, Haptic $haptic, Function0 $onClick) {
      long now = PlayerPlatformUi_jvmKt.uptimeMillis();
      if (now - $lastTap.getLongValue() >= $tapWindowMs) {
         $lastTap.setLongValue(now);
         $haptics.play($haptic);
         $onClick.invoke();
      }

      return Unit.INSTANCE;
   }

   private static final Unit PillSegment_UvvLjgE$lambda$4$0(String $contentDescription, SemanticsPropertyReceiver $this$semantics) {
      Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
      SemanticsPropertiesKt.setContentDescription($this$semantics, $contentDescription);
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1572575621, startOffset = 44674, endOffset = 44983)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PillSegment_UvvLjgE$lambda$5$0$0$0(float $iconSize, long $tint, ImageVector currentIcon, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(currentIcon, "currentIcon");
      ComposerKt.sourceInformation($composer, "CN(currentIcon)1062@44715L246:PlayerControls.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(currentIcon) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1572575621, $dirty, -1, "com.music.bitchord.ui.player.PillSegment.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlayerControls.kt:1062)"
            );
         }

         Modifier var7 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, $iconSize);
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(currentIcon, null, var7, $tint, $composer, 48 | 14 & $dirty, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1467650504, startOffset = 44109, endOffset = 45637)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit PillSegment_UvvLjgE$lambda$5$0(
      ImageVector $icon, String $label, long $tint, String $trailingLabel, float $iconSize, boolean isLoading, Composer $composer, int $changed
   ) {
      ComposerKt.sourceInformation($composer, "CN(isLoading):PlayerControls.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(isLoading) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1467650504, $dirty, -1, "com.music.bitchord.ui.player.PillSegment.<anonymous>.<anonymous> (PlayerControls.kt:1049)");
         }

         if (isLoading) {
            $composer.startReplaceGroup(9139560);
            ComposerKt.sourceInformation($composer, "1050@44169L178");
            Modifier var10000 = Modifier.Companion;
            int $this$dp$iv = 17;
            int $i$f$getDp = 0;
            var10000 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
            long var10001 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
            $this$dp$iv = 2;
            $i$f$getDp = 0;
            ProgressIndicatorKt.CircularProgressIndicator_LxG7B9w/* $VF was: CircularProgressIndicator-LxG7B9w */(
               var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0L, 0, $composer, 438, 24
            );
            $composer.endReplaceGroup();
         } else if ($icon != null) {
            $composer.startReplaceGroup(9396364);
            ComposerKt.sourceInformation($composer, "1056@44403L974");
            androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            int $changed$iv = 384;
            int $i$f$Row = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            Modifier modifier$iv = Modifier.Companion;
            androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(
               horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
            );
            Modifier modifier$iv$iv = modifier$iv;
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
            int var30/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
            Composer $composer$ivx = $composer$iv$iv$iv;
            int var33/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changedx = 6 | 112 & $changed$iv >> 6;
            Composer $composerx = $composer$ivx;
            RowScope $this$PillSegment_UvvLjgE_u24lambda_u245_u240_u240 = RowScopeInstance.INSTANCE;
            int var37/* $VF was: $i$a$-Row-PlayerControlsKt$PillSegment$3$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerx, -607963551, "C1061@44674L309,1057@44477L506:PlayerControls.kt#weqrxu");
            CrossfadeKt.Crossfade(
               $icon,
               null,
               AnimationSpecKt.tween$default(200, 0, null, 6, null),
               "pillSegmentIcon",
               ComposableLambdaKt.rememberComposableLambda(1572575621, true, PlayerControlsKt::PillSegment_UvvLjgE$lambda$5$0$0$0, $composerx, 54),
               $composerx,
               28032,
               2
            );
            if ($trailingLabel != null) {
               $composerx.startReplaceGroup(-607431158);
               ComposerKt.sourceInformation($composerx, "1070@45057L28,1071@45110L227");
               Modifier var45 = Modifier.Companion;
               int $this$dp$iv = 4;
               int $i$f$getDp = 0;
               SpacerKt.Spacer(
                  SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var45, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), $composerx, 6
               );
               TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
                  $trailingLabel,
                  null,
                  $tint,
                  TextUnitKt.getSp(13),
                  null,
                  FontWeight.Companion.getBold(),
                  null,
                  0L,
                  null,
                  null,
                  0L,
                  0,
                  false,
                  0,
                  0,
                  null,
                  null,
                  $composerx,
                  199680,
                  0,
                  131026
               );
               $composerx.endReplaceGroup();
            } else {
               $composerx.startReplaceGroup(-607115950);
               $composerx.endReplaceGroup();
            }

            ComposerKt.sourceInformationMarkerEnd($composerx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivx);
            $composer$iv$iv$iv.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer.endReplaceGroup();
         } else if ($label != null) {
            $composer.startReplaceGroup(10394471);
            ComposerKt.sourceInformation($composer, "1080@45434L179");
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               $label,
               null,
               $tint,
               TextUnitKt.getSp(17),
               null,
               FontWeight.Companion.getBold(),
               null,
               0L,
               null,
               null,
               0L,
               0,
               false,
               0,
               0,
               null,
               null,
               $composer,
               199680,
               0,
               131026
            );
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(10597242);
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

   private static final float PillSegment_UvvLjgE$lambda$2(State<Float> $hover$delegate) {
      State $this$getValue$iv = $hover$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final Unit PillSegment_UvvLjgE$lambda$6(
      String $contentDescription,
      Function0 $onClick,
      ImageVector $icon,
      float $iconSize,
      String $label,
      String $trailingLabel,
      boolean $highlighted,
      Haptic $haptic,
      boolean $loading,
      long $tapWindowMs,
      float $width,
      int $$changed,
      int $$changed1,
      int $$default,
      Composer $composer,
      int $force
   ) {
      PillSegment_UvvLjgE/* $VF was: PillSegment-UvvLjgE */(
         $contentDescription,
         $onClick,
         $icon,
         $iconSize,
         $label,
         $trailingLabel,
         $highlighted,
         $haptic,
         $loading,
         $tapWindowMs,
         $width,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit OutputCaption$lambda$3$0(PartyBadge $badge, Function0 $onOpenMembers, Function0 $onOpenOutput) {
      if ($badge.getInParty()) {
         $onOpenMembers.invoke();
      } else {
         $onOpenOutput.invoke();
      }

      return Unit.INSTANCE;
   }

   private static final OutputFormatUi OutputCaption$lambda$0(State<OutputFormatUi> $outputFormat$delegate) {
      State $this$getValue$iv = $outputFormat$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (OutputFormatUi)$this$getValue$iv.getValue();
   }

   private static final Snapshot OutputCaption$lambda$1(State<Snapshot> $nerdStats$delegate) {
      State $this$getValue$iv = $nerdStats$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Snapshot)$this$getValue$iv.getValue();
   }

   private static final Unit OutputCaption$lambda$4(
      String $accountName, Function0 $onOpenOutput, Function0 $onOpenMembers, int $$changed, Composer $composer, int $force
   ) {
      OutputCaption($accountName, $onOpenOutput, $onOpenMembers, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit BottomGlyph_0vH8DBg$lambda$2$0(MutableLongState $lastTap, long $tapWindowMs, Haptics $haptics, Haptic $haptic, Function0 $onClick) {
      long now = PlayerPlatformUi_jvmKt.uptimeMillis();
      if (now - $lastTap.getLongValue() >= $tapWindowMs) {
         $lastTap.setLongValue(now);
         $haptics.play($haptic);
         $onClick.invoke();
      }

      return Unit.INSTANCE;
   }

   private static final Unit BottomGlyph_0vH8DBg$lambda$3$0(String $contentDescription, SemanticsPropertyReceiver $this$semantics) {
      Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
      SemanticsPropertiesKt.setContentDescription($this$semantics, $contentDescription);
      return Unit.INSTANCE;
   }

   private static final Unit BottomGlyph_0vH8DBg$lambda$5(
      ImageVector $icon,
      String $contentDescription,
      Function0 $onClick,
      boolean $highlighted,
      Haptic $haptic,
      String $label,
      float $iconSize,
      long $tapWindowMs,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      BottomGlyph_0vH8DBg/* $VF was: BottomGlyph-0vH8DBg */(
         $icon,
         $contentDescription,
         $onClick,
         $highlighted,
         $haptic,
         $label,
         $iconSize,
         $tapWindowMs,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit opensPage$lambda$0(Function1 $onOpen, String $browseId) {
      $onOpen.invoke($browseId);
      return Unit.INSTANCE;
   }

   private static final Unit MarqueeText_lVb_Clg$lambda$0$0(boolean it) {
      return Unit.INSTANCE;
   }

   private static final IntOffset MarqueeText_lVb_Clg$lambda$1$0$5$0(Animatable $offsetX, Density $this$offset) {
      Intrinsics.checkNotNullParameter($this$offset, "$this$offset");
      int x$iv = MathKt.roundToInt(((Number)$offsetX.getValue()).floatValue());
      int y$iv = 0;
      int $i$f$IntOffset = 0;
      int val1$iv$iv = x$iv;
      int val2$iv$iv = y$iv;
      int $i$f$packInts = 0;
      return IntOffset.box_impl/* $VF was: box-impl */(
         IntOffset.constructor_impl/* $VF was: constructor-impl */((long)val1$iv$iv << 32 | val2$iv$iv & 4294967295L)
      );
   }

   @FunctionKeyMeta(key = -816383033, startOffset = 56533, endOffset = 58953)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit MarqueeText_lVb_Clg$lambda$1$0(
      String $text,
      TextStyle $style,
      final Function1 $onOverflowChange,
      final Density $density,
      final long $startDelayMillis,
      TextMeasurer $textMeasurer,
      long $color,
      BoxWithConstraintsScope $this$BoxWithConstraints,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation(
         $composer,
         "C1367@56610L146,1371@56858L33,1371@56830L61,1381@57252L27,1382@57341L740,1382@57292L789,1405@58549L44,1398@58095L848:PlayerControls.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-816383033, $dirty, -1, "com.music.bitchord.ui.player.MarqueeText.<anonymous>.<anonymous> (PlayerControls.kt:1366)");
         }

         int maxWidthPx = Constraints.getMaxWidth_impl/* $VF was: getMaxWidth-impl */(
            $this$BoxWithConstraints.getConstraints_msEJaDk/* $VF was: getConstraints-msEJaDk */()
         );
         ComposerKt.sourceInformationMarkerStart($composer, 1434923065, "CC(remember):PlayerControls.kt#9igjgp");
         Composer travelPx = $composer;
         boolean invalid$iv = $composer.changed($text) | $composer.changed($style) | $composer.changed(maxWidthPx);
         int $i$f$cache = 0;
         Object it$iv = travelPx.rememberedValue();
         int var20/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var21/* $VF was: $i$a$-cache-PlayerControlsKt$MarqueeText$2$1$layout$1 */ = 0;
            Object value$iv = TextMeasurer.measure_wNUYSr0$default/* $VF was: measure-wNUYSr0$default */(
               $textMeasurer, $text, $style, 0, false, 1, 0L, null, null, null, false, 996, null
            );
            travelPx.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         TextLayoutResult overflowing = (TextLayoutResult)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         TextLayoutResult layout = overflowing;
         long var51/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = layout.getSize_YbymL2g/* $VF was: getSize-YbymL2g */();
         $i$f$cache = 0;
         it$iv = var51/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
         int $i$f$unpackInt1 = 0;
         final boolean overflowingx = (int)(it$iv >> 32) > maxWidthPx;
         Animatable var104 = overflowingx;
         ComposerKt.sourceInformationMarkerStart($composer, 1434930888, "CC(remember):PlayerControls.kt#9igjgp");
         Composer var54 = $composer;
         boolean invalid$ivx = $composer.changed($onOverflowChange) | $composer.changed(overflowingx);
         it$iv = 0;
         var20/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var54.rememberedValue();
         $i$f$unpackInt1 = 0;
         Object var110;
         if (!invalid$ivx && var20/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
            var110 = var20/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         } else {
            Boolean var46 = var104;
            int var84/* $VF was: $i$a$-cache-PlayerControlsKt$MarqueeText$2$1$1 */ = 0;
            var110 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        $onOverflowChange.invoke(Boxing.boxBoolean(overflowing));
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
            var104 = var46;
            Object value$iv = var110;
            var54.updateRememberedValue(value$iv);
            var110 = (Function2)value$iv;
         }

         Function2 var52 = var110;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var104, var52, $composer, 0);
         int var106;
         if (overflowingx) {
            long var55/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$ivx */ = layout.getSize_YbymL2g/* $VF was: getSize-YbymL2g */();
            it$iv = 0;
            long value$iv$iv = var55/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$ivx */;
            int $i$f$unpackInt1x = 0;
            int var105 = (int)(value$iv$iv >> 32);
            Density var56 = $density;
            int var100 = var105;
            invalid$ivx = (boolean)0;
            Integer var47 = var56.roundToPx_0680j_4/* $VF was: roundToPx-0680j_4 */(MARQUEE_GAP);
            var106 = var100 + var47.intValue();
         } else {
            var106 = 0;
         }

         final int travelPxx = var106;
         ComposerKt.sourceInformationMarkerStart($composer, 1434943490, "CC(remember):PlayerControls.kt#9igjgp");
         it$iv = $composer;
         boolean invalid$ivxx = false;
         $i$f$unpackInt1 = 0;
         Object it$ivx = it$iv.rememberedValue();
         int var90/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (it$ivx == Composer.Companion.getEmpty()) {
            int var24/* $VF was: $i$a$-cache-PlayerControlsKt$MarqueeText$2$1$offsetX$1 */ = 0;
            Object value$iv = AnimatableKt.Animatable$default(0.0F, 0.0F, 2, null);
            it$iv.updateRememberedValue(value$iv);
            var104 = (Animatable)value$iv;
         } else {
            var104 = (Animatable)it$ivx;
         }

         Animatable var61 = var104;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final Animatable offsetX = var61;
         String var108 = $text;
         Integer var111 = travelPxx;
         Long var10002 = $startDelayMillis;
         ComposerKt.sourceInformationMarkerStart($composer, 1434947051, "CC(remember):PlayerControls.kt#9igjgp");
         it$iv = $composer;
         invalid$ivxx = $composer.changedInstance(offsetX) | $composer.changed(travelPxx) | $composer.changed($density) | $composer.changed($startDelayMillis);
         $i$f$unpackInt1 = 0;
         it$ivx = it$iv.rememberedValue();
         var90/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var10003;
         if (!invalid$ivxx && it$ivx != Composer.Companion.getEmpty()) {
            var10003 = it$ivx;
         } else {
            Long var48 = var10002;
            Integer var103 = var111;
            String var101 = $text;
            int var95/* $VF was: $i$a$-cache-PlayerControlsKt$MarqueeText$2$1$2 */ = 0;
            Function2 var49 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  float F$0;
                  int I$0;
                  int label;

                  // $VF: Irreducible bytecode was duplicated to produce valid code
                  @Override
                  public final Object invokeSuspend(Object $result) {
                     float pxPerMs;
                     int scrollMs;
                     Object var8;
                     label64: {
                        var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              Animatable var9 = offsetX;
                              Float var15 = Boxing.boxFloat(0.0F);
                              Continuation var20 = this;
                              this.label = 1;
                              if (var9.snapTo(var15, var20) == var8) {
                                 return var8;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              break;
                           case 2:
                              scrollMs = this.I$0;
                              pxPerMs = this.F$0;
                              ResultKt.throwOnFailure($result);
                              break label64;
                           case 3:
                              scrollMs = this.I$0;
                              pxPerMs = this.F$0;
                              ResultKt.throwOnFailure($result);
                              Animatable var10000 = offsetX;
                              Float var13 = Boxing.boxFloat(0.0F);
                              Continuation var10002 = this;
                              this.F$0 = pxPerMs;
                              this.I$0 = scrollMs;
                              this.label = 4;
                              if (var10000.snapTo(var13, var10002) == var8) {
                                 return var8;
                              }

                              Continuation var14 = this;
                              this.F$0 = pxPerMs;
                              this.I$0 = scrollMs;
                              this.label = 5;
                              if (DelayKt.delay(5000L, var14) == var8) {
                                 return var8;
                              }
                              break label64;
                           case 4:
                              scrollMs = this.I$0;
                              pxPerMs = this.F$0;
                              ResultKt.throwOnFailure($result);
                              Continuation var10001 = this;
                              this.F$0 = pxPerMs;
                              this.I$0 = scrollMs;
                              this.label = 5;
                              if (DelayKt.delay(5000L, var10001) == var8) {
                                 return var8;
                              }
                              break label64;
                           case 5:
                              scrollMs = this.I$0;
                              pxPerMs = this.F$0;
                              ResultKt.throwOnFailure($result);
                              break label64;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        if (travelPx <= 0) {
                           return Unit.INSTANCE;
                        }

                        Density $this$invokeSuspend_u24lambda_u240 = $density;
                        int var5/* $VF was: $i$a$-with-PlayerControlsKt$MarqueeText$2$1$2$1$pxPerMs$1 */ = 0;
                        float $this$dp$iv = 26.0F;
                        int $i$f$getDp = 0;
                        pxPerMs = $this$invokeSuspend_u24lambda_u240.toPx_0680j_4/* $VF was: toPx-0680j_4 */(
                              Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
                           )
                           / 1000.0F;
                        scrollMs = RangesKt.coerceAtLeast(MathKt.roundToInt(travelPx / pxPerMs), 400);
                        long var10 = $startDelayMillis;
                        Continuation var16 = this;
                        this.F$0 = pxPerMs;
                        this.I$0 = scrollMs;
                        this.label = 2;
                        if (DelayKt.delay(var10, var16) == var8) {
                           return var8;
                        }
                     }

                     Continuation var19;
                     do {
                        Animatable var11 = offsetX;
                        Float var17 = Boxing.boxFloat(-travelPx);
                        AnimationSpec var21 = AnimationSpecKt.tween$default(scrollMs, 0, EasingKt.getLinearEasing(), 2, null);
                        Continuation var10005 = this;
                        this.F$0 = pxPerMs;
                        this.I$0 = scrollMs;
                        this.label = 3;
                        if (Animatable.animateTo$default(var11, var17, var21, null, null, var10005, 12, null) == var8) {
                           return var8;
                        }

                        var11 = offsetX;
                        Float var18 = Boxing.boxFloat(0.0F);
                        Continuation var22 = this;
                        this.F$0 = pxPerMs;
                        this.I$0 = scrollMs;
                        this.label = 4;
                        if (var11.snapTo(var18, var22) == var8) {
                           return var8;
                        }

                        var19 = this;
                        this.F$0 = pxPerMs;
                        this.I$0 = scrollMs;
                        this.label = 5;
                     } while (DelayKt.delay(5000L, var19) != var8);

                     return var8;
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
            var108 = var101;
            var111 = var103;
            var10002 = var48;
            Object value$iv = var49;
            it$iv.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         Function2 var62 = (Function2)var10003;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var108, var111, var10002, var62, $composer, 0);
         Modifier var109 = SizeKt.wrapContentWidth(Modifier.Companion, Alignment.Companion.getStart(), true);
         ComposerKt.sourceInformationMarkerStart($composer, 1434985011, "CC(remember):PlayerControls.kt#9igjgp");
         it$iv = $composer;
         invalid$ivxx = $composer.changedInstance(offsetX);
         $i$f$unpackInt1 = 0;
         it$ivx = it$iv.rememberedValue();
         var90/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var113;
         if (!invalid$ivxx && it$ivx != Composer.Companion.getEmpty()) {
            var113 = (Function1)it$ivx;
         } else {
            Modifier var102 = var109;
            int var96/* $VF was: $i$a$-cache-PlayerControlsKt$MarqueeText$2$1$3 */ = 0;
            var113 = PlayerControlsKt::MarqueeText_lVb_Clg$lambda$1$0$5$0;
            var109 = var102;
            Object value$iv = var113;
            it$iv.updateRememberedValue(value$iv);
            var113 = (Function1)value$iv;
         }

         Function1 var63 = var113;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var64 = OffsetKt.offset(var109, var63);
         androidx.compose.ui.Alignment.Vertical var77 = Alignment.Companion.getCenterVertically();
         Composer var83 = $composer;
         it$ivx = 384;
         var90/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var83, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var77, var83, 14 & it$ivx >> 3 | 112 & it$ivx >> 3);
         Modifier var99 = var64;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var83;
         int $changed$iv$iv = 112 & it$ivx << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var99);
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
         int var38/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var41/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & it$ivx >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$MarqueeText_lVb_Clg_u24lambda_u241_u240_u246 = RowScopeInstance.INSTANCE;
         int var45/* $VF was: $i$a$-Row-PlayerControlsKt$MarqueeText$2$1$4 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -320035190, "C1408@58691L54:PlayerControls.kt#weqrxu");
         MarqueeLine_XO_JAsU/* $VF was: MarqueeLine-XO-JAsU */($text, $style, $color, $composerx, 0);
         if (overflowingx) {
            $composerx.startReplaceGroup(-319950623);
            ComposerKt.sourceInformation($composerx, "1410@58801L35,1411@58857L54");
            SpacerKt.Spacer(SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, MARQUEE_GAP), $composerx, 6);
            MarqueeLine_XO_JAsU/* $VF was: MarqueeLine-XO-JAsU */($text, $style, $color, $composerx, 0);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-319806473);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var83);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit MarqueeText_lVb_Clg$lambda$2(
      String $text,
      TextStyle $style,
      long $color,
      Modifier $modifier,
      boolean $enabled,
      long $startDelayMillis,
      Function2 $leading,
      Function1 $onOverflowChange,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      MarqueeText_lVb_Clg/* $VF was: MarqueeText-lVb_Clg */(
         $text,
         $style,
         $color,
         $modifier,
         $enabled,
         $startDelayMillis,
         $leading,
         $onOverflowChange,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit MarqueeLine_XO_JAsU$lambda$0(String $text, TextStyle $style, long $color, int $$changed, Composer $composer, int $force) {
      MarqueeLine_XO_JAsU/* $VF was: MarqueeLine-XO-JAsU */($text, $style, $color, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final IntOffset ArtistCreditsMarquee_8r3B23s$lambda$1$0$4$0(Animatable $offsetX, Density $this$offset) {
      Intrinsics.checkNotNullParameter($this$offset, "$this$offset");
      int x$iv = MathKt.roundToInt(((Number)$offsetX.getValue()).floatValue());
      int y$iv = 0;
      int $i$f$IntOffset = 0;
      int val1$iv$iv = x$iv;
      int val2$iv$iv = y$iv;
      int $i$f$packInts = 0;
      return IntOffset.box_impl/* $VF was: box-impl */(
         IntOffset.constructor_impl/* $VF was: constructor-impl */((long)val1$iv$iv << 32 | val2$iv$iv & 4294967295L)
      );
   }

   @FunctionKeyMeta(key = -318716849, startOffset = 61640, endOffset = 63762)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit ArtistCreditsMarquee_8r3B23s$lambda$1$0(
      String $text,
      TextStyle $style,
      final Density $density,
      final long $startDelayMillis,
      TextMeasurer $textMeasurer,
      List $segments,
      long $color,
      Function2 $onOpenArtist,
      BoxWithConstraintsScope $this$BoxWithConstraints,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation(
         $composer, "C1484@61912L146,1494@62324L27,1495@62413L709,1495@62364L758,1513@63286L44,1510@63136L616:PlayerControls.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -318716849, $dirty, -1, "com.music.bitchord.ui.player.ArtistCreditsMarquee.<anonymous>.<anonymous> (PlayerControls.kt:1480)"
            );
         }

         int maxWidthPx = Constraints.getMaxWidth_impl/* $VF was: getMaxWidth-impl */(
            $this$BoxWithConstraints.getConstraints_msEJaDk/* $VF was: getConstraints-msEJaDk */()
         );
         ComposerKt.sourceInformationMarkerStart($composer, -1344205023, "CC(remember):PlayerControls.kt#9igjgp");
         Composer travelPx = $composer;
         boolean invalid$iv = $composer.changed($text) | $composer.changed($style) | $composer.changed(maxWidthPx);
         int $i$f$cache = 0;
         Object it$iv = travelPx.rememberedValue();
         int var21/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var22/* $VF was: $i$a$-cache-PlayerControlsKt$ArtistCreditsMarquee$1$1$layout$1 */ = 0;
            Object value$iv = TextMeasurer.measure_wNUYSr0$default/* $VF was: measure-wNUYSr0$default */(
               $textMeasurer, $text, $style, 0, false, 1, 0L, null, null, null, false, 996, null
            );
            travelPx.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         TextLayoutResult overflowing = (TextLayoutResult)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         TextLayoutResult layout = overflowing;
         long var52/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = layout.getSize_YbymL2g/* $VF was: getSize-YbymL2g */();
         $i$f$cache = 0;
         it$iv = var52/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
         int $i$f$unpackInt1 = 0;
         boolean overflowingx = (int)(it$iv >> 32) > maxWidthPx;
         int var97;
         if (overflowingx) {
            long var54/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$ivx */ = layout.getSize_YbymL2g/* $VF was: getSize-YbymL2g */();
            it$iv = 0;
            long value$iv$iv = var54/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$ivx */;
            int $i$f$unpackInt1x = 0;
            var97 = (int)(value$iv$iv >> 32);
            Density var55 = $density;
            int var47 = var97;
            $i$f$cache = 0;
            int var48 = var55.roundToPx_0680j_4/* $VF was: roundToPx-0680j_4 */(MARQUEE_GAP);
            var97 = var47 + var48;
         } else {
            var97 = 0;
         }

         final int travelPxx = var97;
         ComposerKt.sourceInformationMarkerStart($composer, -1344191958, "CC(remember):PlayerControls.kt#9igjgp");
         it$iv = $composer;
         boolean invalid$ivx = false;
         $i$f$unpackInt1 = 0;
         Object it$ivx = it$iv.rememberedValue();
         int var24/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var98;
         if (it$ivx == Composer.Companion.getEmpty()) {
            int var25/* $VF was: $i$a$-cache-PlayerControlsKt$ArtistCreditsMarquee$1$1$offsetX$1 */ = 0;
            Object value$iv = AnimatableKt.Animatable$default(0.0F, 0.0F, 2, null);
            it$iv.updateRememberedValue(value$iv);
            var98 = value$iv;
         } else {
            var98 = it$ivx;
         }

         Animatable var59 = (Animatable)var98;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final Animatable offsetX = var59;
         String var99 = $text;
         Function1 var10001 = travelPxx;
         Long var10002 = $startDelayMillis;
         ComposerKt.sourceInformationMarkerStart($composer, -1344188428, "CC(remember):PlayerControls.kt#9igjgp");
         it$iv = $composer;
         invalid$ivx = $composer.changedInstance(offsetX) | $composer.changed(travelPxx) | $composer.changed($density) | $composer.changed($startDelayMillis);
         $i$f$unpackInt1 = 0;
         it$ivx = it$iv.rememberedValue();
         var24/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var10003;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var10003 = it$ivx;
         } else {
            Long var49 = var10002;
            Integer var95 = var10001;
            String var93 = $text;
            int var88/* $VF was: $i$a$-cache-PlayerControlsKt$ArtistCreditsMarquee$1$1$1 */ = 0;
            Function2 var50 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  float F$0;
                  int I$0;
                  int label;

                  // $VF: Irreducible bytecode was duplicated to produce valid code
                  @Override
                  public final Object invokeSuspend(Object $result) {
                     float pxPerMs;
                     int scrollMs;
                     Object var8;
                     label64: {
                        var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              Animatable var9 = offsetX;
                              Float var15 = Boxing.boxFloat(0.0F);
                              Continuation var20 = this;
                              this.label = 1;
                              if (var9.snapTo(var15, var20) == var8) {
                                 return var8;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              break;
                           case 2:
                              scrollMs = this.I$0;
                              pxPerMs = this.F$0;
                              ResultKt.throwOnFailure($result);
                              break label64;
                           case 3:
                              scrollMs = this.I$0;
                              pxPerMs = this.F$0;
                              ResultKt.throwOnFailure($result);
                              Animatable var10000x = offsetX;
                              Float var13 = Boxing.boxFloat(0.0F);
                              Continuation var10002x = this;
                              this.F$0 = pxPerMs;
                              this.I$0 = scrollMs;
                              this.label = 4;
                              if (var10000x.snapTo(var13, var10002x) == var8) {
                                 return var8;
                              }

                              Continuation var14 = this;
                              this.F$0 = pxPerMs;
                              this.I$0 = scrollMs;
                              this.label = 5;
                              if (DelayKt.delay(5000L, var14) == var8) {
                                 return var8;
                              }
                              break label64;
                           case 4:
                              scrollMs = this.I$0;
                              pxPerMs = this.F$0;
                              ResultKt.throwOnFailure($result);
                              Continuation var10001x = this;
                              this.F$0 = pxPerMs;
                              this.I$0 = scrollMs;
                              this.label = 5;
                              if (DelayKt.delay(5000L, var10001x) == var8) {
                                 return var8;
                              }
                              break label64;
                           case 5:
                              scrollMs = this.I$0;
                              pxPerMs = this.F$0;
                              ResultKt.throwOnFailure($result);
                              break label64;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        if (travelPx <= 0) {
                           return Unit.INSTANCE;
                        }

                        Density $this$invokeSuspend_u24lambda_u240 = $density;
                        int var5/* $VF was: $i$a$-with-PlayerControlsKt$ArtistCreditsMarquee$1$1$1$1$pxPerMs$1 */ = 0;
                        float $this$dp$iv = 26.0F;
                        int $i$f$getDp = 0;
                        pxPerMs = $this$invokeSuspend_u24lambda_u240.toPx_0680j_4/* $VF was: toPx-0680j_4 */(
                              Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
                           )
                           / 1000.0F;
                        scrollMs = RangesKt.coerceAtLeast(MathKt.roundToInt(travelPx / pxPerMs), 400);
                        long var10 = $startDelayMillis;
                        Continuation var16 = this;
                        this.F$0 = pxPerMs;
                        this.I$0 = scrollMs;
                        this.label = 2;
                        if (DelayKt.delay(var10, var16) == var8) {
                           return var8;
                        }
                     }

                     Continuation var19;
                     do {
                        Animatable var11 = offsetX;
                        Float var17 = Boxing.boxFloat(-travelPx);
                        AnimationSpec var21 = AnimationSpecKt.tween$default(scrollMs, 0, EasingKt.getLinearEasing(), 2, null);
                        Continuation var10005 = this;
                        this.F$0 = pxPerMs;
                        this.I$0 = scrollMs;
                        this.label = 3;
                        if (Animatable.animateTo$default(var11, var17, var21, null, null, var10005, 12, null) == var8) {
                           return var8;
                        }

                        var11 = offsetX;
                        Float var18 = Boxing.boxFloat(0.0F);
                        Continuation var22 = this;
                        this.F$0 = pxPerMs;
                        this.I$0 = scrollMs;
                        this.label = 4;
                        if (var11.snapTo(var18, var22) == var8) {
                           return var8;
                        }

                        var19 = this;
                        this.F$0 = pxPerMs;
                        this.I$0 = scrollMs;
                        this.label = 5;
                     } while (DelayKt.delay(5000L, var19) != var8);

                     return var8;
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
            var99 = var93;
            var10001 = var95;
            var10002 = var49;
            Object value$iv = var50;
            it$iv.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         Function2 var60 = (Function2)var10003;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var99, var10001, var10002, var60, $composer, 0);
         Modifier var100 = SizeKt.wrapContentWidth(Modifier.Companion, Alignment.Companion.getStart(), true);
         ComposerKt.sourceInformationMarkerStart($composer, -1344161157, "CC(remember):PlayerControls.kt#9igjgp");
         it$iv = $composer;
         invalid$ivx = $composer.changedInstance(offsetX);
         $i$f$unpackInt1 = 0;
         it$ivx = it$iv.rememberedValue();
         var24/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var10001 = (Function1)it$ivx;
         } else {
            Modifier var94 = var100;
            int var89/* $VF was: $i$a$-cache-PlayerControlsKt$ArtistCreditsMarquee$1$1$2 */ = 0;
            var10001 = PlayerControlsKt::ArtistCreditsMarquee_8r3B23s$lambda$1$0$4$0;
            var100 = var94;
            Object value$iv = var10001;
            it$iv.updateRememberedValue(value$iv);
            var10001 = (Function1)value$iv;
         }

         Function1 var61 = var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var62 = OffsetKt.offset(var100, var61);
         androidx.compose.ui.Alignment.Vertical var73 = Alignment.Companion.getCenterVertically();
         Composer var78 = $composer;
         it$ivx = 384;
         var24/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var78, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var73, var78, 14 & it$ivx >> 3 | 112 & it$ivx >> 3);
         Modifier var92 = var62;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var78;
         int $changed$iv$iv = 112 & it$ivx << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var92);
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var42/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & it$ivx >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$ArtistCreditsMarquee_8r3B23s_u24lambda_u241_u240_u245 = RowScopeInstance.INSTANCE;
         int var46/* $VF was: $i$a$-Row-PlayerControlsKt$ArtistCreditsMarquee$1$1$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 869777082, "C1516@63428L90:PlayerControls.kt#weqrxu");
         CreditLine_FNF3uiM/* $VF was: CreditLine-FNF3uiM */($segments, $style, $color, $onOpenArtist, $composerx, 0);
         if (overflowingx) {
            $composerx.startReplaceGroup(869896245);
            ComposerKt.sourceInformation($composerx, "1518@63574L35,1519@63630L90");
            SpacerKt.Spacer(SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, MARQUEE_GAP), $composerx, 6);
            CreditLine_FNF3uiM/* $VF was: CreditLine-FNF3uiM */($segments, $style, $color, $onOpenArtist, $composerx, 0);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(870074991);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var78);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit ArtistCreditsMarquee_8r3B23s$lambda$2(
      String $text,
      List $credits,
      TextStyle $style,
      long $color,
      Function2 $onOpenArtist,
      Modifier $modifier,
      boolean $enabled,
      long $startDelayMillis,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      ArtistCreditsMarquee_8r3B23s/* $VF was: ArtistCreditsMarquee-8r3B23s */(
         $text,
         $credits,
         $style,
         $color,
         $onOpenArtist,
         $modifier,
         $enabled,
         $startDelayMillis,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit CreditLine_FNF3uiM$lambda$0$0$0(Function2 $onOpenArtist, ArtistCredit $credit) {
      $onOpenArtist.invoke($credit.getBrowseId(), $credit.getName());
      return Unit.INSTANCE;
   }

   private static final Unit CreditLine_FNF3uiM$lambda$1(
      List $segments, TextStyle $style, long $color, Function2 $onOpenArtist, int $$changed, Composer $composer, int $force
   ) {
      CreditLine_FNF3uiM/* $VF was: CreditLine-FNF3uiM */(
         $segments, $style, $color, $onOpenArtist, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit ExplicitBadge_ek8zF_U$lambda$0(long $color, int $$changed, Composer $composer, int $force) {
      ExplicitBadge_ek8zF_U/* $VF was: ExplicitBadge-ek8zF_U */($color, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit bleedHorizontally_3ABfNKs$lambda$0$0(Placeable $placeable, int $width, PlacementScope $this$layout) {
      Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
      PlacementScope.place$default($this$layout, $placeable, -($placeable.getWidth() - $width) / 2, 0, 0.0F, 4, null);
      return Unit.INSTANCE;
   }

   private static final MeasureResult bleedHorizontally_3ABfNKs$lambda$0(
      float $gutter, MeasureScope $this$layout, Measurable measurable, Constraints constraints
   ) {
      Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
      Intrinsics.checkNotNullParameter(measurable, "measurable");
      int extra = $this$layout.roundToPx_0680j_4/* $VF was: roundToPx-0680j_4 */($gutter) * 2;
      long widened = Constraints.getHasBoundedWidth_impl/* $VF was: getHasBoundedWidth-impl */(constraints.unbox_impl/* $VF was: unbox-impl */())
         ? Constraints.copy_Zbe2FdA$default/* $VF was: copy-Zbe2FdA$default */(
            constraints.unbox_impl/* $VF was: unbox-impl */(),
            Constraints.getMinWidth_impl/* $VF was: getMinWidth-impl */(constraints.unbox_impl/* $VF was: unbox-impl */()) + extra,
            Constraints.getMaxWidth_impl/* $VF was: getMaxWidth-impl */(constraints.unbox_impl/* $VF was: unbox-impl */()) + extra,
            0,
            0,
            12,
            null
         )
         : constraints.unbox_impl/* $VF was: unbox-impl */();
      Placeable placeable = measurable.measure_BRTryo0/* $VF was: measure-BRTryo0 */(widened);
      int width = RangesKt.coerceAtLeast(placeable.getWidth() - extra, 0);
      return MeasureScope.layout$default($this$layout, width, placeable.getHeight(), null, PlayerControlsKt::bleedHorizontally_3ABfNKs$lambda$0$0, 4, null);
   }

   private static final Unit LosslessOrStats$lambda$0(
      boolean $isLoading,
      boolean $stillRacing,
      boolean $losslessRequested,
      AudioQuality $effectiveQuality,
      Snapshot $nerdStats,
      String $artworkUrl,
      Modifier $modifier,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      LosslessOrStats(
         $isLoading,
         $stillRacing,
         $losslessRequested,
         $effectiveQuality,
         $nerdStats,
         $artworkUrl,
         $modifier,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit LosslessLabel_1tP8Re8$lambda$2(
      String $text,
      boolean $animated,
      Modifier $modifier,
      ImageVector $icon,
      Painter $iconPainter,
      float $iconWidth,
      float $iconHeight,
      String $artworkUrl,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      LosslessLabel_1tP8Re8/* $VF was: LosslessLabel-1tP8Re8 */(
         $text,
         $animated,
         $modifier,
         $icon,
         $iconPainter,
         $iconWidth,
         $iconHeight,
         $artworkUrl,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit DolbyAtmosLabel$lambda$1$0(GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setCompositingStrategy_aDBOjCE/* $VF was: setCompositingStrategy-aDBOjCE */(
         CompositingStrategy.Companion.getOffscreen__NrFUSI/* $VF was: getOffscreen--NrFUSI */()
      );
      return Unit.INSTANCE;
   }

   private static final Unit DolbyAtmosLabel$lambda$2$0(State $progress, long $color, ContentDrawScope $this$drawWithContent) {
      Intrinsics.checkNotNullParameter($this$drawWithContent, "$this$drawWithContent");
      $this$drawWithContent.drawContent();
      long var5/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$drawWithContent.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      int var7/* $VF was: $i$f$getWidth-impl */ = 0;
      long value$iv$iv = var5/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
      int $i$f$unpackFloat1 = 0;
      int bits$iv$iv$iv = (int)(value$iv$iv >> 32);
      int $i$f$floatFromBits = 0;
      float width = Float.intBitsToFloat(bits$iv$iv$iv);
      float band = width * 0.6F;
      float center = -band + ((Number)$progress.getValue()).floatValue() * (width + 2 * band);
      DrawScope var10000 = $this$drawWithContent;
      androidx.compose.ui.graphics.Brush.Companion var10001 = Brush.Companion;
      Pair[] var18 = new Pair[]{
         TuplesKt.to(0.0F, Color.box_impl/* $VF was: box-impl */($color)),
         TuplesKt.to(0.5F, Color.box_impl/* $VF was: box-impl */(Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */())),
         TuplesKt.to(1.0F, Color.box_impl/* $VF was: box-impl */($color))
      };
      float var19 = center - band;
      float y$iv = 0.0F;
      int $i$f$Offset = 0;
      float var24 = var19;
      float val2$iv$iv = y$iv;
      $i$f$floatFromBits = 0;
      long v1$iv$iv = Float.floatToRawIntBits(var24);
      long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
      long var10003 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);
      float var20 = center + band;
      float y$ivx = 0.0F;
      $i$f$Offset = 0;
      float var25 = var20;
      float val2$iv$ivx = y$ivx;
      $i$f$floatFromBits = 0;
      v1$iv$iv = Float.floatToRawIntBits(var25);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivx);
      DrawScope.drawRect_AsUm42w$default/* $VF was: drawRect-AsUm42w$default */(
         var10000,
         androidx.compose.ui.graphics.Brush.Companion.linearGradient_mHitzGk$default/* $VF was: linearGradient-mHitzGk$default */(
            var10001, var18, var10003, Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L), 0, 8, null
         ),
         0L,
         0L,
         0.0F,
         null,
         null,
         BlendMode.Companion.getSrcIn_0nO6VwU/* $VF was: getSrcIn-0nO6VwU */(),
         62,
         null
      );
      return Unit.INSTANCE;
   }

   private static final Unit DolbyAtmosLabel$lambda$3(String $artworkUrl, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      DolbyAtmosLabel($artworkUrl, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit ShimmerText_yrwZFoE$lambda$0$0(GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setCompositingStrategy_aDBOjCE/* $VF was: setCompositingStrategy-aDBOjCE */(
         CompositingStrategy.Companion.getOffscreen__NrFUSI/* $VF was: getOffscreen--NrFUSI */()
      );
      return Unit.INSTANCE;
   }

   private static final Unit ShimmerText_yrwZFoE$lambda$1$0(State $progress, long $baseColor, long $color, ContentDrawScope $this$drawWithContent) {
      Intrinsics.checkNotNullParameter($this$drawWithContent, "$this$drawWithContent");
      $this$drawWithContent.drawContent();
      long var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$drawWithContent.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      int var9/* $VF was: $i$f$getWidth-impl */ = 0;
      long value$iv$iv = var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
      int $i$f$unpackFloat1 = 0;
      int bits$iv$iv$iv = (int)(value$iv$iv >> 32);
      int $i$f$floatFromBits = 0;
      float width = Float.intBitsToFloat(bits$iv$iv$iv);
      float band = width * 0.6F;
      float center = -band + ((Number)$progress.getValue()).floatValue() * (width + 2 * band);
      DrawScope var10000 = $this$drawWithContent;
      androidx.compose.ui.graphics.Brush.Companion var10001 = Brush.Companion;
      Pair[] var20 = new Pair[]{
         TuplesKt.to(0.0F, Color.box_impl/* $VF was: box-impl */($baseColor)),
         TuplesKt.to(0.5F, Color.box_impl/* $VF was: box-impl */($color)),
         TuplesKt.to(1.0F, Color.box_impl/* $VF was: box-impl */($baseColor))
      };
      float var21 = center - band;
      float y$iv = 0.0F;
      int $i$f$Offset = 0;
      float var26 = var21;
      float val2$iv$iv = y$iv;
      $i$f$floatFromBits = 0;
      long v1$iv$iv = Float.floatToRawIntBits(var26);
      long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
      long var10003 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);
      float var22 = center + band;
      float y$ivx = 0.0F;
      $i$f$Offset = 0;
      float var27 = var22;
      float val2$iv$ivx = y$ivx;
      $i$f$floatFromBits = 0;
      v1$iv$iv = Float.floatToRawIntBits(var27);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivx);
      DrawScope.drawRect_AsUm42w$default/* $VF was: drawRect-AsUm42w$default */(
         var10000,
         androidx.compose.ui.graphics.Brush.Companion.linearGradient_mHitzGk$default/* $VF was: linearGradient-mHitzGk$default */(
            var10001, var20, var10003, Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L), 0, 8, null
         ),
         0L,
         0L,
         0.0F,
         null,
         null,
         BlendMode.Companion.getSrcIn_0nO6VwU/* $VF was: getSrcIn-0nO6VwU */(),
         62,
         null
      );
      return Unit.INSTANCE;
   }

   private static final Unit ShimmerText_yrwZFoE$lambda$2(
      String $text, Modifier $modifier, TextStyle $style, float $baseAlpha, long $color, int $$changed, int $$default, Composer $composer, int $force
   ) {
      ShimmerText_yrwZFoE/* $VF was: ShimmerText-yrwZFoE */(
         $text, $modifier, $style, $baseAlpha, $color, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   static {
      int $this$dp$iv = 32;
      int $i$f$getDp = 0;
      VOLUME_ROW_HEIGHT = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 53;
      $i$f$getDp = 0;
      PLAYER_SKIP_ICON_SIZE = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 53;
      $i$f$getDp = 0;
      PLAYER_SKIP_TOUCH_SIZE = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 44;
      $i$f$getDp = 0;
      BOTTOM_ACTION_SIZE = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 64;
      $i$f$getDp = 0;
      PILL_SEGMENT_WIDTH = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 52;
      $i$f$getDp = 0;
      PILL_SEGMENT_WIDTH_TRIPLE = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 23;
      $i$f$getDp = 0;
      PILL_HEADPHONES_SIZE = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 22;
      $i$f$getDp = 0;
      PILL_PARTY_SIZE = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 24;
      $i$f$getDp = 0;
      PILL_ICON_SIZE = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 6;
      $i$f$getDp = 0;
      LinkPressShape = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
         Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
      );
      $this$dp$iv = 48;
      $i$f$getDp = 0;
      MARQUEE_GAP = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
   }
}
