package com.bosch.ebike.messagebus.tracking;

import com.bosch.ebike.messagebus.constants.ResponseMessageStatusCode;
import com.bosch.ebike.messagebus.internal.Address;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001\u00a8\u0006\t\u00c0\u0006\u0001",
   d2 = {
         "Lcom/bosch/ebike/messagebus/tracking/RequestTracker;",
         "",
         "closed",
         "",
         "datapoint",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "statusCode",
         "Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
         "opened",
         "MessageBus"
   }
)
public interface RequestTracker {
   void opened(@NotNull Address datapoint);

   void closed(@NotNull Address datapoint, @NotNull ResponseMessageStatusCode statusCode);
}
