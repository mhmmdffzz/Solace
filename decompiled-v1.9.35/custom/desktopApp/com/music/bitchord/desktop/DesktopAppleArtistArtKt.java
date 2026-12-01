package com.music.bitchord.desktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¨\u0006\u0003",
   d2 = {"canonicalAppleArtistName", "", "name", "desktopApp"}
)
public final class DesktopAppleArtistArtKt {
   @NotNull
   public static final String canonicalAppleArtistName(@NotNull String name) {
      Intrinsics.checkNotNullParameter(name, "name");
      CharSequence var1 = name;
      Regex var2 = new Regex("\\s*(?:-\\s*Topic|VEVO|\\s+-\\s+Official(?:\\s+Channel)?)$", RegexOption.IGNORE_CASE);
      String var3 = "";
      return StringsKt.trim(var2.replace(var1, var3)).toString();
   }
}
