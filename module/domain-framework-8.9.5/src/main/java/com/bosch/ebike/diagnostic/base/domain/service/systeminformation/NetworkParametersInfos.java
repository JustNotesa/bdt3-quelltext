package com.bosch.ebike.diagnostic.base.domain.service.systeminformation;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import oshi.SystemInfo;
import oshi.software.os.NetworkParams;

class NetworkParametersInfos extends AbstractBasicSystemInformation {
   private final LinkedHashMap<SystemInformation, String> networkParameterData = new LinkedHashMap<>();

   @Override
   public void makeSnapshot(SystemInfo systemInfo) {
      this.networkParameterData.clear();
      NetworkParams networkParams = systemInfo.getOperatingSystem().getNetworkParams();
      this.networkParameterData.put(SystemInformation.NETWORK_PARAMETER_HOST_NAME, networkParams.getHostName());
      this.networkParameterData.put(SystemInformation.NETWORK_PARAMETER_DOMAIN_NAME, networkParams.getDomainName());
      this.networkParameterData.put(SystemInformation.NETWORK_PARAMETER_DNS_SERVERS, Arrays.toString(networkParams.getDnsServers()));
      this.networkParameterData.put(SystemInformation.NETWORK_PARAMETER_DEFAULT_GATEWAY_IPV4, networkParams.getIpv4DefaultGateway());
      this.networkParameterData.put(SystemInformation.NETWORK_PARAMETER_DEFAULT_GATEWAY_IPV6, networkParams.getIpv6DefaultGateway());
   }

   @Override
   Map<SystemInformation, String> getInformationsMap(SystemInfo systemInfo) {
      this.makeSnapshot(systemInfo);
      return new EnumMap<>(this.networkParameterData);
   }

   @Override
   void writeSnapshotToStringBuilder(StringBuilder stringBuilder) {
      this.printLinkedList(
         SystemInformation.NETWORK_PARAMETER.getDisplayText() + ": ",
         this.networkParameterData,
         AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1,
         stringBuilder
      );
   }
}
