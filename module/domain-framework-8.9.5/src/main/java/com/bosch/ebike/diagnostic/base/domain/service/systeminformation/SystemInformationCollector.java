package com.bosch.ebike.diagnostic.base.domain.service.systeminformation;

import java.util.Collection;
import java.util.Map;

public interface SystemInformationCollector {
   String getSystemId();

   String getSystemId(boolean var1);

   Map<SystemInformation, String> getInfos(Collection<SystemInformation> var1);

   String get(SystemInformation var1);
}
