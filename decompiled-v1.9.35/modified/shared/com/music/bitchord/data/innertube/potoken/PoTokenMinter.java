package com.music.bitchord.data.innertube.potoken;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 3, 0},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0004¨\u0006\fÀ\u0006\u0003",
   d2 = {
         "Lcom/music/bitchord/data/innertube/potoken/PoTokenMinter;",
         "",
         "isExpired",
         "",
         "()Z",
         "isDead",
         "generatePoToken",
         "",
         "identifier",
         "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "close",
         "",
         "shared"
   }
)
public interface PoTokenMinter {
   boolean isExpired();

   boolean isDead();

   @Nullable
   Object generatePoToken(@NotNull String var1, @NotNull Continuation<? super String> var2);

   void close();
}
