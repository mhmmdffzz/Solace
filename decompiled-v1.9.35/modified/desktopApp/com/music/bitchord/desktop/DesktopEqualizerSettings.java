package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.playback.EqCurve;
import com.music.bitchord.playback.EqualizerCurveKt;
import com.music.bitchord.playback.EqualizerPreset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\bJ\u000e\u00100\u001a\u00020.2\u0006\u0010/\u001a\u00020\nJ\u0016\u00101\u001a\u00020.2\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\fJ\u000e\u00104\u001a\u00020.2\u0006\u0010/\u001a\u00020\bJ\u000e\u00105\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0010J\u0014\u00106\u001a\u00020.2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012J\u000e\u00108\u001a\u00020.2\u0006\u0010'\u001a\u00020\u0014J\u000e\u00109\u001a\u00020.2\u0006\u0010/\u001a\u00020\bJ\u000e\u0010:\u001a\u00020.2\u0006\u0010/\u001a\u00020\bJ\u0006\u0010;\u001a\u00020<J\u0006\u0010=\u001a\u00020<J\u000e\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012H\u0002J\u0010\u0010?\u001a\u00020\f2\u0006\u0010/\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00120\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u0018¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\u0018¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u001d\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00120\u0018¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140\u0018¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001aR\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0\u0018¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001aR\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0\u0018¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001aR\u000e\u0010@\u001a\u00020AX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020AX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020AX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020AX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020AX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020AX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020AX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020AX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020AX\u0082T¢\u0006\u0002\n\u0000¨\u0006J",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopEqualizerSettings;",
         "",
         "<init>",
         "()V",
         "persistence",
         "Lcom/music/bitchord/desktop/DesktopPersistence;",
         "_enabled",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "_mode",
         "Lcom/music/bitchord/desktop/DesktopEqualizerMode;",
         "_toneX",
         "",
         "_toneY",
         "_focused",
         "_balance",
         "",
         "_bands",
         "",
         "_preset",
         "Lcom/music/bitchord/playback/EqualizerPreset;",
         "_peakLimiter",
         "_vocalRemoval",
         "enabled",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getEnabled",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "mode",
         "getMode",
         "toneX",
         "getToneX",
         "toneY",
         "getToneY",
         "focused",
         "getFocused",
         "balance",
         "getBalance",
         "bands",
         "getBands",
         "preset",
         "getPreset",
         "peakLimiter",
         "getPeakLimiter",
         "vocalRemoval",
         "getVocalRemoval",
         "setEnabled",
         "",
         "value",
         "setMode",
         "setTone",
         "x",
         "y",
         "setFocused",
         "setBalance",
         "setBands",
         "values",
         "setPreset",
         "setPeakLimiter",
         "setVocalRemoval",
         "curve",
         "Lcom/music/bitchord/playback/EqCurve;",
         "audioCurve",
         "readBands",
         "clampStep",
         "KEY_ENABLED",
         "",
         "KEY_MODE",
         "KEY_TONE_X",
         "KEY_TONE_Y",
         "KEY_FOCUSED",
         "KEY_BALANCE",
         "KEY_BANDS",
         "KEY_PEAK_LIMITER",
         "KEY_VOCAL_REMOVAL",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopEqualizerSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopEqualizerSettings.kt\ncom/music/bitchord/desktop/DesktopEqualizerSettings\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,165:1\n1#2:166\n1#2:178\n1795#3,10:167\n2068#3:177\n2069#3:179\n1805#3:180\n*S KotlinDebug\n*F\n+ 1 DesktopEqualizerSettings.kt\ncom/music/bitchord/desktop/DesktopEqualizerSettings\n*L\n145#1:178\n145#1:167,10\n145#1:177\n145#1:179\n145#1:180\n*E\n"
)
public final class DesktopEqualizerSettings {
   @NotNull
   public static final DesktopEqualizerSettings INSTANCE = new DesktopEqualizerSettings();
   @NotNull
   private static final DesktopPersistence persistence = new DesktopPersistence();
   @NotNull
   private static final MutableStateFlow<Boolean> _enabled = StateFlowKt.MutableStateFlow(persistence.boolean("equalizer_enabled", false));
   @NotNull
   private static final MutableStateFlow<DesktopEqualizerMode> _mode;
   @NotNull
   private static final MutableStateFlow<Integer> _toneX;
   @NotNull
   private static final MutableStateFlow<Integer> _toneY;
   @NotNull
   private static final MutableStateFlow<Boolean> _focused;
   @NotNull
   private static final MutableStateFlow<Float> _balance;
   @NotNull
   private static final MutableStateFlow<List<Float>> _bands;
   @NotNull
   private static final MutableStateFlow<EqualizerPreset> _preset;
   @NotNull
   private static final MutableStateFlow<Boolean> _peakLimiter;
   @NotNull
   private static final MutableStateFlow<Boolean> _vocalRemoval;
   @NotNull
   private static final StateFlow<Boolean> enabled;
   @NotNull
   private static final StateFlow<DesktopEqualizerMode> mode;
   @NotNull
   private static final StateFlow<Integer> toneX;
   @NotNull
   private static final StateFlow<Integer> toneY;
   @NotNull
   private static final StateFlow<Boolean> focused;
   @NotNull
   private static final StateFlow<Float> balance;
   @NotNull
   private static final StateFlow<List<Float>> bands;
   @NotNull
   private static final StateFlow<EqualizerPreset> preset;
   @NotNull
   private static final StateFlow<Boolean> peakLimiter;
   @NotNull
   private static final StateFlow<Boolean> vocalRemoval;
   @NotNull
   private static final String KEY_ENABLED = "equalizer_enabled";
   @NotNull
   private static final String KEY_MODE = "equalizer_mode";
   @NotNull
   private static final String KEY_TONE_X = "equalizer_tone_x";
   @NotNull
   private static final String KEY_TONE_Y = "equalizer_tone_y";
   @NotNull
   private static final String KEY_FOCUSED = "equalizer_focused";
   @NotNull
   private static final String KEY_BALANCE = "equalizer_balance";
   @NotNull
   private static final String KEY_BANDS = "equalizer_bands";
   @NotNull
   private static final String KEY_PEAK_LIMITER = "equalizer_peak_limiter";
   @NotNull
   private static final String KEY_VOCAL_REMOVAL = "equalizer_vocal_removal";
   public static final int $stable;

