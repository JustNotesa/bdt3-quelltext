package com.bosch.ebike.diagnostic.base.domain.service.systeminformation;

import com.bosch.ebike.diagnostic.base.domain.framework.util.Intersector;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import oshi.SystemInfo;

public class SystemInformationCollectorImpl implements SystemInformationCollector {
   private static final Logger LOGGER = LoggerFactory.getLogger(SystemInformationCollectorImpl.class);
   private final List<AbstractBasicSystemInformation> infoGenerators = List.of(
      new OperatingInfos(),
      new CommonInfos(),
      new ProcessorInfos(),
      new MemoryInfos(),
      new CpuInfos(),
      new ProcessesInfos(),
      new SensorsInfos(),
      new PowerSourcesInfos(),
      new DiskInfos(),
      new FileSystemInfos(),
      new NetworkInterfaceInfos(),
      new NetworkParametersInfos(),
      new DisplaysInfos(),
      new UsbDevicesInfos()
   );
   private final Intersector<AbstractBasicSystemInformation, SystemInformation> intersector = new Intersector<>(
      (infoGenerator, sysInfo) -> sysInfo.getInformationGeneratorClass() == infoGenerator.getClass()
   );

   private void makeSnapshot() {
      SystemInfo oshiSystemInfo = new SystemInfo();
      this.infoGenerators.forEach(information -> {
         long start = System.nanoTime();
         information.makeSnapshot(oshiSystemInfo);
         long duration = System.nanoTime() - start;
         LOGGER.debug("collecting data for {}, took {}ms", information.getClass(), duration / 1000000L);
      });
   }

   public String getSnapshot() {
      LOGGER.info("start collecting data for system snapshot");
      long start = System.nanoTime();
      this.makeSnapshot();
      long end = System.nanoTime();
      LOGGER.info("finished collecting data for system snapshot. It took {}ms", (end - start) / 1000000L);
      StringBuilder stringBuilder = new StringBuilder();
      this.infoGenerators.forEach(information -> {
         information.getSnapshot(stringBuilder);
         stringBuilder.append(AbstractBasicSystemInformation.LINE_SEPARATOR);
      });
      return stringBuilder.toString();
   }

   @Override
   public String getSystemId(boolean logToHwid) {
      Map<SystemInformation, String> pcInfos = this.getInfos(
         List.of(
            SystemInformation.PROCESSOR_ID,
            SystemInformation.PROCESSOR_NAME,
            SystemInformation.MOTHERBOARD_SERIALNUMBER,
            SystemInformation.MOTHERBOARD_MANUFACTURER,
            SystemInformation.MOTHERBOARD_MODEL,
            SystemInformation.COMPUTER_SYSTEM_MANUFACTURER,
            SystemInformation.COMPUTER_SYSTEM_MODEL,
            SystemInformation.BIOS_FIRMWARE_MANUFACTURER,
            SystemInformation.BIOS_FIRMWARE_NAME
         )
      );
      String systemId = "P"
         + pcInfos.get(SystemInformation.PROCESSOR_ID)
         + "I-P"
         + this.getHashAsHexFromString(pcInfos.get(SystemInformation.PROCESSOR_NAME))
         + "N-M"
         + pcInfos.get(SystemInformation.MOTHERBOARD_SERIALNUMBER)
         + "S-M"
         + this.getHashAsHexFromString(pcInfos.get(SystemInformation.MOTHERBOARD_MANUFACTURER))
         + "M-M"
         + this.getHashAsHexFromString(pcInfos.get(SystemInformation.MOTHERBOARD_MODEL))
         + "O-C"
         + this.getHashAsHexFromString(pcInfos.get(SystemInformation.COMPUTER_SYSTEM_MANUFACTURER))
         + "M-C"
         + this.getHashAsHexFromString(pcInfos.get(SystemInformation.COMPUTER_SYSTEM_MODEL))
         + "O-B"
         + this.getHashAsHexFromString(pcInfos.get(SystemInformation.BIOS_FIRMWARE_MANUFACTURER))
         + "M-B"
         + this.getHashAsHexFromString(pcInfos.get(SystemInformation.BIOS_FIRMWARE_NAME))
         + "N";
      if (logToHwid) {
         SystemInformationLogService.INSTANCE.log(pcInfos);
      }

      return systemId.replace(' ', '_');
   }

   @Override
   public String getSystemId() {
      return this.getSystemId(false);
   }

   private String getHashAsHexFromString(String text) {
      return StringUtils.isEmpty(text) ? "XX" : Integer.toHexString(text.hashCode()).toUpperCase(Locale.ROOT);
   }

   @Override
   public Map<SystemInformation, String> getInfos(Collection<SystemInformation> systemInfos) {
      SystemInfo systemInfo = new SystemInfo();
      return this.intersector
         .retainAll(this.infoGenerators.stream(), systemInfos.stream())
         .map(infoGenerator -> infoGenerator.getInformationsMap(systemInfo))
         .flatMap(map -> map.entrySet().stream())
         .filter(entry -> systemInfos.contains(entry.getKey()))
         .collect(Collectors.toMap(Entry::getKey, Entry::getValue, (s1, s2) -> s2, LinkedHashMap::new));
   }

   @Override
   public String get(SystemInformation systemInformation) {
      return this.getInfos(EnumSet.of(systemInformation)).getOrDefault(systemInformation, "");
   }
}
