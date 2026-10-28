package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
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
         "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"
   }
)
public final class Bes2BikeInformationService$special$$inlined$map$3$$2<T> implements FlowCollector {
   final FlowCollector $this_unsafeFlow;
   final Bes2BikeInformationService this$0;

   public Bes2BikeInformationService$special$$inlined$map$3$$2(FlowCollector $receiver, Bes2BikeInformationService var2) {
      this.$this_unsafeFlow = $receiver;
      this.this$0 = var2;
   }

   @Nullable
   @Override
   public final Object emit(Object value, @NotNull Continuation var2) {
      Bes2BikeInformationService$special$$inlined$map$3$$2$$1 $continuation;
      label31: {
         if (var2 instanceof Bes2BikeInformationService$special$$inlined$map$3$$2$$1) {
            $continuation = (Bes2BikeInformationService$special$$inlined$map$3$$2$$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label31;
            }
         }

         $continuation = new Bes2BikeInformationService$special$$inlined$map$3$$2$$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            Object valuex = value;
            FlowCollector $this$map_u24lambda_u2d4 = this.$this_unsafeFlow;
            int $i$a$$unsafeTransform$FlowKt__TransformKt$map$1 = 0;
            FlowCollector var9 = $this$map_u24lambda_u2d4;
            List cs = (List)valuex;
            int $i$a$$map$Bes2BikeInformationService$connectedComponents$1 = 0;
            Iterable $this$filter$iv = cs;
            int $i$f$filter = 0;
            Iterable $this$filterTo$iv$iv = $this$filter$iv;
            var destination$iv$iv = new ArrayList();
            int $i$f$filterTo = 0;

            for (Object element$iv$iv : $this$filterTo$iv$iv) {
               Bes2Component it = (Bes2Component)element$iv$iv;
               int $i$a$$filter$Bes2BikeInformationService$connectedComponents$1$1 = 0;
               if (this.this$0.getInformationService(it).getConnectedState().getValue().getConnected()) {
                  destination$iv$iv.add(element$iv$iv);
               }
            }

            List var10001 = (List)destination$iv$iv;
            $continuation.label = 1;
            if (var9.emit(var10001, $continuation) == var5) {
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
