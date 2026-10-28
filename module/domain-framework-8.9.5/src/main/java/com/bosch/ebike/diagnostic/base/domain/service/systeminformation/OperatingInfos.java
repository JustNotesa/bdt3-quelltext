package com.bosch.ebike.diagnostic.base.domain.service.systeminformation;

import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import oshi.SystemInfo;
import oshi.software.os.OperatingSystem;

class OperatingInfos extends AbstractBasicSystemInformation {
   private static final String TITLE_OPERATING_SYSTEM = "Operating System: ";
   private String operatingSystemInfo;
   private final LinkedHashMap<SystemInformation, String> operatingSystemMap = new LinkedHashMap<>();

   @Override
   public void makeSnapshot(SystemInfo systemInfo) {
      this.operatingSystemMap.clear();
      OperatingSystem operatingSystem = systemInfo.getOperatingSystem();
      this.operatingSystemInfo = operatingSystem.toString();
      this.operatingSystemMap.put(SystemInformation.OPERATION_SYSTEM_FAMILY, operatingSystem.getFamily());
      this.operatingSystemMap.put(SystemInformation.OPERATION_SYSTEM_MANUFACTURER, operatingSystem.getManufacturer());
      this.operatingSystemMap.put(SystemInformation.OPERATION_SYSTEM_VERSION, operatingSystem.getVersionInfo().getVersion());
      this.operatingSystemMap.put(SystemInformation.OPERATION_SYSTEM_BUILDNUMBER, operatingSystem.getVersionInfo().getBuildNumber());
      this.operatingSystemMap.put(SystemInformation.OPERATION_SYSTEM_BITNESS, String.valueOf(operatingSystem.getBitness()));
   }

   @Override
   Map<SystemInformation, String> getInformationsMap(SystemInfo systemInfo) {
      if (this.operatingSystemMap.isEmpty()) {
         this.makeSnapshot(systemInfo);
      }

      return new EnumMap<>(this.operatingSystemMap);
   }

   @Override
   void writeSnapshotToStringBuilder(StringBuilder stringBuilder) {
      this.printString("Operating System: ", this.operatingSystemInfo, stringBuilder);
   }
}
