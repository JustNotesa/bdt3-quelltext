package com.bosch.ebike.diagnostic.base.domain.service.systeminformation;

import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;

class ProcessorInfos extends AbstractBasicSystemInformation {
   private final LinkedHashMap<SystemInformation, String> processorData = new LinkedHashMap<>();

   @Override
   public void makeSnapshot(SystemInfo systemInfo) {
      this.processorData.clear();
      CentralProcessor processor = systemInfo.getHardware().getProcessor();
      this.processorData.put(SystemInformation.PROCESSOR_PHYSICAL_PACKAGE_COUNT, String.valueOf(processor.getPhysicalPackageCount()));
      this.processorData.put(SystemInformation.PROCESSOR_PHYSICAL_PROCESSOR_COUNT, String.valueOf(processor.getPhysicalProcessorCount()));
      this.processorData.put(SystemInformation.PROCESSOR_LOGICAL_PROCESSOR_COUNT, String.valueOf(processor.getLogicalProcessorCount()));
      this.processorData.put(SystemInformation.PROCESSOR_IDENTIFIER, processor.getProcessorIdentifier().getIdentifier());
      this.processorData.put(SystemInformation.PROCESSOR_ID, processor.getProcessorIdentifier().getProcessorID());
      this.processorData.put(SystemInformation.PROCESSOR_NAME, processor.getProcessorIdentifier().getName());
   }

   @Override
   Map<SystemInformation, String> getInformationsMap(SystemInfo systemInfo) {
      this.makeSnapshot(systemInfo);
      return new EnumMap<>(this.processorData);
   }

   @Override
   void writeSnapshotToStringBuilder(StringBuilder stringBuilder) {
      this.printLinkedList(
         SystemInformation.PROCESSOR.getDisplayText() + ": ", this.processorData, AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1, stringBuilder
      );
   }
}
