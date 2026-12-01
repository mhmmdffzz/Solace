package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.model.Song;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b3\b\u0081\b\u0018\u00002\u00020\u0001B¥\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0014\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\r0\u000b\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u0019\u0012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010#J\t\u00109\u001a\u00020\u0003HÆ\u0003J\u0015\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bHÆ\u0003J\u0015\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bHÆ\u0003J\u0015\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bHÆ\u0003J\u0015\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bHÆ\u0003J\u0015\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bHÆ\u0003J\u0015\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bHÆ\u0003J\u0015\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bHÆ\u0003J\u0015\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u000bHÆ\u0003J\u0015\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u000bHÆ\u0003J\u0017\u0010C\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\r0\u000bHÆ\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\r0\u0019HÆ\u0003J\u0015\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bHÆ\u0003JÐ\u0002\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u000b2\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u000b2\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\r0\u000b2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u00192\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bHÆ\u0001¢\u0006\u0002\u0010GJ\u0014\u0010H\u001a\u00020\u00032\b\u0010I\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010J\u001a\u00020\bHÖ\u0081\u0004J\n\u0010K\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010'R\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010'R\u001d\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010'R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010'R\u001d\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b/\u0010'R\u001f\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010'R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u0019¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u001d\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b3\u0010'¨\u0006L",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopSongActions;",
         "",
         "signedIn",
         "",
         "disliked",
         "downloaded",
         "downloadInProgress",
         "sleepTimerMinutes",
         "",
         "sleepAfterTrack",
         "onToggleDislike",
         "Lkotlin/Function1;",
         "Lcom/music/bitchord/data/model/Song;",
         "",
         "onAddToPlaylist",
         "onDownload",
         "onRemoveDownload",
         "onStartRadio",
         "onPlayNext",
         "onAddToQueue",
         "onOpenAlbum",
         "",
         "onOpenArtist",
         "onSleepTimer",
         "onSleepAfterTrack",
         "Lkotlin/Function0;",
         "onShare",
         "<init>",
         "(ZZZZLjava/lang/Integer;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V",
         "getSignedIn",
         "()Z",
         "getDisliked",
         "getDownloaded",
         "getDownloadInProgress",
         "getSleepTimerMinutes",
         "()Ljava/lang/Integer;",
         "Ljava/lang/Integer;",
         "getSleepAfterTrack",
         "getOnToggleDislike",
         "()Lkotlin/jvm/functions/Function1;",
         "getOnAddToPlaylist",
         "getOnDownload",
         "getOnRemoveDownload",
         "getOnStartRadio",
         "getOnPlayNext",
         "getOnAddToQueue",
         "getOnOpenAlbum",
         "getOnOpenArtist",
         "getOnSleepTimer",
         "getOnSleepAfterTrack",
         "()Lkotlin/jvm/functions/Function0;",
         "getOnShare",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
         "component10",
         "component11",
         "component12",
         "component13",
         "component14",
         "component15",
         "component16",
         "component17",
         "component18",
         "copy",
         "(ZZZZLjava/lang/Integer;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Lcom/music/bitchord/desktop/DesktopSongActions;",
         "equals",
         "other",
         "hashCode",
         "toString",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 1)
public final class DesktopSongActions {
   private final boolean signedIn;
   private final boolean disliked;
   private final boolean downloaded;
   private final boolean downloadInProgress;
   @Nullable
   private final Integer sleepTimerMinutes;
   private final boolean sleepAfterTrack;
   @NotNull
   private final Function1<Song, Unit> onToggleDislike;
   @NotNull
   private final Function1<Song, Unit> onAddToPlaylist;
   @NotNull
   private final Function1<Song, Unit> onDownload;
   @NotNull
   private final Function1<Song, Unit> onRemoveDownload;
   @NotNull
   private final Function1<Song, Unit> onStartRadio;
   @NotNull
   private final Function1<Song, Unit> onPlayNext;
   @NotNull
   private final Function1<Song, Unit> onAddToQueue;
   @NotNull
   private final Function1<String, Unit> onOpenAlbum;
   @NotNull
   private final Function1<String, Unit> onOpenArtist;
   @NotNull
   private final Function1<Integer, Unit> onSleepTimer;
   @NotNull
   private final Function0<Unit> onSleepAfterTrack;
   @NotNull
   private final Function1<Song, Unit> onShare;
   public static final int $stable;

