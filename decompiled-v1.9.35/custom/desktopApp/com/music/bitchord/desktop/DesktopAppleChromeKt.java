package com.music.bitchord.desktop;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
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
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.Arrangement.Vertical;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons.AutoMirrored.Rounded;
import androidx.compose.material.icons.automirrored.rounded.VolumeDownKt;
import androidx.compose.material.icons.automirrored.rounded.VolumeOffKt;
import androidx.compose.material.icons.automirrored.rounded.VolumeUpKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SkikoMenu_skikoKt;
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
import androidx.compose.ui.draw.BlurKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import bitchord.desktopapp.generated.resources.Drawable0_mainKt;
import bitchord.desktopapp.generated.resources.Res;
import com.music.bitchord.data.model.ShelfItem;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.data.settings.MixBlend;
import com.music.bitchord.ui.components.AppleScrollbar_jvmKt;
import com.music.bitchord.ui.icons.BitChordIcons;
import com.music.bitchord.ui.player.MixPulse;
import com.music.bitchord.ui.player.ThinSliderKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.compose.resources.ImageResourcesKt;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0090\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u001aï\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\u0006\u0010\u0019\u001a\u00020\u00052\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0001¢\u0006\u0002\u0010\u001b\u001a#\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00052\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0003¢\u0006\u0002\u0010\u001d\u001a\u0081\u0001\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0 2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0003¢\u0006\u0002\u0010!\u001a3\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u00052\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0003¢\u0006\u0002\u0010(\u001aÉ\u0002\u0010)\u001a\u00020\u00012\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u0002002\u0006\u00105\u001a\u00020\u00052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u00052\u000e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00122\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000f2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u00010\u000f2\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\b\u0010E\u001a\u0004\u0018\u00010F2\u0006\u0010G\u001a\u00020\u00052\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0001¢\u0006\u0002\u0010I\u001aB\u0010J\u001a\u00020\u00012\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\b\b\u0002\u0010K\u001a\u00020\u00052\b\b\u0002\u0010L\u001a\u00020M2\u0011\u0010N\u001a\r\u0012\u0004\u0012\u00020\u00010\u0012¢\u0006\u0002\bOH\u0003¢\u0006\u0002\u0010P\u001aB\u0010Q\u001a\u00020\u00012\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\b\b\u0002\u0010K\u001a\u00020\u00052\b\b\u0002\u0010L\u001a\u00020M2\u0011\u0010N\u001a\r\u0012\u0004\u0012\u00020\u00010\u0012¢\u0006\u0002\bOH\u0003¢\u0006\u0002\u0010P\u001aq\u0010R\u001a\u00020\u00012\b\u0010*\u001a\u0004\u0018\u00010+2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u00122\u0006\u0010S\u001a\u00020T2\u0006\u00103\u001a\u0002022\u0006\u00101\u001a\u0002022\u0006\u0010U\u001a\u00020\u00052\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\b\b\u0002\u0010L\u001a\u00020MH\u0003¢\u0006\u0002\u0010V¨\u0006W²\u0006\u0016\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0 X\u008a\u0084\u0002²\u0006\n\u0010X\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\u0016\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020Z0 X\u008a\u0084\u0002²\u0006\n\u0010[\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010\\\u001a\u000200X\u008a\u0084\u0002²\u0006\n\u0010]\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010^\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010_\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010`\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010a\u001a\u000200X\u008a\u0084\u0002²\u0006\n\u0010b\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\f\u0010c\u001a\u0004\u0018\u000100X\u008a\u008e\u0002²\u0006\n\u0010d\u001a\u000200X\u008a\u0084\u0002²\u0006\n\u0010e\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010f\u001a\u000200X\u008a\u0084\u0002²\u0006\f\u0010g\u001a\u0004\u0018\u00010\fX\u008a\u008e\u0002²\u0006\f\u0010h\u001a\u0004\u0018\u00010\fX\u008a\u008e\u0002",
   d2 = {
         "DesktopAppleSidebar",
         "",
         "destination",
         "Lcom/music/bitchord/desktop/DesktopDestination;",
         "settingsOpen",
         "",
         "accountPlaylists",
         "",
         "Lcom/music/bitchord/data/model/ShelfItem;",
         "localPlaylists",
         "Lcom/music/bitchord/desktop/DesktopPlaylist;",
         "openedCollectionId",
         "",
         "libraryShelf",
         "onDestinationSelected",
         "Lkotlin/Function1;",
         "onOpenLibraryShelf",
         "onOpenAllPlaylists",
         "Lkotlin/Function0;",
         "onOpenAccountPlaylist",
         "onOpenLocalPlaylist",
         "onOpenSettings",
         "signedIn",
         "accountAvatar",
         "onOpenAccounts",
         "canGoBack",
         "onBack",
         "(Lcom/music/bitchord/desktop/DesktopDestination;ZLjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V",
         "DesktopSidebarBackButton",
         "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "DesktopAppleSidebarRail",
         "hidden",
         "",
         "(Lcom/music/bitchord/desktop/DesktopDestination;ZZLjava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "DesktopSidebarRailItem",
         "icon",
         "Landroidx/compose/ui/graphics/vector/ImageVector;",
         "label",
         "selected",
         "onClick",
         "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "DesktopAppleFloatingPlayer",
         "song",
         "Lcom/music/bitchord/data/model/Song;",
         "isPlaying",
         "isLoading",
         "previousEnabled",
         "progress",
         "",
         "positionMs",
         "",
         "durationMs",
         "volume",
         "shuffle",
         "repeatMode",
         "Lcom/music/bitchord/desktop/DesktopRepeatMode;",
         "liked",
         "onToggleLike",
         "onPlayPause",
         "onPrevious",
         "onNext",
         "onShuffleChange",
         "onRepeatModeChange",
         "onSeek",
         "onOpenNowPlaying",
         "onOpenLyrics",
         "onOpenQueue",
         "onVolumeChange",
         "onOpenAudioOutput",
         "sidePanel",
         "Lcom/music/bitchord/desktop/DesktopSidePanel;",
         "liveRadio",
         "onStopRadio",
         "(Lcom/music/bitchord/data/model/Song;ZZZFJJFZLcom/music/bitchord/desktop/DesktopRepeatMode;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/music/bitchord/desktop/DesktopSidePanel;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V",
         "PillTransportButton",
         "enabled",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "content",
         "Landroidx/compose/runtime/Composable;",
         "(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V",
         "PillActionButton",
         "MiniPlayerLcd",
         "mixPulse",
         "Lcom/music/bitchord/ui/player/MixPulse;",
         "seekable",
         "(Lcom/music/bitchord/data/model/Song;Lkotlin/jvm/functions/Function0;Lcom/music/bitchord/ui/player/MixPulse;JJZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "desktopApp",
         "collapsed",
         "downloads",
         "Lcom/music/bitchord/desktop/DesktopDownloadItem;",
         "overSettings",
         "currentProgress",
         "volumeMenu",
         "overVolume",
         "overSlider",
         "sliderOpen",
         "reveal",
         "overStrip",
         "scrub",
         "focus",
         "overCover",
         "expand",
         "coverUrl",
         "coverOld"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopAppleChrome.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopAppleChrome.kt\ncom/music/bitchord/desktop/DesktopAppleChromeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 14 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 15 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 16 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 17 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 18 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 19 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,711:1\n122#2:712\n127#2:713\n122#2:746\n122#2:779\n122#2:820\n122#2:853\n122#2:872\n122#2:915\n122#2,6:920\n122#2:926\n122#2:959\n122#2:960\n122#2:993\n122#2:1029\n122#2:1030\n122#2:1035\n122#2:1072\n122#2:1073\n122#2:1080\n122#2:1112\n122#2:1125\n122#2:1126\n127#2:1127\n122#2:1160\n122#2:1161\n122#2:1162\n122#2:1163\n122#2:1210\n122#2:1239\n122#2:1240\n122#2:1275\n122#2:1307\n122#2:1339\n122#2:1344\n122#2:1357\n122#2:1358\n122#2:1359\n122#2:1391\n122#2:1408\n122#2:1409\n122#2:1451\n122#2:1511\n122#2:1544\n122#2:1577\n122#2:1578\n122#2:1678\n122#2:1716\n122#2:1725\n122#2:1732\n122#2:1774\n122#2:1781\n122#2:1788\n122#2:1844\n122#2:1854\n122#2:1855\n122#2:1856\n122#2:1857\n122#2:1858\n122#2:1859\n122#2:1872\n122#2:1905\n122#2:1916\n122#2:1917\n122#2:1918\n122#2:1919\n122#2:1930\n122#2:1931\n122#2:1932\n122#2:1965\n122#2:1998\n122#2:2033\n122#2:2087\n122#2:2143\n122#2:2237\n122#2:2238\n122#2:2263\n122#2:2266\n87#3:714\n84#3,9:715\n87#3:821\n84#3,9:822\n94#3:919\n94#3:1124\n87#3:1128\n84#3,9:1129\n87#3,6:1164\n94#3:1238\n87#3,6:1241\n94#3:1352\n94#3:1356\n87#3:1734\n84#3,9:1735\n94#3:1769\n81#4,6:724\n88#4,6:739\n81#4,6:757\n88#4,6:772\n81#4,6:790\n88#4,6:805\n96#4:814\n96#4:818\n81#4,6:831\n88#4,6:846\n96#4:918\n81#4,6:937\n88#4,6:952\n81#4,6:971\n88#4,6:986\n81#4,6:1003\n88#4,6:1018\n96#4:1027\n96#4:1033\n81#4,6:1046\n88#4,6:1061\n96#4:1070\n81#4,6:1090\n88#4,6:1105\n96#4:1115\n96#4:1119\n96#4:1123\n81#4,6:1138\n88#4,6:1153\n81#4,6:1170\n88#4,6:1185\n96#4:1237\n81#4,6:1247\n88#4,6:1262\n81#4,6:1285\n88#4,6:1300\n81#4,6:1317\n88#4,6:1332\n96#4:1342\n96#4:1347\n96#4:1351\n96#4:1355\n81#4,6:1369\n88#4,6:1384\n96#4:1394\n81#4,6:1425\n88#4,6:1440\n96#4:1449\n81#4,6:1467\n88#4,6:1482\n96#4:1491\n81#4,6:1522\n88#4,6:1537\n81#4,6:1555\n88#4,6:1570\n81#4,6:1589\n88#4,6:1604\n81#4,6:1645\n88#4,6:1660\n96#4:1676\n81#4,6:1694\n88#4,6:1709\n96#4:1719\n96#4:1723\n81#4,6:1744\n88#4,6:1759\n96#4:1768\n96#4:1772\n96#4:1803\n81#4,6:1883\n88#4,6:1898\n96#4:1908\n81#4,6:1943\n88#4,6:1958\n81#4,6:1976\n88#4,6:1991\n81#4,6:2005\n88#4,6:2020\n81#4,6:2045\n88#4,6:2060\n96#4:2069\n96#4:2079\n81#4,6:2097\n88#4,6:2112\n81#4,6:2150\n88#4,6:2165\n81#4,6:2195\n88#4,6:2210\n96#4:2231\n96#4:2235\n96#4:2247\n96#4:2251\n96#4:2255\n391#5,9:730\n400#5:745\n391#5,9:763\n400#5:778\n391#5,9:796\n400#5,3:811\n401#5,2:816\n391#5,9:837\n400#5:852\n401#5,2:916\n391#5,9:943\n400#5:958\n391#5,9:977\n400#5:992\n391#5,9:1009\n400#5,3:1024\n401#5,2:1031\n391#5,9:1052\n400#5,3:1067\n391#5,9:1096\n400#5:1111\n401#5,2:1113\n401#5,2:1117\n401#5,2:1121\n391#5,9:1144\n400#5:1159\n391#5,9:1176\n400#5:1191\n401#5,2:1235\n391#5,9:1253\n400#5:1268\n391#5,9:1291\n400#5:1306\n391#5,9:1323\n400#5:1338\n401#5,2:1340\n401#5,2:1345\n401#5,2:1349\n401#5,2:1353\n391#5,9:1375\n400#5:1390\n401#5,2:1392\n391#5,9:1431\n400#5,3:1446\n391#5,9:1473\n400#5,3:1488\n391#5,9:1528\n400#5:1543\n391#5,9:1561\n400#5:1576\n391#5,9:1595\n400#5:1610\n391#5,9:1651\n400#5:1666\n401#5,2:1674\n391#5,9:1700\n400#5:1715\n401#5,2:1717\n401#5,2:1721\n391#5,9:1750\n400#5,3:1765\n401#5,2:1770\n401#5,2:1801\n391#5,9:1889\n400#5:1904\n401#5,2:1906\n391#5,9:1949\n400#5:1964\n391#5,9:1982\n400#5:1997\n391#5,9:2011\n400#5:2026\n391#5,9:2051\n400#5,3:2066\n401#5,2:2077\n391#5,9:2103\n400#5:2118\n391#5,9:2156\n400#5:2171\n391#5,9:2201\n400#5:2216\n401#5,2:2229\n401#5,2:2233\n401#5,2:2245\n401#5,2:2249\n401#5,2:2253\n70#6:747\n67#6,9:748\n70#6:780\n67#6,9:781\n77#6:815\n77#6:819\n70#6:994\n68#6,8:995\n77#6:1028\n70#6:1036\n67#6,9:1037\n77#6:1071\n70#6:1081\n68#6,8:1082\n77#6:1116\n70#6:1276\n68#6,8:1277\n70#6:1308\n68#6,8:1309\n77#6:1343\n77#6:1348\n70#6:1360\n68#6,8:1361\n77#6:1395\n70#6:1416\n68#6,8:1417\n77#6:1450\n70#6:1458\n68#6,8:1459\n77#6:1492\n70#6:1512\n67#6,9:1513\n70#6:1579\n67#6,9:1580\n70#6:1635\n67#6,9:1636\n77#6:1677\n70#6:1685\n68#6,8:1686\n77#6:1720\n77#6:1724\n77#6:1804\n70#6:1873\n67#6,9:1874\n77#6:1909\n70#6:1933\n67#6,9:1934\n70#6:2088\n68#6,8:2089\n70#6:2184\n66#6,10:2185\n77#6:2232\n77#6:2248\n77#6:2256\n1128#7,6:854\n1128#7,6:860\n1128#7,6:866\n1128#7,6:873\n1128#7,6:879\n1128#7,6:885\n1128#7,6:891\n1128#7,6:897\n1128#7,6:903\n1128#7,6:909\n1128#7,6:1074\n1128#7,6:1192\n1128#7,6:1198\n1128#7,6:1204\n1128#7,6:1211\n1128#7,6:1217\n1128#7,6:1223\n1128#7,6:1229\n1128#7,6:1269\n1128#7,6:1396\n1128#7,6:1402\n1128#7,6:1410\n1128#7,6:1452\n1128#7,6:1493\n1128#7,6:1499\n1128#7,6:1505\n1128#7,6:1611\n1128#7,6:1617\n1128#7,6:1623\n1128#7,6:1629\n1128#7,6:1668\n1128#7,6:1679\n1128#7,6:1726\n1128#7,6:1775\n1128#7,6:1782\n1128#7,6:1789\n1128#7,6:1795\n1128#7,6:1805\n1128#7,6:1845\n1128#7,6:1860\n1128#7,6:1866\n1128#7,6:1910\n1128#7,6:2027\n1128#7,6:2071\n1128#7,6:2081\n1128#7,6:2119\n1128#7,6:2125\n1128#7,6:2131\n1128#7,6:2137\n1128#7,6:2172\n1128#7,6:2178\n1128#7,6:2217\n1128#7,6:2223\n1128#7,6:2239\n99#8:927\n96#8,9:928\n99#8:961\n96#8,9:962\n106#8:1034\n106#8:1120\n99#8:1545\n96#8,9:1546\n106#8:1773\n99#8:1966\n96#8,9:1967\n99#8,6:1999\n99#8:2034\n95#8,10:2035\n106#8:2070\n106#8:2080\n99#8,6:2144\n106#8:2236\n106#8:2252\n1#9:1667\n66#10:1733\n66#10:2264\n49#10:2265\n66#10:2267\n52#10:2268\n832#11:1811\n862#11,2:1812\n832#11:1827\n862#11,2:1828\n168#12,13:1814\n168#12,13:1830\n85#13:1843\n85#13:1851\n85#13:1852\n85#13:1853\n85#13:1920\n85#13:1921\n85#13:1922\n117#13,2:1923\n85#13:1925\n85#13:1926\n85#13:1927\n117#13,2:1928\n85#13:2257\n117#13,2:2258\n85#13:2260\n117#13,2:2261\n85#13:2289\n85#13:2290\n117#13,2:2291\n85#13:2293\n85#13:2294\n85#13:2295\n61#14:2269\n57#14:2272\n70#15:2270\n60#15:2273\n53#15,3:2276\n53#15,3:2280\n53#15,3:2285\n22#16:2271\n22#16:2274\n33#17:2275\n30#18:2279\n30#18:2284\n33#19:2283\n33#19:2288\n*S KotlinDebug\n*F\n+ 1 DesktopAppleChrome.kt\ncom/music/bitchord/desktop/DesktopAppleChromeKt\n*L\n107#1:712\n108#1:713\n114#1:746\n118#1:779\n123#1:820\n128#1:853\n133#1:872\n154#1:915\n178#1:920,6\n179#1:926\n182#1:959\n183#1:960\n186#1:993\n190#1:1029\n191#1:1030\n194#1:1035\n199#1:1072\n202#1:1073\n207#1:1080\n212#1:1112\n227#1:1125\n257#1:1126\n258#1:1127\n262#1:1160\n266#1:1161\n269#1:1162\n270#1:1163\n282#1:1210\n303#1:1239\n304#1:1240\n314#1:1275\n318#1:1307\n320#1:1339\n327#1:1344\n345#1:1357\n346#1:1358\n347#1:1359\n352#1:1391\n391#1:1408\n545#1:1409\n561#1:1451\n591#1:1511\n593#1:1544\n598#1:1577\n599#1:1578\n627#1:1678\n639#1:1716\n646#1:1725\n648#1:1732\n660#1:1774\n665#1:1781\n672#1:1788\n158#1:1844\n232#1:1854\n426#1:1855\n431#1:1856\n415#1:1857\n439#1:1858\n503#1:1859\n510#1:1872\n511#1:1905\n482#1:1916\n487#1:1917\n492#1:1918\n527#1:1919\n392#1:1930\n397#1:1931\n398#1:1932\n402#1:1965\n410#1:1998\n417#1:2033\n454#1:2087\n470#1:2143\n525#1:2237\n526#1:2238\n698#1:2263\n699#1:2266\n106#1:714\n106#1:715,9\n123#1:821\n123#1:822,9\n123#1:919\n106#1:1124\n256#1:1128\n256#1:1129,9\n268#1:1164,6\n268#1:1238\n302#1:1241,6\n302#1:1352\n256#1:1356\n645#1:1734\n645#1:1735,9\n645#1:1769\n106#1:724,6\n106#1:739,6\n114#1:757,6\n114#1:772,6\n118#1:790,6\n118#1:805,6\n118#1:814\n114#1:818\n123#1:831,6\n123#1:846,6\n123#1:918\n179#1:937,6\n179#1:952,6\n181#1:971,6\n181#1:986,6\n186#1:1003,6\n186#1:1018,6\n186#1:1027\n181#1:1033\n194#1:1046,6\n194#1:1061,6\n194#1:1070\n206#1:1090,6\n206#1:1105,6\n206#1:1115\n179#1:1119\n106#1:1123\n256#1:1138,6\n256#1:1153,6\n268#1:1170,6\n268#1:1185,6\n268#1:1237\n302#1:1247,6\n302#1:1262,6\n313#1:1285,6\n313#1:1300,6\n318#1:1317,6\n318#1:1332,6\n318#1:1342\n313#1:1347\n302#1:1351\n256#1:1355\n343#1:1369,6\n343#1:1384,6\n343#1:1394\n544#1:1425,6\n544#1:1440,6\n544#1:1449\n560#1:1467,6\n560#1:1482,6\n560#1:1491\n591#1:1522,6\n591#1:1537,6\n592#1:1555,6\n592#1:1570,6\n596#1:1589,6\n596#1:1604,6\n621#1:1645,6\n621#1:1660,6\n621#1:1676\n631#1:1694,6\n631#1:1709,6\n631#1:1719\n596#1:1723\n645#1:1744,6\n645#1:1759,6\n645#1:1768\n592#1:1772\n591#1:1803\n510#1:1883,6\n510#1:1898,6\n510#1:1908\n396#1:1943,6\n396#1:1958,6\n401#1:1976,6\n401#1:1991,6\n409#1:2005,6\n409#1:2020,6\n417#1:2045,6\n417#1:2060,6\n417#1:2069\n409#1:2079\n454#1:2097,6\n454#1:2112,6\n468#1:2150,6\n468#1:2165,6\n494#1:2195,6\n494#1:2210,6\n494#1:2231\n468#1:2235\n454#1:2247\n401#1:2251\n396#1:2255\n106#1:730,9\n106#1:745\n114#1:763,9\n114#1:778\n118#1:796,9\n118#1:811,3\n114#1:816,2\n123#1:837,9\n123#1:852\n123#1:916,2\n179#1:943,9\n179#1:958\n181#1:977,9\n181#1:992\n186#1:1009,9\n186#1:1024,3\n181#1:1031,2\n194#1:1052,9\n194#1:1067,3\n206#1:1096,9\n206#1:1111\n206#1:1113,2\n179#1:1117,2\n106#1:1121,2\n256#1:1144,9\n256#1:1159\n268#1:1176,9\n268#1:1191\n268#1:1235,2\n302#1:1253,9\n302#1:1268\n313#1:1291,9\n313#1:1306\n318#1:1323,9\n318#1:1338\n318#1:1340,2\n313#1:1345,2\n302#1:1349,2\n256#1:1353,2\n343#1:1375,9\n343#1:1390\n343#1:1392,2\n544#1:1431,9\n544#1:1446,3\n560#1:1473,9\n560#1:1488,3\n591#1:1528,9\n591#1:1543\n592#1:1561,9\n592#1:1576\n596#1:1595,9\n596#1:1610\n621#1:1651,9\n621#1:1666\n621#1:1674,2\n631#1:1700,9\n631#1:1715\n631#1:1717,2\n596#1:1721,2\n645#1:1750,9\n645#1:1765,3\n592#1:1770,2\n591#1:1801,2\n510#1:1889,9\n510#1:1904\n510#1:1906,2\n396#1:1949,9\n396#1:1964\n401#1:1982,9\n401#1:1997\n409#1:2011,9\n409#1:2026\n417#1:2051,9\n417#1:2066,3\n409#1:2077,2\n454#1:2103,9\n454#1:2118\n468#1:2156,9\n468#1:2171\n494#1:2201,9\n494#1:2216\n494#1:2229,2\n468#1:2233,2\n454#1:2245,2\n401#1:2249,2\n396#1:2253,2\n114#1:747\n114#1:748,9\n118#1:780\n118#1:781,9\n118#1:815\n114#1:819\n186#1:994\n186#1:995,8\n186#1:1028\n194#1:1036\n194#1:1037,9\n194#1:1071\n206#1:1081\n206#1:1082,8\n206#1:1116\n313#1:1276\n313#1:1277,8\n318#1:1308\n318#1:1309,8\n318#1:1343\n313#1:1348\n343#1:1360\n343#1:1361,8\n343#1:1395\n544#1:1416\n544#1:1417,8\n544#1:1450\n560#1:1458\n560#1:1459,8\n560#1:1492\n591#1:1512\n591#1:1513,9\n596#1:1579\n596#1:1580,9\n621#1:1635\n621#1:1636,9\n621#1:1677\n631#1:1685\n631#1:1686,8\n631#1:1720\n596#1:1724\n591#1:1804\n510#1:1873\n510#1:1874,9\n510#1:1909\n396#1:1933\n396#1:1934,9\n454#1:2088\n454#1:2089,8\n494#1:2184\n494#1:2185,10\n494#1:2232\n454#1:2248\n396#1:2256\n130#1:854,6\n131#1:860,6\n132#1:866,6\n136#1:873,6\n140#1:879,6\n142#1:885,6\n144#1:891,6\n146#1:897,6\n151#1:903,6\n153#1:909,6\n204#1:1074,6\n273#1:1192,6\n276#1:1198,6\n279#1:1204,6\n283#1:1211,6\n287#1:1217,6\n292#1:1223,6\n297#1:1229,6\n311#1:1269,6\n386#1:1396,6\n388#1:1402,6\n546#1:1410,6\n562#1:1452,6\n580#1:1493,6\n582#1:1499,6\n588#1:1505,6\n608#1:1611,6\n609#1:1617,6\n610#1:1623,6\n611#1:1629,6\n624#1:1668,6\n633#1:1679,6\n647#1:1726,6\n660#1:1775,6\n665#1:1782,6\n674#1:1789,6\n695#1:1795,6\n163#1:1805,6\n158#1:1845,6\n507#1:1860,6\n508#1:1866,6\n517#1:1910,6\n414#1:2027,6\n434#1:2071,6\n445#1:2081,6\n459#1:2119,6\n460#1:2125,6\n463#1:2131,6\n464#1:2137,6\n475#1:2172,6\n479#1:2178,6\n495#1:2217,6\n505#1:2223,6\n527#1:2239,6\n179#1:927\n179#1:928,9\n181#1:961\n181#1:962,9\n181#1:1034\n179#1:1120\n592#1:1545\n592#1:1546,9\n592#1:1773\n401#1:1966\n401#1:1967,9\n409#1:1999,6\n417#1:2034\n417#1:2035,10\n417#1:2070\n409#1:2080\n468#1:2144,6\n468#1:2236\n401#1:2252\n648#1:1733\n698#1:2264\n698#1:2265\n699#1:2267\n699#1:2268\n167#1:1811\n167#1:1812,2\n171#1:1827\n171#1:1828,2\n167#1:1814,13\n171#1:1830,13\n147#1:1843\n205#1:1851\n87#1:1852\n88#1:1853\n461#1:1920\n462#1:1921\n463#1:1922\n463#1:1923,2\n467#1:1925\n387#1:1926\n388#1:1927\n388#1:1928,2\n608#1:2257\n608#1:2258,2\n609#1:2260\n609#1:2261,2\n581#1:2289\n582#1:2290\n582#1:2291,2\n585#1:2293\n589#1:2294\n590#1:2295\n700#1:2269\n701#1:2272\n700#1:2270\n701#1:2273\n704#1:2276,3\n705#1:2280,3\n706#1:2285,3\n700#1:2271\n701#1:2274\n704#1:2275\n705#1:2279\n706#1:2284\n705#1:2283\n706#1:2288\n*E\n"
)
public final class DesktopAppleChromeKt {
   @FunctionKeyMeta(key = -1415838908, startOffset = 3038, endOffset = 14228)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopAppleSidebar(
      @NotNull DesktopDestination destination,
      boolean settingsOpen,
      @NotNull List<ShelfItem> accountPlaylists,
      @NotNull List<DesktopPlaylist> localPlaylists,
      @Nullable String openedCollectionId,
      @Nullable String libraryShelf,
      @NotNull Function1<? super DesktopDestination, Unit> onDestinationSelected,
      @NotNull Function1<? super String, Unit> onOpenLibraryShelf,
      @NotNull Function0<Unit> onOpenAllPlaylists,
      @NotNull Function1<? super ShelfItem, Unit> onOpenAccountPlaylist,
      @NotNull Function1<? super DesktopPlaylist, Unit> onOpenLocalPlaylist,
      @NotNull Function0<Unit> onOpenSettings,
      boolean signedIn,
      @Nullable String accountAvatar,
      @NotNull Function0<Unit> onOpenAccounts,
      boolean canGoBack,
      @NotNull Function0<Unit> onBack,
      @Nullable Composer $composer,
      int $changed,
      int $changed1
   ) {
      Intrinsics.checkNotNullParameter(destination, "destination");
      Intrinsics.checkNotNullParameter(accountPlaylists, "accountPlaylists");
      Intrinsics.checkNotNullParameter(localPlaylists, "localPlaylists");
      Intrinsics.checkNotNullParameter(onDestinationSelected, "onDestinationSelected");
      Intrinsics.checkNotNullParameter(onOpenLibraryShelf, "onOpenLibraryShelf");
      Intrinsics.checkNotNullParameter(onOpenAllPlaylists, "onOpenAllPlaylists");
      Intrinsics.checkNotNullParameter(onOpenAccountPlaylist, "onOpenAccountPlaylist");
      Intrinsics.checkNotNullParameter(onOpenLocalPlaylist, "onOpenLocalPlaylist");
      Intrinsics.checkNotNullParameter(onOpenSettings, "onOpenSettings");
      Intrinsics.checkNotNullParameter(onOpenAccounts, "onOpenAccounts");
      Intrinsics.checkNotNullParameter(onBack, "onBack");
      $composer = $composer.startRestartGroup(-1415838908);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopAppleSidebar)N(destination,settingsOpen,accountPlaylists,localPlaylists,openedCollectionId,libraryShelf,onDestinationSelected,onOpenLibraryShelf,onOpenAllPlaylists,onOpenAccountPlaylist,onOpenLocalPlaylist,onOpenSettings,signedIn,accountAvatar,onOpenAccounts,canGoBack,onBack)86@4043L16,87@4116L16,90@4318L16,105@4811L9415:DesktopAppleChrome.kt#crriy5"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(destination.ordinal()) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(settingsOpen) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(accountPlaylists) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(localPlaylists) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(openedCollectionId) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(libraryShelf) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onDestinationSelected) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onOpenLibraryShelf) ? 8388608 : 4194304;
      }

      if (($changed & 100663296) == 0) {
         $dirty |= $composer.changedInstance(onOpenAllPlaylists) ? 67108864 : 33554432;
      }

      if (($changed & 805306368) == 0) {
         $dirty |= $composer.changedInstance(onOpenAccountPlaylist) ? 536870912 : 268435456;
      }

      if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changedInstance(onOpenLocalPlaylist) ? 4 : 2;
      }

      if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changedInstance(onOpenSettings) ? 32 : 16;
      }

      if (($changed1 & 384) == 0) {
         $dirty1 |= $composer.changed(signedIn) ? 256 : 128;
      }

      if (($changed1 & 3072) == 0) {
         $dirty1 |= $composer.changed(accountAvatar) ? 2048 : 1024;
      }

      if (($changed1 & 24576) == 0) {
         $dirty1 |= $composer.changedInstance(onOpenAccounts) ? 16384 : 8192;
      }

      if (($changed1 & 196608) == 0) {
         $dirty1 |= $composer.changed(canGoBack) ? 131072 : 65536;
      }

      if (($changed1 & 1572864) == 0) {
         $dirty1 |= $composer.changedInstance(onBack) ? 1048576 : 524288;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 599187) != 599186, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1415838908, $dirty, $dirty1, "com.music.bitchord.desktop.DesktopAppleSidebar (DesktopAppleChrome.kt:84)");
         }

         boolean inlineCaption = DesktopPlatform.INSTANCE.getDrawsOwnWindowFrame();
         State hidden$delegate = SnapshotStateKt.collectAsState(DesktopSidebarVisibility.INSTANCE.getHidden(), null, $composer, 0, 1);
         State collapsed$delegate = SnapshotStateKt.collectAsState(DesktopSidebarVisibility.INSTANCE.getCollapsed(), null, $composer, 0, 1);
         SnapshotStateKt.collectAsState(DesktopStrings.INSTANCE.getLanguage(), null, $composer, 0, 1);
         if (DesktopAppleSidebar$lambda$1(collapsed$delegate)) {
            $composer.startReplaceGroup(1618225274);
            ComposerKt.sourceInformation($composer, "92@4364L421");
            DesktopAppleSidebarRail(
               destination,
               settingsOpen,
               signedIn,
               accountAvatar,
               DesktopAppleSidebar$lambda$0(hidden$delegate),
               onDestinationSelected,
               onOpenAllPlaylists,
               onOpenSettings,
               onOpenAccounts,
               $composer,
               14 & $dirty
                  | 112 & $dirty
                  | 896 & $dirty1
                  | 7168 & $dirty1
                  | 458752 & $dirty >> 3
                  | 3670016 & $dirty >> 6
                  | 29360128 & $dirty1 << 18
                  | 234881024 & $dirty1 << 12
            );
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var153 = $composer.endRestartGroup();
            if (var153 != null) {
               var153.updateScope(DesktopAppleChromeKt::DesktopAppleSidebar$lambda$2);
            }

            return;
         }

         $composer.startReplaceGroup(1618659646);
         $composer.endReplaceGroup();
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 260;
         int $i$f$getDp = 0;
         var10000 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            SizeKt.fillMaxHeight$default(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), 0.0F, 1, null
            ),
            ColorKt.Color(2569414184L),
            null,
            2,
            null
         );
         double $this$dp$ivx = 0.5;
         int $i$f$getDpx = 0;
         Modifier var152 = BorderKt.border_xT4_qwU$default/* $VF was: border-xT4_qwU$default */(
            var10000,
            Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$ivx),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.05F, 0.0F, 0.0F, 0.0F, 14, null
            ),
            null,
            4,
            null
         );
         Composer $composer$iv = $composer;
         byte $changed$iv = 6;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var152;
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
         int var45/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var48/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$DesktopAppleSidebar_u24lambda_u243 = ColumnScopeInstance.INSTANCE;
         int var52/* $VF was: $i$a$-Column-DesktopAppleChromeKt$DesktopAppleSidebar$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -288012818, "C122@5748L5832,177@11589L108,178@11706L2514:DesktopAppleChrome.kt#crriy5");
         if (inlineCaption) {
            $composerx.startReplaceGroup(-288257471);
            ComposerKt.sourceInformation($composerx, "113@5286L443");
            var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            int $this$dp$ivxx = 40;
            int $i$f$getDpxx = 0;
            Modifier var156 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
            Composer $composer$ivxx = $composerx;
            int $changed$ivxx = 6;
            int $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            boolean propagateMinConstraints$iv = false;
            MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
            Modifier modifier$iv$ivx = var156;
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
            int var73/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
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
            int var76/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxx = 6 | 112 & $changed$ivxx >> 6;
            Composer $composerxx = $composer$ivxxx;
            BoxScope $this$DesktopAppleSidebar_u24lambda_u243_u240 = BoxScopeInstance.INSTANCE;
            int var80/* $VF was: $i$a$-Box-DesktopAppleChromeKt$DesktopAppleSidebar$2$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, -1178052314, "C114@5347L207,117@5571L144:DesktopAppleChrome.kt#crriy5");
            DesktopWindowChromeKt.DesktopTitleBarDragArea(
               SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null),
               null,
               ComposableSingletons$DesktopAppleChromeKt.INSTANCE.getLambda$_892016126$desktopApp/* $VF was: getLambda$-892016126$desktopApp */(),
               $composerxx,
               390,
               2
            );
            var10000 = $this$DesktopAppleSidebar_u24lambda_u243_u240.align(Modifier.Companion, Alignment.Companion.getCenterEnd());
            int $this$dp$ivxxx = 8;
            int $i$f$getDpxxx = 0;
            Modifier var233 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var10000, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx), 0.0F, 11, null
            );
            Composer modifier$iv = $composerxx;
            int $changed$ivxxxx = 0;
            int $i$f$Boxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               modifier$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
            boolean propagateMinConstraints$ivx = false;
            MeasurePolicy measurePolicy$ivxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, propagateMinConstraints$ivx);
            Modifier $i$f$Boxxx = var233;
            MeasurePolicy measurePolicy$ivxxx = measurePolicy$ivxx;
            Composer modifier$iv$ivxx = modifier$iv;
            int measurePolicy$iv$ivxx = 112 & $changed$ivxxxx << 3;
            int $i$f$Layoutxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               modifier$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(modifier$iv$ivxx, 0));
            CompositionLocalMap localMap$iv$ivxx = modifier$iv$ivxx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier(modifier$iv$ivxx, $i$f$Boxxx);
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
            int var101/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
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
            int var104/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $composer$ivxxxxx = 6 | 112 & $changed$ivxxxx >> 6;
            Composer var106 = $composer$ivxxxx;
            BoxScope $this$DesktopAppleSidebar_u24lambda_u243_u240_u240 = BoxScopeInstance.INSTANCE;
            int var108/* $VF was: $i$a$-Box-DesktopAppleChromeKt$DesktopAppleSidebar$2$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart(var106, -1545756207, "C118@5654L43:DesktopAppleChrome.kt#crriy5");
            DesktopSidebarBackButton(canGoBack, onBack, var106, 14 & $dirty1 >> 15 | 112 & $dirty1 >> 15);
            ComposerKt.sourceInformationMarkerEnd(var106);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
            materialized$iv$ivxxx.endNode();
            ComposerKt.sourceInformationMarkerEnd(materialized$iv$ivxxx);
            ComposerKt.sourceInformationMarkerEnd(modifier$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd(modifier$iv);
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-287808684);
            $composerx.endReplaceGroup();
         }

         var10000 = ColumnScope.weight$default(
            $this$DesktopAppleSidebar_u24lambda_u243, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), 1.0F, false, 2, null
         );
         int $this$dp$ivxx = 16;
         int $i$f$getDpxx = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
         float var10002;
         if (inlineCaption) {
            $this$dp$ivxx = 0;
            $i$f$getDpxx = 0;
            var10002 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
         } else {
            $this$dp$ivxx = 8;
            $i$f$getDpxx = 0;
            var10002 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
         }

         $this$dp$ivxx = 16;
         $i$f$getDpxx = 0;
         Modifier var161 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, var10001, var10002, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 0.0F, 8, null
         );
         Composer var180 = $composerx;
         int $changed$ivxx = 0;
         int $i$f$Columnx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var180, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$ivx, var180, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         Modifier var191 = var161;
         MeasurePolicy var193 = measurePolicy$ivx;
         Composer var195 = var180;
         int var197 = 112 & $changed$ivxx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(var195, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var195, 0));
         CompositionLocalMap localMap$iv$ivx = var195.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier(var195, var191);
         Function0 var207 = ComposeUiNode.Companion.getConstructor();
         Composer var209 = var195;
         int var211 = 6 | 896 & var197 << 6;
         int $i$f$ReusableComposeNodex = 0;
         ComposerKt.sourceInformationMarkerStart(var209, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!(var209.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         var209.startReusableNode();
         if (var209.getInserting()) {
            var209.createNode(var207);
         } else {
            var209.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */(var209);
         int var217/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, var193, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int var219 = 14 & var211 >> 6;
         Composer $composer$ivxx = var209;
         int var223/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int var225 = 6 | 112 & $changed$ivxx >> 6;
         Composer var227 = $composer$ivxx;
         ColumnScope $this$DesktopAppleSidebar_u24lambda_u243_u241 = ColumnScopeInstance.INSTANCE;
         int var231/* $VF was: $i$a$-Column-DesktopAppleChromeKt$DesktopAppleSidebar$2$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var227,
            -12230785,
            "C125@5981L39,124@5958L200,129@6287L52,129@6171L168,130@6474L56,130@6352L178,131@6662L53,131@6543L172,132@6728L30,133@6771L59,146@8808L16,153@9675L30,154@9718L63,155@9815L23,156@9921L1649,156@9851L1719:DesktopAppleChrome.kt#crriy5"
         );
         Painter var622 = ImageResourcesKt.painterResource(Drawable0_mainKt.getLogo_mark(Res.drawable.INSTANCE), var227, 0);
         Modifier var665 = Modifier.Companion;
         int $this$dp$ivxxx = 4;
         int $i$f$getDpxxx = 0;
         float var10003 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx);
         $this$dp$ivxxx = 8;
         $i$f$getDpxxx = 0;
         float var10004 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx);
         $this$dp$ivxxx = 14;
         $i$f$getDpxxx = 0;
         Modifier var666 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var665, var10003, var10004, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx), 4, null
         );
         $this$dp$ivxxx = 30;
         $i$f$getDpxxx = 0;
         var10003 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx);
         $this$dp$ivxxx = 23;
         $i$f$getDpxxx = 0;
         ImageKt.Image(
            var622,
            "BitChord",
            SizeKt.size_VpY3zN4/* $VF was: size-VpY3zN4 */(var666, var10003, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)),
            null,
            null,
            0.0F,
            null,
            var227,
            432,
            120
         );
         ImageVector var623 = BitChordIcons.INSTANCE.getSearch();
         String var652 = DesktopDestination.SEARCH.getLabel();
         boolean var667 = destination == DesktopDestination.SEARCH;
         var10003 = 0.0F;
         Function0 var690 = null;
         ComposerKt.sourceInformationMarkerStart(var227, 1662178412, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer var272 = var227;
         boolean invalid$iv = ($dirty & 3670016) == 1048576;
         int $i$f$cache = 0;
         Object it$iv = var272.rememberedValue();
         int var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10005;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10005 = it$iv;
         } else {
            Object var391 = null;
            float var412 = 0.0F;
            boolean var434 = var667;
            String var454 = var652;
            ImageVector var474 = var623;
            int var494/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$1 */ = 0;
            Function0 var519 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$0$0;
            var623 = var474;
            var652 = var454;
            var667 = var434;
            var10003 = var412;
            var690 = (Function0)var391;
            Object value$iv = var519;
            var272.updateRememberedValue(value$iv);
            var10005 = value$iv;
         }

         Function0 var239 = (Function0)var10005;
         ComposerKt.sourceInformationMarkerEnd(var227);
         DesktopAppKt.DesktopSidebarItem_jIwJxvA/* $VF was: DesktopSidebarItem-jIwJxvA */(var623, var652, var667, var10003, var690, var239, var227, 0, 24);
         ImageVector var624 = BitChordIcons.INSTANCE.getHome();
         String var653 = DesktopDestination.LISTEN_NOW.getLabel();
         boolean var668 = destination == DesktopDestination.LISTEN_NOW;
         var10003 = 0.0F;
         var690 = null;
         ComposerKt.sourceInformationMarkerStart(var227, 1662184400, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer var273 = var227;
         invalid$iv = ($dirty & 3670016) == 1048576;
         $i$f$cache = 0;
         it$iv = var273.rememberedValue();
         var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10005 = it$iv;
         } else {
            Object var392 = null;
            float var413 = 0.0F;
            boolean var435 = var668;
            String var455 = var653;
            ImageVector var475 = var624;
            int var495/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$2 */ = 0;
            Function0 var520 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$1$0;
            var624 = var475;
            var653 = var455;
            var668 = var435;
            var10003 = var413;
            var690 = var392;
            Object value$iv = var520;
            var273.updateRememberedValue(value$iv);
            var10005 = value$iv;
         }

         Function0 var240 = (Function0)var10005;
         ComposerKt.sourceInformationMarkerEnd(var227);
         DesktopAppKt.DesktopSidebarItem_jIwJxvA/* $VF was: DesktopSidebarItem-jIwJxvA */(
            var624, var653, var668, var10003, (Function0<Unit>)var690, var240, var227, 0, 24
         );
         ImageVector var625 = BitChordIcons.INSTANCE.getExplore();
         String var654 = DesktopDestination.EXPLORE.getLabel();
         boolean var669 = destination == DesktopDestination.EXPLORE;
         var10003 = 0.0F;
         var690 = null;
         ComposerKt.sourceInformationMarkerStart(var227, 1662190413, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer var274 = var227;
         invalid$iv = ($dirty & 3670016) == 1048576;
         $i$f$cache = 0;
         it$iv = var274.rememberedValue();
         var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10005 = it$iv;
         } else {
            Object var393 = null;
            float var414 = 0.0F;
            boolean var436 = var669;
            String var456 = var654;
            ImageVector var476 = var625;
            int var496/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$3 */ = 0;
            Function0 var521 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$2$0;
            var625 = var476;
            var654 = var456;
            var669 = var436;
            var10003 = var414;
            var690 = var393;
            Object value$iv = var521;
            var274.updateRememberedValue(value$iv);
            var10005 = value$iv;
         }

         Function0 var241 = (Function0)var10005;
         ComposerKt.sourceInformationMarkerEnd(var227);
         DesktopAppKt.DesktopSidebarItem_jIwJxvA/* $VF was: DesktopSidebarItem-jIwJxvA */(
            var625, var654, var669, var10003, (Function0<Unit>)var690, var241, var227, 0, 24
         );
         var10000 = Modifier.Companion;
         $this$dp$ivxxx = 24;
         $i$f$getDpxxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)), var227, 6
         );
         DesktopAppKt.DesktopSidebarSection(DesktopStrings.INSTANCE.get("library", "Library"), var227, 0);
         if (!DesktopAppleSidebar$lambda$0(hidden$delegate).containsKey("dest:HISTORY")) {
            var227.startReplaceGroup(1662197424);
            ComposerKt.sourceInformation(var227, "135@7016L83,135@7101L53,134@6874L280");
            ImageVector var627 = BitChordIcons.INSTANCE.getClock();
            String var655 = DesktopDestination.HISTORY.getLabel();
            boolean var670 = destination == DesktopDestination.HISTORY;
            var10003 = 0.0F;
            ComposerKt.sourceInformationMarkerStart(var227, 1662201771, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var276 = var227;
            invalid$iv = (boolean)0;
            $i$f$cache = 0;
            it$iv = var276.rememberedValue();
            var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               float var415 = 0.0F;
               boolean var437 = var670;
               String var457 = var655;
               ImageVector var477 = var627;
               int var497/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$4 */ = 0;
               Function0 var394 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$3$0;
               var627 = var477;
               var655 = var457;
               var670 = var437;
               var10003 = var415;
               Object value$iv = var394;
               var276.updateRememberedValue(value$iv);
               var690 = value$iv;
            } else {
               var690 = it$iv;
            }

            Function0 var243 = (Function0)var690;
            ComposerKt.sourceInformationMarkerEnd(var227);
            var690 = var243;
            ComposerKt.sourceInformationMarkerStart(var227, 1662204461, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var277 = var227;
            invalid$iv = ($dirty & 3670016) == 1048576;
            $i$f$cache = 0;
            it$iv = var277.rememberedValue();
            var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10005 = it$iv;
            } else {
               Function0 var395 = var243;
               float var416 = var10003;
               boolean var438 = var670;
               String var458 = var655;
               ImageVector var478 = var627;
               int var499/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$5 */ = 0;
               Function0 var522 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$4$0;
               var627 = var478;
               var655 = var458;
               var670 = var438;
               var10003 = var416;
               var690 = var395;
               Object value$iv = var522;
               var277.updateRememberedValue(value$iv);
               var10005 = value$iv;
            }

            Function0 var244 = (Function0)var10005;
            ComposerKt.sourceInformationMarkerEnd(var227);
            DesktopAppKt.DesktopSidebarItem_jIwJxvA/* $VF was: DesktopSidebarItem-jIwJxvA */(var627, var655, var670, var10003, var690, var244, var227, 24576, 8);
            var227.endReplaceGroup();
         } else {
            var227.startReplaceGroup(-11218326);
            var227.endReplaceGroup();
         }

         if (DesktopAppleSidebar$lambda$0(hidden$delegate).containsKey("shelf:Artists")) {
            var227.startReplaceGroup(-10680662);
            var227.endReplaceGroup();
         } else {
            var227.startReplaceGroup(1662214272);
            ComposerKt.sourceInformation(var227, "139@7573L88,139@7663L33,138@7400L296");
            ImageVector var628 = BitChordIcons.INSTANCE.getMic();
            String var656 = DesktopStrings.INSTANCE.get("artists", "Artists");
            boolean var671 = destination == DesktopDestination.LIBRARY && Intrinsics.areEqual(libraryShelf, "Artists");
            var10003 = 0.0F;
            ComposerKt.sourceInformationMarkerStart(var227, 1662219600, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var278 = var227;
            invalid$iv = (boolean)0;
            $i$f$cache = 0;
            it$iv = var278.rememberedValue();
            var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               float var417 = 0.0F;
               boolean var439 = var671;
               String var459 = var656;
               ImageVector var479 = var628;
               int var500/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$6 */ = 0;
               Function0 var396 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$5$0;
               var628 = var479;
               var656 = var459;
               var671 = var439;
               var10003 = var417;
               Object value$iv = var396;
               var278.updateRememberedValue(value$iv);
               var690 = (Function0)value$iv;
            } else {
               var690 = (Function0)it$iv;
            }

            Function0 var245 = var690;
            ComposerKt.sourceInformationMarkerEnd(var227);
            var690 = var245;
            ComposerKt.sourceInformationMarkerStart(var227, 1662222425, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var279 = var227;
            invalid$iv = ($dirty & 29360128) == 8388608;
            $i$f$cache = 0;
            it$iv = var279.rememberedValue();
            var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10005 = it$iv;
            } else {
               Function0 var397 = var245;
               float var418 = var10003;
               boolean var440 = var671;
               String var460 = var656;
               ImageVector var480 = var628;
               int var502/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$7 */ = 0;
               Function0 var523 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$6$0;
               var628 = var480;
               var656 = var460;
               var671 = var440;
               var10003 = var418;
               var690 = var397;
               Object value$iv = var523;
               var279.updateRememberedValue(value$iv);
               var10005 = value$iv;
            }

            Function0 var246 = (Function0)var10005;
            ComposerKt.sourceInformationMarkerEnd(var227);
            DesktopAppKt.DesktopSidebarItem_jIwJxvA/* $VF was: DesktopSidebarItem-jIwJxvA */(var628, var656, var671, var10003, var690, var246, var227, 24576, 8);
            var227.endReplaceGroup();
         }

         if (DesktopAppleSidebar$lambda$0(hidden$delegate).containsKey("shelf:Albums")) {
            var227.startReplaceGroup(-10348342);
            var227.endReplaceGroup();
         } else {
            var227.startReplaceGroup(1662225147);
            ComposerKt.sourceInformation(var227, "141@7912L85,141@7999L32,140@7740L291");
            ImageVector var629 = BitChordIcons.INSTANCE.getAlbum();
            String var657 = DesktopStrings.INSTANCE.get("albums", "Albums");
            boolean var672 = destination == DesktopDestination.LIBRARY && Intrinsics.areEqual(libraryShelf, "Albums");
            var10003 = 0.0F;
            ComposerKt.sourceInformationMarkerStart(var227, 1662230445, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var280 = var227;
            invalid$iv = (boolean)0;
            $i$f$cache = 0;
            it$iv = var280.rememberedValue();
            var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               float var419 = 0.0F;
               boolean var441 = var672;
               String var461 = var657;
               ImageVector var481 = var629;
               int var503/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$8 */ = 0;
               Function0 var398 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$7$0;
               var629 = var481;
               var657 = var461;
               var672 = var441;
               var10003 = var419;
               Object value$iv = var398;
               var280.updateRememberedValue(value$iv);
               var690 = (Function0)value$iv;
            } else {
               var690 = (Function0)it$iv;
            }

            Function0 var247 = var690;
            ComposerKt.sourceInformationMarkerEnd(var227);
            var690 = var247;
            ComposerKt.sourceInformationMarkerStart(var227, 1662233176, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var281 = var227;
            invalid$iv = ($dirty & 29360128) == 8388608;
            $i$f$cache = 0;
            it$iv = var281.rememberedValue();
            var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10005 = it$iv;
            } else {
               Function0 var399 = var247;
               float var420 = var10003;
               boolean var442 = var672;
               String var462 = var657;
               ImageVector var482 = var629;
               int var505/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$9 */ = 0;
               Function0 var524 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$8$0;
               var629 = var482;
               var657 = var462;
               var672 = var442;
               var10003 = var420;
               var690 = var399;
               Object value$iv = var524;
               var281.updateRememberedValue(value$iv);
               var10005 = value$iv;
            }

            Function0 var248 = (Function0)var10005;
            ComposerKt.sourceInformationMarkerEnd(var227);
            DesktopAppKt.DesktopSidebarItem_jIwJxvA/* $VF was: DesktopSidebarItem-jIwJxvA */(var629, var657, var672, var10003, var690, var248, var227, 24576, 8);
            var227.endReplaceGroup();
         }

         if (DesktopAppleSidebar$lambda$0(hidden$delegate).containsKey("shelf:Songs")) {
            var227.startReplaceGroup(-10019990);
            var227.endReplaceGroup();
         } else {
            var227.startReplaceGroup(1662235832);
            ComposerKt.sourceInformation(var227, "143@8247L82,143@8331L31,142@8074L288");
            ImageVector var630 = BitChordIcons.INSTANCE.getMusicNote();
            String var658 = DesktopStrings.INSTANCE.get("songs", "Songs");
            boolean var673 = destination == DesktopDestination.LIBRARY && Intrinsics.areEqual(libraryShelf, "Songs");
            var10003 = 0.0F;
            ComposerKt.sourceInformationMarkerStart(var227, 1662241162, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var282 = var227;
            invalid$iv = (boolean)0;
            $i$f$cache = 0;
            it$iv = var282.rememberedValue();
            var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               float var421 = 0.0F;
               boolean var443 = var673;
               String var463 = var658;
               ImageVector var483 = var630;
               int var506/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$10 */ = 0;
               Function0 var400 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$9$0;
               var630 = var483;
               var658 = var463;
               var673 = var443;
               var10003 = var421;
               Object value$iv = var400;
               var282.updateRememberedValue(value$iv);
               var690 = (Function0)value$iv;
            } else {
               var690 = (Function0)it$iv;
            }

            Function0 var249 = var690;
            ComposerKt.sourceInformationMarkerEnd(var227);
            var690 = var249;
            ComposerKt.sourceInformationMarkerStart(var227, 1662243799, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var283 = var227;
            invalid$iv = ($dirty & 29360128) == 8388608;
            $i$f$cache = 0;
            it$iv = var283.rememberedValue();
            var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10005 = it$iv;
            } else {
               Function0 var401 = var249;
               float var422 = var10003;
               boolean var444 = var673;
               String var464 = var658;
               ImageVector var484 = var630;
               int var508/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$11 */ = 0;
               Function0 var525 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$10$0;
               var630 = var484;
               var658 = var464;
               var673 = var444;
               var10003 = var422;
               var690 = var401;
               Object value$iv = var525;
               var283.updateRememberedValue(value$iv);
               var10005 = value$iv;
            }

            Function0 var250 = (Function0)var10005;
            ComposerKt.sourceInformationMarkerEnd(var227);
            DesktopAppKt.DesktopSidebarItem_jIwJxvA/* $VF was: DesktopSidebarItem-jIwJxvA */(var630, var658, var673, var10003, var690, var250, var227, 24576, 8);
            var227.endReplaceGroup();
         }

         if (DesktopAppleSidebar$lambda$0(hidden$delegate).containsKey("shelf:Made for You")) {
            var227.startReplaceGroup(-9635094);
            var227.endReplaceGroup();
         } else {
            var227.startReplaceGroup(1662246698);
            ComposerKt.sourceInformation(var227, "145@8605L105,145@8712L38,144@8412L338");
            ImageVector var631 = BitChordIcons.INSTANCE.getPerson();
            String var659 = DesktopStrings.INSTANCE.get("d_made_for_you", "Made for You");
            boolean var674 = destination == DesktopDestination.LIBRARY && Intrinsics.areEqual(libraryShelf, "Made for You");
            var10003 = 0.0F;
            ComposerKt.sourceInformationMarkerStart(var227, 1662252641, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var284 = var227;
            invalid$iv = (boolean)0;
            $i$f$cache = 0;
            it$iv = var284.rememberedValue();
            var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               float var423 = 0.0F;
               boolean var445 = var674;
               String var465 = var659;
               ImageVector var485 = var631;
               int var509/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$12 */ = 0;
               Function0 var402 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$11$0;
               var631 = var485;
               var659 = var465;
               var674 = var445;
               var10003 = var423;
               Object value$iv = var402;
               var284.updateRememberedValue(value$iv);
               var690 = (Function0)value$iv;
            } else {
               var690 = (Function0)it$iv;
            }

            Function0 var251 = var690;
            ComposerKt.sourceInformationMarkerEnd(var227);
            var690 = var251;
            ComposerKt.sourceInformationMarkerStart(var227, 1662255998, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var285 = var227;
            invalid$iv = ($dirty & 29360128) == 8388608;
            $i$f$cache = 0;
            it$iv = var285.rememberedValue();
            var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10005 = it$iv;
            } else {
               Function0 var403 = var251;
               float var424 = var10003;
               boolean var446 = var674;
               String var466 = var659;
               ImageVector var486 = var631;
               int var511/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$13 */ = 0;
               Function0 var526 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$12$0;
               var631 = var486;
               var659 = var466;
               var674 = var446;
               var10003 = var424;
               var690 = var403;
               Object value$iv = var526;
               var285.updateRememberedValue(value$iv);
               var10005 = value$iv;
            }

            Function0 var252 = (Function0)var10005;
            ComposerKt.sourceInformationMarkerEnd(var227);
            DesktopAppKt.DesktopSidebarItem_jIwJxvA/* $VF was: DesktopSidebarItem-jIwJxvA */(var631, var659, var674, var10003, var690, var252, var227, 24576, 8);
            var227.endReplaceGroup();
         }

         State downloads$delegate = SnapshotStateKt.collectAsState(DesktopDownloadQueue.INSTANCE.getActive(), null, var227, 0, 1);
         String downloadsLabel = DesktopStrings.INSTANCE.get("downloads", "Downloads");
         if (!DesktopAppleSidebar$lambda$0(hidden$delegate).containsKey("dest:DOWNLOADS")) {
            var227.startReplaceGroup(1662263752);
            ComposerKt.sourceInformation(var227, "150@9188L67,150@9257L55,148@8944L368");
            ImageVector var632 = BitChordIcons.INSTANCE.getDownload();
            String var660 = DesktopAppleSidebar$lambda$3$1$13(downloads$delegate).isEmpty()
               ? downloadsLabel
               : downloadsLabel + " · " + DesktopAppleSidebar$lambda$3$1$13(downloads$delegate).size();
            boolean var675 = destination == DesktopDestination.DOWNLOADS;
            var10003 = DesktopAppKt.getDesktopLucideGlyph();
            ComposerKt.sourceInformationMarkerStart(var227, 1662271259, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var338 = var227;
            it$iv = var227.changed(downloadsLabel);
            var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object it$ivx = var338.rememberedValue();
            int var540/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            if (!it$iv && it$ivx != Composer.Companion.getEmpty()) {
               var690 = (Function0)it$ivx;
            } else {
               float var425 = var10003;
               boolean var447 = var675;
               String var467 = var660;
               ImageVector var487 = var632;
               int var547/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$14 */ = 0;
               Function0 var404 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$14$0;
               var632 = var487;
               var660 = var467;
               var675 = var447;
               var10003 = var425;
               Object value$iv = var404;
               var338.updateRememberedValue(value$iv);
               var690 = (Function0)value$iv;
            }

            Function0 var313 = var690;
            ComposerKt.sourceInformationMarkerEnd(var227);
            var690 = var313;
            ComposerKt.sourceInformationMarkerStart(var227, 1662273455, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var339 = var227;
            it$iv = ($dirty & 3670016) == 1048576;
            var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            it$ivx = var339.rememberedValue();
            var540/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            if (!it$iv && it$ivx != Composer.Companion.getEmpty()) {
               var10005 = it$ivx;
            } else {
               Function0 var405 = var313;
               float var426 = var10003;
               boolean var448 = var675;
               String var468 = var660;
               ImageVector var488 = var632;
               int var548/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$15 */ = 0;
               Function0 var527 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$15$0;
               var632 = var488;
               var660 = var468;
               var675 = var448;
               var10003 = var426;
               var690 = var405;
               Object value$iv = var527;
               var339.updateRememberedValue(value$iv);
               var10005 = value$iv;
            }

            Function0 var314 = (Function0)var10005;
            ComposerKt.sourceInformationMarkerEnd(var227);
            DesktopAppKt.DesktopSidebarItem_jIwJxvA/* $VF was: DesktopSidebarItem-jIwJxvA */(var632, var660, var675, var10003, var690, var314, var227, 3072, 0);
            var227.endReplaceGroup();
         } else {
            var227.startReplaceGroup(-9077590);
            var227.endReplaceGroup();
         }

         if (!DesktopAppleSidebar$lambda$0(hidden$delegate).containsKey("dest:LOCAL_MUSIC")) {
            var227.startReplaceGroup(1662276998);
            ComposerKt.sourceInformation(var227, "152@9512L91,152@9605L57,151@9360L302");
            ImageVector var633 = BitChordIcons.INSTANCE.getLibrary();
            String var661 = DesktopDestination.LOCAL_MUSIC.getLabel();
            boolean var676 = destination == DesktopDestination.LOCAL_MUSIC;
            var10003 = 0.0F;
            ComposerKt.sourceInformationMarkerStart(var227, 1662281651, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var340 = var227;
            it$iv = false;
            var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object it$ivx = var340.rememberedValue();
            int var542/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            if (it$ivx == Composer.Companion.getEmpty()) {
               float var427 = 0.0F;
               boolean var449 = var676;
               String var469 = var661;
               ImageVector var489 = var633;
               int var549/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$16 */ = 0;
               Function0 var406 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$16$0;
               var633 = var489;
               var661 = var469;
               var676 = var449;
               var10003 = var427;
               Object value$iv = var406;
               var340.updateRememberedValue(value$iv);
               var690 = (Function0)value$iv;
            } else {
               var690 = (Function0)it$ivx;
            }

            Function0 var315 = var690;
            ComposerKt.sourceInformationMarkerEnd(var227);
            var690 = var315;
            ComposerKt.sourceInformationMarkerStart(var227, 1662284593, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var341 = var227;
            it$iv = ($dirty & 3670016) == 1048576;
            var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            it$ivx = var341.rememberedValue();
            var542/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            if (!it$iv && it$ivx != Composer.Companion.getEmpty()) {
               var10005 = it$ivx;
            } else {
               Function0 var407 = var315;
               float var428 = var10003;
               boolean var450 = var676;
               String var470 = var661;
               ImageVector var490 = var633;
               int var551/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$17 */ = 0;
               Function0 var528 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$17$0;
               var633 = var490;
               var661 = var470;
               var676 = var450;
               var10003 = var428;
               var690 = var407;
               Object value$iv = var528;
               var341.updateRememberedValue(value$iv);
               var10005 = value$iv;
            }

            Function0 var316 = (Function0)var10005;
            ComposerKt.sourceInformationMarkerEnd(var227);
            DesktopAppKt.DesktopSidebarItem_jIwJxvA/* $VF was: DesktopSidebarItem-jIwJxvA */(var633, var661, var676, var10003, var690, var316, var227, 24576, 8);
            var227.endReplaceGroup();
         } else {
            var227.startReplaceGroup(-8730390);
            var227.endReplaceGroup();
         }

         var10000 = Modifier.Companion;
         invalid$iv = (boolean)24;
         $i$f$cache = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */(invalid$iv)), var227, 6
         );
         DesktopAppKt.DesktopSidebarSection(DesktopStrings.INSTANCE.get("playlists", "Playlists"), var227, 0);
         LazyListState playlistsState = LazyListStateKt.rememberLazyListState(0, 0, var227, 0, 3);
         AppleScrollbar_jvmKt.AppleScrollbarBox(
            playlistsState,
            ColumnScope.weight$default(
               $this$DesktopAppleSidebar_u24lambda_u243_u241, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), 1.0F, false, 2, null
            ),
            ComposableLambdaKt.rememberComposableLambda(1190642246, true, DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$18, var227, 54),
            var227,
            384
         );
         ComposerKt.sourceInformationMarkerEnd(var227);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         var209.endNode();
         ComposerKt.sourceInformationMarkerEnd(var209);
         ComposerKt.sourceInformationMarkerEnd(var195);
         ComposerKt.sourceInformationMarkerEnd(var180);
         var10000 = Modifier.Companion;
         $this$dp$ivxx = 8;
         $i$f$getDpxx = 0;
         var10000 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 0.0F, 0.0F, 13, null
         );
         double $this$dp$ivxxxx = 0.5;
         int $i$f$getDpxxxx = 0;
         DividerKt.HorizontalDivider_9IZ8Weo/* $VF was: HorizontalDivider-9IZ8Weo */(
            var10000,
            Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$ivxxxx),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.08F, 0.0F, 0.0F, 0.0F, 14, null
            ),
            $composerx,
            438,
            0
         );
         var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         $this$dp$ivxx = 20;
         $i$f$getDpxx = 0;
         var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
         $this$dp$ivxx = 12;
         $i$f$getDpxx = 0;
         var10002 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
         $this$dp$ivxx = 12;
         $i$f$getDpxx = 0;
         var10003 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
         $this$dp$ivxx = 20;
         $i$f$getDpxx = 0;
         Modifier var167 = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(
            var10000, var10001, var10002, var10003, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)
         );
         androidx.compose.ui.Alignment.Vertical var188 = Alignment.Companion.getCenterVertically();
         var180 = $composerx;
         $changed$ivxx = 390;
         $i$f$Columnx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var180, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         measurePolicy$ivx = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var188, var180, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3);
         var191 = var167;
         var193 = measurePolicy$ivx;
         var195 = var180;
         var197 = 112 & $changed$ivxx << 3;
         $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(var195, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var195, 0));
         localMap$iv$ivx = var195.getCurrentCompositionLocalMap();
         materialized$iv$ivx = ComposedModifierKt.materializeModifier(var195, var191);
         var207 = ComposeUiNode.Companion.getConstructor();
         var209 = var195;
         var211 = 6 | 896 & var197 << 6;
         $i$f$ReusableComposeNodex = 0;
         ComposerKt.sourceInformationMarkerStart(var209, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!(var209.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         var209.startReusableNode();
         if (var209.getInserting()) {
            var209.createNode(var207);
         } else {
            var209.useNode();
         }

         $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */(var209);
         var217/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, var193, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         var219 = 14 & var211 >> 6;
         $composer$ivxx = var209;
         var223/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         var225 = 6 | 112 & $changed$ivxx >> 6;
         var227 = $composer$ivxx;
         RowScope $this$DesktopAppleSidebar_u24lambda_u243_u242 = RowScopeInstance.INSTANCE;
         var231/* $VF was: $i$a$-Column-DesktopAppleChromeKt$DesktopAppleSidebar$2$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart(var227, -759684051, "C198@13293L28,203@13507L39,204@13593L25,205@13631L579:DesktopAppleChrome.kt#crriy5");
         if (signedIn) {
            var227.startReplaceGroup(-759711518);
            ComposerKt.sourceInformation(var227, "181@11939L46,180@11894L982");
            var10000 = RowScope.weight$default($this$DesktopAppleSidebar_u24lambda_u243_u242, Modifier.Companion, 1.0F, false, 2, null);
            $this$dp$ivxxx = 8;
            $i$f$getDpxxx = 0;
            var10000 = DesktopHoverKt.desktopHoverFill_uFdPcIQ/* $VF was: desktopHoverFill-uFdPcIQ */(
               var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx), 0.05F, var227, 432, 0
            );
            $this$dp$ivxxx = 8;
            $i$f$getDpxxx = 0;
            var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
               ClipKt.clip(
                  var10000,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
                  )
               ),
               false,
               null,
               null,
               null,
               onOpenAccounts,
               15,
               null
            );
            $this$dp$ivxxx = 4;
            $i$f$getDpxxx = 0;
            var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx);
            $this$dp$ivxxx = 6;
            $i$f$getDpxxx = 0;
            Modifier var258 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
               var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
            );
            androidx.compose.ui.Alignment.Vertical var319 = Alignment.Companion.getCenterVertically();
            Composer var343 = var227;
            it$iv = 384;
            var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               var343, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$ivx = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$ivxx = RowKt.rowMeasurePolicy(horizontalArrangement$ivx, var319, var343, 14 & it$iv >> 3 | 112 & it$iv >> 3);
            Modifier var429 = var258;
            MeasurePolicy var451 = measurePolicy$ivxx;
            Composer var471 = var343;
            int var491 = 112 & it$iv << 3;
            int $i$f$Layoutxx = 0;
            ComposerKt.sourceInformationMarkerStart(var471, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var471, 0));
            CompositionLocalMap localMap$iv$ivxx = var471.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier(var471, var429);
            Function0 var558 = ComposeUiNode.Companion.getConstructor();
            Composer var561 = var471;
            int var564 = 6 | 896 & var491 << 6;
            int $i$f$ReusableComposeNodexx = 0;
            ComposerKt.sourceInformationMarkerStart(var561, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var561.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var561.startReusableNode();
            if (var561.getInserting()) {
               var561.createNode(var558);
            } else {
               var561.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */(var561);
            int var573/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, var451, ComposeUiNode.Companion.getSetMeasurePolicy());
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
            int var576 = 14 & var564 >> 6;
            Composer $composer$ivxxx = var561;
            int var582/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int var585 = 6 | 112 & it$iv >> 6;
            Composer var588 = $composer$ivxxx;
            RowScope $this$DesktopAppleSidebar_u24lambda_u243_u242_u240 = RowScopeInstance.INSTANCE;
            int var594/* $VF was: $i$a$-Row-DesktopAppleChromeKt$DesktopAppleSidebar$2$3$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart(var588, -1398698875, "C185@12231L307,189@12559L177,190@12757L101:DesktopAppleChrome.kt#crriy5");
            var10000 = Modifier.Companion;
            int $this$dp$ivxxxxx = 28;
            int $i$f$getDpxxxxx = 0;
            Modifier var597 = ClipKt.clip(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx)),
               RoundedCornerShapeKt.getCircleShape()
            );
            Alignment var602 = Alignment.Companion.getCenter();
            Composer $i$f$getDpxxxxxx = var588;
            int $changed$ivxxx = 48;
            int $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               $i$f$getDpxxxxxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$iv = (boolean)0;
            MeasurePolicy measurePolicy$ivxxx = BoxKt.maybeCachedBoxMeasurePolicy(var602, propagateMinConstraints$iv);
            Modifier $i$f$getDpxxxxxxx = var597;
            MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivxxx;
            Composer $composer$iv$ivx = $i$f$getDpxxxxxx;
            int $changed$iv$ivx = 112 & $changed$ivxxx << 3;
            int $i$f$Layoutxxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
            CompositionLocalMap localMap$iv$ivxxx = $composer$iv$ivx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxxx = ComposedModifierKt.materializeModifier($composer$iv$ivx, $i$f$getDpxxxxxxx);
            Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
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
               $composer$iv$iv$ivx.createNode(factory$iv$iv$ivx);
            } else {
               $composer$iv$iv$ivx.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivxxx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivx);
            int var131/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxx, localMap$iv$ivxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxx, compositeKeyHash$iv$ivxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, materialized$iv$ivxxx, ComposeUiNode.Companion.getSetModifier());
            int $changed$ivxxxx = 14 & $changed$iv$iv$ivx >> 6;
            Composer $composer$ivxxxx = $composer$iv$iv$ivx;
            int var134/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxx = 6 | 112 & $changed$ivxxx >> 6;
            Composer $composerxx = $composer$ivxxxx;
            BoxScope $this$DesktopAppleSidebar_u24lambda_u243_u242_u240_u240 = BoxScopeInstance.INSTANCE;
            int var138/* $VF was: $i$a$-Box-DesktopAppleChromeKt$DesktopAppleSidebar$2$3$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, -2042704980, "C:DesktopAppleChrome.kt#crriy5");
            if (accountAvatar != null) {
               $composerxx.startReplaceGroup(72654362);
               ComposerKt.sourceInformation($composerxx, "186@12365L53");
               DesktopArtworkKt.DesktopArtwork(
                  accountAvatar, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), null, null, null, $composerxx, 48 | 14 & $dirty1 >> 9, 28
               );
               $composerxx.endReplaceGroup();
            } else {
               $composerxx.startReplaceGroup(72657033);
               ComposerKt.sourceInformation($composerxx, "187@12448L68");
               IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(
                  BitChordIcons.INSTANCE.getPersonCircle(), null, null, DesktopAppleArtistUiKt.getDesktopAppleSecondary(), $composerxx, 3120, 4
               );
               $composerxx.endReplaceGroup();
            }

            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($i$f$getDpxxxxxx);
            String var598 = DesktopStrings.INSTANCE.get("d_account", "Account");
            var10000 = RowScope.weight$default($this$DesktopAppleSidebar_u24lambda_u243_u242_u240, Modifier.Companion, 1.0F, false, 2, null);
            propagateMinConstraints$iv = (boolean)8;
            int $i$f$getDpxxxxxxxx = 0;
            Modifier var603 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var10000, Dp.constructor_impl/* $VF was: constructor-impl */(propagateMinConstraints$iv), 0.0F, 0.0F, 0.0F, 14, null
            );
            long var139 = TextUnitKt.getSp(13);
            FontWeight var608 = FontWeight.Companion.getMedium();
            long var141 = DesktopAppleArtistUiKt.getDesktopAppleText();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var598, var603, var141, null, var139, null, var608, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, var588, 1597824, 24576, 245672
            );
            ImageVector var599 = BitChordIcons.INSTANCE.getChevronRight();
            long var143 = DesktopAppleArtistUiKt.getDesktopAppleSecondary();
            var10000 = Modifier.Companion;
            $changed$ivxxx = 16;
            $i$f$Box = 0;
            Modifier var606 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($changed$ivxxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var599, null, var606, var143, var588, 3504, 0);
            ComposerKt.sourceInformationMarkerEnd(var588);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
            var561.endNode();
            ComposerKt.sourceInformationMarkerEnd(var561);
            ComposerKt.sourceInformationMarkerEnd(var471);
            ComposerKt.sourceInformationMarkerEnd(var343);
            var227.endReplaceGroup();
         } else {
            var227.startReplaceGroup(-758719208);
            ComposerKt.sourceInformation(var227, "193@12914L308,196@13239L27");
            var10000 = Modifier.Companion;
            $this$dp$ivxxx = 16;
            $i$f$getDpxxx = 0;
            var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
               BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
                  ClipKt.clip(
                     var10000,
                     RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                        Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
                     )
                  ),
                  DesktopAccentKt.getDesktopAccent(),
                  null,
                  2,
                  null
               ),
               false,
               null,
               null,
               null,
               onOpenAccounts,
               15,
               null
            );
            $this$dp$ivxxx = 14;
            $i$f$getDpxxx = 0;
            var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx);
            $this$dp$ivxxx = 5;
            $i$f$getDpxxx = 0;
            Modifier var262 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
               var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)
            );
            Composer var344 = var227;
            it$iv = 0;
            var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               var344, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            boolean propagateMinConstraints$iv = false;
            MeasurePolicy measurePolicy$ivxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
            Modifier var430 = var262;
            MeasurePolicy var452 = measurePolicy$ivxx;
            Composer var472 = var344;
            int var492 = 112 & it$iv << 3;
            int $i$f$Layoutxx = 0;
            ComposerKt.sourceInformationMarkerStart(var472, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var472, 0));
            CompositionLocalMap localMap$iv$ivxx = var472.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier(var472, var430);
            Function0 var559 = ComposeUiNode.Companion.getConstructor();
            Composer var562 = var472;
            int var565 = 6 | 896 & var492 << 6;
            int $i$f$ReusableComposeNodexx = 0;
            ComposerKt.sourceInformationMarkerStart(var562, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var562.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var562.startReusableNode();
            if (var562.getInserting()) {
               var562.createNode(var559);
            } else {
               var562.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */(var562);
            int var574/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, var452, ComposeUiNode.Companion.getSetMeasurePolicy());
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
            int var577 = 14 & var565 >> 6;
            Composer $composer$ivxxx = var562;
            int var583/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int var586 = 6 | 112 & it$iv >> 6;
            Composer var589 = $composer$ivxxx;
            BoxScope $this$DesktopAppleSidebar_u24lambda_u243_u242_u241 = BoxScopeInstance.INSTANCE;
            int var595/* $VF was: $i$a$-Box-DesktopAppleChromeKt$DesktopAppleSidebar$2$3$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart(var589, 938607472, "C194@13089L115:DesktopAppleChrome.kt#crriy5");
            String var600 = DesktopStrings.INSTANCE.get("sign_in", "Sign in");
            long var145 = TextUnitKt.getSp(13);
            FontWeight var610 = FontWeight.Companion.getSemiBold();
            long var147 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var600, null, var147, null, var145, null, var610, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, var589, 1597824, 0, 262058
            );
            ComposerKt.sourceInformationMarkerEnd(var589);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
            var562.endNode();
            ComposerKt.sourceInformationMarkerEnd(var562);
            ComposerKt.sourceInformationMarkerEnd(var472);
            ComposerKt.sourceInformationMarkerEnd(var344);
            SpacerKt.Spacer(RowScope.weight$default($this$DesktopAppleSidebar_u24lambda_u243_u242, Modifier.Companion, 1.0F, false, 2, null), var227, 0);
            var227.endReplaceGroup();
         }

         var10000 = Modifier.Companion;
         $this$dp$ivxxx = 8;
         $i$f$getDpxxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)), var227, 6
         );
         if (!inlineCaption) {
            var227.startReplaceGroup(-758273056);
            ComposerKt.sourceInformation(var227, "200@13372L43,201@13432L28");
            DesktopSidebarBackButton(canGoBack, onBack, var227, 14 & $dirty1 >> 15 | 112 & $dirty1 >> 15);
            var10000 = Modifier.Companion;
            $this$dp$ivxxx = 2;
            $i$f$getDpxxx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)), var227, 6
            );
            var227.endReplaceGroup();
         } else {
            var227.startReplaceGroup(-758157736);
            var227.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerStart(var227, -855739599, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer var321 = var227;
         boolean invalid$ivx = (boolean)0;
         it$iv = 0;
         var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var321.rememberedValue();
         int var410/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var648;
         if (var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var431/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebar$2$3$settingsHover$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            var321.updateRememberedValue(value$iv);
            var648 = value$iv;
         } else {
            var648 = var370/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         MutableInteractionSource var298 = (MutableInteractionSource)var648;
         ComposerKt.sourceInformationMarkerEnd(var227);
         MutableInteractionSource settingsHover = var298;
         State overSettings$delegate = HoverInteractionKt.collectIsHoveredAsState(settingsHover, var227, 6);
         Modifier var649 = Modifier.Companion;
         invalid$iv = (boolean)28;
         invalid$ivx = (boolean)0;
         var649 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var649, Dp.constructor_impl/* $VF was: constructor-impl */(invalid$iv));
         invalid$iv = (boolean)8;
         invalid$ivx = (boolean)0;
         Modifier var324 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            HoverableKt.hoverable$default(
               BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
                  ClipKt.clip(
                     var649,
                     RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                        Dp.constructor_impl/* $VF was: constructor-impl */(invalid$iv)
                     )
                  ),
                  !DesktopAppleSidebar$lambda$3$2$3(overSettings$delegate) && !settingsOpen
                     ? Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */()
                     : Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                        Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.05F, 0.0F, 0.0F, 0.0F, 14, null
                     ),
                  null,
                  2,
                  null
               ),
               settingsHover,
               false,
               2,
               null
            ),
            false,
            null,
            null,
            null,
            onOpenSettings,
            15,
            null
         );
         Alignment var348 = Alignment.Companion.getCenter();
         Composer var390 = var227;
         byte var411 = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            var390, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         it$iv = false;
         MeasurePolicy measurePolicy$ivxx = BoxKt.maybeCachedBoxMeasurePolicy(var348, (boolean)it$iv);
         Modifier var473 = var324;
         MeasurePolicy var493 = measurePolicy$ivxx;
         Composer var518 = var390;
         int var531 = 112 & var411 << 3;
         int $i$f$Layoutxx = 0;
         ComposerKt.sourceInformationMarkerStart(var518, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var518, 0));
         CompositionLocalMap localMap$iv$ivxx = var518.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier(var518, var473);
         Function0 var566 = ComposeUiNode.Companion.getConstructor();
         Composer var569 = var518;
         int var572 = 6 | 896 & var531 << 6;
         int $i$f$ReusableComposeNodexx = 0;
         ComposerKt.sourceInformationMarkerStart(var569, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!(var569.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         var569.startReusableNode();
         if (var569.getInserting()) {
            var569.createNode(var566);
         } else {
            var569.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */(var569);
         int var581/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, var493, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         int var584 = 14 & var572 >> 6;
         Composer $composer$ivxxx = var569;
         int var590/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int var593 = 6 | 112 & var411 >> 6;
         Composer var596 = $composer$ivxxx;
         BoxScope $this$DesktopAppleSidebar_u24lambda_u243_u242_u244 = BoxScopeInstance.INSTANCE;
         int var604/* $VF was: $i$a$-Box-DesktopAppleChromeKt$DesktopAppleSidebar$2$3$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart(var596, -332636203, "C211@13994L202:DesktopAppleChrome.kt#crriy5");
         ImageVector var607 = BitChordIcons.INSTANCE.getCogIcon();
         String var611 = DesktopDestination.SETTINGS.getLabel();
         long var617 = settingsOpen
            ? DesktopAccentKt.getDesktopAccent()
            : (
               DesktopAppleSidebar$lambda$3$2$3(overSettings$delegate)
                  ? DesktopAppleArtistUiKt.getDesktopAppleText()
                  : DesktopAppleArtistUiKt.getDesktopAppleSecondary()
            );
         var649 = Modifier.Companion;
         int $this$dp$ivxxxxx = 17;
         int $i$f$getDpxxxxx = 0;
         Modifier var616 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var649, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var607, var611, var616, var617, var596, 384, 0);
         ComposerKt.sourceInformationMarkerEnd(var596);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         var569.endNode();
         ComposerKt.sourceInformationMarkerEnd(var569);
         ComposerKt.sourceInformationMarkerEnd(var518);
         ComposerKt.sourceInformationMarkerEnd(var390);
         ComposerKt.sourceInformationMarkerEnd(var227);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         var209.endNode();
         ComposerKt.sourceInformationMarkerEnd(var209);
         ComposerKt.sourceInformationMarkerEnd(var195);
         ComposerKt.sourceInformationMarkerEnd(var180);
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

      ScopeUpdateScope var150 = $composer.endRestartGroup();
      if (var150 != null) {
         var150.updateScope(DesktopAppleChromeKt::DesktopAppleSidebar$lambda$4);
      }
   }

   @FunctionKeyMeta(key = 1013997300, startOffset = 14638, endOffset = 15036)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DesktopSidebarBackButton(boolean canGoBack, Function0<Unit> onBack, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1013997300);
      ComposerKt.sourceInformation($composer, "C(DesktopSidebarBackButton)N(canGoBack,onBack)226@14777L257,226@14713L321:DesktopAppleChrome.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(canGoBack) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onBack) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1013997300, $dirty, -1, "com.music.bitchord.desktop.DesktopSidebarBackButton (DesktopAppleChrome.kt:225)");
         }

         int $this$dp$iv = 28;
         int $i$f$getDp = 0;
         DesktopAppKt.DesktopToolbarButton_942rkJo/* $VF was: DesktopToolbarButton-942rkJo */(
            onBack,
            canGoBack,
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv),
            ComposableLambdaKt.rememberComposableLambda(-838284075, true, DesktopAppleChromeKt::DesktopSidebarBackButton$lambda$0, $composer, 54),
            $composer,
            3456 | 14 & $dirty >> 3 | 112 & $dirty << 3,
            0
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(DesktopAppleChromeKt::DesktopSidebarBackButton$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 869030329, startOffset = 15329, endOffset = 19803)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DesktopAppleSidebarRail(
      DesktopDestination destination,
      boolean settingsOpen,
      boolean signedIn,
      String accountAvatar,
      Map<String, String> hidden,
      Function1<? super DesktopDestination, Unit> onDestinationSelected,
      Function0<Unit> onOpenAllPlaylists,
      Function0<Unit> onOpenSettings,
      Function0<Unit> onOpenAccounts,
      Composer $composer,
      int $changed
   ) {
      $composer = $composer.startRestartGroup(869030329);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopAppleSidebarRail)N(destination,settingsOpen,signedIn,accountAvatar,hidden,onDestinationSelected,onOpenAllPlaylists,onOpenSettings,onOpenAccounts)254@15755L16,255@15776L4025:DesktopAppleChrome.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(destination.ordinal()) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(settingsOpen) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(signedIn) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(accountAvatar) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(hidden) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onDestinationSelected) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onOpenAllPlaylists) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onOpenSettings) ? 8388608 : 4194304;
      }

      if (($changed & 100663296) == 0) {
         $dirty |= $composer.changedInstance(onOpenAccounts) ? 67108864 : 33554432;
      }

      if ($composer.shouldExecute(($dirty & 38347923) != 38347922, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(869030329, $dirty, -1, "com.music.bitchord.desktop.DesktopAppleSidebarRail (DesktopAppleChrome.kt:252)");
         }

         boolean inlineCaption = DesktopPlatform.INSTANCE.getDrawsOwnWindowFrame();
         SnapshotStateKt.collectAsState(DesktopStrings.INSTANCE.getLanguage(), null, $composer, 0, 1);
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 72;
         int $i$f$getDp = 0;
         var10000 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            SizeKt.fillMaxHeight$default(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), 0.0F, 1, null
            ),
            ColorKt.Color(2569414184L),
            null,
            2,
            null
         );
         double $this$dp$ivx = 0.5;
         int $i$f$getDpx = 0;
         Modifier var140 = BorderKt.border_xT4_qwU$default/* $VF was: border-xT4_qwU$default */(
            var10000,
            Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$ivx),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.05F, 0.0F, 0.0F, 0.0F, 14, null
            ),
            null,
            4,
            null
         );
         Horizontal var142 = Alignment.Companion.getCenterHorizontally();
         Composer $composer$iv = $composer;
         short $changed$iv = 390;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, var142, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var140;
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
         int var33/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var36/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$DesktopAppleSidebarRail_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var40/* $VF was: $i$a$-Column-DesktopAppleChromeKt$DesktopAppleSidebarRail$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1291215915, "C267@16323L2001,301@18333L1462:DesktopAppleChrome.kt#crriy5");
         if (inlineCaption) {
            $composerx.startReplaceGroup(1291124402);
            ComposerKt.sourceInformation($composerx, "261@16031L213");
            var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            int $this$dp$ivxx = 40;
            int $i$f$getDpxx = 0;
            DesktopWindowChromeKt.DesktopTitleBarDragArea(
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)),
               null,
               ComposableSingletons$DesktopAppleChromeKt.INSTANCE.getLambda$1180025469$desktopApp(),
               $composerx,
               390,
               2
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(1291359785);
            ComposerKt.sourceInformation($composerx, "265@16274L30");
            var10000 = Modifier.Companion;
            int $this$dp$ivxx = 12;
            int $i$f$getDpxx = 0;
            SpacerKt.Spacer(
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
            );
            $composerx.endReplaceGroup();
         }

         var10000 = ColumnScope.weight$default(
            $this$DesktopAppleSidebarRail_u24lambda_u240, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), 1.0F, false, 2, null
         );
         int $this$dp$ivxx = 12;
         int $i$f$getDpxx = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
         $this$dp$ivxx = 4;
         $i$f$getDpxx = 0;
         Modifier var146 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)
         );
         $i$f$getDpxx = 4;
         int $i$f$getDpxxx = 0;
         Vertical var153 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxx));
         Horizontal var157 = Alignment.Companion.getCenterHorizontally();
         Composer $composer$ivxx = $composerx;
         short $changed$ivxx = 432;
         int $i$f$Columnx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(var153, var157, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3);
         Modifier modifier$iv$ivx = var146;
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
         int var61/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var64/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         ColumnScope $this$DesktopAppleSidebarRail_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var68/* $VF was: $i$a$-Column-DesktopAppleChromeKt$DesktopAppleSidebarRail$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx,
            326950282,
            "C272@16694L80,272@16574L200,275@16913L84,275@16787L210,278@17133L81,278@17010L204,281@17227L30,282@17375L52,282@17270L157:DesktopAppleChrome.kt#crriy5"
         );
         ImageVector var292 = BitChordIcons.INSTANCE.getSearch();
         String var306 = DesktopDestination.SEARCH.getLabel();
         boolean var10002 = destination == DesktopDestination.SEARCH;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1950211613, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer contentAlignment$iv = $composerxx;
         boolean invalid$iv = ($dirty & 458752) == 131072;
         int $i$f$cache = 0;
         Object it$iv = contentAlignment$iv.rememberedValue();
         int var73/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10003;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10003 = it$iv;
         } else {
            boolean var74 = var10002;
            String var75 = var306;
            ImageVector var76 = var292;
            int var77/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebarRail$1$1$1 */ = 0;
            Function0 var78 = DesktopAppleChromeKt::DesktopAppleSidebarRail$lambda$0$0$0$0;
            var292 = var76;
            var306 = var75;
            var10002 = var74;
            Object value$iv = var78;
            contentAlignment$iv.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         Function0 modifier$iv$ivxx = (Function0)var10003;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         DesktopSidebarRailItem(var292, var306, var10002, modifier$iv$ivxx, $composerxx, 0);
         ImageVector var293 = BitChordIcons.INSTANCE.getHome();
         String var307 = DesktopDestination.LISTEN_NOW.getLabel();
         var10002 = destination == DesktopDestination.LISTEN_NOW;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1950218625, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         contentAlignment$iv = $composerxx;
         invalid$iv = ($dirty & 458752) == 131072;
         $i$f$cache = 0;
         it$iv = contentAlignment$iv.rememberedValue();
         var73/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10003 = it$iv;
         } else {
            boolean var227 = var10002;
            String var234 = var307;
            ImageVector var241 = var293;
            int var248/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebarRail$1$1$2 */ = 0;
            Function0 var257 = DesktopAppleChromeKt::DesktopAppleSidebarRail$lambda$0$0$1$0;
            var293 = var241;
            var307 = var234;
            var10002 = var227;
            Object value$iv = var257;
            contentAlignment$iv.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         modifier$iv$ivxx = (Function0)var10003;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         DesktopSidebarRailItem(var293, var307, var10002, modifier$iv$ivxx, $composerxx, 0);
         ImageVector var294 = BitChordIcons.INSTANCE.getExplore();
         String var308 = DesktopDestination.EXPLORE.getLabel();
         var10002 = destination == DesktopDestination.EXPLORE;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1950225662, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         contentAlignment$iv = $composerxx;
         invalid$iv = ($dirty & 458752) == 131072;
         $i$f$cache = 0;
         it$iv = contentAlignment$iv.rememberedValue();
         var73/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10003 = it$iv;
         } else {
            boolean var228 = var10002;
            String var235 = var308;
            ImageVector var242 = var294;
            int var249/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebarRail$1$1$3 */ = 0;
            Function0 var258 = DesktopAppleChromeKt::DesktopAppleSidebarRail$lambda$0$0$2$0;
            var294 = var242;
            var308 = var235;
            var10002 = var228;
            Object value$iv = var258;
            contentAlignment$iv.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         modifier$iv$ivxx = (Function0)var10003;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         DesktopSidebarRailItem(var294, var308, var10002, modifier$iv$ivxx, $composerxx, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivxxx = 14;
         int $i$f$getDpxxxx = 0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)), $composerxx, 6
         );
         ImageVector var296 = BitChordIcons.INSTANCE.getLibrary();
         String var309 = DesktopStrings.INSTANCE.get("d_all_playlists", "All Playlists");
         var10002 = false;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1950233377, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         contentAlignment$iv = $composerxx;
         invalid$iv = ($dirty & 3670016) == 1048576;
         $i$f$cache = 0;
         it$iv = contentAlignment$iv.rememberedValue();
         var73/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10003 = it$iv;
         } else {
            boolean var229 = false;
            String var236 = var309;
            ImageVector var243 = var296;
            int var250/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebarRail$1$1$4 */ = 0;
            Function0 var259 = DesktopAppleChromeKt::DesktopAppleSidebarRail$lambda$0$0$3$0;
            var296 = var243;
            var309 = var236;
            var10002 = var229;
            Object value$iv = var259;
            contentAlignment$iv.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         modifier$iv$ivxx = (Function0)var10003;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         DesktopSidebarRailItem(var296, var309, var10002, modifier$iv$ivxx, $composerxx, 384);
         if (!hidden.containsKey("dest:HISTORY")) {
            $composerxx.startReplaceGroup(327793667);
            ComposerKt.sourceInformation($composerxx, "286@17610L89,286@17489L210");
            ImageVector var297 = BitChordIcons.INSTANCE.getClock();
            String var310 = DesktopDestination.HISTORY.getLabel();
            var10002 = destination == DesktopDestination.HISTORY;
            ComposerKt.sourceInformationMarkerStart($composerxx, 1950240934, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            contentAlignment$iv = $composerxx;
            invalid$iv = ($dirty & 458752) == 131072;
            $i$f$cache = 0;
            it$iv = contentAlignment$iv.rememberedValue();
            var73/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10003 = it$iv;
            } else {
               boolean var230 = var10002;
               String var237 = var310;
               ImageVector var244 = var297;
               int var251/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebarRail$1$1$5 */ = 0;
               Function0 var260 = DesktopAppleChromeKt::DesktopAppleSidebarRail$lambda$0$0$4$0;
               var297 = var244;
               var310 = var237;
               var10002 = var230;
               Object value$iv = var260;
               contentAlignment$iv.updateRememberedValue(value$iv);
               var10003 = value$iv;
            }

            modifier$iv$ivxx = (Function0)var10003;
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            DesktopSidebarRailItem(var297, var310, var10002, modifier$iv$ivxx, $composerxx, 0);
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(328026229);
            $composerxx.endReplaceGroup();
         }

         if (!hidden.containsKey("dest:DOWNLOADS")) {
            $composerxx.startReplaceGroup(328079642);
            ComposerKt.sourceInformation($composerxx, "291@17905L91,291@17777L219");
            ImageVector var298 = BitChordIcons.INSTANCE.getDownload();
            String var311 = DesktopDestination.DOWNLOADS.getLabel();
            var10002 = destination == DesktopDestination.DOWNLOADS;
            ComposerKt.sourceInformationMarkerStart($composerxx, 1950250376, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            contentAlignment$iv = $composerxx;
            invalid$iv = ($dirty & 458752) == 131072;
            $i$f$cache = 0;
            it$iv = contentAlignment$iv.rememberedValue();
            var73/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10003 = it$iv;
            } else {
               boolean var231 = var10002;
               String var238 = var311;
               ImageVector var245 = var298;
               int var252/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebarRail$1$1$6 */ = 0;
               Function0 var261 = DesktopAppleChromeKt::DesktopAppleSidebarRail$lambda$0$0$5$0;
               var298 = var245;
               var311 = var238;
               var10002 = var231;
               Object value$iv = var261;
               contentAlignment$iv.updateRememberedValue(value$iv);
               var10003 = value$iv;
            }

            modifier$iv$ivxx = (Function0)var10003;
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            DesktopSidebarRailItem(var298, var311, var10002, modifier$iv$ivxx, $composerxx, 0);
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(328320853);
            $composerxx.endReplaceGroup();
         }

         if (!hidden.containsKey("dest:LOCAL_MUSIC")) {
            $composerxx.startReplaceGroup(328376405);
            ComposerKt.sourceInformation($composerxx, "296@18207L93,296@18076L224");
            ImageVector var299 = BitChordIcons.INSTANCE.getLibrary();
            String var312 = DesktopDestination.LOCAL_MUSIC.getLabel();
            var10002 = destination == DesktopDestination.LOCAL_MUSIC;
            ComposerKt.sourceInformationMarkerStart($composerxx, 1950260042, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            contentAlignment$iv = $composerxx;
            invalid$iv = ($dirty & 458752) == 131072;
            $i$f$cache = 0;
            it$iv = contentAlignment$iv.rememberedValue();
            var73/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10003 = it$iv;
            } else {
               boolean var232 = var10002;
               String var239 = var312;
               ImageVector var246 = var299;
               int var253/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebarRail$1$1$7 */ = 0;
               Function0 var262 = DesktopAppleChromeKt::DesktopAppleSidebarRail$lambda$0$0$6$0;
               var299 = var246;
               var312 = var239;
               var10002 = var232;
               Object value$iv = var262;
               contentAlignment$iv.updateRememberedValue(value$iv);
               var10003 = value$iv;
            }

            modifier$iv$ivxx = (Function0)var10003;
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            DesktopSidebarRailItem(var299, var312, var10002, modifier$iv$ivxx, $composerxx, 0);
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(328622421);
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         var10000 = Modifier.Companion;
         $this$dp$ivxx = 14;
         $i$f$getDpxx = 0;
         Modifier var148 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 7, null
         );
         $i$f$getDpxx = 4;
         $i$f$getDpxxx = 0;
         Vertical var156 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxx));
         Horizontal var159 = Alignment.Companion.getCenterHorizontally();
         $composer$ivxx = $composerx;
         $changed$ivxx = 438;
         $i$f$Columnx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         measurePolicy$ivx = ColumnKt.columnMeasurePolicy(var156, var159, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3);
         modifier$iv$ivx = var148;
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
         var61/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         $composer$ivxxx = $composer$iv$iv$ivx;
         var64/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         $changedxx = 6 | 112 & $changed$ivxx >> 6;
         $composerxx = $composer$ivxxx;
         $this$DesktopAppleSidebarRail_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         var68/* $VF was: $i$a$-Column-DesktopAppleChromeKt$DesktopAppleSidebarRail$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, -883765011, "C310@18723L48,306@18537L234,311@18784L110,312@18907L878:DesktopAppleChrome.kt#crriy5"
         );
         ImageVector var301 = BitChordIcons.INSTANCE.getChevronRight();
         String var313 = DesktopStrings.INSTANCE.get("d_expand_sidebar", "Expand sidebar");
         var10002 = false;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1275429786, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         contentAlignment$iv = $composerxx;
         invalid$iv = false;
         $i$f$cache = 0;
         it$iv = contentAlignment$iv.rememberedValue();
         var73/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            boolean var233 = false;
            String var240 = var313;
            ImageVector var247 = var301;
            int var254/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebarRail$1$2$1 */ = 0;
            Function0 var263 = DesktopAppleChromeKt::DesktopAppleSidebarRail$lambda$0$1$0$0;
            var301 = var247;
            var313 = var240;
            var10002 = var233;
            Object value$iv = var263;
            contentAlignment$iv.updateRememberedValue(value$iv);
            var10003 = value$iv;
         } else {
            var10003 = it$iv;
         }

         Function0 var270 = (Function0)var10003;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         DesktopSidebarRailItem(var301, var313, var10002, var270, $composerxx, 3456);
         DesktopSidebarRailItem(
            BitChordIcons.INSTANCE.getCogIcon(),
            DesktopDestination.SETTINGS.getLabel(),
            settingsOpen,
            onOpenSettings,
            $composerxx,
            896 & $dirty << 3 | 7168 & $dirty >> 12
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivxxxx = 42;
         int $i$f$getDpxxxxx = 0;
         Modifier var272 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            ClipKt.clip(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)),
               RoundedCornerShapeKt.getCircleShape()
            ),
            false,
            null,
            null,
            null,
            onOpenAccounts,
            15,
            null
         );
         Alignment var194 = Alignment.Companion.getCenter();
         Composer var210 = $composerxx;
         it$iv = 48;
         var73/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var210, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         invalid$iv = false;
         MeasurePolicy measurePolicy$ivxx = BoxKt.maybeCachedBoxMeasurePolicy(var194, invalid$iv);
         Modifier var280 = var272;
         MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
         Composer $composer$iv$ivxx = var210;
         int $changed$iv$ivxx = 112 & it$iv << 3;
         int $i$f$Layoutxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxx, 0));
         CompositionLocalMap localMap$iv$ivxx = $composer$iv$ivxx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier($composer$iv$ivxx, var280);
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
         int var93/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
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
         int var96/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxxx = 6 | 112 & it$iv >> 6;
         Composer $composerxxx = $composer$ivxxxx;
         BoxScope $this$DesktopAppleSidebarRail_u24lambda_u240_u241_u241 = BoxScopeInstance.INSTANCE;
         int var100/* $VF was: $i$a$-Box-DesktopAppleChromeKt$DesktopAppleSidebarRail$1$2$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, -1333422615, "C:DesktopAppleChrome.kt#crriy5");
         if (signedIn) {
            $composerxxx.startReplaceGroup(-1333418245);
            ComposerKt.sourceInformation($composerxxx, "317@19125L335");
            var10000 = Modifier.Companion;
            int $this$dp$ivxxxxx = 26;
            int $i$f$getDpxxxxxx = 0;
            Modifier var281 = ClipKt.clip(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx)),
               RoundedCornerShapeKt.getCircleShape()
            );
            Alignment var283 = Alignment.Companion.getCenter();
            Composer $composer$ivxxxxx = $composerxxx;
            int $changed$ivxxxxx = 48;
            int $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxxxxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$iv = false;
            MeasurePolicy measurePolicy$ivxxx = BoxKt.maybeCachedBoxMeasurePolicy(var283, propagateMinConstraints$iv);
            Modifier modifier$iv$ivxxx = var281;
            MeasurePolicy measurePolicy$iv$ivxxx = measurePolicy$ivxxx;
            Composer $composer$iv$ivxxx = $composer$ivxxxxx;
            int $changed$iv$ivxxx = 112 & $changed$ivxxxxx << 3;
            int $i$f$Layoutxxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$ivxxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxxx, 0));
            CompositionLocalMap localMap$iv$ivxxx = $composer$iv$ivxxx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxxx = ComposedModifierKt.materializeModifier($composer$iv$ivxxx, modifier$iv$ivxxx);
            Function0 factory$iv$iv$ivxxx = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$ivxxx = $composer$iv$ivxxx;
            int $changed$iv$iv$ivxxx = 6 | 896 & $changed$iv$ivxxx << 6;
            int $i$f$ReusableComposeNodexxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$iv$ivxxx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
            );
            if (!($composer$iv$iv$ivxxx.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            $composer$iv$iv$ivxxx.startReusableNode();
            if ($composer$iv$iv$ivxxx.getInserting()) {
               $composer$iv$iv$ivxxx.createNode(factory$iv$iv$ivxxx);
            } else {
               $composer$iv$iv$ivxxx.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivxxx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivxxx);
            int var121/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, measurePolicy$iv$ivxxx, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxx, localMap$iv$ivxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxx, compositeKeyHash$iv$ivxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, materialized$iv$ivxxx, ComposeUiNode.Companion.getSetModifier());
            int $changed$ivxxxxxx = 14 & $changed$iv$iv$ivxxx >> 6;
            Composer $composer$ivxxxxxx = $composer$iv$iv$ivxxx;
            int var124/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxxxx = 6 | 112 & $changed$ivxxxxx >> 6;
            Composer $composerxxxx = $composer$ivxxxxxx;
            BoxScope $this$DesktopAppleSidebarRail_u24lambda_u240_u241_u241_u240 = BoxScopeInstance.INSTANCE;
            int var128/* $VF was: $i$a$-Box-DesktopAppleChromeKt$DesktopAppleSidebarRail$1$2$2$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxxxx, -607797914, "C:DesktopAppleChrome.kt#crriy5");
            if (accountAvatar != null) {
               $composerxxxx.startReplaceGroup(1504414980);
               ComposerKt.sourceInformation($composerxxxx, "318@19259L53");
               DesktopArtworkKt.DesktopArtwork(
                  accountAvatar, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), null, null, null, $composerxxxx, 48 | 14 & $dirty >> 9, 28
               );
               $composerxxxx.endReplaceGroup();
            } else {
               $composerxxxx.startReplaceGroup(-607692205);
               ComposerKt.sourceInformation($composerxxxx, "319@19342L96");
               ImageVector var129 = BitChordIcons.INSTANCE.getPersonCircle();
               long var130 = DesktopAppKt.getDesktopSecondary();
               var10000 = Modifier.Companion;
               int $this$dp$ivxxxxxx = 24;
               int $i$f$getDpxxxxxxx = 0;
               Modifier var134 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxx));
               IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var129, null, var134, var130, $composerxxxx, 3504, 0);
               $composerxxxx.endReplaceGroup();
            }

            ComposerKt.sourceInformationMarkerEnd($composerxxxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxxx);
            $composer$iv$iv$ivxxx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxxx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxx);
            $composerxxx.endReplaceGroup();
         } else {
            $composerxxx.startReplaceGroup(-1333022437);
            ComposerKt.sourceInformation($composerxxx, "322@19506L247");
            ImageVector var282 = BitChordIcons.INSTANCE.getPersonCircle();
            String var284 = DesktopStrings.INSTANCE.get("sign_in", "Sign in");
            long var135 = DesktopAppKt.getDesktopSecondary();
            var10000 = Modifier.Companion;
            int $this$dp$ivxxxxx = 22;
            int $i$f$getDpxxxxxx = 0;
            Modifier var285 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var282, var284, var285, var135, $composerxxx, 3456, 0);
            $composerxxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd(var210);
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

      ScopeUpdateScope var138 = $composer.endRestartGroup();
      if (var138 != null) {
         var138.updateScope(DesktopAppleChromeKt::DesktopAppleSidebarRail$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -651574997, startOffset = 19927, endOffset = 20520)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DesktopSidebarRailItem(ImageVector icon, String label, boolean selected, Function0<Unit> onClick, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-651574997);
      ComposerKt.sourceInformation($composer, "C(DesktopSidebarRailItem)N(icon,label,selected,onClick)345@20113L47,342@20053L465:DesktopAppleChrome.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(icon) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(label) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(selected) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-651574997, $dirty, -1, "com.music.bitchord.desktop.DesktopSidebarRailItem (DesktopAppleChrome.kt:341)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 42;
         int $i$f$getDp = 0;
         var10000 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         $this$dp$iv = 10;
         $i$f$getDp = 0;
         var10000 = DesktopHoverKt.desktopHoverFill_uFdPcIQ/* $VF was: desktopHoverFill-uFdPcIQ */(
            var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.05F, $composer, 438, 0
         );
         $this$dp$iv = 10;
         $i$f$getDp = 0;
         Modifier var43 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  var10000,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
                  )
               ),
               selected
                  ? Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.06F, 0.0F, 0.0F, 0.0F, 14, null
                  )
                  : Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */(),
               null,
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
         Alignment var46 = Alignment.Companion.getCenter();
         Composer $composer$iv = $composer;
         byte $changed$iv = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var46, propagateMinConstraints$iv);
         Modifier modifier$iv$iv = var43;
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
         BoxScope $this$DesktopSidebarRailItem_u24lambda_u240 = BoxScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Box-DesktopAppleChromeKt$DesktopSidebarRailItem$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1624973870, "C351@20404L108:DesktopAppleChrome.kt#crriy5");
         long var35 = selected ? DesktopAccentKt.getDesktopAccent() : DesktopAppKt.getDesktopSecondary();
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 21;
         int $i$f$getDpx = 0;
         Modifier var39 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(icon, label, var39, var35, $composerx, 384 | 14 & $dirty | 112 & $dirty, 0);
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

      ScopeUpdateScope var50 = $composer.endRestartGroup();
      if (var50 != null) {
         var50.updateScope(DesktopAppleChromeKt::DesktopSidebarRailItem$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -1608266246, startOffset = 20543, endOffset = 31888)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopAppleFloatingPlayer(
      @Nullable Song song,
      boolean isPlaying,
      boolean isLoading,
      boolean previousEnabled,
      float progress,
      long positionMs,
      long durationMs,
      float volume,
      boolean shuffle,
      @NotNull DesktopRepeatMode repeatMode,
      boolean liked,
      @Nullable Function0<Unit> onToggleLike,
      @NotNull Function0<Unit> onPlayPause,
      @NotNull Function0<Unit> onPrevious,
      @NotNull Function0<Unit> onNext,
      @NotNull Function1<? super Boolean, Unit> onShuffleChange,
      @NotNull Function1<? super DesktopRepeatMode, Unit> onRepeatModeChange,
      @NotNull Function1<? super Long, Unit> onSeek,
      @NotNull Function0<Unit> onOpenNowPlaying,
      @NotNull Function0<Unit> onOpenLyrics,
      @NotNull Function0<Unit> onOpenQueue,
      @NotNull Function1<? super Float, Unit> onVolumeChange,
      @NotNull Function0<Unit> onOpenAudioOutput,
      @Nullable DesktopSidePanel sidePanel,
      boolean liveRadio,
      @NotNull Function0<Unit> onStopRadio,
      @Nullable Composer $composer,
      int $changed,
      int $changed1,
      int $changed2
   ) {
      Intrinsics.checkNotNullParameter(repeatMode, "repeatMode");
      Intrinsics.checkNotNullParameter(onPlayPause, "onPlayPause");
      Intrinsics.checkNotNullParameter(onPrevious, "onPrevious");
      Intrinsics.checkNotNullParameter(onNext, "onNext");
      Intrinsics.checkNotNullParameter(onShuffleChange, "onShuffleChange");
      Intrinsics.checkNotNullParameter(onRepeatModeChange, "onRepeatModeChange");
      Intrinsics.checkNotNullParameter(onSeek, "onSeek");
      Intrinsics.checkNotNullParameter(onOpenNowPlaying, "onOpenNowPlaying");
      Intrinsics.checkNotNullParameter(onOpenLyrics, "onOpenLyrics");
      Intrinsics.checkNotNullParameter(onOpenQueue, "onOpenQueue");
      Intrinsics.checkNotNullParameter(onVolumeChange, "onVolumeChange");
      Intrinsics.checkNotNullParameter(onOpenAudioOutput, "onOpenAudioOutput");
      Intrinsics.checkNotNullParameter(onStopRadio, "onStopRadio");
      $composer = $composer.startRestartGroup(-1608266246);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopAppleFloatingPlayer)N(song,isPlaying,isLoading,previousEnabled,progress,positionMs,durationMs,volume,shuffle,repeatMode,liked,onToggleLike,onPlayPause,onPrevious,onNext,onShuffleChange,onRepeatModeChange,onSeek,onOpenNowPlaying,onOpenLyrics,onOpenQueue,onVolumeChange,onOpenAudioOutput,sidePanel,liveRadio,onStopRadio)384@21377L16,385@21430L18,385@21413L65,386@21506L30,387@21559L34,389@21707L16,390@21821L10065,390@21728L10158:DesktopAppleChrome.kt#crriy5"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      int $dirty2 = $changed2;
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
         $dirty |= $composer.changed(previousEnabled) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(progress) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(positionMs) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(durationMs) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(volume) ? 8388608 : 4194304;
      }

      if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(shuffle) ? 67108864 : 33554432;
      }

      if (($changed & 805306368) == 0) {
         $dirty |= $composer.changed(repeatMode.ordinal()) ? 536870912 : 268435456;
      }

      if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changed(liked) ? 4 : 2;
      }

      if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changedInstance(onToggleLike) ? 32 : 16;
      }

      if (($changed1 & 384) == 0) {
         $dirty1 |= $composer.changedInstance(onPlayPause) ? 256 : 128;
      }

      if (($changed1 & 3072) == 0) {
         $dirty1 |= $composer.changedInstance(onPrevious) ? 2048 : 1024;
      }

      if (($changed1 & 24576) == 0) {
         $dirty1 |= $composer.changedInstance(onNext) ? 16384 : 8192;
      }

      if (($changed1 & 196608) == 0) {
         $dirty1 |= $composer.changedInstance(onShuffleChange) ? 131072 : 65536;
      }

      if (($changed1 & 1572864) == 0) {
         $dirty1 |= $composer.changedInstance(onRepeatModeChange) ? 1048576 : 524288;
      }

      if (($changed1 & 12582912) == 0) {
         $dirty1 |= $composer.changedInstance(onSeek) ? 8388608 : 4194304;
      }

      if (($changed1 & 100663296) == 0) {
         $dirty1 |= $composer.changedInstance(onOpenNowPlaying) ? 67108864 : 33554432;
      }

      if (($changed1 & 805306368) == 0) {
         $dirty1 |= $composer.changedInstance(onOpenLyrics) ? 536870912 : 268435456;
      }

      if (($changed2 & 6) == 0) {
         $dirty2 |= $composer.changedInstance(onOpenQueue) ? 4 : 2;
      }

      if (($changed2 & 48) == 0) {
         $dirty2 |= $composer.changedInstance(onVolumeChange) ? 32 : 16;
      }

      if (($changed2 & 384) == 0) {
         $dirty2 |= $composer.changedInstance(onOpenAudioOutput) ? 256 : 128;
      }

      if (($changed2 & 3072) == 0) {
         $dirty2 |= $composer.changed(sidePanel == null ? -1 : sidePanel.ordinal()) ? 2048 : 1024;
      }

      if (($changed2 & 24576) == 0) {
         $dirty2 |= $composer.changed(liveRadio) ? 16384 : 8192;
      }

      if (($changed2 & 196608) == 0) {
         $dirty2 |= $composer.changedInstance(onStopRadio) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 306783379) != 306783378 || ($dirty2 & 74899) != 74898, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1608266246, $dirty, $dirty1, "com.music.bitchord.desktop.DesktopAppleFloatingPlayer (DesktopAppleChrome.kt:383)");
         }

         State mixBlend = SnapshotStateKt.collectAsState(DesktopPlayerSettings.INSTANCE.getSmartMixBlend(), null, $composer, 0, 1);
         ComposerKt.sourceInformationMarkerStart($composer, 644392556, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer volumeMenu$delegate = $composer;
         boolean invalid$iv = $composer.changed(mixBlend);
         int $i$f$cache = 0;
         Object it$iv = volumeMenu$delegate.rememberedValue();
         int var42/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var43/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$mixPulse$1 */ = 0;
            Object value$iv = DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$0$0;
            volumeMenu$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         Function0 currentProgress$delegate = (Function0)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MixPulse mixPulse = ThinSliderKt.rememberMixPulse(currentProgress$delegate, true, true, $composer, 432, 0);
         State currentProgress$delegatex = SnapshotStateKt.rememberUpdatedState(progress, $composer, 14 & $dirty >> 12);
         ComposerKt.sourceInformationMarkerStart($composer, 644396700, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer var52 = $composer;
         it$iv = false;
         var42/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object it$ivx = var52.rememberedValue();
         int var58/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (it$ivx == Composer.Companion.getEmpty()) {
            int var45/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$volumeMenu$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            var52.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$ivx;
         }

         MutableState var49 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState volumeMenu$delegatex = var49;
         SnapshotStateKt.collectAsState(DesktopStrings.INSTANCE.getLanguage(), null, $composer, 0, 1);
         Modifier var61 = Modifier.Companion;
         invalid$iv = (boolean)668;
         $i$f$cache = 0;
         var61 = SizeKt.fillMaxWidth$default(
            SizeKt.widthIn_VpY3zN4$default/* $VF was: widthIn-VpY3zN4$default */(
               var61, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */(invalid$iv), 1, null
            ),
            0.0F,
            1,
            null
         );
         invalid$iv = (boolean)6;
         $i$f$cache = 0;
         BoxWithConstraintsKt.BoxWithConstraints(
            PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               var61, Dp.constructor_impl/* $VF was: constructor-impl */(invalid$iv), 0.0F, 2, null
            ),
            null,
            false,
            ComposableLambdaKt.rememberComposableLambda(-1141690800, true, DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5, $composer, 54),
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

      ScopeUpdateScope var63 = $composer.endRestartGroup();
      if (var63 != null) {
         var63.updateScope(DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$6);
      }
   }

   @FunctionKeyMeta(key = -311751483, startOffset = 31984, endOffset = 32401)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   private static final void PillTransportButton(
      Function0<Unit> onClick,
      boolean enabled,
      Modifier modifier,
      Function2<? super Composer, ? super Integer, Unit> content,
      Composer $composer,
      int $changed,
      int var6
   ) {
      $composer = $composer.startRestartGroup(-311751483);
      ComposerKt.sourceInformation(
         $composer, "C(PillTransportButton)N(onClick,enabled,modifier,content)545@32235L37,543@32143L256:DesktopAppleChrome.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 4 : 2;
      }

      if ((var6 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(enabled) ? 32 : 16;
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
         if ((var6 & 2) != 0) {
            enabled = true;
         }

         if ((var6 & 4) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-311751483, $dirty, -1, "com.music.bitchord.desktop.PillTransportButton (DesktopAppleChrome.kt:542)");
         }

         int $this$dp$iv = 28;
         int $i$f$getDp = 0;
         Modifier var10000 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(modifier, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         $this$dp$iv = 6;
         $i$f$getDp = 0;
         var10000 = ClipKt.clip(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         ComposerKt.sourceInformationMarkerStart($composer, 1054543626, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer var42 = $composer;
         boolean invalid$iv = ($dirty & 112) == 32;
         int $i$f$cache = 0;
         Object it$iv = var42.rememberedValue();
         int var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var52;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var52 = (Function1)it$iv;
         } else {
            Modifier var36 = var10000;
            int var14/* $VF was: $i$a$-cache-DesktopAppleChromeKt$PillTransportButton$1 */ = 0;
            var52 = DesktopAppleChromeKt::PillTransportButton$lambda$0$0;
            var10000 = var36;
            Object value$iv = var52;
            var42.updateRememberedValue(value$iv);
            var52 = (Function1)value$iv;
         }

         Function1 var39 = var52;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var40 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            GraphicsLayerModifierKt.graphicsLayer(var10000, var39), enabled, null, null, null, onClick, 14, null
         );
         Alignment var43 = Alignment.Companion.getCenter();
         Composer var45 = $composer;
         it$iv = 48;
         var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var45, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         invalid$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var43, invalid$iv);
         Modifier var49 = var40;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var45;
         int $changed$iv$iv = 112 & it$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var49);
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
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$PillTransportButton_u24lambda_u241 = BoxScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Box-DesktopAppleChromeKt$PillTransportButton$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1177466927, "C548@32388L9:DesktopAppleChrome.kt#crriy5");
         content.invoke($composerx, 14 & $dirty >> 9);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var45);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var51 = $composer.endRestartGroup();
      if (var51 != null) {
         var51.updateScope(DesktopAppleChromeKt::PillTransportButton$lambda$2);
      }
   }

   @FunctionKeyMeta(key = -1809697472, startOffset = 32517, endOffset = 32938)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   private static final void PillActionButton(
      Function0<Unit> onClick,
      boolean enabled,
      Modifier modifier,
      Function2<? super Composer, ? super Integer, Unit> content,
      Composer $composer,
      int $changed,
      int var6
   ) {
      $composer = $composer.startRestartGroup(-1809697472);
      ComposerKt.sourceInformation($composer, "C(PillActionButton)N(onClick,enabled,modifier,content)561@32772L37,559@32673L263:DesktopAppleChrome.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 4 : 2;
      }

      if ((var6 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(enabled) ? 32 : 16;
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
         if ((var6 & 2) != 0) {
            enabled = true;
         }

         if ((var6 & 4) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1809697472, $dirty, -1, "com.music.bitchord.desktop.PillActionButton (DesktopAppleChrome.kt:558)");
         }

         int $this$dp$iv = 24;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 28;
         $i$f$getDp = 0;
         Modifier var10000 = SizeKt.size_VpY3zN4/* $VF was: size-VpY3zN4 */(modifier, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         $this$dp$iv = 4;
         $i$f$getDp = 0;
         var10000 = ClipKt.clip(
            var10000,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            )
         );
         ComposerKt.sourceInformationMarkerStart($composer, 342492485, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer var44 = $composer;
         boolean invalid$iv = ($dirty & 112) == 32;
         int $i$f$cache = 0;
         Object it$iv = var44.rememberedValue();
         int var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var55;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var55 = (Function1)it$iv;
         } else {
            Modifier var36 = var10000;
            int var14/* $VF was: $i$a$-cache-DesktopAppleChromeKt$PillActionButton$1 */ = 0;
            var55 = DesktopAppleChromeKt::PillActionButton$lambda$0$0;
            var10000 = var36;
            Object value$iv = var55;
            var44.updateRememberedValue(value$iv);
            var55 = (Function1)value$iv;
         }

         Function1 var40 = var55;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var41 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            GraphicsLayerModifierKt.graphicsLayer(var10000, var40), enabled, null, null, null, onClick, 14, null
         );
         Alignment var45 = Alignment.Companion.getCenter();
         Composer var47 = $composer;
         it$iv = 48;
         var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var47, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         invalid$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var45, invalid$iv);
         Modifier var51 = var41;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var47;
         int $changed$iv$iv = 112 & it$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var51);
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
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$PillActionButton_u24lambda_u241 = BoxScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Box-DesktopAppleChromeKt$PillActionButton$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -722577504, "C564@32925L9:DesktopAppleChrome.kt#crriy5");
         content.invoke($composerx, 14 & $dirty >> 9);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var47);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var53 = $composer.endRestartGroup();
      if (var53 != null) {
         var53.updateScope(DesktopAppleChromeKt::PillActionButton$lambda$2);
      }
   }

   @FunctionKeyMeta(key = -528793376, startOffset = 32960, endOffset = 40855)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void MiniPlayerLcd(
      final Song song,
      Function0<Float> progress,
      MixPulse mixPulse,
      final long durationMs,
      long positionMs,
      final boolean seekable,
      final Function1<? super Long, Unit> onSeek,
      Function0<Unit> onOpenNowPlaying,
      Modifier modifier,
      Composer $composer,
      int $changed,
      int var13
   ) {
      $composer = $composer.startRestartGroup(-528793376);
      ComposerKt.sourceInformation(
         $composer,
         "C(MiniPlayerLcd)N(song,progress,mixPulse,durationMs,positionMs,seekable,onSeek,onOpenNowPlaying,modifier)579@33265L39,580@33337L25,581@33380L41,582@33450L16,584@33545L78,587@33793L39,588@33865L25,589@33909L79,590@33993L6860:DesktopAppleChrome.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(progress) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(mixPulse) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(durationMs) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(positionMs) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(seekable) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onSeek) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onOpenNowPlaying) ? 8388608 : 4194304;
      }

      if ((var13 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(modifier) ? 67108864 : 33554432;
      }

      if ($composer.shouldExecute(($dirty & 38347923) != 38347922, $dirty & 1)) {
         if ((var13 & 256) != 0) {
            modifier = Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-528793376, $dirty, -1, "com.music.bitchord.desktop.MiniPlayerLcd (DesktopAppleChrome.kt:578)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -1364283609, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer scrub$delegate = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = scrub$delegate.rememberedValue();
         int var21/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var22/* $VF was: $i$a$-cache-DesktopAppleChromeKt$MiniPlayerLcd$stripHover$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            scrub$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableInteractionSource overStrip$delegate = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableInteractionSource stripHover = overStrip$delegate;
         State overStrip$delegatex = HoverInteractionKt.collectIsHoveredAsState(stripHover, $composer, 6);
         ComposerKt.sourceInformationMarkerStart($composer, -1364279927, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer var182 = $composer;
         it$iv = false;
         var21/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object it$ivx = var182.rememberedValue();
         int var23/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (it$ivx == Composer.Companion.getEmpty()) {
            int var24/* $VF was: $i$a$-cache-DesktopAppleChromeKt$MiniPlayerLcd$scrub$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            var182.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$ivx;
         }

         MutableState var180 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState scrub$delegatex = var180;
         SnapshotStateKt.collectAsState(DesktopStrings.INSTANCE.getLanguage(), null, $composer, 0, 1);
         invalid$iv = seekable && (MiniPlayerLcd$lambda$1(overStrip$delegatex) || MiniPlayerLcd$lambda$3(scrub$delegatex) != null);
         State focus$delegate = AnimateAsStateKt.animateFloatAsState(
            invalid$iv ? 1.0F : 0.0F, AnimationSpecKt.tween$default(100, 0, null, 6, null), 0.0F, "lcdScrub", null, $composer, 3120, 20
         );
         ComposerKt.sourceInformationMarkerStart($composer, -1364266713, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         it$ivx = $composer;
         boolean invalid$ivx = (boolean)0;
         int $i$f$cachex = 0;
         Object it$ivxx = it$ivx.rememberedValue();
         int var26/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (it$ivxx == Composer.Companion.getEmpty()) {
            int var27/* $VF was: $i$a$-cache-DesktopAppleChromeKt$MiniPlayerLcd$coverHover$1 */ = 0;
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            it$ivx.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$ivxx;
         }

         MutableInteractionSource var187 = (MutableInteractionSource)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         it$iv = var187;
         State overCover$delegate = HoverInteractionKt.collectIsHoveredAsState((InteractionSource)it$iv, $composer, 6);
         State expand$delegate = AnimateAsStateKt.animateFloatAsState(
            MiniPlayerLcd$lambda$7(overCover$delegate) ? 1.0F : 0.0F,
            AnimationSpecKt.tween$default(200, 0, null, 6, null),
            0.0F,
            "lcdExpand",
            null,
            $composer,
            3120,
            20
         );
         invalid$ivx = (boolean)6;
         $i$f$cachex = 0;
         Modifier var195 = ClipKt.clip(
            modifier,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */(invalid$ivx)
            )
         );
         Composer var201 = $composer;
         int $changed$iv = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            var201, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         it$ivxx = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, (boolean)it$ivxx);
         Modifier modifier$iv$iv = var195;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var201;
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
         int var43/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var46/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$MiniPlayerLcd_u24lambda_u249 = BoxScopeInstance.INSTANCE;
         int var50/* $VF was: $i$a$-Box-DesktopAppleChromeKt$MiniPlayerLcd$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, 1125926126, "C591@34048L3487,673@38818L1101,694@39948L888,670@38622L2225:DesktopAppleChrome.kt#crriy5"
         );
         Modifier var404 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 6;
         int $i$f$getDp = 0;
         Modifier var204 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var404, 0.0F, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 7, null
         );
         androidx.compose.ui.Alignment.Vertical invalid$ivxx = Alignment.Companion.getCenterVertically();
         Composer $i$f$cachexx = $composerx;
         int $this$dp$ivx = 390;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $i$f$cachexx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, invalid$ivxx, $i$f$cachexx, 14 & $this$dp$ivx >> 3 | 112 & $this$dp$ivx >> 3
         );
         Modifier value$iv = var204;
         Object it$ivxxx = measurePolicy$ivx;
         Composer var60 = $i$f$cachexx;
         int var61/* $VF was: $i$a$-cache-DesktopAppleChromeKt$MiniPlayerLcd$1$2 */ = 112 & $this$dp$ivx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(var60, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var60, 0));
         CompositionLocalMap localMap$iv$ivx = var60.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier(var60, value$iv);
         Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$ivx = var60;
         int $changed$iv$iv$ivx = 6 | 896 & var61/* $VF was: $i$a$-cache-DesktopAppleChromeKt$MiniPlayerLcd$1$2 */ << 6;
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
         int var71/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, (MeasurePolicy)it$ivxxx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivx = $composer$iv$iv$ivx;
         int var74/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxx = 6 | 112 & $this$dp$ivx >> 6;
         Composer $composerxx = $composer$ivx;
         RowScope $this$MiniPlayerLcd_u24lambda_u249_u240 = RowScopeInstance.INSTANCE;
         int var78/* $VF was: $i$a$-Row-DesktopAppleChromeKt$MiniPlayerLcd$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 2056258392, "C595@34196L2503,646@36964L29,644@36863L662:DesktopAppleChrome.kt#crriy5");
         var404 = Modifier.Companion;
         int $this$dp$ivxx = 34;
         int $i$f$getDpx = 0;
         var404 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var404, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
         $this$dp$ivxx = 6;
         $i$f$getDpx = 0;
         Modifier var255 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            HoverableKt.hoverable$default(
               ClipKt.clip(
                  var404,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)
                  )
               ),
               (MutableInteractionSource)it$iv,
               false,
               2,
               null
            ),
            false,
            null,
            null,
            null,
            onOpenNowPlaying,
            15,
            null
         );
         Composer $composer$ivxx = $composerxx;
         Object it$ivxxxx = 0;
         int $i$f$Boxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = (boolean)0;
         MeasurePolicy measurePolicy$ivxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, propagateMinConstraints$iv);
         Modifier modifier$iv$ivx = var255;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivxx;
         Composer $composer$iv$ivx = $composer$ivxx;
         int $changed$iv$ivx = 112 & it$ivxxxx << 3;
         int $i$f$Layoutxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         CompositionLocalMap localMap$iv$ivxx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier($composer$iv$ivx, modifier$iv$ivx);
         Function0 factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$ivxx = $composer$iv$ivx;
         int $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivx << 6;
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
         int var99/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivxx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivxx;
         int var102/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxxx = 6 | 112 & it$ivxxxx >> 6;
         Composer $composerxxx = $composer$ivxxx;
         BoxScope $this$MiniPlayerLcd_u24lambda_u249_u240_u240 = BoxScopeInstance.INSTANCE;
         int var106/* $VF was: $i$a$-Box-DesktopAppleChromeKt$MiniPlayerLcd$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, 1728354196, "C632@36281L18,630@36194L491:DesktopAppleChrome.kt#crriy5");
         if (song != null) {
            $composerxxx.startReplaceGroup(1728345639);
            ComposerKt.sourceInformation($composerxxx, "607@34793L42,608@34872L42,609@34951L27,610@35033L444,610@34999L478,620@35498L335");
            ComposerKt.sourceInformationMarkerStart($composerxxx, 2133972250, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer propagateMinConstraints$ivx = $composerxxx;
            boolean invalid$ivxxx = false;
            int $i$f$cachexxx = 0;
            Object it$ivxxxxx = propagateMinConstraints$ivx.rememberedValue();
            int var111/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
            Object var408;
            if (it$ivxxxxx == Composer.Companion.getEmpty()) {
               int var112/* $VF was: $i$a$-cache-DesktopAppleChromeKt$MiniPlayerLcd$1$1$1$coverUrl$2 */ = 0;
               Object value$ivx = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
               propagateMinConstraints$ivx.updateRememberedValue(value$ivx);
               var408 = value$ivx;
            } else {
               var408 = it$ivxxxxx;
            }

            final MutableState coverOld$delegate = (MutableState)var408;
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            final MutableState coverUrl$delegate = coverOld$delegate;
            ComposerKt.sourceInformationMarkerStart($composerxxx, 2133974778, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var307 = $composerxxx;
            boolean invalid$ivxxxx = false;
            it$ivxxxxx = 0;
            var111/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = (int)var307.rememberedValue();
            int var334/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
            if (var111/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ == Composer.Companion.getEmpty()) {
               int var115/* $VF was: $i$a$-cache-DesktopAppleChromeKt$MiniPlayerLcd$1$1$1$coverOld$2 */ = 0;
               Object value$ivx = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
               var307.updateRememberedValue(value$ivx);
               var408 = value$ivx;
            } else {
               var408 = var111/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */;
            }

            MutableState var301 = (MutableState)var408;
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            coverOld$delegate = var301;
            ComposerKt.sourceInformationMarkerStart($composerxxx, 2133977291, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var316 = $composerxxx;
            it$ivxxxxx = false;
            var111/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
            var334/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = (int)var316.rememberedValue();
            int var350/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
            if (var334/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ == Composer.Companion.getEmpty()) {
               int var116/* $VF was: $i$a$-cache-DesktopAppleChromeKt$MiniPlayerLcd$1$1$1$coverFade$1 */ = 0;
               Object value$ivx = AnimatableKt.Animatable$default(1.0F, 0.0F, 2, null);
               var316.updateRememberedValue(value$ivx);
               var408 = value$ivx;
            } else {
               var408 = var334/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */;
            }

            Animatable var308 = (Animatable)var408;
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            final Animatable coverFade = var308;
            String var411 = song.getThumbnailUrl();
            ComposerKt.sourceInformationMarkerStart($composerxxx, 2133980332, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var317 = $composerxxx;
            it$ivxxxxx = $composer.changedInstance(song) | $composer.changedInstance(coverFade);
            var111/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
            var334/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = (int)var317.rememberedValue();
            var350/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
            Object var430;
            if (!it$ivxxxxx && var334/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ != Composer.Companion.getEmpty()) {
               var430 = var334/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */;
            } else {
               String var117 = var411;
               int var357/* $VF was: $i$a$-cache-DesktopAppleChromeKt$MiniPlayerLcd$1$1$1$1 */ = 0;
               var430 = (Function2)(
                  new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                     Object L$0;
                     int label;

                     @Override
                     public final Object invokeSuspend(Object $result) {
                        label24: {
                           Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           String url;
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);
                                 url = song.getThumbnailUrl();
                                 if (Intrinsics.areEqual(url, DesktopAppleChromeKt.MiniPlayerLcd$lambda$9$0$0$1(coverUrl$delegate))) {
                                    return Unit.INSTANCE;
                                 }

                                 DesktopAppleChromeKt.MiniPlayerLcd$lambda$9$0$0$5(
                                    coverOld$delegate, DesktopAppleChromeKt.MiniPlayerLcd$lambda$9$0$0$1(coverUrl$delegate)
                                 );
                                 DesktopAppleChromeKt.MiniPlayerLcd$lambda$9$0$0$2(coverUrl$delegate, url);
                                 Animatable var10000x = coverFade;
                                 Float var10001 = Boxing.boxFloat(0.0F);
                                 Continuation var10002 = this;
                                 this.L$0 = SpillingKt.nullOutSpilledVariable(url);
                                 this.label = 1;
                                 if (var10000x.snapTo(var10001, var10002) == var3) {
                                    return var3;
                                 }
                                 break;
                              case 1:
                                 url = (String)this.L$0;
                                 ResultKt.throwOnFailure($result);
                                 break;
                              case 2:
                                 url = (String)this.L$0;
                                 ResultKt.throwOnFailure($result);
                                 break label24;
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           Animatable var5 = coverFade;
                           Float var6 = Boxing.boxFloat(1.0F);
                           AnimationSpec var7 = AnimationSpecKt.tween$default(600, 0, new CubicBezierEasing(0.4F, 0.0F, 0.2F, 1.0F), 2, null);
                           Continuation var10005 = this;
                           this.L$0 = SpillingKt.nullOutSpilledVariable(url);
                           this.label = 2;
                           if (Animatable.animateTo$default(var5, var6, var7, null, null, var10005, 12, null) == var3) {
                              return var3;
                           }
                        }

                        DesktopAppleChromeKt.MiniPlayerLcd$lambda$9$0$0$5(coverOld$delegate, null);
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
               var411 = var117;
               Object value$ivx = var430;
               var317.updateRememberedValue(value$ivx);
               var430 = (Function2)value$ivx;
            }

            Function2 var309 = var430;
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            EffectsKt.LaunchedEffect(var411, var309, $composerxxx, 0);
            Modifier var310 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
            Composer var330 = $composerxxx;
            var334/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 6;
            var350/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               var330, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            Alignment contentAlignment$ivxx = Alignment.Companion.getTopStart();
            it$ivxxxxx = false;
            MeasurePolicy measurePolicy$ivxxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivxx, (boolean)it$ivxxxxx);
            Modifier var363 = var310;
            MeasurePolicy $i$f$Layoutxxx = measurePolicy$ivxxx;
            Composer compositeKeyHash$iv$ivxxx = var330;
            int localMap$iv$ivxxx = 112 & var334/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ << 3;
            int $i$f$Layoutxxxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               compositeKeyHash$iv$ivxxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivxxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(compositeKeyHash$iv$ivxxx, 0));
            CompositionLocalMap localMap$iv$ivxxxx = compositeKeyHash$iv$ivxxx.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivxxx = ComposedModifierKt.materializeModifier(compositeKeyHash$iv$ivxxx, var363);
            Function0 $i$f$ReusableComposeNodexxx = ComposeUiNode.Companion.getConstructor();
            Composer $this$Layout_u24lambda_u240$iv$ivxxx = compositeKeyHash$iv$ivxxx;
            int var128 = 6 | 896 & localMap$iv$ivxxx << 6;
            int $i$f$ReusableComposeNodexxxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $this$Layout_u24lambda_u240$iv$ivxxx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
            );
            if (!($this$Layout_u24lambda_u240$iv$ivxxx.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            $this$Layout_u24lambda_u240$iv$ivxxx.startReusableNode();
            if ($this$Layout_u24lambda_u240$iv$ivxxx.getInserting()) {
               $this$Layout_u24lambda_u240$iv$ivxxx.createNode($i$f$ReusableComposeNodexxx);
            } else {
               $this$Layout_u24lambda_u240$iv$ivxxx.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$ivxxxx = Updater.constructor_impl/* $VF was: constructor-impl */($this$Layout_u24lambda_u240$iv$ivxxx);
            int var131/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxx, $i$f$Layoutxxx, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxxx, localMap$iv$ivxxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxxx, compositeKeyHash$iv$ivxxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */(
               $this$Layout_u24lambda_u240$iv$ivxxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxx, materialized$iv$ivxxx, ComposeUiNode.Companion.getSetModifier());
            int $changedxxxx = 14 & var128 >> 6;
            Composer $composer$ivxxxx = $this$Layout_u24lambda_u240$iv$ivxxx;
            int var134/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivxx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int var135 = 6 | 112 & var334/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ >> 6;
            Composer $composerxxxx = $composer$ivxxxx;
            BoxScope $this$MiniPlayerLcd_u24lambda_u249_u240_u240_u248 = BoxScopeInstance.INSTANCE;
            int var138/* $VF was: $i$a$-Box-DesktopAppleChromeKt$MiniPlayerLcd$1$1$1$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxxxx, -1780681777, "C:DesktopAppleChrome.kt#crriy5");
            String var139 = MiniPlayerLcd$lambda$9$0$0$4(coverOld$delegate);
            if (var139 == null) {
               $composerxxxx.startReplaceGroup(-1780678028);
               $composerxxxx.endReplaceGroup();
               var411 = null;
            } else {
               $composerxxxx.startReplaceGroup(-1780678027);
               ComposerKt.sourceInformation($composerxxxx, "*621@35568L52");
               String it = var139;
               int var141/* $VF was: $i$a$-let-DesktopAppleChromeKt$MiniPlayerLcd$1$1$1$2$1 */ = 0;
               DesktopArtworkKt.DesktopArtwork(it, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), null, null, 160, $composerxxxx, 24624, 12);
               $composerxxxx.endReplaceGroup();
            }

            var139 = MiniPlayerLcd$lambda$9$0$0$1(coverUrl$delegate);
            if (var139 == null) {
               $composerxxxx.startReplaceGroup(-1780580874);
               $composerxxxx.endReplaceGroup();
               var411 = null;
            } else {
               $composerxxxx.startReplaceGroup(-1780580873);
               ComposerKt.sourceInformation($composerxxxx, "*623@35747L27,623@35691L94");
               String it = var139;
               int var387/* $VF was: $i$a$-let-DesktopAppleChromeKt$MiniPlayerLcd$1$1$1$2$2 */ = 0;
               var411 = it;
               Modifier var431 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
               ComposerKt.sourceInformationMarkerStart($composerxxxx, -13511099, "CC(remember):DesktopAppleChrome.kt#9igjgp");
               Composer $this$cache$iv = $composerxxxx;
               boolean invalid$ivxxxxx = $composerxxxx.changedInstance(coverFade);
               int $i$f$cachexxxx = 0;
               Object it$ivxxxxxx = $this$cache$iv.rememberedValue();
               int var146/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
               Object var443;
               if (!invalid$ivxxxxx && it$ivxxxxxx != Composer.Companion.getEmpty()) {
                  var443 = it$ivxxxxxx;
               } else {
                  Modifier var147 = var431;
                  String var148 = it;
                  int var149/* $VF was: $i$a$-cache-DesktopAppleChromeKt$MiniPlayerLcd$1$1$1$2$2$1 */ = 0;
                  Function1 var150 = DesktopAppleChromeKt::MiniPlayerLcd$lambda$9$0$0$8$1$0$0;
                  var411 = var148;
                  var431 = var147;
                  Object value$ivx = var150;
                  $this$cache$iv.updateRememberedValue(value$ivx);
                  var443 = value$ivx;
               }

               Function1 var152 = (Function1)var443;
               ComposerKt.sourceInformationMarkerEnd($composerxxxx);
               DesktopArtworkKt.DesktopArtwork(var411, GraphicsLayerModifierKt.graphicsLayer(var431, var152), null, null, 160, $composerxxxx, 24576, 12);
               $composerxxxx.endReplaceGroup();
            }

            ComposerKt.sourceInformationMarkerEnd($composerxxxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
            $this$Layout_u24lambda_u240$iv$ivxxx.endNode();
            ComposerKt.sourceInformationMarkerEnd($this$Layout_u24lambda_u240$iv$ivxxx);
            ComposerKt.sourceInformationMarkerEnd(compositeKeyHash$iv$ivxxx);
            ComposerKt.sourceInformationMarkerEnd(var330);
            $composerxxx.endReplaceGroup();
         } else {
            $composerxxx.startReplaceGroup(2134006350);
            ComposerKt.sourceInformation($composerxxx, "626@35863L39,626@35857L94");
            Painter var407 = ImageResourcesKt.painterResource(Drawable0_mainKt.getLogo_mark(Res.drawable.INSTANCE), $composerxxx, 0);
            Modifier var10002 = Modifier.Companion;
            int $this$dp$ivxxx = 5;
            int $i$f$getDpxx = 0;
            var10002 = PaddingKt.padding_3ABfNKs/* $VF was: padding-3ABfNKs */(var10002, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
            $this$dp$ivxxx = 24;
            $i$f$getDpxx = 0;
            ImageKt.Image(
               var407,
               "BitChord",
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10002, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)),
               null,
               null,
               0.0F,
               null,
               $composerxxx,
               432,
               120
            );
            $composerxxx.endReplaceGroup();
         }

         var404 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         ComposerKt.sourceInformationMarkerStart($composerxxx, 2134019842, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer var343 = $composerxxx;
         boolean invalid$ivxxx = $composerxxx.changed(expand$delegate);
         int $i$f$cachexxx = 0;
         Object it$ivxxxxx = var343.rememberedValue();
         int var325/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         Object var433;
         if (!invalid$ivxxx && it$ivxxxxx != Composer.Companion.getEmpty()) {
            var433 = (Function1)it$ivxxxxx;
         } else {
            Modifier var362 = var404;
            int var331/* $VF was: $i$a$-cache-DesktopAppleChromeKt$MiniPlayerLcd$1$1$1$3 */ = 0;
            var433 = DesktopAppleChromeKt::MiniPlayerLcd$lambda$9$0$0$9$0;
            var404 = var362;
            Object value$ivx = var433;
            var343.updateRememberedValue(value$ivx);
            var433 = (Function1)value$ivx;
         }

         Function1 var347 = var433;
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         Modifier var348 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            GraphicsLayerModifierKt.graphicsLayer(var404, var347),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.5F, 0.0F, 0.0F, 0.0F, 14, null
            ),
            null,
            2,
            null
         );
         Alignment var344 = Alignment.Companion.getCenter();
         Composer var312 = $composerxxx;
         it$ivxxxxx = 48;
         var325/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var312, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         invalid$ivxxx = false;
         MeasurePolicy measurePolicy$ivxxx = BoxKt.maybeCachedBoxMeasurePolicy(var344, invalid$ivxxx);
         Modifier var339 = var348;
         MeasurePolicy var353 = measurePolicy$ivxxx;
         Composer var359 = var312;
         int var364 = 112 & it$ivxxxxx << 3;
         int $i$f$Layoutxxx = 0;
         ComposerKt.sourceInformationMarkerStart(var359, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$ivxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var359, 0));
         CompositionLocalMap localMap$iv$ivxxx = var359.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxxx = ComposedModifierKt.materializeModifier(var359, var339);
         Function0 var369 = ComposeUiNode.Companion.getConstructor();
         Composer var370 = var359;
         int var371 = 6 | 896 & var364 << 6;
         int $i$f$ReusableComposeNodexxx = 0;
         ComposerKt.sourceInformationMarkerStart(var370, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!(var370.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         var370.startReusableNode();
         if (var370.getInserting()) {
            var370.createNode(var369);
         } else {
            var370.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxxx = Updater.constructor_impl/* $VF was: constructor-impl */(var370);
         int var374/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, var353, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxx, localMap$iv$ivxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxx, compositeKeyHash$iv$ivxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, materialized$iv$ivxxx, ComposeUiNode.Companion.getSetModifier());
         int var375 = 14 & var371 >> 6;
         Composer $composer$ivxxxx = var370;
         int var377/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivxx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int var378 = 6 | 112 & it$ivxxxxx >> 6;
         Composer var379 = $composer$ivxxxx;
         BoxScope $this$MiniPlayerLcd_u24lambda_u249_u240_u240_u2410 = BoxScopeInstance.INSTANCE;
         int var381/* $VF was: $i$a$-Box-DesktopAppleChromeKt$MiniPlayerLcd$1$1$1$4 */ = 0;
         ComposerKt.sourceInformationMarkerStart(var379, -89488508, "C636@36466L201:DesktopAppleChrome.kt#crriy5");
         ImageVector var382 = BitChordIcons.INSTANCE.getMaximize2();
         String var383 = DesktopStrings.INSTANCE.get("d_now_playing", "Now playing");
         long var153 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         var404 = Modifier.Companion;
         int $this$dp$ivxxx = 14;
         int $i$f$getDpxx = 0;
         Modifier var389 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var404, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var382, var383, var389, var153, var379, 3456, 0);
         ComposerKt.sourceInformationMarkerEnd(var379);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
         var370.endNode();
         ComposerKt.sourceInformationMarkerEnd(var370);
         ComposerKt.sourceInformationMarkerEnd(var359);
         ComposerKt.sourceInformationMarkerEnd(var312);
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         var404 = RowScope.weight$default($this$MiniPlayerLcd_u24lambda_u249_u240, Modifier.Companion, 1.0F, false, 2, null);
         $this$dp$ivxx = 8;
         $i$f$getDpx = 0;
         var404 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var404, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 0.0F, 0.0F, 0.0F, 14, null
         );
         ComposerKt.sourceInformationMarkerStart($composerxx, -764867801, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer var264 = $composerxx;
         propagateMinConstraints$iv = $composerxx.changed(focus$delegate);
         int $i$f$cachexxxx = 0;
         it$ivxxxx = var264.rememberedValue();
         $i$f$Boxx = 0;
         if (!propagateMinConstraints$iv && it$ivxxxx != Composer.Companion.getEmpty()) {
            var433 = (Function1)it$ivxxxx;
         } else {
            Modifier var155 = var404;
            int var277/* $VF was: $i$a$-cache-DesktopAppleChromeKt$MiniPlayerLcd$1$1$2 */ = 0;
            var433 = DesktopAppleChromeKt::MiniPlayerLcd$lambda$9$0$1$0;
            var404 = var155;
            Object value$ivx = var433;
            var264.updateRememberedValue(value$ivx);
            var433 = (Function1)value$ivx;
         }

         Function1 var257 = var433;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         var404 = GraphicsLayerModifierKt.graphicsLayer(var404, var257);
         Modifier var437;
         if (MiniPlayerLcd$lambda$5(focus$delegate) > 0.01F) {
            Modifier var436 = Modifier.Companion;
            $this$dp$ivxx = 3;
            $i$f$getDpx = 0;
            float var259 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
            float other$iv = MiniPlayerLcd$lambda$5(focus$delegate);
            propagateMinConstraints$iv = (boolean)0;
            var437 = BlurKt.blur_F8QBwvs$default/* $VF was: blur-F8QBwvs$default */(
               var436, Dp.constructor_impl/* $VF was: constructor-impl */(var259 * other$iv), null, 2, null
            );
         } else {
            var437 = Modifier.Companion;
         }

         Modifier var260 = var404.then(var437);
         $composer$ivxx = $composerxx;
         it$ivxxxx = 0;
         $i$f$Boxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$ivxx, 14 & it$ivxxxx >> 3 | 112 & it$ivxxxx >> 3
         );
         modifier$iv$ivx = var260;
         measurePolicy$iv$ivx = measurePolicy$ivxx;
         $composer$iv$ivx = $composer$ivxx;
         $changed$iv$ivx = 112 & it$ivxxxx << 3;
         $i$f$Layoutxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivx, 0));
         localMap$iv$ivxx = $composer$iv$ivx.getCurrentCompositionLocalMap();
         materialized$iv$ivxx = ComposedModifierKt.materializeModifier($composer$iv$ivx, modifier$iv$ivx);
         factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
         $composer$iv$iv$ivxx = $composer$iv$ivx;
         $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivx << 6;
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

         label294: {
            $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivxx);
            var99/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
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
            $composer$ivxxx = $composer$iv$iv$ivxx;
            var102/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            $changedxxx = 6 | 112 & it$ivxxxx >> 6;
            $composerxxx = $composer$ivxxx;
            ColumnScope $this$MiniPlayerLcd_u24lambda_u249_u240_u242 = ColumnScopeInstance.INSTANCE;
            var106/* $VF was: $i$a$-Box-DesktopAppleChromeKt$MiniPlayerLcd$1$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxxx, -1908260361, "C649@37115L171,650@37303L208:DesktopAppleChrome.kt#crriy5");
            if (song != null) {
               String var305 = song.getTitle();
               var420 = var305;
               if (var305 != null) {
                  break label294;
               }
            }

            var420 = "BitChord";
         }

         label289: {
            String var313 = var420;
            long var156 = DesktopWebPlayerKt.getWebPrimary();
            long var158 = TextUnitKt.getSp(13);
            long var160 = TextUnitKt.getSp(16);
            FontWeight var354 = FontWeight.Companion.getSemiBold();
            int var360 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var313,
               null,
               var156,
               null,
               var158,
               null,
               var354,
               null,
               0L,
               null,
               null,
               var160,
               var360,
               false,
               1,
               0,
               null,
               null,
               $composerxxx,
               1597824,
               25008,
               239530
            );
            if (song != null) {
               String var306 = song.getArtist();
               var421 = var306;
               if (var306 != null) {
                  break label289;
               }
            }

            var421 = DesktopStrings.INSTANCE.get("d_not_playing", "Not Playing");
         }

         String var314 = var421;
         long var390 = DesktopWebPlayerKt.getWebSecondary();
         long var391 = TextUnitKt.getSp(12);
         long var392 = TextUnitKt.getSp(15);
         FontWeight var355 = FontWeight.Companion.getMedium();
         int var361 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var314,
            null,
            var390,
            null,
            var391,
            null,
            var355,
            null,
            0L,
            null,
            null,
            var392,
            var361,
            false,
            1,
            0,
            null,
            null,
            $composerxxx,
            1597824,
            25008,
            239530
         );
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var60);
         ComposerKt.sourceInformationMarkerEnd($i$f$cachexx);
         if (seekable && MiniPlayerLcd$lambda$5(focus$delegate) > 0.0F) {
            $composerx.startReplaceGroup(1129395242);
            ComposerKt.sourceInformation($composerx, "659@37994L17,657@37851L283,664@38307L17,662@38147L300");
            Float var212 = MiniPlayerLcd$lambda$3(scrub$delegatex);
            long var422;
            if (var212 != null) {
               Float var227 = var212;
               float it = var227.floatValue();
               int var239/* $VF was: $i$a$-let-DesktopAppleChromeKt$MiniPlayerLcd$1$shownMs$1 */ = 0;
               long var162 = (long)(it * (float)durationMs);
               var422 = var162;
            } else {
               var422 = positionMs;
            }

            long shownMs = RangesKt.coerceAtLeast(var422, 0L);
            String var213 = DesktopWebPlayerKt.webTime(shownMs);
            var404 = $this$MiniPlayerLcd_u24lambda_u249.align(Modifier.Companion, Alignment.Companion.getBottomStart());
            $this$dp$ivx = 11;
            $i$f$Row = 0;
            var404 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var404, 0.0F, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 7, null
            );
            ComposerKt.sourceInformationMarkerStart($composerx, -517749641, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var229 = $composerx;
            boolean invalid$ivxxxx = $composerx.changed(focus$delegate);
            int $i$f$cachexxxxx = 0;
            it$ivxxx = var229.rememberedValue();
            int var246/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
            if (!invalid$ivxxxx && it$ivxxx != Composer.Companion.getEmpty()) {
               var433 = (Function1)it$ivxxx;
            } else {
               Modifier var166 = var404;
               var61/* $VF was: $i$a$-cache-DesktopAppleChromeKt$MiniPlayerLcd$1$2 */ = 0;
               Function1 var167 = DesktopAppleChromeKt::MiniPlayerLcd$lambda$9$2$0;
               var404 = var166;
               Object value$ivx = var167;
               var229.updateRememberedValue(value$ivx);
               var433 = (Function1)value$ivx;
            }

            Function1 var222 = var433;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            Modifier var217 = GraphicsLayerModifierKt.graphicsLayer(var404, var222);
            long var168 = DesktopWebPlayerKt.getWebPrimary();
            long var170 = TextUnitKt.getSp(11);
            long var172 = TextUnitKt.getSp(13);
            FontWeight var249 = FontWeight.Companion.getSemiBold();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var213, var217, var168, null, var170, null, var249, null, 0L, null, null, var172, 0, false, 0, 0, null, null, $composerx, 1597824, 48, 260008
            );
            String var214 = "-" + DesktopWebPlayerKt.webTime(durationMs - shownMs);
            var404 = $this$MiniPlayerLcd_u24lambda_u249.align(Modifier.Companion, Alignment.Companion.getBottomEnd());
            $this$dp$ivx = 11;
            $i$f$Row = 0;
            var404 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var404, 0.0F, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 7, null
            );
            ComposerKt.sourceInformationMarkerStart($composerx, -517739625, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var231 = $composerx;
            boolean invalid$ivxxxxx = $composerx.changed(focus$delegate);
            int $i$f$cachexxxxxx = 0;
            it$ivxxx = var231.rememberedValue();
            int var247/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
            if (!invalid$ivxxxxx && it$ivxxx != Composer.Companion.getEmpty()) {
               var433 = (Function1)it$ivxxx;
            } else {
               Modifier var393 = var404;
               var61/* $VF was: $i$a$-cache-DesktopAppleChromeKt$MiniPlayerLcd$1$2 */ = 0;
               Function1 var396 = DesktopAppleChromeKt::MiniPlayerLcd$lambda$9$3$0;
               var404 = var393;
               Object value$ivx = var396;
               var231.updateRememberedValue(value$ivx);
               var433 = (Function1)value$ivx;
            }

            Function1 var224 = var433;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            Modifier var218 = GraphicsLayerModifierKt.graphicsLayer(var404, var224);
            var168 = DesktopWebPlayerKt.getWebPrimary();
            var170 = TextUnitKt.getSp(11);
            var172 = TextUnitKt.getSp(13);
            FontWeight var251 = FontWeight.Companion.getSemiBold();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var214, var218, var168, null, var170, null, var251, null, 0L, null, null, var172, 0, false, 0, 0, null, null, $composerx, 1597824, 48, 260008
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(1130089084);
            $composerx.endReplaceGroup();
         }

         var404 = SizeKt.fillMaxWidth$default(
            $this$MiniPlayerLcd_u24lambda_u249.align(Modifier.Companion, Alignment.Companion.getBottomCenter()), 0.0F, 1, null
         );
         $this$dp$iv = 14;
         $i$f$getDp = 0;
         var404 = HoverableKt.hoverable(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var404, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), stripHover, seekable
         );
         Boolean var440 = seekable;
         Long var444 = durationMs;
         ComposerKt.sourceInformationMarkerStart($composerx, -517722189, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer var210 = $composerx;
         boolean invalid$ivxxxx = ($dirty & 458752) == 131072 | ($dirty & 3670016) == 1048576 | ($dirty & 7168) == 2048;
         int $i$f$cachexxxxx = 0;
         $this$dp$ivx = (int)var210.rememberedValue();
         $i$f$Row = 0;
         Object var10003;
         if (!invalid$ivxxxx && $this$dp$ivx != Composer.Companion.getEmpty()) {
            var10003 = $this$dp$ivx;
         } else {
            Long var174 = var444;
            Boolean var397 = var440;
            Modifier var394 = var404;
            int var237/* $VF was: $i$a$-cache-DesktopAppleChromeKt$MiniPlayerLcd$1$4 */ = 0;
            PointerInputEventHandler var175 = new PointerInputEventHandler() {
               @Override
               public final Object invoke(final PointerInputScope $this$pointerInput, Continuation<? super Unit> $completion) {
                  if (!seekable) {
                     return Unit.INSTANCE;
                  }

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
                                    DesktopAppleChromeKt.MiniPlayerLcd$lambda$4(
                                       var54, Boxing.boxFloat(<unrepresentable>.invoke$fraction(var62, Float.intBitsToFloat(bits$iv$iv$iv)))
                                    );
                                    Continuation var65 = this;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.L$1 = down;
                                    this.label = 2;
                                    Object var55 = AwaitPointerEventScope.awaitPointerEvent$default($this$awaitEachGesture, null, var65, 1, null);
                                    if (var55 == var14) {
                                       return var14;
                                    }

                                    PointerEvent var18 = (PointerEvent)var55;
                                    Iterable var29 = var18.getChanges();
                                    boolean var33 = false;
                                    it = var29.iterator();
                                    break;
                                 case 1:
                                    ResultKt.throwOnFailure($result);
                                    down = (PointerInputChange)$result;
                                    down.consume();
                                    MutableState var10000x = scrub$delegate;
                                    PointerInputScope var10001 = $this$pointerInput;
                                    long var15 = down.getPosition_F1C5BW0/* $VF was: getPosition-F1C5BW0 */();
                                    boolean var6 = false;
                                    long var26 = var15;
                                    boolean var37 = false;
                                    int var10 = (int)(var26 >> 32);
                                    boolean $i$f$unpackFloat1 = false;
                                    DesktopAppleChromeKt.MiniPlayerLcd$lambda$4(
                                       var10000x, Boxing.boxFloat(<unrepresentable>.invoke$fraction(var10001, Float.intBitsToFloat(var10)))
                                    );
                                    Continuation var10002 = this;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.L$1 = down;
                                    this.label = 2;
                                    Object var52 = AwaitPointerEventScope.awaitPointerEvent$default($this$awaitEachGesture, null, var10002, 1, null);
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
                                       int var49/* $VF was: $i$a$-firstOrNull-DesktopAppleChromeKt$MiniPlayerLcd$1$4$1$1$change$1 */ = 0;
                                       if (!PointerId.equals_impl0/* $VF was: equals-impl0 */(
                                          it.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */(), down.getId_J3iCeTQ/* $VF was: getId-J3iCeTQ */()
                                       )) {
                                          continue;
                                       }

                                       PointerInputChange var58 = (PointerInputChange)element$iv;
                                       if ((PointerInputChange)element$iv == null) {
                                          break label73;
                                       }

                                       PointerInputChange var20 = var58;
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
                                       var49/* $VF was: $i$a$-firstOrNull-DesktopAppleChromeKt$MiniPlayerLcd$1$4$1$1$change$1 */ = (int)(var40 >> 32);
                                       boolean var51 = false;
                                       DesktopAppleChromeKt.MiniPlayerLcd$lambda$4(
                                          var59,
                                          Boxing.boxFloat(
                                             <unrepresentable>.invoke$fraction(
                                                var64,
                                                Float.intBitsToFloat(var49/* $VF was: $i$a$-firstOrNull-DesktopAppleChromeKt$MiniPlayerLcd$1$4$1$1$change$1 */)
                                             )
                                          )
                                       );
                                       break;
                                    }

                                    PointerInputChange var56 = (PointerInputChange)null;
                                    if ((PointerInputChange)null == null) {
                                       break label73;
                                    }

                                    PointerInputChange change = var56;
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
                                    DesktopAppleChromeKt.MiniPlayerLcd$lambda$4(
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

                              Float var61 = DesktopAppleChromeKt.MiniPlayerLcd$lambda$3(scrub$delegate);
                              if (var61 != null) {
                                 Float var21 = var61;
                                 Function1 var25 = onSeek;
                                 long var31 = durationMs;
                                 float it = var21.floatValue();
                                 int var44/* $VF was: $i$a$-let-DesktopAppleChromeKt$MiniPlayerLcd$1$4$1$1$1 */ = 0;
                                 var25.invoke(Boxing.boxLong((long)(it * (float)var31)));
                              }

                              DesktopAppleChromeKt.MiniPlayerLcd$lambda$4(scrub$delegate, null);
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
                  return RangesKt.coerceIn(x / RangesKt.coerceAtLeast((int)(value$iv$iv >> 32), 1), 0.0F, 1.0F);
               }
            };
            var404 = var394;
            var440 = var397;
            var444 = var174;
            Object value$ivx = var175;
            var210.updateRememberedValue(value$ivx);
            var10003 = value$ivx;
         }

         PointerInputEventHandler var206 = (PointerInputEventHandler)var10003;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         var404 = SuspendingPointerInputFilterKt.pointerInput(var404, var440, var444, var206);
         ComposerKt.sourceInformationMarkerStart($composerx, -517686242, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer var211 = $composerx;
         boolean invalid$ivxxxxx = $composer.changed(focus$delegate) | ($dirty & 112) == 32 | ($dirty & 896) == 256;
         int $i$f$cachexxxxxx = 0;
         $this$dp$ivx = (int)var211.rememberedValue();
         $i$f$Row = 0;
         if (!invalid$ivxxxxx && $this$dp$ivx != Composer.Companion.getEmpty()) {
            var433 = $this$dp$ivx;
         } else {
            Modifier var395 = var404;
            int var238/* $VF was: $i$a$-cache-DesktopAppleChromeKt$MiniPlayerLcd$1$5 */ = 0;
            Function1 var398 = DesktopAppleChromeKt::MiniPlayerLcd$lambda$9$5$0;
            var404 = var395;
            Object value$ivx = var398;
            var211.updateRememberedValue(value$ivx);
            var433 = (Function1)value$ivx;
         }

         Function1 var207 = var433;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         BoxKt.Box(DrawModifierKt.drawBehind(var404, var207), $composerx, 0);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var201);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var177 = $composer.endRestartGroup();
      if (var177 != null) {
         var177.updateScope(DesktopAppleChromeKt::MiniPlayerLcd$lambda$10);
      }
   }

   private static final Unit DesktopAppleSidebar$lambda$3$1$0$0(Function1 $onDestinationSelected) {
      $onDestinationSelected.invoke(DesktopDestination.SEARCH);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebar$lambda$3$1$1$0(Function1 $onDestinationSelected) {
      $onDestinationSelected.invoke(DesktopDestination.LISTEN_NOW);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebar$lambda$3$1$2$0(Function1 $onDestinationSelected) {
      $onDestinationSelected.invoke(DesktopDestination.EXPLORE);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebar$lambda$3$1$3$0() {
      DesktopSidebarVisibility.INSTANCE.hide("dest:HISTORY", DesktopDestination.HISTORY.getLabel());
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebar$lambda$3$1$4$0(Function1 $onDestinationSelected) {
      $onDestinationSelected.invoke(DesktopDestination.HISTORY);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebar$lambda$3$1$5$0() {
      DesktopSidebarVisibility.INSTANCE.hide("shelf:Artists", DesktopStrings.INSTANCE.get("artists", "Artists"));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebar$lambda$3$1$6$0(Function1 $onOpenLibraryShelf) {
      $onOpenLibraryShelf.invoke("Artists");
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebar$lambda$3$1$7$0() {
      DesktopSidebarVisibility.INSTANCE.hide("shelf:Albums", DesktopStrings.INSTANCE.get("albums", "Albums"));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebar$lambda$3$1$8$0(Function1 $onOpenLibraryShelf) {
      $onOpenLibraryShelf.invoke("Albums");
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebar$lambda$3$1$9$0() {
      DesktopSidebarVisibility.INSTANCE.hide("shelf:Songs", DesktopStrings.INSTANCE.get("songs", "Songs"));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebar$lambda$3$1$10$0(Function1 $onOpenLibraryShelf) {
      $onOpenLibraryShelf.invoke("Songs");
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebar$lambda$3$1$11$0() {
      DesktopSidebarVisibility.INSTANCE.hide("shelf:Made for You", DesktopStrings.INSTANCE.get("d_made_for_you", "Made for You"));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebar$lambda$3$1$12$0(Function1 $onOpenLibraryShelf) {
      $onOpenLibraryShelf.invoke("Made for You");
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebar$lambda$3$1$14$0(String $downloadsLabel) {
      DesktopSidebarVisibility.INSTANCE.hide("dest:DOWNLOADS", $downloadsLabel);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebar$lambda$3$1$15$0(Function1 $onDestinationSelected) {
      $onDestinationSelected.invoke(DesktopDestination.DOWNLOADS);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebar$lambda$3$1$16$0() {
      DesktopSidebarVisibility.INSTANCE.hide("dest:LOCAL_MUSIC", DesktopDestination.LOCAL_MUSIC.getLabel());
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebar$lambda$3$1$17$0(Function1 $onDestinationSelected) {
      $onDestinationSelected.invoke(DesktopDestination.LOCAL_MUSIC);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebar$lambda$3$1$18$0$0$0$0$0(Function0 $onOpenAllPlaylists) {
      $onOpenAllPlaylists.invoke();
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1049709989, startOffset = 10390, endOffset = 10682)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleSidebar$lambda$3$1$18$0$0$0(
      DesktopDestination $destination, String $libraryShelf, Function0 $onOpenAllPlaylists, LazyItemScope $this$item, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$item, "$this$item");
      ComposerKt.sourceInformation($composer, "C162@10584L76,162@10416L244:DesktopAppleChrome.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1049709989,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleSidebar.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleChrome.kt:162)"
            );
         }

         ImageVector var10000 = BitChordIcons.INSTANCE.getLibrary();
         String var10001 = DesktopStrings.INSTANCE.get("d_all_playlists", "All Playlists");
         boolean var10002 = $destination == DesktopDestination.LIBRARY && Intrinsics.areEqual($libraryShelf, "Playlists");
         float var10003 = 0.0F;
         Object var10004 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 546021415, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changed($onOpenAllPlaylists);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var11/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10005;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10005 = it$iv;
         } else {
            Object var18 = null;
            float var17 = 0.0F;
            boolean var16 = var10002;
            String var15 = var10001;
            ImageVector var14 = var10000;
            int var12/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$18$1$1$1$1 */ = 0;
            Function0 var19 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$18$0$0$0$0$0;
            var10000 = var14;
            var10001 = var15;
            var10002 = var16;
            var10003 = var17;
            var10004 = var18;
            Object value$iv = var19;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10005 = value$iv;
         }

         Function0 var6 = (Function0)var10005;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DesktopAppKt.DesktopSidebarItem_jIwJxvA/* $VF was: DesktopSidebarItem-jIwJxvA */(
            var10000, var10001, var10002, var10003, (Function0<Unit>)var10004, var6, $composer, 0, 24
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Object DesktopAppleSidebar$lambda$3$1$18$0$0$2(ShelfItem it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return "account:" + it.getBrowseId();
   }

   private static final Object DesktopAppleSidebar$lambda$3$1$18$0$0$5(DesktopPlaylist it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return "local:" + it.getId();
   }

   private static final Unit DesktopAppleSidebar$lambda$3$1$18$0$0(
      List $accountPlaylists,
      List $localPlaylists,
      DesktopDestination $destination,
      String $libraryShelf,
      Function0 $onOpenAllPlaylists,
      State $hidden$delegate,
      String $openedCollectionId,
      Function1 $onOpenAccountPlaylist,
      Function1 $onOpenLocalPlaylist,
      LazyListScope $this$LazyColumn
   ) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      LazyListScope.item$default(
         $this$LazyColumn,
         "all-playlists",
         null,
         ComposableLambdaKt.composableLambdaInstance(-1049709989, true, DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$18$0$0$0),
         2,
         null
      );
      LazyListScope $this$items_u24default$iv = $this$LazyColumn;
      Iterable $this$filterNot$iv = $accountPlaylists;
      int $i$f$filterNot = 0;
      Iterable contentType$iv = $this$filterNot$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterNotTo = 0;

      for (Object element$iv$iv : contentType$iv) {
         ShelfItem it = (ShelfItem)element$iv$iv;
         int var19/* $VF was: $i$a$-filterNot-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$18$1$1$2 */ = 0;
         if (!DesktopAppleSidebar$lambda$0($hidden$delegate).containsKey("account:" + it.getBrowseId())) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$filterNot$iv = (List)destination$iv$iv;
      Function1 var24 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$18$0$0$2;
      Function1 contentType$ivx = DesktopAppleChromeKt$DesktopAppleSidebar$lambda$3$1$18$0$0$$inlined$items$default$1.INSTANCE;
      int $i$f$items = 0;
      $this$items_u24default$iv.items(
         $this$filterNot$iv.size(),
         var24 != null ? new DesktopAppleChromeKt$DesktopAppleSidebar$lambda$3$1$18$0$0$$inlined$items$default$2(var24, $this$filterNot$iv) : null,
         new DesktopAppleChromeKt$DesktopAppleSidebar$lambda$3$1$18$0$0$$inlined$items$default$3(contentType$ivx, $this$filterNot$iv),
         ComposableLambdaKt.composableLambdaInstance(
            802480018,
            true,
            new DesktopAppleChromeKt$DesktopAppleSidebar$lambda$3$1$18$0$0$$inlined$items$default$4(
               $this$filterNot$iv, $openedCollectionId, $onOpenAccountPlaylist
            )
         )
      );
      $this$items_u24default$iv = $this$LazyColumn;
      $this$filterNot$iv = $localPlaylists;
      $i$f$filterNot = 0;
      contentType$iv = $this$filterNot$iv;
      destination$iv$iv = new ArrayList();
      $i$f$filterNotTo = 0;

      for (Object element$iv$iv : contentType$iv) {
         DesktopPlaylist it = (DesktopPlaylist)element$iv$iv;
         int var37/* $VF was: $i$a$-filterNot-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$18$1$1$5 */ = 0;
         if (!DesktopAppleSidebar$lambda$0($hidden$delegate).containsKey("local:" + it.getId())) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$filterNot$iv = (List)destination$iv$iv;
      Function1 var26 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$18$0$0$5;
      Function1 contentType$ivxx = DesktopAppleChromeKt$DesktopAppleSidebar$lambda$3$1$18$0$0$$inlined$items$default$5.INSTANCE;
      int $i$f$itemsx = 0;
      $this$items_u24default$iv.items(
         $this$filterNot$iv.size(),
         var26 != null ? new DesktopAppleChromeKt$DesktopAppleSidebar$lambda$3$1$18$0$0$$inlined$items$default$6(var26, $this$filterNot$iv) : null,
         new DesktopAppleChromeKt$DesktopAppleSidebar$lambda$3$1$18$0$0$$inlined$items$default$7(contentType$ivxx, $this$filterNot$iv),
         ComposableLambdaKt.composableLambdaInstance(
            802480018,
            true,
            new DesktopAppleChromeKt$DesktopAppleSidebar$lambda$3$1$18$0$0$$inlined$items$default$8(
               $this$filterNot$iv, $openedCollectionId, $onOpenLocalPlaylist
            )
         )
      );
      return Unit.INSTANCE;
   }

   private static final Map<String, DesktopDownloadItem> DesktopAppleSidebar$lambda$3$1$13(
      State<? extends Map<String, DesktopDownloadItem>> $downloads$delegate
   ) {
      State $this$getValue$iv = $downloads$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Map<String, DesktopDownloadItem>)$this$getValue$iv.getValue();
   }

   @FunctionKeyMeta(key = 1190642246, startOffset = 9921, endOffset = 11570)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleSidebar$lambda$3$1$18(
      LazyListState $playlistsState,
      DesktopDestination $destination,
      String $libraryShelf,
      Function0 $onOpenAllPlaylists,
      List $accountPlaylists,
      State $hidden$delegate,
      String $openedCollectionId,
      Function1 $onOpenAccountPlaylist,
      List $localPlaylists,
      Function1 $onOpenLocalPlaylist,
      Composer $composer,
      int $changed
   ) {
      ComposerKt.sourceInformation($composer, "C157@10046L1510,157@9939L1617:DesktopAppleChrome.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1190642246, $changed, -1, "com.music.bitchord.desktop.DesktopAppleSidebar.<anonymous>.<anonymous>.<anonymous> (DesktopAppleChrome.kt:157)"
            );
         }

         Modifier var10000 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         LazyListState var10001 = $playlistsState;
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         PaddingValues var10002 = PaddingKt.PaddingValues_a9UjIt4$default/* $VF was: PaddingValues-a9UjIt4$default */(
            0.0F, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 7, null
         );
         boolean var10003 = false;
         Object var10004 = null;
         Object var10005 = null;
         Object var10006 = null;
         boolean var10007 = false;
         Object var10008 = null;
         ComposerKt.sourceInformationMarkerStart($composer, 1745903180, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer var31 = $composer;
         boolean invalid$iv = $composer.changed($destination.ordinal())
            | $composer.changed($libraryShelf)
            | $composer.changed($onOpenAllPlaylists)
            | $composer.changedInstance($accountPlaylists)
            | $composer.changed($hidden$delegate)
            | $composer.changed($openedCollectionId)
            | $composer.changed($onOpenAccountPlaylist)
            | $composer.changedInstance($localPlaylists)
            | $composer.changed($onOpenLocalPlaylist);
         int $i$f$cache = 0;
         Object it$iv = var31.rememberedValue();
         int var17/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10009;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10009 = it$iv;
         } else {
            Object var28 = null;
            boolean var27 = false;
            Object var26 = null;
            Object var25 = null;
            Object var24 = null;
            boolean var23 = false;
            PaddingValues var22 = var10002;
            LazyListState var21 = $playlistsState;
            Modifier var20 = var10000;
            int var18/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleSidebar$2$2$18$1 */ = 0;
            Function1 var29 = DesktopAppleChromeKt::DesktopAppleSidebar$lambda$3$1$18$0$0;
            var10000 = var20;
            var10001 = var21;
            var10002 = var22;
            var10003 = var23;
            var10004 = var24;
            var10005 = var25;
            var10006 = var26;
            var10007 = var27;
            var10008 = var28;
            Object value$iv = var29;
            var31.updateRememberedValue(value$iv);
            var10009 = value$iv;
         }

         Function1 var30 = (Function1)var10009;
         ComposerKt.sourceInformationMarkerEnd($composer);
         LazyDslKt.LazyColumn(
            var10000,
            var10001,
            var10002,
            var10003,
            (Vertical)var10004,
            (Horizontal)var10005,
            (FlingBehavior)var10006,
            var10007,
            (OverscrollEffect)var10008,
            var30,
            $composer,
            390,
            504
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final boolean DesktopAppleSidebar$lambda$3$2$3(State<Boolean> $overSettings$delegate) {
      State $this$getValue$iv = $overSettings$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Map<String, String> DesktopAppleSidebar$lambda$0(State<? extends Map<String, String>> $hidden$delegate) {
      State $this$getValue$iv = $hidden$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Map<String, String>)$this$getValue$iv.getValue();
   }

   private static final boolean DesktopAppleSidebar$lambda$1(State<Boolean> $collapsed$delegate) {
      State $this$getValue$iv = $collapsed$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit DesktopAppleSidebar$lambda$2(
      DesktopDestination $destination,
      boolean $settingsOpen,
      List $accountPlaylists,
      List $localPlaylists,
      String $openedCollectionId,
      String $libraryShelf,
      Function1 $onDestinationSelected,
      Function1 $onOpenLibraryShelf,
      Function0 $onOpenAllPlaylists,
      Function1 $onOpenAccountPlaylist,
      Function1 $onOpenLocalPlaylist,
      Function0 $onOpenSettings,
      boolean $signedIn,
      String $accountAvatar,
      Function0 $onOpenAccounts,
      boolean $canGoBack,
      Function0 $onBack,
      int $$changed,
      int $$changed1,
      Composer $composer,
      int $force
   ) {
      DesktopAppleSidebar(
         $destination,
         $settingsOpen,
         $accountPlaylists,
         $localPlaylists,
         $openedCollectionId,
         $libraryShelf,
         $onDestinationSelected,
         $onOpenLibraryShelf,
         $onOpenAllPlaylists,
         $onOpenAccountPlaylist,
         $onOpenLocalPlaylist,
         $onOpenSettings,
         $signedIn,
         $accountAvatar,
         $onOpenAccounts,
         $canGoBack,
         $onBack,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebar$lambda$4(
      DesktopDestination $destination,
      boolean $settingsOpen,
      List $accountPlaylists,
      List $localPlaylists,
      String $openedCollectionId,
      String $libraryShelf,
      Function1 $onDestinationSelected,
      Function1 $onOpenLibraryShelf,
      Function0 $onOpenAllPlaylists,
      Function1 $onOpenAccountPlaylist,
      Function1 $onOpenLocalPlaylist,
      Function0 $onOpenSettings,
      boolean $signedIn,
      String $accountAvatar,
      Function0 $onOpenAccounts,
      boolean $canGoBack,
      Function0 $onBack,
      int $$changed,
      int $$changed1,
      Composer $composer,
      int $force
   ) {
      DesktopAppleSidebar(
         $destination,
         $settingsOpen,
         $accountPlaylists,
         $localPlaylists,
         $openedCollectionId,
         $libraryShelf,
         $onDestinationSelected,
         $onOpenLibraryShelf,
         $onOpenAllPlaylists,
         $onOpenAccountPlaylist,
         $onOpenLocalPlaylist,
         $onOpenSettings,
         $signedIn,
         $accountAvatar,
         $onOpenAccounts,
         $canGoBack,
         $onBack,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1)
      );
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -838284075, startOffset = 14777, endOffset = 15034)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopSidebarBackButton$lambda$0(boolean $canGoBack, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C227@14787L241:DesktopAppleChrome.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-838284075, $changed, -1, "com.music.bitchord.desktop.DesktopSidebarBackButton.<anonymous> (DesktopAppleChrome.kt:227)");
         }

         ImageVector var3 = BitChordIcons.INSTANCE.getChevronLeft();
         String var4 = DesktopStrings.INSTANCE.get("back", "Back");
         long var5 = $canGoBack
            ? DesktopAppleArtistUiKt.getDesktopAppleText()
            : Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(DesktopAppleArtistUiKt.getDesktopAppleSecondary(), 0.4F, 0.0F, 0.0F, 0.0F, 14, null);
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         Modifier var7 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var3, var4, var7, var5, $composer, 384, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopSidebarBackButton$lambda$1(boolean $canGoBack, Function0 $onBack, int $$changed, Composer $composer, int $force) {
      DesktopSidebarBackButton($canGoBack, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebarRail$lambda$0$0$0$0(Function1 $onDestinationSelected) {
      $onDestinationSelected.invoke(DesktopDestination.SEARCH);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebarRail$lambda$0$0$1$0(Function1 $onDestinationSelected) {
      $onDestinationSelected.invoke(DesktopDestination.LISTEN_NOW);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebarRail$lambda$0$0$2$0(Function1 $onDestinationSelected) {
      $onDestinationSelected.invoke(DesktopDestination.EXPLORE);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebarRail$lambda$0$0$3$0(Function0 $onOpenAllPlaylists) {
      $onOpenAllPlaylists.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebarRail$lambda$0$0$4$0(Function1 $onDestinationSelected) {
      $onDestinationSelected.invoke(DesktopDestination.HISTORY);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebarRail$lambda$0$0$5$0(Function1 $onDestinationSelected) {
      $onDestinationSelected.invoke(DesktopDestination.DOWNLOADS);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebarRail$lambda$0$0$6$0(Function1 $onDestinationSelected) {
      $onDestinationSelected.invoke(DesktopDestination.LOCAL_MUSIC);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebarRail$lambda$0$1$0$0() {
      DesktopSidebarVisibility.INSTANCE.setCollapsed(false);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSidebarRail$lambda$1(
      DesktopDestination $destination,
      boolean $settingsOpen,
      boolean $signedIn,
      String $accountAvatar,
      Map $hidden,
      Function1 $onDestinationSelected,
      Function0 $onOpenAllPlaylists,
      Function0 $onOpenSettings,
      Function0 $onOpenAccounts,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      DesktopAppleSidebarRail(
         $destination,
         $settingsOpen,
         $signedIn,
         $accountAvatar,
         $hidden,
         $onDestinationSelected,
         $onOpenAllPlaylists,
         $onOpenSettings,
         $onOpenAccounts,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopSidebarRailItem$lambda$1(
      ImageVector $icon, String $label, boolean $selected, Function0 $onClick, int $$changed, Composer $composer, int $force
   ) {
      DesktopSidebarRailItem($icon, $label, $selected, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final MixBlend DesktopAppleFloatingPlayer$lambda$0$0(State $mixBlend) {
      return (MixBlend)$mixBlend.getValue();
   }

   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$0$0$0(Function1 $onShuffleChange, boolean $shuffle) {
      $onShuffleChange.invoke(!$shuffle);
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1975850413, startOffset = 23961, endOffset = 24465)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$0$2$0(boolean $isPlaying, boolean $isLoading, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C423@24143L296:DesktopAppleChrome.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1975850413,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleFloatingPlayer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleChrome.kt:423)"
            );
         }

         ImageVector var4 = !$isPlaying && !$isLoading ? BitChordIcons.INSTANCE.getTransportPlay() : BitChordIcons.INSTANCE.getTransportPause();
         String var5 = $isPlaying ? DesktopStrings.INSTANCE.get("pause", "Pause") : DesktopStrings.INSTANCE.get("play", "Play");
         long var6 = DesktopWebPlayerKt.getWebPrimary();
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 28;
         int $i$f$getDp = 0;
         Modifier var8 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var4, var5, var8, var6, $composer, 3456, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -724783250, startOffset = 24574, endOffset = 24948)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$0$2$1(boolean $liveRadio, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C428@24604L318:DesktopAppleChrome.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -724783250,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleFloatingPlayer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleChrome.kt:428)"
            );
         }

         ImageVector var3 = $liveRadio ? BitChordIcons.INSTANCE.getStop() : BitChordIcons.INSTANCE.getTransportNext();
         String var4 = $liveRadio ? DesktopStrings.INSTANCE.get("d_stop_radio", "Stop radio") : DesktopStrings.INSTANCE.get("widget_next", "Next");
         long var5 = DesktopWebPlayerKt.getWebPrimary();
         Modifier var10000 = Modifier.Companion;
         float var10001;
         if ($liveRadio) {
            int $this$dp$iv = 24;
            int $i$f$getDp = 0;
            var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         } else {
            int $this$dp$iv = 26;
            int $i$f$getDp = 0;
            var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         Modifier var7 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, var10001);
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var3, var4, var7, var5, $composer, 3072, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$0$3$0(Function1 $onRepeatModeChange, DesktopRepeatMode $repeatMode) {
      $onRepeatModeChange.invoke($repeatMode.next());
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1059734189, startOffset = 23253, endOffset = 23461)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$0$1(boolean $shuffle, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C414@23279L160:DesktopAppleChrome.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1059734189,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleFloatingPlayer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleChrome.kt:414)"
            );
         }

         ImageVector var3 = BitChordIcons.INSTANCE.getTransportShuffle();
         String var4 = DesktopStrings.INSTANCE.get("shuffle", "Shuffle");
         long var5 = $shuffle ? DesktopAccentKt.getDesktopAccent() : DesktopWebPlayerKt.getWebSecondary();
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 28;
         int $i$f$getDp = 0;
         Modifier var7 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var3, var4, var7, var5, $composer, 384, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 796748516, startOffset = 25089, endOffset = 25563)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$0$4(DesktopRepeatMode $repeatMode, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C434@25115L426:DesktopAppleChrome.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               796748516,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleFloatingPlayer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleChrome.kt:434)"
            );
         }

         ImageVector var3 = $repeatMode == DesktopRepeatMode.ONE ? BitChordIcons.INSTANCE.getTransportRepeatOne() : BitChordIcons.INSTANCE.getTransportRepeat();
         String var4 = $repeatMode.menuLabel();
         long var5 = $repeatMode == DesktopRepeatMode.OFF ? DesktopWebPlayerKt.getWebSecondary() : DesktopAccentKt.getDesktopAccent();
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 28;
         int $i$f$getDp = 0;
         Modifier var7 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var3, var4, var7, var5, $composer, 384, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final float DesktopAppleFloatingPlayer$lambda$5$0$0$1$0(State $currentProgress$delegate) {
      return DesktopAppleFloatingPlayer$lambda$1($currentProgress$delegate);
   }

   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$0$0(State $reveal$delegate, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha(1.0F - DesktopAppleFloatingPlayer$lambda$5$0$0$2$8($reveal$delegate));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$1$0(Function0 $onToggleLike, Song $song, boolean $liveRadio) {
      if ($onToggleLike != null && $song != null && !$liveRadio) {
         $onToggleLike.invoke();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$5$0$0(MutableState $volumeMenu$delegate) {
      DesktopAppleFloatingPlayer$lambda$4($volumeMenu$delegate, true);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$5$2$0(MutableState $volumeMenu$delegate) {
      DesktopAppleFloatingPlayer$lambda$4($volumeMenu$delegate, false);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$5$3$1$0(Function1 $onShuffleChange, boolean $shuffle) {
      $onShuffleChange.invoke(!$shuffle);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$5$3$3$0(Function1 $onRepeatModeChange, DesktopRepeatMode $repeatMode) {
      $onRepeatModeChange.invoke($repeatMode.next());
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$5$3$6$0(Function0 $onOpenAudioOutput, MutableState $volumeMenu$delegate) {
      DesktopAppleFloatingPlayer$lambda$4($volumeMenu$delegate, false);
      $onOpenAudioOutput.invoke();
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 5177357, startOffset = 30192, endOffset = 30307)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$5$3$0(boolean $shuffle, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C506@30194L111:DesktopAppleChrome.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               5177357,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleFloatingPlayer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleChrome.kt:506)"
            );
         }

         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $shuffle ? DesktopStrings.INSTANCE.get("shuffle_on", "Shuffle On") : DesktopStrings.INSTANCE.get("shuffle_off", "Shuffle Off"),
            null,
            0L,
            null,
            0L,
            null,
            null,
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
            0,
            0,
            262142
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1495245770, startOffset = 30410, endOffset = 30442)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$5$3$2(DesktopRepeatMode $repeatMode, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C507@30412L28:DesktopAppleChrome.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1495245770,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleFloatingPlayer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleChrome.kt:507)"
            );
         }

         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $repeatMode.menuLabel(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 0, 0, 262142
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 758758216, startOffset = 30866, endOffset = 31018)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$5$3$5(boolean $liveRadio, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C513@30868L148:DesktopAppleChrome.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               758758216,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleFloatingPlayer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleChrome.kt:513)"
            );
         }

         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $liveRadio
               ? DesktopStrings.INSTANCE.get("d_radio_system_output", "Radio uses system default output")
               : DesktopStrings.INSTANCE.get("audio_output", "Audio Output"),
            null,
            0L,
            null,
            0L,
            null,
            null,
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
            0,
            0,
            262142
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -452190373, startOffset = 29373, endOffset = 29985)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$5$1(float $volume, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C500@29751L204:DesktopAppleChrome.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -452190373,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleFloatingPlayer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleChrome.kt:495)"
            );
         }

         ImageVector icon = $volume <= 0.0F
            ? VolumeOffKt.getVolumeOff(Rounded.INSTANCE)
            : ($volume < 0.5F ? VolumeDownKt.getVolumeDown(Rounded.INSTANCE) : VolumeUpKt.getVolumeUp(Rounded.INSTANCE));
         String var4 = DesktopStrings.INSTANCE.get("volume_and_audio_output", "Volume and audio output");
         long var5 = DesktopWebPlayerKt.getWebPrimary();
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 18;
         int $i$f$getDp = 0;
         Modifier var7 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(icon, var4, var7, var5, $composer, 3456, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1821530856, startOffset = 30070, endOffset = 31324)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$5$3(
      boolean $narrow,
      boolean $liveRadio,
      Function1 $onShuffleChange,
      boolean $shuffle,
      Function1 $onRepeatModeChange,
      DesktopRepeatMode $repeatMode,
      Function0 $onOpenAudioOutput,
      float $volume,
      Function1 $onVolumeChange,
      MutableState $volumeMenu$delegate,
      ColumnScope $this$DesktopDropdownMenu,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopDropdownMenu, "$this$DesktopDropdownMenu");
      ComposerKt.sourceInformation($composer, "C509@30563L209,513@30866L152,516@31216L43,512@30805L489:DesktopAppleChrome.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1821530856,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleFloatingPlayer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleChrome.kt:505)"
            );
         }

         if ($narrow && !$liveRadio) {
            $composer.startReplaceGroup(1686125786);
            ComposerKt.sourceInformation($composer, "506@30192L115,506@30319L29,506@30168L181,507@30410L32,507@30454L41,507@30386L110");
            Function2 var10000 = ComposableLambdaKt.rememberComposableLambda(
               5177357, true, DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$5$3$0, $composer, 54
            );
            ComposerKt.sourceInformationMarkerStart($composer, 1855512149, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer contentAlignment$iv = $composer;
            boolean invalid$iv = $composer.changed($onShuffleChange) | $composer.changed($shuffle);
            int $i$f$cache = 0;
            Object it$iv = contentAlignment$iv.rememberedValue();
            int var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var81;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var81 = (Function0)it$iv;
            } else {
               Function2 var43 = var10000;
               int var19/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1$1$3$2$5$4$2 */ = 0;
               var81 = DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$5$3$1$0;
               var10000 = var43;
               Object value$iv = var81;
               contentAlignment$iv.updateRememberedValue(value$iv);
               var81 = (Function0)value$iv;
            }

            Function0 modifier$iv = var81;
            ComposerKt.sourceInformationMarkerEnd($composer);
            SkikoMenu_skikoKt.DropdownMenuItem(var10000, modifier$iv, null, null, null, false, null, null, null, $composer, 6, 508);
            var10000 = ComposableLambdaKt.rememberComposableLambda(
               -1495245770, true, DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$5$3$2, $composer, 54
            );
            ComposerKt.sourceInformationMarkerStart($composer, 1855516481, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            contentAlignment$iv = $composer;
            invalid$iv = $composer.changed($onRepeatModeChange) | $composer.changed($repeatMode.ordinal());
            $i$f$cache = 0;
            it$iv = contentAlignment$iv.rememberedValue();
            var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var81 = (Function0)it$iv;
            } else {
               Function2 var75 = var10000;
               int var66/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1$1$3$2$5$4$4 */ = 0;
               var81 = DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$5$3$3$0;
               var10000 = var75;
               Object value$iv = var81;
               contentAlignment$iv.updateRememberedValue(value$iv);
               var81 = (Function0)value$iv;
            }

            modifier$iv = var81;
            ComposerKt.sourceInformationMarkerEnd($composer);
            SkikoMenu_skikoKt.DropdownMenuItem(var10000, modifier$iv, null, null, null, false, null, null, null, $composer, 6, 508);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(1686510186);
            $composer.endReplaceGroup();
         }

         Modifier var78 = Modifier.Companion;
         int $this$dp$iv = 180;
         int $i$f$getDp = 0;
         var78 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var78, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         $this$dp$iv = 16;
         $i$f$getDp = 0;
         Modifier var47 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var78, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 2, null
         );
         Composer var58 = $composer;
         int $changed$iv = 6;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            var58, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         Modifier var70 = var47;
         Object value$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var58;
         int $changed$iv$iv = 112 & $changed$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var70);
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
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, (MeasurePolicy)value$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var36/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$DesktopAppleFloatingPlayer_u24lambda_u245_u240_u240_u242_u249_u245_u243_u244 = BoxScopeInstance.INSTANCE;
         int var40/* $VF was: $i$a$-Box-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1$1$3$2$5$4$5 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -476977536, "C510@30657L81:DesktopAppleChrome.kt#crriy5");
         int $this$dp$ivx = 4;
         int $i$f$getDpx = 0;
         float var10006 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
         $this$dp$ivx = 8;
         $i$f$getDpx = 0;
         DesktopThinSliderKt.DesktopThinSlider_JAuAM6k/* $VF was: DesktopThinSlider-JAuAM6k */(
            $volume,
            $onVolumeChange,
            null,
            null,
            false,
            null,
            var10006,
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx),
            0L,
            0L,
            0L,
            $composerx,
            14155776,
            0,
            1852
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var58);
         boolean var48 = !$liveRadio;
         Function2 var80 = ComposableLambdaKt.rememberComposableLambda(
            758758216, true, DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$5$3$5, $composer, 54
         );
         ComposerKt.sourceInformationMarkerStart($composer, 1855540867, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer var56 = $composer;
         boolean invalid$iv = $composer.changed($onOpenAudioOutput);
         $changed$iv = 0;
         $i$f$Box = (int)var56.rememberedValue();
         int var68/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var85;
         if (!invalid$iv && $i$f$Box != Composer.Companion.getEmpty()) {
            var85 = $i$f$Box;
         } else {
            Function2 var76 = var80;
            int var71/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1$1$3$2$5$4$7 */ = 0;
            var85 = DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$5$3$6$0;
            var80 = var76;
            value$iv = var85;
            var56.updateRememberedValue(value$iv);
            var85 = (Function0)value$iv;
         }

         Function0 var53 = var85;
         ComposerKt.sourceInformationMarkerEnd($composer);
         SkikoMenu_skikoKt.DropdownMenuItem(
            var80,
            var53,
            null,
            ComposableSingletons$DesktopAppleChromeKt.INSTANCE.getLambda$1502146533$desktopApp(),
            null,
            var48,
            null,
            null,
            null,
            $composer,
            3078,
            468
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 658405909, startOffset = 27975, endOffset = 28371)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$2(boolean $liked, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C479@28005L340:DesktopAppleChrome.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               658405909,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleFloatingPlayer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleChrome.kt:479)"
            );
         }

         ImageVector var3 = $liked ? BitChordIcons.INSTANCE.getStarFilled() : BitChordIcons.INSTANCE.getStar();
         String var4 = $liked
            ? DesktopStrings.INSTANCE.get("d_remove_from_favourites", "Remove from Favourites")
            : DesktopStrings.INSTANCE.get("d_favourite", "Favourite");
         long var5 = $liked ? DesktopAccentKt.getDesktopAccent() : DesktopWebPlayerKt.getWebPrimary();
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 18;
         int $i$f$getDp = 0;
         Modifier var7 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var3, var4, var7, var5, $composer, 384, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 74463628, startOffset = 28468, endOffset = 28839)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$3(DesktopSidePanel $sidePanel, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C484@28498L315:DesktopAppleChrome.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               74463628,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleFloatingPlayer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleChrome.kt:484)"
            );
         }

         ImageVector var3 = $sidePanel == DesktopSidePanel.LYRICS ? BitChordIcons.INSTANCE.getLyrics() : BitChordIcons.INSTANCE.getLyricsOff();
         String var4 = DesktopStrings.INSTANCE.get("open_lyrics", "Lyrics");
         long var5 = $sidePanel == DesktopSidePanel.LYRICS ? DesktopAccentKt.getDesktopAccent() : DesktopWebPlayerKt.getWebPrimary();
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 18;
         int $i$f$getDp = 0;
         Modifier var7 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var3, var4, var7, var5, $composer, 384, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1668797261, startOffset = 28935, endOffset = 29230)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$4(DesktopSidePanel $sidePanel, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C489@28965L239:DesktopAppleChrome.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1668797261,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleFloatingPlayer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleChrome.kt:489)"
            );
         }

         ImageVector var3 = BitChordIcons.INSTANCE.getQueue();
         String var4 = DesktopStrings.INSTANCE.get("up_next", "Up Next");
         long var5 = $sidePanel == DesktopSidePanel.QUEUE ? DesktopAccentKt.getDesktopAccent() : DesktopWebPlayerKt.getWebPrimary();
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 18;
         int $i$f$getDp = 0;
         Modifier var7 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var3, var4, var7, var5, $composer, 384, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleFloatingPlayer$lambda$5$0$0$2$10$0(State $reveal$delegate, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha(DesktopAppleFloatingPlayer$lambda$5$0$0$2$8($reveal$delegate));
      float var10001 = 1.0F - DesktopAppleFloatingPlayer$lambda$5$0$0$2$8($reveal$delegate);
      int $this$dp$iv = 8;
      int $i$f$getDp = 0;
      $this$graphicsLayer.setTranslationX(
         var10001 * $this$graphicsLayer.toPx_0680j_4/* $VF was: toPx-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv))
      );
      return Unit.INSTANCE;
   }

   private static final boolean DesktopAppleFloatingPlayer$lambda$5$0$0$2$2(State<Boolean> $overVolume$delegate) {
      State $this$getValue$iv = $overVolume$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean DesktopAppleFloatingPlayer$lambda$5$0$0$2$3(State<Boolean> $overSlider$delegate) {
      State $this$getValue$iv = $overSlider$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final boolean DesktopAppleFloatingPlayer$lambda$5$0$0$2$5(MutableState<Boolean> $sliderOpen$delegate) {
      State $this$getValue$iv = $sliderOpen$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopAppleFloatingPlayer$lambda$5$0$0$2$6(MutableState<Boolean> $sliderOpen$delegate, boolean var1) {
      MutableState $this$setValue$iv = $sliderOpen$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final float DesktopAppleFloatingPlayer$lambda$5$0$0$2$8(State<Float> $reveal$delegate) {
      State $this$getValue$iv = $reveal$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final float DesktopAppleFloatingPlayer$lambda$1(State<Float> $currentProgress$delegate) {
      State $this$getValue$iv = $currentProgress$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final boolean DesktopAppleFloatingPlayer$lambda$3(MutableState<Boolean> $volumeMenu$delegate) {
      State $this$getValue$iv = $volumeMenu$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopAppleFloatingPlayer$lambda$4(MutableState<Boolean> $volumeMenu$delegate, boolean var1) {
      MutableState $this$setValue$iv = $volumeMenu$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   @FunctionKeyMeta(key = -1141690800, startOffset = 21821, endOffset = 31886)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleFloatingPlayer$lambda$5(
      Song $song,
      State $currentProgress$delegate,
      MixPulse $mixPulse,
      long $durationMs,
      long $positionMs,
      boolean $liveRadio,
      Function1 $onSeek,
      Function0 $onOpenNowPlaying,
      Function1 $onShuffleChange,
      boolean $shuffle,
      Function1 $onRepeatModeChange,
      DesktopRepeatMode $repeatMode,
      Function0 $onPrevious,
      boolean $previousEnabled,
      Function0 $onPlayPause,
      Function0 $onStopRadio,
      Function0 $onNext,
      boolean $isPlaying,
      boolean $isLoading,
      float $volume,
      Function1 $onVolumeChange,
      Function0 $onToggleLike,
      Function0 $onOpenLyrics,
      Function0 $onOpenQueue,
      boolean $liked,
      DesktopSidePanel $sidePanel,
      MutableState $volumeMenu$delegate,
      Function0 $onOpenAudioOutput,
      BoxWithConstraintsScope $this$BoxWithConstraints,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C398@22326L28,395@22101L9779:DesktopAppleChrome.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1141690800, $dirty, -1, "com.music.bitchord.desktop.DesktopAppleFloatingPlayer.<anonymous> (DesktopAppleChrome.kt:391)");
         }

         float var10000 = $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */();
         int $this$dp$iv = 550;
         int $i$f$getDp = 0;
         boolean narrow = Dp.compareTo_0680j_4/* $VF was: compareTo-0680j_4 */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)) < 0;
         Modifier var372 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         $this$dp$iv = 56;
         $i$f$getDp = 0;
         Modifier var373 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var372, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         $this$dp$iv = 20;
         $i$f$getDp = 0;
         Modifier var200 = DesktopAppKt.desktopBarGlass(
            ClipKt.clip(
               ShadowKt.shadow_s4CzXII$default/* $VF was: shadow-s4CzXII$default */(
                  var373,
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv),
                  RoundedCornerShapeKt.getCircleShape(),
                  false,
                  Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.2F, 0.0F, 0.0F, 0.0F, 14, null
                  ),
                  Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.2F, 0.0F, 0.0F, 0.0F, 14, null
                  ),
                  4,
                  null
               ),
               RoundedCornerShapeKt.getCircleShape()
            ),
            RoundedCornerShapeKt.getCircleShape(),
            $composer,
            0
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
         Modifier modifier$iv$iv = var200;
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
         int var55/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var58/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$DesktopAppleFloatingPlayer_u24lambda_u245_u240 = BoxScopeInstance.INSTANCE;
         int var62/* $VF was: $i$a$-Box-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1892954203, "C400@22380L9490:DesktopAppleChrome.kt#crriy5");
         Modifier var374 = $this$DesktopAppleFloatingPlayer_u24lambda_u245_u240.matchParentSize(Modifier.Companion);
         int $this$dp$ivx = 16;
         int $i$f$getDpx = 0;
         Modifier var204 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var374, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 2, null
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$ivxx = $composerx;
         short $changed$ivxx = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, verticalAlignment$iv, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         Modifier modifier$iv$ivx = var204;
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
         int var83/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var86/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         RowScope $this$DesktopAppleFloatingPlayer_u24lambda_u245_u240_u240 = RowScopeInstance.INSTANCE;
         int var90/* $VF was: $i$a$-Row-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, 1988783384, "C408@22879L2702,444@25677L19,442@25598L472,453@26087L5769:DesktopAppleChrome.kt#crriy5"
         );
         Modifier var10001;
         if (narrow) {
            var10001 = Modifier.Companion;
         } else {
            var10001 = Modifier.Companion;
            int $this$dp$ivxx = 184;
            int $i$f$getDpxx = 0;
            var10001 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
         }

         Modifier var375 = Modifier.Companion.then(var10001);
         int $this$dp$ivxx = 8;
         int $i$f$getDpxx = 0;
         Modifier var207 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var375, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 0.0F, 11, null
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal var212 = Arrangement.INSTANCE.getSpaceBetween();
         androidx.compose.ui.Alignment.Vertical propagateMinConstraints$ivx = Alignment.Companion.getCenterVertically();
         Composer $composer$ivxxxx = $composerxx;
         Object it$iv = 432;
         int $i$f$Rowx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxxxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$ivxx = RowKt.rowMeasurePolicy(var212, propagateMinConstraints$ivx, $composer$ivxxxx, 14 & it$iv >> 3 | 112 & it$iv >> 3);
         Modifier modifier$iv$ivxx = var207;
         MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
         Composer $composer$iv$ivxx = $composer$ivxxxx;
         int $changed$iv$ivxx = 112 & it$iv << 3;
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
         int var111/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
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
         Composer $composer$ivxxxxx = $composer$iv$iv$ivxx;
         int var114/* $VF was: $i$a$-Layout-RowKt$Row$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxxx = 6 | 112 & it$iv >> 6;
         Composer $composerxxx = $composer$ivxxxxx;
         RowScope $this$DesktopAppleFloatingPlayer_u24lambda_u245_u240_u240_u240 = RowScopeInstance.INSTANCE;
         int var118/* $VF was: $i$a$-Row-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, 844569481, "C416@23482L1488:DesktopAppleChrome.kt#crriy5");
         if (narrow) {
            $composerxxx.startReplaceGroup(844786852);
            $composerxxx.endReplaceGroup();
         } else {
            $composerxxx.startReplaceGroup(1412715799);
            ComposerKt.sourceInformation($composerxxx, "413@23200L29,413@23253L208,413@23180L281");
            ComposerKt.sourceInformationMarkerStart($composerxxx, 1412716187, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer overVolume$delegate = $composerxxx;
            boolean invalid$iv = $composerxxx.changed($onShuffleChange) | $composerxxx.changed($shuffle);
            int $i$f$cache = 0;
            Object it$ivx = overVolume$delegate.rememberedValue();
            int var123/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var376;
            if (!invalid$iv && it$ivx != Composer.Companion.getEmpty()) {
               var376 = it$ivx;
            } else {
               int var124/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1$1$1$1 */ = 0;
               Object value$iv = DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$0$0$0;
               overVolume$delegate.updateRememberedValue(value$iv);
               var376 = value$iv;
            }

            Function0 volumeHover = (Function0)var376;
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            PillTransportButton(
               volumeHover,
               !$liveRadio,
               null,
               ComposableLambdaKt.rememberComposableLambda(
                  1059734189, true, DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$0$1, $composerxxx, 54
               ),
               $composerxxx,
               3072,
               4
            );
            $composerxxx.endReplaceGroup();
         }

         int $this$dp$ivxxx = 6;
         int $i$f$getDpxxx = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var249 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
         androidx.compose.ui.Alignment.Vertical var255 = Alignment.Companion.getCenterVertically();
         Composer var260 = $composerxxx;
         int $changed$ivxxxxx = 432;
         int $i$f$Rowxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var260, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Modifier modifier$iv = Modifier.Companion;
         MeasurePolicy measurePolicy$ivxxx = RowKt.rowMeasurePolicy(var249, var255, var260, 14 & $changed$ivxxxxx >> 3 | 112 & $changed$ivxxxxx >> 3);
         Modifier var291 = modifier$iv;
         Object value$iv = measurePolicy$ivxxx;
         Composer $this$dp$ivxxxx = var260;
         int var129/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 112 & $changed$ivxxxxx << 3;
         int $i$f$Layoutxxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $this$dp$ivxxxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($this$dp$ivxxxx, 0));
         CompositionLocalMap localMap$iv$ivxxx = $this$dp$ivxxxx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxxx = ComposedModifierKt.materializeModifier($this$dp$ivxxxx, var291);
         Function0 $i$f$cache = ComposeUiNode.Companion.getConstructor();
         Composer it$ivx = $this$dp$ivxxxx;
         int var136/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 6 | 896 & var129/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ << 6;
         int $i$f$ReusableComposeNodexxx = 0;
         ComposerKt.sourceInformationMarkerStart(it$ivx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!(it$ivx.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         it$ivx.startReusableNode();
         if (it$ivx.getInserting()) {
            it$ivx.createNode($i$f$cache);
         } else {
            it$ivx.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxxx = Updater.constructor_impl/* $VF was: constructor-impl */(it$ivx);
         int var139/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, (MeasurePolicy)value$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxx, localMap$iv$ivxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxx, compositeKeyHash$iv$ivxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxx, materialized$iv$ivxxx, ComposeUiNode.Companion.getSetModifier());
         int compositeKeyHash$iv$ivxxxx = 14 & var136/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ >> 6;
         Composer $composer$ivxxxxxx = it$ivx;
         int var142/* $VF was: $i$a$-Layout-RowKt$Row$1$ivxx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int factory$iv$iv$ivxxx = 6 | 112 & $changed$ivxxxxx >> 6;
         Composer $composer$iv$iv$ivxxx = $composer$ivxxxxxx;
         RowScope $this$DesktopAppleFloatingPlayer_u24lambda_u245_u240_u240_u240_u242 = RowScopeInstance.INSTANCE;
         int var146/* $VF was: $i$a$-Row-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1$1$1$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$ivxxx, -871086903, "C417@23612L267,420@23961L504,420@23904L561,427@24574L374,427@24490L458:DesktopAppleChrome.kt#crriy5"
         );
         PillTransportButton(
            $onPrevious,
            $previousEnabled && $song != null,
            null,
            ComposableSingletons$DesktopAppleChromeKt.INSTANCE.getLambda$_555685130$desktopApp/* $VF was: getLambda$-555685130$desktopApp */(),
            $composer$iv$iv$ivxxx,
            3072,
            4
         );
         PillTransportButton(
            $onPlayPause,
            $song != null,
            null,
            ComposableLambdaKt.rememberComposableLambda(
               1975850413, true, DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$0$2$0, $composer$iv$iv$ivxxx, 54
            ),
            $composer$iv$iv$ivxxx,
            3072,
            4
         );
         PillTransportButton(
            $liveRadio ? $onStopRadio : $onNext,
            $song != null,
            null,
            ComposableLambdaKt.rememberComposableLambda(
               -724783250, true, DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$0$2$1, $composer$iv$iv$ivxxx, 54
            ),
            $composer$iv$iv$ivxxx,
            3072,
            4
         );
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxxx);
         it$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd(it$ivx);
         ComposerKt.sourceInformationMarkerEnd($this$dp$ivxxxx);
         ComposerKt.sourceInformationMarkerEnd(var260);
         if (narrow) {
            $composerxxx.startReplaceGroup(846872036);
            $composerxxx.endReplaceGroup();
         } else {
            $composerxxx.startReplaceGroup(1412774445);
            ComposerKt.sourceInformation($composerxxx, "433@25024L41,433@25089L474,433@25004L559");
            ComposerKt.sourceInformationMarkerStart($composerxxx, 1412774567, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var250 = $composerxxx;
            boolean invalid$iv = $composerxxx.changed($onRepeatModeChange) | $composerxxx.changed($repeatMode.ordinal());
            int $i$f$cachex = 0;
            $changed$ivxxxxx = (int)var250.rememberedValue();
            $i$f$Rowxx = 0;
            Object var377;
            if (!invalid$iv && $changed$ivxxxxx != Composer.Companion.getEmpty()) {
               var377 = $changed$ivxxxxx;
            } else {
               int var281/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1$1$1$4 */ = 0;
               Object value$ivx = DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$0$3$0;
               var250.updateRememberedValue(value$ivx);
               var377 = value$ivx;
            }

            Function0 var296 = (Function0)var377;
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            PillTransportButton(
               var296,
               !$liveRadio,
               null,
               ComposableLambdaKt.rememberComposableLambda(796748516, true, DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$0$4, $composerxxx, 54),
               $composerxxx,
               3072,
               4
            );
            $composerxxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
         Song var378 = $song;
         ComposerKt.sourceInformationMarkerStart($composerxx, 479876877, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer var213 = $composerxx;
         boolean invalid$iv = $composerxx.changed($currentProgress$delegate);
         int $i$f$cachex = 0;
         it$iv = var213.rememberedValue();
         $i$f$Rowx = 0;
         Object var392;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var392 = it$iv;
         } else {
            Song var147 = $song;
            int var224/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1$1$2 */ = 0;
            Function0 var148 = DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$1$0;
            var378 = var147;
            Object value$ivx = var148;
            var213.updateRememberedValue(value$ivx);
            var392 = value$ivx;
         }

         Function0 var208 = (Function0)var392;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         MiniPlayerLcd(
            var378,
            var208,
            $mixPulse,
            $durationMs,
            $positionMs,
            !$liveRadio && $song != null && $durationMs > 0L,
            $onSeek,
            $onOpenNowPlaying,
            RowScope.weight$default($this$DesktopAppleFloatingPlayer_u24lambda_u245_u240_u240, Modifier.Companion, 1.0F, false, 2, null),
            $composerxx,
            0,
            0
         );
         Modifier var379 = Modifier.Companion;
         $this$dp$ivxx = 132;
         $i$f$getDpxx = 0;
         Modifier var210 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var379, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
         Alignment var215 = Alignment.Companion.getCenterEnd();
         $composer$ivxxxx = $composerxx;
         it$iv = 54;
         $i$f$Rowx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxxxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$ivxx = false;
         measurePolicy$ivxx = BoxKt.maybeCachedBoxMeasurePolicy(var215, propagateMinConstraints$ivxx);
         modifier$iv$ivxx = var210;
         measurePolicy$iv$ivxx = measurePolicy$ivxx;
         $composer$iv$ivxx = $composer$ivxxxx;
         $changed$iv$ivxx = 112 & it$iv << 3;
         $i$f$Layoutxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxx, 0));
         localMap$iv$ivxx = $composer$iv$ivxx.getCurrentCompositionLocalMap();
         materialized$iv$ivxx = ComposedModifierKt.materializeModifier($composer$iv$ivxx, modifier$iv$ivxx);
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
         var111/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivxx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
         $composer$ivxxxxx = $composer$iv$iv$ivxx;
         var114/* $VF was: $i$a$-Layout-RowKt$Row$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         $changedxxx = 6 | 112 & it$iv >> 6;
         $composerxxx = $composer$ivxxxxx;
         BoxScope $this$DesktopAppleFloatingPlayer_u24lambda_u245_u240_u240_u242 = BoxScopeInstance.INSTANCE;
         var118/* $VF was: $i$a$-Row-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxxx,
            -1977425807,
            "C458@26494L39,459@26572L39,460@26662L25,461@26738L25,462@26802L34,463@26896L85,463@26857L124,466@27016L81,467@27118L4254:DesktopAppleChrome.kt#crriy5"
         );
         ComposerKt.sourceInformationMarkerStart($composerxxx, -756529337, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer var251 = $composerxxx;
         boolean invalid$ivx = false;
         int $i$f$cachexx = 0;
         $changed$ivxxxxx = (int)var251.rememberedValue();
         $i$f$Rowxx = 0;
         Object var380;
         if ($changed$ivxxxxx == Composer.Companion.getEmpty()) {
            int var282/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1$1$3$volumeHover$1 */ = 0;
            Object value$ivx = InteractionSourceKt.MutableInteractionSource();
            var251.updateRememberedValue(value$ivx);
            var380 = value$ivx;
         } else {
            var380 = $changed$ivxxxxx;
         }

         MutableInteractionSource var293 = (MutableInteractionSource)var380;
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         MutableInteractionSource volumeHover = var293;
         ComposerKt.sourceInformationMarkerStart($composerxxx, -756526841, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer var258 = $composerxxx;
         boolean invalid$ivxx = false;
         $changed$ivxxxxx = 0;
         $i$f$Rowxx = (int)var258.rememberedValue();
         int var284/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if ($i$f$Rowxx == Composer.Companion.getEmpty()) {
            int var298/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1$1$3$sliderHover$1 */ = 0;
            value$iv = InteractionSourceKt.MutableInteractionSource();
            var258.updateRememberedValue(value$iv);
            var380 = value$iv;
         } else {
            var380 = $i$f$Rowxx;
         }

         MutableInteractionSource var252 = (MutableInteractionSource)var380;
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         MutableInteractionSource sliderHover = var252;
         final State overVolume$delegate = HoverInteractionKt.collectIsHoveredAsState(volumeHover, $composerxxx, 6);
         final State overSlider$delegate = HoverInteractionKt.collectIsHoveredAsState(sliderHover, $composerxxx, 6);
         ComposerKt.sourceInformationMarkerStart($composerxxx, -756519486, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer var276 = $composerxxx;
         boolean invalid$ivxxx = false;
         value$iv = 0;
         Object it$ivxx = var276.rememberedValue();
         var129/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (it$ivxx == Composer.Companion.getEmpty()) {
            $i$f$Layoutxxx = 0;
            Object value$ivx = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            var276.updateRememberedValue(value$ivx);
            var380 = value$ivx;
         } else {
            var380 = it$ivxx;
         }

         MutableState var269 = (MutableState)var380;
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         final MutableState sliderOpen$delegate = var269;
         Function0 var383 = DesktopAppleFloatingPlayer$lambda$5$0$0$2$2(overVolume$delegate);
         Function1 var393 = DesktopAppleFloatingPlayer$lambda$5$0$0$2$3(overSlider$delegate);
         ComposerKt.sourceInformationMarkerStart($composerxxx, -756516427, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer var277 = $composerxxx;
         boolean invalid$ivxxxx = $composerxxx.changed(overVolume$delegate) | $composerxxx.changed(overSlider$delegate);
         value$iv = 0;
         it$ivxx = var277.rememberedValue();
         var129/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$ivxxxx && it$ivxx != Composer.Companion.getEmpty()) {
            var10002 = it$ivxx;
         } else {
            Boolean var325 = var393;
            Boolean var326 = var383;
            $i$f$Layoutxxx = 0;
            Function2 var328 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           DesktopAppleChromeKt.DesktopAppleFloatingPlayer$lambda$5$0$0$2$6(
                              sliderOpen$delegate,
                              DesktopAppleChromeKt.DesktopAppleFloatingPlayer$lambda$5$0$0$2$2(overVolume$delegate)
                                 || DesktopAppleChromeKt.DesktopAppleFloatingPlayer$lambda$5$0$0$2$3(overSlider$delegate)
                           );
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
            var383 = var326;
            var393 = var325;
            Object value$ivx = var328;
            var277.updateRememberedValue(value$ivx);
            var10002 = value$ivx;
         }

         Function2 var270 = (Function2)var10002;
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         EffectsKt.LaunchedEffect(var383, var393, var270, $composerxxx, 0);
         State reveal$delegate = AnimateAsStateKt.animateFloatAsState(
            DesktopAppleFloatingPlayer$lambda$5$0$0$2$5(sliderOpen$delegate) ? 1.0F : 0.0F,
            AnimationSpecKt.tween$default(150, 0, null, 6, null),
            0.0F,
            "miniVolume",
            null,
            $composerxxx,
            3120,
            20
         );
         Modifier var278 = $this$DesktopAppleFloatingPlayer_u24lambda_u245_u240_u240_u242.align(Modifier.Companion, Alignment.Companion.getCenterEnd());
         int $this$dp$ivxxxxx = 9;
         value$iv = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var288 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx));
         androidx.compose.ui.Alignment.Vertical var303 = Alignment.Companion.getCenterVertically();
         it$ivxx = $composerxxx;
         int $i$f$getDpxxxx = 432;
         $i$f$Layoutxxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            (Composer)it$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$ivxxxx = RowKt.rowMeasurePolicy(var288, var303, (Composer)it$ivxx, 14 & $i$f$getDpxxxx >> 3 | 112 & $i$f$getDpxxxx >> 3);
         Modifier var332 = var278;
         MeasurePolicy var334 = measurePolicy$ivxxxx;
         Composer var336 = (Composer)it$ivxx;
         int var338 = 112 & $i$f$getDpxxxx << 3;
         var139/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(var336, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         compositeKeyHash$iv$ivxxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var336, 0));
         CompositionLocalMap localMap$iv$ivxxxx = var336.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxxxx = ComposedModifierKt.materializeModifier(var336, var332);
         Function0 var344 = ComposeUiNode.Companion.getConstructor();
         $composer$iv$iv$ivxxx = var336;
         int var346 = 6 | 896 & var338 << 6;
         var146/* $VF was: $i$a$-Row-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1$1$1$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$ivxxx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$ivxxx.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$ivxxx.startReusableNode();
         if ($composer$iv$iv$ivxxx.getInserting()) {
            $composer$iv$iv$ivxxx.createNode(var344);
         } else {
            $composer$iv$iv$ivxxx.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxxxx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivxxx);
         int var150/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxx, var334, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxx, localMap$iv$ivxxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxx, compositeKeyHash$iv$ivxxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
         );
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxx, materialized$iv$ivxxxx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxxxxx = 14 & var346 >> 6;
         Composer $composer$ivxxxxxxx = $composer$iv$iv$ivxxx;
         int var153/* $VF was: $i$a$-Layout-RowKt$Row$1$ivxxx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxxxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxxxx = 6 | 112 & $i$f$getDpxxxx >> 6;
         Composer $composerxxxx = $composer$ivxxxxxxx;
         RowScope $this$DesktopAppleFloatingPlayer_u24lambda_u245_u240_u240_u242_u249 = RowScopeInstance.INSTANCE;
         int var157/* $VF was: $i$a$-Row-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1$1$3$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxxxx,
            601723316,
            "C474@27567L23,478@27873L81,478@27975L396,478@27856L515,483@28468L371,483@28396L443,488@28935L295,488@28864L366,493@29255L2095:DesktopAppleChrome.kt#crriy5"
         );
         Modifier var384 = Modifier.Companion;
         ComposerKt.sourceInformationMarkerStart($composerxxxx, 1681975771, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer contentAlignment$ivx = $composerxxxx;
         boolean invalid$ivxxxxx = $composerxxxx.changed(reveal$delegate);
         int $i$f$cachexxx = 0;
         Object it$ivxxx = contentAlignment$ivx.rememberedValue();
         int var162/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (!invalid$ivxxxxx && it$ivxxx != Composer.Companion.getEmpty()) {
            var393 = (Function1)it$ivxxx;
         } else {
            Modifier var163 = var384;
            int var164/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1$1$3$2$others$1 */ = 0;
            var393 = DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$0$0;
            var384 = var163;
            Object value$ivx = var393;
            contentAlignment$ivx.updateRememberedValue(value$ivx);
            var393 = (Function1)value$ivx;
         }

         Function1 modifier$ivx = var393;
         ComposerKt.sourceInformationMarkerEnd($composerxxxx);
         Modifier others = GraphicsLayerModifierKt.graphicsLayer(var384, modifier$ivx);
         ComposerKt.sourceInformationMarkerStart($composerxxxx, 1681985621, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         contentAlignment$ivx = $composerxxxx;
         invalid$ivxxxxx = $composerxxxx.changed($onToggleLike) | $composerxxxx.changedInstance($song) | $composerxxxx.changed($liveRadio);
         $i$f$cachexxx = 0;
         it$ivxxx = contentAlignment$ivx.rememberedValue();
         var162/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (!invalid$ivxxxxx && it$ivxxx != Composer.Companion.getEmpty()) {
            var383 = (Function0)it$ivxxx;
         } else {
            int var358/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1$1$3$2$1 */ = 0;
            Object value$ivx = DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$1$0;
            contentAlignment$ivx.updateRememberedValue(value$ivx);
            var383 = (Function0)value$ivx;
         }

         Function0 var362 = var383;
         ComposerKt.sourceInformationMarkerEnd($composerxxxx);
         PillActionButton(
            var362,
            false,
            others,
            ComposableLambdaKt.rememberComposableLambda(658405909, true, DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$2, $composerxxxx, 54),
            $composerxxxx,
            3072,
            2
         );
         PillActionButton(
            $onOpenLyrics,
            !$liveRadio,
            others,
            ComposableLambdaKt.rememberComposableLambda(74463628, true, DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$3, $composerxxxx, 54),
            $composerxxxx,
            3072,
            0
         );
         PillActionButton(
            $onOpenQueue,
            !$liveRadio,
            others,
            ComposableLambdaKt.rememberComposableLambda(
               1668797261, true, DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$4, $composerxxxx, 54
            ),
            $composerxxxx,
            3072,
            0
         );
         Composer var353 = $composerxxxx;
         it$ivxxx = 0;
         var162/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var353, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Modifier modifier$ivxx = Modifier.Companion;
         Alignment contentAlignment$ivxx = Alignment.Companion.getTopStart();
         invalid$ivxxxxx = false;
         MeasurePolicy measurePolicy$ivxxxxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivxx, invalid$ivxxxxx);
         Modifier var361 = modifier$ivxx;
         MeasurePolicy measurePolicy$iv$ivxxx = measurePolicy$ivxxxxx;
         Composer $composer$iv$ivxxx = var353;
         int $changed$iv$ivxxx = 112 & it$ivxxx << 3;
         int $i$f$Layoutxxxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$ivxxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivxxxxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$ivxxx, 0));
         CompositionLocalMap localMap$iv$ivxxxxx = $composer$iv$ivxxx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxxxxx = ComposedModifierKt.materializeModifier($composer$iv$ivxxx, var361);
         Function0 factory$iv$iv$ivxxxx = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$ivxxxx = $composer$iv$ivxxx;
         int $changed$iv$iv$ivxxx = 6 | 896 & $changed$iv$ivxxx << 6;
         int $i$f$ReusableComposeNodexxxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv$ivxxxx, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp"
         );
         if (!($composer$iv$iv$ivxxxx.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer$iv$iv$ivxxxx.startReusableNode();
         if ($composer$iv$iv$ivxxxx.getInserting()) {
            $composer$iv$iv$ivxxxx.createNode(factory$iv$iv$ivxxxx);
         } else {
            $composer$iv$iv$ivxxxx.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxxxxx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivxxxx);
         int var180/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxxxxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxxx, measurePolicy$iv$ivxxx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxxx, localMap$iv$ivxxxxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxxx, compositeKeyHash$iv$ivxxxxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */(
            $this$Layout_u24lambda_u240$iv$ivxxxxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
         );
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxxxxx, materialized$iv$ivxxxxx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxxxxxx = 14 & $changed$iv$iv$ivxxx >> 6;
         Composer $composer$ivxxxxxxxx = $composer$iv$iv$ivxxxx;
         int var183/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxxxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxxxxx = 6 | 112 & it$ivxxx >> 6;
         Composer $composerxxxxx = $composer$ivxxxxxxxx;
         BoxScope $this$DesktopAppleFloatingPlayer_u24lambda_u245_u240_u240_u242_u249_u245 = BoxScopeInstance.INSTANCE;
         int var187/* $VF was: $i$a$-Box-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1$1$3$2$5 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxxxxx, 1782642502, "C494@29306L21,494@29373L612,494@29289L696,504@30046L22,504@30070L1254,504@30014L1310:DesktopAppleChrome.kt#crriy5"
         );
         ComposerKt.sourceInformationMarkerStart($composerxxxxx, 334597791, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         Composer $this$cache$iv = $composerxxxxx;
         boolean invalid$ivxxxxxx = false;
         int $i$f$cachexxxx = 0;
         Object it$ivxxxx = $this$cache$iv.rememberedValue();
         int var192/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         if (it$ivxxxx == Composer.Companion.getEmpty()) {
            int var193/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1$1$3$2$5$1 */ = 0;
            Object value$ivx = DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$5$0$0;
            $this$cache$iv.updateRememberedValue(value$ivx);
            var383 = (Function0)value$ivx;
         } else {
            var383 = (Function0)it$ivxxxx;
         }

         Function0 var195 = var383;
         ComposerKt.sourceInformationMarkerEnd($composerxxxxx);
         PillActionButton(
            var195,
            false,
            HoverableKt.hoverable$default(Modifier.Companion, volumeHover, false, 2, null),
            ComposableLambdaKt.rememberComposableLambda(
               -452190373, true, DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$5$1, $composerxxxxx, 54
            ),
            $composerxxxxx,
            3462,
            2
         );
         boolean var387 = DesktopAppleFloatingPlayer$lambda$3($volumeMenu$delegate);
         ComposerKt.sourceInformationMarkerStart($composerxxxxx, 334621472, "CC(remember):DesktopAppleChrome.kt#9igjgp");
         $this$cache$iv = $composerxxxxx;
         invalid$ivxxxxxx = false;
         $i$f$cachexxxx = 0;
         it$ivxxxx = $this$cache$iv.rememberedValue();
         var192/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         if (it$ivxxxx == Composer.Companion.getEmpty()) {
            boolean var196 = var387;
            int var369/* $VF was: $i$a$-cache-DesktopAppleChromeKt$DesktopAppleFloatingPlayer$1$1$1$3$2$5$3 */ = 0;
            Function0 var197 = DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$5$2$0;
            var387 = var196;
            Object value$ivx = var197;
            $this$cache$iv.updateRememberedValue(value$ivx);
            var393 = (Function0)value$ivx;
         } else {
            var393 = (Function0)it$ivxxxx;
         }

         var195 = var393;
         ComposerKt.sourceInformationMarkerEnd($composerxxxxx);
         DesktopSurfacesKt.DesktopDropdownMenu(
            var387,
            var195,
            null,
            ComposableLambdaKt.rememberComposableLambda(
               -1821530856, true, DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$2$9$5$3, $composerxxxxx, 54
            ),
            $composerxxxxx,
            3120,
            4
         );
         ComposerKt.sourceInformationMarkerEnd($composerxxxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxxxxx);
         $composer$iv$iv$ivxxxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxxx);
         ComposerKt.sourceInformationMarkerEnd(var353);
         ComposerKt.sourceInformationMarkerEnd($composerxxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxxxx);
         $composer$iv$iv$ivxxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxxx);
         ComposerKt.sourceInformationMarkerEnd(var336);
         ComposerKt.sourceInformationMarkerEnd((Composer)it$ivxx);
         if (!(DesktopAppleFloatingPlayer$lambda$5$0$0$2$8(reveal$delegate) > 0.0F)) {
            $composerxxx.startReplaceGroup(-1972272926);
            $composerxxx.endReplaceGroup();
         } else {
            $composerxxx.startReplaceGroup(-1972659930);
            ComposerKt.sourceInformation($composerxxx, "526@31727L62,522@31436L380");
            int $this$dp$ivxxxxxx = 4;
            value$iv = 0;
            float var279 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxx);
            value$iv = 4;
            int $i$f$getDpxxxxx = 0;
            float var290 = Dp.constructor_impl/* $VF was: constructor-impl */(value$iv);
            Modifier var388 = Modifier.Companion;
            int $this$dp$ivxxxxxxx = 33;
            $i$f$getDpxxxx = 0;
            Modifier var389 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var388, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxx), 0.0F, 11, null
            );
            int $this$dp$ivxxxxxxxx = 96;
            $i$f$getDpxxxx = 0;
            Modifier var390 = HoverableKt.hoverable$default(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var389, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxxx)),
               sliderHover,
               false,
               2,
               null
            );
            ComposerKt.sourceInformationMarkerStart($composerxxx, -756361858, "CC(remember):DesktopAppleChrome.kt#9igjgp");
            Composer var319 = $composerxxx;
            boolean invalid$ivxxxxxxx = $composerxxx.changed(reveal$delegate);
            int $i$f$cachexxxxx = 0;
            Object it$ivxxxxx = var319.rememberedValue();
            var136/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            if (!invalid$ivxxxxxxx && it$ivxxxxx != Composer.Companion.getEmpty()) {
               var393 = (Function1)it$ivxxxxx;
            } else {
               Modifier var327 = var390;
               $i$f$ReusableComposeNodexxx = 0;
               var393 = DesktopAppleChromeKt::DesktopAppleFloatingPlayer$lambda$5$0$0$2$10$0;
               var390 = var327;
               Object value$ivx = var393;
               var319.updateRememberedValue(value$ivx);
               var393 = (Function1)value$ivx;
            }

            Function1 var313 = var393;
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            Modifier var306 = GraphicsLayerModifierKt.graphicsLayer(var390, var313);
            DesktopThinSliderKt.DesktopThinSlider_JAuAM6k/* $VF was: DesktopThinSlider-JAuAM6k */(
               $volume, $onVolumeChange, var306, null, false, null, var279, var290, 0L, 0L, 0L, $composerxxx, 14155776, 0, 1848
            );
            $composerxxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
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

      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleFloatingPlayer$lambda$6(
      Song $song,
      boolean $isPlaying,
      boolean $isLoading,
      boolean $previousEnabled,
      float $progress,
      long $positionMs,
      long $durationMs,
      float $volume,
      boolean $shuffle,
      DesktopRepeatMode $repeatMode,
      boolean $liked,
      Function0 $onToggleLike,
      Function0 $onPlayPause,
      Function0 $onPrevious,
      Function0 $onNext,
      Function1 $onShuffleChange,
      Function1 $onRepeatModeChange,
      Function1 $onSeek,
      Function0 $onOpenNowPlaying,
      Function0 $onOpenLyrics,
      Function0 $onOpenQueue,
      Function1 $onVolumeChange,
      Function0 $onOpenAudioOutput,
      DesktopSidePanel $sidePanel,
      boolean $liveRadio,
      Function0 $onStopRadio,
      int $$changed,
      int $$changed1,
      int $$changed2,
      Composer $composer,
      int $force
   ) {
      DesktopAppleFloatingPlayer(
         $song,
         $isPlaying,
         $isLoading,
         $previousEnabled,
         $progress,
         $positionMs,
         $durationMs,
         $volume,
         $shuffle,
         $repeatMode,
         $liked,
         $onToggleLike,
         $onPlayPause,
         $onPrevious,
         $onNext,
         $onShuffleChange,
         $onRepeatModeChange,
         $onSeek,
         $onOpenNowPlaying,
         $onOpenLyrics,
         $onOpenQueue,
         $onVolumeChange,
         $onOpenAudioOutput,
         $sidePanel,
         $liveRadio,
         $onStopRadio,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1),
         RecomposeScopeImplKt.updateChangedFlags($$changed2)
      );
      return Unit.INSTANCE;
   }

   private static final Unit PillTransportButton$lambda$0$0(boolean $enabled, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha($enabled ? 1.0F : 0.4F);
      return Unit.INSTANCE;
   }

   private static final Unit PillTransportButton$lambda$2(
      Function0 $onClick, boolean $enabled, Modifier $modifier, Function2 $content, int $$changed, int $$default, Composer $composer, int $force
   ) {
      PillTransportButton($onClick, $enabled, $modifier, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit PillActionButton$lambda$0$0(boolean $enabled, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha($enabled ? 1.0F : 0.4F);
      return Unit.INSTANCE;
   }

   private static final Unit PillActionButton$lambda$2(
      Function0 $onClick, boolean $enabled, Modifier $modifier, Function2 $content, int $$changed, int $$default, Composer $composer, int $force
   ) {
      PillActionButton($onClick, $enabled, $modifier, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit MiniPlayerLcd$lambda$9$0$0$8$1$0$0(Animatable $coverFade, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha(((Number)$coverFade.getValue()).floatValue());
      return Unit.INSTANCE;
   }

   private static final Unit MiniPlayerLcd$lambda$9$0$0$9$0(State $expand$delegate, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha(MiniPlayerLcd$lambda$8($expand$delegate));
      return Unit.INSTANCE;
   }

   private static final String MiniPlayerLcd$lambda$9$0$0$1(MutableState<String> $coverUrl$delegate) {
      State $this$getValue$iv = $coverUrl$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void MiniPlayerLcd$lambda$9$0$0$2(MutableState<String> $coverUrl$delegate, String var1) {
      MutableState $this$setValue$iv = $coverUrl$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final String MiniPlayerLcd$lambda$9$0$0$4(MutableState<String> $coverOld$delegate) {
      State $this$getValue$iv = $coverOld$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void MiniPlayerLcd$lambda$9$0$0$5(MutableState<String> $coverOld$delegate, String var1) {
      MutableState $this$setValue$iv = $coverOld$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit MiniPlayerLcd$lambda$9$0$1$0(State $focus$delegate, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha(1.0F - 0.7F * MiniPlayerLcd$lambda$5($focus$delegate));
      return Unit.INSTANCE;
   }

   private static final Unit MiniPlayerLcd$lambda$9$2$0(State $focus$delegate, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha(MiniPlayerLcd$lambda$5($focus$delegate));
      return Unit.INSTANCE;
   }

   private static final Unit MiniPlayerLcd$lambda$9$3$0(State $focus$delegate, GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha(MiniPlayerLcd$lambda$5($focus$delegate));
      return Unit.INSTANCE;
   }

   private static final Unit MiniPlayerLcd$lambda$9$5$0(
      Function0 $progress, MixPulse $mixPulse, State $focus$delegate, MutableState $scrub$delegate, DrawScope $this$drawBehind
   ) {
      Intrinsics.checkNotNullParameter($this$drawBehind, "$this$drawBehind");
      int $this$dp$iv = 2;
      int $i$f$getDp = 0;
      float var23 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
      $i$f$getDp = 2;
      int $i$f$getDpx = 0;
      float var26 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
      float other$iv = MiniPlayerLcd$lambda$5($focus$delegate);
      int var9/* $VF was: $i$f$times-u2uoSUM */ = 0;
      float var27 = Dp.constructor_impl/* $VF was: constructor-impl */(var26 * other$iv);
      $i$f$getDpx = 0;
      float barHeight = $this$drawBehind.toPx_0680j_4/* $VF was: toPx-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */(var23 + var27));
      $i$f$getDp = 6;
      $i$f$getDpx = 0;
      float var29 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
      $i$f$getDpx = 1;
      var9/* $VF was: $i$f$times-u2uoSUM */ = 0;
      float var35 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
      float other$ivx = MiniPlayerLcd$lambda$5($focus$delegate);
      int var10/* $VF was: $i$f$times-u2uoSUMx */ = 0;
      float var36 = Dp.constructor_impl/* $VF was: constructor-impl */(var35 * other$ivx);
      var9/* $VF was: $i$f$times-u2uoSUM */ = 0;
      float bottomInset = $this$drawBehind.toPx_0680j_4/* $VF was: toPx-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */(var29 - var36));
      long var37/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$drawBehind.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      var10/* $VF was: $i$f$times-u2uoSUMx */ = 0;
      long value$iv$iv = var37/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
      int $i$f$unpackFloat2 = 0;
      int bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
      int $i$f$floatFromBits = 0;
      float top = Float.intBitsToFloat(bits$iv$iv$iv) - bottomInset - barHeight;
      long var42/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */ = $this$drawBehind.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      int var46/* $VF was: $i$f$getWidth-impl */ = 0;
      long value$iv$ivx = var42/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */;
      bits$iv$iv$iv = 0;
      $i$f$floatFromBits = (int)(value$iv$ivx >> 32);
      int $i$f$floatFromBitsx = 0;
      float width = Float.intBitsToFloat($i$f$floatFromBits);
      Float var10000 = MiniPlayerLcd$lambda$3($scrub$delegate);
      float base = RangesKt.coerceIn(var10000 != null ? var10000 : ((Number)$progress.invoke()).floatValue(), 0.0F, 1.0F);
      float fill = base + (1.0F - base) * $mixPulse.getCover();
      float x$iv = barHeight / 2.0F;
      float y$iv = x$iv;
      $i$f$floatFromBits = 0;
      float var65 = x$iv;
      float val2$iv$iv = y$iv;
      int $i$f$packFloats = 0;
      long v1$iv$iv = Float.floatToRawIntBits(var65);
      long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
      value$iv$iv = CornerRadius.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);
      long var10001 = DesktopWebPlayerKt.getWebPageQuaternary();
      float var49 = 0.0F;
      float y$ivx = top;
      $i$f$floatFromBits = 0;
      float var66 = var49;
      val2$iv$iv = y$ivx;
      $i$f$packFloats = 0;
      v1$iv$iv = Float.floatToRawIntBits(var66);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
      long var10002 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);
      float var50 = width;
      float height$iv = barHeight;
      $i$f$floatFromBits = 0;
      float var67 = var50;
      val2$iv$iv = height$iv;
      $i$f$packFloats = 0;
      v1$iv$iv = Float.floatToRawIntBits(var67);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
      DrawScope.drawRoundRect_u_Aw5IA$default/* $VF was: drawRoundRect-u-Aw5IA$default */(
         $this$drawBehind,
         var10001,
         var10002,
         Size.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L),
         value$iv$iv,
         null,
         0.0F,
         null,
         0,
         240,
         null
      );
      var10001 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
         Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), MixPulse.alpha$default($mixPulse, 0.64F, 0.0F, 2, null), 0.0F, 0.0F, 0.0F, 14, null
      );
      float var51 = 0.0F;
      float y$ivxx = top;
      $i$f$floatFromBits = 0;
      float var68 = var51;
      val2$iv$iv = y$ivxx;
      $i$f$packFloats = 0;
      v1$iv$iv = Float.floatToRawIntBits(var68);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
      var10002 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);
      float var52 = width * fill;
      float height$ivx = barHeight;
      $i$f$floatFromBits = 0;
      float var69 = var52;
      val2$iv$iv = height$ivx;
      $i$f$packFloats = 0;
      v1$iv$iv = Float.floatToRawIntBits(var69);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
      DrawScope.drawRoundRect_u_Aw5IA$default/* $VF was: drawRoundRect-u-Aw5IA$default */(
         $this$drawBehind,
         var10001,
         var10002,
         Size.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L),
         value$iv$iv,
         null,
         0.0F,
         null,
         0,
         240,
         null
      );
      return Unit.INSTANCE;
   }

   private static final boolean MiniPlayerLcd$lambda$1(State<Boolean> $overStrip$delegate) {
      State $this$getValue$iv = $overStrip$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Float MiniPlayerLcd$lambda$3(MutableState<Float> $scrub$delegate) {
      State $this$getValue$iv = $scrub$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Float)$this$getValue$iv.getValue();
   }

   private static final void MiniPlayerLcd$lambda$4(MutableState<Float> $scrub$delegate, Float var1) {
      MutableState $this$setValue$iv = $scrub$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final float MiniPlayerLcd$lambda$5(State<Float> $focus$delegate) {
      State $this$getValue$iv = $focus$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final boolean MiniPlayerLcd$lambda$7(State<Boolean> $overCover$delegate) {
      State $this$getValue$iv = $overCover$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final float MiniPlayerLcd$lambda$8(State<Float> $expand$delegate) {
      State $this$getValue$iv = $expand$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final Unit MiniPlayerLcd$lambda$10(
      Song $song,
      Function0 $progress,
      MixPulse $mixPulse,
      long $durationMs,
      long $positionMs,
      boolean $seekable,
      Function1 $onSeek,
      Function0 $onOpenNowPlaying,
      Modifier $modifier,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      MiniPlayerLcd(
         $song,
         $progress,
         $mixPulse,
         $durationMs,
         $positionMs,
         $seekable,
         $onSeek,
         $onOpenNowPlaying,
         $modifier,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }
}
