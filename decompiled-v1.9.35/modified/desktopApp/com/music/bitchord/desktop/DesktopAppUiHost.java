package com.music.bitchord.desktop;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.runtime.internal.StabilityInferred;
import com.music.bitchord.data.settings.LibrarySort;
import com.music.bitchord.data.settings.LibraryViewType;
import com.music.bitchord.ui.AppUiHost;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rH\u0016J\u000e\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0018J\u0013\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00150\u001dH\u0017¢\u0006\u0002\u0010!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\nR \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\nR\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\nR\u001d\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001d0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010\"\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000¨\u0006$²\u0006\u0010\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00150\u001dX\u008a\u0084\u0002",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopAppUiHost;",
         "Lcom/music/bitchord/ui/AppUiHost;",
         "<init>",
         "()V",
         "persistence",
         "Lcom/music/bitchord/desktop/DesktopPersistence;",
         "swipeToPlayNext",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "",
         "getSwipeToPlayNext",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "_homeRecentsViewType",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/music/bitchord/data/settings/LibraryViewType;",
         "homeRecentsViewType",
         "getHomeRecentsViewType",
         "setHomeRecentsViewType",
         "",
         "value",
         "pinnedPlaylists",
         "",
         "",
         "getPinnedPlaylists",
         "_librarySort",
         "Lcom/music/bitchord/data/settings/LibrarySort;",
         "librarySort",
         "getLibrarySort",
         "setLibrarySort",
         "downloaded",
         "",
         "getDownloaded",
         "()Lkotlinx/coroutines/flow/MutableStateFlow;",
         "downloadedIds",
         "(Landroidx/compose/runtime/Composer;I)Ljava/util/Set;",
         "KEY_SWIPE_PLAY_NEXT",
         "KEY_HOME_RECENTS_VIEW",
         "desktopApp",
         "ids"
   }
)
@StabilityInferred(parameters = 0)
@SourceDebugExtension(
   "SMAP\nDesktopSharedPages.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSharedPages.kt\ncom/music/bitchord/desktop/DesktopAppUiHost\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,379:1\n85#2:380\n1#3:381\n*S KotlinDebug\n*F\n+ 1 DesktopSharedPages.kt\ncom/music/bitchord/desktop/DesktopAppUiHost\n*L\n97#1:380\n*E\n"
)
public final class DesktopAppUiHost implements AppUiHost {
   @NotNull
   public static final DesktopAppUiHost INSTANCE = new DesktopAppUiHost();
   @NotNull
   private static final DesktopPersistence persistence = new DesktopPersistence();
   @NotNull
   private static final StateFlow<Boolean> swipeToPlayNext = StateFlowKt.MutableStateFlow(persistence.boolean("swipe_play_next", false));
   @NotNull
   private static final MutableStateFlow<LibraryViewType> _homeRecentsViewType;
   @NotNull
   private static final StateFlow<LibraryViewType> homeRecentsViewType;
   @NotNull
   private static final StateFlow<List<String>> pinnedPlaylists;
   @NotNull
   private static final MutableStateFlow<LibrarySort> _librarySort;
   @NotNull
   private static final StateFlow<LibrarySort> librarySort;
   @NotNull
   private static final MutableStateFlow<Set<String>> downloaded;
   @NotNull
   private static final String KEY_SWIPE_PLAY_NEXT = "swipe_play_next";
   @NotNull
   private static final String KEY_HOME_RECENTS_VIEW = "home_recents_view";
   public static final int $stable;

