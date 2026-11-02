package com.bosch.ebike.diagnostic.common.bus.legacy;

import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Event;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DebugMetadata(
   f = "BusFlow.kt",
   l = 43,
   i = {},
   s = {},
   n = {},
   m = "invokeSuspend",
   c = "com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt$busFlow$2$1$1"
)
@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@",
   d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}
)
// Original verschachtelt (BusFlowKt$busFlow$2$$1$$1); in Java nicht als gleichnamige innere Klasse von $1 möglich
final class BusFlowKt$busFlow$2$$1$$1<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
   int label;
   final ProducerScope<T> $$this$callbackFlow;
   final T $dpVal;

   BusFlowKt$busFlow$2$$1$$1(ProducerScope $$this$callbackFlow, Object $dpVal, Continuation $completion) {
      super(2, $completion);
      this.$$this$callbackFlow = $$this$callbackFlow;
      this.$dpVal = (T)$dpVal;
   }

   @Nullable
   @Override
   public final Object invokeSuspend(@NotNull Object $result) {
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            ProducerScope producerScope = this.$$this$callbackFlow;
            Object dpValue = this.$dpVal;
            Continuation continuation = this;
            this.label = 1;
            if (producerScope.send(dpValue, continuation) == suspended) {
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
   public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
      return new BusFlowKt$busFlow$2$$1$$1(this.$$this$callbackFlow, this.$dpVal, $completion);
   }

   @Nullable
   public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
      return ((BusFlowKt$busFlow$2$$1$$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
   }
}
