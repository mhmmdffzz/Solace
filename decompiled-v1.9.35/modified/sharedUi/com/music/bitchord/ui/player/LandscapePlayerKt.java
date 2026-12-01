package com.music.bitchord.ui.player;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteractionKt;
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
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_notMobileKt;
import androidx.compose.foundation.layout.Arrangement.Vertical;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons.AutoMirrored.Rounded;
import androidx.compose.material.icons.automirrored.rounded.UndoKt;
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
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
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
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.OutlineKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SkiaBackedPath_skikoKt;
import androidx.compose.ui.graphics.Brush.Companion;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import coil3.compose.SingletonAsyncImageKt;
import coil3.request.ImageRequest;
import com.music.bitchord.data.canvas.CanvasArtwork;
import com.music.bitchord.data.model.LikeStatus;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.data.settings.MixBlend;
import com.music.bitchord.sharedui.resources.Res;
import com.music.bitchord.sharedui.resources.String0_commonMainKt;
import com.music.bitchord.sharedui.resources.String1_commonMainKt;
import com.music.bitchord.ui.haptics.Haptic;
import com.music.bitchord.ui.haptics.Haptics;
import com.music.bitchord.ui.haptics.Haptics_jvmKt;
import com.music.bitchord.ui.icons.BitChordIcons;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000Ê\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u001f\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00012\u0006\u00104\u001a\u00020\u0001H\u0002¢\u0006\u0004\b5\u00106\u001a¡\u0002\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0017\u0010;\u001a\u0013\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u0002080<¢\u0006\u0002\b>2,\u0010?\u001a(\u0012\u0004\u0012\u00020=\u0012\u0013\u0012\u00110A¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(D\u0012\u0004\u0012\u0002080@¢\u0006\u0002\b>2\u0011\u0010E\u001a\r\u0012\u0004\u0012\u0002080F¢\u0006\u0002\b>2=\u0010G\u001a9\u0012\u0013\u0012\u00110A¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(H\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(I\u0012\u0004\u0012\u0002080@¢\u0006\u0002\b>2&\u0010J\u001a\"\u0012\u0013\u0012\u00110A¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(H\u0012\u0004\u0012\u0002080<¢\u0006\u0002\b>2\u0011\u0010K\u001a\r\u0012\u0004\u0012\u0002080F¢\u0006\u0002\b>2\u0010\b\u0002\u0010L\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010F2\u0010\b\u0002\u0010M\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010F2\b\b\u0002\u0010N\u001a\u00020A2\b\b\u0002\u0010O\u001a\u00020=H\u0001¢\u0006\u0002\u0010P\u001aI\u0010Q\u001a\u0002082\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020U2\f\u0010V\u001a\b\u0012\u0004\u0012\u0002080F2\b\b\u0002\u0010O\u001a\u00020=2\b\b\u0002\u0010W\u001a\u00020A2\b\b\u0002\u0010X\u001a\u00020YH\u0003¢\u0006\u0002\u0010Z\u001aÉ\u0001\u0010_\u001a\u0002082\u0006\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020A2\u0012\u0010c\u001a\u000e\u0012\u0004\u0012\u00020d\u0012\u0004\u0012\u0002080<2\b\u0010e\u001a\u0004\u0018\u00010f2\u0006\u0010g\u001a\u00020A2\u0006\u0010h\u001a\u00020A2\u0012\u0010i\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u0002080<2\b\b\u0002\u0010O\u001a\u00020=2\b\b\u0002\u0010j\u001a\u00020A2\u000e\b\u0002\u0010k\u001a\b\u0012\u0004\u0012\u00020l0F2\u000e\b\u0002\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00120F2\b\b\u0002\u0010n\u001a\u00020o2\b\b\u0002\u0010D\u001a\u00020A2\u001e\b\u0002\u0010p\u001a\u0018\u0012\u0004\u0012\u00020q\u0012\u0004\u0012\u0002080<¢\u0006\u0002\b>¢\u0006\u0002\brH\u0001¢\u0006\u0004\bs\u0010t\u001a¨\u0001\u0010u\u001a\u0002082\u0006\u0010H\u001a\u00020A2\b\u0010v\u001a\u0004\u0018\u00010U2\f\u0010w\u001a\b\u0012\u0004\u0012\u0002080F2\u0011\u0010x\u001a\r\u0012\u0004\u0012\u0002080F¢\u0006\u0002\b>2\u0013\u0010y\u001a\u000f\u0012\u0004\u0012\u000208\u0018\u00010F¢\u0006\u0002\b>2\u0011\u0010z\u001a\r\u0012\u0004\u0012\u0002080F¢\u0006\u0002\b>2\u0011\u0010{\u001a\r\u0012\u0004\u0012\u0002080F¢\u0006\u0002\b>2\u0013\u0010|\u001a\u000f\u0012\u0004\u0012\u000208\u0018\u00010F¢\u0006\u0002\b>2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010O\u001a\u00020=H\u0001¢\u0006\u0004\b}\u0010~\u001a×\u0001\u0010\u007f\u001a\u0002082\b\u0010\u0080\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u0082\u0001\u001a\u00020A2\b\u0010\u0083\u0001\u001a\u00030\u0084\u00012\u0007\u0010\u0085\u0001\u001a\u00020A2\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u0002080F2\u000f\u0010\u0087\u0001\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010F2\u0013\u0010\u0088\u0001\u001a\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u0002080<2:\u0010\u0089\u0001\u001a5\u0012\u0016\u0012\u0014\u0018\u00010U¢\u0006\r\bB\u0012\t\bC\u0012\u0005\b\b(\u008a\u0001\u0012\u0013\u0012\u00110U¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(C\u0012\u0004\u0012\u0002080@2\t\b\u0002\u0010\u008b\u0001\u001a\u00020\u00012\u0018\b\u0002\u0010\u008c\u0001\u001a\u0011\u0012\u0005\u0012\u00030\u008d\u0001\u0012\u0004\u0012\u000208\u0018\u00010<2\b\b\u0002\u0010O\u001a\u00020=H\u0001¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u008f\u0001\u0010\u0090\u0001\u001a\u0002082\u0006\u0010h\u001a\u00020A2\u0007\u0010\u0091\u0001\u001a\u00020A2\u0007\u0010\u0092\u0001\u001a\u00020A2\u0007\u0010\u0093\u0001\u001a\u00020A2\u0007\u0010\u0094\u0001\u001a\u00020A2\u0007\u0010\u0095\u0001\u001a\u00020\u00062\r\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u0002080F2\r\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u0002080F2\r\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u0002080F2\r\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u0002080F2\r\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u0002080FH\u0001¢\u0006\u0003\u0010\u009b\u0001\u001ac\u0010\u009c\u0001\u001a\u0002082\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020U2\f\u0010V\u001a\b\u0012\u0004\u0012\u0002080F2\u0007\u0010\u009d\u0001\u001a\u00020\u00012\u0007\u0010\u009e\u0001\u001a\u00020\u00012\n\b\u0002\u0010W\u001a\u0004\u0018\u00010A2\t\b\u0002\u0010\u009f\u0001\u001a\u00020A2\b\b\u0002\u0010X\u001a\u00020YH\u0003¢\u0006\u0006\b \u0001\u0010¡\u0001\u001aì\u0001\u0010¨\u0001\u001a\u0002082\u0007\u0010©\u0001\u001a\u00020A2\u0007\u0010ª\u0001\u001a\u00020U2\u0007\u0010«\u0001\u001a\u00020U2\r\u0010¬\u0001\u001a\b\u0012\u0004\u0012\u0002080F2\t\b\u0002\u0010\u00ad\u0001\u001a\u00020A2\u0014\b\u0002\u0010®\u0001\u001a\r\u0012\u0004\u0012\u0002080F¢\u0006\u0002\b>2\u0012\u0010¯\u0001\u001a\r\u0012\u0004\u0012\u0002080F¢\u0006\u0002\b>2\u0012\u0010°\u0001\u001a\r\u0012\u0004\u0012\u0002080F¢\u0006\u0002\b>2\t\b\u0002\u0010±\u0001\u001a\u00020\u00012\t\b\u0002\u0010²\u0001\u001a\u00020A2\t\b\u0002\u0010³\u0001\u001a\u00020A2\t\b\u0002\u0010´\u0001\u001a\u00020A2\n\b\u0002\u0010µ\u0001\u001a\u00030¶\u00012\t\b\u0002\u0010·\u0001\u001a\u00020A2\b\b\u0002\u0010O\u001a\u00020=2\u0018\u0010¸\u0001\u001a\u0013\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u0002080<¢\u0006\u0002\b>H\u0001¢\u0006\u0006\b¹\u0001\u0010º\u0001\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\t\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0002\u001a\u0004\b\n\u0010\u000b\"\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u000e\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0016\u0010\u000f\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0002\u001a\u0004\b\u0010\u0010\u000b\"\u000e\u0010\u0011\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0013\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0014\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0015\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0016\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0017\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0018\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0019\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000\"\u0010\u0010\u001a\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u001b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u001c\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u001d\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u001e\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u001f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010 \u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010!\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\"\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010#\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010$\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010%\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010&\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010'\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010(\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010)\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010*\u001a\u00020\u0012X\u0080D¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u000b\"\u000e\u0010,\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000\"\u0014\u0010-\u001a\u00020.X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100\"\u000e\u0010[\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\\\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010]\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010^\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u0011\u0010¢\u0001\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0011\u0010£\u0001\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0011\u0010¤\u0001\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0011\u0010¥\u0001\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0011\u0010¦\u0001\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0011\u0010§\u0001\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006»\u0001²\u0006\u000b\u0010¼\u0001\u001a\u00020AX\u008a\u0084\u0002²\u0006\u000b\u0010½\u0001\u001a\u00020AX\u008a\u0084\u0002²\u0006\u000b\u0010¾\u0001\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\u000b\u0010¿\u0001\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\u000b\u0010À\u0001\u001a\u00020AX\u008a\u0084\u0002²\u0006\u000b\u0010Á\u0001\u001a\u00020AX\u008a\u0084\u0002²\u0006\u000b\u0010Â\u0001\u001a\u00020AX\u008a\u008e\u0002²\u0006\u000b\u0010¼\u0001\u001a\u00020AX\u008a\u0084\u0002²\u0006\u000b\u0010½\u0001\u001a\u00020AX\u008a\u0084\u0002²\u0006\u000b\u0010¾\u0001\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\u000b\u0010¿\u0001\u001a\u00020\u0012X\u008a\u0084\u0002",
   d2 = {
         "LANDSCAPE_PLAYER_MAX_WIDTH",
         "Landroidx/compose/ui/unit/Dp;",
         "F",
         "LANDSCAPE_COMPACT_HEIGHT",
         "LANDSCAPE_GUTTER_COMPACT",
         "LANDSCAPE_PANE_FADE_IN_MS",
         "",
         "LANDSCAPE_PANE_FADE_IN_DELAY_MS",
         "LANDSCAPE_PANE_FADE_OUT_MS",
         "LANDSCAPE_ART_CORNER",
         "getLANDSCAPE_ART_CORNER",
         "()F",
         "LandscapeArtShape",
         "Landroidx/compose/foundation/shape/RoundedCornerShape;",
         "LANDSCAPE_HANDLE_STRIP",
         "LANDSCAPE_LYRICS_BOTTOM_LIFT",
         "getLANDSCAPE_LYRICS_BOTTOM_LIFT",
         "LANDSCAPE_ART_SHARE",
         "",
         "LANDSCAPE_ART_CONTROLS_RESERVE",
         "LANDSCAPE_ART_MAX",
         "LANDSCAPE_ART_MIN",
         "LANDSCAPE_GAP_SHARE",
         "LANDSCAPE_GAP_MIN",
         "LANDSCAPE_GAP_MAX",
         "LANDSCAPE_SIDE_SHARE",
         "LANDSCAPE_SIDE_MIN",
         "LANDSCAPE_SIDE_MAX",
         "LANDSCAPE_VERTICAL_PADDING",
         "LANDSCAPE_SIDE_COLUMN_SHARE",
         "LANDSCAPE_CHROME_DISC",
         "LANDSCAPE_CHROME_GLYPH",
         "LANDSCAPE_CHROME_TOP",
         "LANDSCAPE_CHROME_SIDE",
         "LANDSCAPE_CHROME_MS",
         "LANDSCAPE_TRANSPORT_WIDTH",
         "LANDSCAPE_TRANSPORT_HEIGHT",
         "LANDSCAPE_SCRUBBER_GAP",
         "LANDSCAPE_CREDITS_DISC_RESERVE",
         "LANDSCAPE_TRANSPORT_GAP",
         "LANDSCAPE_VOLUME_GAP",
         "LANDSCAPE_PANEL_FADE_MS",
         "LANDSCAPE_ARTWORK_PAUSE_SCALE",
         "getLANDSCAPE_ARTWORK_PAUSE_SCALE",
         "LANDSCAPE_ARTWORK_SCALE_MS",
         "LandscapeArtworkEasing",
         "Landroidx/compose/animation/core/CubicBezierEasing;",
         "getLandscapeArtworkEasing",
         "()Landroidx/compose/animation/core/CubicBezierEasing;",
         "landscapePlayerColumns",
         "Lcom/music/bitchord/ui/player/LandscapePlayerColumns;",
         "width",
         "height",
         "landscapePlayerColumns-YgX7TsA",
         "(FF)Lcom/music/bitchord/ui/player/LandscapePlayerColumns;",
         "LandscapePlayerLayout",
         "",
         "pane",
         "Lcom/music/bitchord/ui/player/PlayerPane;",
         "background",
         "Lkotlin/Function1;",
         "Landroidx/compose/ui/Modifier;",
         "Landroidx/compose/runtime/Composable;",
         "artwork",
         "Lkotlin/Function2;",
         "",
         "Lkotlin/ParameterName;",
         "name",
         "glowRounded",
         "actions",
         "Lkotlin/Function0;",
         "controls",
         "compact",
         "paneWidth",
         "lyricsPane",
         "queuePane",
         "onDismiss",
         "onToggleFullScreen",
         "fullScreen",
         "modifier",
         "(Lcom/music/bitchord/ui/player/PlayerPane;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;III)V",
         "LandscapeChromeButton",
         "icon",
         "Landroidx/compose/ui/graphics/vector/ImageVector;",
         "contentDescription",
         "",
         "onClick",
         "selected",
         "haptic",
         "Lcom/music/bitchord/ui/haptics/Haptic;",
         "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLcom/music/bitchord/ui/haptics/Haptic;Landroidx/compose/runtime/Composer;II)V",
         "GLOW_REST",
         "GLOW_PEAK",
         "GLOW_RADIUS",
         "DECK_TURN_MILLIS",
         "LandscapeArtwork",
         "artRequest",
         "Lcoil3/request/ImageRequest;",
         "artLoaded",
         "onArtState",
         "Lcoil3/compose/AsyncImagePainter$State;",
         "canvas",
         "Lcom/music/bitchord/data/canvas/CanvasArtwork;",
         "canvasRendered",
         "isPlaying",
         "onCanvasRenderedChange",
         "pausedForTransition",
         "sleeveShape",
         "Landroidx/compose/ui/graphics/Shape;",
         "shadowFraction",
         "glowColor",
         "Landroidx/compose/ui/graphics/Color;",
         "overlay",
         "Landroidx/compose/foundation/layout/BoxScope;",
         "Lkotlin/ExtensionFunctionType;",
         "LandscapeArtwork--9UV06g",
         "(Lcoil3/request/ImageRequest;ZLkotlin/jvm/functions/Function1;Lcom/music/bitchord/data/canvas/CanvasArtwork;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;JZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V",
         "LandscapeMainPane",
         "caption",
         "onOpenCaption",
         "credits",
         "lyricStrip",
         "scrubber",
         "transport",
         "volume",
         "LandscapeMainPane-PEvISxI",
         "(ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/unit/Dp;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "LandscapeCredits",
         "song",
         "Lcom/music/bitchord/data/model/Song;",
         "signedIn",
         "likeStatus",
         "Lcom/music/bitchord/data/model/LikeStatus;",
         "showRevertCue",
         "onToggleLike",
         "onOpenMenu",
         "onOpenAlbum",
         "onOpenArtist",
         "browseId",
         "discSize",
         "onMenuBounds",
         "Landroidx/compose/ui/geometry/Rect;",
         "LandscapeCredits-Wu8B24Y",
         "(Lcom/music/bitchord/data/model/Song;ZLcom/music/bitchord/data/model/LikeStatus;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;FLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;III)V",
         "LandscapeTransportRow",
         "isLoading",
         "previousEnabled",
         "nextEnabled",
         "shuffleEnabled",
         "repeatMode",
         "onToggleShuffle",
         "onCycleRepeat",
         "onPrevious",
         "onPlayPause",
         "onNext",
         "(ZZZZZILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V",
         "TransportButton",
         "size",
         "glyphSize",
         "enabled",
         "TransportButton-xfWV6H8",
         "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lkotlin/jvm/functions/Function0;FFLjava/lang/Boolean;ZLcom/music/bitchord/ui/haptics/Haptic;Landroidx/compose/runtime/Composer;II)V",
         "LANDSCAPE_TOGGLE_TARGET",
         "LANDSCAPE_SKIP_TARGET",
         "LANDSCAPE_PLAY_TARGET",
         "LANDSCAPE_TOGGLE_GLYPH",
         "LANDSCAPE_SKIP_GLYPH",
         "LANDSCAPE_PLAY_GLYPH",
         "LandscapeLyricsPane",
         "hasLyrics",
         "placeholder",
         "status",
         "onStatusClick",
         "picking",
         "pickBar",
         "romanizationToggle",
         "translationToggle",
         "bottomInset",
         "showBar",
         "showToggles",
         "showStatus",
         "placeholderAlign",
         "Landroidx/compose/ui/Alignment;",
         "windowed",
         "panel",
         "LandscapeLyricsPane-uYRUAWA",
         "(ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FZZZLandroidx/compose/ui/Alignment;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V",
         "sharedUi",
         "hovered",
         "pressed",
         "lit",
         "squeeze",
         "reduceAnimation",
         "turntable",
         "titleOverflowing"
   }
)
@SourceDebugExtension(
   "SMAP\nLandscapePlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LandscapePlayer.kt\ncom/music/bitchord/ui/player/LandscapePlayerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,1288:1\n66#2:1289\n52#2:1290\n66#2:1291\n66#2:1292\n66#2:1293\n66#2:2403\n55#2:2473\n70#3:1294\n67#3,9:1295\n77#3:1329\n70#3:1354\n68#3,8:1355\n77#3:1388\n70#3:1425\n67#3,9:1426\n70#3:1469\n68#3,8:1470\n77#3:1509\n77#3:1513\n70#3:1556\n67#3,9:1557\n70#3:1682\n67#3,9:1683\n77#3:1717\n77#3:1725\n70#3:1726\n68#3,8:1727\n70#3:1785\n68#3,8:1786\n77#3:1821\n77#3:1829\n70#3:1854\n68#3,8:1855\n77#3:1888\n70#3:1922\n67#3,9:1923\n77#3:1957\n70#3:1958\n67#3,9:1959\n77#3:1993\n70#3:2029\n68#3,8:2030\n77#3:2063\n70#3:2099\n67#3,9:2100\n77#3:2134\n70#3:2136\n67#3,9:2137\n77#3:2171\n70#3:2184\n68#3,8:2185\n77#3:2218\n70#3:2219\n67#3,9:2220\n77#3:2254\n70#3:2255\n67#3,9:2256\n77#3:2290\n70#3:2291\n67#3,9:2292\n77#3:2326\n70#3:2549\n67#3,9:2550\n77#3:2584\n81#4,6:1304\n88#4,6:1319\n96#4:1328\n81#4,6:1363\n88#4,6:1378\n96#4:1387\n81#4,6:1435\n88#4,6:1450\n81#4,6:1478\n88#4,6:1493\n96#4:1508\n96#4:1512\n81#4,6:1524\n88#4,6:1539\n96#4:1553\n81#4,6:1566\n88#4,6:1581\n81#4,6:1598\n88#4,6:1613\n96#4:1641\n81#4,6:1653\n88#4,6:1668\n81#4,6:1692\n88#4,6:1707\n96#4:1716\n96#4:1720\n96#4:1724\n81#4,6:1735\n88#4,6:1750\n81#4,6:1763\n88#4,6:1778\n81#4,6:1794\n88#4,6:1809\n96#4:1820\n96#4:1824\n96#4:1828\n81#4,6:1863\n88#4,6:1878\n96#4:1887\n81#4,6:1900\n88#4,6:1915\n81#4,6:1932\n88#4,6:1947\n96#4:1956\n81#4,6:1968\n88#4,6:1983\n96#4:1992\n81#4,6:2005\n88#4,6:2020\n81#4,6:2038\n88#4,6:2053\n96#4:2062\n81#4,6:2076\n88#4,6:2091\n81#4,6:2109\n88#4,6:2124\n96#4:2133\n81#4,6:2146\n88#4,6:2161\n96#4:2170\n96#4:2174\n96#4:2178\n96#4:2182\n81#4,6:2193\n88#4,6:2208\n96#4:2217\n81#4,6:2229\n88#4,6:2244\n96#4:2253\n81#4,6:2265\n88#4,6:2280\n96#4:2289\n81#4,6:2301\n88#4,6:2316\n96#4:2325\n81#4,6:2338\n88#4,6:2353\n81#4,6:2366\n88#4,6:2381\n96#4:2391\n96#4:2401\n81#4,6:2411\n88#4,6:2426\n81#4,6:2443\n88#4,6:2458\n96#4:2467\n96#4:2471\n81#4,6:2484\n88#4,6:2499\n96#4:2508\n81#4,6:2559\n88#4,6:2574\n96#4:2583\n391#5,9:1310\n400#5,3:1325\n391#5,9:1369\n400#5,3:1384\n391#5,9:1441\n400#5:1456\n391#5,9:1484\n400#5:1499\n401#5,2:1506\n401#5,2:1510\n391#5,9:1530\n400#5:1545\n401#5,2:1551\n391#5,9:1572\n400#5:1587\n391#5,9:1604\n400#5:1619\n401#5,2:1639\n391#5,9:1659\n400#5:1674\n391#5,9:1698\n400#5,3:1713\n401#5,2:1718\n401#5,2:1722\n391#5,9:1741\n400#5:1756\n391#5,9:1769\n400#5:1784\n391#5,9:1800\n400#5:1815\n401#5,2:1818\n401#5,2:1822\n401#5,2:1826\n391#5,9:1869\n400#5,3:1884\n391#5,9:1906\n400#5:1921\n391#5,9:1938\n400#5,3:1953\n391#5,9:1974\n400#5,3:1989\n391#5,9:2011\n400#5:2026\n391#5,9:2044\n400#5,3:2059\n391#5,9:2082\n400#5:2097\n391#5,9:2115\n400#5,3:2130\n391#5,9:2152\n400#5,3:2167\n401#5,2:2172\n401#5,2:2176\n401#5,2:2180\n391#5,9:2199\n400#5,3:2214\n391#5,9:2235\n400#5,3:2250\n391#5,9:2271\n400#5,3:2286\n391#5,9:2307\n400#5,3:2322\n391#5,9:2344\n400#5:2359\n391#5,9:2372\n400#5:2387\n401#5,2:2389\n401#5,2:2399\n391#5,9:2417\n400#5:2432\n391#5,9:2449\n400#5,3:2464\n401#5,2:2469\n391#5,9:2490\n400#5,3:2505\n391#5,9:2565\n400#5,3:2580\n1128#6,6:1330\n1128#6,6:1336\n1128#6,6:1342\n1128#6,6:1348\n1128#6,6:1389\n1128#6,6:1395\n1128#6,6:1401\n1128#6,6:1407\n1128#6,6:1413\n1128#6,6:1419\n1128#6,6:1457\n1128#6,6:1463\n1128#6,6:1500\n1128#6,6:1620\n1128#6,6:1626\n1128#6,6:1633\n1128#6,6:1676\n1128#6,6:1830\n1128#6,6:1836\n1128#6,6:1842\n1128#6,6:1848\n1128#6,6:2393\n87#7:1514\n84#7,9:1515\n94#7:1554\n87#7:1588\n84#7,9:1589\n94#7:1642\n87#7:1890\n84#7,9:1891\n87#7:2065\n83#7,10:2066\n94#7:2175\n94#7:2183\n87#7,6:2360\n94#7:2392\n87#7:2433\n84#7,9:2434\n94#7:2468\n122#8:1546\n122#8:1547\n122#8:1548\n122#8:1549\n122#8:1550\n122#8:1555\n122#8:1632\n122#8:1675\n122#8:1816\n122#8:1817\n122#8:1889\n122#8:1994\n122#8:2027\n122#8:2028\n122#8:2064\n122#8:2098\n122#8:2135\n122#8:2327\n122#8:2388\n122#8:2404\n122#8:2474\n122#8:2510\n122#8:2511\n122#8:2512\n122#8:2513\n122#8:2514\n122#8:2539\n122#8:2585\n122#8:2586\n122#8:2587\n122#8:2588\n122#8:2589\n122#8:2590\n122#8:2591\n122#8:2592\n122#8:2593\n122#8:2594\n122#8:2595\n122#8:2596\n122#8:2597\n122#8:2598\n122#8:2599\n122#8:2600\n122#8:2601\n122#8:2602\n122#8:2603\n122#8:2604\n122#8:2605\n122#8:2606\n122#8:2607\n122#8:2608\n122#8:2609\n122#8:2610\n122#8:2611\n122#8:2612\n122#8:2613\n122#8:2614\n99#9:1643\n96#9,9:1644\n106#9:1721\n99#9,6:1757\n106#9:1825\n99#9:1995\n96#9,9:1996\n106#9:2179\n99#9:2328\n96#9,9:2329\n106#9:2402\n99#9,6:2405\n106#9:2472\n99#9:2475\n97#9,8:2476\n106#9:2509\n85#10:2515\n85#10:2516\n85#10:2517\n85#10:2518\n85#10:2540\n85#10:2541\n85#10:2542\n117#10,2:2543\n85#10:2545\n85#10:2546\n85#10:2547\n85#10:2548\n1#11:2519\n221#12,5:2520\n249#12,14:2525\n*S KotlinDebug\n*F\n+ 1 LandscapePlayer.kt\ncom/music/bitchord/ui/player/LandscapePlayerKt\n*L\n255#1:1289\n255#1:1290\n257#1:1291\n258#1:1292\n259#1:1293\n422#1:2403\n493#1:2473\n322#1:1294\n322#1:1295,9\n322#1:1329\n557#1:1354\n557#1:1355,8\n557#1:1388\n668#1:1425\n668#1:1426,9\n698#1:1469\n698#1:1470,8\n698#1:1509\n668#1:1513\n862#1:1556\n862#1:1557,9\n927#1:1682\n927#1:1683,9\n927#1:1717\n862#1:1725\n971#1:1726\n971#1:1727,8\n1006#1:1785\n1006#1:1786,8\n1006#1:1821\n971#1:1829\n1089#1:1854\n1089#1:1855,8\n1089#1:1888\n1200#1:1922\n1200#1:1923,9\n1200#1:1957\n1247#1:1958\n1247#1:1959,9\n1247#1:1993\n1258#1:2029\n1258#1:2030,8\n1258#1:2063\n1280#1:2099\n1280#1:2100,9\n1280#1:2134\n1281#1:2136\n1281#1:2137,9\n1281#1:2171\n387#1:2184\n387#1:2185,8\n387#1:2218\n400#1:2219\n400#1:2220,9\n400#1:2254\n407#1:2255\n407#1:2256,9\n407#1:2290\n456#1:2291\n456#1:2292,9\n456#1:2326\n1219#1:2549\n1219#1:2550,9\n1219#1:2584\n322#1:1304,6\n322#1:1319,6\n322#1:1328\n557#1:1363,6\n557#1:1378,6\n557#1:1387\n668#1:1435,6\n668#1:1450,6\n698#1:1478,6\n698#1:1493,6\n698#1:1508\n668#1:1512\n789#1:1524,6\n789#1:1539,6\n789#1:1553\n862#1:1566,6\n862#1:1581,6\n863#1:1598,6\n863#1:1613,6\n863#1:1641\n904#1:1653,6\n904#1:1668,6\n927#1:1692,6\n927#1:1707,6\n927#1:1716\n904#1:1720\n862#1:1724\n971#1:1735,6\n971#1:1750,6\n975#1:1763,6\n975#1:1778,6\n1006#1:1794,6\n1006#1:1809,6\n1006#1:1820\n975#1:1824\n971#1:1828\n1089#1:1863,6\n1089#1:1878,6\n1089#1:1887\n1199#1:1900,6\n1199#1:1915,6\n1200#1:1932,6\n1200#1:1947,6\n1200#1:1956\n1247#1:1968,6\n1247#1:1983,6\n1247#1:1992\n1249#1:2005,6\n1249#1:2020,6\n1258#1:2038,6\n1258#1:2053,6\n1258#1:2062\n1276#1:2076,6\n1276#1:2091,6\n1280#1:2109,6\n1280#1:2124,6\n1280#1:2133\n1281#1:2146,6\n1281#1:2161,6\n1281#1:2170\n1276#1:2174\n1249#1:2178\n1199#1:2182\n387#1:2193,6\n387#1:2208,6\n387#1:2217\n400#1:2229,6\n400#1:2244,6\n400#1:2253\n407#1:2265,6\n407#1:2280,6\n407#1:2289\n456#1:2301,6\n456#1:2316,6\n456#1:2325\n335#1:2338,6\n335#1:2353,6\n344#1:2366,6\n344#1:2381,6\n344#1:2391\n335#1:2401\n424#1:2411,6\n424#1:2426,6\n440#1:2443,6\n440#1:2458,6\n440#1:2467\n424#1:2471\n490#1:2484,6\n490#1:2499,6\n490#1:2508\n1219#1:2559,6\n1219#1:2574,6\n1219#1:2583\n322#1:1310,9\n322#1:1325,3\n557#1:1369,9\n557#1:1384,3\n668#1:1441,9\n668#1:1456\n698#1:1484,9\n698#1:1499\n698#1:1506,2\n668#1:1510,2\n789#1:1530,9\n789#1:1545\n789#1:1551,2\n862#1:1572,9\n862#1:1587\n863#1:1604,9\n863#1:1619\n863#1:1639,2\n904#1:1659,9\n904#1:1674\n927#1:1698,9\n927#1:1713,3\n904#1:1718,2\n862#1:1722,2\n971#1:1741,9\n971#1:1756\n975#1:1769,9\n975#1:1784\n1006#1:1800,9\n1006#1:1815\n1006#1:1818,2\n975#1:1822,2\n971#1:1826,2\n1089#1:1869,9\n1089#1:1884,3\n1199#1:1906,9\n1199#1:1921\n1200#1:1938,9\n1200#1:1953,3\n1247#1:1974,9\n1247#1:1989,3\n1249#1:2011,9\n1249#1:2026\n1258#1:2044,9\n1258#1:2059,3\n1276#1:2082,9\n1276#1:2097\n1280#1:2115,9\n1280#1:2130,3\n1281#1:2152,9\n1281#1:2167,3\n1276#1:2172,2\n1249#1:2176,2\n1199#1:2180,2\n387#1:2199,9\n387#1:2214,3\n400#1:2235,9\n400#1:2250,3\n407#1:2271,9\n407#1:2286,3\n456#1:2307,9\n456#1:2322,3\n335#1:2344,9\n335#1:2359\n344#1:2372,9\n344#1:2387\n344#1:2389,2\n335#1:2399,2\n424#1:2417,9\n424#1:2432\n440#1:2449,9\n440#1:2464,3\n424#1:2469,2\n490#1:2490,9\n490#1:2505,3\n1219#1:2565,9\n1219#1:2580,3\n544#1:1330,6\n560#1:1336,6\n570#1:1342,6\n574#1:1348,6\n628#1:1389,6\n630#1:1395,6\n651#1:1401,6\n655#1:1407,6\n656#1:1413,6\n673#1:1419,6\n707#1:1457,6\n713#1:1463,6\n741#1:1500,6\n864#1:1620,6\n873#1:1626,6\n886#1:1633,6\n928#1:1676,6\n1072#1:1830,6\n1092#1:1836,6\n1103#1:1842,6\n1110#1:1848,6\n372#1:2393,6\n789#1:1514\n789#1:1515,9\n789#1:1554\n863#1:1588\n863#1:1589,9\n863#1:1642\n1199#1:1890\n1199#1:1891,9\n1276#1:2065\n1276#1:2066,10\n1276#1:2175\n1199#1:2183\n344#1:2360,6\n344#1:2392\n440#1:2433\n440#1:2434,9\n440#1:2468\n799#1:1546\n801#1:1547\n804#1:1548\n807#1:1549\n810#1:1550\n845#1:1555\n883#1:1632\n924#1:1675\n1009#1:1816\n1010#1:1817\n1163#1:1889\n1252#1:1994\n1257#1:2027\n1261#1:2028\n1278#1:2064\n1280#1:2098\n1281#1:2135\n341#1:2327\n366#1:2388\n422#1:2404\n494#1:2474\n514#1:2510\n515#1:2511\n516#1:2512\n517#1:2513\n518#1:2514\n708#1:2539\n107#1:2585\n115#1:2586\n121#1:2587\n136#1:2588\n142#1:2589\n154#1:2590\n162#1:2591\n169#1:2592\n172#1:2593\n189#1:2594\n190#1:2595\n194#1:2596\n195#1:2597\n196#1:2598\n202#1:2599\n203#1:2600\n204#1:2601\n205#1:2602\n209#1:2603\n210#1:2604\n213#1:2605\n221#1:2606\n224#1:2607\n227#1:2608\n1128#1:2609\n1129#1:2610\n1130#1:2611\n1131#1:2612\n1132#1:2613\n1133#1:2614\n904#1:1643\n904#1:1644,9\n904#1:1721\n975#1:1757,6\n975#1:1825\n1249#1:1995\n1249#1:1996,9\n1249#1:2179\n335#1:2328\n335#1:2329,9\n335#1:2402\n424#1:2405,6\n424#1:2472\n490#1:2475\n490#1:2476,8\n490#1:2509\n545#1:2515\n546#1:2516\n547#1:2517\n552#1:2518\n650#1:2540\n652#1:2541\n864#1:2542\n864#1:2543,2\n1073#1:2545\n1074#1:2546\n1075#1:2547\n1080#1:2548\n690#1:2520,5\n690#1:2525,14\n*E\n"
)
public final class LandscapePlayerKt {
   private static final float LANDSCAPE_PLAYER_MAX_WIDTH;
   private static final float LANDSCAPE_COMPACT_HEIGHT;
   private static final float LANDSCAPE_GUTTER_COMPACT;
   private static final int LANDSCAPE_PANE_FADE_IN_MS = 220;
   private static final int LANDSCAPE_PANE_FADE_IN_DELAY_MS = 90;
   private static final int LANDSCAPE_PANE_FADE_OUT_MS = 140;
   private static final float LANDSCAPE_ART_CORNER;
   @NotNull
   private static final RoundedCornerShape LandscapeArtShape;
   private static final float LANDSCAPE_HANDLE_STRIP;
   private static final float LANDSCAPE_LYRICS_BOTTOM_LIFT;
   private static final float LANDSCAPE_ART_SHARE = 0.32F;
   private static final float LANDSCAPE_ART_CONTROLS_RESERVE;
   private static final float LANDSCAPE_ART_MAX;
   private static final float LANDSCAPE_ART_MIN;
   private static final float LANDSCAPE_GAP_SHARE = 0.032F;
   private static final float LANDSCAPE_GAP_MIN;
   private static final float LANDSCAPE_GAP_MAX;
   private static final float LANDSCAPE_SIDE_SHARE = 0.09F;
   private static final float LANDSCAPE_SIDE_MIN;
   private static final float LANDSCAPE_SIDE_MAX;
   private static final float LANDSCAPE_VERTICAL_PADDING;
   private static final float LANDSCAPE_SIDE_COLUMN_SHARE = 0.38F;
   private static final float LANDSCAPE_CHROME_DISC;
   private static final float LANDSCAPE_CHROME_GLYPH;
   private static final float LANDSCAPE_CHROME_TOP;
   private static final float LANDSCAPE_CHROME_SIDE;
   private static final int LANDSCAPE_CHROME_MS = 100;
   private static final float LANDSCAPE_TRANSPORT_WIDTH;
   private static final float LANDSCAPE_TRANSPORT_HEIGHT;
   private static final float LANDSCAPE_SCRUBBER_GAP;
   private static final float LANDSCAPE_CREDITS_DISC_RESERVE;
   private static final float LANDSCAPE_TRANSPORT_GAP;
   private static final float LANDSCAPE_VOLUME_GAP;
   private static final int LANDSCAPE_PANEL_FADE_MS = 400;
   private static final float LANDSCAPE_ARTWORK_PAUSE_SCALE = 0.92F;
   public static final int LANDSCAPE_ARTWORK_SCALE_MS = 450;
   @NotNull
   private static final CubicBezierEasing LandscapeArtworkEasing = new CubicBezierEasing(0.34F, 1.3F, 0.64F, 1.0F);
   private static final float GLOW_REST = 0.66F;
   private static final float GLOW_PEAK = 0.5F;
   private static final float GLOW_RADIUS = 0.95F;
   private static final int DECK_TURN_MILLIS = 4800;
   private static final float LANDSCAPE_TOGGLE_TARGET;
   private static final float LANDSCAPE_SKIP_TARGET;
   private static final float LANDSCAPE_PLAY_TARGET;
   private static final float LANDSCAPE_TOGGLE_GLYPH;
   private static final float LANDSCAPE_SKIP_GLYPH;
   private static final float LANDSCAPE_PLAY_GLYPH;

   public static final float getLANDSCAPE_ART_CORNER() {
      return LANDSCAPE_ART_CORNER;
   }

   public static final float getLANDSCAPE_LYRICS_BOTTOM_LIFT() {
      return LANDSCAPE_LYRICS_BOTTOM_LIFT;
   }

   public static final float getLANDSCAPE_ARTWORK_PAUSE_SCALE() {
      return LANDSCAPE_ARTWORK_PAUSE_SCALE;
   }

   @NotNull
   public static final CubicBezierEasing getLandscapeArtworkEasing() {
      return LandscapeArtworkEasing;
   }

   private static final LandscapePlayerColumns landscapePlayerColumns_YgX7TsA/* $VF was: landscapePlayerColumns-YgX7TsA */(float width, float height) {
      float var2 = width;
      float other$iv = 0.32F;
      int var4/* $VF was: $i$f$times-u2uoSUM */ = 0;
      Dp var10002 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var2 * other$iv));
      var2 = height;
      other$iv = LANDSCAPE_ART_CONTROLS_RESERVE;
      var4/* $VF was: $i$f$times-u2uoSUM */ = 0;
      float var17 = RangesKt.coerceAtLeast(
            ComparisonsKt.minOf(
               var10002,
               Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var2 - other$iv)),
               Dp.box_impl/* $VF was: box-impl */(LANDSCAPE_ART_MAX)
            ),
            Dp.box_impl/* $VF was: box-impl */(LANDSCAPE_ART_MIN)
         )
         .unbox_impl/* $VF was: unbox-impl */();
      var2 = width;
      other$iv = 0.032F;
      var4/* $VF was: $i$f$times-u2uoSUM */ = 0;
      float var10003 = RangesKt.coerceIn(
            Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var2 * other$iv)),
            Dp.box_impl/* $VF was: box-impl */(LANDSCAPE_GAP_MIN),
            Dp.box_impl/* $VF was: box-impl */(LANDSCAPE_GAP_MAX)
         )
         .unbox_impl/* $VF was: unbox-impl */();
      var2 = width;
      other$iv = LANDSCAPE_SIDE_SHARE;
      var4/* $VF was: $i$f$times-u2uoSUM */ = 0;
      float var10004 = RangesKt.coerceIn(
            Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var2 * other$iv)),
            Dp.box_impl/* $VF was: box-impl */(LANDSCAPE_SIDE_MIN),
            Dp.box_impl/* $VF was: box-impl */(LANDSCAPE_SIDE_MAX)
         )
         .unbox_impl/* $VF was: unbox-impl */();
      var2 = width;
      other$iv = 0.38F;
      var4/* $VF was: $i$f$times-u2uoSUM */ = 0;
      return new LandscapePlayerColumns(var17, var10003, var10004, Dp.constructor_impl/* $VF was: constructor-impl */(var2 * other$iv), null);
   }

   @FunctionKeyMeta(key = -245795480, startOffset = 13305, endOffset = 24407)
   @Composable
   @ComposableInferredTarget(
      scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
   )
   public static final void LandscapePlayerLayout(
      @NotNull PlayerPane pane,
      @NotNull Function3<? super Modifier, ? super Composer, ? super Integer, Unit> background,
      @NotNull Function4<? super Modifier, ? super Boolean, ? super Composer, ? super Integer, Unit> artwork,
      @NotNull Function2<? super Composer, ? super Integer, Unit> actions,
      @NotNull Function4<? super Boolean, ? super Dp, ? super Composer, ? super Integer, Unit> controls,
      @NotNull Function3<? super Boolean, ? super Composer, ? super Integer, Unit> lyricsPane,
      @NotNull Function2<? super Composer, ? super Integer, Unit> queuePane,
      @Nullable Function0<Unit> onDismiss,
      @Nullable Function0<Unit> onToggleFullScreen,
      boolean fullScreen,
      @Nullable Modifier modifier,
      @Nullable Composer $composer,
      int $changed,
      int $changed1,
      int var14
   ) {
      Intrinsics.checkNotNullParameter(pane, "pane");
      Intrinsics.checkNotNullParameter(background, "background");
      Intrinsics.checkNotNullParameter(artwork, "artwork");
      Intrinsics.checkNotNullParameter(actions, "actions");
      Intrinsics.checkNotNullParameter(controls, "controls");
      Intrinsics.checkNotNullParameter(lyricsPane, "lyricsPane");
      Intrinsics.checkNotNullParameter(queuePane, "queuePane");
      $composer = $composer.startRestartGroup(-245795480);
      ComposerKt.sourceInformation(
         $composer,
         "C(LandscapePlayerLayout)N(pane,background,artwork,actions,controls,lyricsPane,queuePane,onDismiss,onToggleFullScreen,fullScreen,modifier)321@14923L9482:LandscapePlayer.kt#weqrxu"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(pane.ordinal()) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(background) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(artwork) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(actions) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(controls) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(lyricsPane) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(queuePane) ? 1048576 : 524288;
      }

      if ((var14 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 8388608 : 4194304;
      }

      if ((var14 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changedInstance(onToggleFullScreen) ? 67108864 : 33554432;
      }

      if ((var14 & 512) != 0) {
         $dirty |= 805306368;
      } else if (($changed & 805306368) == 0) {
         $dirty |= $composer.changed(fullScreen) ? 536870912 : 268435456;
      }

      if ((var14 & 1024) != 0) {
         $dirty1 |= 6;
      } else if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changed(modifier) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 3) != 2, $dirty & 1)) {
         if ((var14 & 128) != 0) {
            onDismiss = null;
         }

         if ((var14 & 256) != 0) {
            onToggleFullScreen = null;
         }

         if ((var14 & 512) != 0) {
            fullScreen = false;
         }

         if ((var14 & 1024) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-245795480, $dirty, $dirty1, "com.music.bitchord.ui.player.LandscapePlayerLayout (LandscapePlayer.kt:320)");
         }

         Modifier modifier$iv = SizeKt.fillMaxSize$default(modifier, 0.0F, 1, null);
         Composer $composer$iv = $composer;
         int $changed$iv = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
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
         int var37/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var40/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$LandscapePlayerLayout_u24lambda_u240 = BoxScopeInstance.INSTANCE;
         int var44/* $VF was: $i$a$-Box-LandscapePlayerKt$LandscapePlayerLayout$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1640370082, "C322@14972L34,327@15149L11,329@15225L9174,324@15016L9383:LandscapePlayer.kt#weqrxu");
         background.invoke(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), $composerx, 6 | 112 & $dirty);
         BoxWithConstraintsKt.BoxWithConstraints(
            WindowInsetsPaddingKt.windowInsetsPadding(
               SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), WindowInsets_notMobileKt.getSafeDrawing(WindowInsets.Companion, $composerx, 6)
            ),
            Alignment.Companion.getTopCenter(),
            false,
            ComposableLambdaKt.rememberComposableLambda(-39856572, true, LandscapePlayerKt::LandscapePlayerLayout$lambda$0$0, $composerx, 54),
            $composerx,
            3120,
            4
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

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(LandscapePlayerKt::LandscapePlayerLayout$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1662056208, startOffset = 24839, endOffset = 26667)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void LandscapeChromeButton(
      ImageVector icon,
      String contentDescription,
      Function0<Unit> onClick,
      Modifier modifier,
      boolean selected,
      Haptic haptic,
      Composer $composer,
      int $changed,
      int var8
   ) {
      $composer = $composer.startRestartGroup(1662056208);
      ComposerKt.sourceInformation(
         $composer,
         "C(LandscapeChromeButton)N(icon,contentDescription,onClick,modifier,selected,haptic)542@25067L17,543@25107L39,544@25178L25,545@25235L25,546@25276L179,551@25475L158,559@25739L81,569@26073L78,573@26175L48,556@25638L1027:LandscapePlayer.kt#weqrxu"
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

      if ((var8 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(modifier) ? 2048 : 1024;
      }

      if ((var8 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(selected) ? 16384 : 8192;
      }

      if ((var8 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(haptic == null ? -1 : haptic.ordinal()) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         if ((var8 & 8) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var8 & 16) != 0) {
            selected = false;
         }

         if ((var8 & 32) != 0) {
            haptic = Haptic.Tap;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1662056208, $dirty, -1, "com.music.bitchord.ui.player.LandscapeChromeButton (LandscapePlayer.kt:541)");
         }

         Haptics haptics = Haptics_jvmKt.rememberHaptics($composer, 0);
         ComposerKt.sourceInformationMarkerStart($composer, -491809609, "CC(remember):LandscapePlayer.kt#9igjgp");
         Composer pressed$delegate = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = pressed$delegate.rememberedValue();
         int var17/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var18/* $VF was: $i$a$-cache-LandscapePlayerKt$LandscapeChromeButton$interaction$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            pressed$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableInteractionSource hovered$delegate = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource interaction = hovered$delegate;
         State hovered$delegatex = HoverInteractionKt.collectIsHoveredAsState(interaction, $composer, 6);
         State pressed$delegatex = PressInteractionKt.collectIsPressedAsState(interaction, $composer, 6);
         State lit$delegate = AnimateAsStateKt.animateFloatAsState(
            !LandscapeChromeButton$lambda$1(hovered$delegatex) && !LandscapeChromeButton$lambda$2(pressed$delegatex) && !selected ? 0.0F : 1.0F,
            AnimationSpecKt.tween$default(100, 0, null, 6, null),
            0.0F,
            "chromeHover",
            null,
            $composer,
            3120,
            20
         );
         State squeeze$delegate = AnimateAsStateKt.animateFloatAsState(
            LandscapeChromeButton$lambda$2(pressed$delegatex) ? 0.9F : 1.0F,
            AnimationSpecKt.tween$default(100, 0, null, 6, null),
            0.0F,
            "chromePress",
            null,
            $composer,
            3120,
            20
         );
         Modifier var91 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(modifier, LANDSCAPE_CHROME_DISC);
         ComposerKt.sourceInformationMarkerStart($composer, -491789343, "CC(remember):LandscapePlayer.kt#9igjgp");
         Composer var63 = $composer;
         boolean invalid$ivx = $composer.changed(squeeze$delegate);
         int $i$f$cachex = 0;
         Object it$ivx = var63.rememberedValue();
         int var21/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var95;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var95 = (Function1)it$ivx;
         } else {
            Modifier var47 = var91;
            int var22/* $VF was: $i$a$-cache-LandscapePlayerKt$LandscapeChromeButton$1 */ = 0;
            var95 = LandscapePlayerKt::LandscapeChromeButton$lambda$5$0;
            var91 = var47;
            Object value$iv = var95;
            var63.updateRememberedValue(value$iv);
            var95 = (Function1)value$iv;
         }

         it$iv = var95;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var91 = HoverableKt.hoverable$default(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  GraphicsLayerModifierKt.graphicsLayer(var91, (Function1<? super GraphicsLayerScope, Unit>)it$iv), RoundedCornerShapeKt.getCircleShape()
               ),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
                  0.1F * LandscapeChromeButton$lambda$3(lit$delegate),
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
            interaction,
            false,
            2,
            null
         );
         MutableInteractionSource var96 = interaction;
         Object var10002 = null;
         boolean var10003 = false;
         Object var10004 = null;
         Object var10005 = null;
         ComposerKt.sourceInformationMarkerStart($composer, -491778658, "CC(remember):LandscapePlayer.kt#9igjgp");
         Composer var64 = $composer;
         invalid$ivx = $composer.changed(haptics) | ($dirty & 458752) == 131072 | ($dirty & 896) == 256;
         $i$f$cachex = 0;
         it$ivx = var64.rememberedValue();
         var21/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var10006;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var10006 = it$ivx;
         } else {
            Object var52 = null;
            Object var51 = null;
            boolean var50 = false;
            Object var49 = null;
            MutableInteractionSource var48 = interaction;
            Modifier var87 = var91;
            int var81/* $VF was: $i$a$-cache-LandscapePlayerKt$LandscapeChromeButton$2 */ = 0;
            Function0 var53 = LandscapePlayerKt::LandscapeChromeButton$lambda$6$0;
            var91 = var87;
            var96 = var48;
            var10002 = var49;
            var10003 = var50;
            var10004 = var51;
            var10005 = var52;
            Object value$iv = var53;
            var64.updateRememberedValue(value$iv);
            var10006 = value$iv;
         }

         Function0 var60 = (Function0)var10006;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var91 = ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
            var91, var96, (Indication)var10002, var10003, (String)var10004, (Role)var10005, var60, 28, null
         );
         boolean var97 = false;
         ComposerKt.sourceInformationMarkerStart($composer, -491775424, "CC(remember):LandscapePlayer.kt#9igjgp");
         Composer var65 = $composer;
         invalid$ivx = ($dirty & 112) == 32;
         $i$f$cachex = 0;
         it$ivx = var65.rememberedValue();
         var21/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var10002 = it$ivx;
         } else {
            boolean var89 = false;
            Modifier var88 = var91;
            int var82/* $VF was: $i$a$-cache-LandscapePlayerKt$LandscapeChromeButton$3 */ = 0;
            Function1 var90 = LandscapePlayerKt::LandscapeChromeButton$lambda$7$0;
            var91 = var88;
            var97 = var89;
            Object value$iv = var90;
            var65.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         it$iv = (Function1)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var62 = SemanticsModifierKt.semantics$default(var91, var97, (Function1)it$iv, 1, null);
         Alignment var66 = Alignment.Companion.getCenter();
         Composer var74 = $composer;
         it$ivx = 48;
         var21/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var74, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         invalid$ivx = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var66, invalid$ivx);
         Modifier var86 = var62;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var74;
         int $changed$iv$iv = 112 & it$ivx << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var86);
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
         BoxScope $this$LandscapeChromeButton_u24lambda_u248 = BoxScopeInstance.INSTANCE;
         int var43/* $VF was: $i$a$-Box-LandscapePlayerKt$LandscapeChromeButton$4 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 951582564, "C576@26286L373:LandscapePlayer.kt#weqrxu");
         long var44 = ColorKt.lerp_jxsXWHM/* $VF was: lerp-jxsXWHM */(
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.64F, 0.0F, 0.0F, 0.0F, 14, null
            ),
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
            LandscapeChromeButton$lambda$3(lit$delegate)
         );
         Modifier var46 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, LANDSCAPE_CHROME_GLYPH);
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(icon, null, var46, var44, $composerx, 432 | 14 & $dirty, 0);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var74);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var94 = $composer.endRestartGroup();
      if (var94 != null) {
         var94.updateScope(LandscapePlayerKt::LandscapeChromeButton$lambda$9);
      }
   }

   @FunctionKeyMeta(key = 1640027017, startOffset = 27749, endOffset = 34758)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   public static final void LandscapeArtwork__9UV06g/* $VF was: LandscapeArtwork--9UV06g */(
      @NotNull ImageRequest artRequest,
      boolean artLoaded,
      @NotNull Function1<? super coil3.compose.AsyncImagePainter.State, Unit> onArtState,
      @Nullable CanvasArtwork canvas,
      boolean canvasRendered,
      final boolean isPlaying,
      @NotNull Function1<? super Boolean, Unit> onCanvasRenderedChange,
      @Nullable Modifier modifier,
      boolean pausedForTransition,
      @Nullable Function0<? extends Shape> sleeveShape,
      @Nullable Function0<Float> shadowFraction,
      long glowColor,
      boolean glowRounded,
      @Nullable Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> overlay,
      @Nullable Composer $composer,
      int $changed,
      int $changed1,
      int var18
   ) {
      Intrinsics.checkNotNullParameter(artRequest, "artRequest");
      Intrinsics.checkNotNullParameter(onArtState, "onArtState");
      Intrinsics.checkNotNullParameter(onCanvasRenderedChange, "onCanvasRenderedChange");
      $composer = $composer.startRestartGroup(1640027017);
      ComposerKt.sourceInformation(
         $composer,
         "C(LandscapeArtwork)N(artRequest,artLoaded,onArtState,canvas,canvasRendered,isPlaying,onCanvasRenderedChange,modifier,pausedForTransition,sleeveShape,shadowFraction,glowColor:c#ui.graphics.Color,glowRounded,overlay)627@28344L21,629@28464L6,648@29514L29,649@29602L29,650@29669L18,650@29652L64,651@29766L29,654@29985L27,655@30071L241,655@30017L295,672@30902L1035,667@30602L4154:LandscapePlayer.kt#weqrxu"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(artRequest) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(artLoaded) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onArtState) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(canvas) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(canvasRendered) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(isPlaying) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onCanvasRenderedChange) ? 1048576 : 524288;
      }

      if ((var18 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(modifier) ? 8388608 : 4194304;
      }

      if ((var18 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(pausedForTransition) ? 67108864 : 33554432;
      }

      if ((var18 & 512) != 0) {
         $dirty |= 805306368;
      } else if (($changed & 805306368) == 0) {
         $dirty |= $composer.changedInstance(sleeveShape) ? 536870912 : 268435456;
      }

      if ((var18 & 1024) != 0) {
         $dirty1 |= 6;
      } else if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changedInstance(shadowFraction) ? 4 : 2;
      }

      if ((var18 & 2048) != 0) {
         $dirty1 |= 48;
      } else if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changed(glowColor) ? 32 : 16;
      }

      if ((var18 & 4096) != 0) {
         $dirty1 |= 384;
      } else if (($changed1 & 384) == 0) {
         $dirty1 |= $composer.changed(glowRounded) ? 256 : 128;
      }

      if ((var18 & 8192) != 0) {
         $dirty1 |= 3072;
      } else if (($changed1 & 3072) == 0) {
         $dirty1 |= $composer.changedInstance(overlay) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 1171) != 1170, $dirty & 1)) {
         if ((var18 & 128) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var18 & 256) != 0) {
            pausedForTransition = false;
         }

         if ((var18 & 512) != 0) {
            ComposerKt.sourceInformationMarkerStart($composer, -187015234, "CC(remember):LandscapePlayer.kt#9igjgp");
            Composer mixBlend = $composer;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = mixBlend.rememberedValue();
            int var26/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10000;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var27/* $VF was: $i$a$-cache-LandscapePlayerKt$LandscapeArtwork$1 */ = 0;
               Object value$iv = LandscapePlayerKt::LandscapeArtwork__9UV06g$lambda$0$0;
               mixBlend.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            Function0 casts = (Function0)var10000;
            ComposerKt.sourceInformationMarkerEnd($composer);
            sleeveShape = casts;
         }

         if ((var18 & 1024) != 0) {
            ComposerKt.sourceInformationMarkerStart($composer, -187011409, "CC(remember):LandscapePlayer.kt#9igjgp");
            Composer var104 = $composer;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = var104.rememberedValue();
            int var113/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var173;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var117/* $VF was: $i$a$-cache-LandscapePlayerKt$LandscapeArtwork$2 */ = 0;
               Object value$iv = LandscapePlayerKt::LandscapeArtwork__9UV06g$lambda$1$0;
               var104.updateRememberedValue(value$iv);
               var173 = value$iv;
            } else {
               var173 = it$iv;
            }

            Function0 var102 = (Function0)var173;
            ComposerKt.sourceInformationMarkerEnd($composer);
            shadowFraction = var102;
         }

         if ((var18 & 2048) != 0) {
            glowColor = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         }

         if ((var18 & 4096) != 0) {
            glowRounded = false;
         }

         if ((var18 & 8192) != 0) {
            overlay = ComposableSingletons$LandscapePlayerKt.INSTANCE.getLambda$_489623218$sharedUi/* $VF was: getLambda$-489623218$sharedUi */();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1640027017, $dirty, $dirty1, "com.music.bitchord.ui.player.LandscapeArtwork (LandscapePlayer.kt:642)");
         }

         boolean casts = artLoaded || canvasRendered;
         State mixBlend = FlowExtKt.collectAsStateWithLifecycle(
            PlayerHostKt.getPlayerSettings().getSmartMixBlend(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         final State reduceAnimation$delegate = FlowExtKt.collectAsStateWithLifecycle(
            PlayerHostKt.getPlayerSettings().getReduceAnimation(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         ComposerKt.sourceInformationMarkerStart($composer, -186972837, "CC(remember):LandscapePlayer.kt#9igjgp");
         Composer var114 = $composer;
         boolean invalid$iv = $composer.changed(mixBlend);
         int $i$f$cache = 0;
         Object it$iv = var114.rememberedValue();
         int var30/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var174;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var174 = it$iv;
         } else {
            int var31/* $VF was: $i$a$-cache-LandscapePlayerKt$LandscapeArtwork$glowPulse$1 */ = 0;
            Object value$iv = LandscapePlayerKt::LandscapeArtwork__9UV06g$lambda$3$0;
            var114.updateRememberedValue(value$iv);
            var174 = value$iv;
         }

         Function0 var111 = (Function0)var174;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MixPulse glowPulse = ThinSliderKt.rememberMixPulse(var111, !LandscapeArtwork__9UV06g$lambda$2(reduceAnimation$delegate), false, $composer, 0, 4);
         final State turntable$delegate = FlowExtKt.collectAsStateWithLifecycle(
            PlayerHostKt.getPlayerSettings().getTurntableArt(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         ComposerKt.sourceInformationMarkerStart($composer, -186962716, "CC(remember):LandscapePlayer.kt#9igjgp");
         Composer var124 = $composer;
         it$iv = false;
         var30/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object it$ivx = var124.rememberedValue();
         int var140/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (it$ivx == Composer.Companion.getEmpty()) {
            int var33/* $VF was: $i$a$-cache-LandscapePlayerKt$LandscapeArtwork$deckTurn$1 */ = 0;
            Object value$iv = AnimatableKt.Animatable$default(0.0F, 0.0F, 2, null);
            var124.updateRememberedValue(value$iv);
            var174 = value$iv;
         } else {
            var174 = it$ivx;
         }

         Animatable var120 = (Animatable)var174;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final Animatable deckTurn = var120;
         Modifier var176 = LandscapeArtwork__9UV06g$lambda$4(turntable$delegate);
         Function1 var10001 = isPlaying;
         Boolean var10002 = LandscapeArtwork__9UV06g$lambda$2(reduceAnimation$delegate);
         ComposerKt.sourceInformationMarkerStart($composer, -186959750, "CC(remember):LandscapePlayer.kt#9igjgp");
         Composer var125 = $composer;
         it$iv = $composer.changed(turntable$delegate)
            | ($dirty & 458752) == 131072
            | $composer.changed(reduceAnimation$delegate)
            | $composer.changedInstance(deckTurn);
         var30/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         it$ivx = var125.rememberedValue();
         var140/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var10003;
         if (!it$iv && it$ivx != Composer.Companion.getEmpty()) {
            var10003 = it$ivx;
         } else {
            Boolean var99 = var10002;
            Boolean var98 = var10001;
            Boolean var97 = var176;
            int var145/* $VF was: $i$a$-cache-LandscapePlayerKt$LandscapeArtwork$3 */ = 0;
            Function2 var100 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  int label;

                  // $VF: Irreducible bytecode was duplicated to produce valid code
                  @Override
                  public final Object invokeSuspend(Object $result) {
                     Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           if (!LandscapePlayerKt.LandscapeArtwork__9UV06g$lambda$4(turntable$delegate)
                              || !isPlaying
                              || LandscapePlayerKt.LandscapeArtwork__9UV06g$lambda$2(reduceAnimation$delegate)) {
                              return Unit.INSTANCE;
                           }
                           break;
                        case 1:
                           ResultKt.throwOnFailure($result);
                           Animatable var10000 = deckTurn;
                           Float var10001x = Boxing.boxFloat(0.0F);
                           Continuation var10002x = this;
                           this.label = 2;
                           if (var10000.snapTo(var10001x, var10002x) == var2) {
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
                     Float var6;
                     Continuation var8;
                     do {
                        var4 = deckTurn;
                        var6 = Boxing.boxFloat(360.0F);
                        AnimationSpec var7 = AnimationSpecKt.tween$default(4800, 0, EasingKt.getLinearEasing(), 2, null);
                        Continuation var10005 = this;
                        this.label = 1;
                        if (Animatable.animateTo$default(var4, var6, var7, null, null, var10005, 12, null) == var2) {
                           return var2;
                        }

                        var4 = deckTurn;
                        var6 = Boxing.boxFloat(0.0F);
                        var8 = this;
                        this.label = 2;
                     } while (var4.snapTo(var6, var8) != var2);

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
            var176 = var97;
            var10001 = var98;
            var10002 = var99;
            Object value$iv = var100;
            var125.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         Function2 var121 = (Function2)var10003;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var176, var10001, var10002, var121, $composer, 112 & $dirty >> 12);
         var176 = modifier;
         ComposerKt.sourceInformationMarkerStart($composer, -186932364, "CC(remember):LandscapePlayer.kt#9igjgp");
         Composer var126 = $composer;
         it$iv = $composer.changed(glowPulse)
            | ($dirty1 & 112) == 32
            | ($dirty1 & 896) == 256
            | $composer.changed(turntable$delegate)
            | ($dirty1 & 14) == 4
            | ($dirty & 1879048192) == 536870912;
         var30/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         it$ivx = var126.rememberedValue();
         var140/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!it$iv && it$ivx != Composer.Companion.getEmpty()) {
            var10001 = (Function1)it$ivx;
         } else {
            Modifier var172 = modifier;
            int var146/* $VF was: $i$a$-cache-LandscapePlayerKt$LandscapeArtwork$4 */ = 0;
            var10001 = LandscapePlayerKt::LandscapeArtwork__9UV06g$lambda$7$0;
            var176 = var172;
            Object value$iv = var10001;
            var126.updateRememberedValue(value$iv);
            var10001 = (Function1)value$iv;
         }

         Function1 var122 = var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var123 = DrawModifierKt.drawBehind(var176, var122);
         Composer var135 = $composer;
         it$ivx = 0;
         var140/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var135, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         it$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, (boolean)it$iv);
         Modifier var149 = var123;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var135;
         int $changed$iv$iv = 112 & it$ivx << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var149);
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
         int $changedx = 6 | 112 & it$ivx >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$LandscapeArtwork__9UV06g_u24lambda_u248 = BoxScopeInstance.INSTANCE;
         int var54/* $VF was: $i$a$-Box-LandscapePlayerKt$LandscapeArtwork$5 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 638458517, "C706@32420L251,712@32703L432,697@31955L2517,755@34741L9:LandscapePlayer.kt#weqrxu");
         var176 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         ComposerKt.sourceInformationMarkerStart($composerx, -2057602210, "CC(remember):LandscapePlayer.kt#9igjgp");
         Composer contentAlignment$ivx = $composerx;
         boolean invalid$ivx = $composer.changed(casts) | ($dirty1 & 14) == 4 | $composer.changed(turntable$delegate) | ($dirty & 1879048192) == 536870912;
         int $i$f$cachex = 0;
         Object it$ivxx = contentAlignment$ivx.rememberedValue();
         int var59/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (!invalid$ivx && it$ivxx != Composer.Companion.getEmpty()) {
            var10001 = (Function1)it$ivxx;
         } else {
            Modifier var60 = var176;
            int var61/* $VF was: $i$a$-cache-LandscapePlayerKt$LandscapeArtwork$5$1 */ = 0;
            var10001 = LandscapePlayerKt::LandscapeArtwork__9UV06g$lambda$8$0$0;
            var176 = var60;
            Object value$iv = var10001;
            contentAlignment$ivx.updateRememberedValue(value$iv);
            var10001 = (Function1)value$iv;
         }

         Function1 modifier$iv = var10001;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         var176 = GraphicsLayerModifierKt.graphicsLayer(var176, modifier$iv);
         ComposerKt.sourceInformationMarkerStart($composerx, -2057592973, "CC(remember):LandscapePlayer.kt#9igjgp");
         contentAlignment$ivx = $composerx;
         invalid$ivx = $composer.changed(turntable$delegate) | ($dirty1 & 14) == 4 | ($dirty & 1879048192) == 536870912 | $composer.changedInstance(deckTurn);
         $i$f$cachex = 0;
         it$ivxx = contentAlignment$ivx.rememberedValue();
         var59/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (!invalid$ivx && it$ivxx != Composer.Companion.getEmpty()) {
            var10001 = (Function1)it$ivxx;
         } else {
            Modifier var160 = var176;
            int var161/* $VF was: $i$a$-cache-LandscapePlayerKt$LandscapeArtwork$5$2 */ = 0;
            var10001 = LandscapePlayerKt::LandscapeArtwork__9UV06g$lambda$8$1$0;
            var176 = var160;
            Object value$iv = var10001;
            contentAlignment$ivx.updateRememberedValue(value$iv);
            var10001 = (Function1)value$iv;
         }

         modifier$iv = var10001;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Modifier var166 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            GraphicsLayerModifierKt.graphicsLayer(var176, modifier$iv),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.18F, 0.0F, 0.0F, 0.0F, 14, null
            ),
            null,
            2,
            null
         );
         Alignment var151 = Alignment.Companion.getCenter();
         Composer var155 = $composerx;
         it$ivxx = 48;
         var59/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var155, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         invalid$ivx = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(var151, invalid$ivx);
         Modifier var164 = var166;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = var155;
         int $changed$iv$ivx = 112 & it$ivxx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         CompositionLocalMap localMap$iv$ivx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$ivx, var164);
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
         int var76/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivx = $composer$iv$iv$ivx;
         int var79/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & it$ivxx >> 6;
         Composer $composerxx = $composer$ivx;
         BoxScope $this$LandscapeArtwork__9UV06g_u24lambda_u248_u242 = BoxScopeInstance.INSTANCE;
         int var83/* $VF was: $i$a$-Box-LandscapePlayerKt$LandscapeArtwork$5$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1735214369, "C740@34033L51,731@33600L499:LandscapePlayer.kt#weqrxu");
         if (!artLoaded && !canvasRendered) {
            $composerxx.startReplaceGroup(-1735190996);
            ComposerKt.sourceInformation($composerxx, "724@33324L249");
            ImageVector var84 = BitChordIcons.INSTANCE.getMusicNote();
            long var85 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.35F, 0.0F, 0.0F, 0.0F, 14, null
            );
            Modifier $this$cache$iv = SizeKt.fillMaxSize(Modifier.Companion, 0.36F);
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var84, null, $this$cache$iv, var85, $composerxx, 3504, 0);
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(-1734937819);
            $composerxx.endReplaceGroup();
         }

         ContentScale var167 = ContentScale.Companion.getCrop();
         var176 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         ComposerKt.sourceInformationMarkerStart($composerxx, 1190974576, "CC(remember):LandscapePlayer.kt#9igjgp");
         Composer var168 = $composerxx;
         boolean invalid$ivxx = ($dirty & 112) == 32 | ($dirty & 57344) == 16384;
         int $i$f$cachexx = 0;
         Object it$ivxxx = var168.rememberedValue();
         int var91/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (!invalid$ivxx && it$ivxxx != Composer.Companion.getEmpty()) {
            var10001 = (Function1)it$ivxxx;
         } else {
            Modifier var92 = var176;
            int var93/* $VF was: $i$a$-cache-LandscapePlayerKt$LandscapeArtwork$5$3$1 */ = 0;
            var10001 = LandscapePlayerKt::LandscapeArtwork__9UV06g$lambda$8$2$0$0;
            var176 = var92;
            Object value$iv = var10001;
            var168.updateRememberedValue(value$iv);
            var10001 = (Function1)value$iv;
         }

         Function1 var95 = var10001;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         Modifier clip = DrawModifierKt.drawWithContent(var176, var95);
         SingletonAsyncImageKt.AsyncImage_10Xjiaw/* $VF was: AsyncImage-10Xjiaw */(
            artRequest, null, clip, null, onArtState, null, var167, 0.0F, null, 0, false, $composerxx, 1572912 | 14 & $dirty | 57344 & $dirty << 6, 0, 1960
         );
         if (canvas == null) {
            $composerxx.startReplaceGroup(-1734398482);
            $composerxx.endReplaceGroup();
            var176 = null;
         } else {
            $composerxx.startReplaceGroup(-1734398481);
            ComposerKt.sourceInformation($composerxx, "*743@34150L298");
            CanvasArtwork clipx = canvas;
            int var170/* $VF was: $i$a$-let-LandscapePlayerKt$LandscapeArtwork$5$3$2 */ = 0;
            Modifier var169 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
            PlayerHostKt.CanvasArtworkPlayer_ALpbOso/* $VF was: CanvasArtworkPlayer-ALpbOso */(
               clipx,
               isPlaying,
               var169,
               null,
               false,
               null,
               0L,
               null,
               onCanvasRenderedChange,
               null,
               null,
               0,
               null,
               0.0F,
               null,
               pausedForTransition,
               $composerxx,
               384 | 112 & $dirty >> 12 | 234881024 & $dirty << 6,
               458752 & $dirty >> 9,
               32504
            );
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var155);
         if (LandscapeArtwork__9UV06g$onDeck(shadowFraction, turntable$delegate)) {
            $composerx.startReplaceGroup(-2057529748);
            ComposerKt.sourceInformation($composerx, "754@34691L41");
            PlayerTurntableKt.TurntableDeck(isPlaying, LandscapeArtwork__9UV06g$lambda$2(reduceAnimation$delegate), $composerx, 14 & $dirty >> 15);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(641126655);
            $composerx.endReplaceGroup();
         }

         overlay.invoke($this$LandscapeArtwork__9UV06g_u24lambda_u248, $composerx, 14 & $changedx | 112 & $dirty1 >> 6);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var135);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var182 = $composer.endRestartGroup();
      if (var182 != null) {
         var182.updateScope(LandscapePlayerKt::LandscapeArtwork__9UV06g$lambda$9);
      }
   }

   @FunctionKeyMeta(key = -106348845, startOffset = 35437, endOffset = 36985)
   @Composable
   @ComposableInferredTarget(
      scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
   )
   public static final void LandscapeMainPane_PEvISxI/* $VF was: LandscapeMainPane-PEvISxI */(
      boolean compact,
      @Nullable String caption,
      @NotNull Function0<Unit> onOpenCaption,
      @NotNull Function2<? super Composer, ? super Integer, Unit> credits,
      @Nullable Function2<? super Composer, ? super Integer, Unit> lyricStrip,
      @NotNull Function2<? super Composer, ? super Integer, Unit> scrubber,
      @NotNull Function2<? super Composer, ? super Integer, Unit> transport,
      @Nullable Function2<? super Composer, ? super Integer, Unit> volume,
      @Nullable Dp paneWidth,
      @Nullable Modifier modifier,
      @Nullable Composer $composer,
      int $changed,
      int var12
   ) {
      Intrinsics.checkNotNullParameter(onOpenCaption, "onOpenCaption");
      Intrinsics.checkNotNullParameter(credits, "credits");
      Intrinsics.checkNotNullParameter(scrubber, "scrubber");
      Intrinsics.checkNotNullParameter(transport, "transport");
      $composer = $composer.startRestartGroup(-106348845);
      ComposerKt.sourceInformation(
         $composer,
         "C(LandscapeMainPane)N(compact,caption,onOpenCaption,credits,lyricStrip,scrubber,transport,volume,paneWidth:c#ui.unit.Dp,modifier)788@36083L900:LandscapePlayer.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(compact) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(caption) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onOpenCaption) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(credits) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(lyricStrip) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(scrubber) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(transport) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(volume) ? 8388608 : 4194304;
      }

      if ((var12 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(paneWidth) ? 67108864 : 33554432;
      }

      if ((var12 & 512) != 0) {
         $dirty |= 805306368;
      } else if (($changed & 805306368) == 0) {
         $dirty |= $composer.changed(modifier) ? 536870912 : 268435456;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378, $dirty & 1)) {
         if ((var12 & 256) != 0) {
            paneWidth = null;
         }

         if ((var12 & 512) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-106348845, $dirty, -1, "com.music.bitchord.ui.player.LandscapeMainPane (LandscapePlayer.kt:787)");
         }

         Modifier modifier$iv = SizeKt.fillMaxWidth$default(
            modifier.then(
               paneWidth == null
                  ? SizeKt.widthIn_VpY3zN4$default/* $VF was: widthIn-VpY3zN4$default */(
                     Modifier.Companion, 0.0F, NowPlayingScreenKt.getPLAYER_MAX_WIDTH(), 1, null
                  )
                  : Modifier.Companion
            ),
            0.0F,
            1,
            null
         );
         Composer $composer$iv = $composer;
         byte $changed$iv = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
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
         int var34/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var37/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$LandscapeMainPane_PEvISxI_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var41/* $VF was: $i$a$-Column-LandscapePlayerKt$LandscapeMainPane$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, 792928954, "C802@36599L9,803@36617L70,805@36725L10,806@36744L71,807@36824L11:LandscapePlayer.kt#weqrxu"
         );
         if (caption != null) {
            $composerx.startReplaceGroup(792937137);
            ComposerKt.sourceInformation($composerx, "794@36296L219,800@36528L52");
            int var10002 = TextAlign.Companion.getStart_e0LSkKk/* $VF was: getStart-e0LSkKk */();
            int $this$dp$iv = 2;
            int $i$f$getDp = 0;
            PlayerControlsKt.PlaybackOriginCaption_D30ufTU/* $VF was: PlaybackOriginCaption-D30ufTU */(
               caption,
               onOpenCaption,
               var10002,
               PaddingKt.PaddingValues_YgX7TsA$default/* $VF was: PaddingValues-YgX7TsA$default */(
                  0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 1, null
               ),
               null,
               $composerx,
               3072 | 14 & $dirty >> 3 | 112 & $dirty >> 3,
               16
            );
            Modifier var10000 = Modifier.Companion;
            float var10001;
            if (compact) {
               $this$dp$iv = 4;
               $i$f$getDp = 0;
               var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
            } else {
               $this$dp$iv = 8;
               $i$f$getDp = 0;
               var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
            }

            SpacerKt.Spacer(SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, var10001), $composerx, 0);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(793233125);
            $composerx.endReplaceGroup();
         }

         credits.invoke($composerx, 14 & $dirty >> 9);
         Modifier var55 = Modifier.Companion;
         float var59;
         if (compact) {
            int $this$dp$iv = 2;
            int $i$f$getDp = 0;
            var59 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         } else {
            var59 = LANDSCAPE_SCRUBBER_GAP;
         }

         SpacerKt.Spacer(SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var55, var59), $composerx, 0);
         if (lyricStrip == null) {
            $composerx.startReplaceGroup(793350428);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-251502715);
            ComposerKt.sourceInformation($composerx, "804@36708L8");
            lyricStrip.invoke($composerx, 14 & $dirty >> 12);
            $composerx.endReplaceGroup();
         }

         scrubber.invoke($composerx, 14 & $dirty >> 15);
         var55 = Modifier.Companion;
         if (compact) {
            int $this$dp$iv = 0;
            int $i$f$getDp = 0;
            var59 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         } else {
            var59 = LANDSCAPE_TRANSPORT_GAP;
         }

         SpacerKt.Spacer(SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var55, var59), $composerx, 0);
         transport.invoke($composerx, 14 & $dirty >> 18);
         if (volume != null) {
            $composerx.startReplaceGroup(793508436);
            ComposerKt.sourceInformation($composerx, "809@36878L68,810@36959L8");
            var55 = Modifier.Companion;
            if (compact) {
               int $this$dp$iv = 0;
               int $i$f$getDp = 0;
               var59 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
            } else {
               var59 = LANDSCAPE_VOLUME_GAP;
            }

            SpacerKt.Spacer(SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var55, var59), $composerx, 0);
            volume.invoke($composerx, 14 & $dirty >> 21);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(793617029);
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

      ScopeUpdateScope var58 = $composer.endRestartGroup();
      if (var58 != null) {
         var58.updateScope(LandscapePlayerKt::LandscapeMainPane_PEvISxI$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 311631240, startOffset = 37557, endOffset = 43018)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void LandscapeCredits_Wu8B24Y/* $VF was: LandscapeCredits-Wu8B24Y */(
      @NotNull Song song,
      boolean signedIn,
      @NotNull LikeStatus likeStatus,
      boolean showRevertCue,
      @NotNull Function0<Unit> onToggleLike,
      @Nullable Function0<Unit> onOpenMenu,
      @NotNull Function1<? super String, Unit> onOpenAlbum,
      @NotNull Function2<? super String, ? super String, Unit> onOpenArtist,
      float discSize,
      @Nullable Function1<? super Rect, Unit> onMenuBounds,
      @Nullable Modifier modifier,
      @Nullable Composer $composer,
      int $changed,
      int $changed1,
      int var14
   ) {
      Intrinsics.checkNotNullParameter(song, "song");
      Intrinsics.checkNotNullParameter(likeStatus, "likeStatus");
      Intrinsics.checkNotNullParameter(onToggleLike, "onToggleLike");
      Intrinsics.checkNotNullParameter(onOpenAlbum, "onOpenAlbum");
      Intrinsics.checkNotNullParameter(onOpenArtist, "onOpenArtist");
      $composer = $composer.startRestartGroup(311631240);
      ComposerKt.sourceInformation(
         $composer,
         "C(LandscapeCredits)N(song,signedIn,likeStatus,showRevertCue,onToggleLike,onOpenMenu,onOpenAlbum,onOpenArtist,discSize:c#ui.unit.Dp,onMenuBounds,modifier)856@38858L43,861@39227L3789:LandscapePlayer.kt#weqrxu"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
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
         $dirty |= $composer.changed(showRevertCue) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onToggleLike) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onOpenMenu) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onOpenAlbum) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onOpenArtist) ? 8388608 : 4194304;
      }

      if ((var14 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(discSize) ? 67108864 : 33554432;
      }

      if ((var14 & 512) != 0) {
         $dirty |= 805306368;
      } else if (($changed & 805306368) == 0) {
         $dirty |= $composer.changedInstance(onMenuBounds) ? 536870912 : 268435456;
      }

      if ((var14 & 1024) != 0) {
         $dirty1 |= 6;
      } else if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changed(modifier) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 3) != 2, $dirty & 1)) {
         if ((var14 & 256) != 0) {
            int $this$dp$iv = 34;
            int $i$f$getDp = 0;
            discSize = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         if ((var14 & 512) != 0) {
            onMenuBounds = null;
         }

         if ((var14 & 1024) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(311631240, $dirty, $dirty1, "com.music.bitchord.ui.player.LandscapeCredits (LandscapePlayer.kt:853)");
         }

         long artworkSyncColor = PlayerControlsKt.rememberArtworkSyncColor(song.getThumbnailUrl(), $composer, 0);
         Modifier modifier$iv = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null);
         Composer $composer$iv = $composer;
         int $changed$iv = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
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
         int var39/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var42/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$LandscapeCredits_Wu8B24Y_u24lambda_u240 = BoxScopeInstance.INSTANCE;
         int var46/* $VF was: $i$a$-Box-LandscapePlayerKt$LandscapeCredits$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -2137067060, "C862@39277L1999,903@41285L1725:LandscapePlayer.kt#weqrxu");
         Horizontal modifier$ivx = Alignment.Companion.getCenterHorizontally();
         Modifier verticalAlignment$iv = $this$LandscapeCredits_Wu8B24Y_u24lambda_u240.align(Modifier.Companion, Alignment.Companion.getCenter());
         Horizontal $changed$ivxx = modifier$ivx;
         Composer $i$f$Row = $composerx;
         int $changed$ivxxx = 384;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $i$f$Row, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, $changed$ivxx, $i$f$Row, 14 & $changed$ivxxx >> 3 | 112 & $changed$ivxxx >> 3
         );
         Modifier $composer$iv$ivx = verticalAlignment$iv;
         MeasurePolicy $changed$iv$ivx = measurePolicy$ivx;
         Composer $i$f$Layoutx = $i$f$Row;
         int compositeKeyHash$iv$ivx = 112 & $changed$ivxxx << 3;
         int $i$f$Layoutxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $i$f$Layoutx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($i$f$Layoutx, 0));
         CompositionLocalMap localMap$iv$ivx = $i$f$Layoutx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($i$f$Layoutx, $composer$iv$ivx);
         Function0 $changed$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         Composer $i$f$ReusableComposeNodex = $i$f$Layoutx;
         int $this$Layout_u24lambda_u240$iv$ivx = 6 | 896 & compositeKeyHash$iv$ivx << 6;
         int $i$f$ReusableComposeNodexx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $i$f$ReusableComposeNodex, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($i$f$ReusableComposeNodex.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $i$f$ReusableComposeNodex.startReusableNode();
         if ($i$f$ReusableComposeNodex.getInserting()) {
            $i$f$ReusableComposeNodex.createNode($changed$iv$iv$ivx);
         } else {
            $i$f$ReusableComposeNodex.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */($i$f$ReusableComposeNodex);
         int var68/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, $changed$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int var69/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 14 & $this$Layout_u24lambda_u240$iv$ivx >> 6;
         Composer $composer$ivxx = $i$f$ReusableComposeNodex;
         int var71/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $this$LandscapeCredits_Wu8B24Y_u24lambda_u240_u241 = 6 | 112 & $changed$ivxxx >> 6;
         Composer var73 = $composer$ivxx;
         ColumnScope $this$LandscapeCredits_Wu8B24Y_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var75/* $VF was: $i$a$-Column-LandscapePlayerKt$LandscapeCredits$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var73,
            223376200,
            "C863@39419L34,866@39552L10,872@39799L25,864@39466L719,882@40198L29,885@40324L146,888@40510L10,883@40240L1026:LandscapePlayer.kt#weqrxu"
         );
         ComposerKt.sourceInformationMarkerStart(var73, -824079378, "CC(remember):LandscapePlayer.kt#9igjgp");
         Composer propagateMinConstraints$ivx = var73;
         boolean invalid$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv = propagateMinConstraints$ivx.rememberedValue();
         int var80/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var81/* $VF was: $i$a$-cache-LandscapePlayerKt$LandscapeCredits$1$1$titleOverflowing$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            propagateMinConstraints$ivx.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState modifier$iv$ivx = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd(var73);
         MutableState titleOverflowing$delegate = modifier$iv$ivx;
         String var184 = song.getTitle();
         TextStyle var163 = MaterialTheme.INSTANCE.getTypography(var73, MaterialTheme.$stable).getTitleLarge();
         long var84 = TextUnitKt.getSp(17);
         long var86 = TextUnitKt.getSp(22);
         FontWeight localMap$iv$ivxx = FontWeight.Companion.getW600();
         TextStyle var157 = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
            var163,
            0L,
            var84,
            localMap$iv$ivxx,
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
            var86,
            null,
            null,
            null,
            0,
            0,
            null,
            16646137,
            null
         );
         long var89 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         it$iv = Intrinsics.areEqual(song.isExplicit(), true) ? ComposableSingletons$LandscapePlayerKt.INSTANCE.getLambda$1977171462$sharedUi() : null;
         Modifier var176 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            PlayerControlsKt.opensPage(Modifier.Companion, song.getAlbumId(), onOpenAlbum), LANDSCAPE_CREDITS_DISC_RESERVE, 0.0F, 2, null
         );
         String var209 = var184;
         TextStyle var10001 = var157;
         long var10002 = var89;
         Modifier var10003 = var176;
         boolean var10004 = false;
         long var10005 = 0L;
         Function2 var10006 = (Function2)it$iv;
         ComposerKt.sourceInformationMarkerStart(var73, -824067227, "CC(remember):LandscapePlayer.kt#9igjgp");
         Composer var192 = var73;
         boolean invalid$ivx = (boolean)0;
         int $i$f$cachex = 0;
         Object it$ivx = var192.rememberedValue();
         int var94/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var10007;
         if (it$ivx == Composer.Companion.getEmpty()) {
            Function2 var95 = (Function2)it$iv;
            long var96 = 0L;
            boolean var98 = false;
            Modifier $changedxx = var176;
            long var100 = var89;
            TextStyle var102 = var157;
            String var103 = var184;
            int var104/* $VF was: $i$a$-cache-LandscapePlayerKt$LandscapeCredits$1$1$1 */ = 0;
            Function1 var105 = LandscapePlayerKt::LandscapeCredits_Wu8B24Y$lambda$0$0$3$0;
            var209 = var103;
            var10001 = var102;
            var10002 = var100;
            var10003 = $changedxx;
            var10004 = var98;
            var10005 = var96;
            var10006 = var95;
            Object value$iv = var105;
            var192.updateRememberedValue(value$iv);
            var10007 = value$iv;
         } else {
            var10007 = it$ivx;
         }

         Function1 var180 = (Function1)var10007;
         ComposerKt.sourceInformationMarkerEnd(var73);
         PlayerControlsKt.MarqueeText_lVb_Clg/* $VF was: MarqueeText-lVb_Clg */(
            var209, var10001, var10002, var10003, var10004, var10005, var10006, var180, var73, 12583296, 48
         );
         Modifier var210 = Modifier.Companion;
         int $this$dp$iv = 2;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var210, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), var73, 6);
         String var186 = song.getArtist();
         String var164 = song.getArtist();
         List var168 = song.getArtists();
         it$iv = song.getArtistId();
         ComposerKt.sourceInformationMarkerStart(var73, -824050306, "CC(remember):LandscapePlayer.kt#9igjgp");
         Composer var181 = var73;
         boolean invalid$ivxx = var73.changed(var164) | var73.changed(var168) | var73.changed(it$iv);
         invalid$ivx = (boolean)0;
         $i$f$cachex = (int)var181.rememberedValue();
         it$ivx = 0;
         Object var211;
         if (!invalid$ivxx && $i$f$cachex != Composer.Companion.getEmpty()) {
            var211 = $i$f$cachex;
         } else {
            var94/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            Object value$iv = ArtistCreditsKt.artistCredits(song.getArtist(), song.getArtists(), song.getArtistId());
            var181.updateRememberedValue(value$iv);
            var211 = value$iv;
         }

         List var177 = (List)var211;
         ComposerKt.sourceInformationMarkerEnd(var73);
         List var159 = var177;
         TextStyle var169 = MaterialTheme.INSTANCE.getTypography(var73, MaterialTheme.$stable).getTitleMedium();
         long var107 = TextUnitKt.getSp(15);
         long var109 = TextUnitKt.getSp(20);
         FontWeight var196 = FontWeight.Companion.getW400();
         TextStyle var165 = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
            var169,
            0L,
            var107,
            var196,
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
            var109,
            null,
            null,
            null,
            0,
            0,
            null,
            16646137,
            null
         );
         var84 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(artworkSyncColor, 0.64F, 0.0F, 0.0F, 0.0F, 14, null);
         var86 = LandscapeCredits_Wu8B24Y$lambda$0$0$1(titleOverflowing$delegate) ? 3000L : 0L;
         PlayerControlsKt.ArtistCreditsMarquee_8r3B23s/* $VF was: ArtistCreditsMarquee-8r3B23s */(
            var186, var159, var165, var84, onOpenArtist, null, false, var86, var73, 57344 & $dirty >> 9, 96
         );
         ComposerKt.sourceInformationMarkerEnd(var73);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $i$f$ReusableComposeNodex.endNode();
         ComposerKt.sourceInformationMarkerEnd($i$f$ReusableComposeNodex);
         ComposerKt.sourceInformationMarkerEnd($i$f$Layoutx);
         ComposerKt.sourceInformationMarkerEnd($i$f$Row);
         Modifier var124 = $this$LandscapeCredits_Wu8B24Y_u24lambda_u240.align(Modifier.Companion, Alignment.Companion.getCenterEnd());
         androidx.compose.ui.Alignment.Vertical var125 = Alignment.Companion.getCenterVertically();
         Composer var130 = $composerx;
         short var126 = 384;
         int $i$f$Rowx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var130, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivxx = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var125, var130, 14 & var126 >> 3 | 112 & var126 >> 3);
         Modifier var129 = var124;
         measurePolicy$ivx = measurePolicy$ivxx;
         Composer var132 = var130;
         int var133 = 112 & var126 << 3;
         int $i$f$Layoutxxx = 0;
         ComposerKt.sourceInformationMarkerStart(var132, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var132, 0));
         CompositionLocalMap localMap$iv$ivxxx = var132.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier(var132, var129);
         Function0 var138 = ComposeUiNode.Companion.getConstructor();
         Composer var139 = var132;
         int var140 = 6 | 896 & var133 << 6;
         int $i$f$ReusableComposeNodexxx = 0;
         ComposerKt.sourceInformationMarkerStart(var139, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!(var139.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         var139.startReusableNode();
         if (var139.getInserting()) {
            var139.createNode(var138);
         } else {
            var139.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxxx = Updater.constructor_impl/* $VF was: constructor-impl */(var139);
         $i$f$ReusableComposeNodexx = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, measurePolicy$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxx, localMap$iv$ivxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         int var144 = 14 & var140 >> 6;
         Composer $composer$ivxxx = var139;
         var69/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int var147 = 6 | 112 & var126 >> 6;
         Composer var148 = $composer$ivxxx;
         RowScope $this$LandscapeCredits_Wu8B24Y_u24lambda_u240_u241x = RowScopeInstance.INSTANCE;
         int var150/* $VF was: $i$a$-Row-LandscapePlayerKt$LandscapeCredits$1$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart(var148, -796647212, "C:LandscapePlayer.kt#weqrxu");
         if (signedIn && song.getLocalUri() == null) {
            var148.startReplaceGroup(-796630132);
            ComposerKt.sourceInformation(var148, "914@41896L123,912@41754L529,923@42300L28");
            boolean liked = likeStatus == LikeStatus.LIKE;
            PlayerControlsKt.CircleGlyph_gXMAzVA/* $VF was: CircleGlyph-gXMAzVA */(
               liked ? BitChordIcons.INSTANCE.getStarFilled() : BitChordIcons.INSTANCE.getStar(),
               StringResourcesKt.stringResource(
                  liked ? String1_commonMainKt.getRemove_from_liked(Res.string.INSTANCE) : String0_commonMainKt.getLike(Res.string.INSTANCE), var148, 0
               ),
               onToggleLike,
               liked,
               discSize,
               artworkSyncColor,
               liked ? Haptic.ToggleOff : Haptic.ToggleOn,
               var148,
               896 & $dirty >> 6 | 57344 & $dirty >> 12,
               0
            );
            Modifier var212 = Modifier.Companion;
            var75/* $VF was: $i$a$-Column-LandscapePlayerKt$LandscapeCredits$1$1 */ = 8;
            int $i$f$getDpx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(
                  var212, Dp.constructor_impl/* $VF was: constructor-impl */(var75/* $VF was: $i$a$-Column-LandscapePlayerKt$LandscapeCredits$1$1 */)
               ),
               var148,
               6
            );
            var148.endReplaceGroup();
         } else {
            var148.startReplaceGroup(-795992028);
            var148.endReplaceGroup();
         }

         if (onOpenMenu != null) {
            var148.startReplaceGroup(-795936073);
            ComposerKt.sourceInformation(var148, "927@42452L111,926@42397L589");
            Modifier var213 = Modifier.Companion;
            ComposerKt.sourceInformationMarkerStart(var148, 251421133, "CC(remember):LandscapePlayer.kt#9igjgp");
            Composer var155 = var148;
            boolean invalid$ivxxx = ($dirty & 1879048192) == 536870912;
            invalid$iv = (boolean)0;
            $i$f$cache = (int)var155.rememberedValue();
            it$iv = 0;
            Object var216;
            if (!invalid$ivxxx && $i$f$cache != Composer.Companion.getEmpty()) {
               var216 = $i$f$cache;
            } else {
               Modifier var178 = var213;
               int var182/* $VF was: $i$a$-cache-LandscapePlayerKt$LandscapeCredits$1$2$1 */ = 0;
               var216 = LandscapePlayerKt::LandscapeCredits_Wu8B24Y$lambda$0$1$0$0;
               var213 = var178;
               Object value$iv = var216;
               var155.updateRememberedValue(value$iv);
               var216 = (Function1)value$iv;
            }

            Function1 var152 = var216;
            ComposerKt.sourceInformationMarkerEnd(var148);
            Modifier var153 = OnGloballyPositionedModifierKt.onGloballyPositioned(var213, var152);
            Composer var167 = var148;
            byte var171 = 0;
            it$iv = 0;
            ComposerKt.sourceInformationMarkerStart(
               var167, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
            boolean propagateMinConstraints$ivxx = false;
            MeasurePolicy measurePolicy$ivxxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, propagateMinConstraints$ivxx);
            Modifier var188 = var153;
            MeasurePolicy var189 = measurePolicy$ivxxx;
            Composer $composer$iv$ivxx = var167;
            int $changed$iv$ivxx = 112 & var171 << 3;
            int $i$f$Layoutxxxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxx, 0));
            CompositionLocalMap localMap$iv$ivxxxx = $composer$iv$ivxx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxxx = ComposedModifierKt.materializeModifier($composer$iv$ivxx, var188);
            Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
            Composer var197 = $composer$iv$ivxx;
            $i$f$cachex = 6 | 896 & $changed$iv$ivxx << 6;
            it$ivx = 0;
            ComposerKt.sourceInformationMarkerStart(var197, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var197.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var197.startReusableNode();
            if (var197.getInserting()) {
               var197.createNode(factory$iv$iv$ivx);
            } else {
               var197.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivxxxx = Updater.constructor_impl/* $VF was: constructor-impl */(var197);
            int var204/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxx, var189, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxxx, localMap$iv$ivxxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxxx, compositeKeyHash$iv$ivxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxx, materialized$iv$ivxxx, ComposeUiNode.Companion.getSetModifier());
            int $changed$ivxxxx = 14 & $i$f$cachex >> 6;
            Composer $composer$ivxxxx = var197;
            int var205/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int var206 = 6 | 112 & var171 >> 6;
            Composer $composerxx = $composer$ivxxxx;
            BoxScope $this$LandscapeCredits_Wu8B24Y_u24lambda_u240_u241_u241 = BoxScopeInstance.INSTANCE;
            int var207/* $VF was: $i$a$-Box-LandscapePlayerKt$LandscapeCredits$1$2$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, -133977230, "C933@42774L31,931@42605L363:LandscapePlayer.kt#weqrxu");
            PlayerControlsKt.CircleGlyph_gXMAzVA/* $VF was: CircleGlyph-gXMAzVA */(
               showRevertCue ? UndoKt.getUndo(Rounded.INSTANCE) : BitChordIcons.INSTANCE.getEllipsis(),
               StringResourcesKt.stringResource(String0_commonMainKt.getMore(Res.string.INSTANCE), $composerxx, 0),
               onOpenMenu,
               false,
               discSize,
               artworkSyncColor,
               null,
               $composerxx,
               896 & $dirty >> 9 | 57344 & $dirty >> 12,
               72
            );
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
            var197.endNode();
            ComposerKt.sourceInformationMarkerEnd(var197);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd(var167);
            var148.endReplaceGroup();
         } else {
            var148.startReplaceGroup(-795339292);
            var148.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd(var148);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         var139.endNode();
         ComposerKt.sourceInformationMarkerEnd(var139);
         ComposerKt.sourceInformationMarkerEnd(var132);
         ComposerKt.sourceInformationMarkerEnd(var130);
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

      ScopeUpdateScope var214 = $composer.endRestartGroup();
      if (var214 != null) {
         var214.updateScope(LandscapePlayerKt::LandscapeCredits_Wu8B24Y$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -248643201, startOffset = 43667, endOffset = 47661)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void LandscapeTransportRow(
      boolean isPlaying,
      boolean isLoading,
      boolean previousEnabled,
      boolean nextEnabled,
      boolean shuffleEnabled,
      int repeatMode,
      @NotNull Function0<Unit> onToggleShuffle,
      @NotNull Function0<Unit> onCycleRepeat,
      @NotNull Function0<Unit> onPrevious,
      @NotNull Function0<Unit> onPlayPause,
      @NotNull Function0<Unit> onNext,
      @Nullable Composer $composer,
      int $changed,
      int $changed1
   ) {
      Intrinsics.checkNotNullParameter(onToggleShuffle, "onToggleShuffle");
      Intrinsics.checkNotNullParameter(onCycleRepeat, "onCycleRepeat");
      Intrinsics.checkNotNullParameter(onPrevious, "onPrevious");
      Intrinsics.checkNotNullParameter(onPlayPause, "onPlayPause");
      Intrinsics.checkNotNullParameter(onNext, "onNext");
      $composer = $composer.startRestartGroup(-248643201);
      ComposerKt.sourceInformation(
         $composer,
         "C(LandscapeTransportRow)N(isPlaying,isLoading,previousEnabled,nextEnabled,shuffleEnabled,repeatMode,onToggleShuffle,onCycleRepeat,onPrevious,onPlayPause,onNext)970@44082L3577:LandscapePlayer.kt#weqrxu"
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
         $dirty |= $composer.changed(repeatMode) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onToggleShuffle) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onCycleRepeat) ? 8388608 : 4194304;
      }

      if (($changed & 100663296) == 0) {
         $dirty |= $composer.changedInstance(onPrevious) ? 67108864 : 33554432;
      }

      if (($changed & 805306368) == 0) {
         $dirty |= $composer.changedInstance(onPlayPause) ? 536870912 : 268435456;
      }

      if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changedInstance(onNext) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-248643201, $dirty, $dirty1, "com.music.bitchord.ui.player.LandscapeTransportRow (LandscapePlayer.kt:969)");
         }

         Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         Alignment contentAlignment$iv = Alignment.Companion.getCenter();
         Composer $composer$iv = $composer;
         byte $changed$iv = 54;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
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
         int var36/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var39/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$LandscapeTransportRow_u24lambda_u240 = BoxScopeInstance.INSTANCE;
         int var43/* $VF was: $i$a$-Box-LandscapePlayerKt$LandscapeTransportRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1279686201, "C974@44192L3461:LandscapePlayer.kt#weqrxu");
         Modifier modifier$ivx = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(
            SizeKt.fillMaxWidth$default(
               SizeKt.widthIn_VpY3zN4$default/* $VF was: widthIn-VpY3zN4$default */(Modifier.Companion, 0.0F, LANDSCAPE_TRANSPORT_WIDTH, 1, null),
               0.0F,
               1,
               null
            ),
            LANDSCAPE_TRANSPORT_HEIGHT
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$ivxx = $composerx;
         short $changed$ivxx = 438;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, verticalAlignment$iv, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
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
         int var64/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var67/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         RowScope $this$LandscapeTransportRow_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
         int var71/* $VF was: $i$a$-Row-LandscapePlayerKt$LandscapeTransportRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx,
            -1956751579,
            "C984@44627L124,982@44518L518,995@45159L42,993@45049L390,1024@46569L38,1022@46463L370,1037@47107L280,1031@46846L797:LandscapePlayer.kt#weqrxu"
         );
         ImageVector modifier$ivxx = BitChordIcons.INSTANCE.getTransportShuffle();
         String contentAlignment$ivx = StringResourcesKt.stringResource(
            shuffleEnabled ? String1_commonMainKt.getShuffle_on(Res.string.INSTANCE) : String1_commonMainKt.getShuffle_off(Res.string.INSTANCE), $composerxx, 0
         );
         float propagateMinConstraints$ivx = LANDSCAPE_TOGGLE_TARGET;
         float $composer$ivxxxx = LANDSCAPE_TOGGLE_GLYPH;
         Haptic $changed$ivxxxx = shuffleEnabled ? Haptic.ToggleOff : Haptic.ToggleOn;
         TransportButton_xfWV6H8/* $VF was: TransportButton-xfWV6H8 */(
            modifier$ivxx,
            contentAlignment$ivx,
            onToggleShuffle,
            propagateMinConstraints$ivx,
            $composer$ivxxxx,
            shuffleEnabled,
            false,
            $changed$ivxxxx,
            $composerxx,
            27648 | 896 & $dirty >> 12 | 458752 & $dirty << 3,
            64
         );
         TransportButton_xfWV6H8/* $VF was: TransportButton-xfWV6H8 */(
            BitChordIcons.INSTANCE.getTransportPrevious(),
            StringResourcesKt.stringResource(String1_commonMainKt.getWidget_previous(Res.string.INSTANCE), $composerxx, 0),
            onPrevious,
            LANDSCAPE_SKIP_TARGET,
            LANDSCAPE_SKIP_GLYPH,
            null,
            previousEnabled,
            Haptic.SkipPrevious,
            $composerxx,
            12610560 | 896 & $dirty >> 18 | 3670016 & $dirty << 12,
            32
         );
         if (isLoading) {
            $composerxx.startReplaceGroup(-1955892446);
            ComposerKt.sourceInformation($composerxx, "1005@45611L313");
            Modifier var107 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, LANDSCAPE_PLAY_TARGET);
            Alignment var109 = Alignment.Companion.getCenter();
            Composer var113 = $composerxx;
            int $changed$ivxxxxx = 54;
            int $i$f$Boxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               var113, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$ivxx = false;
            MeasurePolicy measurePolicy$ivxx = BoxKt.maybeCachedBoxMeasurePolicy(var109, propagateMinConstraints$ivxx);
            Modifier modifier$iv$ivxx = var107;
            MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
            Composer $composer$iv$ivxx = var113;
            int $changed$iv$ivxx = 112 & $changed$ivxxxxx << 3;
            int $i$f$Layoutxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxx, 0));
            CompositionLocalMap localMap$iv$ivxx = $composer$iv$ivxx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier($composer$iv$ivxx, modifier$iv$ivxx);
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
            int var92/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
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
            int $changed$ivxxxxxx = 14 & $changed$iv$iv$ivxx >> 6;
            Composer $composer$ivxxxxx = $composer$iv$iv$ivxx;
            int var95/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxxx = 6 | 112 & $changed$ivxxxxx >> 6;
            Composer $composerxxx = $composer$ivxxxxx;
            BoxScope $this$LandscapeTransportRow_u24lambda_u240_u240_u240 = BoxScopeInstance.INSTANCE;
            int var99/* $VF was: $i$a$-Box-LandscapePlayerKt$LandscapeTransportRow$1$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxxx, -799662537, "C1006@45712L194:LandscapePlayer.kt#weqrxu");
            long var100 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
            int $this$dp$iv = 3;
            int $i$f$getDp = 0;
            float var104 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
            Modifier var10000 = Modifier.Companion;
            $i$f$getDp = 42;
            int $i$f$getDpx = 0;
            ProgressIndicatorKt.CircularProgressIndicator_LxG7B9w/* $VF was: CircularProgressIndicator-LxG7B9w */(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp)),
               var100,
               var104,
               0L,
               0,
               $composerxxx,
               438,
               24
            );
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxx);
            $composer$iv$iv$ivxx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd(var113);
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(-1955418177);
            ComposerKt.sourceInformation($composerxx, "1015@46125L68,1013@45962L474");
            TransportButton_xfWV6H8/* $VF was: TransportButton-xfWV6H8 */(
               isPlaying ? BitChordIcons.INSTANCE.getTransportPause() : BitChordIcons.INSTANCE.getTransportPlay(),
               StringResourcesKt.stringResource(
                  isPlaying ? String0_commonMainKt.getPause(Res.string.INSTANCE) : String0_commonMainKt.getPlay(Res.string.INSTANCE), $composerxx, 0
               ),
               onPlayPause,
               LANDSCAPE_PLAY_TARGET,
               LANDSCAPE_PLAY_GLYPH,
               null,
               false,
               isPlaying ? Haptic.Pause : Haptic.Resume,
               $composerxx,
               27648 | 896 & $dirty >> 21,
               96
            );
            $composerxx.endReplaceGroup();
         }

         TransportButton_xfWV6H8/* $VF was: TransportButton-xfWV6H8 */(
            BitChordIcons.INSTANCE.getTransportNext(),
            StringResourcesKt.stringResource(String1_commonMainKt.getWidget_next(Res.string.INSTANCE), $composerxx, 0),
            onNext,
            LANDSCAPE_SKIP_TARGET,
            LANDSCAPE_SKIP_GLYPH,
            null,
            nextEnabled,
            Haptic.SkipNext,
            $composerxx,
            12610560 | 896 & $dirty1 << 6 | 3670016 & $dirty << 9,
            32
         );
         modifier$ivxx = repeatMode == 1 ? BitChordIcons.INSTANCE.getTransportRepeatOne() : BitChordIcons.INSTANCE.getTransportRepeat();

         contentAlignment$ivx = StringResourcesKt.stringResource(switch (repeatMode) {
            case 1 -> String1_commonMainKt.getRepeat_one(Res.string.INSTANCE);
            case 2 -> String1_commonMainKt.getRepeat_all(Res.string.INSTANCE);
            default -> String1_commonMainKt.getRepeat_off(Res.string.INSTANCE);
         }, $composerxx, 0);
         boolean var112 = repeatMode != 0;
         $composer$ivxxxx = LANDSCAPE_TOGGLE_TARGET;
         float var116 = LANDSCAPE_TOGGLE_GLYPH;
         Haptic var117 = Haptic.ToggleOn;
         TransportButton_xfWV6H8/* $VF was: TransportButton-xfWV6H8 */(
            modifier$ivxx, contentAlignment$ivx, onCycleRepeat, $composer$ivxxxx, var116, var112, false, var117, $composerxx, 12610560 | 896 & $dirty >> 15, 64
         );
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

      ScopeUpdateScope var120 = $composer.endRestartGroup();
      if (var120 != null) {
         var120.updateScope(LandscapePlayerKt::LandscapeTransportRow$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 2141319447, startOffset = 47816, endOffset = 50059)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void TransportButton_xfWV6H8/* $VF was: TransportButton-xfWV6H8 */(
      ImageVector icon,
      String contentDescription,
      Function0<Unit> onClick,
      float size,
      float glyphSize,
      Boolean selected,
      boolean enabled,
      Haptic haptic,
      Composer $composer,
      int $changed,
      int var10
   ) {
      $composer = $composer.startRestartGroup(2141319447);
      ComposerKt.sourceInformation(
         $composer,
         "C(TransportButton)N(icon,contentDescription,onClick,size:c#ui.unit.Dp,glyphSize:c#ui.unit.Dp,selected,enabled,haptic)1070@48155L17,1071@48195L39,1072@48266L25,1073@48323L25,1074@48364L183,1079@48567L161,1091@49118L81,1102@49487L78,1109@49757L48,1088@49034L1023:LandscapePlayer.kt#weqrxu"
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

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(size) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(glyphSize) ? 16384 : 8192;
      }

      if ((var10 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(selected) ? 131072 : 65536;
      }

      if ((var10 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(enabled) ? 1048576 : 524288;
      }

      if ((var10 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(haptic == null ? -1 : haptic.ordinal()) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
         if ((var10 & 32) != 0) {
            selected = null;
         }

         if ((var10 & 64) != 0) {
            enabled = true;
         }

         if ((var10 & 128) != 0) {
            haptic = Haptic.Tap;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2141319447, $dirty, -1, "com.music.bitchord.ui.player.TransportButton (LandscapePlayer.kt:1069)");
         }

         Haptics haptics = Haptics_jvmKt.rememberHaptics($composer, 0);
         ComposerKt.sourceInformationMarkerStart($composer, 518665950, "CC(remember):LandscapePlayer.kt#9igjgp");
         Composer pressed$delegate = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = pressed$delegate.rememberedValue();
         int var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var20/* $VF was: $i$a$-cache-LandscapePlayerKt$TransportButton$interaction$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            pressed$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableInteractionSource hovered$delegate = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource interaction = hovered$delegate;
         State hovered$delegatex = HoverInteractionKt.collectIsHoveredAsState(interaction, $composer, 6);
         State pressed$delegatex = PressInteractionKt.collectIsPressedAsState(interaction, $composer, 6);
         State lit$delegate = AnimateAsStateKt.animateFloatAsState(
            !enabled || !TransportButton_xfWV6H8$lambda$1(hovered$delegatex) && !TransportButton_xfWV6H8$lambda$2(pressed$delegatex) ? 0.0F : 1.0F,
            AnimationSpecKt.tween$default(100, 0, null, 6, null),
            0.0F,
            "transportHover",
            null,
            $composer,
            3120,
            20
         );
         State squeeze$delegate = AnimateAsStateKt.animateFloatAsState(
            TransportButton_xfWV6H8$lambda$2(pressed$delegatex) ? 0.9F : 1.0F,
            AnimationSpecKt.tween$default(100, 0, null, 6, null),
            0.0F,
            "transportPress",
            null,
            $composer,
            3120,
            20
         );
         it$iv = Intrinsics.areEqual(selected, false)
            ? Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.4F, 0.0F, 0.0F, 0.0F, 14, null
            )
            : Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         Modifier var94 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, size);
         ComposerKt.sourceInformationMarkerStart($composer, 518695528, "CC(remember):LandscapePlayer.kt#9igjgp");
         Composer contentAlignment$iv = $composer;
         boolean invalid$ivx = $composer.changed(squeeze$delegate);
         int $i$f$cachex = 0;
         Object it$ivx = contentAlignment$iv.rememberedValue();
         int var25/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var98;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var98 = (Function1)it$ivx;
         } else {
            Modifier var51 = var94;
            int var26/* $VF was: $i$a$-cache-LandscapePlayerKt$TransportButton$1 */ = 0;
            var98 = LandscapePlayerKt::TransportButton_xfWV6H8$lambda$5$0;
            var94 = var51;
            Object value$iv = var98;
            contentAlignment$iv.updateRememberedValue(value$iv);
            var98 = (Function1)value$iv;
         }

         Function1 var65 = var98;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var94 = HoverableKt.hoverable$default(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(var94, var65), RoundedCornerShapeKt.getCircleShape()),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
                  0.1F * TransportButton_xfWV6H8$lambda$3(lit$delegate),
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
            interaction,
            false,
            2,
            null
         );
         MutableInteractionSource var99 = interaction;
         Object var10002 = null;
         boolean var10003 = enabled;
         Object var10004 = null;
         Object var10005 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 518707333, "CC(remember):LandscapePlayer.kt#9igjgp");
         contentAlignment$iv = $composer;
         invalid$ivx = $composer.changed(haptics) | ($dirty & 29360128) == 8388608 | ($dirty & 896) == 256;
         $i$f$cachex = 0;
         it$ivx = contentAlignment$iv.rememberedValue();
         var25/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var10006;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var10006 = it$ivx;
         } else {
            Object var56 = null;
            Object var55 = null;
            boolean var54 = enabled;
            Object var53 = null;
            MutableInteractionSource var52 = interaction;
            Modifier var90 = var94;
            int var84/* $VF was: $i$a$-cache-LandscapePlayerKt$TransportButton$2 */ = 0;
            Function0 var57 = LandscapePlayerKt::TransportButton_xfWV6H8$lambda$6$0;
            var94 = var90;
            var99 = var52;
            var10002 = var53;
            var10003 = var54;
            var10004 = var55;
            var10005 = var56;
            Object value$iv = var57;
            contentAlignment$iv.updateRememberedValue(value$iv);
            var10006 = value$iv;
         }

         Function0 var66 = (Function0)var10006;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var94 = AlphaKt.alpha(
            ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
               var94, var99, (Indication)var10002, var10003, (String)var10004, (Role)var10005, var66, 24, null
            ),
            enabled ? 1.0F : 0.4F
         );
         boolean var100 = false;
         ComposerKt.sourceInformationMarkerStart($composer, 518715943, "CC(remember):LandscapePlayer.kt#9igjgp");
         contentAlignment$iv = $composer;
         invalid$ivx = ($dirty & 112) == 32;
         $i$f$cachex = 0;
         it$ivx = contentAlignment$iv.rememberedValue();
         var25/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var10002 = it$ivx;
         } else {
            boolean var92 = false;
            Modifier var91 = var94;
            int var85/* $VF was: $i$a$-cache-LandscapePlayerKt$TransportButton$3 */ = 0;
            Function1 var93 = LandscapePlayerKt::TransportButton_xfWV6H8$lambda$7$0;
            var94 = var91;
            var100 = var92;
            Object value$iv = var93;
            contentAlignment$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         var65 = (Function1)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var68 = SemanticsModifierKt.semantics$default(var94, var100, var65, 1, null);
         Alignment var71 = Alignment.Companion.getCenter();
         Composer var77 = $composer;
         it$ivx = 48;
         var25/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var77, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         invalid$ivx = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var71, invalid$ivx);
         Modifier var89 = var68;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var77;
         int $changed$iv$iv = 112 & it$ivx << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var89);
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var43/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & it$ivx >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$TransportButton_xfWV6H8_u24lambda_u248 = BoxScopeInstance.INSTANCE;
         int var47/* $VF was: $i$a$-Box-LandscapePlayerKt$TransportButton$4 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1271809233, "C1112@49868L183:LandscapePlayer.kt#weqrxu");
         long var48 = ColorKt.lerp_jxsXWHM/* $VF was: lerp-jxsXWHM */(
            (long)it$iv, Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), TransportButton_xfWV6H8$lambda$3(lit$delegate)
         );
         Modifier var50 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, glyphSize);
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(icon, null, var50, var48, $composerx, 48 | 14 & $dirty, 0);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var77);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var97 = $composer.endRestartGroup();
      if (var97 != null) {
         var97.updateScope(LandscapePlayerKt::TransportButton_xfWV6H8$lambda$9);
      }
   }

   @FunctionKeyMeta(key = -1551182876, startOffset = 51070, endOffset = 57735)
   @Composable
   @ComposableInferredTarget(
      scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
   )
   public static final void LandscapeLyricsPane_uYRUAWA/* $VF was: LandscapeLyricsPane-uYRUAWA */(
      boolean hasLyrics,
      @NotNull String placeholder,
      @NotNull String status,
      @NotNull Function0<Unit> onStatusClick,
      boolean picking,
      @Nullable Function2<? super Composer, ? super Integer, Unit> pickBar,
      @NotNull Function2<? super Composer, ? super Integer, Unit> romanizationToggle,
      @NotNull Function2<? super Composer, ? super Integer, Unit> translationToggle,
      float bottomInset,
      boolean showBar,
      boolean showToggles,
      boolean showStatus,
      @Nullable Alignment placeholderAlign,
      boolean windowed,
      @Nullable Modifier modifier,
      @NotNull Function3<? super Modifier, ? super Composer, ? super Integer, Unit> panel,
      @Nullable Composer $composer,
      int $changed,
      int $changed1,
      int var19
   ) {
      Intrinsics.checkNotNullParameter(placeholder, "placeholder");
      Intrinsics.checkNotNullParameter(status, "status");
      Intrinsics.checkNotNullParameter(onStatusClick, "onStatusClick");
      Intrinsics.checkNotNullParameter(romanizationToggle, "romanizationToggle");
      Intrinsics.checkNotNullParameter(translationToggle, "translationToggle");
      Intrinsics.checkNotNullParameter(panel, "panel");
      $composer = $composer.startRestartGroup(-1551182876);
      ComposerKt.sourceInformation(
         $composer,
         "C(LandscapeLyricsPane)N(hasLyrics,placeholder,status,onStatusClick,picking,pickBar,romanizationToggle,translationToggle,bottomInset:c#ui.unit.Dp,showBar,showToggles,showStatus,placeholderAlign,windowed,modifier,panel)1198@53559L4174:LandscapePlayer.kt#weqrxu"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(hasLyrics) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(placeholder) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(status) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onStatusClick) ? 2048 : 1024;
      }

      if ((var19 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(picking) ? 16384 : 8192;
      }

      if ((var19 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(pickBar) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(romanizationToggle) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(translationToggle) ? 8388608 : 4194304;
      }

      if ((var19 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(bottomInset) ? 67108864 : 33554432;
      }

      if ((var19 & 512) != 0) {
         $dirty |= 805306368;
      } else if (($changed & 805306368) == 0) {
         $dirty |= $composer.changed(showBar) ? 536870912 : 268435456;
      }

      if ((var19 & 1024) != 0) {
         $dirty1 |= 6;
      } else if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changed(showToggles) ? 4 : 2;
      }

      if ((var19 & 2048) != 0) {
         $dirty1 |= 48;
      } else if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changed(showStatus) ? 32 : 16;
      }

      if ((var19 & 4096) != 0) {
         $dirty1 |= 384;
      } else if (($changed1 & 384) == 0) {
         $dirty1 |= $composer.changed(placeholderAlign) ? 256 : 128;
      }

      if ((var19 & 8192) != 0) {
         $dirty1 |= 3072;
      } else if (($changed1 & 3072) == 0) {
         $dirty1 |= $composer.changed(windowed) ? 2048 : 1024;
      }

      if ((var19 & 16384) != 0) {
         $dirty1 |= 24576;
      } else if (($changed1 & 24576) == 0) {
         $dirty1 |= $composer.changed(modifier) ? 16384 : 8192;
      }

      if (($changed1 & 196608) == 0) {
         $dirty1 |= $composer.changedInstance(panel) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 74899) != 74898, $dirty & 1)) {
         if ((var19 & 16) != 0) {
            picking = false;
         }

         if ((var19 & 32) != 0) {
            pickBar = ComposableSingletons$LandscapePlayerKt.INSTANCE.getLambda$_1174243318$sharedUi/* $VF was: getLambda$-1174243318$sharedUi */();
         }

         if ((var19 & 256) != 0) {
            int $this$dp$iv = 0;
            int $i$f$getDp = 0;
            bottomInset = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         if ((var19 & 512) != 0) {
            showBar = true;
         }

         if ((var19 & 1024) != 0) {
            showToggles = true;
         }

         if ((var19 & 2048) != 0) {
            showStatus = true;
         }

         if ((var19 & 4096) != 0) {
            placeholderAlign = Alignment.Companion.getCenter();
         }

         if ((var19 & 8192) != 0) {
            windowed = false;
         }

         if ((var19 & 16384) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1551182876, $dirty, $dirty1, "com.music.bitchord.ui.player.LandscapeLyricsPane (LandscapePlayer.kt:1197)");
         }

         Modifier var139 = SizeKt.fillMaxSize$default(modifier, 0.0F, 1, null);
         Composer $composer$iv = $composer;
         int $changed$iv = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var139;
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
         int var42/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var45/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$LandscapeLyricsPane_uYRUAWA_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var49/* $VF was: $i$a$-Column-LandscapePlayerKt$LandscapeLyricsPane$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 401852693, "C1199@53611L2037:LandscapePlayer.kt#weqrxu");
         Modifier modifier$iv = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            SizeKt.fillMaxWidth$default(
               ColumnScope.weight$default($this$LandscapeLyricsPane_uYRUAWA_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null), 0.0F, 1, null
            ),
            0.0F,
            0.0F,
            0.0F,
            bottomInset,
            7,
            null
         );
         Composer $composer$ivxx = $composerx;
         int $changed$ivxx = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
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
         int var70/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var73/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         BoxScope $this$LandscapeLyricsPane_uYRUAWA_u24lambda_u240_u240 = BoxScopeInstance.INSTANCE;
         int var77/* $VF was: $i$a$-Box-LandscapePlayerKt$LandscapeLyricsPane$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 2074481377, "C:LandscapePlayer.kt#weqrxu");
         if (hasLyrics) {
            $composerxx.startReplaceGroup(2074476292);
            ComposerKt.sourceInformation($composerxx, "");
            if (windowed) {
               $composerxx.startReplaceGroup(2074504285);
               ComposerKt.sourceInformation($composerxx, "1217@54626L276,1214@54470L432");
               BoxWithConstraintsKt.BoxWithConstraints(
                  SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null),
                  Alignment.Companion.getBottomStart(),
                  false,
                  ComposableLambdaKt.rememberComposableLambda(-1146546516, true, LandscapePlayerKt::LandscapeLyricsPane_uYRUAWA$lambda$0$0$0, $composerxx, 54),
                  $composerxx,
                  3126,
                  4
               );
               $composerxx.endReplaceGroup();
            } else {
               $composerxx.startReplaceGroup(2075562749);
               ComposerKt.sourceInformation($composerxx, "1225@54948L29");
               panel.invoke(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), $composerxx, 6 | 112 & $dirty1 >> 12);
               $composerxx.endReplaceGroup();
            }

            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(2075960882);
            ComposerKt.sourceInformation($composerxx, "1234@55408L10,1232@55320L304");
            TextStyle modifier$ivx = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getTitleMedium();
            long var79 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.6F, 0.0F, 0.0F, 0.0F, 14, null
            );
            int horizontalAlignment$ivx = TextAlign.Companion.getCenter_e0LSkKk/* $VF was: getCenter-e0LSkKk */();
            Modifier $composer$ivxxxx = $this$LandscapeLyricsPane_uYRUAWA_u24lambda_u240_u240.align(Modifier.Companion, placeholderAlign);
            TextKt.Text__4IGK_g/* $VF was: Text--4IGK_g */(
               placeholder,
               $composer$ivxxxx,
               var79,
               0L,
               null,
               null,
               null,
               0L,
               null,
               TextAlign.box_impl/* $VF was: box-impl */(horizontalAlignment$ivx),
               0L,
               0,
               false,
               0,
               0,
               null,
               modifier$ivx,
               $composerxx,
               384 | 14 & $dirty >> 3,
               0,
               65016
            );
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         if (picking) {
            $composerx.startReplaceGroup(404019654);
            ComposerKt.sourceInformation($composerx, "1246@55936L42");
            modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            $composer$ivxx = $composerx;
            $changed$ivxx = 6;
            $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            contentAlignment$iv = Alignment.Companion.getTopStart();
            propagateMinConstraints$iv = false;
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
            var70/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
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
            $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
            $composer$ivxxx = $composer$iv$iv$ivx;
            var73/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            $changedxx = 6 | 112 & $changed$ivxx >> 6;
            $composerxx = $composer$ivxxx;
            $this$LandscapeLyricsPane_uYRUAWA_u24lambda_u240_u240 = BoxScopeInstance.INSTANCE;
            var77/* $VF was: $i$a$-Box-LandscapePlayerKt$LandscapeLyricsPane$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, 466193535, "C1246@55967L9:LandscapePlayer.kt#weqrxu");
            pickBar.invoke($composerxx, 14 & $dirty >> 15);
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            $composerx.endReplaceGroup();
         } else if (showBar && (showStatus || showToggles)) {
            $composerx.startReplaceGroup(404185039);
            ComposerKt.sourceInformation($composerx, "1248@56052L1665");
            Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            int $this$dp$iv = 10;
            int $i$f$getDp = 0;
            modifier$iv = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 0.0F, 13, null
            );
            androidx.compose.ui.Alignment.Vertical var154 = Alignment.Companion.getCenterVertically();
            $composer$ivxx = $composerx;
            short var147 = 390;
            $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            measurePolicy$ivx = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var154, $composer$ivxx, 14 & var147 >> 3 | 112 & var147 >> 3);
            modifier$iv$ivx = modifier$iv;
            measurePolicy$iv$ivx = measurePolicy$ivx;
            $composer$iv$ivx = $composer$ivxx;
            $changed$iv$ivx = 112 & var147 << 3;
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
            var70/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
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
            $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
            $composer$ivxxx = $composer$iv$iv$ivx;
            var73/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            $changedxx = 6 | 112 & var147 >> 6;
            $composerxx = $composer$ivxxx;
            RowScope $this$LandscapeLyricsPane_uYRUAWA_u24lambda_u240_u242 = RowScopeInstance.INSTANCE;
            var77/* $VF was: $i$a$-Box-LandscapePlayerKt$LandscapeLyricsPane$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, -419141015, "C1257@56490L467:LandscapePlayer.kt#weqrxu");
            if (showToggles) {
               $composerxx.startReplaceGroup(-13521381);
               ComposerKt.sourceInformation($composerxx, "1256@56448L25");
               var10000 = Modifier.Companion;
               int $this$dp$ivx = 34;
               int $i$f$getDpx = 0;
               BoxKt.Box(
                  SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)), $composerxx, 6
               );
               $composerxx.endReplaceGroup();
            } else {
               $composerxx.startReplaceGroup(-419138784);
               $composerxx.endReplaceGroup();
            }

            var10000 = RowScope.weight$default($this$LandscapeLyricsPane_uYRUAWA_u24lambda_u240_u242, Modifier.Companion, 1.0F, false, 2, null);
            int $this$dp$ivx = 12;
            int $i$f$getDpx = 0;
            Modifier var202 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 2, null
            );
            Alignment var209 = Alignment.Companion.getCenter();
            Composer verticalArrangement$ivx = $composerxx;
            byte var204 = 48;
            int $i$f$Boxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               verticalArrangement$ivx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$ivx = (boolean)0;
            MeasurePolicy measurePolicy$ivxx = BoxKt.maybeCachedBoxMeasurePolicy(var209, propagateMinConstraints$ivx);
            Modifier $i$f$Columnx = var202;
            MeasurePolicy measurePolicy$ivxxx = measurePolicy$ivxx;
            Composer modifier$iv$ivxx = verticalArrangement$ivx;
            int measurePolicy$iv$ivxx = 112 & var204 << 3;
            int $i$f$Layoutxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               modifier$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(modifier$iv$ivxx, 0));
            CompositionLocalMap localMap$iv$ivxx = modifier$iv$ivxx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier(modifier$iv$ivxx, $i$f$Columnx);
            Function0 localMap$iv$ivxxx = ComposeUiNode.Companion.getConstructor();
            Composer materialized$iv$ivxxx = modifier$iv$ivxx;
            int factory$iv$iv$ivxx = 6 | 896 & measurePolicy$iv$ivxx << 6;
            int $i$f$ReusableComposeNodexx = 0;
            ComposerKt.sourceInformationMarkerStart(
               materialized$iv$ivxxx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
            );
            if (!(materialized$iv$ivxxx.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            materialized$iv$ivxxx.startReusableNode();
            if (materialized$iv$ivxxx.getInserting()) {
               materialized$iv$ivxxx.createNode(localMap$iv$ivxxx);
            } else {
               materialized$iv$ivxxx.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */(materialized$iv$ivxxx);
            int var100/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$ivxxx, ComposeUiNode.Companion.getSetMeasurePolicy());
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
            int $this$Layout_u24lambda_u240$iv$ivxxx = 14 & factory$iv$iv$ivxx >> 6;
            Composer $composer$ivxxxx = materialized$iv$ivxxx;
            int var103/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $composer$ivxxxxx = 6 | 112 & var204 >> 6;
            Composer var105 = $composer$ivxxxx;
            BoxScope $this$LandscapeLyricsPane_uYRUAWA_u24lambda_u240_u242_u240 = BoxScopeInstance.INSTANCE;
            int var107/* $VF was: $i$a$-Box-LandscapePlayerKt$LandscapeLyricsPane$1$3$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart(var105, 470274498, "C:LandscapePlayer.kt#weqrxu");
            if (showStatus) {
               var105.startReplaceGroup(470289873);
               ComposerKt.sourceInformation(var105, "1264@56764L153");
               PlayerLyricsKt.LyricsStatusWithChange(status, onStatusClick, null, var105, 14 & $dirty >> 6 | 112 & $dirty >> 6, 4);
               var105.endReplaceGroup();
            } else {
               var105.startReplaceGroup(470483034);
               var105.endReplaceGroup();
            }

            ComposerKt.sourceInformationMarkerEnd(var105);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
            materialized$iv$ivxxx.endNode();
            ComposerKt.sourceInformationMarkerEnd(materialized$iv$ivxxx);
            ComposerKt.sourceInformationMarkerEnd(modifier$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd(verticalArrangement$ivx);
            if (showToggles) {
               $composerxx.startReplaceGroup(-418289167);
               ComposerKt.sourceInformation($composerxx, "1275@57318L367");
               Horizontal var203 = Alignment.Companion.getEnd();
               propagateMinConstraints$ivx = (boolean)8;
               int $i$f$getDpxx = 0;
               Vertical var211 = Arrangement.INSTANCE
                  .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */(propagateMinConstraints$ivx));
               Horizontal var205 = var203;
               Composer var207 = $composerxx;
               short var214 = 432;
               int $i$f$Columnxx = 0;
               ComposerKt.sourceInformationMarkerStart(
                  var207, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
               );
               Modifier modifier$ivx = Modifier.Companion;
               measurePolicy$ivxxx = ColumnKt.columnMeasurePolicy(var211, var205, var207, 14 & var214 >> 3 | 112 & var214 >> 3);
               Modifier var217 = modifier$ivx;
               MeasurePolicy var218 = measurePolicy$ivxxx;
               Composer var219 = var207;
               compositeKeyHash$iv$ivxx = 112 & var214 << 3;
               int $i$f$Layoutxxx = 0;
               ComposerKt.sourceInformationMarkerStart(
                  var219, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
               );
               int compositeKeyHash$iv$ivxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var219, 0));
               CompositionLocalMap localMap$iv$ivxxxx = var219.getCurrentCompositionLocalMap();
               Modifier materialized$iv$ivxxxx = ComposedModifierKt.materializeModifier(var219, var217);
               Function0 var225 = ComposeUiNode.Companion.getConstructor();
               Composer var226 = var219;
               int var227 = 6 | 896 & compositeKeyHash$iv$ivxx << 6;
               var100/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
               ComposerKt.sourceInformationMarkerStart(var226, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
               if (!(var226.getApplier() instanceof Applier)) {
                  ComposablesKt.invalidApplier();
               }

               var226.startReusableNode();
               if (var226.getInserting()) {
                  var226.createNode(var225);
               } else {
                  var226.useNode();
               }

               Composer $this$Layout_u24lambda_u240$iv$ivxxxx = Updater.constructor_impl/* $VF was: constructor-impl */(var226);
               int var230/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxx */ = 0;
               Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxx, var218, ComposeUiNode.Companion.getSetMeasurePolicy());
               Updater.set_impl/* $VF was: set-impl */(
                  $this$Layout_u24lambda_u240$iv$ivxxxx, localMap$iv$ivxxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
               );
               Updater.init_impl/* $VF was: init-impl */(
                  $this$Layout_u24lambda_u240$iv$ivxxxx, compositeKeyHash$iv$ivxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
               );
               Updater.reconcile_impl/* $VF was: reconcile-impl */(
                  $this$Layout_u24lambda_u240$iv$ivxxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
               );
               Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxx, materialized$iv$ivxxxx, ComposeUiNode.Companion.getSetModifier());
               var103/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 14 & var227 >> 6;
               Composer $composer$ivxxxxxx = var226;
               int var233/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
               ComposerKt.sourceInformationMarkerStart($composer$ivxxxxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
               int var234 = 6 | 112 & var214 >> 6;
               Composer var235 = $composer$ivxxxxxx;
               ColumnScope $this$LandscapeLyricsPane_uYRUAWA_u24lambda_u240_u242_u241 = ColumnScopeInstance.INSTANCE;
               int var109/* $VF was: $i$a$-Column-LandscapePlayerKt$LandscapeLyricsPane$1$3$2 */ = 0;
               ComposerKt.sourceInformationMarkerStart(var235, 1336346655, "C1279@57509L64,1280@57598L65:LandscapePlayer.kt#weqrxu");
               var10000 = Modifier.Companion;
               int $this$dp$ivxx = 34;
               int $i$f$getDpxxx = 0;
               Modifier var236 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
               Composer $composer$ivxxxxxxx = var235;
               int $changed$ivxxxx = 6;
               int $i$f$Boxxx = 0;
               ComposerKt.sourceInformationMarkerStart(
                  $composer$ivxxxxxxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
               );
               Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
               boolean propagateMinConstraints$ivxx = false;
               MeasurePolicy measurePolicy$ivxxxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, propagateMinConstraints$ivxx);
               Modifier modifier$iv$ivxxx = var236;
               MeasurePolicy measurePolicy$iv$ivxxx = measurePolicy$ivxxxx;
               Composer $composer$iv$ivxx = $composer$ivxxxxxxx;
               int $changed$iv$ivxx = 112 & $changed$ivxxxx << 3;
               int $i$f$Layoutxxxx = 0;
               ComposerKt.sourceInformationMarkerStart(
                  $composer$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
               );
               int compositeKeyHash$iv$ivxxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxx, 0));
               CompositionLocalMap localMap$iv$ivxxxxx = $composer$iv$ivxx.getCurrentCompositionLocalMap();
               Modifier materialized$iv$ivxxxxx = ComposedModifierKt.materializeModifier($composer$iv$ivxx, modifier$iv$ivxxx);
               Function0 factory$iv$iv$ivxxx = ComposeUiNode.Companion.getConstructor();
               Composer $composer$iv$iv$ivxx = $composer$iv$ivxx;
               int $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivxx << 6;
               int $i$f$ReusableComposeNodexxx = 0;
               ComposerKt.sourceInformationMarkerStart(
                  $composer$iv$iv$ivxx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
               );
               if (!($composer$iv$iv$ivxx.getApplier() instanceof Applier)) {
                  ComposablesKt.invalidApplier();
               }

               $composer$iv$iv$ivxx.startReusableNode();
               if ($composer$iv$iv$ivxx.getInserting()) {
                  $composer$iv$iv$ivxx.createNode(factory$iv$iv$ivxxx);
               } else {
                  $composer$iv$iv$ivxx.useNode();
               }

               Composer $this$Layout_u24lambda_u240$iv$ivxxxxx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivxx);
               int var130/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxxx */ = 0;
               Updater.set_impl/* $VF was: set-impl */(
                  $this$Layout_u24lambda_u240$iv$ivxxxxx, measurePolicy$iv$ivxxx, ComposeUiNode.Companion.getSetMeasurePolicy()
               );
               Updater.set_impl/* $VF was: set-impl */(
                  $this$Layout_u24lambda_u240$iv$ivxxxxx, localMap$iv$ivxxxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
               );
               Updater.init_impl/* $VF was: init-impl */(
                  $this$Layout_u24lambda_u240$iv$ivxxxxx, compositeKeyHash$iv$ivxxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
               );
               Updater.reconcile_impl/* $VF was: reconcile-impl */(
                  $this$Layout_u24lambda_u240$iv$ivxxxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
               );
               Updater.set_impl/* $VF was: set-impl */(
                  $this$Layout_u24lambda_u240$iv$ivxxxxx, materialized$iv$ivxxxxx, ComposeUiNode.Companion.getSetModifier()
               );
               int $changed$ivxxxxx = 14 & $changed$iv$iv$ivxx >> 6;
               Composer $composer$ivxxxxxxxx = $composer$iv$iv$ivxx;
               int var133/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivxx */ = 0;
               ComposerKt.sourceInformationMarkerStart($composer$ivxxxxxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
               int $changedxxx = 6 | 112 & $changed$ivxxxx >> 6;
               Composer $composerxxx = $composer$ivxxxxxxxx;
               BoxScope $this$LandscapeLyricsPane_uYRUAWA_u24lambda_u240_u242_u241_u240 = BoxScopeInstance.INSTANCE;
               int var137/* $VF was: $i$a$-Box-LandscapePlayerKt$LandscapeLyricsPane$1$3$2$1 */ = 0;
               ComposerKt.sourceInformationMarkerStart($composerxxx, 135666641, "C:LandscapePlayer.kt#weqrxu");
               if (hasLyrics) {
                  $composerxxx.startReplaceGroup(-1242549181);
                  ComposerKt.sourceInformation($composerxxx, "1279@57552L19");
                  translationToggle.invoke($composerxxx, 14 & $dirty >> 21);
                  $composerxxx.endReplaceGroup();
               } else {
                  $composerxxx.startReplaceGroup(135699314);
                  $composerxxx.endReplaceGroup();
               }

               ComposerKt.sourceInformationMarkerEnd($composerxxx);
               ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxxxxx);
               $composer$iv$iv$ivxx.endNode();
               ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
               ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
               ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxxxx);
               var10000 = Modifier.Companion;
               $this$dp$ivxx = 34;
               $i$f$getDpxxx = 0;
               Modifier var238 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
               $composer$ivxxxxxxx = var235;
               $changed$ivxxxx = 6;
               $i$f$Boxxx = 0;
               ComposerKt.sourceInformationMarkerStart(
                  $composer$ivxxxxxxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
               );
               Alignment contentAlignment$ivxx = Alignment.Companion.getTopStart();
               propagateMinConstraints$ivxx = false;
               measurePolicy$ivxxxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivxx, propagateMinConstraints$ivxx);
               modifier$iv$ivxxx = var238;
               measurePolicy$iv$ivxxx = measurePolicy$ivxxxx;
               $composer$iv$ivxx = $composer$ivxxxxxxx;
               $changed$iv$ivxx = 112 & $changed$ivxxxx << 3;
               $i$f$Layoutxxxx = 0;
               ComposerKt.sourceInformationMarkerStart(
                  $composer$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
               );
               compositeKeyHash$iv$ivxxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxx, 0));
               localMap$iv$ivxxxxx = $composer$iv$ivxx.getCurrentCompositionLocalMap();
               materialized$iv$ivxxxxx = ComposedModifierKt.materializeModifier($composer$iv$ivxx, modifier$iv$ivxxx);
               factory$iv$iv$ivxxx = ComposeUiNode.Companion.getConstructor();
               $composer$iv$iv$ivxx = $composer$iv$ivxx;
               $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivxx << 6;
               $i$f$ReusableComposeNodexxx = 0;
               ComposerKt.sourceInformationMarkerStart(
                  $composer$iv$iv$ivxx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
               );
               if (!($composer$iv$iv$ivxx.getApplier() instanceof Applier)) {
                  ComposablesKt.invalidApplier();
               }

               $composer$iv$iv$ivxx.startReusableNode();
               if ($composer$iv$iv$ivxx.getInserting()) {
                  $composer$iv$iv$ivxx.createNode(factory$iv$iv$ivxxx);
               } else {
                  $composer$iv$iv$ivxx.useNode();
               }

               $this$Layout_u24lambda_u240$iv$ivxxxxx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivxx);
               var130/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxxx */ = 0;
               Updater.set_impl/* $VF was: set-impl */(
                  $this$Layout_u24lambda_u240$iv$ivxxxxx, measurePolicy$iv$ivxxx, ComposeUiNode.Companion.getSetMeasurePolicy()
               );
               Updater.set_impl/* $VF was: set-impl */(
                  $this$Layout_u24lambda_u240$iv$ivxxxxx, localMap$iv$ivxxxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
               );
               Updater.init_impl/* $VF was: init-impl */(
                  $this$Layout_u24lambda_u240$iv$ivxxxxx, compositeKeyHash$iv$ivxxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
               );
               Updater.reconcile_impl/* $VF was: reconcile-impl */(
                  $this$Layout_u24lambda_u240$iv$ivxxxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
               );
               Updater.set_impl/* $VF was: set-impl */(
                  $this$Layout_u24lambda_u240$iv$ivxxxxx, materialized$iv$ivxxxxx, ComposeUiNode.Companion.getSetModifier()
               );
               $changed$ivxxxxx = 14 & $changed$iv$iv$ivxx >> 6;
               $composer$ivxxxxxxxx = $composer$iv$iv$ivxx;
               var133/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivxx */ = 0;
               ComposerKt.sourceInformationMarkerStart($composer$ivxxxxxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
               $changedxxx = 6 | 112 & $changed$ivxxxx >> 6;
               $composerxxx = $composer$ivxxxxxxxx;
               $this$LandscapeLyricsPane_uYRUAWA_u24lambda_u240_u242_u241_u240 = BoxScopeInstance.INSTANCE;
               var137/* $VF was: $i$a$-Box-LandscapePlayerKt$LandscapeLyricsPane$1$3$2$1 */ = 0;
               ComposerKt.sourceInformationMarkerStart($composerxxx, 401998425, "C:LandscapePlayer.kt#weqrxu");
               if (hasLyrics) {
                  $composerxxx.startReplaceGroup(-1095410501);
                  ComposerKt.sourceInformation($composerxxx, "1280@57641L20");
                  romanizationToggle.invoke($composerxxx, 14 & $dirty >> 18);
                  $composerxxx.endReplaceGroup();
               } else {
                  $composerxxx.startReplaceGroup(402032059);
                  $composerxxx.endReplaceGroup();
               }

               ComposerKt.sourceInformationMarkerEnd($composerxxx);
               ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxxxxx);
               $composer$iv$iv$ivxx.endNode();
               ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
               ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
               ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxxxx);
               ComposerKt.sourceInformationMarkerEnd(var235);
               ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxxx);
               var226.endNode();
               ComposerKt.sourceInformationMarkerEnd(var226);
               ComposerKt.sourceInformationMarkerEnd(var219);
               ComposerKt.sourceInformationMarkerEnd(var207);
               $composerxx.endReplaceGroup();
            } else {
               $composerxx.startReplaceGroup(-417918624);
               $composerxx.endReplaceGroup();
            }

            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(405808168);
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
         var140.updateScope(LandscapePlayerKt::LandscapeLyricsPane_uYRUAWA$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 397062735, startOffset = 16839, endOffset = 16952)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LandscapePlayerLayout$lambda$0$0$0$0$0(
      Function4 $artwork, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C363@16869L57:LandscapePlayer.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               397062735,
               $dirty,
               -1,
               "com.music.bitchord.ui.player.LandscapePlayerLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LandscapePlayer.kt:363)"
            );
         }

         $artwork.invoke(
            SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(
               Modifier.Companion,
               ComparisonsKt.minOf(
                     Dp.box_impl/* $VF was: box-impl */($this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */()),
                     Dp.box_impl/* $VF was: box-impl */($this$BoxWithConstraints.getMaxHeight_D9Ej5fM/* $VF was: getMaxHeight-D9Ej5fM */())
                  )
                  .unbox_impl/* $VF was: unbox-impl */()
            ),
            false,
            $composer,
            48
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final ContentTransform LandscapePlayerLayout$lambda$0$0$0$1$0(AnimatedContentTransitionScope $this$AnimatedContent) {
      Intrinsics.checkNotNullParameter($this$AnimatedContent, "$this$AnimatedContent");
      return AnimatedContentKt.togetherWith(
         EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(220, 90, null, 4, null), 0.0F, 2, null),
         EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(140, 0, null, 6, null), 0.0F, 2, null)
      );
   }

   @FunctionKeyMeta(key = -1188909051, startOffset = 17820, endOffset = 19343)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LandscapePlayerLayout$lambda$0$0$0$2(
      float $gutter,
      Function4 $controls,
      Function3 $lyricsPane,
      Function2 $queuePane,
      AnimatedContentScope $this$AnimatedContent,
      PlayerPane paneShown,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$AnimatedContent, "$this$AnimatedContent");
      Intrinsics.checkNotNullParameter(paneShown, "paneShown");
      ComposerKt.sourceInformation($composer, "CN(paneShown):LandscapePlayer.kt#weqrxu");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -1188909051,
            $changed,
            -1,
            "com.music.bitchord.ui.player.LandscapePlayerLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LandscapePlayer.kt:385)"
         );
      }

      switch (paneShown) {
         case Main:
            $composer.startReplaceGroup(-80293557);
            ComposerKt.sourceInformation($composer, "386@17925L358");
            Modifier var37 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), $gutter, 0.0F, 2, null
            );
            Alignment var39 = Alignment.Companion.getCenter();
            Composer var43 = $composer;
            byte var45 = 48;
            int $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               var43, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$iv = false;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var39, propagateMinConstraints$iv);
            Modifier var51 = var37;
            MeasurePolicy var53 = measurePolicy$iv;
            Composer var55 = var43;
            int var57 = 112 & var45 << 3;
            int $i$f$Layout = 0;
            ComposerKt.sourceInformationMarkerStart(var55, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var55, 0));
            CompositionLocalMap localMap$iv$iv = var55.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(var55, var51);
            Function0 var67 = ComposeUiNode.Companion.getConstructor();
            Composer var69 = var55;
            int var71 = 6 | 896 & var57 << 6;
            int $i$f$ReusableComposeNode = 0;
            ComposerKt.sourceInformationMarkerStart(var69, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var69.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var69.startReusableNode();
            if (var69.getInserting()) {
               var69.createNode(var67);
            } else {
               var69.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */(var69);
            int var77/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var53, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int var79 = 14 & var71 >> 6;
            Composer $composer$iv = var69;
            int var83/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int var85 = 6 | 112 & var45 >> 6;
            Composer var87 = $composer$iv;
            BoxScope $this$LandscapePlayerLayout_u24lambda_u240_u240_u240_u242_u240 = BoxScopeInstance.INSTANCE;
            int var91/* $VF was: $i$a$-Box-LandscapePlayerKt$LandscapePlayerLayout$1$1$1$3$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart(var87, 1344958924, "C392@18233L20:LandscapePlayer.kt#weqrxu");
            $controls.invoke(true, null, var87, 54);
            ComposerKt.sourceInformationMarkerEnd(var87);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            var69.endNode();
            ComposerKt.sourceInformationMarkerEnd(var69);
            ComposerKt.sourceInformationMarkerEnd(var55);
            ComposerKt.sourceInformationMarkerEnd(var43);
            $composer.endReplaceGroup();
            break;
         case Lyrics:
            $composer.startReplaceGroup(-80269186);
            ComposerKt.sourceInformation($composer, "399@18689L281");
            Modifier var36 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), NowPlayingScreenKt.getPLAYER_GUTTER(), 0.0F, 2, null
            );
            Composer var42 = $composer;
            byte var44 = 6;
            int $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               var42, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            boolean propagateMinConstraints$iv = false;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
            Modifier var50 = var36;
            MeasurePolicy var52 = measurePolicy$iv;
            Composer var54 = var42;
            int var56 = 112 & var44 << 3;
            int $i$f$Layout = 0;
            ComposerKt.sourceInformationMarkerStart(var54, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var54, 0));
            CompositionLocalMap localMap$iv$iv = var54.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(var54, var50);
            Function0 var66 = ComposeUiNode.Companion.getConstructor();
            Composer var68 = var54;
            int var70 = 6 | 896 & var56 << 6;
            int $i$f$ReusableComposeNode = 0;
            ComposerKt.sourceInformationMarkerStart(var68, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var68.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var68.startReusableNode();
            if (var68.getInserting()) {
               var68.createNode(var66);
            } else {
               var68.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */(var68);
            int var76/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var52, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int var78 = 14 & var70 >> 6;
            Composer $composer$iv = var68;
            int var82/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int var84 = 6 | 112 & var44 >> 6;
            Composer var86 = $composer$iv;
            BoxScope $this$LandscapePlayerLayout_u24lambda_u240_u240_u240_u242_u241 = BoxScopeInstance.INSTANCE;
            int var90/* $VF was: $i$a$-Box-LandscapePlayerKt$LandscapePlayerLayout$1$1$1$3$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart(var86, -994707257, "C404@18924L16:LandscapePlayer.kt#weqrxu");
            $lyricsPane.invoke(true, var86, 6);
            ComposerKt.sourceInformationMarkerEnd(var86);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            var68.endNode();
            ComposerKt.sourceInformationMarkerEnd(var68);
            ComposerKt.sourceInformationMarkerEnd(var54);
            ComposerKt.sourceInformationMarkerEnd(var42);
            $composer.endReplaceGroup();
            break;
         case Queue: {
            $composer.startReplaceGroup(-80258631);
            ComposerKt.sourceInformation($composer, "406@19019L276");
            Modifier modifier$iv = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), NowPlayingScreenKt.getPLAYER_GUTTER(), 0.0F, 2, null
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
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
            Composer $composer$iv = $composer$iv$iv$iv;
            int var31/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedx = 6 | 112 & $changed$iv >> 6;
            Composer $composerx = $composer$iv;
            BoxScope $this$LandscapePlayerLayout_u24lambda_u240_u240_u240_u242_u242 = BoxScopeInstance.INSTANCE;
            int var35/* $VF was: $i$a$-Box-LandscapePlayerKt$LandscapePlayerLayout$1$1$1$3$3 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerx, 1994812141, "C411@19254L11:LandscapePlayer.kt#weqrxu");
            $queuePane.invoke($composerx, 0);
            ComposerKt.sourceInformationMarkerEnd($composerx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer$iv$iv$iv.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer.endReplaceGroup();
            break;
         }
         default:
            $composer.startReplaceGroup(-80294565);
            $composer.endReplaceGroup();
            throw new NoWhenBranchMatchedException();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1119065792, startOffset = 22131, endOffset = 22275)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LandscapePlayerLayout$lambda$0$0$1$1$0$0(
      Function2 $queuePane, Function3 $lyricsPane, PlayerPane sidePane, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter(sidePane, "sidePane");
      ComposerKt.sourceInformation($composer, "CN(sidePane):LandscapePlayer.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(sidePane.ordinal()) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1119065792,
               $dirty,
               -1,
               "com.music.bitchord.ui.player.LandscapePlayerLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LandscapePlayer.kt:468)"
            );
         }

         if (sidePane == PlayerPane.Queue) {
            $composer.startReplaceGroup(-1680399541);
            ComposerKt.sourceInformation($composer, "468@22211L11");
            $queuePane.invoke($composer, 0);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-1680398991);
            ComposerKt.sourceInformation($composer, "468@22228L17");
            $lyricsPane.invoke(false, $composer, 6);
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

   @FunctionKeyMeta(key = 1348343844, startOffset = 21423, endOffset = 22323)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LandscapePlayerLayout$lambda$0$0$1$1(
      LandscapePlayerColumns $columns,
      PlayerPane $pane,
      Function2 $queuePane,
      Function3 $lyricsPane,
      AnimatedVisibilityScope $this$AnimatedVisibility,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
      ComposerKt.sourceInformation($composer, "C455@21449L852:LandscapePlayer.kt#weqrxu");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            1348343844,
            $changed,
            -1,
            "com.music.bitchord.ui.player.LandscapePlayerLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LandscapePlayer.kt:455)"
         );
      }

      Modifier modifier$iv = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
         SizeKt.fillMaxHeight$default(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, $columns.getSideColumnWidth_D9Ej5fM/* $VF was: getSideColumnWidth-D9Ej5fM */()),
            0.0F,
            1,
            null
         ),
         $columns.getGap_D9Ej5fM/* $VF was: getGap-D9Ej5fM */(),
         0.0F,
         0.0F,
         0.0F,
         14,
         null
      );
      Composer $composer$iv = $composer;
      byte $changed$iv = 0;
      int $i$f$Box = 0;
      ComposerKt.sourceInformationMarkerStart(
         $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
      boolean propagateMinConstraints$iv = false;
      MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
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
      int var30/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
      ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      int $changedx = 6 | 112 & $changed$iv >> 6;
      Composer $composerx = $composer$ivx;
      BoxScope $this$LandscapePlayerLayout_u24lambda_u240_u240_u241_u241_u240 = BoxScopeInstance.INSTANCE;
      int var34/* $VF was: $i$a$-Box-LandscapePlayerKt$LandscapePlayerLayout$1$1$2$2$1 */ = 0;
      ComposerKt.sourceInformationMarkerStart($composerx, -734476739, "C467@22131L144,463@21895L380:LandscapePlayer.kt#weqrxu");
      CrossfadeKt.Crossfade(
         $pane,
         null,
         AnimationSpecKt.tween$default(220, 0, null, 6, null),
         "landscapeSidePane",
         ComposableLambdaKt.rememberComposableLambda(-1119065792, true, LandscapePlayerKt::LandscapePlayerLayout$lambda$0$0$1$1$0$0, $composerx, 54),
         $composerx,
         28032,
         2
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

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -39856572, startOffset = 15225, endOffset = 24399)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LandscapePlayerLayout$lambda$0$0(
      Function0 $onDismiss,
      Function0 $onToggleFullScreen,
      PlayerPane $pane,
      Function2 $actions,
      Function4 $artwork,
      Function4 $controls,
      Function3 $lyricsPane,
      Function2 $queuePane,
      boolean $fullScreen,
      BoxWithConstraintsScope $this$BoxWithConstraints,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C510@24000L389:LandscapePlayer.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -39856572, $dirty, -1, "com.music.bitchord.ui.player.LandscapePlayerLayout.<anonymous>.<anonymous> (LandscapePlayer.kt:330)"
            );
         }

         boolean compact = Dp.compareTo_0680j_4/* $VF was: compareTo-0680j_4 */(
               $this$BoxWithConstraints.getMaxHeight_D9Ej5fM/* $VF was: getMaxHeight-D9Ej5fM */(), LANDSCAPE_COMPACT_HEIGHT
            )
            < 0;
         float gutter = compact ? LANDSCAPE_GUTTER_COMPACT : NowPlayingScreenKt.getPLAYER_GUTTER();
         if (compact) {
            $composer.startReplaceGroup(-1955867851);
            ComposerKt.sourceInformation($composer, "334@15416L3945");
            Modifier var10000 = SizeKt.fillMaxSize$default(
               SizeKt.widthIn_VpY3zN4$default/* $VF was: widthIn-VpY3zN4$default */(Modifier.Companion, 0.0F, LANDSCAPE_PLAYER_MAX_WIDTH, 1, null),
               0.0F,
               1,
               null
            );
            int $this$dp$iv = 8;
            int $i$f$getDp = 0;
            Modifier var79 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var10000, 0.0F, LANDSCAPE_HANDLE_STRIP, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 5, null
            );
            Composer verticalAlignment$iv = $composer;
            byte $composer$iv = 6;
            int $i$f$Row = 0;
            ComposerKt.sourceInformationMarkerStart(
               verticalAlignment$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            androidx.compose.ui.Alignment.Vertical verticalAlignment$ivx = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(
               horizontalArrangement$iv, verticalAlignment$ivx, verticalAlignment$iv, 14 & $composer$iv >> 3 | 112 & $composer$iv >> 3
            );
            Modifier measurePolicy$ivx = var79;
            MeasurePolicy modifier$iv$iv = measurePolicy$iv;
            Composer measurePolicy$iv$iv = verticalAlignment$iv;
            int $composer$iv$iv = 112 & $composer$iv << 3;
            int $i$f$Layout = 0;
            ComposerKt.sourceInformationMarkerStart(
               measurePolicy$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(measurePolicy$iv$iv, 0));
            CompositionLocalMap localMap$iv$iv = measurePolicy$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(measurePolicy$iv$iv, measurePolicy$ivx);
            Function0 materialized$iv$ivx = ComposeUiNode.Companion.getConstructor();
            Composer factory$iv$iv$iv = measurePolicy$iv$iv;
            int $composer$iv$iv$iv = 6 | 896 & $composer$iv$iv << 6;
            int $i$f$ReusableComposeNode = 0;
            ComposerKt.sourceInformationMarkerStart(
               factory$iv$iv$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
            );
            if (!(factory$iv$iv$iv.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            factory$iv$iv$iv.startReusableNode();
            if (factory$iv$iv$iv.getInserting()) {
               factory$iv$iv$iv.createNode(materialized$iv$ivx);
            } else {
               factory$iv$iv$iv.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */(factory$iv$iv$iv);
            int var35/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, modifier$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int var36 = 14 & $composer$iv$iv$iv >> 6;
            Composer $composer$ivx = factory$iv$iv$iv;
            int var38/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int var39 = 6 | 112 & $composer$iv >> 6;
            Composer $changedx = $composer$ivx;
            RowScope $this$LandscapePlayerLayout_u24lambda_u240_u240_u240 = RowScopeInstance.INSTANCE;
            int var42/* $VF was: $i$a$-Row-LandscapePlayerKt$LandscapePlayerLayout$1$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               $changedx, -1441016150, "C343@15769L1294,371@17187L369,384@17820L1523,369@17085L2258:LandscapePlayer.kt#weqrxu"
            );
            Modifier var43 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               SizeKt.fillMaxHeight$default(
                  RowScope.weight$default($this$LandscapePlayerLayout_u24lambda_u240_u240_u240, Modifier.Companion, 1.0F, false, 2, null), 0.0F, 1, null
               ),
               gutter,
               0.0F,
               2,
               null
            );
            Horizontal var44 = Alignment.Companion.getCenterHorizontally();
            Vertical toggle = Arrangement.INSTANCE.getTop();
            Modifier var46 = var43;
            Vertical $composer$ivxx = toggle;
            Horizontal $changed$iv = var44;
            Composer $i$f$Column = $changedx;
            int var50/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 432;
            int $i$f$Columnx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $i$f$Column, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
            );
            MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
               $composer$ivxx,
               $changed$iv,
               $i$f$Column,
               14 & var50/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ >> 3 | 112 & var50/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ >> 3
            );
            Modifier measurePolicy$iv$ivx = var46;
            MeasurePolicy $composer$iv$ivx = measurePolicy$ivxx;
            Composer $changed$iv$iv = $i$f$Column;
            int $i$f$Layoutx = 112 & var50/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ << 3;
            int $i$f$Layoutxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $changed$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($changed$iv$iv, 0));
            CompositionLocalMap localMap$iv$ivx = $changed$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier($changed$iv$iv, measurePolicy$iv$ivx);
            Function0 $composer$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
            Composer $changed$iv$iv$iv = $changed$iv$iv;
            int $i$f$ReusableComposeNodex = 6 | 896 & $i$f$Layoutx << 6;
            int $i$f$ReusableComposeNodexx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $changed$iv$iv$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
            );
            if (!($changed$iv$iv$iv.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            $changed$iv$iv$iv.startReusableNode();
            if ($changed$iv$iv$iv.getInserting()) {
               $changed$iv$iv$iv.createNode($composer$iv$iv$ivx);
            } else {
               $changed$iv$iv$iv.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */($changed$iv$iv$iv);
            int var66/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, $composer$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */(
               $this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
            int $composer$ivxxx = 14 & $i$f$ReusableComposeNodex >> 6;
            Composer $composer$ivxxxx = $changed$iv$iv$iv;
            int var69/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int $composerx = 6 | 112 & var50/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ >> 6;
            Composer $this$LandscapePlayerLayout_u24lambda_u240_u240_u241_u240 = $composer$ivxxxx;
            ColumnScope $this$LandscapePlayerLayout_u24lambda_u240_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
            int var73/* $VF was: $i$a$-Column-LandscapePlayerKt$LandscapePlayerLayout$1$1$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               $this$LandscapePlayerLayout_u24lambda_u240_u240_u241_u240,
               -614027580,
               "C362@16839L113,357@16587L365,365@16977L30,366@17032L9:LandscapePlayer.kt#weqrxu"
            );
            BoxWithConstraintsKt.BoxWithConstraints(
               SizeKt.fillMaxWidth$default(
                  ColumnScope.weight$default($this$LandscapePlayerLayout_u24lambda_u240_u240_u240_u240, Modifier.Companion, 1.0F, false, 2, null),
                  0.0F,
                  1,
                  null
               ),
               Alignment.Companion.getCenter(),
               false,
               ComposableLambdaKt.rememberComposableLambda(
                  397062735, true, LandscapePlayerKt::LandscapePlayerLayout$lambda$0$0$0$0$0, $this$LandscapePlayerLayout_u24lambda_u240_u240_u241_u240, 54
               ),
               $this$LandscapePlayerLayout_u24lambda_u240_u240_u241_u240,
               3120,
               4
            );
            var10000 = Modifier.Companion;
            int $this$dp$ivx = 12;
            int $i$f$getDpx = 0;
            SpacerKt.Spacer(
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)),
               $this$LandscapePlayerLayout_u24lambda_u240_u240_u241_u240,
               6
            );
            $actions.invoke($this$LandscapePlayerLayout_u24lambda_u240_u240_u241_u240, 0);
            ComposerKt.sourceInformationMarkerEnd($this$LandscapePlayerLayout_u24lambda_u240_u240_u241_u240);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
            $changed$iv$iv$iv.endNode();
            ComposerKt.sourceInformationMarkerEnd($changed$iv$iv$iv);
            ComposerKt.sourceInformationMarkerEnd($changed$iv$iv);
            ComposerKt.sourceInformationMarkerEnd($i$f$Column);
            Alignment var167 = Alignment.Companion.getCenter();
            Modifier var170 = SizeKt.fillMaxHeight$default(
               RowScope.weight$default($this$LandscapePlayerLayout_u24lambda_u240_u240_u240, Modifier.Companion, 1.0F, false, 2, null), 0.0F, 1, null
            );
            PlayerPane var212 = $pane;
            Modifier var10001 = var170;
            ComposerKt.sourceInformationMarkerStart($changedx, 1061936436, "CC(remember):LandscapePlayer.kt#9igjgp");
            Composer var176 = $changedx;
            boolean invalid$iv = false;
            int $i$f$cache = 0;
            Object it$iv = var176.rememberedValue();
            var50/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var10002;
            if (it$iv == Composer.Companion.getEmpty()) {
               Modifier var76 = var170;
               PlayerPane var77 = $pane;
               $i$f$Columnx = 0;
               Function1 var78 = LandscapePlayerKt::LandscapePlayerLayout$lambda$0$0$0$1$0;
               var212 = var77;
               var10001 = var76;
               Object value$iv = var78;
               var176.updateRememberedValue(value$iv);
               var10002 = value$iv;
            } else {
               var10002 = it$iv;
            }

            Function1 var173 = (Function1)var10002;
            ComposerKt.sourceInformationMarkerEnd($changedx);
            AnimatedContentKt.AnimatedContent(
               var212,
               var10001,
               var173,
               var167,
               "landscapePane",
               null,
               ComposableLambdaKt.rememberComposableLambda(-1188909051, true, LandscapePlayerKt::LandscapePlayerLayout$lambda$0$0$0$2, $changedx, 54),
               $changedx,
               1600896,
               32
            );
            ComposerKt.sourceInformationMarkerEnd($changedx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivx);
            factory$iv$iv$iv.endNode();
            ComposerKt.sourceInformationMarkerEnd(factory$iv$iv$iv);
            ComposerKt.sourceInformationMarkerEnd(measurePolicy$iv$iv);
            ComposerKt.sourceInformationMarkerEnd(verticalAlignment$iv);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-1951947808);
            ComposerKt.sourceInformation($composer, "423@19757L2584");
            LandscapePlayerColumns columns = landscapePlayerColumns_YgX7TsA/* $VF was: landscapePlayerColumns-YgX7TsA */(
               $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */(),
               $this$BoxWithConstraints.getMaxHeight_D9Ej5fM/* $VF was: getMaxHeight-D9Ej5fM */()
            );
            float var93 = $this$BoxWithConstraints.getMaxHeight_D9Ej5fM/* $VF was: getMaxHeight-D9Ej5fM */();
            float other$iv = 0.032F;
            int var115/* $VF was: $i$f$times-u2uoSUM */ = 0;
            Dp var213 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var93 * other$iv));
            int $this$dp$iv = 20;
            int $i$f$getDp = 0;
            Dp var221 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
            int $this$dp$ivx = 32;
            int $i$f$getDpx = 0;
            float sleeveGap = RangesKt.coerceIn(
                  var213, var221, Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx))
               )
               .unbox_impl/* $VF was: unbox-impl */();
            Modifier var96 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
            other$iv = LANDSCAPE_VERTICAL_PADDING;
            float var116 = LANDSCAPE_VERTICAL_PADDING;
            float var119 = columns.getSidePadding_D9Ej5fM/* $VF was: getSidePadding-D9Ej5fM */();
            float var122 = columns.getSidePadding_D9Ej5fM/* $VF was: getSidePadding-D9Ej5fM */();
            Modifier var97 = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(var96, var119, other$iv, var122, var116);
            androidx.compose.foundation.layout.Arrangement.Horizontal var112 = Arrangement.INSTANCE.getCenter();
            androidx.compose.ui.Alignment.Vertical var117 = Alignment.Companion.getCenterVertically();
            Composer var120 = $composer;
            short var123 = 432;
            int $i$f$Row = 0;
            ComposerKt.sourceInformationMarkerStart(
               var120, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var112, var117, var120, 14 & var123 >> 3 | 112 & var123 >> 3);
            Modifier var129 = var97;
            MeasurePolicy var131 = measurePolicy$iv;
            Composer var133 = var120;
            int var135 = 112 & var123 << 3;
            int $i$f$Layout = 0;
            ComposerKt.sourceInformationMarkerStart(var133, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var133, 0));
            CompositionLocalMap localMap$iv$iv = var133.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(var133, var129);
            Function0 var145 = ComposeUiNode.Companion.getConstructor();
            Composer var147 = var133;
            int var149 = 6 | 896 & var135 << 6;
            int $i$f$ReusableComposeNode = 0;
            ComposerKt.sourceInformationMarkerStart(var147, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var147.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var147.startReusableNode();
            if (var147.getInserting()) {
               var147.createNode(var145);
            } else {
               var147.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */(var147);
            int var155/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var131, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int var157 = 14 & var149 >> 6;
            Composer $composer$iv = var147;
            int var161/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int var163 = 6 | 112 & var123 >> 6;
            Composer var165 = $composer$iv;
            RowScope $this$LandscapePlayerLayout_u24lambda_u240_u240_u241 = RowScopeInstance.INSTANCE;
            int var171/* $VF was: $i$a$-Row-LandscapePlayerKt$LandscapePlayerLayout$1$1$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart(var165, 189989937, "C439@20653L503,454@21423L900,450@21178L1145:LandscapePlayer.kt#weqrxu");
            Modifier var174 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, columns.getArt_D9Ej5fM/* $VF was: getArt-D9Ej5fM */());
            Horizontal var177 = Alignment.Companion.getCenterHorizontally();
            Composer var180 = var165;
            short var182 = 384;
            int $i$f$Column = 0;
            ComposerKt.sourceInformationMarkerStart(
               var180, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
            );
            Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, var177, var180, 14 & var182 >> 3 | 112 & var182 >> 3);
            Modifier var190 = var174;
            MeasurePolicy var191 = measurePolicy$ivx;
            Composer var192 = var180;
            int var193 = 112 & var182 << 3;
            int $i$f$Layoutx = 0;
            ComposerKt.sourceInformationMarkerStart(var192, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var192, 0));
            CompositionLocalMap localMap$iv$ivx = var192.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier(var192, var190);
            Function0 var198 = ComposeUiNode.Companion.getConstructor();
            Composer var199 = var192;
            int var200 = 6 | 896 & var193 << 6;
            int $i$f$ReusableComposeNodex = 0;
            ComposerKt.sourceInformationMarkerStart(var199, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var199.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var199.startReusableNode();
            if (var199.getInserting()) {
               var199.createNode(var198);
            } else {
               var199.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */(var199);
            int var203/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, var191, ComposeUiNode.Companion.getSetMeasurePolicy());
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
            int var204 = 14 & var200 >> 6;
            Composer $composer$ivx = var199;
            int var206/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int var207 = 6 | 112 & var182 >> 6;
            Composer var208 = $composer$ivx;
            ColumnScope $this$LandscapePlayerLayout_u24lambda_u240_u240_u241_u240 = ColumnScopeInstance.INSTANCE;
            int var210/* $VF was: $i$a$-Column-LandscapePlayerKt$LandscapePlayerLayout$1$1$2$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart(var208, 583769540, "C443@20849L41,446@21047L34,447@21106L28:LandscapePlayer.kt#weqrxu");
            $artwork.invoke(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(Modifier.Companion, columns.getArt_D9Ej5fM/* $VF was: getArt-D9Ej5fM */()), true, var208, 48
            );
            SpacerKt.Spacer(SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(Modifier.Companion, sleeveGap), var208, 0);
            $controls.invoke(false, Dp.box_impl/* $VF was: box-impl */(columns.getArt_D9Ej5fM/* $VF was: getArt-D9Ej5fM */()), var208, 6);
            ComposerKt.sourceInformationMarkerEnd(var208);
            ComposerKt.sourceInformationMarkerEnd($composer$ivx);
            var199.endNode();
            ComposerKt.sourceInformationMarkerEnd(var199);
            ComposerKt.sourceInformationMarkerEnd(var192);
            ComposerKt.sourceInformationMarkerEnd(var180);
            AnimatedVisibilityKt.AnimatedVisibility(
               $this$LandscapePlayerLayout_u24lambda_u240_u240_u241,
               $pane != PlayerPane.Main,
               null,
               EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(400, 0, null, 6, null), 0.0F, 2, null),
               EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(400, 0, null, 6, null), 0.0F, 2, null),
               null,
               ComposableLambdaKt.rememberComposableLambda(1348343844, true, LandscapePlayerKt::LandscapePlayerLayout$lambda$0$0$1$1, var165, 54),
               var165,
               1600512 | 14 & var163,
               18
            );
            ComposerKt.sourceInformationMarkerEnd(var165);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            var147.endNode();
            ComposerKt.sourceInformationMarkerEnd(var147);
            ComposerKt.sourceInformationMarkerEnd(var133);
            ComposerKt.sourceInformationMarkerEnd(var120);
            $composer.endReplaceGroup();
         }

         if ($onDismiss == null) {
            $composer.startReplaceGroup(-1949051572);
            $composer.endReplaceGroup();
            Object var214 = null;
         } else {
            $composer.startReplaceGroup(-1949051571);
            ComposerKt.sourceInformation($composer, "*478@22525L39,476@22413L386");
            Function0 dismiss = $onDismiss;
            int var98/* $VF was: $i$a$-let-LandscapePlayerKt$LandscapePlayerLayout$1$1$3 */ = 0;
            LandscapeChromeButton(
               BitChordIcons.INSTANCE.getClose(),
               StringResourcesKt.stringResource(String0_commonMainKt.getClose_player(Res.string.INSTANCE), $composer, 0),
               dismiss,
               OffsetKt.offset_VpY3zN4/* $VF was: offset-VpY3zN4 */(
                  $this$BoxWithConstraints.align(Modifier.Companion, Alignment.Companion.getTopStart()), LANDSCAPE_CHROME_SIDE, LANDSCAPE_CHROME_TOP
               ),
               false,
               null,
               $composer,
               0,
               48
            );
            $composer.endReplaceGroup();
         }

         Function0 raiseFullScreen = $onToggleFullScreen;
         if (raiseFullScreen != null) {
            $composer.startReplaceGroup(-1948455689);
            ComposerKt.sourceInformation($composer, "489@22985L839");
            Modifier var215 = $this$BoxWithConstraints.align(Modifier.Companion, Alignment.Companion.getTopEnd());
            float var85/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-this$0$iv */ = LANDSCAPE_CHROME_SIDE;
            int var99/* $VF was: $i$f$unaryMinus-D9Ej5fM */ = 0;
            Modifier var86 = OffsetKt.offset_VpY3zN4/* $VF was: offset-VpY3zN4 */(
               var215,
               Dp.constructor_impl/* $VF was: constructor-impl */(-var85/* $VF was: $v$c$androidx-compose-ui-unit-Dp$-this$0$iv */),
               LANDSCAPE_CHROME_TOP
            );
            var99/* $VF was: $i$f$unaryMinus-D9Ej5fM */ = 8;
            int $i$f$getDp = 0;
            androidx.compose.foundation.layout.Arrangement.Horizontal var101 = Arrangement.INSTANCE
               .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */(var99/* $VF was: $i$f$unaryMinus-D9Ej5fM */));
            Composer var118 = $composer;
            byte var121 = 48;
            int $i$f$Row = 0;
            ComposerKt.sourceInformationMarkerStart(
               var118, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var101, verticalAlignment$iv, var118, 14 & var121 >> 3 | 112 & var121 >> 3);
            Modifier var128 = var86;
            MeasurePolicy var130 = measurePolicy$iv;
            Composer var132 = var118;
            int var134 = 112 & var121 << 3;
            int $i$f$Layout = 0;
            ComposerKt.sourceInformationMarkerStart(var132, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var132, 0));
            CompositionLocalMap localMap$iv$iv = var132.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(var132, var128);
            Function0 var144 = ComposeUiNode.Companion.getConstructor();
            Composer var146 = var132;
            int var148 = 6 | 896 & var134 << 6;
            int $i$f$ReusableComposeNode = 0;
            ComposerKt.sourceInformationMarkerStart(var146, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var146.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var146.startReusableNode();
            if (var146.getInserting()) {
               var146.createNode(var144);
            } else {
               var146.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */(var146);
            int var154/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var130, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int var156 = 14 & var148 >> 6;
            Composer $composer$iv = var146;
            int var160/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int var162 = 6 | 112 & var121 >> 6;
            Composer var164 = $composer$iv;
            RowScope $this$LandscapePlayerLayout_u24lambda_u240_u240_u243 = RowScopeInstance.INSTANCE;
            int var169/* $VF was: $i$a$-Row-LandscapePlayerKt$LandscapePlayerLayout$1$1$4 */ = 0;
            ComposerKt.sourceInformationMarkerStart(var164, 889466233, "C:LandscapePlayer.kt#weqrxu");
            Function0 var172 = raiseFullScreen;
            var164.startReplaceGroup(889482569);
            ComposerKt.sourceInformation(var164, "*498@23510L150,496@23335L449");
            Function0 toggle = var172;
            int var178/* $VF was: $i$a$-let-LandscapePlayerKt$LandscapePlayerLayout$1$1$4$1 */ = 0;
            LandscapeChromeButton(
               $fullScreen ? BitChordIcons.INSTANCE.getMinimize() : BitChordIcons.INSTANCE.getMaximize(),
               StringResourcesKt.stringResource(
                  $fullScreen ? String0_commonMainKt.getExit_full_screen(Res.string.INSTANCE) : String0_commonMainKt.getFull_screen(Res.string.INSTANCE),
                  var164,
                  0
               ),
               toggle,
               null,
               $fullScreen,
               null,
               var164,
               0,
               40
            );
            var164.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(var164);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            var146.endNode();
            ComposerKt.sourceInformationMarkerEnd(var146);
            ComposerKt.sourceInformationMarkerEnd(var132);
            ComposerKt.sourceInformationMarkerEnd(var118);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-1947618658);
            $composer.endReplaceGroup();
         }

         Modifier var216 = $this$BoxWithConstraints.align(Modifier.Companion, Alignment.Companion.getTopCenter());
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         var216 = OffsetKt.offset_VpY3zN4$default/* $VF was: offset-VpY3zN4$default */(
            var216, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 1, null
         );
         $this$dp$iv = 38;
         $i$f$getDp = 0;
         var216 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var216, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         $this$dp$iv = 5;
         $i$f$getDp = 0;
         var216 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var216, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         $this$dp$iv = 2;
         $i$f$getDp = 0;
         float var222 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 3;
         $i$f$getDp = 0;
         var216 = ShadowKt.shadow_s4CzXII$default/* $VF was: shadow-s4CzXII$default */(
            var216,
            var222,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            ),
            false,
            0L,
            0L,
            24,
            null
         );
         $this$dp$iv = 3;
         $i$f$getDp = 0;
         BoxKt.Box(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  var216,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
                  )
               ),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.7F, 0.0F, 0.0F, 0.0F, 14, null
               ),
               null,
               2,
               null
            ),
            $composer,
            0
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit LandscapePlayerLayout$lambda$1(
      PlayerPane $pane,
      Function3 $background,
      Function4 $artwork,
      Function2 $actions,
      Function4 $controls,
      Function3 $lyricsPane,
      Function2 $queuePane,
      Function0 $onDismiss,
      Function0 $onToggleFullScreen,
      boolean $fullScreen,
      Modifier $modifier,
      int $$changed,
      int $$changed1,
      int $$default,
      Composer $composer,
      int $force
   ) {
      LandscapePlayerLayout(
         $pane,
         $background,
         $artwork,
         $actions,
         $controls,
         $lyricsPane,
         $queuePane,
         $onDismiss,
         $onToggleFullScreen,
         $fullScreen,
         $modifier,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit LandscapeChromeButton$lambda$5$0(State $squeeze$delegate, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setScaleX(LandscapeChromeButton$lambda$4($squeeze$delegate));
      $this$graphicsLayer.setScaleY(LandscapeChromeButton$lambda$4($squeeze$delegate));
      return Unit.INSTANCE;
   }

   private static final Unit LandscapeChromeButton$lambda$6$0(Haptics $haptics, Haptic $haptic, Function0 $onClick) {
      $haptics.play($haptic);
      $onClick.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit LandscapeChromeButton$lambda$7$0(String $contentDescription, SemanticsPropertyReceiver $this$semantics) {
      Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
      SemanticsPropertiesKt.setContentDescription($this$semantics, $contentDescription);
      return Unit.INSTANCE;
   }

   private static final boolean LandscapeChromeButton$lambda$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean LandscapeChromeButton$lambda$2(State<Boolean> $pressed$delegate) {
      State $this$getValue$iv = $pressed$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final float LandscapeChromeButton$lambda$3(State<Float> $lit$delegate) {
      State $this$getValue$iv = $lit$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final float LandscapeChromeButton$lambda$4(State<Float> $squeeze$delegate) {
      State $this$getValue$iv = $squeeze$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final Unit LandscapeChromeButton$lambda$9(
      ImageVector $icon,
      String $contentDescription,
      Function0 $onClick,
      Modifier $modifier,
      boolean $selected,
      Haptic $haptic,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      LandscapeChromeButton(
         $icon, $contentDescription, $onClick, $modifier, $selected, $haptic, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final Shape LandscapeArtwork__9UV06g$lambda$0$0() {
      return LandscapeArtShape;
   }

   private static final float LandscapeArtwork__9UV06g$lambda$1$0() {
      return 1.0F;
   }

   private static final MixBlend LandscapeArtwork__9UV06g$lambda$3$0(State $mixBlend) {
      return (MixBlend)$mixBlend.getValue();
   }

   private static final Unit LandscapeArtwork__9UV06g$lambda$7$0(
      MixPulse $glowPulse,
      long $glowColor,
      boolean $glowRounded,
      Function0 $sleeveShape,
      Function0 $shadowFraction,
      State $turntable$delegate,
      DrawScope $this$drawBehind
   ) {
      Intrinsics.checkNotNullParameter($this$drawBehind, "$this$drawBehind");
      float cover = $glowPulse.getCover();
      if (cover <= 0.0F) {
         return Unit.INSTANCE;
      }

      float alpha = cover * $glowPulse.alpha(1.0F, 0.66F) * 0.5F;
      if (alpha <= 0.0F) {
         return Unit.INSTANCE;
      }

      float radius = Size.getMinDimension_impl/* $VF was: getMinDimension-impl */($this$drawBehind.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */()) * 0.95F;
      Companion var10000 = Brush.Companion;
      Pair[] outline = new Pair[]{
         TuplesKt.to(0.42F, Color.box_impl/* $VF was: box-impl */(Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */())),
         TuplesKt.to(
            0.66F,
            Color.box_impl/* $VF was: box-impl */(Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */($glowColor, alpha, 0.0F, 0.0F, 0.0F, 14, null))
         ),
         TuplesKt.to(1.0F, Color.box_impl/* $VF was: box-impl */(Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */()))
      };
      Brush brush = Companion.radialGradient_P_Vx_Ks$default/* $VF was: radialGradient-P_Vx-Ks$default */(
         var10000, outline, $this$drawBehind.getCenter_F1C5BW0/* $VF was: getCenter-F1C5BW0 */(), radius, 0, 8, null
      );
      if ($glowRounded) {
         Outline outlinex = LandscapeArtwork__9UV06g$deckShape($sleeveShape, $shadowFraction, $turntable$delegate)
            .createOutline_Pq9zytI/* $VF was: createOutline-Pq9zytI */(
               $this$drawBehind.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */(), $this$drawBehind.getLayoutDirection(), $this$drawBehind
            );
         DrawScope $this$clipPath_u2dKD09W0M_u24default$iv = $this$drawBehind;
         Path path$iv = SkiaBackedPath_skikoKt.Path();
         Path $this$LandscapeArtwork__9UV06g_u24lambda_u247_u240_u240 = path$iv;
         int var16/* $VF was: $i$a$-apply-LandscapePlayerKt$LandscapeArtwork$4$1$1 */ = 0;
         OutlineKt.addOutline($this$LandscapeArtwork__9UV06g_u24lambda_u247_u240_u240, outlinex);
         path$iv = path$iv;
         int var31/* $VF was: $v$c$androidx-compose-ui-graphics-ClipOp$-clipOp$0$iv */ = ClipOp.Companion
            .getIntersect_rtfAjoo/* $VF was: getIntersect-rtfAjoo */();
         var16/* $VF was: $i$a$-apply-LandscapePlayerKt$LandscapeArtwork$4$1$1 */ = 0;
         DrawScope $this$withTransform$iv$iv = $this$clipPath_u2dKD09W0M_u24default$iv;
         int $i$f$withTransform = 0;
         DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$withTransform$iv$iv.getDrawContext();
         int var20/* $VF was: $i$a$-with-DrawScopeKt$withTransform$1$iv$iv */ = 0;
         long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
         $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();

         try {
            DrawTransform $this$clipPath_KD09W0M_u24lambda_u240$iv = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
            int var24/* $VF was: $i$a$-withTransform-DrawScopeKt$clipPath$1$iv */ = 0;
            $this$clipPath_KD09W0M_u24lambda_u240$iv.clipPath_mtrdD_E/* $VF was: clipPath-mtrdD-E */(
               path$iv, var31/* $VF was: $v$c$androidx-compose-ui-graphics-ClipOp$-clipOp$0$iv */
            );
            DrawScope $this$LandscapeArtwork__9UV06g_u24lambda_u247_u240_u241 = $this$withTransform$iv$iv;
            int var26/* $VF was: $i$a$-clipPath-KD09W0M$default-LandscapePlayerKt$LandscapeArtwork$4$1$2 */ = 0;
            DrawScope.drawRect_AsUm42w$default/* $VF was: drawRect-AsUm42w$default */(
               $this$LandscapeArtwork__9UV06g_u24lambda_u247_u240_u241, brush, 0L, 0L, 0.0F, null, null, 0, 126, null
            );
         } finally {
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize_uvyYCjk/* $VF was: setSize-uvyYCjk */(previousSize$iv$iv);
         }
      } else {
         DrawScope.drawRect_AsUm42w$default/* $VF was: drawRect-AsUm42w$default */($this$drawBehind, brush, 0L, 0L, 0.0F, null, null, 0, 126, null);
      }

      return Unit.INSTANCE;
   }

   private static final Unit LandscapeArtwork__9UV06g$lambda$8$0$0(
      boolean $casts, Function0 $shadowFraction, Function0 $sleeveShape, State $turntable$delegate, GraphicsLayerScope $this$graphicsLayer
   ) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      float var10001;
      if ($casts) {
         int $this$dp$iv = 14;
         int $i$f$getDp = 0;
         var10001 = $this$graphicsLayer.toPx_0680j_4/* $VF was: toPx-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv))
            * ((Number)$shadowFraction.invoke()).floatValue();
      } else {
         var10001 = 0.0F;
      }

      $this$graphicsLayer.setShadowElevation(var10001);
      $this$graphicsLayer.setShape(LandscapeArtwork__9UV06g$deckShape($sleeveShape, $shadowFraction, $turntable$delegate));
      $this$graphicsLayer.setClip($casts);
      return Unit.INSTANCE;
   }

   private static final Unit LandscapeArtwork__9UV06g$lambda$8$1$0(
      Animatable $deckTurn, Function0 $sleeveShape, Function0 $shadowFraction, State $turntable$delegate, GraphicsLayerScope $this$graphicsLayer
   ) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setShape(LandscapeArtwork__9UV06g$deckShape($sleeveShape, $shadowFraction, $turntable$delegate));
      $this$graphicsLayer.setClip(true);
      $this$graphicsLayer.setRotationZ(
         LandscapeArtwork__9UV06g$onDeck($shadowFraction, $turntable$delegate) ? ((Number)$deckTurn.getValue()).floatValue() : 0.0F
      );
      return Unit.INSTANCE;
   }

   private static final Unit LandscapeArtwork__9UV06g$lambda$8$2$0$0(boolean $artLoaded, boolean $canvasRendered, ContentDrawScope $this$drawWithContent) {
      Intrinsics.checkNotNullParameter($this$drawWithContent, "$this$drawWithContent");
      if ($artLoaded || !$canvasRendered) {
         $this$drawWithContent.drawContent();
      }

      return Unit.INSTANCE;
   }

   private static final boolean LandscapeArtwork__9UV06g$lambda$2(State<Boolean> $reduceAnimation$delegate) {
      State $this$getValue$iv = $reduceAnimation$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean LandscapeArtwork__9UV06g$lambda$4(State<Boolean> $turntable$delegate) {
      State $this$getValue$iv = $turntable$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean LandscapeArtwork__9UV06g$onDeck(Function0<Float> $shadowFraction, State<Boolean> turntable$delegate) {
      return LandscapeArtwork__9UV06g$lambda$4(turntable$delegate) && ((Number)$shadowFraction.invoke()).floatValue() > 0.99F;
   }

   private static final Shape LandscapeArtwork__9UV06g$deckShape(
      Function0<? extends Shape> $sleeveShape, Function0<Float> $shadowFraction, State<Boolean> turntable$delegate
   ) {
      return LandscapeArtwork__9UV06g$onDeck($shadowFraction, turntable$delegate) ? RoundedCornerShapeKt.getCircleShape() : (Shape)$sleeveShape.invoke();
   }

   private static final Unit LandscapeArtwork__9UV06g$lambda$9(
      ImageRequest $artRequest,
      boolean $artLoaded,
      Function1 $onArtState,
      CanvasArtwork $canvas,
      boolean $canvasRendered,
      boolean $isPlaying,
      Function1 $onCanvasRenderedChange,
      Modifier $modifier,
      boolean $pausedForTransition,
      Function0 $sleeveShape,
      Function0 $shadowFraction,
      long $glowColor,
      boolean $glowRounded,
      Function3 $overlay,
      int $$changed,
      int $$changed1,
      int $$default,
      Composer $composer,
      int $force
   ) {
      LandscapeArtwork__9UV06g/* $VF was: LandscapeArtwork--9UV06g */(
         $artRequest,
         $artLoaded,
         $onArtState,
         $canvas,
         $canvasRendered,
         $isPlaying,
         $onCanvasRenderedChange,
         $modifier,
         $pausedForTransition,
         $sleeveShape,
         $shadowFraction,
         $glowColor,
         $glowRounded,
         $overlay,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit LandscapeMainPane_PEvISxI$lambda$1(
      boolean $compact,
      String $caption,
      Function0 $onOpenCaption,
      Function2 $credits,
      Function2 $lyricStrip,
      Function2 $scrubber,
      Function2 $transport,
      Function2 $volume,
      Dp $paneWidth,
      Modifier $modifier,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      LandscapeMainPane_PEvISxI/* $VF was: LandscapeMainPane-PEvISxI */(
         $compact,
         $caption,
         $onOpenCaption,
         $credits,
         $lyricStrip,
         $scrubber,
         $transport,
         $volume,
         $paneWidth,
         $modifier,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit LandscapeCredits_Wu8B24Y$lambda$0$0$3$0(MutableState $titleOverflowing$delegate, boolean it) {
      LandscapeCredits_Wu8B24Y$lambda$0$0$2($titleOverflowing$delegate, it);
      return Unit.INSTANCE;
   }

   private static final boolean LandscapeCredits_Wu8B24Y$lambda$0$0$1(MutableState<Boolean> $titleOverflowing$delegate) {
      State $this$getValue$iv = $titleOverflowing$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void LandscapeCredits_Wu8B24Y$lambda$0$0$2(MutableState<Boolean> $titleOverflowing$delegate, boolean var1) {
      MutableState $this$setValue$iv = $titleOverflowing$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit LandscapeCredits_Wu8B24Y$lambda$0$1$0$0(Function1 $onMenuBounds, LayoutCoordinates coordinates) {
      Intrinsics.checkNotNullParameter(coordinates, "coordinates");
      if ($onMenuBounds != null) {
         $onMenuBounds.invoke(LayoutCoordinatesKt.boundsInRoot(coordinates));
      }

      return Unit.INSTANCE;
   }

   private static final Unit LandscapeCredits_Wu8B24Y$lambda$1(
      Song $song,
      boolean $signedIn,
      LikeStatus $likeStatus,
      boolean $showRevertCue,
      Function0 $onToggleLike,
      Function0 $onOpenMenu,
      Function1 $onOpenAlbum,
      Function2 $onOpenArtist,
      float $discSize,
      Function1 $onMenuBounds,
      Modifier $modifier,
      int $$changed,
      int $$changed1,
      int $$default,
      Composer $composer,
      int $force
   ) {
      LandscapeCredits_Wu8B24Y/* $VF was: LandscapeCredits-Wu8B24Y */(
         $song,
         $signedIn,
         $likeStatus,
         $showRevertCue,
         $onToggleLike,
         $onOpenMenu,
         $onOpenAlbum,
         $onOpenArtist,
         $discSize,
         $onMenuBounds,
         $modifier,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit LandscapeTransportRow$lambda$1(
      boolean $isPlaying,
      boolean $isLoading,
      boolean $previousEnabled,
      boolean $nextEnabled,
      boolean $shuffleEnabled,
      int $repeatMode,
      Function0 $onToggleShuffle,
      Function0 $onCycleRepeat,
      Function0 $onPrevious,
      Function0 $onPlayPause,
      Function0 $onNext,
      int $$changed,
      int $$changed1,
      Composer $composer,
      int $force
   ) {
      LandscapeTransportRow(
         $isPlaying,
         $isLoading,
         $previousEnabled,
         $nextEnabled,
         $shuffleEnabled,
         $repeatMode,
         $onToggleShuffle,
         $onCycleRepeat,
         $onPrevious,
         $onPlayPause,
         $onNext,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit TransportButton_xfWV6H8$lambda$5$0(State $squeeze$delegate, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setScaleX(TransportButton_xfWV6H8$lambda$4($squeeze$delegate));
      $this$graphicsLayer.setScaleY(TransportButton_xfWV6H8$lambda$4($squeeze$delegate));
      return Unit.INSTANCE;
   }

   private static final Unit TransportButton_xfWV6H8$lambda$6$0(Haptics $haptics, Haptic $haptic, Function0 $onClick) {
      $haptics.play($haptic);
      $onClick.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit TransportButton_xfWV6H8$lambda$7$0(String $contentDescription, SemanticsPropertyReceiver $this$semantics) {
      Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
      SemanticsPropertiesKt.setContentDescription($this$semantics, $contentDescription);
      return Unit.INSTANCE;
   }

   private static final boolean TransportButton_xfWV6H8$lambda$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean TransportButton_xfWV6H8$lambda$2(State<Boolean> $pressed$delegate) {
      State $this$getValue$iv = $pressed$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final float TransportButton_xfWV6H8$lambda$3(State<Float> $lit$delegate) {
      State $this$getValue$iv = $lit$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final float TransportButton_xfWV6H8$lambda$4(State<Float> $squeeze$delegate) {
      State $this$getValue$iv = $squeeze$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final Unit TransportButton_xfWV6H8$lambda$9(
      ImageVector $icon,
      String $contentDescription,
      Function0 $onClick,
      float $size,
      float $glyphSize,
      Boolean $selected,
      boolean $enabled,
      Haptic $haptic,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      TransportButton_xfWV6H8/* $VF was: TransportButton-xfWV6H8 */(
         $icon,
         $contentDescription,
         $onClick,
         $size,
         $glyphSize,
         $selected,
         $enabled,
         $haptic,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1146546516, startOffset = 54626, endOffset = 54902)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit LandscapeLyricsPane_uYRUAWA$lambda$0$0$0(
      Function3 $panel, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C1218@54652L228:LandscapePlayer.kt#weqrxu");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1146546516, $dirty, -1, "com.music.bitchord.ui.player.LandscapeLyricsPane.<anonymous>.<anonymous>.<anonymous> (LandscapePlayer.kt:1218)"
            );
         }

         Modifier modifier$iv = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null),
            ComparisonsKt.minOf(
                  Dp.box_impl/* $VF was: box-impl */(PlayerLyricsKt.getAPPLE_LYRIC_WINDOW()),
                  Dp.box_impl/* $VF was: box-impl */($this$BoxWithConstraints.getMaxHeight_D9Ej5fM/* $VF was: getMaxHeight-D9Ej5fM */())
               )
               .unbox_impl/* $VF was: unbox-impl */()
         );
         Composer $composer$iv = $composer;
         byte $changed$iv = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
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
         int var25/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var28/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$LandscapeLyricsPane_uYRUAWA_u24lambda_u240_u240_u240_u240 = BoxScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Box-LandscapePlayerKt$LandscapeLyricsPane$1$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 694616916, "C1222@54849L29:LandscapePlayer.kt#weqrxu");
         $panel.invoke(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), $composerx, 6);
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

   private static final Unit LandscapeLyricsPane_uYRUAWA$lambda$1(
      boolean $hasLyrics,
      String $placeholder,
      String $status,
      Function0 $onStatusClick,
      boolean $picking,
      Function2 $pickBar,
      Function2 $romanizationToggle,
      Function2 $translationToggle,
      float $bottomInset,
      boolean $showBar,
      boolean $showToggles,
      boolean $showStatus,
      Alignment $placeholderAlign,
      boolean $windowed,
      Modifier $modifier,
      Function3 $panel,
      int $$changed,
      int $$changed1,
      int $$default,
      Composer $composer,
      int $force
   ) {
      LandscapeLyricsPane_uYRUAWA/* $VF was: LandscapeLyricsPane-uYRUAWA */(
         $hasLyrics,
         $placeholder,
         $status,
         $onStatusClick,
         $picking,
         $pickBar,
         $romanizationToggle,
         $translationToggle,
         $bottomInset,
         $showBar,
         $showToggles,
         $showStatus,
         $placeholderAlign,
         $windowed,
         $modifier,
         $panel,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         $$default
      );
      return Unit.INSTANCE;
   }

   static {
      int $this$dp$iv = 1100;
      int $i$f$getDp = 0;
      LANDSCAPE_PLAYER_MAX_WIDTH = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 440;
      $i$f$getDp = 0;
      LANDSCAPE_COMPACT_HEIGHT = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 20;
      $i$f$getDp = 0;
      LANDSCAPE_GUTTER_COMPACT = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 10;
      $i$f$getDp = 0;
      LANDSCAPE_ART_CORNER = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      LandscapeArtShape = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(LANDSCAPE_ART_CORNER);
      $this$dp$iv = 24;
      $i$f$getDp = 0;
      LANDSCAPE_HANDLE_STRIP = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 240;
      $i$f$getDp = 0;
      LANDSCAPE_LYRICS_BOTTOM_LIFT = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 330;
      $i$f$getDp = 0;
      LANDSCAPE_ART_CONTROLS_RESERVE = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 790;
      $i$f$getDp = 0;
      LANDSCAPE_ART_MAX = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 200;
      $i$f$getDp = 0;
      LANDSCAPE_ART_MIN = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 82;
      $i$f$getDp = 0;
      LANDSCAPE_GAP_MIN = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 240;
      $i$f$getDp = 0;
      LANDSCAPE_GAP_MAX = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 24;
      $i$f$getDp = 0;
      LANDSCAPE_SIDE_MIN = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 144;
      $i$f$getDp = 0;
      LANDSCAPE_SIDE_MAX = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 64;
      $i$f$getDp = 0;
      LANDSCAPE_VERTICAL_PADDING = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 32;
      $i$f$getDp = 0;
      LANDSCAPE_CHROME_DISC = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 18;
      $i$f$getDp = 0;
      LANDSCAPE_CHROME_GLYPH = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 16;
      $i$f$getDp = 0;
      LANDSCAPE_CHROME_TOP = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 20;
      $i$f$getDp = 0;
      LANDSCAPE_CHROME_SIDE = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 390;
      $i$f$getDp = 0;
      LANDSCAPE_TRANSPORT_WIDTH = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 80;
      $i$f$getDp = 0;
      LANDSCAPE_TRANSPORT_HEIGHT = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 14;
      $i$f$getDp = 0;
      LANDSCAPE_SCRUBBER_GAP = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 88;
      $i$f$getDp = 0;
      LANDSCAPE_CREDITS_DISC_RESERVE = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 12;
      $i$f$getDp = 0;
      LANDSCAPE_TRANSPORT_GAP = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 14;
      $i$f$getDp = 0;
      LANDSCAPE_VOLUME_GAP = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 42;
      $i$f$getDp = 0;
      LANDSCAPE_TOGGLE_TARGET = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 66;
      $i$f$getDp = 0;
      LANDSCAPE_SKIP_TARGET = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 80;
      $i$f$getDp = 0;
      LANDSCAPE_PLAY_TARGET = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 21;
      $i$f$getDp = 0;
      LANDSCAPE_TOGGLE_GLYPH = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 36;
      $i$f$getDp = 0;
      LANDSCAPE_SKIP_GLYPH = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $this$dp$iv = 46;
      $i$f$getDp = 0;
      LANDSCAPE_PLAY_GLYPH = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
   }
}