   public DesktopSongActions(
      boolean signedIn,
      boolean disliked,
      boolean downloaded,
      boolean downloadInProgress,
      @Nullable Integer sleepTimerMinutes,
      boolean sleepAfterTrack,
      @NotNull Function1<? super Song, Unit> onToggleDislike,
      @NotNull Function1<? super Song, Unit> onAddToPlaylist,
      @NotNull Function1<? super Song, Unit> onDownload,
      @NotNull Function1<? super Song, Unit> onRemoveDownload,
      @NotNull Function1<? super Song, Unit> onStartRadio,
      @NotNull Function1<? super Song, Unit> onPlayNext,
      @NotNull Function1<? super Song, Unit> onAddToQueue,
      @NotNull Function1<? super String, Unit> onOpenAlbum,
      @NotNull Function1<? super String, Unit> onOpenArtist,
      @NotNull Function1<? super Integer, Unit> onSleepTimer,
      @NotNull Function0<Unit> onSleepAfterTrack,
      @NotNull Function1<? super Song, Unit> onShare
   ) {
      Intrinsics.checkNotNullParameter(onToggleDislike, "onToggleDislike");
      Intrinsics.checkNotNullParameter(onAddToPlaylist, "onAddToPlaylist");
      Intrinsics.checkNotNullParameter(onDownload, "onDownload");
      Intrinsics.checkNotNullParameter(onRemoveDownload, "onRemoveDownload");
      Intrinsics.checkNotNullParameter(onStartRadio, "onStartRadio");
      Intrinsics.checkNotNullParameter(onPlayNext, "onPlayNext");
      Intrinsics.checkNotNullParameter(onAddToQueue, "onAddToQueue");
      Intrinsics.checkNotNullParameter(onOpenAlbum, "onOpenAlbum");
      Intrinsics.checkNotNullParameter(onOpenArtist, "onOpenArtist");
      Intrinsics.checkNotNullParameter(onSleepTimer, "onSleepTimer");
      Intrinsics.checkNotNullParameter(onSleepAfterTrack, "onSleepAfterTrack");
      Intrinsics.checkNotNullParameter(onShare, "onShare");
      super();
      this.signedIn = signedIn;
      this.disliked = disliked;
      this.downloaded = downloaded;
      this.downloadInProgress = downloadInProgress;
      this.sleepTimerMinutes = sleepTimerMinutes;
      this.sleepAfterTrack = sleepAfterTrack;
      this.onToggleDislike = onToggleDislike;
      this.onAddToPlaylist = onAddToPlaylist;
      this.onDownload = onDownload;
      this.onRemoveDownload = onRemoveDownload;
      this.onStartRadio = onStartRadio;
      this.onPlayNext = onPlayNext;
      this.onAddToQueue = onAddToQueue;
      this.onOpenAlbum = onOpenAlbum;
      this.onOpenArtist = onOpenArtist;
      this.onSleepTimer = onSleepTimer;
      this.onSleepAfterTrack = onSleepAfterTrack;
      this.onShare = onShare;
   }

   public final boolean getSignedIn() {
      return this.signedIn;
   }

   public final boolean getDisliked() {
      return this.disliked;
   }

   public final boolean getDownloaded() {
      return this.downloaded;
   }

   public final boolean getDownloadInProgress() {
      return this.downloadInProgress;
   }

   @Nullable
   public final Integer getSleepTimerMinutes() {
      return this.sleepTimerMinutes;
   }

   public final boolean getSleepAfterTrack() {
      return this.sleepAfterTrack;
   }

   @NotNull
   public final Function1<Song, Unit> getOnToggleDislike() {
      return this.onToggleDislike;
   }

   @NotNull
   public final Function1<Song, Unit> getOnAddToPlaylist() {
      return this.onAddToPlaylist;
   }

   @NotNull
   public final Function1<Song, Unit> getOnDownload() {
      return this.onDownload;
   }

   @NotNull
   public final Function1<Song, Unit> getOnRemoveDownload() {
      return this.onRemoveDownload;
   }

   @NotNull
   public final Function1<Song, Unit> getOnStartRadio() {
      return this.onStartRadio;
   }

   @NotNull
   public final Function1<Song, Unit> getOnPlayNext() {
      return this.onPlayNext;
   }

   @NotNull
   public final Function1<Song, Unit> getOnAddToQueue() {
      return this.onAddToQueue;
   }

   @NotNull
   public final Function1<String, Unit> getOnOpenAlbum() {
      return this.onOpenAlbum;
   }

   @NotNull
   public final Function1<String, Unit> getOnOpenArtist() {
      return this.onOpenArtist;
   }

