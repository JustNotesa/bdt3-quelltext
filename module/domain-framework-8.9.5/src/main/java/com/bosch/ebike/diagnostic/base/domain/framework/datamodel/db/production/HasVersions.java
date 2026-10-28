package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production;

import org.jetbrains.annotations.NotNull;

public interface HasVersions {
   @NotNull
   String getSoftwareVersion();

   @NotNull
   String getHardwareSoftwareVersion();

   @NotNull
   String getMinimumRequiredBootloaderVersion();

   @NotNull
   String getMinimumRequiredOemSoftwareVersion();
}
