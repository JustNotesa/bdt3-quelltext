package com.bosch.ebike.diagnostic.base.domain.service.systeminformation;

import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.util.FormatUtil;

class CpuInfos extends AbstractBasicSystemInformation {
   private final LinkedHashMap<SystemInformation, String> cpuData = new LinkedHashMap<>();

   @Override
   public void makeSnapshot(SystemInfo systemInfo) {
      this.cpuData.clear();
      CentralProcessor centralProcessor = systemInfo.getHardware().getProcessor();
      long[] previousTicks = centralProcessor.getSystemCpuLoadTicks();

      try {
         Thread.sleep(1000L);
      } catch (InterruptedException e) {
         Thread.currentThread().interrupt();
      }

      this.cpuData.put(SystemInformation.CPU_UPTIME, FormatUtil.formatElapsedSecs(systemInfo.getOperatingSystem().getSystemUptime()));
      this.cpuData.put(SystemInformation.CPU_CONTEXT_SWITCHES, String.valueOf(centralProcessor.getContextSwitches()));
      this.cpuData.put(SystemInformation.CPU_INTERRUPTS, String.valueOf(centralProcessor.getInterrupts()));
      this.cpuData.put(SystemInformation.CPU_SYSTEM_CPU_LOAD, String.valueOf(centralProcessor.getSystemCpuLoadBetweenTicks(previousTicks)));
      this.cpuData.put(SystemInformation.CPU_SYSTEM_LOAD_AVERAGE, String.valueOf(centralProcessor.getSystemLoadAverage(1)[0]));
   }

   @Override
   Map<SystemInformation, String> getInformationsMap(SystemInfo systemInfo) {
      this.makeSnapshot(systemInfo);
      return new EnumMap<>(this.cpuData);
   }

   @Override
   void writeSnapshotToStringBuilder(StringBuilder stringBuilder) {
      this.printLinkedList(
         SystemInformation.CPU.getDisplayText() + ": ", this.cpuData, AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1, stringBuilder
      );
   }
}