   @NotNull
   public final Function1<Integer, Unit> getOnSleepTimer() {
      return this.onSleepTimer;
   }

   @NotNull
   public final Function0<Unit> getOnSleepAfterTrack() {
      return this.onSleepAfterTrack;
   }

   @NotNull
   public final Function1<Song, Unit> getOnShare() {
      return this.onShare;
   }

   public final boolean component1() {
      return this.signedIn;
   }

   public final boolean component2() {
      return this.disliked;
   }

   public final boolean component3() {
      return this.downloaded;
   }

   public final boolean component4() {
      return this.downloadInProgress;
   }

   @Nullable
   public final Integer component5() {
      return this.sleepTimerMinutes;
   }

   public final boolean component6() {
      return this.sleepAfterTrack;
   }

   @NotNull
   public final Function1<Song, Unit> component7() {
      return this.onToggleDislike;
   }

   @NotNull
   public final Function1<Song, Unit> component8() {
      return this.onAddToPlaylist;
   }

   @NotNull
   public final Function1<Song, Unit> component9() {
      return this.onDownload;
   }

   @NotNull
   public final Function1<Song, Unit> component10() {
      return this.onRemoveDownload;
   }

   @NotNull
   public final Function1<Song, Unit> component11() {
      return this.onStartRadio;
   }

   @NotNull
   public final Function1<Song, Unit> component12() {
      return this.onPlayNext;
   }

   @NotNull
   public final Function1<Song, Unit> component13() {
      return this.onAddToQueue;
   }

   @NotNull
   public final Function1<String, Unit> component14() {
      return this.onOpenAlbum;
   }

   @NotNull
   public final Function1<String, Unit> component15() {
      return this.onOpenArtist;
   }

   @NotNull
   public final Function1<Integer, Unit> component16() {
      return this.onSleepTimer;
   }

   @NotNull
   public final Function0<Unit> component17() {
      return this.onSleepAfterTrack;
   }

   @NotNull
   public final Function1<Song, Unit> component18() {
      return this.onShare;
   }

   @NotNull
   public final DesktopSongActions copy(
      boolean signedIn,
      boolean disliked,
      boolean downloaded,
      boolean downloadInProgress,
      @Nullable Integer sleepTimerMinutes,
      boolean sleepAfterTrack,
      @NotNull Function1<? super Song, Unit> onToggleDislike,
      @NotNull Function1<? super Song, Unit> onAddToPlaylist,
      @NotNull Function1<? super Song, Unit> onDownload,
      @NotNull Function1<? super Song, Unit> onRemoveDownload,
      @NotNull Function1<? super Song, Unit> onStartRadio,
      @NotNull Function1<? super Song, Unit> onPlayNext,
      @NotNull Function1<? super Song, Unit> onAddToQueue,
      @NotNull Function1<? super String, Unit> onOpenAlbum,
      @NotNull Function1<? super String, Unit> onOpenArtist,
      @NotNull Function1<? super Integer, Unit> onSleepTimer,
      @NotNull Function0<Unit> onSleepAfterTrack,
      @NotNull Function1<? super Song, Unit> onShare
   ) {
      Intrinsics.checkNotNullParameter(onToggleDislike, "onToggleDislike");
      Intrinsics.checkNotNullParameter(onAddToPlaylist, "onAddToPlaylist");
      Intrinsics.checkNotNullParameter(onDownload, "onDownload");
      Intrinsics.checkNotNullParameter(onRemoveDownload, "onRemoveDownload");
      Intrinsics.checkNotNullParameter(onStartRadio, "onStartRadio");
      Intrinsics.checkNotNullParameter(onPlayNext, "onPlayNext");
      Intrinsics.checkNotNullParameter(onAddToQueue, "onAddToQueue");
      Intrinsics.checkNotNullParameter(onOpenAlbum, "onOpenAlbum");
      Intrinsics.checkNotNullParameter(onOpenArtist, "onOpenArtist");
      Intrinsics.checkNotNullParameter(onSleepTimer, "onSleepTimer");
      Intrinsics.checkNotNullParameter(onSleepAfterTrack, "onSleepAfterTrack");
      Intrinsics.checkNotNullParameter(onShare, "onShare");
      return new DesktopSongActions(
         signedIn,
         disliked,
         downloaded,
         downloadInProgress,
         sleepTimerMinutes,
         sleepAfterTrack,
         onToggleDislike,
         onAddToPlaylist,
         onDownload,
         onRemoveDownload,
         onStartRadio,
         onPlayNext,
         onAddToQueue,
         onOpenAlbum,
         onOpenArtist,
         onSleepTimer,
         onSleepAfterTrack,
         onShare
      );
   }