   private DesktopAppUiHost() {
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getSwipeToPlayNext() {
      return swipeToPlayNext;
   }

   @NotNull
   @Override
   public StateFlow<LibraryViewType> getHomeRecentsViewType() {
      return homeRecentsViewType;
   }

   @Override
   public void setHomeRecentsViewType(@NotNull LibraryViewType value) {
      Intrinsics.checkNotNullParameter(value, "value");
      persistence.saveString("home_recents_view", value.name());
      _homeRecentsViewType.setValue(value);
   }

   @NotNull
   @Override
   public StateFlow<List<String>> getPinnedPlaylists() {
      return pinnedPlaylists;
   }

   @NotNull
   @Override
   public StateFlow<LibrarySort> getLibrarySort() {
      return librarySort;
   }

   public final void setLibrarySort(@NotNull LibrarySort value) {
      Intrinsics.checkNotNullParameter(value, "value");
      persistence.saveString("library_sort", value.name());
      _librarySort.setValue(value);
   }

   @NotNull
   public final MutableStateFlow<Set<String>> getDownloaded() {
      return downloaded;
   }

   @FunctionKeyMeta(key = -1234993226, startOffset = 4250, endOffset = 4356)
   @Composable
   @NotNull
   @Override
   public Set<String> downloadedIds(@Nullable Composer $composer, int $changed) {
      $composer.startReplaceGroup(-1234993226);
      ComposerKt.sourceInformation($composer, "C(downloadedIds)96@4315L16:DesktopSharedPages.kt#crriy5");
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1234993226, $changed, -1, "com.music.bitchord.desktop.DesktopAppUiHost.downloadedIds (DesktopSharedPages.kt:95)");
      }

      State ids$delegate = SnapshotStateKt.collectAsState(downloaded, null, $composer, 0, 1);
      Set var4 = downloadedIds$lambda$0(ids$delegate);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      $composer.endReplaceGroup();
      return var4;
   }

   private static final Set<String> downloadedIds$lambda$0(State<? extends Set<String>> $ids$delegate) {
      State $this$getValue$iv = $ids$delegate;
      Object thisObj$iv = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Set<String>)$this$getValue$iv.getValue();
   }

   static {
      DesktopAppUiHost $this$_homeRecentsViewType_u24lambda_u240 = INSTANCE;

      Object $this$_librarySort_u24lambda_u240;
      try {
         int var2/* $VF was: $i$a$-runCatching-DesktopAppUiHost$_homeRecentsViewType$1 */ = 0;
         $this$_librarySort_u24lambda_u240 = Result.constructor_impl/* $VF was: constructor-impl */(
            LibraryViewType.valueOf(persistence.string("home_recents_view", "LIST"))
         );
      } catch (Throwable var4) {
         $this$_librarySort_u24lambda_u240 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var4));
      }

      DesktopAppUiHost $this$_librarySort_u24lambda_u240x = (DesktopAppUiHost)$this$_librarySort_u24lambda_u240;
      $this$_librarySort_u24lambda_u240 = LibraryViewType.LIST;
      _homeRecentsViewType = StateFlowKt.MutableStateFlow(
         (LibraryViewType)(Result.isFailure_impl/* $VF was: isFailure-impl */($this$_librarySort_u24lambda_u240x)
            ? $this$_librarySort_u24lambda_u240
            : $this$_librarySort_u24lambda_u240x)
      );
      homeRecentsViewType = _homeRecentsViewType;
      pinnedPlaylists = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
      $this$_librarySort_u24lambda_u240x = INSTANCE;

      try {
         int var11/* $VF was: $i$a$-runCatching-DesktopAppUiHost$_librarySort$1 */ = 0;
         $this$_librarySort_u24lambda_u240 = Result.constructor_impl/* $VF was: constructor-impl */(
            LibrarySort.valueOf(persistence.string("library_sort", "DEFAULT"))
         );
      } catch (Throwable var3) {
         $this$_librarySort_u24lambda_u240 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var3));
      }

      $this$_librarySort_u24lambda_u240x = (DesktopAppUiHost)$this$_librarySort_u24lambda_u240;
      $this$_librarySort_u24lambda_u240 = LibrarySort.DEFAULT;
      _librarySort = StateFlowKt.MutableStateFlow(
         (LibrarySort)(Result.isFailure_impl/* $VF was: isFailure-impl */($this$_librarySort_u24lambda_u240x)
            ? $this$_librarySort_u24lambda_u240
            : $this$_librarySort_u24lambda_u240x)
      );
      librarySort = _librarySort;
      downloaded = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
      $stable = 8;
   }
}
