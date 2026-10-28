package com.bosch.ebike.diagnostic.feature.bikecommunication;

import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.BikeInformationService;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DebugMetadata(
   f = "BikeCommunicationStateService.kt",
   l = 216,
   i = {},
   s = {},
   n = {},
   m = "invokeSuspend",
   c = "com.bosch.ebike.diagnostic.feature.bikecommunication.BikeCommunicationStateService$special$$inlined$flatMapLatest$1"
)
@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0005\u001a\u0002H\u0002H\u008a@\u00a8\u0006\u0006",
   d2 = {"<anonymous>", "", "T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}
)
public final class BikeCommunicationStateService$special$$inlined$flatMapLatest$1
   extends SuspendLambda
   implements Function3<FlowCollector<? super CommunicationState>, BikeGeneration, Continuation<? super Unit>, Object> {
   int label;
   private Object L$0;
   Object L$1;
   final BikeCommunicationStateService this$0;

   public BikeCommunicationStateService$special$$inlined$flatMapLatest$1(Continuation $completion, BikeCommunicationStateService var2) {
      super(3, $completion);
      this.this$0 = var2;
   }

   @Nullable
   @Override
   public final Object invokeSuspend(@NotNull Object $result) {
      Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
         case 0:
            FlowCollector var5;
            Flow var10;
            label17: {
               ResultKt.throwOnFailure($result);
               FlowCollector $this$transformLatest = (FlowCollector)this.L$0;
               Object it = this.L$1;
               var5 = $this$transformLatest;
               BikeGeneration itx = (BikeGeneration)it;
               int $i$a$$flatMapLatest$BikeCommunicationStateService$communicationState$1 = 0;
               BikeInformationService var10000 = BikeCommunicationStateService.access$getImpl(this.this$0, itx);
               if (var10000 != null) {
                  BikeInformationService itxx = var10000;
                  int $i$a$$let$BikeCommunicationStateService$communicationState$1$1 = 0;
                  var10 = FlowKt.combine(
                     itxx.getBikeConnected(),
                     itxx.getOpenRequestCount(),
                     itxx.getReadingOutOther(),
                     BikeCommunicationStateService.communicationState$1$1$2.INSTANCE
                  );
                  if (var10 != null) {
                     break label17;
                  }
               }

               var10 = FlowKt.flowOf(new CommunicationState(false, 0, false));
            }

            Continuation var10002 = this;
            this.label = 1;
            if (FlowKt.emitAll(var5, var10, var10002) == var2) {
               return var2;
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

   @Nullable
   public final Object invoke(@NotNull FlowCollector<? super CommunicationState> p1, Object p2, @Nullable Continuation<? super Unit> p3) {
      BikeCommunicationStateService$special$$inlined$flatMapLatest$1 var4 = new BikeCommunicationStateService$special$$inlined$flatMapLatest$1(p3, this.this$0);
      var4.L$0 = p1;
      var4.L$1 = p2;
      return var4.invokeSuspend(Unit.INSTANCE);
   }
}
