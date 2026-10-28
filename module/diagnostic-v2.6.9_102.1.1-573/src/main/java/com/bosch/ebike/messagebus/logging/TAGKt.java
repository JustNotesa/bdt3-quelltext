package com.bosch.ebike.messagebus.logging;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u001e\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u0002H\u00028\u00c6\u0002\u00a2\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005",
   d2 = {"TAG", "", "T", "getTAG", "(Ljava/lang/Object;)Ljava/lang/String;", "MessageBus"}
)
public final class TAGKt {
   public static final <T> String getTAG(T $this$TAG) {
      int $i$f$getTAG = 0;
      Intrinsics.reifiedOperationMarker(4, "T");
      String var10000 = Object.class.getSimpleName();
      Intrinsics.checkNotNullExpressionValue(var10000, "T::class.java.simpleName");
      return var10000;
   }
}
