package com.bosch.ebike.diagnostic.base.domain.service.systeminformation;

import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;
import oshi.SystemInfo;
import oshi.hardware.PowerSource;

class PowerSourcesInfos extends AbstractBasicSystemInformation {
   private final LinkedHashMap<SystemInformation, String> powerSourcesData = new LinkedHashMap<>();

   @Override
   public void makeSnapshot(SystemInfo systemInfo) {
      this.powerSourcesData.clear();
      List<PowerSource> powerSources = systemInfo.getHardware().getPowerSources();
      String platformRole = "desktop";
      int i = 0;

      for (PowerSource powerSource : powerSources) {
         SystemInformation key = this.getNextPowerSourceKey(i);
         String value = String.format(
            "%s, %s, %.1f%%",
            powerSource.getName(),
            this.timeRemainingToString(powerSource.getTimeRemainingEstimated()),
            powerSource.getRemainingCapacityPercent() * 100.0
         );
         this.putKeyValueOrAppendValueIfMapKeyExists(this.powerSourcesData, key, value, key.getSeparator());
         if (i == 0 && !StringUtils.equals(value, String.format("Unknown, Calculating, %.1f%%", 0.0))) {
            platformRole = "mobile";
         }

         i++;
      }

      this.powerSourcesData.put(SystemInformation.POWER_SOURCE_COUNT, String.valueOf(i));
      this.powerSourcesData.put(SystemInformation.PLATFORM_ROLE, platformRole);
   }

   @Override
   Map<SystemInformation, String> getInformationsMap(SystemInfo systemInfo) {
      this.makeSnapshot(systemInfo);
      return new EnumMap<>(this.powerSourcesData);
   }

   @Override
   void writeSnapshotToStringBuilder(StringBuilder stringBuilder) {
      this.powerSourcesData.remove(SystemInformation.POWER_SOURCE_COUNT);
      this.printLinkedList(
         SystemInformation.POWER_SOURCE.getDisplayText() + " (name, remainingTime, remainingCapacity): ",
         this.powerSourcesData,
         AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1,
         stringBuilder
      );
   }

   private String timeRemainingToString(double timeRemaining) {
      if (timeRemaining < -1.0) {
         return "Charging";
      } else {
         return timeRemaining < 0.0 ? "Calculating" : String.format("%d:%02d remaining", (int)(timeRemaining / 3600.0), (int)(timeRemaining / 60.0) % 60);
      }
   }

   private SystemInformation getNextPowerSourceKey(int powerSource) {
      switch (powerSource) {
         case 0:
            return SystemInformation.POWER_SOURCE_0;
         case 1:
            return SystemInformation.POWER_SOURCE_1;
         case 2:
            return SystemInformation.POWER_SOURCE_2;
         case 3:
            return SystemInformation.POWER_SOURCE_3;
         default:
            return SystemInformation.POWER_SOURCE_FURTHERS;
      }
   }
}
