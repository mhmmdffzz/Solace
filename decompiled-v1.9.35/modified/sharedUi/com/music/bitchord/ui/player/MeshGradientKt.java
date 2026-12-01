package com.music.bitchord.ui.player;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.BlurKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Brush.Companion;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import coil3.Image;
import coil3.ImageLoader;
import coil3.PlatformContext;
import coil3.SingletonImageLoader;
import coil3.compose.LocalPlatformContext_nonAndroidKt;
import coil3.request.ImageRequest;
import coil3.request.ImageResult;
import coil3.request.SuccessResult;
import coil3.request.ImageRequest.Builder;
import com.music.bitchord.ui.graphics.ArtworkPixelsKt;
import com.music.bitchord.ui.graphics.ArtworkPixels_jvmKt;
import com.music.bitchord.ui.graphics.ColorUtils;
import com.music.bitchord.ui.graphics.Swatch;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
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
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\u009d\u0001\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e*\u0001W\u001a_\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a$\u0010\u001a\u001a\u00020\u0004*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0002\u001a#\u0010 \u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001dH\u0007¢\u0006\u0002\u0010$\u001a\u000e\u00108\u001a\u0004\u0018\u00010\u001d*\u00020\u001dH\u0002\u001a\f\u0010:\u001a\u00020\f*\u00020\fH\u0002\u001a\f\u0010<\u001a\u00020\u0018*\u00020\fH\u0002\u001a\u0016\u0010C\u001a\b\u0012\u0004\u0012\u00020D0\u00012\u0006\u0010E\u001a\u00020\u001dH\u0002\u001a\u0015\u0010F\u001a\u00020\u0018*\u00020G2\u0006\u0010H\u001a\u00020GH\u0082\u0004\u001a\u0010\u0010I\u001a\u00020\u00182\u0006\u0010J\u001a\u00020KH\u0002\u001a\u0013\u0010L\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\bM\u0010N\u001a'\u0010P\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00020+0Q2\u0006\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0002\u0010R\u001a\u001b\u0010S\u001a\u00020\u00022\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0002¢\u0006\u0002\u0010U\u001a\u0016\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010E\u001a\u00020\u001dH\u0002\u001a\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020\\0\u0001*\u00020\u001d2\u0006\u0010]\u001a\u00020\u000eH\u0002\u001a\f\u0010^\u001a\u00020\u0018*\u00020\\H\u0002\u001a\u0018\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\\0\u0001H\u0002\u001a \u0010b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010c\u001a\u00020\fH\u0002\u001a#\u0010d\u001a\u00020\u0002*\u00020\u00022\u0006\u0010e\u001a\u00020\u00182\u0006\u0010f\u001a\u00020\u0018H\u0002¢\u0006\u0004\bg\u0010h\u001a\u0013\u0010i\u001a\u00020K*\u00020\u0002H\u0002¢\u0006\u0004\bj\u0010k\u001a\u0010\u0010l\u001a\u00020K2\u0006\u0010m\u001a\u00020\fH\u0002\u001a\u001b\u0010n\u001a\u00020\u0002*\u00020\u00022\u0006\u0010f\u001a\u00020\u0018H\u0002¢\u0006\u0004\bo\u0010p\u001a\u0013\u0010r\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\bs\u0010N\u001a\u0013\u0010t\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\bu\u0010N\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010%\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010&\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010'\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010(\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010)\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\" \u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180+0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00180\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010-\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020\u00180\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u00101\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00102\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00103\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00104\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00105\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00106\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00107\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00109\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010;\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010=\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010>\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010?\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010@\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010A\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010B\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010O\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010V\u001a\u00020WX\u0082\u0004¢\u0006\u0004\n\u0002\u0010X\"\u000e\u0010Y\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010`\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010a\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00180\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006v²\u0006\n\u0010w\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\f\u0010x\u001a\u0004\u0018\u00010\u0006X\u008a\u008e\u0002²\u0006\n\u0010y\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010z\u001a\u00020\u0002X\u008a\u0084\u0002²\u0006\n\u0010\u0005\u001a\u00020\u0006X\u008a\u008e\u0002",
   d2 = {
         "FallbackColors",
         "",
         "Landroidx/compose/ui/graphics/Color;",
         "MeshGradientBackground",
         "",
         "palette",
         "Lcom/music/bitchord/ui/player/MeshPalette;",
         "modifier",
         "Landroidx/compose/ui/Modifier;",
         "trackKey",
         "",
         "driftMillis",
         "",
         "continuous",
         "",
         "sleeveStack",
         "blurRadius",
         "Landroidx/compose/ui/unit/Dp;",
         "animated",
         "MeshGradientBackground-0vH8DBg",
         "(Lcom/music/bitchord/ui/player/MeshPalette;Landroidx/compose/ui/Modifier;Ljava/lang/Object;IZZFZLandroidx/compose/runtime/Composer;II)V",
         "SLEEVE_LAYERS",
         "Lcom/music/bitchord/ui/player/SleeveLayer;",
         "RAD_TO_DEG",
         "",
         "LAYER_FADE_MS",
         "drawSleeveStack",
         "Landroidx/compose/ui/graphics/drawscope/DrawScope;",
         "art",
         "Landroidx/compose/ui/graphics/ImageBitmap;",
         "phase",
         "alpha",
         "rememberArtworkColors",
         "imageUrl",
         "",
         "canvasFrame",
         "(Ljava/lang/String;Landroidx/compose/ui/graphics/ImageBitmap;Landroidx/compose/runtime/Composer;II)Lcom/music/bitchord/ui/player/MeshPalette;",
         "DRIFT_RADIANS",
         "MESH_MASSES",
         "MESH_OVERSCALE",
         "MASS_RADIUS",
         "MASS_CORE",
         "MASS_FALLOFF",
         "Lkotlin/Pair;",
         "MASS_SPEEDS",
         "DRIFT_TRAVEL",
         "LEGACY_ANCHORS",
         "Landroidx/compose/ui/geometry/Offset;",
         "LEGACY_SPEEDS",
         "MASS_COLS",
         "MASS_ROWS",
         "MASS_MIN_SPACING",
         "HUE_SLICES",
         "MASS_MAX_PER_HUE",
         "GROUND_SATURATION",
         "GROUND_LIGHTNESS",
         "vividLayers",
         "VIVID_PX",
         "oversaturated",
         "LUMA_KINK",
         "displayLuma",
         "VIVID_CHROMA_MIN",
         "VIVID_SATURATION",
         "VIVID_EXPOSURE",
         "VIVID_LUMA_MIN",
         "VIVID_LIGHT_MIN",
         "VIVID_LIGHT_MAX",
         "massesOf",
         "Lcom/music/bitchord/ui/player/MeshMass;",
         "bitmap",
         "spacingFrom",
         "Lcom/music/bitchord/ui/player/MassCandidate;",
         "other",
         "massScore",
         "cell",
         "",
         "asMass",
         "asMass-8_81llA",
         "(J)J",
         "VIGNETTE_SHOULD",
         "vignette",
         "",
         "(F)[Lkotlin/Pair;",
         "groundOf",
         "masses",
         "(Ljava/util/List;)J",
         "paletteCache",
         "com/music/bitchord/ui/player/MeshGradientKt$paletteCache$1",
         "Lcom/music/bitchord/ui/player/MeshGradientKt$paletteCache$1;",
         "PALETTE_CACHE_ENTRIES",
         "paletteOf",
         "swatches",
         "Lcom/music/bitchord/ui/graphics/Swatch;",
         "clearFilters",
         "score",
         "spreadByHue",
         "HUE_SLICE_DEGREES",
         "ACHROMATIC_HUE",
         "expandedTo",
         "count",
         "shifted",
         "hue",
         "lightness",
         "shifted-ek8zF_U",
         "(JFF)J",
         "hsl",
         "hsl-8_81llA",
         "(J)[F",
         "hslOf",
         "argb",
         "tuned",
         "tuned-DxMtmZc",
         "(JF)J",
         "SlotLightness",
         "deepened",
         "deepened-8_81llA",
         "dimmed",
         "dimmed-8_81llA",
         "sharedUi",
         "reduceAnimation",
         "held",
         "landed",
         "baseColor"
   }
)
@SourceDebugExtension(
   "SMAP\nMeshGradient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeshGradient.kt\ncom/music/bitchord/ui/player/MeshGradientKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 12 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 14 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 15 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 16 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 17 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 18 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1087:1\n122#2:1088\n1128#3,3:1089\n1131#3,3:1093\n1128#3,6:1096\n1128#3,6:1102\n1128#3,6:1108\n1128#3,6:1124\n1128#3,6:1130\n1128#3,6:1136\n1128#3,6:1142\n1128#3,6:1148\n1128#3,6:1198\n1128#3,6:1204\n1128#3,6:1210\n1128#3,6:1246\n1128#3,6:1252\n1128#3,6:1258\n1#4:1092\n1#4:1280\n1749#5:1114\n1782#5,4:1115\n1749#5:1119\n1782#5,4:1120\n2002#5,3:1154\n1749#5:1157\n1782#5,4:1158\n1739#5:1162\n1814#5,3:1163\n2068#5:1226\n2069#5:1244\n2068#5,2:1264\n1795#5,10:1269\n2068#5:1279\n2069#5:1281\n1805#5:1282\n1233#5:1283\n1960#5,3:1284\n1739#5:1287\n1814#5,3:1288\n2068#5,2:1291\n1233#5:1293\n2068#5,2:1294\n2077#5,2:1296\n1739#5:1321\n1814#5,3:1322\n2079#5:1327\n1739#5:1328\n1814#5,3:1329\n2077#5,2:1348\n2079#5:1362\n70#6:1166\n67#6,9:1167\n77#6:1219\n81#7,6:1176\n88#7,6:1191\n96#7:1218\n391#8,9:1182\n400#8:1197\n401#8,2:1216\n57#9:1220\n61#9:1223\n57#9:1298\n61#9:1301\n57#9:1303\n61#9:1306\n57#9:1312\n61#9:1315\n57#9:1332\n57#9:1339\n61#9:1342\n57#9:1353\n61#9:1357\n57#9:1363\n61#9:1366\n57#9:1372\n61#9:1375\n60#10:1221\n70#10:1224\n53#10,3:1237\n60#10:1299\n70#10:1302\n60#10:1304\n70#10:1307\n53#10,3:1309\n60#10:1313\n70#10:1316\n53#10,3:1318\n60#10:1333\n53#10,3:1336\n60#10:1340\n70#10:1343\n53#10,3:1345\n60#10:1351\n70#10:1355\n53#10,3:1359\n60#10:1364\n70#10:1367\n53#10,3:1369\n60#10:1373\n70#10:1376\n53#10,3:1389\n53#10,3:1393\n53#10,3:1397\n53#10,3:1401\n53#10,3:1405\n53#10,3:1409\n22#11:1222\n22#11:1225\n22#11:1300\n22#11:1305\n22#11:1314\n22#11:1334\n22#11:1341\n22#11:1352\n22#11:1356\n22#11:1365\n22#11:1374\n249#12,9:1227\n259#12,4:1240\n30#13:1236\n30#13:1308\n30#13:1317\n30#13:1335\n30#13:1344\n30#13:1358\n30#13:1368\n30#13:1388\n30#13:1392\n30#13:1396\n30#13:1400\n30#13:1404\n30#13:1408\n75#14:1245\n15196#15,3:1266\n37#16,2:1325\n65#17:1350\n69#17:1354\n85#18:1377\n85#18:1378\n117#18,2:1379\n85#18:1381\n117#18,2:1382\n85#18:1384\n85#18:1385\n117#18,2:1386\n*S KotlinDebug\n*F\n+ 1 MeshGradient.kt\ncom/music/bitchord/ui/player/MeshGradientKt\n*L\n160#1:1088\n178#1:1089,3\n178#1:1093,3\n179#1:1096,6\n184#1:1102,6\n185#1:1108,6\n207#1:1124,6\n208#1:1130,6\n233#1:1136,6\n234#1:1142,6\n235#1:1148,6\n279#1:1198,6\n285#1:1204,6\n364#1:1210,6\n520#1:1246,6\n524#1:1252,6\n540#1:1258,6\n812#1:1280\n189#1:1114\n189#1:1115,4\n200#1:1119\n200#1:1120,4\n253#1:1154,3\n255#1:1157\n255#1:1158,4\n263#1:1162\n263#1:1163,3\n480#1:1226\n480#1:1244\n707#1:1264,2\n812#1:1269,10\n812#1:1279\n812#1:1281\n812#1:1282\n834#1:1283\n838#1:1284,3\n842#1:1287\n842#1:1288,3\n914#1:1291,2\n966#1:1293\n1007#1:1294,2\n302#1:1296,2\n317#1:1321\n317#1:1322,3\n302#1:1327\n335#1:1328\n335#1:1329,3\n340#1:1348,2\n340#1:1362\n274#1:1166\n274#1:1167,9\n274#1:1219\n274#1:1176,6\n274#1:1191,6\n274#1:1218\n274#1:1182,9\n274#1:1197\n274#1:1216,2\n478#1:1220\n479#1:1223\n306#1:1298\n306#1:1301\n310#1:1303\n310#1:1306\n312#1:1312\n312#1:1315\n336#1:1332\n337#1:1339\n337#1:1342\n343#1:1353\n344#1:1357\n373#1:1363\n373#1:1366\n375#1:1372\n375#1:1375\n478#1:1221\n479#1:1224\n499#1:1237,3\n306#1:1299\n306#1:1302\n310#1:1304\n310#1:1307\n310#1:1309,3\n312#1:1313\n312#1:1316\n312#1:1318,3\n336#1:1333\n336#1:1336,3\n337#1:1340\n337#1:1343\n337#1:1345,3\n343#1:1351\n344#1:1355\n342#1:1359,3\n373#1:1364\n373#1:1367\n373#1:1369,3\n375#1:1373\n375#1:1376\n626#1:1389,3\n627#1:1393,3\n628#1:1397,3\n629#1:1401,3\n630#1:1405,3\n631#1:1409,3\n478#1:1222\n479#1:1225\n306#1:1300\n310#1:1305\n312#1:1314\n336#1:1334\n337#1:1341\n343#1:1352\n344#1:1356\n373#1:1365\n375#1:1374\n486#1:1227,9\n486#1:1240,4\n499#1:1236\n310#1:1308\n312#1:1317\n336#1:1335\n337#1:1344\n342#1:1358\n373#1:1368\n626#1:1388\n627#1:1392\n628#1:1396\n629#1:1400\n630#1:1404\n631#1:1408\n517#1:1245\n803#1:1266,3\n319#1:1325,2\n343#1:1350\n344#1:1354\n172#1:1377\n178#1:1378\n178#1:1379,2\n184#1:1381\n184#1:1382,2\n203#1:1384\n520#1:1385\n520#1:1386,2\n*E\n"
)
public final class MeshGradientKt {
   @NotNull
   private static final List<Color> FallbackColors;
   @NotNull
   private static final List<SleeveLayer> SLEEVE_LAYERS;
   private static final float RAD_TO_DEG = (float) (180.0 / Math.PI);
   private static final int LAYER_FADE_MS = 1400;
   private static final float DRIFT_RADIANS = 1.4137167F;
   private static final int MESH_MASSES = 7;
   private static final float MESH_OVERSCALE = 1.15F;
   private static final float MASS_RADIUS = 0.44F;
   private static final float MASS_CORE = 0.95F;
   @NotNull
   private static final List<Pair<Float, Float>> MASS_FALLOFF;
   @NotNull
   private static final List<Float> MASS_SPEEDS;
   private static final float DRIFT_TRAVEL = 0.16F;
   @NotNull
   private static final List<Offset> LEGACY_ANCHORS;
   @NotNull
   private static final List<Float> LEGACY_SPEEDS;
   private static final int MASS_COLS = 5;
   private static final int MASS_ROWS = 4;
   private static final float MASS_MIN_SPACING = 1.2F;
   private static final int HUE_SLICES = 6;
   private static final int MASS_MAX_PER_HUE = 2;
   private static final float GROUND_SATURATION = 0.58F;
   private static final float GROUND_LIGHTNESS = 0.1F;
   private static final int VIVID_PX = 128;
   private static final float LUMA_KINK = 0.5F;
   private static final float VIVID_CHROMA_MIN = 0.16F;
   private static final float VIVID_SATURATION = 1.18F;
   private static final float VIVID_EXPOSURE = 1.0F;
   private static final float VIVID_LUMA_MIN = 0.243F;
   private static final float VIVID_LIGHT_MIN = 0.3F;
   private static final float VIVID_LIGHT_MAX = 0.55F;
   private static final float VIGNETTE_SHOULD = 0.78F;
   @NotNull
   private static final <unrepresentable> paletteCache = new LinkedHashMap<String, MeshPalette>() {
      @Override
      protected boolean removeEldestEntry(Entry<String, MeshPalette> eldest) {
         Intrinsics.checkNotNullParameter(eldest, "eldest");
         return this.size() > 64;
      }
   };
   private static final int PALETTE_CACHE_ENTRIES = 64;
   private static final int HUE_SLICE_DEGREES = 30;
   private static final int ACHROMATIC_HUE = -1;
   @NotNull
   private static final List<Float> SlotLightness;

