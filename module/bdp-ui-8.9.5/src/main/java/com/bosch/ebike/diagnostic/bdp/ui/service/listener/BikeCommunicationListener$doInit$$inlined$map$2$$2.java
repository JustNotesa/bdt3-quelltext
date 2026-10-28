package com.bosch.ebike.diagnostic.bdp.ui.service.listener;

import com.bosch.ebike.diagnostic.feature.bikecommunication.CommunicationState;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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
public final class BikeCommunicationListener$doInit$$inlined$map$2$$2<T> implements FlowCollector {
   final FlowCollector $this_unsafeFlow;

   public BikeCommunicationListener$doInit$$inlined$map$2$$2(FlowCollector $receiver) {
      this.$this_unsafeFlow = $receiver;
   }

   @Nullable
   @Override
   public final Object emit(Object value, @NotNull Continuation var2) {
      BikeCommunicationListener$doInit$$inlined$map$2$$2$$1 $continuation;
      label20: {
         if (var2 instanceof BikeCommunicationListener$doInit$$inlined$map$2$$2$$1) {
            $continuation = (BikeCommunicationListener$doInit$$inlined$map$2$$2$$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new BikeCommunicationListener$doInit$$inlined$map$2$$2$$1(this, var2);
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
            CommunicationState it = (CommunicationState)valuex;
            int $i$a$$map$BikeCommunicationListener$doInit$showPopup$1 = 0;
            Pair var10001 = TuplesKt.to(it, Boxing.boxBoolean(it.isConnecteButNotReadOut()));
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
