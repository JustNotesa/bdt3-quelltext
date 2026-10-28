package com.bosch.ebike.diagnostic.common.common.either;

import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002JH\u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00070\u00050\u0004\"\u0004\b\u0000\u0010\u0006\"\u0004\b\u0001\u0010\u0007* \u0012\u0004\u0012\u0002H\u0006\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00070\u00050\u00040\u0005H\u0007\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/common/either/KEitherUtils;",
         "",
         "()V",
         "flatten",
         "Ljava/util/concurrent/CompletableFuture;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "LEFT",
         "RIGHT",
         "eds-common"
   }
)
public final class KEitherUtils {
   @NotNull
   public static final KEitherUtils INSTANCE = new KEitherUtils();

   private KEitherUtils() {
   }

   @JvmStatic
   @NotNull
   public static final <LEFT, RIGHT> CompletableFuture<Either<LEFT, RIGHT>> flatten(@NotNull Either<LEFT, CompletableFuture<Either<LEFT, RIGHT>>> $this$flatten) {
      Intrinsics.checkNotNullParameter($this$flatten, "<this>");
      CompletableFuture var10000;
      if ($this$flatten.isLeft()) {
         var10000 = CompletableFuture.completedFuture($this$flatten.coerceLeft());
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n      CompletableFutur\u2026uture(coerceLeft())\n    }");
      } else {
         var10000 = (CompletableFuture)$this$flatten.getRight();
         Intrinsics.checkNotNullExpressionValue(var10000, "right");
         var10000 = var10000;
      }

      return var10000;
   }
}
