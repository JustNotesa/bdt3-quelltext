package com.bosch.ebike.diagnostic.base.domain.service.systeminformation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import oshi.SystemInfo;
import oshi.hardware.NetworkIF;
import oshi.util.FormatUtil;

class NetworkInterfaceInfos extends AbstractBasicSystemInformation {
   private final ArrayList<LinkedHashMap<SystemInformation, String>> networkInterfaceData = new ArrayList<>();

   @Override
   public void makeSnapshot(SystemInfo systemInfo) {
      this.networkInterfaceData.forEach(Map::clear);
      this.networkInterfaceData.clear();
      List<NetworkIF> networkIFS = systemInfo.getHardware().getNetworkIFs();
      networkIFS.forEach(networkIF -> {
         LinkedHashMap<SystemInformation, String> networkInfo = new LinkedHashMap<>();
         networkInfo.put(SystemInformation.NETWORK_INTERFACE_NAME, networkIF.getName());
         networkInfo.put(SystemInformation.NETWORK_INTERFACE_DISPLAY_NAME, networkIF.getDisplayName());
         networkInfo.put(SystemInformation.NETWORK_INTERFACE_MAC_ADDRESS, networkIF.getMacaddr());
         networkInfo.put(SystemInformation.NETWORK_INTERFACE_MTU, String.valueOf(networkIF.getMTU()));
         networkInfo.put(SystemInformation.NETWORK_INTERFACE_SPEED, FormatUtil.formatValue(networkIF.getSpeed(), "bps"));
         networkInfo.put(SystemInformation.NETWORK_INTERFACE_IPV4ADDRESS, Arrays.toString(networkIF.getIPv4addr()));
         networkInfo.put(SystemInformation.NETWORK_INTERFACE_IPV6ADDRESS, Arrays.toString(networkIF.getIPv6addr()));
         networkInfo.put(SystemInformation.NETWORK_INTERFACE_BYTES_RECEIVED, FormatUtil.formatBytes(networkIF.getBytesRecv()));
         networkInfo.put(SystemInformation.NETWORK_INTERFACE_BYTES_SENT, FormatUtil.formatBytes(networkIF.getBytesSent()));
         networkInfo.put(SystemInformation.NETWORK_INTERFACE_PACKETS_RECEIVED, String.valueOf(networkIF.getPacketsRecv()));
         networkInfo.put(SystemInformation.NETWORK_INTERFACE_PACKETS_SENT, String.valueOf(networkIF.getPacketsSent()));
         networkInfo.put(SystemInformation.NETWORK_INTERFACE_ERRORS_IN, String.valueOf(networkIF.getInErrors()));
         networkInfo.put(SystemInformation.NETWORK_INTERFACE_ERRORS_OUT, String.valueOf(networkIF.getOutErrors()));
         this.networkInterfaceData.add(networkInfo);
      });
   }

   @Override
   Map<SystemInformation, String> getInformationsMap(SystemInfo systemInfo) {
      this.makeSnapshot(systemInfo);
      Map<SystemInformation, String> result = new EnumMap<>(SystemInformation.class);
      result.put(SystemInformation.NETWORK_INTERFACE_COUNT, String.valueOf(this.networkInterfaceData.size()));
      this.networkInterfaceData
         .forEach(networkInterface -> networkInterface.forEach((key, value) -> result.merge(key, value, (v1, v2) -> v1 + key.getSeparator() + v2)));
      return result;
   }

   @Override
   void writeSnapshotToStringBuilder(StringBuilder stringBuilder) {
      String title = SystemInformation.NETWORK_INTERFACE.getDisplayText() + ": ";
      this.networkInterfaceData
         .forEach(
            value -> {
               this.printLinkedList(
                  title, (LinkedHashMap<SystemInformation, String>)value, AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1, stringBuilder
               );
               stringBuilder.append(AbstractBasicSystemInformation.LINE_SEPARATOR);
            }
         );
      if (this.networkInterfaceData.isEmpty()) {
         this.printString(title, null, stringBuilder);
      } else {
         stringBuilder.deleteCharAt(stringBuilder.lastIndexOf(AbstractBasicSystemInformation.LINE_SEPARATOR));
      }
   }
}
