package com.bosch.ebike.diagnostic.domain.bct.detail;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
@DebugMetadata(
   f = "AbstractDetailsSource.kt",
   l = 224,
   i = {},
   s = {},
   n = {},
   m = "emit",
   c = "com.bosch.ebike.diagnostic.domain.bct.detail.AbstractDetailsSource$getDetailsFlow$$inlined$map$1$2"
)
public final class AbstractDetailsSource$getDetailsFlow$$inlined$map$1$$2$$1 extends ContinuationImpl {
   Object result;
   int label;
   Object L$0;
   final AbstractDetailsSource$getDetailsFlow$$inlined$map$1$$2 this$0;

   public AbstractDetailsSource$getDetailsFlow$$inlined$map$1$$2$$1(AbstractDetailsSource$getDetailsFlow$$inlined$map$1$$2 this$0, Continuation $completion) {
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
