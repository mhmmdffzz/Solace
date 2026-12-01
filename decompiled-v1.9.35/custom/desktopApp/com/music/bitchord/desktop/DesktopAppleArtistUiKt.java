package com.music.bitchord.desktop;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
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
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.Arrangement.Vertical;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonKt;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScope;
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
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.SkiaBackedPath_skikoKt;
import androidx.compose.ui.graphics.Brush.Companion;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.music.bitchord.data.model.HomeShelf;
import com.music.bitchord.data.model.ShelfItem;
import com.music.bitchord.data.model.Song;
import com.music.bitchord.ui.components.ContextClick_jvmKt;
import com.music.bitchord.ui.graphics.ColorUtils;
import com.music.bitchord.ui.icons.BitChordIcons;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0090\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010$\n\u0000\u001a\u0017\u0010\u0007\u001a\u00020\u00012\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\u0010\n\u001a'\u0010\u000b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r0\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0003¢\u0006\u0002\u0010\u0011\u001am\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00130\u001bH\u0001¢\u0006\u0002\u0010\u001f\u001aH\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00102\b\b\u0002\u0010#\u001a\u00020\u00192\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\u0011\u0010%\u001a\r\u0012\u0004\u0012\u00020\u00130\u001b¢\u0006\u0002\b&H\u0003¢\u0006\u0002\u0010'\u001a\u001f\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u00102\b\b\u0002\u0010*\u001a\u00020+H\u0001¢\u0006\u0002\u0010,\u001aE\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020\u00102\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\b\b\u0002\u0010*\u001a\u00020+H\u0001¢\u0006\u0002\u00102\u001ak\u00103\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u00102\f\u00104\u001a\b\u0012\u0004\u0012\u000206052\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0013072\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0013072\b\b\u0002\u00108\u001a\u00020\t2\b\b\u0002\u00109\u001a\u00020:2\b\b\u0002\u0010;\u001a\u00020:H\u0001¢\u0006\u0004\b<\u0010=\u001aM\u0010>\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u00102\b\u0010?\u001a\u0004\u0018\u00010\u00102\u0006\u0010@\u001a\u00020:2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00130\u001bH\u0003¢\u0006\u0004\bA\u0010B\u001aa\u0010C\u001a\u00020\u00132\f\u0010D\u001a\b\u0012\u0004\u0012\u00020/052\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0013072\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u0013072\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u00108\u001a\u00020\t2\b\b\u0002\u0010E\u001a\u00020\tH\u0001¢\u0006\u0002\u0010F\u001a#\u0010G\u001a\u00020\u00132\u0006\u0010H\u001a\u00020I2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00130\u001bH\u0001¢\u0006\u0002\u0010J\u001as\u0010K\u001a\u00020\u00132\u0006\u0010L\u001a\u00020M2\u001a\u0010N\u001a\u0016\u0012\u0004\u0012\u00020I\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00130O2\u0016\b\u0002\u0010P\u001a\u0010\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020\u0013\u0018\u0001072\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010R\u001a\u00020\u00192\b\b\u0002\u0010S\u001a\u00020\u00192\b\b\u0002\u0010T\u001a\u00020\u0019H\u0001¢\u0006\u0002\u0010U\u001a\u0015\u0010V\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0010H\u0001¢\u0006\u0002\u0010W\u001a3\u0010X\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010Y\u001a\u0004\u0018\u00010\u00102\b\u0010Z\u001a\u0004\u0018\u00010\u00102\b\u0010[\u001a\u0004\u0018\u00010\u0010H\u0001¢\u0006\u0002\u0010\\\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0005\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003¨\u0006]²\u0006\u0014\u0010^\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rX\u008a\u0084\u0002²\u0006\u0014\u0010_\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rX\u008a\u0084\u0002²\u0006\u0014\u0010`\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rX\u008a\u0084\u0002²\u0006\n\u0010a\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\u0014\u0010b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rX\u008a\u0084\u0002²\u0006\n\u0010c\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010c\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\u0016\u0010d\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100eX\u008a\u0084\u0002²\u0006\f\u0010b\u001a\u0004\u0018\u00010\u000eX\u008a\u0084\u0002²\u0006\n\u0010f\u001a\u00020\u0019X\u008a\u008e\u0002",
   d2 = {
         "DesktopAppleText",
         "Landroidx/compose/ui/graphics/Color;",
         "getDesktopAppleText",
         "()J",
         "J",
         "DesktopAppleSecondary",
         "getDesktopAppleSecondary",
         "appleArtistWash",
         "argb",
         "",
         "(Ljava/lang/Integer;)J",
         "artistHeaderImage",
         "Landroidx/compose/runtime/State;",
         "Lkotlin/Result;",
         "Landroidx/compose/ui/graphics/ImageBitmap;",
         "url",
         "",
         "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;",
         "DesktopAppleArtistHeader",
         "",
         "name",
         "fallbackImageUrl",
         "art",
         "Lcom/music/bitchord/desktop/DesktopAppleArtistArt;",
         "favourite",
         "",
         "onPlay",
         "Lkotlin/Function0;",
         "onShuffle",
         "onToggleFavourite",
         "onInfo",
         "(Ljava/lang/String;Ljava/lang/String;Lcom/music/bitchord/desktop/DesktopAppleArtistArt;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "DesktopAppleArtistButton",
         "size",
         "label",
         "enabled",
         "onClick",
         "content",
         "Landroidx/compose/runtime/Composable;",
         "(ILjava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V",
         "DesktopAppleHeading",
         "title",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "DesktopAppleSongRow",
         "song",
         "Lcom/music/bitchord/data/model/Song;",
         "subtitle",
         "onOpenMenu",
         "(Lcom/music/bitchord/data/model/Song;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V",
         "DesktopAppleSongGrid",
         "lines",
         "",
         "Lcom/music/bitchord/desktop/AppleSongLine;",
         "Lkotlin/Function1;",
         "rowsPerColumn",
         "columnWidth",
         "Landroidx/compose/ui/unit/Dp;",
         "rowHeight",
         "DesktopAppleSongGrid-nbWgWpA",
         "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;IFFLandroidx/compose/runtime/Composer;II)V",
         "AppleSongGridLine",
         "artworkUrl",
         "height",
         "AppleSongGridLine-hGBTI10",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "DesktopAppleTopSongs",
         "songs",
         "maxSongs",
         "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;IILandroidx/compose/runtime/Composer;II)V",
         "DesktopAppleLatestRelease",
         "item",
         "Lcom/music/bitchord/data/model/ShelfItem;",
         "(Lcom/music/bitchord/data/model/ShelfItem;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V",
         "DesktopAppleShelf",
         "shelf",
         "Lcom/music/bitchord/data/model/HomeShelf;",
         "onItemClick",
         "Lkotlin/Function2;",
         "onItemMenu",
         "playingRadioKey",
         "showHeading",
         "portrait",
         "gridded",
         "(Lcom/music/bitchord/data/model/HomeShelf;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ZZZLandroidx/compose/runtime/Composer;II)V",
         "DesktopArtistSignature",
         "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V",
         "DesktopAppleAboutCard",
         "bio",
         "subscribers",
         "listeners",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V",
         "desktopApp",
         "heroResult",
         "logoResult",
         "portraitResult",
         "menu",
         "signature",
         "hovered",
         "offAir",
         "",
         "expanded"
   }
)
@SourceDebugExtension(
   "SMAP\nDesktopAppleArtistUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopAppleArtistUi.kt\ncom/music/bitchord/desktop/DesktopAppleArtistUiKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 12 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 13 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 14 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 15 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 16 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,614:1\n1#2:615\n1128#3,6:616\n1128#3,6:622\n1128#3,6:629\n1128#3,6:671\n1128#3,6:874\n1128#3,6:884\n1128#3,6:1191\n1128#3,6:1207\n1128#3,6:1213\n1128#3,6:1222\n1128#3,6:1232\n1128#3,6:1238\n1128#3,6:1244\n1128#3,6:1250\n1128#3,6:1256\n1128#3,6:1303\n1128#3,6:1406\n1128#3,6:1460\n1128#3,6:1466\n1128#3,6:1472\n1128#3,6:1539\n1128#3,6:1547\n1128#3,6:1553\n1128#3,6:1593\n1128#3,6:1599\n1128#3,6:1642\n1128#3,6:1723\n1128#3,6:1729\n1128#3,6:1735\n1128#3,6:1848\n1128#3,6:1854\n122#4:628\n127#4:635\n122#4:709\n122#4:742\n122#4:743\n122#4:780\n122#4:813\n122#4,6:822\n122#4:832\n122#4:833\n122#4:839\n122#4:872\n122#4:873\n122#4:922\n122#4:955\n122#4:987\n122#4:996\n122#4:1033\n122#4:1070\n122#4:1108\n122#4:1141\n122#4:1142\n122#4:1175\n122#4:1262\n122#4:1264\n122#4:1298\n122#4:1309\n122#4:1342\n122#4:1416\n122#4:1493\n122#4:1501\n122#4:1502\n122#4:1504\n122#4:1505\n122#4:1538\n122#4:1545\n122#4:1546\n122#4:1559\n122#4:1560\n122#4:1609\n122#4:1649\n122#4:1685\n122#4:1687\n122#4:1692\n122#4:1693\n122#4:1722\n122#4:1768\n122#4:1779\n122#4:1847\n70#5:636\n68#5,8:637\n77#5:670\n70#5:781\n67#5,9:782\n77#5:817\n70#5:923\n67#5,9:924\n70#5:956\n68#5,8:957\n77#5:991\n77#5:995\n70#5:1506\n67#5,9:1507\n70#5:1561\n67#5,9:1562\n77#5:1608\n77#5:1752\n81#6,6:645\n88#6,6:660\n96#6:669\n81#6,6:687\n88#6,6:702\n81#6,6:720\n88#6,6:735\n81#6,6:754\n88#6,6:769\n96#6:778\n81#6,6:791\n88#6,6:806\n96#6:816\n96#6:820\n96#6:830\n81#6,6:850\n88#6,6:865\n96#6:882\n81#6,6:900\n88#6,6:915\n81#6,6:933\n88#6,6:948\n81#6,6:965\n88#6,6:980\n96#6:990\n96#6:994\n81#6,6:1007\n88#6,6:1022\n96#6:1031\n96#6:1036\n81#6,6:1048\n88#6,6:1063\n96#6:1073\n81#6,6:1086\n88#6,6:1101\n81#6,6:1119\n88#6,6:1134\n81#6,6:1153\n88#6,6:1168\n96#6:1178\n96#6:1182\n96#6:1186\n81#6,6:1275\n88#6,6:1290\n96#6:1301\n81#6,6:1320\n88#6,6:1335\n81#6,6:1352\n88#6,6:1367\n81#6,6:1384\n88#6,6:1399\n96#6:1414\n81#6,6:1426\n88#6,6:1441\n96#6:1450\n96#6:1454\n96#6:1458\n81#6,6:1516\n88#6,6:1531\n81#6,6:1571\n88#6,6:1586\n96#6:1607\n81#6,6:1620\n88#6,6:1635\n81#6,6:1662\n88#6,6:1677\n96#6:1690\n81#6,6:1700\n88#6,6:1715\n96#6:1743\n96#6:1747\n96#6:1751\n81#6,6:1791\n88#6,6:1806\n81#6,6:1824\n88#6,6:1839\n96#6:1863\n96#6:1868\n391#7,9:651\n400#7,3:666\n391#7,9:693\n400#7:708\n391#7,9:726\n400#7:741\n391#7,9:760\n400#7,3:775\n391#7,9:797\n400#7:812\n401#7,2:814\n401#7,2:818\n401#7,2:828\n391#7,9:856\n400#7:871\n401#7,2:880\n391#7,9:906\n400#7:921\n391#7,9:939\n400#7:954\n391#7,9:971\n400#7:986\n401#7,2:988\n401#7,2:992\n391#7,9:1013\n400#7,3:1028\n401#7,2:1034\n391#7,9:1054\n400#7:1069\n401#7,2:1071\n391#7,9:1092\n400#7:1107\n391#7,9:1125\n400#7:1140\n391#7,9:1159\n400#7:1174\n401#7,2:1176\n401#7,2:1180\n401#7,2:1184\n391#7,9:1281\n400#7:1296\n401#7,2:1299\n391#7,9:1326\n400#7:1341\n391#7,9:1358\n400#7:1373\n391#7,9:1390\n400#7:1405\n401#7,2:1412\n391#7,9:1432\n400#7,3:1447\n401#7,2:1452\n401#7,2:1456\n391#7,9:1522\n400#7:1537\n391#7,9:1577\n400#7:1592\n401#7,2:1605\n391#7,9:1626\n400#7:1641\n391#7,9:1668\n400#7:1683\n401#7,2:1688\n391#7,9:1706\n400#7:1721\n401#7,2:1741\n401#7,2:1745\n401#7,2:1749\n391#7,9:1797\n400#7:1812\n391#7,9:1830\n400#7:1845\n401#7,2:1861\n401#7,2:1866\n87#8:677\n84#8,9:678\n87#8:744\n84#8,9:745\n94#8:779\n94#8:831\n87#8:840\n84#8,9:841\n94#8:883\n87#8:997\n84#8,9:998\n94#8:1032\n87#8:1038\n84#8,9:1039\n94#8:1074\n87#8:1075\n83#8,10:1076\n87#8:1143\n84#8,9:1144\n94#8:1179\n94#8:1187\n87#8:1265\n84#8,9:1266\n94#8:1302\n87#8:1310\n84#8,9:1311\n87#8:1374\n84#8,9:1375\n94#8:1415\n87#8:1417\n85#8,8:1418\n94#8:1451\n94#8:1459\n87#8:1610\n84#8,9:1611\n87#8:1651\n83#8,10:1652\n94#8:1691\n94#8:1748\n87#8:1814\n84#8,9:1815\n94#8:1864\n99#9:710\n96#9,9:711\n106#9:821\n99#9:890\n96#9,9:891\n106#9:1037\n99#9:1109\n96#9,9:1110\n106#9:1183\n99#9:1343\n97#9,8:1344\n106#9:1455\n99#9,6:1694\n106#9:1744\n99#9:1780\n95#9,10:1781\n106#9:1869\n1749#10:834\n1782#10,4:835\n1939#10,3:1188\n1939#10,3:1197\n1939#10,3:1200\n1739#10:1203\n1814#10,3:1204\n1939#10,3:1219\n1739#10:1228\n1814#10,3:1229\n2068#10:1813\n2068#10:1846\n2069#10:1860\n2069#10:1865\n296#10,2:1870\n66#11:1263\n58#11:1297\n58#11:1503\n66#11:1648\n58#11:1650\n66#11:1684\n58#11:1686\n68#11:1769\n52#11,9:1770\n57#12:1478\n61#12:1481\n57#12:1483\n61#12:1486\n57#12:1488\n61#12:1491\n60#13:1479\n70#13:1482\n60#13:1484\n70#13:1487\n60#13:1489\n70#13:1492\n22#14:1480\n22#14:1485\n22#14:1490\n85#15:1494\n85#15:1495\n85#15:1496\n85#15:1497\n85#15:1498\n117#15,2:1499\n85#15:1753\n85#15:1767\n85#15:1872\n85#15:1873\n85#15:1874\n117#15,2:1875\n168#16,13:1754\n*S KotlinDebug\n*F\n+ 1 DesktopAppleArtistUi.kt\ncom/music/bitchord/desktop/DesktopAppleArtistUiKt\n*L\n75#1:616,6\n112#1:622,6\n238#1:629,6\n258#1:671,6\n317#1:874,6\n339#1:884,6\n455#1:1191,6\n480#1:1207,6\n481#1:1213,6\n493#1:1222,6\n506#1:1232,6\n507#1:1238,6\n529#1:1244,6\n539#1:1250,6\n558#1:1256,6\n589#1:1303,6\n596#1:1406,6\n168#1:1460,6\n169#1:1466,6\n171#1:1472,6\n123#1:1539,6\n146#1:1547,6\n147#1:1553,6\n164#1:1593,6\n167#1:1599,6\n181#1:1642,6\n215#1:1723,6\n216#1:1729,6\n226#1:1735,6\n402#1:1848,6\n403#1:1854,6\n238#1:628\n239#1:635\n262#1:709\n266#1:742\n267#1:743\n271#1:780\n272#1:813\n277#1:822,6\n307#1:832\n308#1:833\n312#1:839\n315#1:872\n317#1:873\n346#1:922\n347#1:955\n350#1:987\n354#1:996\n362#1:1033\n387#1:1070\n417#1:1108\n418#1:1141\n419#1:1142\n422#1:1175\n564#1:1262\n566#1:1264\n582#1:1298\n590#1:1309\n592#1:1342\n600#1:1416\n227#1:1493\n115#1:1501\n118#1:1502\n119#1:1504\n120#1:1505\n123#1:1538\n127#1:1545\n128#1:1546\n151#1:1559\n163#1:1560\n176#1:1609\n187#1:1649\n194#1:1685\n202#1:1687\n208#1:1692\n210#1:1693\n215#1:1722\n389#1:1768\n391#1:1779\n401#1:1847\n237#1:636\n237#1:637,8\n237#1:670\n271#1:781\n271#1:782,9\n271#1:817\n346#1:923\n346#1:924,9\n349#1:956\n349#1:957,8\n349#1:991\n346#1:995\n120#1:1506\n120#1:1507,9\n163#1:1561\n163#1:1562,9\n163#1:1608\n120#1:1752\n237#1:645,6\n237#1:660,6\n237#1:669\n260#1:687,6\n260#1:702,6\n261#1:720,6\n261#1:735,6\n267#1:754,6\n267#1:769,6\n267#1:778\n271#1:791,6\n271#1:806,6\n271#1:816\n261#1:820\n260#1:830\n312#1:850,6\n312#1:865,6\n312#1:882\n341#1:900,6\n341#1:915,6\n346#1:933,6\n346#1:948,6\n349#1:965,6\n349#1:980,6\n349#1:990\n346#1:994\n354#1:1007,6\n354#1:1022,6\n354#1:1031\n341#1:1036\n386#1:1048,6\n386#1:1063,6\n386#1:1073\n415#1:1086,6\n415#1:1101,6\n417#1:1119,6\n417#1:1134,6\n419#1:1153,6\n419#1:1168,6\n419#1:1178\n417#1:1182\n415#1:1186\n565#1:1275,6\n565#1:1290,6\n565#1:1301\n590#1:1320,6\n590#1:1335,6\n592#1:1352,6\n592#1:1367,6\n593#1:1384,6\n593#1:1399,6\n593#1:1414\n600#1:1426,6\n600#1:1441,6\n600#1:1450\n592#1:1454\n590#1:1458\n120#1:1516,6\n120#1:1531,6\n163#1:1571,6\n163#1:1586,6\n163#1:1607\n175#1:1620,6\n175#1:1635,6\n192#1:1662,6\n192#1:1677,6\n192#1:1690\n210#1:1700,6\n210#1:1715,6\n210#1:1743\n175#1:1747\n120#1:1751\n392#1:1791,6\n392#1:1806,6\n394#1:1824,6\n394#1:1839,6\n394#1:1863\n392#1:1868\n237#1:651,9\n237#1:666,3\n260#1:693,9\n260#1:708\n261#1:726,9\n261#1:741\n267#1:760,9\n267#1:775,3\n271#1:797,9\n271#1:812\n271#1:814,2\n261#1:818,2\n260#1:828,2\n312#1:856,9\n312#1:871\n312#1:880,2\n341#1:906,9\n341#1:921\n346#1:939,9\n346#1:954\n349#1:971,9\n349#1:986\n349#1:988,2\n346#1:992,2\n354#1:1013,9\n354#1:1028,3\n341#1:1034,2\n386#1:1054,9\n386#1:1069\n386#1:1071,2\n415#1:1092,9\n415#1:1107\n417#1:1125,9\n417#1:1140\n419#1:1159,9\n419#1:1174\n419#1:1176,2\n417#1:1180,2\n415#1:1184,2\n565#1:1281,9\n565#1:1296\n565#1:1299,2\n590#1:1326,9\n590#1:1341\n592#1:1358,9\n592#1:1373\n593#1:1390,9\n593#1:1405\n593#1:1412,2\n600#1:1432,9\n600#1:1447,3\n592#1:1452,2\n590#1:1456,2\n120#1:1522,9\n120#1:1537\n163#1:1577,9\n163#1:1592\n163#1:1605,2\n175#1:1626,9\n175#1:1641\n192#1:1668,9\n192#1:1683\n192#1:1688,2\n210#1:1706,9\n210#1:1721\n210#1:1741,2\n175#1:1745,2\n120#1:1749,2\n392#1:1797,9\n392#1:1812\n394#1:1830,9\n394#1:1845\n394#1:1861,2\n392#1:1866,2\n260#1:677\n260#1:678,9\n267#1:744\n267#1:745,9\n267#1:779\n260#1:831\n312#1:840\n312#1:841,9\n312#1:883\n354#1:997\n354#1:998,9\n354#1:1032\n386#1:1038\n386#1:1039,9\n386#1:1074\n415#1:1075\n415#1:1076,10\n419#1:1143\n419#1:1144,9\n419#1:1179\n415#1:1187\n565#1:1265\n565#1:1266,9\n565#1:1302\n590#1:1310\n590#1:1311,9\n593#1:1374\n593#1:1375,9\n593#1:1415\n600#1:1417\n600#1:1418,8\n600#1:1451\n590#1:1459\n175#1:1610\n175#1:1611,9\n192#1:1651\n192#1:1652,10\n192#1:1691\n175#1:1748\n394#1:1814\n394#1:1815,9\n394#1:1864\n261#1:710\n261#1:711,9\n261#1:821\n341#1:890\n341#1:891,9\n341#1:1037\n417#1:1109\n417#1:1110,9\n417#1:1183\n592#1:1343\n592#1:1344,8\n592#1:1455\n210#1:1694,6\n210#1:1744\n392#1:1780\n392#1:1781,10\n392#1:1869\n311#1:834\n311#1:835,4\n446#1:1188,3\n472#1:1197,3\n473#1:1200,3\n479#1:1203\n479#1:1204,3\n491#1:1219,3\n496#1:1228\n496#1:1229,3\n393#1:1813\n395#1:1846\n395#1:1860\n393#1:1865\n493#1:1870,2\n564#1:1263\n572#1:1297\n119#1:1503\n187#1:1648\n188#1:1650\n194#1:1684\n195#1:1686\n390#1:1769\n390#1:1770,9\n219#1:1478\n219#1:1481\n220#1:1483\n220#1:1486\n221#1:1488\n221#1:1491\n219#1:1479\n219#1:1482\n220#1:1484\n220#1:1487\n221#1:1489\n221#1:1492\n219#1:1480\n220#1:1485\n221#1:1490\n181#1:1494\n106#1:1495\n107#1:1496\n108#1:1497\n112#1:1498\n112#1:1499,2\n259#1:1753\n340#1:1767\n492#1:1872\n558#1:1873\n589#1:1874\n589#1:1875,2\n318#1:1754,13\n*E\n"
)
public final class DesktopAppleArtistUiKt {
   private static final long DesktopAppleText = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
      Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.92F, 0.0F, 0.0F, 0.0F, 14, null
   );
   private static final long DesktopAppleSecondary = ColorKt.Color(4289374893L);

   public static final long getDesktopAppleText() {
      return DesktopAppleText;
   }

   public static final long getDesktopAppleSecondary() {
      return DesktopAppleSecondary;
   }

   public static final long appleArtistWash(@Nullable Integer argb) {
      if (argb == null) {
         return DesktopAppKt.getDesktopSurface();
      }

      float[] var2 = new float[3];
      float[] it = var2;
      int var4/* $VF was: $i$a$-also-DesktopAppleArtistUiKt$appleArtistWash$hsl$1 */ = 0;
      ColorUtils.INSTANCE.colorToHSL(argb, it);
      float[] hsl = var2;
      if (hsl[1] < 0.08F) {
         return DesktopAppKt.getDesktopSurface();
      }

      hsl[1] = RangesKt.coerceIn(hsl[1], 0.3F, 0.65F);
      hsl[2] = RangesKt.coerceIn(hsl[2], 0.08F, 0.18F);
      return ColorKt.Color(ColorUtils.INSTANCE.HSLToColor(hsl));
   }

   @FunctionKeyMeta(key = -1713995103, startOffset = 3227, endOffset = 3858)
   @Composable
   private static final State<Result<ImageBitmap>> artistHeaderImage(final String url, Composer $composer, int $changed) {
      ComposerKt.sourceInformationMarkerStart($composer, -1713995103, "C(artistHeaderImage)N(url)74@3319L539,74@3295L563:DesktopAppleArtistUi.kt#crriy5");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1713995103, $changed, -1, "com.music.bitchord.desktop.artistHeaderImage (DesktopAppleArtistUi.kt:74)");
      }

      Object var10000 = null;
      String var10001 = url;
      ComposerKt.sourceInformationMarkerStart($composer, 2118151164, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
      Composer $this$cache$iv = $composer;
      boolean invalid$iv = ($changed & 14 ^ 6) > 4 && $composer.changed(url) || ($changed & 6) == 4;
      int $i$f$cache = 0;
      Object it$iv = $this$cache$iv.rememberedValue();
      int var9/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var10002;
      if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
         var10002 = it$iv;
      } else {
         String var13 = url;
         Object var12 = null;
         int var10/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$artistHeaderImage$1 */ = 0;
         Function2 var14 = (Function2)(
            new Function2<ProduceStateScope<Result<? extends ImageBitmap>>, Continuation<? super Unit>, Object>(null) {
               Object L$1;
               Object L$2;
               int I$0;
               int I$1;
               int I$2;
               int I$3;
               int label;

               // $VF: Irreducible bytecode was duplicated to produce valid code
               @Override
               public final Object invokeSuspend(Object $result) {
                  ProduceStateScope $this$produceState = (ProduceStateScope)this.L$0;
                  Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var3x;
                  final String var4;
                  int var11;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        $this$produceState.setValue(null);
                        if (url == null) {
                           $this$produceState.setValue(Result.box_impl/* $VF was: box-impl */(Result.constructor_impl/* $VF was: constructor-impl */(null)));
                           return Unit.INSTANCE;
                        }

                        var3x = 2;
                        var4 = url;
                        var11 = 0;
                        break;
                     case 1: {
                        int var14/* $VF was: $i$a$-repeat-DesktopAppleArtistUiKt$artistHeaderImage$1$1$1 */ = this.I$3;
                        int attempt = this.I$2;
                        var11 = this.I$1;
                        var3x = this.I$0;
                        var4 = (String)this.L$1;
                        ResultKt.throwOnFailure($result);
                        ImageBitmap var16 = (ImageBitmap)$result;
                        if (var16 != null) {
                           $this$produceState.setValue(Result.box_impl/* $VF was: box-impl */(Result.constructor_impl/* $VF was: constructor-impl */(var16)));
                           return Unit.INSTANCE;
                        }

                        if (attempt == 0) {
                           this.L$0 = $this$produceState;
                           this.L$1 = var4;
                           this.L$2 = SpillingKt.nullOutSpilledVariable(var16);
                           this.I$0 = var3x;
                           this.I$1 = var11;
                           this.I$2 = attempt;
                           this.I$3 = var14/* $VF was: $i$a$-repeat-DesktopAppleArtistUiKt$artistHeaderImage$1$1$1 */;
                           this.label = 2;
                           if (DelayKt.delay(400L, this) == var9) {
                              return var9;
                           }
                        }

                        var11++;
                        break;
                     }
                     case 2: {
                        int var7/* $VF was: $i$a$-repeat-DesktopAppleArtistUiKt$artistHeaderImage$1$1$1 */ = this.I$3;
                        int attempt = this.I$2;
                        var11 = this.I$1;
                        var3x = this.I$0;
                        ImageBitmap bitmap = (ImageBitmap)this.L$2;
                        var4 = (String)this.L$1;
                        ResultKt.throwOnFailure($result);
                        var11++;
                        break;
                     }
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  for (; var11 < var3x; var11++) {
                     int attempt = var11;
                     int var15/* $VF was: $i$a$-repeat-DesktopAppleArtistUiKt$artistHeaderImage$1$1$1 */ = 0;
                     CoroutineContext var10000x = Dispatchers.getIO();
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
                                 String var10001 = var4;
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
                     this.L$0 = $this$produceState;
                     this.L$1 = var4;
                     this.L$2 = null;
                     this.I$0 = var3x;
                     this.I$1 = var11;
                     this.I$2 = attempt;
                     this.I$3 = var15/* $VF was: $i$a$-repeat-DesktopAppleArtistUiKt$artistHeaderImage$1$1$1 */;
                     this.label = 1;
                     Object var18 = BuildersKt.withContext(var10000x, var10001x, this);
                     if (var18 == var9) {
                        return var9;
                     }

                     ImageBitmap bitmap = (ImageBitmap)var18;
                     if (bitmap != null) {
                        $this$produceState.setValue(Result.box_impl/* $VF was: box-impl */(Result.constructor_impl/* $VF was: constructor-impl */(bitmap)));
                        return Unit.INSTANCE;
                     }

                     if (attempt == 0) {
                        this.L$0 = $this$produceState;
                        this.L$1 = var4;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(bitmap);
                        this.I$0 = var3x;
                        this.I$1 = var11;
                        this.I$2 = attempt;
                        this.I$3 = var15/* $VF was: $i$a$-repeat-DesktopAppleArtistUiKt$artistHeaderImage$1$1$1 */;
                        this.label = 2;
                        if (DelayKt.delay(400L, this) == var9) {
                           return var9;
                        }
                     }
                  }

                  DesktopTrackLog.INSTANCE.log("Apple artist: image could not be fetched or decoded");
                  $this$produceState.setValue(
                     Result.box_impl/* $VF was: box-impl */(
                        Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(new IllegalStateException("Artist image unavailable")))
                     )
                  );
                  return Unit.INSTANCE;
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  Function2 var3 = new <anonymous constructor>($completion);
                  var3.L$0 = value;
                  return (Continuation<Unit>)var3;
               }

               public final Object invoke(ProduceStateScope<Result<ImageBitmap>> p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            }
         );
         var10000 = var12;
         var10001 = var13;
         Object value$iv = var14;
         $this$cache$iv.updateRememberedValue(value$iv);
         var10002 = value$iv;
      }

      Function2 var4 = (Function2)var10002;
      ComposerKt.sourceInformationMarkerEnd($composer);
      State var3 = SnapshotStateKt.produceState(var10000, var10001, var4, $composer, 6 | 112 & $changed << 3);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var3;
   }

   @FunctionKeyMeta(key = 560706404, startOffset = 3881, endOffset = 12208)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopAppleArtistHeader(
      @NotNull String name,
      @Nullable String fallbackImageUrl,
      @Nullable DesktopAppleArtistArt art,
      @Nullable Boolean favourite,
      @NotNull Function0<Unit> onPlay,
      @NotNull Function0<Unit> onShuffle,
      @Nullable Function0<Unit> onToggleFavourite,
      @NotNull Function0<Unit> onInfo,
      @Nullable Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(onPlay, "onPlay");
      Intrinsics.checkNotNullParameter(onShuffle, "onShuffle");
      Intrinsics.checkNotNullParameter(onInfo, "onInfo");
      $composer = $composer.startRestartGroup(560706404);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopAppleArtistHeader)N(name,fallbackImageUrl,art,favourite,onPlay,onShuffle,onToggleFavourite,onInfo)105@4282L51,106@4356L31,107@4414L35,111@4591L34,112@4674L7532,112@4630L7576:DesktopAppleArtistUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(name) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(fallbackImageUrl) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(art) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(favourite) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onPlay) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onShuffle) ? 131072 : 65536;
      }

      if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(onToggleFavourite) ? 1048576 : 524288;
      }

      if (($changed & 12582912) == 0) {
         $dirty |= $composer.changedInstance(onInfo) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(560706404, $dirty, -1, "com.music.bitchord.desktop.DesktopAppleArtistHeader (DesktopAppleArtistUi.kt:102)");
         }

         long background;
         long var36;
         label145: {
            background = appleArtistWash(art != null ? art.getBackground() : null);
            if (art != null) {
               Integer var10000 = art.getKeyColor();
               if (var10000 != null) {
                  int it = var10000.intValue();
                  int var20/* $VF was: $i$a$-let-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$controlColor$1 */ = 0;
                  var36 = ColorKt.Color(it);
                  break label145;
               }
            }

            var36 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
         }

         long controlColor;
         label140: {
            controlColor = var36;
            if (art != null) {
               var37 = art.getHeroUrl();
               if (var37 != null) {
                  break label140;
               }
            }

            var37 = fallbackImageUrl;
         }

         State heroResult$delegate = artistHeaderImage(var37, $composer, 0);
         State logoResult$delegate = artistHeaderImage(art != null ? art.getLogoUrl() : null, $composer, 0);
         State portraitResult$delegate = artistHeaderImage(art != null ? art.getPortraitUrl() : null, $composer, 0);
         Result var38 = DesktopAppleArtistHeader$lambda$1(heroResult$delegate);
         ImageBitmap var39;
         if (var38 != null) {
            Object var31 = var38.unbox_impl/* $VF was: unbox-impl */();
            var39 = (ImageBitmap)(Result.isFailure_impl/* $VF was: isFailure-impl */(var31) ? null : var31);
         } else {
            var39 = null;
         }

         ImageBitmap hero = var39;
         Result var40 = DesktopAppleArtistHeader$lambda$2(logoResult$delegate);
         ImageBitmap var41;
         if (var40 != null) {
            Object menu$delegate = var40.unbox_impl/* $VF was: unbox-impl */();
            var41 = (ImageBitmap)(Result.isFailure_impl/* $VF was: isFailure-impl */(menu$delegate) ? null : menu$delegate);
         } else {
            var41 = null;
         }

         ImageBitmap logo = var41;
         Result var42 = DesktopAppleArtistHeader$lambda$3(portraitResult$delegate);
         ImageBitmap var43;
         if (var42 != null) {
            Object var22 = var42.unbox_impl/* $VF was: unbox-impl */();
            var43 = (ImageBitmap)(Result.isFailure_impl/* $VF was: isFailure-impl */(var22) ? null : var22);
         } else {
            var43 = null;
         }

         ImageBitmap portrait = var43;
         ComposerKt.sourceInformationMarkerStart($composer, 1967964998, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var27/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var44;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var28/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$menu$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            $this$cache$iv.updateRememberedValue(value$iv);
            var44 = value$iv;
         } else {
            var44 = it$iv;
         }

         MutableState var34 = (MutableState)var44;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState menu$delegate = var34;
         BoxWithConstraintsKt.BoxWithConstraints(
            SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null),
            null,
            false,
            ComposableLambdaKt.rememberComposableLambda(2133668026, true, DesktopAppleArtistUiKt::DesktopAppleArtistHeader$lambda$7, $composer, 54),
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

      ScopeUpdateScope var45 = $composer.endRestartGroup();
      if (var45 != null) {
         var45.updateScope(DesktopAppleArtistUiKt::DesktopAppleArtistHeader$lambda$8);
      }
   }

   @FunctionKeyMeta(key = -695277714, startOffset = 12230, endOffset = 12731)
   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   private static final void DesktopAppleArtistButton(
      int size,
      String label,
      boolean enabled,
      Function0<Unit> onClick,
      Function2<? super Composer, ? super Integer, Unit> content,
      Composer $composer,
      int $changed,
      int var7
   ) {
      $composer = $composer.startRestartGroup(-695277714);
      ComposerKt.sourceInformation(
         $composer, "C(DesktopAppleArtistButton)N(size,label,enabled,onClick,content)237@12416L30,239@12597L18,236@12370L359:DesktopAppleArtistUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(size) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(label) ? 32 : 16;
      }

      if ((var7 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(enabled) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(content) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         if ((var7 & 4) != 0) {
            enabled = true;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-695277714, $dirty, -1, "com.music.bitchord.desktop.DesktopAppleArtistButton (DesktopAppleArtistUi.kt:235)");
         }

         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = size;
         int $i$f$getDp = 0;
         var10000 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         boolean var10001 = false;
         ComposerKt.sourceInformationMarkerStart($composer, 1853021004, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
         Composer var44 = $composer;
         boolean invalid$iv = ($dirty & 112) == 32;
         int $i$f$cache = 0;
         Object it$iv = var44.rememberedValue();
         int var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            boolean var38 = false;
            Modifier var37 = var10000;
            int var15/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleArtistButton$1 */ = 0;
            Function1 var39 = DesktopAppleArtistUiKt::DesktopAppleArtistButton$lambda$0$0;
            var10000 = var37;
            var10001 = var38;
            Object value$iv = var39;
            var44.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function1 var41 = (Function1)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         var10000 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            ClipKt.clip(SemanticsModifierKt.semantics$default(var10000, var10001, var41, 1, null), RoundedCornerShapeKt.getCircleShape()),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.15F, 0.0F, 0.0F, 0.0F, 14, null
            ),
            null,
            2,
            null
         );
         double $this$dp$ivx = 0.67;
         invalid$iv = (boolean)0;
         Modifier var43 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            DesktopHoverKt.desktopHoverWash(
               BorderKt.border_xT4_qwU/* $VF was: border-xT4_qwU */(
                  var10000,
                  Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$ivx),
                  Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.26F, 0.0F, 0.0F, 0.0F, 14, null
                  ),
                  RoundedCornerShapeKt.getCircleShape()
               ),
               $composer,
               0
            ),
            enabled,
            null,
            null,
            null,
            onClick,
            14,
            null
         );
         Alignment var45 = Alignment.Companion.getCenter();
         Composer var48 = $composer;
         it$iv = 48;
         var14/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var48, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(var45, propagateMinConstraints$iv);
         Modifier var52 = var43;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var48;
         int $changed$iv$iv = 112 & it$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv$iv, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh"
         );
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv$iv, 0));
         CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer$iv$iv, var52);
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var32/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$DesktopAppleArtistButton_u24lambda_u241 = BoxScopeInstance.INSTANCE;
         int var36/* $VF was: $i$a$-Box-DesktopAppleArtistUiKt$DesktopAppleArtistButton$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1440647758, "C241@12718L9:DesktopAppleArtistUi.kt#crriy5");
         content.invoke($composerx, 14 & $dirty >> 12);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var48);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var55 = $composer.endRestartGroup();
      if (var55 != null) {
         var55.updateScope(DesktopAppleArtistUiKt::DesktopAppleArtistButton$lambda$2);
      }
   }

   @FunctionKeyMeta(key = 876115334, startOffset = 12754, endOffset = 12927)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopAppleHeading(@NotNull String title, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var4) {
      Intrinsics.checkNotNullParameter(title, "title");
      $composer = $composer.startRestartGroup(876115334);
      ComposerKt.sourceInformation($composer, "C(DesktopAppleHeading)N(title,modifier)246@12830L95:DesktopAppleArtistUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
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
            ComposerKt.traceEventStart(876115334, $dirty, -1, "com.music.bitchord.desktop.DesktopAppleHeading (DesktopAppleArtistUi.kt:245)");
         }

         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            title,
            modifier,
            DesktopAppleText,
            null,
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
            1597824 | 14 & $dirty | 112 & $dirty,
            0,
            262056
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(DesktopAppleArtistUiKt::DesktopAppleHeading$lambda$0);
      }
   }

   @FunctionKeyMeta(key = 626553492, startOffset = 12950, endOffset = 14374)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopAppleSongRow(
      @NotNull Song song,
      @Nullable String subtitle,
      @NotNull Function0<Unit> onClick,
      @NotNull Function0<Unit> onOpenMenu,
      @Nullable Modifier modifier,
      @Nullable Composer $composer,
      int $changed,
      int var7
   ) {
      Intrinsics.checkNotNullParameter(song, "song");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      Intrinsics.checkNotNullParameter(onOpenMenu, "onOpenMenu");
      $composer = $composer.startRestartGroup(626553492);
      ComposerKt.sourceInformation(
         $composer, "C(DesktopAppleSongRow)N(song,subtitle,onClick,onOpenMenu,modifier)257@13141L39,258@13212L25,259@13242L1130:DesktopAppleArtistUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(song) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= (var7 & 2) == 0 && $composer.changed(subtitle) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onOpenMenu) ? 2048 : 1024;
      }

      if ((var7 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(modifier) ? 16384 : 8192;
      }

      if ($composer.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
         $composer.startDefaults();
         if (($changed & 1) != 0 && !$composer.getDefaultsInvalid()) {
            $composer.skipToGroupEnd();
            if ((var7 & 2) != 0) {
               $dirty &= -113;
            }
         } else {
            if ((var7 & 2) != 0) {
               subtitle = song.getArtist();
               $dirty &= -113;
            }

            if ((var7 & 16) != 0) {
               modifier = Modifier.Companion;
            }
         }

         $composer.endDefaults();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(626553492, $dirty, -1, "com.music.bitchord.desktop.DesktopAppleSongRow (DesktopAppleArtistUi.kt:256)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, 822490523, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
         Composer modifier$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = modifier$iv.rememberedValue();
         int var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var16/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleSongRow$interaction$1 */ = 0;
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
         Modifier var111 = modifier;
         it$iv = $composer;
         var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 14 & $dirty >> 12;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            (Composer)it$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv,
            horizontalAlignment$iv,
            (Composer)it$iv,
            14 & var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ >> 3 | 112 & var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ >> 3
         );
         Modifier modifier$iv$iv = var111;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = (Composer)it$iv;
         int $changed$iv$iv = 112 & var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ << 3;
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
         int var31/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var34/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ >> 6;
         Composer $composerx = $composer$iv;
         ColumnScope $this$DesktopAppleSongRow_u24lambda_u242 = ColumnScopeInstance.INSTANCE;
         int var38/* $VF was: $i$a$-Column-DesktopAppleArtistUiKt$DesktopAppleSongRow$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -737302192, "C261@13347L18,260@13269L978,276@14256L110:DesktopAppleArtistUi.kt#crriy5");
         Modifier var162 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$iv = 59;
         int $i$f$getDp = 0;
         Modifier var118 = ContextClick_jvmKt.contextClick(
            ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
               DesktopHoverKt.desktopHoverFill_uFdPcIQ/* $VF was: desktopHoverFill-uFdPcIQ */(
                  HoverableKt.hoverable$default(
                     SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var162, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)),
                     interaction,
                     false,
                     2,
                     null
                  ),
                  0.0F,
                  0.0F,
                  $composerx,
                  6,
                  3
               ),
               false,
               null,
               null,
               null,
               onClick,
               15,
               null
            ),
            onOpenMenu
         );
         androidx.compose.ui.Alignment.Vertical $i$f$getDpx = Alignment.Companion.getCenterVertically();
         Composer $composer$ivx = $composerx;
         short $changed$ivx = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, $i$f$getDpx, $composer$ivx, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3
         );
         Modifier modifier$iv$ivx = var118;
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
         int var62/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerxx = $composer$ivxx;
         RowScope $this$DesktopAppleSongRow_u24lambda_u242_u240 = RowScopeInstance.INSTANCE;
         int var66/* $VF was: $i$a$-Row-DesktopAppleArtistUiKt$DesktopAppleSongRow$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 2053412266, "C265@13522L96,266@13631L331,270@13975L262:DesktopAppleArtistUi.kt#crriy5");
         String var163 = song.getThumbnailUrl();
         Modifier var10001 = Modifier.Companion;
         int $this$dp$ivx = 40;
         int $i$f$getDpxx = 0;
         var10001 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         $this$dp$ivx = 4;
         $i$f$getDpxx = 0;
         DesktopArtworkKt.DesktopArtwork(
            var163,
            ClipKt.clip(
               var10001,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
               )
            ),
            null,
            null,
            160,
            $composerxx,
            24576,
            12
         );
         var162 = RowScope.weight$default($this$DesktopAppleSongRow_u24lambda_u242_u240, Modifier.Companion, 1.0F, false, 2, null);
         $this$dp$ivx = 16;
         $i$f$getDpxx = 0;
         float var170 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
         $this$dp$ivx = 8;
         $i$f$getDpxx = 0;
         Modifier var126 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var162, var170, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 10, null
         );
         Composer $composer$ivxxx = $composerxx;
         int $changed$ivxxx = 0;
         int $i$f$Columnx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$ivx, $composer$ivxxx, 14 & $changed$ivxxx >> 3 | 112 & $changed$ivxxx >> 3
         );
         Modifier modifier$iv$ivxx = var126;
         MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
         Composer $composer$iv$ivxx = $composer$ivxxx;
         int $changed$iv$ivxx = 112 & $changed$ivxxx << 3;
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
         int var87/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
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
         int var90/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxxx = 6 | 112 & $changed$ivxxx >> 6;
         Composer $composerxxx = $composer$ivxxxx;
         ColumnScope $this$DesktopAppleSongRow_u24lambda_u242_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var94/* $VF was: $i$a$-Column-DesktopAppleArtistUiKt$DesktopAppleSongRow$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, 2022297971, "C267@13712L108,268@13837L111:DesktopAppleArtistUi.kt#crriy5");
         String $this$dp$ivxx = song.getTitle();
         long var96 = DesktopAppleText;
         long var98 = TextUnitKt.getSp(13);
         int var100 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            $this$dp$ivxx, null, var96, null, var98, null, null, null, 0L, null, null, 0L, var100, false, 1, 0, null, null, $composerxxx, 24960, 24960, 241642
         );
         long var101 = DesktopAppleSecondary;
         long var103 = TextUnitKt.getSp(12);
         int var105 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            subtitle,
            null,
            var101,
            null,
            var103,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            var105,
            false,
            1,
            0,
            null,
            null,
            $composerxxx,
            24960 | 14 & $dirty >> 3,
            24960,
            241642
         );
         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         var162 = Modifier.Companion;
         $this$dp$ivx = 30;
         $i$f$getDpxx = 0;
         Modifier var128 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var162, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         $composer$ivxxx = $composerxx;
         $changed$ivxxx = 6;
         $i$f$Columnx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         measurePolicy$ivxx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         modifier$iv$ivxx = var128;
         measurePolicy$iv$ivxx = measurePolicy$ivxx;
         $composer$iv$ivxx = $composer$ivxxx;
         $changed$iv$ivxx = 112 & $changed$ivxxx << 3;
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
         var87/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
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
         $composer$ivxxxx = $composer$iv$iv$ivxx;
         var90/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         $changedxxx = 6 | 112 & $changed$ivxxx >> 6;
         $composerxxx = $composer$ivxxxx;
         BoxScope $this$DesktopAppleSongRow_u24lambda_u242_u240_u241 = BoxScopeInstance.INSTANCE;
         var94/* $VF was: $i$a$-Column-DesktopAppleArtistUiKt$DesktopAppleSongRow$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, 778445827, "C:DesktopAppleArtistUi.kt#crriy5");
         if (DesktopAppleSongRow$lambda$1(hovered$delegatex)) {
            $composerxxx.startReplaceGroup(440753555);
            ComposerKt.sourceInformation($composerxxx, "271@14032L191");
            int $this$dp$ivxxx = 30;
            int $i$f$getDpxxx = 0;
            DesktopAppKt.DesktopToolbarButton_942rkJo/* $VF was: DesktopToolbarButton-942rkJo */(
               onOpenMenu,
               false,
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx),
               ComposableSingletons$DesktopAppleArtistUiKt.INSTANCE.getLambda$_1811715088$desktopApp/* $VF was: getLambda$-1811715088$desktopApp */(),
               $composerxxx,
               3456 | 14 & $dirty >> 9,
               2
            );
            $composerxxx.endReplaceGroup();
         } else {
            $composerxxx.startReplaceGroup(778641870);
            $composerxxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         var162 = Modifier.Companion;
         $this$dp$iv = 56;
         $i$f$getDp = 0;
         var162 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var162, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 0.0F, 0.0F, 14, null
         );
         double $this$dp$ivxxx = 0.5;
         int $i$f$getDpxxx = 0;
         DividerKt.HorizontalDivider_9IZ8Weo/* $VF was: HorizontalDivider-9IZ8Weo */(
            var162,
            Dp.constructor_impl/* $VF was: constructor-impl */((float)$this$dp$ivxxx),
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.1F, 0.0F, 0.0F, 0.0F, 14, null
            ),
            $composerx,
            438,
            0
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

      ScopeUpdateScope var168 = $composer.endRestartGroup();
      if (var168 != null) {
         var168.updateScope(DesktopAppleArtistUiKt::DesktopAppleSongRow$lambda$3);
      }
   }

   @FunctionKeyMeta(key = -2078481455, startOffset = 15158, endOffset = 16186)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopAppleSongGrid_nbWgWpA/* $VF was: DesktopAppleSongGrid-nbWgWpA */(
      @NotNull String title,
      @NotNull List<AppleSongLine> lines,
      @NotNull Function1<? super Integer, Unit> onPlay,
      @NotNull Function1<? super Integer, Unit> onOpenMenu,
      int rowsPerColumn,
      float columnWidth,
      float rowHeight,
      @Nullable Composer $composer,
      int $changed,
      int var9
   ) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(lines, "lines");
      Intrinsics.checkNotNullParameter(onPlay, "onPlay");
      Intrinsics.checkNotNullParameter(onOpenMenu, "onOpenMenu");
      $composer = $composer.startRestartGroup(-2078481455);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopAppleSongGrid)N(title,lines,onPlay,onOpenMenu,rowsPerColumn,columnWidth:c#ui.unit.Dp,rowHeight:c#ui.unit.Dp)311@15509L675:DesktopAppleArtistUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(lines) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onPlay) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onOpenMenu) ? 2048 : 1024;
      }

      if ((var9 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(rowsPerColumn) ? 16384 : 8192;
      }

      if ((var9 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(columnWidth) ? 131072 : 65536;
      }

      if ((var9 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(rowHeight) ? 1048576 : 524288;
      }

      if ($composer.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
         if ((var9 & 16) != 0) {
            rowsPerColumn = 3;
         }

         if ((var9 & 32) != 0) {
            int $this$dp$iv = 298;
            int $i$f$getDp = 0;
            columnWidth = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         if ((var9 & 64) != 0) {
            int $this$dp$iv = 55;
            int $i$f$getDp = 0;
            rowHeight = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2078481455, $dirty, -1, "com.music.bitchord.desktop.DesktopAppleSongGrid (DesktopAppleArtistUi.kt:308)");
         }

         if (lines.isEmpty()) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var78 = $composer.endRestartGroup();
            if (var78 != null) {
               var78.updateScope(DesktopAppleArtistUiKt::DesktopAppleSongGrid_nbWgWpA$lambda$0);
            }

            return;
         }

         Iterable $this$mapIndexed$iv = lines;
         int $i$f$mapIndexed = 0;
         Iterable horizontalAlignment$iv = $this$mapIndexed$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
         int $i$f$mapIndexedTo = 0;
         int index$iv$iv = 0;

         for (Object item$iv$iv : horizontalAlignment$iv) {
            int measurePolicy$iv$iv = index$iv$iv++;
            if (measurePolicy$iv$iv < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            AppleSongLine $composer$iv$iv = (AppleSongLine)item$iv$iv;
            int $changed$iv$iv = measurePolicy$iv$iv;
            Collection var51 = destination$iv$iv;
            int var23/* $VF was: $i$a$-mapIndexed-DesktopAppleArtistUiKt$DesktopAppleSongGrid$columns$1 */ = 0;
            var51.add(TuplesKt.to($changed$iv$iv, $composer$iv$iv));
         }

         List columns = CollectionsKt.chunked((Iterable & List)destination$iv$iv, rowsPerColumn);
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 25;
         $i$f$mapIndexed = 0;
         float var10002 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         int $this$dp$ivx = 5;
         $i$f$mapIndexed = 0;
         Modifier var59 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, 0.0F, var10002, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 5, null
         );
         Composer var64 = $composer;
         $i$f$mapIndexedTo = 6;
         index$iv$iv = 0;
         ComposerKt.sourceInformationMarkerStart(
            var64, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$ivx, var64, 14 & $i$f$mapIndexedTo >> 3 | 112 & $i$f$mapIndexedTo >> 3
         );
         Modifier var68 = var59;
         MeasurePolicy var69 = measurePolicy$iv;
         Composer var70 = var64;
         int var71 = 112 & $i$f$mapIndexedTo << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(var70, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var70, 0));
         CompositionLocalMap localMap$iv$iv = var70.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(var70, var68);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = var70;
         int $changed$iv$iv$iv = 6 | 896 & var71 << 6;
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
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var69, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var35/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $i$f$mapIndexedTo >> 6;
         Composer $composerx = $composer$iv;
         ColumnScope $this$DesktopAppleSongGrid_nbWgWpA_u24lambda_u242 = ColumnScopeInstance.INSTANCE;
         int var39/* $VF was: $i$a$-Column-DesktopAppleArtistUiKt$DesktopAppleSongGrid$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 738987262, "C312@15572L129,316@15776L402,316@15710L468:DesktopAppleArtistUi.kt#crriy5");
         Modifier var80 = Modifier.Companion;
         var10002 = DesktopAppKt.getDesktopPageGutter();
         int $this$dp$ivxx = 12;
         int $i$f$getDp = 0;
         DesktopAppleHeading(
            title,
            PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(var80, var10002, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx)),
            $composerx,
            48 | 14 & $dirty,
            0
         );
         float var77 = DesktopAppKt.getDesktopPageGutter();
         $this$dp$ivxx = 20;
         $i$f$getDp = 0;
         float var81 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
         ComposerKt.sourceInformationMarkerStart($composerx, -1777270695, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
         Composer var76 = $composerx;
         boolean invalid$iv = $composer.changedInstance(columns)
            | ($dirty & 458752) == 131072
            | ($dirty & 3670016) == 1048576
            | ($dirty & 896) == 256
            | ($dirty & 7168) == 2048;
         int $i$f$cache = 0;
         Object it$iv = var76.rememberedValue();
         int var45/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var83;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var83 = it$iv;
         } else {
            float var46 = var81;
            float var47 = var77;
            int var48/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleSongGrid$2$1 */ = 0;
            Function1 var49 = DesktopAppleArtistUiKt::DesktopAppleSongGrid_nbWgWpA$lambda$2$0$0;
            var77 = var47;
            var81 = var46;
            Object value$iv = var49;
            var76.updateRememberedValue(value$iv);
            var83 = value$iv;
         }

         Function1 var74 = (Function1)var83;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         DesktopAppKt.DesktopScrollableRow_if577FI/* $VF was: DesktopScrollableRow-if577FI */(var77, var81, var74, $composerx, 54, 0);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var70);
         ComposerKt.sourceInformationMarkerEnd(var64);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var79 = $composer.endRestartGroup();
      if (var79 != null) {
         var79.updateScope(DesktopAppleArtistUiKt::DesktopAppleSongGrid_nbWgWpA$lambda$3);
      }
   }

   @FunctionKeyMeta(key = 1324358484, startOffset = 16208, endOffset = 17704)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final void AppleSongGridLine_hGBTI10/* $VF was: AppleSongGridLine-hGBTI10 */(
      String title, String subtitle, String artworkUrl, float height, Function0<Unit> onClick, Function0<Unit> onOpenMenu, Composer $composer, int $changed
   ) {
      $composer = $composer.startRestartGroup(1324358484);
      ComposerKt.sourceInformation(
         $composer,
         "C(AppleSongGridLine)N(title,subtitle,artworkUrl,height:c#ui.unit.Dp,onClick,onOpenMenu)338@16392L39,339@16463L25,341@16568L18,340@16493L1209:DesktopAppleArtistUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(title) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(subtitle) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(artworkUrl) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(height) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onOpenMenu) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1324358484, $dirty, -1, "com.music.bitchord.desktop.AppleSongGridLine (DesktopAppleArtistUi.kt:337)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, 1398189435, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
         Composer modifier$iv = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = modifier$iv.rememberedValue();
         int var15/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var16/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$AppleSongGridLine$interaction$1 */ = 0;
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
         Modifier var109 = ContextClick_jvmKt.contextClick(
            ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
               DesktopHoverKt.desktopHoverFill_uFdPcIQ/* $VF was: desktopHoverFill-uFdPcIQ */(
                  HoverableKt.hoverable$default(
                     SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), height),
                     interaction,
                     false,
                     2,
                     null
                  ),
                  0.0F,
                  0.0F,
                  $composer,
                  0,
                  3
               ),
               false,
               null,
               null,
               null,
               onClick,
               15,
               null
            ),
            onOpenMenu
         );
         androidx.compose.ui.Alignment.Vertical var111 = Alignment.Companion.getCenterVertically();
         it$iv = $composer;
         short var113 = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            (Composer)it$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var111, (Composer)it$iv, 14 & var113 >> 3 | 112 & var113 >> 3);
         Modifier modifier$iv$iv = var109;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = (Composer)it$iv;
         int $changed$iv$iv = 112 & var113 << 3;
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
         int var31/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var34/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & var113 >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$AppleSongGridLine_hGBTI10_u24lambda_u242 = RowScopeInstance.INSTANCE;
         int var38/* $VF was: $i$a$-Row-DesktopAppleArtistUiKt$AppleSongGridLine$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -457780566, "C345@16727L442,353@17178L314,357@17501L195:DesktopAppleArtistUi.kt#crriy5");
         Modifier var162 = Modifier.Companion;
         int $this$dp$iv = 40;
         int $i$f$getDp = 0;
         Modifier var116 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var162, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         Composer $composer$ivx = $composerx;
         int $changed$ivx = 6;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         Modifier modifier$iv$ivx = var116;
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
         int var62/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivx >> 6;
         Composer $composerxx = $composer$ivxx;
         BoxScope $this$AppleSongGridLine_hGBTI10_u24lambda_u242_u240 = BoxScopeInstance.INSTANCE;
         int var66/* $VF was: $i$a$-Box-DesktopAppleArtistUiKt$AppleSongGridLine$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -681964079, "C346@16767L89:DesktopAppleArtistUi.kt#crriy5");
         Modifier var10001 = Modifier.Companion;
         int $this$dp$ivx = 40;
         int $i$f$getDpx = 0;
         var10001 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         $this$dp$ivx = 4;
         $i$f$getDpx = 0;
         DesktopArtworkKt.DesktopArtwork(
            artworkUrl,
            ClipKt.clip(
               var10001,
               RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                  Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
               )
            ),
            null,
            null,
            160,
            $composerxx,
            24576 | 14 & $dirty >> 6,
            12
         );
         if (AppleSongGridLine_hGBTI10$lambda$1(hovered$delegatex)) {
            $composerxx.startReplaceGroup(-681853565);
            ComposerKt.sourceInformation($composerxx, "348@16900L245");
            Modifier var155 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               $this$AppleSongGridLine_hGBTI10_u24lambda_u242_u240.matchParentSize(Modifier.Companion),
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.35F, 0.0F, 0.0F, 0.0F, 14, null
               ),
               null,
               2,
               null
            );
            Alignment var157 = Alignment.Companion.getCenter();
            Composer $composer$ivxxx = $composerxx;
            int $changed$ivxxx = 48;
            int $i$f$Boxx = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxxx, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            boolean propagateMinConstraints$ivx = false;
            MeasurePolicy measurePolicy$ivxx = BoxKt.maybeCachedBoxMeasurePolicy(var157, propagateMinConstraints$ivx);
            Modifier modifier$iv$ivxx = var155;
            MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
            Composer $composer$iv$ivxx = $composer$ivxxx;
            int $changed$iv$ivxx = 112 & $changed$ivxxx << 3;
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
            int var87/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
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
            int $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
            Composer $composer$ivxxxx = $composer$iv$iv$ivxx;
            int var90/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changedxxx = 6 | 112 & $changed$ivxxx >> 6;
            Composer $composerxxx = $composer$ivxxxx;
            BoxScope $this$AppleSongGridLine_hGBTI10_u24lambda_u242_u240_u240 = BoxScopeInstance.INSTANCE;
            int var94/* $VF was: $i$a$-Box-DesktopAppleArtistUiKt$AppleSongGridLine$1$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxxx, 1566088158, "C349@17035L92:DesktopAppleArtistUi.kt#crriy5");
            ImageVector var95 = BitChordIcons.INSTANCE.getTransportPlay();
            long var96 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
            var162 = Modifier.Companion;
            int $this$dp$ivxx = 16;
            int $i$f$getDpxx = 0;
            Modifier var100 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var162, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
            IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var95, null, var100, var96, $composerxxx, 3504, 0);
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
            $composer$iv$iv$ivxx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(-681587368);
            $composerxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         var162 = RowScope.weight$default($this$AppleSongGridLine_hGBTI10_u24lambda_u242, Modifier.Companion, 1.0F, false, 2, null);
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         float var168 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $this$dp$iv = 8;
         $i$f$getDp = 0;
         Modifier var119 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var162, var168, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 10, null
         );
         $composer$ivx = $composerx;
         $changed$ivx = 0;
         $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$iv, horizontalAlignment$iv, $composer$ivx, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3
         );
         modifier$iv$ivx = var119;
         measurePolicy$iv$ivx = measurePolicy$ivx;
         $composer$iv$ivx = $composer$ivx;
         $changed$iv$ivx = 112 & $changed$ivx << 3;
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
         var59/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         $changed$ivxx = 14 & $changed$iv$iv$ivx >> 6;
         $composer$ivxx = $composer$iv$iv$ivx;
         var62/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         $changedxx = 6 | 112 & $changed$ivx >> 6;
         $composerxx = $composer$ivxx;
         ColumnScope $this$AppleSongGridLine_hGBTI10_u24lambda_u242_u241 = ColumnScopeInstance.INSTANCE;
         var66/* $VF was: $i$a$-Box-DesktopAppleArtistUiKt$AppleSongGridLine$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1613617734, "C354@17255L103,355@17371L111:DesktopAppleArtistUi.kt#crriy5");
         long var101 = DesktopAppleText;
         long var103 = TextUnitKt.getSp(13);
         int var158 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            title,
            null,
            var101,
            null,
            var103,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            var158,
            false,
            1,
            0,
            null,
            null,
            $composerxx,
            24960 | 14 & $dirty,
            24960,
            241642
         );
         var101 = DesktopAppleSecondary;
         var103 = TextUnitKt.getSp(12);
         var158 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            subtitle,
            null,
            var101,
            null,
            var103,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            var158,
            false,
            1,
            0,
            null,
            null,
            $composerxx,
            24960 | 14 & $dirty >> 3,
            24960,
            241642
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         ImageVector var120 = BitChordIcons.INSTANCE.getEllipsis();
         long var105 = DesktopAppleSecondary;
         var162 = Modifier.Companion;
         $changed$ivx = 18;
         $i$f$Box = 0;
         Modifier var126 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var162, Dp.constructor_impl/* $VF was: constructor-impl */($changed$ivx)),
            false,
            null,
            null,
            null,
            onOpenMenu,
            15,
            null
         );
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var120, "Song menu", var126, var105, $composerx, 3120, 0);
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

      ScopeUpdateScope var166 = $composer.endRestartGroup();
      if (var166 != null) {
         var166.updateScope(DesktopAppleArtistUiKt::AppleSongGridLine_hGBTI10$lambda$3);
      }
   }

   @FunctionKeyMeta(key = -807072184, startOffset = 18093, endOffset = 19519)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopAppleTopSongs(
      @NotNull List<Song> songs,
      @NotNull Function1<? super Integer, Unit> onPlay,
      @NotNull Function1<? super Song, Unit> onOpenMenu,
      @Nullable Modifier modifier,
      int rowsPerColumn,
      int maxSongs,
      @Nullable Composer $composer,
      int $changed,
      int var8
   ) {
      Intrinsics.checkNotNullParameter(songs, "songs");
      Intrinsics.checkNotNullParameter(onPlay, "onPlay");
      Intrinsics.checkNotNullParameter(onOpenMenu, "onOpenMenu");
      $composer = $composer.startRestartGroup(-807072184);
      ComposerKt.sourceInformation(
         $composer, "C(DesktopAppleTopSongs)N(songs,onPlay,onOpenMenu,modifier,rowsPerColumn,maxSongs)385@18419L1098:DesktopAppleArtistUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(songs) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onPlay) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onOpenMenu) ? 256 : 128;
      }

      if ((var8 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(modifier) ? 2048 : 1024;
      }

      if ((var8 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(rowsPerColumn) ? 16384 : 8192;
      }

      if ((var8 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(maxSongs) ? 131072 : 65536;
      }

      if ($composer.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
         if ((var8 & 8) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var8 & 16) != 0) {
            rowsPerColumn = 3;
         }

         if ((var8 & 32) != 0) {
            maxSongs = 9;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-807072184, $dirty, -1, "com.music.bitchord.desktop.DesktopAppleTopSongs (DesktopAppleArtistUi.kt:381)");
         }

         if (songs.isEmpty()) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var10000 = $composer.endRestartGroup();
            if (var10000 != null) {
               var10000.updateScope(DesktopAppleArtistUiKt::DesktopAppleTopSongs$lambda$0);
            }

            return;
         }

         List shown = CollectionsKt.take(songs, maxSongs);
         List columns = CollectionsKt.chunked(CollectionsKt.getIndices(shown), rowsPerColumn);
         Modifier modifier$iv = modifier;
         Composer $composer$iv = $composer;
         int $changed$iv = 14 & $dirty >> 9;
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
         int var32/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var35/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         ColumnScope $this$DesktopAppleTopSongs_u24lambda_u241 = ColumnScopeInstance.INSTANCE;
         int var39/* $VF was: $i$a$-Column-DesktopAppleArtistUiKt$DesktopAppleTopSongs$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -23989572, "C386@18446L66,387@18540L971,387@18521L990:DesktopAppleArtistUi.kt#crriy5");
         Modifier var10001 = Modifier.Companion;
         int $this$dp$iv = 15;
         int $i$f$getDp = 0;
         DesktopAppleHeading(
            "Top Songs",
            PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var10001, 0.0F, 0.0F, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 7, null
            ),
            $composerx,
            54,
            0
         );
         BoxWithConstraintsKt.BoxWithConstraints(
            null,
            null,
            false,
            ComposableLambdaKt.rememberComposableLambda(1212680468, true, DesktopAppleArtistUiKt::DesktopAppleTopSongs$lambda$1$0, $composerx, 54),
            $composerx,
            3072,
            7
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

      ScopeUpdateScope var43 = $composer.endRestartGroup();
      if (var43 != null) {
         var43.updateScope(DesktopAppleArtistUiKt::DesktopAppleTopSongs$lambda$2);
      }
   }

   @FunctionKeyMeta(key = 880078385, startOffset = 19542, endOffset = 20505)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopAppleLatestRelease(@NotNull ShelfItem item, @NotNull Function0<Unit> onClick, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(item, "item");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(880078385);
      ComposerKt.sourceInformation($composer, "C(DesktopAppleLatestRelease)N(item,onClick)414@19616L887:DesktopAppleArtistUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(item) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(880078385, $dirty, -1, "com.music.bitchord.desktop.DesktopAppleLatestRelease (DesktopAppleArtistUi.kt:413)");
         }

         Composer $composer$iv = $composer;
         byte $changed$iv = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Modifier modifier$iv = Modifier.Companion;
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
         ColumnScope $this$DesktopAppleLatestRelease_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
         int var32/* $VF was: $i$a$-Column-DesktopAppleArtistUiKt$DesktopAppleLatestRelease$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 282887176, "C415@19633L37,416@19713L36,416@19679L818:DesktopAppleArtistUi.kt#crriy5");
         DesktopAppleHeading("Latest Release", null, $composerx, 6, 2);
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 15;
         int $i$f$getDp = 0;
         Modifier var99 = DesktopHoverKt.desktopQuietClick(
            PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv), 0.0F, 0.0F, 13, null
            ),
            false,
            onClick,
            $composerx,
            6 | 896 & $dirty << 3,
            1
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         Composer $composer$ivxx = $composerx;
         int $changed$ivxx = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(
            horizontalArrangement$iv, verticalAlignment$iv, $composer$ivxx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
         );
         Modifier modifier$iv$ivx = var99;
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
         int var53/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, measurePolicy$iv$ivx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxxx = $composer$iv$iv$ivx;
         int var56/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxxx;
         RowScope $this$DesktopAppleLatestRelease_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
         int var60/* $VF was: $i$a$-Row-DesktopAppleArtistUiKt$DesktopAppleLatestRelease$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1179393258, "C417@19900L22,417@19813L110,418@19936L551:DesktopAppleArtistUi.kt#crriy5");
         String var116 = item.getThumbnailUrl();
         Modifier var10001 = Modifier.Companion;
         int $this$dp$ivx = 160;
         int $i$f$getDpx = 0;
         var10001 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
         $this$dp$ivx = 8;
         $i$f$getDpx = 0;
         DesktopArtworkKt.DesktopArtwork(
            var116,
            DesktopHoverKt.desktopArtHoverShade(
               ClipKt.clip(
                  var10001,
                  RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
                     Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
                  )
               ),
               $composerxx,
               0
            ),
            null,
            null,
            null,
            $composerxx,
            0,
            28
         );
         var10000 = Modifier.Companion;
         $this$dp$ivx = 20;
         $i$f$getDpx = 0;
         float var122 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
         $this$dp$ivx = 12;
         $i$f$getDpx = 0;
         Modifier var104 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var10000, var122, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 10, null
         );
         Composer $composer$ivxxxx = $composerxx;
         int $changed$ivxxxx = 6;
         int $i$f$Columnx = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxxxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$ivx, $composer$ivxxxx, 14 & $changed$ivxxxx >> 3 | 112 & $changed$ivxxxx >> 3
         );
         Modifier modifier$iv$ivxx = var104;
         MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
         Composer $composer$iv$ivxx = $composer$ivxxxx;
         int $changed$iv$ivxx = 112 & $changed$ivxxxx << 3;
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
         int var81/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, measurePolicy$iv$ivxx, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxxxx = 14 & $changed$iv$iv$ivxx >> 6;
         Composer $composer$ivxxxxx = $composer$iv$iv$ivxx;
         int var84/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxxx = 6 | 112 & $changed$ivxxxx >> 6;
         Composer $composerxxx = $composer$ivxxxxx;
         ColumnScope $this$DesktopAppleLatestRelease_u24lambda_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var88/* $VF was: $i$a$-Column-DesktopAppleArtistUiKt$DesktopAppleLatestRelease$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, -1888214480, "C421@20186L154,422@20357L116:DesktopAppleArtistUi.kt#crriy5");
         MatchResult var118 = Regex.find$default(new Regex("\\b(?:19|20)\\d{2}\\b"), item.getSubtitle(), 0, 2, null);
         String year = var118 != null ? var118.getValue() : null;
         if (year != null) {
            $composerxxx.startReplaceGroup(-1888124922);
            ComposerKt.sourceInformation($composerxxx, "420@20110L59");
            String var90 = year;
            long var91 = TextUnitKt.getSp(11);
            long var93 = DesktopAppleSecondary;
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var90, null, var93, null, var91, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composerxxx, 24960, 0, 262122
            );
            $composerxxx.endReplaceGroup();
         } else {
            $composerxxx.startReplaceGroup(-1888068223);
            $composerxxx.endReplaceGroup();
         }

         String var109 = item.getTitle();
         long var111 = TextUnitKt.getSp(15);
         long var113 = DesktopAppleText;
         int var95 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         var10000 = Modifier.Companion;
         int $this$dp$ivxx = 5;
         int $i$f$getDpxx = 0;
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var109,
            PaddingKt.padding_VpY3zN4$default/* $VF was: padding-VpY3zN4$default */(
               var10000, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 1, null
            ),
            var113,
            null,
            var111,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            var95,
            false,
            3,
            0,
            null,
            null,
            $composerxxx,
            25008,
            24960,
            241640
         );
         var109 = item.getSubtitle();
         var111 = TextUnitKt.getSp(15);
         var113 = DesktopAppleSecondary;
         var95 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var109, null, var113, null, var111, null, null, null, 0L, null, null, 0L, var95, false, 2, 0, null, null, $composerxxx, 24960, 24960, 241642
         );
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

      ScopeUpdateScope var120 = $composer.endRestartGroup();
      if (var120 != null) {
         var120.updateScope(DesktopAppleArtistUiKt::DesktopAppleLatestRelease$lambda$1);
      }
   }

   @FunctionKeyMeta(key = -2145686703, startOffset = 20528, endOffset = 26288)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopAppleShelf(
      @NotNull HomeShelf shelf,
      @NotNull Function2<? super ShelfItem, ? super String, Unit> onItemClick,
      @Nullable Function1<? super ShelfItem, Unit> onItemMenu,
      @Nullable String playingRadioKey,
      boolean showHeading,
      boolean portrait,
      boolean gridded,
      @Nullable Composer $composer,
      int $changed,
      int var9
   ) {
      Intrinsics.checkNotNullParameter(shelf, "shelf");
      Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
      $composer = $composer.startRestartGroup(-2145686703);
      ComposerKt.sourceInformation(
         $composer,
         "C(DesktopAppleShelf)N(shelf,onItemClick,onItemMenu,playingRadioKey,showHeading,portrait,gridded)538@25902L42,534@25728L558:DesktopAppleArtistUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changedInstance(shelf) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onItemClick) ? 32 : 16;
      }

      if ((var9 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onItemMenu) ? 256 : 128;
      }

      if ((var9 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(playingRadioKey) ? 2048 : 1024;
      }

      if ((var9 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(showHeading) ? 16384 : 8192;
      }

      if ((var9 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(portrait) ? 131072 : 65536;
      }

      if ((var9 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(gridded) ? 1048576 : 524288;
      }

      if ($composer.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
         if ((var9 & 4) != 0) {
            onItemMenu = null;
         }

         if ((var9 & 8) != 0) {
            playingRadioKey = null;
         }

         if ((var9 & 16) != 0) {
            showHeading = true;
         }

         if ((var9 & 32) != 0) {
            portrait = false;
         }

         if ((var9 & 64) != 0) {
            gridded = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2145686703, $dirty, -1, "com.music.bitchord.desktop.DesktopAppleShelf (DesktopAppleArtistUi.kt:444)");
         }

         boolean var167;
         label481: {
            if (!shelf.getItems().isEmpty()) {
               var $this$all$iv = shelf.getItems();
               int $i$f$all = 0;
               if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                  var167 = true;
               } else {
                  label543: {
                     for (Object element$iv : $this$all$iv) {
                        ShelfItem it = (ShelfItem)element$iv;
                        int var17/* $VF was: $i$a$-all-DesktopAppleArtistUiKt$DesktopAppleShelf$circles$1 */ = 0;
                        String var10000 = it.getBrowseId();
                        if (var10000 != null ? !StringsKt.startsWith$default(var10000, "UC", false, 2, null) : true) {
                           var167 = false;
                           break label543;
                        }
                     }

                     var167 = true;
                  }
               }

               if (var167) {
                  var167 = true;
                  break label481;
               }
            }

            var167 = false;
         }

         boolean circles = var167;
         boolean videos = StringsKt.contains(shelf.getTitle(), "video", true);
         AppleFeedLayout declared = DesktopAppleBrowsePagesKt.feedLayout(shelf, circles);
         boolean titled = showHeading && !DesktopAppleBrowsePagesKt.isQuietShelfTitle(shelf.getTitle());
         String var40 = shelf.getMoreBrowseId();
         Function0 var169;
         if (var40 == null) {
            $composer.startReplaceGroup(-152897319);
            $composer.endReplaceGroup();
            var169 = null;
         } else {
            $composer.startReplaceGroup(-152897318);
            ComposerKt.sourceInformation($composer, "*454@21956L315");
            String more = var40;
            int var21/* $VF was: $i$a$-let-DesktopAppleArtistUiKt$DesktopAppleShelf$shelfPage$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer, -900626830, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
            Composer $i$f$cache = $composer;
            boolean invalid$iv = ($dirty & 112) == 32 | $composer.changedInstance(shelf) | $composer.changed(more);
            int $i$f$cachex = 0;
            Object it$iv = $i$f$cache.rememberedValue();
            int var26/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var168;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var168 = it$iv;
            } else {
               int var27/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleShelf$shelfPage$1$1 */ = 0;
               Object value$iv = DesktopAppleArtistUiKt::DesktopAppleShelf$lambda$1$0$0;
               $i$f$cache.updateRememberedValue(value$iv);
               var168 = value$iv;
            }

            Function0 value$iv = (Function0)var168;
            ComposerKt.sourceInformationMarkerEnd($composer);
            Function0 var42 = value$iv;
            $composer.endReplaceGroup();
            var169 = var42;
         }

         Function0 shelfPage;
         label542: {
            shelfPage = var169;
            if (!shelf.getItems().isEmpty() && !circles && !videos) {
               var $this$all$iv = shelf.getItems();
               int $i$f$all = 0;
               if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                  var167 = true;
               } else {
                  Iterator $this$map$iv = $this$all$iv.iterator();

                  while (true) {
                     if (!$this$map$iv.hasNext()) {
                        var167 = true;
                        break;
                     }

                     Object element$iv = $this$map$iv.next();
                     ShelfItem it = (ShelfItem)element$iv;
                     int var94/* $VF was: $i$a$-all-DesktopAppleArtistUiKt$DesktopAppleShelf$songGrid$1 */ = 0;
                     if (!DesktopAppleBrowseClientKt.isSongLine(it)) {
                        var167 = false;
                        break;
                     }
                  }
               }

               if (var167) {
                  $this$all$iv = shelf.getItems();
                  $i$f$all = 0;
                  if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                     var167 = true;
                  } else {
                     Iterator var58 = $this$all$iv.iterator();

                     while (true) {
                        if (!var58.hasNext()) {
                           var167 = true;
                           break;
                        }

                        Object element$iv = var58.next();
                        ShelfItem it = (ShelfItem)element$iv;
                        int var95/* $VF was: $i$a$-all-DesktopAppleArtistUiKt$DesktopAppleShelf$songGrid$2 */ = 0;
                        if (!DesktopAppleBrowseClientKt.isAppleSong(it)) {
                           var167 = false;
                           break;
                        }
                     }
                  }

                  if (var167
                     || DesktopAppleBrowseClientKt.isAppleChartShelf(shelf)
                     || StringsKt.contains(shelf.getTitle(), "song", true)
                     || StringsKt.equals(shelf.getTitle(), "Listen again", true)
                     || declared == AppleFeedLayout.Tracks) {
                     var167 = true;
                     break label542;
                  }
               }
            }

            var167 = false;
         }

         boolean songGrid = var167;
         if (songGrid) {
            $composer.startReplaceGroup(-151890965);
            ComposerKt.sourceInformation($composer, "479@23125L45,476@22954L455");
            Iterable var48 = shelf.getItems();
            String var148 = shelf.getTitle();
            int $i$f$map = 0;
            Iterable var67 = var48;
            var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(var48, 10));
            int $i$f$mapTo = 0;

            for (Object item$iv$iv : var67) {
               ShelfItem var121 = (ShelfItem)item$iv$iv;
               Collection var155 = destination$iv$iv;
               int var131/* $VF was: $i$a$-map-DesktopAppleArtistUiKt$DesktopAppleShelf$1 */ = 0;
               var155.add(new AppleSongLine(var121.getTitle(), var121.getSubtitle(), var121.getThumbnailUrl()));
            }

            List var188 = (List)destination$iv$iv;
            String var182 = var148;
            ComposerKt.sourceInformationMarkerStart($composer, -420536354, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
            Composer var56 = $composer;
            boolean invalid$iv = ($dirty & 112) == 32 | $composer.changedInstance(shelf);
            int $i$f$cache = 0;
            $i$f$mapTo = (int)var56.rememberedValue();
            int var104/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var192;
            if (!invalid$iv && $i$f$mapTo != Composer.Companion.getEmpty()) {
               var192 = $i$f$mapTo;
            } else {
               List var156 = var188;
               var148 = var148;
               int var113/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleShelf$2 */ = 0;
               Function1 var161 = DesktopAppleArtistUiKt::DesktopAppleShelf$lambda$5$0;
               var182 = var148;
               var188 = var156;
               Object value$iv = var161;
               var56.updateRememberedValue(value$iv);
               var192 = (Function1)value$iv;
            }

            Function1 var49 = var192;
            ComposerKt.sourceInformationMarkerEnd($composer);
            var192 = var49;
            Function1 var50 = onItemMenu;
            Function1 var197;
            if (var50 == null) {
               $composer.startReplaceGroup(-151641354);
               $composer.endReplaceGroup();
               var197 = null;
            } else {
               $composer.startReplaceGroup(-151641353);
               ComposerKt.sourceInformation($composer, "*480@23223L42");
               Function1 var93 = var50;
               Function1 var162 = var49;
               List var157 = var188;
               var148 = var182;
               var104/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               ComposerKt.sourceInformationMarkerStart($composer, 1193939490, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
               Composer var114 = $composer;
               boolean invalid$ivx = $composer.changed(var93) | $composer.changedInstance(shelf);
               int $i$f$cachex = 0;
               Object it$iv = var114.rememberedValue();
               int var140/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
               Object var183;
               if (!invalid$ivx && it$iv != Composer.Companion.getEmpty()) {
                  var183 = it$iv;
               } else {
                  int var142/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleShelf$3$1 */ = 0;
                  Object value$iv = DesktopAppleArtistUiKt::DesktopAppleShelf$lambda$6$0$0;
                  var114.updateRememberedValue(value$iv);
                  var183 = value$iv;
               }

               Function1 var30 = (Function1)var183;
               ComposerKt.sourceInformationMarkerEnd($composer);
               Function1 var165 = var30;
               var182 = var148;
               var188 = var157;
               var192 = var162;
               Function1 var57 = var165;
               $composer.endReplaceGroup();
               var197 = var57;
            }

            DesktopAppleBrowsePagesKt.AppleFeedTracksShelf_eHTjO5g/* $VF was: AppleFeedTracksShelf-eHTjO5g */(
               var182, var188, var192, var197, titled, 0.0F, shelf.getRows() > 1 ? shelf.getRows() : 4, shelfPage, $composer, 0, 32
            );
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var184 = $composer.endRestartGroup();
            if (var184 != null) {
               var184.updateScope(DesktopAppleArtistUiKt::DesktopAppleShelf$lambda$7);
            }

            return;
         }

         $composer.startReplaceGroup(-151423919);
         $composer.endReplaceGroup();
         if (!shelf.getItems().isEmpty()) {
            var $this$all$iv = shelf.getItems();
            int $i$f$all = 0;
            if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
               var167 = true;
            } else {
               Iterator var59 = $this$all$iv.iterator();

               while (true) {
                  if (!var59.hasNext()) {
                     var167 = true;
                     break;
                  }

                  Object element$iv = var59.next();
                  ShelfItem it = (ShelfItem)element$iv;
                  int var96/* $VF was: $i$a$-all-DesktopAppleArtistUiKt$DesktopAppleShelf$5 */ = 0;
                  if (!DesktopRadioClient.INSTANCE.isStation(it)) {
                     var167 = false;
                     break;
                  }
               }
            }

            if (var167) {
               $composer.startReplaceGroup(-151066737);
               ComposerKt.sourceInformation($composer, "491@23814L16,492@23852L98,505@24440L62,506@24525L61,493@23959L711");
               State offAir$delegate = SnapshotStateKt.collectAsState(DesktopRadioNowPlaying.INSTANCE.getLines(), null, $composer, 0, 1);
               ComposerKt.sourceInformationMarkerStart($composer, -420513037, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
               Composer var75 = $composer;
               boolean invalid$iv = $composer.changedInstance(shelf);
               int $i$f$cache = 0;
               Object it$iv = var75.rememberedValue();
               int var117/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var178;
               if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                  var178 = it$iv;
               } else {
                  int var126/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleShelf$itemOf$1 */ = 0;
                  Object value$iv = DesktopAppleArtistUiKt::DesktopAppleShelf$lambda$10$0;
                  var75.updateRememberedValue(value$iv);
                  var178 = value$iv;
               }

               Function1 var63 = (Function1)var178;
               ComposerKt.sourceInformationMarkerEnd($composer);
               Function1 itemOf = var63;
               Iterable var64 = shelf.getItems();
               String var145 = shelf.getTitle();
               int $i$f$map = 0;
               Iterable var88 = var64;
               var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(var64, 10));
               it$iv = 0;

               for (Object item$iv$iv : var88) {
                  ShelfItem var136 = (ShelfItem)item$iv$iv;
                  Collection var152 = destination$iv$iv;
                  int var139/* $VF was: $i$a$-map-DesktopAppleArtistUiKt$DesktopAppleShelf$6 */ = 0;
                  String key = DesktopRadioClient.INSTANCE.keyOf(var136);
                  DesktopRadioTile var179 = new DesktopRadioTile;
                  String var195 = var136.getTitle();
                  String var10004 = DesktopAppleShelf$lambda$9(offAir$delegate).get(key);
                  if (var10004 == null) {
                     var10004 = var136.getSubtitle();
                  }

                  var179./* $VF: Unable to resugar constructor */<init>(
                     key, var195, var10004, var136.getThumbnailUrl(), Intrinsics.areEqual(key, playingRadioKey)
                  );
                  var152.add(var179);
               }

               List var187 = (List)destination$iv$iv;
               String var180 = var145;
               ComposerKt.sourceInformationMarkerStart($composer, -420494257, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
               var75 = $composer;
               invalid$iv = $composer.changed(itemOf) | ($dirty & 112) == 32 | $composer.changedInstance(shelf);
               $i$f$cache = 0;
               it$iv = var75.rememberedValue();
               var117/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var190;
               if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                  var190 = (Function1)it$iv;
               } else {
                  List var153 = var187;
                  var145 = var145;
                  int var128/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleShelf$7 */ = 0;
                  Function1 var159 = DesktopAppleArtistUiKt::DesktopAppleShelf$lambda$12$0;
                  var180 = var145;
                  var187 = var153;
                  Object value$iv = var159;
                  var75.updateRememberedValue(value$iv);
                  var190 = (Function1)value$iv;
               }

               var63 = var190;
               ComposerKt.sourceInformationMarkerEnd($composer);
               var190 = var63;
               ComposerKt.sourceInformationMarkerStart($composer, -420491538, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
               var75 = $composer;
               invalid$iv = false;
               $i$f$cache = 0;
               it$iv = var75.rememberedValue();
               var117/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var196;
               if (it$iv == Composer.Companion.getEmpty()) {
                  Function1 var160 = var63;
                  List var154 = var187;
                  var145 = var180;
                  int var129/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleShelf$8 */ = 0;
                  Function1 var164 = DesktopAppleArtistUiKt::DesktopAppleShelf$lambda$13$0;
                  var180 = var145;
                  var187 = var154;
                  var190 = var160;
                  Object value$iv = var164;
                  var75.updateRememberedValue(value$iv);
                  var196 = value$iv;
               } else {
                  var196 = it$iv;
               }

               var63 = (Function1)var196;
               ComposerKt.sourceInformationMarkerEnd($composer);
               DesktopRadioUiKt.DesktopRadioShelf_PfoAEA0/* $VF was: DesktopRadioShelf-PfoAEA0 */(
                  var180, var187, var190, var63, titled, 0.0F, shelfPage, $composer, 3072, 32
               );
               $composer.endReplaceGroup();
               if (ComposerKt.isTraceInProgress()) {
                  ComposerKt.traceEventEnd();
               }

               ScopeUpdateScope var181 = $composer.endRestartGroup();
               if (var181 != null) {
                  var181.updateScope(DesktopAppleArtistUiKt::DesktopAppleShelf$lambda$14);
               }

               return;
            }
         }

         label383: {
            $composer.startReplaceGroup(-150173007);
            $composer.endReplaceGroup();
            if (declared != null) {
               AppleFeedLayout var60 = declared;
               AppleFeedLayout it = var60;
               int var84/* $VF was: $i$a$-takeIf-DesktopAppleArtistUiKt$DesktopAppleShelf$coverLayout$1 */ = 0;
               var174 = it != AppleFeedLayout.Tracks ? var60 : null;
               if ((it != AppleFeedLayout.Tracks ? var60 : null) != null) {
                  break label383;
               }
            }

            var174 = circles ? AppleFeedLayout.Circle : (videos ? AppleFeedLayout.Video : AppleFeedLayout.Square);
         }

         AppleFeedLayout coverLayout = var174;
         boolean portraitRow = portrait && coverLayout == AppleFeedLayout.Square;
         if (gridded) {
            $composer.startReplaceGroup(-149604777);
            ComposerKt.sourceInformation($composer, "528@25582L42,524@25440L262");
            String var176 = shelf.getTitle();
            AppleFeedLayout var186 = coverLayout;
            List var189 = shelf.getItems();
            ComposerKt.sourceInformationMarkerStart($composer, -420457733, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
            Composer var74 = $composer;
            boolean invalid$iv = ($dirty & 112) == 32 | $composer.changedInstance(shelf);
            int $i$f$cache = 0;
            Object it$iv = var74.rememberedValue();
            int var116/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            Object var194;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var194 = it$iv;
            } else {
               List var158 = var189;
               AppleFeedLayout var151 = coverLayout;
               String var144 = var176;
               int var125/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleShelf$10 */ = 0;
               Function1 var163 = DesktopAppleArtistUiKt::DesktopAppleShelf$lambda$16$0;
               var176 = var144;
               var186 = var151;
               var189 = var158;
               Object value$iv = var163;
               var74.updateRememberedValue(value$iv);
               var194 = value$iv;
            }

            Function1 var62 = (Function1)var194;
            ComposerKt.sourceInformationMarkerEnd($composer);
            DesktopAppleBrowsePagesKt.AppleFeedCoverGrid_0vH8DBg/* $VF was: AppleFeedCoverGrid-0vH8DBg */(
               var176, var186, var189, var62, onItemMenu, titled, 0.0F, null, $composer, 57344 & $dirty << 6, 192
            );
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var177 = $composer.endRestartGroup();
            if (var177 != null) {
               var177.updateScope(DesktopAppleArtistUiKt::DesktopAppleShelf$lambda$17);
            }

            return;
         }

         $composer.startReplaceGroup(-149149263);
         $composer.endReplaceGroup();
         String var175 = shelf.getTitle();
         AppleFeedLayout var10001 = portraitRow ? AppleFeedLayout.Portrait : coverLayout;
         List var10002 = shelf.getItems();
         ComposerKt.sourceInformationMarkerStart($composer, -420447493, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
         Composer var73 = $composer;
         boolean invalid$iv = ($dirty & 112) == 32 | $composer.changedInstance(shelf);
         int $i$f$cache = 0;
         Object it$iv = var73.rememberedValue();
         int var115/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10003;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10003 = it$iv;
         } else {
            List var33 = var10002;
            AppleFeedLayout var32 = var10001;
            String var31 = var175;
            int var124/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleShelf$12 */ = 0;
            Function1 var34 = DesktopAppleArtistUiKt::DesktopAppleShelf$lambda$18$0;
            var175 = var31;
            var10001 = var32;
            var10002 = var33;
            Object value$iv = var34;
            var73.updateRememberedValue(value$iv);
            var10003 = value$iv;
         }

         Function1 var61 = (Function1)var10003;
         ComposerKt.sourceInformationMarkerEnd($composer);
         DesktopAppleBrowsePagesKt.AppleFeedCoverShelf_V_95POc/* $VF was: AppleFeedCoverShelf-V-95POc */(
            var175, var10001, var10002, var61, onItemMenu, titled || portraitRow, 0.0F, shelf.getRows(), shelfPage, $composer, 57344 & $dirty << 6, 64
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var185 = $composer.endRestartGroup();
      if (var185 != null) {
         var185.updateScope(DesktopAppleArtistUiKt::DesktopAppleShelf$lambda$19);
      }
   }

   @FunctionKeyMeta(key = 965999600, startOffset = 26656, endOffset = 27856)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopArtistSignature(@NotNull final String name, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(name, "name");
      $composer = $composer.startRestartGroup(965999600);
      ComposerKt.sourceInformation($composer, "C(DesktopArtistSignature)N(name)557@26759L66,557@26720L105,564@27010L844:DesktopAppleArtistUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(name) ? 4 : 2;
      }

      if (!$composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(965999600, $dirty, -1, "com.music.bitchord.desktop.DesktopArtistSignature (DesktopAppleArtistUi.kt:556)");
         }

         ImageBitmap var10000 = null;
         String var10001 = name;
         ComposerKt.sourceInformationMarkerStart($composer, 612683026, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
         Composer aspect = $composer;
         boolean invalid$iv = ($dirty & 14) == 4;
         int $i$f$cache = 0;
         Object it$iv = aspect.rememberedValue();
         int var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10002;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            String var49 = name;
            Object var48 = null;
            int var11/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopArtistSignature$signature$2 */ = 0;
            Function2 var50 = (Function2)(new Function2<ProduceStateScope<ImageBitmap>, Continuation<? super Unit>, Object>(null) {
               Object L$1;
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  ProduceStateScope $this$produceState = (ProduceStateScope)this.L$0;
                  Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  ProduceStateScope var3x;
                  Object var10000x;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        var3x = $this$produceState;
                        var10000x = DesktopArtistSignatures.INSTANCE;
                        String var10001x = name;
                        Continuation var10002x = this;
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$produceState);
                        this.L$1 = var3x;
                        this.label = 1;
                        var10000x = (DesktopArtistSignatures)var10000x.signatureFor(var10001x, var10002x);
                        if (var10000x == var4) {
                           return var4;
                        }
                        break;
                     case 1:
                        var3x = (ProduceStateScope)this.L$1;
                        ResultKt.throwOnFailure($result);
                        var10000x = (DesktopArtistSignatures)$result;
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var3x.setValue(var10000x);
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
            var10000 = (ImageBitmap)var48;
            var10001 = var49;
            Object value$iv = var50;
            aspect.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function2 ink = (Function2)var10002;
         ComposerKt.sourceInformationMarkerEnd($composer);
         State signature$delegate = SnapshotStateKt.produceState(var10000, var10001, ink, $composer, 6 | 112 & $dirty << 3);
         var10000 = DesktopArtistSignature$lambda$1(signature$delegate);
         if (var10000 == null) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var83 = $composer.endRestartGroup();
            if (var83 != null) {
               var83.updateScope(DesktopAppleArtistUiKt::DesktopArtistSignature$lambda$2);
            }

            return;
         }

         ImageBitmap inkx = var10000;
         if (inkx.getWidth() <= 0 || inkx.getHeight() <= 0) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var82 = $composer.endRestartGroup();
            if (var82 != null) {
               var82.updateScope(DesktopAppleArtistUiKt::DesktopArtistSignature$lambda$3);
            }

            return;
         }

         float aspectx = (float)inkx.getWidth() / inkx.getHeight();
         $i$f$cache = 300;
         it$iv = 0;
         Dp var79 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$cache));
         $i$f$cache = 96;
         it$iv = 0;
         float var57 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$cache);
         it$iv = aspectx;
         var10/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         float width = ComparisonsKt.minOf(var79, Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var57 * it$iv)))
            .unbox_impl/* $VF was: unbox-impl */();
         Modifier var58 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         it$iv = DesktopAppKt.getDesktopPageGutter();
         float var66 = DesktopAppKt.getDesktopPageGutter();
         int $this$dp$iv = 40;
         int $i$f$getDp = 0;
         float var68 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         $i$f$getDp = 28;
         int $i$f$getDpx = 0;
         float var71 = Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp);
         Modifier var59 = PaddingKt.padding_qDBjuR0/* $VF was: padding-qDBjuR0 */(var58, (float)it$iv, var68, var66, var71);
         Horizontal var67 = Alignment.Companion.getCenterHorizontally();
         Composer var69 = $composer;
         short var72 = 384;
         $i$f$getDp = 0;
         ComposerKt.sourceInformationMarkerStart(
            var69, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, var67, var69, 14 & var72 >> 3 | 112 & var72 >> 3);
         Modifier modifier$iv$iv = var59;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var69;
         int $changed$iv$iv = 112 & var72 << 3;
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
         int var31/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & var72 >> 6;
         Composer $composerx = $composer$iv;
         ColumnScope $this$DesktopArtistSignature_u24lambda_u244 = ColumnScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Column-DesktopAppleArtistUiKt$DesktopArtistSignature$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -966739503, "C568@27216L248,576@27564L284:DesktopAppleArtistUi.kt#crriy5");
         Modifier var85 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, width);
         float var36 = width;
         float other$iv = aspectx;
         int var38/* $VF was: $i$f$div-u2uoSUM */ = 0;
         ImageKt.Image_5h_nEew/* $VF was: Image-5h-nEew */(
            inkx,
            null,
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var85, Dp.constructor_impl/* $VF was: constructor-impl */(var36 / other$iv)),
            null,
            ContentScale.Companion.getFit(),
            0.0F,
            ColorFilter.Companion
               .tint_xETnrds/* $VF was: tint-xETnrds */(
                  Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.55F, 0.0F, 0.0F, 0.0F, 14, null
                  ),
                  BlendMode.Companion.getSrcIn_0nO6VwU/* $VF was: getSrcIn-0nO6VwU */()
               ),
            0,
            $composerx,
            24624,
            168
         );
         DesktopStrings var80 = DesktopStrings.INSTANCE;
         Object[] var77 = new Object[]{name};
         String var76 = var80.format("d_signed_by", var77, "Signed by %1$s");
         long var39 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(DesktopAppleSecondary, 0.78F, 0.0F, 0.0F, 0.0F, 14, null);
         long var41 = TextUnitKt.getSp(12);
         long var43 = TextUnitKt.getSp(0.5);
         Modifier var81 = Modifier.Companion;
         int $this$dp$ivx = 12;
         int $i$f$getDpxx = 0;
         Modifier var47 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var81, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 0.0F, 13, null
         );
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            var76, var47, var39, null, var41, null, null, null, var43, null, null, 0L, 0, false, 0, 0, null, null, $composerx, 100688304, 0, 261864
         );
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var69);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var84 = $composer.endRestartGroup();
      if (var84 != null) {
         var84.updateScope(DesktopAppleArtistUiKt::DesktopArtistSignature$lambda$5);
      }
   }

   @FunctionKeyMeta(key = -1001684463, startOffset = 27879, endOffset = 29636)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   public static final void DesktopAppleAboutCard(
      @NotNull String name, @Nullable String bio, @Nullable String subscribers, @Nullable String listeners, @Nullable Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter(name, "name");
      $composer = $composer.startRestartGroup(-1001684463);
      ComposerKt.sourceInformation(
         $composer, "C(DesktopAppleAboutCard)N(name,bio,subscribers,listeners)588@27997L40,589@28042L1592:DesktopAppleArtistUi.kt#crriy5"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(name) ? 4 : 2;
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(bio) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(subscribers) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(listeners) ? 2048 : 1024;
      }

      if ($composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1001684463, $dirty, -1, "com.music.bitchord.desktop.DesktopAppleAboutCard (DesktopAppleArtistUi.kt:587)");
         }

         ComposerKt.sourceInformationMarkerStart($composer, -546090823, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
         Composer verticalArrangement$iv = $composer;
         boolean invalid$iv = ($dirty & 14) == 4;
         int $i$f$cache = 0;
         Object it$iv = verticalArrangement$iv.rememberedValue();
         int var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var14/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleAboutCard$expanded$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            verticalArrangement$iv.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         MutableState modifier$iv = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         MutableState expanded$delegate = modifier$iv;
         Modifier var174 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         float var10001 = DesktopAppKt.getDesktopPageGutter();
         int $this$dp$iv = 36;
         int $i$f$getDp = 0;
         Modifier var111 = PaddingKt.padding_VpY3zN4/* $VF was: padding-VpY3zN4 */(
            var174, var10001, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv)
         );
         Composer var115 = $composer;
         it$iv = 6;
         var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var115, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivx, horizontalAlignment$iv, var115, 14 & it$iv >> 3 | 112 & it$iv >> 3
         );
         Modifier modifier$iv$iv = var111;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var115;
         int $changed$iv$iv = 112 & it$iv << 3;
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
         int var31/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedx = 6 | 112 & it$iv >> 6;
         Composer $composerx = $composer$iv;
         ColumnScope $this$DesktopAppleAboutCard_u24lambda_u243 = ColumnScopeInstance.INSTANCE;
         int var35/* $VF was: $i$a$-Column-DesktopAppleArtistUiKt$DesktopAppleAboutCard$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -688913286, "C590@28142L91,591@28242L1386:DesktopAppleArtistUi.kt#crriy5");
         DesktopStrings var175 = DesktopStrings.INSTANCE;
         Object[] modifier$ivx = new Object[]{name};
         DesktopAppleHeading(var175.format("d_about_named", modifier$ivx, "About %1$s"), null, $composerx, 0, 2);
         var174 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null);
         int $this$dp$ivx = 16;
         int $i$f$getDpx = 0;
         Modifier var121 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var174, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx), 0.0F, 0.0F, 13, null
         );
         $i$f$getDpx = 40;
         int $i$f$getDpxx = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var123 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDpx));
         Composer $composer$ivx = $composerx;
         int $changed$ivx = 54;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$ivx = RowKt.rowMeasurePolicy(var123, verticalAlignment$iv, $composer$ivx, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3);
         Modifier modifier$iv$ivx = var121;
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
         RowScope $this$DesktopAppleAboutCard_u24lambda_u243_u240 = RowScopeInstance.INSTANCE;
         int var63/* $VF was: $i$a$-Row-DesktopAppleArtistUiKt$DesktopAppleAboutCard$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxx, -1861171487, "C592@28359L487:DesktopAppleArtistUi.kt#crriy5");
         Modifier modifier$ivxx = RowScope.weight$default($this$DesktopAppleAboutCard_u24lambda_u243_u240, Modifier.Companion, 1.0F, false, 2, null);
         Composer $composer$ivxxx = $composerxx;
         int $changed$ivxxx = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$ivxxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$ivxx = Arrangement.INSTANCE.getTop();
         Horizontal horizontalAlignment$ivx = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
            verticalArrangement$ivxx, horizontalAlignment$ivx, $composer$ivxxx, 14 & $changed$ivxxx >> 3 | 112 & $changed$ivxxx >> 3
         );
         Modifier modifier$iv$ivxx = modifier$ivxx;
         MeasurePolicy measurePolicy$iv$ivxx = measurePolicy$ivxx;
         Composer $composer$iv$ivxx = $composer$ivxxx;
         int $changed$iv$ivxx = 112 & $changed$ivxxx << 3;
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
         int var84/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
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
         int var87/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         int $changedxxx = 6 | 112 & $changed$ivxxx >> 6;
         Composer $composerxxx = $composer$ivxxxx;
         ColumnScope $this$DesktopAppleAboutCard_u24lambda_u243_u240_u240 = ColumnScopeInstance.INSTANCE;
         int var91/* $VF was: $i$a$-Column-DesktopAppleArtistUiKt$DesktopAppleAboutCard$1$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerxxx, -653519465, "C:DesktopAppleArtistUi.kt#crriy5");
         String it = bio;
         if (it != null && !StringsKt.isBlank(it)) {
            $composerxxx.startReplaceGroup(-653494480);
            ComposerKt.sourceInformation($composerxxx, "594@28453L159,595@28654L24,595@28680L134,595@28633L181");
            it = bio;
            long var93 = DesktopAppleSecondary;
            long var95 = TextUnitKt.getSp(14);
            long var97 = TextUnitKt.getSp(21);
            int value$iv = DesktopAppleAboutCard$lambda$1(expanded$delegate) ? Integer.MAX_VALUE : 6;
            int var100 = TextOverflow.Companion.getEllipsis_gIe3tQ8/* $VF was: getEllipsis-gIe3tQ8 */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               it,
               null,
               var93,
               null,
               var95,
               null,
               null,
               null,
               0L,
               null,
               null,
               var97,
               var100,
               false,
               value$iv,
               0,
               null,
               null,
               $composerxxx,
               24960 | 14 & $dirty >> 3,
               432,
               239594
            );
            ComposerKt.sourceInformationMarkerStart($composerxxx, 1225852281, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
            Composer $this$cache$iv = $composerxxx;
            boolean invalid$ivx = $composerxxx.changed(expanded$delegate);
            int $i$f$cachex = 0;
            Object it$ivx = $this$cache$iv.rememberedValue();
            int var105/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            Object var177;
            if (!invalid$ivx && it$ivx != Composer.Companion.getEmpty()) {
               var177 = it$ivx;
            } else {
               int var106/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleAboutCard$1$1$1$1 */ = 0;
               Object value$ivx = DesktopAppleArtistUiKt::DesktopAppleAboutCard$lambda$3$0$0$0$0;
               $this$cache$iv.updateRememberedValue(value$ivx);
               var177 = value$ivx;
            }

            Function0 var158 = (Function0)var177;
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            ButtonKt.TextButton(
               var158,
               null,
               false,
               null,
               null,
               null,
               null,
               null,
               null,
               ComposableLambdaKt.rememberComposableLambda(2122046441, true, DesktopAppleArtistUiKt::DesktopAppleAboutCard$lambda$3$0$0$1, $composerxxx, 54),
               $composerxxx,
               805306368,
               510
            );
            $composerxxx.endReplaceGroup();
         } else {
            $composerxxx.startReplaceGroup(-653109119);
            $composerxxx.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd($composerxxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
         $composer$iv$iv$ivxx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         if (subscribers == null && listeners == null) {
            $composerxx.startReplaceGroup(-1859961589);
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(-1860646782);
            ComposerKt.sourceInformation($composerxx, "599@28923L681");
            var174 = Modifier.Companion;
            int $this$dp$ivxx = 170;
            int $i$f$getDpxxx = 0;
            modifier$ivxx = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(var174, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx));
            int $this$dp$ivxxx = 16;
            int $i$f$getDpxxxx = 0;
            verticalArrangement$ivxx = Arrangement.INSTANCE
               .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
            $composer$ivxxx = $composerxx;
            $changed$ivxxx = 54;
            $i$f$Column = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivxxx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
            );
            horizontalAlignment$ivx = Alignment.Companion.getStart();
            measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
               verticalArrangement$ivxx, horizontalAlignment$ivx, $composer$ivxxx, 14 & $changed$ivxxx >> 3 | 112 & $changed$ivxxx >> 3
            );
            modifier$iv$ivxx = modifier$ivxx;
            measurePolicy$iv$ivxx = measurePolicy$ivxx;
            $composer$iv$ivxx = $composer$ivxxx;
            $changed$iv$ivxx = 112 & $changed$ivxxx << 3;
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
            var84/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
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
            $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
            $composer$ivxxxx = $composer$iv$iv$ivxx;
            var87/* $VF was: $i$a$-Layout-ColumnKt$Column$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            $changedxxx = 6 | 112 & $changed$ivxxx >> 6;
            $composerxxx = $composer$ivxxxx;
            $this$DesktopAppleAboutCard_u24lambda_u243_u240_u240 = ColumnScopeInstance.INSTANCE;
            var91/* $VF was: $i$a$-Column-DesktopAppleArtistUiKt$DesktopAppleAboutCard$1$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxxx, -1513200210, "C:DesktopAppleArtistUi.kt#crriy5");
            if (subscribers == null) {
               $composerxxx.startReplaceGroup(-1513196864);
               $composerxxx.endReplaceGroup();
               Object var179 = null;
            } else {
               $composerxxx.startReplaceGroup(-1513196863);
               ComposerKt.sourceInformation($composerxxx, "*601@29070L101,602@29196L73");
               it = subscribers;
               int var107/* $VF was: $i$a$-let-DesktopAppleArtistUiKt$DesktopAppleAboutCard$1$1$2$1 */ = 0;
               String var108 = DesktopStrings.INSTANCE.get("d_subscribers", "SUBSCRIBERS");
               long var161 = TextUnitKt.getSp(10);
               long var165 = DesktopAppleSecondary;
               TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
                  var108, null, var165, null, var161, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composerxxx, 24960, 0, 262122
               );
               var108 = StringsKt.substringBefore$default(it, ' ', null, 2, null);
               var161 = TextUnitKt.getSp(17);
               var165 = DesktopAppleText;
               TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
                  var108, null, var165, null, var161, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composerxxx, 24960, 0, 262122
               );
               $composerxxx.endReplaceGroup();
            }

            if (listeners == null) {
               $composerxxx.startReplaceGroup(-1512915756);
               $composerxxx.endReplaceGroup();
               Object var180 = null;
            } else {
               $composerxxx.startReplaceGroup(-1512915755);
               ComposerKt.sourceInformation($composerxxx, "*605@29353L113,606@29491L73");
               it = listeners;
               int var170/* $VF was: $i$a$-let-DesktopAppleArtistUiKt$DesktopAppleAboutCard$1$1$2$2 */ = 0;
               String var172 = DesktopStrings.INSTANCE.get("d_monthly_listeners", "MONTHLY LISTENERS");
               long var163 = TextUnitKt.getSp(10);
               long var167 = DesktopAppleSecondary;
               TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
                  var172, null, var167, null, var163, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composerxxx, 24960, 0, 262122
               );
               var172 = StringsKt.substringBefore$default(it, ' ', null, 2, null);
               var163 = TextUnitKt.getSp(17);
               var167 = DesktopAppleText;
               TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
                  var172, null, var167, null, var163, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composerxxx, 24960, 0, 262122
               );
               $composerxxx.endReplaceGroup();
            }

            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxxx);
            $composer$iv$iv$ivxx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
            $composerxx.endReplaceGroup();
         }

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
         ComposerKt.sourceInformationMarkerEnd(var115);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var181 = $composer.endRestartGroup();
      if (var181 != null) {
         var181.updateScope(DesktopAppleArtistUiKt::DesktopAppleAboutCard$lambda$4);
      }
   }

   private static final Unit DesktopAppleArtistHeader$lambda$7$0$0$0$0(GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setAlpha(0.45F);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleArtistHeader$lambda$7$0$4$0$0(GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setCompositingStrategy_aDBOjCE/* $VF was: setCompositingStrategy-aDBOjCE */(
         CompositingStrategy.Companion.getOffscreen__NrFUSI/* $VF was: getOffscreen--NrFUSI */()
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleArtistHeader$lambda$7$0$4$1$0(ContentDrawScope $this$drawWithContent) {
      Intrinsics.checkNotNullParameter($this$drawWithContent, "$this$drawWithContent");
      $this$drawWithContent.drawContent();
      DrawScope var10000 = $this$drawWithContent;
      Companion var10001 = Brush.Companion;
      Pair[] var1 = new Pair[]{
         TuplesKt.to(0.0F, Color.box_impl/* $VF was: box-impl */(Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */())),
         TuplesKt.to(0.64F, Color.box_impl/* $VF was: box-impl */(Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */())),
         TuplesKt.to(1.0F, Color.box_impl/* $VF was: box-impl */(Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */()))
      };
      DrawScope.drawRect_AsUm42w$default/* $VF was: drawRect-AsUm42w$default */(
         var10000,
         Companion.verticalGradient_8A_3gB4$default/* $VF was: verticalGradient-8A-3gB4$default */(var10001, var1, 0.0F, 0.0F, 0, 14, null),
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

   private static final Unit DesktopAppleArtistHeader$lambda$7$0$5$0$0(MutableState $menu$delegate) {
      DesktopAppleArtistHeader$lambda$6($menu$delegate, true);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleArtistHeader$lambda$7$0$5$1$0(MutableState $menu$delegate) {
      DesktopAppleArtistHeader$lambda$6($menu$delegate, false);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleArtistHeader$lambda$7$0$5$2$0$0(Function0 $onPlay, MutableState $menu$delegate) {
      DesktopAppleArtistHeader$lambda$6($menu$delegate, false);
      $onPlay.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleArtistHeader$lambda$7$0$5$2$1$0(Function0 $onShuffle, MutableState $menu$delegate) {
      DesktopAppleArtistHeader$lambda$6($menu$delegate, false);
      $onShuffle.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleArtistHeader$lambda$7$0$5$2$3$0(Function0 $onToggleFavourite, MutableState $menu$delegate) {
      DesktopAppleArtistHeader$lambda$6($menu$delegate, false);
      $onToggleFavourite.invoke();
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -207036055, startOffset = 8116, endOffset = 8265)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleArtistHeader$lambda$7$0$5$2$2(Boolean $favourite, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C170@8118L145:DesktopAppleArtistUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -207036055,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleArtistHeader.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleArtistUi.kt:170)"
            );
         }

         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            Intrinsics.areEqual($favourite, true)
               ? DesktopStrings.INSTANCE.get("d_remove_from_favourites", "Remove from Favourites")
               : DesktopStrings.INSTANCE.get("d_favourite", "Favourite"),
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

   @FunctionKeyMeta(key = 1314797236, startOffset = 7756, endOffset = 8355)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleArtistHeader$lambda$7$0$5$2(
      Function0 $onPlay,
      Function0 $onShuffle,
      Function0 $onToggleFavourite,
      MutableState $menu$delegate,
      Boolean $favourite,
      ColumnScope $this$DesktopDropdownMenu,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopDropdownMenu, "$this$DesktopDropdownMenu");
      ComposerKt.sourceInformation($composer, "C167@7854L26,167@7778L103,168@7984L29,168@7902L112:DesktopAppleArtistUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1314797236,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleArtistHeader.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleArtistUi.kt:167)"
            );
         }

         Function2 var10000 = ComposableSingletons$DesktopAppleArtistUiKt.INSTANCE
            .getLambda$_832737052$desktopApp/* $VF was: getLambda$-832737052$desktopApp */();
         ComposerKt.sourceInformationMarkerStart($composer, 799761934, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
         Composer $this$cache$iv = $composer;
         boolean invalid$iv = $composer.changed($onPlay);
         int $i$f$cache = 0;
         Object it$iv = $this$cache$iv.rememberedValue();
         int var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var37;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var37 = (Function0)it$iv;
         } else {
            Function2 var16 = var10000;
            int var14/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$6$3$1 */ = 0;
            var37 = DesktopAppleArtistUiKt::DesktopAppleArtistHeader$lambda$7$0$5$2$0$0;
            var10000 = var16;
            Object value$iv = var37;
            $this$cache$iv.updateRememberedValue(value$iv);
            var37 = (Function0)value$iv;
         }

         Function0 var8 = var37;
         ComposerKt.sourceInformationMarkerEnd($composer);
         SkikoMenu_skikoKt.DropdownMenuItem(var10000, var8, null, null, null, false, null, null, null, $composer, 6, 508);
         var10000 = ComposableSingletons$DesktopAppleArtistUiKt.INSTANCE.getLambda$1860715277$desktopApp();
         ComposerKt.sourceInformationMarkerStart($composer, 799766097, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
         $this$cache$iv = $composer;
         invalid$iv = $composer.changed($onShuffle);
         $i$f$cache = 0;
         it$iv = $this$cache$iv.rememberedValue();
         var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var37 = (Function0)it$iv;
         } else {
            Function2 var33 = var10000;
            int var29/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$6$3$2 */ = 0;
            var37 = DesktopAppleArtistUiKt::DesktopAppleArtistHeader$lambda$7$0$5$2$1$0;
            var10000 = var33;
            Object value$iv = var37;
            $this$cache$iv.updateRememberedValue(value$iv);
            var37 = (Function0)value$iv;
         }

         var8 = var37;
         ComposerKt.sourceInformationMarkerEnd($composer);
         SkikoMenu_skikoKt.DropdownMenuItem(var10000, var8, null, null, null, false, null, null, null, $composer, 6, 508);
         if ($onToggleFavourite == null) {
            $composer.startReplaceGroup(-976705490);
            $composer.endReplaceGroup();
         } else {
            $composer.startReplaceGroup(-976965921);
            ComposerKt.sourceInformation($composer, "170@8116L149,170@8277L37,170@8092L223");
            var10000 = ComposableLambdaKt.rememberComposableLambda(
               -207036055, true, DesktopAppleArtistUiKt::DesktopAppleArtistHeader$lambda$7$0$5$2$2, $composer, 54
            );
            ComposerKt.sourceInformationMarkerStart($composer, 799775481, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
            $this$cache$iv = $composer;
            invalid$iv = $composer.changed($onToggleFavourite);
            $i$f$cache = 0;
            it$iv = $this$cache$iv.rememberedValue();
            var13/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var37 = (Function0)it$iv;
            } else {
               Function2 var34 = var10000;
               int var30/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$6$3$4 */ = 0;
               var37 = DesktopAppleArtistUiKt::DesktopAppleArtistHeader$lambda$7$0$5$2$3$0;
               var10000 = var34;
               Object value$iv = var37;
               $this$cache$iv.updateRememberedValue(value$iv);
               var37 = (Function0)value$iv;
            }

            var8 = var37;
            ComposerKt.sourceInformationMarkerEnd($composer);
            SkikoMenu_skikoKt.DropdownMenuItem(var10000, var8, null, null, null, false, null, null, null, $composer, 6, 508);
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

   private static final Unit DesktopAppleArtistHeader$lambda$7$0$6$3$1$0(GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setCompositingStrategy_aDBOjCE/* $VF was: setCompositingStrategy-aDBOjCE */(
         CompositingStrategy.Companion.getOffscreen__NrFUSI/* $VF was: getOffscreen--NrFUSI */()
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleArtistHeader$lambda$7$0$6$3$2$0(long $controlColor, DrawScope $this$Canvas) {
      Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
      DrawScope.drawCircle_VaOC9Bg$default/* $VF was: drawCircle-VaOC9Bg$default */($this$Canvas, $controlColor, 0.0F, 0L, 0.0F, null, null, 0, 126, null);
      Path var4 = SkiaBackedPath_skikoKt.Path();
      Path $this$DesktopAppleArtistHeader_u24lambda_u247_u240_u246_u243_u242_u240_u240 = var4;
      int var6/* $VF was: $i$a$-apply-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$7$2$3$1$triangle$1 */ = 0;
      long var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      int var9/* $VF was: $i$f$getWidth-impl */ = 0;
      long value$iv$iv = var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
      int $i$f$unpackFloat1 = 0;
      int bits$iv$iv$iv = (int)(value$iv$iv >> 32);
      int $i$f$floatFromBits = 0;
      float var10001 = Float.intBitsToFloat(bits$iv$iv$iv) * 0.41F;
      var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      var9/* $VF was: $i$f$getWidth-impl */ = 0;
      value$iv$iv = var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
      $i$f$unpackFloat1 = 0;
      bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
      $i$f$floatFromBits = 0;
      $this$DesktopAppleArtistHeader_u24lambda_u247_u240_u246_u243_u242_u240_u240.moveTo(var10001, Float.intBitsToFloat(bits$iv$iv$iv) * 0.29F);
      var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      var9/* $VF was: $i$f$getWidth-impl */ = 0;
      value$iv$iv = var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
      $i$f$unpackFloat1 = 0;
      bits$iv$iv$iv = (int)(value$iv$iv >> 32);
      $i$f$floatFromBits = 0;
      var10001 = Float.intBitsToFloat(bits$iv$iv$iv) * 0.73F;
      var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      var9/* $VF was: $i$f$getWidth-impl */ = 0;
      value$iv$iv = var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
      $i$f$unpackFloat1 = 0;
      bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
      $i$f$floatFromBits = 0;
      $this$DesktopAppleArtistHeader_u24lambda_u247_u240_u246_u243_u242_u240_u240.lineTo(var10001, Float.intBitsToFloat(bits$iv$iv$iv) * 0.5F);
      var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      var9/* $VF was: $i$f$getWidth-impl */ = 0;
      value$iv$iv = var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
      $i$f$unpackFloat1 = 0;
      bits$iv$iv$iv = (int)(value$iv$iv >> 32);
      $i$f$floatFromBits = 0;
      var10001 = Float.intBitsToFloat(bits$iv$iv$iv) * 0.41F;
      var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      var9/* $VF was: $i$f$getWidth-impl */ = 0;
      value$iv$iv = var7/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
      $i$f$unpackFloat1 = 0;
      bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
      $i$f$floatFromBits = 0;
      $this$DesktopAppleArtistHeader_u24lambda_u247_u240_u246_u243_u242_u240_u240.lineTo(var10001, Float.intBitsToFloat(bits$iv$iv$iv) * 0.71F);
      $this$DesktopAppleArtistHeader_u24lambda_u247_u240_u246_u243_u242_u240_u240.close();
      Path triangle = var4;
      DrawScope.drawPath_LG529CI$default/* $VF was: drawPath-LG529CI$default */(
         $this$Canvas,
         triangle,
         Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */(),
         0.0F,
         null,
         null,
         BlendMode.Companion.getClear_0nO6VwU/* $VF was: getClear-0nO6VwU */(),
         28,
         null
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleArtistHeader$lambda$7$0$6$3$3$0(Function0 $onToggleFavourite) {
      if ($onToggleFavourite != null) {
         $onToggleFavourite.invoke();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = -1649884222, startOffset = 10975, endOffset = 11104)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleArtistHeader$lambda$7$0$6$3$0(long $controlColor, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C211@11001L81:DesktopAppleArtistUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1649884222,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleArtistHeader.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleArtistUi.kt:211)"
            );
         }

         long var4 = TextUnitKt.getSp(20);
         FontWeight var6 = FontWeight.Companion.getMedium();
         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            "i", null, $controlColor, null, var4, null, var6, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, $composer, 1597446, 0, 262058
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 181472505, startOffset = 11973, endOffset = 12158)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleArtistHeader$lambda$7$0$6$3$4(Boolean $favourite, long $controlColor, Composer $composer, int $changed) {
      ComposerKt.sourceInformation($composer, "C226@11999L137:DesktopAppleArtistUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               181472505,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleArtistHeader.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleArtistUi.kt:226)"
            );
         }

         ImageVector var5 = Intrinsics.areEqual($favourite, true) ? BitChordIcons.INSTANCE.getStarFilled() : BitChordIcons.INSTANCE.getStar();
         Modifier var10000 = Modifier.Companion;
         int $this$dp$iv = 19;
         int $i$f$getDp = 0;
         Modifier var6 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var10000, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv));
         IconKt.Icon_ww6aTOc/* $VF was: Icon-ww6aTOc */(var5, null, var6, $controlColor, $composer, 432, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Result<ImageBitmap> DesktopAppleArtistHeader$lambda$7$0$6$1(State<? extends Result<? extends ImageBitmap>> $signature$delegate) {
      State $this$getValue$iv = $signature$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Result<ImageBitmap>)$this$getValue$iv.getValue();
   }

   private static final Result<ImageBitmap> DesktopAppleArtistHeader$lambda$1(State<? extends Result<? extends ImageBitmap>> $heroResult$delegate) {
      State $this$getValue$iv = $heroResult$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Result<ImageBitmap>)$this$getValue$iv.getValue();
   }

   private static final Result<ImageBitmap> DesktopAppleArtistHeader$lambda$2(State<? extends Result<? extends ImageBitmap>> $logoResult$delegate) {
      State $this$getValue$iv = $logoResult$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Result<ImageBitmap>)$this$getValue$iv.getValue();
   }

   private static final Result<ImageBitmap> DesktopAppleArtistHeader$lambda$3(State<? extends Result<? extends ImageBitmap>> $portraitResult$delegate) {
      State $this$getValue$iv = $portraitResult$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Result<ImageBitmap>)$this$getValue$iv.getValue();
   }

   private static final boolean DesktopAppleArtistHeader$lambda$5(MutableState<Boolean> $menu$delegate) {
      State $this$getValue$iv = $menu$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopAppleArtistHeader$lambda$6(MutableState<Boolean> $menu$delegate, boolean var1) {
      MutableState $this$setValue$iv = $menu$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   @FunctionKeyMeta(key = 2133668026, startOffset = 4674, endOffset = 12206)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleArtistHeader$lambda$7(
      DesktopAppleArtistArt $art,
      long $background,
      ImageBitmap $hero,
      ImageBitmap $portrait,
      final String $name,
      MutableState $menu$delegate,
      Function0 $onPlay,
      Function0 $onShuffle,
      Function0 $onToggleFavourite,
      Boolean $favourite,
      ImageBitmap $logo,
      State $logoResult$delegate,
      Function0 $onInfo,
      long $controlColor,
      BoxWithConstraintsScope $this$BoxWithConstraints,
      Composer $composer,
      int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C119@4960L7240:DesktopAppleArtistUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2133668026, $dirty, -1, "com.music.bitchord.desktop.DesktopAppleArtistHeader.<anonymous> (DesktopAppleArtistUi.kt:113)");
         }

         float headerWidth = $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */();
         int $this$dp$iv = 650;
         int $i$f$getDp = 0;
         boolean compact = Dp.compareTo_0680j_4/* $VF was: compareTo-0680j_4 */(headerWidth, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv))
            < 0;
         boolean circular = ($art != null ? $art.getPortraitUrl() : null) != null;
         float var10000;
         if (circular) {
            if (compact) {
               int $this$dp$ivx = 400;
               int $i$f$getDpx = 0;
               var10000 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
            } else {
               int $this$dp$ivx = 486;
               int $i$f$getDpx = 0;
               var10000 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
            }
         } else {
            float var148 = headerWidth;
            float other$iv = 2.119F;
            int var26/* $VF was: $i$f$div-u2uoSUM */ = 0;
            Dp var384 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var148 / other$iv));
            int $this$dp$ivx = 470;
            int $i$f$getDpx = 0;
            Dp var10001 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx));
            int $this$dp$ivxx = 705;
            int $i$f$getDpxx = 0;
            var10000 = RangesKt.coerceIn(
                  var384, var10001, Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx))
               )
               .unbox_impl/* $VF was: unbox-impl */();
         }

         float headerHeight = var10000;
         Modifier var385 = BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
            SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0F, 1, null), headerHeight),
            $background,
            null,
            2,
            null
         );
         int $this$dp$ivx = 0;
         int $i$f$getDpx = 0;
         Modifier var152 = ClipKt.clip(
            var385,
            RoundedCornerShapeKt.RoundedCornerShape_0680j_4/* $VF was: RoundedCornerShape-0680j_4 */(
               Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx)
            )
         );
         Composer $composer$iv = $composer;
         int $changed$iv = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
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
         int var44/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$ivx = $composer$iv$iv$iv;
         int var47/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$ivx;
         BoxScope $this$DesktopAppleArtistHeader_u24lambda_u247_u240 = BoxScopeInstance.INSTANCE;
         int var51/* $VF was: $i$a$-Box-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, -1647191877, "C162@7414L955,174@8382L3808:DesktopAppleArtistUi.kt#crriy5");
         if (circular) {
            $composerx.startReplaceGroup(-1647378653);
            ComposerKt.sourceInformation($composerx, "124@5298L136");
            if ($hero == null) {
               $composerx.startReplaceGroup(-1647369540);
               $composerx.endReplaceGroup();
               var10000 = null;
            } else {
               $composerx.startReplaceGroup(-1647369539);
               ComposerKt.sourceInformation($composerx, "*122@5211L17,122@5142L121");
               ImageBitmap var164 = $hero;
               ImageBitmap it = var164;
               int var181/* $VF was: $i$a$-let-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$1 */ = 0;
               ImageBitmap var395 = it;
               Object var423 = null;
               Modifier var436 = $this$DesktopAppleArtistHeader_u24lambda_u247_u240.matchParentSize(Modifier.Companion);
               int $this$dp$ivxx = 80;
               int $i$f$getDpxx = 0;
               var436 = BlurKt.blur_F8QBwvs$default/* $VF was: blur-F8QBwvs$default */(
                  var436, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), null, 2, null
               );
               ComposerKt.sourceInformationMarkerStart($composerx, 595064593, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
               Composer var199 = $composerx;
               boolean invalid$iv = false;
               int $i$f$cache = 0;
               Object it$iv = var199.rememberedValue();
               int var219/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var446;
               if (it$iv == Composer.Companion.getEmpty()) {
                  Modifier var225 = var436;
                  Object var231 = null;
                  ImageBitmap var234 = it;
                  int var64/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$1$1 */ = 0;
                  Function1 materialized$iv$ivx = DesktopAppleArtistUiKt::DesktopAppleArtistHeader$lambda$7$0$0$0$0;
                  var395 = var234;
                  var423 = var231;
                  var436 = var225;
                  Object value$iv = materialized$iv$ivx;
                  var199.updateRememberedValue(value$iv);
                  var446 = value$iv;
               } else {
                  var446 = it$iv;
               }

               Function1 var190 = (Function1)var446;
               ComposerKt.sourceInformationMarkerEnd($composerx);
               ImageKt.Image_5h_nEew/* $VF was: Image-5h-nEew */(
                  var395,
                  (String)var423,
                  GraphicsLayerModifierKt.graphicsLayer(var436, var190),
                  null,
                  ContentScale.Companion.getCrop(),
                  0.0F,
                  null,
                  0,
                  $composerx,
                  24624,
                  232
               );
               $composerx.endReplaceGroup();
            }

            Modifier var396 = $this$DesktopAppleArtistHeader_u24lambda_u247_u240.matchParentSize(Modifier.Companion);
            Companion var424 = Brush.Companion;
            Color[] var165 = new Color[]{
               Color.box_impl/* $VF was: box-impl */(
                  Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */($background, 0.3F, 0.0F, 0.0F, 0.0F, 14, null)
               ),
               Color.box_impl/* $VF was: box-impl */(
                  Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */($background, 0.8F, 0.0F, 0.0F, 0.0F, 14, null)
               )
            };
            BoxKt.Box(
               BackgroundKt.background$default(
                  var396,
                  Companion.verticalGradient_8A_3gB4$default/* $VF was: verticalGradient-8A-3gB4$default */(
                     var424, CollectionsKt.listOf(var165), 0.0F, 0.0F, 0, 14, null
                  ),
                  null,
                  0.0F,
                  6,
                  null
               ),
               $composerx,
               0
            );
            if ($portrait == null) {
               $composerx.startReplaceGroup(-1647024479);
               $composerx.endReplaceGroup();
               var10000 = null;
            } else {
               $composerx.startReplaceGroup(-1647024478);
               ComposerKt.sourceInformation($composerx, "*126@5487L212");
               ImageBitmap var166 = $portrait;
               ImageBitmap it = var166;
               int var182/* $VF was: $i$a$-let-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$2 */ = 0;
               Modifier var438 = $this$DesktopAppleArtistHeader_u24lambda_u247_u240.align(Modifier.Companion, Alignment.Companion.getTopCenter());
               float var452;
               if (compact) {
                  int $this$dp$ivxx = 40;
                  int $i$f$getDpxx = 0;
                  var452 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
               } else {
                  int $this$dp$ivxx = 94;
                  int $i$f$getDpxx = 0;
                  var452 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
               }

               var438 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(var438, 0.0F, var452, 0.0F, 0.0F, 13, null);
               float var447;
               if (compact) {
                  int $this$dp$ivxx = 174;
                  int $i$f$getDpxx = 0;
                  var447 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
               } else {
                  int $this$dp$ivxx = 190;
                  int $i$f$getDpxx = 0;
                  var447 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
               }

               ImageKt.Image_5h_nEew/* $VF was: Image-5h-nEew */(
                  it,
                  $name,
                  ClipKt.clip(SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var438, var447), RoundedCornerShapeKt.getCircleShape()),
                  null,
                  ContentScale.Companion.getCrop(),
                  0.0F,
                  null,
                  0,
                  $composerx,
                  24576,
                  232
               );
               $composerx.endReplaceGroup();
            }

            $composerx.endReplaceGroup();
         } else {
            $composerx.startReplaceGroup(-1646707038);
            ComposerKt.sourceInformation($composerx, "155@7092L295");
            if ($hero == null) {
               $composerx.startReplaceGroup(-1646731157);
               $composerx.endReplaceGroup();
               var10000 = null;
            } else {
               $composerx.startReplaceGroup(-1646731156);
               ComposerKt.sourceInformation($composerx, "*130@5767L110");
               ImageBitmap modifier$iv = $hero;
               ImageBitmap it = modifier$iv;
               int var53/* $VF was: $i$a$-let-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$3 */ = 0;
               ImageKt.Image_5h_nEew/* $VF was: Image-5h-nEew */(
                  it,
                  null,
                  $this$DesktopAppleArtistHeader_u24lambda_u247_u240.matchParentSize(Modifier.Companion),
                  Alignment.Companion.getTopCenter(),
                  ContentScale.Companion.getCrop(),
                  0.0F,
                  null,
                  0,
                  $composerx,
                  27696,
                  224
               );
               $composerx.endReplaceGroup();
            }

            label264: {
               if ($art != null) {
                  String var160 = $art.getWideVideoUrl();
                  var387 = var160;
                  if (var160 != null) {
                     break label264;
                  }
               }

               var387 = $art != null ? $art.getSquareVideoUrl() : null;
            }

            String video = var387;
            if (video != null) {
               Modifier var417;
               boolean var10002;
               Object var10003;
               String var10004;
               label257: {
                  $composerx.startReplaceGroup(-1646502686);
                  ComposerKt.sourceInformation($composerx, "133@6006L312");
                  var388 = video;
                  var417 = $this$DesktopAppleArtistHeader_u24lambda_u247_u240.matchParentSize(Modifier.Companion);
                  var10002 = false;
                  var10003 = null;
                  if ($art != null) {
                     String var161 = $art.getSquareVideoUrl();
                     if (var161 != null) {
                        String var174 = var161;
                        String $composer$ivxx = var174;
                        Object var67 = null;
                        boolean var68 = false;
                        Modifier var69 = var417;
                        String var70 = video;
                        int var55/* $VF was: $i$a$-takeIf-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$4 */ = 0;
                        boolean var71 = !Intrinsics.areEqual($composer$ivxx, video);
                        var388 = var70;
                        var417 = var69;
                        var10002 = var68;
                        var10003 = var67;
                        var10004 = var71 ? var174 : null;
                        break label257;
                     }
                  }

                  var10004 = null;
               }

               DesktopCanvasKt.DesktopCanvasView(var388, var417, var10002, (ContentScale)var10003, var10004, 1280, false, $composerx, 1769472, 12);
               $composerx.endReplaceGroup();
            } else {
               $composerx.startReplaceGroup(-1646164414);
               $composerx.endReplaceGroup();
            }

            if ($hero == null) {
               $composerx.startReplaceGroup(-1646119403);
               $composerx.endReplaceGroup();
               var10000 = null;
            } else {
               $composerx.startReplaceGroup(-1646119402);
               ComposerKt.sourceInformation($composerx, "*145@6534L55,146@6635L243,142@6395L662");
               ImageBitmap var162 = $hero;
               ImageBitmap bitmap = var162;
               int var180/* $VF was: $i$a$-let-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$5 */ = 0;
               Modifier var390 = $this$DesktopAppleArtistHeader_u24lambda_u247_u240.matchParentSize(Modifier.Companion);
               ComposerKt.sourceInformationMarkerStart($composerx, -1850370377, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
               Composer var185 = $composerx;
               boolean invalid$iv = false;
               int $i$f$cache = 0;
               Object it$iv = var185.rememberedValue();
               int var59/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var419;
               if (it$iv == Composer.Companion.getEmpty()) {
                  Modifier $composer$iv$ivx = var390;
                  int var61/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$5$1 */ = 0;
                  var419 = DesktopAppleArtistUiKt::DesktopAppleArtistHeader$lambda$7$0$4$0$0;
                  var390 = $composer$iv$ivx;
                  Object value$iv = var419;
                  var185.updateRememberedValue(value$iv);
                  var419 = (Function1)value$iv;
               } else {
                  var419 = (Function1)it$iv;
               }

               Function1 $i$f$Layoutx = var419;
               ComposerKt.sourceInformationMarkerEnd($composerx);
               Modifier var391 = GraphicsLayerModifierKt.graphicsLayer(var390, $i$f$Layoutx);
               ComposerKt.sourceInformationMarkerStart($composerx, -1850366957, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
               var185 = $composerx;
               invalid$iv = false;
               $i$f$cache = 0;
               it$iv = var185.rememberedValue();
               var59/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               if (it$iv == Composer.Companion.getEmpty()) {
                  Modifier var218 = var391;
                  int var223/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$5$2 */ = 0;
                  var419 = DesktopAppleArtistUiKt::DesktopAppleArtistHeader$lambda$7$0$4$1$0;
                  var391 = var218;
                  Object value$iv = var419;
                  var185.updateRememberedValue(value$iv);
                  var419 = (Function1)value$iv;
               } else {
                  var419 = (Function1)it$iv;
               }

               $i$f$Layoutx = var419;
               ComposerKt.sourceInformationMarkerEnd($composerx);
               Modifier var392 = DrawModifierKt.drawWithContent(var391, $i$f$Layoutx);
               int $this$dp$ivxx = 30;
               int $i$f$getDpxx = 0;
               Modifier compositeKeyHash$iv$ivx = BlurKt.blur_F8QBwvs$default/* $VF was: blur-F8QBwvs$default */(
                  var392, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), null, 2, null
               );
               ContentScale var230 = ContentScale.Companion.getCrop();
               Alignment var188 = Alignment.Companion.getTopCenter();
               ImageKt.Image_5h_nEew/* $VF was: Image-5h-nEew */(bitmap, null, compositeKeyHash$iv$ivx, var188, var230, 0.0F, null, 0, $composerx, 27696, 224);
               $composerx.endReplaceGroup();
            }

            Modifier var393 = $this$DesktopAppleArtistHeader_u24lambda_u247_u240.matchParentSize(Modifier.Companion);
            Companion var422 = Brush.Companion;
            Pair[] var163 = new Pair[]{
               TuplesKt.to(0.0F, Color.box_impl/* $VF was: box-impl */(Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */())),
               TuplesKt.to(0.64F, Color.box_impl/* $VF was: box-impl */(Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */())),
               TuplesKt.to(
                  0.8F,
                  Color.box_impl/* $VF was: box-impl */(
                     Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */($background, 0.1F, 0.0F, 0.0F, 0.0F, 14, null)
                  )
               ),
               TuplesKt.to(
                  1.0F,
                  Color.box_impl/* $VF was: box-impl */(
                     Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */($background, 0.92F, 0.0F, 0.0F, 0.0F, 14, null)
                  )
               )
            };
            BoxKt.Box(
               BackgroundKt.background$default(
                  var393,
                  Companion.verticalGradient_8A_3gB4$default/* $VF was: verticalGradient-8A-3gB4$default */(var422, var163, 0.0F, 0.0F, 0, 14, null),
                  null,
                  0.0F,
                  6,
                  null
               ),
               $composerx,
               0
            );
            $composerx.endReplaceGroup();
         }

         Modifier var398 = $this$DesktopAppleArtistHeader_u24lambda_u247_u240.align(Modifier.Companion, Alignment.Companion.getTopEnd());
         int $this$dp$ivxx = 11;
         int $i$f$getDpxx = 0;
         float var440 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
         $this$dp$ivxx = 12;
         $i$f$getDpxx = 0;
         Modifier var245 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var398, 0.0F, var440, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 0.0F, 9, null
         );
         Composer var183 = $composerx;
         int $changed$ivxx = 0;
         int $i$f$Boxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var183, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$ivx = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$ivx = false;
         MeasurePolicy measurePolicy$ivx = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, propagateMinConstraints$ivx);
         Modifier var212 = var245;
         MeasurePolicy var216 = measurePolicy$ivx;
         Composer var220 = var183;
         int var226 = 112 & $changed$ivxx << 3;
         int $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(var220, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var220, 0));
         CompositionLocalMap localMap$iv$ivx = var220.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivx = ComposedModifierKt.materializeModifier(var220, var212);
         Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$ivx = var220;
         int $changed$iv$iv$ivx = 6 | 896 & var226 << 6;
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
         int var77/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, var216, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, localMap$iv$ivx, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivx, compositeKeyHash$iv$ivx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, materialized$iv$ivx, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivxxx = 14 & $changed$iv$iv$ivx >> 6;
         Composer $composer$ivxx = $composer$iv$iv$ivx;
         int var80/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxx, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedxx = 6 | 112 & $changed$ivxx >> 6;
         Composer $composerxx = $composer$ivxx;
         BoxScope $this$DesktopAppleArtistHeader_u24lambda_u247_u240_u245 = BoxScopeInstance.INSTANCE;
         int var84/* $VF was: $i$a$-Box-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$6 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerxx, -1793424182, "C163@7551L15,163@7504L191,166@7738L16,166@7756L599,166@7712L643:DesktopAppleArtistUi.kt#crriy5"
         );
         byte var399 = 30;
         String var425 = "More";
         boolean var441 = false;
         ComposerKt.sourceInformationMarkerStart($composerxx, -2136061707, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
         Composer mark = $composerxx;
         final boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = mark.rememberedValue();
         int var89/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var448;
         if (it$iv == Composer.Companion.getEmpty()) {
            boolean $composer$ivxxx = false;
            String $changed$ivxxxx = "More";
            byte var92 = 30;
            int var93/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$6$1 */ = 0;
            Function0 var94 = DesktopAppleArtistUiKt::DesktopAppleArtistHeader$lambda$7$0$5$0$0;
            var399 = var92;
            var425 = $changed$ivxxxx;
            var441 = $composer$ivxxx;
            Object value$iv = var94;
            mark.updateRememberedValue(value$iv);
            var448 = value$iv;
         } else {
            var448 = it$iv;
         }

         Function0 var96 = (Function0)var448;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         DesktopAppleArtistButton(
            var399, var425, var441, var96, ComposableSingletons$DesktopAppleArtistUiKt.INSTANCE.getLambda$1968359918$desktopApp(), $composerxx, 27702, 4
         );
         boolean var400 = DesktopAppleArtistHeader$lambda$5($menu$delegate);
         ComposerKt.sourceInformationMarkerStart($composerxx, -2136055722, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
         mark = $composerxx;
         invalid$iv = false;
         $i$f$cache = 0;
         it$iv = mark.rememberedValue();
         var89/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var426;
         if (it$iv == Composer.Companion.getEmpty()) {
            boolean var310 = var400;
            int var312/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$6$2 */ = 0;
            Function0 var303 = DesktopAppleArtistUiKt::DesktopAppleArtistHeader$lambda$7$0$5$1$0;
            var400 = var310;
            Object value$iv = var303;
            mark.updateRememberedValue(value$iv);
            var426 = value$iv;
         } else {
            var426 = it$iv;
         }

         var96 = (Function0)var426;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         DesktopSurfacesKt.DesktopDropdownMenu(
            var400,
            var96,
            null,
            ComposableLambdaKt.rememberComposableLambda(1314797236, true, DesktopAppleArtistUiKt::DesktopAppleArtistHeader$lambda$7$0$5$2, $composerxx, 54),
            $composerxx,
            3120,
            4
         );
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var220);
         ComposerKt.sourceInformationMarkerEnd(var183);
         Modifier var401 = $this$DesktopAppleArtistHeader_u24lambda_u247_u240.align(Modifier.Companion, Alignment.Companion.getBottomCenter());
         $this$dp$ivxx = 40;
         $i$f$getDpxx = 0;
         float var427 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
         $this$dp$ivxx = 40;
         $i$f$getDpxx = 0;
         float var449 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx);
         $this$dp$ivxx = 23;
         $i$f$getDpxx = 0;
         Modifier var249 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var401, var427, 0.0F, var449, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxx), 2, null
         );
         Horizontal var179 = Alignment.Companion.getCenterHorizontally();
         var183 = $composerx;
         short var196 = 384;
         $i$f$Boxx = 0;
         ComposerKt.sourceInformationMarkerStart(
            var183, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         measurePolicy$ivx = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, var179, var183, 14 & var196 >> 3 | 112 & var196 >> 3);
         var212 = var249;
         var216 = measurePolicy$ivx;
         var220 = var183;
         var226 = 112 & var196 << 3;
         $i$f$Layoutx = 0;
         ComposerKt.sourceInformationMarkerStart(var220, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         compositeKeyHash$iv$ivx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var220, 0));
         localMap$iv$ivx = var220.getCurrentCompositionLocalMap();
         materialized$iv$ivx = ComposedModifierKt.materializeModifier(var220, var212);
         factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
         $composer$iv$iv$ivx = var220;
         $changed$iv$iv$ivx = 6 | 896 & var226 << 6;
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

         label245: {
            $this$Layout_u24lambda_u240$iv$ivx = Updater.constructor_impl/* $VF was: constructor-impl */($composer$iv$iv$ivx);
            var77/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivx */ = 0;
            Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivx, var216, ComposeUiNode.Companion.getSetMeasurePolicy());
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
            $composer$ivxx = $composer$iv$iv$ivx;
            var80/* $VF was: $i$a$-Layout-BoxKt$Box$1$ivx */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            $changedxx = 6 | 112 & var196 >> 6;
            $composerxx = $composer$ivxx;
            ColumnScope $this$DesktopAppleArtistHeader_u24lambda_u247_u240_u246 = ColumnScopeInstance.INSTANCE;
            var84/* $VF was: $i$a$-Box-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$6 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, 1181771923, "C180@8796L133,180@8735L194,209@10748L1428:DesktopAppleArtistUi.kt#crriy5");
            mark = $logo;
            if (($art != null ? $art.getLogoUrl() : null) != null) {
               Result var402 = DesktopAppleArtistHeader$lambda$2($logoResult$delegate);
               if (var402 != null ? !Result.isFailure_impl/* $VF was: isFailure-impl */(var402.unbox_impl/* $VF was: unbox-impl */()) : true) {
                  var403 = false;
                  break label245;
               }
            }

            var403 = true;
         }

         invalid$iv = var403;
         Result var404 = null;
         String var428 = $name;
         Boolean var442 = invalid$iv;
         ComposerKt.sourceInformationMarkerStart($composerxx, 1285050555, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
         Composer var268 = $composerxx;
         it$iv = $composerxx.changed(invalid$iv) | $composerxx.changed($name);
         var89/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object it$ivx = var268.rememberedValue();
         int var304/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         Object var450;
         if (!it$iv && it$ivx != Composer.Companion.getEmpty()) {
            var450 = it$ivx;
         } else {
            Boolean var311 = var442;
            String var313 = $name;
            Object var314 = null;
            int var316/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$7$signature$2 */ = 0;
            Function2 var320 = (Function2)(new Function2<ProduceStateScope<Result<? extends ImageBitmap>>, Continuation<? super Unit>, Object>(null) {
               Object L$1;
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  ProduceStateScope var5;
                  Result var8;
                  label18: {
                     ProduceStateScope $this$produceState = (ProduceStateScope)this.L$0;
                     Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     ProduceStateScope var3x;
                     Object var10000x;
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           var5 = $this$produceState;
                           if (!invalid$iv) {
                              var8 = null;
                              break label18;
                           }

                           var3x = $this$produceState;
                           var10000x = DesktopArtistSignatures.INSTANCE;
                           String var10001 = $name;
                           Continuation var10002 = this;
                           this.L$0 = SpillingKt.nullOutSpilledVariable($this$produceState);
                           this.L$1 = var3x;
                           this.label = 1;
                           var10000x = (DesktopArtistSignatures)var10000x.signatureFor(var10001, var10002);
                           if (var10000x == var4) {
                              return var4;
                           }
                           break;
                        case 1:
                           var3x = (ProduceStateScope)this.L$1;
                           ResultKt.throwOnFailure($result);
                           var10000x = (DesktopArtistSignatures)$result;
                           break;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var5 = var3x;
                     var8 = Result.box_impl/* $VF was: box-impl */(Result.constructor_impl/* $VF was: constructor-impl */(var10000x));
                  }

                  var5.setValue(var8);
                  return Unit.INSTANCE;
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  Function2 var3 = new <anonymous constructor>((boolean)$completion);
                  var3.L$0 = value;
                  return (Continuation<Unit>)var3;
               }

               public final Object invoke(ProduceStateScope<Result<ImageBitmap>> p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            });
            var404 = (Result)var314;
            var428 = var313;
            var442 = var311;
            Object value$iv = var320;
            var268.updateRememberedValue(value$iv);
            var450 = value$iv;
         }

         Function2 ink = (Function2)var450;
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         State signature$delegate = SnapshotStateKt.produceState(var404, var428, var442, ink, $composerxx, 6);
         var404 = DesktopAppleArtistHeader$lambda$7$0$6$1(signature$delegate);
         ImageBitmap var406;
         if (var404 != null) {
            it$iv = var404.unbox_impl/* $VF was: unbox-impl */();
            var406 = (ImageBitmap)(Result.isFailure_impl/* $VF was: isFailure-impl */(it$iv) ? null : it$iv);
         } else {
            var406 = null;
         }

         ImageBitmap inkx = var406;
         if (mark != null) {
            $composerxx.startReplaceGroup(1182081581);
            ComposerKt.sourceInformation($composerxx, "187@9186L96");
            float aspect = (float)mark.getWidth() / mark.getHeight();
            float var287 = headerWidth;
            it$ivx = 0.45F;
            var304/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            Dp var411 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var287 * it$ivx));
            var89/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 282;
            it$ivx = 0;
            Dp var430 = Dp.box_impl/* $VF was: box-impl */(
               Dp.constructor_impl/* $VF was: constructor-impl */(var89/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */)
            );
            var89/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 94;
            it$ivx = 0;
            float var290 = Dp.constructor_impl/* $VF was: constructor-impl */(var89/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */);
            it$ivx = aspect;
            var304/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            it$iv = ComparisonsKt.minOf(var411, var430, Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var290 * it$ivx)))
               .unbox_impl/* $VF was: unbox-impl */();
            Modifier var444 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, (float)it$iv);
            float var291 = (float)it$iv;
            it$ivx = aspect;
            var304/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
            ImageKt.Image_5h_nEew/* $VF was: Image-5h-nEew */(
               mark,
               $name,
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var444, Dp.constructor_impl/* $VF was: constructor-impl */(var291 / it$ivx)),
               null,
               ContentScale.Companion.getFit(),
               0.0F,
               null,
               0,
               $composerxx,
               24576,
               232
            );
            $composerxx.endReplaceGroup();
         } else if (invalid$iv && inkx != null) {
            $composerxx.startReplaceGroup(1182428688);
            ComposerKt.sourceInformation($composerxx, "191@9560L844");
            Horizontal var286 = Alignment.Companion.getCenterHorizontally();
            it$ivx = $composerxx;
            var304/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 384;
            int $i$f$Column = 0;
            ComposerKt.sourceInformationMarkerStart(
               (Composer)it$ivx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
            );
            Modifier modifier$iv = Modifier.Companion;
            Vertical verticalArrangement$ivx = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$ivxx = ColumnKt.columnMeasurePolicy(
               verticalArrangement$ivx,
               var286,
               (Composer)it$ivx,
               14 & var304/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ >> 3 | 112 & var304/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ >> 3
            );
            Modifier modifier$iv$ivx = modifier$iv;
            MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivxx;
            Composer $composer$iv$ivx = (Composer)it$ivx;
            int $changed$iv$ivx = 112 & var304/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ << 3;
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
            int var113/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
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
            int $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
            Composer $composer$ivxxx = $composer$iv$iv$ivxx;
            int var116/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int $changedxxx = 6 | 112 & var304/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ >> 6;
            Composer $composerxxx = $composer$ivxxx;
            ColumnScope $this$DesktopAppleArtistHeader_u24lambda_u247_u240_u246_u242 = ColumnScopeInstance.INSTANCE;
            int var120/* $VF was: $i$a$-Column-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$7$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxxx, -675276590, "C194@9802L185,196@10012L370:DesktopAppleArtistUi.kt#crriy5");
            float aspect = (float)inkx.getWidth() / inkx.getHeight();
            float $this$cache$iv = headerWidth;
            float other$iv = 0.5F;
            int var124/* $VF was: $i$f$times-u2uoSUM */ = 0;
            Dp var408 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */($this$cache$iv * other$iv));
            int $this$dp$ivxxx = 320;
            int $i$f$getDpxxx = 0;
            Dp var429 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
            int $this$dp$ivxxxx = 110;
            int $i$f$getDpxxxx = 0;
            $this$cache$iv = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx);
            other$iv = aspect;
            var124/* $VF was: $i$f$times-u2uoSUM */ = 0;
            float width = ComparisonsKt.minOf(
                  var408, var429, Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */($this$cache$iv * other$iv))
               )
               .unbox_impl/* $VF was: unbox-impl */();
            Modifier var443 = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, width);
            $this$cache$iv = width;
            other$iv = aspect;
            var124/* $VF was: $i$f$times-u2uoSUM */ = 0;
            ImageKt.Image_5h_nEew/* $VF was: Image-5h-nEew */(
               inkx,
               $name,
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var443, Dp.constructor_impl/* $VF was: constructor-impl */($this$cache$iv / other$iv)),
               null,
               ContentScale.Companion.getFit(),
               0.0F,
               ColorFilter.Companion
                  .tint_xETnrds/* $VF was: tint-xETnrds */(
                     Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), BlendMode.Companion.getSrcIn_0nO6VwU/* $VF was: getSrcIn-0nO6VwU */()
                  ),
               0,
               $composerxxx,
               24576,
               168
            );
            DesktopStrings var409 = DesktopStrings.INSTANCE;
            Object[] var363 = new Object[]{$name};
            String var354 = var409.format("d_signed_by", var363, "Signed by %1$s");
            long var126 = Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */(), 0.78F, 0.0F, 0.0F, 0.0F, 14, null
            );
            long var128 = TextUnitKt.getSp(12);
            long var130 = TextUnitKt.getSp(0.5);
            Modifier var410 = Modifier.Companion;
            int $this$dp$ivxxxxx = 10;
            int $i$f$getDpxxxxx = 0;
            Modifier var134 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
               var410, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxxx), 0.0F, 0.0F, 13, null
            );
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var354, var134, var126, null, var128, null, null, null, var130, null, null, 0L, 0, false, 0, 0, null, null, $composerxxx, 100688304, 0, 261864
            );
            ComposerKt.sourceInformationMarkerEnd($composerxxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
            $composer$iv$iv$ivxx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivxx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd((Composer)it$ivx);
            $composerxx.endReplaceGroup();
         } else if (invalid$iv && DesktopAppleArtistHeader$lambda$7$0$6$1(signature$delegate) != null) {
            $composerxx.startReplaceGroup(1183540503);
            ComposerKt.sourceInformation($composerxx, "205@10488L149");
            String var270 = DesktopAppleArtistArtKt.canonicalAppleArtistName($name);
            long var135 = TextUnitKt.getSp(44);
            FontWeight var295 = FontWeight.Companion.getBold();
            long var137 = Color.Companion.getWhite_0d7_KjU/* $VF was: getWhite-0d7_KjU */();
            int var321 = TextAlign.Companion.getCenter_e0LSkKk/* $VF was: getCenter-e0LSkKk */();
            TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
               var270,
               null,
               var137,
               null,
               var135,
               null,
               var295,
               null,
               0L,
               null,
               TextAlign.box_impl/* $VF was: box-impl */(var321),
               0L,
               0,
               false,
               2,
               0,
               null,
               null,
               $composerxx,
               1597824,
               24576,
               244650
            );
            $composerxx.endReplaceGroup();
         } else {
            $composerxx.startReplaceGroup(1183709670);
            ComposerKt.sourceInformation($composerxx, "207@10683L30");
            Modifier var407 = Modifier.Companion;
            $i$f$cache = 94;
            int $i$f$getDpxxx = 0;
            SpacerKt.Spacer(
               SizeKt.height_3ABfNKs/* $VF was: height-3ABfNKs */(var407, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$cache)), $composerxx, 6
            );
            $composerxx.endReplaceGroup();
         }

         Modifier var412 = Modifier.Companion;
         $i$f$cache = 16;
         int $i$f$getDpxxx = 0;
         Modifier var274 = PaddingKt.padding_qDBjuR0$default/* $VF was: padding-qDBjuR0$default */(
            var412, 0.0F, Dp.constructor_impl/* $VF was: constructor-impl */($i$f$cache), 0.0F, 0.0F, 13, null
         );
         int $this$dp$ivxxx = 16;
         var89/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         androidx.compose.foundation.layout.Arrangement.Horizontal var283 = Arrangement.INSTANCE
            .spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxx));
         androidx.compose.ui.Alignment.Vertical var293 = Alignment.Companion.getCenterVertically();
         it$ivx = $composerxx;
         var304/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 438;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            (Composer)it$ivx, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         MeasurePolicy measurePolicy$ivxx = RowKt.rowMeasurePolicy(
            var283,
            var293,
            (Composer)it$ivx,
            14 & var304/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ >> 3 | 112 & var304/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ >> 3
         );
         Modifier var325 = var274;
         MeasurePolicy var326 = measurePolicy$ivxx;
         Composer var327 = (Composer)it$ivx;
         int var328 = 112 & var304/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ << 3;
         int $i$f$Layoutxx = 0;
         ComposerKt.sourceInformationMarkerStart(var327, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$ivxx = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var327, 0));
         CompositionLocalMap localMap$iv$ivxx = var327.getCurrentCompositionLocalMap();
         Modifier materialized$iv$ivxx = ComposedModifierKt.materializeModifier(var327, var325);
         Function0 var333 = ComposeUiNode.Companion.getConstructor();
         Composer var334 = var327;
         int var335 = 6 | 896 & var328 << 6;
         int $i$f$ReusableComposeNodexx = 0;
         ComposerKt.sourceInformationMarkerStart(var334, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
         if (!(var334.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         var334.startReusableNode();
         if (var334.getInserting()) {
            var334.createNode(var333);
         } else {
            var334.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$ivxx = Updater.constructor_impl/* $VF was: constructor-impl */(var334);
         int var338/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$ivxx */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, var326, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, localMap$iv$ivxx, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         Updater.init_impl/* $VF was: init-impl */(
            $this$Layout_u24lambda_u240$iv$ivxx, compositeKeyHash$iv$ivxx, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$ivxx, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$ivxx, materialized$iv$ivxx, ComposeUiNode.Companion.getSetModifier());
         int var339 = 14 & var335 >> 6;
         Composer $composer$ivxxx = var334;
         int var341/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$ivxxx, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int var342 = 6 | 112 & var304/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ >> 6;
         Composer var343 = $composer$ivxxx;
         RowScope $this$DesktopAppleArtistHeader_u24lambda_u247_u240_u246_u243 = RowScopeInstance.INSTANCE;
         int var345/* $VF was: $i$a$-Row-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$7$2 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            var343,
            1565722245,
            "C210@10975L129,210@10906L198,214@11192L55,215@11317L506,213@11125L698,225@11940L31,225@11973L185,225@11844L314:DesktopAppleArtistUi.kt#crriy5"
         );
         DesktopAppleArtistButton(
            36,
            "Artist information",
            false,
            $onInfo,
            ComposableLambdaKt.rememberComposableLambda(-1649884222, true, DesktopAppleArtistUiKt::DesktopAppleArtistHeader$lambda$7$0$6$3$0, var343, 54),
            var343,
            24630,
            4
         );
         Modifier var413 = Modifier.Companion;
         int $this$dp$ivxxxx = 56;
         int $i$f$getDpxxxx = 0;
         Modifier var414 = SizeKt.size_3ABfNKs/* $VF was: size-3ABfNKs */(var413, Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivxxxx));
         ComposerKt.sourceInformationMarkerStart(var343, 1020346449, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
         Composer var356 = var343;
         boolean invalid$ivx = false;
         int $i$f$cachex = 0;
         Object it$ivxx = var356.rememberedValue();
         int var139/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         Object var432;
         if (it$ivxx == Composer.Companion.getEmpty()) {
            Modifier var140 = var414;
            int var141/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$7$2$2 */ = 0;
            var432 = DesktopAppleArtistUiKt::DesktopAppleArtistHeader$lambda$7$0$6$3$1$0;
            var414 = var140;
            Object value$iv = var432;
            var356.updateRememberedValue(value$iv);
            var432 = (Function1)value$iv;
         } else {
            var432 = (Function1)it$ivxx;
         }

         Function1 var347 = var432;
         ComposerKt.sourceInformationMarkerEnd(var343);
         Modifier var415 = ClickableKt.clickable_oSLSa3U$default/* $VF was: clickable-oSLSa3U$default */(
            ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(var414, var347), RoundedCornerShapeKt.getCircleShape()),
            false,
            null,
            null,
            null,
            $onPlay,
            15,
            null
         );
         ComposerKt.sourceInformationMarkerStart(var343, 1020350900, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
         Composer var357 = var343;
         invalid$ivx = var343.changed($controlColor);
         $i$f$cachex = 0;
         it$ivxx = var357.rememberedValue();
         var139/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (!invalid$ivx && it$ivxx != Composer.Companion.getEmpty()) {
            var432 = (Function1)it$ivxx;
         } else {
            Modifier var378 = var415;
            int var381/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$7$2$3 */ = 0;
            var432 = DesktopAppleArtistUiKt::DesktopAppleArtistHeader$lambda$7$0$6$3$2$0;
            var415 = var378;
            Object value$iv = var432;
            var357.updateRememberedValue(value$iv);
            var432 = (Function1)value$iv;
         }

         Function1 var348 = var432;
         ComposerKt.sourceInformationMarkerEnd(var343);
         CanvasKt.Canvas(var415, var348, var343, 0);
         byte var416 = 36;
         String var435 = "Favourite artist";
         boolean var445 = $onToggleFavourite != null;
         ComposerKt.sourceInformationMarkerStart(var343, 1020370361, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
         Composer var358 = var343;
         invalid$ivx = var343.changed($onToggleFavourite);
         $i$f$cachex = 0;
         it$ivxx = var358.rememberedValue();
         var139/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (!invalid$ivx && it$ivxx != Composer.Companion.getEmpty()) {
            var450 = it$ivxx;
         } else {
            boolean var143 = var445;
            String var144 = "Favourite artist";
            byte var379 = 36;
            int var382/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleArtistHeader$1$1$7$2$4 */ = 0;
            Function0 var375 = DesktopAppleArtistUiKt::DesktopAppleArtistHeader$lambda$7$0$6$3$3$0;
            var416 = var379;
            var435 = var144;
            var445 = var143;
            Object value$iv = var375;
            var358.updateRememberedValue(value$iv);
            var450 = value$iv;
         }

         Function0 var349 = (Function0)var450;
         ComposerKt.sourceInformationMarkerEnd(var343);
         DesktopAppleArtistButton(
            var416,
            var435,
            var445,
            var349,
            ComposableLambdaKt.rememberComposableLambda(181472505, true, DesktopAppleArtistUiKt::DesktopAppleArtistHeader$lambda$7$0$6$3$4, var343, 54),
            var343,
            24630,
            0
         );
         ComposerKt.sourceInformationMarkerEnd(var343);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxxx);
         var334.endNode();
         ComposerKt.sourceInformationMarkerEnd(var334);
         ComposerKt.sourceInformationMarkerEnd(var327);
         ComposerKt.sourceInformationMarkerEnd((Composer)it$ivx);
         ComposerKt.sourceInformationMarkerEnd($composerxx);
         ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
         $composer$iv$iv$ivx.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
         ComposerKt.sourceInformationMarkerEnd(var220);
         ComposerKt.sourceInformationMarkerEnd(var183);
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

   private static final Unit DesktopAppleArtistHeader$lambda$8(
      String $name,
      String $fallbackImageUrl,
      DesktopAppleArtistArt $art,
      Boolean $favourite,
      Function0 $onPlay,
      Function0 $onShuffle,
      Function0 $onToggleFavourite,
      Function0 $onInfo,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      DesktopAppleArtistHeader(
         $name,
         $fallbackImageUrl,
         $art,
         $favourite,
         $onPlay,
         $onShuffle,
         $onToggleFavourite,
         $onInfo,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleArtistButton$lambda$0$0(String $label, SemanticsPropertyReceiver $this$semantics) {
      Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
      SemanticsPropertiesKt.setContentDescription($this$semantics, $label);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleArtistButton$lambda$2(
      int $size, String $label, boolean $enabled, Function0 $onClick, Function2 $content, int $$changed, int $$default, Composer $composer, int $force
   ) {
      DesktopAppleArtistButton($size, $label, $enabled, $onClick, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleHeading$lambda$0(String $title, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      DesktopAppleHeading($title, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final boolean DesktopAppleSongRow$lambda$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit DesktopAppleSongRow$lambda$3(
      Song $song, String $subtitle, Function0 $onClick, Function0 $onOpenMenu, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force
   ) {
      DesktopAppleSongRow($song, $subtitle, $onClick, $onOpenMenu, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSongGrid_nbWgWpA$lambda$2$0$0(
      List $columns, float $columnWidth, float $rowHeight, Function1 $onPlay, Function1 $onOpenMenu, LazyListScope $this$DesktopScrollableRow
   ) {
      Intrinsics.checkNotNullParameter($this$DesktopScrollableRow, "$this$DesktopScrollableRow");
      LazyListScope $this$items_u24default$iv = $this$DesktopScrollableRow;
      List items$iv = $columns;
      Function1 key$iv = null;
      Function1 contentType$iv = DesktopAppleArtistUiKt$DesktopAppleSongGrid_nbWgWpA$lambda$2$0$0$$inlined$items$default$1.INSTANCE;
      int $i$f$items = 0;
      $this$items_u24default$iv.items(
         items$iv.size(),
         null,
         new DesktopAppleArtistUiKt$DesktopAppleSongGrid_nbWgWpA$lambda$2$0$0$$inlined$items$default$3(contentType$iv, items$iv),
         ComposableLambdaKt.composableLambdaInstance(
            802480018,
            true,
            new DesktopAppleArtistUiKt$DesktopAppleSongGrid_nbWgWpA$lambda$2$0$0$$inlined$items$default$4(
               items$iv, $columnWidth, $rowHeight, $onPlay, $onOpenMenu
            )
         )
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSongGrid_nbWgWpA$lambda$0(
      String $title,
      List $lines,
      Function1 $onPlay,
      Function1 $onOpenMenu,
      int $rowsPerColumn,
      float $columnWidth,
      float $rowHeight,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      DesktopAppleSongGrid_nbWgWpA/* $VF was: DesktopAppleSongGrid-nbWgWpA */(
         $title,
         $lines,
         $onPlay,
         $onOpenMenu,
         $rowsPerColumn,
         $columnWidth,
         $rowHeight,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleSongGrid_nbWgWpA$lambda$3(
      String $title,
      List $lines,
      Function1 $onPlay,
      Function1 $onOpenMenu,
      int $rowsPerColumn,
      float $columnWidth,
      float $rowHeight,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      DesktopAppleSongGrid_nbWgWpA/* $VF was: DesktopAppleSongGrid-nbWgWpA */(
         $title,
         $lines,
         $onPlay,
         $onOpenMenu,
         $rowsPerColumn,
         $columnWidth,
         $rowHeight,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final boolean AppleSongGridLine_hGBTI10$lambda$1(State<Boolean> $hovered$delegate) {
      State $this$getValue$iv = $hovered$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final Unit AppleSongGridLine_hGBTI10$lambda$3(
      String $title,
      String $subtitle,
      String $artworkUrl,
      float $height,
      Function0 $onClick,
      Function0 $onOpenMenu,
      int $$changed,
      Composer $composer,
      int $force
   ) {
      AppleSongGridLine_hGBTI10/* $VF was: AppleSongGridLine-hGBTI10 */(
         $title, $subtitle, $artworkUrl, $height, $onClick, $onOpenMenu, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1)
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleTopSongs$lambda$1$0$0$0$0$0$0$0(Function1 $onPlay, int $index) {
      $onPlay.invoke($index);
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleTopSongs$lambda$1$0$0$0$0$0$1$0(Function1 $onOpenMenu, Song $song) {
      $onOpenMenu.invoke($song);
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 1212680468, startOffset = 18540, endOffset = 19511)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleTopSongs$lambda$1$0(
      List $columns, List $shown, Function1 $onPlay, Function1 $onOpenMenu, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed
   ) {
      Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
      ComposerKt.sourceInformation($composer, "C391@18714L787:DesktopAppleArtistUi.kt#crriy5");
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
      }

      if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1212680468, $dirty, -1, "com.music.bitchord.desktop.DesktopAppleTopSongs.<anonymous>.<anonymous> (DesktopAppleArtistUi.kt:388)"
            );
         }

         int $this$dp$iv = 20;
         int $i$f$getDp = 0;
         float spacing = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         float var94 = $this$BoxWithConstraints.getMaxWidth_D9Ej5fM/* $VF was: getMaxWidth-D9Ej5fM */();
         float horizontalArrangement$iv = spacing;
         int other$iv = $columns.size() - 1;
         int var13/* $VF was: $i$f$times-u2uoSUM */ = 0;
         horizontalArrangement$iv = Dp.constructor_impl/* $VF was: constructor-impl */(horizontalArrangement$iv * other$iv);
         other$iv = 0;
         float var95 = Dp.constructor_impl/* $VF was: constructor-impl */(var94 - horizontalArrangement$iv);
         int other$ivx = $columns.size();
         other$iv = 0;
         Dp var10000 = Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */(var95 / other$ivx));
         $i$f$getDp = 120;
         int $i$f$getDpx = 0;
         float columnWidth = RangesKt.coerceAtLeast(
               var10000, Dp.box_impl/* $VF was: box-impl */(Dp.constructor_impl/* $VF was: constructor-impl */($i$f$getDp))
            )
            .unbox_impl/* $VF was: unbox-impl */();
         androidx.compose.foundation.layout.Arrangement.Horizontal var101 = Arrangement.INSTANCE.spacedBy_0680j_4/* $VF was: spacedBy-0680j_4 */(spacing);
         Composer var105 = $composer;
         int $changed$iv = 48;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart(
            var105, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         Modifier modifier$iv = Modifier.Companion;
         androidx.compose.ui.Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var101, verticalAlignment$iv, var105, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         Modifier modifier$iv$iv = modifier$iv;
         MeasurePolicy measurePolicy$iv$iv = measurePolicy$iv;
         Composer $composer$iv$iv = var105;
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
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var33/* $VF was: $i$a$-Layout-RowKt$Row$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$iv;
         RowScope $this$DesktopAppleTopSongs_u24lambda_u241_u240_u240 = RowScopeInstance.INSTANCE;
         int var37/* $VF was: $i$a$-Row-DesktopAppleArtistUiKt$DesktopAppleTopSongs$2$1$1 */ = 0;
         ComposerKt.sourceInformationMarkerStart($composerx, 186749587, "C:DesktopAppleArtistUi.kt#crriy5");
         $composerx.startReplaceGroup(-132522904);
         ComposerKt.sourceInformation($composerx, "*393@18839L630");
         Iterable $this$forEach$iv = $columns;
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            List column = (List)element$iv;
            int var43/* $VF was: $i$a$-forEach-DesktopAppleArtistUiKt$DesktopAppleTopSongs$2$1$1$1 */ = 0;
            Modifier modifier$ivx = SizeKt.width_3ABfNKs/* $VF was: width-3ABfNKs */(Modifier.Companion, columnWidth);
            Composer $composer$ivx = $composerx;
            int $changed$ivxx = 0;
            int $i$f$Column = 0;
            ComposerKt.sourceInformationMarkerStart(
               $composer$ivx, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
            );
            Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$ivx = ColumnKt.columnMeasurePolicy(
               verticalArrangement$iv, horizontalAlignment$iv, $composer$ivx, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3
            );
            Modifier modifier$iv$ivx = modifier$ivx;
            MeasurePolicy measurePolicy$iv$ivx = measurePolicy$ivx;
            Composer $composer$iv$ivx = $composer$ivx;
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
            Composer $composer$ivxx = $composer$iv$iv$ivx;
            int var67/* $VF was: $i$a$-Layout-ColumnKt$Column$1$iv */ = 0;
            ComposerKt.sourceInformationMarkerStart($composer$ivxx, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int $changedxx = 6 | 112 & $changed$ivxx >> 6;
            Composer $composerxx = $composer$ivxx;
            ColumnScope $this$DesktopAppleTopSongs_u24lambda_u241_u240_u240_u240_u240 = ColumnScopeInstance.INSTANCE;
            int var71/* $VF was: $i$a$-Column-DesktopAppleArtistUiKt$DesktopAppleTopSongs$2$1$1$1$1 */ = 0;
            ComposerKt.sourceInformationMarkerStart($composerxx, 1114716770, "C:DesktopAppleArtistUi.kt#crriy5");
            $composerxx.startReplaceGroup(-379683174);
            ComposerKt.sourceInformation($composerxx, "*401@19306L17,402@19370L20,396@19007L414");
            Iterable $this$forEach$ivx = column;
            int $i$f$forEachx = 0;

            for (Object element$ivx : $this$forEach$ivx) {
               int index = ((Number)element$ivx).intValue();
               int var77/* $VF was: $i$a$-forEach-DesktopAppleArtistUiKt$DesktopAppleTopSongs$2$1$1$1$1$1 */ = 0;
               Song song = (Song)$shown.get(index);
               String var121 = song.getTitle();
               String var10001 = song.getAlbumName();
               if (var10001 == null) {
                  var10001 = song.getArtist();
               }

               String var10002 = song.getThumbnailUrl();
               int $this$dp$ivx = 50;
               int $i$f$getDpxx = 0;
               float var10003 = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$ivx);
               ComposerKt.sourceInformationMarkerStart($composerxx, 18289432, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
               Composer var108 = $composerxx;
               boolean invalid$iv = $composerxx.changed($onPlay) | $composerxx.changed(index);
               int $i$f$cache = 0;
               Object it$iv = var108.rememberedValue();
               int var84/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var10004;
               if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                  var10004 = (Function0)it$iv;
               } else {
                  float var85 = var10003;
                  String var86 = var10002;
                  String var87 = var10001;
                  String var88 = var121;
                  int var89/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleTopSongs$2$1$1$1$1$1$1 */ = 0;
                  Function0 var90 = DesktopAppleArtistUiKt::DesktopAppleTopSongs$lambda$1$0$0$0$0$0$0$0;
                  var121 = var88;
                  var10001 = var87;
                  var10002 = var86;
                  var10003 = var85;
                  Object value$iv = var90;
                  var108.updateRememberedValue(value$iv);
                  var10004 = (Function0)value$iv;
               }

               Function0 var106 = var10004;
               ComposerKt.sourceInformationMarkerEnd($composerxx);
               var10004 = var106;
               ComposerKt.sourceInformationMarkerStart($composerxx, 18291483, "CC(remember):DesktopAppleArtistUi.kt#9igjgp");
               Composer var109 = $composerxx;
               invalid$iv = $composerxx.changed($onOpenMenu) | $composerxx.changedInstance(song);
               $i$f$cache = 0;
               it$iv = var109.rememberedValue();
               var84/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
               Object var10005;
               if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                  var10005 = it$iv;
               } else {
                  Function0 var119 = var106;
                  float var114 = var10003;
                  String var115 = var10002;
                  String var116 = var10001;
                  String var117 = var121;
                  int var118/* $VF was: $i$a$-cache-DesktopAppleArtistUiKt$DesktopAppleTopSongs$2$1$1$1$1$1$2 */ = 0;
                  Function0 var92 = DesktopAppleArtistUiKt::DesktopAppleTopSongs$lambda$1$0$0$0$0$0$1$0;
                  var121 = var117;
                  var10001 = var116;
                  var10002 = var115;
                  var10003 = var114;
                  var10004 = var119;
                  Object value$iv = var92;
                  var109.updateRememberedValue(value$iv);
                  var10005 = value$iv;
               }

               Function0 var107 = (Function0)var10005;
               ComposerKt.sourceInformationMarkerEnd($composerxx);
               AppleSongGridLine_hGBTI10/* $VF was: AppleSongGridLine-hGBTI10 */(var121, var10001, var10002, var10003, var10004, var107, $composerxx, 3072);
            }

            $composerxx.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composerxx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivxx);
            $composer$iv$iv$ivx.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$iv$ivx);
            ComposerKt.sourceInformationMarkerEnd($composer$ivx);
         }

         $composerx.endReplaceGroup();
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var105);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleTopSongs$lambda$0(
      List $songs,
      Function1 $onPlay,
      Function1 $onOpenMenu,
      Modifier $modifier,
      int $rowsPerColumn,
      int $maxSongs,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      DesktopAppleTopSongs(
         $songs, $onPlay, $onOpenMenu, $modifier, $rowsPerColumn, $maxSongs, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleTopSongs$lambda$2(
      List $songs,
      Function1 $onPlay,
      Function1 $onOpenMenu,
      Modifier $modifier,
      int $rowsPerColumn,
      int $maxSongs,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      DesktopAppleTopSongs(
         $songs, $onPlay, $onOpenMenu, $modifier, $rowsPerColumn, $maxSongs, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleLatestRelease$lambda$1(ShelfItem $item, Function0 $onClick, int $$changed, Composer $composer, int $force) {
      DesktopAppleLatestRelease($item, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleShelf$lambda$1$0$0(Function2 $onItemClick, HomeShelf $shelf, String $more) {
      $onItemClick.invoke(new ShelfItem($shelf.getTitle(), "", null, null, $more), $shelf.getTitle());
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleShelf$lambda$5$0(Function2 $onItemClick, HomeShelf $shelf, int it) {
      $onItemClick.invoke($shelf.getItems().get(it), $shelf.getTitle());
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleShelf$lambda$6$0$0(Function1 $menu, HomeShelf $shelf, int index) {
      $menu.invoke($shelf.getItems().get(index));
      return Unit.INSTANCE;
   }

   private static final ShelfItem DesktopAppleShelf$lambda$10$0(HomeShelf $shelf, DesktopRadioTile tile) {
      Intrinsics.checkNotNullParameter(tile, "tile");
      Iterable $this$firstOrNull$iv = $shelf.getItems();
      int $i$f$firstOrNull = 0;
      Iterator var4 = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (var4.hasNext()) {
            Object element$iv = var4.next();
            ShelfItem it = (ShelfItem)element$iv;
            int var7/* $VF was: $i$a$-firstOrNull-DesktopAppleArtistUiKt$DesktopAppleShelf$itemOf$1$1$1 */ = 0;
            if (!Intrinsics.areEqual(DesktopRadioClient.INSTANCE.keyOf(it), tile.getKey())) {
               continue;
            }

            var10000 = element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      return (ShelfItem)var10000;
   }

   private static final Unit DesktopAppleShelf$lambda$12$0(Function1 $itemOf, Function2 $onItemClick, HomeShelf $shelf, DesktopRadioTile tile) {
      Intrinsics.checkNotNullParameter(tile, "tile");
      ShelfItem var10000 = (ShelfItem)$itemOf.invoke(tile);
      if (var10000 != null) {
         ShelfItem it = var10000;
         int var5/* $VF was: $i$a$-let-DesktopAppleArtistUiKt$DesktopAppleShelf$7$1$1 */ = 0;
         $onItemClick.invoke(it, $shelf.getTitle());
      }

      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleShelf$lambda$13$0(DesktopRadioTile tile) {
      Intrinsics.checkNotNullParameter(tile, "tile");
      DesktopRadioVisibility.INSTANCE.hide(tile.getKey(), tile.getTitle());
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleShelf$lambda$16$0(Function2 $onItemClick, HomeShelf $shelf, ShelfItem item) {
      Intrinsics.checkNotNullParameter(item, "item");
      $onItemClick.invoke(item, $shelf.getTitle());
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleShelf$lambda$18$0(Function2 $onItemClick, HomeShelf $shelf, ShelfItem item) {
      Intrinsics.checkNotNullParameter(item, "item");
      $onItemClick.invoke(item, $shelf.getTitle());
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleShelf$lambda$7(
      HomeShelf $shelf,
      Function2 $onItemClick,
      Function1 $onItemMenu,
      String $playingRadioKey,
      boolean $showHeading,
      boolean $portrait,
      boolean $gridded,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      DesktopAppleShelf(
         $shelf,
         $onItemClick,
         $onItemMenu,
         $playingRadioKey,
         $showHeading,
         $portrait,
         $gridded,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Map<String, String> DesktopAppleShelf$lambda$9(State<? extends Map<String, String>> $offAir$delegate) {
      State $this$getValue$iv = $offAir$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Map<String, String>)$this$getValue$iv.getValue();
   }

   private static final Unit DesktopAppleShelf$lambda$14(
      HomeShelf $shelf,
      Function2 $onItemClick,
      Function1 $onItemMenu,
      String $playingRadioKey,
      boolean $showHeading,
      boolean $portrait,
      boolean $gridded,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      DesktopAppleShelf(
         $shelf,
         $onItemClick,
         $onItemMenu,
         $playingRadioKey,
         $showHeading,
         $portrait,
         $gridded,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleShelf$lambda$17(
      HomeShelf $shelf,
      Function2 $onItemClick,
      Function1 $onItemMenu,
      String $playingRadioKey,
      boolean $showHeading,
      boolean $portrait,
      boolean $gridded,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      DesktopAppleShelf(
         $shelf,
         $onItemClick,
         $onItemMenu,
         $playingRadioKey,
         $showHeading,
         $portrait,
         $gridded,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleShelf$lambda$19(
      HomeShelf $shelf,
      Function2 $onItemClick,
      Function1 $onItemMenu,
      String $playingRadioKey,
      boolean $showHeading,
      boolean $portrait,
      boolean $gridded,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      DesktopAppleShelf(
         $shelf,
         $onItemClick,
         $onItemMenu,
         $playingRadioKey,
         $showHeading,
         $portrait,
         $gridded,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final ImageBitmap DesktopArtistSignature$lambda$1(State<? extends ImageBitmap> $signature$delegate) {
      State $this$getValue$iv = $signature$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (ImageBitmap)$this$getValue$iv.getValue();
   }

   private static final Unit DesktopArtistSignature$lambda$2(String $name, int $$changed, Composer $composer, int $force) {
      DesktopArtistSignature($name, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopArtistSignature$lambda$3(String $name, int $$changed, Composer $composer, int $force) {
      DesktopArtistSignature($name, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopArtistSignature$lambda$5(String $name, int $$changed, Composer $composer, int $force) {
      DesktopArtistSignature($name, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DesktopAppleAboutCard$lambda$3$0$0$0$0(MutableState $expanded$delegate) {
      DesktopAppleAboutCard$lambda$2($expanded$delegate, !DesktopAppleAboutCard$lambda$1($expanded$delegate));
      return Unit.INSTANCE;
   }

   @FunctionKeyMeta(key = 2122046441, startOffset = 28680, endOffset = 28814)
   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   private static final Unit DesktopAppleAboutCard$lambda$3$0$0$1(MutableState $expanded$delegate, RowScope $this$TextButton, Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
      ComposerKt.sourceInformation($composer, "C595@28682L130:DesktopAppleArtistUi.kt#crriy5");
      if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               2122046441,
               $changed,
               -1,
               "com.music.bitchord.desktop.DesktopAppleAboutCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopAppleArtistUi.kt:595)"
            );
         }

         TextKt.Text_Nvy7gAk/* $VF was: Text-Nvy7gAk */(
            DesktopAppleAboutCard$lambda$1($expanded$delegate) ? DesktopStrings.INSTANCE.get("less", "Less") : DesktopStrings.INSTANCE.get("more", "More"),
            null,
            DesktopAppleText,
            null,
            TextUnitKt.getSp(13),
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
            24960,
            0,
            262122
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   private static final boolean DesktopAppleAboutCard$lambda$1(MutableState<Boolean> $expanded$delegate) {
      State $this$getValue$iv = $expanded$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void DesktopAppleAboutCard$lambda$2(MutableState<Boolean> $expanded$delegate, boolean var1) {
      MutableState $this$setValue$iv = $expanded$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final Unit DesktopAppleAboutCard$lambda$4(
      String $name, String $bio, String $subscribers, String $listeners, int $$changed, Composer $composer, int $force
   ) {
      DesktopAppleAboutCard($name, $bio, $subscribers, $listeners, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}