   @FunctionKeyMeta(key = -462052914, startOffset = 5542, endOffset = 19251)
   @Composable
   public static final void MeshGradientBackground_0vH8DBg/* $VF was: MeshGradientBackground-0vH8DBg */(
      @NotNull final MeshPalette palette,
      @Nullable Modifier modifier,
      @Nullable Object trackKey,
      final int driftMillis,
      final boolean continuous,
      boolean sleeveStack,
      float blurRadius,
      final boolean animated,
      @Nullable Composer $composer,
      int $changed,
      int var10
   ) {
      Intrinsics.checkNotNullParameter(palette, "palette");
      $composer = $composer.startRestartGroup(-462052914);
      ComposerKt.sourceInformation(
         $composer,
         "C(MeshGradientBackground)N(palette,modifier,trackKey,driftMillis,continuous,sleeveStack,blurRadius:c#ui.unit.Dp,animated)171@7655L29,177@8037L59,178@8125L40,178@8101L64,183@8406L45,184@8489L39,184@8456L72,202@9463L74,206@9702L27,207@9798L847,207@9734L911,232@11079L27,233@11130L47,234@11210L489,234@11182L517,261@12474L175,273@13115L6134:MeshGradient.kt#weqrxu"
      );
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty |= $composer.changed(palette) ? 4 : 2;
      }