   private DesktopEqualizerSettings() {
   }

   @NotNull
   public final StateFlow<Boolean> getEnabled() {
      return enabled;
   }

   @NotNull
   public final StateFlow<DesktopEqualizerMode> getMode() {
      return mode;
   }

   @NotNull
   public final StateFlow<Integer> getToneX() {
      return toneX;
   }

   @NotNull
   public final StateFlow<Integer> getToneY() {
      return toneY;
   }

   @NotNull
   public final StateFlow<Boolean> getFocused() {
      return focused;
   }

   @NotNull
   public final StateFlow<Float> getBalance() {
      return balance;
   }

   @NotNull
   public final StateFlow<List<Float>> getBands() {
      return bands;
   }

   @NotNull
   public final StateFlow<EqualizerPreset> getPreset() {
      return preset;
   }

   @NotNull
   public final StateFlow<Boolean> getPeakLimiter() {
      return peakLimiter;
   }

   @NotNull
   public final StateFlow<Boolean> getVocalRemoval() {
      return vocalRemoval;
   }

   public final void setEnabled(boolean value) {
      _enabled.setValue(value);
      persistence.saveBoolean("equalizer_enabled", value);
   }

   public final void setMode(@NotNull DesktopEqualizerMode value) {
      Intrinsics.checkNotNullParameter(value, "value");
      _mode.setValue(value);
      persistence.saveString("equalizer_mode", value.name());
   }

