package com.bosch.ebike.messagebus.gateway;

import com.bosch.ebike.messagebus.DataPoint;
import com.bosch.ebike.messagebus.message.NotifyMessage;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\b",
   d2 = {
         "<anonymous>",
         "",
         "T",
         "R",
         "value",
         "emit",
         "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1",
         "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"
   }
)
public final class AppGateway$sendSubscribeRequest$$inlined$filter$1$$2<T> implements FlowCollector {
   final FlowCollector $this_unsafeFlow;
   final DataPoint $dataPoint$inlined;

   public AppGateway$sendSubscribeRequest$$inlined$filter$1$$2(FlowCollector $receiver, DataPoint dataPoint) {
      this.$this_unsafeFlow = $receiver;
      this.$dataPoint$inlined = dataPoint;
   }

   @Nullable
   @Override
   public final Object emit(Object value, @NotNull Continuation $completion) {
      AppGateway$sendSubscribeRequest$$inlined$filter$1$$2$$1 $continuation;
      label28: {
         if ($completion instanceof AppGateway$sendSubscribeRequest$$inlined$filter$1$$2$$1) {
            $continuation = (AppGateway$sendSubscribeRequest$$inlined$filter$1$$2$$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label28;
            }
         }

         $continuation = new AppGateway$sendSubscribeRequest$$inlined$filter$1$$2$$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            Object valuex = value;
            FlowCollector $this$filter_u24lambda_u2d0 = this.$this_unsafeFlow;
            NotifyMessage it = (NotifyMessage)valuex;
            if (Intrinsics.areEqual(it.getSource(), this.$dataPoint$inlined.getAddress())) {
               $continuation.label = 1;
               if ($this$filter_u24lambda_u2d0.emit(valuex, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
            }
            break;
         }
         case 1: {
            ResultKt.throwOnFailure($result);
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return Unit.INSTANCE;
   }
}
