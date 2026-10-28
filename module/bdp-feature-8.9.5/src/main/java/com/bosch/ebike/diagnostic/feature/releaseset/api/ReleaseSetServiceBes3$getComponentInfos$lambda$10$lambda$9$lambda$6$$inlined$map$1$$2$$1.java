package com.bosch.ebike.diagnostic.feature.releaseset.api;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
@DebugMetadata(
   f = "ReleaseSetServiceBes3.kt",
   l = 224,
   i = {},
   s = {},
   n = {},
   m = "emit",
   c = "com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes3$getComponentInfos$lambda-10$lambda-9$lambda-6$$inlined$map$1$2"
)
public final class ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$lambda$6$$inlined$map$1$$2$$1 extends ContinuationImpl {
   Object result;
   int label;
   Object L$0;
   final ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$lambda$6$$inlined$map$1$$2 this$0;

   public ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$lambda$6$$inlined$map$1$$2$$1(
      ReleaseSetServiceBes3$getComponentInfos$lambda$10$lambda$9$lambda$6$$inlined$map$1$$2 this$0, Continuation $completion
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
