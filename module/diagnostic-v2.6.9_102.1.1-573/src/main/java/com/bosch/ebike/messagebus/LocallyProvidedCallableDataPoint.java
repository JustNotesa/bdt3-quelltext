package com.bosch.ebike.messagebus;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003J:\u0010\u0004\u001a\u00020\u00052(\u0010\u0006\u001a$\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007H\u0016\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000b\u00f8\u0001\u0001\u0082\u0002\n\n\u0002\b\u0019\n\u0004\b!0\u0001\u00a8\u0006\f\u00c0\u0006\u0001",
   d2 = {
         "Lcom/bosch/ebike/messagebus/LocallyProvidedCallableDataPoint;",
         "A",
         "R",
         "Lcom/bosch/ebike/messagebus/CallableDataPoint;",
         "setCallback",
         "",
         "callback",
         "Lkotlin/Function2;",
         "Lkotlin/coroutines/Continuation;",
         "Lcom/bosch/ebike/messagebus/InvocationResult;",
         "",
         "(Lkotlin/jvm/functions/Function2;)V",
         "MessageBus"
   }
)
public interface LocallyProvidedCallableDataPoint<A, R> extends CallableDataPoint<A, R> {
   default void setCallback(@NotNull Function2<? super A, ? super Continuation<? super InvocationResult<R>>, ? extends Object> callback) {
      Intrinsics.checkNotNullParameter(callback, "callback");
      this.getAppGateway()
         .registerProvider$MessageBus((DataPoint<R>)this, (DataPointProvider<R>)(new LocallyProvidedCallableDataPoint.setCallback$1<>(callback)));
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u001f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0006",
      d2 = {
            "com/bosch/ebike/messagebus/LocallyProvidedCallableDataPoint$setCallback$1",
            "Lcom/bosch/ebike/messagebus/CallableDataPointProvider;",
            "onInvoke",
            "Lcom/bosch/ebike/messagebus/InvocationResult;",
            "argument",
            "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
            "MessageBus"
      }
   )
   final class setCallback$1<A, R> implements CallableDataPointProvider<A, R> {
      final Function2<A, Continuation<? super InvocationResult<R>>, Object> $callback;

      setCallback$1(Function2<? super A, ? super Continuation<? super InvocationResult<R>>, ? extends Object> $callback) {
         this.$callback = $callback;
      }

      @Nullable
      @Override
      public Object onInvoke(A argument, @NotNull Continuation<? super InvocationResult<R>> $completion) {
         return this.$callback.invoke((A)argument, $completion);
      }
   }
}
