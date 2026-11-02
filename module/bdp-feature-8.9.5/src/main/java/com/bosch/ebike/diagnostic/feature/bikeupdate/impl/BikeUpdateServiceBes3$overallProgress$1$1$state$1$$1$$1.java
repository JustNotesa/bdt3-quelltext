package com.bosch.ebike.diagnostic.feature.bikeupdate.impl;

import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

// Im Original-Bytecode: innere Klasse von BikeUpdateServiceBes3$overallProgress$1$1$state$1$1.
// Java verbietet gleichnamige Verschachtelung ($1 in $1), daher als Top-Level-Klasse
// mit demselben Binärnamen (Projekt-Muster, siehe z.B. ServiceInspectionSourceBes3$special$$inlined$map$1$$2$$1).
@DebugMetadata(
   f = "BikeUpdateServiceBes3.kt",
   l = 96,
   i = {},
   s = {},
   n = {},
   m = "invokeSuspend",
   c = "com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateServiceBes3$overallProgress$1$1$state$1$1$1"
)
@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
   d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
)
final class BikeUpdateServiceBes3$overallProgress$1$1$state$1$$1$$1
   extends SuspendLambda
   implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
   int label;
   final ProducerScope<BikeUpdateResult> $$this$callbackFlow;

   BikeUpdateServiceBes3$overallProgress$1$1$state$1$$1$$1(ProducerScope $$this$callbackFlow, Continuation $completion) {
      super(2, $completion);
      this.$$this$callbackFlow = $$this$callbackFlow;
   }

   @Nullable
   @Override
   public final Object invokeSuspend(@NotNull Object $result) {
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            ProducerScope producerScope = this.$$this$callbackFlow;
            BikeUpdateResult updateResult = new BikeUpdateResult(BikeUpdateResult.BikeUpdateFinishedReason.ALL_OK, null, 2, null);
            Continuation continuation = this;
            this.label = 1;
            if (producerScope.send(updateResult, continuation) == suspended) {
               return suspended;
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

   @NotNull
   @Override
   public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
      return (Continuation<Unit>)(Object)new BikeUpdateServiceBes3$overallProgress$1$1$state$1$$1$$1(this.$$this$callbackFlow, $completion);
   }

   @Nullable
   public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
      return ((BikeUpdateServiceBes3$overallProgress$1$1$state$1$$1$$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
   }
}
