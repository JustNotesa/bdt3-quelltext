package com.bosch.ebike.diagnostic.domain.common.productname;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DebugMetadata(
   f = "ProductNameService.kt",
   l = 40,
   i = {},
   s = {},
   n = {},
   m = "invokeSuspend",
   c = "com.bosch.ebike.diagnostic.domain.common.productname.ProductNameService$Companion$latestKnownProductNameDefaultImpl$lambda-2$lambda-1$$inlined$transform$1"
)
@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u0004H\u008a@\u00a8\u0006\u0005",
   d2 = {"<anonymous>", "", "T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1"}
)
public final class ProductNameService$Companion$latestKnownProductNameDefaultImpl$lambda$2$lambda$1$$inlined$transform$1
   extends SuspendLambda
   implements Function2<FlowCollector<? super ProductName>, Continuation<? super Unit>, Object> {
   int label;
   private Object L$0;
   final Flow $this_transform;
   final BooleanRef $wasGiven$inlined;

   public ProductNameService$Companion$latestKnownProductNameDefaultImpl$lambda$2$lambda$1$$inlined$transform$1(
      Flow $receiver, Continuation $completion, BooleanRef wasGiven
   ) {
      super(2, $completion);
      this.$this_transform = $receiver;
      this.$wasGiven$inlined = wasGiven;
   }

   @Nullable
   @Override
   public final Object invokeSuspend(@NotNull Object $result) {
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            FlowCollector $this$flow = (FlowCollector)this.L$0;
            Flow flow = this.$this_transform;
            FlowCollector collector = new ProductNameService$Companion$latestKnownProductNameDefaultImpl$lambda$2$lambda$1$$inlined$transform$1$$1(
               $this$flow, this.$wasGiven$inlined
            );
            Continuation continuation = this;
            this.label = 1;
            if (flow.collect(collector, continuation) == suspended) {
               return suspended;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return Unit.INSTANCE;
   }

   @NotNull
   @Override
   public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
      ProductNameService$Companion$latestKnownProductNameDefaultImpl$lambda$2$lambda$1$$inlined$transform$1 continuation =
         new ProductNameService$Companion$latestKnownProductNameDefaultImpl$lambda$2$lambda$1$$inlined$transform$1(
            this.$this_transform, $completion, this.$wasGiven$inlined
         );
      continuation.L$0 = value;
      return (Continuation)continuation;
   }

   @Nullable
   public final Object invoke(@NotNull FlowCollector<? super ProductName> p1, @Nullable Continuation<? super Unit> p2) {
      return ((ProductNameService$Companion$latestKnownProductNameDefaultImpl$lambda$2$lambda$1$$inlined$transform$1)(Object)this.create(p1, p2))
         .invokeSuspend(Unit.INSTANCE);
   }
}
