package com.bosch.ebike.diagnostic.common.service;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0007\u00b8\u0006\b",
   d2 = {
         "kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1",
         "Lkotlinx/coroutines/flow/Flow;",
         "collect",
         "",
         "collector",
         "Lkotlinx/coroutines/flow/FlowCollector;",
         "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "kotlinx-coroutines-core",
         "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$$inlined$unsafeFlow$2"
   }
)
public final class ServicesInitializer$doInit$1$invokeSuspend$$inlined$combine$2 implements Flow<Unit> {
   final Flow[] $flows$inlined;
   final ServicesInitializer this$0;
   final List $servicesInitialized$inlined;

   public ServicesInitializer$doInit$1$invokeSuspend$$inlined$combine$2(Flow[] flows, ServicesInitializer initializer, List servicesInitialized) {
      this.$flows$inlined = flows;
      this.this$0 = initializer;
      this.$servicesInitialized$inlined = servicesInitialized;
   }

   @Nullable
   @Override
   public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
      FlowCollector $this$combine_u24lambda_u2d9 = collector;
      Object result = CombineKt.combineInternal(
         $this$combine_u24lambda_u2d9,
         this.$flows$inlined,
         new ServicesInitializer$doInit$1$invokeSuspend$$inlined$combine$2$$2(this.$flows$inlined),
         new ServicesInitializer$doInit$1$invokeSuspend$$inlined$combine$2$$3(null, this.this$0, this.$servicesInitialized$inlined),
         $completion
      );
      return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
   }
}
