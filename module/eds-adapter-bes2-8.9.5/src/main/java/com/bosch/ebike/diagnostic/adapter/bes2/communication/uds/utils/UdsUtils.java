package com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.utils;

import java.util.concurrent.locks.LockSupport;

public class UdsUtils {
   private static final byte NR_VALUE = 127;
   private static final byte PR_OFFSET = 64;

   private UdsUtils() {
   }

   public static boolean isPendingResponse(byte[] response) {
      return response != null && response.length > 2 && response[0] == 127 && response[2] == 120;
   }

   public static boolean isMatchingResponse(byte[] request, byte[] response) {
      if (isPduValid(request) && isPduValid(response)) {
         byte[] expected = response[0] == 127 ? getExpectedNegativeResponseHeader(request) : getExpectedPositiveResponseHeader(request);
         if (response.length < expected.length) {
            return false;
         }

         for (int n = 0; n < expected.length; n++) {
            if (response[n] != expected[n]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean handleFlowControlFrame(byte[] fcFrame) {
      boolean result = false;
      if (fcFrame != null && fcFrame.length > 1) {
         switch (fcFrame[0]) {
            case 48:
               result = true;
               break;
            case 49:
               waitNanoSeconds(25000000L);
               result = true;
            case 50:
         }
      }

      return result;
   }

   public static void waitNanoSeconds(long nanos) {
      if (nanos > 0L) {
         LockSupport.parkNanos(nanos);
      }
   }

   public static void waitMilliSeconds(long millis) {
      LockSupport.parkNanos(millis * 1000000L);
   }

   private static boolean isPduValid(byte[] pdu) {
      return pdu != null && pdu.length > 0;
   }

   private static byte[] getExpectedPositiveResponseHeader(byte[] txPdu) {
      return switch (txPdu[0]) {
         case -123, 16, 17, 39, 40, 62 -> getTwoByteResponse(txPdu);
         case 34, 46 -> getThreeByteResponse(txPdu);
         case 47, 49 -> getFourByteResponse(txPdu);
         default -> new byte[]{(byte)(txPdu[0] + 64)};
      };
   }

   private static byte[] getTwoByteResponse(byte[] txPdu) {
      return txPdu.length > 1 ? new byte[]{(byte)(txPdu[0] + 64), txPdu[1]} : new byte[]{(byte)(txPdu[0] + 64)};
   }

   private static byte[] getThreeByteResponse(byte[] txPdu) {
      return txPdu.length > 2 ? new byte[]{(byte)(txPdu[0] + 64), txPdu[1], txPdu[2]} : new byte[]{(byte)(txPdu[0] + 64)};
   }

   private static byte[] getFourByteResponse(byte[] txPdu) {
      return txPdu.length > 3 ? new byte[]{(byte)(txPdu[0] + 64), txPdu[1], txPdu[2], txPdu[3]} : new byte[]{(byte)(txPdu[0] + 64)};
   }

   private static byte[] getExpectedNegativeResponseHeader(byte[] txPdu) {
      return new byte[]{127, txPdu[0]};
   }
}
