package com.bosch.ebike.diagnostic.communication.bct.bes3.error;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctGeneralStatus;",
         "",
         "(Ljava/lang/String;I)V",
         "OK",
         "HEADER_ERROR",
         "SIZE_ERROR",
         "COMMAND_NOT_IMPLEMENTED",
         "LAST_COMMAND_STILL_IN_PROGRESS",
         "COMMAND_REFUSED",
         "COMMAND_NOT_DEFINED",
         "COMMAND_FAILED",
         "STUCK_IN_LAST_COMMAND",
         "UNKNOWN_HW_STATUS",
         "eds-communication-bct"
   }
)
public enum Bes3BctGeneralStatus {
   OK,
   HEADER_ERROR,
   SIZE_ERROR,
   COMMAND_NOT_IMPLEMENTED,
   LAST_COMMAND_STILL_IN_PROGRESS,
   COMMAND_REFUSED,
   COMMAND_NOT_DEFINED,
   COMMAND_FAILED,
   STUCK_IN_LAST_COMMAND,
   UNKNOWN_HW_STATUS;

   private static final Bes3BctGeneralStatus[] $VALUES = $values();

   private static final Bes3BctGeneralStatus[] $values() {
      return new Bes3BctGeneralStatus[]{
         OK,
         HEADER_ERROR,
         SIZE_ERROR,
         COMMAND_NOT_IMPLEMENTED,
         LAST_COMMAND_STILL_IN_PROGRESS,
         COMMAND_REFUSED,
         COMMAND_NOT_DEFINED,
         COMMAND_FAILED,
         STUCK_IN_LAST_COMMAND,
         UNKNOWN_HW_STATUS
      };
   }
}
