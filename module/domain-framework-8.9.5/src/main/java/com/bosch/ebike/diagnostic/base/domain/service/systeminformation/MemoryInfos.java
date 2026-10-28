package com.bosch.ebike.diagnostic.base.domain.service.systeminformation;

import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import oshi.SystemInfo;
import oshi.hardware.GlobalMemory;
import oshi.util.FormatUtil;

class MemoryInfos extends AbstractBasicSystemInformation {
   private final LinkedHashMap<SystemInformation, String> memoryData = new LinkedHashMap<>();

   @Override
   public void makeSnapshot(SystemInfo systemInfo) {
      this.memoryData.clear();
      GlobalMemory globalMemory = systemInfo.getHardware().getMemory();
      this.memoryData.put(SystemInformation.GLOBAL_MEMORY_AVAILABLE, FormatUtil.formatBytes(globalMemory.getAvailable()));
      this.memoryData.put(SystemInformation.GLOBAL_MEMORY_TOTAL, FormatUtil.formatBytes(globalMemory.getTotal()));
      this.memoryData.put(SystemInformation.GLOBAL_MEMORY_SWAP_USED, FormatUtil.formatBytes(globalMemory.getVirtualMemory().getSwapUsed()));
      this.memoryData.put(SystemInformation.GLOBAL_MEMORY_SWAP_TOTAL, FormatUtil.formatBytes(globalMemory.getVirtualMemory().getSwapTotal()));
   }

   @Override
   Map<SystemInformation, String> getInformationsMap(SystemInfo systemInfo) {
      this.makeSnapshot(systemInfo);
      return new EnumMap<>(this.memoryData);
   }

   @Override
   void writeSnapshotToStringBuilder(StringBuilder stringBuilder) {
      this.printLinkedList(
         SystemInformation.GLOBAL_MEMORY.getDisplayText() + ": ", this.memoryData, AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1, stringBuilder
      );
   }
}
