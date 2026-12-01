package com.music.bitchord.desktop;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\r\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000bJ\u0006\u0010\f\u001a\u00020\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012",
   d2 = {
         "Lcom/music/bitchord/desktop/ProtoReader;",
         "",
         "bytes",
         "",
         "<init>",
         "([B)V",
         "at",
         "",
         "hasMore",
         "",
         "readTag",
         "()Ljava/lang/Integer;",
         "readBytes",
         "skip",
         "",
         "tag",
         "readVarint",
         "",
         "desktopApp"
   }
)
final class ProtoReader {
   @NotNull
   private final byte[] bytes;
   private int at;

   public ProtoReader(@NotNull byte[] bytes) {
      Intrinsics.checkNotNullParameter(bytes, "bytes");
      super();
      this.bytes = bytes;
   }

   public final boolean hasMore() {
      return this.at < this.bytes.length;
   }

   @Nullable
   public final Integer readTag() {
      return this.hasMore() ? (int)this.readVarint() : null;
   }

   @NotNull
   public final byte[] readBytes() {
      int length = (int)this.readVarint();
      int end = RangesKt.coerceAtMost(this.at + length, this.bytes.length);
      byte[] slice = ArraysKt.copyOfRange((byte[])this.bytes, this.at, end);
      this.at = end;
      return slice;
   }

   public final void skip(int tag) {
      switch (tag & 7) {
         case 0:
            this.readVarint();
            break;
         case 1:
            this.at += 8;
            break;
         case 2:
            this.readBytes();
            break;
         case 3:
         case 4:
         default:
            this.at = this.bytes.length;
            break;
         case 5:
            this.at += 4;
      }
   }

   private final long readVarint() {
      long result = 0L;

      for (int shift = 0; this.at < this.bytes.length && shift < 64; shift += 7) {
         byte[] var10000 = this.bytes;
         int var5 = this.at++;
         int byte = var10000[var5];
         result |= (long)(byte & 127) << shift;
         if ((byte & 128) == 0) {
            break;
         }
      }

      return result;
   }
}
