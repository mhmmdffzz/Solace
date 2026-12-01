package com.music.bitchord.desktop;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0011",
   d2 = {
         "Lcom/music/bitchord/desktop/DesktopSignatureSettings;",
         "",
         "<init>",
         "()V",
         "KEY",
         "",
         "persistence",
         "Lcom/music/bitchord/desktop/DesktopPersistence;",
         "_url",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "url",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getUrl",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "setUrl",
         "",
         "value",
         "desktopApp"
   }
)
@StabilityInferred(parameters = 0)
public final class DesktopSignatureSettings {
   @NotNull
   public static final DesktopSignatureSettings INSTANCE = new DesktopSignatureSettings();
   @NotNull
   public static final String KEY = "artist_signature_api";
   @NotNull
   private static final DesktopPersistence persistence = new DesktopPersistence();
   @NotNull
   private static final MutableStateFlow<String> _url = StateFlowKt.MutableStateFlow(
      DesktopArtistSignaturesKt.signatureEndpoint(persistence.string("artist_signature_api", ""))
   );
   @NotNull
   private static final StateFlow<String> url = _url;
   public static final int $stable = 8;

   private DesktopSignatureSettings() {
   }

   @NotNull
   public final StateFlow<String> getUrl() {
      return url;
   }

   public final void setUrl(@NotNull String value) {
      Intrinsics.checkNotNullParameter(value, "value");
      String endpoint = DesktopArtistSignaturesKt.signatureEndpoint(value);
      persistence.saveString("artist_signature_api", endpoint);
      _url.setValue(endpoint);
      DesktopArtistSignatures.INSTANCE.clear();
   }
}
