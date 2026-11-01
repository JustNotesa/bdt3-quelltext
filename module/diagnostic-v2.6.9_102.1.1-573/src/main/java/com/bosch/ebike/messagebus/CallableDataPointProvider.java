package com.bosch.ebike.messagebus;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00020\u0003J\u001f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u0006\u001a\u00028\u0000H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0007\u00f8\u0001\u0001\u0082\u0002\n\n\u0002\b\u0019\n\u0004\b!0\u0001\u00a8\u0006\b\u00c0\u0006\u0001",
   d2 = {
         "Lcom/bosch/ebike/messagebus/CallableDataPointProvider;",
         "A",
         "R",
         "Lcom/bosch/ebike/messagebus/DataPointProvider;",
         "onInvoke",
         "Lcom/bosch/ebike/messagebus/InvocationResult;",
         "argument",
         "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "MessageBus"
   }
)
public interface CallableDataPointProvider<A, R> extends DataPointProvider<R> {
   @Nullable
   Object onInvoke(A argument, @NotNull Continuation<? super InvocationResult<R>> $completion);
}