   @NotNull
   @Override
   public String toString() {
      return "DesktopSongActions(signedIn="
         + this.signedIn
         + ", disliked="
         + this.disliked
         + ", downloaded="
         + this.downloaded
         + ", downloadInProgress="
         + this.downloadInProgress
         + ", sleepTimerMinutes="
         + this.sleepTimerMinutes
         + ", sleepAfterTrack="
         + this.sleepAfterTrack
         + ", onToggleDislike="
         + this.onToggleDislike
         + ", onAddToPlaylist="
         + this.onAddToPlaylist
         + ", onDownload="
         + this.onDownload
         + ", onRemoveDownload="
         + this.onRemoveDownload
         + ", onStartRadio="
         + this.onStartRadio
         + ", onPlayNext="
         + this.onPlayNext
         + ", onAddToQueue="
         + this.onAddToQueue
         + ", onOpenAlbum="
         + this.onOpenAlbum
         + ", onOpenArtist="
         + this.onOpenArtist
         + ", onSleepTimer="
         + this.onSleepTimer
         + ", onSleepAfterTrack="
         + this.onSleepAfterTrack
         + ", onShare="
         + this.onShare
         + ")";
   }

   @Override
   public int hashCode() {
      int result = Boolean.hashCode(this.signedIn);
      result = result * 31 + Boolean.hashCode(this.disliked);
      result = result * 31 + Boolean.hashCode(this.downloaded);
      result = result * 31 + Boolean.hashCode(this.downloadInProgress);
      result = result * 31 + (this.sleepTimerMinutes == null ? 0 : this.sleepTimerMinutes.hashCode());
      result = result * 31 + Boolean.hashCode(this.sleepAfterTrack);
      result = result * 31 + this.onToggleDislike.hashCode();
      result = result * 31 + this.onAddToPlaylist.hashCode();
      result = result * 31 + this.onDownload.hashCode();
      result = result * 31 + this.onRemoveDownload.hashCode();
      result = result * 31 + this.onStartRadio.hashCode();
      result = result * 31 + this.onPlayNext.hashCode();
      result = result * 31 + this.onAddToQueue.hashCode();
      result = result * 31 + this.onOpenAlbum.hashCode();
      result = result * 31 + this.onOpenArtist.hashCode();
      result = result * 31 + this.onSleepTimer.hashCode();
      result = result * 31 + this.onSleepAfterTrack.hashCode();
      return result * 31 + this.onShare.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DesktopSongActions var2)) {
         return false;
      } else if (this.signedIn != var2.signedIn) {
         return false;
      } else if (this.disliked != var2.disliked) {
         return false;
      } else if (this.downloaded != var2.downloaded) {
         return false;
      } else if (this.downloadInProgress != var2.downloadInProgress) {
         return false;
      } else if (!Intrinsics.areEqual(this.sleepTimerMinutes, var2.sleepTimerMinutes)) {
         return false;
      } else if (this.sleepAfterTrack != var2.sleepAfterTrack) {
         return false;
      } else if (!Intrinsics.areEqual(this.onToggleDislike, var2.onToggleDislike)) {
         return false;
      } else if (!Intrinsics.areEqual(this.onAddToPlaylist, var2.onAddToPlaylist)) {
         return false;
      } else if (!Intrinsics.areEqual(this.onDownload, var2.onDownload)) {
         return false;
      } else if (!Intrinsics.areEqual(this.onRemoveDownload, var2.onRemoveDownload)) {
         return false;
      } else if (!Intrinsics.areEqual(this.onStartRadio, var2.onStartRadio)) {
         return false;
      } else if (!Intrinsics.areEqual(this.onPlayNext, var2.onPlayNext)) {
         return false;
      } else if (!Intrinsics.areEqual(this.onAddToQueue, var2.onAddToQueue)) {
         return false;
      } else if (!Intrinsics.areEqual(this.onOpenAlbum, var2.onOpenAlbum)) {
         return false;
      } else if (!Intrinsics.areEqual(this.onOpenArtist, var2.onOpenArtist)) {
         return false;
      } else if (!Intrinsics.areEqual(this.onSleepTimer, var2.onSleepTimer)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.onSleepAfterTrack, var2.onSleepAfterTrack) ? false : Intrinsics.areEqual(this.onShare, var2.onShare);
      }
   }
}
