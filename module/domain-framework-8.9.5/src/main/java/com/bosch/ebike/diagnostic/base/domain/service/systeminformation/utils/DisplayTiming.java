package com.bosch.ebike.diagnostic.base.domain.service.systeminformation.utils;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

public class DisplayTiming {
   private final int clockMhz;
   private final int pixelsHorizontal;
   private final int pixelsVertical;

   public DisplayTiming(byte[] descriptor) {
      this.clockMhz = ByteBuffer.wrap(Arrays.copyOfRange(descriptor, 0, 2)).order(ByteOrder.LITTLE_ENDIAN).getShort() / 100;
      this.pixelsHorizontal = (descriptor[2] & 255) + ((descriptor[4] & 240) << 4);
      this.pixelsVertical = (descriptor[5] & 255) + ((descriptor[7] & 240) << 4);
   }

   public int getClockMhz() {
      return this.clockMhz;
   }

   public int getPixelsHorizontal() {
      return this.pixelsHorizontal;
   }

   public int getPixelsVertical() {
      return this.pixelsVertical;
   }
}
