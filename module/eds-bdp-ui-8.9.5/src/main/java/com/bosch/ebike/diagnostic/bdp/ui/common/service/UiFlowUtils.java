package com.bosch.ebike.diagnostic.bdp.ui.common.service;

import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\tJ\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u0002H\u00050\u000bH\u0007\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/service/UiFlowUtils;",
         "",
         "()V",
         "getNotNullConflatedFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "T",
         "uiParticipantMixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "dataPoint",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "asFlow",
         "Ljavafx/beans/value/ObservableValue;",
         "eds-bdp-ui"
   }
)
public final class UiFlowUtils {
   @NotNull
   public static final UiFlowUtils INSTANCE = new UiFlowUtils();

   private UiFlowUtils() {
   }

   @NotNull
   public final <T> Flow<T> getNotNullConflatedFlow(@NotNull UiParticipantMixin uiParticipantMixin, @NotNull DataPoint<T> dataPoint) {
      Intrinsics.checkNotNullParameter(uiParticipantMixin, "uiParticipantMixin");
      Intrinsics.checkNotNullParameter(dataPoint, "dataPoint");
      return FlowKt.conflate(FlowKt.filterNotNull(BusFlowKt.busFlow(uiParticipantMixin.getBus(), dataPoint)));
   }

   @ExperimentalCoroutinesApi
   @NotNull
   public final <T> Flow<T> asFlow(@NotNull ObservableValue<T> $this$asFlow) {
      Intrinsics.checkNotNullParameter($this$asFlow, "<this>");
      return FlowKt.conflate(
         FlowKt.callbackFlow(
            (Function2)(Object)(new UiFlowUtils.asFlow$1<>($this$asFlow, null))
         )
      );
   }

   @DebugMetadata(
      f = "UiFlowUtils.kt",
      l = {51, 52},
      i = {0, 0},
      s = {"L$0", "L$1"},
      n = {"$this$callbackFlow", "listener"},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.common.service.UiFlowUtils$asFlow$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/channels/ProducerScope;"}
   )
   static final class asFlow$1<T> extends SuspendLambda implements Function2<ProducerScope<? super T>, Continuation<? super Unit>, Object> {
      Object L$1;
      int label;
      private Object L$0;
      final ObservableValue<T> $this_asFlow;

      asFlow$1(ObservableValue $receiver, Continuation $completion) {
         super(2, $completion);
         this.$this_asFlow = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         ProducerScope $this$callbackFlow;
         ChangeListener listener;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               $this$callbackFlow = (ProducerScope)this.L$0;
               ProducerScope $scope = $this$callbackFlow;
               listener = (observable, oldValue, newValue) -> invokeSuspend$lambda$0($scope, observable, oldValue, newValue);
               this.$this_asFlow.addListener(listener);
               Object value = this.$this_asFlow.getValue();
               Continuation sendContinuation = this;
               this.L$0 = $this$callbackFlow;
               this.L$1 = listener;
               this.label = 1;
               if ($this$callbackFlow.send(value, sendContinuation) == suspended) {
                  return suspended;
               }
               break;
            case 1:
               listener = (ChangeListener)this.L$1;
               $this$callbackFlow = (ProducerScope)this.L$0;
               ResultKt.throwOnFailure($result);
               break;
            case 2:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Function0 awaitCloseAction = new UiFlowUtils.asFlow$1.$1(this.$this_asFlow, listener);
         Continuation awaitCloseContinuation = this;
         this.L$0 = null;
         this.L$1 = null;
         this.label = 2;
         return ProduceKt.awaitClose($this$callbackFlow, awaitCloseAction, awaitCloseContinuation) == suspended ? suspended : Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         UiFlowUtils.asFlow$1 continuation = new UiFlowUtils.asFlow$1(this.$this_asFlow, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull ProducerScope<? super T> p1, @Nullable Continuation<? super Unit> p2) {
         return ((UiFlowUtils.asFlow$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      private static final void invokeSuspend$lambda$0(ProducerScope $$this$callbackFlow, ObservableValue observable, Object oldValue, Object newValue) {
         KotlinBruecke.ProducerScope_trySend$JP2dKIU($$this$callbackFlow, newValue);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n\u00a2\u0006\u0002\b\u0003",
         d2 = {"<anonymous>", "", "T", "invoke"}
      )
      static final class $1<T> extends Lambda<Unit> implements Function0<Unit> {
         final ObservableValue<T> $this_asFlow;
         final ChangeListener<T> $listener;

         $1(ObservableValue $receiver, ChangeListener $listener) {
            super(0);
            this.$this_asFlow = $receiver;
            this.$listener = $listener;
         }

         // Kotlin: void invoke() + Bruecke Object invoke(); in Java zusammengefasst
         public final Unit invoke() {
            this.$this_asFlow.removeListener(this.$listener);
            return Unit.INSTANCE;
         }
      }
   }
}
