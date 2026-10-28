package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc;

import com.vdurmont.semver4j.Semver;
import java.util.UUID;

public class VersionInfoUpToDate extends IbdVersionInfoBes3 {
   public VersionInfoUpToDate(
      UUID updateSetId,
      String obcId,
      String name,
      String productCode,
      String description,
      IbdVersionInfo.Type type,
      Semver version,
      String downloadUrl,
      String localizedReleaseNotes,
      String pki
   ) {
      super(updateSetId, obcId, null, productCode, null, description, type, version, null, downloadUrl, localizedReleaseNotes, pki);
   }

   public VersionInfoUpToDate(IbdVersionInfoBes3 ibdVersionInfo) {
      super(
         ibdVersionInfo.getUpdateSetId(),
         ibdVersionInfo.getId(),
         ibdVersionInfo.getName(),
         ibdVersionInfo.getProductCodePattern(),
         null,
         ibdVersionInfo.getDescription(),
         ibdVersionInfo.getType(),
         ibdVersionInfo.getVersion(),
         null,
         ibdVersionInfo.getDownloadUrl(),
         ibdVersionInfo.getLocalizedReleaseNotes(),
         ibdVersionInfo.getPki()
      );
   }
}
