package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.ui.LyricsProviderState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopLyricsProviderRow;",
         "",
         "label",
         "",
         "state",
         "Lcom/music/bitchord/ui/LyricsProviderState;",
         "current",
         "",
         "<init>",
         "(Ljava/lang/String;Lcom/music/bitchord/ui/LyricsProviderState;Z)V",
         "getLabel",
         "()Ljava/lang/String;",
         "getState",
         "()Lcom/music/bitchord/ui/LyricsProviderState;",
         "getCurrent",
         "()Z",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 1)
public final class DesktopLyricsProviderRow {
   @NotNull
   private final String label;
   @NotNull
   private final LyricsProviderState state;
   private final boolean current;
   public static final int $stable;

   public DesktopLyricsProviderRow(@NotNull String label, @NotNull LyricsProviderState state, boolean current) {
      Intrinsics.checkNotNullParameter(label, "label");
      Intrinsics.checkNotNullParameter(state, "state");
      super();
      this.label = label;
      this.state = state;
      this.current = current;
   }

   @NotNull
   public final String getLabel() {
      return this.label;
   }

   @NotNull
   public final LyricsProviderState getState() {
      return this.state;
   }

   public final boolean getCurrent() {
      return this.current;
   }

   @NotNull
   public final String component1() {
      return this.label;
   }

   @NotNull
   public final LyricsProviderState component2() {
      return this.state;
   }

   public final boolean component3() {
      return this.current;
   }

   @NotNull
   public final DesktopLyricsProviderRow copy(@NotNull String label, @NotNull LyricsProviderState state, boolean current) {
      Intrinsics.checkNotNullParameter(label, "label");
      Intrinsics.checkNotNullParameter(state, "state");
      return new DesktopLyricsProviderRow(label, state, current);
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopLyricsProviderRow(label=" + this.label + ", state=" + this.state + ", current=" + this.current + ")";
   }

   @Override
   public int hashCode() {
      int result = this.label.hashCode();
      result = result * 31 + this.state.hashCode();
      return result * 31 + Boolean.hashCode(this.current);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopLyricsProviderRow var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.label, var2.label)) {
         return false;
      } else {
         return this.state != var2.state ? false : this.current == var2.current;
      }
   }
}
