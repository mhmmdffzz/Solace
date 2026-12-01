package com.music.bitchord.ui.player;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.DragInteraction.Start;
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
import androidx.compose.foundation.layout.Arrangement.Horizontal;
import androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons.Rounded;
import androidx.compose.material.icons.rounded.LanguageKt;
import androidx.compose.material.icons.rounded.TranslateKt;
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
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.Snapshot.Companion;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.Alignment.Vertical;
import androidx.compose.ui.draw.BlurKt;
import androidx.compose.ui.draw.BlurredEdgeTreatment;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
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
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.music.bitchord.data.lyrics.CharGrowth;
import com.music.bitchord.data.lyrics.GrowingWord;
import com.music.bitchord.data.lyrics.LyricAlignment;
import com.music.bitchord.data.lyrics.LyricLine;
import com.music.bitchord.data.lyrics.LyricWord;
import com.music.bitchord.data.lyrics.LyricsSource;
import com.music.bitchord.data.lyrics.TranslationLanguagesKt;
import com.music.bitchord.playback.PlaybackPosition;
import com.music.bitchord.sharedui.resources.Array0_commonMainKt;
import com.music.bitchord.sharedui.resources.Res;
import com.music.bitchord.sharedui.resources.String0_commonMainKt;
import com.music.bitchord.sharedui.resources.String1_commonMainKt;
import com.music.bitchord.ui.ForegroundStateKt;
import com.music.bitchord.ui.haptics.Haptic;
import com.music.bitchord.ui.haptics.Haptics;
import com.music.bitchord.ui.haptics.Haptics_jvmKt;
import com.music.bitchord.ui.icons.BitChordIcons;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.Intrinsics.Kotlin;
import kotlin.math.MathKt;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.compose.resources.StringArrayResourcesKt;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000°\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u0014\n\u0002\b$\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\"\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020,2\u0006\u00104\u001a\u00020\u0006H\u0002\u001a\u0015\u0010;\u001a\u00020\n2\u0006\u0010<\u001a\u00020\u0013H\u0002¢\u0006\u0002\u0010=\u001a\u0010\u0010n\u001a\u00020\u00062\u0006\u0010o\u001a\u00020\u0006H\u0002\u001a\u001e\u0010p\u001a\u00020\u00182\f\u0010q\u001a\b\u0012\u0004\u0012\u00020r0Q2\u0006\u0010s\u001a\u00020\u0018H\u0002\u001a3\u0010y\u001a\u00020z2\u0006\u0010{\u001a\u00020|2\u0010\b\u0002\u0010}\u001a\n\u0012\u0004\u0012\u00020z\u0018\u00010~2\t\b\u0002\u0010\u007f\u001a\u00030\u0080\u0001H\u0001¢\u0006\u0003\u0010\u0081\u0001\u001a\u001a\u0010\u0082\u0001\u001a\u00020\u00182\u0006\u0010s\u001a\u00020\u00182\u0007\u0010\u0083\u0001\u001a\u00020\u0013H\u0000\u001a\u001b\u0010\u0084\u0001\u001a\u00020\u00182\u0007\u0010\u0085\u0001\u001a\u00020\u00182\u0007\u0010\u0083\u0001\u001a\u00020\u0013H\u0000\u001ae\u0010\u0086\u0001\u001a\u00020z2\f\u0010q\u001a\b\u0012\u0004\u0012\u00020r0Q2\u0007\u0010\u0087\u0001\u001a\u00020|2\b\u0010\u0088\u0001\u001a\u00030\u0089\u00012\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u008c\u0001\u001a\u00020\u00182\b\u0010\u008d\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u008e\u0001\u001a\u00020|2\r\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020z0~H\u0001¢\u0006\u0003\u0010\u0090\u0001\u001a\u001a\u0010\u0091\u0001\u001a\u00030\u0089\u00012\b\u0010\u0092\u0001\u001a\u00030\u0093\u0001H\u0001¢\u0006\u0003\u0010\u0094\u0001\u001a\u0013\u0010\u0095\u0001\u001a\u00030\u0096\u00012\u0007\u0010\u0097\u0001\u001a\u00020\u0018H\u0002\u001a.\u0010\u0098\u0001\u001a\u00030\u0099\u00012\b\u0010\u0087\u0001\u001a\u00030\u009a\u00012\b\u0010\u0088\u0001\u001a\u00030\u0089\u00012\b\u0010\u008a\u0001\u001a\u00030\u008b\u0001H\u0003¢\u0006\u0003\u0010\u009b\u0001\u001a³\u0001\u0010\u009d\u0001\u001a\u00020z2\u0007\u0010\u009e\u0001\u001a\u00020r2\b\u0010\u009f\u0001\u001a\u00030\u0099\u00012\b\u0010 \u0001\u001a\u00030¡\u00012\u0007\u0010¢\u0001\u001a\u00020\u00062\t\b\u0002\u0010\u007f\u001a\u00030\u0080\u00012\t\b\u0002\u0010£\u0001\u001a\u00020\u00132\n\b\u0002\u0010¤\u0001\u001a\u00030¥\u00012\t\b\u0002\u0010¦\u0001\u001a\u00020\u00062\t\b\u0002\u0010§\u0001\u001a\u00020\n2\t\b\u0002\u0010¨\u0001\u001a\u00020\n2\n\b\u0002\u0010©\u0001\u001a\u00030\u008b\u00012\n\b\u0002\u0010ª\u0001\u001a\u00030\u008b\u00012\n\b\u0002\u0010«\u0001\u001a\u00030\u008b\u00012\u0012\b\u0002\u0010¬\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00ad\u0001H\u0003¢\u0006\u0006\b®\u0001\u0010¯\u0001\u001aE\u0010°\u0001\u001a\u00020z*\u00030±\u00012\b\u0010²\u0001\u001a\u00030³\u00012\u0007\u0010\u009e\u0001\u001a\u00020r2\u0006\u0010s\u001a\u00020\u00182\u0007\u0010´\u0001\u001a\u00020\u00062\u0007\u0010µ\u0001\u001a\u00020\u00062\b\u0010¶\u0001\u001a\u00030·\u0001H\u0002\u001aE\u0010¸\u0001\u001a\u00020z*\u00030±\u00012\b\u0010²\u0001\u001a\u00030³\u00012\u0007\u0010\u009e\u0001\u001a\u00020r2\u0006\u0010s\u001a\u00020\u00182\u0007\u0010´\u0001\u001a\u00020\u00062\u0007\u0010µ\u0001\u001a\u00020\u00062\b\u0010¶\u0001\u001a\u00030·\u0001H\u0002\u001a\u0085\u0001\u0010¹\u0001\u001a\u00020z*\u00030±\u00012\b\u0010²\u0001\u001a\u00030³\u00012\b\u0010º\u0001\u001a\u00030»\u00012\u0007\u0010\u009e\u0001\u001a\u00020r2\u0006\u0010s\u001a\u00020\u00182\u0007\u0010¼\u0001\u001a\u00020\u00132\u0007\u0010½\u0001\u001a\u00020\u00132\u0007\u0010¾\u0001\u001a\u00020\u00132\u0007\u0010¿\u0001\u001a\u00020\u00062\u0007\u0010À\u0001\u001a\u00020\u00062\u0007\u0010´\u0001\u001a\u00020\u00062\u0007\u0010µ\u0001\u001a\u00020\u00062\u0007\u0010Á\u0001\u001a\u00020\u00062\b\u0010¶\u0001\u001a\u00030·\u0001H\u0002\u001a)\u0010Â\u0001\u001a\u00020\u0006*\u00030³\u00012\u0007\u0010Ã\u0001\u001a\u00020\u00132\u0007\u0010¼\u0001\u001a\u00020\u00132\u0007\u0010´\u0001\u001a\u00020\u0006H\u0002\u001a;\u0010Ä\u0001\u001a\u00020z*\u00030±\u00012\u0007\u0010Å\u0001\u001a\u00020\u00062\u0007\u0010¿\u0001\u001a\u00020\u00062\u0007\u0010Æ\u0001\u001a\u00020\u00062\u0007\u0010À\u0001\u001a\u00020\u00062\u0007\u0010Ç\u0001\u001a\u00020\u0006H\u0002\u001a5\u0010È\u0001\u001a\u00020\u00062\b\u0010²\u0001\u001a\u00030³\u00012\u0007\u0010É\u0001\u001a\u00020\u00062\u0007\u0010¼\u0001\u001a\u00020\u00132\u000e\u0010Ê\u0001\u001a\t\u0012\u0005\u0012\u00030Ë\u00010QH\u0002\u001a;\u0010Ì\u0001\u001a\u00020z*\u00030±\u00012\b\u0010²\u0001\u001a\u00030³\u00012\u0007\u0010Í\u0001\u001a\u00020\u00062\u000e\u0010Ê\u0001\u001a\t\u0012\u0005\u0012\u00030Ë\u00010Q2\b\u0010©\u0001\u001a\u00030\u008b\u0001H\u0002\u001a<\u0010Î\u0001\u001a\u00020z2\b\u0010Ï\u0001\u001a\u00030Ð\u00012\b\u0010Ñ\u0001\u001a\u00030\u008b\u00012\b\u0010Ò\u0001\u001a\u00030\u008b\u00012\r\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020z0~H\u0001¢\u0006\u0003\u0010Ó\u0001\u001a<\u0010Ô\u0001\u001a\u00020z2\b\u0010Ï\u0001\u001a\u00030Ð\u00012\b\u0010Õ\u0001\u001a\u00030\u008b\u00012\b\u0010Ò\u0001\u001a\u00030\u008b\u00012\r\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020z0~H\u0001¢\u0006\u0003\u0010Ó\u0001\u001aR\u0010Ö\u0001\u001a\u00020z2\u0007\u0010×\u0001\u001a\u00020\u00132\b\u0010Ø\u0001\u001a\u00030\u008b\u00012\t\b\u0002\u0010\u007f\u001a\u00030\u0080\u00012#\u0010Ù\u0001\u001a\u001e\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00ad\u0001\u0012\u0004\u0012\u00020z0Ú\u0001¢\u0006\u0003\bÛ\u0001H\u0001¢\u0006\u0003\u0010Ü\u0001\u001a?\u0010Ý\u0001\u001a\u00030\u0080\u0001*\u00030\u0080\u00012\n\u0010²\u0001\u001a\u0005\u0018\u00010³\u00012\u0010\u0010Þ\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00ad\u00012\u0007\u0010ß\u0001\u001a\u00020\nH\u0002¢\u0006\u0006\bà\u0001\u0010á\u0001\u001a\u001a\u0010â\u0001\u001a\u00020z2\t\b\u0002\u0010\u007f\u001a\u00030\u0080\u0001H\u0003¢\u0006\u0003\u0010ã\u0001\u001a:\u0010ä\u0001\u001a\u00030å\u00012\n\b\u0002\u0010Ò\u0001\u001a\u00030\u008b\u00012\r\u0010æ\u0001\u001a\b\u0012\u0004\u0012\u00020z0~2\r\u0010ç\u0001\u001a\b\u0012\u0004\u0012\u00020z0~H\u0001¢\u0006\u0003\u0010è\u0001\u001aä\u0002\u0010é\u0001\u001a\u00020z2\f\u0010q\u001a\b\u0012\u0004\u0012\u00020r0Q2\u0011\b\u0002\u0010ê\u0001\u001a\n\u0012\u0004\u0012\u00020r\u0018\u00010Q2\u0007\u0010\u0087\u0001\u001a\u00020|2\b\u0010\u0088\u0001\u001a\u00030\u0089\u00012\b\u0010ë\u0001\u001a\u00030\u008b\u00012\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\n\b\u0002\u0010ì\u0001\u001a\u00030\u008b\u00012\u0014\u0010í\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020z0Ú\u00012\u0018\b\u0002\u0010î\u0001\u001a\u0011\u0012\u0004\u0012\u00020|\u0012\u0004\u0012\u00020z\u0018\u00010Ú\u00012\b\u0010ï\u0001\u001a\u00030\u008b\u00012\r\u0010ð\u0001\u001a\b\u0012\u0004\u0012\u00020z0~2\r\u0010ñ\u0001\u001a\b\u0012\u0004\u0012\u00020z0~2\u0012\b\u0002\u0010¬\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00ad\u00012\u0017\b\u0002\u0010ò\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u008b\u0001\u0012\u0004\u0012\u00020z0Ú\u00012\n\b\u0002\u0010ó\u0001\u001a\u00030\u008b\u00012\n\b\u0002\u0010ô\u0001\u001a\u00030\u008b\u00012\u0010\b\u0002\u0010õ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130ö\u00012\u0016\b\u0002\u0010÷\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020z0Ú\u00012\u0016\b\u0002\u0010ø\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020z0Ú\u00012\t\b\u0002\u0010ù\u0001\u001a\u00020\u00062\n\b\u0002\u0010ú\u0001\u001a\u00030\u008b\u00012\t\b\u0002\u0010\u007f\u001a\u00030\u0080\u0001H\u0001¢\u0006\u0003\u0010û\u0001\u001a\u009e\u0001\u0010ü\u0001\u001a\u00020z2\u0007\u0010\u009e\u0001\u001a\u00020r2\b\u0010\u009f\u0001\u001a\u00030\u0099\u00012\b\u0010 \u0001\u001a\u00030¡\u00012\b\u0010ý\u0001\u001a\u00030\u008b\u00012\b\u0010þ\u0001\u001a\u00030\u008b\u00012\b\u0010ÿ\u0001\u001a\u00030\u008b\u00012\b\u0010\u0080\u0002\u001a\u00030\u008b\u00012\u0007\u0010¦\u0001\u001a\u00020\u00062\u0007\u0010ß\u0001\u001a\u00020\n2\b\u0010«\u0001\u001a\u00030\u008b\u00012\u0012\b\u0002\u0010¬\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00ad\u00012\n\b\u0002\u0010ª\u0001\u001a\u00030\u008b\u00012\t\b\u0002\u0010\u007f\u001a\u00030\u0080\u0001H\u0003¢\u0006\u0006\b\u0081\u0002\u0010\u0082\u0002\u001a*\u0010\u0083\u0002\u001a\u00030\u0084\u00022\u000f\u0010\u0085\u0002\u001a\n\u0012\u0004\u0012\u00020r\u0018\u00010Q2\u0007\u0010\u0087\u0001\u001a\u00020|H\u0003¢\u0006\u0003\u0010\u0086\u0002\u001a\u001f\u0010\u0087\u0002\u001a\u00030\u0080\u0001*\u00030\u0080\u00012\u000e\u0010Þ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u00ad\u0001H\u0002\u001a)\u0010\u0088\u0002\u001a\u00030\u0080\u0001*\u00030\u0080\u00012\u000e\u0010Þ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u00ad\u00012\b\u0010«\u0001\u001a\u00030\u008b\u0001H\u0002\u001a\u0017\u0010\u0089\u0002\u001a\u00030\u008b\u0001*\u00020|2\u0007\u0010\u008a\u0002\u001a\u00020|H\u0002\u001a\r\u0010\u008b\u0002\u001a\u00020r*\u00020rH\u0002\u001a\r\u0010\u008c\u0002\u001a\u00020|*\u00020|H\u0002\u001a^\u0010\u008d\u0002\u001a\u00020z2\f\u0010q\u001a\b\u0012\u0004\u0012\u00020r0Q2\b\u0010\u0087\u0001\u001a\u00030\u009a\u00012\b\u0010\u0088\u0001\u001a\u00030\u0089\u00012\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u008c\u0001\u001a\u00020\u00182\r\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020z0~2\t\b\u0002\u0010\u007f\u001a\u00030\u0080\u0001H\u0003¢\u0006\u0003\u0010\u008e\u0002\u001a$\u0010\u008f\u0002\u001a\u00020z2\b\u0010\u0087\u0001\u001a\u00030\u009a\u00012\t\b\u0002\u0010\u007f\u001a\u00030\u0080\u0001H\u0003¢\u0006\u0003\u0010\u0090\u0002\u001a#\u0010\u0091\u0002\u001a\u00020z2\u0007\u0010\u0092\u0002\u001a\u00020|2\t\b\u0002\u0010\u007f\u001a\u00030\u0080\u0001H\u0003¢\u0006\u0003\u0010\u0093\u0002\u001aS\u0010\u0094\u0002\u001a\u00030\u0095\u00022\u0007\u0010\u0096\u0002\u001a\u00020|2\u000f\u0010\u0097\u0002\u001a\n\u0012\u0004\u0012\u00020r\u0018\u00010Q2\n\u0010\u0098\u0002\u001a\u0005\u0018\u00010\u0099\u00022\b\u0010\u008d\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u008e\u0001\u001a\u00020|2\b\u0010\u009a\u0002\u001a\u00030\u009b\u0002H\u0001¢\u0006\u0003\u0010\u009c\u0002\"\u0019\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b\"\u0010\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b\"\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f\"\u0010\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f\"\u000e\u0010\u0011\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u001a\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b\"\u000e\u0010\u001b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u001d\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f\"\u0010\u0010\u001e\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f\"\u0010\u0010\u001f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f\"\u0010\u0010 \u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f\"\u000e\u0010!\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\"\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b\"\u000e\u0010#\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010$\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010%\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b\"\u0010\u0010&\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b\"\u000e\u0010'\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010(\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b\"\u0010\u0010)\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b\"\u0010\u0010*\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b\"\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010-\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010.\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010/\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00100\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00101\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00105\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u00106\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f\"\u0010\u00107\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f\"\u0010\u00108\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b\"\u000e\u00109\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010:\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010>\u001a\u00020\nX\u0080\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b?\u0010@\"\u0016\u0010A\u001a\u00020\nX\u0080\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\bB\u0010@\"\u0010\u0010C\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b\"\u0016\u0010D\u001a\u00020\nX\u0080\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\bE\u0010@\"\u000e\u0010F\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010G\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010H\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010I\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010J\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f\"\u0010\u0010K\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f\"\u0010\u0010L\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f\"\u0010\u0010M\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f\"\u0010\u0010N\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f\"\u0010\u0010O\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f\"\u0014\u0010P\u001a\b\u0012\u0004\u0012\u00020,0QX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010R\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b\"\u0010\u0010S\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b\"\u0010\u0010T\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b\"\u000e\u0010U\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010V\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010W\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010X\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010Y\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010Z\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010[\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\\\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b\"\u0010\u0010]\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b\"\u000e\u0010^\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010_\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010`\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010a\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010b\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010c\u001a\u00020dX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010e\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010g\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010h\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010i\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010j\u001a\u00020dX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010k\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010l\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010m\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b\"\u000e\u0010u\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010v\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010w\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010x\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000f\u0010\u009c\u0001\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u009d\u0002²\u0006\f\u0010\u009e\u0002\u001a\u00030\u008b\u0001X\u008a\u0084\u0002²\u0006\u000e\u0010²\u0001\u001a\u0005\u0018\u00010³\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010\u009f\u0002\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\u000b\u0010\u009f\u0002\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\u000b\u0010 \u0002\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\u0011\u0010¡\u0002\u001a\b\u0012\u0004\u0012\u00020z0~X\u008a\u0084\u0002²\u0006\u0011\u0010¢\u0002\u001a\b\u0012\u0004\u0012\u00020z0~X\u008a\u0084\u0002²\u0006\u0011\u0010£\u0002\u001a\b\u0012\u0004\u0012\u00020\u00130QX\u008a\u0084\u0002²\u0006\u000b\u0010¤\u0002\u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\u000b\u0010¥\u0002\u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\f\u0010¦\u0002\u001a\u00030\u008b\u0001X\u008a\u008e\u0002²\u0006\f\u0010§\u0002\u001a\u00030\u008b\u0001X\u008a\u008e\u0002²\u0006\f\u0010¨\u0002\u001a\u00030\u008b\u0001X\u008a\u0084\u0002²\u0006\f\u0010©\u0002\u001a\u00030\u008b\u0001X\u008a\u0084\u0002²\u0006\f\u0010ª\u0002\u001a\u00030\u008b\u0001X\u008a\u0084\u0002²\u0006\f\u0010«\u0002\u001a\u00030\u008b\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010¬\u0002\u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\f\u0010\u00ad\u0002\u001a\u00030\u008b\u0001X\u008a\u0084\u0002²\u0006\f\u0010®\u0002\u001a\u00030¯\u0002X\u008a\u008e\u0002²\u0006\f\u0010°\u0002\u001a\u00030\u008b\u0001X\u008a\u008e\u0002²\u0006\f\u0010±\u0002\u001a\u00030\u008b\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010²\u0002\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\u000b\u0010³\u0002\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\u000b\u0010´\u0002\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\f\u0010µ\u0002\u001a\u00030\u008b\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010¶\u0002\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\u000b\u0010·\u0002\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\f\u0010¸\u0002\u001a\u00030\u008b\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010¹\u0002\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\u000b\u0010¹\u0002\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\u000b\u0010º\u0002\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\u000e\u0010²\u0001\u001a\u0005\u0018\u00010³\u0001X\u008a\u008e\u0002²\u0006\f\u0010ª\u0002\u001a\u00030\u008b\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010»\u0002\u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\f\u0010ª\u0002\u001a\u00030\u008b\u0001X\u008a\u0084\u0002²\u0006\f\u0010¼\u0002\u001a\u00030\u008b\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010½\u0002\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\f\u0010¾\u0002\u001a\u00030\u008b\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010¿\u0002\u001a\u00020|X\u008a\u0084\u0002²\u0006\f\u0010À\u0002\u001a\u00030Ð\u0001X\u008a\u008e\u0002²\u0006\f\u0010Á\u0002\u001a\u00030Ð\u0001X\u008a\u008e\u0002²\u0006\f\u0010Â\u0002\u001a\u00030Ã\u0002X\u008a\u008e\u0002²\u0006\u000b\u0010Ä\u0002\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\u000e\u0010Å\u0002\u001a\u0005\u0018\u00010Æ\u0002X\u008a\u008e\u0002²\u0006\u000e\u0010Ç\u0002\u001a\u0005\u0018\u00010Æ\u0002X\u008a\u008e\u0002",
   d2 = {
         "LocalLyricsFontFamily",
         "Landroidx/compose/runtime/ProvidableCompositionLocal;",
         "Landroidx/compose/ui/text/font/FontFamily;",
         "getLocalLyricsFontFamily",
         "()Landroidx/compose/runtime/ProvidableCompositionLocal;",
         "UNSUNG_ALPHA",
         "",
         "UNSUNG_ALPHA_STRIP",
         "GLOW_ALPHA",
         "GLOW_RADIUS",
         "Landroidx/compose/ui/unit/Dp;",
         "F",
         "GLOW_ROOM",
         "BACKING_FONT_SIZE",
         "Landroidx/compose/ui/unit/TextUnit;",
         "J",
         "BACKING_LINE_HEIGHT",
         "BACKING_ALPHA",
         "BACKING_OPEN_MS",
         "",
         "PHASE_BEFORE",
         "PHASE_MOVING",
         "PHASE_AFTER",
         "BACKING_LEAD_MS",
         "",
         "BACKING_CLOSE_MS",
         "BACKING_RISE",
         "BACKING_REST_SCALE",
         "BACKING_FADE_LEAD",
         "SUB_LYRIC_FONT_SIZE",
         "SUB_LYRIC_LINE_HEIGHT",
         "SUB_BACKING_FONT_SIZE",
         "SUB_BACKING_LINE_HEIGHT",
         "SUB_LYRIC_ALPHA",
         "SUB_LYRIC_TUCK",
         "SUB_LYRIC_OPEN_MS",
         "SUB_LYRIC_CLOSE_MS",
         "WIPE_FEATHER",
         "WORD_RISE",
         "GROW_HEADROOM",
         "DUET_LANE",
         "GAP_ROW_HEIGHT",
         "GAP_ROW_SPACING",
         "LINE_FALLOFF_ALPHA",
         "",
         "LINE_SUNG_ALPHA",
         "LYRIC_BLUR_PX_PER_LINE",
         "LYRIC_BLUR_MAX_PX",
         "LYRIC_BLUR_MS",
         "SCROLL_GLIDE_MS",
         "falloffAlpha",
         "values",
         "x",
         "LINE_CENTRE_RAISE",
         "APPLE_LYRIC_FONT_SIZE",
         "APPLE_LYRIC_LINE_HEIGHT",
         "APPLE_LYRIC_GAP",
         "APPLE_LYRIC_ROWS",
         "APPLE_LYRIC_LINES",
         "appleLyricPitch",
         "rows",
         "(I)F",
         "APPLE_LYRIC_HALO",
         "getAPPLE_LYRIC_HALO",
         "()F",
         "APPLE_LYRIC_WINDOW",
         "getAPPLE_LYRIC_WINDOW",
         "APPLE_LYRIC_SUNG_DROP",
         "APPLE_LYRIC_SUNG_INSET",
         "getAPPLE_LYRIC_SUNG_INSET",
         "APPLE_LYRIC_BLUR_PX_PER_LINE",
         "APPLE_LYRIC_BLUR_MAX_PX",
         "APPLE_LYRIC_FALLOFF_ALPHA",
         "APPLE_LINE_FADE_MS",
         "APPLE_SUB_LYRIC_FONT_SIZE",
         "APPLE_SUB_LYRIC_LINE_HEIGHT",
         "APPLE_BACKING_FONT_SIZE",
         "APPLE_BACKING_LINE_HEIGHT",
         "APPLE_SUB_BACKING_FONT_SIZE",
         "APPLE_SUB_BACKING_LINE_HEIGHT",
         "SKELETON_BLOCKS",
         "",
         "SKELETON_BAR",
         "SKELETON_LEADING",
         "SKELETON_BLOCK_GAP",
         "SKELETON_PERIOD_MS",
         "BROWSING_ALPHA",
         "BROWSE_RESUME_IDLE_MS",
         "INACTIVE_SCALE",
         "ACTIVE_SCALE",
         "PRESSED_SCALE",
         "GAP_DOTS",
         "GAP_DOT_SIZE",
         "GAP_DOT_GAP",
         "GAP_DOT_REST",
         "GAP_REST_SCALE",
         "GAP_BREATH",
         "GAP_PUFF",
         "GAP_ENTER_MS",
         "GAP_ENTER_EASING",
         "Landroidx/compose/animation/core/CubicBezierEasing;",
         "GAP_EXIT_MS",
         "GAP_SPLIT",
         "GAP_COLLAPSE_MS",
         "SCROLL_LEAD_MIN_MS",
         "SCROLL_LEAD_MAX_MS",
         "LYRIC_EASING",
         "STAGGER_STEPS",
         "STAGGER_STEP_MS",
         "LINE_SPRING_MS",
         "lineSpringRemaining",
         "ms",
         "scrollLead",
         "lines",
         "Lcom/music/bitchord/data/lyrics/LyricLine;",
         "positionMs",
         "CONTROLS_SCROLL_SLOP",
         "LYRICS_UNAVAILABLE_HOLD_MS",
         "LYRICS_UNAVAILABLE_FADE_MS",
         "TRANSLATION_MOTION_MS",
         "PARTICLES_PER_VOICE",
         "LyricsStatusWithChange",
         "",
         "status",
         "",
         "onStatusClick",
         "Lkotlin/Function0;",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "adjustedLyricsPosition",
         "offsetMs",
         "adjustedLyricsSeekTarget",
         "lineTimeMs",
         "CurrentLyricStrip",
         "trackKey",
         "playhead",
         "Lcom/music/bitchord/ui/player/LyricPlayhead;",
         "isPlaying",
         "",
         "durationMs",
         "lyricsUnavailable",
         "loadingText",
         "onClick",
         "(Ljava/util/List;Ljava/lang/String;Lcom/music/bitchord/ui/player/LyricPlayhead;ZJZLjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "rememberLyricPlayhead",
         "position",
         "Lcom/music/bitchord/playback/PlaybackPosition;",
         "(Lcom/music/bitchord/playback/PlaybackPosition;Landroidx/compose/runtime/Composer;I)Lcom/music/bitchord/ui/player/LyricPlayhead;",
         "nanosToMs",
         "",
         "nanos",
         "rememberLyricClock",
         "Landroidx/compose/runtime/MutableLongState;",
         "",
         "(Ljava/lang/Object;Lcom/music/bitchord/ui/player/LyricPlayhead;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/MutableLongState;",
         "SAME_CLOCK_NANOS",
         "SweptLyricLine",
         "line",
         "clock",
         "style",
         "Landroidx/compose/ui/text/TextStyle;",
         "dimAlpha",
         "maxLines",
         "overflow",
         "Landroidx/compose/ui/text/style/TextOverflow;",
         "glowAlpha",
         "glowRadius",
         "glowRoom",
         "feather",
         "rise",
         "alignEnd",
         "translationProgress",
         "Landroidx/compose/runtime/State;",
         "SweptLyricLine-ZQT0XOw",
         "(Lcom/music/bitchord/data/lyrics/LyricLine;Landroidx/compose/runtime/MutableLongState;Landroidx/compose/ui/text/TextStyle;FLandroidx/compose/ui/Modifier;IIFFFZZZLandroidx/compose/runtime/State;Landroidx/compose/runtime/Composer;III)V",
         "glowGrown",
         "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;",
         "layout",
         "Landroidx/compose/ui/text/TextLayoutResult;",
         "inset",
         "peak",
         "growth",
         "Lcom/music/bitchord/data/lyrics/CharGrowth;",
         "riseWith",
         "growEach",
         "word",
         "Lcom/music/bitchord/data/lyrics/GrowingWord;",
         "visualLine",
         "start",
         "end",
         "top",
         "bottom",
         "em",
         "xOn",
         "offset",
         "sliceRisen",
         "from",
         "to",
         "dy",
         "horizontalAt",
         "chars",
         "spans",
         "Lkotlin/ranges/IntRange;",
         "sweepTo",
         "revealedChars",
         "TranslationToggleButton",
         "state",
         "Lcom/music/bitchord/ui/player/LyricsTranslationUiState;",
         "showingTranslation",
         "enabled",
         "(Lcom/music/bitchord/ui/player/LyricsTranslationUiState;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "RomanizationToggleButton",
         "showingRomanization",
         "LyricsTranslationMotion",
         "trigger",
         "reduceMotion",
         "content",
         "Lkotlin/Function1;",
         "Landroidx/compose/runtime/Composable;",
         "(IZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V",
         "lyricParticles",
         "progress",
         "room",
         "lyricParticles-eqLRuRQ",
         "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/runtime/State;F)Landroidx/compose/ui/Modifier;",
         "LyricsSkeleton",
         "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "rememberPlayerControlsOnScroll",
         "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;",
         "onReveal",
         "onHide",
         "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;",
         "LyricsPanel",
         "subLines",
         "looking",
         "active",
         "onSeekToLine",
         "onLineMeaning",
         "controlsOpen",
         "onRevealControls",
         "onHideControls",
         "onScrollingChange",
         "canPick",
         "picking",
         "picked",
         "",
         "onPickLine",
         "onTogglePick",
         "centreRaise",
         "windowed",
         "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/music/bitchord/ui/player/LyricPlayhead;ZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/State;Lkotlin/jvm/functions/Function1;ZZLjava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;IIII)V",
         "PanelVoice",
         "isActive",
         "sung",
         "synced",
         "browsing",
         "PanelVoice-TCVpFMg",
         "(Lcom/music/bitchord/data/lyrics/LyricLine;Landroidx/compose/runtime/MutableLongState;Landroidx/compose/ui/text/TextStyle;ZZZZFFZLandroidx/compose/runtime/State;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;III)V",
         "rememberSubLyricsReveal",
         "Lcom/music/bitchord/ui/player/SubLyricsReveal;",
         "target",
         "(Ljava/util/List;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Lcom/music/bitchord/ui/player/SubLyricsReveal;",
         "revealBelow",
         "revealBacking",
         "differsFrom",
         "original",
         "withoutBracketPunctuation",
         "stripParens",
         "CurrentLyricLine",
         "(Ljava/util/List;Ljava/lang/Object;Lcom/music/bitchord/ui/player/LyricPlayhead;ZJLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "LyricsUnavailableLine",
         "(Ljava/lang/Object;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "LyricsLoadingLine",
         "text",
         "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "rememberLyricsTranslation",
         "Lcom/music/bitchord/ui/player/LyricsTranslationUi;",
         "trackId",
         "lyrics",
         "lyricsSource",
         "Lcom/music/bitchord/data/lyrics/LyricsSource;",
         "haptics",
         "Lcom/music/bitchord/ui/haptics/Haptics;",
         "(Ljava/lang/String;Ljava/util/List;Lcom/music/bitchord/data/lyrics/LyricsSource;ZLjava/lang/String;Lcom/music/bitchord/ui/haptics/Haptics;Landroidx/compose/runtime/Composer;I)Lcom/music/bitchord/ui/player/LyricsTranslationUi;",
         "sharedUi",
         "background",
         "discAlpha",
         "consumedTrigger",
         "revealControls",
         "hideControls",
         "activeRows",
         "leadLine",
         "viewportHeight",
         "returningHome",
         "browsingByDrag",
         "reduceDynamicBlur",
         "lyricsBlur",
         "reduceAnimation",
         "lyricsClassic",
         "currentLine",
         "sungLineAtAnchor",
         "run",
         "Lcom/music/bitchord/ui/player/ScrollRun;",
         "placed",
         "hovered",
         "blurPx",
         "lineAlpha",
         "swell",
         "pressed",
         "scale",
         "glow",
         "due",
         "tail",
         "lit",
         "index",
         "visible",
         "alpha",
         "reduceTranslationMotion",
         "preferredTranslation",
         "translationState",
         "romanizationState",
         "lyricsDisplayMode",
         "Lcom/music/bitchord/ui/player/LyricsDisplayMode;",
         "translationTransition",
         "translationJob",
         "Lkotlinx/coroutines/Job;",
         "romanizationJob"
   }
)
@SourceDebugExtension(
   "SMAP\nPlayerLyrics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerLyrics.kt\ncom/music/bitchord/ui/player/PlayerLyricsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 11 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 13 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 14 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 15 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 16 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 17 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 18 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 19 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 20 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 21 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 22 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 23 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 24 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 25 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 26 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 27 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,3547:1\n132#2:3548\n122#2:3606\n122#2:3680\n122#2:3705\n122#2:3878\n122#2:3916\n127#2:3917\n122#2:3918\n122#2:3923\n122#2:3961\n127#2:3962\n122#2:3963\n122#2:4022\n122#2:4213\n122#2:4221\n122#2:4223\n122#2:4227\n122#2:4293\n122#2:4294\n122#2:4327\n122#2:4328\n122#2:4329\n122#2:4330\n122#2:4360\n122#2:4361\n122#2:4394\n122#2:4395\n122#2:4402\n122#2:4403\n122#2:4420\n122#2:4427\n122#2:4550\n122#2:4566\n132#2:4567\n132#2:4572\n122#2:4642\n122#2:4758\n122#2:4759\n122#2:4760\n122#2:4761\n122#2:4762\n122#2:4763\n122#2:4764\n122#2:4765\n122#2:4766\n122#2:4767\n122#2:4768\n122#2:4776\n122#2:4778\n122#2:4779\n122#2:4780\n122#2:4781\n122#2:4782\n122#2:4783\n68#3:3549\n49#3:3550\n49#3:4212\n66#3:4220\n52#3:4222\n66#3:4224\n52#3:4225\n52#3:4226\n68#3:4769\n49#3:4770\n68#3:4771\n49#3,4:4772\n49#3:4777\n391#4,7:3551\n296#4,2:3830\n1960#4,3:4051\n1960#4,3:4060\n1795#4,10:4270\n2068#4:4280\n2069#4:4282\n1805#4:4283\n1960#4,3:4287\n363#4,7:4344\n2068#4:4543\n2069#4:4555\n777#4:4556\n873#4,2:4557\n1739#4:4559\n1814#4,2:4560\n1816#4:4573\n2068#4:4607\n2069#4:4654\n296#4,2:4665\n391#4,7:4720\n99#5:3558\n96#5,9:3559\n106#5:3605\n99#5:4295\n96#5,9:4296\n106#5:4334\n99#5:4362\n96#5,9:4363\n106#5:4407\n81#6,6:3568\n88#6,6:3583\n96#6:3604\n81#6,6:3617\n88#6,6:3632\n96#6:3641\n81#6,6:3727\n88#6,6:3742\n96#6:3781\n81#6,6:3894\n88#6,6:3909\n96#6:3921\n81#6,6:3939\n88#6,6:3954\n96#6:3966\n81#6,6:3996\n88#6,6:4011\n96#6:4020\n81#6,6:4185\n88#6,6:4200\n96#6:4209\n81#6,6:4305\n88#6,6:4320\n96#6:4333\n81#6,6:4372\n88#6,6:4387\n96#6:4406\n81#6,6:4585\n88#6,6:4600\n81#6,6:4619\n88#6,6:4634\n96#6:4652\n96#6:4657\n391#7,9:3574\n400#7:3589\n401#7,2:3602\n391#7,9:3623\n400#7,3:3638\n391#7,9:3733\n400#7:3748\n401#7,2:3779\n391#7,9:3900\n400#7:3915\n401#7,2:3919\n391#7,9:3945\n400#7:3960\n401#7,2:3964\n391#7,9:4002\n400#7,3:4017\n391#7,9:4191\n400#7,3:4206\n391#7,9:4311\n400#7:4326\n401#7,2:4331\n391#7,9:4378\n400#7:4393\n401#7,2:4404\n391#7,9:4591\n400#7:4606\n391#7,9:4625\n400#7:4640\n401#7,2:4650\n401#7,2:4655\n1128#8,6:3590\n1128#8,6:3596\n1128#8,6:3643\n1128#8,3:3649\n1131#8,3:3659\n1128#8,6:3662\n1128#8,6:3668\n1128#8,6:3674\n1128#8,6:3681\n1128#8,6:3687\n1128#8,6:3693\n1128#8,6:3699\n1128#8,6:3706\n1128#8,6:3712\n1128#8,6:3749\n1128#8,6:3755\n1128#8,6:3761\n1128#8,6:3767\n1128#8,6:3773\n1128#8,6:3879\n1128#8,6:3924\n1128#8,6:3968\n1128#8,6:3974\n1128#8,6:3980\n1128#8,6:4024\n1128#8,6:4030\n1128#8,6:4036\n1128#8,6:4042\n1128#8,3:4048\n1131#8,3:4054\n1128#8,3:4057\n1131#8,3:4063\n1128#8,6:4066\n1128#8,6:4072\n1128#8,6:4078\n1128#8,6:4085\n1128#8,6:4091\n1128#8,6:4097\n1128#8,6:4103\n1128#8,6:4109\n1128#8,6:4115\n1128#8,6:4122\n1128#8,6:4128\n1128#8,6:4134\n1128#8,6:4140\n1128#8,6:4146\n1128#8,6:4152\n1128#8,6:4158\n1128#8,6:4164\n1128#8,6:4170\n1128#8,6:4214\n1128#8,6:4228\n1128#8,6:4234\n1128#8,6:4240\n1128#8,6:4246\n1128#8,6:4252\n1128#8,6:4258\n1128#8,6:4264\n1128#8,3:4284\n1131#8,3:4290\n1128#8,6:4335\n1128#8,3:4341\n1131#8,3:4351\n1128#8,6:4354\n1128#8,6:4396\n1128#8,6:4408\n1128#8,6:4414\n1128#8,6:4421\n1128#8,6:4428\n1128#8,6:4434\n1128#8,6:4440\n1128#8,6:4446\n1128#8,6:4452\n1128#8,6:4458\n1128#8,6:4464\n1128#8,6:4470\n1128#8,6:4476\n1128#8,3:4489\n1131#8,3:4493\n1128#8,6:4496\n1128#8,6:4502\n1128#8,6:4643\n70#9:3607\n67#9,9:3608\n77#9:3642\n70#9:3718\n68#9,8:3719\n77#9:3782\n70#9:3885\n68#9,8:3886\n77#9:3922\n70#9:3930\n68#9,8:3931\n77#9:3967\n70#9:3986\n67#9,9:3987\n77#9:4021\n70#9:4176\n68#9,8:4177\n77#9:4210\n613#10,7:3652\n202#11,8:3783\n249#11,9:3791\n120#11,3:3800\n172#11:3807\n249#11,14:3808\n124#11,3:3822\n259#11,4:3825\n202#11,8:3832\n249#11,14:3840\n202#11,4:3854\n207#11,3:3861\n249#11,14:3864\n119#11,4:4512\n172#11:4520\n249#11,14:4521\n124#11,3:4535\n30#12:3803\n30#12:4516\n30#12:4551\n30#12:4562\n30#12:4568\n53#13,3:3804\n60#13:3859\n53#13,3:4517\n60#13:4545\n70#13:4548\n53#13,3:4552\n53#13,3:4563\n53#13,3:4569\n90#13:4662\n90#13:4664\n90#13:4668\n90#13:4670\n1#14:3829\n1#14:4281\n57#15:3858\n22#16:3860\n22#16:4546\n22#16:4549\n75#17:4023\n75#17:4084\n75#17:4121\n75#17:4211\n599#18:4482\n596#18,6:4483\n597#19:4492\n85#20:4508\n85#20:4509\n117#20,2:4510\n85#20:4538\n85#20:4539\n85#20:4659\n85#20:4660\n85#20:4671\n85#20:4672\n85#20:4673\n85#20:4674\n85#20:4675\n85#20:4676\n85#20:4677\n85#20:4678\n85#20:4692\n85#20:4693\n85#20:4694\n85#20:4695\n117#20,2:4696\n85#20:4698\n117#20,2:4699\n85#20:4701\n85#20:4702\n85#20:4703\n85#20:4704\n85#20:4705\n85#20:4706\n85#20:4707\n117#20,2:4708\n85#20:4710\n117#20,2:4711\n85#20:4713\n85#20:4714\n85#20:4715\n85#20:4716\n117#20,2:4717\n85#20:4719\n85#20:4727\n85#20:4728\n85#20:4729\n117#20,2:4730\n85#20:4732\n85#20:4738\n85#20:4739\n85#20:4740\n117#20,2:4741\n85#20:4743\n117#20,2:4744\n85#20:4746\n117#20,2:4747\n85#20:4752\n117#20,2:4753\n85#20:4755\n117#20,2:4756\n78#21:4540\n111#21,2:4541\n78#21:4749\n111#21,2:4750\n65#22:4544\n69#22:4547\n87#23:4574\n83#23,10:4575\n87#23:4608\n83#23,10:4609\n94#23:4653\n94#23:4658\n15136#24:4641\n15137#24:4649\n59#25:4661\n59#25:4663\n59#25:4667\n59#25:4669\n204#26,13:4679\n66#27,5:4733\n*S KotlinDebug\n*F\n+ 1 PlayerLyrics.kt\ncom/music/bitchord/ui/player/PlayerLyricsKt\n*L\n397#1:3548\n801#1:3606\n970#1:3680\n1024#1:3705\n1540#1:3878\n1553#1:3916\n1555#1:3917\n1565#1:3918\n1591#1:3923\n1604#1:3961\n1606#1:3962\n1616#1:3963\n1730#1:4022\n2226#1:4213\n2244#1:4221\n2245#1:4223\n2254#1:4227\n3130#1:4293\n3132#1:4294\n3138#1:4327\n3140#1:4328\n3149#1:4329\n3154#1:4330\n3195#1:4360\n3197#1:4361\n3204#1:4394\n3206#1:4395\n3252#1:4402\n3258#1:4403\n3287#1:4420\n3301#1:4427\n1696#1:4550\n1680#1:4566\n1681#1:4567\n1682#1:4572\n1745#1:4642\n198#1:4758\n209#1:4759\n239#1:4760\n255#1:4761\n267#1:4762\n277#1:4763\n298#1:4764\n309#1:4765\n310#1:4766\n379#1:4767\n410#1:4768\n427#1:4776\n490#1:4778\n491#1:4779\n492#1:4780\n551#1:4781\n552#1:4782\n701#1:4783\n397#1:3549\n397#1:3550\n2225#1:4212\n2244#1:4220\n2244#1:4222\n2248#1:4224\n2249#1:4225\n2250#1:4226\n419#1:4769\n419#1:4770\n420#1:4771\n419#1:4772,4\n436#1:4777\n678#1:3551,7\n1426#1:3830,2\n1877#1:4051,3\n1881#1:4060,3\n3104#1:4270,10\n3104#1:4280\n3104#1:4282\n3104#1:4283\n3125#1:4287,3\n3170#1:4344,7\n1690#1:4543\n1690#1:4555\n1673#1:4556\n1673#1:4557,2\n1676#1:4559\n1676#1:4560,2\n1676#1:4573\n1738#1:4607\n1738#1:4654\n2028#1:4665,2\n3163#1:4720,7\n743#1:3558\n743#1:3559,9\n743#1:3605\n3127#1:4295\n3127#1:4296,9\n3127#1:4334\n3192#1:4362\n3192#1:4363,9\n3192#1:4407\n743#1:3568,6\n743#1:3583,6\n743#1:3604\n794#1:3617,6\n794#1:3632,6\n794#1:3641\n1081#1:3727,6\n1081#1:3742,6\n1081#1:3781\n1538#1:3894,6\n1538#1:3909,6\n1538#1:3921\n1589#1:3939,6\n1589#1:3954,6\n1589#1:3966\n1655#1:3996,6\n1655#1:4011,6\n1655#1:4020\n2203#1:4185,6\n2203#1:4200,6\n2203#1:4209\n3127#1:4305,6\n3127#1:4320,6\n3127#1:4333\n3192#1:4372,6\n3192#1:4387,6\n3192#1:4406\n1737#1:4585,6\n1737#1:4600,6\n1739#1:4619,6\n1739#1:4634,6\n1739#1:4652\n1737#1:4657\n743#1:3574,9\n743#1:3589\n743#1:3602,2\n794#1:3623,9\n794#1:3638,3\n1081#1:3733,9\n1081#1:3748\n1081#1:3779,2\n1538#1:3900,9\n1538#1:3915\n1538#1:3919,2\n1589#1:3945,9\n1589#1:3960\n1589#1:3964,2\n1655#1:4002,9\n1655#1:4017,3\n2203#1:4191,9\n2203#1:4206,3\n3127#1:4311,9\n3127#1:4326\n3127#1:4331,2\n3192#1:4378,9\n3192#1:4393\n3192#1:4404,2\n1737#1:4591,9\n1737#1:4606\n1739#1:4625,9\n1739#1:4640\n1739#1:4650,2\n1737#1:4655,2\n759#1:3590,6\n761#1:3596,6\n858#1:3643,6\n882#1:3649,3\n882#1:3659,3\n885#1:3662,6\n891#1:3668,6\n913#1:3674,6\n976#1:3681,6\n983#1:3687,6\n996#1:3693,6\n1006#1:3699,6\n1036#1:3706,6\n1060#1:3712,6\n1091#1:3749,6\n1102#1:3755,6\n1108#1:3761,6\n1109#1:3767,6\n1139#1:3773,6\n1545#1:3879,6\n1596#1:3924,6\n1636#1:3968,6\n1640#1:3974,6\n1641#1:3980,6\n1787#1:4024,6\n1848#1:4030,6\n1856#1:4036,6\n1858#1:4042,6\n1877#1:4048,3\n1877#1:4054,3\n1881#1:4057,3\n1881#1:4063,3\n1883#1:4066,6\n1898#1:4072,6\n1913#1:4078,6\n1925#1:4085,6\n1926#1:4091,6\n1929#1:4097,6\n1930#1:4103,6\n1944#1:4109,6\n1957#1:4115,6\n1988#1:4122,6\n2014#1:4128,6\n2021#1:4134,6\n2050#1:4140,6\n2084#1:4146,6\n2085#1:4152,6\n2086#1:4158,6\n2097#1:4164,6\n2109#1:4170,6\n2238#1:4214,6\n2255#1:4228,6\n2983#1:4234,6\n2988#1:4240,6\n3016#1:4246,6\n3017#1:4252,6\n3018#1:4258,6\n3036#1:4264,6\n3125#1:4284,3\n3125#1:4290,3\n3162#1:4335,6\n3170#1:4341,3\n3170#1:4351,3\n3177#1:4354,6\n3210#1:4396,6\n3270#1:4408,6\n3271#1:4414,6\n3288#1:4421,6\n3349#1:4428,6\n3354#1:4434,6\n3362#1:4440,6\n3365#1:4446,6\n3368#1:4452,6\n3373#1:4458,6\n3374#1:4464,6\n3377#1:4470,6\n3380#1:4476,6\n3402#1:4489,3\n3402#1:4493,3\n3403#1:4496,6\n3456#1:4502,6\n1750#1:4643,6\n794#1:3607\n794#1:3608,9\n794#1:3642\n1081#1:3718\n1081#1:3719,8\n1081#1:3782\n1538#1:3885\n1538#1:3886,8\n1538#1:3922\n1589#1:3930\n1589#1:3931,8\n1589#1:3967\n1655#1:3986\n1655#1:3987,9\n1655#1:4021\n2203#1:4176\n2203#1:4177,8\n2203#1:4210\n883#1:3652,7\n1196#1:3783,8\n1196#1:3791,9\n1202#1:3800,3\n1203#1:3807\n1203#1:3808,14\n1202#1:3822,3\n1196#1:3825,4\n1485#1:3832,8\n1485#1:3840,14\n1500#1:3854,4\n1500#1:3861,3\n1500#1:3864,14\n1357#1:4512,4\n1358#1:4520\n1358#1:4521,14\n1357#1:4535,3\n1206#1:3803\n1358#1:4516\n1694#1:4551\n1679#1:4562\n1680#1:4568\n1206#1:3804,3\n1500#1:3859\n1358#1:4517,3\n1695#1:4545\n1696#1:4548\n1694#1:4552,3\n1679#1:4563,3\n1680#1:4569,3\n1914#1:4662\n2025#1:4664\n2029#1:4668\n2031#1:4670\n3104#1:4281\n1500#1:3858\n1500#1:3860\n1695#1:4546\n1696#1:4549\n1784#1:4023\n1918#1:4084\n1975#1:4121\n2219#1:4211\n3402#1:4482\n3402#1:4483,6\n3402#1:4492\n912#1:4508\n976#1:4509\n976#1:4510,2\n1534#1:4538\n1585#1:4539\n1785#1:4659\n1786#1:4660\n2751#1:4671\n2323#1:4672\n2331#1:4673\n2354#1:4674\n2412#1:4675\n2618#1:4676\n2623#1:4677\n2642#1:4678\n1883#1:4692\n1898#1:4693\n1913#1:4694\n1925#1:4695\n1925#1:4696,2\n1930#1:4698\n1930#1:4699,2\n1962#1:4701\n1963#1:4702\n1964#1:4703\n1965#1:4704\n2018#1:4705\n2021#1:4706\n2084#1:4707\n2084#1:4708,2\n2097#1:4710\n2097#1:4711,2\n2931#1:4713\n2953#1:4714\n2979#1:4715\n2983#1:4716\n2983#1:4717,2\n3013#1:4719\n3162#1:4727\n3190#1:4728\n3270#1:4729\n3270#1:4730,2\n3275#1:4732\n3342#1:4738\n3344#1:4739\n3362#1:4740\n3362#1:4741,2\n3365#1:4743\n3365#1:4744,2\n3368#1:4746\n3368#1:4747,2\n3374#1:4752\n3374#1:4753,2\n3377#1:4755\n3377#1:4756,2\n1640#1:4540\n1640#1:4541,2\n3373#1:4749\n3373#1:4750,2\n1695#1:4544\n1696#1:4547\n1737#1:4574\n1737#1:4575,10\n1739#1:4608\n1739#1:4609,10\n1739#1:4653\n1737#1:4658\n1740#1:4641\n1740#1:4649\n1914#1:4661\n2025#1:4663\n2029#1:4667\n2031#1:4669\n2256#1:4679,13\n3381#1:4733,5\n*E\n"
)
public final class PlayerLyricsKt {
   @NotNull
   private static final ProvidableCompositionLocal<FontFamily> LocalLyricsFontFamily = CompositionLocalKt.staticCompositionLocalOf(
      PlayerLyricsKt::LocalLyricsFontFamily$lambda$0
   );
   private static final float UNSUNG_ALPHA = 0.45F;
   private static final float UNSUNG_ALPHA_STRIP = 0.55F;
   private static final float GLOW_ALPHA = 0.62F;
   private static final float GLOW_RADIUS;
   private static final float GLOW_ROOM;
   private static final long BACKING_FONT_SIZE = TextUnitKt.getSp(23);
   private static final long BACKING_LINE_HEIGHT = TextUnitKt.getSp(29);
   private static final float BACKING_ALPHA = 0.72F;
   private static final int BACKING_OPEN_MS = 400;
   private static final int PHASE_BEFORE = 0;
   private static final int PHASE_MOVING = 1;
   private static final int PHASE_AFTER = 2;
   private static final long BACKING_LEAD_MS = 250L;
   private static final int BACKING_CLOSE_MS = 450;
   private static final float BACKING_RISE;
   private static final float BACKING_REST_SCALE = 0.94F;
   private static final float BACKING_FADE_LEAD = 1.6F;
   private static final long SUB_LYRIC_FONT_SIZE = TextUnitKt.getSp(20);
   private static final long SUB_LYRIC_LINE_HEIGHT = TextUnitKt.getSp(25);
   private static final long SUB_BACKING_FONT_SIZE = TextUnitKt.getSp(16);
   private static final long SUB_BACKING_LINE_HEIGHT = TextUnitKt.getSp(21);
   private static final float SUB_LYRIC_ALPHA = 0.85F;
   private static final float SUB_LYRIC_TUCK;
   private static final int SUB_LYRIC_OPEN_MS = 460;
   private static final int SUB_LYRIC_CLOSE_MS = 260;
   private static final float WIPE_FEATHER;
   private static final float WORD_RISE;
   private static final float GROW_HEADROOM = 3.0F;
   private static final float DUET_LANE;
   private static final float GAP_ROW_HEIGHT;
   private static final float GAP_ROW_SPACING;
   @NotNull
   private static final float[] LINE_FALLOFF_ALPHA;
   @NotNull
   private static final float[] LINE_SUNG_ALPHA;
   private static final float LYRIC_BLUR_PX_PER_LINE = 3.0F;
   private static final float LYRIC_BLUR_MAX_PX = 22.0F;
   private static final int LYRIC_BLUR_MS = 300;
   private static final int SCROLL_GLIDE_MS = 650;
   private static final float LINE_CENTRE_RAISE = 0.07F;
   private static final long APPLE_LYRIC_FONT_SIZE = TextUnitKt.getSp(52);
   private static final long APPLE_LYRIC_LINE_HEIGHT = TextUnitKt.getSp(70);
   private static final float APPLE_LYRIC_GAP;
   private static final int APPLE_LYRIC_ROWS = 2;
   private static final int APPLE_LYRIC_LINES = 4;
   private static final float APPLE_LYRIC_HALO;
   private static final float APPLE_LYRIC_WINDOW;
   private static final float APPLE_LYRIC_SUNG_DROP;
   private static final float APPLE_LYRIC_SUNG_INSET;
   private static final float APPLE_LYRIC_BLUR_PX_PER_LINE = 6.0F;
   private static final float APPLE_LYRIC_BLUR_MAX_PX = 20.0F;
   @NotNull
   private static final float[] APPLE_LYRIC_FALLOFF_ALPHA;
   private static final int APPLE_LINE_FADE_MS = 480;
   private static final long APPLE_SUB_LYRIC_FONT_SIZE = TextUnitKt.getSp(30);
   private static final long APPLE_SUB_LYRIC_LINE_HEIGHT = TextUnitKt.getSp(37);
   private static final long APPLE_BACKING_FONT_SIZE = TextUnitKt.getSp(34);
   private static final long APPLE_BACKING_LINE_HEIGHT = TextUnitKt.getSp(43);
   private static final long APPLE_SUB_BACKING_FONT_SIZE = TextUnitKt.getSp(24);
   private static final long APPLE_SUB_BACKING_LINE_HEIGHT = TextUnitKt.getSp(31);
   @NotNull
   private static final List<float[]> SKELETON_BLOCKS;
   private static final float SKELETON_BAR;
   private static final float SKELETON_LEADING;
   private static final float SKELETON_BLOCK_GAP;
   private static final int SKELETON_PERIOD_MS = 1400;
   private static final float BROWSING_ALPHA = 0.8F;
   private static final long BROWSE_RESUME_IDLE_MS = 500L;
   private static final float INACTIVE_SCALE = 1.0F;
   private static final float ACTIVE_SCALE = 1.05F;
   private static final float PRESSED_SCALE = 0.96F;
   private static final int GAP_DOTS = 3;
   private static final float GAP_DOT_SIZE;
   private static final float GAP_DOT_GAP;
   private static final float GAP_DOT_REST = 0.55F;
   private static final float GAP_REST_SCALE = 0.76F;
   private static final float GAP_BREATH = 0.2F;
   private static final float GAP_PUFF = 0.35F;
   private static final int GAP_ENTER_MS = 620;
   @NotNull
   private static final CubicBezierEasing GAP_ENTER_EASING = new CubicBezierEasing(0.25F, 0.1F, 0.25F, 1.0F);
   private static final long GAP_EXIT_MS = 350L;
   private static final float GAP_SPLIT = 0.35F;
   private static final long GAP_COLLAPSE_MS = 500L;
   private static final long SCROLL_LEAD_MIN_MS = 350L;
   private static final long SCROLL_LEAD_MAX_MS = 500L;
   @NotNull
   private static final CubicBezierEasing LYRIC_EASING = new CubicBezierEasing(0.41F, 0.0F, 0.12F, 0.99F);
   private static final int STAGGER_STEPS = 4;
   private static final float STAGGER_STEP_MS = 30.0F;
   private static final float LINE_SPRING_MS = 1000.0F;
   private static final float CONTROLS_SCROLL_SLOP;
   private static final long LYRICS_UNAVAILABLE_HOLD_MS = 5000L;
   private static final int LYRICS_UNAVAILABLE_FADE_MS = 900;
   private static final int TRANSLATION_MOTION_MS = 540;
   private static final int PARTICLES_PER_VOICE = 18;
   private static final long SAME_CLOCK_NANOS = 250000000L;

   @NotNull
   public static final ProvidableCompositionLocal<FontFamily> getLocalLyricsFontFamily() {
      return LocalLyricsFontFamily;
   }

   private static final float falloffAlpha(float[] values, float x) {
      if (x <= 0.0F) {
         return ArraysKt.first(values);
      }

      int last = ArraysKt.getLastIndex(values);
      if (x >= last) {
         return values[last];
      }

      int i = (int)x;
      return values[i] + (values[i + 1] - values[i]) * (x - i);
   }

   private static final float appleLyricPitch(int rows) {
      float $this$dp$iv = TextUnit.getValue_impl/* $VF was: getValue-impl */(APPLE_LYRIC_LINE_HEIGHT);
      int $i$f$getDp = 0;
      $this$dp$iv = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $i$f$getDp = rows;
      int var3/* $VF was: $i$f$times-u2uoSUM */ = 0;
      $this$dp$iv = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv * $i$f$getDp);
      float var9 = GLOW_ROOM;
      var3/* $VF was: $i$f$times-u2uoSUM */ = 2;
      int var4/* $VF was: $i$f$times-u2uoSUMx */ = 0;
      float var10 = Dp.constructor_impl/* $VF was: constructor-impl */(var9 * var3/* $VF was: $i$f$times-u2uoSUM */);
      var3/* $VF was: $i$f$times-u2uoSUM */ = 0;
      $this$dp$iv = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv + var10);
      float var11/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = APPLE_LYRIC_GAP;
      var3/* $VF was: $i$f$times-u2uoSUM */ = 0;
      return Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv + var11/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */);
   }

   public static final float getAPPLE_LYRIC_HALO() {
      return APPLE_LYRIC_HALO;
   }

   public static final float getAPPLE_LYRIC_WINDOW() {
      return APPLE_LYRIC_WINDOW;
   }

   public static final float getAPPLE_LYRIC_SUNG_INSET() {
      return APPLE_LYRIC_SUNG_INSET;
   }

   private static final float lineSpringRemaining(float ms) {
      if (ms <= 0.0F) {
         return 1.0F;
      }

      if (ms >= 1000.0F) {
         return 0.0F;
      }

      float t = ms / 1000.0F;
      float w = 9.0F;
      return (1.0F + w * t) * (float)Math.exp(-w * t);
   }

   private static final long scrollLead(List<LyricLine> lines, long positionMs) {
      List $this$indexOfLast$iv = lines;
      int $i$f$indexOfLast = 0;
      ListIterator iterator$iv = $this$indexOfLast$iv.listIterator($this$indexOfLast$iv.size());

      int var10000;
      while (true) {
         if (iterator$iv.hasPrevious()) {
            LyricLine it = (LyricLine)iterator$iv.previous();
            int var8/* $VF was: $i$a$-indexOfLast-PlayerLyricsKt$scrollLead$current$1 */ = 0;
            if (it.getTimeMs() > positionMs) {
               continue;
            }

            var10000 = iterator$iv.nextIndex();
            break;
         }

         var10000 = -1;
         break;
      }

      int current = var10000;
      if (current < 0) {
         return 350L;
      }

      LyricLine var11 = CollectionsKt.getOrNull(lines, current + 1);
      if (var11 == null) {
         return 350L;
      }

      LyricLine next = var11;
      long gap = next.getTimeMs() - ((LyricLine)lines.get(current)).getEndMs();
      return RangesKt.coerceIn(gap, 350L, 500L);
   }

   @FunctionKeyMeta(key = -1377675069, startOffset = 32679, endOffset = 33944)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void LyricsStatusWithChange(
      @NotNull String status, @Nullable Function0<Unit> onStatusClick, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var5
   ) {
      Intrinsics.checkNotNullParameter(status, "status");
      $composer = $composer.startRestartGroup(-1377675069);
      ComposerKt.sourceInformation($composer, "C(LyricsStatusWithChange)N(status,onStatusClick,modifier)741@32907L17,742@32929L1013:PlayerLyrics.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(status) ? 4 : 2;
      }

      if ((var5 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onStatusClick) ? 32 : 16;
      }

      if ((var5 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(modifier) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if ((var5 & 2) != 0) {
            onStatusClick = null;
         }

         if ((var5 & 4) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1377675069, $dirty, -1, "com.music.bitchord.ui.player.LyricsStatusWithChange (PlayerLyrics.kt:740)");
         }

         Haptics haptics = Haptics_jvmKt.rememberHaptics($composer, 0);
         Modifier modifier$iv = modifier;
         Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         int $changed$iv = 384 | 14 & $dirty >> 6;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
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
         int var28/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var31/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$LyricsStatusWithChange_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Row-PlayerLyricsKt$LyricsStatusWithChange$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 882593879, "C748@33102L10,746@33035L901:PlayerLyrics.kt#weqrxu");
         TextStyle var36 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleMedium();
         long var37 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.55F, 0.0F, 0.0F, 0.0F, 14, null
         );
         TextDecoration var39 = onStatusClick != null ? TextDecoration.Companion.getUnderline() : null;
         int var40 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         Modifier var10000 = $this$LyricsStatusWithChange_u24lambda_u240.weight(Modifier.Companion, 1.0F, false);
         Modifier var10001;
         if (onStatusClick != null) {
            $composerx.startReplaceGroup(883025398);
            ComposerKt.sourceInformation($composerx, "758@33581L39,760@33695L127");
            var10001 = Modifier.Companion;
            ComposerKt.sourceInformationMarkerStart($composerx, 1968150030, "CC(remember):PlayerLyrics.kt#9igjgp");
            Composer $this$cache$iv = $composerx;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = $this$cache$iv.rememberedValue();
            int var45/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10002;
            if (it$iv == Composer.Companion.getEmpty()) {
               Modifier var46 = var10001;
               Modifier var47 = var10000;
               int var48/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsStatusWithChange$1$1 */ = 0;
               MutableInteractionSource var49 = InteractionSourceKt.MutableInteractionSource();
               var10000 = var47;
               var10001 = var46;
               Object value$iv = var49;
               $this$cache$iv.updateRememberedValue(value$iv);
               var10002 = (MutableInteractionSource)value$iv;
            } else {
               var10002 = (MutableInteractionSource)it$iv;
            }

            MutableInteractionSource var50 = var10002;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var10002 = var50;
            Object var10003 = null;
            boolean var10004 = false;
            Object var10005 = null;
            Object var10006 = null;
            ComposerKt.sourceInformationMarkerStart($composerx, 1968153766, "CC(remember):PlayerLyrics.kt#9igjgp");
            $this$cache$iv = $composerx;
            invalid$iv = $composer.changed(haptics) | ($dirty & 112) == 32;
            $i$f$cache = 0;
            it$iv = $this$cache$iv.rememberedValue();
            var45/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10007;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10007 = it$iv;
            } else {
               Object var51 = null;
               Object var52 = null;
               boolean var53 = false;
               Object var54 = null;
               MutableInteractionSource var69 = var50;
               Modifier var65 = var10001;
               Modifier var66 = var10000;
               int var68/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsStatusWithChange$1$2 */ = 0;
               Function0 var55 = PlayerLyricsKt::LyricsStatusWithChange$lambda$0$1$0;
               var10000 = var66;
               var10001 = var65;
               var10002 = var69;
               var10003 = var54;
               var10004 = var53;
               var10005 = var52;
               var10006 = var51;
               Object value$iv = var55;
               $this$cache$iv.updateRememberedValue(value$iv);
               var10007 = value$iv;
            }

            Function0 var70 = (Function0)var10007;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            Modifier var57 = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
               var10001, var10002, (Indication)var10003, var10004, (String)var10005, (Role)var10006, var70, 28, null
            );
            $composerx.endReplaceGroup();
            var10001 = var57;
         } else {
            $composerx.startReplaceGroup(883376163);
            $composerx.endReplaceGroup();
            var10001 = Modifier.Companion;
         }

         Modifier var58 = var10000.then(var10001);
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            status, var58, var37, 0L, null, null, null, 0L, var39, null, 0L, var40, false, 1, 0, null, var36, $composerx, 384 | 14 & $dirty, 3120, 55032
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

      ScopeUpdateScope var71 = $composer.endRestartGroup();
      if (var71 != null) {
         var71.updateScope(PlayerLyricsKt::LyricsStatusWithChange$lambda$1);
      }
   }

   public static final long adjustedLyricsPosition(long positionMs, int offsetMs) {
      return RangesKt.coerceAtLeast(positionMs - offsetMs, 0L);
   }

   public static final long adjustedLyricsSeekTarget(long lineTimeMs, int offsetMs) {
      return RangesKt.coerceAtLeast(lineTimeMs + offsetMs, 0L);
   }

   @FunctionKeyMeta(key = 968533992, startOffset = 34348, endOffset = 35647)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void CurrentLyricStrip(
      @NotNull List<LyricLine> lines,
      @NotNull String trackKey,
      @NotNull LyricPlayhead playhead,
      boolean isPlaying,
      long durationMs,
      boolean lyricsUnavailable,
      @NotNull String loadingText,
      @NotNull Function0<Unit> onClick,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(lines, "lines");
      Intrinsics.checkNotNullParameter(trackKey, "trackKey");
      Intrinsics.checkNotNullParameter(playhead, "playhead");
      Intrinsics.checkNotNullParameter(loadingText, "loadingText");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(968533992);
      ComposerKt.sourceInformation(
         $composer,
         "C(CurrentLyricStrip)N(lines,trackKey,playhead,isPlaying,durationMs,lyricsUnavailable,loadingText,onClick)793@34586L1059:PlayerLyrics.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(lines) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(trackKey) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(playhead) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(isPlaying) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(durationMs) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(lyricsUnavailable) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(loadingText) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(968533992, $dirty, -1, "com.music.bitchord.ui.player.CurrentLyricStrip (PlayerLyrics.kt:792)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 6;
         int $i$f$getDp = 0;
         Modifier var41 = OffsetKt.offset_VpY3zN4$default/* $VF was: offset-VpY3zN4$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 1, null
         );
         Composer $composer$iv = $composer;
         byte $changed$iv = 6;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         Modifier modifier$iv$iv = var41;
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
         int var32/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var35/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$CurrentLyricStrip_u24lambda_u240 = BoxScopeInstance.INSTANCE;
         int var39/* $VF was: $i$a$-Box-PlayerLyricsKt$CurrentLyricStrip$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1435176550, "C:PlayerLyrics.kt#weqrxu");
         if (!lines.isEmpty()) {
            $composerx.startReplaceGroup(-1435163655);
            ComposerKt.sourceInformation($composerx, "803@34998L303");
            CurrentLyricLine(
               lines,
               trackKey,
               playhead,
               isPlaying,
               durationMs,
               onClick,
               SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null),
               $composerx,
               1572864 | 14 & $dirty | 112 & $dirty | 896 & $dirty | 7168 & $dirty | 57344 & $dirty | 458752 & $dirty >> 6,
               0
            );
            $composerx.endReplaceGroup();
         } else if (lyricsUnavailable) {
            $composerx.startReplaceGroup(-1434816021);
            ComposerKt.sourceInformation($composerx, "813@35354L125");
            LyricsUnavailableLine(trackKey, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), $composerx, 48 | 14 & $dirty >> 3, 0);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1434662416);
            ComposerKt.sourceInformation($composerx, "818@35509L120");
            LyricsLoadingLine(loadingText, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), $composerx, 48 | 14 & $dirty >> 18, 0);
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

      ScopeUpdateScope var43 = $composer.endRestartGroup();
      if (var43 != null) {
         var43.updateScope(PlayerLyricsKt::CurrentLyricStrip$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1401480860, startOffset = 36877, endOffset = 37100)
   @Composable
   @NotNull
   public static final LyricPlayhead rememberLyricPlayhead(@NotNull PlaybackPosition position, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(position, "position");
      ComposerKt.sourceInformationMarkerStart($composer, 1401480860, "C(rememberLyricPlayhead)N(position)856@36995L29,857@37036L62:PlayerLyrics.kt#weqrxu");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1401480860, $changed, -1, "com.music.bitchord.ui.player.rememberLyricPlayhead (PlayerLyrics.kt:855)");
      }

      State offset = FlowExtKt.collectAsStateWithLifecycle(
         PlayerHostKt.getPlayerSettings().getLyricsOffsetMs(), (LifecycleOwner)null, null, null, $composer, 0, 7
      );
      ComposerKt.sourceInformationMarkerStart($composer, -1796619334, "CC(remember):PlayerLyrics.kt#9igjgp");
      Composer $this$cache$iv = $composer;
      boolean invalid$iv = (($changed & 14 ^ 6) > 4 && $composer.changed(position) || ($changed & 6) == 4) | $composer.changed(offset);
      int $i$f$cache = 0;
      Object it$iv = $this$cache$iv.rememberedValue();
      int var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var10000;
      if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
         var10000 = it$iv;
      } else {
         int var11/* $VF was: $i$a$-cache-PlayerLyricsKt$rememberLyricPlayhead$1 */ = 0;
         Object value$iv = new LyricPlayhead(position, offset);
         $this$cache$iv.updateRememberedValue(value$iv);
         var10000 = value$iv;
      }

      LyricPlayhead var5 = (LyricPlayhead)var10000;
      ComposerKt.sourceInformationMarkerEnd($composer);
      LyricPlayhead var4 = var5;
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var4;
   }

   private static final double nanosToMs(long nanos) {
      return nanos / 1000000.0;
   }

   @FunctionKeyMeta(key = -1216071643, startOffset = 37829, endOffset = 40622)
   @Composable
   private static final MutableLongState rememberLyricClock(
      Object trackKey, final LyricPlayhead playhead, final boolean isPlaying, Composer $composer, int $changed
   ) {
      ComposerKt.sourceInformationMarkerStart(
         $composer,
         -1216071643,
         "C(rememberLyricClock)N(trackKey,playhead,isPlaying)881@37963L110,884@38091L50,910@39404L22,911@39483L16,912@39572L1031,912@39504L1099:PlayerLyrics.kt#weqrxu"
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1216071643, $changed, -1, "com.music.bitchord.ui.player.rememberLyricClock (PlayerLyrics.kt:880)");
      }

      ComposerKt.sourceInformationMarkerStart($composer, -413740013, "CC(remember):PlayerLyrics.kt#9igjgp");
      Composer foreground = $composer;
      boolean invalid$iv = $composer.changed(trackKey);
      int $i$f$cache = 0;
      Object it$iv = foreground.rememberedValue();
      int var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var10000;
      if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
         var10000 = it$iv;
      } else {
         int var12/* $VF was: $i$a$-cache-PlayerLyricsKt$rememberLyricClock$clock$1 */ = 0;
         Companion this_$iv = Snapshot.Companion;
         int $i$f$withoutReadObservation = 0;
         Snapshot previousSnapshot$iv = this_$iv.getCurrentThreadSnapshot();
         Function1 observer$iv = previousSnapshot$iv != null ? previousSnapshot$iv.getReadObserver() : null;
         Snapshot newSnapshot$iv = this_$iv.makeCurrentNonObservable(previousSnapshot$iv);

         long var55;
         try {
            int var18/* $VF was: $i$a$-withoutReadObservation-PlayerLyricsKt$rememberLyricClock$clock$1$1 */ = 0;
            var55 = playhead.getPositionMs();
         } finally {
            this_$iv.restoreNonObservable(previousSnapshot$iv, newSnapshot$iv, observer$iv);
         }

         MutableLongState value$iv = SnapshotLongStateKt.mutableLongStateOf(var55);
         foreground.updateRememberedValue(value$iv);
         var10000 = value$iv;
      }

      MutableLongState engine = (MutableLongState)var10000;
      ComposerKt.sourceInformationMarkerEnd($composer);
      final MutableLongState clock = engine;
      ComposerKt.sourceInformationMarkerStart($composer, -413735977, "CC(remember):PlayerLyrics.kt#9igjgp");
      Composer var31 = $composer;
      boolean invalid$ivx = $composer.changed(trackKey);
      it$iv = 0;
      var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var31.rememberedValue();
      int var44/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
      if (!invalid$ivx && var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
         var10000 = var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
      } else {
         int var47/* $VF was: $i$a$-cache-PlayerLyricsKt$rememberLyricClock$engine$1 */ = 0;
         Object value$iv = new LyricClock(clock.getLongValue());
         var31.updateRememberedValue(value$iv);
         var10000 = value$iv;
      }

      LyricClock var28 = (LyricClock)var10000;
      ComposerKt.sourceInformationMarkerEnd($composer);
      final LyricClock enginex = var28;
      if (!isPlaying) {
         $composer.startReplaceGroup(59341175);
         ComposerKt.sourceInformation($composer, "890@38384L213,890@38351L246");
         LyricClock var58 = enginex;
         LyricPlayhead var10001 = playhead;
         ComposerKt.sourceInformationMarkerStart($composer, -413726438, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var32 = $composer;
         invalid$ivx = (($changed & 112 ^ 48) > 32 && $composer.changed(playhead) || ($changed & 48) == 32)
            | $composer.changedInstance(enginex)
            | $composer.changed(clock);
         it$iv = 0;
         var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var32.rememberedValue();
         var44/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var10002;
         if (!invalid$ivx && var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
            var10002 = var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         } else {
            LyricPlayhead var23 = playhead;
            LyricClock var22 = enginex;
            int var48/* $VF was: $i$a$-cache-PlayerLyricsKt$rememberLyricClock$1 */ = 0;
            Function2 var24 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        Flow var10000x = SnapshotStateKt.snapshotFlow(<unrepresentable>::invokeSuspend$lambda$0);
                        FlowCollector var10001x = new FlowCollector() {
                           public final Object emit(long positionMs, Continuation<? super Unit> $completionx) {
                              engine.hold(positionMs, PlayerLyricsKt.nanosToMs(System.nanoTime()));
                              clock.setLongValue(positionMs);
                              return Unit.INSTANCE;
                           }
                        };
                        Continuation var10002x = this;
                        this.label = 1;
                        if (var10000x.collect(var10001x, var10002x) == var2) {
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

               private static final long invokeSuspend$lambda$0(LyricPlayhead $playhead) {
                  return $playhead.getPositionMs();
               }
            });
            var58 = var22;
            var10001 = var23;
            Object value$iv = var24;
            var32.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function2 var29 = (Function2)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var58, var10001, var29, $composer, 112 & $changed);
         $composer.endReplaceGroup();
      } else {
         $composer.startReplaceGroup(59592957);
         $composer.endReplaceGroup();
      }

      final boolean foregroundx = ForegroundStateKt.rememberIsForeground($composer, 0);
      final State background$delegate = SnapshotStateKt.collectAsState(PlayerHostKt.getPlayerSettings().getLyricsInBackground(), null, $composer, 0, 1);
      Object[] var36 = new Object[]{enginex, playhead, isPlaying, foregroundx, rememberLyricClock$lambda$3(background$delegate)};
      Object[] var59 = var36;
      ComposerKt.sourceInformationMarkerStart($composer, -413687604, "CC(remember):PlayerLyrics.kt#9igjgp");
      it$iv = $composer;
      boolean invalid$ivxx = (($changed & 896 ^ 384) > 256 && $composer.changed(isPlaying) || ($changed & 384) == 256)
         | $composer.changed(foregroundx)
         | $composer.changed(background$delegate)
         | $composer.changedInstance(enginex)
         | (($changed & 112 ^ 48) > 32 && $composer.changed(playhead) || ($changed & 48) == 32)
         | $composer.changed(clock);
      var44/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
      Object it$ivx = it$iv.rememberedValue();
      int var52/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
      Object var61;
      if (!invalid$ivxx && it$ivx != Composer.Companion.getEmpty()) {
         var61 = (Function2)it$ivx;
      } else {
         Object[] var56 = var36;
         int var53/* $VF was: $i$a$-cache-PlayerLyricsKt$rememberLyricClock$2 */ = 0;
         var61 = (Function2)(
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               // $VF: Irreducible bytecode was duplicated to produce valid code
               @Override
               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        if (!isPlaying || !foreground && !PlayerLyricsKt.rememberLyricClock$lambda$3(background$delegate)) {
                           return Unit.INSTANCE;
                        }

                        engine.restart();
                        break;
                     case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  Function1 var10000;
                  Continuation var10001;
                  do {
                     var10000 = <unrepresentable>::invokeSuspend$lambda$0;
                     var10001 = this;
                     this.label = 1;
                  } while (MonotonicFrameClockKt.withFrameNanos(var10000, var10001) != var2);

                  return var2;
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return new <anonymous constructor>((boolean)$completion);
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }

               private static final Unit invokeSuspend$lambda$0(LyricPlayhead $playhead, MutableLongState $clock, LyricClock $engine, long frameNanos) {
                  long system = System.nanoTime();
                  long now = Math.abs(system - frameNanos) < 250000000L ? frameNanos : system;
                  long sampledAt = $playhead.getSampledAtNanos();
                  $clock.setLongValue(
                     $engine.frame(
                        PlayerLyricsKt.nanosToMs(now),
                        $playhead.getPositionMs(),
                        sampledAt > 0L ? PlayerLyricsKt.nanosToMs(sampledAt) : Double.NaN,
                        $playhead.getDiscontinuity()
                     )
                  );
                  return Unit.INSTANCE;
               }
            }
         );
         var59 = var56;
         Object value$iv = var61;
         it$iv.updateRememberedValue(value$iv);
         var61 = (Function2)value$iv;
      }

      Function2 var37 = var61;
      ComposerKt.sourceInformationMarkerEnd($composer);
      EffectsKt.LaunchedEffect(var59, var37, $composer, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return clock;
   }

   @FunctionKeyMeta(key = -1923022095, startOffset = 41794, endOffset = 50250)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void SweptLyricLine_ZQT0XOw/* $VF was: SweptLyricLine-ZQT0XOw */(
      LyricLine line,
      MutableLongState clock,
      TextStyle style,
      float dimAlpha,
      Modifier modifier,
      int maxLines,
      int overflow,
      float glowAlpha,
      float glowRadius,
      float glowRoom,
      boolean feather,
      boolean rise,
      boolean alignEnd,
      State<Float> translationProgress,
      Composer $composer,
      int $changed,
      int $changed1,
      int var17
   ) {
      $composer = $composer.startRestartGroup(-1923022095);
      ComposerKt.sourceInformation(
         $composer,
         "C(SweptLyricLine)N(line,clock,style,dimAlpha,modifier,maxLines,overflow:c#ui.text.style.TextOverflow,glowAlpha,glowRadius:c#ui.unit.Dp,glowRoom:c#ui.unit.Dp,feather,rise,alignEnd,translationProgress)975@42267L58,982@42727L25,995@43524L316,1005@43871L187,1035@45505L735,1059@46283L642,1080@47266L2982:PlayerLyrics.kt#weqrxu"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(line) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(clock) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(style) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(dimAlpha) ? 2048 : 1024;
      }

      if ((var17 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(modifier) ? 16384 : 8192;
      }

      if ((var17 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(maxLines) ? 131072 : 65536;
      }

      if ((var17 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(overflow) ? 1048576 : 524288;
      }

      if ((var17 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(glowAlpha) ? 8388608 : 4194304;
      }

      if ((var17 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(glowRadius) ? 67108864 : 33554432;
      }

      if ((var17 & 512) != 0) {
         $dirty |= 805306368;
      } else if (($changed & 805306368) == 0) {
         $dirty |= $composer.changed(glowRoom) ? 536870912 : 268435456;
      }

      if ((var17 & 1024) != 0) {
         $dirty1 |= 6;
      } else if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changed(feather) ? 4 : 2;
      }

      if ((var17 & 2048) != 0) {
         $dirty1 |= 48;
      } else if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changed(rise) ? 32 : 16;
      }

      if ((var17 & 4096) != 0) {
         $dirty1 |= 384;
      } else if (($changed1 & 384) == 0) {
         $dirty1 |= $composer.changed(alignEnd) ? 256 : 128;
      }

      if ((var17 & 8192) != 0) {
         $dirty1 |= 3072;
      } else if (($changed1 & 3072) == 0) {
         $dirty1 |= $composer.changed(translationProgress) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 1171) != 1170, $dirty & 1)) {
         if ((var17 & 16) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var17 & 32) != 0) {
            maxLines = Integer.MAX_VALUE;
         }

         if ((var17 & 64) != 0) {
            overflow = TextOverflow.Companion.getClip_gIe3tQ8/* $VF was: getClip-gIe3tQ8 */();
         }

         if ((var17 & 128) != 0) {
            glowAlpha = 0.0F;
         }

         if ((var17 & 256) != 0) {
            glowRadius = GLOW_RADIUS;
         }

         if ((var17 & 512) != 0) {
            int $this$dp$iv = 0;
            int $i$f$getDp = 0;
            glowRoom = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         if ((var17 & 1024) != 0) {
            feather = false;
         }

         if ((var17 & 2048) != 0) {
            rise = true;
         }

         if ((var17 & 4096) != 0) {
            alignEnd = false;
         }

         if ((var17 & 8192) != 0) {
            translationProgress = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1923022095, $dirty, $dirty1, "com.music.bitchord.ui.player.SweptLyricLine (PlayerLyrics.kt:974)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -1188280821, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer phase = $composer;
         boolean invalid$iv = $composer.changed(line);
         int $i$f$cache = 0;
         Object it$iv = phase.rememberedValue();
         int var26/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var27/* $VF was: $i$a$-cache-PlayerLyricsKt$SweptLyricLine$layout$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            phase.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         MutableState var91 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState layout$delegate = var91;
         ComposerKt.sourceInformationMarkerStart($composer, -1188266134, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var95 = $composer;
         boolean invalid$ivx = false;
         it$iv = 0;
         var26/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var95.rememberedValue();
         int var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (var26/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var28/* $VF was: $i$a$-cache-PlayerLyricsKt$SweptLyricLine$growth$1 */ = 0;
            Object value$iv = new CharGrowth();
            var95.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var26/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         CharGrowth var93 = (CharGrowth)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         CharGrowth growth = var93;
         ComposerKt.sourceInformationMarkerStart($composer, -1188240339, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var99 = $composer;
         it$iv = $composer.changed(line) | ($dirty & 112) == 32;
         var26/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var99.rememberedValue();
         int var121/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (!it$iv && var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ != Composer.Companion.getEmpty()) {
            var10000 = var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
         } else {
            int var29/* $VF was: $i$a$-cache-PlayerLyricsKt$SweptLyricLine$phase$1 */ = 0;
            Object value$iv = SnapshotStateKt.derivedStateOf(SnapshotStateKt.structuralEqualityPolicy(), PlayerLyricsKt::SweptLyricLine_ZQT0XOw$lambda$4$0);
            var99.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         State var96 = (State)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         State phasex = var96;
         ComposerKt.sourceInformationMarkerStart($composer, -1188229364, "CC(remember):PlayerLyrics.kt#9igjgp");
         it$iv = $composer;
         boolean invalid$ivxx = $composer.changed(phasex) | ($dirty & 112) == 32 | $composer.changedInstance(line);
         var114/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         var121/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = (int)it$iv.rememberedValue();
         int var126/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (!invalid$ivxx && var121/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ != Composer.Companion.getEmpty()) {
            var10000 = var121/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */;
         } else {
            int var130/* $VF was: $i$a$-cache-PlayerLyricsKt$SweptLyricLine$drawnAt$1 */ = 0;
            Object value$iv = PlayerLyricsKt::SweptLyricLine_ZQT0XOw$lambda$5$0;
            it$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         Function0 var100 = (Function0)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Function0 drawnAt = var100;
         int $this$dp$iv = 0;
         invalid$ivxx = (boolean)0;
         Modifier room = Dp.compareTo_0680j_4/* $VF was: compareTo-0680j_4 */(glowRoom, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)) > 0
            ? PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(Modifier.Companion, glowRoom)
            : Modifier.Companion;
         ComposerKt.sourceInformationMarkerStart($composer, -1188176528, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var117 = $composer;
         boolean invalid$ivxxx = ($dirty1 & 112) == 32
            | $composer.changed(layout$delegate)
            | $composer.changedInstance(line)
            | $composer.changed(drawnAt)
            | ($dirty & 1879048192) == 536870912
            | $composer.changedInstance(growth);
         var126/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         Object it$ivx = var117.rememberedValue();
         int var134/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         if (!invalid$ivxxx && it$ivx != Composer.Companion.getEmpty()) {
            var10000 = it$ivx;
         } else {
            int var32/* $VF was: $i$a$-cache-PlayerLyricsKt$SweptLyricLine$riseAgainst$1 */ = 0;
            Object value$iv = PlayerLyricsKt::SweptLyricLine_ZQT0XOw$lambda$6$0;
            var117.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         Function1 var111 = (Function1)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Function1 riseAgainst = var111;
         Modifier var189 = Modifier.Companion;
         ComposerKt.sourceInformationMarkerStart($composer, -1188151725, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var124 = $composer;
         boolean invalid$ivxxxx = $composer.changed(drawnAt) | $composer.changedInstance(line) | $composer.changed(layout$delegate) | ($dirty1 & 14) == 4;
         it$ivx = 0;
         var134/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = (int)var124.rememberedValue();
         int var137/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
         Object var196;
         if (!invalid$ivxxxx && var134/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ != Composer.Companion.getEmpty()) {
            var196 = var134/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */;
         } else {
            Modifier var88 = var189;
            int var139/* $VF was: $i$a$-cache-PlayerLyricsKt$SweptLyricLine$sweep$1 */ = 0;
            var196 = PlayerLyricsKt::SweptLyricLine_ZQT0XOw$lambda$7$0;
            var189 = var88;
            Object value$iv = var196;
            var124.updateRememberedValue(value$iv);
            var196 = (Function1)value$iv;
         }

         Function1 var118 = var196;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier sweep = DrawModifierKt.drawWithContent(var189, var118);
         Modifier var119 = lyricParticles_eqLRuRQ/* $VF was: lyricParticles-eqLRuRQ */(
            modifier, SweptLyricLine_ZQT0XOw$lambda$1(layout$delegate), translationProgress, glowRoom
         );
         Alignment var125 = alignEnd ? Alignment.Companion.getTopEnd() : Alignment.Companion.getTopStart();
         it$ivx = $composer;
         byte var136 = 0;
         var137/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            (Composer)it$ivx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         invalid$ivxxxx = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var125, invalid$ivxxxx);
         Modifier var141 = var119;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = (Composer)it$ivx;
         int $changed$iv$iv = 112 & var136 << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var141);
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
         int var47/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var50/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & var136 >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$SweptLyricLine_ZQT0XOw_u24lambda_u248 = BoxScopeInstance.INSTANCE;
         int var54/* $VF was: $i$a$-Box-PlayerLyricsKt$SweptLyricLine$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 820911560, "C1090@47654L15,1084@47442L280,1138@49897L254,1126@49354L888:PlayerLyrics.kt#weqrxu");
         String var55 = line.getText();
         long var56 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), dimAlpha, 0.0F, 0.0F, 0.0F, 14, null
         );
         Modifier var58 = (Modifier)riseAgainst.invoke(room);
         String var190 = var55;
         Modifier var197 = var58;
         long var10002 = var56;
         long var10003 = 0L;
         Object var10004 = null;
         Object var10005 = null;
         Object var10006 = null;
         long var10007 = 0L;
         Object var10008 = null;
         Object var10009 = null;
         long var10010 = 0L;
         int var10011 = overflow;
         boolean var10012 = false;
         int var10013 = maxLines;
         byte var10014 = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1134863674, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer $this$cache$iv = $composerx;
         boolean invalid$ivxxxxx = $composerx.changed(layout$delegate);
         int $i$f$cachex = 0;
         Object it$ivxx = $this$cache$iv.rememberedValue();
         int var63/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
         Object var10015;
         if (!invalid$ivxxxxx && it$ivxx != Composer.Companion.getEmpty()) {
            var10015 = it$ivxx;
         } else {
            byte var64 = 0;
            int var65 = maxLines;
            boolean var66 = false;
            int var67 = overflow;
            long var68 = 0L;
            Object var70 = null;
            Object var71 = null;
            long var72 = 0L;
            Object var74 = null;
            Object var75 = null;
            Object var76 = null;
            long var77 = 0L;
            long var79 = var56;
            Modifier var81 = var58;
            String var82 = var55;
            int var83/* $VF was: $i$a$-cache-PlayerLyricsKt$SweptLyricLine$1$1 */ = 0;
            Function1 var84 = PlayerLyricsKt::SweptLyricLine_ZQT0XOw$lambda$8$0$0;
            var190 = var82;
            var197 = var81;
            var10002 = var79;
            var10003 = var77;
            var10004 = var76;
            var10005 = var75;
            var10006 = var74;
            var10007 = var72;
            var10008 = var71;
            var10009 = var70;
            var10010 = var68;
            var10011 = var67;
            var10012 = var66;
            var10013 = var65;
            var10014 = var64;
            Object value$iv = var84;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10015 = value$iv;
         }

         Function1 var86 = (Function1)var10015;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var190,
            var197,
            var10002,
            var10003,
            (FontStyle)var10004,
            (FontWeight)var10005,
            (FontFamily)var10006,
            var10007,
            (TextDecoration)var10008,
            (TextAlign)var10009,
            var10010,
            var10011,
            var10012,
            var10013,
            var10014,
            var86,
            style,
            $composerx,
            0,
            112 & $dirty >> 15 | 7168 & $dirty >> 6 | 3670016 & $dirty << 12,
            22520
         );
         if (glowAlpha > 0.01F) {
            $composerx.startReplaceGroup(821196728);
            ComposerKt.sourceInformation($composerx, "1101@48021L21,1107@48408L55,1108@48501L819,1094@47768L1567");
            var55 = line.getText();
            var56 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
            var189 = Modifier.Companion;
            ComposerKt.sourceInformationMarkerStart($composerx, 1134875424, "CC(remember):PlayerLyrics.kt#9igjgp");
            $this$cache$iv = $composerx;
            invalid$ivxxxxx = ($dirty & 29360128) == 8388608;
            $i$f$cachex = 0;
            it$ivxx = $this$cache$iv.rememberedValue();
            var63/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
            if (!invalid$ivxxxxx && it$ivxx != Composer.Companion.getEmpty()) {
               var196 = (Function1)it$ivxx;
            } else {
               Modifier var169 = var189;
               int var173/* $VF was: $i$a$-cache-PlayerLyricsKt$SweptLyricLine$1$2 */ = 0;
               var196 = PlayerLyricsKt::SweptLyricLine_ZQT0XOw$lambda$8$1$0;
               var189 = var169;
               Object value$iv = var196;
               $this$cache$iv.updateRememberedValue(value$iv);
               var196 = (Function1)value$iv;
            }

            var86 = var196;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var189 = BlurKt.blur_F8QBwvs/* $VF was: blur-F8QBwvs */(
                  GraphicsLayerModifierKt.graphicsLayer(var189, var86),
                  glowRadius,
                  BlurredEdgeTreatment.Companion.getUnbounded___Goahg/* $VF was: getUnbounded---Goahg */()
               )
               .then(room);
            ComposerKt.sourceInformationMarkerStart($composerx, 1134887842, "CC(remember):PlayerLyrics.kt#9igjgp");
            $this$cache$iv = $composerx;
            invalid$ivxxxxx = false;
            $i$f$cachex = 0;
            it$ivxx = $this$cache$iv.rememberedValue();
            var63/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
            if (it$ivxx == Composer.Companion.getEmpty()) {
               Modifier var170 = var189;
               int var174/* $VF was: $i$a$-cache-PlayerLyricsKt$SweptLyricLine$1$3 */ = 0;
               var196 = PlayerLyricsKt::SweptLyricLine_ZQT0XOw$lambda$8$2$0;
               var189 = var170;
               Object value$iv = var196;
               $this$cache$iv.updateRememberedValue(value$iv);
               var196 = (Function1)value$iv;
            } else {
               var196 = (Function1)it$ivxx;
            }

            var86 = var196;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var189 = GraphicsLayerModifierKt.graphicsLayer(var189, var86);
            ComposerKt.sourceInformationMarkerStart($composerx, 1134891582, "CC(remember):PlayerLyrics.kt#9igjgp");
            $this$cache$iv = $composerx;
            invalid$ivxxxxx = $composer.changed(layout$delegate)
               | $composer.changedInstance(line)
               | $composer.changed(drawnAt)
               | ($dirty & 1879048192) == 536870912
               | $composer.changedInstance(growth);
            $i$f$cachex = 0;
            it$ivxx = $this$cache$iv.rememberedValue();
            var63/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
            if (!invalid$ivxxxxx && it$ivxx != Composer.Companion.getEmpty()) {
               var196 = (Function1)it$ivxx;
            } else {
               Modifier var171 = var189;
               int var176/* $VF was: $i$a$-cache-PlayerLyricsKt$SweptLyricLine$1$4 */ = 0;
               var196 = PlayerLyricsKt::SweptLyricLine_ZQT0XOw$lambda$8$3$0;
               var189 = var171;
               Object value$iv = var196;
               $this$cache$iv.updateRememberedValue(value$iv);
               var196 = (Function1)value$iv;
            }

            var86 = var196;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var58 = DrawModifierKt.drawWithContent(var189, var86);
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               var55,
               var58,
               var56,
               0L,
               null,
               null,
               null,
               0L,
               null,
               null,
               0L,
               overflow,
               false,
               maxLines,
               0,
               null,
               style,
               $composerx,
               384,
               112 & $dirty >> 15 | 7168 & $dirty >> 6 | 3670016 & $dirty << 12,
               55288
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(822712535);
            $composerx.endReplaceGroup();
         }

         var55 = line.getText();
         var56 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         Function1 var194 = riseAgainst;
         Modifier var204 = Modifier.Companion;
         ComposerKt.sourceInformationMarkerStart($composerx, 1134935689, "CC(remember):PlayerLyrics.kt#9igjgp");
         $this$cache$iv = $composerx;
         invalid$ivxxxxx = ($dirty1 & 14) == 4;
         $i$f$cachex = 0;
         it$ivxx = $this$cache$iv.rememberedValue();
         var63/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
         Object var205;
         if (!invalid$ivxxxxx && it$ivxx != Composer.Companion.getEmpty()) {
            var205 = it$ivxx;
         } else {
            Modifier var168 = var204;
            Function1 var172 = riseAgainst;
            int var177/* $VF was: $i$a$-cache-PlayerLyricsKt$SweptLyricLine$1$5 */ = 0;
            Function1 var87 = PlayerLyricsKt::SweptLyricLine_ZQT0XOw$lambda$8$4$0;
            var194 = var172;
            var204 = var168;
            Object value$iv = var87;
            $this$cache$iv.updateRememberedValue(value$iv);
            var205 = value$iv;
         }

         var86 = (Function1)var205;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         var58 = (Modifier)var194.invoke(GraphicsLayerModifierKt.graphicsLayer(var204, var86).then(room).then(sweep));
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var55,
            var58,
            var56,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            overflow,
            false,
            maxLines,
            0,
            null,
            style,
            $composerx,
            384,
            112 & $dirty >> 15 | 7168 & $dirty >> 6 | 3670016 & $dirty << 12,
            55288
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd((Composer)it$ivx);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var195 = $composer.endRestartGroup();
      if (var195 != null) {
         var195.updateScope(PlayerLyricsKt::SweptLyricLine_ZQT0XOw$lambda$9);
      }
   }

   private static final void glowGrown(
      ContentDrawScope $this$glowGrown, TextLayoutResult layout, LyricLine line, long positionMs, float inset, float peak, CharGrowth growth
   ) {
      if (line.isGrowing(positionMs)) {
         float em = $this$glowGrown.toPx__R2X_6o/* $VF was: toPx--R2X_6o */(
            layout.getLayoutInput().getStyle().getFontSize_XSAIIZE/* $VF was: getFontSize-XSAIIZE */()
         );
         int length = layout.getLayoutInput().getText().length();

         for (GrowingWord word : line.getGrowingWords()) {
            if (positionMs >= word.getStartMs() && positionMs <= word.getRestsAtMs()) {
               IntRange span = line.getWordSpans().get(word.getIndex());
               float fall = line.wordFall(word.getIndex(), positionMs);
               int char = span.getFirst();
               int var15 = Math.min(span.getLast(), length - 1);
               if (char <= var15) {
                  while (true) {
                     word.sampleInto(char - span.getFirst(), positionMs, growth);
                     if (!(growth.getBloom() <= 0.01F)) {
                        int visualLine = layout.getLineForOffset(char);
                        float from = xOn(layout, char, visualLine, inset);
                        float to = xOn(layout, char + 1, visualLine, inset);
                        if (!(to <= from)) {
                           float dx = growth.getShift() * em;
                           float dy = -growth.getRise() * peak * fall;
                           float rowTop = layout.getLineTop(visualLine) + inset;
                           float bottom = layout.getLineBottom(visualLine) + inset;
                           float overhang = (to - from) * (growth.getScale() - 1.0F) / 2.0F;
                           DrawScope $this$clipRect_u2drOu3jXo_u24default$iv = $this$glowGrown;
                           float left$iv = from - overhang + dx;
                           float top$iv = rowTop - peak * 3.0F;
                           float right$iv = to + overhang + dx;
                           float bottom$iv = bottom;
                           int var29/* $VF was: $v$c$androidx-compose-ui-graphics-ClipOp$-clipOp$0$iv */ = ClipOp.Companion
                              .getIntersect_rtfAjoo/* $VF was: getIntersect-rtfAjoo */();
                           int var30/* $VF was: $i$f$clipRect-rOu3jXo */ = 0;
                           DrawScope $this$withTransform$iv$iv = $this$clipRect_u2drOu3jXo_u24default$iv;
                           int $i$f$withTransform = 0;
                           DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$withTransform$iv$iv.getDrawContext();
                           int var34/* $VF was: $i$a$-with-DrawScopeKt$withTransform$1$iv$iv */ = 0;
                           long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
                           $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();

                           try {
                              DrawTransform $this$clipRect_rOu3jXo_u24lambda_u240$iv = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
                              int var38/* $VF was: $i$a$-withTransform-DrawScopeKt$clipRect$1$iv */ = 0;
                              $this$clipRect_rOu3jXo_u24lambda_u240$iv.clipRect_N_I0leg/* $VF was: clipRect-N_I0leg */(
                                 left$iv, top$iv, right$iv, bottom$iv, var29/* $VF was: $v$c$androidx-compose-ui-graphics-ClipOp$-clipOp$0$iv */
                              );
                              DrawScope $this$glowGrown_u24lambda_u240 = $this$withTransform$iv$iv;
                              int var40/* $VF was: $i$a$-clipRect-rOu3jXo$default-PlayerLyricsKt$glowGrown$1 */ = 0;
                              DrawScope $this$translate$iv = $this$glowGrown_u24lambda_u240;
                              float left$ivx = dx;
                              float top$ivx = dy;
                              int $i$f$translate = 0;
                              $this$translate$iv.getDrawContext().getTransform().translate(left$ivx, top$ivx);

                              try {
                                 DrawScope $this$glowGrown_u24lambda_u240_u240 = $this$translate$iv;
                                 int var46/* $VF was: $i$a$-translate-PlayerLyricsKt$glowGrown$1$1 */ = 0;
                                 DrawScope $this$scale_u2dFgt4K4Q$iv = $this$glowGrown_u24lambda_u240_u240;
                                 float scaleX$iv = growth.getScale();
                                 float scaleY$iv = growth.getScale();
                                 float x$iv = (from + to) / 2.0F;
                                 float y$iv = (rowTop + bottom) / 2.0F;
                                 int $i$f$Offset = 0;
                                 float $this$withTransform$iv$ivx = x$iv;
                                 float val2$iv$iv = y$iv;
                                 int $i$f$packFloats = 0;
                                 long v1$iv$iv = Float.floatToRawIntBits($this$withTransform$iv$ivx);
                                 long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
                                 long var60 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);
                                 $i$f$Offset = 0;
                                 DrawScope $this$withTransform$iv$ivxx = $this$scale_u2dFgt4K4Q$iv;
                                 int $i$f$withTransformx = 0;
                                 DrawContext $this$withTransform_u24lambda_u240$iv$ivx = $this$withTransform$iv$ivxx.getDrawContext();
                                 int var62/* $VF was: $i$a$-with-DrawScopeKt$withTransform$1$iv$ivx */ = 0;
                                 long previousSize$iv$ivx = $this$withTransform_u24lambda_u240$iv$ivx.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
                                 $this$withTransform_u24lambda_u240$iv$ivx.getCanvas().save();

                                 try {
                                    DrawTransform $this$scale_Fgt4K4Q_u24lambda_u240$iv = $this$withTransform_u24lambda_u240$iv$ivx.getTransform();
                                    int var66/* $VF was: $i$a$-withTransform-DrawScopeKt$scale$1$iv */ = 0;
                                    $this$scale_Fgt4K4Q_u24lambda_u240$iv.scale_0AR0LA0/* $VF was: scale-0AR0LA0 */(scaleX$iv, scaleY$iv, var60);
                                    int var68/* $VF was: $i$a$-scale-Fgt4K4Q-PlayerLyricsKt$glowGrown$1$1$1 */ = 0;
                                    $this$glowGrown.drawContent();
                                 } finally {
                                    $this$withTransform_u24lambda_u240$iv$ivx.getCanvas().restore();
                                    $this$withTransform_u24lambda_u240$iv$ivx.setSize_uvyYCjk/* $VF was: setSize-uvyYCjk */(previousSize$iv$ivx);
                                 }
                              } finally {
                                 $this$translate$iv.getDrawContext().getTransform().translate(-left$ivx, -top$ivx);
                              }

                              DrawScope.drawRect_n_J9OG0$default/* $VF was: drawRect-n-J9OG0$default */(
                                 $this$glowGrown_u24lambda_u240,
                                 Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                                    Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), growth.getBloom(), 0.0F, 0.0F, 0.0F, 14, null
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
                           } finally {
                              $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                              $this$withTransform_u24lambda_u240$iv$iv.setSize_uvyYCjk/* $VF was: setSize-uvyYCjk */(previousSize$iv$iv);
                           }
                        }
                     }

                     if (char == var15) {
                        break;
                     }

                     char++;
                  }
               }
            }
         }
      }
   }

   private static final void riseWith(
      ContentDrawScope $this$riseWith, TextLayoutResult layout, LyricLine line, long positionMs, float inset, float peak, CharGrowth growth
   ) {
      if (!line.isLifted(positionMs)) {
         $this$riseWith.drawContent();
      } else {
         float em = $this$riseWith.toPx__R2X_6o/* $VF was: toPx--R2X_6o */(
            layout.getLayoutInput().getStyle().getFontSize_XSAIIZE/* $VF was: getFontSize-XSAIIZE */()
         );
         int visualLine = 0;

         for (int var10 = layout.getLineCount(); visualLine < var10; visualLine++) {
            int lineStart = layout.getLineStart(visualLine);
            int lineEnd = layout.getLineEnd(visualLine, true);
            float top = layout.getLineTop(visualLine) + inset;
            float bottom = layout.getLineBottom(visualLine) + inset;
            int at = lineStart;
            float edge = layout.getLineLeft(visualLine) + inset;
            int index = 0;

            for (int var18 = line.getWords().size(); index < var18; index++) {
               IntRange span = line.getWordSpans().get(index);
               int start = Math.max(span.getFirst(), lineStart);
               int end = Math.min(span.getLast() + 1, lineEnd);
               if (start < end) {
                  GrowingWord var10000 = line.growingAt(index);
                  if (var10000 != null) {
                     GrowingWord from = var10000;
                     GrowingWord it = from;
                     int var26/* $VF was: $i$a$-takeIf-PlayerLyricsKt$riseWith$held$1 */ = 0;
                     long var27 = it.getStartMs();
                     var10000 = (positionMs <= it.getRestsAtMs() ? var27 <= positionMs : false) ? from : null;
                  } else {
                     var10000 = null;
                  }

                  GrowingWord held = var10000;
                  float lift = line.wordLift(index, positionMs);
                  if (held != null || !(lift <= 0.01F)) {
                     float from = xOn(layout, start, visualLine, inset);
                     float to = xOn(layout, end, visualLine, inset);
                     if (!(to <= from)) {
                        if (start > at) {
                           sliceRisen($this$riseWith, edge, top, from, bottom, 0.0F);
                        }

                        if (held != null) {
                           growEach($this$riseWith, layout, held, line, positionMs, visualLine, start, end, top, bottom, inset, peak, em, growth);
                        } else {
                           sliceRisen($this$riseWith, from, top - peak, to, bottom, -lift * peak);
                        }

                        at = end;
                        edge = to;
                     }
                  }
               }
            }

            if (at < lineEnd) {
               sliceRisen($this$riseWith, edge, top, layout.getLineRight(visualLine) + inset, bottom, 0.0F);
            }
         }
      }
   }

   private static final void growEach(
      ContentDrawScope $this$growEach,
      TextLayoutResult layout,
      GrowingWord word,
      LyricLine line,
      long positionMs,
      int visualLine,
      int start,
      int end,
      float top,
      float bottom,
      float inset,
      float peak,
      float em,
      CharGrowth growth
   ) {
      float fall = line.wordFall(word.getIndex(), positionMs);
      int first = line.getWordSpans().get(word.getIndex()).getFirst();
      float ceiling = top - peak * 3.0F;
      float middle = (top + bottom) / 2.0F;

      for (int char = start; char < end; char++) {
         word.sampleInto(char - first, positionMs, growth);
         float from = xOn(layout, char, visualLine, inset);
         float to = xOn(layout, char + 1, visualLine, inset);
         if (!(to <= from)) {
            float dx = growth.getShift() * em;
            float dy = -growth.getRise() * peak * fall;
            float overhang = (to - from) * (growth.getScale() - 1.0F) / 2.0F;
            PlayerPlatformUi_jvmKt.clipShiftedDown(
               $this$growEach, from - overhang + dx, ceiling, to + overhang + dx, bottom, dy, PlayerLyricsKt::growEach$lambda$0
            );
         }
      }
   }

   private static final float xOn(TextLayoutResult $this$xOn, int offset, int visualLine, float inset) {
      float left = $this$xOn.getLineLeft(visualLine) + inset;
      float right = $this$xOn.getLineRight(visualLine) + inset;
      return offset <= $this$xOn.getLineStart(visualLine)
         ? left
         : (offset >= $this$xOn.getLineEnd(visualLine, true) ? right : RangesKt.coerceIn($this$xOn.getHorizontalPosition(offset, true) + inset, left, right));
   }

   private static final void sliceRisen(ContentDrawScope $this$sliceRisen, float from, float top, float to, float bottom, float dy) {
      if (!(to <= from)) {
         PlayerPlatformUi_jvmKt.clipShiftedDown($this$sliceRisen, from, top, to, bottom, dy, PlayerLyricsKt::sliceRisen$lambda$0);
      }
   }

   private static final float horizontalAt(TextLayoutResult layout, float chars, int visualLine, List<IntRange> spans) {
      int lineStart = layout.getLineStart(visualLine);
      int lineEnd = layout.getLineEnd(visualLine, true);
      Iterable $this$firstOrNull$iv = spans;
      int $i$f$firstOrNull = 0;
      Iterator next = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (!next.hasNext()) {
            var10000 = null;
            break;
         }

         Object element$iv = next.next();
         IntRange it = (IntRange)element$iv;
         int var12/* $VF was: $i$a$-firstOrNull-PlayerLyricsKt$horizontalAt$word$1 */ = 0;
         if (chars >= it.getFirst() && chars < it.getLast() + 1) {
            var10000 = element$iv;
            break;
         }
      }

      IntRange word = (IntRange)var10000;
      if (word != null && word.getFirst() >= lineStart && word.getLast() + 1 <= lineEnd) {
         float from = xOn(layout, word.getFirst(), visualLine, 0.0F);
         float to = xOn(layout, word.getLast() + 1, visualLine, 0.0F);
         return from + (to - from) * (chars - word.getFirst()) / (word.getLast() + 1 - word.getFirst());
      } else {
         int index = RangesKt.coerceIn((int)chars, lineStart, lineEnd);
         float here = xOn(layout, index, visualLine, 0.0F);
         float nextx = xOn(layout, RangesKt.coerceAtMost(index + 1, lineEnd), visualLine, 0.0F);
         return here + (nextx - here) * (chars - index);
      }
   }

   private static final void sweepTo(ContentDrawScope $this$sweepTo, TextLayoutResult layout, float revealedChars, List<IntRange> spans, boolean feather) {
      if (!(revealedChars <= 0.0F)) {
         if (revealedChars >= layout.getLayoutInput().getText().length()) {
            $this$sweepTo.drawContent();
         } else {
            int visualLine = 0;

            for (int var6 = layout.getLineCount(); visualLine < var6; visualLine++) {
               int start = layout.getLineStart(visualLine);
               if (revealedChars <= start) {
                  return;
               }

               int end = layout.getLineEnd(visualLine, true);
               boolean cut = revealedChars < end;
               float right = cut ? horizontalAt(layout, revealedChars, visualLine, spans) : layout.getLineRight(visualLine);
               float top = layout.getLineTop(visualLine);
               float bottom = layout.getLineBottom(visualLine);
               DrawScope $this$clipRect_u2drOu3jXo_u24default$iv = $this$sweepTo;
               float left$iv = layout.getLineLeft(visualLine);
               float top$iv = top;
               float right$iv = right;
               float bottom$iv = bottom;
               int var18/* $VF was: $v$c$androidx-compose-ui-graphics-ClipOp$-clipOp$0$iv */ = ClipOp.Companion
                  .getIntersect_rtfAjoo/* $VF was: getIntersect-rtfAjoo */();
               int var19/* $VF was: $i$f$clipRect-rOu3jXo */ = 0;
               DrawScope $this$withTransform$iv$iv = $this$clipRect_u2drOu3jXo_u24default$iv;
               int $i$f$withTransform = 0;
               DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$withTransform$iv$iv.getDrawContext();
               int var23/* $VF was: $i$a$-with-DrawScopeKt$withTransform$1$iv$iv */ = 0;
               long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
               $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();

               try {
                  DrawTransform $this$clipRect_rOu3jXo_u24lambda_u240$iv = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
                  int var27/* $VF was: $i$a$-withTransform-DrawScopeKt$clipRect$1$iv */ = 0;
                  $this$clipRect_rOu3jXo_u24lambda_u240$iv.clipRect_N_I0leg/* $VF was: clipRect-N_I0leg */(
                     left$iv, top$iv, right$iv, bottom$iv, var18/* $VF was: $v$c$androidx-compose-ui-graphics-ClipOp$-clipOp$0$iv */
                  );
                  int var29/* $VF was: $i$a$-clipRect-rOu3jXo$default-PlayerLyricsKt$sweepTo$1 */ = 0;
                  $this$sweepTo.drawContent();
               } finally {
                  $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                  $this$withTransform_u24lambda_u240$iv$iv.setSize_uvyYCjk/* $VF was: setSize-uvyYCjk */(previousSize$iv$iv);
               }

               if (feather && cut) {
                  $this$clipRect_u2drOu3jXo_u24default$iv = $this$sweepTo;
                  top$iv = top;
                  bottom$iv = bottom;
                  left$iv = 0.0F;
                  long var46/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv$iv */ = $this$clipRect_u2drOu3jXo_u24default$iv.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
                  $i$f$withTransform = 0;
                  long value$iv$iv$iv = var46/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv$iv */;
                  int $i$f$unpackFloat1 = 0;
                  int bits$iv$iv$iv$iv = (int)(value$iv$iv$iv >> 32);
                  int $i$f$floatFromBits = 0;
                  right$iv = Float.intBitsToFloat(bits$iv$iv$iv$iv);
                  var18/* $VF was: $v$c$androidx-compose-ui-graphics-ClipOp$-clipOp$0$iv */ = ClipOp.Companion
                     .getIntersect_rtfAjoo/* $VF was: getIntersect-rtfAjoo */();
                  int var55/* $VF was: $i$f$clipRect-rOu3jXox */ = 0;
                  DrawScope $this$withTransform$iv$ivx = $this$clipRect_u2drOu3jXo_u24default$iv;
                  int $i$f$withTransformx = 0;
                  DrawContext $this$withTransform_u24lambda_u240$iv$ivx = $this$withTransform$iv$ivx.getDrawContext();
                  $i$f$withTransform = 0;
                  long previousSize$iv$ivx = $this$withTransform_u24lambda_u240$iv$ivx.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
                  $this$withTransform_u24lambda_u240$iv$ivx.getCanvas().save();

                  try {
                     DrawTransform $this$clipRect_rOu3jXo_u24lambda_u240$iv = $this$withTransform_u24lambda_u240$iv$ivx.getTransform();
                     bits$iv$iv$iv$iv = 0;
                     $this$clipRect_rOu3jXo_u24lambda_u240$iv.clipRect_N_I0leg/* $VF was: clipRect-N_I0leg */(
                        left$iv, top$iv, right$iv, bottom$iv, var18/* $VF was: $v$c$androidx-compose-ui-graphics-ClipOp$-clipOp$0$iv */
                     );
                     DrawScope $this$sweepTo_u24lambda_u241 = $this$withTransform$iv$ivx;
                     int var32/* $VF was: $i$a$-clipRect-rOu3jXo$default-PlayerLyricsKt$sweepTo$2 */ = 0;
                     androidx.compose.ui.graphics.Brush.Companion var10001 = Brush.Companion;
                     Pair[] var33 = new Pair[]{
                        TuplesKt.to(0.0F, Color.box_impl/* $VF was: box-impl */(Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */())),
                        TuplesKt.to(1.0F, Color.box_impl/* $VF was: box-impl */(Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */()))
                     };
                     DrawScope.drawRect_AsUm42w$default/* $VF was: drawRect-AsUm42w$default */(
                        $this$sweepTo_u24lambda_u241,
                        androidx.compose.ui.graphics.Brush.Companion.horizontalGradient_8A_3gB4$default/* $VF was: horizontalGradient-8A-3gB4$default */(
                           var10001,
                           var33,
                           RangesKt.coerceAtLeast(
                              right - $this$sweepTo_u24lambda_u241.toPx_0680j_4/* $VF was: toPx-0680j_4 */(WIPE_FEATHER), layout.getLineLeft(visualLine)
                           ),
                           right,
                           0,
                           8,
                           null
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
                  } finally {
                     $this$withTransform_u24lambda_u240$iv$ivx.getCanvas().restore();
                     $this$withTransform_u24lambda_u240$iv$ivx.setSize_uvyYCjk/* $VF was: setSize-uvyYCjk */(previousSize$iv$ivx);
                  }
               }
            }
         }
      }
   }

   @FunctionKeyMeta(key = 725302408, startOffset = 66314, endOffset = 67942)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void TranslationToggleButton(
      @NotNull LyricsTranslationUiState state,
      boolean showingTranslation,
      boolean enabled,
      @NotNull Function0<Unit> onClick,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(state, "state");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(725302408);
      ComposerKt.sourceInformation(
         $composer, "C(TranslationToggleButton)N(state,showingTranslation,enabled,onClick)1533@66774L111,1544@67135L39,1537@66890L1050:PlayerLyrics.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= (($changed & 8) == 0 ? $composer.changed(state) : $composer.changedInstance(state)) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(showingTranslation) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(enabled) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(725302408, $dirty, -1, "com.music.bitchord.ui.player.TranslationToggleButton (PlayerLyrics.kt:1526)");
         }

         boolean active = showingTranslation || state instanceof LyricsTranslationUiState.Loading;
         long tint = !enabled || state instanceof LyricsTranslationUiState.SameLanguage
            ? Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.42F, 0.0F, 0.0F, 0.0F, 14, null
            )
            : (
               active
                  ? Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */()
                  : Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.78F, 0.0F, 0.0F, 0.0F, 14, null
                  )
            );
         State discAlpha$delegate = AnimateAsStateKt.animateFloatAsState(active ? 0.34F : 0.18F, null, 0.0F, "translateDisc", null, $composer, 3072, 22);
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 34;
         int $i$f$getDp = 0;
         Modifier modifier$iv = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            ClipKt.clip(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
               RoundedCornerShapeKt.getCircleShape()
            ),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
               TranslationToggleButton$lambda$0(discAlpha$delegate),
               0.0F,
               0.0F,
               0.0F,
               14,
               null
            ),
            null,
            2,
            null
         );
         ComposerKt.sourceInformationMarkerStart($composer, 1230938447, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer $composer$iv = $composer;
         boolean invalid$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv = $composer$iv.rememberedValue();
         int var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var62;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var19/* $VF was: $i$a$-cache-PlayerLyricsKt$TranslationToggleButton$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            $composer$iv.updateRememberedValue(value$iv);
            var62 = value$iv;
         } else {
            var62 = it$iv;
         }

         MutableInteractionSource var50 = (MutableInteractionSource)var62;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource var48 = var50;
         modifier$iv = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
            modifier$iv, var48, null, enabled, null, null, onClick, 24, null
         );
         Alignment var49 = Alignment.Companion.getCenter();
         $composer$iv = $composer;
         invalid$iv = (boolean)48;
         $i$f$cache = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$iv = false;
         it$iv = BoxKt.maybeCachedBoxMeasurePolicy(var49, propagateMinConstraints$iv);
         Modifier var56 = modifier$iv;
         MeasurePolicy var58 = (MeasurePolicy)it$iv;
         Composer $composer$iv$iv = $composer$iv;
         int $changed$iv$iv = 112 & invalid$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var56);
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
         int var31/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var58, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var34/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & invalid$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$TranslationToggleButton_u24lambda_u242 = BoxScopeInstance.INSTANCE;
         int var38/* $VF was: $i$a$-Box-PlayerLyricsKt$TranslationToggleButton$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1438615697, "C:PlayerLyrics.kt#weqrxu");
         if (state instanceof LyricsTranslationUiState.Loading) {
            $composerx.startReplaceGroup(1438648959);
            ComposerKt.sourceInformation($composerx, "1551@67383L157");
            Modifier var63 = Modifier.Companion;
            int $this$dp$ivx = 16;
            int $i$f$getDpx = 0;
            var63 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var63, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
            double $this$dp$ivxx = 1.7;
            int $i$f$getDpxx = 0;
            ProgressIndicatorKt.CircularProgressIndicator_LxG7B9w/* $VF was: CircularProgressIndicator-LxG7B9w */(
               var63, tint, Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$ivxx), 0L, 0, $composerx, 390, 24
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(1438853714);
            ComposerKt.sourceInformation($composerx, "1559@67668L163,1557@67570L354");
            ImageVector var59 = TranslateKt.getTranslate(Rounded.INSTANCE);
            String var60 = StringResourcesKt.stringResource(
               showingTranslation
                  ? String1_commonMainKt.getShow_original_lyrics(Res.string.INSTANCE)
                  : String1_commonMainKt.getTranslate_lyrics(Res.string.INSTANCE),
               $composerx,
               0
            );
            Modifier var65 = Modifier.Companion;
            int $this$dp$ivx = 19;
            int $i$f$getDpx = 0;
            Modifier var61 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var65, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var59, var60, var61, tint, $composerx, 384, 0);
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

      ScopeUpdateScope var66 = $composer.endRestartGroup();
      if (var66 != null) {
         var66.updateScope(PlayerLyricsKt::TranslationToggleButton$lambda$3);
      }
   }

   @FunctionKeyMeta(key = -1460882374, startOffset = 68059, endOffset = 69688)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void RomanizationToggleButton(
      @NotNull LyricsTranslationUiState state,
      boolean showingRomanization,
      boolean enabled,
      @NotNull Function0<Unit> onClick,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(state, "state");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(-1460882374);
      ComposerKt.sourceInformation(
         $composer,
         "C(RomanizationToggleButton)N(state,showingRomanization,enabled,onClick)1584@68522L110,1595@68882L39,1588@68637L1049:PlayerLyrics.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= (($changed & 8) == 0 ? $composer.changed(state) : $composer.changedInstance(state)) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(showingRomanization) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(enabled) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1460882374, $dirty, -1, "com.music.bitchord.ui.player.RomanizationToggleButton (PlayerLyrics.kt:1577)");
         }

         boolean active = showingRomanization || state instanceof LyricsTranslationUiState.Loading;
         long tint = !enabled || state instanceof LyricsTranslationUiState.SameLanguage
            ? Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.42F, 0.0F, 0.0F, 0.0F, 14, null
            )
            : (
               active
                  ? Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */()
                  : Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.78F, 0.0F, 0.0F, 0.0F, 14, null
                  )
            );
         State discAlpha$delegate = AnimateAsStateKt.animateFloatAsState(active ? 0.34F : 0.18F, null, 0.0F, "romanizeDisc", null, $composer, 3072, 22);
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 34;
         int $i$f$getDp = 0;
         Modifier modifier$iv = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            ClipKt.clip(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
               RoundedCornerShapeKt.getCircleShape()
            ),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
               RomanizationToggleButton$lambda$0(discAlpha$delegate),
               0.0F,
               0.0F,
               0.0F,
               14,
               null
            ),
            null,
            2,
            null
         );
         ComposerKt.sourceInformationMarkerStart($composer, 546370753, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer $composer$iv = $composer;
         boolean invalid$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv = $composer$iv.rememberedValue();
         int var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var62;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var19/* $VF was: $i$a$-cache-PlayerLyricsKt$RomanizationToggleButton$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            $composer$iv.updateRememberedValue(value$iv);
            var62 = value$iv;
         } else {
            var62 = it$iv;
         }

         MutableInteractionSource var50 = (MutableInteractionSource)var62;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource var48 = var50;
         modifier$iv = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
            modifier$iv, var48, null, enabled, null, null, onClick, 24, null
         );
         Alignment var49 = Alignment.Companion.getCenter();
         $composer$iv = $composer;
         invalid$iv = (boolean)48;
         $i$f$cache = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$iv = false;
         it$iv = BoxKt.maybeCachedBoxMeasurePolicy(var49, propagateMinConstraints$iv);
         Modifier var56 = modifier$iv;
         MeasurePolicy var58 = (MeasurePolicy)it$iv;
         Composer $composer$iv$iv = $composer$iv;
         int $changed$iv$iv = 112 & invalid$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var56);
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
         int var31/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var58, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var34/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & invalid$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$RomanizationToggleButton_u24lambda_u242 = BoxScopeInstance.INSTANCE;
         int var38/* $VF was: $i$a$-Box-PlayerLyricsKt$RomanizationToggleButton$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -387202996, "C:PlayerLyrics.kt#weqrxu");
         if (state instanceof LyricsTranslationUiState.Loading) {
            $composerx.startReplaceGroup(-387169703);
            ComposerKt.sourceInformation($composerx, "1602@69130L157");
            Modifier var63 = Modifier.Companion;
            int $this$dp$ivx = 16;
            int $i$f$getDpx = 0;
            var63 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var63, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
            double $this$dp$ivxx = 1.7;
            int $i$f$getDpxx = 0;
            ProgressIndicatorKt.CircularProgressIndicator_LxG7B9w/* $VF was: CircularProgressIndicator-LxG7B9w */(
               var63, tint, Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$ivxx), 0L, 0, $composerx, 390, 24
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-386964979);
            ComposerKt.sourceInformation($composerx, "1610@69414L163,1608@69317L353");
            ImageVector var59 = LanguageKt.getLanguage(Rounded.INSTANCE);
            String var60 = StringResourcesKt.stringResource(
               showingRomanization
                  ? String1_commonMainKt.getShow_original_lyrics(Res.string.INSTANCE)
                  : String1_commonMainKt.getRomanize_lyrics(Res.string.INSTANCE),
               $composerx,
               0
            );
            Modifier var65 = Modifier.Companion;
            int $this$dp$ivx = 19;
            int $i$f$getDpx = 0;
            Modifier var61 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var65, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var59, var60, var61, tint, $composerx, 384, 0);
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

      ScopeUpdateScope var66 = $composer.endRestartGroup();
      if (var66 != null) {
         var66.updateScope(PlayerLyricsKt::RomanizationToggleButton$lambda$3);
      }
   }

   @FunctionKeyMeta(key = 1610923536, startOffset = 70107, endOffset = 71500)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   public static final void LyricsTranslationMotion(
      final int trigger,
      final boolean reduceMotion,
      @Nullable Modifier modifier,
      @NotNull Function3<? super State<Float>, ? super Composer, ? super Integer, Unit> content,
      @Nullable Composer $composer,
      int $changed,
      int var6
   ) {
      Intrinsics.checkNotNullParameter(content, "content");
      $composer = $composer.startRestartGroup(1610923536);
      ComposerKt.sourceInformation(
         $composer,
         "C(LyricsTranslationMotion)N(trigger,reduceMotion,modifier,content)1635@70289L27,1636@70338L22,1639@70546L39,1640@70640L434,1640@70590L484,1654@71080L418:PlayerLyrics.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(trigger) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(reduceMotion) ? 32 : 16;
      }

      if ((var6 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(modifier) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(content) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if ((var6 & 4) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1610923536, $dirty, -1, "com.music.bitchord.ui.player.LyricsTranslationMotion (PlayerLyrics.kt:1634)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, 1909297387, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer consumedTrigger$delegate = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = consumedTrigger$delegate.rememberedValue();
         int var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var15/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsTranslationMotion$progress$1 */ = 0;
            Object value$iv = AnimatableKt.Animatable$default(1.0F, 0.0F, 2, null);
            consumedTrigger$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         Animatable foreground = (Animatable)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final Animatable progress = foreground;
         final boolean foregroundx = ForegroundStateKt.rememberIsForeground($composer, 0);
         ComposerKt.sourceInformationMarkerStart($composer, 1909305623, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var53 = $composer;
         it$iv = false;
         var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object it$ivx = var53.rememberedValue();
         int var16/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (it$ivx == Composer.Companion.getEmpty()) {
            int var17/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsTranslationMotion$consumedTrigger$2 */ = 0;
            Object value$iv = SnapshotIntStateKt.mutableIntStateOf(trigger);
            var53.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$ivx;
         }

         MutableIntState var50 = (MutableIntState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableIntState consumedTrigger$delegatex = var50;
         Integer var73 = trigger;
         Boolean var10001 = reduceMotion;
         Boolean var10002 = foregroundx;
         ComposerKt.sourceInformationMarkerStart($composer, 1909309026, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var54 = $composer;
         it$iv = ($dirty & 14) == 4 | ($dirty & 112) == 32 | $composer.changed(foregroundx) | $composer.changedInstance(progress);
         var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         it$ivx = var54.rememberedValue();
         var16/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var10003;
         if (!it$iv && it$ivx != Composer.Companion.getEmpty()) {
            var10003 = it$ivx;
         } else {
            Boolean var45 = var10002;
            Boolean var44 = var10001;
            Integer var43 = var73;
            int var68/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsTranslationMotion$1 */ = 0;
            Function2 var46 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int I$0;
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  boolean changed;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        changed = trigger != PlayerLyricsKt.LyricsTranslationMotion$lambda$2(consumedTrigger$delegate);
                        PlayerLyricsKt.LyricsTranslationMotion$lambda$3(consumedTrigger$delegate, trigger);
                        if (changed == 0 || trigger <= 0 || reduceMotion || !foreground) {
                           Animatable var7 = progress;
                           Float var9 = Boxing.boxFloat(1.0F);
                           Continuation var11 = this;
                           this.I$0 = changed;
                           this.label = 1;
                           if (var7.snapTo(var9, var11) == var3) {
                              return var3;
                           }

                           return Unit.INSTANCE;
                        }

                        Animatable var10000x = progress;
                        Float var10001x = Boxing.boxFloat(0.0F);
                        Continuation var10002x = this;
                        this.I$0 = changed;
                        this.label = 2;
                        if (var10000x.snapTo(var10001x, var10002x) == var3) {
                           return var3;
                        }
                        break;
                     case 1:
                        changed = (boolean)this.I$0;
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                     case 2:
                        changed = (boolean)this.I$0;
                        ResultKt.throwOnFailure($result);
                        break;
                     case 3:
                        changed = (boolean)this.I$0;
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  Animatable var6x = progress;
                  Float var8 = Boxing.boxFloat(1.0F);
                  AnimationSpec var10 = AnimationSpecKt.tween$default(540, 0, EasingKt.getLinearEasing(), 2, null);
                  Continuation var10005 = this;
                  this.I$0 = changed;
                  this.label = 3;
                  return Animatable.animateTo$default(var6x, var8, var10, null, null, var10005, 12, null) == var3 ? var3 : Unit.INSTANCE;
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return new <anonymous constructor>((int)$completion);
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            });
            var73 = var43;
            var10001 = var44;
            var10002 = var45;
            Object value$iv = var46;
            var54.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         Function2 var51 = (Function2)var10003;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var73, var10001, var10002, var51, $composer, 14 & $dirty | 112 & $dirty);
         Modifier var52 = modifier;
         Composer var61 = $composer;
         it$ivx = 14 & $dirty >> 6;
         var16/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var61, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         it$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, (boolean)it$iv);
         Modifier var71 = var52;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var61;
         int $changed$iv$iv = 112 & it$ivx << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var71);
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
         int var31/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var34/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & it$ivx >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$LyricsTranslationMotion_u24lambda_u245 = BoxScopeInstance.INSTANCE;
         int var38/* $VF was: $i$a$-Box-PlayerLyricsKt$LyricsTranslationMotion$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1318573372, "C1659@71411L81:PlayerLyrics.kt#weqrxu");
         State var39 = progress.asState();
         Function3 var41 = content;
         int var42/* $VF was: $i$a$-takeIf-PlayerLyricsKt$LyricsTranslationMotion$2$1 */ = 0;
         var41.invoke(Boolean.valueOf(!reduceMotion && foregroundx && trigger > 0) ? var39 : null, $composerx, 112 & $dirty >> 6);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var61);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var74 = $composer.endRestartGroup();
      if (var74 != null) {
         var74.updateScope(PlayerLyricsKt::LyricsTranslationMotion$lambda$6);
      }
   }

   private static final Modifier lyricParticles_eqLRuRQ/* $VF was: lyricParticles-eqLRuRQ */(
      Modifier $this$lyricParticles_u2deqLRuRQ, TextLayoutResult layout, State<Float> progress, float room
   ) {
      return layout != null && progress != null
         ? DrawModifierKt.drawWithCache($this$lyricParticles_u2deqLRuRQ, PlayerLyricsKt::lyricParticles_eqLRuRQ$lambda$0)
         : $this$lyricParticles_u2deqLRuRQ;
   }

   @FunctionKeyMeta(key = -791630629, startOffset = 73890, endOffset = 76690)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void LyricsSkeleton(Modifier modifier, Composer $composer, int $changed, int var3) {
      $composer = $composer.startRestartGroup(-791630629);
      ComposerKt.sourceInformation($composer, "C(LyricsSkeleton)N(modifier)1717@73958L52,1717@74011L214,1730@74528L2160,1725@74230L2458:PlayerLyrics.kt#weqrxu");
      int $dirty = $changed;
      if ((var3 & 1) != 0) {
         $dirty |= 6;
      } else if (($changed & 6) == 0) {
         $dirty |= $composer.changed(modifier) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if ((var3 & 1) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-791630629, $dirty, -1, "com.music.bitchord.ui.player.LyricsSkeleton (PlayerLyrics.kt:1716)");
         }

         State sweep = InfiniteTransitionKt.animateFloat(
            InfiniteTransitionKt.rememberInfiniteTransition("lyricsSkeleton", $composer, 6, 0),
            0.0F,
            1.0F,
            AnimationSpecKt.infiniteRepeatable_9IiC70o$default/* $VF was: infiniteRepeatable-9IiC70o$default */(
               AnimationSpecKt.tween$default(1400, 0, EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null
            ),
            "sweep",
            $composer,
            25008 | InfiniteTransition.$stable | InfiniteRepeatableSpec.$stable << 9,
            0
         );
         int $this$dp$iv = 40;
         int $i$f$getDp = 0;
         BoxWithConstraintsKt.BoxWithConstraints(
            PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               modifier, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 0.0F, 13, null
            ),
            null,
            false,
            ComposableLambdaKt.rememberComposableLambda(-522547899, true, PlayerLyricsKt::LyricsSkeleton$lambda$0, $composer, 54),
            $composer,
            3072,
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
         var10000.updateScope(PlayerLyricsKt::LyricsSkeleton$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -1855315949, startOffset = 76958, endOffset = 78181)
   @Composable
   @NotNull
   public static final NestedScrollConnection rememberPlayerControlsOnScroll(
      final boolean enabled, @NotNull Function0<Unit> onReveal, @NotNull Function0<Unit> onHide, @Nullable Composer $composer, int $changed, int var5
   ) {
      Intrinsics.checkNotNullParameter(onReveal, "onReveal");
      Intrinsics.checkNotNullParameter(onHide, "onHide");
      ComposerKt.sourceInformationMarkerStart(
         $composer,
         -1855315949,
         "C(rememberPlayerControlsOnScroll)N(enabled,onReveal,onHide)1783@77144L7,1784@77211L30,1785@77266L28,1786@77306L873:PlayerLyrics.kt#weqrxu"
      );
      if ((var5 & 1) != 0) {
         enabled = true;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1855315949, $changed, -1, "com.music.bitchord.ui.player.rememberPlayerControlsOnScroll (PlayerLyrics.kt:1782)");
      }

      CompositionLocal revealControls$delegate = CompositionLocalsKt.getLocalDensity();
      Composer hideControls$delegate = $composer;
      int $changed$iv = 0;
      int $i$f$getCurrent = 0;
      ComposerKt.sourceInformationMarkerStart(hideControls$delegate, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      Object $this$cache$iv = hideControls$delegate.consume(revealControls$delegate);
      ComposerKt.sourceInformationMarkerEnd(hideControls$delegate);
      Density $this$rememberPlayerControlsOnScroll_u24lambda_u240 = (Density)$this$cache$iv;
      $changed$iv = 0;
      final float controlsSlopPx = $this$rememberPlayerControlsOnScroll_u24lambda_u240.toPx_0680j_4/* $VF was: toPx-0680j_4 */(CONTROLS_SCROLL_SLOP);
      final State revealControls$delegatex = SnapshotStateKt.rememberUpdatedState(onReveal, $composer, 14 & $changed >> 3);
      final State hideControls$delegatex = SnapshotStateKt.rememberUpdatedState(onHide, $composer, 14 & $changed >> 6);
      ComposerKt.sourceInformationMarkerStart($composer, -547187140, "CC(remember):PlayerLyrics.kt#9igjgp");
      Composer var24 = $composer;
      boolean invalid$iv = (($changed & 14 ^ 6) > 4 && $composer.changed(enabled) || ($changed & 6) == 4) | $composer.changed(controlsSlopPx);
      int $i$f$cache = 0;
      Object it$iv = var24.rememberedValue();
      int var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var10000;
      if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
         var10000 = it$iv;
      } else {
         int var16/* $VF was: $i$a$-cache-PlayerLyricsKt$rememberPlayerControlsOnScroll$1 */ = 0;
         Object value$iv = new NestedScrollConnection() {
            private float travel;

            @Override
            public long onPreScroll_OzD1aCk/* $VF was: onPreScroll-OzD1aCk */(long available, int source) {
               if (enabled
                  && NestedScrollSource.equals_impl0/* $VF was: equals-impl0 */(
                     source, NestedScrollSource.Companion.getUserInput_WNlRxjI/* $VF was: getUserInput-WNlRxjI */()
                  )) {
                  long var4/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = available;
                  int var6/* $VF was: $i$f$getY-impl */ = 0;
                  long value$iv$iv = var4/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
                  int $i$f$unpackFloat2 = 0;
                  int bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
                  int $i$f$floatFromBits = 0;
                  if (Float.intBitsToFloat(bits$iv$iv$iv) != 0.0F) {
                     if (this.travel != 0.0F) {
                        boolean var10000x = this.travel > 0.0F;
                        var4/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = available;
                        var6/* $VF was: $i$f$getY-impl */ = 0;
                        value$iv$iv = var4/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
                        $i$f$unpackFloat2 = 0;
                        bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
                        $i$f$floatFromBits = 0;
                        if (var10000x != Float.intBitsToFloat(bits$iv$iv$iv) > 0.0F) {
                           this.travel = 0.0F;
                        }
                     }

                     var4/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = available;
                     var6/* $VF was: $i$f$getY-impl */ = 0;
                     value$iv$iv = var4/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
                     $i$f$unpackFloat2 = 0;
                     bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
                     $i$f$floatFromBits = 0;
                     this.travel = this.travel + Float.intBitsToFloat(bits$iv$iv$iv);
                     if (this.travel <= -controlsSlopPx) {
                        this.travel = 0.0F;
                        PlayerLyricsKt.rememberPlayerControlsOnScroll$lambda$2(hideControls$delegate).invoke();
                     } else if (this.travel >= controlsSlopPx) {
                        this.travel = 0.0F;
                        PlayerLyricsKt.rememberPlayerControlsOnScroll$lambda$1(revealControls$delegate).invoke();
                     }
                  }
               }

               return Offset.Companion.getZero_F1C5BW0/* $VF was: getZero-F1C5BW0 */();
            }
         };
         var24.updateRememberedValue(value$iv);
         var10000 = value$iv;
      }

      var var23 = (<unrepresentable>)var10000;
      ComposerKt.sourceInformationMarkerEnd($composer);
      var var22 = var23;
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var22;
   }

   @FunctionKeyMeta(key = -1562980050, startOffset = 78770, endOffset = 139502)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void LyricsPanel(
      @NotNull final List<LyricLine> lines,
      @Nullable List<LyricLine> subLines,
      @NotNull String trackKey,
      @NotNull LyricPlayhead playhead,
      boolean looking,
      boolean isPlaying,
      final boolean active,
      @NotNull Function1<? super Long, Unit> onSeekToLine,
      @Nullable Function1<? super String, Unit> onLineMeaning,
      boolean controlsOpen,
      @NotNull Function0<Unit> onRevealControls,
      @NotNull Function0<Unit> onHideControls,
      @Nullable State<Float> translationProgress,
      @Nullable final Function1<? super Boolean, Unit> onScrollingChange,
      boolean canPick,
      boolean picking,
      @Nullable Set<Integer> picked,
      @Nullable Function1<? super Integer, Unit> onPickLine,
      @Nullable Function1<? super Integer, Unit> onTogglePick,
      float centreRaise,
      boolean windowed,
      @Nullable Modifier modifier,
      @Nullable Composer $composer,
      int $changed,
      int $changed1,
      int $changed2,
      int var26
   ) {
      Intrinsics.checkNotNullParameter(lines, "lines");
      Intrinsics.checkNotNullParameter(trackKey, "trackKey");
      Intrinsics.checkNotNullParameter(playhead, "playhead");
      Intrinsics.checkNotNullParameter(onSeekToLine, "onSeekToLine");
      Intrinsics.checkNotNullParameter(onRevealControls, "onRevealControls");
      Intrinsics.checkNotNullParameter(onHideControls, "onHideControls");
      $composer = $composer.startRestartGroup(-1562980050);
      ComposerKt.sourceInformation(
         $composer,
         "C(LyricsPanel)N(lines,subLines,trackKey,playhead,looking,isPlaying,active,onSeekToLine,onLineMeaning,controlsOpen,onRevealControls,onHideControls,translationProgress,onScrollingChange,canPick,picking,picked,onPickLine,onTogglePick,centreRaise,windowed,modifier)1847@79894L2,1855@80313L2,1857@80404L2,1873@81065L52,1874@81138L43,1876@81202L48,1880@81483L68,1882@81575L152,1897@82427L282,1911@83002L23,1912@83052L95,1917@83340L7,1924@83818L34,1925@83883L88,1925@83857L114,1928@83993L51,1929@84071L34,1938@84661L177,1943@84877L320,1956@85615L77,1961@85756L29,1962@85834L29,1963@85922L29,1964@86006L29,1987@87059L574,1987@87033L600,2013@88440L36,2012@88389L127,2017@88541L31,2020@88753L591,2049@90199L1235,2044@90067L1367,2083@91750L56,2084@91823L43,2085@91894L269,2085@91871L292,2096@92399L44,2108@93358L5079,2108@93275L5162,2218@99583L7,2236@100664L69,2237@100767L25,2237@100747L45,2254@101812L37688,2226@100157L39343:PlayerLyrics.kt#weqrxu"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      int $dirty2 = $changed2;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(lines) ? 4 : 2;
      }

      if ((var26 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(subLines) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(trackKey) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(playhead) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(looking) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(isPlaying) ? 131072 : 65536;
      }

      if ((var26 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(active) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onSeekToLine) ? 8388608 : 4194304;
      }

      if ((var26 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changedInstance(onLineMeaning) ? 67108864 : 33554432;
      }

      if (($changed & 805306368) == 0) {
         $dirty |= $composer.changed(controlsOpen) ? 536870912 : 268435456;
      }

      if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changedInstance(onRevealControls) ? 4 : 2;
      }

      if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changedInstance(onHideControls) ? 32 : 16;
      }

      if ((var26 & 4096) != 0) {
         $dirty1 |= 384;
      } else if (($changed1 & 384) == 0) {
         $dirty1 |= $composer.changed(translationProgress) ? 256 : 128;
      }

      if ((var26 & 8192) != 0) {
         $dirty1 |= 3072;
      } else if (($changed1 & 3072) == 0) {
         $dirty1 |= $composer.changedInstance(onScrollingChange) ? 2048 : 1024;
      }

      if ((var26 & 16384) != 0) {
         $dirty1 |= 24576;
      } else if (($changed1 & 24576) == 0) {
         $dirty1 |= $composer.changed(canPick) ? 16384 : 8192;
      }

      if ((var26 & 32768) != 0) {
         $dirty1 |= 196608;
      } else if (($changed1 & 196608) == 0) {
         $dirty1 |= $composer.changed(picking) ? 131072 : 65536;
      }

      if ((var26 & 65536) != 0) {
         $dirty1 |= 1572864;
      } else if (($changed1 & 1572864) == 0) {
         $dirty1 |= $composer.changedInstance(picked) ? 1048576 : 524288;
      }

      if ((var26 & 131072) != 0) {
         $dirty1 |= 12582912;
      } else if (($changed1 & 12582912) == 0) {
         $dirty1 |= $composer.changedInstance(onPickLine) ? 8388608 : 4194304;
      }

      if ((var26 & 262144) != 0) {
         $dirty1 |= 100663296;
      } else if (($changed1 & 100663296) == 0) {
         $dirty1 |= $composer.changedInstance(onTogglePick) ? 67108864 : 33554432;
      }

      if ((var26 & 524288) != 0) {
         $dirty1 |= 805306368;
      } else if (($changed1 & 805306368) == 0) {
         $dirty1 |= $composer.changed(centreRaise) ? 536870912 : 268435456;
      }

      if ((var26 & 1048576) != 0) {
         $dirty2 |= 6;
      } else if (($changed2 & 6) == 0) {
         $dirty2 |= $composer.changed(windowed) ? 4 : 2;
      }

      if ((var26 & 2097152) != 0) {
         $dirty2 |= 48;
      } else if (($changed2 & 48) == 0) {
         $dirty2 |= $composer.changed(modifier) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 306783379) != 306783378 || ($dirty2 & 19) != 18, $dirty & 1)) {
         if ((var26 & 2) != 0) {
            subLines = null;
         }

         if ((var26 & 64) != 0) {
            active = true;
         }

         if ((var26 & 256) != 0) {
            onLineMeaning = null;
         }

         if ((var26 & 4096) != 0) {
            translationProgress = null;
         }

         if ((var26 & 8192) != 0) {
            ComposerKt.sourceInformationMarkerStart($composer, 1214761520, "CC(remember):PlayerLyrics.kt#9igjgp");
            Composer clock = $composer;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = clock.rememberedValue();
            int var35/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10000;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var36/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$1 */ = 0;
               Object value$iv = PlayerLyricsKt::LyricsPanel$lambda$0$0;
               clock.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            Function1 panelPlaying = (Function1)var10000;
            ComposerKt.sourceInformationMarkerEnd($composer);
            onScrollingChange = panelPlaying;
         }

         if ((var26 & 16384) != 0) {
            canPick = false;
         }

         if ((var26 & 32768) != 0) {
            picking = false;
         }

         if ((var26 & 65536) != 0) {
            picked = SetsKt.emptySet();
         }

         if ((var26 & 131072) != 0) {
            ComposerKt.sourceInformationMarkerStart($composer, 1214774928, "CC(remember):PlayerLyrics.kt#9igjgp");
            Composer var110 = $composer;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = var110.rememberedValue();
            int var123/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var399;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var129/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$2 */ = 0;
               Object value$iv = PlayerLyricsKt::LyricsPanel$lambda$1$0;
               var110.updateRememberedValue(value$iv);
               var399 = value$iv;
            } else {
               var399 = it$iv;
            }

            Function1 var106 = (Function1)var399;
            ComposerKt.sourceInformationMarkerEnd($composer);
            onPickLine = var106;
         }

         if ((var26 & 262144) != 0) {
            ComposerKt.sourceInformationMarkerStart($composer, 1214777840, "CC(remember):PlayerLyrics.kt#9igjgp");
            Composer var111 = $composer;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = var111.rememberedValue();
            int var124/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var400;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var131/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$3 */ = 0;
               Object value$iv = PlayerLyricsKt::LyricsPanel$lambda$2$0;
               var111.updateRememberedValue(value$iv);
               var400 = value$iv;
            } else {
               var400 = it$iv;
            }

            Function1 var107 = (Function1)var400;
            ComposerKt.sourceInformationMarkerEnd($composer);
            onTogglePick = var107;
         }

         if ((var26 & 524288) != 0) {
            centreRaise = 0.07F;
         }

         if ((var26 & 1048576) != 0) {
            windowed = false;
         }

         if ((var26 & 2097152) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1562980050, $dirty, $dirty1, "com.music.bitchord.ui.player.LyricsPanel (PlayerLyrics.kt:1871)");
         }

         final boolean panelPlaying = isPlaying && active;
         MutableLongState clock = rememberLyricClock(trackKey, playhead, panelPlaying, $composer, 14 & $dirty >> 6 | 112 & $dirty >> 6);
         SubLyricsReveal subReveal = rememberSubLyricsReveal(subLines, trackKey, $composer, 14 & $dirty >> 3 | 112 & $dirty >> 3);
         ComposerKt.sourceInformationMarkerStart($composer, 1214803422, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var125 = $composer;
         boolean invalid$iv = $composer.changed(lines);
         int $i$f$cache = 0;
         final Object it$iv = var125.rememberedValue();
         int var39/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var402;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var402 = it$iv;
         } else {
            int var40/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$isSynced$1 */ = 0;
            var $this$any$iv = lines;
            int $i$f$any = 0;
            boolean var401;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
               var401 = false;
            } else {
               label829: {
                  for (Object element$iv : $this$any$iv) {
                     LyricLine it = (LyricLine)element$iv;
                     int var46/* $VF was: $i$a$-any-PlayerLyricsKt$LyricsPanel$isSynced$1$1 */ = 0;
                     if (it.getTimeMs() > 0L) {
                        var401 = true;
                        break label829;
                     }
                  }

                  var401 = false;
               }
            }

            Object value$iv = var401;
            var125.updateRememberedValue(value$iv);
            var402 = value$iv;
         }

         boolean duet = (Boolean)var402;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final boolean isSynced = duet;
         ComposerKt.sourceInformationMarkerStart($composer, 1214812434, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var134 = $composer;
         boolean invalid$ivx = $composer.changed(lines);
         it$iv = 0;
         var39/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var134.rememberedValue();
         int var149/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && var39/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
            var402 = var39/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         } else {
            int var153/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$duet$1 */ = 0;
            var $this$any$iv = lines;
            int $i$f$any = 0;
            boolean var403;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
               var403 = false;
            } else {
               label831: {
                  for (Object element$iv : $this$any$iv) {
                     LyricLine it = (LyricLine)element$iv;
                     int var200/* $VF was: $i$a$-any-PlayerLyricsKt$LyricsPanel$duet$1$1 */ = 0;
                     if (it.getAlignment() == LyricAlignment.End) {
                        var403 = true;
                        break label831;
                     }
                  }

                  var403 = false;
               }
            }

            Object value$iv = var403;
            var134.updateRememberedValue(value$iv);
            var402 = value$iv;
         }

         boolean var126 = (Boolean)var402;
         ComposerKt.sourceInformationMarkerEnd($composer);
         duet = var126;
         ComposerKt.sourceInformationMarkerStart($composer, 1214815462, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var138 = $composer;
         it$iv = $composer.changed(lines) | $composer.changed(isSynced);
         var39/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         var149/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var138.rememberedValue();
         int var154/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (!it$iv && var149/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ != Composer.Companion.getEmpty()) {
            var402 = var149/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
         } else {
            int var159/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$activeRows$2 */ = 0;
            Object value$iv = SnapshotStateKt.derivedStateOf(PlayerLyricsKt::LyricsPanel$lambda$5$0);
            var138.updateRememberedValue(value$iv);
            var402 = value$iv;
         }

         State var135 = (State)var402;
         ComposerKt.sourceInformationMarkerEnd($composer);
         State activeRows$delegate = var135;
         Integer var139 = CollectionsKt.firstOrNull(LyricsPanel$lambda$6(activeRows$delegate));
         invalid$iv = (boolean)(var139 != null ? var139 : -1);
         ComposerKt.sourceInformationMarkerStart($composer, 1214842856, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var147 = $composer;
         boolean invalid$ivxx = $composer.changed(lines) | $composer.changed(isSynced);
         var154/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         Object it$ivx = var147.rememberedValue();
         int var167/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (!invalid$ivxx && it$ivx != Composer.Companion.getEmpty()) {
            var402 = it$ivx;
         } else {
            int var175/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$leadLine$2 */ = 0;
            Object value$iv = SnapshotStateKt.derivedStateOf(PlayerLyricsKt::LyricsPanel$lambda$7$0);
            var147.updateRememberedValue(value$iv);
            var402 = value$iv;
         }

         it$iv = (State)var402;
         ComposerKt.sourceInformationMarkerEnd($composer);
         State leadLine$delegate = (State)it$iv;
         it$iv = LyricsPanel$lambda$8(leadLine$delegate) >= 0 ? LyricsPanel$lambda$8(leadLine$delegate) : invalid$iv;
         final LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer, 0, 3);
         ComposerKt.sourceInformationMarkerStart($composer, 1214862669, "CC(remember):PlayerLyrics.kt#9igjgp");
         it$ivx = $composer;
         boolean invalid$ivxxx = $composer.changed(listState);
         int $i$f$cachex = 0;
         Object it$ivxx = it$ivx.rememberedValue();
         int var193/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         if (!invalid$ivxxx && it$ivxx != Composer.Companion.getEmpty()) {
            var402 = it$ivxx;
         } else {
            int var201/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$viewportHeight$2 */ = 0;
            Object value$iv = SnapshotStateKt.derivedStateOf(PlayerLyricsKt::LyricsPanel$lambda$9$0);
            it$ivx.updateRememberedValue(value$iv);
            var402 = value$iv;
         }

         State var156 = (State)var402;
         ComposerKt.sourceInformationMarkerEnd($composer);
         State viewportHeight$delegate = var156;
         CompositionLocal var162 = CompositionLocalsKt.getLocalDensity();
         Composer var169 = $composer;
         $i$f$cachex = 0;
         it$ivxx = 0;
         ComposerKt.sourceInformationMarkerStart(var169, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         var193/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = (int)var169.consume(var162);
         ComposerKt.sourceInformationMarkerEnd(var169);
         Object var163 = var193/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */;
         Density $this$LyricsPanel_u24lambda_u2411 = (Density)var163;
         $i$f$cachex = 0;
         final float glowRoomPx = $this$LyricsPanel_u24lambda_u2411.toPx_0680j_4/* $VF was: toPx-0680j_4 */(GLOW_ROOM);
         ComposerKt.sourceInformationMarkerStart($composer, 1214887120, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var179 = $composer;
         it$ivxx = false;
         var193/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         Object it$ivxxx = var179.rememberedValue();
         int var208/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
         if (it$ivxxx == Composer.Companion.getEmpty()) {
            int var49/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$returningHome$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            var179.updateRememberedValue(value$iv);
            var402 = value$iv;
         } else {
            var402 = it$ivxxx;
         }

         MutableState var171 = (MutableState)var402;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState returningHome$delegate = var171;
         MutableState var409 = listState;
         ComposerKt.sourceInformationMarkerStart($composer, 1214889254, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var180 = $composer;
         it$ivxx = $composer.changed(listState) | ($dirty1 & 7168) == 2048;
         var193/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         it$ivxxx = var180.rememberedValue();
         var208/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
         Object var10001;
         if (!it$ivxx && it$ivxxx != Composer.Companion.getEmpty()) {
            var10001 = it$ivxxx;
         } else {
            LazyListState var95 = listState;
            int var215/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$4 */ = 0;
            Function2 var96 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           Flow var10000 = SnapshotStateKt.snapshotFlow(<unrepresentable>::invokeSuspend$lambda$0);
                           Function1 var2 = onScrollingChange;
                           FlowCollector var10001x = new FlowCollector(var2) {
                              {
                                 this.$tmp0 = $tmp0;
                              }

                              public final Object emit(boolean p0, Continuation<? super Unit> $completionx) {
                                 Object var10000x = <unrepresentable>.invokeSuspend$suspendConversion0(this.$tmp0, p0, $completionx);
                                 return var10000x == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000x : Unit.INSTANCE;
                              }

                              @Override
                              public final Function<?> getFunctionDelegate() {
                                 return new FunctionReferenceImpl(
                                    2,
                                    this.$tmp0,
                                    Kotlin.class,
                                    "suspendConversion0",
                                    "invokeSuspend$suspendConversion0(Lkotlin/jvm/functions/Function1;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
                                    0
                                 );
                              }

                              @Override
                              public final boolean equals(Object other) {
                                 return other instanceof FlowCollector
                                    ? (
                                       other instanceof FunctionAdapter
                                          ? Intrinsics.areEqual(this.getFunctionDelegate(), ((FunctionAdapter)other).getFunctionDelegate())
                                          : false
                                    )
                                    : false;
                              }

                              @Override
                              public final int hashCode() {
                                 return this.getFunctionDelegate().hashCode();
                              }
                           };
                           Continuation var10002 = this;
                           this.label = 1;
                           if (var10000.collect(var10001x, var10002) == var3) {
                              return var3;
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

                  private static final boolean invokeSuspend$lambda$0(LazyListState $listState) {
                     return $listState.isScrollInProgress();
                  }
               }
            );
            var409 = var95;
            Object value$iv = var96;
            var180.updateRememberedValue(value$iv);
            var10001 = value$iv;
         }

         Function2 var172 = (Function2)var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var409, var172, $composer, 0);
         ComposerKt.sourceInformationMarkerStart($composer, 1214892737, "CC(remember):PlayerLyrics.kt#9igjgp");
         it$ivxx = $composer;
         boolean invalid$ivxxxx = $composer.changed(listState);
         it$ivxxx = 0;
         var208/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = (int)it$ivxx.rememberedValue();
         int var216/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
         if (!invalid$ivxxxx && var208/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ != Composer.Companion.getEmpty()) {
            var409 = var208/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */;
         } else {
            int var221/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$keepScroll$1 */ = 0;
            Object value$iv = PlayerQueueKt.keepScrollInList(listState);
            it$ivxx.updateRememberedValue(value$iv);
            var409 = (NestedScrollConnection)value$iv;
         }

         NestedScrollConnection var181 = var409;
         ComposerKt.sourceInformationMarkerEnd($composer);
         NestedScrollConnection keepScroll = var181;
         ComposerKt.sourceInformationMarkerStart($composer, 1214895216, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var198 = $composer;
         it$ivxxx = false;
         var208/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
         var216/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = (int)var198.rememberedValue();
         int var222/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxx */ = 0;
         if (var216/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ == Composer.Companion.getEmpty()) {
            int var226/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$browsingByDrag$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            var198.updateRememberedValue(value$iv);
            var409 = (MutableState)value$iv;
         } else {
            var409 = var216/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */;
         }

         MutableState var190 = var409;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState browsingByDrag$delegate = var190;
         final boolean browsing = LyricsPanel$lambda$18(browsingByDrag$delegate) || picking;
         State focusBlurFactor = AnimateAsStateKt.animateFloatAsState(
            browsing ? 0.0F : 1.0F, AnimationSpecKt.tween$default(browsing ? 100 : 300, 0, null, 6, null), 0.0F, "lyricFocusBlur", null, $composer, 3072, 20
         );
         ComposerKt.sourceInformationMarkerStart($composer, 1214921294, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var218 = $composer;
         boolean invalid$ivxxxxx = ($dirty1 & 458752) == 131072 | $composer.changed(listState) | ($dirty1 & 14) == 4;
         int $i$f$cachexx = 0;
         Object it$ivxxxx = var218.rememberedValue();
         int var53/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = 0;
         if (!invalid$ivxxxxx && it$ivxxxx != Composer.Companion.getEmpty()) {
            var409 = (Function0)it$ivxxxx;
         } else {
            int var54/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$onBottomHalfTap$1 */ = 0;
            Object value$iv = PlayerLyricsKt::LyricsPanel$lambda$20$0;
            var218.updateRememberedValue(value$iv);
            var409 = (Function0)value$iv;
         }

         Function0 var212 = var409;
         ComposerKt.sourceInformationMarkerEnd($composer);
         it$ivxxx = var212;
         ComposerKt.sourceInformationMarkerStart($composer, 1214944667, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var224 = $composer;
         boolean invalid$ivxxxxxx = ($dirty & 29360128) == 8388608;
         it$ivxxxx = 0;
         var53/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = (int)var224.rememberedValue();
         int var235/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxx */ = 0;
         if (!invalid$ivxxxxxx && var53/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ != Composer.Companion.getEmpty()) {
            var409 = var53/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */;
         } else {
            int var237/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$seekToLine$1 */ = 0;
            Object value$iv = PlayerLyricsKt::LyricsPanel$lambda$21$0;
            var224.updateRememberedValue(value$iv);
            var409 = (Function1)value$iv;
         }

         Function1 var219 = var409;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Function1 seekToLine = var219;
         State reduceDynamicBlur$delegate = FlowExtKt.collectAsStateWithLifecycle(
            PlayerHostKt.getPlayerSettings().getReduceDynamicBlur(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         State lyricsBlur$delegate = FlowExtKt.collectAsStateWithLifecycle(
            PlayerHostKt.getPlayerSettings().getLyricsBlur(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         final State reduceAnimation$delegate = FlowExtKt.collectAsStateWithLifecycle(
            PlayerHostKt.getPlayerSettings().getReduceAnimation(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         it$ivxxxx = FlowExtKt.collectAsStateWithLifecycle(
            PlayerHostKt.getPlayerSettings().getLyricsClassic(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         boolean appleLyrics = windowed && !LyricsPanel$lambda$25((State<Boolean>)it$ivxxxx);
         float var414;
         if (appleLyrics) {
            $composer.startReplaceGroup(-990419158);
            ComposerKt.sourceInformation($composer, "1974@86659L7");
            CompositionLocal currentLine$delegate = CompositionLocalsKt.getLocalDensity();
            Composer sungLineAtAnchor$delegate = $composer;
            int $changed$iv = 0;
            int $i$f$getCurrent = 0;
            ComposerKt.sourceInformationMarkerStart(sungLineAtAnchor$delegate, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object placed$delegate = sungLineAtAnchor$delegate.consume(currentLine$delegate);
            ComposerKt.sourceInformationMarkerEnd(sungLineAtAnchor$delegate);
            Object var243 = placed$delegate;
            Density $this$LyricsPanel_u24lambda_u2426 = (Density)var243;
            $changed$iv = 0;
            float inset = $this$LyricsPanel_u24lambda_u2426.toPx_0680j_4/* $VF was: toPx-0680j_4 */(APPLE_LYRIC_SUNG_INSET);
            float var238 = LyricsPanel$lambda$10(viewportHeight$delegate) > 0
               ? 0.5F - inset / LyricsPanel$lambda$10(viewportHeight$delegate)
               : 0.5F - APPLE_LYRIC_SUNG_INSET / APPLE_LYRIC_WINDOW;
            $composer.endReplaceGroup();
            var414 = var238;
         } else {
            $composer.startReplaceGroup(-990156743);
            $composer.endReplaceGroup();
            var414 = centreRaise;
         }

         final float raise = var414;
         boolean glowing = !LyricsPanel$lambda$24(reduceAnimation$delegate)
            && !LyricsPanel$lambda$22(reduceDynamicBlur$delegate)
            && LyricsPanel$lambda$23(lyricsBlur$delegate)
            && PlayerPlatformUi_jvmKt.getRenderEffectBlurSupported();
         LazyListState var415 = listState;
         ComposerKt.sourceInformationMarkerStart($composer, 1214991372, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var244 = $composer;
         boolean invalid$ivxxxxxxx = $composer.changed(listState);
         int $i$f$cachexxx = 0;
         Object it$ivxxxxx = var244.rememberedValue();
         int var264/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxx */ = 0;
         if (!invalid$ivxxxxxxx && it$ivxxxxx != Composer.Companion.getEmpty()) {
            var10001 = it$ivxxxxx;
         } else {
            LazyListState var385 = listState;
            int var62/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$5 */ = 0;
            Function2 var392 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        Flow var10000 = listState.getInteractionSource().getInteractions();
                        FlowCollector var10001 = new FlowCollector() {
                           public final Object emit(Interaction interaction, Continuation<? super Unit> $completionx) {
                              if (interaction instanceof Start) {
                                 PlayerLyricsKt.LyricsPanel$lambda$19(browsingByDrag$delegate, true);
                              }

                              return Unit.INSTANCE;
                           }
                        };
                        Continuation var10002 = this;
                        this.label = 1;
                        if (var10000.collect(var10001, var10002) == var2) {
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
            var415 = var385;
            Object value$iv = var392;
            var244.updateRememberedValue(value$iv);
            var10001 = value$iv;
         }

         Function2 var241 = (Function2)var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var415, var241, $composer, 0);
         boolean var416 = false;
         ComposerKt.sourceInformationMarkerStart($composer, 1215035026, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var249 = $composer;
         boolean invalid$ivxxxxxxxx = ($dirty1 & 458752) == 131072 | ($dirty1 & 14) == 4;
         it$ivxxxxx = 0;
         var264/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxx */ = (int)var249.rememberedValue();
         int var272/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxx */ = 0;
         if (!invalid$ivxxxxxxxx && var264/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxx */ != Composer.Companion.getEmpty()) {
            var10001 = var264/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxx */;
         } else {
            boolean var386 = false;
            int var283/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$controlsOnScroll$1 */ = 0;
            Function0 var393 = PlayerLyricsKt::LyricsPanel$lambda$28$0;
            var416 = var386;
            Object value$iv = var393;
            var249.updateRememberedValue(value$iv);
            var10001 = value$iv;
         }

         Function0 var245 = (Function0)var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         NestedScrollConnection controlsOnScroll = rememberPlayerControlsOnScroll(var416, var245, onHideControls, $composer, 896 & $dirty1 << 3, 1);
         final State currentLine$delegate = SnapshotStateKt.rememberUpdatedState(Integer.valueOf((int)it$iv), $composer, 0);
         ComposerKt.sourceInformationMarkerStart($composer, 1215045597, "CC(remember):PlayerLyrics.kt#9igjgp");
         it$ivxxxxx = $composer;
         boolean invalid$ivxxxxxxxxx = $composer.changed(listState) | $composer.changed(raise);
         var272/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxx */ = 0;
         Object it$ivxxxxxx = it$ivxxxxx.rememberedValue();
         int var296/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxx */ = 0;
         if (!invalid$ivxxxxxxxxx && it$ivxxxxxx != Composer.Companion.getEmpty()) {
            var409 = (State)it$ivxxxxxx;
         } else {
            int var65/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$sungLineAtAnchor$2 */ = 0;
            Object value$iv = SnapshotStateKt.derivedStateOf(PlayerLyricsKt::LyricsPanel$lambda$30$0);
            it$ivxxxxx.updateRememberedValue(value$iv);
            var409 = (State)value$iv;
         }

         State var254 = var409;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final State sungLineAtAnchor$delegate = var254;
         Object[] var255 = new Object[]{
            LyricsPanel$lambda$18(browsingByDrag$delegate), LyricsPanel$lambda$31(sungLineAtAnchor$delegate), listState.isScrollInProgress(), panelPlaying
         };
         Object[] var418 = var255;
         ComposerKt.sourceInformationMarkerStart($composer, 1215092513, "CC(remember):PlayerLyrics.kt#9igjgp");
         it$ivxxxxx = $composer;
         invalid$ivxxxxxxxxx = $composer.changed(panelPlaying)
            | $composer.changed(listState)
            | $composer.changed(sungLineAtAnchor$delegate)
            | $composer.changed(currentLine$delegate)
            | $composer.changed(raise)
            | $composer.changed(reduceAnimation$delegate);
         var272/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxx */ = 0;
         it$ivxxxxxx = it$ivxxxxx.rememberedValue();
         var296/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxx */ = 0;
         if (!invalid$ivxxxxxxxxx && it$ivxxxxxx != Composer.Companion.getEmpty()) {
            var10001 = it$ivxxxxxx;
         } else {
            Object[] var387 = var255;
            int var308/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$6 */ = 0;
            Function2 var394 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null)// $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.modules.decompiler.stats.Statement.getVarDefinitions()" because "stat" is null
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1592)
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingExprent(VarDefinitionHelper.java:1891)
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingExprent(VarDefinitionHelper.java:2029)
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingExprent(VarDefinitionHelper.java:2029)
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1619)
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1739)
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.remapClashingNames(VarDefinitionHelper.java:1584)
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.rerunClashing(VarProcessor.java:99)
   //   at org.jetbrains.java.decompiler.main.ClassWriter.invokeProcessors(ClassWriter.java:145)
   //   at org.jetbrains.java.decompiler.main.ClassWriter.writeClass(ClassWriter.java:379)
   //   at org.jetbrains.java.decompiler.modules.decompiler.exps.NewExprent.toJava(NewExprent.java:408)
   //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.wrapOperandString(FunctionExprent.java:770)
   //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.wrapOperandString(FunctionExprent.java:736)
   //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.toJava(FunctionExprent.java:621)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1054)
   //   at org.jetbrains.java.decompiler.modules.decompiler.exps.AssignmentExprent.toJava(AssignmentExprent.java:161)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:925)
   //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:87)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
   //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.toJava(IfStatement.java:258)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
   //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
   //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.toJava(IfStatement.java:238)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
   //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
   //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
   //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1351)
   
            );
            var418 = var387;
            Object value$iv = var394;
            it$ivxxxxx.updateRememberedValue(value$iv);
            var10001 = value$iv;
         }

         Function2 var256 = (Function2)var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var418, var256, $composer, 0);
         ComposerKt.sourceInformationMarkerStart($composer, 1215140966, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var268 = $composer;
         boolean invalid$ivxxxxxxxxxx = $composer.changed(lines);
         it$ivxxxxxx = 0;
         var296/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxx */ = (int)var268.rememberedValue();
         int var309/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxx */ = 0;
         if (!invalid$ivxxxxxxxxxx && var296/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxx */ != Composer.Companion.getEmpty()) {
            var409 = var296/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxx */;
         } else {
            int var321/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$run$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(new ScrollRun(0, 0.0F, -1), null, 2, null);
            var268.updateRememberedValue(value$iv);
            var409 = (MutableState)value$iv;
         }

         MutableState var262 = var409;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState run$delegate = var262;
         ComposerKt.sourceInformationMarkerStart($composer, 1215143289, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var276 = $composer;
         it$ivxxxxxx = $composer.changed(lines);
         var296/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxx */ = 0;
         var309/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxx */ = (int)var276.rememberedValue();
         int var323/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxx */ = 0;
         if (!it$ivxxxxxx && var309/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxx */ != Composer.Companion.getEmpty()) {
            var409 = var309/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxx */;
         } else {
            int var67/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$since$1 */ = 0;
            Object value$iv = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0F);
            var276.updateRememberedValue(value$iv);
            var409 = (MutableFloatState)value$iv;
         }

         MutableFloatState var269 = var409;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableFloatState since = var269;
         Integer var421 = LyricsPanel$lambda$34(run$delegate).getId();
         ComposerKt.sourceInformationMarkerStart($composer, 1215145787, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var277 = $composer;
         it$ivxxxxxx = $composer.changed(run$delegate) | $composer.changed(since);
         var296/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxx */ = 0;
         var309/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxx */ = (int)var277.rememberedValue();
         var323/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxx */ = 0;
         if (!it$ivxxxxxx && var309/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxx */ != Composer.Companion.getEmpty()) {
            var10001 = var309/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxx */;
         } else {
            Integer var388 = var421;
            int var334/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$7 */ = 0;
            Function2 var395 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           if (PlayerLyricsKt.LyricsPanel$lambda$34(run$delegate).getId() == 0) {
                              return Unit.INSTANCE;
                           }

                           float var10001 = PlayerLyricsKt.LyricsPanel$lambda$34(run$delegate).getSpanMs();
                           AnimationSpec var10003 = AnimationSpecKt.tween$default(
                              (int)PlayerLyricsKt.LyricsPanel$lambda$34(run$delegate).getSpanMs(), 0, EasingKt.getLinearEasing(), 2, null
                           );
                           Function2 var10004 = <unrepresentable>::invokeSuspend$lambda$0;
                           Continuation var10005 = this;
                           this.label = 1;
                           if (SuspendAnimationKt.animate$default(0.0F, var10001, 0.0F, var10003, var10004, var10005, 4, null) == var2) {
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

                  private static final Unit invokeSuspend$lambda$0(MutableFloatState $since, float valuex, float var2) {
                     $since.setFloatValue(valuex);
                     return Unit.INSTANCE;
                  }
               }
            );
            var421 = var388;
            Object value$iv = var395;
            var277.updateRememberedValue(value$iv);
            var10001 = value$iv;
         }

         Function2 var270 = (Function2)var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var421, var270, $composer, 0);
         ComposerKt.sourceInformationMarkerStart($composer, 1215161722, "CC(remember):PlayerLyrics.kt#9igjgp");
         it$ivxxxxxx = $composer;
         boolean invalid$ivxxxxxxxxxxx = ($dirty & 896) == 256;
         var309/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxx */ = 0;
         var323/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxx */ = (int)it$ivxxxxxx.rememberedValue();
         int var335/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxxx */ = 0;
         if (!invalid$ivxxxxxxxxxxx && var323/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxx */ != Composer.Companion.getEmpty()) {
            var409 = var323/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxx */;
         } else {
            int var342/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$placed$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            it$ivxxxxxx.updateRememberedValue(value$iv);
            var409 = (MutableState)value$iv;
         }

         MutableState var278 = var409;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState placed$delegate = var278;
         Object[] var279 = new Object[]{trackKey, Integer.valueOf((int)it$iv), browsing, controlsOpen, active, LyricsPanel$lambda$13(returningHome$delegate)};
         Object[] var423 = var279;
         ComposerKt.sourceInformationMarkerStart($composer, 1215197445, "CC(remember):PlayerLyrics.kt#9igjgp");
         it$ivxxxxxx = $composer;
         invalid$ivxxxxxxxxxxx = ($dirty & 3670016) == 1048576
            | $composer.changed(isSynced)
            | $composer.changed(browsing)
            | $composer.changedInstance(lines)
            | $composer.changed((int)it$iv)
            | $composer.changed(placed$delegate)
            | $composer.changed(listState)
            | $composer.changed(raise)
            | $composer.changed(glowRoomPx)
            | $composer.changed(reduceAnimation$delegate)
            | $composer.changed(run$delegate)
            | $composer.changed(since);
         var309/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxx */ = 0;
         var323/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxx */ = (int)it$ivxxxxxx.rememberedValue();
         var335/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxxx */ = 0;
         if (!invalid$ivxxxxxxxxxxx && var323/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxx */ != Composer.Companion.getEmpty()) {
            var10001 = var323/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxx */;
         } else {
            Object[] var389 = var279;
            int var344/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$8 */ = 0;
            Function2 var396 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  int I$0;
                  int I$1;
                  int I$2;
                  Object L$0;
                  Object L$1;
                  float F$0;
                  float F$1;
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     label188: {
                        int target;
                        Object var10000;
                        label161: {
                           Object var14 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);
                                 if (!active || !isSynced || browsing || PlayerLyricsKt.LyricsPanel$lambda$13(returningHome$delegate) || lines.isEmpty()) {
                                    return Unit.INSTANCE;
                                 }

                                 int var63;
                                 if (0 <= it$iv ? it$iv < lines.size() : false) {
                                    var63 = (int)it$iv;
                                 } else {
                                    if (PlayerLyricsKt.LyricsPanel$lambda$39(placed$delegate)) {
                                       return Unit.INSTANCE;
                                    }

                                    var63 = 0;
                                 }

                                 target = var63;
                                 Flow var64 = SnapshotStateKt.snapshotFlow(<unrepresentable>::invokeSuspend$lambda$0);
                                 Function2 var10001 = (Function2)(
                                    new Function2<LazyListLayoutInfo, Continuation<? super Boolean>, Object>(null) {
                                       int label;

                                       @Override
                                       public final Object invokeSuspend(Object $result) {
                                          LazyListLayoutInfo layout = (LazyListLayoutInfo)this.L$0;
                                          IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                          switch (this.label) {
                                             case 0:
                                                ResultKt.throwOnFailure($result);
                                                long var4/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = layout.getViewportSize_YbymL2g/* $VF was: getViewportSize-YbymL2g */();
                                                int var6/* $VF was: $i$f$getHeight-impl */ = 0;
                                                long value$iv$iv = var4/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
                                                int $i$f$unpackInt2 = 0;
                                                int height = (int)(value$iv$iv & 4294967295L);
                                                float inset = RangesKt.coerceAtLeast(height * (0.5F - raise) - glowRoomPx, 0.0F);
                                                return Boxing.boxBoolean(height > 0 && (inset <= 0.0F || layout.getViewportStartOffset() < 0));
                                             default:
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                          }
                                       }

                                       @Override
                                       public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                          Function2 var3 = new <anonymous constructor>((float)$completion);
                                          var3.L$0 = value;
                                          return (Continuation<Unit>)var3;
                                       }

                                       public final Object invoke(LazyListLayoutInfo p1, Continuation<? super Boolean> p2) {
                                          return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                       }
                                    }
                                 );
                                 Continuation var10002 = this;
                                 this.I$0 = target;
                                 this.label = 1;
                                 var10000 = FlowKt.first(var64, var10001, var10002);
                                 if (var10000 == var14) {
                                    return var14;
                                 }
                                 break;
                              case 1:
                                 target = this.I$0;
                                 ResultKt.throwOnFailure($result);
                                 var10000 = $result;
                                 break;
                              case 2: {
                                 float centre = this.F$0;
                                 int viewport = this.I$2;
                                 int start = this.I$1;
                                 target = this.I$0;
                                 LazyListItemInfo visible = (LazyListItemInfo)this.L$1;
                                 LazyListLayoutInfo info = (LazyListLayoutInfo)this.L$0;
                                 ResultKt.throwOnFailure($result);
                                 break label188;
                              }
                              case 3: {
                                 float delta = this.F$1;
                                 float centre = this.F$0;
                                 int viewport = this.I$2;
                                 int start = this.I$1;
                                 target = this.I$0;
                                 LazyListItemInfo visible = (LazyListItemInfo)this.L$1;
                                 LazyListLayoutInfo info = (LazyListLayoutInfo)this.L$0;
                                 ResultKt.throwOnFailure($result);
                                 return Unit.INSTANCE;
                              }
                              case 4: {
                                 float delta = this.F$1;
                                 float centre = this.F$0;
                                 int viewport = this.I$2;
                                 int start = this.I$1;
                                 target = this.I$0;
                                 LazyListItemInfo visible = (LazyListItemInfo)this.L$1;
                                 LazyListLayoutInfo info = (LazyListLayoutInfo)this.L$0;
                                 ResultKt.throwOnFailure($result);
                                 var10000 = $result;
                                 break label161;
                              }
                              case 5: {
                                 float delta = this.F$1;
                                 float centre = this.F$0;
                                 int viewport = this.I$2;
                                 int start = this.I$1;
                                 target = this.I$0;
                                 LazyListItemInfo visible = (LazyListItemInfo)this.L$1;
                                 LazyListLayoutInfo info = (LazyListLayoutInfo)this.L$0;
                                 ResultKt.throwOnFailure($result);
                                 return Unit.INSTANCE;
                              }
                              case 6: {
                                 float delta = this.F$1;
                                 float centre = this.F$0;
                                 int viewport = this.I$2;
                                 int start = this.I$1;
                                 target = this.I$0;
                                 LazyListItemInfo visible = (LazyListItemInfo)this.L$1;
                                 LazyListLayoutInfo info = (LazyListLayoutInfo)this.L$0;
                                 ResultKt.throwOnFailure($result);
                                 return Unit.INSTANCE;
                              }
                              case 7: {
                                 float centre = this.F$0;
                                 int viewport = this.I$2;
                                 int start = this.I$1;
                                 target = this.I$0;
                                 LazyListItemInfo visible = (LazyListItemInfo)this.L$1;
                                 LazyListLayoutInfo info = (LazyListLayoutInfo)this.L$0;
                                 ResultKt.throwOnFailure($result);
                                 return Unit.INSTANCE;
                              }
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           LazyListLayoutInfo info = (LazyListLayoutInfo)var10000;
                           int start = info.getViewportStartOffset();
                           long var43/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = info.getViewportSize_YbymL2g/* $VF was: getViewportSize-YbymL2g */();
                           int var54/* $VF was: $i$f$getHeight-impl */ = 0;
                           long value$iv$iv = var43/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
                           int $i$f$unpackInt2 = 0;
                           int viewport = (int)(value$iv$iv & 4294967295L);
                           float centre = viewport / 2.0F - viewport * raise;
                           Iterable $this$firstOrNull$iv = info.getVisibleItemsInfo();
                           int $i$f$firstOrNull = 0;
                           Iterator carried = $this$firstOrNull$iv.iterator();

                           while (true) {
                              if (carried.hasNext()) {
                                 Object element$iv = carried.next();
                                 LazyListItemInfo it = (LazyListItemInfo)element$iv;
                                 int var13/* $VF was: $i$a$-firstOrNull-PlayerLyricsKt$LyricsPanel$8$1$visible$1 */ = 0;
                                 if (it.getIndex() != target) {
                                    continue;
                                 }

                                 var10000 = element$iv;
                                 break;
                              }

                              var10000 = null;
                              break;
                           }

                           LazyListItemInfo visible = (LazyListItemInfo)var10000;
                           if (!PlayerLyricsKt.LyricsPanel$lambda$39(placed$delegate)) {
                              LazyListState var71 = listState;
                              int var77 = (int)(centre + start);
                              Continuation var81 = this;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(info);
                              this.L$1 = SpillingKt.nullOutSpilledVariable(visible);
                              this.I$0 = target;
                              this.I$1 = start;
                              this.I$2 = viewport;
                              this.F$0 = centre;
                              this.label = 2;
                              if (var71.scrollToItem(target, var77, var81) == var14) {
                                 return var14;
                              }
                              break label188;
                           }

                           if (visible == null || PlayerLyricsKt.LyricsPanel$lambda$24(reduceAnimation$delegate)) {
                              if (visible != null) {
                                 float delta = visible.getOffset() - start - centre;
                                 if (!(Math.abs(delta) > viewport)) {
                                    ScrollableState var70 = listState;
                                    AnimationSpec var76 = AnimationSpecKt.tween$default(650, 0, EasingKt.getFastOutSlowInEasing(), 2, null);
                                    Continuation var80 = this;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(info);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(visible);
                                    this.I$0 = target;
                                    this.I$1 = start;
                                    this.I$2 = viewport;
                                    this.F$0 = centre;
                                    this.F$1 = delta;
                                    this.label = 6;
                                    if (ScrollExtensionsKt.animateScrollBy(var70, delta, var76, var80) == var14) {
                                       return var14;
                                    }
                                 } else {
                                    LazyListState var69 = listState;
                                    int var75 = (int)(centre + start);
                                    Continuation var79 = this;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(info);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(visible);
                                    this.I$0 = target;
                                    this.I$1 = start;
                                    this.I$2 = viewport;
                                    this.F$0 = centre;
                                    this.F$1 = delta;
                                    this.label = 5;
                                    if (var69.scrollToItem(target, var75, var79) == var14) {
                                       return var14;
                                    }
                                 }

                                 return Unit.INSTANCE;
                              }

                              LazyListState var68 = listState;
                              int var74 = (int)(centre + start);
                              Continuation var78 = this;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(info);
                              this.L$1 = SpillingKt.nullOutSpilledVariable(visible);
                              this.I$0 = target;
                              this.I$1 = start;
                              this.I$2 = viewport;
                              this.F$0 = centre;
                              this.label = 7;
                              if (var68.scrollToItem(target, var74, var78) == var14) {
                                 return var14;
                              }

                              return Unit.INSTANCE;
                           }

                           float delta = visible.getOffset() - start - centre;
                           if (Math.abs(delta) > viewport) {
                              LazyListState var67 = listState;
                              int var73 = (int)(centre + start);
                              Continuation var10003 = this;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(info);
                              this.L$1 = SpillingKt.nullOutSpilledVariable(visible);
                              this.I$0 = target;
                              this.I$1 = start;
                              this.I$2 = viewport;
                              this.F$0 = centre;
                              this.F$1 = delta;
                              this.label = 3;
                              if (var67.scrollToItem(target, var73, var10003) == var14) {
                                 return var14;
                              }

                              return Unit.INSTANCE;
                           }

                           ScrollableState var66 = listState;
                           Continuation var72 = this;
                           this.L$0 = SpillingKt.nullOutSpilledVariable(info);
                           this.L$1 = SpillingKt.nullOutSpilledVariable(visible);
                           this.I$0 = target;
                           this.I$1 = start;
                           this.I$2 = viewport;
                           this.F$0 = centre;
                           this.F$1 = delta;
                           this.label = 4;
                           var10000 = ScrollExtensionsKt.scrollBy(var66, delta, var72);
                           if (var10000 == var14) {
                              return var14;
                           }
                        }

                        float moved = ((Number)var10000).floatValue();
                        if (moved != 0.0F) {
                           float carried = PlayerLyricsKt.LyricsPanel$lambda$34(run$delegate).shift(target, since.getFloatValue());
                           since.setFloatValue(0.0F);
                           PlayerLyricsKt.LyricsPanel$lambda$35(
                              run$delegate, new ScrollRun(PlayerLyricsKt.LyricsPanel$lambda$34(run$delegate).getId() + 1, moved + carried, target)
                           );
                        }

                        return Unit.INSTANCE;
                     }

                     PlayerLyricsKt.LyricsPanel$lambda$40(placed$delegate, true);
                     return Unit.INSTANCE;
                  }

                  @Override
                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     return new <anonymous constructor>((boolean)$completion);
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                  }

                  private static final LazyListLayoutInfo invokeSuspend$lambda$0(LazyListState $listState) {
                     return $listState.getLayoutInfo();
                  }
               }
            );
            var423 = var389;
            Object value$iv = var396;
            it$ivxxxxxx.updateRememberedValue(value$iv);
            var10001 = value$iv;
         }

         Function2 var280 = (Function2)var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var423, var280, $composer, 0);
         if (lines.isEmpty()) {
            $composer.startReplaceGroup(-978657572);
            ComposerKt.sourceInformation($composer, "2196@98495L57");
            Modifier empty = LyricsControlsGestureKt.revealLyricsControlsOnTap(modifier, !controlsOpen, (Function0<Unit>)it$ivxxx, $composer, 14 & $dirty2 >> 3);
            if (looking) {
               $composer.startReplaceGroup(-978445625);
               ComposerKt.sourceInformation($composer, "2200@98710L21");
               LyricsSkeleton(empty, $composer, 0, 0);
               $composer.endReplaceGroup();
            } else {
               $composer.startReplaceGroup(-978386260);
               ComposerKt.sourceInformation($composer, "2202@98761L304");
               Modifier var294 = empty;
               Alignment var307 = Alignment.Companion.getCenter();
               Composer var332 = $composer;
               var335/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxxx */ = 48;
               int $i$f$Box = 0;
               ComposerKt.sourceInformationMarkerStart(
                  var332, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
               );
               boolean propagateMinConstraints$iv = false;
               MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var307, propagateMinConstraints$iv);
               Modifier var370 = var294;
               MeasurePolicy var375 = measurePolicy$iv;
               Composer var379 = var332;
               int var382 = 112 & var335/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxxx */ << 3;
               int $i$f$Layout = 0;
               ComposerKt.sourceInformationMarkerStart(
                  var379, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
               );
               int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var379, 0));
               CompositionLocalMap localMap$iv$iv = var379.getCurrentCompositionLocalMap();
               Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(var379, var370);
               Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
               Composer $composer$iv$iv$iv = var379;
               int $changed$iv$iv$iv = 6 | 896 & var382 << 6;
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
               int var83/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
               Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var375, ComposeUiNode.Companion.getSetMeasurePolicy());
               Updater.set_impl/* $VF was: set-impl */(
                  $this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
               );
               Updater.init_impl/* $VF was: init-impl */(
                  $this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash()
               );
               Updater.reconcile_impl/* $VF was: reconcile-impl */(
                  $this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
               );
               Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
               int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
               Composer $composer$iv = $composer$iv$iv$iv;
               int var86/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
               ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
               int $changedx = 6 | 112 & var335/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxxx */ >> 6;
               Composer $composerx = $composer$iv;
               BoxScope $this$LyricsPanel_u24lambda_u2442 = BoxScopeInstance.INSTANCE;
               int var90/* $VF was: $i$a$-Box-PlayerLyricsKt$LyricsPanel$9 */ = 0;
               ComposerKt.sourceInformationMarkerStart($composerx, 405993146, "C2204@98860L46,2205@98950L10,2203@98827L224:PlayerLyrics.kt#weqrxu");
               String var91 = StringResourcesKt.stringResource(String0_commonMainKt.getNo_lyrics_for_track(Res.string.INSTANCE), $composerx, 0);
               TextStyle var92 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getTitleMedium();
               long var93 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.6F, 0.0F, 0.0F, 0.0F, 14, null
               );
               TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
                  var91, null, var93, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var92, $composerx, 384, 0, 65530
               );
               ComposerKt.sourceInformationMarkerEnd($composerx);
               ComposerKt.sourceInformationMarkerEnd($composer$iv);
               $composer$iv$iv$iv.endNode();
               ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
               ComposerKt.sourceInformationMarkerEnd(var379);
               ComposerKt.sourceInformationMarkerEnd(var332);
               $composer.endReplaceGroup();
            }

            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var295 = $composer.endRestartGroup();
            if (var295 != null) {
               var295.updateScope(PlayerLyricsKt::LyricsPanel$lambda$43);
            }

            return;
         }

         $composer.startReplaceGroup(-978050220);
         $composer.endReplaceGroup();
         CompositionLocal var291 = CompositionLocalsKt.getLocalDensity();
         Composer var303 = $composer;
         var309/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxx */ = 0;
         var323/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(var303, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         var335/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxxx */ = (int)var303.consume(var291);
         ComposerKt.sourceInformationMarkerEnd(var303);
         Object var292 = var335/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxxx */;
         Density $this$LyricsPanel_u24lambda_u2444 = (Density)var292;
         var309/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxx */ = 0;
         float viewportDp = $this$LyricsPanel_u24lambda_u2444.toDp_u2uoSUM/* $VF was: toDp-u2uoSUM */(LyricsPanel$lambda$10(viewportHeight$delegate));
         float var424;
         if (appleLyrics) {
            float var305 = NowPlayingScreenKt.getPLAYER_GUTTER();
            float var316/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = APPLE_LYRIC_HALO;
            var323/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxx */ = 0;
            var424 = Dp.constructor_impl/* $VF was: constructor-impl */(var305 + var316/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */);
         } else {
            var424 = NowPlayingScreenKt.getPLAYER_GUTTER();
         }

         float bleed = var424;
         float var425;
         if (appleLyrics) {
            var425 = APPLE_LYRIC_HALO;
         } else {
            var309/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxx */ = 28;
            var323/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxx */ = 0;
            var425 = Dp.constructor_impl/* $VF was: constructor-impl */(var309/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxx */);
         }

         float edgeFade = var425;
         Modifier var426 = LyricsControlsGestureKt.revealLyricsControlsOnTap(
            NestedScrollModifierKt.nestedScroll$default(
               NestedScrollModifierKt.nestedScroll$default(
                  PlayerControlsKt.bleedHorizontally_3ABfNKs/* $VF was: bleedHorizontally-3ABfNKs */(modifier, bleed), controlsOnScroll, null, 2, null
               ),
               keepScroll,
               null,
               2,
               null
            ),
            !controlsOpen && !picking,
            (Function0<Unit>)it$ivxxx,
            $composer,
            0
         );
         ComposerKt.sourceInformationMarkerStart($composer, 1215429479, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var338 = $composer;
         boolean invalid$ivxxxxxxxxxxxx = (boolean)0;
         int $i$f$cachexxxx = 0;
         Object it$ivxxxxxxx = var338.rememberedValue();
         int var71/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxxxx */ = 0;
         if (it$ivxxxxxxx == Composer.Companion.getEmpty()) {
            Modifier var390 = var426;
            int var72/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$11 */ = 0;
            Function0 var397 = PlayerLyricsKt::LyricsPanel$lambda$45$0;
            var426 = var390;
            Object value$iv = var397;
            var338.updateRememberedValue(value$iv);
            var10001 = value$iv;
         } else {
            var10001 = it$ivxxxxxxx;
         }

         Function0 var330 = (Function0)var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var318 = PlayerQueueKt.fadingEdges_VpY3zN4/* $VF was: fadingEdges-VpY3zN4 */(
            LyricsControlsGestureKt.browseLyricsOnWheel(var426, var330, $composer, 48), edgeFade, edgeFade
         );
         float var427;
         if (isSynced) {
            float var346 = viewportDp;
            float other$iv = 0.5F - raise;
            it$ivxxxxxxx = 0;
            var427 = Dp.constructor_impl/* $VF was: constructor-impl */(var346 * other$iv);
         } else {
            invalid$ivxxxxxxxxxxxx = (boolean)40;
            $i$f$cachexxxx = 0;
            var427 = Dp.constructor_impl/* $VF was: constructor-impl */(invalid$ivxxxxxxxxxxxx);
         }

         float var348 = var427;
         float var357/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = GLOW_ROOM;
         it$ivxxxxxxx = 0;
         Dp var428 = Dp.box_impl/* $VF was: box-impl */(
            Dp.constructor_impl/* $VF was: constructor-impl */(var348 - var357/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */)
         );
         invalid$ivxxxxxxxxxxxx = (boolean)0;
         $i$f$cachexxxx = 0;
         float var339 = RangesKt.coerceAtLeast(
               var428, Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(invalid$ivxxxxxxxxxxxx))
            )
            .unbox_impl/* $VF was: unbox-impl */();
         float var359 = viewportDp;
         it$ivxxxxxxx = 0.8F + raise;
         var71/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxxxx */ = 0;
         float var350 = Dp.constructor_impl/* $VF was: constructor-impl */(var359 * it$ivxxxxxxx);
         it$ivxxxxxxx = bleed;
         float var372/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$ivx */ = GLOW_ROOM;
         int var376/* $VF was: $i$f$minus-5rwHm24 */ = 0;
         float var360 = Dp.constructor_impl/* $VF was: constructor-impl */(it$ivxxxxxxx - var372/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$ivx */);
         float var373 = bleed;
         float var377/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$ivxx */ = GLOW_ROOM;
         int var380/* $VF was: $i$f$minus-5rwHm24x */ = 0;
         it$ivxxxxxxx = Dp.constructor_impl/* $VF was: constructor-impl */(var373 - var377/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$ivxx */);
         PaddingValues var331 = PaddingKt.PaddingValues_a9UjIt4/* $VF was: PaddingValues-a9UjIt4 */(var360, var339, (float)it$ivxxxxxxx, var350);
         float var436;
         if (appleLyrics) {
            var436 = APPLE_LYRIC_GAP;
         } else {
            invalid$ivxxxxxxxxxxxx = (boolean)0;
            $i$f$cachexxxx = 0;
            var436 = Dp.constructor_impl/* $VF was: constructor-impl */(invalid$ivxxxxxxxxxxxx);
         }

         HorizontalOrVertical var340 = Arrangement.INSTANCE.spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(var436);
         Modifier var429 = var318;
         LazyListState var437 = listState;
         PaddingValues var10002 = var331;
         boolean var10003 = false;
         androidx.compose.foundation.layout.Arrangement.Vertical var10004 = var340;
         Object var10005 = null;
         Object var10006 = null;
         boolean var10007 = false;
         Object var10008 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 1215500582, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var362 = $composer;
         boolean invalid$ivxxxxxxxxxxxxx = $composer.changedInstance(lines)
            | $composer.changed(isSynced)
            | $composer.changed(invalid$iv)
            | $composer.changed(activeRows$delegate)
            | $composer.changed(reduceDynamicBlur$delegate)
            | $composer.changed(lyricsBlur$delegate)
            | $composer.changed(browsing)
            | $composer.changed(appleLyrics)
            | $composer.changed(focusBlurFactor)
            | $composer.changed((int)it$iv)
            | $composer.changed(placed$delegate)
            | $composer.changed(clock)
            | $composer.changed(listState)
            | $composer.changed(raise)
            | $composer.changed(run$delegate)
            | $composer.changed(since)
            | ($dirty1 & 458752) == 131072
            | $composer.changed(seekToLine)
            | $composer.changed(duet)
            | $composer.changed(glowing)
            | $composer.changedInstance(picked)
            | ($dirty1 & 57344) == 16384
            | ($dirty1 & 29360128) == 8388608
            | ($dirty1 & 234881024) == 67108864
            | ($dirty & 234881024) == 67108864
            | $composer.changed(subReveal)
            | $composer.changed(reduceAnimation$delegate)
            | ($dirty1 & 896) == 256;
         var71/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxxxxxxxxxx */ = 0;
         var376/* $VF was: $i$f$minus-5rwHm24 */ = (int)var362.rememberedValue();
         var380/* $VF was: $i$f$minus-5rwHm24x */ = 0;
         Object var10009;
         if (!invalid$ivxxxxxxxxxxxxx && var376/* $VF was: $i$f$minus-5rwHm24 */ != Composer.Companion.getEmpty()) {
            var10009 = var376/* $VF was: $i$f$minus-5rwHm24 */;
         } else {
            Object var103 = null;
            boolean var102 = false;
            Object var101 = null;
            Object var100 = null;
            androidx.compose.foundation.layout.Arrangement.Vertical var99 = var10004;
            boolean var98 = false;
            PaddingValues var97 = var331;
            LazyListState var398 = listState;
            Modifier var391 = var318;
            int var74/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsPanel$12 */ = 0;
            Function1 var104 = PlayerLyricsKt::LyricsPanel$lambda$46$0;
            var429 = var391;
            var437 = var398;
            var10002 = var97;
            var10003 = var98;
            var10004 = var99;
            var10005 = var100;
            var10006 = var101;
            var10007 = var102;
            var10008 = var103;
            Object value$iv = var104;
            var362.updateRememberedValue(value$iv);
            var10009 = value$iv;
         }

         Function1 var352 = (Function1)var10009;
         ComposerKt.sourceInformationMarkerEnd($composer);
         LazyDslKt.LazyColumn(
            var429,
            var437,
            var10002,
            var10003,
            var10004,
            (androidx.compose.ui.Alignment.Horizontal)var10005,
            (FlingBehavior)var10006,
            var10007,
            (OverscrollEffect)var10008,
            var352,
            $composer,
            0,
            488
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var109 = $composer.endRestartGroup();
      if (var109 != null) {
         var109.updateScope(PlayerLyricsKt::LyricsPanel$lambda$47);
      }
   }

   @FunctionKeyMeta(key = -1727327439, startOffset = 139925, endOffset = 143897)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void PanelVoice_TCVpFMg/* $VF was: PanelVoice-TCVpFMg */(
      LyricLine line,
      MutableLongState clock,
      TextStyle style,
      boolean isActive,
      boolean sung,
      boolean synced,
      boolean browsing,
      float glowAlpha,
      float room,
      boolean alignEnd,
      State<Float> translationProgress,
      boolean rise,
      Modifier modifier,
      Composer $composer,
      int $changed,
      int $changed1,
      int var16
   ) {
      $composer = $composer.startRestartGroup(-1727327439);
      ComposerKt.sourceInformation(
         $composer,
         "C(PanelVoice)N(line,clock,style,isActive,sung,synced,browsing,glowAlpha,room:c#ui.unit.Dp,alignEnd,translationProgress,rise,modifier):PlayerLyrics.kt#weqrxu"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(line) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(clock) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(style) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(isActive) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(sung) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(synced) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(browsing) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(glowAlpha) ? 8388608 : 4194304;
      }

      if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(room) ? 67108864 : 33554432;
      }

      if (($changed & 805306368) == 0) {
         $dirty |= $composer.changed(alignEnd) ? 536870912 : 268435456;
      }

      if ((var16 & 1024) != 0) {
         $dirty1 |= 6;
      } else if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changed(translationProgress) ? 4 : 2;
      }

      if ((var16 & 2048) != 0) {
         $dirty1 |= 48;
      } else if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changed(rise) ? 32 : 16;
      }

      if ((var16 & 4096) != 0) {
         $dirty1 |= 384;
      } else if (($changed1 & 384) == 0) {
         $dirty1 |= $composer.changed(modifier) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 147) != 146, $dirty & 1)) {
         if ((var16 & 1024) != 0) {
            translationProgress = null;
         }

         if ((var16 & 2048) != 0) {
            rise = true;
         }

         if ((var16 & 4096) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1727327439, $dirty, $dirty1, "com.music.bitchord.ui.player.PanelVoice (PlayerLyrics.kt:2919)");
         }

         if (line.isWordSynced() && !browsing) {
            $composer.startReplaceGroup(-807694026);
            ComposerKt.sourceInformation($composer, "2930@141400L121,2934@141530L375");
            State tail$delegate = AnimateAsStateKt.animateFloatAsState(sung ? 1.0F : 0.45F, null, 0.0F, "lyricTail", null, $composer, 3072, 22);
            SweptLyricLine_ZQT0XOw/* $VF was: SweptLyricLine-ZQT0XOw */(
               line,
               clock,
               style,
               PanelVoice_TCVpFMg$lambda$0(tail$delegate),
               modifier,
               0,
               0,
               glowAlpha,
               0.0F,
               room,
               isActive,
               rise,
               alignEnd,
               translationProgress,
               $composer,
               14 & $dirty | 112 & $dirty | 896 & $dirty | 57344 & $dirty1 << 6 | 29360128 & $dirty | 1879048192 & $dirty << 3,
               14 & $dirty >> 9 | 112 & $dirty1 | 896 & $dirty >> 21 | 7168 & $dirty1 << 9,
               352
            );
            $composer.endReplaceGroup();
         } else if (line.isWordSynced()) {
            $composer.startReplaceGroup(-806538284);
            ComposerKt.sourceInformation($composer, "2952@142265L121,2956@142395L336");
            State tail$delegate = AnimateAsStateKt.animateFloatAsState(sung ? 1.0F : 0.45F, null, 0.0F, "lyricTail", null, $composer, 3072, 22);
            SweptLyricLine_ZQT0XOw/* $VF was: SweptLyricLine-ZQT0XOw */(
               line,
               clock,
               style,
               PanelVoice_TCVpFMg$lambda$1(tail$delegate),
               modifier,
               0,
               0,
               0.0F,
               0.0F,
               room,
               false,
               rise,
               alignEnd,
               translationProgress,
               $composer,
               12582912 | 14 & $dirty | 112 & $dirty | 896 & $dirty | 57344 & $dirty1 << 6 | 1879048192 & $dirty << 3,
               112 & $dirty1 | 896 & $dirty >> 21 | 7168 & $dirty1 << 9,
               1376
            );
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-805730703);
            ComposerKt.sourceInformation($composer, "2978@143387L143,2982@143553L63,2987@143766L15,2983@143625L264");
            State lit$delegate = AnimateAsStateKt.animateFloatAsState(
               synced && !sung && !isActive ? 0.45F : 1.0F, null, 0.0F, "lyricLit", null, $composer, 3072, 22
            );
            String var21 = line.getText();
            ComposerKt.sourceInformationMarkerStart($composer, -2104176464, "CC(remember):PlayerLyrics.kt#9igjgp");
            Composer $this$cache$iv = $composer;
            boolean invalid$iv = $composer.changed(var21);
            int $i$f$cache = 0;
            Object it$iv = $this$cache$iv.rememberedValue();
            int var27/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10000;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10000 = it$iv;
            } else {
               int var28/* $VF was: $i$a$-cache-PlayerLyricsKt$PanelVoice$layout$2 */ = 0;
               Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
               $this$cache$iv.updateRememberedValue(value$iv);
               var10000 = value$iv;
            }

            MutableState var22 = (MutableState)var10000;
            ComposerKt.sourceInformationMarkerEnd($composer);
            MutableState layout$delegate = var22;
            var21 = line.getText();
            long var57 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), PanelVoice_TCVpFMg$lambda$2(lit$delegate), 0.0F, 0.0F, 0.0F, 14, null
            );
            Modifier var58 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(
               lyricParticles_eqLRuRQ/* $VF was: lyricParticles-eqLRuRQ */(modifier, PanelVoice_TCVpFMg$lambda$4(layout$delegate), translationProgress, room),
               room
            );
            String var64 = var21;
            Modifier var10001 = var58;
            long var10002 = var57;
            long var10003 = 0L;
            Object var10004 = null;
            Object var10005 = null;
            Object var10006 = null;
            long var10007 = 0L;
            Object var10008 = null;
            Object var10009 = null;
            long var10010 = 0L;
            byte var10011 = 0;
            boolean var10012 = false;
            byte var10013 = 0;
            byte var10014 = 0;
            ComposerKt.sourceInformationMarkerStart($composer, -2104169696, "CC(remember):PlayerLyrics.kt#9igjgp");
            it$iv = $composer;
            boolean invalid$ivx = $composer.changed(layout$delegate);
            int $i$f$cachex = 0;
            Object it$ivx = it$iv.rememberedValue();
            int var30/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            Object var10015;
            if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
               var10015 = it$ivx;
            } else {
               byte var51 = 0;
               byte var50 = 0;
               boolean var49 = false;
               byte var48 = 0;
               long var46 = 0L;
               Object var45 = null;
               Object var44 = null;
               long var42 = 0L;
               Object var41 = null;
               Object var40 = null;
               Object var39 = null;
               long var37 = 0L;
               long var35 = var57;
               Modifier var34 = var58;
               String var33 = var21;
               int var31/* $VF was: $i$a$-cache-PlayerLyricsKt$PanelVoice$1 */ = 0;
               Function1 var52 = PlayerLyricsKt::PanelVoice_TCVpFMg$lambda$6$0;
               var64 = var33;
               var10001 = var34;
               var10002 = var35;
               var10003 = var37;
               var10004 = var39;
               var10005 = var40;
               var10006 = var41;
               var10007 = var42;
               var10008 = var44;
               var10009 = var45;
               var10010 = var46;
               var10011 = var48;
               var10012 = var49;
               var10013 = var50;
               var10014 = var51;
               Object value$iv = var52;
               it$iv.updateRememberedValue(value$iv);
               var10015 = value$iv;
            }

            Function1 var59 = (Function1)var10015;
            ComposerKt.sourceInformationMarkerEnd($composer);
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               var64,
               var10001,
               var10002,
               var10003,
               (FontStyle)var10004,
               (FontWeight)var10005,
               (FontFamily)var10006,
               var10007,
               (TextDecoration)var10008,
               (TextAlign)var10009,
               var10010,
               var10011,
               var10012,
               var10013,
               var10014,
               var59,
               style,
               $composer,
               0,
               3670016 & $dirty << 12,
               32760
            );
            $composer.endReplaceGroup();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var65 = $composer.endRestartGroup();
      if (var65 != null) {
         var65.updateScope(PlayerLyricsKt::PanelVoice_TCVpFMg$lambda$7);
      }
   }

   @FunctionKeyMeta(key = 1368821811, startOffset = 144570, endOffset = 145897)
   @Composable
   private static final SubLyricsReveal rememberSubLyricsReveal(final List<LyricLine> target, String trackKey, Composer $composer, int $changed) {
      ComposerKt.sourceInformationMarkerStart(
         $composer,
         1368821811,
         "C(rememberSubLyricsReveal)N(target,trackKey)3012@144719L29,3015@144920L45,3016@144985L65,3017@145105L713,3017@145055L763,3035@145830L65:PlayerLyrics.kt#weqrxu"
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1368821811, $changed, -1, "com.music.bitchord.ui.player.rememberSubLyricsReveal (PlayerLyrics.kt:3011)");
      }

      final State reduceAnimation$delegate = FlowExtKt.collectAsStateWithLifecycle(
         PlayerHostKt.getPlayerSettings().getReduceAnimation(), (LifecycleOwner)null, null, null, $composer, 0, 7
      );
      ComposerKt.sourceInformationMarkerStart($composer, 1177779040, "CC(remember):PlayerLyrics.kt#9igjgp");
      Composer $this$cache$iv = $composer;
      boolean invalid$iv = ($changed & 112 ^ 48) > 32 && $composer.changed(trackKey) || ($changed & 48) == 32;
      int $i$f$cache = 0;
      Object it$iv = $this$cache$iv.rememberedValue();
      int var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var10000;
      if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
         var10000 = it$iv;
      } else {
         int var12/* $VF was: $i$a$-cache-PlayerLyricsKt$rememberSubLyricsReveal$shown$1 */ = 0;
         Object value$iv = SnapshotStateKt.mutableStateOf$default(target, null, 2, null);
         $this$cache$iv.updateRememberedValue(value$iv);
         var10000 = value$iv;
      }

      MutableState progress = (MutableState)var10000;
      ComposerKt.sourceInformationMarkerEnd($composer);
      final MutableState shown = progress;
      ComposerKt.sourceInformationMarkerStart($composer, 1177781140, "CC(remember):PlayerLyrics.kt#9igjgp");
      Composer var24 = $composer;
      boolean invalid$ivx = ($changed & 112 ^ 48) > 32 && $composer.changed(trackKey) || ($changed & 48) == 32;
      it$iv = 0;
      var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var24.rememberedValue();
      int var36/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
      if (!invalid$ivx && var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
         var10000 = var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
      } else {
         int var39/* $VF was: $i$a$-cache-PlayerLyricsKt$rememberSubLyricsReveal$progress$1 */ = 0;
         Object value$iv = AnimatableKt.Animatable$default(target != null ? 1.0F : 0.0F, 0.0F, 2, null);
         var24.updateRememberedValue(value$iv);
         var10000 = value$iv;
      }

      Animatable var21 = (Animatable)var10000;
      ComposerKt.sourceInformationMarkerEnd($composer);
      final Animatable progressx = var21;
      SubLyricsReveal var45 = target;
      String var10001 = trackKey;
      Boolean var10002 = rememberSubLyricsReveal$lambda$0(reduceAnimation$delegate);
      ComposerKt.sourceInformationMarkerStart($composer, 1177785628, "CC(remember):PlayerLyrics.kt#9igjgp");
      Composer var25 = $composer;
      invalid$ivx = $composer.changed(reduceAnimation$delegate)
         | $composer.changed(shown)
         | $composer.changedInstance(target)
         | $composer.changedInstance(progressx);
      it$iv = 0;
      var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var25.rememberedValue();
      var36/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
      Object var10003;
      if (!invalid$ivx && var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
         var10003 = var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
      } else {
         Boolean var18 = var10002;
         String var17 = trackKey;
         List var16 = target;
         int var40/* $VF was: $i$a$-cache-PlayerLyricsKt$rememberSubLyricsReveal$1 */ = 0;
         Function2 var19 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
            int label;

            @Override
            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     if (PlayerLyricsKt.rememberSubLyricsReveal$lambda$0(reduceAnimation$delegate)) {
                        shown.setValue(target);
                        Animatable var4 = progress;
                        Float var6 = Boxing.boxFloat(target != null ? 1.0F : 0.0F);
                        Continuation var8 = this;
                        this.label = 1;
                        if (var4.snapTo(var6, var8) == var2) {
                           return var2;
                        }

                        return Unit.INSTANCE;
                     }

                     if (shown.getValue() != null && shown.getValue() != target && ((Number)progress.getValue()).floatValue() > 0.0F) {
                        Animatable var10000x = progress;
                        Float var10001x = Boxing.boxFloat(0.0F);
                        AnimationSpec var10002x = AnimationSpecKt.tween$default(260, 0, EasingKt.getFastOutSlowInEasing(), 2, null);
                        Continuation var10005 = this;
                        this.label = 2;
                        if (Animatable.animateTo$default(var10000x, var10001x, var10002x, null, null, var10005, 12, null) == var2) {
                           return var2;
                        }
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure($result);
                     return Unit.INSTANCE;
                  case 2:
                     ResultKt.throwOnFailure($result);
                     break;
                  case 3:
                     ResultKt.throwOnFailure($result);
                     return Unit.INSTANCE;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               if (target != null) {
                  shown.setValue(target);
                  Animatable var3 = progress;
                  Float var5 = Boxing.boxFloat(1.0F);
                  AnimationSpec var7 = AnimationSpecKt.tween$default(460, 0, PlayerLyricsKt.LYRIC_EASING, 2, null);
                  Continuation var9 = this;
                  this.label = 3;
                  if (Animatable.animateTo$default(var3, var5, var7, null, null, var9, 12, null) == var2) {
                     return var2;
                  }
               } else {
                  shown.setValue(null);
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
         var45 = var16;
         var10001 = var17;
         var10002 = var18;
         Object value$iv = var19;
         var25.updateRememberedValue(value$iv);
         var10003 = value$iv;
      }

      Function2 var22 = (Function2)var10003;
      ComposerKt.sourceInformationMarkerEnd($composer);
      EffectsKt.LaunchedEffect(var45, var10001, var10002, var22, $composer, 14 & $changed | 112 & $changed);
      ComposerKt.sourceInformationMarkerStart($composer, 1177808180, "CC(remember):PlayerLyrics.kt#9igjgp");
      Composer var29 = $composer;
      it$iv = ($changed & 112 ^ 48) > 32 && $composer.changed(trackKey) || ($changed & 48) == 32;
      var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      var36/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var29.rememberedValue();
      int var41/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
      if (!it$iv && var36/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ != Composer.Companion.getEmpty()) {
         var45 = var36/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
      } else {
         int var43/* $VF was: $i$a$-cache-PlayerLyricsKt$rememberSubLyricsReveal$2 */ = 0;
         Object value$iv = new SubLyricsReveal(progressx.asState(), shown);
         var29.updateRememberedValue(value$iv);
         var45 = (SubLyricsReveal)value$iv;
      }

      SubLyricsReveal var26 = var45;
      ComposerKt.sourceInformationMarkerEnd($composer);
      SubLyricsReveal var23 = var26;
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var23;
   }

   private static final Modifier revealBelow(Modifier $this$revealBelow, State<Float> progress) {
      return LayoutModifierKt.layout($this$revealBelow, PlayerLyricsKt::revealBelow$lambda$0);
   }

   private static final Modifier revealBacking(Modifier $this$revealBacking, State<Float> progress, boolean alignEnd) {
      return LayoutModifierKt.layout($this$revealBacking, PlayerLyricsKt::revealBacking$lambda$0);
   }

   private static final boolean differsFrom(String $this$differsFrom, String original) {
      String var2 = StringsKt.trim($this$differsFrom).toString();
      Locale var10000 = Locale.ROOT;
      Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
      String var4 = var2.toLowerCase(var10000);
      Intrinsics.checkNotNullExpressionValue(var4, "toLowerCase(...)");
      var2 = StringsKt.trim(original).toString();
      Locale var10001 = Locale.ROOT;
      Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
      String var5 = var2.toLowerCase(var10001);
      Intrinsics.checkNotNullExpressionValue(var5, "toLowerCase(...)");
      return !Intrinsics.areEqual(var4, var5);
   }

   private static final LyricLine withoutBracketPunctuation(LyricLine $this$withoutBracketPunctuation) {
      String var10002 = stripParens($this$withoutBracketPunctuation.getText());
      Iterable $this$mapNotNull$iv = $this$withoutBracketPunctuation.getWords();
      String var19 = var10002;
      long var17 = 0L;
      LyricLine var16 = $this$withoutBracketPunctuation;
      int $i$f$mapNotNull = 0;
      Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$mapNotNullTo = 0;
      Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
      int $i$f$forEach = 0;

      for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
         Object element$iv$iv = element$iv$iv$iv;
         int var11/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
         LyricWord word = (LyricWord)element$iv$iv;
         int var13/* $VF was: $i$a$-mapNotNull-PlayerLyricsKt$withoutBracketPunctuation$1 */ = 0;
         LyricWord var10000 = word.withoutChars(PlayerLyricsKt::withoutBracketPunctuation$lambda$0$0);
         if (var10000 != null) {
            Object it$iv$iv = var10000;
            int var15/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
            destination$iv$iv.add(it$iv$iv);
         }
      }

      List var20 = (List)destination$iv$iv;
      return LyricLine.copy$default(var16, var17, var19, var20, null, null, null, null, 121, null);
   }

   private static final String stripParens(String $this$stripParens) {
      return StringsKt.trim(StringsKt.replace$default(StringsKt.replace$default($this$stripParens, "(", "", false, 4, null), ")", "", false, 4, null))
         .toString();
   }

   @FunctionKeyMeta(key = 1426677627, startOffset = 149324, endOffset = 155663)
   @Composable
   private static final void CurrentLyricLine(
      List<LyricLine> lines,
      Object trackKey,
      LyricPlayhead playhead,
      boolean isPlaying,
      long durationMs,
      Function0<Unit> onClick,
      Modifier modifier,
      Composer $composer,
      int $changed,
      int var10
   ) {
      $composer = $composer.startRestartGroup(1426677627);
      ComposerKt.sourceInformation(
         $composer,
         "C(CurrentLyricLine)N(lines,trackKey,playhead,isPlaying,durationMs,onClick,modifier)3124@149551L48,3159@150793L49,3161@150861L101,3169@151318L52,3172@151534L49,3176@151836L42,3189@152540L29,3191@152575L3086:PlayerLyrics.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(lines) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(trackKey) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(playhead) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(isPlaying) ? 2048 : 1024;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 131072 : 65536;
      }

      if ((var10 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(modifier) ? 1048576 : 524288;
      }

      if ($composer.shouldExecute(($dirty & 590995) != 590994, $dirty & 1)) {
         if ((var10 & 64) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1426677627, $dirty, -1, "com.music.bitchord.ui.player.CurrentLyricLine (PlayerLyrics.kt:3123)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, 942639435, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer index$delegate = $composer;
         boolean invalid$iv = $composer.changed(lines);
         int $i$f$cache = 0;
         Object it$iv = index$delegate.rememberedValue();
         int var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var183;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var183 = it$iv;
         } else {
            int var19/* $VF was: $i$a$-cache-PlayerLyricsKt$CurrentLyricLine$isSynced$1 */ = 0;
            var $this$any$iv = lines;
            int $i$f$any = 0;
            boolean var10000;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
               var10000 = false;
            } else {
               label260: {
                  for (Object element$iv : $this$any$iv) {
                     LyricLine it = (LyricLine)element$iv;
                     int var25/* $VF was: $i$a$-any-PlayerLyricsKt$CurrentLyricLine$isSynced$1$1 */ = 0;
                     if (it.getTimeMs() > 0L) {
                        var10000 = true;
                        break label260;
                     }
                  }

                  var10000 = false;
               }
            }

            Object value$iv = var10000;
            index$delegate.updateRememberedValue(value$iv);
            var183 = value$iv;
         }

         boolean clock = (Boolean)var183;
         ComposerKt.sourceInformationMarkerEnd($composer);
         boolean isSynced = clock;
         if (!isSynced) {
            $composer.startReplaceGroup(-842846781);
            ComposerKt.sourceInformation($composer, "3126@149629L1125");
            Vertical var70 = Alignment.Companion.getCenterVertically();
            invalid$iv = (boolean)8;
            $i$f$cache = 0;
            Modifier var195 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
               ClipKt.clip(
                  modifier,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */(invalid$iv)
                  )
               ),
               false,
               null,
               null,
               null,
               onClick,
               15,
               null
            );
            invalid$iv = (boolean)4;
            $i$f$cache = 0;
            Modifier var76 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               var195, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */(invalid$iv), 1, null
            );
            it$iv = var70;
            Composer var88 = $composer;
            short var92 = 384;
            int $i$f$Row = 0;
            ComposerKt.sourceInformationMarkerStart(
               var88, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, (Vertical)it$iv, var88, 14 & var92 >> 3 | 112 & var92 >> 3);
            Modifier var107 = var76;
            MeasurePolicy var111 = measurePolicy$iv;
            Composer var114 = var88;
            int var120 = 112 & var92 << 3;
            int $i$f$Layout = 0;
            ComposerKt.sourceInformationMarkerStart(var114, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var114, 0));
            CompositionLocalMap localMap$iv$iv = var114.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(var114, var107);
            Function0 var136 = ComposeUiNode.Companion.getConstructor();
            Composer var138 = var114;
            int var140 = 6 | 896 & var120 << 6;
            int $i$f$ReusableComposeNode = 0;
            ComposerKt.sourceInformationMarkerStart(var138, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var138.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var138.startReusableNode();
            if (var138.getInserting()) {
               var138.createNode(var136);
            } else {
               var138.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */(var138);
            int var143/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var111, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int var144 = 14 & var140 >> 6;
            Composer $composer$iv = var138;
            int var146/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int var147 = 6 | 112 & var92 >> 6;
            Composer var148 = $composer$iv;
            RowScope $this$CurrentLyricLine_u24lambda_u241 = RowScopeInstance.INSTANCE;
            int var150/* $VF was: $i$a$-Row-PlayerLyricsKt$CurrentLyricLine$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               var148,
               382644462,
               "C3133@149887L202,3139@150102L28,3141@150172L38,3142@150250L10,3140@150143L323,3148@150479L28,3149@150520L224:PlayerLyrics.kt#weqrxu"
            );
            ImageVector var151 = BitChordIcons.INSTANCE.getMusicNote();
            long var156 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
            var195 = Modifier.Companion;
            int $this$dp$iv = 16;
            int $i$f$getDp = 0;
            Modifier var164 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var195, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var151, null, var164, var156, var148, 3504, 0);
            var195 = Modifier.Companion;
            int $this$dp$ivx = 6;
            int $i$f$getDpx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var195, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), var148, 6
            );
            String var153 = StringResourcesKt.stringResource(String0_commonMainKt.getOpen_lyrics(Res.string.INSTANCE), var148, 0);
            TextStyle var167 = MaterialTheme.INSTANCE.getTypography(var148, MaterialTheme.$stable).getTitleMedium();
            long var169 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
            $this$dp$iv = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            Modifier var162 = $this$CurrentLyricLine_u24lambda_u241.weight(Modifier.Companion, 1.0F, false);
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               var153, var162, var169, 0L, null, null, null, 0L, null, null, 0L, $this$dp$iv, false, 1, 0, null, var167, var148, 384, 3120, 55288
            );
            var195 = Modifier.Companion;
            int $this$dp$ivxx = 6;
            $i$f$getDpx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var195, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), var148, 6
            );
            var151 = BitChordIcons.INSTANCE.getChevronRight();
            var156 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.5F, 0.0F, 0.0F, 0.0F, 14, null
            );
            var195 = Modifier.Companion;
            $this$dp$iv = 14;
            $i$f$getDp = 0;
            var164 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var195, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var151, null, var164, var156, var148, 3504, 0);
            ComposerKt.sourceInformationMarkerEnd(var148);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            var138.endNode();
            ComposerKt.sourceInformationMarkerEnd(var138);
            ComposerKt.sourceInformationMarkerEnd(var114);
            ComposerKt.sourceInformationMarkerEnd(var88);
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var200 = $composer.endRestartGroup();
            if (var200 != null) {
               var200.updateScope(PlayerLyricsKt::CurrentLyricLine$lambda$2);
            }

            return;
         }

         $composer.startReplaceGroup(-841735865);
         $composer.endReplaceGroup();
         MutableLongState clockx = rememberLyricClock(trackKey, playhead, isPlaying, $composer, 14 & $dirty >> 3 | 112 & $dirty >> 3 | 896 & $dirty >> 3);
         ComposerKt.sourceInformationMarkerStart($composer, 942681408, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var77 = $composer;
         boolean invalid$ivx = $composer.changed(lines);
         var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object it$ivx = var77.rememberedValue();
         int var93/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var183 = it$ivx;
         } else {
            int var97/* $VF was: $i$a$-cache-PlayerLyricsKt$CurrentLyricLine$index$2 */ = 0;
            Object value$iv = SnapshotStateKt.derivedStateOf(PlayerLyricsKt::CurrentLyricLine$lambda$3$0);
            var77.updateRememberedValue(value$iv);
            var183 = value$iv;
         }

         State var72 = (State)var183;
         ComposerKt.sourceInformationMarkerEnd($composer);
         State index$delegatex = var72;
         LyricLine current = CollectionsKt.getOrNull(lines, CurrentLyricLine$lambda$4(index$delegatex));
         boolean instrumental = current == null || current.isGap();
         ComposerKt.sourceInformationMarkerStart($composer, 942695983, "CC(remember):PlayerLyrics.kt#9igjgp");
         it$ivx = $composer;
         boolean invalid$ivxx = $composer.changed(lines);
         int $i$f$cachex = 0;
         Object it$ivxx = it$ivx.rememberedValue();
         int var108/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (!invalid$ivxx && it$ivxx != Composer.Companion.getEmpty()) {
            var183 = it$ivxx;
         } else {
            int var112/* $VF was: $i$a$-cache-PlayerLyricsKt$CurrentLyricLine$firstSung$1 */ = 0;
            List $this$indexOfFirst$iv = lines;
            int $i$f$indexOfFirst = 0;
            int index$iv = 0;
            Iterator $composer$iv = $this$indexOfFirst$iv.iterator();

            while (true) {
               if (!$composer$iv.hasNext()) {
                  var185 = -1;
                  break;
               }

               Object item$iv = $composer$iv.next();
               LyricLine it = (LyricLine)item$iv;
               int var31/* $VF was: $i$a$-indexOfFirst-PlayerLyricsKt$CurrentLyricLine$firstSung$1$1 */ = 0;
               if (!it.isGap()) {
                  var185 = index$iv;
                  break;
               }

               index$iv++;
            }

            Object value$iv = var185;
            it$ivx.updateRememberedValue(value$iv);
            var183 = value$iv;
         }

         var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = ((Number)var183).intValue();
         ComposerKt.sourceInformationMarkerEnd($composer);
         int firstSung = var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         boolean intro = instrumental && firstSung >= 0 && CurrentLyricLine$lambda$4(index$delegatex) < firstSung;
         List introLines = StringArrayResourcesKt.stringArrayResource(Array0_commonMainKt.getLyrics_intro_lines(Res.array.INSTANCE), $composer, 0);
         ComposerKt.sourceInformationMarkerStart($composer, 942712549, "CC(remember):PlayerLyrics.kt#9igjgp");
         it$ivxx = $composer;
         boolean invalid$ivxxx = $composer.changed(trackKey);
         int $i$f$cachexx = 0;
         Object it$ivxxx = it$ivxx.rememberedValue();
         int var122/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (!invalid$ivxxx && it$ivxxx != Composer.Companion.getEmpty()) {
            var183 = it$ivxxx;
         } else {
            int var127/* $VF was: $i$a$-cache-PlayerLyricsKt$CurrentLyricLine$introLine$1 */ = 0;
            Object value$iv = (String)CollectionsKt.random(introLines, Random.Default);
            it$ivxx.updateRememberedValue(value$iv);
            var183 = value$iv;
         }

         String var99 = (String)var183;
         ComposerKt.sourceInformationMarkerEnd($composer);
         String introLine = var99;
         String var188;
         if (intro) {
            $composer.startReplaceGroup(942729668);
            $composer.endReplaceGroup();
            var188 = introLine;
         } else if (instrumental) {
            $composer.startReplaceGroup(942730786);
            ComposerKt.sourceInformation($composer, "3185@152406L39");
            String var105 = StringResourcesKt.stringResource(String0_commonMainKt.getInstrumental(Res.string.INSTANCE), $composer, 0);
            $composer.endReplaceGroup();
            var188 = var105;
         } else {
            $composer.startReplaceGroup(942732799);
            $composer.endReplaceGroup();
            var188 = current.getText();
         }

         String text = var188;
         State reduceAnimation$delegate = FlowExtKt.collectAsStateWithLifecycle(
            PlayerHostKt.getPlayerSettings().getReduceAnimation(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         Vertical var110 = Alignment.Companion.getCenterVertically();
         it$ivxxx = 8;
         var122/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         Modifier var189 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            ClipKt.clip(
               modifier,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */(it$ivxxx)
               )
            ),
            false,
            null,
            null,
            null,
            onClick,
            15,
            null
         );
         it$ivxxx = 4;
         var122/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         Modifier var119 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var189, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */(it$ivxxx), 1, null
         );
         Vertical var128 = var110;
         Composer var131 = $composer;
         short var133 = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            var131, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var128, var131, 14 & var133 >> 3 | 112 & var133 >> 3);
         Modifier var139 = var119;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var131;
         int $changed$iv$iv = 112 & var133 << 3;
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
         int var45/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var48/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & var133 >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$CurrentLyricLine_u24lambda_u248 = RowScopeInstance.INSTANCE;
         int var52/* $VF was: $i$a$-Row-PlayerLyricsKt$CurrentLyricLine$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -1884693782, "C3209@153201L1073,3228@154390L946,3207@153099L2237,3251@155345L28,3253@155451L204:PlayerLyrics.kt#weqrxu"
         );
         if (instrumental) {
            $composerx.startReplaceGroup(-1884756000);
            ComposerKt.sourceInformation($composerx, "3199@152837L202,3205@153052L28");
            ImageVector $this$dp$iv = BitChordIcons.INSTANCE.getMusicNote();
            long var54 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
            Modifier var190 = Modifier.Companion;
            int $this$dp$ivx = 16;
            int $i$f$getDp = 0;
            Modifier $this$cache$iv = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var190, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */($this$dp$iv, null, $this$cache$iv, var54, $composerx, 3504, 0);
            Modifier var191 = Modifier.Companion;
            int $this$dp$ivxx = 6;
            int $i$f$getDpx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var191, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1884499413);
            $composerx.endReplaceGroup();
         }

         Triple var171 = new Triple<>(CurrentLyricLine$lambda$4(index$delegatex), current, text);
         Modifier var181 = $this$CurrentLyricLine_u24lambda_u248.weight(Modifier.Companion, 1.0F, false);
         Triple var192 = var171;
         Modifier var10001 = var181;
         ComposerKt.sourceInformationMarkerStart($composerx, -1446259000, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var179 = $composerx;
         boolean invalid$ivxxxx = $composerx.changed(reduceAnimation$delegate);
         int $i$f$cachexxx = 0;
         Object it$ivxxxx = var179.rememberedValue();
         int var61/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         Object var10002;
         if (!invalid$ivxxxx && it$ivxxxx != Composer.Companion.getEmpty()) {
            var10002 = it$ivxxxx;
         } else {
            Modifier var62 = var181;
            Triple var63 = var171;
            int var64/* $VF was: $i$a$-cache-PlayerLyricsKt$CurrentLyricLine$3$1 */ = 0;
            Function1 var65 = PlayerLyricsKt::CurrentLyricLine$lambda$8$0$0;
            var192 = var63;
            var10001 = var62;
            Object value$iv = var65;
            var179.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function1 var67 = (Function1)var10002;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         AnimatedContentKt.AnimatedContent(
            var192,
            var10001,
            var67,
            null,
            "currentLyricTransition",
            null,
            ComposableLambdaKt.rememberComposableLambda(-1833816064, true, PlayerLyricsKt::CurrentLyricLine$lambda$8$1, $composerx, 54),
            $composerx,
            1597440,
            40
         );
         Modifier var193 = Modifier.Companion;
         int $this$dp$iv = 6;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var193, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), $composerx, 6
         );
         ImageVector var173 = BitChordIcons.INSTANCE.getChevronRight();
         long var174 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.5F, 0.0F, 0.0F, 0.0F, 14, null
         );
         Modifier var194 = Modifier.Companion;
         invalid$ivxxxx = (boolean)14;
         $i$f$cachexxx = 0;
         Modifier var180 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var194, Dp.constructor_impl/* $VF was: constructor-impl */(invalid$ivxxxx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var173, null, var180, var174, $composerx, 3504, 0);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var131);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var201 = $composer.endRestartGroup();
      if (var201 != null) {
         var201.updateScope(PlayerLyricsKt::CurrentLyricLine$lambda$9);
      }
   }

   @FunctionKeyMeta(key = -1454586930, startOffset = 155895, endOffset = 156692)
   @Composable
   private static final void LyricsUnavailableLine(Object trackKey, Modifier modifier, Composer $composer, int $changed, int var4) {
      $composer = $composer.startRestartGroup(-1454586930);
      ComposerKt.sourceInformation(
         $composer,
         "C(LyricsUnavailableLine)N(trackKey,modifier)3269@155988L43,3270@156061L73,3270@156036L98,3274@156152L194,3280@156372L47,3281@156451L10,3287@156661L22,3279@156351L339:PlayerLyrics.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(trackKey) ? 4 : 2;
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
            ComposerKt.traceEventStart(-1454586930, $dirty, -1, "com.music.bitchord.ui.player.LyricsUnavailableLine (PlayerLyrics.kt:3268)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -1993665511, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changed(trackKey);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var13/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsUnavailableLine$visible$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
            $this$cache$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         MutableState alpha$delegate = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState visible$delegate = alpha$delegate;
         var10000 = trackKey;
         ComposerKt.sourceInformationMarkerStart($composer, -1993663145, "CC(remember):PlayerLyrics.kt#9igjgp");
         $this$cache$iv = $composer;
         invalid$iv = $composer.changed(visible$delegate);
         $i$f$cache = 0;
         it$iv = $this$cache$iv.rememberedValue();
         var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var45;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var45 = (Function2)it$iv;
         } else {
            Object var22 = trackKey;
            int var36/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsUnavailableLine$1 */ = 0;
            var45 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        Continuation var10001 = this;
                        this.label = 1;
                        if (DelayKt.delay(5000L, var10001) == var2) {
                           return var2;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  PlayerLyricsKt.LyricsUnavailableLine$lambda$2(visible$delegate, false);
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
            var10000 = var22;
            Object value$iv = var45;
            $this$cache$iv.updateRememberedValue(value$iv);
            var45 = (Function2)value$iv;
         }

         Function2 var24 = var45;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var10000, var24, $composer, 14 & $dirty);
         State alpha$delegatex = AnimateAsStateKt.animateFloatAsState(
            LyricsUnavailableLine$lambda$1(visible$delegate) ? 0.55F : 0.0F,
            AnimationSpecKt.tween$default(900, 0, null, 6, null),
            0.0F,
            "lyricsUnavailableAlpha",
            null,
            $composer,
            3120,
            20
         );
         String var27 = StringResourcesKt.stringResource(String0_commonMainKt.getLyrics_not_available(Res.string.INSTANCE), $composer, 0);
         TextStyle var29 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium();
         long var31 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         int $this$dp$iv = 4;
         int $i$f$getDp = 0;
         Modifier var43 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            modifier, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 1, null
         );
         ComposerKt.sourceInformationMarkerStart($composer, -1993643996, "CC(remember):PlayerLyrics.kt#9igjgp");
         Composer var40 = $composer;
         boolean invalid$ivx = $composer.changed(alpha$delegatex);
         int $i$f$cachex = 0;
         Object it$ivx = var40.rememberedValue();
         int var19/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var47;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var47 = (Function1)it$ivx;
         } else {
            Modifier var41 = var43;
            int var20/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsUnavailableLine$2 */ = 0;
            var47 = PlayerLyricsKt::LyricsUnavailableLine$lambda$5$0;
            var43 = var41;
            Object value$iv = var47;
            var40.updateRememberedValue(value$iv);
            var47 = (Function1)value$iv;
         }

         Function1 var39 = var47;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var37 = GraphicsLayerModifierKt.graphicsLayer(var43, var39);
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            var27,
            var37,
            var31,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */,
            false,
            1,
            0,
            null,
            var29,
            $composer,
            384,
            3120,
            55288
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var44 = $composer.endRestartGroup();
      if (var44 != null) {
         var44.updateScope(PlayerLyricsKt::LyricsUnavailableLine$lambda$6);
      }
   }

   @FunctionKeyMeta(key = -1396667757, startOffset = 156789, endOffset = 157117)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void LyricsLoadingLine(String text, Modifier modifier, Composer $composer, int $changed, int var4) {
      $composer = $composer.startRestartGroup(-1396667757);
      ComposerKt.sourceInformation($composer, "C(LyricsLoadingLine)N(text,modifier)3296@156919L10,3294@156862L253:PlayerLyrics.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(text) ? 4 : 2;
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
            ComposerKt.traceEventStart(-1396667757, $dirty, -1, "com.music.bitchord.ui.player.LyricsLoadingLine (PlayerLyrics.kt:3293)");
         }

         TextStyle var6 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium();
         long var7 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.55F, 0.0F, 0.0F, 0.0F, 14, null
         );
         int var9 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         int $this$dp$iv = 4;
         int $i$f$getDp = 0;
         Modifier var10 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            modifier, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 1, null
         );
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            text, var10, var7, 0L, null, null, null, 0L, null, null, 0L, var9, false, 1, 0, null, var6, $composer, 384 | 14 & $dirty, 3120, 55288
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(PlayerLyricsKt::LyricsLoadingLine$lambda$0);
      }
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @FunctionKeyMeta(key = -1790646865, startOffset = 158314, endOffset = 169195)
   @Composable
   @NotNull
   public static final LyricsTranslationUi rememberLyricsTranslation(
      @NotNull String trackId,
      @Nullable List<LyricLine> lyrics,
      @Nullable LyricsSource lyricsSource,
      boolean lyricsUnavailable,
      @NotNull String loadingText,
      @NotNull Haptics haptics,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(trackId, "trackId");
      Intrinsics.checkNotNullParameter(loadingText, "loadingText");
      Intrinsics.checkNotNullParameter(haptics, "haptics");
      ComposerKt.sourceInformationMarkerStart(
         $composer,
         -1790646865,
         "C(rememberLyricsTranslation)N(trackId,lyrics,lyricsSource,lyricsUnavailable,loadingText,haptics)3341@158680L29,3342@158737L16,3343@158821L29,3348@159162L183,3353@159380L149,3357@159636L78,3358@159755L57,3359@159847L51,3360@159940L58,3361@160027L134,3364@160191L134,3367@160355L105,3372@160652L42,3373@160721L89,3376@160838L89,3379@160987L112,3379@160932L167,3401@162117L24,3402@162200L2484,3455@164745L2489:PlayerLyrics.kt#weqrxu"
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1790646865, $changed, -1, "com.music.bitchord.ui.player.rememberLyricsTranslation (PlayerLyrics.kt:3340)");
      }

      State reduceTranslationMotion$delegate = FlowExtKt.collectAsStateWithLifecycle(
         PlayerHostKt.getPlayerSettings().getReduceAnimation(), (LifecycleOwner)null, null, null, $composer, 0, 7
      );
      String configuredLocale = PlayerPlatformUi_jvmKt.appLanguageTag($composer, 0);
      State preferredTranslation$delegate = FlowExtKt.collectAsStateWithLifecycle(
         PlayerHostKt.getPlayerSettings().getTranslationLanguage(), (LifecycleOwner)null, null, null, $composer, 0, 7
      );
      String translationLanguageName = rememberLyricsTranslation$lambda$1(preferredTranslation$delegate);
      ComposerKt.sourceInformationMarkerStart($composer, 1470275750, "CC(remember):PlayerLyrics.kt#9igjgp");
      Composer translationUnavailableMessage = $composer;
      boolean invalid$iv = $composer.changed(configuredLocale) | $composer.changed(translationLanguageName);
      int $i$f$cache = 0;
      Object it$iv = translationUnavailableMessage.rememberedValue();
      int var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var163;
      if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
         var163 = (String)it$iv;
      } else {
         int var19/* $VF was: $i$a$-cache-PlayerLyricsKt$rememberLyricsTranslation$translationLanguage$1 */ = 0;
         CharSequence showingTranslation = rememberLyricsTranslation$lambda$1(preferredTranslation$delegate);
         if (StringsKt.isBlank(showingTranslation)) {
            int var21/* $VF was: $i$a$-ifBlank-PlayerLyricsKt$rememberLyricsTranslation$translationLanguage$1$1 */ = 0;
            CharSequence translationTransition$delegate = Locale.forLanguageTag(configuredLocale).getLanguage();
            if (StringsKt.isBlank(translationTransition$delegate)) {
               int var23/* $VF was: $i$a$-ifBlank-PlayerLyricsKt$rememberLyricsTranslation$translationLanguage$1$1$1 */ = 0;
               var163 = "en";
            } else {
               var163 = translationTransition$delegate;
            }

            var163 = var163;
         } else {
            var163 = showingTranslation;
         }

         Object value$iv = var163;
         translationUnavailableMessage.updateRememberedValue(value$iv);
         var163 = (String)value$iv;
      }

      String alreadyInLanguageMessage = var163;
      ComposerKt.sourceInformationMarkerEnd($composer);
      String translationLanguage = alreadyInLanguageMessage;
      ComposerKt.sourceInformationMarkerStart($composer, 1470282692, "CC(remember):PlayerLyrics.kt#9igjgp");
      translationUnavailableMessage = $composer;
      invalid$iv = $composer.changed(configuredLocale) | $composer.changed(translationLanguage);
      $i$f$cache = 0;
      it$iv = translationUnavailableMessage.rememberedValue();
      var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
         var163 = (String)it$iv;
      } else {
         int var61/* $VF was: $i$a$-cache-PlayerLyricsKt$rememberLyricsTranslation$translationLanguageName$1 */ = 0;
         Intrinsics.checkNotNull(translationLanguage);
         Locale var10001 = Locale.forLanguageTag(configuredLocale);
         Intrinsics.checkNotNullExpressionValue(var10001, "forLanguageTag(...)");
         Object value$iv = TranslationLanguagesKt.translationLanguageName(translationLanguage, var10001);
         translationUnavailableMessage.updateRememberedValue(value$iv);
         var163 = (String)value$iv;
      }

      alreadyInLanguageMessage = var163;
      ComposerKt.sourceInformationMarkerEnd($composer);
      translationLanguageName = alreadyInLanguageMessage;
      StringResource var165 = String0_commonMainKt.getLyrics_already_in_language(Res.string.INSTANCE);
      Object[] var50 = new Object[]{translationLanguageName};
      alreadyInLanguageMessage = StringResourcesKt.stringResource(var165, var50, $composer, 0);
      String translationUnavailableMessagex = StringResourcesKt.stringResource(
         String0_commonMainKt.getLyrics_translation_unavailable(Res.string.INSTANCE), $composer, 0
      );
      String alreadyRomanizedMessage = StringResourcesKt.stringResource(String0_commonMainKt.getLyrics_already_romanized(Res.string.INSTANCE), $composer, 0);
      String romanizationUnavailableMessage = StringResourcesKt.stringResource(
         String0_commonMainKt.getLyrics_romanization_unavailable(Res.string.INSTANCE), $composer, 0
      );
      ComposerKt.sourceInformationMarkerStart($composer, 1470303381, "CC(remember):PlayerLyrics.kt#9igjgp");
      Composer var62 = $composer;
      boolean invalid$ivx = (($changed & 14 ^ 6) > 4 && $composer.changed(trackId) || ($changed & 6) == 4)
         | $composer.changed(translationLanguage)
         | $composer.changed(lyrics);
      int $i$f$cachex = 0;
      Object it$ivx = var62.rememberedValue();
      int var78/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
      Object var166;
      if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
         var166 = it$ivx;
      } else {
         int var83/* $VF was: $i$a$-cache-PlayerLyricsKt$rememberLyricsTranslation$translationState$2 */ = 0;
         Object value$iv = SnapshotStateKt.mutableStateOf$default(LyricsTranslationUiState.Idle.INSTANCE, null, 2, null);
         var62.updateRememberedValue(value$iv);
         var166 = value$iv;
      }

      MutableState var59 = (MutableState)var166;
      ComposerKt.sourceInformationMarkerEnd($composer);
      it$iv = var59;
      ComposerKt.sourceInformationMarkerStart($composer, 1470308629, "CC(remember):PlayerLyrics.kt#9igjgp");
      Composer var67 = $composer;
      boolean invalid$ivxx = (($changed & 14 ^ 6) > 4 && $composer.changed(trackId) || ($changed & 6) == 4)
         | $composer.changed(translationLanguage)
         | $composer.changed(lyrics);
      it$ivx = 0;
      var78/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var67.rememberedValue();
      int var85/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
      if (!invalid$ivxx && var78/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ != Composer.Companion.getEmpty()) {
         var166 = var78/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
      } else {
         int var25/* $VF was: $i$a$-cache-PlayerLyricsKt$rememberLyricsTranslation$romanizationState$2 */ = 0;
         Object value$iv = SnapshotStateKt.mutableStateOf$default(LyricsTranslationUiState.Idle.INSTANCE, null, 2, null);
         var67.updateRememberedValue(value$iv);
         var166 = value$iv;
      }

      MutableState var63 = (MutableState)var166;
      ComposerKt.sourceInformationMarkerEnd($composer);
      MutableState romanizationState$delegate = var63;
      ComposerKt.sourceInformationMarkerStart($composer, 1470313848, "CC(remember):PlayerLyrics.kt#9igjgp");
      Composer var72 = $composer;
      it$ivx = (($changed & 14 ^ 6) > 4 && $composer.changed(trackId) || ($changed & 6) == 4)
         | $composer.changed(translationLanguage)
         | $composer.changed(lyrics);
      var78/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
      var85/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = (int)var72.rememberedValue();
      int var91/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
      if (!it$ivx && var85/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ != Composer.Companion.getEmpty()) {
         var166 = var85/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */;
      } else {
         int var26/* $VF was: $i$a$-cache-PlayerLyricsKt$rememberLyricsTranslation$lyricsDisplayMode$2 */ = 0;
         Object value$iv = SnapshotStateKt.mutableStateOf$default(LyricsDisplayMode.Original, null, 2, null);
         var72.updateRememberedValue(value$iv);
         var166 = value$iv;
      }

      MutableState var68 = (MutableState)var166;
      ComposerKt.sourceInformationMarkerEnd($composer);
      MutableState lyricsDisplayMode$delegate = var68;
      invalid$ivx = rememberLyricsTranslation$lambda$11(lyricsDisplayMode$delegate) == LyricsDisplayMode.Translated;
      invalid$ivxx = rememberLyricsTranslation$lambda$11(lyricsDisplayMode$delegate) == LyricsDisplayMode.Romanized;
      ComposerKt.sourceInformationMarkerStart($composer, 1470323289, "CC(remember):PlayerLyrics.kt#9igjgp");
      Composer var87 = $composer;
      boolean invalid$ivxxx = ($changed & 14 ^ 6) > 4 && $composer.changed(trackId) || ($changed & 6) == 4;
      int $i$f$cachexx = 0;
      Object it$ivxx = var87.rememberedValue();
      int var28/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
      if (!invalid$ivxxx && it$ivxx != Composer.Companion.getEmpty()) {
         var166 = it$ivxx;
      } else {
         int var29/* $VF was: $i$a$-cache-PlayerLyricsKt$rememberLyricsTranslation$translationTransition$2 */ = 0;
         Object value$iv = SnapshotIntStateKt.mutableIntStateOf(0);
         var87.updateRememberedValue(value$iv);
         var166 = value$iv;
      }

      MutableIntState var81 = (MutableIntState)var166;
      ComposerKt.sourceInformationMarkerEnd($composer);
      it$ivx = var81;
      ComposerKt.sourceInformationMarkerStart($composer, 1470325544, "CC(remember):PlayerLyrics.kt#9igjgp");
      Composer var93 = $composer;
      boolean invalid$ivxxxx = (($changed & 14 ^ 6) > 4 && $composer.changed(trackId) || ($changed & 6) == 4)
         | $composer.changed(translationLanguage)
         | $composer.changed(lyrics);
      it$ivxx = 0;
      var28/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = (int)var93.rememberedValue();
      int var112/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
      if (!invalid$ivxxxx && var28/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ != Composer.Companion.getEmpty()) {
         var166 = var28/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */;
      } else {
         int var30/* $VF was: $i$a$-cache-PlayerLyricsKt$rememberLyricsTranslation$translationJob$2 */ = 0;
         Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
         var93.updateRememberedValue(value$iv);
         var166 = value$iv;
      }

      MutableState var88 = (MutableState)var166;
      ComposerKt.sourceInformationMarkerEnd($composer);
      MutableState translationJob$delegate = var88;
      ComposerKt.sourceInformationMarkerStart($composer, 1470329288, "CC(remember):PlayerLyrics.kt#9igjgp");
      Composer var100 = $composer;
      it$ivxx = (($changed & 14 ^ 6) > 4 && $composer.changed(trackId) || ($changed & 6) == 4)
         | $composer.changed(translationLanguage)
         | $composer.changed(lyrics);
      var28/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
      var112/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = (int)var100.rememberedValue();
      int var121/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
      if (!it$ivxx && var112/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ != Composer.Companion.getEmpty()) {
         var166 = var112/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */;
      } else {
         int var31/* $VF was: $i$a$-cache-PlayerLyricsKt$rememberLyricsTranslation$romanizationJob$2 */ = 0;
         Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
         var100.updateRememberedValue(value$iv);
         var166 = value$iv;
      }

      MutableState var94 = (MutableState)var166;
      ComposerKt.sourceInformationMarkerEnd($composer);
      MutableState romanizationJob$delegate = var94;
      Function0 var172 = trackId;
      String var185 = translationLanguage;
      List var10002 = lyrics;
      ComposerKt.sourceInformationMarkerStart($composer, 1470334079, "CC(remember):PlayerLyrics.kt#9igjgp");
      Composer var101 = $composer;
      it$ivxx = $composer.changed(translationJob$delegate) | $composer.changed(romanizationJob$delegate);
      var28/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
      var112/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = (int)var101.rememberedValue();
      var121/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
      Object var10003;
      if (!it$ivxx && var112/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ != Composer.Companion.getEmpty()) {
         var10003 = var112/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */;
      } else {
         List var44 = lyrics;
         String var43 = translationLanguage;
         String var42 = trackId;
         int var130/* $VF was: $i$a$-cache-PlayerLyricsKt$rememberLyricsTranslation$1 */ = 0;
         Function1 var45 = PlayerLyricsKt::rememberLyricsTranslation$lambda$22$0;
         var172 = var42;
         var185 = var43;
         var10002 = var44;
         Object value$iv = var45;
         var101.updateRememberedValue(value$iv);
         var10003 = value$iv;
      }

      Function1 var95 = (Function1)var10003;
      ComposerKt.sourceInformationMarkerEnd($composer);
      EffectsKt.DisposableEffect(var172, var185, var10002, var95, $composer, 14 & $changed | 896 & $changed << 3);
      <unknown> var173;

      List displayedLyrics = switch (rememberLyricsTranslation$lambda$11(lyricsDisplayMode$delegate)) {
         case Translated -> {
            LyricsTranslationUiState var116 = rememberLyricsTranslation$lambda$5((MutableState<LyricsTranslationUiState>)it$iv);
            LyricsTranslationUiState.Ready var175 = var116 instanceof LyricsTranslationUiState.Ready ? (LyricsTranslationUiState.Ready)var116 : null;
            if ((var116 instanceof LyricsTranslationUiState.Ready ? (LyricsTranslationUiState.Ready)var116 : null) != null) {
               yield var175.getLines();
               if (var173_2 != null) {
                  break;
               }
            }

            yield lyrics;
            if (lyrics == null) {
               yield CollectionsKt.emptyList();
            }
         }
         case Romanized -> {
            LyricsTranslationUiState var115 = rememberLyricsTranslation$lambda$8(romanizationState$delegate);
            LyricsTranslationUiState.Ready var174 = var115 instanceof LyricsTranslationUiState.Ready ? (LyricsTranslationUiState.Ready)var115 : null;
            if ((var115 instanceof LyricsTranslationUiState.Ready ? (LyricsTranslationUiState.Ready)var115 : null) != null) {
               yield var174.getLines();
               if (var173_1 != null) {
                  break;
               }
            }

            yield lyrics;
            if (lyrics == null) {
               yield CollectionsKt.emptyList();
            }
         }
         case Original -> {
            yield lyrics;
            if (lyrics == null) {
               yield CollectionsKt.emptyList();
            }
         }
         default -> throw new NoWhenBranchMatchedException();
      };

      List lyricsSubLines = switch (rememberLyricsTranslation$lambda$11(lyricsDisplayMode$delegate)) {
         case Translated -> {
            LyricsTranslationUiState var124 = rememberLyricsTranslation$lambda$5((MutableState<LyricsTranslationUiState>)it$iv);
            yield (var124 instanceof LyricsTranslationUiState.Ready ? (LyricsTranslationUiState.Ready)var124 : null) != null
               ? (var124 instanceof LyricsTranslationUiState.Ready ? (LyricsTranslationUiState.Ready)var124 : null).getLines()
               : null;
         }
         case Romanized -> {
            LyricsTranslationUiState var123 = rememberLyricsTranslation$lambda$8(romanizationState$delegate);
            yield (var123 instanceof LyricsTranslationUiState.Ready ? (LyricsTranslationUiState.Ready)var123 : null) != null
               ? (var123 instanceof LyricsTranslationUiState.Ready ? (LyricsTranslationUiState.Ready)var123 : null).getLines()
               : null;
         }
         case Original -> null;
         default -> throw new NoWhenBranchMatchedException();
      };
      Composer var117 = $composer;
      boolean var125 = false;
      int $i$f$rememberCoroutineScope = 0;
      ComposerKt.sourceInformationMarkerStart(var117, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
      Composer composer$iv = var117;
      ComposerKt.sourceInformationMarkerStart(var117, 683736516, "CC(remember):Effects.kt#9igjgp");
      Composer $i$f$cachexxx = var117;
      boolean invalid$iv$iv = (boolean)0;
      int $i$f$cachexxxx = 0;
      Object it$iv$iv = $i$f$cachexxx.rememberedValue();
      int var37/* $VF was: $i$a$-let-ComposerKt$cache$1$iv$iv */ = 0;
      if (it$iv$iv == Composer.Companion.getEmpty()) {
         int var38/* $VF was: $i$a$-cache-EffectsKt$rememberCoroutineScope$2$iv */ = 0;
         int var39/* $VF was: $i$a$-rememberCoroutineScope-EffectsKt$rememberCoroutineScope$1 */ = 0;
         Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer$iv);
         $i$f$cachexxx.updateRememberedValue(value$iv$iv);
         var172 = (CoroutineScope)value$iv$iv;
      } else {
         var172 = (CoroutineScope)it$iv$iv;
      }

      CoroutineScope var40 = var172;
      ComposerKt.sourceInformationMarkerEnd(var117);
      CoroutineScope var41 = var40;
      ComposerKt.sourceInformationMarkerEnd(var117);
      it$ivxx = var41;
      ComposerKt.sourceInformationMarkerStart($composer, 1470375267, "CC(remember):PlayerLyrics.kt#9igjgp");
      Composer var126 = $composer;
      boolean invalid$ivxxxxx = $composer.changed(it$iv)
         | $composer.changed(lyricsDisplayMode$delegate)
         | $composer.changed(invalid$ivx)
         | $composer.changed(it$ivx)
         | (($changed & 458752 ^ 196608) > 131072 && $composer.changed(haptics) || ($changed & 196608) == 131072)
         | $composer.changed(alreadyInLanguageMessage)
         | $composer.changedInstance(lyrics)
         | $composer.changed(romanizationJob$delegate)
         | $composer.changed(romanizationState$delegate)
         | $composer.changed(translationJob$delegate)
         | $composer.changedInstance(it$ivxx)
         | (($changed & 14 ^ 6) > 4 && $composer.changed(trackId) || ($changed & 6) == 4)
         | $composer.changed(translationLanguage)
         | $composer.changed(translationUnavailableMessagex);
      int $i$f$cachexxxxx = 0;
      Object it$ivxxx = var126.rememberedValue();
      invalid$iv$iv = (boolean)0;
      if (!invalid$ivxxxxx && it$ivxxx != Composer.Companion.getEmpty()) {
         var172 = (Function0)it$ivxxx;
      } else {
         $i$f$cachexxxx = 0;
         it$iv$iv = PlayerLyricsKt::rememberLyricsTranslation$lambda$23$0;
         var126.updateRememberedValue(it$iv$iv);
         var172 = (Function0)it$iv$iv;
      }

      Function0 var118 = var172;
      ComposerKt.sourceInformationMarkerEnd($composer);
      Function0 toggleTranslation = var118;
      ComposerKt.sourceInformationMarkerStart($composer, 1470456712, "CC(remember):PlayerLyrics.kt#9igjgp");
      Composer var133 = $composer;
      boolean invalid$ivxxxxxx = $composer.changed(romanizationState$delegate)
         | $composer.changed(lyricsDisplayMode$delegate)
         | $composer.changed(invalid$ivxx)
         | $composer.changed(it$ivx)
         | (($changed & 458752 ^ 196608) > 131072 && $composer.changed(haptics) || ($changed & 196608) == 131072)
         | $composer.changed(alreadyRomanizedMessage)
         | $composer.changedInstance(lyrics)
         | $composer.changed(translationJob$delegate)
         | $composer.changed(it$iv)
         | $composer.changed(romanizationJob$delegate)
         | $composer.changedInstance(it$ivxx)
         | (($changed & 14 ^ 6) > 4 && $composer.changed(trackId) || ($changed & 6) == 4)
         | $composer.changed(translationLanguage)
         | $composer.changed(romanizationUnavailableMessage);
      it$ivxxx = 0;
      invalid$iv$iv = (boolean)var133.rememberedValue();
      $i$f$cachexxxx = 0;
      if (!invalid$ivxxxxxx && invalid$iv$iv != Composer.Companion.getEmpty()) {
         var172 = invalid$iv$iv;
      } else {
         it$iv$iv = 0;
         Object value$iv = PlayerLyricsKt::rememberLyricsTranslation$lambda$24$0;
         var133.updateRememberedValue(value$iv);
         var172 = (Function0)value$iv;
      }

      Function0 var127 = var172;
      ComposerKt.sourceInformationMarkerEnd($composer);
      Function0 toggleRomanization = var127;
      String var181;
      if (rememberLyricsTranslation$lambda$5((MutableState<LyricsTranslationUiState>)it$iv) instanceof LyricsTranslationUiState.Loading) {
         $composer.startReplaceGroup(1470548760);
         ComposerKt.sourceInformation($composer, "3515@167697L73");
         StringResource var180 = String1_commonMainKt.getTranslating_lyrics_to(Res.string.INSTANCE);
         Object[] var148 = new Object[]{translationLanguageName};
         String var134 = StringResourcesKt.stringResource(var180, var148, $composer, 0);
         $composer.endReplaceGroup();
         var181 = var134;
      } else if (rememberLyricsTranslation$lambda$8(romanizationState$delegate) instanceof LyricsTranslationUiState.Loading) {
         $composer.startReplaceGroup(1470553563);
         ComposerKt.sourceInformation($composer, "3517@167848L44");
         String var135 = StringResourcesKt.stringResource(String1_commonMainKt.getRomanizing_lyrics(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var181 = var135;
      } else if (invalid$ivx) {
         $composer.startReplaceGroup(1470556375);
         ComposerKt.sourceInformation($composer, "3519@167935L72");
         StringResource var182 = String0_commonMainKt.getLyrics_translated_to(Res.string.INSTANCE);
         Object[] var149 = new Object[]{translationLanguageName};
         String var136 = StringResourcesKt.stringResource(var182, var149, $composer, 0);
         $composer.endReplaceGroup();
         var181 = var136;
      } else if (invalid$ivxx) {
         $composer.startReplaceGroup(1470560058);
         ComposerKt.sourceInformation($composer, "3521@168051L43");
         String var137 = StringResourcesKt.stringResource(String0_commonMainKt.getLyrics_romanized(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var181 = var137;
      } else if (rememberLyricsTranslation$lambda$5((MutableState<LyricsTranslationUiState>)it$iv) instanceof LyricsTranslationUiState.SameLanguage) {
         $composer.startReplaceGroup(1470564093);
         ComposerKt.sourceInformation($composer, "3523@168176L78");
         StringResource var183 = String0_commonMainKt.getLyrics_already_in_language(Res.string.INSTANCE);
         Object[] var150 = new Object[]{translationLanguageName};
         String var138 = StringResourcesKt.stringResource(var183, var150, $composer, 0);
         $composer.endReplaceGroup();
         var181 = var138;
      } else if (rememberLyricsTranslation$lambda$8(romanizationState$delegate) instanceof LyricsTranslationUiState.SameLanguage) {
         $composer.startReplaceGroup(1470569218);
         ComposerKt.sourceInformation($composer, "3525@168337L51");
         String var139 = StringResourcesKt.stringResource(String0_commonMainKt.getLyrics_already_romanized(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var181 = var139;
      } else if (lyricsSource != null) {
         $composer.startReplaceGroup(1470571911);
         ComposerKt.sourceInformation($composer, "3526@168421L56");
         StringResource var184 = String0_commonMainKt.getLyrics_by(Res.string.INSTANCE);
         Object[] var151 = new Object[]{lyricsSource.getLabel()};
         String var140 = StringResourcesKt.stringResource(var184, var151, $composer, 0);
         $composer.endReplaceGroup();
         var181 = var140;
      } else if (lyricsUnavailable) {
         $composer.startReplaceGroup(1470574649);
         ComposerKt.sourceInformation($composer, "3527@168507L42");
         String var141 = StringResourcesKt.stringResource(String0_commonMainKt.getNo_lyrics_found(Res.string.INSTANCE), $composer, 0);
         $composer.endReplaceGroup();
         var181 = var141;
      } else {
         Collection var142 = lyrics;
         if (var142 == null || var142.isEmpty()) {
            $composer.startReplaceGroup(1470577082);
            $composer.endReplaceGroup();
            var181 = loadingText;
         } else {
            $composer.startReplaceGroup(1470578020);
            ComposerKt.sourceInformation($composer, "3529@168612L53");
            String var143 = StringResourcesKt.stringResource(String0_commonMainKt.getLyrics_saved_with_download(Res.string.INSTANCE), $composer, 0);
            $composer.endReplaceGroup();
            var181 = var143;
         }
      }

      String status = var181;
      LyricsTranslationUi var144 = new LyricsTranslationUi(
         displayedLyrics,
         lyricsSubLines,
         rememberLyricsTranslation$lambda$5((MutableState<LyricsTranslationUiState>)it$iv),
         rememberLyricsTranslation$lambda$8(romanizationState$delegate),
         invalid$ivx,
         invalid$ivxx,
         rememberLyricsTranslation$lambda$14((MutableIntState)it$ivx),
         rememberLyricsTranslation$lambda$0(reduceTranslationMotion$delegate),
         status,
         toggleTranslation,
         toggleRomanization
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var144;
   }

   private static final FontFamily LocalLyricsFontFamily$lambda$0() {
      return null;
   }

   private static final Unit LyricsStatusWithChange$lambda$0$1$0(Haptics $haptics, Function0 $onStatusClick) {
      $haptics.play(Haptic.Select);
      $onStatusClick.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit LyricsStatusWithChange$lambda$1(
      String $status, Function0 $onStatusClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force
   ) {
      LyricsStatusWithChange($status, $onStatusClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit CurrentLyricStrip$lambda$1(
      List $lines,
      String $trackKey,
      LyricPlayhead $playhead,
      boolean $isPlaying,
      long $durationMs,
      boolean $lyricsUnavailable,
      String $loadingText,
      Function0 $onClick,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      CurrentLyricStrip(
         $lines,
         $trackKey,
         $playhead,
         $isPlaying,
         $durationMs,
         $lyricsUnavailable,
         $loadingText,
         $onClick,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final boolean rememberLyricClock$lambda$3(State<Boolean> $background$delegate) {
      State $this$getValue$iv = $background$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final int SweptLyricLine_ZQT0XOw$lambda$4$0(MutableLongState $clock, LyricLine $line) {
      long now = $clock.getLongValue();
      return now < $line.getAnimatesFromMs() ? 0 : (now > $line.getAnimatesUntilMs() ? 2 : 1);
   }

   private static final long SweptLyricLine_ZQT0XOw$lambda$5$0(State $phase, MutableLongState $clock, LyricLine $line) {
      return switch (((Number)$phase.getValue()).intValue()) {
         case 0 -> $line.getAnimatesFromMs() - 1L;
         case 1 -> $clock.getLongValue();
         default -> $line.getAnimatesUntilMs() + 1L;
      };
   }

   private static final Unit SweptLyricLine_ZQT0XOw$lambda$6$0$0(
      LyricLine $line, Function0 $drawnAt, float $glowRoom, CharGrowth $growth, MutableState $layout$delegate, ContentDrawScope $this$drawWithContent
   ) {
      Intrinsics.checkNotNullParameter($this$drawWithContent, "$this$drawWithContent");
      TextLayoutResult measured = SweptLyricLine_ZQT0XOw$lambda$1($layout$delegate);
      if (measured != null && !$line.getWords().isEmpty()) {
         riseWith(
            $this$drawWithContent,
            measured,
            $line,
            ((Number)$drawnAt.invoke()).longValue(),
            $this$drawWithContent.toPx_0680j_4/* $VF was: toPx-0680j_4 */($glowRoom),
            $this$drawWithContent.toPx_0680j_4/* $VF was: toPx-0680j_4 */(WORD_RISE),
            $growth
         );
      } else {
         $this$drawWithContent.drawContent();
      }

      return Unit.INSTANCE;
   }

   private static final Modifier SweptLyricLine_ZQT0XOw$lambda$6$0(
      boolean $rise, LyricLine $line, Function0 $drawnAt, float $glowRoom, CharGrowth $growth, MutableState $layout$delegate, Modifier inner
   ) {
      Intrinsics.checkNotNullParameter(inner, "inner");
      return !$rise ? inner : DrawModifierKt.drawWithContent(Modifier.Companion, PlayerLyricsKt::SweptLyricLine_ZQT0XOw$lambda$6$0$0).then(inner);
   }

   private static final Unit SweptLyricLine_ZQT0XOw$lambda$7$0(
      Function0 $drawnAt, LyricLine $line, MutableState $layout$delegate, boolean $feather, ContentDrawScope $this$drawWithContent
   ) {
      Intrinsics.checkNotNullParameter($this$drawWithContent, "$this$drawWithContent");
      long position = ((Number)$drawnAt.invoke()).longValue();
      if (position >= $line.getEndMs()) {
         $this$drawWithContent.drawContent();
      } else if (position > $line.getTimeMs()) {
         TextLayoutResult var10000 = SweptLyricLine_ZQT0XOw$lambda$1($layout$delegate);
         if (var10000 != null) {
            TextLayoutResult it = var10000;
            int var8/* $VF was: $i$a$-let-PlayerLyricsKt$SweptLyricLine$sweep$1$1$1 */ = 0;
            sweepTo($this$drawWithContent, it, $line.revealedChars(position), $line.getSweepSpans(), $feather);
         }
      }

      return Unit.INSTANCE;
   }

   private static final Unit SweptLyricLine_ZQT0XOw$lambda$8$0$0(MutableState $layout$delegate, TextLayoutResult it) {
      Intrinsics.checkNotNullParameter(it, "it");
      SweptLyricLine_ZQT0XOw$lambda$2($layout$delegate, it);
      return Unit.INSTANCE;
   }

   private static final Unit SweptLyricLine_ZQT0XOw$lambda$8$1$0(float $glowAlpha, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha($glowAlpha);
      return Unit.INSTANCE;
   }

   private static final Unit SweptLyricLine_ZQT0XOw$lambda$8$2$0(GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setCompositingStrategy_aDBOjCE/* $VF was: setCompositingStrategy-aDBOjCE */(
         CompositingStrategy.Companion.getOffscreen__NrFUSI/* $VF was: getOffscreen--NrFUSI */()
      );
      return Unit.INSTANCE;
   }

   private static final Unit SweptLyricLine_ZQT0XOw$lambda$8$3$0(
      LyricLine $line, Function0 $drawnAt, float $glowRoom, CharGrowth $growth, MutableState $layout$delegate, ContentDrawScope $this$drawWithContent
   ) {
      Intrinsics.checkNotNullParameter($this$drawWithContent, "$this$drawWithContent");
      TextLayoutResult var10000 = SweptLyricLine_ZQT0XOw$lambda$1($layout$delegate);
      if (var10000 == null) {
         return Unit.INSTANCE;
      }

      TextLayoutResult measured = var10000;
      glowGrown(
         $this$drawWithContent,
         measured,
         $line,
         ((Number)$drawnAt.invoke()).longValue(),
         $this$drawWithContent.toPx_0680j_4/* $VF was: toPx-0680j_4 */($glowRoom),
         $this$drawWithContent.toPx_0680j_4/* $VF was: toPx-0680j_4 */(WORD_RISE),
         $growth
      );
      return Unit.INSTANCE;
   }

   private static final Unit SweptLyricLine_ZQT0XOw$lambda$8$4$0(boolean $feather, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setCompositingStrategy_aDBOjCE/* $VF was: setCompositingStrategy-aDBOjCE */(
         $feather
            ? CompositingStrategy.Companion.getOffscreen__NrFUSI/* $VF was: getOffscreen--NrFUSI */()
            : CompositingStrategy.Companion.getAuto__NrFUSI/* $VF was: getAuto--NrFUSI */()
      );
      return Unit.INSTANCE;
   }

   private static final TextLayoutResult SweptLyricLine_ZQT0XOw$lambda$1(MutableState<TextLayoutResult> $layout$delegate) {
      State $this$getValue$iv = $layout$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (TextLayoutResult)$this$getValue$iv.getValue();
   }

   private static final void SweptLyricLine_ZQT0XOw$lambda$2(MutableState<TextLayoutResult> $layout$delegate, TextLayoutResult var1) {
      MutableState $this$setValue$iv = $layout$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit SweptLyricLine_ZQT0XOw$lambda$9(
      LyricLine $line,
      MutableLongState $clock,
      TextStyle $style,
      float $dimAlpha,
      Modifier $modifier,
      int $maxLines,
      int $overflow,
      float $glowAlpha,
      float $glowRadius,
      float $glowRoom,
      boolean $feather,
      boolean $rise,
      boolean $alignEnd,
      State $translationProgress,
      int $$changed,
      int $$changed1,
      int $$default,
      Composer $composer,
      int $force
   ) {
      SweptLyricLine_ZQT0XOw/* $VF was: SweptLyricLine-ZQT0XOw */(
         $line,
         $clock,
         $style,
         $dimAlpha,
         $modifier,
         $maxLines,
         $overflow,
         $glowAlpha,
         $glowRadius,
         $glowRoom,
         $feather,
         $rise,
         $alignEnd,
         $translationProgress,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit growEach$lambda$0(
      float $dx, CharGrowth $growth, float $from, float $to, float $middle, ContentDrawScope $this_growEach, DrawScope $this$clipShiftedDown
   ) {
      Intrinsics.checkNotNullParameter($this$clipShiftedDown, "$this$clipShiftedDown");
      DrawScope $this$translate_u24default$iv = $this$clipShiftedDown;
      float left$iv = $dx;
      float top$iv = 0.0F;
      int $i$f$translate = 0;
      $this$translate_u24default$iv.getDrawContext().getTransform().translate(left$iv, top$iv);

      try {
         DrawScope $this$growEach_u24lambda_u240_u240 = $this$translate_u24default$iv;
         int var12/* $VF was: $i$a$-translate$default-PlayerLyricsKt$growEach$1$1 */ = 0;
         DrawScope $this$scale_u2dFgt4K4Q$iv = $this$growEach_u24lambda_u240_u240;
         float scaleX$iv = $growth.getScale();
         float scaleY$iv = $growth.getScale();
         float x$iv = ($from + $to) / 2.0F;
         float y$iv = $middle;
         int $i$f$Offset = 0;
         float $this$withTransform$iv$iv = x$iv;
         float val2$iv$iv = y$iv;
         int $i$f$packFloats = 0;
         long v1$iv$iv = Float.floatToRawIntBits($this$withTransform$iv$iv);
         long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
         long var26 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);
         $i$f$Offset = 0;
         DrawScope $this$withTransform$iv$ivx = $this$scale_u2dFgt4K4Q$iv;
         int $i$f$withTransform = 0;
         DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$withTransform$iv$ivx.getDrawContext();
         int var28/* $VF was: $i$a$-with-DrawScopeKt$withTransform$1$iv$iv */ = 0;
         long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
         $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();

         try {
            DrawTransform $this$scale_Fgt4K4Q_u24lambda_u240$iv = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
            int var32/* $VF was: $i$a$-withTransform-DrawScopeKt$scale$1$iv */ = 0;
            $this$scale_Fgt4K4Q_u24lambda_u240$iv.scale_0AR0LA0/* $VF was: scale-0AR0LA0 */(scaleX$iv, scaleY$iv, var26);
            int var34/* $VF was: $i$a$-scale-Fgt4K4Q-PlayerLyricsKt$growEach$1$1$1 */ = 0;
            $this_growEach.drawContent();
         } finally {
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize_uvyYCjk/* $VF was: setSize-uvyYCjk */(previousSize$iv$iv);
         }
      } finally {
         $this$translate_u24default$iv.getDrawContext().getTransform().translate(-left$iv, -top$iv);
      }

      return Unit.INSTANCE;
   }

   private static final Unit sliceRisen$lambda$0(ContentDrawScope $this_sliceRisen, DrawScope $this$clipShiftedDown) {
      Intrinsics.checkNotNullParameter($this$clipShiftedDown, "$this$clipShiftedDown");
      $this_sliceRisen.drawContent();
      return Unit.INSTANCE;
   }

   private static final float TranslationToggleButton$lambda$0(State<Float> $discAlpha$delegate) {
      State $this$getValue$iv = $discAlpha$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final Unit TranslationToggleButton$lambda$3(
      LyricsTranslationUiState $state, boolean $showingTranslation, boolean $enabled, Function0 $onClick, int $$changed, Composer $composer, int $force
   ) {
      TranslationToggleButton($state, $showingTranslation, $enabled, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final float RomanizationToggleButton$lambda$0(State<Float> $discAlpha$delegate) {
      State $this$getValue$iv = $discAlpha$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final Unit RomanizationToggleButton$lambda$3(
      LyricsTranslationUiState $state, boolean $showingRomanization, boolean $enabled, Function0 $onClick, int $$changed, Composer $composer, int $force
   ) {
      RomanizationToggleButton($state, $showingRomanization, $enabled, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final int LyricsTranslationMotion$lambda$2(MutableIntState $consumedTrigger$delegate) {
      IntState $this$getValue$iv = $consumedTrigger$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return $this$getValue$iv.getIntValue();
   }

   private static final void LyricsTranslationMotion$lambda$3(MutableIntState $consumedTrigger$delegate, int var1) {
      MutableIntState $this$setValue$iv = $consumedTrigger$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      int value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setIntValue(value$iv);
   }

   private static final Unit LyricsTranslationMotion$lambda$6(
      int $trigger, boolean $reduceMotion, Modifier $modifier, Function3 $content, int $$changed, int $$default, Composer $composer, int $force
   ) {
      LyricsTranslationMotion($trigger, $reduceMotion, $modifier, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit lyricParticles_eqLRuRQ$lambda$0$2(State $progress, List $particles, ContentDrawScope $this$onDrawWithContent) {
      Intrinsics.checkNotNullParameter($this$onDrawWithContent, "$this$onDrawWithContent");
      $this$onDrawWithContent.drawContent();
      float value = ((Number)$progress.getValue()).floatValue();
      if (value > 0.0F && value < 1.0F) {
         Iterable $this$forEach$iv = $particles;
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            TranslationParticle particle = (TranslationParticle)element$iv;
            int var9/* $VF was: $i$a$-forEach-PlayerLyricsKt$lyricParticles$1$1$1 */ = 0;
            float t = RangesKt.coerceIn((value - particle.getDelay()) / 0.84F, 0.0F, 1.0F);
            float envelope = (float)Math.sin(Math.PI * t);
            float ease = 1.0F - (1.0F - t) * (1.0F - t);
            long var10000 = particle.getAnchor_F1C5BW0/* $VF was: getAnchor-F1C5BW0 */();
            long var13/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = particle.getDrift_F1C5BW0/* $VF was: getDrift-F1C5BW0 */();
            int var15/* $VF was: $i$f$getX-impl */ = 0;
            long value$iv$iv = var13/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
            int $i$f$unpackFloat1 = 0;
            int bits$iv$iv$iv = (int)(value$iv$iv >> 32);
            int $i$f$floatFromBits = 0;
            float x$iv = Float.intBitsToFloat(bits$iv$iv$iv) * ease;
            long var22/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivx */ = particle.getDrift_F1C5BW0/* $VF was: getDrift-F1C5BW0 */();
            int var24/* $VF was: $i$f$getY-impl */ = 0;
            long value$iv$ivx = var22/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivx */;
            bits$iv$iv$iv = 0;
            $i$f$floatFromBits = (int)(value$iv$ivx & 4294967295L);
            int $i$f$floatFromBitsx = 0;
            float var10001 = Float.intBitsToFloat($i$f$floatFromBits) * ease;
            int $this$dp$iv = 3;
            var15/* $VF was: $i$f$getX-impl */ = 0;
            float var42 = var10001
               + $this$onDrawWithContent.toPx_0680j_4/* $VF was: toPx-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)) * t * t;
            var15/* $VF was: $i$f$getX-impl */ = 0;
            float var41 = x$iv;
            float val2$iv$iv = var42;
            $i$f$unpackFloat1 = 0;
            long v1$iv$iv = Float.floatToRawIntBits(var41);
            long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
            long center = Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(
               var10000, Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L)
            );
            DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
               $this$onDrawWithContent,
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
               particle.getRadius() * 2.7F,
               center,
               envelope * 0.07F,
               null,
               null,
               0,
               112,
               null
            );
            DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */(
               $this$onDrawWithContent,
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
               particle.getRadius(),
               center,
               envelope * 0.58F,
               null,
               null,
               0,
               112,
               null
            );
         }
      }

      return Unit.INSTANCE;
   }

   private static final DrawResult lyricParticles_eqLRuRQ$lambda$0(TextLayoutResult $layout, float $room, State $progress, CacheDrawScope $this$drawWithCache) {
      Intrinsics.checkNotNullParameter($this$drawWithCache, "$this$drawWithCache");
      String text = $layout.getLayoutInput().getText().getText();
      Iterable $this$filter$iv = StringsKt.getIndices(text);
      int $i$f$filter = 0;
      List particles = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : particles) {
         int it = ((Number)element$iv$iv).intValue();
         int var14/* $VF was: $i$a$-filter-PlayerLyricsKt$lyricParticles$1$candidates$1 */ = 0;
         if (Character.isLetterOrDigit(text.charAt(it))) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List candidates = (List)destination$iv$iv;
      Random random = RandomKt.Random(text.hashCode());
      float inset = $this$drawWithCache.toPx_0680j_4/* $VF was: toPx-0680j_4 */($room);
      Iterable $this$map$iv = CollectionsKt.take(CollectionsKt.shuffled(candidates, random), 18);
      $i$f$filterTo = 0;
      Iterable var35 = $this$map$iv;
      var destination$iv$ivx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : var35) {
         int index = ((Number)item$iv$iv).intValue();
         Collection var29 = destination$iv$ivx;
         int var17/* $VF was: $i$a$-map-PlayerLyricsKt$lyricParticles$1$particles$1 */ = 0;
         Rect glyph = $layout.getBoundingBox(index);
         long var10002 = glyph.getCenter_F1C5BW0/* $VF was: getCenter-F1C5BW0 */();
         float $this$dp$iv = inset;
         float y$iv = inset;
         int $i$f$Offset = 0;
         float val1$iv$iv = $this$dp$iv;
         float val2$iv$iv = y$iv;
         int $i$f$packFloats = 0;
         long v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv);
         long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
         var10002 = Offset.plus_MK_Hz9U/* $VF was: plus-MK-Hz9U */(
            var10002, Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L)
         );
         float var10003 = random.nextFloat() - 0.5F;
         int $this$dp$ivx = 12;
         int $i$f$getDp = 0;
         $this$dp$iv = var10003 * $this$drawWithCache.toPx_0680j_4/* $VF was: toPx-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         y$iv = 5.0F + random.nextFloat() * 11.0F;
         $i$f$Offset = 0;
         y$iv = -$this$drawWithCache.toPx_0680j_4/* $VF was: toPx-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */(y$iv));
         $i$f$Offset = 0;
         val1$iv$iv = $this$dp$iv;
         val2$iv$iv = y$iv;
         $i$f$packFloats = 0;
         v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv);
         v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
         long var54 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);
         $this$dp$iv = 0.65F + random.nextFloat() * 0.65F;
         int $i$f$getDpx = 0;
         var29.add(
            new TranslationParticle(
               var10002,
               var54,
               $this$drawWithCache.toPx_0680j_4/* $VF was: toPx-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
               0.16F * index / RangesKt.coerceAtLeast(text.length(), 1),
               null
            )
         );
      }

      particles = (List)destination$iv$ivx;
      return $this$drawWithCache.onDrawWithContent(PlayerLyricsKt::lyricParticles_eqLRuRQ$lambda$0$2);
   }

   private static final Unit LyricsSkeleton$lambda$0$0$0$0$0$0$0$0(Brush $brush, DrawScope $this$onDrawBehind) {
      Intrinsics.checkNotNullParameter($this$onDrawBehind, "$this$onDrawBehind");
      DrawScope.drawRect_AsUm42w$default/* $VF was: drawRect-AsUm42w$default */($this$onDrawBehind, $brush, 0L, 0L, 0.0F, null, null, 0, 126, null);
      return Unit.INSTANCE;
   }

   private static final DrawResult LyricsSkeleton$lambda$0$0$0$0$0$0$0(float $column, State $sweep, CacheDrawScope $this$drawWithCache) {
      Intrinsics.checkNotNullParameter($this$drawWithCache, "$this$drawWithCache");
      float full = $this$drawWithCache.toPx_0680j_4/* $VF was: toPx-0680j_4 */($column);
      float band = full * 0.45F;
      float startX = -band + ((Number)$sweep.getValue()).floatValue() * (full + band * 2);
      androidx.compose.ui.graphics.Brush.Companion var10000 = Brush.Companion;
      Color[] var7 = new Color[]{
         Color.box_impl/* $VF was: box-impl */(
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.1F, 0.0F, 0.0F, 0.0F, 14, null
            )
         ),
         Color.box_impl/* $VF was: box-impl */(
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.26F, 0.0F, 0.0F, 0.0F, 14, null
            )
         ),
         Color.box_impl/* $VF was: box-impl */(
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.1F, 0.0F, 0.0F, 0.0F, 14, null
            )
         )
      };
      Brush brush = androidx.compose.ui.graphics.Brush.Companion.horizontalGradient_8A_3gB4$default/* $VF was: horizontalGradient-8A-3gB4$default */(
         var10000, CollectionsKt.listOf(var7), startX, startX + band, 0, 8, null
      );
      return $this$drawWithCache.onDrawBehind(PlayerLyricsKt::LyricsSkeleton$lambda$0$0$0$0$0$0$0$0);
   }

   @FunctionKeyMeta(key = -522547899, startOffset = 74528, endOffset = 76688)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LyricsSkeleton$lambda$0(State $sweep, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C1736@74879L1803:PlayerLyrics.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-522547899, $dirty, -1, "com.music.bitchord.ui.player.LyricsSkeleton.<anonymous> (PlayerLyrics.kt:1735)");
         }

         float column = $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */();
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(SKELETON_BLOCK_GAP);
         Composer $composer$iv = $composer;
         int $changed$iv = 48;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Modifier modifier$iv = Modifier.Companion;
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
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
         int var29/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$LyricsSkeleton_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var33/* $VF was: $i$a$-Column-PlayerLyricsKt$LyricsSkeleton$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1116926424, "C:PlayerLyrics.kt#weqrxu");
         $composerx.startReplaceGroup(-313124053);
         ComposerKt.sourceInformation($composerx, "*1738@75014L1644");
         Iterable $this$forEach$iv = SKELETON_BLOCKS;
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            float[] rows = (float[])element$iv;
            int var39/* $VF was: $i$a$-forEach-PlayerLyricsKt$LyricsSkeleton$1$1$1 */ = 0;
            androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$ivx = Arrangement.INSTANCE
               .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(SKELETON_LEADING);
            Composer $composer$ivxx = $composerx;
            int $changed$ivxx = 48;
            int $i$f$Columnx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
            );
            Modifier modifier$ivx = Modifier.Companion;
            androidx.compose.ui.Alignment.Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
               verticalArrangement$ivx, horizontalAlignment$ivx, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
            );
            Modifier modifier$iv$ivx = modifier$ivx;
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
            int var60/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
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
            int var63/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int $changedxx = 6 | 112 & $changed$ivxx >> 6;
            Composer $composerxx = $composer$ivxxx;
            ColumnScope $this$LyricsSkeleton_u24lambda_u240_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
            int var67/* $VF was: $i$a$-Column-PlayerLyricsKt$LyricsSkeleton$1$1$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, -2146586597, "C:PlayerLyrics.kt#weqrxu");
            $composerxx.startReplaceGroup(1039134083);
            ComposerKt.sourceInformation($composerxx, "*1749@75715L876,1740@75156L1462");
            float[] $this$forEach$ivx = rows;
            int $i$f$forEachx = 0;
            int var70 = 0;

            for (int var71 = $this$forEach$ivx.length; var70 < var71; var70++) {
               float element$ivx = $this$forEach$ivx[var70];
               float fraction = element$ivx;
               int var74/* $VF was: $i$a$-forEach-PlayerLyricsKt$LyricsSkeleton$1$1$1$1$1 */ = 0;
               Modifier var10000 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(SizeKt.fillMaxWidth(Modifier.Companion, fraction), SKELETON_BAR);
               int $this$dp$iv = 4;
               int $i$f$getDp = 0;
               var10000 = ClipKt.clip(
                  var10000,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
                  )
               );
               ComposerKt.sourceInformationMarkerStart($composerxx, 397995386, "CC(remember):PlayerLyrics.kt#9igjgp");
               Composer var85 = $composerxx;
               boolean invalid$iv = $composerxx.changed(column) | $composerxx.changed($sweep);
               int $i$f$cache = 0;
               Object it$iv = var85.rememberedValue();
               int var80/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var87;
               if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                  var87 = (Function1)it$iv;
               } else {
                  Modifier var81 = var10000;
                  int var82/* $VF was: $i$a$-cache-PlayerLyricsKt$LyricsSkeleton$1$1$1$1$1$1 */ = 0;
                  var87 = PlayerLyricsKt::LyricsSkeleton$lambda$0$0$0$0$0$0$0;
                  var10000 = var81;
                  Object value$iv = var87;
                  var85.updateRememberedValue(value$iv);
                  var87 = (Function1)value$iv;
               }

               Function1 var84 = var87;
               ComposerKt.sourceInformationMarkerEnd($composerxx);
               BoxKt.Box(DrawModifierKt.drawWithCache(var10000, var84), $composerxx, 0);
            }

            $composerxx.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         }

         $composerx.endReplaceGroup();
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

   private static final Unit LyricsSkeleton$lambda$1(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      LyricsSkeleton($modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Function0<Unit> rememberPlayerControlsOnScroll$lambda$1(State<? extends Function0<Unit>> $revealControls$delegate) {
      State $this$getValue$iv = $revealControls$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Function0<Unit>)$this$getValue$iv.getValue();
   }

   private static final Function0<Unit> rememberPlayerControlsOnScroll$lambda$2(State<? extends Function0<Unit>> $hideControls$delegate) {
      State $this$getValue$iv = $hideControls$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Function0<Unit>)$this$getValue$iv.getValue();
   }

   private static final Unit LyricsPanel$lambda$0$0(boolean it) {
      return Unit.INSTANCE;
   }

   private static final Unit LyricsPanel$lambda$1$0(int it) {
      return Unit.INSTANCE;
   }

   private static final Unit LyricsPanel$lambda$2$0(int it) {
      return Unit.INSTANCE;
   }

   private static final List LyricsPanel$lambda$5$0(boolean $isSynced, List $lines, MutableLongState $clock) {
      return !$isSynced ? CollectionsKt.emptyList() : LyricFocusKt.activeLyricRows($lines, $clock.getLongValue());
   }

   private static final int LyricsPanel$lambda$7$0(boolean $isSynced, MutableLongState $clock, List $lines) {
      int var10000;
      if (!$isSynced) {
         var10000 = -1;
      } else {
         long now = $clock.getLongValue();
         Integer var5 = CollectionsKt.firstOrNull(LyricFocusKt.activeLyricRows($lines, now + scrollLead($lines, now)));
         var10000 = var5 != null ? var5 : -1;
      }

      return var10000;
   }

   private static final int LyricsPanel$lambda$9$0(LazyListState $listState) {
      long var1/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = $listState.getLayoutInfo()
         .getViewportSize_YbymL2g/* $VF was: getViewportSize-YbymL2g */();
      int var3/* $VF was: $i$f$getHeight-impl */ = 0;
      long value$iv$iv = var1/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
      int $i$f$unpackInt2 = 0;
      return (int)(value$iv$iv & 4294967295L);
   }

   private static final Unit LyricsPanel$lambda$20$0(boolean $picking, LazyListState $listState, Function0 $onRevealControls) {
      if (!$picking && !$listState.isScrollInProgress()) {
         $onRevealControls.invoke();
      }

      return Unit.INSTANCE;
   }

   private static final Unit LyricsPanel$lambda$21$0(Function1 $onSeekToLine, MutableState $browsingByDrag$delegate, long timeMs) {
      LyricsPanel$lambda$19($browsingByDrag$delegate, false);
      $onSeekToLine.invoke(timeMs);
      return Unit.INSTANCE;
   }

   private static final Unit LyricsPanel$lambda$28$0(boolean $picking, Function0 $onRevealControls) {
      if (!$picking) {
         $onRevealControls.invoke();
      }

      return Unit.INSTANCE;
   }

   private static final boolean LyricsPanel$lambda$30$0(LazyListState $listState, float $raise, State $currentLine$delegate) {
      LazyListLayoutInfo info = $listState.getLayoutInfo();
      int line = LyricsPanel$lambda$29($currentLine$delegate);
      if (line >= 0) {
         long var5/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = info.getViewportSize_YbymL2g/* $VF was: getViewportSize-YbymL2g */();
         int var7/* $VF was: $i$f$getHeight-impl */ = 0;
         long value$iv$iv = var5/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
         int $i$f$unpackInt2 = 0;
         if ((int)(value$iv$iv & 4294967295L) != 0) {
            Iterable $this$firstOrNull$iv = info.getVisibleItemsInfo();
            var7/* $VF was: $i$f$getHeight-impl */ = 0;

            Object var29;
            label32: {
               for (Object element$iv : $this$firstOrNull$iv) {
                  LazyListItemInfo it = (LazyListItemInfo)element$iv;
                  int var11/* $VF was: $i$a$-firstOrNull-PlayerLyricsKt$LyricsPanel$sungLineAtAnchor$2$1$visible$1 */ = 0;
                  if (it.getIndex() == line) {
                     var29 = element$iv;
                     break label32;
                  }
               }

               var29 = null;
            }

            LazyListItemInfo visible = (LazyListItemInfo)var29;
            long var16/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$ivx */ = info.getViewportSize_YbymL2g/* $VF was: getViewportSize-YbymL2g */();
            int var20/* $VF was: $i$f$getHeight-implx */ = 0;
            long value$iv$ivx = var16/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$ivx */;
            int $i$f$unpackInt2x = 0;
            float var30 = (int)(value$iv$ivx & 4294967295L) / 2.0F;
            long var17/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$ivxx */ = info.getViewportSize_YbymL2g/* $VF was: getViewportSize-YbymL2g */();
            var20/* $VF was: $i$f$getHeight-implx */ = 0;
            long value$iv$ivxx = var17/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$ivxx */;
            $i$f$unpackInt2x = 0;
            float centre = var30 - (int)(value$iv$ivxx & 4294967295L) * $raise;
            if (visible != null) {
               var30 = Math.abs(visible.getOffset() - info.getViewportStartOffset() - centre);
               long var18/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$ivxxx */ = info.getViewportSize_YbymL2g/* $VF was: getViewportSize-YbymL2g */();
               var20/* $VF was: $i$f$getHeight-implx */ = 0;
               long value$iv$ivxxx = var18/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$ivxxx */;
               $i$f$unpackInt2x = 0;
               if (var30 < (int)(value$iv$ivxxx & 4294967295L) * 0.05F) {
                  return true;
               }
            }

            return false;
         }
      }

      return false;
   }

   private static final Unit LyricsPanel$lambda$45$0(MutableState $browsingByDrag$delegate) {
      LyricsPanel$lambda$19($browsingByDrag$delegate, true);
      return Unit.INSTANCE;
   }

   private static final boolean LyricsPanel$lambda$46$0$0$21$1(State<Boolean> $due$delegate) {
      State $this$getValue$iv = $due$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean LyricsPanel$lambda$46$0$0$2(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final float LyricsPanel$lambda$46$0$0$3(State<Float> $blurPx$delegate) {
      State $this$getValue$iv = $blurPx$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final float LyricsPanel$lambda$46$0$0$5(State<Float> $lineAlpha$delegate) {
      State $this$getValue$iv = $lineAlpha$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final float LyricsPanel$lambda$46$0$0$9(State<Float> $swell$delegate) {
      State $this$getValue$iv = $swell$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final boolean LyricsPanel$lambda$46$0$0$13(State<Boolean> $pressed$delegate) {
      State $this$getValue$iv = $pressed$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final float LyricsPanel$lambda$46$0$0$14(State<Float> $scale$delegate) {
      State $this$getValue$iv = $scale$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final float LyricsPanel$lambda$46$0$0$15(State<Float> $glow$delegate) {
      State $this$getValue$iv = $glow$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final Unit LyricsPanel$lambda$46$0(
      List $lines,
      boolean $isSynced,
      int $scrollLine,
      boolean $browsing,
      boolean $appleLyrics,
      int $focusLine,
      MutableState $placed$delegate,
      MutableLongState $clock,
      boolean $duet,
      boolean $glowing,
      MutableState $run$delegate,
      MutableFloatState $since,
      State $focusBlurFactor,
      Set $picked,
      boolean $picking,
      boolean $canPick,
      Function1 $onPickLine,
      Function1 $onTogglePick,
      Function1 $seekToLine,
      Function1 $onLineMeaning,
      SubLyricsReveal $subReveal,
      State $activeRows$delegate,
      State $reduceDynamicBlur$delegate,
      State $lyricsBlur$delegate,
      LazyListState $listState,
      float $raise,
      State $reduceAnimation$delegate,
      State $translationProgress,
      LazyListScope $this$LazyColumn
   ) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      LazyListScope $this$itemsIndexed_u24default$iv = $this$LazyColumn;
      List items$iv = $lines;
      Function2 key$iv = null;
      int $i$f$itemsIndexed = 0;
      $this$itemsIndexed_u24default$iv.items(
         items$iv.size(),
         null,
         new PlayerLyricsKt$LyricsPanel$lambda$46$0$$inlined$itemsIndexed$default$2(items$iv),
         ComposableLambdaKt.composableLambdaInstance(
            2039820996,
            true,
            new PlayerLyricsKt$LyricsPanel$lambda$46$0$$inlined$itemsIndexed$default$3(
               items$iv,
               $isSynced,
               $scrollLine,
               $browsing,
               $appleLyrics,
               $focusLine,
               $placed$delegate,
               $lines,
               $clock,
               $duet,
               $glowing,
               $run$delegate,
               $since,
               $focusBlurFactor,
               $picked,
               $picking,
               $canPick,
               $onPickLine,
               $onTogglePick,
               $seekToLine,
               $onLineMeaning,
               $subReveal,
               $activeRows$delegate,
               $reduceDynamicBlur$delegate,
               $lyricsBlur$delegate,
               $listState,
               $raise,
               $reduceAnimation$delegate,
               $translationProgress
            )
         )
      );
      return Unit.INSTANCE;
   }

   private static final List<Integer> LyricsPanel$lambda$6(State<? extends List<Integer>> $activeRows$delegate) {
      State $this$getValue$iv = $activeRows$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List<Integer>)$this$getValue$iv.getValue();
   }

   private static final int LyricsPanel$lambda$8(State<Integer> $leadLine$delegate) {
      State $this$getValue$iv = $leadLine$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   private static final int LyricsPanel$lambda$10(State<Integer> $viewportHeight$delegate) {
      State $this$getValue$iv = $viewportHeight$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   private static final boolean LyricsPanel$lambda$13(MutableState<Boolean> $returningHome$delegate) {
      State $this$getValue$iv = $returningHome$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void LyricsPanel$lambda$14(MutableState<Boolean> $returningHome$delegate, boolean var1) {
      MutableState $this$setValue$iv = $returningHome$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final boolean LyricsPanel$lambda$18(MutableState<Boolean> $browsingByDrag$delegate) {
      State $this$getValue$iv = $browsingByDrag$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void LyricsPanel$lambda$19(MutableState<Boolean> $browsingByDrag$delegate, boolean var1) {
      MutableState $this$setValue$iv = $browsingByDrag$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final boolean LyricsPanel$lambda$22(State<Boolean> $reduceDynamicBlur$delegate) {
      State $this$getValue$iv = $reduceDynamicBlur$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean LyricsPanel$lambda$23(State<Boolean> $lyricsBlur$delegate) {
      State $this$getValue$iv = $lyricsBlur$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean LyricsPanel$lambda$24(State<Boolean> $reduceAnimation$delegate) {
      State $this$getValue$iv = $reduceAnimation$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean LyricsPanel$lambda$25(State<Boolean> $lyricsClassic$delegate) {
      State $this$getValue$iv = $lyricsClassic$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final int LyricsPanel$lambda$29(State<Integer> $currentLine$delegate) {
      State $this$getValue$iv = $currentLine$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   private static final boolean LyricsPanel$lambda$31(State<Boolean> $sungLineAtAnchor$delegate) {
      State $this$getValue$iv = $sungLineAtAnchor$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final ScrollRun LyricsPanel$lambda$34(MutableState<ScrollRun> $run$delegate) {
      State $this$getValue$iv = $run$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (ScrollRun)$this$getValue$iv.getValue();
   }

   private static final void LyricsPanel$lambda$35(MutableState<ScrollRun> $run$delegate, ScrollRun var1) {
      MutableState $this$setValue$iv = $run$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final boolean LyricsPanel$lambda$39(MutableState<Boolean> $placed$delegate) {
      State $this$getValue$iv = $placed$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void LyricsPanel$lambda$40(MutableState<Boolean> $placed$delegate, boolean var1) {
      MutableState $this$setValue$iv = $placed$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit LyricsPanel$lambda$43(
      List $lines,
      List $subLines,
      String $trackKey,
      LyricPlayhead $playhead,
      boolean $looking,
      boolean $isPlaying,
      boolean $active,
      Function1 $onSeekToLine,
      Function1 $onLineMeaning,
      boolean $controlsOpen,
      Function0 $onRevealControls,
      Function0 $onHideControls,
      State $translationProgress,
      Function1 $onScrollingChange,
      boolean $canPick,
      boolean $picking,
      Set $picked,
      Function1 $onPickLine,
      Function1 $onTogglePick,
      float $centreRaise,
      boolean $windowed,
      Modifier $modifier,
      int $$changed,
      int $$changed1,
      int $$changed2,
      int $$default,
      Composer $composer,
      int $force
   ) {
      LyricsPanel(
         $lines,
         $subLines,
         $trackKey,
         $playhead,
         $looking,
         $isPlaying,
         $active,
         $onSeekToLine,
         $onLineMeaning,
         $controlsOpen,
         $onRevealControls,
         $onHideControls,
         $translationProgress,
         $onScrollingChange,
         $canPick,
         $picking,
         $picked,
         $onPickLine,
         $onTogglePick,
         $centreRaise,
         $windowed,
         $modifier,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         RecomposeScopeImplKt.updateChangedFlags($$changed2),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit LyricsPanel$lambda$47(
      List $lines,
      List $subLines,
      String $trackKey,
      LyricPlayhead $playhead,
      boolean $looking,
      boolean $isPlaying,
      boolean $active,
      Function1 $onSeekToLine,
      Function1 $onLineMeaning,
      boolean $controlsOpen,
      Function0 $onRevealControls,
      Function0 $onHideControls,
      State $translationProgress,
      Function1 $onScrollingChange,
      boolean $canPick,
      boolean $picking,
      Set $picked,
      Function1 $onPickLine,
      Function1 $onTogglePick,
      float $centreRaise,
      boolean $windowed,
      Modifier $modifier,
      int $$changed,
      int $$changed1,
      int $$changed2,
      int $$default,
      Composer $composer,
      int $force
   ) {
      LyricsPanel(
         $lines,
         $subLines,
         $trackKey,
         $playhead,
         $looking,
         $isPlaying,
         $active,
         $onSeekToLine,
         $onLineMeaning,
         $controlsOpen,
         $onRevealControls,
         $onHideControls,
         $translationProgress,
         $onScrollingChange,
         $canPick,
         $picking,
         $picked,
         $onPickLine,
         $onTogglePick,
         $centreRaise,
         $windowed,
         $modifier,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         RecomposeScopeImplKt.updateChangedFlags($$changed2),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit PanelVoice_TCVpFMg$lambda$6$0(MutableState $layout$delegate, TextLayoutResult it) {
      Intrinsics.checkNotNullParameter(it, "it");
      PanelVoice_TCVpFMg$lambda$5($layout$delegate, it);
      return Unit.INSTANCE;
   }

   private static final float PanelVoice_TCVpFMg$lambda$0(State<Float> $tail$delegate) {
      State $this$getValue$iv = $tail$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final float PanelVoice_TCVpFMg$lambda$1(State<Float> $tail$delegate) {
      State $this$getValue$iv = $tail$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final float PanelVoice_TCVpFMg$lambda$2(State<Float> $lit$delegate) {
      State $this$getValue$iv = $lit$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final TextLayoutResult PanelVoice_TCVpFMg$lambda$4(MutableState<TextLayoutResult> $layout$delegate) {
      State $this$getValue$iv = $layout$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (TextLayoutResult)$this$getValue$iv.getValue();
   }

   private static final void PanelVoice_TCVpFMg$lambda$5(MutableState<TextLayoutResult> $layout$delegate, TextLayoutResult var1) {
      MutableState $this$setValue$iv = $layout$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit PanelVoice_TCVpFMg$lambda$7(
      LyricLine $line,
      MutableLongState $clock,
      TextStyle $style,
      boolean $isActive,
      boolean $sung,
      boolean $synced,
      boolean $browsing,
      float $glowAlpha,
      float $room,
      boolean $alignEnd,
      State $translationProgress,
      boolean $rise,
      Modifier $modifier,
      int $$changed,
      int $$changed1,
      int $$default,
      Composer $composer,
      int $force
   ) {
      PanelVoice_TCVpFMg/* $VF was: PanelVoice-TCVpFMg */(
         $line,
         $clock,
         $style,
         $isActive,
         $sung,
         $synced,
         $browsing,
         $glowAlpha,
         $room,
         $alignEnd,
         $translationProgress,
         $rise,
         $modifier,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final boolean rememberSubLyricsReveal$lambda$0(State<Boolean> $reduceAnimation$delegate) {
      State $this$getValue$iv = $reduceAnimation$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit revealBelow$lambda$0$0$0(Placeable $placeable, float $open, GraphicsLayerScope $this$placeWithLayer) {
      Intrinsics.checkNotNullParameter($this$placeWithLayer, "$this$placeWithLayer");
      $this$placeWithLayer.setTranslationY(-$placeable.getHeight() * (1.0F - $open) * 0.6F);
      $this$placeWithLayer.setAlpha($open * $open);
      return Unit.INSTANCE;
   }

   private static final Unit revealBelow$lambda$0$0(Placeable $placeable, float $open, PlacementScope $this$layout) {
      Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
      PlacementScope.placeWithLayer$default($this$layout, $placeable, 0, 0, 0.0F, PlayerLyricsKt::revealBelow$lambda$0$0$0, 4, null);
      return Unit.INSTANCE;
   }

   private static final MeasureResult revealBelow$lambda$0(State $progress, MeasureScope $this$layout, Measurable measurable, Constraints constraints) {
      Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
      Intrinsics.checkNotNullParameter(measurable, "measurable");
      Placeable placeable = measurable.measure_BRTryo0/* $VF was: measure-BRTryo0 */(constraints.unbox_impl/* $VF was: unbox-impl */());
      float open = ((Number)$progress.getValue()).floatValue();
      int height = MathKt.roundToInt(placeable.getHeight() * open);
      return MeasureScope.layout$default($this$layout, placeable.getWidth(), height, null, PlayerLyricsKt::revealBelow$lambda$0$0, 4, null);
   }

   private static final Unit revealBacking$lambda$0$0$0(float $open, float $rise, boolean $alignEnd, GraphicsLayerScope $this$placeWithLayer) {
      Intrinsics.checkNotNullParameter($this$placeWithLayer, "$this$placeWithLayer");
      $this$placeWithLayer.setAlpha(RangesKt.coerceAtMost($open * 1.6F, 1.0F));
      $this$placeWithLayer.setTranslationY($rise * (1.0F - $open));
      float grow = 0.94F + 0.060000002F * $open;
      $this$placeWithLayer.setScaleX(grow);
      $this$placeWithLayer.setScaleY(grow);
      $this$placeWithLayer.setTransformOrigin___ExYCQ/* $VF was: setTransformOrigin-__ExYCQ */(TransformOriginKt.TransformOrigin($alignEnd ? 1.0F : 0.0F, 0.0F));
      return Unit.INSTANCE;
   }

   private static final Unit revealBacking$lambda$0$0(Placeable $placeable, float $open, float $rise, boolean $alignEnd, PlacementScope $this$layout) {
      Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
      PlacementScope.placeWithLayer$default($this$layout, $placeable, 0, 0, 0.0F, PlayerLyricsKt::revealBacking$lambda$0$0$0, 4, null);
      return Unit.INSTANCE;
   }

   private static final MeasureResult revealBacking$lambda$0(
      State $progress, boolean $alignEnd, MeasureScope $this$layout, Measurable measurable, Constraints constraints
   ) {
      Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
      Intrinsics.checkNotNullParameter(measurable, "measurable");
      Placeable placeable = measurable.measure_BRTryo0/* $VF was: measure-BRTryo0 */(constraints.unbox_impl/* $VF was: unbox-impl */());
      float open = ((Number)$progress.getValue()).floatValue();
      float rise = $this$layout.toPx_0680j_4/* $VF was: toPx-0680j_4 */(BACKING_RISE);
      return MeasureScope.layout$default(
         $this$layout, placeable.getWidth(), MathKt.roundToInt(placeable.getHeight() * open), null, PlayerLyricsKt::revealBacking$lambda$0$0, 4, null
      );
   }

   private static final boolean withoutBracketPunctuation$lambda$0$0(char it) {
      return it == '(' || it == ')';
   }

   private static final int CurrentLyricLine$lambda$3$0(List $lines, MutableLongState $clock) {
      List $this$indexOfLast$iv = $lines;
      int $i$f$indexOfLast = 0;
      ListIterator iterator$iv = $this$indexOfLast$iv.listIterator($this$indexOfLast$iv.size());

      int var10000;
      while (true) {
         if (iterator$iv.hasPrevious()) {
            LyricLine it = (LyricLine)iterator$iv.previous();
            int var6/* $VF was: $i$a$-indexOfLast-PlayerLyricsKt$CurrentLyricLine$index$2$1$1 */ = 0;
            if (it.getTimeMs() > $clock.getLongValue()) {
               continue;
            }

            var10000 = iterator$iv.nextIndex();
            break;
         }

         var10000 = -1;
         break;
      }

      return var10000;
   }

   private static final FiniteAnimationSpec CurrentLyricLine$lambda$8$0$0$0(IntSize var0, IntSize var1) {
      return AnimationSpecKt.snap$default(0, 1, null);
   }

   private static final int CurrentLyricLine$lambda$8$0$0$1(int height) {
      return (int)(height * 0.35F);
   }

   private static final int CurrentLyricLine$lambda$8$0$0$2(int height) {
      return -((int)(height * 0.35F));
   }

   private static final FiniteAnimationSpec CurrentLyricLine$lambda$8$0$0$3(int $duration, IntSize var1, IntSize var2) {
      return AnimationSpecKt.tween$default($duration, 0, EasingKt.getFastOutSlowInEasing(), 2, null);
   }

   private static final ContentTransform CurrentLyricLine$lambda$8$0$0(State $reduceAnimation$delegate, AnimatedContentTransitionScope $this$AnimatedContent) {
      Intrinsics.checkNotNullParameter($this$AnimatedContent, "$this$AnimatedContent");
      int duration = CurrentLyricLine$lambda$7($reduceAnimation$delegate) ? 0 : 340;
      return CurrentLyricLine$lambda$7($reduceAnimation$delegate)
         ? $this$AnimatedContent.using(
            AnimatedContentKt.togetherWith(
               EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.snap$default(0, 1, null), 0.0F, 2, null),
               EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.snap$default(0, 1, null), 0.0F, 2, null)
            ),
            AnimatedContentKt.SizeTransform(false, PlayerLyricsKt::CurrentLyricLine$lambda$8$0$0$0)
         )
         : $this$AnimatedContent.using(
            AnimatedContentKt.togetherWith(
               EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(duration, 0, EasingKt.getFastOutSlowInEasing(), 2, null), 0.0F, 2, null)
                  .plus(
                     EnterExitTransitionKt.slideInVertically(
                        AnimationSpecKt.tween$default(duration, 0, EasingKt.getFastOutSlowInEasing(), 2, null), PlayerLyricsKt::CurrentLyricLine$lambda$8$0$0$1
                     )
                  ),
               EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(duration, 0, EasingKt.getFastOutSlowInEasing(), 2, null), 0.0F, 2, null)
                  .plus(
                     EnterExitTransitionKt.slideOutVertically(
                        AnimationSpecKt.tween$default(duration, 0, EasingKt.getFastOutSlowInEasing(), 2, null), PlayerLyricsKt::CurrentLyricLine$lambda$8$0$0$2
                     )
                  )
            ),
            AnimatedContentKt.SizeTransform(false, PlayerLyricsKt::CurrentLyricLine$lambda$8$0$0$3)
         );
   }

   @FunctionKeyMeta(key = -1833816064, startOffset = 154390, endOffset = 155336)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit CurrentLyricLine$lambda$8$1(
      MutableLongState $clock, AnimatedContentScope $this$AnimatedContent, Triple var2, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$AnimatedContent, "$this$AnimatedContent");
      Intrinsics.checkNotNullParameter(var2, "$destruct$");
      ComposerKt.sourceInformation($composer, "C:PlayerLyrics.kt#weqrxu");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1833816064, $changed, -1, "com.music.bitchord.ui.player.CurrentLyricLine.<anonymous>.<anonymous> (PlayerLyrics.kt:3229)");
      }

      LyricLine lineItem = (LyricLine)var2.component2();
      String lineText = (String)var2.component3();
      boolean itemInstrumental = lineItem == null || lineItem.isGap();
      LyricLine var10000;
      if (lineItem != null) {
         LyricLine var9 = lineItem;
         LyricLine it = var9;
         int var11/* $VF was: $i$a$-takeIf-PlayerLyricsKt$CurrentLyricLine$3$2$swept$1 */ = 0;
         var10000 = !itemInstrumental && it.isWordSynced() ? var9 : null;
      } else {
         var10000 = null;
      }

      LyricLine swept = var10000;
      if (swept != null) {
         $composer.startReplaceGroup(769864365);
         ComposerKt.sourceInformation($composer, "3235@154747L10,3232@154620L341");
         SweptLyricLine_ZQT0XOw/* $VF was: SweptLyricLine-ZQT0XOw */(
            swept,
            $clock,
            MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(),
            0.55F,
            null,
            1,
            TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */(),
            0.0F,
            0.0F,
            0.0F,
            false,
            false,
            false,
            null,
            $composer,
            1772544,
            48,
            14224
         );
         $composer.endReplaceGroup();
      } else {
         $composer.startReplaceGroup(770256329);
         ComposerKt.sourceInformation($composer, "3244@155084L10,3242@154999L313");
         TextStyle var13 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium();
         long var14 = itemInstrumental
            ? Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.5F, 0.0F, 0.0F, 0.0F, 14, null
            )
            : Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         int var12 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
            lineText, null, var14, 0L, null, null, null, 0L, null, null, 0L, var12, false, 1, 0, null, var13, $composer, 0, 3120, 55290
         );
         $composer.endReplaceGroup();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit CurrentLyricLine$lambda$2(
      List $lines,
      Object $trackKey,
      LyricPlayhead $playhead,
      boolean $isPlaying,
      long $durationMs,
      Function0 $onClick,
      Modifier $modifier,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      CurrentLyricLine(
         $lines,
         $trackKey,
         $playhead,
         $isPlaying,
         $durationMs,
         $onClick,
         $modifier,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final int CurrentLyricLine$lambda$4(State<Integer> $index$delegate) {
      State $this$getValue$iv = $index$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   private static final boolean CurrentLyricLine$lambda$7(State<Boolean> $reduceAnimation$delegate) {
      State $this$getValue$iv = $reduceAnimation$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit CurrentLyricLine$lambda$9(
      List $lines,
      Object $trackKey,
      LyricPlayhead $playhead,
      boolean $isPlaying,
      long $durationMs,
      Function0 $onClick,
      Modifier $modifier,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      CurrentLyricLine(
         $lines,
         $trackKey,
         $playhead,
         $isPlaying,
         $durationMs,
         $onClick,
         $modifier,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit LyricsUnavailableLine$lambda$5$0(State $alpha$delegate, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha(LyricsUnavailableLine$lambda$4($alpha$delegate));
      return Unit.INSTANCE;
   }

   private static final boolean LyricsUnavailableLine$lambda$1(MutableState<Boolean> $visible$delegate) {
      State $this$getValue$iv = $visible$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void LyricsUnavailableLine$lambda$2(MutableState<Boolean> $visible$delegate, boolean var1) {
      MutableState $this$setValue$iv = $visible$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final float LyricsUnavailableLine$lambda$4(State<Float> $alpha$delegate) {
      State $this$getValue$iv = $alpha$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final Unit LyricsUnavailableLine$lambda$6(Object $trackKey, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      LyricsUnavailableLine($trackKey, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit LyricsLoadingLine$lambda$0(String $text, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      LyricsLoadingLine($text, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final DisposableEffectResult rememberLyricsTranslation$lambda$22$0(
      MutableState $translationJob$delegate, MutableState $romanizationJob$delegate, DisposableEffectScope $this$DisposableEffect
   ) {
      Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
      int $i$f$onDispose = 0;
      return new PlayerLyricsKt$rememberLyricsTranslation$lambda$22$0$$inlined$onDispose$1($translationJob$delegate, $romanizationJob$delegate);
   }

   private static final Unit rememberLyricsTranslation$lambda$23$0(
      boolean $showingTranslation,
      final Haptics $haptics,
      final String $alreadyInLanguageMessage,
      List $lyrics,
      CoroutineScope $translationScope,
      final MutableState $translationState$delegate,
      final MutableState $lyricsDisplayMode$delegate,
      final MutableIntState $translationTransition$delegate,
      MutableState $romanizationJob$delegate,
      MutableState $romanizationState$delegate,
      MutableState $translationJob$delegate,
      final String $trackId,
      final String $translationLanguage,
      final String $translationUnavailableMessage
   ) {
      LyricsTranslationUiState state = rememberLyricsTranslation$lambda$5($translationState$delegate);
      if (state instanceof LyricsTranslationUiState.Ready) {
         rememberLyricsTranslation$lambda$12($lyricsDisplayMode$delegate, $showingTranslation ? LyricsDisplayMode.Original : LyricsDisplayMode.Translated);
         int source = rememberLyricsTranslation$lambda$14($translationTransition$delegate);
         rememberLyricsTranslation$lambda$15($translationTransition$delegate, source + 1);
         $haptics.play(Haptic.Select);
      } else if (!Intrinsics.areEqual(state, LyricsTranslationUiState.Loading.INSTANCE)) {
         if (Intrinsics.areEqual(state, LyricsTranslationUiState.SameLanguage.INSTANCE)) {
            $haptics.play(Haptic.Tap);
            PlayerPlatform.INSTANCE.getHost().showMessage($alreadyInLanguageMessage);
         } else {
            if (!Intrinsics.areEqual(state, LyricsTranslationUiState.Idle.INSTANCE)) {
               throw new NoWhenBranchMatchedException();
            }

            List var10000 = $lyrics;
            if ($lyrics == null) {
               var10000 = CollectionsKt.emptyList();
            }

            final List source = var10000;
            if (source.isEmpty()) {
               return Unit.INSTANCE;
            }

            $haptics.play(Haptic.Tap);
            rememberLyricsTranslation$lambda$6($translationState$delegate, LyricsTranslationUiState.Loading.INSTANCE);
            Job var17 = rememberLyricsTranslation$lambda$20($romanizationJob$delegate);
            if (var17 != null) {
               Job.cancel$default(var17, (CancellationException)null, 1, null);
            }

            if (rememberLyricsTranslation$lambda$8($romanizationState$delegate) instanceof LyricsTranslationUiState.Loading) {
               rememberLyricsTranslation$lambda$9($romanizationState$delegate, LyricsTranslationUiState.Idle.INSTANCE);
            }

            Job var18 = rememberLyricsTranslation$lambda$17($translationJob$delegate);
            if (var18 != null) {
               Job.cancel$default(var18, (CancellationException)null, 1, null);
            }

            rememberLyricsTranslation$lambda$18(
               $translationJob$delegate,
               BuildersKt.launch$default(
                  $translationScope,
                  null,
                  null,
                  (Function2)(
                     new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                        int label;

                        @Override
                        public final Object invokeSuspend(Object $result) {
                           Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           Object var10000x;
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);
                                 PlayerHost var6 = PlayerPlatform.INSTANCE.getHost();
                                 String var10001 = $trackId;
                                 List var10002 = source;
                                 String var3 = $translationLanguage;
                                 Intrinsics.checkNotNull(var3);
                                 Continuation var10004 = this;
                                 this.label = 1;
                                 var10000x = var6.translateLyrics(var10001, var10002, var3, var10004);
                                 if (var10000x == var4) {
                                    return var4;
                                 }
                                 break;
                              case 1:
                                 ResultKt.throwOnFailure($result);
                                 var10000x = $result;
                                 break;
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           LyricsTranslationResult result = (LyricsTranslationResult)var10000x;
                           if (result instanceof LyricsTranslationResult.Translated) {
                              PlayerLyricsKt.rememberLyricsTranslation$lambda$6(
                                 $translationState$delegate, new LyricsTranslationUiState.Ready(((LyricsTranslationResult.Translated)result).getLines())
                              );
                              PlayerLyricsKt.rememberLyricsTranslation$lambda$12($lyricsDisplayMode$delegate, LyricsDisplayMode.Translated);
                              int var5 = PlayerLyricsKt.rememberLyricsTranslation$lambda$14($translationTransition$delegate);
                              PlayerLyricsKt.rememberLyricsTranslation$lambda$15($translationTransition$delegate, var5 + 1);
                              $haptics.play(Haptic.ToggleOn);
                           } else if (result instanceof LyricsTranslationResult.SameLanguage) {
                              PlayerLyricsKt.rememberLyricsTranslation$lambda$6($translationState$delegate, LyricsTranslationUiState.SameLanguage.INSTANCE);
                              PlayerPlatform.INSTANCE.getHost().showMessage($alreadyInLanguageMessage);
                           } else {
                              if (!Intrinsics.areEqual(result, LyricsTranslationResult.Unavailable.INSTANCE)) {
                                 throw new NoWhenBranchMatchedException();
                              }

                              PlayerLyricsKt.rememberLyricsTranslation$lambda$6($translationState$delegate, LyricsTranslationUiState.Idle.INSTANCE);
                              PlayerPlatform.INSTANCE.getHost().showMessage($translationUnavailableMessage);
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
                  ),
                  3,
                  null
               )
            );
         }
      }

      return Unit.INSTANCE;
   }

   private static final Unit rememberLyricsTranslation$lambda$24$0(
      boolean $showingRomanization,
      final Haptics $haptics,
      final String $alreadyRomanizedMessage,
      List $lyrics,
      CoroutineScope $translationScope,
      final MutableState $romanizationState$delegate,
      final MutableState $lyricsDisplayMode$delegate,
      final MutableIntState $translationTransition$delegate,
      MutableState $translationJob$delegate,
      MutableState $translationState$delegate,
      MutableState $romanizationJob$delegate,
      final String $trackId,
      final String $translationLanguage,
      final String $romanizationUnavailableMessage
   ) {
      LyricsTranslationUiState state = rememberLyricsTranslation$lambda$8($romanizationState$delegate);
      if (state instanceof LyricsTranslationUiState.Ready) {
         rememberLyricsTranslation$lambda$12($lyricsDisplayMode$delegate, $showingRomanization ? LyricsDisplayMode.Original : LyricsDisplayMode.Romanized);
         int source = rememberLyricsTranslation$lambda$14($translationTransition$delegate);
         rememberLyricsTranslation$lambda$15($translationTransition$delegate, source + 1);
         $haptics.play(Haptic.Select);
      } else if (!Intrinsics.areEqual(state, LyricsTranslationUiState.Loading.INSTANCE)) {
         if (Intrinsics.areEqual(state, LyricsTranslationUiState.SameLanguage.INSTANCE)) {
            $haptics.play(Haptic.Tap);
            PlayerPlatform.INSTANCE.getHost().showMessage($alreadyRomanizedMessage);
         } else {
            if (!Intrinsics.areEqual(state, LyricsTranslationUiState.Idle.INSTANCE)) {
               throw new NoWhenBranchMatchedException();
            }

            List var10000 = $lyrics;
            if ($lyrics == null) {
               var10000 = CollectionsKt.emptyList();
            }

            final List source = var10000;
            if (source.isEmpty()) {
               return Unit.INSTANCE;
            }

            $haptics.play(Haptic.Tap);
            rememberLyricsTranslation$lambda$9($romanizationState$delegate, LyricsTranslationUiState.Loading.INSTANCE);
            Job var17 = rememberLyricsTranslation$lambda$17($translationJob$delegate);
            if (var17 != null) {
               Job.cancel$default(var17, (CancellationException)null, 1, null);
            }

            if (rememberLyricsTranslation$lambda$5($translationState$delegate) instanceof LyricsTranslationUiState.Loading) {
               rememberLyricsTranslation$lambda$6($translationState$delegate, LyricsTranslationUiState.Idle.INSTANCE);
            }

            Job var18 = rememberLyricsTranslation$lambda$20($romanizationJob$delegate);
            if (var18 != null) {
               Job.cancel$default(var18, (CancellationException)null, 1, null);
            }

            rememberLyricsTranslation$lambda$21(
               $romanizationJob$delegate,
               BuildersKt.launch$default(
                  $translationScope,
                  null,
                  null,
                  (Function2)(
                     new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                        int label;

                        @Override
                        public final Object invokeSuspend(Object $result) {
                           Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           Object var10000x;
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);
                                 PlayerHost var6 = PlayerPlatform.INSTANCE.getHost();
                                 String var10001 = $trackId;
                                 List var10002 = source;
                                 String var3 = $translationLanguage;
                                 Intrinsics.checkNotNull(var3);
                                 Continuation var10004 = this;
                                 this.label = 1;
                                 var10000x = var6.romanizeLyrics(var10001, var10002, var3, var10004);
                                 if (var10000x == var4) {
                                    return var4;
                                 }
                                 break;
                              case 1:
                                 ResultKt.throwOnFailure($result);
                                 var10000x = $result;
                                 break;
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           LyricsRomanizationResult result = (LyricsRomanizationResult)var10000x;
                           if (result instanceof LyricsRomanizationResult.Romanized) {
                              PlayerLyricsKt.rememberLyricsTranslation$lambda$9(
                                 $romanizationState$delegate, new LyricsTranslationUiState.Ready(((LyricsRomanizationResult.Romanized)result).getLines())
                              );
                              PlayerLyricsKt.rememberLyricsTranslation$lambda$12($lyricsDisplayMode$delegate, LyricsDisplayMode.Romanized);
                              int var5 = PlayerLyricsKt.rememberLyricsTranslation$lambda$14($translationTransition$delegate);
                              PlayerLyricsKt.rememberLyricsTranslation$lambda$15($translationTransition$delegate, var5 + 1);
                              $haptics.play(Haptic.ToggleOn);
                           } else if (Intrinsics.areEqual(result, LyricsRomanizationResult.AlreadyRomanized.INSTANCE)) {
                              PlayerLyricsKt.rememberLyricsTranslation$lambda$9($romanizationState$delegate, LyricsTranslationUiState.SameLanguage.INSTANCE);
                              PlayerPlatform.INSTANCE.getHost().showMessage($alreadyRomanizedMessage);
                           } else {
                              if (!Intrinsics.areEqual(result, LyricsRomanizationResult.Unavailable.INSTANCE)) {
                                 throw new NoWhenBranchMatchedException();
                              }

                              PlayerLyricsKt.rememberLyricsTranslation$lambda$9($romanizationState$delegate, LyricsTranslationUiState.Idle.INSTANCE);
                              PlayerPlatform.INSTANCE.getHost().showMessage($romanizationUnavailableMessage);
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
                  ),
                  3,
                  null
               )
            );
         }
      }

      return Unit.INSTANCE;
   }

   private static final boolean rememberLyricsTranslation$lambda$0(State<Boolean> $reduceTranslationMotion$delegate) {
      State $this$getValue$iv = $reduceTranslationMotion$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final String rememberLyricsTranslation$lambda$1(State<String> $preferredTranslation$delegate) {
      State $this$getValue$iv = $preferredTranslation$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final LyricsTranslationUiState rememberLyricsTranslation$lambda$5(MutableState<LyricsTranslationUiState> $translationState$delegate) {
      State $this$getValue$iv = $translationState$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (LyricsTranslationUiState)$this$getValue$iv.getValue();
   }

   private static final void rememberLyricsTranslation$lambda$6(
      MutableState<LyricsTranslationUiState> $translationState$delegate, LyricsTranslationUiState var1
   ) {
      MutableState $this$setValue$iv = $translationState$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final LyricsTranslationUiState rememberLyricsTranslation$lambda$8(MutableState<LyricsTranslationUiState> $romanizationState$delegate) {
      State $this$getValue$iv = $romanizationState$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (LyricsTranslationUiState)$this$getValue$iv.getValue();
   }

   private static final void rememberLyricsTranslation$lambda$9(
      MutableState<LyricsTranslationUiState> $romanizationState$delegate, LyricsTranslationUiState var1
   ) {
      MutableState $this$setValue$iv = $romanizationState$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final LyricsDisplayMode rememberLyricsTranslation$lambda$11(MutableState<LyricsDisplayMode> $lyricsDisplayMode$delegate) {
      State $this$getValue$iv = $lyricsDisplayMode$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (LyricsDisplayMode)$this$getValue$iv.getValue();
   }

   private static final void rememberLyricsTranslation$lambda$12(MutableState<LyricsDisplayMode> $lyricsDisplayMode$delegate, LyricsDisplayMode var1) {
      MutableState $this$setValue$iv = $lyricsDisplayMode$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final int rememberLyricsTranslation$lambda$14(MutableIntState $translationTransition$delegate) {
      IntState $this$getValue$iv = $translationTransition$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return $this$getValue$iv.getIntValue();
   }

   private static final void rememberLyricsTranslation$lambda$15(MutableIntState $translationTransition$delegate, int var1) {
      MutableIntState $this$setValue$iv = $translationTransition$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      int value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setIntValue(value$iv);
   }

   private static final Job rememberLyricsTranslation$lambda$17(MutableState<Job> $translationJob$delegate) {
      State $this$getValue$iv = $translationJob$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Job)$this$getValue$iv.getValue();
   }

   private static final void rememberLyricsTranslation$lambda$18(MutableState<Job> $translationJob$delegate, Job var1) {
      MutableState $this$setValue$iv = $translationJob$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Job rememberLyricsTranslation$lambda$20(MutableState<Job> $romanizationJob$delegate) {
      State $this$getValue$iv = $romanizationJob$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Job)$this$getValue$iv.getValue();
   }

   private static final void rememberLyricsTranslation$lambda$21(MutableState<Job> $romanizationJob$delegate, Job var1) {
      MutableState $this$setValue$iv = $romanizationJob$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   static {
      int $this$dp$iv = 6;
      int $i$f$getDp = 0;
      GLOW_RADIUS = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 10;
      $i$f$getDp = 0;
      GLOW_ROOM = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 6;
      $i$f$getDp = 0;
      BACKING_RISE = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 6;
      $i$f$getDp = 0;
      SUB_LYRIC_TUCK = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 30;
      $i$f$getDp = 0;
      WIPE_FEATHER = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 3;
      $i$f$getDp = 0;
      WORD_RISE = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 44;
      $i$f$getDp = 0;
      DUET_LANE = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 40;
      $i$f$getDp = 0;
      GAP_ROW_HEIGHT = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 16;
      $i$f$getDp = 0;
      GAP_ROW_SPACING = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      float[] var12 = new float[]{1.0F, 0.42F, 0.28F, 0.2F, 0.16F};
      LINE_FALLOFF_ALPHA = var12;
      float[] var13 = new float[]{1.0F, 0.0F};
      LINE_SUNG_ALPHA = var13;
      $this$dp$iv = 29;
      $i$f$getDp = 0;
      APPLE_LYRIC_GAP = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 26;
      $i$f$getDp = 0;
      APPLE_LYRIC_HALO = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      float var16 = APPLE_LYRIC_HALO;
      $i$f$getDp = 2;
      int var2/* $VF was: $i$f$times-u2uoSUM */ = 0;
      float var17 = Dp.constructor_impl/* $VF was: constructor-impl */(var16 * $i$f$getDp);
      float var42/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */ = appleLyricPitch(1);
      var2/* $VF was: $i$f$times-u2uoSUM */ = 0;
      float var18 = Dp.constructor_impl/* $VF was: constructor-impl */(var17 + var42/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$iv */);
      float var43 = appleLyricPitch(2);
      var2/* $VF was: $i$f$times-u2uoSUM */ = 4;
      int var3/* $VF was: $i$f$times-u2uoSUMx */ = 0;
      float var44 = Dp.constructor_impl/* $VF was: constructor-impl */(var43 * var2/* $VF was: $i$f$times-u2uoSUM */);
      var2/* $VF was: $i$f$times-u2uoSUM */ = 0;
      float var19 = Dp.constructor_impl/* $VF was: constructor-impl */(var18 + var44);
      float var45 = APPLE_LYRIC_GAP;
      var2/* $VF was: $i$f$times-u2uoSUM */ = 0;
      APPLE_LYRIC_WINDOW = Dp.constructor_impl/* $VF was: constructor-impl */(var19 - var45);
      $this$dp$iv = 16;
      $i$f$getDp = 0;
      APPLE_LYRIC_SUNG_DROP = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      float var21 = APPLE_LYRIC_HALO;
      float var47/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$ivx */ = appleLyricPitch(1);
      var2/* $VF was: $i$f$times-u2uoSUM */ = 0;
      float var22 = Dp.constructor_impl/* $VF was: constructor-impl */(var21 + var47/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$ivx */);
      float var48/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$ivxx */ = APPLE_LYRIC_SUNG_DROP;
      var2/* $VF was: $i$f$times-u2uoSUM */ = 0;
      APPLE_LYRIC_SUNG_INSET = Dp.constructor_impl/* $VF was: constructor-impl */(var22 + var48/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-other$0$ivxx */);
      float[] var23 = new float[]{1.0F, 0.5F, 0.36F, 0.26F, 0.2F};
      APPLE_LYRIC_FALLOFF_ALPHA = var23;
      float[][] var24 = new float[5][];
      float[] var49 = new float[]{0.97F, 0.54F};
      var24[0] = var49;
      float[] var50 = new float[]{0.92F, 0.99F, 0.41F};
      var24[1] = var50;
      float[] var51 = new float[]{0.68F};
      var24[2] = var51;
      float[] var52 = new float[]{0.95F, 0.73F};
      var24[3] = var52;
      float[] var53 = new float[]{0.89F, 0.96F, 0.37F};
      var24[4] = var53;
      SKELETON_BLOCKS = CollectionsKt.listOf((float[][])((Object[])var24));
      $this$dp$iv = 26;
      $i$f$getDp = 0;
      SKELETON_BAR = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 15;
      $i$f$getDp = 0;
      SKELETON_LEADING = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 35;
      $i$f$getDp = 0;
      SKELETON_BLOCK_GAP = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 13;
      $i$f$getDp = 0;
      GAP_DOT_SIZE = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 5;
      $i$f$getDp = 0;
      GAP_DOT_GAP = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 20;
      $i$f$getDp = 0;
      CONTROLS_SCROLL_SLOP = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
   }
}