   public final void setTone(int x, int y) {
      _toneX.setValue(this.clampStep(x));
      _toneY.setValue(this.clampStep(y));
      persistence.saveString("equalizer_tone_x", String.valueOf(_toneX.getValue().intValue()));
      persistence.saveString("equalizer_tone_y", String.valueOf(_toneY.getValue().intValue()));
   }

   public final void setFocused(boolean value) {
      _focused.setValue(value);
      persistence.saveBoolean("equalizer_focused", value);
   }

   public final void setBalance(float value) {
      _balance.setValue(RangesKt.coerceIn(value, -1.0F, 1.0F));
      persistence.saveString("equalizer_balance", String.valueOf(_balance.getValue().floatValue()));
   }

   public final void setBands(@NotNull List<Float> values) {
      Intrinsics.checkNotNullParameter(values, "values");
      byte var3 = 7;
      ArrayList var4 = new ArrayList(var3);

      for (int var5 = 0; var5 < var3; var5++) {
         int var6 = var5;
         int it = var6;
         ArrayList var12 = var4;
         int var8/* $VF was: $i$a$-List-DesktopEqualizerSettings$setBands$clamped$1 */ = 0;
         List var9 = values;
         Object var10000;
         if (0 <= it ? it < var9.size() : false) {
            var10000 = var9.get(it);
         } else {
            int var11/* $VF was: $i$a$-getOrElse-DesktopEqualizerSettings$setBands$clamped$1$1 */ = 0;
            var10000 = 0.0F;
         }

         var12.add(RangesKt.coerceIn(((Number)var10000).floatValue(), -12.0F, 12.0F));
      }

      List clamped = var4;
      _bands.setValue(clamped);
      _preset.setValue(EqualizerPreset.Companion.matching(clamped));
      persistence.saveString("equalizer_bands", CollectionsKt.joinToString$default(clamped, ",", null, null, 0, null, null, 62, null));
   }

   public final void setPreset(@NotNull EqualizerPreset preset) {
      Intrinsics.checkNotNullParameter(preset, "preset");
      if (preset != EqualizerPreset.CUSTOM) {
         this.setBands(preset.getBands());
      }
   }

   public final void setPeakLimiter(boolean value) {
      _peakLimiter.setValue(value);
      persistence.saveBoolean("equalizer_peak_limiter", value);
   }

   public final void setVocalRemoval(boolean value) {
      _vocalRemoval.setValue(value);
      persistence.saveBoolean("equalizer_vocal_removal", value);
   }

