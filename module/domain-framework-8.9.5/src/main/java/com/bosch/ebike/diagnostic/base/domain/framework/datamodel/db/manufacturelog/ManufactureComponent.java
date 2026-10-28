package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Transient;
import java.io.Serializable;
import java.util.Objects;
import java.util.StringJoiner;
import org.apache.commons.lang3.ObjectUtils;
import org.hibernate.annotations.Proxy;

@Entity
@Proxy(lazy = false)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class ManufactureComponent extends DatabaseObject implements Serializable {
   private static final long serialVersionUID = -8121789928124031108L;
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   @JsonProperty(".bootloaderSwVersion")
   private String bootloaderSwVersion = "";
   @JsonProperty(".hardwareVersion")
   private String hwVersion = "";
   @JsonProperty(".partNumber")
   private String partNumber = "";
   @JsonProperty(".productCode")
   private String productCode = "";
   @JsonProperty(".productName")
   private String productName = "";
   @JsonProperty(".serialNumber")
   private String serialNumber = "";
   @JsonProperty(".dateOfManufacture")
   private String dateOfManufacture = "";
   @JsonProperty(".softwareVersion")
   private String swVersion = "";
   @JsonProperty(".hardwareSoftwareVersion")
   private String hwSwVersion = "";

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   public String getBootloaderSwVersion() {
      return this.bootloaderSwVersion;
   }

   public void setBootloaderSwVersion(String bootloaderSwVersion) {
      this.bootloaderSwVersion = ObjectUtils.defaultIfNull(bootloaderSwVersion, "");
   }

   public String getHwVersion() {
      return this.hwVersion;
   }

   public void setHwVersion(String hwVersion) {
      this.hwVersion = ObjectUtils.defaultIfNull(hwVersion, "");
   }

   public String getPartNumber() {
      return this.partNumber;
   }

   public void setPartNumber(String partNumber) {
      this.partNumber = ObjectUtils.defaultIfNull(partNumber, "");
   }

   public String getProductCode() {
      return this.productCode;
   }

   public void setProductCode(String productCode) {
      this.productCode = ObjectUtils.defaultIfNull(productCode, "");
   }

   public String getProductName() {
      return this.productName;
   }

   public void setProductName(String productName) {
      this.productName = ObjectUtils.defaultIfNull(productName, "");
   }

   public String getSerialNumber() {
      return this.serialNumber;
   }

   public void setSerialNumber(String serialNumber) {
      this.serialNumber = ObjectUtils.defaultIfNull(serialNumber, "");
   }

   public String getDateOfManufacture() {
      return this.dateOfManufacture;
   }

   public void setDateOfManufacture(String dateOfManufacture) {
      this.dateOfManufacture = ObjectUtils.defaultIfNull(dateOfManufacture, "");
   }

   public String getSwVersion() {
      return this.swVersion;
   }

   public void setSwVersion(String swVersion) {
      this.swVersion = ObjectUtils.defaultIfNull(swVersion, "");
   }

   public String getHwSwVersion() {
      return this.hwSwVersion;
   }

   public void setHwSwVersion(String hwSwVersion) {
      this.hwSwVersion = ObjectUtils.defaultIfNull(hwSwVersion, "");
   }

   @Override
   public String toString() {
      return new StringJoiner(", ", ManufactureComponent.class.getSimpleName() + "[", "]")
         .add("bootloaderSwVersion='" + this.bootloaderSwVersion + "'")
         .add("hwVersion='" + this.hwVersion + "'")
         .add("partNumber='" + this.partNumber + "'")
         .add("productCode='" + this.productCode + "'")
         .add("productName='" + this.productName + "'")
         .add("serialNumber='" + this.serialNumber + "'")
         .add("dateOfManufacture='" + this.dateOfManufacture + "'")
         .add("swVersion='" + this.swVersion + "'")
         .add("hwSwVersion='" + this.hwSwVersion + "'")
         .toString();
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof ManufactureComponent that)
            ? false
            : Objects.equals(this.getBootloaderSwVersion(), that.getBootloaderSwVersion())
               && Objects.equals(this.getHwVersion(), that.getHwVersion())
               && Objects.equals(this.getPartNumber(), that.getPartNumber())
               && Objects.equals(this.getProductCode(), that.getProductCode())
               && Objects.equals(this.getProductName(), that.getProductName())
               && Objects.equals(this.getSerialNumber(), that.getSerialNumber())
               && Objects.equals(this.getDateOfManufacture(), that.getDateOfManufacture())
               && Objects.equals(this.getSwVersion(), that.getSwVersion())
               && Objects.equals(this.getHwSwVersion(), that.getHwSwVersion());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(
         this.getBootloaderSwVersion(),
         this.getHwVersion(),
         this.getPartNumber(),
         this.getProductCode(),
         this.getProductName(),
         this.getSerialNumber(),
         this.getDateOfManufacture(),
         this.getSwVersion(),
         this.getHwSwVersion()
      );
   }
}
