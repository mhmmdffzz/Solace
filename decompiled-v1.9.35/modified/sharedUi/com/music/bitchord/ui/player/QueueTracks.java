package com.music.bitchord.ui.player;

import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0086\u0002R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0016",
   d2 = {
         "Lcom/music/bitchord/ui/player/QueueTracks;",
         "",
         "nowPlaying",
         "Lcom/music/bitchord/ui/player/QueueTrack;",
         "played",
         "",
         "user",
         "context",
         "autoplay",
         "<init>",
         "(Lcom/music/bitchord/ui/player/QueueTrack;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V",
         "getNowPlaying",
         "()Lcom/music/bitchord/ui/player/QueueTrack;",
         "getPlayed",
         "()Ljava/util/List;",
         "getUser",
         "getContext",
         "getAutoplay",
         "get",
         "section",
         "Lcom/music/bitchord/ui/player/QueueSection;",
         "Companion",
         "sharedUi"
   }
)
final class QueueTracks {
   @NotNull
   public static final QueueTracks.Companion Companion = new QueueTracks.Companion(null);
   @Nullable
   private final QueueTrack nowPlaying;
   @NotNull
   private final List<QueueTrack> played;
   @NotNull
   private final List<QueueTrack> user;
   @NotNull
   private final List<QueueTrack> context;
   @NotNull
   private final List<QueueTrack> autoplay;
   @NotNull
   private static final QueueTracks EMPTY = new QueueTracks(
      null, CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList()
   );

   public QueueTracks(
      @Nullable QueueTrack nowPlaying,
      @NotNull List<QueueTrack> played,
      @NotNull List<QueueTrack> user,
      @NotNull List<QueueTrack> context,
      @NotNull List<QueueTrack> autoplay
   ) {
      Intrinsics.checkNotNullParameter(played, "played");
      Intrinsics.checkNotNullParameter(user, "user");
      Intrinsics.checkNotNullParameter(context, "context");
      Intrinsics.checkNotNullParameter(autoplay, "autoplay");
      super();
      this.nowPlaying = nowPlaying;
      this.played = played;
      this.user = user;
      this.context = context;
      this.autoplay = autoplay;
   }

   @Nullable
   public final QueueTrack getNowPlaying() {
      return this.nowPlaying;
   }

   @NotNull
   public final List<QueueTrack> getPlayed() {
      return this.played;
   }

   @NotNull
   public final List<QueueTrack> getUser() {
      return this.user;
   }

   @NotNull
   public final List<QueueTrack> getContext() {
      return this.context;
   }

   @NotNull
   public final List<QueueTrack> getAutoplay() {
      return this.autoplay;
   }

   @NotNull
   public final List<QueueTrack> get(@NotNull QueueSection section) {
      Intrinsics.checkNotNullParameter(section, "section");

      return switch (section) {
         case USER -> this.user;
         case CONTEXT -> this.context;
         case AUTOPLAY -> this.autoplay;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   @Metadata(
      mv = {2, 3, 0},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b",
      d2 = {
            "Lcom/music/bitchord/ui/player/QueueTracks$Companion;",
            "",
            "<init>",
            "()V",
            "EMPTY",
            "Lcom/music/bitchord/ui/player/QueueTracks;",
            "getEMPTY",
            "()Lcom/music/bitchord/ui/player/QueueTracks;",
            "sharedUi"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final QueueTracks getEMPTY() {
         return QueueTracks.EMPTY;
      }
   }
}
