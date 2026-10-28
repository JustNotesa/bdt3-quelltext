package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds;

public enum BuiDevice {
   NONE((short)0, 0),
   BUI21X_FBL((short)385, 3000),
   BUI21X_APP((short)386, 300),
   BUI25X_FBL((short)340, 3000),
   BUI25X_APP((short)341, 300),
   BUI270_FBL((short)342, 3000),
   BUI270_APP((short)343, 300),
   BUI270_STO((short)373, 3000),
   BUI275_FBL((short)390, 3000),
   BUI275_APP((short)392, 300),
   BUI275_STO((short)391, 3000),
   BUI330_FBL((short)402, 3000),
   BUI330_APP((short)403, 300),
   BUI350_FBL((short)420, 3000),
   BUI350_APP((short)419, 600),
   COBI_EAIR_FBL((short)441, 3000),
   COBI_EAIR_APP((short)440, 300),
   BCT_FBL((short)395, 3000),
   BCT_APP((short)396, 500);

   private final short pid;
   private final short vid;
   private final int timeoutUsb;

   BuiDevice(short pid, int timeout) {
      this.pid = pid;
      this.vid = 4236;
      this.timeoutUsb = timeout;
   }

   public short getPid() {
      return this.pid;
   }

   public short getVid() {
      return this.vid;
   }

   public int getTimeoutUsb() {
      return this.timeoutUsb;
   }

   public static BuiDevice fromPid(short pid) {
      for (BuiDevice value : values()) {
         if (value.getPid() == pid) {
            return value;
         }
      }

      return NONE;
   }

   public boolean isBuiInApplicationMode() {
      return this.name().startsWith("BUI") && this.name().endsWith("APP");
   }

   public boolean isNyon() {
      return this == BUI270_APP || this == BUI275_APP;
   }

   public boolean isBui35x() {
      return this == BUI350_APP;
   }

   public boolean isApplicationMode() {
      return this.name().endsWith("APP");
   }

   public boolean isBootloaderMode() {
      return this.name().endsWith("FBL");
   }
}
