package com.bosch.ebike.diagnostic.feature.bikeupdate.impl;

import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.Bes3BikeUpdate;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DebugMetadata(
   f = "BikeUpdateServiceBes3.kt",
   l = 216,
   i = {},
   s = {},
   n = {},
   m = "invokeSuspend",
   c = "com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateServiceBes3$overallProgress$$inlined$flatMapLatest$1"
)
@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0005\u001a\u0002H\u0002H\u008a@\u00a8\u0006\u0006",
   d2 = {"<anonymous>", "", "T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}
)
public final class BikeUpdateServiceBes3$overallProgress$$inlined$flatMapLatest$1
   extends SuspendLambda
   implements Function3<FlowCollector<? super Pair<? extends BikeUpdateResult, ? extends Double>>, Bes3BikeUpdate, Continuation<? super Unit>, Object> {
   int label;
   private Object L$0;
   Object L$1;
   final BikeUpdateServiceBes3 this$0;

   public BikeUpdateServiceBes3$overallProgress$$inlined$flatMapLatest$1(Continuation $completion, BikeUpdateServiceBes3 var2) {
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
            Flow var10000;
            label17: {
               ResultKt.throwOnFailure($result);
               FlowCollector $this$transformLatest = (FlowCollector)this.L$0;
               Object it = this.L$1;
               var5 = $this$transformLatest;
               Bes3BikeUpdate itx = (Bes3BikeUpdate)it;
               int $i$a$$flatMapLatest$BikeUpdateServiceBes3$overallProgress$1 = 0;
               if (itx != null) {
                  Bes3BikeUpdate bes3BikeUpdate = itx;
                  int $i$a$$let$BikeUpdateServiceBes3$overallProgress$1$1 = 0;
                  Flow state = FlowKt.callbackFlow(new BikeUpdateServiceBes3.overallProgress$1$1$state$1(bes3BikeUpdate, this.this$0, null));
                  Flow progress = FlowKt.callbackFlow(new BikeUpdateServiceBes3.overallProgress$1$1$progress$1(bes3BikeUpdate, this.this$0, null));
                  var10000 = FlowKt.combine(state, progress, BikeUpdateServiceBes3.overallProgress$1$1$2.INSTANCE);
                  if (var10000 != null) {
                     break label17;
                  }
               }

               var10000 = FlowKt.flowOf(TuplesKt.to(null, Boxing.boxDouble(0.0)));
            }

            Continuation var10002 = this;
            this.label = 1;
            if (FlowKt.emitAll(var5, var10000, var10002) == var2) {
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
   public final Object invoke(
      @NotNull FlowCollector<? super Pair<? extends BikeUpdateResult, ? extends Double>> p1, Object p2, @Nullable Continuation<? super Unit> p3
   ) {
      BikeUpdateServiceBes3$overallProgress$$inlined$flatMapLatest$1 var4 = new BikeUpdateServiceBes3$overallProgress$$inlined$flatMapLatest$1(p3, this.this$0);
      var4.L$0 = p1;
      var4.L$1 = p2;
      return var4.invokeSuspend(Unit.INSTANCE);
   }
}
