package com.bosch.ebike.diagnostic.base.domain.service.systeminformation;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import oshi.SystemInfo;
import oshi.hardware.Sensors;

class SensorsInfos extends AbstractBasicSystemInformation {
   private final LinkedHashMap<SystemInformation, String> sensorData = new LinkedHashMap<>();

   @Override
   public void makeSnapshot(SystemInfo systemInfo) {
      this.sensorData.clear();
      Sensors sensors = systemInfo.getHardware().getSensors();
      this.sensorData.put(SystemInformation.SENSORS_CPU_TEMPERATURE, String.valueOf(sensors.getCpuTemperature()));
      this.sensorData.put(SystemInformation.SENSORS_FAN_SPEED, Arrays.toString(sensors.getFanSpeeds()));
      this.sensorData.put(SystemInformation.SENSORS_CPU_VOLTAGE, String.valueOf(sensors.getCpuVoltage()));
   }

   @Override
   Map<SystemInformation, String> getInformationsMap(SystemInfo systemInfo) {
      this.makeSnapshot(systemInfo);
      return new EnumMap<>(this.sensorData);
   }

   @Override
   void writeSnapshotToStringBuilder(StringBuilder stringBuilder) {
      this.printLinkedList(
         SystemInformation.SENSORS.getDisplayText() + ": ", this.sensorData, AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1, stringBuilder
      );
   }
}
