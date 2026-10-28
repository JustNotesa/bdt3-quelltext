package com.bosch.ebike.diagnostic.base.domain.communication.usb.api;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator.Mode;
import java.util.Locale;
import java.util.StringJoiner;

public class UsbDevice {
   private final short vid;
   private final short pid;
   private final String devicePath;
   private final String serialNumber;
   private final UsbDevice.DeviceType deviceType;

   @JsonCreator(mode = Mode.PROPERTIES)
   public UsbDevice(
      @JsonProperty("vid") short vid,
      @JsonProperty("pid") short pid,
      @JsonProperty("devicePath") String devicePath,
      @JsonProperty("serialNumber") String serialNumber,
      @JsonProperty("deviceType") UsbDevice.DeviceType deviceType
   ) {
      this.vid = vid;
      this.pid = pid;
      this.devicePath = devicePath;
      this.serialNumber = serialNumber;
      this.deviceType = deviceType;
   }

   public short getVid() {
      return this.vid;
   }

   public short getPid() {
      return this.pid;
   }

   public String getDevicePath() {
      return this.devicePath;
   }

   public String getSerialNumber() {
      return this.serialNumber;
   }

   public UsbDevice.DeviceType getDeviceType() {
      return this.deviceType;
   }

   @Override
   public String toString() {
      return new StringJoiner(", ", UsbDevice.class.getSimpleName() + "[", "]")
         .add("vid=" + this.vid)
         .add("pid=" + this.pid)
         .add("devicePath='" + this.devicePath + "'")
         .add("serialNumber='" + this.serialNumber + "'")
         .add("deviceType=" + this.deviceType)
         .toString();
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else if (!(o instanceof UsbDevice usbDevice)) {
         return false;
      } else if (this.getVid() != usbDevice.getVid()) {
         return false;
      } else if (this.getPid() != usbDevice.getPid()) {
         return false;
      } else if (this.getDevicePath() != null ? this.getDevicePath().equalsIgnoreCase(usbDevice.getDevicePath()) : usbDevice.getDevicePath() == null) {
         return (this.getSerialNumber() != null ? this.getSerialNumber().equalsIgnoreCase(usbDevice.getSerialNumber()) : usbDevice.getSerialNumber() == null)
            ? this.getDeviceType() == usbDevice.getDeviceType()
            : false;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int result = this.getVid();
      result = 31 * result + this.getPid();
      result = 31 * result + (this.getDevicePath() != null ? this.getDevicePath().toLowerCase(Locale.ROOT).hashCode() : 0);
      result = 31 * result + (this.getSerialNumber() != null ? this.getSerialNumber().toLowerCase(Locale.ROOT).hashCode() : 0);
      return 31 * result + (this.getDeviceType() != null ? this.getDeviceType().hashCode() : 0);
   }

   public enum DeviceType {
      BRC,
      HID,
      YUBI,
      BCT,
      UNKNOWN_BES3_DEVICE;
   }
}
