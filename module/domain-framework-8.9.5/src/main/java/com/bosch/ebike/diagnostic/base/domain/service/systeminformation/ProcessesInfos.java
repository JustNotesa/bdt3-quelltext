package com.bosch.ebike.diagnostic.base.domain.service.systeminformation;

import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import oshi.SystemInfo;
import oshi.software.os.OSProcess;
import oshi.software.os.OperatingSystem;
import oshi.software.os.OperatingSystem.ProcessSorting;
import oshi.util.FormatUtil;

class ProcessesInfos extends AbstractBasicSystemInformation {
   private final LinkedHashMap<SystemInformation, String> processesData = new LinkedHashMap<>();

   @Override
   public void makeSnapshot(SystemInfo systemInfo) {
      this.processesData.clear();
      OperatingSystem operatingSystem = systemInfo.getOperatingSystem();
      int processCount = operatingSystem.getProcessCount();
      this.processesData.put(SystemInformation.PROCESSES_COUNT, String.valueOf(processCount));
      this.processesData.put(SystemInformation.PROCESSES_THREAD_COUNT, String.valueOf(operatingSystem.getThreadCount()));
      List<OSProcess> osProcesses = operatingSystem.getProcesses(null, ProcessSorting.CPU_DESC, processCount);
      StringBuilder processesListBuilder = new StringBuilder();
      osProcesses.forEach(
         osProcess -> {
            if (processesListBuilder.length() > 0) {
               processesListBuilder.append(SystemInformation.PROCESSES_LIST.getSeparator());
            }

            processesListBuilder.append(
               String.format(
                  "%5d: %10d, %10d, %10d, %10s, %10s, %s",
                  osProcess.getProcessID(),
                  osProcess.getKernelTime(),
                  osProcess.getUserTime(),
                  osProcess.getUpTime(),
                  FormatUtil.formatBytes(osProcess.getResidentSetSize()),
                  FormatUtil.formatBytes(osProcess.getVirtualSize()),
                  osProcess.getName()
               )
            );
         }
      );
      this.processesData.put(SystemInformation.PROCESSES_LIST, processesListBuilder.toString());
   }

   @Override
   Map<SystemInformation, String> getInformationsMap(SystemInfo systemInfo) {
      this.makeSnapshot(systemInfo);
      return new EnumMap<>(this.processesData);
   }

   @Override
   void writeSnapshotToStringBuilder(StringBuilder stringBuilder) {
      this.processesData.computeIfPresent(SystemInformation.PROCESSES_LIST, (key, value) -> AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_2 + value);
      this.printLinkedList(
         SystemInformation.PROCESSES.getDisplayText() + ": ", this.processesData, AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1, stringBuilder
      );
   }
}
