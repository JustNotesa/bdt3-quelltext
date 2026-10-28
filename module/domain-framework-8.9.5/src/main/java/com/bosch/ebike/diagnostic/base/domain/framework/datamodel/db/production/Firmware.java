package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Field;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vdurmont.semver4j.Semver;
import jakarta.persistence.Basic;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Transient;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Proxy;
import org.jetbrains.annotations.NotNull;

@Entity
@Proxy(lazy = false)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Firmware extends DatabaseObject implements FirmwareLike {
   public static final Field<Firmware, String> _pki = new Field<>("pki");
   public static final Semver BDU_FIRST_MY23_VERSION_WITH_CONNECT_MODULE_READINESS = new Semver("3.0.0");
   public static final Semver BDU_FIRST_MY23_VERSION_WITH_OEM_BIKE_MODEL_ID = new Semver("4.4.0");
   public static final Semver BRC_FIRST_MY23_VERSION_WITH_BAS_AND_BCM_COMPATIBILITY = new Semver("3.11.0");
   public static final Semver BDU_FIRST_MY23_VERSION_WITH_RANGE_EXTENDER_COMPATIBILITY = new Semver("3.8.0");
   public static final Semver BRC_FIRST_MY23_VERSION_WITH_BLE_COMPATIBILITY = new Semver("3.22.0");
   public static final Semver BDU_FIRST_MY23_VERSION_WITH_MPP_COMPATIBILITY = new Semver("4.4.0");
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   private String filename;
   private String hardwareSoftwareVersion;
   private Boolean isDebug;
   private Boolean isSample;
   private String minimumRequiredOemSoftwareVersion;
   private String path;
   private String productCode;
   private String pki = "UNKNOWN";
   private String sha256;
   private String softwareVersion;
   private String minimumRequiredBootloaderVersion;

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   @JsonIgnore
   @Transient
   @Override
   public Path getFilePath() {
      return Paths.get(this.getPath(), this.getFilename());
   }

   public String getFilename() {
      return this.filename;
   }

   @NotNull
   @Override
   public String getHardwareSoftwareVersion() {
      return this.hardwareSoftwareVersion;
   }

   public Boolean getIsDebug() {
      return this.isDebug;
   }

   @Override
   public Boolean getIsSample() {
      return this.isSample;
   }

   @NotNull
   @Override
   public String getMinimumRequiredOemSoftwareVersion() {
      return this.minimumRequiredOemSoftwareVersion;
   }

   public String getPath() {
      return this.path;
   }

   @Override
   public String getProductCode() {
      return this.productCode;
   }

   @Basic
   @ColumnDefault("'UNKNOWN'")
   @Override
   public String getPki() {
      return this.pki;
   }

   public String getSha256() {
      return this.sha256;
   }

   @NotNull
   @Override
   public String getSoftwareVersion() {
      return this.softwareVersion;
   }

   @NotNull
   @Override
   public String getMinimumRequiredBootloaderVersion() {
      return this.minimumRequiredBootloaderVersion;
   }

   public void setFilename(String filename) {
      this.filename = filename;
   }

   public void setHardwareSoftwareVersion(String hardwareSoftwareVersion) {
      this.hardwareSoftwareVersion = hardwareSoftwareVersion;
   }

   public void setIsDebug(Boolean isDebug) {
      this.isDebug = isDebug;
   }

   public void setIsSample(Boolean isSample) {
      this.isSample = isSample;
   }

   public void setMinimumRequiredOemSoftwareVersion(String minimumRequiredOemSoftwareVersion) {
      this.minimumRequiredOemSoftwareVersion = minimumRequiredOemSoftwareVersion;
   }

   public void setPath(String path) {
      this.path = path;
   }

   public void setProductCode(String productCode) {
      this.productCode = productCode;
   }

   @Override
   public void setPki(String pki) {
      this.pki = pki;
   }

   public void setSha256(String sha256) {
      this.sha256 = sha256;
   }

   public void setSoftwareVersion(String softwareVersion) {
      this.softwareVersion = softwareVersion;
   }

   public void setMinimumRequiredBootloaderVersion(String minimumRequiredBootloaderVersion) {
      this.minimumRequiredBootloaderVersion = minimumRequiredBootloaderVersion;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof Firmware firmware)
            ? false
            : Objects.equals(this.getFilename(), firmware.getFilename())
               && Objects.equals(this.getHardwareSoftwareVersion(), firmware.getHardwareSoftwareVersion())
               && Objects.equals(this.getIsDebug(), firmware.getIsDebug())
               && Objects.equals(this.getIsSample(), firmware.getIsSample())
               && Objects.equals(this.getMinimumRequiredOemSoftwareVersion(), firmware.getMinimumRequiredOemSoftwareVersion())
               && Objects.equals(this.getPath(), firmware.getPath())
               && Objects.equals(this.getProductCode(), firmware.getProductCode())
               && Objects.equals(this.getPki(), firmware.getPki())
               && Objects.equals(this.getSha256(), firmware.getSha256())
               && Objects.equals(this.getSoftwareVersion(), firmware.getSoftwareVersion())
               && Objects.equals(this.getMinimumRequiredBootloaderVersion(), firmware.getMinimumRequiredBootloaderVersion());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(
         this.getFilename(),
         this.getHardwareSoftwareVersion(),
         this.getIsDebug(),
         this.getIsSample(),
         this.getMinimumRequiredOemSoftwareVersion(),
         this.getPath(),
         this.getProductCode(),
         this.getPki(),
         this.getSha256(),
         this.getSoftwareVersion(),
         this.getMinimumRequiredBootloaderVersion()
      );
   }

   @Override
   public String toString() {
      return "Firmware(filename="
         + this.filename
         + ", hardwareSoftwareVersion="
         + this.hardwareSoftwareVersion
         + ", isDebug="
         + this.isDebug
         + ", isSample="
         + this.isSample
         + ", minimumRequiredOemSoftwareVersion="
         + this.minimumRequiredOemSoftwareVersion
         + ", path="
         + this.path
         + ", productCode="
         + this.productCode
         + ", pki="
         + this.pki
         + ", sha256="
         + this.sha256
         + ", softwareVersion="
         + this.softwareVersion
         + ", minimumRequiredBootloaderVersion="
         + this.minimumRequiredBootloaderVersion
         + ")";
   }
}
