package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Field;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Transient;
import java.io.Serializable;
import java.util.Objects;
import org.apache.commons.lang3.ObjectUtils;
import org.hibernate.annotations.Proxy;

@Entity
@Proxy(lazy = false)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class ManufactureData extends DatabaseObject implements Serializable {
   private static final long serialVersionUID = 8269804083140761200L;
   public static final String TABLE_NAME = "manufacturedata";
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   public static final Field<ManufactureData, String> _connectedBleDevices = new Field<>("connectedBleDevices");
   public static final Field<ManufactureData, String> _oemBikeModelId = new Field<>("oemBikeModelId");
   public static final Field<ManufactureData, String> _installationMethod = new Field<>("installationMethod");
   @JsonProperty("eBikeId")
   private String bikeId = "";
   @JsonProperty("configurationName")
   private String configurationName = "";
   @JsonProperty("isConfigurationModified")
   private Boolean configurationModified = false;
   @JsonProperty("releaseSetId")
   private String releaseSetId = "";
   @JsonProperty("releaseSetName")
   private String releaseSetName = "";
   @JsonProperty("containerBrandId")
   private String containerBrandId = "";
   @JsonProperty("containerBrandName")
   private String containerBrandName = "";
   @JsonProperty("datasetId")
   private String datasetId = "";
   @JsonProperty("hsmId")
   private String hsmId = "";
   @JsonProperty("frontWheelSpeedSensorAssemblyTest")
   private String frontWheelSpeedSensorAssemblyTest = "";
   @JsonProperty("rearWheelSpeedSensorAssemblyTest")
   private String rearWheelSpeedSensorAssemblyTest = "";
   @JsonProperty("connectedBleDevices")
   private String connectedBleDevices;
   @JsonProperty("oemBikeModelId")
   private String oemBikeModelId;
   @JsonProperty("installationMethod")
   private String installationMethod;

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   public String getBikeId() {
      return this.bikeId;
   }

   public void setBikeId(String bikeId) {
      this.bikeId = ObjectUtils.defaultIfNull(bikeId, "");
   }

   public String getConfigurationName() {
      return this.configurationName;
   }

   public void setConfigurationName(String configurationName) {
      this.configurationName = ObjectUtils.defaultIfNull(configurationName, "");
   }

   public Boolean getConfigurationModified() {
      return this.configurationModified;
   }

   public void setConfigurationModified(Boolean configurationModified) {
      this.configurationModified = configurationModified;
   }

   public String getReleaseSetId() {
      return this.releaseSetId;
   }

   public void setReleaseSetId(String releaseSetId) {
      this.releaseSetId = ObjectUtils.defaultIfNull(releaseSetId, "");
   }

   public String getReleaseSetName() {
      return this.releaseSetName;
   }

   public void setReleaseSetName(String releaseSetName) {
      this.releaseSetName = ObjectUtils.defaultIfNull(releaseSetName, "");
   }

   public String getContainerBrandId() {
      return this.containerBrandId;
   }

   public void setContainerBrandId(String containerBrandId) {
      this.containerBrandId = ObjectUtils.defaultIfNull(containerBrandId, "");
   }

   public String getContainerBrandName() {
      return this.containerBrandName;
   }

   public void setContainerBrandName(String containerBrandName) {
      this.containerBrandName = ObjectUtils.defaultIfNull(containerBrandName, "");
   }

   public String getDatasetId() {
      return this.datasetId;
   }

   public void setDatasetId(String datasetId) {
      this.datasetId = ObjectUtils.defaultIfNull(datasetId, "");
   }

   public String getHsmId() {
      return this.hsmId;
   }

   public void setHsmId(String hsmId) {
      this.hsmId = ObjectUtils.defaultIfNull(hsmId, "");
   }

   public void setFrontWheelSpeedSensorAssemblyTest(String frontWheelSpeedSensorAssemblyTest) {
      this.frontWheelSpeedSensorAssemblyTest = frontWheelSpeedSensorAssemblyTest;
   }

   public String getFrontWheelSpeedSensorAssemblyTest() {
      return this.frontWheelSpeedSensorAssemblyTest;
   }

   public void setRearWheelSpeedSensorAssemblyTest(String rearWheelSpeedSensorAssemblyTest) {
      this.rearWheelSpeedSensorAssemblyTest = rearWheelSpeedSensorAssemblyTest;
   }

   public String getRearWheelSpeedSensorAssemblyTest() {
      return this.rearWheelSpeedSensorAssemblyTest;
   }

   public String getConnectedBleDevices() {
      return this.connectedBleDevices;
   }

   public void setConnectedBleDevices(String connectedBleDevices) {
      this.connectedBleDevices = connectedBleDevices;
   }

   public String getOemBikeModelId() {
      return this.oemBikeModelId;
   }

   public void setOemBikeModelId(String oemBikeModelId) {
      this.oemBikeModelId = oemBikeModelId;
   }

   public String getInstallationMethod() {
      return this.installationMethod;
   }

   public void setInstallationMethod(String installationMethod) {
      this.installationMethod = installationMethod;
   }

   @Override
   public String toString() {
      return "ManufactureData [bikeId="
         + this.bikeId
         + ", configurationName="
         + this.configurationName
         + ", isConfigurationModified="
         + this.configurationModified
         + ", productionContainer="
         + this.releaseSetId
         + ", dataSetId="
         + this.datasetId
         + ", hsmId="
         + this.hsmId
         + ", frontWheelSpeedSensorAssemblyTest="
         + this.frontWheelSpeedSensorAssemblyTest
         + ", rearWheelSpeedSensorAssemblyTest="
         + this.rearWheelSpeedSensorAssemblyTest
         + ", connectedBleDevices="
         + this.connectedBleDevices
         + ", oemBikeModelId="
         + this.oemBikeModelId
         + ", installationMethod="
         + this.installationMethod
         + "]";
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof ManufactureData that)
            ? false
            : Objects.equals(this.getBikeId(), that.getBikeId())
               && Objects.equals(this.getConfigurationName(), that.getConfigurationName())
               && Objects.equals(this.getConfigurationModified(), that.getConfigurationModified())
               && Objects.equals(this.getReleaseSetId(), that.getReleaseSetId())
               && Objects.equals(this.getReleaseSetName(), that.getReleaseSetName())
               && Objects.equals(this.getContainerBrandId(), that.getContainerBrandId())
               && Objects.equals(this.getContainerBrandName(), that.getContainerBrandName())
               && Objects.equals(this.getDatasetId(), that.getDatasetId())
               && Objects.equals(this.getHsmId(), that.getHsmId())
               && Objects.equals(this.getFrontWheelSpeedSensorAssemblyTest(), that.getFrontWheelSpeedSensorAssemblyTest())
               && Objects.equals(this.getRearWheelSpeedSensorAssemblyTest(), that.getRearWheelSpeedSensorAssemblyTest())
               && Objects.equals(this.getConnectedBleDevices(), that.getConnectedBleDevices())
               && Objects.equals(this.getOemBikeModelId(), that.getOemBikeModelId())
               && Objects.equals(this.getInstallationMethod(), that.getInstallationMethod());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(
         this.getBikeId(),
         this.getConfigurationName(),
         this.getConfigurationModified(),
         this.getReleaseSetId(),
         this.getReleaseSetName(),
         this.getContainerBrandId(),
         this.getContainerBrandName(),
         this.getDatasetId(),
         this.getHsmId(),
         this.getFrontWheelSpeedSensorAssemblyTest(),
         this.getRearWheelSpeedSensorAssemblyTest(),
         this.getConnectedBleDevices(),
         this.getOemBikeModelId(),
         this.getInstallationMethod()
      );
   }
}
