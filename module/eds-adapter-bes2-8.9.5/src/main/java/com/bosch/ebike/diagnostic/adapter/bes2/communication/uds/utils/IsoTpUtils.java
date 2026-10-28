package com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.utils;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class IsoTpUtils {
   private static final Logger LOGGER = LoggerFactory.getLogger(IsoTpUtils.class);
   public static final short BUI_TX_CAN_ID = 58;
   private static final short BUI_RX_CAN_ID = 61;
   private static final short BCT_TX_CAN_ID = 152;
   private static final short BCT_RX_CAN_ID = 153;

   private IsoTpUtils() {
   }

   public static boolean isFirstFrame(byte[] hidBuffer) {
      return hidBuffer != null && hidBuffer.length > 4
         ? checkBit(hidBuffer[4], 4) != 0 && checkBit(hidBuffer[4], 5) == 0 && checkBit(hidBuffer[4], 6) == 0 && checkBit(hidBuffer[4], 7) == 0
         : false;
   }

   public static boolean isFlowControlFrame(byte[] hidBuffer) {
      return hidBuffer != null && hidBuffer.length > 4 ? hidBuffer[4] == 48 || hidBuffer[4] == 49 || hidBuffer[4] == 50 : false;
   }

   public static int getDataLengthFromFirstFrame(byte[] hidBuffer) {
      if (isFirstFrame(hidBuffer)) {
         int b1 = hidBuffer[5] & 255;
         int b2 = hidBuffer[4] & 255;
         int b3 = b2 & 15;
         int b4 = b3 << 8;
         return b1 + b4;
      } else {
         return 0;
      }
   }

   public static boolean isFromCanId(short canId, byte[] hidBuffer) {
      return hidBuffer != null && hidBuffer.length > 2 ? getShortFromByteArray(hidBuffer, 1) == canId : false;
   }

   private static int checkBit(byte in, int bitPos) {
      return in & 0xFF & 1 << bitPos;
   }

   public static void putShortInByteArray(short value, byte[] array, int offset) {
      ByteBuffer bBuffer = ByteBuffer.allocate(2);
      bBuffer.order(ByteOrder.BIG_ENDIAN);
      bBuffer.putShort(value);
      array[offset] = bBuffer.get(0);
      array[offset + 1] = bBuffer.get(1);
   }

   public static short getShortFromByteArray(byte[] array, int offset) {
      ByteBuffer bBuffer = ByteBuffer.allocate(2);
      bBuffer.order(ByteOrder.BIG_ENDIAN);
      bBuffer.put(array[offset]);
      bBuffer.put(array[offset + 1]);
      return bBuffer.getShort(0);
   }

   public static boolean isHidDevice(short canId) {
      return canId == 58 || canId == 61 || canId == 152 || canId == 153;
   }

   public static int getResponseLengthFromHidResponse(byte[] hidResponse) {
      if (hidResponse == null || hidResponse.length < 5) {
         return 0;
      }

      if (isHidDevice((short)(hidResponse[2] & 0xFF))) {
         return hidResponse[4];
      }

      if (hidResponse[4] < 16) {
         return hidResponse[4];
      }

      if (hidResponse[4] < 32) {
         return 8;
      }

      if (hidResponse[4] < 48) {
         return 8;
      }

      if (hidResponse[4] < 64) {
         return 3;
      }

      LOGGER.warn("Unexpected CAN response frame type {} received, return this value.", hidResponse[4]);
      return hidResponse[4];
   }
}