      if ((var10 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(modifier) ? 32 : 16;
      }

      if ((var10 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(trackKey) ? 256 : 128;
      }

      if ((var10 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(driftMillis) ? 2048 : 1024;
      }

      if ((var10 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(continuous) ? 16384 : 8192;
      }

      if ((var10 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(sleeveStack) ? 131072 : 65536;
      }

      if ((var10 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(blurRadius) ? 1048576 : 524288;
      }

      if ((var10 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(animated) ? 8388608 : 4194304;
      }

      if ($composer.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
         if ((var10 & 2) != 0) {
            modifier = Modifier.Companion;
         }

         if ((var10 & 4) != 0) {
            trackKey = null;
         }

         if ((var10 & 8) != 0) {
            driftMillis = 8000;
         }

         if ((var10 & 16) != 0) {
            continuous = false;
         }

         if ((var10 & 32) != 0) {
            sleeveStack = false;
         }

         if ((var10 & 64) != 0) {
            int $this$dp$iv = 60;
            int $i$f$getDp = 0;
            blurRadius = Dp.constructor_impl/* $VF was: constructor-impl */($this$dp$iv);
         }

         if ((var10 & 128) != 0) {
            animated = true;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-462052914, $dirty, -1, "com.music.bitchord.ui.player.MeshGradientBackground (MeshGradient.kt:170)");
         }

         final State reduceAnimation$delegate = FlowExtKt.collectAsStateWithLifecycle(
            PlayerHostKt.getPlayerSettings().getReduceAnimation(), (LifecycleOwner)null, null, null, $composer, 0, 7
         );
         ComposerKt.sourceInformationMarkerStart($composer, -1651138967, "CC(remember):MeshGradient.kt#9igjgp");
         Composer landed$delegate = $composer;
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = landed$delegate.rememberedValue();
         int var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var20/* $VF was: $i$a$-cache-MeshGradientKt$MeshGradientBackground$held$2 */ = 0;
            MeshPalette phase = palette;
            MeshPalette it = phase;
            int var23/* $VF was: $i$a$-takeIf-MeshGradientKt$MeshGradientBackground$held$2$1 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(it.getResolved() ? phase : null, null, 2, null);
            landed$delegate.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState shown = (MutableState)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState held$delegate = shown;
         MutableState var226 = palette;
         ComposerKt.sourceInformationMarkerStart($composer, -1651136170, "CC(remember):MeshGradient.kt#9igjgp");
         landed$delegate = $composer;
         invalid$iv = ($dirty & 14) == 4;
         $i$f$cache = 0;
         it$iv = landed$delegate.rememberedValue();
         var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object var242;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var242 = (Function2)it$iv;
         } else {
            MeshPalette var65 = palette;
            int var94/* $VF was: $i$a$-cache-MeshGradientKt$MeshGradientBackground$1 */ = 0;
            var242 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        if (palette.getResolved()) {
                           MeshGradientKt.MeshGradientBackground_0vH8DBg$lambda$3(held$delegate, palette);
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
            var226 = var65;
            Object value$iv = var242;
            landed$delegate.updateRememberedValue(value$iv);
            var242 = (Function2)value$iv;
         }

         Function2 var69 = var242;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var226, var69, $composer, 14 & $dirty);
         if (palette.getResolved()) {
            var226 = palette;
         } else {
            var226 = MeshGradientBackground_0vH8DBg$lambda$2(held$delegate);
            if (var226 == null) {
               var226 = palette;
            }
         }

         final MeshPalette shownx = var226;
         ComposerKt.sourceInformationMarkerStart($composer, -1651127173, "CC(remember):MeshGradient.kt#9igjgp");
         Composer var78 = $composer;
         it$iv = false;
         var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         Object it$ivx = var78.rememberedValue();
         int var101/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (it$ivx == Composer.Companion.getEmpty()) {
            int var106/* $VF was: $i$a$-cache-MeshGradientKt$MeshGradientBackground$landed$2 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(palette.getResolved(), null, 2, null);
            var78.updateRememberedValue(value$iv);
            var226 = (MutableState)value$iv;
         } else {
            var226 = (MutableState)it$ivx;
         }

         MutableState var74 = var226;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState landed$delegatex = var74;
         Boolean var229 = palette.getResolved();
         ComposerKt.sourceInformationMarkerStart($composer, -1651124523, "CC(remember):MeshGradient.kt#9igjgp");
         Composer var79 = $composer;
         it$iv = ($dirty & 14) == 4;
         var19/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
         it$ivx = var79.rememberedValue();
         var101/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         if (!it$iv && it$ivx != Composer.Companion.getEmpty()) {
            var242 = (Function2)it$ivx;
         } else {
            Boolean var219 = var229;
            int var107/* $VF was: $i$a$-cache-MeshGradientKt$MeshGradientBackground$2 */ = 0;
            var242 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        if (palette.getResolved()) {
                           MeshGradientKt.MeshGradientBackground_0vH8DBg$lambda$7(landed$delegate, true);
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
            var229 = var219;
            Object value$iv = var242;
            var79.updateRememberedValue(value$iv);
            var242 = (Function2)value$iv;
         }

         Function2 var75 = var242;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var229, var75, $composer, 0);
         Collection var80 = shownx.getColors();
         Collection var230;
         if (var80.isEmpty()) {
            it$iv = 0;
            var230 = FallbackColors;
         } else {
            var230 = var80;
         }

         Iterable var81 = CollectionsKt.take(CollectionsKt.plus(var230, FallbackColors), 4);
         it$iv = 0;
         Iterable var92 = var81;
         it$ivx = new ArrayList(CollectionsKt.collectionSizeOrDefault(var81, 10));
         var101/* $VF was: $i$a$-let-ComposerKt$cache$1$ivx */ = 0;
         int index$iv$iv = 0;

         for (Object item$iv$iv : var92) {
            int animatedMasses = index$iv$iv++;
            if (animatedMasses < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            long ground = ((Color)item$iv$iv).unbox_impl/* $VF was: unbox-impl */();
            int modifier$iv = animatedMasses;
            Collection var220 = (Collection)it$ivx;
            int var29/* $VF was: $i$a$-mapIndexed-MeshGradientKt$MeshGradientBackground$tuned$2 */ = 0;
            var220.add(Color.box_impl/* $VF was: box-impl */(tuned_DxMtmZc/* $VF was: tuned-DxMtmZc */(ground, SlotLightness.get(modifier$iv).floatValue())));
         }

         List tuned = (List)it$ivx;
         AnimationSpec colorSpec = !MeshGradientBackground_0vH8DBg$lambda$0(reduceAnimation$delegate)
               && animated
               && MeshGradientBackground_0vH8DBg$lambda$6(landed$delegatex)
            ? AnimationSpecKt.tween$default(1400, 0, null, 6, null)
            : AnimationSpecKt.snap$default(0, 1, null);
         it$iv = !MeshGradientBackground_0vH8DBg$lambda$0(reduceAnimation$delegate) && animated && MeshGradientBackground_0vH8DBg$lambda$6(landed$delegatex)
            ? AnimationSpecKt.tween$default(1400, 0, null, 6, null)
            : AnimationSpecKt.tween$default(0, 0, null, 6, null);
         $composer.startReplaceGroup(-1651097601);
         ComposerKt.sourceInformation($composer, "*200@9365L64");
         Iterable $this$mapIndexed$iv = tuned;
         index$iv$iv = 0;
         Iterable var117 = $this$mapIndexed$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
         int $i$f$mapIndexedTo = 0;
         int index$iv$ivx = 0;

         for (Object item$iv$iv : var117) {
            int var161 = index$iv$ivx++;
            if (var161 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            long propagateMinConstraints$iv = ((Color)item$iv$iv).unbox_impl/* $VF was: unbox-impl */();
            int $changed$iv = var161;
            Collection var221 = destination$iv$iv;
            int var33/* $VF was: $i$a$-mapIndexed-MeshGradientKt$MeshGradientBackground$animatedColors$1 */ = 0;
            var221.add(
               Color.box_impl/* $VF was: box-impl */(
                  SingleValueAnimationKt.animateColorAsState_euL9pac/* $VF was: animateColorAsState-euL9pac */(
                        propagateMinConstraints$iv, colorSpec, "meshColor" + $changed$iv, null, $composer, 0, 8
                     )
                     .getValue()
                     .unbox_impl/* $VF was: unbox-impl */()
               )
            );
         }

         it$ivx = (List)destination$iv$iv;
         $composer.endReplaceGroup();
         List animatedColors = (List)it$ivx;
         State baseColor$delegate = SingleValueAnimationKt.animateColorAsState_euL9pac/* $VF was: animateColorAsState-euL9pac */(
            dimmed_8_81llA/* $VF was: dimmed-8_81llA */(CollectionsKt.<Color>first(tuned).unbox_impl/* $VF was: unbox-impl */()),
            colorSpec,
            "meshBase",
            null,
            $composer,
            384,
            8
         );
         ComposerKt.sourceInformationMarkerStart($composer, -1651085719, "CC(remember):MeshGradient.kt#9igjgp");
         Composer var118 = $composer;
         boolean invalid$ivx = false;
         $i$f$mapIndexedTo = 0;
         Object it$ivxx = var118.rememberedValue();
         int var145/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (it$ivxx == Composer.Companion.getEmpty()) {
            int var151/* $VF was: $i$a$-cache-MeshGradientKt$MeshGradientBackground$phase$1 */ = 0;
            Object value$iv = AnimatableKt.Animatable$default(0.0F, 0.0F, 2, null);
            var118.updateRememberedValue(value$iv);
            var226 = (Animatable)value$iv;
         } else {
            var226 = (Animatable)it$ivxx;
         }

         Animatable var110 = var226;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final Animatable phase = var110;
         Object[] var111 = new Object[]{trackKey, MeshGradientBackground_0vH8DBg$lambda$0(reduceAnimation$delegate), continuous, animated};
         Object[] var232 = var111;
         ComposerKt.sourceInformationMarkerStart($composer, -1651081827, "CC(remember):MeshGradient.kt#9igjgp");
         Composer var119 = $composer;
         boolean invalid$ivxx = ($dirty & 29360128) == 8388608
            | $composer.changed(reduceAnimation$delegate)
            | $composer.changedInstance(phase)
            | ($dirty & 57344) == 16384
            | ($dirty & 7168) == 2048;
         $i$f$mapIndexedTo = 0;
         it$ivxx = var119.rememberedValue();
         var145/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         if (!invalid$ivxx && it$ivxx != Composer.Companion.getEmpty()) {
            var242 = (Function2)it$ivxx;
         } else {
            Object[] var222 = var111;
            int var153/* $VF was: $i$a$-cache-MeshGradientKt$MeshGradientBackground$3 */ = 0;
            var242 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               // $VF: Irreducible bytecode was duplicated to produce valid code
               @Override
               public final Object invokeSuspend(Object $result) {
                  CoroutineScope $this$LaunchedEffect = (CoroutineScope)this.L$0;
                  Object var3x = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        if (!animated || MeshGradientKt.MeshGradientBackground_0vH8DBg$lambda$0(reduceAnimation$delegate)) {
                           Animatable var5 = phase;
                           Float var7 = Boxing.boxFloat(0.0F);
                           Continuation var9 = this;
                           this.L$0 = SpillingKt.nullOutSpilledVariable($this$LaunchedEffect);
                           this.label = 1;
                           if (var5.snapTo(var7, var9) == var3x) {
                              return var3x;
                           }

                           return Unit.INSTANCE;
                        }

                        if (!continuous) {
                           Animatable var4 = phase;
                           Float var6 = Boxing.boxFloat(((Number)phase.getValue()).floatValue() + 1.4137167F);
                           AnimationSpec var8 = AnimationSpecKt.tween$default(driftMillis, 0, EasingKt.getFastOutSlowInEasing(), 2, null);
                           Continuation var10 = this;
                           this.L$0 = SpillingKt.nullOutSpilledVariable($this$LaunchedEffect);
                           this.label = 3;
                           if (Animatable.animateTo$default(var4, var6, var8, null, null, var10, 12, null) == var3x) {
                              return var3x;
                           }

                           return Unit.INSTANCE;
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

                  while (CoroutineScopeKt.isActive($this$LaunchedEffect)) {
                     Animatable var10000 = phase;
                     Float var10001 = Boxing.boxFloat(((Number)phase.getValue()).floatValue() + (float) (Math.PI * 2));
                     AnimationSpec var10002 = AnimationSpecKt.tween$default(driftMillis * 4, 0, EasingKt.getLinearEasing(), 2, null);
                     Continuation var10005 = this;
                     this.L$0 = $this$LaunchedEffect;
                     this.label = 2;
                     if (Animatable.animateTo$default(var10000, var10001, var10002, null, null, var10005, 12, null) == var3x) {
                        return var3x;
                     }
                  }

                  return Unit.INSTANCE;
               }

               @Override
               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  Function2 var3 = new <anonymous constructor>((boolean)$completion);
                  var3.L$0 = value;
                  return (Continuation<Unit>)var3;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            });
            var232 = var222;
            Object value$iv = var242;
            var119.updateRememberedValue(value$iv);
            var242 = (Function2)value$iv;
         }

         Function2 var112 = var242;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var232, var112, $composer, 0);
         ComposerKt.sourceInformationMarkerStart($composer, -1651041655, "CC(remember):MeshGradient.kt#9igjgp");
         Composer var126 = $composer;
         boolean invalid$ivxxx = false;
         it$ivxx = 0;
         var145/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = (int)var126.rememberedValue();
         int var154/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = 0;
         if (var145/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ == Composer.Companion.getEmpty()) {
            int var163/* $VF was: $i$a$-cache-MeshGradientKt$MeshGradientBackground$layersFade$1 */ = 0;
            Object value$iv = AnimatableKt.Animatable$default(1.0F, 0.0F, 2, null);
            var126.updateRememberedValue(value$iv);
            var226 = (Animatable)value$iv;
         } else {
            var226 = var145/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */;
         }

         Animatable var120 = var226;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final Animatable layersFade = var120;
         ComposerKt.sourceInformationMarkerStart($composer, -1651040003, "CC(remember):MeshGradient.kt#9igjgp");
         Composer var134 = $composer;
         it$ivxx = false;
         var145/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         var154/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = (int)var134.rememberedValue();
         int var165/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         if (var154/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ == Composer.Companion.getEmpty()) {
            int var171/* $VF was: $i$a$-cache-MeshGradientKt$MeshGradientBackground$fadingLayers$1 */ = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            var134.updateRememberedValue(value$iv);
            var226 = (MutableState)value$iv;
         } else {
            var226 = var154/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */;
         }

         MutableState var127 = var226;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final MutableState fadingLayers = var127;
         ImageBitmap var235 = shownx.getVivid();
         ComposerKt.sourceInformationMarkerStart($composer, -1651037001, "CC(remember):MeshGradient.kt#9igjgp");
         Composer var135 = $composer;
         it$ivxx = $composer.changed(shownx)
            | ($dirty & 29360128) == 8388608
            | $composer.changed(reduceAnimation$delegate)
            | $composer.changedInstance(layersFade);
         var145/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxx */ = 0;
         var154/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ = (int)var135.rememberedValue();
         var165/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
         if (!it$ivxx && var154/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */ != Composer.Companion.getEmpty()) {
            var242 = var154/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxx */;
         } else {
            ImageBitmap var223 = var235;
            int var173/* $VF was: $i$a$-cache-MeshGradientKt$MeshGradientBackground$4 */ = 0;
            var242 = (Function2)(
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                  Object L$0;
                  Object L$1;
                  int label;

                  @Override
                  public final Object invokeSuspend(Object $result) {
                     ImageBitmap next;
                     label45: {
                        Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ImageBitmap previous;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              next = shown.getVivid();
                              previous = (ImageBitmap)fadingLayers.getValue();
                              if (next == previous) {
                                 return Unit.INSTANCE;
                              }

                              if (previous != null
                                 && next != null
                                 && animated
                                 && MeshGradientKt.MeshGradientBackground_0vH8DBg$lambda$6(landed$delegate)
                                 && !MeshGradientKt.MeshGradientBackground_0vH8DBg$lambda$0(reduceAnimation$delegate)) {
                                 Animatable var8 = layersFade;
                                 Float var10 = Boxing.boxFloat(0.0F);
                                 Continuation var12 = this;
                                 this.L$0 = next;
                                 this.L$1 = SpillingKt.nullOutSpilledVariable(previous);
                                 this.label = 2;
                                 if (var8.snapTo(var10, var12) == var4) {
                                    return var4;
                                 }
                                 break;
                              }

                              fadingLayers.setValue(next);
                              Animatable var10000 = layersFade;
                              Float var10001 = Boxing.boxFloat(1.0F);
                              Continuation var10002 = this;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(next);
                              this.L$1 = SpillingKt.nullOutSpilledVariable(previous);
                              this.label = 1;
                              if (var10000.snapTo(var10001, var10002) == var4) {
                                 return var4;
                              }

                              return Unit.INSTANCE;
                           case 1:
                              previous = (ImageBitmap)this.L$1;
                              next = (ImageBitmap)this.L$0;
                              ResultKt.throwOnFailure($result);
                              return Unit.INSTANCE;
                           case 2:
                              previous = (ImageBitmap)this.L$1;
                              next = (ImageBitmap)this.L$0;
                              ResultKt.throwOnFailure($result);
                              break;
                           case 3:
                              previous = (ImageBitmap)this.L$1;
                              next = (ImageBitmap)this.L$0;
                              ResultKt.throwOnFailure($result);
                              break label45;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        Animatable var9 = layersFade;
                        Float var11 = Boxing.boxFloat(1.0F);
                        AnimationSpec var13 = AnimationSpecKt.tween$default(1400, 0, EasingKt.getFastOutSlowInEasing(), 2, null);
                        Continuation var10005 = this;
                        this.L$0 = next;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(previous);
                        this.label = 3;
                        if (Animatable.animateTo$default(var9, var11, var13, null, null, var10005, 12, null) == var4) {
                           return var4;
                        }
                     }

                     fadingLayers.setValue(next);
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
            var235 = var223;
            Object value$iv = var242;
            var135.updateRememberedValue(value$iv);
            var242 = (Function2)value$iv;
         }

         Function2 var128 = var242;
         ComposerKt.sourceInformationMarkerEnd($composer);
         EffectsKt.LaunchedEffect(var235, var128, $composer, 0);
         destination$iv$iv = CollectionsKt.take(shownx.getMasses(), 7);
         List var236;
         if (destination$iv$iv.isEmpty()) {
            $composer.startReplaceGroup(-1651012071);
            $composer.endReplaceGroup();
            var236 = CollectionsKt.emptyList();
         } else {
            $composer.startReplaceGroup(358354656);
            ComposerKt.sourceInformation($composer, "*256@12182L73,257@12279L65,258@12368L65");
            Iterable var157 = RangesKt.until((int)1, (int)7);
            var165/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = (int)destination$iv$iv;
            int $i$f$fold = 0;
            Object accumulator$iv = var165/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */;
            Iterator var182 = var157.iterator();

            while (var182.hasNext()) {
               int element$iv = ((IntIterator)var182).nextInt();
               List acc = (List)accumulator$iv;
               int var36/* $VF was: $i$a$-fold-MeshGradientKt$MeshGradientBackground$animatedMasses$1 */ = 0;
               accumulator$iv = CollectionsKt.plus(acc, (Object)CollectionsKt.last(acc));
            }

            Iterable $this$mapIndexed$ivx = CollectionsKt.take((Iterable)accumulator$iv, 7);
            var165/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
            Iterable var175 = $this$mapIndexed$ivx;
            accumulator$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$ivx, 10));
            int $i$f$mapIndexedTox = 0;
            int index$iv$ivxx = 0;

            for (Object item$iv$iv : var175) {
               int var195 = index$iv$ivxx++;
               if (var195 < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               MeshMass $composer$iv$iv = (MeshMass)item$iv$iv;
               int $changed$iv$iv = var195;
               Collection var224 = (Collection)accumulator$iv;
               int var39/* $VF was: $i$a$-mapIndexed-MeshGradientKt$MeshGradientBackground$animatedMasses$2 */ = 0;
               var224.add(
                  new MeshMass(
                     SingleValueAnimationKt.animateColorAsState_euL9pac/* $VF was: animateColorAsState-euL9pac */(
                           $composer$iv$iv.getColor_0d7_KjU/* $VF was: getColor-0d7_KjU */(),
                           colorSpec,
                           "meshMassColor" + $changed$iv$iv,
                           null,
                           $composer,
                           0,
                           8
                        )
                        .getValue()
                        .unbox_impl/* $VF was: unbox-impl */(),
                     AnimateAsStateKt.animateFloatAsState(
                           $composer$iv$iv.getX(), (AnimationSpec<Float>)it$iv, 0.0F, "meshMassX" + $changed$iv$iv, null, $composer, 0, 20
                        )
                        .getValue()
                        .floatValue(),
                     AnimateAsStateKt.animateFloatAsState(
                           $composer$iv$iv.getY(), (AnimationSpec<Float>)it$iv, 0.0F, "meshMassY" + $changed$iv$iv, null, $composer, 0, 20
                        )
                        .getValue()
                        .floatValue(),
                     null
                  )
               );
            }

            it$ivxx = (List)accumulator$iv;
            $composer.endReplaceGroup();
            var236 = (List)it$ivxx;
         }

         List animatedMasses = var236;
         long var237;
         if (animatedMasses.isEmpty()) {
            var237 = MeshGradientBackground_0vH8DBg$lambda$12(baseColor$delegate);
         } else {
            Iterable $this$map$iv = animatedMasses;
            var165/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxx */ = 0;
            Iterable var176 = $this$map$iv;
            var destination$iv$ivx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            int $i$f$mapTo = 0;

            for (Object item$iv$iv : var176) {
               MeshMass var193 = (MeshMass)item$iv$iv;
               Collection var225 = destination$iv$ivx;
               int var196/* $VF was: $i$a$-map-MeshGradientKt$MeshGradientBackground$ground$1 */ = 0;
               var225.add(Color.box_impl/* $VF was: box-impl */(var193.getColor_0d7_KjU/* $VF was: getColor-0d7_KjU */()));
            }

            var237 = groundOf((List<Color>)destination$iv$ivx);
         }

         it$ivxx = SingleValueAnimationKt.animateColorAsState_euL9pac/* $VF was: animateColorAsState-euL9pac */(
               var237, colorSpec, "meshGround", null, $composer, 384, 8
            )
            .getValue()
            .unbox_impl/* $VF was: unbox-impl */();
         Modifier var160 = SizeKt.fillMaxSize$default(modifier, 0.0F, 1, null);
         Composer var181 = $composer;
         int $changed$iv = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart(
            var181, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         Modifier var194 = var160;
         MeasurePolicy var197 = measurePolicy$iv;
         Composer var198 = var181;
         int var199 = 112 & $changed$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart(var198, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L416:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var198, 0));
         CompositionLocalMap localMap$iv$iv = var198.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(var198, var194);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         Composer $composer$iv$iv$iv = var198;
         int $changed$iv$iv$iv = 6 | 896 & var199 << 6;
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
         int var48/* $VF was: $i$a$-ReusableComposeNode-LayoutKt$Layout$1$iv$iv */ = 0;
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, var197, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.init_impl/* $VF was: init-impl */($this$Layout_u24lambda_u240$iv$iv, compositeKeyHash$iv$iv, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile_impl/* $VF was: reconcile-impl */($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set_impl/* $VF was: set-impl */($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$ivx = 14 & $changed$iv$iv$iv >> 6;
         Composer $composer$iv = $composer$iv$iv$iv;
         int var51/* $VF was: $i$a$-Layout-BoxKt$Box$1$iv */ = 0;
         ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         int $changedx = 6 | 112 & $changed$iv >> 6;
         Composer $composerx = $composer$iv;
         BoxScope $this$MeshGradientBackground_0vH8DBg_u24lambda_u2420 = BoxScopeInstance.INSTANCE;
         int var55/* $VF was: $i$a$-Box-MeshGradientKt$MeshGradientBackground$5 */ = 0;
         ComposerKt.sourceInformationMarkerStart(
            $composerx, -23445872, "C278@13298L107,284@13487L4436,274@13164L4759,363@17964L1279,363@17933L1310:MeshGradient.kt#weqrxu"
         );
         Modifier var238 = ClipKt.clipToBounds(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null));
         ComposerKt.sourceInformationMarkerStart($composerx, 1661809983, "CC(remember):MeshGradient.kt#9igjgp");
         Composer $this$cache$iv = $composerx;
         boolean invalid$ivxxxx = false;
         int $i$f$cachex = 0;
         Object it$ivxxx = $this$cache$iv.rememberedValue();
         int var60/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
         Object var253;
         if (it$ivxxx == Composer.Companion.getEmpty()) {
            Modifier var61 = var238;
            int var62/* $VF was: $i$a$-cache-MeshGradientKt$MeshGradientBackground$5$1 */ = 0;
            var253 = MeshGradientKt::MeshGradientBackground_0vH8DBg$lambda$20$0$0;
            var238 = var61;
            Object value$iv = var253;
            $this$cache$iv.updateRememberedValue(value$iv);
            var253 = (Function1)value$iv;
         } else {
            var253 = (Function1)it$ivxxx;
         }

         Function1 var63 = var253;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         Modifier var239 = BlurKt.blur_F8QBwvs$default/* $VF was: blur-F8QBwvs$default */(
            BackgroundKt.background_bw27NRU$default/* $VF was: background-bw27NRU$default */(
               GraphicsLayerModifierKt.graphicsLayer(var238, var63), (long)it$ivxx, null, 2, null
            ),
            blurRadius,
            null,
            2,
            null
         );
         ComposerKt.sourceInformationMarkerStart($composerx, 1661820360, "CC(remember):MeshGradient.kt#9igjgp");
         $this$cache$iv = $composerx;
         invalid$ivxxxx = $composer.changedInstance(phase)
            | $composer.changed(shownx)
            | ($dirty & 458752) == 131072
            | $composer.changedInstance(layersFade)
            | $composer.changedInstance(animatedMasses)
            | $composer.changedInstance(animatedColors);
         $i$f$cachex = 0;
         it$ivxxx = $this$cache$iv.rememberedValue();
         var60/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
         if (!invalid$ivxxxx && it$ivxxx != Composer.Companion.getEmpty()) {
            var253 = (Function1)it$ivxxx;
         } else {
            Modifier var211 = var239;
            int var214/* $VF was: $i$a$-cache-MeshGradientKt$MeshGradientBackground$5$2 */ = 0;
            var253 = MeshGradientKt::MeshGradientBackground_0vH8DBg$lambda$20$1$0;
            var239 = var211;
            Object value$iv = var253;
            $this$cache$iv.updateRememberedValue(value$iv);
            var253 = (Function1)value$iv;
         }

         var63 = var253;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         CanvasKt.Canvas(var239, var63, $composerx, 0);
         Modifier var240 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0F, 1, null);
         ComposerKt.sourceInformationMarkerStart($composerx, 1661960467, "CC(remember):MeshGradient.kt#9igjgp");
         $this$cache$iv = $composerx;
         invalid$ivxxxx = false;
         $i$f$cachex = 0;
         it$ivxxx = $this$cache$iv.rememberedValue();
         var60/* $VF was: $i$a$-let-ComposerKt$cache$1$ivxxxxx */ = 0;
         if (it$ivxxx == Composer.Companion.getEmpty()) {
            Modifier var212 = var240;
            int var215/* $VF was: $i$a$-cache-MeshGradientKt$MeshGradientBackground$5$3 */ = 0;
            var253 = MeshGradientKt::MeshGradientBackground_0vH8DBg$lambda$20$2$0;
            var240 = var212;
            Object value$iv = var253;
            $this$cache$iv.updateRememberedValue(value$iv);
            var253 = (Function1)value$iv;
         } else {
            var253 = (Function1)it$ivxxx;
         }

         var63 = var253;
         ComposerKt.sourceInformationMarkerEnd($composerx);
         CanvasKt.Canvas(var240, var63, $composerx, 54);
         ComposerKt.sourceInformationMarkerEnd($composerx);
         ComposerKt.sourceInformationMarkerEnd($composer$iv);
         $composer$iv$iv$iv.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer$iv$iv$iv);
         ComposerKt.sourceInformationMarkerEnd(var198);
         ComposerKt.sourceInformationMarkerEnd(var181);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         $composer.skipToGroupEnd();
      }

      ScopeUpdateScope var241 = $composer.endRestartGroup();
      if (var241 != null) {
         var241.updateScope(MeshGradientKt::MeshGradientBackground_0vH8DBg$lambda$21);
      }
   }

   private static final void drawSleeveStack(DrawScope $this$drawSleeveStack, ImageBitmap art, float phase, float alpha) {
      if (!(alpha <= 0.004F)) {
         long var5/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$drawSleeveStack.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
         int var7/* $VF was: $i$f$getWidth-impl */ = 0;
         long value$iv$iv = var5/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
         int $i$f$unpackFloat1 = 0;
         int bits$iv$iv$iv = (int)(value$iv$iv >> 32);
         int $i$f$floatFromBits = 0;
         float width = Float.intBitsToFloat(bits$iv$iv$iv);
         long var6/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */ = $this$drawSleeveStack.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
         int var38/* $VF was: $i$f$getHeight-impl */ = 0;
         long value$iv$ivx = var6/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */;
         bits$iv$iv$iv = 0;
         $i$f$floatFromBits = (int)(value$iv$ivx & 4294967295L);
         int $i$f$floatFromBitsx = 0;
         float height = Float.intBitsToFloat($i$f$floatFromBits);
         Iterable $this$forEach$iv = SLEEVE_LAYERS;
         var7/* $VF was: $i$f$getWidth-impl */ = 0;

         for (Object element$iv : $this$forEach$iv) {
            SleeveLayer layer = (SleeveLayer)element$iv;
            bits$iv$iv$iv = 0;
            $i$f$floatFromBits = RangesKt.coerceAtLeast(MathKt.roundToInt(width * layer.getScale()), 1);
            float track = phase * layer.getTrack() + layer.getStart();
            DrawScope $this$withTransform$iv = $this$drawSleeveStack;
            int $i$f$withTransform = 0;
            DrawContext $this$withTransform_u24lambda_u240$iv = $this$withTransform$iv.getDrawContext();
            int var17/* $VF was: $i$a$-with-DrawScopeKt$withTransform$1$iv */ = 0;
            long previousSize$iv = $this$withTransform_u24lambda_u240$iv.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
            $this$withTransform_u24lambda_u240$iv.getCanvas().save();

            try {
               DrawTransform $this$drawSleeveStack_u24lambda_u240_u240 = $this$withTransform_u24lambda_u240$iv.getTransform();
               int var21/* $VF was: $i$a$-withTransform-MeshGradientKt$drawSleeveStack$1$1 */ = 0;
               $this$drawSleeveStack_u24lambda_u240_u240.translate(
                  width * layer.getCx() + width * layer.getOrbit() * (float)Math.cos(track),
                  height * layer.getCy() + width * layer.getOrbit() * (float)Math.sin(track)
               );
               $this$drawSleeveStack_u24lambda_u240_u240.rotate_Uv8p0NA/* $VF was: rotate-Uv8p0NA */(
                  phase * layer.getSpin() * (float) (180.0 / Math.PI) + layer.getStart() * 2.0F,
                  Offset.Companion.getZero_F1C5BW0/* $VF was: getZero-F1C5BW0 */()
               );
               $this$drawSleeveStack_u24lambda_u240_u240.scale_0AR0LA0/* $VF was: scale-0AR0LA0 */(
                  (float)$i$f$floatFromBits / art.getWidth(),
                  (float)$i$f$floatFromBits / art.getHeight(),
                  Offset.Companion.getZero_F1C5BW0/* $VF was: getZero-F1C5BW0 */()
               );
               DrawScope $this$drawSleeveStack_u24lambda_u240_u241 = $this$withTransform$iv;
               var21/* $VF was: $i$a$-withTransform-MeshGradientKt$drawSleeveStack$1$1 */ = 0;
               float x$iv = -art.getWidth() / 2.0F;
               float y$iv = -art.getHeight() / 2.0F;
               int $i$f$Offset = 0;
               float val1$iv$iv = x$iv;
               float val2$iv$iv = y$iv;
               int $i$f$packFloats = 0;
               long v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv);
               long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
               DrawScope.drawImage_gbVJVH8$default/* $VF was: drawImage-gbVJVH8$default */(
                  $this$drawSleeveStack_u24lambda_u240_u241,
                  art,
                  Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L),
                  alpha * layer.getOpacity(),
                  null,
                  null,
                  0,
                  56,
                  null
               );
            } finally {
               $this$withTransform_u24lambda_u240$iv.getCanvas().restore();
               $this$withTransform_u24lambda_u240$iv.setSize_uvyYCjk/* $VF was: setSize-uvyYCjk */(previousSize$iv);
            }
         }
      }
   }

   @FunctionKeyMeta(key = 763368457, startOffset = 24998, endOffset = 26803)
   @Composable
   @NotNull
   public static final MeshPalette rememberArtworkColors(
      @Nullable final String imageUrl, @Nullable final ImageBitmap canvasFrame, @Nullable Composer $composer, int $changed, int var4
   ) {
      ComposerKt.sourceInformationMarkerStart(
         $composer,
         763368457,
         "C(rememberArtworkColors)N(imageUrl,canvasFrame)516@25131L7,519@25310L132,523@25473L700,523@25448L725,539@26207L575,539@26179L603:MeshGradient.kt#weqrxu"
      );
      if ((var4 & 2) != 0) {
         canvasFrame = null;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(763368457, $changed, -1, "com.music.bitchord.ui.player.rememberArtworkColors (MeshGradient.kt:515)");
      }

      CompositionLocal palette$delegate = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
      Composer $composer$iv = $composer;
      int $changed$iv = 0;
      int $i$f$getCurrent = 0;
      ComposerKt.sourceInformationMarkerStart($composer$iv, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      Object $i$f$cache = $composer$iv.consume(palette$delegate);
      ComposerKt.sourceInformationMarkerEnd($composer$iv);
      final PlatformContext context = (PlatformContext)$i$f$cache;
      ComposerKt.sourceInformationMarkerStart($composer, -842310323, "CC(remember):MeshGradient.kt#9igjgp");
      Composer var25 = $composer;
      boolean invalid$iv = ($changed & 14 ^ 6) > 4 && $composer.changed(imageUrl) || ($changed & 6) == 4;
      int $i$f$cachex = 0;
      Object it$iv = var25.rememberedValue();
      int var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var43;
      if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
         var43 = it$iv;
      } else {
         label60: {
            int var13/* $VF was: $i$a$-cache-MeshGradientKt$rememberArtworkColors$palette$2 */ = 0;
            if (imageUrl != null) {
               String value$iv = imageUrl;
               var var15 = paletteCache;
               String p0 = value$iv;
               int var17/* $VF was: $i$a$-let-MeshGradientKt$rememberArtworkColors$palette$2$1 */ = 0;
               var10000 = (MeshPalette)var15.get((Object)p0);
               if (var10000 != null) {
                  break label60;
               }
            }

            var10000 = new MeshPalette(FallbackColors, false, null, null, 12, null);
         }

         Object value$iv = SnapshotStateKt.mutableStateOf$default(var10000, null, 2, null);
         var25.updateRememberedValue(value$iv);
         var43 = value$iv;
      }

      MutableState var21 = (MutableState)var43;
      ComposerKt.sourceInformationMarkerEnd($composer);
      final MutableState palette$delegatex = var21;
      String var44 = imageUrl;
      ComposerKt.sourceInformationMarkerStart($composer, -842304539, "CC(remember):MeshGradient.kt#9igjgp");
      Composer var26 = $composer;
      invalid$iv = (($changed & 14 ^ 6) > 4 && $composer.changed(imageUrl) || ($changed & 6) == 4)
         | $composer.changedInstance(context)
         | $composer.changed(palette$delegatex);
      $i$f$cachex = 0;
      it$iv = var26.rememberedValue();
      var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      Object var46;
      if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
         var46 = (Function2)it$iv;
      } else {
         String var19 = imageUrl;
         int var38/* $VF was: $i$a$-cache-MeshGradientKt$rememberArtworkColors$1 */ = 0;
         var46 = (Function2)(
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               Object L$0;
               Object L$1;
               Object L$2;
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  Object var10000;
                  label40: {
                     Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     ImageRequest request;
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           if (imageUrl == null) {
                              return Unit.INSTANCE;
                           }

                           request = ArtworkPixels_jvmKt.forPixelAccess(new Builder(context).data(imageUrl).size(128)).build();
                           ImageLoader var11 = SingletonImageLoader.get(context);
                           Continuation var10002 = this;
                           this.L$0 = SpillingKt.nullOutSpilledVariable(request);
                           this.label = 1;
                           var10000 = var11.execute(request, var10002);
                           if (var10000 == var6) {
                              return var6;
                           }
                           break;
                        case 1:
                           request = (ImageRequest)this.L$0;
                           ResultKt.throwOnFailure($result);
                           var10000 = $result;
                           break;
                        case 2:
                           ImageBitmap bitmap = (ImageBitmap)this.L$2;
                           ImageResult result = (ImageResult)this.L$1;
                           request = (ImageRequest)this.L$0;
                           ResultKt.throwOnFailure($result);
                           var10000 = $result;
                           break label40;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     ImageResult result = (ImageResult)var10000;
                     SuccessResult var12 = result instanceof SuccessResult ? (SuccessResult)result : null;
                     if ((result instanceof SuccessResult ? (SuccessResult)result : null) == null) {
                        return Unit.INSTANCE;
                     }

                     Image var13 = var12.getImage();
                     if (var13 == null) {
                        return Unit.INSTANCE;
                     }

                     ImageBitmap var14 = ArtworkPixels_jvmKt.toImageBitmap(var13);
                     if (var14 == null) {
                        return Unit.INSTANCE;
                     }

                     final ImageBitmap bitmap = var14;
                     CoroutineContext var15 = Dispatchers.getDefault();
                     Function2 var10001 = (Function2)(
                        new Function2<CoroutineScope, Continuation<? super MeshPalette>, Object>(null) {
                           int label;

                           @Override
                           public final Object invokeSuspend(Object $result) {
                              IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              switch (this.label) {
                                 case 0:
                                    ResultKt.throwOnFailure($result);
                                    return new MeshPalette(
                                       MeshGradientKt.paletteOf(bitmap), false, MeshGradientKt.massesOf(bitmap), MeshGradientKt.vividLayers(bitmap), 2, null
                                    );
                                 default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }
                           }

                           @Override
                           public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                              return new <anonymous constructor>($completion);
                           }

                           public final Object invoke(CoroutineScope p1, Continuation<? super MeshPalette> p2) {
                              return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                           }
                        }
                     );
                     Continuation var16 = this;
                     this.L$0 = SpillingKt.nullOutSpilledVariable(request);
                     this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                     this.L$2 = SpillingKt.nullOutSpilledVariable(bitmap);
                     this.label = 2;
                     var10000 = BuildersKt.withContext(var15, var10001, var16);
                     if (var10000 == var6) {
                        return var6;
                     }
                  }

                  MeshPalette found = (MeshPalette)var10000;
                  MeshGradientKt.paletteCache.put(imageUrl, found);
                  MeshGradientKt.rememberArtworkColors$lambda$2(palette$delegate, found);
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
         var44 = var19;
         Object value$iv = var46;
         var26.updateRememberedValue(value$iv);
         var46 = (Function2)value$iv;
      }

      Function2 var22 = var46;
      ComposerKt.sourceInformationMarkerEnd($composer);
      EffectsKt.LaunchedEffect(var44, var22, $composer, 14 & $changed);
      ImageBitmap var45 = canvasFrame;
      ComposerKt.sourceInformationMarkerStart($composer, -842281176, "CC(remember):MeshGradient.kt#9igjgp");
      Composer var27 = $composer;
      invalid$iv = $composer.changedInstance(canvasFrame) | $composer.changed(palette$delegatex);
      $i$f$cachex = 0;
      it$iv = var27.rememberedValue();
      var12/* $VF was: $i$a$-let-ComposerKt$cache$1$iv */ = 0;
      if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
         var46 = (Function2)it$iv;
      } else {
         ImageBitmap var42 = canvasFrame;
         int var39/* $VF was: $i$a$-cache-MeshGradientKt$rememberArtworkColors$2 */ = 0;
         var46 = (Function2)(
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               Object L$0;
               int label;

               @Override
               public final Object invokeSuspend(Object $result) {
                  Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  Object var10000;
                  switch (this.label) {
                     case 0: {
                        ResultKt.throwOnFailure($result);
                        if (canvasFrame == null) {
                           return Unit.INSTANCE;
                        }

                        final ImageBitmap frame = canvasFrame;
                        if (FrameHeuristicsKt.isLikelyBlackFrame(frame)) {
                           return Unit.INSTANCE;
                        }

                        CoroutineContext var6 = Dispatchers.getDefault();
                        Function2 var10001 = (Function2)(
                           new Function2<CoroutineScope, Continuation<? super MeshPalette>, Object>(null) {
                              int label;

                              @Override
                              public final Object invokeSuspend(Object $result) {
                                 IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                 switch (this.label) {
                                    case 0:
                                       ResultKt.throwOnFailure($result);
                                       return new MeshPalette(
                                          MeshGradientKt.paletteOf(frame), false, MeshGradientKt.massesOf(frame), MeshGradientKt.vividLayers(frame), 2, null
                                       );
                                    default:
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }
                              }

                              @Override
                              public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                 return new <anonymous constructor>($completion);
                              }

                              public final Object invoke(CoroutineScope p1, Continuation<? super MeshPalette> p2) {
                                 return ((<unrepresentable>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                              }
                           }
                        );
                        Continuation var10002 = this;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(frame);
                        this.label = 1;
                        var10000 = BuildersKt.withContext(var6, var10001, var10002);
                        if (var10000 == var4) {
                           return var4;
                        }
                        break;
                     }
                     case 1: {
                        ImageBitmap frame = (ImageBitmap)this.L$0;
                        ResultKt.throwOnFailure($result);
                        var10000 = $result;
                        break;
                     }
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  MeshPalette read = (MeshPalette)var10000;
                  MeshGradientKt.rememberArtworkColors$lambda$2(palette$delegate, read);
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
         var45 = var42;
         Object value$iv = var46;
         var27.updateRememberedValue(value$iv);
         var46 = (Function2)value$iv;
      }

      Function2 var23 = var46;
      ComposerKt.sourceInformationMarkerEnd($composer);
      EffectsKt.LaunchedEffect(var45, var23, $composer, 14 & $changed >> 3);
      MeshPalette var24 = rememberArtworkColors$lambda$1(palette$delegatex);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      ComposerKt.sourceInformationMarkerEnd($composer);
      return var24;
   }

   private static final ImageBitmap vividLayers(ImageBitmap $this$vividLayers) {
      int width = $this$vividLayers.getWidth();
      int height = $this$vividLayers.getHeight();
      if (width >= 2 && height >= 2) {
         int[] source = ArtworkPixelsKt.argbPixels($this$vividLayers);
         int[] out = new int[16384];

         for (int cellY = 0; cellY < 128; cellY++) {
            int y0 = cellY * height / 128;
            int y1 = RangesKt.coerceAtMost(RangesKt.coerceAtLeast((cellY + 1) * height / 128, y0 + 1), height);

            for (int cellX = 0; cellX < 128; cellX++) {
               int x0 = cellX * width / 128;
               int x1 = RangesKt.coerceAtMost(RangesKt.coerceAtLeast((cellX + 1) * width / 128, x0 + 1), width);
               long red = 0L;
               long green = 0L;
               long blue = 0L;
               long counted = 0L;

               for (int y = y0; y < y1; y++) {
                  int row = y * width;

                  for (int x = x0; x < x1; x++) {
                     int argb = source[row + x];
                     red += argb >> 16 & 0xFF;
                     green += argb >> 8 & 0xFF;
                     blue += argb & 0xFF;
                     long var23 = counted;
                     counted = var23 + 1L;
                  }
               }

               out[cellY * 128 + cellX] = 0xFF000000 | (int)(red / counted) << 16 | (int)(green / counted) << 8 | (int)(blue / counted);
            }
         }

         Iterable $this$forEach$iv = ArraysKt.getIndices(out);
         int $i$f$forEach = 0;
         Iterator var27 = $this$forEach$iv.iterator();

         while (var27.hasNext()) {
            int element$iv = ((IntIterator)var27).nextInt();
            int index = element$iv;
            int var30/* $VF was: $i$a$-forEach-MeshGradientKt$vividLayers$1 */ = 0;
            out[index] = oversaturated(out[index]);
         }

         return ArtworkPixels_jvmKt.imageBitmapOf(out, 128, 128);
      } else {
         return null;
      }
   }

   private static final int oversaturated(int $this$oversaturated) {
      float[] hsl = hslOf($this$oversaturated);
      if (hsl[1] > 0.16F) {
         hsl[1] = RangesKt.coerceAtMost(hsl[1] * 1.18F, 1.0F);
      }

      hsl[2] = RangesKt.coerceIn(hsl[2] * 1.0F, 0.3F, 0.55F);
      float chroma = hsl[1];
      int argb = ColorUtils.INSTANCE.HSLToColor(hsl);
      if (displayLuma(argb) >= 0.243F) {
         return argb;
      }

      if (hsl[2] < 0.5F) {
         hsl[2] = RangesKt.coerceAtMost(hsl[2] * 0.243F / displayLuma(argb), 0.5F);
         argb = ColorUtils.INSTANCE.HSLToColor(hsl);
      }

      if (displayLuma(argb) >= 0.243F) {
         return argb;
      }

      ColorUtils var10000 = ColorUtils.INSTANCE;
      float[] var10001 = Arrays.copyOf(hsl, hsl.length);
      Intrinsics.checkNotNullExpressionValue(var10001, "copyOf(...)");
      float[] var5 = var10001;
      float[] $this$oversaturated_u24lambda_u240 = var5;
      ColorUtils var8 = var10000;
      int var7/* $VF was: $i$a$-apply-MeshGradientKt$oversaturated$grey$1 */ = 0;
      $this$oversaturated_u24lambda_u240[1] = 0.0F;
      float grey = displayLuma(var8.HSLToColor(var5));
      hsl[1] = chroma * RangesKt.coerceIn((0.243F - grey) / (displayLuma(argb) - grey), 0.0F, 1.0F);
      return ColorUtils.INSTANCE.HSLToColor(hsl);
   }

   private static final float displayLuma(int $this$displayLuma) {
      return (($this$displayLuma >> 16 & 0xFF) * 0.2126F + ($this$displayLuma >> 8 & 0xFF) * 0.7152F + ($this$displayLuma & 0xFF) * 0.0722F) / 255.0F;
   }

   private static final List<MeshMass> massesOf(ImageBitmap bitmap) {
      int width = bitmap.getWidth();
      int height = bitmap.getHeight();
      if (width > 0 && height > 0) {
         long[] red = new long[20];
         long[] green = new long[20];
         long[] blue = new long[20];
         long[] counted = new long[20];
         int[] $this$forEachIndexed$iv = ArtworkPixelsKt.argbPixels(bitmap);
         int $i$f$forEachIndexed = 0;
         int index$iv = 0;
         int $this$map$iv = 0;

         for (int $i$f$map = $this$forEachIndexed$iv.length; $this$map$iv < $i$f$map; $this$map$iv++) {
            int item$iv = $this$forEachIndexed$iv[$this$map$iv];
            int var10000 = index$iv++;
            int destination$iv$iv = item$iv;
            int index = var10000;
            int var15/* $VF was: $i$a$-forEachIndexed-MeshGradientKt$massesOf$1 */ = 0;
            int col = index % width * 5 / width;
            int row = index / width * 4 / height;
            int cell = RangesKt.coerceIn(row, 0, 3) * 5 + RangesKt.coerceIn(col, 0, 4);
            red[cell] += destination$iv$iv >> 16 & 0xFF;
            green[cell] += destination$iv$iv >> 8 & 0xFF;
            blue[cell] += destination$iv$iv & 0xFF;
            int cellx = counted[cell]++;
         }

         Iterable $this$mapNotNull$iv = ArraysKt.getIndices(red);
         index$iv = 0;
         Iterable var35 = $this$mapNotNull$iv;
         var destination$iv$iv = new ArrayList();
         int $i$f$mapNotNullTo = 0;
         Iterable $this$forEach$iv$iv$iv = var35;
         int $i$f$forEach = 0;
         Iterator var53 = $this$forEach$iv$iv$iv.iterator();

         while (var53.hasNext()) {
            int element$iv$iv$iv = ((IntIterator)var53).nextInt();
            int element$iv$iv = element$iv$iv$iv;
            int var62/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
            int cell = element$iv$iv;
            int var20/* $VF was: $i$a$-mapNotNull-MeshGradientKt$massesOf$cells$1 */ = 0;
            long count = counted[cell];
            MassCandidate var66;
            if (count == 0L) {
               var66 = null;
            } else {
               int r = RangesKt.coerceIn((int)(red[cell] / count), 0, 255);
               int g = RangesKt.coerceIn((int)(green[cell] / count), 0, 255);
               int b = RangesKt.coerceIn((int)(blue[cell] / count), 0, 255);
               int average = 0xFF000000 | r << 16 | g << 8 | b;
               var66 = new MassCandidate(
                  cell % 5, cell / 5, hslOf(average)[0], asMass_8_81llA/* $VF was: asMass-8_81llA */(ColorKt.Color(average)), massScore(hslOf(average)), null
               );
            }

            if (var66 != null) {
               Object it$iv$iv = var66;
               int var28/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
               destination$iv$iv.add(it$iv$iv);
            }
         }

         List cells = (List)destination$iv$iv;
         ArrayList picked = new ArrayList(7);
         int[] perHue = new int[6];
         Iterable $this$sortedByDescending$iv = cells;
         $i$f$mapNotNullTo = 0;

         for (MassCandidate candidate : CollectionsKt.sortedWith($this$sortedByDescending$iv, new MeshGradientKt$massesOf$$inlined$sortedByDescending$1())) {
            if (picked.size() == 7) {
               break;
            }

            $i$f$mapNotNullTo = (int)(candidate.getHue() / 60.0F) % 6;
            if (perHue[$i$f$mapNotNullTo] < 2) {
               $this$forEach$iv$iv$iv = picked;
               $i$f$forEach = 0;
               boolean var67;
               if ($this$forEach$iv$iv$iv instanceof Collection && ((Collection)$this$forEach$iv$iv$iv).isEmpty()) {
                  var67 = false;
               } else {
                  label98: {
                     for (Object element$iv : $this$forEach$iv$iv$iv) {
                        MassCandidate it = (MassCandidate)element$iv;
                        int var63/* $VF was: $i$a$-any-MeshGradientKt$massesOf$3 */ = 0;
                        if (spacingFrom(candidate, it) < 1.2F) {
                           var67 = true;
                           break label98;
                        }
                     }

                     var67 = false;
                  }
               }

               if (!var67) {
                  int var48 = perHue[$i$f$mapNotNullTo]++;
                  picked.add(candidate);
               }
            }
         }

         Iterable $this$map$ivx = picked;
         int $i$f$map = 0;
         Iterable var45 = $this$map$ivx;
         $this$forEach$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivx, 10));
         $i$f$forEach = 0;

         for (Object item$iv$iv : var45) {
            MassCandidate var61 = (MassCandidate)item$iv$iv;
            Collection var29 = $this$forEach$iv$iv$iv;
            int var64/* $VF was: $i$a$-map-MeshGradientKt$massesOf$4 */ = 0;
            var29.add(new MeshMass(var61.getColor_0d7_KjU/* $VF was: getColor-0d7_KjU */(), (var61.getCol() + 0.5F) / 5, (var61.getRow() + 0.5F) / 4, null));
         }

         return (List<MeshMass>)$this$forEach$iv$iv$iv;
      } else {
         return CollectionsKt.emptyList();
      }
   }

   private static final float spacingFrom(MassCandidate $this$spacingFrom, MassCandidate other) {
      float dx = $this$spacingFrom.getCol() - other.getCol();
      float dy = $this$spacingFrom.getRow() - other.getRow();
      return (float)Math.sqrt(dx * dx + dy * dy);
   }

   private static final float massScore(float[] cell) {
      return (float)Math.pow(cell[1], 0.7F) * (1.0F - Math.abs(cell[2] - 0.42F) * 1.6F);
   }

   private static final long asMass_8_81llA/* $VF was: asMass-8_81llA */(long $this$asMass_u2d8_81llA) {
      float[] hsl = hsl_8_81llA/* $VF was: hsl-8_81llA */($this$asMass_u2d8_81llA);
      hsl[1] = RangesKt.coerceIn(hsl[1] * 3.0F, 0.6F, 0.98F);
      hsl[2] = RangesKt.coerceIn(0.04F + hsl[2], 0.19F, 0.33F);
      return ColorKt.Color(ColorUtils.INSTANCE.HSLToColor(hsl));
   }

   private static final Pair<Float, Color>[] vignette(float alpha) {
      return new Pair[]{
         TuplesKt.to(0.0F, Color.box_impl/* $VF was: box-impl */(Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */())),
         TuplesKt.to(0.78F, Color.box_impl/* $VF was: box-impl */(Color.Companion.getTransparent_0d7_KjU/* $VF was: getTransparent-0d7_KjU */())),
         TuplesKt.to(
            1.0F,
            Color.box_impl/* $VF was: box-impl */(
               Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                  Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), alpha, 0.0F, 0.0F, 0.0F, 14, null
               )
            )
         )
      };
   }

   private static final long groundOf(List<Color> masses) {
      long red = 0L;
      long green = 0L;
      long blue = 0L;
      Iterable $this$forEach$iv = masses;
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         long mass = ((Color)element$iv).unbox_impl/* $VF was: unbox-impl */();
         int var7/* $VF was: $i$a$-forEach-MeshGradientKt$groundOf$1 */ = 0;
         int argb = ColorKt.toArgb_8_81llA/* $VF was: toArgb-8_81llA */(mass);
         red += argb >> 16 & 0xFF;
         green += argb >> 8 & 0xFF;
         blue += argb & 0xFF;
      }

      int count = RangesKt.coerceAtLeast(masses.size(), 1);
      $i$f$forEach = 0xFF000000 | (int)(red / count) << 16 | (int)(green / count) << 8 | (int)(blue / count);
      float[] hsl = hslOf($i$f$forEach);
      hsl[1] = 0.58F;
      hsl[2] = 0.1F;
      return ColorKt.Color(ColorUtils.INSTANCE.HSLToColor(hsl));
   }

