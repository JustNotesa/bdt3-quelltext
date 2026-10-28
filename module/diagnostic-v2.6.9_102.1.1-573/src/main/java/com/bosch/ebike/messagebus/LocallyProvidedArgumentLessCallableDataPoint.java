package com.bosch.ebike.messagebus;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002J4\u0010\u0003\u001a\u00020\u00042\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006H\u0016\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\n\u00f8\u0001\u0001\u0082\u0002\n\n\u0002\b\u0019\n\u0004\b!0\u0001\u00a8\u0006\u000b\u00c0\u0006\u0001",
   d2 = {
         "Lcom/bosch/ebike/messagebus/LocallyProvidedArgumentLessCallableDataPoint;",
         "T",
         "Lcom/bosch/ebike/messagebus/ArgumentLessCallableDataPoint;",
         "setCallback",
         "",
         "callback",
         "Lkotlin/Function1;",
         "Lkotlin/coroutines/Continuation;",
         "Lcom/bosch/ebike/messagebus/InvocationResult;",
         "",
         "(Lkotlin/jvm/functions/Function1;)V",
         "MessageBus"
   }
)
public interface LocallyProvidedArgumentLessCallableDataPoint<T> extends ArgumentLessCallableDataPoint<T> {
   default void setCallback(@NotNull Function1<? super Continuation<? super InvocationResult<T>>, ? extends Object> callback) {
      Intrinsics.checkNotNullParameter(callback, "callback");
      this.getAppGateway().registerProvider$MessageBus(this, new LocallyProvidedArgumentLessCallableDataPoint.setCallback$1<>(callback));
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0007",
      d2 = {
            "com/bosch/ebike/messagebus/LocallyProvidedArgumentLessCallableDataPoint$setCallback$1",
            "Lcom/bosch/ebike/messagebus/CallableDataPointProvider;",
            "",
            "onInvoke",
            "Lcom/bosch/ebike/messagebus/InvocationResult;",
            "argument",
            "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
            "MessageBus"
      }
   )
   final class setCallback$1<T> implements CallableDataPointProvider<Unit, T> {
      final Function1<Continuation<? super InvocationResult<T>>, Object> $callback;

      setCallback$1(Function1<? super Continuation<? super InvocationResult<T>>, ? extends Object> $callback) {
         this.$callback = $callback;
      }

      @Nullable
      public Object onInvoke(@Nullable Unit argument, @NotNull Continuation<? super InvocationResult<T>> $completion) {
         return this.$callback.invoke($completion);
      }
   }
}
