package com.bosch.ebike.diagnostic.base.domain.communication.usb.api;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator.Mode;
import java.util.StringJoiner;

public class UsbEventData {
   private final UsbEventData.UsbEventType eventType;
   private final UsbDevice usbDevice;

   @JsonCreator(mode = Mode.PROPERTIES)
   public UsbEventData(@JsonProperty("eventType") UsbEventData.UsbEventType eventType, @JsonProperty("usbDevice") UsbDevice usbDevice) {
      this.eventType = eventType;
      this.usbDevice = usbDevice;
   }

   public UsbEventData.UsbEventType getEventType() {
      return this.eventType;
   }

   public UsbDevice getUsbDevice() {
      return this.usbDevice;
   }

   @Override
   public String toString() {
      return new StringJoiner(", ", UsbEventData.class.getSimpleName() + "[", "]")
         .add("eventType=" + this.eventType)
         .add("usbDevice=" + this.usbDevice)
         .toString();
   }

   public enum UsbEventType {
      CONNECTED(true),
      DISCONNECTED(false);

      protected final boolean value;

      UsbEventType(boolean value) {
         this.value = value;
      }

      public boolean getValue() {
         return this.value;
      }

      public static UsbEventData.UsbEventType fromValue(boolean value) {
         return value ? CONNECTED : DISCONNECTED;
      }
   }
}
