package com.bosch.ebike.messagebus.tracking;

import com.bosch.ebike.messagebus.constants.ResponseMessageStatusCode;
import com.bosch.ebike.messagebus.internal.Address;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/messagebus/tracking/NoOpRequestTracker;",
         "Lcom/bosch/ebike/messagebus/tracking/RequestTracker;",
         "()V",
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
public final class NoOpRequestTracker implements RequestTracker {
   @Override
   public void opened(@NotNull Address datapoint) {
      Intrinsics.checkNotNullParameter(datapoint, "datapoint");
   }

   @Override
   public void closed(@NotNull Address datapoint, @NotNull ResponseMessageStatusCode statusCode) {
      Intrinsics.checkNotNullParameter(datapoint, "datapoint");
      Intrinsics.checkNotNullParameter(statusCode, "statusCode");
   }
}
