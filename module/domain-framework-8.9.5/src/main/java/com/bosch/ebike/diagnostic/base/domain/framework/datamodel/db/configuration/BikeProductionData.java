package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration;

import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ForceFlashController;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.common.common.util.ByteUtils;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator.Mode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BikeProductionData {
   @NotNull
   private final ConfigurationData configurationData;
   @Nullable
   private final DateDDMMYYYY manufactureDate;
   @Nullable
   private final String oemBikeModelId;
   @NotNull
   private final String bikeId;
   @Nullable
   private final String note;
   @Nullable
   private final String batteryKeyLockNumber;
   @NotNull
   private final Set<Integer> superfluousBleDevices = new HashSet<>();
   @NotNull
   private final Set<byte[]> bleMacAddresses = new HashSet<>();
   @JsonIgnore
   private final boolean modified;
   @JsonIgnore
   private final boolean editWithoutContainer;
   @JsonIgnore
   private final Set<Component> blacklistedComponentsFlash = new HashSet<>();
   @JsonIgnore
   private final Set<Component> blacklistedComponentsConfiguration = new HashSet<>();
   @JsonIgnore
   private final ForceFlashController.ForceFlashMode forceFlashMode;
   @JsonIgnore
   private final boolean flashedFromProduction;
   @JsonIgnore
   private final InstallationMethod installationMethod;

   @JsonCreator(mode = Mode.PROPERTIES)
   public BikeProductionData(
      @JsonProperty("configurationData") ConfigurationData configurationData,
      @JsonProperty("manufactureDate") DateDDMMYYYY manufactureDate,
      @JsonProperty("oemBikeModelId") String oemBikeModelId,
      @JsonProperty("bikeId") String bikeId,
      @JsonProperty("note") String note,
      @JsonProperty("batteryKeyLockNumber") String batteryKeyLockNumber
   ) {
      this(
         configurationData,
         manufactureDate,
         oemBikeModelId,
         bikeId,
         note,
         batteryKeyLockNumber,
         false,
         false,
         ForceFlashController.ForceFlashMode.NONE,
         false,
         InstallationMethod.NORMAL
      );
   }

   public BikeProductionData(
      @NotNull ConfigurationData configurationData,
      @Nullable DateDDMMYYYY manufactureDate,
      @Nullable String oemBikeModelId,
      @NotNull String bikeId,
      @Nullable String note,
      @Nullable String batteryKeyLockNumber,
      boolean modified,
      boolean editWithoutContainer,
      ForceFlashController.ForceFlashMode forceFlashMode,
      boolean flashedFromProduction,
      @NotNull InstallationMethod installationMethod
   ) {
      this.configurationData = configurationData;
      this.manufactureDate = manufactureDate;
      this.oemBikeModelId = oemBikeModelId;
      this.bikeId = bikeId;
      this.note = note;
      this.batteryKeyLockNumber = batteryKeyLockNumber;
      this.modified = modified;
      this.editWithoutContainer = editWithoutContainer;
      this.forceFlashMode = forceFlashMode;
      this.flashedFromProduction = flashedFromProduction;
      this.installationMethod = installationMethod;
   }

   public BikeProductionData(
      ConfigurationData configurationData,
      @Nullable DateDDMMYYYY manufactureDate,
      String oemBikeModelId,
      String bikeId,
      String note,
      String batteryKeyLockNumber,
      boolean modified,
      boolean editWithoutContainer,
      ForceFlashController.ForceFlashMode forceFlashMode
   ) {
      this(
         configurationData,
         manufactureDate,
         oemBikeModelId,
         bikeId,
         note,
         batteryKeyLockNumber,
         modified,
         editWithoutContainer,
         forceFlashMode,
         false,
         InstallationMethod.NORMAL
      );
   }

   @NotNull
   public ConfigurationData getConfigurationData() {
      return this.configurationData;
   }

   @Nullable
   public DateDDMMYYYY getManufactureDate() {
      return this.manufactureDate;
   }

   @Nullable
   public String getOemBikeModelId() {
      return this.oemBikeModelId;
   }

   @NotNull
   public String getBikeId() {
      return this.bikeId;
   }

   @Nullable
   public String getNote() {
      return this.note;
   }

   @Nullable
   public String getBatteryKeyLockNumber() {
      return this.batteryKeyLockNumber;
   }

   public boolean isModified() {
      return this.modified;
   }

   public boolean isEditWithoutContainer() {
      return this.editWithoutContainer;
   }

   public Set<Component> getBlacklistedComponentsFlash() {
      return this.blacklistedComponentsFlash;
   }

   public void setBlacklistedComponentsFlash(Set<Component> blacklistedComponentsFlash) {
      this.blacklistedComponentsFlash.clear();
      this.blacklistedComponentsFlash.addAll(blacklistedComponentsFlash);
   }

   public Set<Component> getBlacklistedComponentsConfiguration() {
      return this.blacklistedComponentsConfiguration;
   }

   public void setBlacklistedComponentsConfiguration(Set<Component> blacklistedComponentsConfiguration) {
      this.blacklistedComponentsConfiguration.clear();
      this.blacklistedComponentsConfiguration.addAll(blacklistedComponentsConfiguration);
   }

   public ForceFlashController.ForceFlashMode getForceFlashMode() {
      return this.forceFlashMode;
   }

   public boolean isFlashedFromProduction() {
      return this.flashedFromProduction;
   }

   public void setSuperfluousBleDevices(Collection<Integer> addresses) {
      this.superfluousBleDevices.clear();
      this.superfluousBleDevices.addAll(addresses);
   }

   public List<Integer> getSuperfluousBleDevices() {
      return new ArrayList<>(this.superfluousBleDevices);
   }

   public void setBleMacAddresses(Collection<byte[]> addresses) {
      this.bleMacAddresses.clear();
      this.bleMacAddresses.addAll(addresses);
   }

   public List<byte[]> getBleMacAddresses() {
      return new ArrayList<>(this.bleMacAddresses);
   }

   public InstallationMethod getInstallationMethod() {
      return this.installationMethod;
   }

   @Override
   public String toString() {
      return "BikeProductionData{configurationData="
         + this.configurationData
         + ", manufactureDate="
         + this.manufactureDate
         + ", oemBikeModelId='"
         + this.oemBikeModelId
         + "', bikeId='"
         + this.bikeId
         + "', note='"
         + this.note
         + "', batteryKeyLockNumber='"
         + this.batteryKeyLockNumber
         + "', superfluousBleDevices="
         + this.superfluousBleDevices
         + ", bleMacAddresses="
         + this.bleMacAddresses.stream().map(ByteUtils::formatMacAddress).toList()
         + ", modified="
         + this.modified
         + ", editWithoutContainer="
         + this.editWithoutContainer
         + ", blacklistedComponentsFlash="
         + this.blacklistedComponentsFlash
         + ", blacklistedComponentsConfiguration="
         + this.blacklistedComponentsConfiguration
         + ", forceFlashMode="
         + this.forceFlashMode
         + ", flashedFromProduction="
         + this.flashedFromProduction
         + "}";
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else if (!(o instanceof BikeProductionData that)) {
         return false;
      } else {
         List<byte[]> thatBleMacAddresses = that.getBleMacAddresses();
         return this.isModified() == that.isModified()
            && this.isEditWithoutContainer() == that.isEditWithoutContainer()
            && this.isFlashedFromProduction() == that.isFlashedFromProduction()
            && this.getConfigurationData().equals(that.getConfigurationData())
            && Objects.equals(this.getManufactureDate(), that.getManufactureDate())
            && Objects.equals(this.getOemBikeModelId(), that.getOemBikeModelId())
            && this.getBikeId().equals(that.getBikeId())
            && Objects.equals(this.getNote(), that.getNote())
            && Objects.equals(this.getBatteryKeyLockNumber(), that.getBatteryKeyLockNumber())
            && this.superfluousBleDevices.size() == that.getSuperfluousBleDevices().size()
            && this.superfluousBleDevices.containsAll(that.getSuperfluousBleDevices())
            && this.bleMacAddresses.size() == thatBleMacAddresses.size()
            && this.bleMacAddresses.stream().allMatch(mac1 -> thatBleMacAddresses.stream().anyMatch(mac2 -> Arrays.equals(mac1, mac2)))
            && Objects.equals(this.getBlacklistedComponentsFlash(), that.getBlacklistedComponentsFlash())
            && Objects.equals(this.getBlacklistedComponentsConfiguration(), that.getBlacklistedComponentsConfiguration())
            && this.getForceFlashMode() == that.getForceFlashMode();
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(
         this.getConfigurationData(),
         this.getManufactureDate(),
         this.getOemBikeModelId(),
         this.getBikeId(),
         this.getNote(),
         this.getBatteryKeyLockNumber(),
         this.getSuperfluousBleDevices(),
         this.getBleMacAddresses(),
         this.isModified(),
         this.isEditWithoutContainer(),
         this.getBlacklistedComponentsFlash(),
         this.getBlacklistedComponentsConfiguration(),
         this.getForceFlashMode(),
         this.isFlashedFromProduction()
      );
   }
}
