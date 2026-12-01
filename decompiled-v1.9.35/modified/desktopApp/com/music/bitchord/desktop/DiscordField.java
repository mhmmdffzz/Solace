package com.music.bitchord.desktop;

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
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015",
   d2 = {
         "Lcom/music/bitchord/desktop/DiscordField;",
         "",
         "title",
         "",
         "message",
         "placeholder",
         "initial",
         "Lkotlin/Function0;",
         "onSave",
         "Lkotlin/Function1;",
         "",
         "<init>",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V",
         "getTitle",
         "()Ljava/lang/String;",
         "getMessage",
         "getPlaceholder",
         "getInitial",
         "()Lkotlin/jvm/functions/Function0;",
         "getOnSave",
         "()Lkotlin/jvm/functions/Function1;",
         "desktopApp"
   }
)
final class DiscordField {
   @NotNull
   private final String title;
   @NotNull
   private final String message;
   @NotNull
   private final String placeholder;
   @NotNull
   private final Function0<String> initial;
   @NotNull
   private final Function1<String, Unit> onSave;

   public DiscordField(
      @NotNull String title,
      @NotNull String message,
      @NotNull String placeholder,
      @NotNull Function0<String> initial,
      @NotNull Function1<? super String, Unit> onSave
   ) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(message, "message");
      Intrinsics.checkNotNullParameter(placeholder, "placeholder");
      Intrinsics.checkNotNullParameter(initial, "initial");
      Intrinsics.checkNotNullParameter(onSave, "onSave");
      super();
      this.title = title;
      this.message = message;
      this.placeholder = placeholder;
      this.initial = initial;
      this.onSave = onSave;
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
   public final String getPlaceholder() {
      return this.placeholder;
   }

   @NotNull
   public final Function0<String> getInitial() {
      return this.initial;
   }

   @NotNull
   public final Function1<String, Unit> getOnSave() {
      return this.onSave;
   }
}
