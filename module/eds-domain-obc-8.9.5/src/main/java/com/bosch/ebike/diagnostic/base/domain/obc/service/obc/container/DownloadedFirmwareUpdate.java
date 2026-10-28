package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.container;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfoBes3;
import java.nio.file.Path;
import java.util.Objects;

public class DownloadedFirmwareUpdate extends IbdVersionInfoBes3 {
   protected final Path path;

   public DownloadedFirmwareUpdate(IbdVersionInfoBes3 baseInfo, Path path) {
      super(
         baseInfo.getUpdateSetId(),
         baseInfo.getId(),
         baseInfo.getName(),
         baseInfo.getProductCodePattern(),
         baseInfo.getSerialNumber(),
         baseInfo.getDescription(),
         baseInfo.getType(),
         baseInfo.getVersion(),
         baseInfo.getHardwareSoftwareVersion(),
         baseInfo.getDownloadUrl(),
         baseInfo.getLocalizedReleaseNotes(),
         baseInfo.getPki()
      );
      this.path = path;
   }

   public Path getPath() {
      return this.path;
   }

   @Override
   public int hashCode() {
      int prime = 31;
      int result = super.hashCode();
      return 31 * result + Objects.hash(this.path);
   }

   @Override
   public boolean equals(Object obj) {
      if (obj == null) {
         return false;
      }

      if (this == obj) {
         return true;
      }

      if (!super.equals(obj)) {
         return false;
      }

      if (this.getClass() != obj.getClass()) {
         return false;
      }

      DownloadedFirmwareUpdate other = (DownloadedFirmwareUpdate)obj;
      return Objects.equals(this.path, other.path);
   }
}
