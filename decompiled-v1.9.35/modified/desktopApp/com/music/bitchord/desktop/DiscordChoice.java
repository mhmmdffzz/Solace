package com.music.bitchord.desktop;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018",
   d2 = {
         "Lcom/music/bitchord/desktop/DiscordChoice;",
         "",
         "title",
         "",
         "message",
         "options",
         "",
         "Lcom/music/bitchord/desktop/DesktopDiscordSettings$Choice;",
         "selected",
         "Lkotlin/Function0;",
         "onSelect",
         "Lkotlin/Function1;",
         "",
         "<init>",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V",
         "getTitle",
         "()Ljava/lang/String;",
         "getMessage",
         "getOptions",
         "()Ljava/util/List;",
         "getSelected",
         "()Lkotlin/jvm/functions/Function0;",
         "getOnSelect",
         "()Lkotlin/jvm/functions/Function1;",
         "desktopApp"
   }
)
final class DiscordChoice {
   @NotNull
   private final String title;
   @NotNull
   private final String message;
   @NotNull
   private final List<DesktopDiscordSettings.Choice> options;
   @NotNull
   private final Function0<String> selected;
   @NotNull
   private final Function1<String, Unit> onSelect;

   public DiscordChoice(
      @NotNull String title,
      @NotNull String message,
      @NotNull List<DesktopDiscordSettings.Choice> options,
      @NotNull Function0<String> selected,
      @NotNull Function1<? super String, Unit> onSelect
   ) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(message, "message");
      Intrinsics.checkNotNullParameter(options, "options");
      Intrinsics.checkNotNullParameter(selected, "selected");
      Intrinsics.checkNotNullParameter(onSelect, "onSelect");
      super();
      this.title = title;
      this.message = message;
      this.options = options;
      this.selected = selected;
      this.onSelect = onSelect;
   }

   @NotNull
   public final String getTitle() {
      return this.title;
   }

   @NotNull
   public final String getMessage() {
      return this.message;
   }

   @NotNull
   public final List<DesktopDiscordSettings.Choice> getOptions() {
      return this.options;
   }

   @NotNull
   public final Function0<String> getSelected() {
      return this.selected;
   }

   @NotNull
   public final Function1<String, Unit> getOnSelect() {
      return this.onSelect;
   }
}
