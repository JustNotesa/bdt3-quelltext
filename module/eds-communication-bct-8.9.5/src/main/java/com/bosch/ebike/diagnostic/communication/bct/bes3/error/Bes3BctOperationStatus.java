package com.bosch.ebike.diagnostic.communication.bct.bes3.error;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctOperationStatus;",
         "",
         "(Ljava/lang/String;I)V",
         "READY",
         "MEASUREMENT_RUNNING",
         "MEASUREMENT_INTERRUPTED",
         "MEASUREMENT_FINISHED",
         "MEASUREMENT_ERROR",
         "DISCHARGE_RUNNING",
         "DISCHARGE_INTERRUPTED",
         "DISCHARGE_FINISHED",
         "DISCHARGE_ERROR",
         "BATTERY_DATA_QUERY_RUNNING",
         "BATTERY_DATA_QUERY_FINISHED",
         "BATTERY_DATA_QUERY_ERROR",
         "EOL_MODE",
         "UNKNOWN_HW_ERROR",
         "eds-communication-bct"
   }
)
public enum Bes3BctOperationStatus {
   READY,
   MEASUREMENT_RUNNING,
   MEASUREMENT_INTERRUPTED,
   MEASUREMENT_FINISHED,
   MEASUREMENT_ERROR,
   DISCHARGE_RUNNING,
   DISCHARGE_INTERRUPTED,
   DISCHARGE_FINISHED,
   DISCHARGE_ERROR,
   BATTERY_DATA_QUERY_RUNNING,
   BATTERY_DATA_QUERY_FINISHED,
   BATTERY_DATA_QUERY_ERROR,
   EOL_MODE,
   UNKNOWN_HW_ERROR;

   private static final Bes3BctOperationStatus[] $VALUES = $values();

   private static final Bes3BctOperationStatus[] $values() {
      return new Bes3BctOperationStatus[]{
         READY,
         MEASUREMENT_RUNNING,
         MEASUREMENT_INTERRUPTED,
         MEASUREMENT_FINISHED,
         MEASUREMENT_ERROR,
         DISCHARGE_RUNNING,
         DISCHARGE_INTERRUPTED,
         DISCHARGE_FINISHED,
         DISCHARGE_ERROR,
         BATTERY_DATA_QUERY_RUNNING,
         BATTERY_DATA_QUERY_FINISHED,
         BATTERY_DATA_QUERY_ERROR,
         EOL_MODE,
         UNKNOWN_HW_ERROR
      };
   }
}
