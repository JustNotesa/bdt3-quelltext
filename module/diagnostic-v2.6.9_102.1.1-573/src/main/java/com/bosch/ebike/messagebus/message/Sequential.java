package com.bosch.ebike.messagebus.message;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001b\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u00f8\u0001\u0003\u0082\u0002\u0015\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001\u00a8\u0006\u0006\u00c0\u0006\u0001",
   d2 = {
         "Lcom/bosch/ebike/messagebus/message/Sequential;",
         "Lcom/bosch/ebike/messagebus/message/Message;",
         "sequenceNumber",
         "Lkotlin/UByte;",
         "getSequenceNumber-w2LRezQ",
         "()B",
         "MessageBus"
   }
)
public interface Sequential extends Message {
   byte getSequenceNumber$w2LRezQ();
}