   private static final List<Color> paletteOf(ImageBitmap bitmap) {
      Collection $this$sortedByDescending$iv = swatches(bitmap, true);
      Collection var10000;
      if ($this$sortedByDescending$iv.isEmpty()) {
         int var3/* $VF was: $i$a$-ifEmpty-MeshGradientKt$paletteOf$found$1 */ = 0;
         var10000 = swatches(bitmap, false);
      } else {
         var10000 = $this$sortedByDescending$iv;
      }

      Iterable var4 = var10000;
      int $i$f$sortedByDescending = 0;
      List found = spreadByHue(CollectionsKt.sortedWith(var4, new MeshGradientKt$paletteOf$$inlined$sortedByDescending$1<>()));
      return found.isEmpty() ? FallbackColors : (found.size() >= 4 ? CollectionsKt.take(found, 4) : expandedTo(found, 4));
   }

   private static final List<Swatch> swatches(ImageBitmap $this$swatches, boolean clearFilters) {
      return ArtworkPixels_jvmKt.paletteSwatches($this$swatches, 24, clearFilters);
   }

   private static final float score(Swatch $this$score) {
      float[] hsl = hslOf($this$score.getRgb());
      float chroma = 0.1F + hsl[1] * hsl[1];
      float ground = hsl[2] < 0.06F ? 0.3F : (hsl[2] > 0.95F ? 0.4F : 1.0F);
      return $this$score.getPopulation() * chroma * ground * (1.0F - Math.abs(hsl[2] - 0.38F) * 1.35F);
   }

