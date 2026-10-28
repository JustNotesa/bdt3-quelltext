package com.bosch.ebike.diagnostic.base.domain.service.systeminformation;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import oshi.SystemInfo;
import oshi.hardware.UsbDevice;

class UsbDevicesInfos extends AbstractBasicSystemInformation {
   private final ArrayList<String> usbDeviceData = new ArrayList<>();

   @Override
   public void makeSnapshot(SystemInfo systemInfo) {
      this.usbDeviceData.clear();
      List<UsbDevice> usbDevices = systemInfo.getHardware().getUsbDevices(true);
      usbDevices.forEach(usbDevice -> this.usbDeviceData.add(usbDevice.toString()));
   }

   @Override
   Map<SystemInformation, String> getInformationsMap(SystemInfo systemInfo) {
      this.makeSnapshot(systemInfo);
      StringBuilder value = new StringBuilder();
      this.usbDeviceData.forEach(device -> {
         if (value.length() >= 1) {
            value.append(SystemInformation.USB_DEVICES_LIST.getSeparator());
         }

         value.append(device.replaceAll(AbstractBasicSystemInformation.LINE_SEPARATOR, AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1));
      });
      Map<SystemInformation, String> result = new EnumMap<>(SystemInformation.class);
      result.put(SystemInformation.USB_DEVICES_LIST, value.toString());
      return result;
   }

   @Override
   void writeSnapshotToStringBuilder(StringBuilder stringBuilder) {
      String header = SystemInformation.USB_DEVICES.getDisplayText() + ": ";
      if (this.usbDeviceData.isEmpty()) {
         this.printString(header, null, stringBuilder);
      } else {
         stringBuilder.append(header);
         this.usbDeviceData.forEach(value -> {
            stringBuilder.append(AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1);
            stringBuilder.append(value.replaceAll(AbstractBasicSystemInformation.LINE_SEPARATOR, AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1));
         });
      }
   }
}
