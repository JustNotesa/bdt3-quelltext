package com.bosch.ebike.messagebus;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002J\u0019\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006\u00f8\u0001\u0001\u0082\u0002\n\n\u0002\b\u0019\n\u0004\b!0\u0001\u00a8\u0006\u0007\u00c0\u0006\u0001",
   d2 = {
         "Lcom/bosch/ebike/messagebus/WritableDataPointProvider;",
         "T",
         "Lcom/bosch/ebike/messagebus/DataPointProvider;",
         "onWrite",
         "",
         "value",
         "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "MessageBus"
   }
)
public interface WritableDataPointProvider<T> extends DataPointProvider<T> {
   @Nullable
   Object onWrite(T value, @NotNull Continuation<? super Boolean> $completion);
}
