package com.bosch.ebike.diagnostic.domain.common.productname;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
   d2 = {
         "<anonymous>",
         "",
         "T",
         "R",
         "value",
         "emit",
         "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "kotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1$1"
   }
)
public final class ProductNameService$Companion$latestKnownProductNameDefaultImpl$lambda$2$lambda$1$$inlined$transform$1$$1<T> implements FlowCollector<T> {
   final FlowCollector<ProductName> $$this$flow;
   final BooleanRef $wasGiven$inlined;

   public ProductNameService$Companion$latestKnownProductNameDefaultImpl$lambda$2$lambda$1$$inlined$transform$1$$1(FlowCollector $$this$flow, BooleanRef var2) {
      this.$wasGiven$inlined = var2;
      this.$$this$flow = $$this$flow;
   }

   @Nullable
   @Override
   public final Object emit(T value, @NotNull Continuation<? super Unit> var2) {
      ProductNameService$Companion$latestKnownProductNameDefaultImpl$lambda$2$lambda$1$$inlined$transform$1$$1$$1 $continuation;
      label40: {
         if (var2 instanceof ProductNameService$Companion$latestKnownProductNameDefaultImpl$lambda$2$lambda$1$$inlined$transform$1$$1$$1) {
            $continuation = (ProductNameService$Companion$latestKnownProductNameDefaultImpl$lambda$2$lambda$1$$inlined$transform$1$$1$$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label40;
            }
         }

         $continuation = new ProductNameService$Companion$latestKnownProductNameDefaultImpl$lambda$2$lambda$1$$inlined$transform$1$$1$$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            ProductName it = (ProductName)value;
            FlowCollector $this$latestKnownProductNameDefaultImpl_u24lambda_u2d2_u24lambda_u2d1_u24lambda_u2d0 = this.$$this$flow;
            int $i$a$$transform$ProductNameService$Companion$latestKnownProductNameDefaultImpl$1$transformedFlow$1$1 = 0;
            if (it instanceof ProductName.Given) {
               this.$wasGiven$inlined.element = true;
               $continuation.label = 1;
               if ($this$latestKnownProductNameDefaultImpl_u24lambda_u2d2_u24lambda_u2d1_u24lambda_u2d0.emit(it, $continuation) == var5) {
                  return var5;
               }
            } else if (!this.$wasGiven$inlined.element) {
               $continuation.label = 2;
               if ($this$latestKnownProductNameDefaultImpl_u24lambda_u2d2_u24lambda_u2d1_u24lambda_u2d0.emit(it, $continuation) == var5) {
                  return var5;
               }
            }
            break;
         }
         case 1: {
            int $i$a$$transform$ProductNameService$Companion$latestKnownProductNameDefaultImpl$1$transformedFlow$1$1 = 0;
            ResultKt.throwOnFailure($result);
            break;
         }
         case 2: {
            int $i$a$$transform$ProductNameService$Companion$latestKnownProductNameDefaultImpl$1$transformedFlow$1$1 = 0;
            ResultKt.throwOnFailure($result);
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return Unit.INSTANCE;
   }
}
