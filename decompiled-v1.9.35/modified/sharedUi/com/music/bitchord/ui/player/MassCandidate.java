package com.music.bitchord.ui.player;

import kotlin.Metadata;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u00020\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0015",
   d2 = {
         "Lcom/music/bitchord/ui/player/MassCandidate;",
         "",
         "col",
         "",
         "row",
         "hue",
         "",
         "color",
         "Landroidx/compose/ui/graphics/Color;",
         "score",
         "<init>",
         "(IIFJFLkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "getCol",
         "()I",
         "getRow",
         "getHue",
         "()F",
         "getColor-0d7_KjU",
         "()J",
         "J",
         "getScore",
         "sharedUi"
   }
)
final class MassCandidate {
   private final int col;
   private final int row;
   private final float hue;
   private final long color;
   private final float score;

   private MassCandidate(int col, int row, float hue, long color, float score) {
      this.col = col;
      this.row = row;
      this.hue = hue;
      this.color = color;
      this.score = score;
   }

   public final int getCol() {
      return this.col;
   }

   public final int getRow() {
      return this.row;
   }

   public final float getHue() {
      return this.hue;
   }

   public final long getColor_0d7_KjU/* $VF was: getColor-0d7_KjU */() {
      return this.color;
   }

   public final float getScore() {
      return this.score;
   }
}
