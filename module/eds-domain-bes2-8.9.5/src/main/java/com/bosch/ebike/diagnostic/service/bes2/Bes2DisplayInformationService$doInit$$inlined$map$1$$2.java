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
public final class Bes2DisplayInformationService$doInit$$inlined$map$1$$2<T> implements FlowCollector {
   final FlowCollector $this_unsafeFlow;
   final Bes2DisplayInformationService this$0;

   public Bes2DisplayInformationService$doInit$$inlined$map$1$$2(FlowCollector $receiver, Bes2DisplayInformationService var2) {
      this.$this_unsafeFlow = $receiver;
      this.this$0 = var2;
   }

   @Nullable
   @Override
   public final Object emit(Object value, @NotNull Continuation var2) {
      Bes2DisplayInformationService$doInit$$inlined$map$1$$2$$1 $continuation;
      label25: {
         if (var2 instanceof Bes2DisplayInformationService$doInit$$inlined$map$1$$2$$1) {
            $continuation = (Bes2DisplayInformationService$doInit$$inlined$map$1$$2$$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label25;
            }
         }

         $continuation = new Bes2DisplayInformationService$doInit$$inlined$map$1$$2$$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            FlowCollector $this$map_u24lambda_u2d4 = this.$this_unsafeFlow;
            int $i$a$$unsafeTransform$FlowKt__TransformKt$map$1 = 0;
            FlowCollector var9 = $this$map_u24lambda_u2d4;
            int $i$a$$map$Bes2DisplayInformationService$doInit$9 = 0;
            UInt var10000 = this.this$0.getAdapter().getTripTime().getValue();
            Duration var12 = var10000 != null
               ? KotlinBruecke.Duration_box$impl(DurationKt.toDuration(KotlinBruecke.UInt_unbox$impl(var10000), DurationUnit.SECONDS))
               : null;
            $continuation.label = 1;
            if (var9.emit(var12, $continuation) == var5) {
               return var5;
            }
            break;
         }
         case 1: {
            int $i$a$$unsafeTransform$FlowKt__TransformKt$map$1 = 0;
            ResultKt.throwOnFailure($result);
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return Unit.INSTANCE;
   }
}
