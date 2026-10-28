package com.bosch.ebike.diagnostic.base.domain.service.systeminformation.utils;

public class DisplayRangeLimits {
   private final int fieldRateVerticalMinHz;
   private final int fieldRateVerticalMaxHz;
   private final int fieldRateHorizontalMinHz;
   private final int fieldRateHorizontalMaxHz;
   private final int maxClockMhz;

   public DisplayRangeLimits(byte[] descriptor) {
      this.fieldRateVerticalMinHz = descriptor[5];
      this.fieldRateVerticalMaxHz = descriptor[6];
      this.fieldRateHorizontalMinHz = descriptor[7];
      this.fieldRateHorizontalMaxHz = descriptor[8];
      this.maxClockMhz = descriptor[9] * 10;
   }

   public int getFieldRateVerticalMinHz() {
      return this.fieldRateVerticalMinHz;
   }

   public int getFieldRateVerticalMaxHz() {
      return this.fieldRateVerticalMaxHz;
   }

   public int getFieldRateHorizontalMinHz() {
      return this.fieldRateHorizontalMinHz;
   }

   public int getFieldRateHorizontalMaxHz() {
      return this.fieldRateHorizontalMaxHz;
   }

   public int getMaxClockMhz() {
      return this.maxClockMhz;
   }
}
