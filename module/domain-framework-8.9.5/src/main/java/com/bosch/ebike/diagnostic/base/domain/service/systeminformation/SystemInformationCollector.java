package com.bosch.ebike.diagnostic.base.domain.service.systeminformation;

import java.util.Collection;
import java.util.Map;

public interface SystemInformationCollector {
   String getSystemId();

   String getSystemId(boolean logToHwid);

   Map<SystemInformation, String> getInfos(Collection<SystemInformation> systemInfos);

   String get(SystemInformation systemInformation);
}
