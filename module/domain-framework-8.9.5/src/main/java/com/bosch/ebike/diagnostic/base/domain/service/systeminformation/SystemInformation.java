package com.bosch.ebike.diagnostic.base.domain.service.systeminformation;

public enum SystemInformation {
   COMPUTER_SYSTEM("System", CommonInfos.class),
   COMPUTER_SYSTEM_MANUFACTURER("manufacturer", COMPUTER_SYSTEM),
   COMPUTER_SYSTEM_MODEL("model", COMPUTER_SYSTEM),
   COMPUTER_SYSTEM_SERIALNUMBER("serialnumber", COMPUTER_SYSTEM),
   BIOS_FIRMWARE("firmware", CommonInfos.class),
   BIOS_FIRMWARE_MANUFACTURER("manufacturer", BIOS_FIRMWARE),
   BIOS_FIRMWARE_NAME("name", BIOS_FIRMWARE),
   BIOS_FIRMWARE_DESCRIPTION("description", BIOS_FIRMWARE),
   BIOS_FIRMWARE_VERSION("version", BIOS_FIRMWARE),
   BIOS_FIRMWARE_RELEASE_DATE("release date", BIOS_FIRMWARE),
   MOTHERBOARD("baseboard", CommonInfos.class),
   MOTHERBOARD_MANUFACTURER("manufacturer", MOTHERBOARD),
   MOTHERBOARD_MODEL("model", MOTHERBOARD),
   MOTHERBOARD_VERSION("version", MOTHERBOARD),
   MOTHERBOARD_SERIALNUMBER("serialnumber", MOTHERBOARD),
   CPU("CPU", CpuInfos.class),
   CPU_UPTIME("uptime", CPU),
   CPU_CONTEXT_SWITCHES("contextSwitches", CPU),
   CPU_INTERRUPTS("interrupts", CPU),
   CPU_SYSTEM_CPU_LOAD("systemCpuLoad", CPU),
   CPU_SYSTEM_LOAD_AVERAGE("systemLoadAverage", CPU),
   DISK_STORE("Disk", DiskInfos.class),
   DISK_STORE_COUNT("diskStoreCount", DISK_STORE),
   DISK_STORE_NAME("name", DISK_STORE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   DISK_STORE_MODEL("model", DISK_STORE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   DISK_STORE_SERIALNUMBER("serial", DISK_STORE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   DISK_STORE_SIZE("size", DISK_STORE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   DISK_STORE_READS("reads", DISK_STORE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   DISK_STORE_WRITES("writes", DISK_STORE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   DISK_STORE_READ_BYTES("readBytes", DISK_STORE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   DISK_STORE_WRITE_BYTES("writeBytes", DISK_STORE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   DISK_STORE_PARTITION("partition", DISK_STORE, AbstractBasicSystemInformation.LINE_SEPARATOR, AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1),
   DISK_STORE_PARTITION_COUNT("partitionCount", DISK_STORE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   DISPLAY("Displays", DisplaysInfos.class),
   DISPLAY_COUNT("displayCount", DISPLAY),
   DISPLAY_EDIDS("edids", DISPLAY, ";"),
   DISPLAY_0("Display 0", DISPLAY),
   DISPLAY_1("Display 1", DISPLAY),
   DISPLAY_2("Display 2", DISPLAY),
   DISPLAY_3("Display 3", DISPLAY),
   DISPLAY_4("Display 4", DISPLAY),
   DISPLAY_5("Display 5", DISPLAY),
   DISPLAY_FURTHERS("Further Displays", DISPLAY, AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1),
   DISPLAY_SCALING("displayScaling", DISPLAY, ";"),
   FILE_SYSTEM("FileSystem", FileSystemInfos.class),
   FILE_SYSTEM_OPEN_FILE_DESCRIPTORS("openFileDescriptors", FILE_SYSTEM),
   FILE_SYSTEM_MAX_FILE_DESCRIPTORS("maxFileDescriptors", FILE_SYSTEM),
   OS_FILE_STORE("fileStores", FileSystemInfos.class),
   OS_FILE_STORE_COUNT("fileStoreCount", OS_FILE_STORE),
   OS_FILE_STORE_USABLE_SPACE("UsableSpace", OS_FILE_STORE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   OS_FILE_STORE_TOTAL_SPACE("TotalSpace", OS_FILE_STORE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   OS_FILE_STORE_LOGICAL_VOLUME("LogicalVolume", OS_FILE_STORE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   OS_FILE_STORE_NAME("Name", OS_FILE_STORE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   OS_FILE_STORE_DESCRIPTION("Description", OS_FILE_STORE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   OS_FILE_STORE_TYPE("Type", OS_FILE_STORE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   OS_FILE_STORE_FREE_INODES("FreeInodes", OS_FILE_STORE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   OS_FILE_STORE_TOTAL_INODES("TotalInodes", OS_FILE_STORE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   OS_FILE_STORE_VOLUME("Volume", OS_FILE_STORE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   OS_FILE_STORE_MOUNT("Mount", OS_FILE_STORE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   GLOBAL_MEMORY("Memory", MemoryInfos.class),
   GLOBAL_MEMORY_AVAILABLE("Available", GLOBAL_MEMORY),
   GLOBAL_MEMORY_TOTAL("Total", GLOBAL_MEMORY),
   GLOBAL_MEMORY_SWAP_USED("SwapUsed", GLOBAL_MEMORY),
   GLOBAL_MEMORY_SWAP_TOTAL("SwapTotal", GLOBAL_MEMORY),
   NETWORK_INTERFACE("Network interface", NetworkInterfaceInfos.class),
   NETWORK_INTERFACE_COUNT("NetworkInterfaceCount", NETWORK_INTERFACE),
   NETWORK_INTERFACE_NAME("Name", NETWORK_INTERFACE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   NETWORK_INTERFACE_DISPLAY_NAME("DisplayName", NETWORK_INTERFACE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   NETWORK_INTERFACE_MAC_ADDRESS("Macaddr", NETWORK_INTERFACE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   NETWORK_INTERFACE_MTU("MTU", NETWORK_INTERFACE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   NETWORK_INTERFACE_SPEED("Speed", NETWORK_INTERFACE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   NETWORK_INTERFACE_IPV4ADDRESS("IPv4addr", NETWORK_INTERFACE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   NETWORK_INTERFACE_IPV6ADDRESS("IPv6addr", NETWORK_INTERFACE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   NETWORK_INTERFACE_BYTES_RECEIVED("BytesRecv", NETWORK_INTERFACE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   NETWORK_INTERFACE_BYTES_SENT("BytesSent", NETWORK_INTERFACE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   NETWORK_INTERFACE_PACKETS_RECEIVED("PacketsRecv", NETWORK_INTERFACE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   NETWORK_INTERFACE_PACKETS_SENT("PacketsSent", NETWORK_INTERFACE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   NETWORK_INTERFACE_ERRORS_IN("InErrors", NETWORK_INTERFACE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   NETWORK_INTERFACE_ERRORS_OUT("OutErrors", NETWORK_INTERFACE, AbstractBasicSystemInformation.LINE_SEPARATOR),
   NETWORK_PARAMETER("Network parameters", NetworkParametersInfos.class),
   NETWORK_PARAMETER_HOST_NAME("HostName", NETWORK_PARAMETER),
   NETWORK_PARAMETER_DOMAIN_NAME("DomainName", NETWORK_PARAMETER),
   NETWORK_PARAMETER_DNS_SERVERS("DnsServers", NETWORK_PARAMETER),
   NETWORK_PARAMETER_DEFAULT_GATEWAY_IPV4("Ipv4DefaultGateway", NETWORK_PARAMETER),
   NETWORK_PARAMETER_DEFAULT_GATEWAY_IPV6("Ipv6DefaultGateway", NETWORK_PARAMETER),
   OPERATION_SYSTEM("Operating System", OperatingInfos.class),
   OPERATION_SYSTEM_MANUFACTURER("manufacturer", OPERATION_SYSTEM),
   OPERATION_SYSTEM_FAMILY("family", OPERATION_SYSTEM),
   OPERATION_SYSTEM_VERSION("version", OPERATION_SYSTEM),
   OPERATION_SYSTEM_BUILDNUMBER("buildnumber", OPERATION_SYSTEM),
   OPERATION_SYSTEM_BITNESS("bitness", OPERATION_SYSTEM),
   POWER_SOURCE("Power sources", PowerSourcesInfos.class),
   POWER_SOURCE_COUNT("powerSourceCount", POWER_SOURCE),
   POWER_SOURCE_0("Power Source 0", POWER_SOURCE),
   POWER_SOURCE_1("Power Source 1", POWER_SOURCE),
   POWER_SOURCE_2("Power Source 2", POWER_SOURCE),
   POWER_SOURCE_3("Power Source 3", POWER_SOURCE),
   POWER_SOURCE_FURTHERS("Further Power sources", POWER_SOURCE, AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1),
   PLATFORM_ROLE("PlatformRole", POWER_SOURCE),
   PROCESSES("Processes", ProcessesInfos.class),
   PROCESSES_COUNT("processCount", PROCESSES),
   PROCESSES_THREAD_COUNT("threadCount", PROCESSES),
   PROCESSES_LIST(
      "Processes (processID: kernelTime, userTime, upTime, residentSetSize, virtualSize, name)",
      PROCESSES,
      AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_2
   ),
   PROCESSOR("Processor", ProcessorInfos.class),
   PROCESSOR_PHYSICAL_PACKAGE_COUNT("physicalPackageCount", PROCESSOR),
   PROCESSOR_PHYSICAL_PROCESSOR_COUNT("physicalProcessorCount", PROCESSOR),
   PROCESSOR_LOGICAL_PROCESSOR_COUNT("logicalProcessorCount", PROCESSOR),
   PROCESSOR_IDENTIFIER("identifier", PROCESSOR),
   PROCESSOR_ID("processorID", PROCESSOR),
   PROCESSOR_NAME("processorName", PROCESSOR),
   SENSORS("Sensors", SensorsInfos.class),
   SENSORS_CPU_TEMPERATURE("cpuTemperature", SENSORS),
   SENSORS_CPU_VOLTAGE("cpuVoltage", SENSORS),
   SENSORS_FAN_SPEED("fanSpeeds", SENSORS),
   USB_DEVICES("USB Devices", UsbDevicesInfos.class),
   USB_DEVICES_LIST("USB DevicesList", USB_DEVICES, AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1);

   private final String displayText;
   private final String separator;
   private final String subSeparator;
   private final Class<?> informationGeneratorClass;

   SystemInformation(String displayText, Class<?> informationGeneratorClass, String separator, String subSeparator) {
      this.displayText = displayText;
      this.informationGeneratorClass = informationGeneratorClass;
      this.separator = separator;
      this.subSeparator = subSeparator;
   }

   SystemInformation(String displayText, SystemInformation parent, String separator, String subSeparator) {
      this(displayText, parent.getInformationGeneratorClass(), separator, subSeparator);
   }

   SystemInformation(String displayText, SystemInformation parent, String separator) {
      this(displayText, parent.getInformationGeneratorClass(), separator, "");
   }

   SystemInformation(String displayText, SystemInformation parent) {
      this(displayText, parent, "");
   }

   SystemInformation(String displayText, Class<?> informationGeneratorClass) {
      this(displayText, informationGeneratorClass, "", "");
   }

   public String getDisplayText() {
      return this.displayText;
   }

   public Class<?> getInformationGeneratorClass() {
      return this.informationGeneratorClass;
   }

   public String getSeparator() {
      return this.separator;
   }

   public String getSubSeparator() {
      return this.subSeparator;
   }
}
