package com.bosch.ebike.diagnostic.common.bus.legacy;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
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
public final class LegacyParticipant$afterInitialization$$inlined$filter$1$$2<T> implements FlowCollector {
   final FlowCollector $this_unsafeFlow;

   public LegacyParticipant$afterInitialization$$inlined$filter$1$$2(FlowCollector $receiver) {
      this.$this_unsafeFlow = $receiver;
   }

   @Nullable
   @Override
   public final Object emit(Object value, @NotNull Continuation var2) {
      LegacyParticipant$afterInitialization$$inlined$filter$1$$2$$1 $continuation;
      label33: {
         if (var2 instanceof LegacyParticipant$afterInitialization$$inlined$filter$1$$2$$1) {
            $continuation = (LegacyParticipant$afterInitialization$$inlined$filter$1$$2$$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label33;
            }
         }

         $continuation = new LegacyParticipant$afterInitialization$$inlined$filter$1$$2$$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            Object valuex = value;
            FlowCollector $this$filter_u24lambda_u2d0 = this.$this_unsafeFlow;
            int $i$a$$unsafeTransform$FlowKt__TransformKt$filter$1 = 0;
            boolean it = (Boolean)valuex;
            int $i$a$$filter$LegacyParticipant$afterInitialization$1 = 0;
            if (it) {
               $continuation.label = 1;
               if ($this$filter_u24lambda_u2d0.emit(valuex, $continuation) == var5) {
                  return var5;
               }
            }
            break;
         }
         case 1: {
            int $i$a$$unsafeTransform$FlowKt__TransformKt$filter$1 = 0;
            ResultKt.throwOnFailure($result);
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return Unit.INSTANCE;
   }
}
