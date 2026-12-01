package com.music.bitchord.desktop;

import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 2,
   xi = 48,
   d1 = "\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a\u0014\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0002\"\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\f",
   d2 = {
         "writeLengthDelimited",
         "",
         "Ljava/io/ByteArrayOutputStream;",
         "field",
         "",
         "payload",
         "",
         "writeVarint",
         "value",
         "",
         "TOTP_RETIRED",
         "",
         "desktopApp"
   }
)
public final class DesktopSpotifyCanvasKt {
   @NotNull
   private static final String TOTP_RETIRED = "totpVerExpired";

   private static final void writeLengthDelimited(ByteArrayOutputStream $this$writeLengthDelimited, int field, byte[] payload) {
      writeVarint($this$writeLengthDelimited, field << 3 | 2);
      writeVarint($this$writeLengthDelimited, payload.length);
      $this$writeLengthDelimited.write(payload);
   }

   private static final void writeVarint(ByteArrayOutputStream $this$writeVarint, long value) {
      long remaining;
      for (remaining = value; (remaining & -128L) != 0L; remaining >>>= 7) {
         $this$writeVarint.write((int)(remaining & 127L | 128L));
      }

      $this$writeVarint.write((int)remaining);
   }
}
