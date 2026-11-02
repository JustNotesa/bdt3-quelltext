package com.bosch.ebike.diagnostic.feature.common.detail;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016\u00a8\u0006\u0004",
   d2 = {"Lcom/bosch/ebike/diagnostic/feature/common/detail/NamedDetailId;", "", "getName", "", "eds-domain"}
)
public interface NamedDetailId {
   @NotNull
   String getName();

   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   final class DefaultImpls {
      @NotNull
      public static String getName(@NotNull NamedDetailId $this) {
         String simpleName = $this.getClass().getSimpleName();
         Intrinsics.checkNotNullExpressionValue(simpleName, "javaClass.simpleName");
         return simpleName;
      }
   }
}
