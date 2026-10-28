package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc;

import com.vdurmont.semver4j.Semver;
import java.time.OffsetDateTime;
import org.jetbrains.annotations.Nullable;

public final class TimeDateContainerInfo {
   private final long nonce;
   private final String productCode;
   private final String serialNumber;
   private final String partNumber;
   private final Semver softwareVersion;
   private final Semver hardwareSoftwareVersion;
   private final OffsetDateTime currentDateTime;

   public TimeDateContainerInfo(
      long nonce,
      String productCode,
      String serialNumber,
      String partNumber,
      Semver softwareVersion,
      Semver hardwareSoftwareVersion,
      OffsetDateTime currentDateTime
   ) {
      this.nonce = nonce;
      this.productCode = productCode;
      this.serialNumber = serialNumber;
      this.partNumber = partNumber;
      this.softwareVersion = softwareVersion;
      this.hardwareSoftwareVersion = hardwareSoftwareVersion;
      this.currentDateTime = currentDateTime;
   }

   public long getNonce() {
      return this.nonce;
   }

   public String getProductCode() {
      return this.productCode;
   }

   public String getSerialNumber() {
      return this.serialNumber;
   }

   public String getPartNumber() {
      return this.partNumber;
   }

   @Nullable
   public Semver getSoftwareVersion() {
      return this.softwareVersion;
   }

   @Nullable
   public Semver getHardwareSoftwareVersion() {
      return this.hardwareSoftwareVersion;
   }

   public OffsetDateTime getCurrentDateTime() {
      return this.currentDateTime;
   }
}
