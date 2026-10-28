package com.bosch.ebike.diagnostic.base.domain.framework.util;

import java.util.zip.Checksum;

public class Crc16 implements Checksum {
   protected static final int POLYNOM = 4129;
   protected static final int INITIAL_VALUE = 65535;
   protected static final int SHORT_MASK = 65535;
   protected int currentChecksum = 65535;

   protected static short mask(int value) {
      return (short)(value & 65535);
   }

   public static short crc16(byte[] data) {
      Crc16 crc16 = new Crc16();
      crc16.update(data);
      return (short)crc16.getValue();
   }

   @Override
   public void update(int b) {
      b &= 255;
      this.currentChecksum ^= b << 8;

      for (int i = 0; i < 8; i++) {
         if ((this.currentChecksum & 32768) != 0) {
            this.currentChecksum = this.currentChecksum << 1 ^ 4129;
         } else {
            this.currentChecksum <<= 1;
         }
      }
   }

   @Override
   public void update(byte[] b, int off, int len) {
      for (int i = off; i < len; i++) {
         this.update(b[i]);
      }
   }

   @Override
   public long getValue() {
      return mask(this.currentChecksum);
   }

   @Override
   public void reset() {
      this.currentChecksum = 65535;
   }
}
