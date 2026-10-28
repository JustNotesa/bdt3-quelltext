package com.bosch.ebike.diagnostic.domain.common.productname;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
@DebugMetadata(
   f = "ProductNameService.kt",
   l = {225, 227},
   i = {},
   s = {},
   n = {},
   m = "emit",
   c = "com.bosch.ebike.diagnostic.domain.common.productname.ProductNameService$Companion$latestKnownProductNameDefaultImpl$lambda-2$lambda-1$$inlined$transform$1$1"
)
public final class ProductNameService$Companion$latestKnownProductNameDefaultImpl$lambda$2$lambda$1$$inlined$transform$1$$1$$1 extends ContinuationImpl {
   Object result;
   int label;
   final ProductNameService$Companion$latestKnownProductNameDefaultImpl$lambda$2$lambda$1$$inlined$transform$1$$1 this$0;

   public ProductNameService$Companion$latestKnownProductNameDefaultImpl$lambda$2$lambda$1$$inlined$transform$1$$1$$1(
      ProductNameService$Companion$latestKnownProductNameDefaultImpl$lambda$2$lambda$1$$inlined$transform$1$$1 this$0, Continuation $completion
   ) {
      super($completion);
      this.this$0 = this$0;
   }

   @Nullable
   @Override
   public final Object invokeSuspend(@NotNull Object $result) {
      this.result = $result;
      this.label |= Integer.MIN_VALUE;
      return this.this$0.emit(null, this);
   }
}
