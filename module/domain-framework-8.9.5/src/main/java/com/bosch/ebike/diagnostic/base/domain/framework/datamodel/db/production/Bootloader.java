package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Field;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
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
public class Bootloader extends DatabaseObject implements FirmwareLike {
   public static final Field<Bootloader, String> _pki = new Field<>("pki");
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
         return !(o instanceof Bootloader that)
            ? false
            : Objects.equals(this.getFilename(), that.getFilename())
               && Objects.equals(this.getHardwareSoftwareVersion(), that.getHardwareSoftwareVersion())
               && Objects.equals(this.getIsDebug(), that.getIsDebug())
               && Objects.equals(this.getIsSample(), that.getIsSample())
               && Objects.equals(this.getMinimumRequiredOemSoftwareVersion(), that.getMinimumRequiredOemSoftwareVersion())
               && Objects.equals(this.getPath(), that.getPath())
               && Objects.equals(this.getProductCode(), that.getProductCode())
               && Objects.equals(this.getPki(), that.getPki())
               && Objects.equals(this.getSha256(), that.getSha256())
               && Objects.equals(this.getSoftwareVersion(), that.getSoftwareVersion())
               && Objects.equals(this.getMinimumRequiredBootloaderVersion(), that.getMinimumRequiredBootloaderVersion());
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
      return "Bootloader(filename="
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
