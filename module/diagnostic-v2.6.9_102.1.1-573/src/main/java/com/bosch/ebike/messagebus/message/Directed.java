package com.bosch.ebike.messagebus.message;

import com.bosch.ebike.messagebus.internal.Address;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001\u00a8\u0006\u0006\u00c0\u0006\u0001",
   d2 = {
         "Lcom/bosch/ebike/messagebus/message/Directed;",
         "Lcom/bosch/ebike/messagebus/message/Message;",
         "destination",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "getDestination",
         "()Lcom/bosch/ebike/messagebus/internal/Address;",
         "MessageBus"
   }
)
public interface Directed extends Message {
   @NotNull
   Address getDestination();
}