   private static final List<Color> spreadByHue(List<Swatch> $this$spreadByHue) {
      LinkedHashMap best = new LinkedHashMap();
      Iterable $this$forEach$iv = $this$spreadByHue;
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         Swatch swatch = (Swatch)element$iv;
         int var7/* $VF was: $i$a$-forEach-MeshGradientKt$spreadByHue$1 */ = 0;
         float[] hsl = hslOf(swatch.getRgb());
         int slice = hsl[1] < 0.18F ? -1 : (int)hsl[0] / 30;
         if (!best.containsKey(slice)) {
            best.put(slice, Color.box_impl/* $VF was: box-impl */(ColorKt.Color(swatch.getRgb())));
         }
      }

      Collection var10000 = best.values();
      Intrinsics.checkNotNullExpressionValue(var10000, "<get-values>(...)");
      return CollectionsKt.toList(var10000);
   }

   private static final List<Color> expandedTo(List<Color> $this$expandedTo, int count) {
      List out = CollectionsKt.toMutableList($this$expandedTo);

      for (int step = 1; out.size() < count; step++) {
         out.add(
            Color.box_impl/* $VF was: box-impl */(
               shifted_ek8zF_U/* $VF was: shifted-ek8zF_U */(
                  ((Color)$this$expandedTo.get((out.size() - $this$expandedTo.size()) % $this$expandedTo.size())).unbox_impl/* $VF was: unbox-impl */(),
                  24.0F * step,
                  0.12F * step
               )
            )
         );
      }

      return out;
   }

   private static final long shifted_ek8zF_U/* $VF was: shifted-ek8zF_U */(long $this$shifted_u2dek8zF_U, float hue, float lightness) {
      float[] hsl = hsl_8_81llA/* $VF was: hsl-8_81llA */($this$shifted_u2dek8zF_U);
      hsl[0] = (hsl[0] + hue) % 360.0F;
      hsl[2] = RangesKt.coerceIn(hsl[2] + lightness, 0.2F, 0.7F);
      return ColorKt.Color(ColorUtils.INSTANCE.HSLToColor(hsl));
   }

   private static final float[] hsl_8_81llA/* $VF was: hsl-8_81llA */(long $this$hsl_u2d8_81llA) {
      return hslOf(ColorKt.toArgb_8_81llA/* $VF was: toArgb-8_81llA */($this$hsl_u2d8_81llA));
   }

   private static final float[] hslOf(int argb) {
      float[] var1 = new float[3];
      float[] it = var1;
      int var3/* $VF was: $i$a$-also-MeshGradientKt$hslOf$1 */ = 0;
      ColorUtils.INSTANCE.colorToHSL(argb, it);
      return var1;
   }

   private static final long tuned_DxMtmZc/* $VF was: tuned-DxMtmZc */(long $this$tuned_u2dDxMtmZc, float lightness) {
      float[] hsl = hsl_8_81llA/* $VF was: hsl-8_81llA */($this$tuned_u2dDxMtmZc);
      hsl[1] = RangesKt.coerceIn(hsl[1] * 1.55F, 0.45F, 0.92F);
      hsl[2] = RangesKt.coerceIn(hsl[2] * 0.55F * lightness, 0.07F, 0.3F);
      return ColorKt.Color(ColorUtils.INSTANCE.HSLToColor(hsl));
   }

   private static final long deepened_8_81llA/* $VF was: deepened-8_81llA */(long $this$deepened_u2d8_81llA) {
      float[] hsl = hsl_8_81llA/* $VF was: hsl-8_81llA */($this$deepened_u2d8_81llA);
      hsl[2] = RangesKt.coerceAtLeast(hsl[2] * 0.55F, 0.04F);
      return ColorKt.Color(ColorUtils.INSTANCE.HSLToColor(hsl));
   }

   private static final long dimmed_8_81llA/* $VF was: dimmed-8_81llA */(long $this$dimmed_u2d8_81llA) {
      float[] hsl = new float[3];
      ColorUtils.INSTANCE.colorToHSL(ColorKt.toArgb_8_81llA/* $VF was: toArgb-8_81llA */($this$dimmed_u2d8_81llA), hsl);
      hsl[2] = 0.12F;
      return ColorKt.Color(ColorUtils.INSTANCE.HSLToColor(hsl));
   }

   private static final Unit MeshGradientBackground_0vH8DBg$lambda$20$0$0(GraphicsLayerScope $this$graphicsLayer) {
      Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
      $this$graphicsLayer.setScaleX(1.15F);
      $this$graphicsLayer.setScaleY(1.15F);
      return Unit.INSTANCE;
   }

   private static final Unit MeshGradientBackground_0vH8DBg$lambda$20$1$0(
      Animatable $phase,
      MeshPalette $shown,
      boolean $sleeveStack,
      MutableState $fadingLayers,
      Animatable $layersFade,
      List $animatedMasses,
      List $animatedColors,
      DrawScope $this$Canvas
   ) {
      Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
      float drift = ((Number)$phase.getValue()).floatValue();
      ImageBitmap sleeve = $shown.getResolved() && $sleeveStack ? $shown.getVivid() : null;
      if (sleeve != null) {
         ImageBitmap var10000 = (ImageBitmap)$fadingLayers.getValue();
         if (var10000 != null) {
            ImageBitmap outgoing = var10000;
            int var13/* $VF was: $i$a$-let-MeshGradientKt$MeshGradientBackground$5$2$1$1 */ = 0;
            if (outgoing != sleeve) {
               drawSleeveStack($this$Canvas, outgoing, drift, 1.0F);
            }
         } else {
            var10000 = null;
         }

         drawSleeveStack($this$Canvas, sleeve, drift, ((Number)$layersFade.getValue()).floatValue());
      } else if (!$animatedMasses.isEmpty() && $shown.getResolved()) {
         Iterable $this$forEachIndexed$iv = $animatedMasses;
         int $i$f$forEachIndexed = 0;
         int index$iv = 0;

         for (Object item$iv : $this$forEachIndexed$iv) {
            int var91 = index$iv++;
            if (var91 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            MeshMass var97 = (MeshMass)item$iv;
            int index = var91;
            int var108/* $VF was: $i$a$-forEachIndexed-MeshGradientKt$MeshGradientBackground$5$2$1$2 */ = 0;
            long var112/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
            int var115/* $VF was: $i$f$getWidth-impl */ = 0;
            long value$iv$iv = var112/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
            int $i$f$unpackFloat1 = 0;
            int bits$iv$iv$iv = (int)(value$iv$iv >> 32);
            int $i$f$floatFromBits = 0;
            float var200 = Float.intBitsToFloat(bits$iv$iv$iv);
            var112/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
            var115/* $VF was: $i$f$getWidth-impl */ = 0;
            value$iv$iv = var112/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
            $i$f$unpackFloat1 = 0;
            bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
            $i$f$floatFromBits = 0;
            float ratio = var200 / Float.intBitsToFloat(bits$iv$iv$iv);
            float u = RangesKt.coerceIn(
               var97.getX() + 0.16F * (float)Math.cos(drift * MASS_SPEEDS.get(index % MASS_SPEEDS.size()).floatValue() + index * 1.7F), 0.0F, 1.0F
            );
            float v = RangesKt.coerceIn(
               var97.getY() + 0.16F * (float)Math.sin(drift * MASS_SPEEDS.get(index % MASS_SPEEDS.size()).floatValue() * 0.9F + index * 2.3F), 0.0F, 1.0F
            );
            long var202;
            if (ratio >= 1.0F) {
               long var152/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
               bits$iv$iv$iv = 0;
               long value$iv$ivx = var152/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */;
               int $i$f$unpackFloat1x = 0;
               int bits$iv$iv$ivx = (int)(value$iv$ivx >> 32);
               int $i$f$floatFromBitsx = 0;
               float var176 = u * Float.intBitsToFloat(bits$iv$iv$ivx);
               var200 = 0.5F + (v - 0.5F) * ratio;
               long var180/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivxx */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
               $i$f$floatFromBits = 0;
               long value$iv$ivxx = var180/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivxx */;
               bits$iv$iv$ivx = 0;
               $i$f$floatFromBitsx = (int)(value$iv$ivxx & 4294967295L);
               int $i$f$floatFromBitsxx = 0;
               float y$iv = var200 * Float.intBitsToFloat($i$f$floatFromBitsx);
               bits$iv$iv$iv = 0;
               float var137 = var176;
               float val2$iv$iv = y$iv;
               $i$f$unpackFloat1x = 0;
               long v1$iv$iv = Float.floatToRawIntBits(var137);
               long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
               var202 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);
            } else {
               var200 = 0.5F + (u - 0.5F) / ratio;
               long var153/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
               bits$iv$iv$iv = 0;
               long value$iv$ivx = var153/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */;
               int $i$f$unpackFloat1x = 0;
               int bits$iv$iv$ivx = (int)(value$iv$ivx >> 32);
               int $i$f$floatFromBitsx = 0;
               float var177 = var200 * Float.intBitsToFloat(bits$iv$iv$ivx);
               long var181/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivxx */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
               $i$f$floatFromBits = 0;
               long value$iv$ivxx = var181/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivxx */;
               bits$iv$iv$ivx = 0;
               $i$f$floatFromBitsx = (int)(value$iv$ivxx & 4294967295L);
               int $i$f$floatFromBitsxx = 0;
               float y$iv = v * Float.intBitsToFloat($i$f$floatFromBitsx);
               bits$iv$iv$iv = 0;
               float var139 = var177;
               float val2$iv$iv = y$iv;
               $i$f$unpackFloat1x = 0;
               long v1$iv$iv = Float.floatToRawIntBits(var139);
               long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
               var202 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);
            }

            long center = var202;
            float radius = Size.getMaxDimension_impl/* $VF was: getMaxDimension-impl */($this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */()) * 0.44F;
            Iterable var131 = MASS_FALLOFF;
            Companion var50 = Brush.Companion;
            DrawScope var51 = $this$Canvas;
            $i$f$floatFromBits = 0;
            Collection thisCollection$iv = var131;
            var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(var131, 10));
            int $i$f$mapTo = 0;

            for (Object item$iv$iv : thisCollection$iv) {
               Pair var52 = (Pair)item$iv$iv;
               Collection var53 = destination$iv$iv;
               int var54/* $VF was: $i$a$-map-MeshGradientKt$MeshGradientBackground$5$2$1$2$1 */ = 0;
               float at = ((Number)var52.component1()).floatValue();
               float keep = ((Number)var52.component2()).floatValue();
               var53.add(
                  TuplesKt.to(
                     at,
                     Color.box_impl/* $VF was: box-impl */(
                        Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
                           var97.getColor_0d7_KjU/* $VF was: getColor-0d7_KjU */(), 0.95F * keep, 0.0F, 0.0F, 0.0F, 14, null
                        )
                     )
                  )
               );
            }

            List var193 = (List)destination$iv$iv;
            Collection var132 = var193;
            $i$f$floatFromBits = 0;
            thisCollection$iv = var132;
            Pair[] var122 = thisCollection$iv.toArray(new Pair[0]);
            DrawScope.drawCircle_V9BoPsw$default/* $VF was: drawCircle-V9BoPsw$default */(
               var51,
               Companion.radialGradient_P_Vx_Ks$default/* $VF was: radialGradient-P_Vx-Ks$default */(
                  var50, Arrays.copyOf(var122, var122.length), center, radius, 0, 8, null
               ),
               radius,
               center,
               0.0F,
               null,
               null,
               0,
               120,
               null
            );
         }
      } else {
         float tilt = 0.1F * (float)Math.sin(drift * 0.5F);
         Iterable $this$forEachIndexed$iv = $animatedColors;
         Companion var58 = Brush.Companion;
         DrawScope var57 = $this$Canvas;
         int $i$f$map = 0;
         Iterable var73 = $this$forEachIndexed$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$forEachIndexed$iv, 10));
         int $i$f$mapTo = 0;

         for (Object item$iv$iv : var73) {
            long bits$iv$iv$iv = ((Color)item$iv$iv).unbox_impl/* $VF was: unbox-impl */();
            Collection var59 = destination$iv$iv;
            int var20/* $VF was: $i$a$-map-MeshGradientKt$MeshGradientBackground$5$2$1$3 */ = 0;
            var59.add(Color.box_impl/* $VF was: box-impl */(deepened_8_81llA/* $VF was: deepened-8_81llA */(bits$iv$iv$iv)));
         }

         List var194 = (List)destination$iv$iv;
         long var61/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
         int var74/* $VF was: $i$f$getWidth-impl */ = 0;
         long value$iv$iv = var61/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
         int $i$f$unpackFloat1 = 0;
         int bits$iv$iv$iv = (int)(value$iv$iv >> 32);
         int $i$f$floatFromBits = 0;
         float var62 = Float.intBitsToFloat(bits$iv$iv$iv) * (0.05F + tilt);
         float y$iv = 0.0F;
         int $i$f$Offset = 0;
         float var81 = var62;
         float val2$iv$iv = y$iv;
         $i$f$unpackFloat1 = 0;
         long v1$iv$iv = Float.floatToRawIntBits(var81);
         long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
         long var10003 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);
         long var63/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
         int var76/* $VF was: $i$f$getWidth-implx */ = 0;
         long value$iv$ivx = var63/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */;
         $i$f$unpackFloat1 = 0;
         bits$iv$iv$iv = (int)(value$iv$ivx >> 32);
         $i$f$floatFromBits = 0;
         float var64 = Float.intBitsToFloat(bits$iv$iv$iv);
         long var69/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivxx */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
         int var83/* $VF was: $i$f$getHeight-impl */ = 0;
         long value$iv$ivxx = var69/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivxx */;
         bits$iv$iv$iv = 0;
         $i$f$floatFromBits = (int)(value$iv$ivxx & 4294967295L);
         int $i$f$floatFromBitsx = 0;
         float y$ivx = Float.intBitsToFloat($i$f$floatFromBits) * (1.0F - tilt);
         int $i$f$Offsetx = 0;
         float var84 = var64;
         float val2$iv$ivx = y$ivx;
         $i$f$unpackFloat1 = 0;
         long v1$iv$ivx = Float.floatToRawIntBits(var84);
         v2$iv$iv = Float.floatToRawIntBits(val2$iv$ivx);
         DrawScope.drawRect_AsUm42w$default/* $VF was: drawRect-AsUm42w$default */(
            var57,
            Companion.linearGradient_mHitzGk$default/* $VF was: linearGradient-mHitzGk$default */(
               var58, var194, var10003, Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivx << 32 | v2$iv$iv & 4294967295L), 0, 8, null
            ),
            0L,
            0L,
            0.0F,
            null,
            null,
            0,
            126,
            null
         );
         $this$forEachIndexed$iv = LEGACY_ANCHORS;
         $i$f$map = 0;
         int index$iv = 0;

         for (Object item$iv : $this$forEachIndexed$iv) {
            $i$f$unpackFloat1 = index$iv++;
            if ($i$f$unpackFloat1 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            long var103 = ((Offset)item$iv).unbox_impl/* $VF was: unbox-impl */();
            int index = $i$f$unpackFloat1;
            int var114/* $VF was: $i$a$-forEachIndexed-MeshGradientKt$MeshGradientBackground$5$2$1$4 */ = 0;
            long color = ((Color)$animatedColors.get(index % $animatedColors.size())).unbox_impl/* $VF was: unbox-impl */();
            long var23/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = var103;
            int var25/* $VF was: $i$f$getX-impl */ = 0;
            long value$iv$ivxxx = var23/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
            int $i$f$unpackFloat1x = 0;
            int bits$iv$iv$ivx = (int)(value$iv$ivxxx >> 32);
            int $i$f$floatFromBitsxx = 0;
            float var197 = Float.intBitsToFloat(bits$iv$iv$ivx) + 0.14F * (float)Math.cos(drift * LEGACY_SPEEDS.get(index).floatValue() + index * 1.7F);
            var23/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
            var25/* $VF was: $i$f$getX-impl */ = 0;
            value$iv$ivxxx = var23/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$iv */;
            $i$f$unpackFloat1x = 0;
            bits$iv$iv$ivx = (int)(value$iv$ivxxx >> 32);
            $i$f$floatFromBitsxx = 0;
            float radius = var197 * Float.intBitsToFloat(bits$iv$iv$ivx);
            long var32/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivx */ = var103;
            int var34/* $VF was: $i$f$getY-impl */ = 0;
            long value$iv$ivxxxx = var32/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivx */;
            bits$iv$iv$ivx = 0;
            $i$f$floatFromBitsxx = (int)(value$iv$ivxxxx & 4294967295L);
            int $i$f$floatFromBitsxxx = 0;
            var197 = Float.intBitsToFloat($i$f$floatFromBitsxx) + 0.14F * (float)Math.sin(drift * LEGACY_SPEEDS.get(index).floatValue() * 0.9F + index * 2.3F);
            var32/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivx */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
            var34/* $VF was: $i$f$getY-impl */ = 0;
            value$iv$ivxxxx = var32/* $VF was: $v$c$androidx-compose-ui-geometry-Offset$-this$0$ivx */;
            bits$iv$iv$ivx = 0;
            $i$f$floatFromBitsxx = (int)(value$iv$ivxxxx & 4294967295L);
            $i$f$floatFromBitsxxx = 0;
            float y$ivxx = var197 * Float.intBitsToFloat($i$f$floatFromBitsxx);
            var25/* $VF was: $i$f$getX-impl */ = 0;
            float var159 = radius;
            float val2$iv$ivxx = y$ivxx;
            $i$f$unpackFloat1x = 0;
            long v1$iv$ivxx = Float.floatToRawIntBits(var159);
            long v2$iv$ivx = Float.floatToRawIntBits(val2$iv$ivxx);
            long center = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$ivxx << 32 | v2$iv$ivx & 4294967295L);
            radius = Size.getMaxDimension_impl/* $VF was: getMaxDimension-impl */($this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */()) * 0.46F;
            Companion var10001 = Brush.Companion;
            Pair[] var179 = new Pair[]{
               TuplesKt.to(
                  0.0F,
                  Color.box_impl/* $VF was: box-impl */(Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(color, 0.86F, 0.0F, 0.0F, 0.0F, 14, null))
               ),
               TuplesKt.to(
                  0.5F,
                  Color.box_impl/* $VF was: box-impl */(Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(color, 0.38F, 0.0F, 0.0F, 0.0F, 14, null))
               ),
               TuplesKt.to(
                  1.0F,
                  Color.box_impl/* $VF was: box-impl */(Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(color, 0.0F, 0.0F, 0.0F, 0.0F, 14, null))
               )
            };
            DrawScope.drawCircle_V9BoPsw$default/* $VF was: drawCircle-V9BoPsw$default */(
               $this$Canvas,
               Companion.radialGradient_P_Vx_Ks$default/* $VF was: radialGradient-P_Vx-Ks$default */(var10001, var179, center, radius, 0, 8, null),
               radius,
               center,
               0.0F,
               null,
               null,
               0,
               120,
               null
            );
         }
      }

      return Unit.INSTANCE;
   }

   private static final Unit MeshGradientBackground_0vH8DBg$lambda$20$2$0(DrawScope $this$Canvas) {
      Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
      Companion var10001 = Brush.Companion;
      Pair[] var1 = vignette(0.26F);
      Pair[] var10002 = Arrays.copyOf(var1, var1.length);
      long var11/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      int var3/* $VF was: $i$f$getWidth-impl */ = 0;
      long value$iv$iv = var11/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$iv */;
      int $i$f$unpackFloat1 = 0;
      int bits$iv$iv$iv = (int)(value$iv$iv >> 32);
      int $i$f$floatFromBits = 0;
      float var12 = Float.intBitsToFloat(bits$iv$iv$iv) / 2.0F;
      long var2/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      int var24/* $VF was: $i$f$getHeight-impl */ = 0;
      long value$iv$ivx = var2/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivx */;
      bits$iv$iv$iv = 0;
      $i$f$floatFromBits = (int)(value$iv$ivx & 4294967295L);
      int $i$f$floatFromBitsx = 0;
      float y$iv = Float.intBitsToFloat($i$f$floatFromBits) / 2.0F;
      var3/* $VF was: $i$f$getWidth-impl */ = 0;
      float var25 = var12;
      float val2$iv$iv = y$iv;
      $i$f$unpackFloat1 = 0;
      long v1$iv$iv = Float.floatToRawIntBits(var25);
      long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
      long var10003 = Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L);
      long var13/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivxx */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      var3/* $VF was: $i$f$getWidth-impl */ = 0;
      value$iv$iv = var13/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivxx */;
      $i$f$unpackFloat1 = 0;
      bits$iv$iv$iv = (int)(value$iv$iv >> 32);
      $i$f$floatFromBits = 0;
      float var10004 = Float.intBitsToFloat(bits$iv$iv$iv);
      long var14/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivxxx */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      var3/* $VF was: $i$f$getWidth-impl */ = 0;
      value$iv$iv = var14/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivxxx */;
      $i$f$unpackFloat1 = 0;
      bits$iv$iv$iv = (int)(value$iv$iv >> 32);
      $i$f$floatFromBits = 0;
      var10004 *= Float.intBitsToFloat(bits$iv$iv$iv);
      long var15/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivxxxx */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      var3/* $VF was: $i$f$getWidth-impl */ = 0;
      value$iv$iv = var15/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivxxxx */;
      $i$f$unpackFloat1 = 0;
      bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
      $i$f$floatFromBits = 0;
      float var10005 = Float.intBitsToFloat(bits$iv$iv$iv);
      long var16/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivxxxxx */ = $this$Canvas.getSize_NH_jbRc/* $VF was: getSize-NH-jbRc */();
      var3/* $VF was: $i$f$getWidth-impl */ = 0;
      value$iv$iv = var16/* $VF was: $v$c$androidx-compose-ui-geometry-Size$-this$0$ivxxxxx */;
      $i$f$unpackFloat1 = 0;
      bits$iv$iv$iv = (int)(value$iv$iv & 4294967295L);
      $i$f$floatFromBits = 0;
      DrawScope.drawRect_AsUm42w$default/* $VF was: drawRect-AsUm42w$default */(
         $this$Canvas,
         Companion.radialGradient_P_Vx_Ks$default/* $VF was: radialGradient-P_Vx-Ks$default */(
            var10001, var10002, var10003, (float)Math.sqrt((var10004 + var10005 * Float.intBitsToFloat(bits$iv$iv$iv)) / 4.0F), 0, 8, null
         ),
         0L,
         0L,
         0.0F,
         null,
         null,
         0,
         126,
         null
      );
      var10001 = Brush.Companion;
      Color[] var17 = new Color[]{
         Color.box_impl/* $VF was: box-impl */(
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.03F, 0.0F, 0.0F, 0.0F, 14, null
            )
         ),
         Color.box_impl/* $VF was: box-impl */(
            Color.copy_wmQWz5c$default/* $VF was: copy-wmQWz5c$default */(
               Color.Companion.getBlack_0d7_KjU/* $VF was: getBlack-0d7_KjU */(), 0.13F, 0.0F, 0.0F, 0.0F, 14, null
            )
         )
      };
      DrawScope.drawRect_AsUm42w$default/* $VF was: drawRect-AsUm42w$default */(
         $this$Canvas,
         Companion.verticalGradient_8A_3gB4$default/* $VF was: verticalGradient-8A-3gB4$default */(
            var10001, CollectionsKt.listOf(var17), 0.0F, 0.0F, 0, 14, null
         ),
         0L,
         0L,
         0.0F,
         null,
         null,
         0,
         126,
         null
      );
      return Unit.INSTANCE;
   }

   private static final boolean MeshGradientBackground_0vH8DBg$lambda$0(State<Boolean> $reduceAnimation$delegate) {
      State $this$getValue$iv = $reduceAnimation$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final MeshPalette MeshGradientBackground_0vH8DBg$lambda$2(MutableState<MeshPalette> $held$delegate) {
      State $this$getValue$iv = $held$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (MeshPalette)$this$getValue$iv.getValue();
   }

   private static final void MeshGradientBackground_0vH8DBg$lambda$3(MutableState<MeshPalette> $held$delegate, MeshPalette var1) {
      MutableState $this$setValue$iv = $held$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final boolean MeshGradientBackground_0vH8DBg$lambda$6(MutableState<Boolean> $landed$delegate) {
      State $this$getValue$iv = $landed$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void MeshGradientBackground_0vH8DBg$lambda$7(MutableState<Boolean> $landed$delegate, boolean var1) {
      MutableState $this$setValue$iv = $landed$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   private static final long MeshGradientBackground_0vH8DBg$lambda$12(State<Color> $baseColor$delegate) {
      State $this$getValue$iv = $baseColor$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return ((Color)$this$getValue$iv.getValue()).unbox_impl/* $VF was: unbox-impl */();
   }

   private static final Unit MeshGradientBackground_0vH8DBg$lambda$21(
      MeshPalette $palette,
      Modifier $modifier,
      Object $trackKey,
      int $driftMillis,
      boolean $continuous,
      boolean $sleeveStack,
      float $blurRadius,
      boolean $animated,
      int $$changed,
      int $$default,
      Composer $composer,
      int $force
   ) {
      MeshGradientBackground_0vH8DBg/* $VF was: MeshGradientBackground-0vH8DBg */(
         $palette,
         $modifier,
         $trackKey,
         $driftMillis,
         $continuous,
         $sleeveStack,
         $blurRadius,
         $animated,
         $composer,
         RecomposeScopeImplKt.updateChangedFlags($$changed | 1),
         $$default
      );
      return Unit.INSTANCE;
   }

   private static final MeshPalette rememberArtworkColors$lambda$1(MutableState<MeshPalette> $palette$delegate) {
      State $this$getValue$iv = $palette$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (MeshPalette)$this$getValue$iv.getValue();
   }

   private static final void rememberArtworkColors$lambda$2(MutableState<MeshPalette> $palette$delegate, MeshPalette var1) {
      MutableState $this$setValue$iv = $palette$delegate;
      Object thisObj$iv = null;
      Object property$iv = null;
      Object value$iv = var1/* $VF was: <set-?> */;
      int $i$f$setValue = 0;
      $this$setValue$iv.setValue(value$iv);
   }

   static {
      Color[] var0 = new Color[]{
         Color.box_impl/* $VF was: box-impl */(ColorKt.Color(4281998449L)),
         Color.box_impl/* $VF was: box-impl */(ColorKt.Color(4292308343L)),
         Color.box_impl/* $VF was: box-impl */(ColorKt.Color(4281030774L)),
         Color.box_impl/* $VF was: box-impl */(ColorKt.Color(4294946683L))
      };
      FallbackColors = CollectionsKt.listOf(var0);
      SleeveLayer[] var11 = new SleeveLayer[]{
         new SleeveLayer(1.25F, 0.5F, 0.5F, 1.0F, 0.11F, 0.0F, 0.0F, 0.0F),
         new SleeveLayer(0.8F, 0.5F, 0.45F, 0.8F, -0.145F, 0.0F, 0.0F, 0.0F),
         new SleeveLayer(0.5F, 0.5F, 0.5F, 0.68F, 0.22F, 0.19F, 0.31F, 2.1F),
         new SleeveLayer(0.25F, 0.5F, 0.5F, 0.55F, -0.16F, 0.31F, -0.47F, 4.4F)
      };
      SLEEVE_LAYERS = CollectionsKt.listOf(var11);
      Pair[] var12 = new Pair[]{
         TuplesKt.to(0.0F, 1.0F),
         TuplesKt.to(0.3F, 0.85F),
         TuplesKt.to(0.55F, 0.6F),
         TuplesKt.to(0.75F, 0.32F),
         TuplesKt.to(0.9F, 0.08F),
         TuplesKt.to(1.0F, 0.0F)
      };
      MASS_FALLOFF = CollectionsKt.listOf(var12);
      Float[] var13 = new Float[]{1.0F, -0.72F, 0.86F, -1.1F, 0.55F, -0.93F, 0.7F};
      MASS_SPEEDS = CollectionsKt.listOf(var13);
      Offset[] var14 = new Offset[6];
      float x$iv = 0.18F;
      float y$iv = 0.22F;
      int $i$f$Offset = 0;
      float val1$iv$iv = x$iv;
      float val2$iv$iv = y$iv;
      int $i$f$packFloats = 0;
      long v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv);
      long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
      var14[0] = Offset.box_impl/* $VF was: box-impl */(Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L));
      x$iv = 0.82F;
      y$iv = 0.16F;
      $i$f$Offset = 0;
      val1$iv$iv = x$iv;
      val2$iv$iv = y$iv;
      $i$f$packFloats = 0;
      v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
      var14[1] = Offset.box_impl/* $VF was: box-impl */(Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L));
      x$iv = 0.5F;
      y$iv = 0.5F;
      $i$f$Offset = 0;
      val1$iv$iv = x$iv;
      val2$iv$iv = y$iv;
      $i$f$packFloats = 0;
      v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
      var14[2] = Offset.box_impl/* $VF was: box-impl */(Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L));
      x$iv = 0.86F;
      y$iv = 0.78F;
      $i$f$Offset = 0;
      val1$iv$iv = x$iv;
      val2$iv$iv = y$iv;
      $i$f$packFloats = 0;
      v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
      var14[3] = Offset.box_impl/* $VF was: box-impl */(Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L));
      x$iv = 0.16F;
      y$iv = 0.8F;
      $i$f$Offset = 0;
      val1$iv$iv = x$iv;
      val2$iv$iv = y$iv;
      $i$f$packFloats = 0;
      v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
      var14[4] = Offset.box_impl/* $VF was: box-impl */(Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L));
      x$iv = 0.52F;
      y$iv = 0.04F;
      $i$f$Offset = 0;
      val1$iv$iv = x$iv;
      val2$iv$iv = y$iv;
      $i$f$packFloats = 0;
      v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv);
      v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
      var14[5] = Offset.box_impl/* $VF was: box-impl */(Offset.constructor_impl/* $VF was: constructor-impl */(v1$iv$iv << 32 | v2$iv$iv & 4294967295L));
      LEGACY_ANCHORS = CollectionsKt.listOf(var14);
      Float[] var15 = new Float[]{1.0F, -0.7F, 0.85F, -1.15F, 0.6F, -0.9F};
      LEGACY_SPEEDS = CollectionsKt.listOf(var15);
      Float[] var16 = new Float[]{1.0F, 0.58F, 1.3F, 0.82F};
      SlotLightness = CollectionsKt.listOf(var16);
   }
}
