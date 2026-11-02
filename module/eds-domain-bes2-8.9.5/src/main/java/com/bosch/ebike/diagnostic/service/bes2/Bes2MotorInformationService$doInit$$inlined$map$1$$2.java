package com.bosch.ebike.diagnostic.service.bes2;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinbruecke.KotlinBruecke;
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
         "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"
   }
)
public final class Bes2MotorInformationService$doInit$$inlined$map$1$$2<T> implements FlowCollector {
   final FlowCollector $this_unsafeFlow;
   final Bes2MotorInformationService this$0;

   public Bes2MotorInformationService$doInit$$inlined$map$1$$2(FlowCollector $receiver, Bes2MotorInformationService service) {
      this.$this_unsafeFlow = $receiver;
      this.this$0 = service;
   }

   @Nullable
   @Override
   public final Object emit(Object value, @NotNull Continuation continuation) {
      Bes2MotorInformationService$doInit$$inlined$map$1$$2$$1 $continuation;
      label25: {
         if (continuation instanceof Bes2MotorInformationService$doInit$$inlined$map$1$$2$$1) {
            $continuation = (Bes2MotorInformationService$doInit$$inlined$map$1$$2$$1)continuation;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label25;
            }
         }

         $continuation = new Bes2MotorInformationService$doInit$$inlined$map$1$$2$$1(this, continuation);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            FlowCollector $this$map_u24lambda_u2d4 = this.$this_unsafeFlow;
            FlowCollector collector = $this$map_u24lambda_u2d4;
            UInt totalMotorOnTime = this.this$0.getAdapter().getTotalMotorOnTime().getValue();
            Duration duration = totalMotorOnTime != null
               ? KotlinBruecke.Duration_box$impl(DurationKt.toDuration(KotlinBruecke.UInt_unbox$impl(totalMotorOnTime), DurationUnit.SECONDS))
               : null;
            $continuation.label = 1;
            if (collector.emit(duration, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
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
