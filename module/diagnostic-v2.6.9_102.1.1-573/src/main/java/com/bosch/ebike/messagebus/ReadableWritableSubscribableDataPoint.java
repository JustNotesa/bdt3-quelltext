package com.bosch.ebike.messagebus;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001\u00a8\u0006\u0005\u00c0\u0006\u0001",
   d2 = {
         "Lcom/bosch/ebike/messagebus/ReadableWritableSubscribableDataPoint;",
         "T",
         "Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
         "Lcom/bosch/ebike/messagebus/WritableDataPoint;",
         "Lcom/bosch/ebike/messagebus/SubscribableDataPoint;",
         "MessageBus"
   }
)
public interface ReadableWritableSubscribableDataPoint<T> extends ReadableDataPoint<T>, WritableDataPoint<T>, SubscribableDataPoint<T> {
}
