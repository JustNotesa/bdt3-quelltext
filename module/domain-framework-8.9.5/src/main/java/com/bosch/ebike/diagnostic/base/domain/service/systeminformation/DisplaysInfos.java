package com.bosch.ebike.diagnostic.base.domain.service.systeminformation;

import jakarta.xml.bind.DatatypeConverter;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.geom.AffineTransform;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import oshi.SystemInfo;
import oshi.hardware.Display;

class DisplaysInfos extends AbstractBasicSystemInformation {
   private final LinkedHashMap<SystemInformation, String> displayData = new LinkedHashMap<>();

   @Override
   public void makeSnapshot(SystemInfo systemInfo) {
      this.displayData.clear();
      List<Display> displays = systemInfo.getHardware().getDisplays();
      int i = 0;

      for (Display display : displays) {
         SystemInformation key = this.getDisplayKey(i);
         String value = display.toString();
         this.putKeyValueOrAppendValueIfMapKeyExists(this.displayData, key, value, key.getSeparator());
         this.putKeyValueOrAppendValueIfMapKeyExists(
            this.displayData,
            SystemInformation.DISPLAY_EDIDS,
            DatatypeConverter.printHexBinary(display.getEdid()),
            SystemInformation.DISPLAY_EDIDS.getSeparator()
         );
         i++;
      }

      this.displayData.put(SystemInformation.DISPLAY_COUNT, String.valueOf(i));
      this.displayData.put(SystemInformation.DISPLAY_SCALING, this.getScalingPercentage());
   }

   private String getScalingPercentage() {
      String result = "-";
      GraphicsEnvironment localGraphicsEnvironment = GraphicsEnvironment.getLocalGraphicsEnvironment();
      if (!GraphicsEnvironment.isHeadless() && Objects.nonNull(localGraphicsEnvironment)) {
         GraphicsDevice[] screenDevices = localGraphicsEnvironment.getScreenDevices();
         if (Objects.nonNull(screenDevices) && screenDevices.length > 0) {
            StringBuilder builder = new StringBuilder();

            for (GraphicsDevice screenDevice : screenDevices) {
               AffineTransform defaultTransform = screenDevice.getDefaultConfiguration().getDefaultTransform();
               if (builder.length() > 2) {
                  builder.append(SystemInformation.DISPLAY_SCALING.getSeparator());
               }

               builder.append(String.format("%.0f %%", defaultTransform.getScaleX() * 100.0));
            }

            result = builder.toString();
         }
      }

      return result;
   }

   @Override
   Map<SystemInformation, String> getInformationsMap(SystemInfo systemInfo) {
      this.makeSnapshot(systemInfo);
      return new EnumMap<>(this.displayData);
   }

   @Override
   void writeSnapshotToStringBuilder(StringBuilder stringBuilder) {
      LinkedHashMap<SystemInformation, String> printData = new LinkedHashMap<>();
      this.displayData.remove(SystemInformation.DISPLAY_COUNT);
      this.displayData.forEach((key, value) -> {
         value = value.replace(AbstractBasicSystemInformation.LINE_SEPARATOR, "\n");
         value = value.replace("\n", AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_2);
         printData.put(key, value);
      });
      this.printLinkedList(
         SystemInformation.DISPLAY.getDisplayText() + ": ", printData, AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1, stringBuilder
      );
   }

   private SystemInformation getDisplayKey(int displayNumber) {
      switch (displayNumber) {
         case 0:
            return SystemInformation.DISPLAY_0;
         case 1:
            return SystemInformation.DISPLAY_1;
         case 2:
            return SystemInformation.DISPLAY_2;
         case 3:
            return SystemInformation.DISPLAY_3;
         case 4:
            return SystemInformation.DISPLAY_4;
         case 5:
            return SystemInformation.DISPLAY_5;
         default:
            return SystemInformation.DISPLAY_FURTHERS;
      }
   }
}
