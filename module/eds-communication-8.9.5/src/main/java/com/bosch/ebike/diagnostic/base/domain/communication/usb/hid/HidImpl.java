package com.bosch.ebike.diagnostic.base.domain.communication.usb.hid;

import org.hid4java.jna.HidApi;
import org.hid4java.jna.HidDeviceInfoStructure;
import org.hid4java.jna.HidDeviceStructure;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HidImpl implements Hid {
   private static final Logger LOGGER = LoggerFactory.getLogger(HidImpl.class);
   private HidDeviceStructure device;

   @Override
   public int initDevice(short vid, short pid) {
      for (HidDeviceInfoStructure info = HidApi.enumerateDevices(0, 0); info != null; info = info.next) {
         if (info.product_id == pid && info.vendor_id == vid) {
            LOGGER.info("Found device {}", info);
            this.device = HidApi.open(info.path);
            break;
         }
      }

      return this.device != null ? 1 : 0;
   }

   @Override
   public byte[] readResponse(long readTimeout) {
      if (this.device != null) {
         byte[] buffer = new byte[65];
         HidApi.read(this.device, buffer, (int)readTimeout);
         return buffer;
      } else {
         return new byte[0];
      }
   }

   @Override
   public byte[] sendRequest(byte reportId, byte[] data, long readTimeout) {
      return this.device != null && HidApi.write(this.device, data, data.length, reportId) > 0 ? this.readResponse(readTimeout) : new byte[0];
   }

   @Override
   public boolean writeRequest(byte reportId, byte[] data, boolean clearResponseBuffer) {
      if (this.device != null) {
         if (clearResponseBuffer) {
            this.readResponse(0L);
         }

         return HidApi.write(this.device, data, data.length, reportId) > 0;
      } else {
         return false;
      }
   }

   @Override
   public void closeDevice() {
      if (this.device != null) {
         HidApi.close(this.device);
         this.device = null;
      }
   }

   @Override
   public void init() {
      HidApi.init();
   }

   @Override
   public void shutdown() {
      HidApi.exit();
   }
}
