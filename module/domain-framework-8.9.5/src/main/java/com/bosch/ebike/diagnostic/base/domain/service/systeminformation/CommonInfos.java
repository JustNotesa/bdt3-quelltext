package com.bosch.ebike.diagnostic.base.domain.service.systeminformation;

import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import oshi.SystemInfo;
import oshi.hardware.Baseboard;
import oshi.hardware.ComputerSystem;
import oshi.hardware.Firmware;

class CommonInfos extends AbstractBasicSystemInformation {
   private final LinkedHashMap<SystemInformation, String> baseData = new LinkedHashMap<>();
   private final LinkedHashMap<SystemInformation, String> firmwareData = new LinkedHashMap<>();
   private final LinkedHashMap<SystemInformation, String> baseboardData = new LinkedHashMap<>();

   @Override
   public void makeSnapshot(SystemInfo systemInfo) {
      ComputerSystem computerSystem = systemInfo.getHardware().getComputerSystem();
      Firmware firmware = computerSystem.getFirmware();
      Baseboard baseboard = computerSystem.getBaseboard();
      this.getBaseData(computerSystem);
      this.getFirmwareData(firmware);
      this.getBaseboardData(baseboard);
   }

   @Override
   Map<SystemInformation, String> getInformationsMap(SystemInfo systemInfo) {
      if (this.baseData.isEmpty() || this.firmwareData.isEmpty() || this.baseboardData.isEmpty()) {
         this.makeSnapshot(systemInfo);
      }

      Map<SystemInformation, String> map = new EnumMap<>(this.baseData);
      this.firmwareData.forEach(map::put);
      this.baseboardData.forEach(map::put);
      return map;
   }

   @Override
   void writeSnapshotToStringBuilder(StringBuilder stringBuilder) {
      this.printLinkedList(
         SystemInformation.COMPUTER_SYSTEM.getDisplayText() + ": ", this.baseData, AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1, stringBuilder
      );
      this.printLinkedList(
         AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1 + SystemInformation.BIOS_FIRMWARE.getDisplayText() + ": ",
         this.firmwareData,
         AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_2,
         stringBuilder
      );
      this.printLinkedList(
         AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1 + SystemInformation.MOTHERBOARD.getDisplayText() + ": ",
         this.baseboardData,
         AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_2,
         stringBuilder
      );
   }

   private void getBaseData(ComputerSystem computerSystem) {
      this.baseData.clear();
      this.baseData.put(SystemInformation.COMPUTER_SYSTEM_MANUFACTURER, computerSystem.getManufacturer());
      this.baseData.put(SystemInformation.COMPUTER_SYSTEM_MODEL, computerSystem.getModel());
      this.baseData.put(SystemInformation.COMPUTER_SYSTEM_SERIALNUMBER, computerSystem.getSerialNumber());
   }

   private void getFirmwareData(Firmware firmware) {
      this.firmwareData.clear();
      this.firmwareData.put(SystemInformation.BIOS_FIRMWARE_MANUFACTURER, firmware.getManufacturer());
      this.firmwareData.put(SystemInformation.BIOS_FIRMWARE_NAME, firmware.getName());
      this.firmwareData.put(SystemInformation.BIOS_FIRMWARE_DESCRIPTION, firmware.getDescription());
      this.firmwareData.put(SystemInformation.BIOS_FIRMWARE_VERSION, firmware.getVersion());
      this.firmwareData.put(SystemInformation.BIOS_FIRMWARE_RELEASE_DATE, firmware.getReleaseDate());
   }

   private void getBaseboardData(Baseboard baseboard) {
      this.baseboardData.clear();
      this.baseboardData.put(SystemInformation.MOTHERBOARD_MANUFACTURER, baseboard.getManufacturer());
      this.baseboardData.put(SystemInformation.MOTHERBOARD_MODEL, baseboard.getModel());
      this.baseboardData.put(SystemInformation.MOTHERBOARD_VERSION, baseboard.getVersion());
      this.baseboardData.put(SystemInformation.MOTHERBOARD_SERIALNUMBER, baseboard.getSerialNumber());
   }
}
