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

   public Bes2BikeInformationService$special$$inlined$map$3$$2(FlowCollector $receiver, Bes2BikeInformationService service) {
      this.$this_unsafeFlow = $receiver;
      this.this$0 = service;
   }

   @Nullable
   @Override
   public final Object emit(Object value, @NotNull Continuation continuation) {
      Bes2BikeInformationService$special$$inlined$map$3$$2$$1 $continuation;
      label31: {
         if (continuation instanceof Bes2BikeInformationService$special$$inlined$map$3$$2$$1) {
            $continuation = (Bes2BikeInformationService$special$$inlined$map$3$$2$$1)continuation;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label31;
            }
         }

         $continuation = new Bes2BikeInformationService$special$$inlined$map$3$$2$$1(this, continuation);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            Object valuex = value;
            FlowCollector $this$map_u24lambda_u2d4 = this.$this_unsafeFlow;
            FlowCollector collector = $this$map_u24lambda_u2d4;
            List cs = (List)valuex;
            Iterable $this$filter$iv = cs;
            Iterable $this$filterTo$iv$iv = $this$filter$iv;
            var destination$iv$iv = new ArrayList();

            for (Object element$iv$iv : $this$filterTo$iv$iv) {
               Bes2Component it = (Bes2Component)element$iv$iv;
               if (this.this$0.getInformationService(it).getConnectedState().getValue().getConnected()) {
                  destination$iv$iv.add(element$iv$iv);
               }
            }

            List connectedComponents = (List)destination$iv$iv;
            $continuation.label = 1;
            if (collector.emit(connectedComponents, $continuation) == coroutineSuspended) {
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