   @NotNull
   public final EqCurve curve() {
      return switch ((DesktopEqualizerMode)_mode.getValue()) {
         case DYNAMIC -> EqualizerCurveKt.toneCurve(_toneX.getValue().intValue(), _toneY.getValue().intValue(), _focused.getValue());
         case MANUAL -> EqualizerCurveKt.manualCurve(_bands.getValue());
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   @NotNull
   public final EqCurve audioCurve() {
      EqCurve curve = this.curve();
      return _peakLimiter.getValue() ? new EqCurve(curve.getGainsDb(), curve.getQs(), 0.0F) : curve;
   }

   private final List<Float> readBands() {
      CharSequence var10000 = persistence.string("equalizer_bands", "");
      String[] $this$mapNotNull$iv = new String[]{","};
      Iterable var18 = StringsKt.split$default(var10000, $this$mapNotNull$iv, false, 0, 6, null);
      int $i$f$mapNotNull = 0;
      Iterable $this$mapNotNullTo$iv$iv = var18;
      var destination$iv$iv = new ArrayList();
      int $i$f$mapNotNullTo = 0;
      Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
      int $i$f$forEach = 0;

      for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
         Object element$iv$iv = element$iv$iv$iv;
         int var12/* $VF was: $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv */ = 0;
         String it = (String)element$iv$iv;
         int var14/* $VF was: $i$a$-mapNotNull-DesktopEqualizerSettings$readBands$stored$1 */ = 0;
         Float var27 = StringsKt.toFloatOrNull(StringsKt.trim(it).toString());
         if (var27 != null) {
            Object it$iv$iv = var27;
            int var16/* $VF was: $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv */ = 0;
            destination$iv$iv.add(it$iv$iv);
         }
      }

      List stored = (List)destination$iv$iv;
      byte var19 = 7;
      ArrayList var20 = new ArrayList(var19);

      for (int var21 = 0; var21 < var19; var21++) {
         int var22 = var21;
         $i$f$mapNotNullTo = var22;
         ArrayList var17 = var20;
         int var24/* $VF was: $i$a$-List-DesktopEqualizerSettings$readBands$1 */ = 0;
         List var25 = stored;
         Object var28;
         if (0 <= $i$f$mapNotNullTo ? $i$f$mapNotNullTo < var25.size() : false) {
            var28 = var25.get($i$f$mapNotNullTo);
         } else {
            int var26/* $VF was: $i$a$-getOrElse-DesktopEqualizerSettings$readBands$1$1 */ = 0;
            var28 = 0.0F;
         }

         var17.add(RangesKt.coerceIn(((Number)var28).floatValue(), -12.0F, 12.0F));
      }

      return var20;
   }

   private final int clampStep(int value) {
      return RangesKt.coerceIn(value, -5, 5);
   }

   static {
      DesktopEqualizerSettings $this$_mode_u24lambda_u240 = INSTANCE;

      Object $this$_mode_u24lambda_u240x;
      try {
         int var2/* $VF was: $i$a$-runCatching-DesktopEqualizerSettings$_mode$1 */ = 0;
         $this$_mode_u24lambda_u240x = Result.constructor_impl/* $VF was: constructor-impl */(
            DesktopEqualizerMode.valueOf(persistence.string("equalizer_mode", ""))
         );
      } catch (Throwable var3) {
         $this$_mode_u24lambda_u240x = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var3));
      }

      Object var4 = $this$_mode_u24lambda_u240x;
      $this$_mode_u24lambda_u240x = DesktopEqualizerMode.DYNAMIC;
      _mode = StateFlowKt.MutableStateFlow(
         (DesktopEqualizerMode)(Result.isFailure_impl/* $VF was: isFailure-impl */(var4) ? $this$_mode_u24lambda_u240x : var4)
      );
      DesktopEqualizerSettings var10000 = INSTANCE;
      Integer var10001 = StringsKt.toIntOrNull(persistence.string("equalizer_tone_x", "0"));
      _toneX = StateFlowKt.MutableStateFlow(var10000.clampStep(var10001 != null ? var10001 : 0));
      var10000 = INSTANCE;
      var10001 = StringsKt.toIntOrNull(persistence.string("equalizer_tone_y", "0"));
      _toneY = StateFlowKt.MutableStateFlow(var10000.clampStep(var10001 != null ? var10001 : 0));
      _focused = StateFlowKt.MutableStateFlow(persistence.boolean("equalizer_focused", false));
      Float var7 = StringsKt.toFloatOrNull(persistence.string("equalizer_balance", "0"));
      _balance = StateFlowKt.MutableStateFlow(RangesKt.coerceIn(var7 != null ? var7 : 0.0F, -1.0F, 1.0F));
      _bands = StateFlowKt.MutableStateFlow(INSTANCE.readBands());
      _preset = StateFlowKt.MutableStateFlow(EqualizerPreset.Companion.matching(_bands.getValue()));
      _peakLimiter = StateFlowKt.MutableStateFlow(persistence.boolean("equalizer_peak_limiter", false));
      _vocalRemoval = StateFlowKt.MutableStateFlow(persistence.boolean("equalizer_vocal_removal", false));
      enabled = _enabled;
      mode = _mode;
      toneX = _toneX;
      toneY = _toneY;
      focused = _focused;
      balance = _balance;
      bands = _bands;
      preset = _preset;
      peakLimiter = _peakLimiter;
      vocalRemoval = _vocalRemoval;
      $stable = 8;
   }
}
