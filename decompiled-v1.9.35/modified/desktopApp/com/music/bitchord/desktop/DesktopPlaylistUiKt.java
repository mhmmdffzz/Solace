package com.music.bitchord.desktop;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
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
import androidx.compose.foundation.layout.Arrangement.Horizontal;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonKt;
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
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.Alignment.Vertical;
import androidx.compose.ui.Modifier.Companion;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import com.music.bitchord.data.model.PlaylistPrivacy;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.data.model.UiState;
import com.music.bitchord.data.model.UserPlaylist;
import com.music.bitchord.data.model.UiState.Error;
import com.music.bitchord.data.model.UiState.Loading;
import com.music.bitchord.data.model.UiState.Success;
import com.music.bitchord.ui.components.ContextClick_jvmKt;
import com.music.bitchord.ui.icons.BitChordIcons;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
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
   d1 = "\u0000v\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a¥\u0001\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00102\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016H\u0001¢\u0006\u0002\u0010\u0017\u001aQ\u0010\u0018\u001a\u00020\u00012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00162\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013H\u0003¢\u0006\u0002\u0010\u001a\u001aI\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016H\u0001¢\u0006\u0002\u0010\u001e\u001aC\u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016H\u0001¢\u0006\u0002\u0010\"\u001a\u009e\u0001\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2B\u0010%\u001a>\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u00010\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162#\u0010*\u001a\u001f\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0016\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b+H\u0001¢\u0006\u0002\u0010,\u001aE\u0010-\u001a\u00020\u00012\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0018\u00100\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0004\u0012\u00020\u00010\u0010H\u0003¢\u0006\u0002\u00101\u001a[\u00102\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00103\u001a\u0002042\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u00010\u0010H\u0003¢\u0006\u0002\u0010:\u001a.\u0010;\u001a\u00020\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\u0011\u0010<\u001a\r\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b+H\u0003¢\u0006\u0002\u0010=\u001a\u001d\u0010>\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\u000eH\u0003¢\u0006\u0002\u0010@\u001a\u0015\u0010A\u001a\u00020\u00012\u0006\u0010B\u001a\u00020\u000eH\u0003¢\u0006\u0002\u0010C\u001a\u0015\u0010D\u001a\u00020\u00012\u0006\u0010E\u001a\u00020\u000eH\u0003¢\u0006\u0002\u0010C\u001a?\u0010F\u001a\u00020\u00012\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\u000e2\b\b\u0002\u0010?\u001a\u00020\u000e2\b\b\u0002\u0010J\u001a\u00020\n2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016H\u0003¢\u0006\u0002\u0010L\u001aA\u0010M\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\n2\u0006\u0010N\u001a\u00020\u000e2\u0006\u0010O\u001a\u00020\n2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016H\u0003¢\u0006\u0002\u0010Q\u001a3\u0010R\u001a\u00020\u00012\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\u000e2\u0006\u0010S\u001a\u00020\n2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016H\u0003¢\u0006\u0002\u0010T\"\u0018\u0010G\u001a\u00020H*\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010V¨\u0006W²\u0006\n\u0010X\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010Y\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\u0016\u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00050[X\u008a\u0084\u0002²\u0006\u0012\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\u0010\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u008a\u008e\u0002²\u0006\f\u0010]\u001a\u0004\u0018\u00010\u000eX\u008a\u008e\u0002²\u0006\n\u0010^\u001a\u000209X\u008a\u008e\u0002²\u0006\n\u0010_\u001a\u000204X\u008a\u008e\u0002²\u0006\u0010\u0010`\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005X\u008a\u008e\u0002",
   d2 = {
         "DesktopPlaylistDialog",
         "",
         "song",
         "Lcom/music/bitchord/data/model/Song;",
         "accountPlaylists",
         "",
         "Lcom/music/bitchord/data/model/UserPlaylist;",
         "localPlaylists",
         "Lcom/music/bitchord/desktop/DesktopPlaylist;",
         "signedIn",
         "",
         "canUseAccount",
         "busy",
         "error",
         "",
         "onPickAccount",
         "Lkotlin/Function1;",
         "onPickLocal",
         "onCreate",
         "Lkotlin/Function2;",
         "Lcom/music/bitchord/data/model/PlaylistPrivacy;",
         "onDismiss",
         "Lkotlin/Function0;",
         "(Lcom/music/bitchord/data/model/Song;Ljava/util/List;Ljava/util/List;ZZZLjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V",
         "NewPlaylistForm",
         "onBack",
         "(Lkotlin/jvm/functions/Function0;ZZLjava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V",
         "DesktopRenamePlaylistDialog",
         "current",
         "onRename",
         "(Ljava/lang/String;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "DesktopDeletePlaylistDialog",
         "title",
         "onDelete",
         "(Ljava/lang/String;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "DesktopReorderPlaylistDialog",
         "browseId",
         "onSave",
         "Lkotlin/ParameterName;",
         "name",
         "original",
         "reordered",
         "songContextMenu",
         "Landroidx/compose/runtime/Composable;",
         "(Ljava/lang/String;ZLjava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)V",
         "ReorderableSongList",
         "songs",
         "draft",
         "onReorder",
         "(Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V",
         "ReorderSongRow",
         "number",
         "",
         "onDragStart",
         "onDragEnd",
         "onDragCancel",
         "onDrag",
         "",
         "(Lcom/music/bitchord/data/model/Song;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V",
         "DesktopDialogFrame",
         "content",
         "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V",
         "DialogHeading",
         "subtitle",
         "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V",
         "DialogSectionHeading",
         "text",
         "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V",
         "DialogError",
         "message",
         "DialogAction",
         "icon",
         "Landroidx/compose/ui/graphics/vector/ImageVector;",
         "label",
         "enabled",
         "onClick",
         "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V",
         "DialogButtons",
         "confirmLabel",
         "confirmEnabled",
         "onConfirm",
         "(ZLjava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "PrivacyPill",
         "selected",
         "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "getIcon",
         "(Lcom/music/bitchord/data/model/PlaylistPrivacy;)Landroidx/compose/ui/graphics/vector/ImageVector;",
         "desktopApp",
         "creating",
         "privacy",
         "entries",
         "Lcom/music/bitchord/data/model/UiState;",
         "live",
         "dragged",
         "totalDrag",
         "startIndex",
         "startOrder"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopPlaylistUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopPlaylistUi.kt\ncom/music/bitchord/desktop/DesktopPlaylistUiKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 14 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,744:1\n1128#2,6:745\n1128#2,6:751\n1128#2,6:757\n1128#2,6:763\n1128#2,6:769\n1128#2,6:775\n1128#2,6:922\n1128#2,6:928\n1128#2,6:939\n1128#2,6:1019\n1128#2,6:1065\n1128#2,6:1071\n1128#2,6:1077\n1128#2,6:1083\n1128#2,6:1089\n1128#2,6:1095\n1128#2,6:1101\n1128#2,6:1107\n1128#2,6:1113\n1128#2,6:1119\n1128#2,6:1125\n1128#2,6:1131\n1128#2,3:1137\n1131#2,3:1145\n1128#2,6:1183\n1128#2,6:1189\n1128#2,6:1227\n1128#2,6:1233\n1128#2,6:1239\n1128#2,6:1245\n1128#2,6:1261\n1128#2,6:1301\n1128#2,6:1383\n1128#2,6:1423\n1128#2,6:1429\n1128#2,6:1636\n1128#2,6:1642\n1128#2,6:1651\n1128#2,6:1657\n1128#2,6:1703\n1128#2,6:1754\n1128#2,6:1760\n1128#2,6:1802\n1128#2,6:1891\n122#3:781\n122#3:855\n122#3:856\n122#3:857\n122#3:938\n122#3:976\n122#3:985\n122#3:986\n122#3:1030\n122#3:1059\n122#3:1060\n122#3:1267\n122#3:1300\n122#3:1307\n122#3:1308\n122#3:1309\n122#3:1310\n122#3:1311\n122#3:1389\n122#3:1390\n122#3:1435\n122#3:1480\n122#3:1481\n122#3:1482\n122#3:1483\n122#3:1484\n122#3:1485\n122#3:1486\n122#3:1519\n122#3:1520\n122#3:1561\n122#3:1590\n122#3:1591\n122#3:1596\n122#3:1597\n122#3:1630\n122#3:1631\n122#3:1663\n122#3:1664\n122#3:1696\n122#3:1701\n122#3:1702\n122#3:1709\n122#3:1719\n122#3:1720\n122#3:1721\n122#3:1816\n122#3:1848\n122#3:1853\n122#3:1885\n122#3:1890\n99#4:782\n96#4,9:783\n106#4:853\n99#4:858\n96#4,9:859\n106#4:984\n99#4:987\n97#4,8:988\n106#4:1029\n99#4,6:1031\n106#4:1064\n99#4:1268\n96#4,9:1269\n106#4:1351\n99#4:1487\n96#4,9:1488\n106#4:1560\n99#4,6:1562\n106#4:1595\n99#4:1598\n96#4,9:1599\n106#4:1635\n81#5,6:792\n88#5,6:807\n81#5,6:824\n88#5,6:839\n96#5:848\n96#5:852\n81#5,6:868\n88#5,6:883\n81#5,6:900\n88#5,6:915\n96#5:936\n81#5,6:954\n88#5,6:969\n96#5:979\n96#5:983\n81#5,6:996\n88#5,6:1011\n96#5:1028\n81#5,6:1037\n88#5,6:1052\n96#5:1063\n81#5,6:1159\n88#5,6:1174\n81#5,6:1205\n88#5,6:1220\n96#5:1253\n96#5:1258\n81#5,6:1278\n88#5,6:1293\n81#5,6:1322\n88#5,6:1337\n96#5:1346\n96#5:1350\n81#5,6:1361\n88#5,6:1376\n81#5,6:1401\n88#5,6:1416\n81#5,6:1446\n88#5,6:1461\n96#5:1470\n96#5:1474\n96#5:1478\n81#5,6:1497\n88#5,6:1512\n81#5,6:1531\n88#5,6:1546\n96#5:1555\n96#5:1559\n81#5,6:1568\n88#5,6:1583\n96#5:1594\n81#5,6:1608\n88#5,6:1623\n96#5:1634\n81#5,6:1674\n88#5,6:1689\n96#5:1699\n81#5,6:1732\n88#5,6:1747\n96#5:1768\n81#5,6:1780\n88#5,6:1795\n96#5:1810\n81#5,6:1826\n88#5,6:1841\n96#5:1851\n81#5,6:1863\n88#5,6:1878\n96#5:1888\n391#6,9:798\n400#6:813\n391#6,9:830\n400#6,3:845\n401#6,2:850\n391#6,9:874\n400#6:889\n391#6,9:906\n400#6:921\n401#6,2:934\n391#6,9:960\n400#6:975\n401#6,2:977\n401#6,2:981\n391#6,9:1002\n400#6:1017\n401#6,2:1026\n391#6,9:1043\n400#6:1058\n401#6,2:1061\n391#6,9:1165\n400#6:1180\n391#6,9:1211\n400#6:1226\n401#6,2:1251\n401#6,2:1256\n391#6,9:1284\n400#6:1299\n391#6,9:1328\n400#6,3:1343\n401#6,2:1348\n391#6,9:1367\n400#6:1382\n391#6,9:1407\n400#6:1422\n391#6,9:1452\n400#6,3:1467\n401#6,2:1472\n401#6,2:1476\n391#6,9:1503\n400#6:1518\n391#6,9:1537\n400#6,3:1552\n401#6,2:1557\n391#6,9:1574\n400#6:1589\n401#6,2:1592\n391#6,9:1614\n400#6:1629\n401#6,2:1632\n391#6,9:1680\n400#6:1695\n401#6,2:1697\n391#6,9:1738\n400#6:1753\n401#6,2:1766\n391#6,9:1786\n400#6:1801\n401#6,2:1808\n391#6,9:1832\n400#6:1847\n401#6,2:1849\n391#6,9:1869\n400#6:1884\n401#6,2:1886\n87#7:814\n84#7,9:815\n94#7:849\n87#7:1148\n83#7,10:1149\n87#7:1195\n84#7,9:1196\n94#7:1254\n94#7:1259\n87#7:1312\n84#7,9:1313\n94#7:1347\n87#7:1436\n84#7,9:1437\n94#7:1471\n87#7:1521\n84#7,9:1522\n94#7:1556\n87#7:1770\n84#7,9:1771\n94#7:1811\n1#8:854\n70#9:890\n67#9,9:891\n77#9:937\n70#9:945\n68#9,8:946\n77#9:980\n70#9:1352\n68#9,8:1353\n70#9:1391\n67#9,9:1392\n77#9:1475\n77#9:1479\n70#9:1665\n68#9,8:1666\n77#9:1700\n70#9:1722\n67#9,9:1723\n77#9:1769\n70#9:1817\n68#9,8:1818\n77#9:1852\n70#9:1854\n68#9,8:1855\n77#9:1889\n2068#10:1018\n2069#10:1025\n1749#10:1140\n1782#10,4:1141\n2077#10,2:1181\n2079#10:1255\n1739#10:1899\n1814#10,3:1900\n1939#10,3:1903\n75#11:1260\n85#12:1648\n117#12,2:1649\n85#12:1710\n117#12,2:1711\n85#12:1713\n117#12,2:1714\n85#12:1716\n117#12,2:1717\n85#12:1812\n85#12:1813\n117#12,2:1814\n85#12:1906\n117#12,2:1907\n85#12:1909\n117#12,2:1910\n85#12:1912\n117#12,2:1913\n85#12:1915\n117#12,2:1916\n85#12:1918\n117#12,2:1919\n59#13:1897\n90#14:1898\n*S KotlinDebug\n*F\n+ 1 DesktopPlaylistUi.kt\ncom/music/bitchord/desktop/DesktopPlaylistUiKt\n*L\n91#1:745,6\n183#1:751,6\n184#1:757,6\n185#1:763,6\n188#1:769,6\n190#1:775,6\n237#1:922,6\n232#1:928,6\n243#1:939,6\n258#1:1019,6\n287#1:1065,6\n288#1:1071,6\n289#1:1077,6\n290#1:1083,6\n366#1:1089,6\n373#1:1095,6\n442#1:1101,6\n443#1:1107,6\n444#1:1113,6\n445#1:1119,6\n446#1:1125,6\n447#1:1131,6\n457#1:1137,3\n457#1:1145,3\n466#1:1183,6\n469#1:1189,6\n482#1:1227,6\n488#1:1233,6\n492#1:1239,6\n496#1:1245,6\n525#1:1261,6\n534#1:1301,6\n587#1:1383,6\n606#1:1423,6\n608#1:1429,6\n149#1:1636,6\n165#1:1642,6\n98#1:1651,6\n109#1:1657,6\n139#1:1703,6\n310#1:1754,6\n305#1:1760,6\n411#1:1802,6\n421#1:1891,6\n193#1:781\n220#1:855\n221#1:856\n223#1:857\n243#1:938\n246#1:976\n254#1:985\n255#1:986\n264#1:1030\n269#1:1059\n270#1:1060\n525#1:1267\n533#1:1300\n545#1:1307\n548#1:1308\n553#1:1309\n554#1:1310\n555#1:1311\n592#1:1389\n595#1:1390\n611#1:1435\n623#1:1480\n630#1:1481\n641#1:1482\n651#1:1483\n666#1:1484\n667#1:1485\n669#1:1486\n672#1:1519\n673#1:1520\n698#1:1561\n703#1:1590\n704#1:1591\n717#1:1596\n720#1:1597\n727#1:1630\n729#1:1631\n116#1:1663\n122#1:1664\n125#1:1696\n137#1:1701\n139#1:1702\n170#1:1709\n298#1:1719\n299#1:1720\n301#1:1721\n383#1:1816\n386#1:1848\n390#1:1853\n398#1:1885\n404#1:1890\n192#1:782\n192#1:783,9\n192#1:853\n217#1:858\n217#1:859,9\n217#1:984\n253#1:987\n253#1:988,8\n253#1:1029\n263#1:1031,6\n263#1:1064\n524#1:1268\n524#1:1269,9\n524#1:1351\n663#1:1487\n663#1:1488,9\n663#1:1560\n697#1:1562,6\n697#1:1595\n715#1:1598\n715#1:1599,9\n715#1:1635\n192#1:792,6\n192#1:807,6\n201#1:824,6\n201#1:839,6\n201#1:848\n192#1:852\n217#1:868,6\n217#1:883,6\n226#1:900,6\n226#1:915,6\n226#1:936\n242#1:954,6\n242#1:969,6\n242#1:979\n217#1:983\n253#1:996,6\n253#1:1011,6\n253#1:1028\n263#1:1037,6\n263#1:1052,6\n263#1:1063\n458#1:1159,6\n458#1:1174,6\n463#1:1205,6\n463#1:1220,6\n463#1:1253\n458#1:1258\n524#1:1278,6\n524#1:1293,6\n556#1:1322,6\n556#1:1337,6\n556#1:1346\n524#1:1350\n581#1:1361,6\n581#1:1376,6\n593#1:1401,6\n593#1:1416,6\n611#1:1446,6\n611#1:1461,6\n611#1:1470\n593#1:1474\n581#1:1478\n663#1:1497,6\n663#1:1512,6\n674#1:1531,6\n674#1:1546,6\n674#1:1555\n663#1:1559\n697#1:1568,6\n697#1:1583,6\n697#1:1594\n715#1:1608,6\n715#1:1623,6\n715#1:1634\n121#1:1674,6\n121#1:1689,6\n121#1:1699\n295#1:1732,6\n295#1:1747,6\n295#1:1768\n407#1:1780,6\n407#1:1795,6\n407#1:1810\n382#1:1826,6\n382#1:1841,6\n382#1:1851\n389#1:1863,6\n389#1:1878,6\n389#1:1888\n192#1:798,9\n192#1:813\n201#1:830,9\n201#1:845,3\n192#1:850,2\n217#1:874,9\n217#1:889\n226#1:906,9\n226#1:921\n226#1:934,2\n242#1:960,9\n242#1:975\n242#1:977,2\n217#1:981,2\n253#1:1002,9\n253#1:1017\n253#1:1026,2\n263#1:1043,9\n263#1:1058\n263#1:1061,2\n458#1:1165,9\n458#1:1180\n463#1:1211,9\n463#1:1226\n463#1:1251,2\n458#1:1256,2\n524#1:1284,9\n524#1:1299\n556#1:1328,9\n556#1:1343,3\n524#1:1348,2\n581#1:1367,9\n581#1:1382\n593#1:1407,9\n593#1:1422\n611#1:1452,9\n611#1:1467,3\n593#1:1472,2\n581#1:1476,2\n663#1:1503,9\n663#1:1518\n674#1:1537,9\n674#1:1552,3\n663#1:1557,2\n697#1:1574,9\n697#1:1589\n697#1:1592,2\n715#1:1614,9\n715#1:1629\n715#1:1632,2\n121#1:1680,9\n121#1:1695\n121#1:1697,2\n295#1:1738,9\n295#1:1753\n295#1:1766,2\n407#1:1786,9\n407#1:1801\n407#1:1808,2\n382#1:1832,9\n382#1:1847\n382#1:1849,2\n389#1:1869,9\n389#1:1884\n389#1:1886,2\n201#1:814\n201#1:815,9\n201#1:849\n458#1:1148\n458#1:1149,10\n463#1:1195\n463#1:1196,9\n463#1:1254\n458#1:1259\n556#1:1312\n556#1:1313,9\n556#1:1347\n611#1:1436\n611#1:1437,9\n611#1:1471\n674#1:1521\n674#1:1522,9\n674#1:1556\n407#1:1770\n407#1:1771,9\n407#1:1811\n226#1:890\n226#1:891,9\n226#1:937\n242#1:945\n242#1:946,8\n242#1:980\n581#1:1352\n581#1:1353,8\n593#1:1391\n593#1:1392,9\n593#1:1475\n581#1:1479\n121#1:1665\n121#1:1666,8\n121#1:1700\n295#1:1722\n295#1:1723,9\n295#1:1769\n382#1:1817\n382#1:1818,8\n382#1:1852\n389#1:1854\n389#1:1855,8\n389#1:1889\n257#1:1018\n257#1:1025\n457#1:1140\n457#1:1141,4\n459#1:1181,2\n459#1:1255\n498#1:1899\n498#1:1900,3\n499#1:1903,3\n523#1:1260\n91#1:1648\n91#1:1649,2\n183#1:1710\n183#1:1711,2\n184#1:1713\n184#1:1714,2\n287#1:1716\n287#1:1717,2\n366#1:1812\n373#1:1813\n373#1:1814,2\n442#1:1906\n442#1:1907,2\n443#1:1909\n443#1:1910,2\n444#1:1912\n444#1:1913,2\n445#1:1915\n445#1:1916,2\n446#1:1918\n446#1:1919,2\n466#1:1897\n466#1:1898\n*E\n"
)
public final class DesktopPlaylistUiKt {
   @FunctionKeyMeta(key = -658170923, startOffset = 3607, endOffset = 8135)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopPlaylistDialog(
      @Nullable Song song,
      @NotNull List<UserPlaylist> accountPlaylists,
      @NotNull List<DesktopPlaylist> localPlaylists,
      boolean signedIn,
      boolean canUseAccount,
      boolean busy,
      @Nullable String error,
      @NotNull Function1<? super UserPlaylist, Unit> onPickAccount,
      @NotNull Function1<? super DesktopPlaylist, Unit> onPickLocal,
      @NotNull Function2<? super String, ? super PlaylistPrivacy, Unit> onCreate,
      @NotNull Function0<Unit> onDismiss,
      @Nullable Composer $composer,
      int $changed,
      int $changed1
   ) {
      Intrinsics.checkNotNullParameter(accountPlaylists, "accountPlaylists");
      Intrinsics.checkNotNullParameter(localPlaylists, "localPlaylists");
      Intrinsics.checkNotNullParameter(onPickAccount, "onPickAccount");
      Intrinsics.checkNotNullParameter(onPickLocal, "onPickLocal");
      Intrinsics.checkNotNullParameter(onCreate, "onCreate");
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(-658170923);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopPlaylistDialog)N(song,accountPlaylists,localPlaylists,signedIn,canUseAccount,busy,error,onPickAccount,onPickLocal,onCreate,onDismiss)90@4082L41,92@4171L3962,92@4129L4004:DesktopPlaylistUi.kt#crriy5"
      );
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(accountPlaylists) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(localPlaylists) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(signedIn) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(canUseAccount) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(busy) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(error) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onPickAccount) ? 8388608 : 4194304;
      }

      if (($changed & 100663296) == 0) {
         $dirty |= $composer.changedInstance(onPickLocal) ? 67108864 : 33554432;
      }

      if (($changed & 805306368) == 0) {
         $dirty |= $composer.changedInstance(onCreate) ? 536870912 : 268435456;
      }

      if (($changed1 & 6) == 0) {
         $dirty1 |= $composer.changedInstance(onDismiss) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 306783379) != 306783378 || ($dirty1 & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-658170923, $dirty, $dirty1, "com.music.bitchord.desktop.DesktopPlaylistDialog (DesktopPlaylistUi.kt:89)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -1142049250, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var22/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var23/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$DesktopPlaylistDialog$creating$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(song == null, null, 2, null);
            $this$cache$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState var17 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState creating$delegate = var17;
         DesktopDialogFrame(
            onDismiss,
            ComposableLambdaKt.rememberComposableLambda(-1218725780, true, DesktopPlaylistUiKt::DesktopPlaylistDialog$lambda$3, $composer, 54),
            $composer,
            48 | 14 & $dirty1
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var26 = $composer.endRestartGroup();
      if (var26 != null) {
         var26.updateScope(DesktopPlaylistUiKt::DesktopPlaylistDialog$lambda$4);
      }
   }

   @FunctionKeyMeta(key = 847723816, startOffset = 8203, endOffset = 12263)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void NewPlaylistForm(
      Function0<Unit> onBack,
      boolean signedIn,
      boolean busy,
      String error,
      Function2<? super String, ? super PlaylistPrivacy, Unit> onCreate,
      Composer $composer,
      int $changed
   ) {
      $composer = $composer.startRestartGroup(847723816);
      ComposerKt.sourceInformation(
         $composer,
         "C(NewPlaylistForm)N(onBack,signedIn,busy,error,onCreate)182@8382L31,183@8433L52,184@8511L29,187@8693L33,187@8672L54,189@8745L66,191@8817L897,216@9755L1478,262@11642L619:DesktopPlaylistUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onBack) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(signedIn) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(busy) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(error) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onCreate) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(847723816, $dirty, -1, "com.music.bitchord.desktop.NewPlaylistForm (DesktopPlaylistUi.kt:181)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -1381193305, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer focusRequester = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = focusRequester.rememberedValue();
         int var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var15/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$NewPlaylistForm$name$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", null, 2, null);
            focusRequester.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState privacy$delegate = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState name$delegate = privacy$delegate;
         ComposerKt.sourceInformationMarkerStart($composer, -1381191652, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer var107 = $composer;
         boolean invalid$ivx = (boolean)0;
         it$iv = 0;
         var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var107.rememberedValue();
         int var162/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var16/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$NewPlaylistForm$privacy$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(PlaylistPrivacy.PRIVATE, null, 2, null);
            var107.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         MutableState var105 = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         privacy$delegate = var105;
         ComposerKt.sourceInformationMarkerStart($composer, -1381189179, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer var112 = $composer;
         it$iv = false;
         var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         var162/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var112.rememberedValue();
         int var175/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (var162/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ == Composer.Companion.getEmpty()) {
            int var17/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$NewPlaylistForm$focusRequester$1 */ = 0;
            Object value$iv = new FocusRequester();
            var112.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var162/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
         }

         FocusRequester var108 = (FocusRequester)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final FocusRequester focusRequesterx = var108;
         Function1 var379 = Unit.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, -1381183351, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer var113 = $composer;
         it$iv = false;
         var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         var162/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var113.rememberedValue();
         var175/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         Object var10001;
         if (var162/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ == Composer.Companion.getEmpty()) {
            Unit var92 = var379;
            int var185/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$NewPlaylistForm$1 */ = 0;
            Function2 var93 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        FocusRequester.requestFocus_3ESFkO8$default/* $VF was: requestFocus-3ESFkO8$default */(focusRequester, 0, 1, null);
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
            var379 = var92;
            Object value$iv = var93;
            var113.updateRememberedValue(value$iv);
            var10001 = value$iv;
         } else {
            var10001 = var162/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
         }

         Function2 var109 = (Function2)var10001;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var379, var109, $composer, 6);
         ComposerKt.sourceInformationMarkerStart($composer, -1381181654, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         it$iv = $composer;
         boolean invalid$ivxx = ($dirty & 896) == 256 | ($dirty & 57344) == 16384;
         var162/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         var175/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = (int)it$iv.rememberedValue();
         int var186/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (!invalid$ivxx && var175/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ != Composer.Companion.getEmpty()) {
            var379 = var175/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */;
         } else {
            int var192/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$NewPlaylistForm$submit$1 */ = 0;
            Object value$iv = DesktopPlaylistUiKt::NewPlaylistForm$lambda$8$0;
            it$iv.updateRememberedValue(value$iv);
            var379 = (Function0)value$iv;
         }

         Function0 var114 = var379;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Function0 submit = var114;
         Modifier var115 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         if (onBack != null) {
            invalid$ivxx = (boolean)8;
            var162/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            var379 = Dp.constructor_impl/* $VF was: constructor-impl */(invalid$ivxx);
         } else {
            invalid$ivxx = (boolean)22;
            var162/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            var379 = Dp.constructor_impl/* $VF was: constructor-impl */(invalid$ivxx);
         }

         float var133 = var379;
         var162/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 22;
         var175/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         float var154 = Dp.constructor_impl/* $VF was: constructor-impl */(var162/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */);
         var175/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 16;
         var186/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         float var169 = Dp.constructor_impl/* $VF was: constructor-impl */(var175/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */);
         Modifier var116 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(var115, var133, var169, var154, 0.0F, 8, null);
         Vertical var155 = Alignment.Companion.getCenterVertically();
         Composer var170 = $composer;
         short var180 = 384;
         var186/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var170, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var155, var170, 14 & var180 >> 3 | 112 & var180 >> 3);
         Modifier var197 = var116;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var170;
         int $changed$iv$iv = 112 & var180 << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var197);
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
         int var35/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & var180 >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$NewPlaylistForm_u24lambda_u249 = RowScopeInstance.INSTANCE;
         int var39/* $VF was: $i$a$-Row-DesktopPlaylistUiKt$NewPlaylistForm$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1076172031, "C200@9191L517:DesktopPlaylistUi.kt#crriy5");
         if (onBack == null) {
            $composerx.startReplaceGroup(-1076180651);
            $composerx.endReplaceGroup();
            var379 = null;
         } else {
            $composerx.startReplaceGroup(-1076180650);
            ComposerKt.sourceInformation($composerx, "*196@9032L140");
            Function0 it = onBack;
            int var41/* $VF was: $i$a$-let-DesktopPlaylistUiKt$NewPlaylistForm$2$1 */ = 0;
            IconButtonKt.IconButton(
               it,
               null,
               false,
               null,
               null,
               null,
               ComposableSingletons$DesktopPlaylistUiKt.INSTANCE.getLambda$_1210683437$desktopApp/* $VF was: getLambda$-1210683437$desktopApp */(),
               $composerx,
               1572864,
               62
            );
            $composerx.endReplaceGroup();
         }

         Object it$ivx = RowScope.weight$default($this$NewPlaylistForm_u24lambda_u249, Modifier.Companion, 1.0F, false, 2, null);
         Composer $this$dp$iv = $composerx;
         int $changed$ivx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $this$dp$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $this$dp$iv, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3
         );
         Modifier $i$f$getDp = (Modifier)it$ivx;
         MeasurePolicy $i$f$cachex = measurePolicy$ivx;
         Composer it$ivxx = $this$dp$iv;
         int var50/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 112 & $changed$ivx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(it$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(it$ivxx, 0));
         CompositionLocalMap localMap$iv$ivx = it$ivxx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier(it$ivxx, $i$f$getDp);
         Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         Composer value$iv = it$ivxx;
         int $changed$iv$iv$ivx = 6 | 896 & var50/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ << 6;
         int $i$f$ReusableComposeNodex = 0;
         ComposerKt.sourceInformationMarkerStart(value$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!(value$iv.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         value$iv.startReusableNode();
         if (value$iv.getInserting()) {
            value$iv.createNode(factory$iv$iv$ivx);
         } else {
            value$iv.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */(value$iv);
         int var60/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, $i$f$cachex, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivx = value$iv;
         int var63/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerxx = $composer$ivx;
         ColumnScope $this$NewPlaylistForm_u24lambda_u249_u241 = ColumnScopeInstance.INSTANCE;
         int var67/* $VF was: $i$a$-Column-DesktopPlaylistUiKt$NewPlaylistForm$2$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1277403068, "C203@9341L10,201@9233L232,209@9621L10,207@9478L220:DesktopPlaylistUi.kt#crriy5");
         String var68 = DesktopStrings.INSTANCE.get("new_playlist", "New playlist");
         TextStyle var69 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getTitleMedium();
         FontWeight var70 = FontWeight.Companion.getSemiBold();
         long var71 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var68, null, var71, null, 0L, null, var70, null, 0L, null, null, 0L, 0, false, 0, 0, null, var69, $composerxx, 1573248, 0, 131002
         );
         var68 = signedIn ? "Saved to your YouTube Music account" : "Saved on this computer";
         var69 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodySmall();
         long $i$f$getDpx = DesktopAppKt.getDesktopSecondary();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var68, null, $i$f$getDpx, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var69, $composerxx, 384, 0, 131066
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         value$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd(value$iv);
         ComposerKt.sourceInformationMarkerEnd(it$ivxx);
         ComposerKt.sourceInformationMarkerEnd($this$dp$iv);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var170);
         if (error == null) {
            $composer.startReplaceGroup(134013506);
            $composer.endReplaceGroup();
            var379 = null;
         } else {
            $composer.startReplaceGroup(134013507);
            ComposerKt.sourceInformation($composer, "*214@9732L15");
            String var117 = error;
            String it = var117;
            invalid$ivxx = (boolean)0;
            DialogError(it, $composer, 0);
            $composer.endReplaceGroup();
         }

         var379 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         invalid$ivx = (boolean)22;
         int $i$f$getDpxx = 0;
         float var397 = Dp.constructor_impl/* $VF was: constructor-impl */(invalid$ivx);
         invalid$ivx = (boolean)16;
         int $i$f$getDpxxx = 0;
         var379 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(var379, var397, Dp.constructor_impl/* $VF was: constructor-impl */(invalid$ivx));
         invalid$ivx = (boolean)11;
         int $i$f$getDpxxxx = 0;
         var379 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            ClipKt.clip(
               var379,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */(invalid$ivx)
               )
            ),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.08F, 0.0F, 0.0F, 0.0F, 14, null
            ),
            null,
            2,
            null
         );
         invalid$ivx = (boolean)12;
         int $i$f$getDpxxxxx = 0;
         var397 = Dp.constructor_impl/* $VF was: constructor-impl */(invalid$ivx);
         invalid$ivx = (boolean)12;
         int $i$f$getDpxxxxxx = 0;
         Modifier var123 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var379, var397, Dp.constructor_impl/* $VF was: constructor-impl */(invalid$ivx)
         );
         Vertical var157 = Alignment.Companion.getCenterVertically();
         Composer var171 = $composer;
         var180 = 384;
         var186/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var171, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$ivx = Arrangement.INSTANCE.getStart();
         measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$ivx, var157, var171, 14 & var180 >> 3 | 112 & var180 >> 3);
         var197 = var123;
         measurePolicy$iv$iv = measurePolicy$iv;
         $composer$iv$iv = var171;
         $changed$iv$iv = 112 & var180 << 3;
         $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var197);
         factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         $composer$iv$iv$iv = $composer$iv$iv;
         $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         $i$f$ReusableComposeNode = 0;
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

         $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$iv);
         var32/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         $composer$iv = $composer$iv$iv$iv;
         var35/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         $changedx = 6 | 112 & var180 >> 6;
         $composerx = $composer$iv;
         $this$NewPlaylistForm_u24lambda_u249 = RowScopeInstance.INSTANCE;
         var39/* $VF was: $i$a$-Row-DesktopPlaylistUiKt$NewPlaylistForm$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1458742573, "C225@10098L762:DesktopPlaylistUi.kt#crriy5");
         Modifier var262 = RowScope.weight$default($this$NewPlaylistForm_u24lambda_u249, Modifier.Companion, 1.0F, false, 2, null);
         Composer var269 = $composerx;
         int $changed$ivxxx = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            var269, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = (boolean)0;
         measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         $i$f$getDp = var262;
         $i$f$cachex = measurePolicy$ivx;
         it$ivxx = var269;
         var50/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 112 & $changed$ivxxx << 3;
         $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(it$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(it$ivxx, 0));
         localMap$iv$ivx = it$ivxx.getCurrentCompositionLocalMap();
         materialized$iv$ivx = ComposedModifierKt.materializeModifier(it$ivxx, $i$f$getDp);
         factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         value$iv = it$ivxx;
         $changed$iv$iv$ivx = 6 | 896 & var50/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ << 6;
         $i$f$ReusableComposeNodex = 0;
         ComposerKt.sourceInformationMarkerStart(value$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!(value$iv.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         value$iv.startReusableNode();
         if (value$iv.getInserting()) {
            value$iv.createNode(factory$iv$iv$ivx);
         } else {
            value$iv.useNode();
         }

         $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */(value$iv);
         var60/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, $i$f$cachex, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         $composer$ivx = value$iv;
         var63/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         $changedxx = 6 | 112 & $changed$ivxxx >> 6;
         $composerxx = $composer$ivx;
         BoxScope $this$NewPlaylistForm_u24lambda_u2411_u240 = BoxScopeInstance.INSTANCE;
         var67/* $VF was: $i$a$-Column-DesktopPlaylistUiKt$NewPlaylistForm$2$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1989695789, "C233@10496L10,236@10739L12,231@10404L13,229@10326L524:DesktopPlaylistUi.kt#crriy5");
         if (NewPlaylistForm$lambda$1(name$delegate).length() == 0) {
            $composerxx.startReplaceGroup(-1989676353);
            ComposerKt.sourceInformation($composerxx, "227@10252L10,227@10175L124");
            var68 = DesktopStrings.INSTANCE.get("playlist_name", "Playlist name");
            var69 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyLarge();
            long var363 = DesktopAppKt.getDesktopSecondary();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var68, null, var363, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var69, $composerxx, 384, 0, 131066
            );
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(-1989543301);
            $composerxx.endReplaceGroup();
         }

         var68 = NewPlaylistForm$lambda$1(name$delegate);
         var69 = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
            MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyLarge(),
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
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
            16777214,
            null
         );
         SolidColor $this$dp$ivx = new SolidColor(DesktopAccentKt.getDesktopAccent(), null);
         KeyboardOptions var366 = new KeyboardOptions(
            0, null, 0, ImeAction.Companion.getDone_eUduSuo/* $VF was: getDone-eUduSuo */(), null, null, null, 119, null
         );
         ComposerKt.sourceInformationMarkerStart($composerxx, -895449165, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer $this$cache$iv = $composerxx;
         boolean invalid$ivxxx = $composerxx.changed(submit);
         int $i$f$cachexx = 0;
         Object it$ivxxx = $this$cache$iv.rememberedValue();
         int var78/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
         if (!invalid$ivxxx && it$ivxxx != Composer.Companion.getEmpty()) {
            var379 = (Function1)it$ivxxx;
         } else {
            int var80/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$NewPlaylistForm$4$1$1 */ = 0;
            Function1 var81 = DesktopPlaylistUiKt::NewPlaylistForm$lambda$11$0$0$0;
            Object value$ivx = var81;
            $this$cache$iv.updateRememberedValue(value$ivx);
            var379 = (Function1)value$ivx;
         }

         Function1 var83 = var379;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         Object var94 = null;
         byte var95 = 62;
         Object var96 = null;
         Object var97 = null;
         Object var98 = null;
         Object var99 = null;
         Object var100 = null;
         Function1 var101 = var83;
         KeyboardActions var84 = new KeyboardActions(
            var101, (Function1)var100, (Function1)var99, (Function1)var98, (Function1)var97, (Function1)var96, var95, (DefaultConstructorMarker)var94
         );
         Modifier var376 = FocusRequesterModifierKt.focusRequester(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), focusRequesterx);
         String var388 = var68;
         ComposerKt.sourceInformationMarkerStart($composerxx, -895459884, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer var370 = $composerxx;
         boolean invalid$ivxxxx = false;
         it$ivxxx = 0;
         var78/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = (int)var370.rememberedValue();
         int var374/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
         Object var400;
         if (var78/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ == Composer.Companion.getEmpty()) {
            String var79 = var68;
            int var375/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$NewPlaylistForm$4$1$2 */ = 0;
            var400 = DesktopPlaylistUiKt::NewPlaylistForm$lambda$11$0$1$0;
            var388 = var79;
            Object value$ivx = var400;
            var370.updateRememberedValue(value$ivx);
            var400 = (Function1)value$ivx;
         } else {
            var400 = var78/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */;
         }

         Function1 var368 = var400;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         BasicTextFieldKt.BasicTextField(
            var388, var368, var376, false, false, var69, var366, var84, true, 0, 0, null, null, null, $this$dp$ivx, null, $composerxx, 102236208, 0, 48664
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         value$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd(value$iv);
         ComposerKt.sourceInformationMarkerEnd(it$ivxx);
         ComposerKt.sourceInformationMarkerEnd(var269);
         if (NewPlaylistForm$lambda$1(name$delegate).length() > 0) {
            $composerx.startReplaceGroup(1459505606);
            ComposerKt.sourceInformation($composerx, "242@10976L13,241@10906L311");
            Modifier var389 = Modifier.Companion;
            int $this$dp$ivxx = 28;
            $changed$ivx = 0;
            Modifier var390 = ClipKt.clip(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var389, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)),
               RoundedCornerShapeKt.getCircleShape()
            );
            boolean var401 = false;
            Object var10002 = null;
            Object var10003 = null;
            Object var10004 = null;
            ComposerKt.sourceInformationMarkerStart($composerx, -2031126790, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
            Composer var286 = $composerx;
            propagateMinConstraints$iv = (boolean)0;
            int $i$f$cachexxx = 0;
            it$ivx = var286.rememberedValue();
            int var279/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxx */ = 0;
            Object var10005;
            if (it$ivx == Composer.Companion.getEmpty()) {
               Object var86 = null;
               Object var87 = null;
               Object var88 = null;
               boolean var89 = false;
               Modifier var90 = var390;
               int var296/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$NewPlaylistForm$4$2 */ = 0;
               Function0 var91 = DesktopPlaylistUiKt::NewPlaylistForm$lambda$11$1$0;
               var390 = var90;
               var401 = var89;
               var10002 = var88;
               var10003 = var87;
               var10004 = var86;
               Object value$ivx = var91;
               var286.updateRememberedValue(value$ivx);
               var10005 = value$ivx;
            } else {
               var10005 = it$ivx;
            }

            Function0 var264 = (Function0)var10005;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            Modifier var265 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
               var390, var401, (String)var10002, (Role)var10003, (MutableInteractionSource)var10004, var264, 15, null
            );
            Alignment var287 = Alignment.Companion.getCenter();
            Composer var271 = $composerx;
            byte var275 = 48;
            int $i$f$Boxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               var271, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            propagateMinConstraints$iv = (boolean)0;
            measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(var287, propagateMinConstraints$iv);
            $i$f$getDp = var265;
            $i$f$cachex = measurePolicy$ivx;
            it$ivxx = var271;
            var50/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 112 & var275 << 3;
            $i$f$Layoutx = 0;
            ComposerKt.sourceInformationMarkerStart(it$ivxx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(it$ivxx, 0));
            localMap$iv$ivx = it$ivxx.getCurrentCompositionLocalMap();
            materialized$iv$ivx = ComposedModifierKt.materializeModifier(it$ivxx, $i$f$getDp);
            factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
            value$iv = it$ivxx;
            $changed$iv$iv$ivx = 6 | 896 & var50/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ << 6;
            $i$f$ReusableComposeNodex = 0;
            ComposerKt.sourceInformationMarkerStart(value$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(value$iv.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            value$iv.startReusableNode();
            if (value$iv.getInserting()) {
               value$iv.createNode(factory$iv$iv$ivx);
            } else {
               value$iv.useNode();
            }

            $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */(value$iv);
            var60/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, $i$f$cachex, ComposeUiNode.Companion.getSetMeasurePolicy());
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
            $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
            $composer$ivx = value$iv;
            var63/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            $changedxx = 6 | 112 & var275 >> 6;
            $composerxx = $composer$ivx;
            BoxScope $this$NewPlaylistForm_u24lambda_u2411_u242 = BoxScopeInstance.INSTANCE;
            var67/* $VF was: $i$a$-Column-DesktopPlaylistUiKt$NewPlaylistForm$2$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, 211052664, "C245@11076L127:DesktopPlaylistUi.kt#crriy5");
            ImageVector var358 = BitChordIcons.INSTANCE.getClose();
            String var362 = DesktopStrings.INSTANCE.get("clear_name", "Clear name");
            long var364 = DesktopAppKt.getDesktopSecondary();
            Modifier var391 = Modifier.Companion;
            int $this$dp$ivxxx = 18;
            int $i$f$getDpxxxxxxx = 0;
            Modifier var369 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var391, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var358, var362, var369, var364, $composerxx, 3456, 0);
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivx);
            value$iv.endNode();
            ComposerKt.sourceInformationMarkerEnd(value$iv);
            ComposerKt.sourceInformationMarkerEnd(it$ivxx);
            ComposerKt.sourceInformationMarkerEnd(var271);
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(1459827541);
            $composerx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var171);
         if (!signedIn) {
            $composer.startReplaceGroup(135907514);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(135539451);
            ComposerKt.sourceInformation($composer, "251@11263L38,252@11310L320");
            DialogSectionHeading("Who can see it", $composer, 6);
            Modifier var392 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            invalid$ivx = (boolean)22;
            int $i$f$getDpxxxxxxx = 0;
            Modifier var125 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               var392, Dp.constructor_impl/* $VF was: constructor-impl */(invalid$ivx), 0.0F, 2, null
            );
            int $this$dp$ivxx = 8;
            invalid$ivxx = (boolean)0;
            Horizontal var144 = Arrangement.INSTANCE
               .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
            Composer var172 = $composer;
            byte var182 = 54;
            var186/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               var172, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            measurePolicy$iv = RowKt.rowMeasurePolicy(var144, verticalAlignment$iv, var172, 14 & var182 >> 3 | 112 & var182 >> 3);
            var197 = var125;
            measurePolicy$iv$iv = measurePolicy$iv;
            $composer$iv$iv = var172;
            $changed$iv$iv = 112 & var182 << 3;
            $i$f$Layout = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
            localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var197);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$iv = $composer$iv$iv;
            $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
            $i$f$ReusableComposeNode = 0;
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

            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$iv);
            var32/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            $changed$iv = 14 & $changed$iv$iv$iv >> 6;
            $composer$iv = $composer$iv$iv$iv;
            var35/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            $changedx = 6 | 112 & var182 >> 6;
            $composerx = $composer$iv;
            $this$NewPlaylistForm_u24lambda_u249 = RowScopeInstance.INSTANCE;
            var39/* $VF was: $i$a$-Row-DesktopPlaylistUiKt$NewPlaylistForm$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerx, -1227852414, "C:DesktopPlaylistUi.kt#crriy5");
            $composerx.startReplaceGroup(-593796727);
            ComposerKt.sourceInformation($composerx, "*257@11586L20,257@11528L78");
            Iterable $this$forEach$iv = PlaylistPrivacy.getEntries();
            int $i$f$forEach = 0;

            for (Object element$iv : $this$forEach$iv) {
               PlaylistPrivacy option = (PlaylistPrivacy)element$iv;
               propagateMinConstraints$iv = (boolean)0;
               ImageVector var393 = getIcon(option);
               String var402 = option.getLabel();
               boolean var404 = option == NewPlaylistForm$lambda$4(privacy$delegate);
               ComposerKt.sourceInformationMarkerStart($composerx, 153563710, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
               Composer var298 = $composerx;
               boolean invalid$ivxxxxx = $composerx.changed(option.ordinal());
               int $i$f$cachexxx = 0;
               Object it$ivxxxx = var298.rememberedValue();
               var50/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
               Object var405;
               if (!invalid$ivxxxxx && it$ivxxxx != Composer.Companion.getEmpty()) {
                  var405 = it$ivxxxx;
               } else {
                  boolean var316 = var404;
                  String var319 = var402;
                  ImageVector var322 = var393;
                  int var325/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$NewPlaylistForm$5$1$1 */ = 0;
                  factory$iv$iv$ivx = DesktopPlaylistUiKt::NewPlaylistForm$lambda$12$0$0$0;
                  var393 = var322;
                  var402 = var319;
                  var404 = var316;
                  Object value$ivx = factory$iv$iv$ivx;
                  var298.updateRememberedValue(value$ivx);
                  var405 = value$ivx;
               }

               Function0 var334 = (Function0)var405;
               ComposerKt.sourceInformationMarkerEnd($composerx);
               PrivacyPill(var393, var402, var404, var334, $composerx, 0);
            }

            $composerx.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composerx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer$iv$iv$iv.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
            ComposerKt.sourceInformationMarkerEnd(var172);
            $composer.endReplaceGroup();
         }

         Modifier var394 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         invalid$ivx = (boolean)16;
         int $i$f$getDpxxxxxxx = 0;
         float var403 = Dp.constructor_impl/* $VF was: constructor-impl */(invalid$ivx);
         invalid$ivx = (boolean)12;
         int $i$f$getDpxxxxxxxx = 0;
         Modifier var128 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var394, var403, Dp.constructor_impl/* $VF was: constructor-impl */(invalid$ivx)
         );
         Horizontal var147 = Arrangement.INSTANCE.getEnd();
         Vertical var160 = Alignment.Companion.getCenterVertically();
         Composer var173 = $composer;
         var180 = 438;
         var186/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var173, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         measurePolicy$iv = RowKt.rowMeasurePolicy(var147, var160, var173, 14 & var180 >> 3 | 112 & var180 >> 3);
         var197 = var128;
         measurePolicy$iv$iv = measurePolicy$iv;
         $composer$iv$iv = var173;
         $changed$iv$iv = 112 & var180 << 3;
         $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var197);
         factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         $composer$iv$iv$iv = $composer$iv$iv;
         $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         $i$f$ReusableComposeNode = 0;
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

         $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$iv);
         var32/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         $composer$iv = $composer$iv$iv$iv;
         var35/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         $changedx = 6 | 112 & var180 >> 6;
         $composerx = $composer$iv;
         $this$NewPlaylistForm_u24lambda_u249 = RowScopeInstance.INSTANCE;
         var39/* $VF was: $i$a$-Row-DesktopPlaylistUiKt$NewPlaylistForm$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 984694239, "C271@12100L155,271@12033L222:DesktopPlaylistUi.kt#crriy5");
         if (busy) {
            $composerx.startReplaceGroup(984696687);
            ComposerKt.sourceInformation($composerx, "268@11871L101,269@11985L29");
            long var267 = DesktopAccentKt.getDesktopAccent();
            int $this$dp$ivxx = 2;
            int $i$f$getDpxxxxxxxxx = 0;
            float var289 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
            Modifier var395 = Modifier.Companion;
            int $this$dp$ivxxx = 16;
            propagateMinConstraints$iv = (boolean)0;
            ProgressIndicatorKt.CircularProgressIndicator_4lLiAd8/* $VF was: CircularProgressIndicator-4lLiAd8 */(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var395, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)),
               var267,
               var289,
               0L,
               0,
               0.0F,
               $composerx,
               390,
               56
            );
            Modifier var396 = Modifier.Companion;
            int $this$dp$ivxxxx = 12;
            int $i$f$getDpxxxxxxxxxx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var396, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)), $composerx, 6
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(984857174);
            $composerx.endReplaceGroup();
         }

         ButtonKt.TextButton(
            submit,
            null,
            !StringsKt.isBlank(NewPlaylistForm$lambda$1(name$delegate)) && !busy,
            null,
            null,
            null,
            null,
            null,
            null,
            ComposableLambdaKt.rememberComposableLambda(-1672340241, true, DesktopPlaylistUiKt::NewPlaylistForm$lambda$13$0, $composerx, 54),
            $composerx,
            805306368,
            506
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var173);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var103 = $composer.endRestartGroup();
      if (var103 != null) {
         var103.updateScope(DesktopPlaylistUiKt::NewPlaylistForm$lambda$14);
      }
   }

   @FunctionKeyMeta(key = 109986580, startOffset = 12357, endOffset = 14059)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopRenamePlaylistDialog(
      @NotNull String current,
      boolean busy,
      @Nullable String error,
      @NotNull Function1<? super String, Unit> onRename,
      @NotNull Function0<Unit> onDismiss,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(current, "current");
      Intrinsics.checkNotNullParameter(onRename, "onRename");
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(109986580);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopRenamePlaylistDialog)N(current,busy,error,onRename,onDismiss)286@12529L45,287@12600L29,288@12655L33,288@12634L54,289@12706L83,291@12837L1220,291@12795L1262:DesktopPlaylistUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(current) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(busy) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(error) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onRename) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(109986580, $dirty, -1, "com.music.bitchord.desktop.DesktopRenamePlaylistDialog (DesktopPlaylistUi.kt:285)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -1677073471, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer submit = $composer;
         boolean invalid$iv = ($dirty & 14) == 4;
         int $i$f$cache = 0;
         Object it$iv = submit.rememberedValue();
         int var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var15/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$DesktopRenamePlaylistDialog$name$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(current, null, 2, null);
            submit.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         MutableState focusRequester = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState name$delegate = focusRequester;
         ComposerKt.sourceInformationMarkerStart($composer, -1677071215, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer var25 = $composer;
         boolean invalid$ivx = false;
         it$iv = 0;
         var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var25.rememberedValue();
         int var37/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var40/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$DesktopRenamePlaylistDialog$focusRequester$1 */ = 0;
            Object value$iv = new FocusRequester();
            var25.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         FocusRequester var22 = (FocusRequester)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final FocusRequester focusRequesterx = var22;
         Function0 var46 = Unit.INSTANCE;
         ComposerKt.sourceInformationMarkerStart($composer, -1677069451, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer var26 = $composer;
         invalid$ivx = false;
         it$iv = 0;
         var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var26.rememberedValue();
         var37/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var49;
         if (var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            Unit var19 = var46;
            int var42/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$DesktopRenamePlaylistDialog$1 */ = 0;
            var49 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        FocusRequester.requestFocus_3ESFkO8$default/* $VF was: requestFocus-3ESFkO8$default */(focusRequester, 0, 1, null);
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
            var46 = var19;
            Object value$iv = var49;
            var26.updateRememberedValue(value$iv);
            var49 = (Function2)value$iv;
         } else {
            var49 = var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         Function2 var23 = var49;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var46, var23, $composer, 6);
         ComposerKt.sourceInformationMarkerStart($composer, -1677067769, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer var30 = $composer;
         it$iv = $composer.changed(name$delegate) | ($dirty & 14) == 4 | ($dirty & 112) == 32 | ($dirty & 7168) == 2048;
         var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         var37/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var30.rememberedValue();
         int var43/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (!it$iv && var37/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ != Composer.Companion.getEmpty()) {
            var46 = var37/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
         } else {
            int var44/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$DesktopRenamePlaylistDialog$submit$1 */ = 0;
            Object value$iv = DesktopPlaylistUiKt::DesktopRenamePlaylistDialog$lambda$5$0;
            var30.updateRememberedValue(value$iv);
            var46 = (Function0)value$iv;
         }

         Function0 var27 = var46;
         ComposerKt.sourceInformationMarkerEnd($composer);
         Function0 submitx = var27;
         DesktopDialogFrame(
            onDismiss,
            ComposableLambdaKt.rememberComposableLambda(1862596843, true, DesktopPlaylistUiKt::DesktopRenamePlaylistDialog$lambda$6, $composer, 54),
            $composer,
            48 | 14 & $dirty >> 12
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var48 = $composer.endRestartGroup();
      if (var48 != null) {
         var48.updateScope(DesktopPlaylistUiKt::DesktopRenamePlaylistDialog$lambda$7);
      }
   }

   @FunctionKeyMeta(key = 80973504, startOffset = 14154, endOffset = 14829)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopDeletePlaylistDialog(
      @NotNull String title,
      boolean busy,
      @Nullable String error,
      @NotNull Function0<Unit> onDelete,
      @NotNull Function0<Unit> onDismiss,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(onDelete, "onDelete");
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      $composer = $composer.startRestartGroup(80973504);
      ComposerKt.sourceInformation(
         $composer, "C(DesktopDeletePlaylistDialog)N(title,busy,error,onDelete,onDismiss)332@14348L479,332@14306L521:DesktopPlaylistUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(busy) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(error) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onDelete) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(80973504, $dirty, -1, "com.music.bitchord.desktop.DesktopDeletePlaylistDialog (DesktopPlaylistUi.kt:331)");
         }

         DesktopDialogFrame(
            onDismiss,
            ComposableLambdaKt.rememberComposableLambda(1833583767, true, DesktopPlaylistUiKt::DesktopDeletePlaylistDialog$lambda$0, $composer, 54),
            $composer,
            48 | 14 & $dirty >> 12
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(DesktopPlaylistUiKt::DesktopDeletePlaylistDialog$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -1114247433, startOffset = 15124, endOffset = 18170)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   public static final void DesktopReorderPlaylistDialog(
      @NotNull final String browseId,
      boolean busy,
      @Nullable String error,
      @NotNull Function2<? super List<Song>, ? super List<Song>, Unit> onSave,
      @NotNull Function0<Unit> onDismiss,
      @NotNull Function4<? super Song, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> songContextMenu,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(browseId, "browseId");
      Intrinsics.checkNotNullParameter(onSave, "onSave");
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      Intrinsics.checkNotNullParameter(songContextMenu, "songContextMenu");
      $composer = $composer.startRestartGroup(-1114247433);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopReorderPlaylistDialog)N(browseId,busy,error,onSave,onDismiss,songContextMenu)365@15546L222,365@15485L283,372@15867L56,374@15971L2197,374@15929L2239:DesktopPlaylistUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(browseId) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(busy) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(error) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onSave) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(songContextMenu) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1114247433, $dirty, -1, "com.music.bitchord.desktop.DesktopReorderPlaylistDialog (DesktopPlaylistUi.kt:364)");
         }

         MutableState var10000 = Loading.INSTANCE;
         String var10001 = browseId;
         ComposerKt.sourceInformationMarkerStart($composer, -1344912683, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = ($dirty & 14) == 4;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            String var19 = browseId;
            Loading var18 = var10000;
            int var16/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$DesktopReorderPlaylistDialog$entries$2 */ = 0;
            Function2 var20 = (Function2)(new Function2<ProduceStateScope<UiState<? extends List<? extends Song>>>, Continuation<? super Unit>, Object>(null) {
               Object L$1;
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  ProduceStateScope $this$produceState = (ProduceStateScope)this.L$0;
                  Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  ProduceStateScope var6;
                  Object var10000x;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        var6 = $this$produceState;
                        var10000x = DesktopSearchClient.INSTANCE;
                        String var10001x = browseId;
                        Continuation var10002x = this;
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$produceState);
                        this.L$1 = var6;
                        this.label = 1;
                        var10000x = (DesktopSearchClient)var10000x.playlistEntries_gIAlu_s/* $VF was: playlistEntries-gIAlu-s */(var10001x, var10002x);
                        if (var10000x == var7) {
                           return var7;
                        }
                        break;
                     case 1:
                        var6 = (ProduceStateScope)this.L$1;
                        ResultKt.throwOnFailure($result);
                        var10000x = (DesktopSearchClient)((Result)$result).unbox_impl/* $VF was: unbox-impl */();
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  Object var3x = var10000x;
                  Throwable var15 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var3x);
                  ProduceStateScope var13;
                  UiState var16;
                  if (var15 == null) {
                     List it = (List)var3x;
                     var6 = var6;
                     int var5/* $VF was: $i$a$-fold-DesktopPlaylistUiKt$DesktopReorderPlaylistDialog$entries$2$1$1 */ = 0;
                     var16 = new Success<>(it);
                     var13 = var6;
                  } else {
                     Throwable var8 = var15;
                     var6 = var6;
                     int var9/* $VF was: $i$a$-fold-DesktopPlaylistUiKt$DesktopReorderPlaylistDialog$entries$2$1$2 */ = 0;
                     Error var14 = new Error;
                     String var17 = var8.getMessage();
                     if (var17 == null) {
                        var17 = "Could not load the playlist";
                     }

                     var14./* $VF: Unable to resugar constructor */<init>(var17);
                     var16 = var14;
                     var13 = var6;
                  }

                  var13.setValue(var16);
                  return Unit.INSTANCE;
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  Function2 var3 = new <anonymous constructor>($completion);
                  var3.L$0 = value;
                  return (Continuation<Unit>)var3;
               }

               public final Object invoke(ProduceStateScope<UiState<List<Song>>> p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            });
            var10000 = var18;
            var10001 = var19;
            Object value$iv = var20;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function2 draft$delegate = (Function2)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         State entries$delegate = SnapshotStateKt.produceState(var10000, var10001, draft$delegate, $composer, 112 & $dirty << 3);
         ComposerKt.sourceInformationMarkerStart($composer, -1344902577, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer var24 = $composer;
         boolean invalid$ivx = ($dirty & 14) == 4;
         it$iv = 0;
         var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var24.rememberedValue();
         int var28/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!invalid$ivx && var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
            var10000 = var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         } else {
            int var29/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$DesktopReorderPlaylistDialog$draft$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            var24.updateRememberedValue(value$iv);
            var10000 = (MutableState)value$iv;
         }

         MutableState var23 = var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState draft$delegatex = var23;
         DesktopDialogFrame(
            onDismiss,
            ComposableLambdaKt.rememberComposableLambda(-501082752, true, DesktopPlaylistUiKt::DesktopReorderPlaylistDialog$lambda$5, $composer, 54),
            $composer,
            48 | 14 & $dirty >> 12
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var32 = $composer.endRestartGroup();
      if (var32 != null) {
         var32.updateScope(DesktopPlaylistUiKt::DesktopReorderPlaylistDialog$lambda$6);
      }
   }

   @FunctionKeyMeta(key = -1583031432, startOffset = 18371, endOffset = 21809)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void ReorderableSongList(
      List<Song> songs, List<Song> draft, Function1<? super List<Song>, Unit> onReorder, Composer $composer, int $changed
   ) {
      $composer = $composer.startRestartGroup(-1583031432);
      ComposerKt.sourceInformation(
         $composer,
         "C(ReorderableSongList)N(songs,draft,onReorder)441@18601L50,442@18671L42,443@18735L31,444@18789L30,445@18842L54,446@18915L47,456@19350L72,457@19427L2380:DesktopPlaylistUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(songs) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(draft) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onReorder) ? 256 : 128;
      }

      if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1583031432, $dirty, -1, "com.music.bitchord.desktop.ReorderableSongList (DesktopPlaylistUi.kt:439)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -874775958, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer totalDrag$delegate = $composer;
         boolean invalid$iv = $composer.changed(songs);
         int $i$f$cache = 0;
         Object it$iv = totalDrag$delegate.rememberedValue();
         int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var219;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var219 = it$iv;
         } else {
            int var13/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$ReorderableSongList$live$2 */ = 0;
            List var10000 = draft;
            if (draft == null) {
               var10000 = songs;
            }

            Object value$iv = SnapshotStateKt.mutableStateOf$default(var10000, null, 2, null);
            totalDrag$delegate.updateRememberedValue(value$iv);
            var219 = value$iv;
         }

         MutableState dragged$delegate = (MutableState)var219;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState live$delegate = dragged$delegate;
         ComposerKt.sourceInformationMarkerStart($composer, -874773726, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer var99 = $composer;
         boolean invalid$ivx = false;
         it$iv = 0;
         var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var99.rememberedValue();
         int var117/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ == Composer.Companion.getEmpty()) {
            int var124/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$ReorderableSongList$dragged$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            var99.updateRememberedValue(value$iv);
            var219 = value$iv;
         } else {
            var219 = var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         }

         MutableState var97 = (MutableState)var219;
         ComposerKt.sourceInformationMarkerEnd($composer);
         dragged$delegate = var97;
         ComposerKt.sourceInformationMarkerStart($composer, -874771689, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer var103 = $composer;
         it$iv = false;
         var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         var117/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = (int)var103.rememberedValue();
         int var126/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (var117/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ == Composer.Companion.getEmpty()) {
            int var15/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$ReorderableSongList$totalDrag$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(0.0F, null, 2, null);
            var103.updateRememberedValue(value$iv);
            var219 = value$iv;
         } else {
            var219 = var117/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */;
         }

         MutableState var100 = (MutableState)var219;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState totalDrag$delegatex = var100;
         ComposerKt.sourceInformationMarkerStart($composer, -874769962, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         it$iv = $composer;
         boolean invalid$ivxx = false;
         var117/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         var126/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = (int)it$iv.rememberedValue();
         int var133/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (var126/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ == Composer.Companion.getEmpty()) {
            int var16/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$ReorderableSongList$startIndex$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
            it$iv.updateRememberedValue(value$iv);
            var219 = value$iv;
         } else {
            var219 = var126/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */;
         }

         MutableState var104 = (MutableState)var219;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState startIndex$delegate = var104;
         ComposerKt.sourceInformationMarkerStart($composer, -874768242, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer var114 = $composer;
         boolean invalid$ivxxx = false;
         var126/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         var133/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = (int)var114.rememberedValue();
         int var139/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         if (var133/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ == Composer.Companion.getEmpty()) {
            int var17/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$ReorderableSongList$startOrder$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
            var114.updateRememberedValue(value$iv);
            var219 = value$iv;
         } else {
            var219 = var133/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */;
         }

         MutableState var109 = (MutableState)var219;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState startOrder$delegate = var109;
         ComposerKt.sourceInformationMarkerStart($composer, -874765913, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer var121 = $composer;
         boolean invalid$ivxxxx = false;
         var133/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         var139/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = (int)var121.rememberedValue();
         int var144/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
         if (var139/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ == Composer.Companion.getEmpty()) {
            int var18/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$ReorderableSongList$heights$1 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateMapOf();
            var121.updateRememberedValue(value$iv);
            var219 = value$iv;
         } else {
            var219 = var139/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */;
         }

         SnapshotStateMap var115 = (SnapshotStateMap)var219;
         ComposerKt.sourceInformationMarkerEnd($composer);
         SnapshotStateMap heights = var115;
         List var122 = ReorderableSongList$lambda$1(live$delegate);
         ComposerKt.sourceInformationMarkerStart($composer, -874751968, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer var136 = $composer;
         boolean invalid$ivxxxxx = $composer.changed(var122);
         var144/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
         Object it$ivx = var136.rememberedValue();
         int var19/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxx */ = 0;
         if (!invalid$ivxxxxx && it$ivx != Composer.Companion.getEmpty()) {
            var219 = it$ivx;
         } else {
            int var20/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$ReorderableSongList$keys$1 */ = 0;
            Iterable $this$mapIndexed$iv = ReorderableSongList$lambda$1(live$delegate);
            int $i$f$mapIndexed = 0;
            Iterable $changed$iv$iv = $this$mapIndexed$iv;
            var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
            int $i$f$mapIndexedTo = 0;
            int index$iv$iv = 0;

            for (Object item$iv$iv : $changed$iv$iv) {
               int $composer$iv$iv$iv = index$iv$iv++;
               if ($composer$iv$iv$iv < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               Song $changed$iv$iv$iv = (Song)item$iv$iv;
               int $i$f$ReusableComposeNode = $composer$iv$iv$iv;
               Collection $this$Layout_u24lambda_u240$iv$iv = destination$iv$iv;
               int var33/* $VF was: $i$a$-mapIndexed-DesktopPlaylistUiKt$ReorderableSongList$keys$1$1 */ = 0;
               $this$Layout_u24lambda_u240$iv$iv.add(ReorderableSongList$keyOf($changed$iv$iv$iv, $i$f$ReusableComposeNode));
            }

            Object value$iv = (List)destination$iv$iv;
            var136.updateRememberedValue(value$iv);
            var219 = value$iv;
         }

         List var130 = (List)var219;
         ComposerKt.sourceInformationMarkerEnd($composer);
         List keys = var130;
         Composer var142 = $composer;
         byte var146 = 0;
         it$ivx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var142, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Modifier modifier$iv = Modifier.Companion;
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, var142, 14 & var146 >> 3 | 112 & var146 >> 3
         );
         Modifier var151 = modifier$iv;
         MeasurePolicy var152 = measurePolicy$iv;
         Composer var153 = var142;
         int var154 = 112 & var146 << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(var153, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var153, 0));
         CompositionLocalMap localMap$iv$iv = var153.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(var153, var151);
         Function0 var159 = ComposeUiNode.Companion.getConstructor();
         Composer var160 = var153;
         int var161 = 6 | 896 & var154 << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart(var160, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!(var160.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         var160.startReusableNode();
         if (var160.getInserting()) {
            var160.createNode(var159);
         } else {
            var160.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */(var160);
         int var164/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var152, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int var165 = 14 & var161 >> 6;
         Composer $composer$iv = var160;
         int var36/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & var146 >> 6;
         Composer $composerx = $composer$iv;
         ColumnScope $this$ReorderableSongList_u24lambda_u2417 = ColumnScopeInstance.INSTANCE;
         int var40/* $VF was: $i$a$-Column-DesktopPlaylistUiKt$ReorderableSongList$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 2145762432, "C:DesktopPlaylistUi.kt#crriy5");
         $composerx.startReplaceGroup(207765630);
         ComposerKt.sourceInformation($composerx, "");
         Iterable $this$forEachIndexed$iv = keys;
         int $i$f$forEachIndexed = 0;
         int index$iv = 0;

         for (Object item$iv : $this$forEachIndexed$iv) {
            int var46 = index$iv++;
            if (var46 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            String key = (String)item$iv;
            int slot = var46;
            int var49/* $VF was: $i$a$-forEachIndexed-DesktopPlaylistUiKt$ReorderableSongList$1$1 */ = 0;
            $composerx.startMovableGroup(1644156592, key);
            ComposerKt.sourceInformation($composerx, "465@19718L38,468@19959L297,462@19602L2175");
            Song song = ReorderableSongList$lambda$1(live$delegate).get(slot);
            boolean dragging = Intrinsics.areEqual(key, ReorderableSongList$lambda$4(dragged$delegate));
            Modifier var227 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            ComposerKt.sourceInformationMarkerStart($composerx, 1644161594, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
            Composer verticalArrangement$ivx = $composerx;
            boolean invalid$ivxxxxxx = $composerx.changed(key);
            int $i$f$cachex = 0;
            Object it$ivxx = verticalArrangement$ivx.rememberedValue();
            int var56/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxx */ = 0;
            Object var232;
            if (!invalid$ivxxxxxx && it$ivxx != Composer.Companion.getEmpty()) {
               var232 = (Function1)it$ivxx;
            } else {
               Modifier var57 = var227;
               int var58/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$ReorderableSongList$1$1$1 */ = 0;
               var232 = DesktopPlaylistUiKt::ReorderableSongList$lambda$17$0$0$0;
               var227 = var57;
               Object value$iv = var232;
               verticalArrangement$ivx.updateRememberedValue(value$iv);
               var232 = (Function1)value$iv;
            }

            Function1 modifier$ivx = var232;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var227 = ZIndexModifierKt.zIndex(OnRemeasuredModifierKt.onSizeChanged(var227, modifier$ivx), dragging ? 1.0F : 0.0F);
            ComposerKt.sourceInformationMarkerStart($composerx, 1644169565, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
            verticalArrangement$ivx = $composerx;
            invalid$ivxxxxxx = $composerx.changed(dragging) | $composerx.changedInstance(keys) | $composerx.changed(key);
            $i$f$cachex = 0;
            it$ivxx = verticalArrangement$ivx.rememberedValue();
            var56/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxx */ = 0;
            if (!invalid$ivxxxxxx && it$ivxx != Composer.Companion.getEmpty()) {
               var232 = (Function1)it$ivxx;
            } else {
               Modifier var176 = var227;
               int var177/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$ReorderableSongList$1$1$2 */ = 0;
               var232 = DesktopPlaylistUiKt::ReorderableSongList$lambda$17$0$1$0;
               var227 = var176;
               Object value$iv = var232;
               verticalArrangement$ivx.updateRememberedValue(value$iv);
               var232 = (Function1)value$iv;
            }

            modifier$ivx = var232;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            Modifier var182 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               GraphicsLayerModifierKt.graphicsLayer(var227, modifier$ivx),
               dragging
                  ? Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.08F, 0.0F, 0.0F, 0.0F, 14, null
                  )
                  : Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */(),
               null,
               2,
               null
            );
            Composer var171 = $composerx;
            it$ivxx = 0;
            var56/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxx */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               var171, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
            );
            androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$ivxx = Arrangement.INSTANCE.getTop();
            androidx.compose.ui.Alignment.Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
               verticalArrangement$ivxx, horizontalAlignment$ivx, var171, 14 & it$ivxx >> 3 | 112 & it$ivxx >> 3
            );
            Modifier var180 = var182;
            MeasurePolicy measurePolicy$iv$iv = measurePolicy$ivx;
            Composer $composer$iv$iv = var171;
            int $changed$iv$iv = 112 & it$ivxx << 3;
            int $i$f$Layoutx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
            CompositionLocalMap localMap$iv$ivx = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier($composer$iv$iv, var180);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
            int $i$f$ReusableComposeNodex = 0;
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

            Composer $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$iv);
            int var73/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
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
            int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
            Composer $composer$ivx = $composer$iv$iv$iv;
            int var76/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int $changedxx = 6 | 112 & it$ivxx >> 6;
            ColumnScope $this$ReorderableSongList_u24lambda_u2417_u240_u242 = ColumnScopeInstance.INSTANCE;
            int var80/* $VF was: $i$a$-Column-DesktopPlaylistUiKt$ReorderableSongList$1$1$3 */ = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composerx, -1298219993, "C481@20590L217,487@20845L114,491@21000L111,495@21146L590,478@20456L1303:DesktopPlaylistUi.kt#crriy5"
            );
            if (slot > 0) {
               $composerx.startReplaceGroup(373763042);
               ComposerKt.sourceInformation($composerx, "477@20418L17");
               DesktopSurfacesKt.DesktopCardRule(null, $composerx, 0, 1);
               $composerx.endReplaceGroup();
            } else {
               $composerx.startReplaceGroup(-1298231247);
               $composerx.endReplaceGroup();
            }

            Song var229 = song;
            int var235 = slot + 1;
            ComposerKt.sourceInformationMarkerStart($composerx, 373768746, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
            Composer $this$cache$iv = $composerx;
            boolean invalid$ivxxxxxxx = $composerx.changed(key) | $composerx.changedInstance(keys);
            int $i$f$cachexx = 0;
            Object it$ivxxx = $this$cache$iv.rememberedValue();
            int var85/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = 0;
            Object var10002;
            if (!invalid$ivxxxxxxx && it$ivxxx != Composer.Companion.getEmpty()) {
               var10002 = (Function0)it$ivxxx;
            } else {
               int var86 = var235;
               Song var87 = song;
               int var88/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$ReorderableSongList$1$1$3$1 */ = 0;
               Function0 var89 = DesktopPlaylistUiKt::ReorderableSongList$lambda$17$0$2$0$0;
               var229 = var87;
               var235 = var86;
               Object value$iv = var89;
               $this$cache$iv.updateRememberedValue(value$iv);
               var10002 = (Function0)value$iv;
            }

            Function0 var91 = var10002;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var10002 = var91;
            ComposerKt.sourceInformationMarkerStart($composerx, 373776803, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
            $this$cache$iv = $composerx;
            invalid$ivxxxxxxx = ($dirty & 896) == 256 | $composer.changed(live$delegate);
            $i$f$cachexx = 0;
            it$ivxxx = $this$cache$iv.rememberedValue();
            var85/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = 0;
            Object var10003;
            if (!invalid$ivxxxxxxx && it$ivxxx != Composer.Companion.getEmpty()) {
               var10003 = (Function0)it$ivxxx;
            } else {
               Function0 var207 = var91;
               int var198 = var235;
               Song var201 = var229;
               int var204/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$ReorderableSongList$1$1$3$2 */ = 0;
               Function0 var92 = DesktopPlaylistUiKt::ReorderableSongList$lambda$17$0$2$1$0;
               var229 = var201;
               var235 = var198;
               var10002 = var207;
               Object value$iv = var92;
               $this$cache$iv.updateRememberedValue(value$iv);
               var10003 = (Function0)value$iv;
            }

            var91 = var10003;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var10003 = var91;
            ComposerKt.sourceInformationMarkerStart($composerx, 373781760, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
            $this$cache$iv = $composerx;
            invalid$ivxxxxxxx = $composer.changed(live$delegate) | $composer.changedInstance(songs);
            $i$f$cachexx = 0;
            it$ivxxx = $this$cache$iv.rememberedValue();
            var85/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = 0;
            Object var10004;
            if (!invalid$ivxxxxxxx && it$ivxxx != Composer.Companion.getEmpty()) {
               var10004 = (Function0)it$ivxxx;
            } else {
               Function0 var216 = var91;
               Function0 var208 = var10002;
               int var199 = var235;
               Song var202 = var229;
               int var205/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$ReorderableSongList$1$1$3$3 */ = 0;
               Function0 var93 = DesktopPlaylistUiKt::ReorderableSongList$lambda$17$0$2$2$0;
               var229 = var202;
               var235 = var199;
               var10002 = var208;
               var10003 = var216;
               Object value$iv = var93;
               $this$cache$iv.updateRememberedValue(value$iv);
               var10004 = (Function0)value$iv;
            }

            var91 = var10004;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            var10004 = var91;
            ComposerKt.sourceInformationMarkerStart($composerx, 373786911, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
            $this$cache$iv = $composerx;
            invalid$ivxxxxxxx = $composerx.changedInstance(keys) | $composerx.changed(key) | $composerx.changed(live$delegate);
            $i$f$cachexx = 0;
            it$ivxxx = $this$cache$iv.rememberedValue();
            var85/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxxxxx */ = 0;
            Object var10005;
            if (!invalid$ivxxxxxxx && it$ivxxx != Composer.Companion.getEmpty()) {
               var10005 = it$ivxxx;
            } else {
               Function0 var218 = var91;
               Function0 var217 = var10003;
               Function0 var209 = var10002;
               int var200 = var235;
               Song var203 = var229;
               int var206/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$ReorderableSongList$1$1$3$4 */ = 0;
               Function1 var94 = DesktopPlaylistUiKt::ReorderableSongList$lambda$17$0$2$3$0;
               var229 = var203;
               var235 = var200;
               var10002 = var209;
               var10003 = var217;
               var10004 = var218;
               Object value$iv = var94;
               $this$cache$iv.updateRememberedValue(value$iv);
               var10005 = value$iv;
            }

            Function1 var215 = (Function1)var10005;
            ComposerKt.sourceInformationMarkerEnd($composerx);
            ReorderSongRow(var229, var235, var10002, var10003, var10004, var215, $composerx, 0);
            ComposerKt.sourceInformationMarkerEnd($composerx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivx);
            $composer$iv$iv$iv.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
            ComposerKt.sourceInformationMarkerEnd(var171);
            $composerx.endMovableGroup();
         }

         $composerx.endReplaceGroup();
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         var160.endNode();
         ComposerKt.sourceInformationMarkerEnd(var160);
         ComposerKt.sourceInformationMarkerEnd(var153);
         ComposerKt.sourceInformationMarkerEnd(var142);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var230 = $composer.endRestartGroup();
      if (var230 != null) {
         var230.updateScope(DesktopPlaylistUiKt::ReorderableSongList$lambda$18);
      }
   }

   @FunctionKeyMeta(key = -1066712634, startOffset = 21831, endOffset = 23879)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void ReorderSongRow(
      Song song,
      int number,
      final Function0<Unit> onDragStart,
      final Function0<Unit> onDragEnd,
      final Function0<Unit> onDragCancel,
      final Function1<? super Float, Unit> onDrag,
      Composer $composer,
      int $changed
   ) {
      $composer = $composer.startRestartGroup(-1066712634);
      ComposerKt.sourceInformation(
         $composer,
         "C(ReorderSongRow)N(song,number,onDragStart,onDragEnd,onDragCancel,onDrag)522@22053L7,524@22115L25,523@22065L1812:DesktopPlaylistUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(number) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onDragStart) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onDragEnd) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onDragCancel) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onDrag) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1066712634, $dirty, -1, "com.music.bitchord.desktop.ReorderSongRow (DesktopPlaylistUi.kt:521)");
         }

         CompositionLocal modifier$iv = DesktopAppKt.getLocalDesktopContextMenu();
         Composer horizontalArrangement$iv = $composer;
         int $changed$iv = 6;
         int $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart(horizontalArrangement$iv, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         Object it$iv = horizontalArrangement$iv.consume(modifier$iv);
         ComposerKt.sourceInformationMarkerEnd(horizontalArrangement$iv);
         Function1 openContextMenu = (Function1)it$iv;
         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         ComposerKt.sourceInformationMarkerStart($composer, 1386351583, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         horizontalArrangement$iv = $composer;
         boolean invalid$iv = $composer.changed(openContextMenu) | $composer.changedInstance(song);
         $i$f$getCurrent = 0;
         it$iv = horizontalArrangement$iv.rememberedValue();
         int var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var134;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var134 = (Function0)it$iv;
         } else {
            Modifier var77 = var10000;
            int var16/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$ReorderSongRow$1 */ = 0;
            var134 = DesktopPlaylistUiKt::ReorderSongRow$lambda$0$0;
            var10000 = var77;
            Object value$iv = var134;
            horizontalArrangement$iv.updateRememberedValue(value$iv);
            var134 = (Function0)value$iv;
         }

         Function0 var79 = var134;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10000 = ContextClick_jvmKt.contextClick(var10000, var79);
         int $this$dp$iv = 14;
         int $i$f$getDp = 0;
         float var135 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         int $this$dp$ivx = 7;
         int $i$f$getDpx = 0;
         Modifier var82 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var135, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
         );
         Vertical var88 = Alignment.Companion.getCenterVertically();
         Composer var90 = $composer;
         short var92 = 384;
         var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var90, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$ivx = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$ivx, var88, var90, 14 & var92 >> 3 | 112 & var92 >> 3);
         Modifier var95 = var82;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var90;
         int $changed$iv$iv = 112 & var92 << 3;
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
         int var30/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var33/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & var92 >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$ReorderSongRow_u24lambda_u241 = RowScopeInstance.INSTANCE;
         int var37/* $VF was: $i$a$-Row-DesktopPlaylistUiKt$ReorderSongRow$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx,
            -1247401075,
            "C533@22522L374,527@22259L648,544@22916L29,550@23140L10,545@22954L218,552@23181L28,553@23218L86,554@23313L29,555@23351L520:DesktopPlaylistUi.kt#crriy5"
         );
         ImageVector modifier$ivx = BitChordIcons.INSTANCE.getGrip();
         String verticalArrangement$iv = DesktopStrings.INSTANCE.get("drag_to_reorder", "Drag to reorder");
         long var40 = DesktopAppKt.getDesktopSecondary();
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 20;
         int $i$f$getDpxx = 0;
         var10000 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
         String var136 = song.getSetVideoId();
         String var10002 = song.getVideoId();
         ComposerKt.sourceInformationMarkerStart($composerx, -1702799552, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer var112 = $composerx;
         boolean invalid$ivx = ($dirty & 896) == 256 | ($dirty & 7168) == 2048 | ($dirty & 57344) == 16384 | ($dirty & 458752) == 131072;
         int $i$f$cache = 0;
         Object it$ivx = var112.rememberedValue();
         int var47/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var10003;
         if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
            var10003 = it$ivx;
         } else {
            String var48 = var10002;
            String var49 = var136;
            Modifier var50 = var10000;
            int var51/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$ReorderSongRow$2$1 */ = 0;
            PointerInputEventHandler var52 = new PointerInputEventHandler() {
               @Override
               public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> $completion) {
                  Object var10000x = DragGestureDetectorKt.detectDragGestures(
                     $this$pointerInput,
                     <unrepresentable>::invoke$lambda$0,
                     <unrepresentable>::invoke$lambda$1,
                     <unrepresentable>::invoke$lambda$2,
                     <unrepresentable>::invoke$lambda$3,
                     $completion
                  );
                  return var10000x == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000x : Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$0(Function0 $onDragStart, Offset it) {
                  $onDragStart.invoke();
                  return Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$1(Function0 $onDragEnd) {
                  $onDragEnd.invoke();
                  return Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$2(Function0 $onDragCancel) {
                  $onDragCancel.invoke();
                  return Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$3(Function1 $onDrag, PointerInputChange change, Offset amount) {
                  Intrinsics.checkNotNullParameter(change, "change");
                  change.consume();
                  long var3/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = amount.unbox_impl/* $VF was: unbox-impl */();
                  int var5/* $VF was: $i$f$getY-impl */ = 0;
                  long value$iv$iv = var3/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
                  int $i$f$unpackFloat2 = 0;
                  int bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
                  int $i$f$floatFromBits = 0;
                  $onDrag.invoke(Float.intBitsToFloat(bits$iv$iv$iv));
                  return Unit.INSTANCE;
               }
            };
            var10000 = var50;
            var136 = var49;
            var10002 = var48;
            Object value$iv = var52;
            var112.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         PointerInputEventHandler var110 = (PointerInputEventHandler)var10003;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Modifier $changed$ivxx = SuspendingPointerInputFilterKt.pointerInput(var10000, var136, var10002, var110);
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(modifier$ivx, verticalArrangement$iv, $changed$ivxx, var40, $composerx, 3072, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivxxx = 10;
         int $i$f$getDpxxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx)), $composerx, 6
         );
         String var129 = String.valueOf(number);
         Modifier var137 = Modifier.Companion;
         int $this$dp$ivxxxx = 24;
         int $i$f$getDpxxxx = 0;
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var129,
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var137, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx)),
            DesktopAppKt.getDesktopSecondary(),
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            TextAlign.box_impl/* $VF was: box-impl */(TextAlign.Companion.getCenter_e0LSkKk/* $VF was: getCenter-e0LSkKk */()),
            0L,
            0,
            false,
            0,
            0,
            null,
            MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getLabelSmall(),
            $composerx,
            432,
            0,
            130040
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivxxxxx = 8;
         int $i$f$getDpxxxxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx)), $composerx, 6
         );
         String var131 = song.getThumbnailUrl();
         Modifier var138 = Modifier.Companion;
         int $this$dp$ivxxxxxx = 40;
         int $i$f$getDpxxxxxx = 0;
         Modifier var139 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var138, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxx));
         int $this$dp$ivxxxxxxx = 6;
         int $i$f$getDpxxxxxxx = 0;
         DesktopArtworkKt.DesktopArtwork(
            var131,
            ClipKt.clip(
               var139,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxx)
               )
            ),
            null,
            null,
            null,
            $composerx,
            0,
            28
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivxxxxxxxx = 12;
         int $i$f$getDpxxxxxxxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxxxxx)), $composerx, 6
         );
         Modifier var102 = RowScope.weight$default($this$ReorderSongRow_u24lambda_u241, Modifier.Companion, 1.0F, false, 2, null);
         Composer $composer$ivx = $composerx;
         int $changed$ivxxx = 0;
         $this$dp$ivxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$iv, $composer$ivx, 14 & $changed$ivxxx >> 3 | 112 & $changed$ivxxx >> 3
         );
         Modifier var114 = var102;
         MeasurePolicy var115 = measurePolicy$ivx;
         it$ivx = $composer$ivx;
         var47/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 112 & $changed$ivxxx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(
            (Composer)it$ivx, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)it$ivx, 0));
         CompositionLocalMap localMap$iv$ivx = it$ivx.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier((Composer)it$ivx, var114);
         Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$ivx = (Composer)it$ivx;
         int $changed$iv$iv$ivx = 6 | 896 & var47/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ << 6;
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
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, var115, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var67/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxxx >> 6;
         Composer $composerxx = $composer$ivxx;
         ColumnScope $this$ReorderSongRow_u24lambda_u241_u241 = ColumnScopeInstance.INSTANCE;
         int var71/* $VF was: $i$a$-Column-DesktopPlaylistUiKt$ReorderSongRow$2$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1180612657, "C559@23502L10,556@23393L225,566@23746L10,563@23631L230:DesktopPlaylistUi.kt#crriy5");
         String var72 = song.getTitle();
         long var73 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         TextStyle var75 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodyMedium();
         int var76 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var72, null, var73, null, 0L, null, null, null, 0L, null, null, 0L, var76, false, 1, 0, null, var75, $composerxx, 384, 24960, 110586
         );
         var72 = song.getArtist();
         var73 = DesktopAppKt.getDesktopSecondary();
         var75 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodySmall();
         var76 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var72, null, var73, null, 0L, null, null, null, 0L, null, null, 0L, var76, false, 1, 0, null, var75, $composerxx, 384, 24960, 110586
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd((Composer)it$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var90);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var133 = $composer.endRestartGroup();
      if (var133 != null) {
         var133.updateScope(DesktopPlaylistUiKt::ReorderSongRow$lambda$2);
      }
   }

   @FunctionKeyMeta(key = -462408365, startOffset = 24026, endOffset = 25315)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   private static final void DesktopDialogFrame(
      Function0<Unit> onDismiss, Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed
   ) {
      $composer = $composer.startRestartGroup(-462408365);
      ComposerKt.sourceInformation($composer, "C(DesktopDialogFrame)N(onDismiss,content)580@24111L1202:DesktopPlaylistUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(content) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-462408365, $dirty, -1, "com.music.bitchord.desktop.DesktopDialogFrame (DesktopPlaylistUi.kt:579)");
         }

         Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         Alignment contentAlignment$iv = Alignment.Companion.getCenter();
         Composer $composer$iv = $composer;
         int $changed$iv = 54;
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
         BoxScope $this$DesktopDialogFrame_u24lambda_u240 = BoxScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Box-DesktopPlaylistUiKt$DesktopDialogFrame$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 1369336917, "C586@24371L39,581@24186L334,597@24718L22,592@24575L732:DesktopPlaylistUi.kt#crriy5");
         Modifier var10000 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.5F, 0.0F, 0.0F, 0.0F, 14, null
            ),
            null,
            2,
            null
         );
         ComposerKt.sourceInformationMarkerStart($composerx, -510012332, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer modifier$ivx = $composerx;
         boolean invalid$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv = modifier$ivx.rememberedValue();
         int var37/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var134;
         if (it$iv == Composer.Companion.getEmpty()) {
            Modifier var38 = var10000;
            int var39/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$DesktopDialogFrame$1$1 */ = 0;
            var134 = InteractionSourceKt.MutableInteractionSource();
            var10000 = var38;
            Object value$iv = var134;
            modifier$ivx.updateRememberedValue(value$iv);
            var134 = (MutableInteractionSource)value$iv;
         } else {
            var134 = (MutableInteractionSource)it$iv;
         }

         MutableInteractionSource shape = var134;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         BoxKt.Box(
            ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(var10000, shape, null, false, null, null, onDismiss, 28, null),
            $composerx,
            0
         );
         int $this$dp$iv = 20;
         invalid$iv = (boolean)0;
         RoundedCornerShape shapex = RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
            Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 480;
         invalid$iv = (boolean)0;
         Modifier var101 = DesktopAppKt.desktopBarGlass(
            ClipKt.clip(
               SizeKt.fillMaxWidth$default(
                  SizeKt.widthIn_VpY3zN4$default/* $VF was: widthIn-VpY3zN4$default */(
                     var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 1, null
                  ),
                  0.0F,
                  1,
                  null
               ),
               shapex
            ),
            shapex,
            $composerx,
            0
         );
         it$iv = $composerx;
         byte var107 = 0;
         int $i$f$Boxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            (Composer)it$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$ivx = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, propagateMinConstraints$ivx);
         Modifier modifier$iv$ivx = var101;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = (Composer)it$iv;
         int $changed$iv$ivx = 112 & var107 << 3;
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
         int var55/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var58/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & var107 >> 6;
         Composer $composerxx = $composer$ivxx;
         BoxScope $this$DesktopDialogFrame_u24lambda_u240_u241 = BoxScopeInstance.INSTANCE;
         int var62/* $VF was: $i$a$-Box-DesktopPlaylistUiKt$DesktopDialogFrame$1$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1372870526, "C605@25073L39,607@25191L2,601@24928L303,610@25244L53:DesktopPlaylistUi.kt#crriy5");
         var10000 = $this$DesktopDialogFrame_u24lambda_u240_u241.matchParentSize(Modifier.Companion);
         ComposerKt.sourceInformationMarkerStart($composerxx, -1014113161, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer verticalArrangement$iv = $composerxx;
         boolean invalid$ivx = false;
         int $i$f$cachex = 0;
         Object it$ivx = verticalArrangement$iv.rememberedValue();
         int var67/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (it$ivx == Composer.Companion.getEmpty()) {
            Modifier var68 = var10000;
            int var69/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$DesktopDialogFrame$1$2$1 */ = 0;
            var134 = InteractionSourceKt.MutableInteractionSource();
            var10000 = var68;
            Object value$iv = var134;
            verticalArrangement$iv.updateRememberedValue(value$iv);
            var134 = (MutableInteractionSource)value$iv;
         } else {
            var134 = (MutableInteractionSource)it$ivx;
         }

         MutableInteractionSource modifier$ivxx = var134;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         var134 = modifier$ivxx;
         Object var10002 = null;
         boolean var10003 = false;
         Object var10004 = null;
         Object var10005 = null;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1014109422, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         verticalArrangement$iv = $composerxx;
         invalid$ivx = false;
         $i$f$cachex = 0;
         it$ivx = verticalArrangement$iv.rememberedValue();
         var67/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var10006;
         if (it$ivx == Composer.Companion.getEmpty()) {
            Object var71 = null;
            Object var72 = null;
            boolean var73 = false;
            Object var74 = null;
            MutableInteractionSource var75 = modifier$ivxx;
            Modifier var122 = var10000;
            int var124/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$DesktopDialogFrame$1$2$2 */ = 0;
            Function0 var76 = DesktopPlaylistUiKt::DesktopDialogFrame$lambda$0$1$1$0;
            var10000 = var122;
            var134 = var75;
            var10002 = var74;
            var10003 = var73;
            var10004 = var72;
            var10005 = var71;
            Object value$iv = var76;
            verticalArrangement$iv.updateRememberedValue(value$iv);
            var10006 = value$iv;
         } else {
            var10006 = it$ivx;
         }

         Function0 var127 = (Function0)var10006;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         BoxKt.Box(
            ClickableKt.clickable_O2vRcR0$default/* $VF was: clickable-O2vRcR0$default */(
               var10000, var134, (Indication)var10002, var10003, (String)var10004, (Role)var10005, var127, 28, null
            ),
            $composerxx,
            0
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 8;
         int $i$f$getDp = 0;
         Modifier var129 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 7, null
         );
         Composer var117 = $composerxx;
         it$ivx = 6;
         var67/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var117, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$iv, var117, 14 & it$ivx >> 3 | 112 & it$ivx >> 3
         );
         Modifier modifier$iv$ivxx = var129;
         MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
         Composer $composer$iv$ivxx = var117;
         int $changed$iv$ivxx = 112 & it$ivx << 3;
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
         int var90/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivxx, ComposeUiNode.Companion.getSetMeasurePolicy());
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
         int var93/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxxx = 6 | 112 & it$ivx >> 6;
         Composer $composerxxx = $composer$ivxxx;
         ColumnScope $this$DesktopDialogFrame_u24lambda_u240_u241_u242 = ColumnScopeInstance.INSTANCE;
         int var97/* $VF was: $i$a$-Column-DesktopPlaylistUiKt$DesktopDialogFrame$1$2$3 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, -1117072224, "C610@25286L9:DesktopPlaylistUi.kt#crriy5");
         content.invoke($composerxxx, 14 & $dirty >> 3);
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd(var117);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd((Composer)it$iv);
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

      ScopeUpdateScope var133 = $composer.endRestartGroup();
      if (var133 != null) {
         var133.updateScope(DesktopPlaylistUiKt::DesktopDialogFrame$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1650169885, startOffset = 25337, endOffset = 25885)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DialogHeading(String title, String subtitle, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1650169885);
      ComposerKt.sourceInformation($composer, "C(DialogHeading)N(title,subtitle)619@25445L10,617@25394L229:DesktopPlaylistUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(subtitle) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1650169885, $dirty, -1, "com.music.bitchord.desktop.DialogHeading (DesktopPlaylistUi.kt:616)");
         }

         TextStyle var5 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium();
         FontWeight var6 = FontWeight.Companion.getSemiBold();
         long var7 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         Companion var10 = Modifier.Companion;
         int $this$dp$iv = 22;
         int $i$f$getDp = 0;
         float $this$dp$ivx = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $i$f$getDp = 22;
         int $i$f$getDpx = 0;
         float var23 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
         $i$f$getDpx = 20;
         int $i$f$getDpxx = 0;
         float var28 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
         Modifier var9 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(var10, $this$dp$ivx, var28, var23, 0.0F, 8, null);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            title, var9, var7, null, 0L, null, var6, null, 0L, null, null, 0L, 0, false, 0, 0, null, var5, $composer, 1573248 | 14 & $dirty, 0, 131000
         );
         if (!StringsKt.isBlank(subtitle)) {
            $composer.startReplaceGroup(15705969);
            ComposerKt.sourceInformation($composer, "627@25727L10,625@25665L212");
            var5 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
            long var18 = DesktopAppKt.getDesktopSecondary();
            var9 = Modifier.Companion;
            int $this$dp$ivxx = 22;
            $this$dp$iv = 0;
            float var20 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
            $this$dp$iv = 22;
            $i$f$getDp = 0;
            $this$dp$ivx = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
            $i$f$getDp = 6;
            $i$f$getDpx = 0;
            float var26 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
            Modifier var8 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(var9, var20, var26, $this$dp$ivx, 0.0F, 8, null);
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               subtitle, var8, var18, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var5, $composer, 384 | 14 & $dirty >> 3, 0, 131064
            );
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(15915653);
            $composer.endReplaceGroup();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(DesktopPlaylistUiKt::DialogHeading$lambda$0);
      }
   }

   @FunctionKeyMeta(key = -1705831277, startOffset = 25907, endOffset = 26171)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DialogSectionHeading(String text, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-1705831277);
      ComposerKt.sourceInformation($composer, "C(DialogSectionHeading)N(text)638@26014L10,636@25952L217:DesktopPlaylistUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(text) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1705831277, $dirty, -1, "com.music.bitchord.desktop.DialogSectionHeading (DesktopPlaylistUi.kt:635)");
         }

         String var10000 = text.toUpperCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var10000, "toUpperCase(...)");
         String var4 = var10000;
         TextStyle var5 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall();
         long var6 = DesktopAppKt.getDesktopSecondary();
         Companion var9 = Modifier.Companion;
         int $this$dp$iv = 22;
         int $i$f$getDp = 0;
         float var10 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $i$f$getDp = 22;
         int $i$f$getDpx = 0;
         float var17 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
         $i$f$getDpx = 14;
         int $i$f$getDpxx = 0;
         float var19 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
         $i$f$getDpxx = 4;
         int $i$f$getDpxxx = 0;
         float var21 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpxx);
         Modifier var8 = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(var9, var10, var19, var17, var21);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var4, var8, var6, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var5, $composer, 384, 0, 131064
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var23 = $composer.endRestartGroup();
      if (var23 != null) {
         var23.updateScope(DesktopPlaylistUiKt::DialogSectionHeading$lambda$0);
      }
   }

   @FunctionKeyMeta(key = -435223500, startOffset = 26193, endOffset = 26423)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DialogError(String message, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(-435223500);
      ComposerKt.sourceInformation($composer, "C(DialogError)N(message)648@26285L10,646@26232L189:DesktopPlaylistUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(message) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-435223500, $dirty, -1, "com.music.bitchord.desktop.DialogError (DesktopPlaylistUi.kt:645)");
         }

         TextStyle var4 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
         long var5 = DesktopAccentKt.getDesktopAccent();
         Companion var8 = Modifier.Companion;
         int $this$dp$iv = 22;
         int $i$f$getDp = 0;
         float var9 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $i$f$getDp = 22;
         int $i$f$getDpx = 0;
         float var15 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
         $i$f$getDpx = 10;
         int $i$f$getDpxx = 0;
         float var17 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx);
         Modifier var7 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(var8, var9, var17, var15, 0.0F, 8, null);
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            message, var7, var5, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var4, $composer, 14 & $dirty, 0, 131064
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(DesktopPlaylistUiKt::DialogError$lambda$0);
      }
   }

   @FunctionKeyMeta(key = -378479401, startOffset = 26445, endOffset = 27498)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DialogAction(
      ImageVector icon, String label, String subtitle, boolean enabled, Function0<Unit> onClick, Composer $composer, int $changed, int var7
   ) {
      $composer = $composer.startRestartGroup(-378479401);
      ComposerKt.sourceInformation($composer, "C(DialogAction)N(icon,label,subtitle,enabled,onClick)666@26692L31,662@26594L902:DesktopPlaylistUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(icon) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(label) ? 32 : 16;
      }

      if ((var7 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(subtitle) ? 256 : 128;
      }

      if ((var7 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(enabled) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if ((var7 & 4) != 0) {
            subtitle = "";
         }

         if ((var7 & 8) != 0) {
            enabled = true;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-378479401, $dirty, -1, "com.music.bitchord.desktop.DialogAction (DesktopPlaylistUi.kt:661)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 52;
         int $i$f$getDp = 0;
         var10000 = SizeKt.heightIn_VpY3zN4$default/* $VF was: heightIn-VpY3zN4$default */(
            var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 2, null
         );
         $this$dp$iv = 0;
         $i$f$getDp = 0;
         var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            DesktopHoverKt.desktopHoverFill_uFdPcIQ/* $VF was: desktopHoverFill-uFdPcIQ */(
               var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, $composer, 54, 2
            ),
            enabled,
            null,
            null,
            null,
            onClick,
            14,
            null
         );
         $this$dp$iv = 22;
         $i$f$getDp = 0;
         Modifier var77 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
            var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 2, null
         );
         Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         short $changed$iv = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var77;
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
         int var29/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var32/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         RowScope $this$DialogAction_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var36/* $VF was: $i$a$-Row-DesktopPlaylistUiKt$DialogAction$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 192443521, "C671@26899L89,672@26997L29,673@27035L455:DesktopPlaylistUi.kt#crriy5");
         long var37 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.85F, 0.0F, 0.0F, 0.0F, 14, null
         );
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 18;
         int $i$f$getDpx = 0;
         Modifier horizontalAlignment$iv = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(
            var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
         );
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(icon, null, horizontalAlignment$iv, var37, $composerx, 3504 | 14 & $dirty, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 14;
         int $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
         );
         Modifier var84 = RowScope.weight$default($this$DialogAction_u24lambda_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer var81 = $composerx;
         $i$f$getDpx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            var81, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         androidx.compose.ui.Alignment.Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$ivx, var81, 14 & $i$f$getDpx >> 3 | 112 & $i$f$getDpx >> 3
         );
         Modifier modifier$iv$ivx = var84;
         MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
         Composer $composer$iv$ivx = var81;
         int $changed$iv$ivx = 112 & $i$f$getDpx << 3;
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
         int var59/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var62/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxx = 6 | 112 & $i$f$getDpx >> 6;
         Composer $composerxx = $composer$ivxx;
         ColumnScope $this$DialogAction_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var66/* $VF was: $i$a$-Column-DesktopPlaylistUiKt$DialogAction$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -473688781, "C674@27077L80:DesktopPlaylistUi.kt#crriy5");
         long var67 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         int var69 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            label,
            null,
            var67,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            var69,
            false,
            1,
            0,
            null,
            null,
            $composerxx,
            384 | 14 & $dirty >> 3,
            24960,
            241658
         );
         if (!StringsKt.isBlank(subtitle)) {
            $composerxx.startReplaceGroup(-473556598);
            ComposerKt.sourceInformation($composerxx, "678@27293L10,676@27215L251");
            TextStyle var70 = MaterialTheme.INSTANCE.getTypography($composerxx, MaterialTheme.$stable).getBodySmall();
            long var71 = DesktopAppKt.getDesktopSecondary();
            int var73 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               subtitle,
               null,
               var71,
               null,
               0L,
               null,
               null,
               null,
               0L,
               null,
               null,
               0L,
               var73,
               false,
               1,
               0,
               null,
               var70,
               $composerxx,
               384 | 14 & $dirty >> 6,
               24960,
               110586
            );
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(-473301499);
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var81);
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

      ScopeUpdateScope var90 = $composer.endRestartGroup();
      if (var90 != null) {
         var90.updateScope(DesktopPlaylistUiKt::DialogAction$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1713424243, startOffset = 27520, endOffset = 28384)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void DialogButtons(
      boolean busy, String confirmLabel, boolean confirmEnabled, Function0<Unit> onConfirm, Function0<Unit> onDismiss, Composer $composer, int $changed
   ) {
      $composer = $composer.startRestartGroup(1713424243);
      ComposerKt.sourceInformation(
         $composer, "C(DialogButtons)N(busy,confirmLabel,confirmEnabled,onConfirm,onDismiss)696@27675L707:DesktopPlaylistUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(busy) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(confirmLabel) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(confirmEnabled) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onConfirm) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onDismiss) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1713424243, $dirty, -1, "com.music.bitchord.desktop.DialogButtons (DesktopPlaylistUi.kt:695)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 8;
         $i$f$getDp = 0;
         Modifier var46 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         Horizontal var48 = Arrangement.INSTANCE.getEnd();
         Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         short $changed$iv = 438;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var48, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         Modifier modifier$iv$iv = var46;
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
         RowScope $this$DialogButtons_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Row-DesktopPlaylistUiKt$DialogButtons$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 118434051, "C705@28065L119,706@28260L116,706@28193L183:DesktopPlaylistUi.kt#crriy5");
         if (busy) {
            $composerx.startReplaceGroup(118433740);
            ComposerKt.sourceInformation($composerx, "702@27903L101,703@28017L29");
            long var36 = DesktopAccentKt.getDesktopAccent();
            int $this$dp$ivx = 2;
            int $i$f$getDpx = 0;
            float var40 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
            var10000 = Modifier.Companion;
            $i$f$getDpx = 16;
            int $i$f$getDpxx = 0;
            ProgressIndicatorKt.CircularProgressIndicator_4lLiAd8/* $VF was: CircularProgressIndicator-4lLiAd8 */(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx)),
               var36,
               var40,
               0L,
               0,
               0.0F,
               $composerx,
               390,
               56
            );
            var10000 = Modifier.Companion;
            int $this$dp$ivxx = 12;
            int $i$f$getDpxxx = 0;
            SpacerKt.Spacer(
               SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
            );
            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(118594227);
            $composerx.endReplaceGroup();
         }

         ButtonKt.TextButton(
            onDismiss,
            null,
            !busy,
            null,
            null,
            null,
            null,
            null,
            null,
            ComposableSingletons$DesktopPlaylistUiKt.INSTANCE.getLambda$1654450994$desktopApp(),
            $composerx,
            805306368 | 14 & $dirty >> 12,
            506
         );
         ButtonKt.TextButton(
            onConfirm,
            null,
            confirmEnabled && !busy,
            null,
            null,
            null,
            null,
            null,
            null,
            ComposableLambdaKt.rememberComposableLambda(-780218149, true, DesktopPlaylistUiKt::DialogButtons$lambda$0$0, $composerx, 54),
            $composerx,
            805306368 | 14 & $dirty >> 9,
            506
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

      ScopeUpdateScope var52 = $composer.endRestartGroup();
      if (var52 != null) {
         var52.updateScope(DesktopPlaylistUiKt::DialogButtons$lambda$1);
      }
   }

   @FunctionKeyMeta(key = 1460032905, startOffset = 28406, endOffset = 29231)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void PrivacyPill(ImageVector icon, String label, boolean selected, Function0<Unit> onClick, Composer $composer, int $changed) {
      $composer = $composer.startRestartGroup(1460032905);
      ComposerKt.sourceInformation($composer, "C(PrivacyPill)N(icon,label,selected,onClick)714@28502L727:DesktopPlaylistUi.kt#crriy5");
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
            ComposerKt.traceEventStart(1460032905, $dirty, -1, "com.music.bitchord.desktop.PrivacyPill (DesktopPlaylistUi.kt:713)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 20;
         int $i$f$getDp = 0;
         var10000 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               ClipKt.clip(
                  var10000,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
                  )
               ),
               selected
                  ? Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(DesktopAccentKt.getDesktopAccent(), 0.22F, 0.0F, 0.0F, 0.0F, 14, null)
                  : Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.08F, 0.0F, 0.0F, 0.0F, 14, null
                  ),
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
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 8;
         $i$f$getDp = 0;
         Modifier var47 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$iv = $composer;
         short $changed$iv = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3
         );
         Modifier modifier$iv$iv = var47;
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
         RowScope $this$PrivacyPill_u24lambda_u240 = RowScopeInstance.INSTANCE;
         int var34/* $VF was: $i$a$-Row-DesktopPlaylistUiKt$PrivacyPill$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 550465515, "C722@28852L166,728@29027L28,731@29123L10,729@29064L159:DesktopPlaylistUi.kt#crriy5");
         long var35 = selected ? DesktopAccentKt.getDesktopAccent() : DesktopAppKt.getDesktopSecondary();
         var10000 = Modifier.Companion;
         int $this$dp$ivx = 15;
         int $i$f$getDpx = 0;
         Modifier var39 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(icon, null, var39, var35, $composerx, 432 | 14 & $dirty, 0);
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 7;
         int $i$f$getDpxx = 0;
         SpacerKt.Spacer(
            SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)), $composerx, 6
         );
         TextStyle var51 = MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodySmall();
         long var42 = selected ? Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */() : DesktopAppKt.getDesktopSecondary();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            label, null, var42, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var51, $composerx, 14 & $dirty >> 3, 0, 131066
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

      ScopeUpdateScope var55 = $composer.endRestartGroup();
      if (var55 != null) {
         var55.updateScope(DesktopPlaylistUiKt::PrivacyPill$lambda$1);
      }
   }

   private static final ImageVector getIcon(PlaylistPrivacy $this$icon) {
      return switch ($this$icon) {
         case PRIVATE -> BitChordIcons.INSTANCE.getLock();
         case UNLISTED -> BitChordIcons.INSTANCE.getLink();
         case PUBLIC -> BitChordIcons.INSTANCE.getGlobe();
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   private static final Unit DesktopPlaylistDialog$lambda$3$0$0(MutableState $creating$delegate) {
      DesktopPlaylistDialog$lambda$2($creating$delegate, false);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopPlaylistDialog$lambda$3$3$0(MutableState $creating$delegate) {
      DesktopPlaylistDialog$lambda$2($creating$delegate, true);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopPlaylistDialog$lambda$3$5$0$1$0$0(Function1 $onPickAccount, UserPlaylist $playlist) {
      $onPickAccount.invoke($playlist);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopPlaylistDialog$lambda$3$5$0$3$0$0(Function1 $onPickLocal, DesktopPlaylist $playlist) {
      $onPickLocal.invoke($playlist);
      return Unit.INSTANCE;
   }

   private static final Object DesktopPlaylistDialog$lambda$3$5$0$0(List $account, int it) {
      return ((UserPlaylist)$account.get(it)).getPlaylistId();
   }

   @FunctionKeyMeta(key = 1208796957, startOffset = 6801, endOffset = 7175)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopPlaylistDialog$lambda$3$5$0$1(
      List $account, boolean $busy, Function1 $onPickAccount, LazyItemScope $this$items, int index, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$items, "$this$items");
      ComposerKt.sourceInformation($composer, "CN(index)148@7126L27,143@6890L263:DesktopPlaylistUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(index) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 145) != 144, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1208796957,
               $dirty,
               -1,
               "com.music.bitchord.desktop.DesktopPlaylistDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopPlaylistUi.kt:142)"
            );
         }

         UserPlaylist playlist = (UserPlaylist)$account.get(index);
         ImageVector var10000 = BitChordIcons.INSTANCE.getQueue();
         String var10001 = playlist.getTitle();
         String var10002 = playlist.getSubtitle();
         boolean var10003 = !$busy;
         ComposerKt.sourceInformationMarkerStart($composer, 2012716184, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changed($onPickAccount) | $composer.changedInstance(playlist);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10004;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10004 = it$iv;
         } else {
            boolean var20 = var10003;
            String var19 = var10002;
            String var18 = var10001;
            ImageVector var17 = var10000;
            int var15/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$DesktopPlaylistDialog$1$6$1$2$1 */ = 0;
            Function0 var21 = DesktopPlaylistUiKt::DesktopPlaylistDialog$lambda$3$5$0$1$0$0;
            var10000 = var17;
            var10001 = var18;
            var10002 = var19;
            var10003 = var20;
            Object value$iv = var21;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10004 = value$iv;
         }

         Function0 var9 = (Function0)var10004;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DialogAction(var10000, var10001, var10002, var10003, var9, $composer, 0, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Object DesktopPlaylistDialog$lambda$3$5$0$2(List $localPlaylists, int it) {
      return ((DesktopPlaylist)$localPlaylists.get(it)).getId();
   }

   @FunctionKeyMeta(key = -823085484, startOffset = 7456, endOffset = 8047)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopPlaylistDialog$lambda$3$5$0$3(
      List $localPlaylists, boolean $busy, Function1 $onPickLocal, LazyItemScope $this$items, int index, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$items, "$this$items");
      ComposerKt.sourceInformation($composer, "CN(index)164@8000L25,155@7552L473:DesktopPlaylistUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(index) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 145) != 144, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -823085484,
               $dirty,
               -1,
               "com.music.bitchord.desktop.DesktopPlaylistDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopPlaylistUi.kt:154)"
            );
         }

         DesktopPlaylist playlist = (DesktopPlaylist)$localPlaylists.get(index);
         ImageVector var10000 = BitChordIcons.INSTANCE.getQueue();
         String var10001 = playlist.getTitle();
         DesktopStrings var10002 = DesktopStrings.INSTANCE;
         Object[] var9 = new Object[]{playlist.getSongs().size()};
         String var23 = var10002.format("d_count_songs", var9, playlist.getSongs().size() + " songs");
         boolean var10003 = !$busy;
         ComposerKt.sourceInformationMarkerStart($composer, -711150227, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changed($onPickLocal) | $composer.changedInstance(playlist);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10004;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10004 = it$iv;
         } else {
            boolean var20 = var10003;
            String var19 = var23;
            String var18 = var10001;
            ImageVector var17 = var10000;
            int var15/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$DesktopPlaylistDialog$1$6$1$4$1 */ = 0;
            Function0 var21 = DesktopPlaylistUiKt::DesktopPlaylistDialog$lambda$3$5$0$3$0$0;
            var10000 = var17;
            var10001 = var18;
            var23 = var19;
            var10003 = var20;
            Object value$iv = var21;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10004 = value$iv;
         }

         Function0 var22 = (Function0)var10004;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DialogAction(var10000, var10001, var23, var10003, var22, $composer, 0, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopPlaylistDialog$lambda$3$5$0(
      List $account, List $localPlaylists, boolean $busy, Function1 $onPickAccount, Function1 $onPickLocal, LazyListScope $this$LazyColumn
   ) {
      Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
      if (!$account.isEmpty()) {
         LazyListScope.item$default(
            $this$LazyColumn,
            "heading:account",
            null,
            ComposableSingletons$DesktopPlaylistUiKt.INSTANCE.getLambda$_673863916$desktopApp/* $VF was: getLambda$-673863916$desktopApp */(),
            2,
            null
         );
         LazyListScope.items$default(
            $this$LazyColumn,
            $account.size(),
            DesktopPlaylistUiKt::DesktopPlaylistDialog$lambda$3$5$0$0,
            null,
            ComposableLambdaKt.composableLambdaInstance(1208796957, true, DesktopPlaylistUiKt::DesktopPlaylistDialog$lambda$3$5$0$1),
            4,
            null
         );
      }

      if (!$localPlaylists.isEmpty()) {
         LazyListScope.item$default(
            $this$LazyColumn,
            "heading:local",
            null,
            ComposableSingletons$DesktopPlaylistUiKt.INSTANCE.getLambda$_1878952821$desktopApp/* $VF was: getLambda$-1878952821$desktopApp */(),
            2,
            null
         );
         LazyListScope.items$default(
            $this$LazyColumn,
            $localPlaylists.size(),
            DesktopPlaylistUiKt::DesktopPlaylistDialog$lambda$3$5$0$2,
            null,
            ComposableLambdaKt.composableLambdaInstance(-823085484, true, DesktopPlaylistUiKt::DesktopPlaylistDialog$lambda$3$5$0$3),
            4,
            null
         );
      }

      return Unit.INSTANCE;
   }

   private static final boolean DesktopPlaylistDialog$lambda$1(MutableState<Boolean> $creating$delegate) {
      State $this$getValue$iv = $creating$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopPlaylistDialog$lambda$2(MutableState<Boolean> $creating$delegate, boolean var1) {
      MutableState $this$setValue$iv = $creating$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   @FunctionKeyMeta(key = -1218725780, startOffset = 4171, endOffset = 8133)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopPlaylistDialog$lambda$3(
      Song $song,
      boolean $signedIn,
      boolean $canUseAccount,
      boolean $busy,
      String $error,
      Function2 $onCreate,
      List $accountPlaylists,
      List $localPlaylists,
      Function1 $onPickAccount,
      Function1 $onPickLocal,
      MutableState $creating$delegate,
      Composer $composer,
      int $changed
   ) {
      ComposerKt.sourceInformation($composer, "C106@4655L86,108@4855L19,108@4789L85,169@8098L29:DesktopPlaylistUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1218725780, $changed, -1, "com.music.bitchord.desktop.DesktopPlaylistDialog.<anonymous> (DesktopPlaylistUi.kt:93)");
         }

         if (DesktopPlaylistDialog$lambda$1($creating$delegate)) {
            $composer.startReplaceGroup(-1701121132);
            ComposerKt.sourceInformation($composer, "94@4209L388");
            Function0 var121;
            if ($song == null) {
               $composer.startReplaceGroup(-1700932591);
               $composer.endReplaceGroup();
               var121 = null;
            } else {
               $composer.startReplaceGroup(-1700921182);
               ComposerKt.sourceInformation($composer, "97@4410L20");
               ComposerKt.sourceInformationMarkerStart($composer, 1330604896, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
               Composer var78 = $composer;
               boolean invalid$iv = false;
               int $i$f$cache = 0;
               Object it$iv = var78.rememberedValue();
               int var99/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               if (it$iv == Composer.Companion.getEmpty()) {
                  int var104/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$DesktopPlaylistDialog$1$1 */ = 0;
                  Object value$iv = DesktopPlaylistUiKt::DesktopPlaylistDialog$lambda$3$0$0;
                  var78.updateRememberedValue(value$iv);
                  var121 = (Function0)value$iv;
               } else {
                  var121 = (Function0)it$iv;
               }

               Function0 var68 = var121;
               ComposerKt.sourceInformationMarkerEnd($composer);
               Function0 var58 = var68;
               $composer.endReplaceGroup();
               var121 = var58;
            }

            NewPlaylistForm(var121, $signedIn && $canUseAccount, $busy, $error, $onCreate, $composer, 0);
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            return Unit.INSTANCE;
         }

         $composer.startReplaceGroup(-1700688682);
         $composer.endReplaceGroup();
         String var10000 = "Add to playlist";
         String var10001;
         if ($song != null) {
            Song $this$dp$iv = $song;
            String var46 = "Add to playlist";
            int var15/* $VF was: $i$a$-let-DesktopPlaylistUiKt$DesktopPlaylistDialog$1$2 */ = 0;
            var10001 = $this$dp$iv.getTitle() + " — " + $this$dp$iv.getArtist();
            var10000 = var46;
         } else {
            var10001 = null;
         }

         if (var10001 == null) {
            var10001 = "";
         }

         DialogHeading(var10000, var10001, $composer, 6);
         if ($error == null) {
            $composer.startReplaceGroup(-1700576866);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-1700576865);
            ComposerKt.sourceInformation($composer, "*107@4763L15");
            String it = $error;
            int var69/* $VF was: $i$a$-let-DesktopPlaylistUiKt$DesktopPlaylistDialog$1$3 */ = 0;
            DialogError(it, $composer, 0);
            $composer.endReplaceGroup();
         }

         ImageVector var113 = BitChordIcons.INSTANCE.getPlus();
         var10001 = "New playlist";
         Object var10002 = null;
         boolean var10003 = !$busy;
         ComposerKt.sourceInformationMarkerStart($composer, 1330619135, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer var60 = $composer;
         boolean invalid$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv = var60.rememberedValue();
         int var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10004;
         if (it$iv == Composer.Companion.getEmpty()) {
            boolean var49 = var10003;
            Object var48 = null;
            String var47 = "New playlist";
            ImageVector var107 = var113;
            int var19/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$DesktopPlaylistDialog$1$4 */ = 0;
            Function0 var50 = DesktopPlaylistUiKt::DesktopPlaylistDialog$lambda$3$3$0;
            var113 = var107;
            var10001 = var47;
            var10002 = var48;
            var10003 = var49;
            Object value$iv = var50;
            var60.updateRememberedValue(value$iv);
            var10004 = value$iv;
         } else {
            var10004 = it$iv;
         }

         Function0 account = (Function0)var10004;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DialogAction(var113, var10001, (String)var10002, var10003, account, $composer, 24624, 4);
         if ($signedIn && !$canUseAccount) {
            $composer.startReplaceGroup(-1700394151);
            ComposerKt.sourceInformation($composer, "113@5152L10,111@4930L381");
            String var56 = DesktopStrings.INSTANCE
               .get(
                  "d_this_track_is_not_from_youtube_music_so_it_can_only_go_i",
                  "This track is not from YouTube Music, so it can only go in a playlist kept here."
               );
            TextStyle var61 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
            long var71 = DesktopAppKt.getDesktopSecondary();
            Modifier var114 = Modifier.Companion;
            var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 22;
            int $i$f$getDp = 0;
            float var124 = Dp.constructor_impl/* $VF was: constructor-impl */(var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */);
            var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 4;
            $i$f$getDp = 0;
            it$iv = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
               var114, var124, Dp.constructor_impl/* $VF was: constructor-impl */(var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */)
            );
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var56, (Modifier)it$iv, var71, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var61, $composer, 432, 0, 131064
            );
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-1700018090);
            $composer.endReplaceGroup();
         }

         List accountx = $canUseAccount ? $accountPlaylists : CollectionsKt.emptyList();
         if ($busy && accountx.isEmpty() && $localPlaylists.isEmpty()) {
            $composer.startReplaceGroup(1330639388);
            ComposerKt.sourceInformation($composer, "120@5481L240");
            Modifier var118 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            int $this$dp$iv = 96;
            invalid$iv = (boolean)0;
            Modifier var66 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var118, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
            Alignment var76 = Alignment.Companion.getCenter();
            Composer var85 = $composer;
            byte var91 = 54;
            int $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               var85, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$iv = false;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var76, propagateMinConstraints$iv);
            Modifier var105 = var66;
            MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
            Composer $composer$iv$iv = var85;
            int $changed$iv$iv = 112 & var91 << 3;
            int $i$f$Layout = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
            );
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var105);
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
            int var37/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedx = 6 | 112 & var91 >> 6;
            Composer $composerx = $composer$iv;
            BoxScope $this$DesktopPlaylistDialog_u24lambda_u243_u244 = BoxScopeInstance.INSTANCE;
            int var41/* $VF was: $i$a$-Box-DesktopPlaylistUiKt$DesktopPlaylistDialog$1$5 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerx, 1894611921, "C124@5626L81:DesktopPlaylistUi.kt#crriy5");
            long var42 = DesktopAccentKt.getDesktopAccent();
            Modifier var119 = Modifier.Companion;
            int $this$dp$ivx = 22;
            int $i$f$getDp = 0;
            ProgressIndicatorKt.CircularProgressIndicator_4lLiAd8/* $VF was: CircularProgressIndicator-4lLiAd8 */(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var119, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)),
               var42,
               0.0F,
               0L,
               0,
               0.0F,
               $composerx,
               6,
               60
            );
            ComposerKt.sourceInformationMarkerEnd($composerx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer$iv$iv$iv.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
            ComposerKt.sourceInformationMarkerEnd(var85);
            $composer.endReplaceGroup();
         } else if (accountx.isEmpty() && $localPlaylists.isEmpty()) {
            $composer.startReplaceGroup(-1699536877);
            ComposerKt.sourceInformation($composer, "134@6362L10,126@5783L739");
            String var64 = !$signedIn
               ? "No playlists on this computer yet. Sign in to see the ones on your account."
               : (
                  !$canUseAccount
                     ? "No playlists on this computer yet. Make one and this track goes straight into it."
                     : "No playlists yet. Make one and this song goes straight into it."
               );
            TextStyle var74 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
            long var80 = DesktopAppKt.getDesktopSecondary();
            Modifier var117 = Modifier.Companion;
            int $this$dp$iv = 22;
            int $i$f$getDp = 0;
            float var126 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
            $this$dp$iv = 14;
            $i$f$getDp = 0;
            Modifier var90 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
               var117, var126, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
            );
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var64, var90, var80, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, var74, $composer, 432, 0, 131064
            );
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(1330674668);
            ComposerKt.sourceInformation($composer, "138@6587L1492,138@6543L1536");
            Modifier var115 = Modifier.Companion;
            int $this$dp$iv = 320;
            invalid$iv = (boolean)0;
            Modifier var116 = SizeKt.heightIn_VpY3zN4$default/* $VF was: heightIn-VpY3zN4$default */(
               var115, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 1, null
            );
            Object var125 = null;
            var10002 = null;
            var10003 = false;
            var10004 = null;
            Object var10005 = null;
            Object var10006 = null;
            boolean var10007 = false;
            Object var10008 = null;
            ComposerKt.sourceInformationMarkerStart($composer, 1330676032, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
            Composer var73 = $composer;
            boolean invalid$ivx = $composer.changedInstance(accountx)
               | $composer.changed($busy)
               | $composer.changed($onPickAccount)
               | $composer.changedInstance($localPlaylists)
               | $composer.changed($onPickLocal);
            int $i$f$cachex = 0;
            var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var73.rememberedValue();
            int var95/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            Object var10009;
            if (!invalid$ivx && var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
               var10009 = var18/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
            } else {
               Object var54 = null;
               boolean var53 = false;
               Object var52 = null;
               Object var51 = null;
               Object var112 = null;
               boolean var111 = false;
               Object var110 = null;
               Object var109 = null;
               Modifier var108 = var116;
               int var100/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$DesktopPlaylistDialog$1$6 */ = 0;
               Function1 var55 = DesktopPlaylistUiKt::DesktopPlaylistDialog$lambda$3$5$0;
               var116 = var108;
               var125 = var109;
               var10002 = var110;
               var10003 = var111;
               var10004 = var112;
               var10005 = var51;
               var10006 = var52;
               var10007 = var53;
               var10008 = var54;
               Object value$iv = var55;
               var73.updateRememberedValue(value$iv);
               var10009 = value$iv;
            }

            Function1 var63 = (Function1)var10009;
            ComposerKt.sourceInformationMarkerEnd($composer);
            LazyDslKt.LazyColumn(
               var116,
               (LazyListState)var125,
               (PaddingValues)var10002,
               var10003,
               (androidx.compose.foundation.layout.Arrangement.Vertical)var10004,
               (androidx.compose.ui.Alignment.Horizontal)var10005,
               (FlingBehavior)var10006,
               var10007,
               (OverscrollEffect)var10008,
               var63,
               $composer,
               6,
               510
            );
            $composer.endReplaceGroup();
         }

         Modifier var120 = Modifier.Companion;
         int $this$dp$iv = 6;
         invalid$iv = (boolean)0;
         SpacerKt.Spacer(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var120, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)), $composer, 6
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopPlaylistDialog$lambda$4(
      Song $song,
      List $accountPlaylists,
      List $localPlaylists,
      boolean $signedIn,
      boolean $canUseAccount,
      boolean $busy,
      String $error,
      Function1 $onPickAccount,
      Function1 $onPickLocal,
      Function2 $onCreate,
      Function0 $onDismiss,
      int $$changed,
      int $$changed1,
      Composer $composer,
      int $force
   ) {
      DesktopPlaylistDialog(
         $song,
         $accountPlaylists,
         $localPlaylists,
         $signedIn,
         $canUseAccount,
         $busy,
         $error,
         $onPickAccount,
         $onPickLocal,
         $onCreate,
         $onDismiss,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         RecomposeScopeImplKt.updateChangedFlags($$changed1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit NewPlaylistForm$lambda$8$0(boolean $busy, Function2 $onCreate, MutableState $name$delegate, MutableState $privacy$delegate) {
      if (!StringsKt.isBlank(NewPlaylistForm$lambda$1($name$delegate)) && !$busy) {
         $onCreate.invoke(StringsKt.trim(NewPlaylistForm$lambda$1($name$delegate)).toString(), NewPlaylistForm$lambda$4($privacy$delegate));
      }

      return Unit.INSTANCE;
   }

   private static final Unit NewPlaylistForm$lambda$11$0$0$0(Function0 $submit, KeyboardActionScope $this$KeyboardActions) {
      Intrinsics.checkNotNullParameter($this$KeyboardActions, "$this$KeyboardActions");
      $submit.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit NewPlaylistForm$lambda$11$0$1$0(MutableState $name$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      NewPlaylistForm$lambda$2($name$delegate, it);
      return Unit.INSTANCE;
   }

   private static final Unit NewPlaylistForm$lambda$11$1$0(MutableState $name$delegate) {
      NewPlaylistForm$lambda$2($name$delegate, "");
      return Unit.INSTANCE;
   }

   private static final Unit NewPlaylistForm$lambda$12$0$0$0(PlaylistPrivacy $option, MutableState $privacy$delegate) {
      NewPlaylistForm$lambda$5($privacy$delegate, $option);
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1672340241, startOffset = 12100, endOffset = 12255)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit NewPlaylistForm$lambda$13$0(
      boolean $busy, MutableState $name$delegate, RowScope $this$TextButton, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
      ComposerKt.sourceInformation($composer, "C272@12114L131:DesktopPlaylistUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1672340241, $changed, -1, "com.music.bitchord.desktop.NewPlaylistForm.<anonymous>.<anonymous> (DesktopPlaylistUi.kt:272)"
            );
         }

         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            DesktopStrings.INSTANCE.get("create_playlist", "Create playlist"),
            null,
            !StringsKt.isBlank(NewPlaylistForm$lambda$1($name$delegate)) && !$busy ? DesktopAccentKt.getDesktopAccent() : DesktopAppKt.getDesktopSecondary(),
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
            262138
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final String NewPlaylistForm$lambda$1(MutableState<String> $name$delegate) {
      State $this$getValue$iv = $name$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void NewPlaylistForm$lambda$2(MutableState<String> $name$delegate, String var1) {
      MutableState $this$setValue$iv = $name$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final PlaylistPrivacy NewPlaylistForm$lambda$4(MutableState<PlaylistPrivacy> $privacy$delegate) {
      State $this$getValue$iv = $privacy$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (PlaylistPrivacy)$this$getValue$iv.getValue();
   }

   private static final void NewPlaylistForm$lambda$5(MutableState<PlaylistPrivacy> $privacy$delegate, PlaylistPrivacy var1) {
      MutableState $this$setValue$iv = $privacy$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit NewPlaylistForm$lambda$14(
      Function0 $onBack, boolean $signedIn, boolean $busy, String $error, Function2 $onCreate, int $$changed, Composer $composer, int $force
   ) {
      NewPlaylistForm($onBack, $signedIn, $busy, $error, $onCreate, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopRenamePlaylistDialog$lambda$5$0(String $current, boolean $busy, Function1 $onRename, MutableState $name$delegate) {
      if (!StringsKt.isBlank(DesktopRenamePlaylistDialog$lambda$1($name$delegate))
         && !Intrinsics.areEqual(StringsKt.trim(DesktopRenamePlaylistDialog$lambda$1($name$delegate)).toString(), $current)
         && !$busy) {
         $onRename.invoke(StringsKt.trim(DesktopRenamePlaylistDialog$lambda$1($name$delegate)).toString());
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopRenamePlaylistDialog$lambda$6$1$0$0(Function0 $submit, KeyboardActionScope $this$KeyboardActions) {
      Intrinsics.checkNotNullParameter($this$KeyboardActions, "$this$KeyboardActions");
      $submit.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopRenamePlaylistDialog$lambda$6$1$1$0(MutableState $name$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      DesktopRenamePlaylistDialog$lambda$2($name$delegate, it);
      return Unit.INSTANCE;
   }

   private static final String DesktopRenamePlaylistDialog$lambda$1(MutableState<String> $name$delegate) {
      State $this$getValue$iv = $name$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DesktopRenamePlaylistDialog$lambda$2(MutableState<String> $name$delegate, String var1) {
      MutableState $this$setValue$iv = $name$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   @FunctionKeyMeta(key = 1862596843, startOffset = 12837, endOffset = 14057)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopRenamePlaylistDialog$lambda$6(
      String $current,
      String $error,
      boolean $busy,
      Function0 $submit,
      Function0 $onDismiss,
      FocusRequester $focusRequester,
      MutableState $name$delegate,
      Composer $composer,
      int $changed
   ) {
      ComposerKt.sourceInformation($composer, "C292@12847L41,294@12936L853,313@13798L253:DesktopPlaylistUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1862596843, $changed, -1, "com.music.bitchord.desktop.DesktopRenamePlaylistDialog.<anonymous> (DesktopPlaylistUi.kt:292)"
            );
         }

         DialogHeading("Rename playlist", $current, $composer, 6);
         if ($error == null) {
            $composer.startReplaceGroup(1940119967);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(1940119968);
            ComposerKt.sourceInformation($composer, "*293@12910L15");
            String it = $error;
            int var11/* $VF was: $i$a$-let-DesktopPlaylistUiKt$DesktopRenamePlaylistDialog$2$1 */ = 0;
            DialogError(it, $composer, 0);
            $composer.endReplaceGroup();
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 22;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 14;
         $i$f$getDp = 0;
         var10000 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         $this$dp$iv = 11;
         $i$f$getDp = 0;
         var10000 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            ClipKt.clip(
               var10000,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
               )
            ),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.08F, 0.0F, 0.0F, 0.0F, 14, null
            ),
            null,
            2,
            null
         );
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         var10001 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         Modifier var64 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var10000, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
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
         int var29/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var32/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$DesktopRenamePlaylistDialog_u24lambda_u246_u241 = BoxScopeInstance.INSTANCE;
         int var36/* $VF was: $i$a$-Box-DesktopPlaylistUiKt$DesktopRenamePlaylistDialog$2$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -31731802, "C306@13425L10,309@13668L12,304@13333L13,302@13255L524:DesktopPlaylistUi.kt#crriy5");
         String var37 = DesktopRenamePlaylistDialog$lambda$1($name$delegate);
         TextStyle var38 = TextStyle.copy_p1EtxEg$default/* $VF was: copy-p1EtxEg$default */(
            MaterialTheme.INSTANCE.getTypography($composerx, MaterialTheme.$stable).getBodyLarge(),
            Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(),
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
            16777214,
            null
         );
         SolidColor var39 = new SolidColor(DesktopAccentKt.getDesktopAccent(), null);
         KeyboardOptions var40 = new KeyboardOptions(
            0, null, 0, ImeAction.Companion.getDone_eUduSuo/* $VF was: getDone-eUduSuo */(), null, null, null, 119, null
         );
         ComposerKt.sourceInformationMarkerStart($composerx, -416652899, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer $this$cache$iv = $composerx;
         boolean invalid$iv = $composerx.changed($submit);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var45/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var82;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var82 = it$iv;
         } else {
            int var47/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$DesktopRenamePlaylistDialog$2$2$1 */ = 0;
            Object value$iv = DesktopPlaylistUiKt::DesktopRenamePlaylistDialog$lambda$6$1$0$0;
            $this$cache$iv.updateRememberedValue(value$iv);
            var82 = value$iv;
         }

         Function1 var49 = (Function1)var82;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Object var52 = null;
         byte var53 = 62;
         Object var54 = null;
         Object var55 = null;
         Object var56 = null;
         Object var57 = null;
         Object var58 = null;
         Function1 var59 = var49;
         KeyboardActions var50 = new KeyboardActions(
            var59, (Function1)var58, (Function1)var57, (Function1)var56, (Function1)var55, (Function1)var54, var53, (DefaultConstructorMarker)var52
         );
         Modifier var79 = FocusRequesterModifierKt.focusRequester(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), $focusRequester);
         String var83 = var37;
         ComposerKt.sourceInformationMarkerStart($composerx, -416663618, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer var73 = $composerx;
         boolean invalid$ivx = $composerx.changed($name$delegate);
         it$iv = 0;
         var45/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = (int)var73.rememberedValue();
         int var77/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var86;
         if (!invalid$ivx && var45/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ != Composer.Companion.getEmpty()) {
            var86 = var45/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */;
         } else {
            String var46 = var37;
            int var78/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$DesktopRenamePlaylistDialog$2$2$2 */ = 0;
            var86 = DesktopPlaylistUiKt::DesktopRenamePlaylistDialog$lambda$6$1$1$0;
            var83 = var46;
            Object value$iv = var86;
            var73.updateRememberedValue(value$iv);
            var86 = (Function1)value$iv;
         }

         Function1 var72 = var86;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         BasicTextFieldKt.BasicTextField(
            var83, var72, var79, false, false, var38, var40, var50, true, 0, 0, null, null, null, var39, null, $composerx, 102236160, 0, 48664
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         DialogButtons(
            $busy,
            DesktopStrings.INSTANCE.get("rename", "Rename"),
            !StringsKt.isBlank(DesktopRenamePlaylistDialog$lambda$1($name$delegate))
               && !Intrinsics.areEqual(StringsKt.trim(DesktopRenamePlaylistDialog$lambda$1($name$delegate)).toString(), $current),
            $submit,
            $onDismiss,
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

   private static final Unit DesktopRenamePlaylistDialog$lambda$7(
      String $current, boolean $busy, String $error, Function1 $onRename, Function0 $onDismiss, int $$changed, Composer $composer, int $force
   ) {
      DesktopRenamePlaylistDialog($current, $busy, $error, $onRename, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1833583767, startOffset = 14348, endOffset = 14827)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopDeletePlaylistDialog$lambda$0(
      String $title, String $error, boolean $busy, Function0 $onDelete, Function0 $onDismiss, Composer $composer, int $changed
   ) {
      ComposerKt.sourceInformation($composer, "C333@14358L199,339@14605L216:DesktopPlaylistUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1833583767, $changed, -1, "com.music.bitchord.desktop.DesktopDeletePlaylistDialog.<anonymous> (DesktopPlaylistUi.kt:333)"
            );
         }

         DialogHeading(
            "Delete playlist",
            "“" + $title + "” will be removed from your YouTube Music account, on every device. The songs in it are not deleted.",
            $composer,
            6
         );
         if ($error == null) {
            $composer.startReplaceGroup(900156083);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(900156084);
            ComposerKt.sourceInformation($composer, "*338@14579L15");
            String it = $error;
            int var8/* $VF was: $i$a$-let-DesktopPlaylistUiKt$DesktopDeletePlaylistDialog$1$1 */ = 0;
            DialogError(it, $composer, 0);
            $composer.endReplaceGroup();
         }

         DialogButtons($busy, DesktopStrings.INSTANCE.get("delete", "Delete"), true, $onDelete, $onDismiss, $composer, 384);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopDeletePlaylistDialog$lambda$1(
      String $title, boolean $busy, String $error, Function0 $onDelete, Function0 $onDismiss, int $$changed, Composer $composer, int $force
   ) {
      DesktopDeletePlaylistDialog($title, $busy, $error, $onDelete, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopReorderPlaylistDialog$lambda$5$4$0$0$0$0(MutableState $draft$delegate, List it) {
      Intrinsics.checkNotNullParameter(it, "it");
      DesktopReorderPlaylistDialog$lambda$4($draft$delegate, it);
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1773357739, startOffset = 17359, endOffset = 17709)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopReorderPlaylistDialog$lambda$5$4$0(UiState $state, MutableState $draft$delegate, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C406@17426L21,406@17381L310:DesktopPlaylistUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1773357739,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopReorderPlaylistDialog.<anonymous>.<anonymous>.<anonymous> (DesktopPlaylistUi.kt:406)"
            );
         }

         Modifier modifier$iv = ScrollKt.verticalScroll$default(
            SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null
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
         int var24/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var27/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$DesktopReorderPlaylistDialog_u24lambda_u245_u244_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var31/* $VF was: $i$a$-Column-DesktopPlaylistUiKt$DesktopReorderPlaylistDialog$1$5$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -176096521, "C410@17628L14,407@17476L193:DesktopPlaylistUi.kt#crriy5");
         List var10000 = (List)((Success)$state).getData();
         List var10001 = DesktopReorderPlaylistDialog$lambda$3($draft$delegate);
         ComposerKt.sourceInformationMarkerStart($composerx, 1102702809, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer $this$cache$iv = $composerx;
         boolean invalid$iv = $composerx.changed($draft$delegate);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var36/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            List var37 = var10001;
            List var38 = var10000;
            int var39/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$DesktopReorderPlaylistDialog$1$5$1$1$1 */ = 0;
            Function1 var40 = DesktopPlaylistUiKt::DesktopReorderPlaylistDialog$lambda$5$4$0$0$0$0;
            var10000 = var38;
            var10001 = var37;
            Object value$iv = var40;
            $this$cache$iv.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function1 var42 = (Function1)var10002;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ReorderableSongList(var10000, var10001, var42, $composerx, 0);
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

   private static final Unit DesktopReorderPlaylistDialog$lambda$5$5$0(Function2 $onSave, State $entries$delegate, MutableState $draft$delegate) {
      UiState var5 = DesktopReorderPlaylistDialog$lambda$1($entries$delegate);
      List original = (var5 instanceof Success ? (Success)var5 : null) != null ? (List)(var5 instanceof Success ? (Success)var5 : null).getData() : null;
      List reordered = DesktopReorderPlaylistDialog$lambda$3($draft$delegate);
      if (original != null && reordered != null) {
         $onSave.invoke(original, reordered);
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1148815157, startOffset = 17109, endOffset = 17164)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopReorderPlaylistDialog$lambda$5$3(
      Function4 $songContextMenu, Song song, Function0 onDismiss, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter(song, "song");
      Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
      ComposerKt.sourceInformation($composer, "CN(song,onDismiss)402@17130L32:DesktopPlaylistUi.kt#crriy5");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            1148815157, $changed, -1, "com.music.bitchord.desktop.DesktopReorderPlaylistDialog.<anonymous>.<anonymous> (DesktopPlaylistUi.kt:402)"
         );
      }

      $songContextMenu.invoke(song, onDismiss, $composer, 14 & $changed | 112 & $changed);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -2146729835, startOffset = 17247, endOffset = 17723)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopReorderPlaylistDialog$lambda$5$4(
      UiState $state, MutableState $draft$delegate, Function1 openContextMenu, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter(openContextMenu, "openContextMenu");
      ComposerKt.sourceInformation($composer, "CN(openContextMenu)405@17359L350,405@17284L425:DesktopPlaylistUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(openContextMenu) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -2146729835, $dirty, -1, "com.music.bitchord.desktop.DesktopReorderPlaylistDialog.<anonymous>.<anonymous> (DesktopPlaylistUi.kt:405)"
            );
         }

         CompositionLocalKt.CompositionLocalProvider(
            DesktopAppKt.getLocalDesktopContextMenu().provides(openContextMenu),
            ComposableLambdaKt.rememberComposableLambda(-1773357739, true, DesktopPlaylistUiKt::DesktopReorderPlaylistDialog$lambda$5$4$0, $composer, 54),
            $composer,
            48 | ProvidedValue.$stable
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final UiState<List<Song>> DesktopReorderPlaylistDialog$lambda$1(State<? extends UiState<? extends List<Song>>> $entries$delegate) {
      State $this$getValue$iv = $entries$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (UiState<List<Song>>)$this$getValue$iv.getValue();
   }

   private static final List<Song> DesktopReorderPlaylistDialog$lambda$3(MutableState<List<Song>> $draft$delegate) {
      State $this$getValue$iv = $draft$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List<Song>)$this$getValue$iv.getValue();
   }

   private static final void DesktopReorderPlaylistDialog$lambda$4(MutableState<List<Song>> $draft$delegate, List<Song> var1) {
      MutableState $this$setValue$iv = $draft$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   @FunctionKeyMeta(key = -501082752, startOffset = 15971, endOffset = 18168)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopReorderPlaylistDialog$lambda$5(
      String $error,
      boolean $busy,
      State $entries$delegate,
      MutableState $draft$delegate,
      Function2 $onSave,
      Function0 $onDismiss,
      Function4 $songContextMenu,
      Composer $composer,
      int $changed
   ) {
      ComposerKt.sourceInformation($composer, "C375@15981L189,420@17909L207,416@17742L420:DesktopPlaylistUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -501082752, $changed, -1, "com.music.bitchord.desktop.DesktopReorderPlaylistDialog.<anonymous> (DesktopPlaylistUi.kt:375)"
            );
         }

         DialogHeading(
            DesktopStrings.INSTANCE.get("reorder_playlist", "Edit order"),
            DesktopStrings.INSTANCE.get("d_reorder_subtitle", "Drag the rows into the order you want, then save."),
            $composer,
            0
         );
         if ($error == null) {
            $composer.startReplaceGroup(1550270058);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(1550270059);
            ComposerKt.sourceInformation($composer, "*379@16192L15");
            String it = $error;
            int var11/* $VF was: $i$a$-let-DesktopPlaylistUiKt$DesktopReorderPlaylistDialog$1$1 */ = 0;
            DialogError(it, $composer, 0);
            $composer.endReplaceGroup();
         }

         UiState state = DesktopReorderPlaylistDialog$lambda$1($entries$delegate);
         if (Intrinsics.areEqual(state, Loading.INSTANCE)) {
            $composer.startReplaceGroup(-504177435);
            ComposerKt.sourceInformation($composer, "381@16278L261");
            Modifier var10000 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            int $this$dp$iv = 240;
            int $i$f$getDp = 0;
            Modifier var52 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
            Alignment var58 = Alignment.Companion.getCenter();
            Composer it$iv = $composer;
            byte var14 = 54;
            int $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               it$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$iv = false;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var58, propagateMinConstraints$iv);
            Modifier modifier$iv$iv = var52;
            MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
            Composer $composer$iv$iv = it$iv;
            int $changed$iv$iv = 112 & var14 << 3;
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
            int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
            Composer $composer$iv = $composer$iv$iv$iv;
            int var33/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedx = 6 | 112 & var14 >> 6;
            Composer $composerx = $composer$iv;
            BoxScope $this$DesktopReorderPlaylistDialog_u24lambda_u245_u241 = BoxScopeInstance.INSTANCE;
            int var37/* $VF was: $i$a$-Box-DesktopPlaylistUiKt$DesktopReorderPlaylistDialog$1$2 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerx, 1672960243, "C385@16424L101:DesktopPlaylistUi.kt#crriy5");
            long var38 = DesktopAccentKt.getDesktopAccent();
            int $this$dp$ivx = 2;
            int $i$f$getDpx = 0;
            float var42 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
            var10000 = Modifier.Companion;
            $i$f$getDpx = 24;
            int $i$f$getDpxx = 0;
            ProgressIndicatorKt.CircularProgressIndicator_4lLiAd8/* $VF was: CircularProgressIndicator-4lLiAd8 */(
               SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx)),
               var38,
               var42,
               0L,
               0,
               0.0F,
               $composerx,
               390,
               56
            );
            ComposerKt.sourceInformationMarkerEnd($composerx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer$iv$iv$iv.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
            ComposerKt.sourceInformationMarkerEnd(it$iv);
            $composer.endReplaceGroup();
         } else if (state instanceof Error) {
            $composer.startReplaceGroup(-504167809);
            ComposerKt.sourceInformation($composer, "388@16573L447");
            Modifier var100 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            int $this$dp$iv = 240;
            int $i$f$getDp = 0;
            Modifier var54 = SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var100, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
            Alignment var60 = Alignment.Companion.getCenter();
            Composer var65 = $composer;
            byte var67 = 54;
            int $i$f$Box = 0;
            ComposerKt.sourceInformationMarkerStart(
               var65, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$iv = false;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var60, propagateMinConstraints$iv);
            Modifier var73 = var54;
            MeasurePolicy var74 = measurePolicy$iv;
            Composer var75 = var65;
            int var76 = 112 & var67 << 3;
            int $i$f$Layout = 0;
            ComposerKt.sourceInformationMarkerStart(var75, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var75, 0));
            CompositionLocalMap localMap$iv$iv = var75.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(var75, var73);
            Function0 var81 = ComposeUiNode.Companion.getConstructor();
            Composer var82 = var75;
            int var83 = 6 | 896 & var76 << 6;
            int $i$f$ReusableComposeNode = 0;
            ComposerKt.sourceInformationMarkerStart(var82, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(var82.getApplier() instanceof Applier)) {
               ComposablesKt.invalidApplier();
            }

            var82.startReusableNode();
            if (var82.getInserting()) {
               var82.createNode(var81);
            } else {
               var82.useNode();
            }

            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor_impl/* $VF was: constructor-impl */(var82);
            int var86/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var74, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set_impl/* $VF was: set-impl */(
               $this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            Updater.init_impl/* $VF was: init-impl */(
               $this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int var87 = 14 & var83 >> 6;
            Composer $composer$iv = var82;
            int var89/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int var90 = 6 | 112 & var67 >> 6;
            Composer var91 = $composer$iv;
            BoxScope $this$DesktopReorderPlaylistDialog_u24lambda_u245_u242 = BoxScopeInstance.INSTANCE;
            int var93/* $VF was: $i$a$-Box-DesktopPlaylistUiKt$DesktopReorderPlaylistDialog$1$3 */ = 0;
            ComposerKt.sourceInformationMarkerStart(var91, -1015427870, "C394@16802L10,392@16719L287:DesktopPlaylistUi.kt#crriy5");
            String var94 = ((Error)state).getMessage();
            TextStyle var39 = MaterialTheme.INSTANCE.getTypography(var91, MaterialTheme.$stable).getBodySmall();
            long var95 = DesktopAppKt.getDesktopSecondary();
            int var97 = TextAlign.Companion.getCenter_e0LSkKk/* $VF was: getCenter-e0LSkKk */();
            var100 = Modifier.Companion;
            int $this$dp$ivx = 22;
            int $i$f$getDpx = 0;
            Modifier var45 = PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               var100, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 2, null
            );
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var94,
               var45,
               var95,
               null,
               0L,
               null,
               null,
               null,
               0L,
               null,
               TextAlign.box_impl/* $VF was: box-impl */(var97),
               0L,
               0,
               false,
               0,
               0,
               null,
               var39,
               var91,
               432,
               0,
               130040
            );
            ComposerKt.sourceInformationMarkerEnd(var91);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            var82.endNode();
            ComposerKt.sourceInformationMarkerEnd(var82);
            ComposerKt.sourceInformationMarkerEnd(var75);
            ComposerKt.sourceInformationMarkerEnd(var65);
            $composer.endReplaceGroup();
         } else {
            if (!(state instanceof Success)) {
               $composer.startReplaceGroup(-504178101);
               $composer.endReplaceGroup();
               throw new NoWhenBranchMatchedException();
            }

            $composer.startReplaceGroup(-504152133);
            ComposerKt.sourceInformation($composer, "402@17109L55,404@17247L476,401@17056L667");
            Function4 var102 = ComposableLambdaKt.rememberComposableLambda(
               1148815157, true, DesktopPlaylistUiKt::DesktopReorderPlaylistDialog$lambda$5$3, $composer, 54
            );
            Modifier var10001 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
            int $this$dp$iv = 380;
            int $i$f$getDp = 0;
            DesktopSharedPagesKt.DesktopPointerMenuHost(
               var102,
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
               ComposableLambdaKt.rememberComposableLambda(-2146729835, true, DesktopPlaylistUiKt::DesktopReorderPlaylistDialog$lambda$5$4, $composer, 54),
               $composer,
               438,
               0
            );
            $composer.endReplaceGroup();
         }

         boolean var103 = $busy;
         String var104 = DesktopStrings.INSTANCE.get("save", "Save");
         boolean var10002 = DesktopReorderPlaylistDialog$lambda$3($draft$delegate) != null;
         ComposerKt.sourceInformationMarkerStart($composer, -504125297, "CC(remember):DesktopPlaylistUi.kt#9igjgp");
         Composer var56 = $composer;
         boolean invalid$iv = $composer.changed($entries$delegate) | $composer.changed($draft$delegate) | $composer.changed($onSave);
         int $i$f$cache = 0;
         Object it$iv = var56.rememberedValue();
         int var68/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10003;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10003 = it$iv;
         } else {
            boolean var48 = var10002;
            String var47 = var104;
            boolean var46 = $busy;
            int var70/* $VF was: $i$a$-cache-DesktopPlaylistUiKt$DesktopReorderPlaylistDialog$1$6 */ = 0;
            Function0 var49 = DesktopPlaylistUiKt::DesktopReorderPlaylistDialog$lambda$5$5$0;
            var103 = var46;
            var104 = var47;
            var10002 = var48;
            Object value$iv = var49;
            var56.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         Function0 var50 = (Function0)var10003;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DialogButtons(var103, var104, var10002, var50, $onDismiss, $composer, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopReorderPlaylistDialog$lambda$6(
      String $browseId,
      boolean $busy,
      String $error,
      Function2 $onSave,
      Function0 $onDismiss,
      Function4 $songContextMenu,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      DesktopReorderPlaylistDialog(
         $browseId, $busy, $error, $onSave, $onDismiss, $songContextMenu, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit ReorderableSongList$lambda$17$0$0$0(SnapshotStateMap $heights, String $key, IntSize it) {
      Map var3 = $heights;
      long var4/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */ = it.unbox_impl/* $VF was: unbox-impl */();
      int var6/* $VF was: $i$f$getHeight-impl */ = 0;
      long value$iv$iv = var4/* $VF was: $v$c$androidx-compose-ui-unit-IntSize$-this$0$iv */;
      int $i$f$unpackInt2 = 0;
      Float var10 = (float)((int)(value$iv$iv & 4294967295L));
      var3.put($key, var10);
      return Unit.INSTANCE;
   }

   private static final Unit ReorderableSongList$lambda$17$0$1$0(
      boolean $dragging,
      List $keys,
      String $key,
      MutableState $totalDrag$delegate,
      SnapshotStateMap $heights,
      MutableState $startOrder$delegate,
      MutableState $startIndex$delegate,
      GraphicsLayerScope $this$graphicsLayer
   ) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setTranslationY(
         $dragging
            ? ReorderableSongList$lambda$7($totalDrag$delegate)
               - (
                  ReorderableSongList$topOf($heights, $keys, $keys.indexOf($key))
                     - ReorderableSongList$topOf(
                        $heights, ReorderableSongList$lambda$13($startOrder$delegate), ReorderableSongList$lambda$10($startIndex$delegate)
                     )
               )
            : 0.0F
      );
      return Unit.INSTANCE;
   }

   private static final Unit ReorderableSongList$lambda$17$0$2$0$0(
      String $key,
      List $keys,
      MutableState $dragged$delegate,
      MutableState $totalDrag$delegate,
      MutableState $startOrder$delegate,
      MutableState $startIndex$delegate
   ) {
      ReorderableSongList$lambda$5($dragged$delegate, $key);
      ReorderableSongList$lambda$8($totalDrag$delegate, 0.0F);
      ReorderableSongList$lambda$14($startOrder$delegate, $keys);
      ReorderableSongList$lambda$11($startIndex$delegate, $keys.indexOf($key));
      return Unit.INSTANCE;
   }

   private static final Unit ReorderableSongList$lambda$17$0$2$1$0(Function1 $onReorder, MutableState $dragged$delegate, MutableState $live$delegate) {
      ReorderableSongList$lambda$5($dragged$delegate, null);
      $onReorder.invoke(ReorderableSongList$lambda$1($live$delegate));
      return Unit.INSTANCE;
   }

   private static final Unit ReorderableSongList$lambda$17$0$2$2$0(List $songs, MutableState $dragged$delegate, MutableState $live$delegate) {
      ReorderableSongList$lambda$5($dragged$delegate, null);
      ReorderableSongList$lambda$2($live$delegate, $songs);
      return Unit.INSTANCE;
   }

   private static final Unit ReorderableSongList$lambda$17$0$2$3$0(
      List $keys,
      String $key,
      MutableState $totalDrag$delegate,
      MutableState $startOrder$delegate,
      SnapshotStateMap $heights,
      MutableState $startIndex$delegate,
      MutableState $live$delegate,
      float amount
   ) {
      ReorderableSongList$lambda$8($totalDrag$delegate, ReorderableSongList$lambda$7($totalDrag$delegate) + amount);
      Iterable $this$map$iv = ReorderableSongList$lambda$13($startOrder$delegate);
      int $i$f$map = 0;
      List $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         String it = (String)item$iv$iv;
         Collection var18 = destination$iv$iv;
         int var17/* $VF was: $i$a$-map-DesktopPlaylistUiKt$ReorderableSongList$1$1$3$4$1$layout$1 */ = 0;
         Float var10000 = (Float)$heights.get(it);
         var18.add(var10000 != null ? var10000 : 0.0F);
      }

      List layout = (List)destination$iv$iv;
      $this$map$iv = layout;
      $i$f$map = 0;
      boolean var31;
      if ($this$map$iv instanceof Collection && ((Collection)$this$map$iv).isEmpty()) {
         var31 = true;
      } else {
         label57: {
            for (Object element$iv : $this$map$iv) {
               float it = ((Number)element$iv).floatValue();
               int var29/* $VF was: $i$a$-all-DesktopPlaylistUiKt$ReorderableSongList$1$1$3$4$1$1 */ = 0;
               if (!(it > 0.0F)) {
                  var31 = false;
                  break label57;
               }
            }

            var31 = true;
         }
      }

      if (var31) {
         int target = DesktopLyricsSourcesUiKt.reorderTargetSlot(
            layout, ReorderableSongList$lambda$10($startIndex$delegate), ReorderableSongList$lambda$7($totalDrag$delegate)
         );
         $i$f$map = $keys.indexOf($key);
         if (target != $i$f$map) {
            $this$mapTo$iv$iv = CollectionsKt.toMutableList(ReorderableSongList$lambda$1($live$delegate));
            destination$iv$iv = $this$mapTo$iv$iv;
            MutableState var30 = $live$delegate;
            $i$f$mapTo = 0;
            destination$iv$iv.add(target, destination$iv$iv.remove($i$f$map));
            ReorderableSongList$lambda$2(var30, $this$mapTo$iv$iv);
         }
      }

      return Unit.INSTANCE;
   }

   private static final List<Song> ReorderableSongList$lambda$1(MutableState<List<Song>> $live$delegate) {
      State $this$getValue$iv = $live$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List<Song>)$this$getValue$iv.getValue();
   }

   private static final void ReorderableSongList$lambda$2(MutableState<List<Song>> $live$delegate, List<Song> var1) {
      MutableState $this$setValue$iv = $live$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final String ReorderableSongList$lambda$4(MutableState<String> $dragged$delegate) {
      State $this$getValue$iv = $dragged$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void ReorderableSongList$lambda$5(MutableState<String> $dragged$delegate, String var1) {
      MutableState $this$setValue$iv = $dragged$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final float ReorderableSongList$lambda$7(MutableState<Float> $totalDrag$delegate) {
      State $this$getValue$iv = $totalDrag$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).floatValue();
   }

   private static final void ReorderableSongList$lambda$8(MutableState<Float> $totalDrag$delegate, float var1) {
      MutableState $this$setValue$iv = $totalDrag$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final int ReorderableSongList$lambda$10(MutableState<Integer> $startIndex$delegate) {
      State $this$getValue$iv = $startIndex$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Number)$this$getValue$iv.getValue()).intValue();
   }

   private static final void ReorderableSongList$lambda$11(MutableState<Integer> $startIndex$delegate, int var1) {
      MutableState $this$setValue$iv = $startIndex$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final List<String> ReorderableSongList$lambda$13(MutableState<List<String>> $startOrder$delegate) {
      State $this$getValue$iv = $startOrder$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List<String>)$this$getValue$iv.getValue();
   }

   private static final void ReorderableSongList$lambda$14(MutableState<List<String>> $startOrder$delegate, List<String> var1) {
      MutableState $this$setValue$iv = $startOrder$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final String ReorderableSongList$keyOf(Song song, int index) {
      String var10000 = song.getSetVideoId();
      if (var10000 == null) {
         var10000 = song.getVideoId() + "-" + index;
      }

      return var10000;
   }

   private static final float ReorderableSongList$topOf(SnapshotStateMap<String, Float> heights, List<String> list, int index) {
      float top = 0.0F;
      int slot = 0;

      for (int var5 = RangesKt.coerceAtMost(index, list.size()); slot < var5; slot++) {
         Float var10001 = (Float)heights.get(list.get(slot));
         top += var10001 != null ? var10001 : 0.0F;
      }

      return top;
   }

   private static final Unit ReorderableSongList$lambda$18(List $songs, List $draft, Function1 $onReorder, int $$changed, Composer $composer, int $force) {
      ReorderableSongList($songs, $draft, $onReorder, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit ReorderSongRow$lambda$0$0(Function1 $openContextMenu, Song $song) {
      $openContextMenu.invoke($song);
      return Unit.INSTANCE;
   }

   private static final Unit ReorderSongRow$lambda$2(
      Song $song,
      int $number,
      Function0 $onDragStart,
      Function0 $onDragEnd,
      Function0 $onDragCancel,
      Function1 $onDrag,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      ReorderSongRow($song, $number, $onDragStart, $onDragEnd, $onDragCancel, $onDrag, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopDialogFrame$lambda$0$1$1$0() {
      return Unit.INSTANCE;
   }

   private static final Unit DesktopDialogFrame$lambda$1(Function0 $onDismiss, Function2 $content, int $$changed, Composer $composer, int $force) {
      DesktopDialogFrame($onDismiss, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DialogHeading$lambda$0(String $title, String $subtitle, int $$changed, Composer $composer, int $force) {
      DialogHeading($title, $subtitle, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DialogSectionHeading$lambda$0(String $text, int $$changed, Composer $composer, int $force) {
      DialogSectionHeading($text, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DialogError$lambda$0(String $message, int $$changed, Composer $composer, int $force) {
      DialogError($message, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DialogAction$lambda$1(
      ImageVector $icon, String $label, String $subtitle, boolean $enabled, Function0 $onClick, int $$changed, int $$default, Composer $composer, int $force
   ) {
      DialogAction($icon, $label, $subtitle, $enabled, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -780218149, startOffset = 28260, endOffset = 28376)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DialogButtons$lambda$0$0(
      String $confirmLabel, boolean $confirmEnabled, boolean $busy, RowScope $this$TextButton, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
      ComposerKt.sourceInformation($composer, "C707@28274L92:DesktopPlaylistUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-780218149, $changed, -1, "com.music.bitchord.desktop.DialogButtons.<anonymous>.<anonymous> (DesktopPlaylistUi.kt:707)");
         }

         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $confirmLabel,
            null,
            $confirmEnabled && !$busy ? DesktopAccentKt.getDesktopAccent() : DesktopAppKt.getDesktopSecondary(),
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
            262138
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DialogButtons$lambda$1(
      boolean $busy, String $confirmLabel, boolean $confirmEnabled, Function0 $onConfirm, Function0 $onDismiss, int $$changed, Composer $composer, int $force
   ) {
      DialogButtons($busy, $confirmLabel, $confirmEnabled, $onConfirm, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit PrivacyPill$lambda$1(
      ImageVector $icon, String $label, boolean $selected, Function0 $onClick, int $$changed, Composer $composer, int $force
   ) {
      PrivacyPill($icon, $label, $selected, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}
