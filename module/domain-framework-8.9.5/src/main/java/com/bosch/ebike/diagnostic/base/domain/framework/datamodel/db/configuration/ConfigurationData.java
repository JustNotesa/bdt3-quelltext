package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationFolder;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationFolderKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSetKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.ChildObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DeletionTracked;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DeletionTracker;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Field;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.production.CompatibilityKey;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.ManufactureConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Gear;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Product;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.SpeedRegion;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.base.Strings;
import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.net.URI;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.Proxy;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Entity
@Proxy(lazy = false)
@Access(AccessType.PROPERTY)
@Table(
   name = "Configuration",
   indexes = {
         @Index(name = "config_created_idx", columnList = "created"),
         @Index(name = "config_modified_idx", columnList = "modified"),
         @Index(name = "config_parentid_idx", columnList = "parentId")
   }
)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class ConfigurationData extends ChildObject implements DeletionTracked<ConfigurationData.ConfigurationDeletion>, CompatibilityKey {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationData.class);
   public static final String TABLE_NAME = "Configuration";
   public static final String IDX_CREATED = "config_created_idx";
   public static final String IDX_MODIFIED = "config_modified_idx";
   public static final String IDX_PARENTID = "config_parentid_idx";
   public static final Field<ConfigurationData, Long> _parentId = new Field<>("parentId");
   public static final Field<ConfigurationData, Boolean> _absBuiltIn = new Field<>("absBuiltIn");
   public static final Field<ConfigurationData, String> _absCalibration = new Field<>("absCalibration");
   public static final Field<ConfigurationData, Boolean> _assistModesConfigurableIbd = new Field<>("assistModesConfigurableIbd");
   public static final Field<ConfigurationData, BikeCategoryEnum> _bikeCategory = new Field<>("bikeCategory");
   public static final Field<ConfigurationData, Short> _brakeHoseLengthFromCaliper = new Field<>("brakeHoseLengthFromCaliper");
   public static final Field<ConfigurationData, Short> _brakeHoseLengthFromCaliperChecksum = new Field<>("brakeHoseLengthFromCaliperChecksum");
   public static final Field<ConfigurationData, Short> _brakeHoseLengthFromMasterCylinder = new Field<>("brakeHoseLengthFromMasterCylinder");
   public static final Field<ConfigurationData, Short> _brakeHoseLengthFromMasterCylinderChecksum = new Field<>("brakeHoseLengthFromMasterCylinderChecksum");
   public static final Field<ConfigurationData, EConnectModuleReadiness> _connectModuleReadiness = new Field<>("connectModuleReadiness");
   public static final Field<ConfigurationData, Boolean> _rangeExtenderReadiness = new Field<>("rangeExtenderReadiness");
   public static final Field<ConfigurationData, String> _displayLanguage = new Field<>("displayLanguage");
   public static final Field<ConfigurationData, Boolean> _excludedFromProduction = new Field<>("excludedFromProduction");
   public static final Field<ConfigurationData, String> _folder = new Field<>("folder");
   public static final Field<ConfigurationData, Long> _folderId = new Field<>("folderId");
   public static final Field<ConfigurationData, String> _frontBrakeDiscCalliper = new Field<>("frontBrakeDiscCalliper");
   public static final Field<ConfigurationData, Double> _frontBrakeDiscDiameter = new Field<>("frontBrakeDiscDiameter");
   public static final Field<ConfigurationData, Double> _frontWheelCircumference = new Field<>("frontWheelCircumference");
   public static final Field<ConfigurationData, String> _gearshiftTypeId = new Field<>("gearshiftTypeID");
   public static final Field<ConfigurationData, Configuration.PowerPortStatus> _highPowerPortStatus = new Field<>("highPowerPortStatus");
   public static final Field<ConfigurationData, Boolean> _highPowerPortConfigurableIbd = new Field<>("highPowerPortConfigurableIbd");
   public static final Field<ConfigurationData, UnitEnum> _lengthUnit = new Field<>("lengthUnit");
   public static final Field<ConfigurationData, Boolean> _lightAttached = new Field<>("lightAttached");
   public static final Field<ConfigurationData, Double> _lightPower = new Field<>("lightPower");
   public static final Field<ConfigurationData, BikeLightConfigurationEnum> _BikeLightConfigurationEnum = new Field<>("BikeLightConfigurationEnum");
   public static final Field<ConfigurationData, Boolean> _lightConfigurableIbd = new Field<>("lightConfigurableIbd");
   public static final Field<ConfigurationData, Configuration.PowerPortStatus> _lowPowerPortStatus = new Field<>("lowPowerPortStatus");
   public static final Field<ConfigurationData, Boolean> _lowPowerPortConfigurableIbd = new Field<>("lowPowerPortConfigurableIbd");
   public static final Field<ConfigurationData, Double> _maxGearTransmissionRatio = new Field<>("maxGearTransmissionRatio");
   public static final Field<ConfigurationData, String> _maxSpeedId = new Field<>("maxSpeedId");
   public static final Field<ConfigurationData, String> _name = new Field<>("name");
   public static final Field<ConfigurationData, String> _productionSite = new Field<>("productionSite");
   public static final Field<ConfigurationData, String> _productLineId = new Field<>("productLineId");
   public static final Field<ConfigurationData, Double> _rearWheelCircumferenceOem = new Field<>("rearWheelCircumferenceOem");
   public static final Field<ConfigurationData, SpeedSourceConfigurationEnum> _speedSource = new Field<>("speedSource");
   public static final Field<ConfigurationData, SpeedSourceConfigurationEnum> _secondSpeedSource = new Field<>("secondSpeedSource");
   public static final Field<ConfigurationData, TimeFormatEnum> _timeFormat = new Field<>("timeFormat");
   public static final Field<ConfigurationData, String> _bdpVersion = new Field<>("bdpVersion");
   public static final Field<ConfigurationData, String> _dongleId = new Field<>("dongleId");
   public static final Field<ConfigurationData, Set<ItemNumber>> _itemNumbers = new Field<>("itemNumbers");
   public static final Field<ConfigurationData, Boolean> _connectBleDevices = new Field<>("connectBleDevices");
   public static final Field<ConfigurationData, Short> _numberOfBleDevices = new Field<>("numberOfBleDevices");
   public static final Field<ManufactureConfiguration, MultiPurposePortStatus> _multiPurposePortStatus = new Field<>("multiPurposePortStatus");
   public static final Field<ManufactureConfiguration, Boolean> _multiPurposePortConfigurableIbd = new Field<>("multiPurposePortConfigurableIbd");
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   protected static final DataPoint<String> ACCESSOR_FOLDER = new DataPoint<String>() {
      @NotNull
      @Override
      public URI getBaseAddress() {
         return URI.create("/Configuration/private/folder/");
      }
   };
   @Transient
   protected Map<String, Object> dataMap = new HashMap<>();

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   @Transient
   @JsonIgnore
   @Override
   public Class<ConfigurationData.ConfigurationDeletion> getTrackerClass() {
      return ConfigurationData.ConfigurationDeletion.class;
   }

   public ConfigurationData() {
   }

   public ConfigurationData(ConfigurationData other) {
      this.setDbId(other.getDbId());
      this.setModified(other.getModified());
      this.setCreated(other.getCreated());
      this.dataMap.putAll(other.getDataMap());
   }

   @Transient
   @JsonIgnore
   public Map<String, Object> getDataMap() {
      return Collections.unmodifiableMap(this.dataMap);
   }

   @Transient
   @JsonIgnore
   public Configuration getBase() {
      return ConfigurationKt.GetConfiguration(this.getDbId());
   }

   @Transient
   @JsonIgnore
   protected Configuration getAccessorBase() {
      return ConfigurationKt.GetConfiguration(0L);
   }

   @Transient
   @JsonIgnore
   public ConfigurationSet getParent() {
      return this.getParentId() == null ? null : ConfigurationSetKt.GetConfigurationSet(this.getParentId());
   }

   @JsonIgnore
   @Override
   public Long getParentId() {
      return this.get(this.getAccessorBase().getDataPoints().getParentId());
   }

   @Override
   public void setParentId(Long value) {
      super.setParentId(value);
      this.set(this.getAccessorBase().getDataPoints().getParentId(), value);
   }

   @Override
   public Long getDbChecksum() {
      return this.get(this.getAccessorBase().getDataPoints().getDbChecksum());
   }

   @Override
   public void setDbChecksum(Long value) {
      super.setDbChecksum(value);
      this.set(this.getAccessorBase().getDataPoints().getDbChecksum(), value);
   }

   @Transient
   @JsonIgnore
   protected String getKey(DataPoint<?> dp) {
      String uriString = dp.getBaseAddress().toString();
      return uriString.substring(uriString.indexOf(47, "/Configuration/".length()));
   }

   @Transient
   @JsonIgnore
   public <T> T get(DataPoint<T> dp) {
      return (T)this.dataMap.get(this.getKey(dp));
   }

   @Transient
   public <T> void set(DataPoint<T> dp, T value) {
      this.dataMap.put(this.getKey(dp), value);
   }

   @Basic
   public Boolean getAbsBuiltIn() {
      return this.get(this.getAccessorBase().getDataPoints().getAbsBuiltIn());
   }

   public void setAbsBuiltIn(Boolean value) {
      this.set(this.getAccessorBase().getDataPoints().getAbsBuiltIn(), value);
   }

   @Basic
   public String getAbsCalibration() {
      return this.get(this.getAccessorBase().getDataPoints().getAbsCalibration());
   }

   public void setAbsCalibration(String value) {
      this.set(this.getAccessorBase().getDataPoints().getAbsCalibration(), value);
   }

   @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   @Fetch(FetchMode.SUBSELECT)
   public Set<AssistModeData> getAssistModes() {
      return this.get(this.getAccessorBase().getDataPoints().getAssistModes());
   }

   public void setAssistModes(Set<AssistModeData> value) {
      this.set(this.getAccessorBase().getDataPoints().getAssistModes(), value);
   }

   @Basic
   public Short getAbsCalibrationChecksum() {
      return this.get(this.getAccessorBase().getDataPoints().getAbsCalibrationChecksum());
   }

   public void setAbsCalibrationChecksum(Short value) {
      this.set(this.getAccessorBase().getDataPoints().getAbsCalibrationChecksum(), value);
   }

   @Basic
   public Boolean getAssistModesConfigurableIbd() {
      return this.get(this.getAccessorBase().getDataPoints().getAssistModesConfigurableIbd());
   }

   public void setAssistModesConfigurableIbd(Boolean value) {
      this.set(this.getAccessorBase().getDataPoints().getAssistModesConfigurableIbd(), value);
   }

   @Enumerated
   @Override
   public BikeCategoryEnum getBikeCategory() {
      return this.get(this.getAccessorBase().getDataPoints().getBikeCategory());
   }

   public void setBikeCategory(BikeCategoryEnum value) {
      this.set(this.getAccessorBase().getDataPoints().getBikeCategory(), value);
   }

   @Basic
   public Short getBikeCategoryChecksum() {
      return this.get(this.getAccessorBase().getDataPoints().getBikeCategoryChecksum());
   }

   public void setBikeCategoryChecksum(Short value) {
      this.set(this.getAccessorBase().getDataPoints().getBikeCategoryChecksum(), value);
   }

   @Basic
   public Integer getBrakeHoseLengthFromCaliper() {
      return this.get(this.getAccessorBase().getDataPoints().getBrakeHoseLengthFromCaliper());
   }

   public void setBrakeHoseLengthFromCaliper(Integer value) {
      this.set(this.getAccessorBase().getDataPoints().getBrakeHoseLengthFromCaliper(), value);
   }

   @Basic
   public Short getBrakeHoseLengthFromCaliperChecksum() {
      return this.get(this.getAccessorBase().getDataPoints().getBrakeHoseLengthFromCaliperChecksum());
   }

   public void setBrakeHoseLengthFromCaliperChecksum(Short value) {
      this.set(this.getAccessorBase().getDataPoints().getBrakeHoseLengthFromCaliperChecksum(), value);
   }

   @Basic
   public Integer getBrakeHoseLengthFromMasterCylinder() {
      return this.get(this.getAccessorBase().getDataPoints().getBrakeHoseLengthFromMasterCylinder());
   }

   public void setBrakeHoseLengthFromMasterCylinder(Integer value) {
      this.set(this.getAccessorBase().getDataPoints().getBrakeHoseLengthFromMasterCylinder(), value);
   }

   @Basic
   public Short getBrakeHoseLengthFromMasterCylinderChecksum() {
      return this.get(this.getAccessorBase().getDataPoints().getBrakeHoseLengthFromMasterCylinderChecksum());
   }

   public void setBrakeHoseLengthFromMasterCylinderChecksum(Short value) {
      this.set(this.getAccessorBase().getDataPoints().getBrakeHoseLengthFromMasterCylinderChecksum(), value);
   }

   @Enumerated
   public EConnectModuleReadiness getConnectModuleReadiness() {
      return this.get(this.getAccessorBase().getDataPoints().getConnectModuleReadiness());
   }

   public void setConnectModuleReadiness(EConnectModuleReadiness value) {
      this.set(this.getAccessorBase().getDataPoints().getConnectModuleReadiness(), value);
   }

   @Basic
   public Boolean getRangeExtenderReadiness() {
      return this.get(this.getAccessorBase().getDataPoints().getRangeExtenderReadiness());
   }

   public void setRangeExtenderReadiness(Boolean value) {
      this.set(this.getAccessorBase().getDataPoints().getRangeExtenderReadiness(), value);
   }

   @Basic
   public String getDisplayLanguage() {
      return this.get(this.getAccessorBase().getDataPoints().getDisplayLanguage());
   }

   public void setDisplayLanguage(String value) {
      this.set(this.getAccessorBase().getDataPoints().getDisplayLanguage(), value);
   }

   @Basic
   public Boolean getExcludedFromProduction() {
      return this.get(this.getAccessorBase().getDataPoints().getExcludedFromProduction());
   }

   public void setExcludedFromProduction(Boolean value) {
      this.set(this.getAccessorBase().getDataPoints().getExcludedFromProduction(), value);
   }

   @Basic
   @Transient
   public String getFolder() {
      return this.get(ACCESSOR_FOLDER);
   }

   public void setFolder(String value) {
      this.set(ACCESSOR_FOLDER, value);
   }

   public void setFolderFromId(Bus bus) {
      Long folderId = this.getFolderId();
      if (folderId == null) {
         this.setFolder("");
      } else {
         String fromCache = bus.read(this.getFolderBase().getDataPoints().getPath());
         if (fromCache != null) {
            this.setFolder(fromCache);
         } else {
            String fromDb = bus.rpcSync(new Database.Methods.GetById<>(ConfigurationFolderData.class), folderId)
               .mapRight(ConfigurationFolderData::getPath)
               .observeLeft(EitherUtils.log(LOGGER, "error fetching folder by ID"))
               .orElse(null);
            this.setFolder(Strings.nullToEmpty(fromDb));
         }
      }
   }

   @Basic
   @JsonIgnore
   public Long getFolderId() {
      return this.get(this.getAccessorBase().getDataPoints().getFolderId());
   }

   public void setFolderId(Long value) {
      this.set(this.getAccessorBase().getDataPoints().getFolderId(), value);
   }

   @Transient
   @JsonIgnore
   public ConfigurationFolder getFolderBase() {
      Long folderId = this.getFolderId();
      return folderId == null ? ConfigurationFolderKt.GetConfigurationFolder(-1L) : ConfigurationFolderKt.GetConfigurationFolder(folderId);
   }

   @Basic
   @Nullable
   public String getFrontBrakeDiscCalliper() {
      return this.get(this.getAccessorBase().getDataPoints().getFrontBrakeDiscCalliper());
   }

   public void setFrontBrakeDiscCalliper(String value) {
      this.set(this.getAccessorBase().getDataPoints().getFrontBrakeDiscCalliper(), value);
   }

   @Basic
   @Nullable
   public Short getFrontBrakeDiscCalliperChecksum() {
      return this.get(this.getAccessorBase().getDataPoints().getFrontBrakeDiscCalliperChecksum());
   }

   public void setFrontBrakeDiscCalliperChecksum(Short value) {
      this.set(this.getAccessorBase().getDataPoints().getFrontBrakeDiscCalliperChecksum(), value);
   }

   @Basic
   @Nullable
   public Integer getFrontBrakeDiscDiameter() {
      return this.get(this.getAccessorBase().getDataPoints().getFrontBrakeDiscDiameter());
   }

   public void setFrontBrakeDiscDiameter(Integer value) {
      this.set(this.getAccessorBase().getDataPoints().getFrontBrakeDiscDiameter(), value);
   }

   @Basic
   @Nullable
   public Short getFrontBrakeDiscDiameterChecksum() {
      return this.get(this.getAccessorBase().getDataPoints().getFrontBrakeDiscDiameterChecksum());
   }

   public void setFrontBrakeDiscDiameterChecksum(Short value) {
      this.set(this.getAccessorBase().getDataPoints().getFrontBrakeDiscDiameterChecksum(), value);
   }

   @Basic
   @Nullable
   public Double getFrontWheelCircumference() {
      return this.get(this.getAccessorBase().getDataPoints().getFrontWheelCircumference());
   }

   public void setFrontWheelCircumference(Double value) {
      this.set(this.getAccessorBase().getDataPoints().getFrontWheelCircumference(), value);
   }

   @Basic
   @Nullable
   public Short getFrontWheelCircumferenceChecksum() {
      return this.get(this.getAccessorBase().getDataPoints().getFrontWheelCircumferenceChecksum());
   }

   public void setFrontWheelCircumferenceChecksum(Short value) {
      this.set(this.getAccessorBase().getDataPoints().getFrontWheelCircumferenceChecksum(), value);
   }

   @Basic
   @Override
   public String getGearshiftTypeId() {
      return this.get(this.getAccessorBase().getDataPoints().getGearshiftTypeId());
   }

   public void setGearshiftTypeId(String value) {
      this.set(this.getAccessorBase().getDataPoints().getGearshiftTypeId(), value);
   }

   @Enumerated
   public Configuration.PowerPortStatus getHighPowerPortStatus() {
      return this.get(this.getAccessorBase().getDataPoints().getHighPowerPortStatus());
   }

   public void setHighPowerPortStatus(Configuration.PowerPortStatus value) {
      this.set(this.getAccessorBase().getDataPoints().getHighPowerPortStatus(), value);
   }

   @Basic
   public Boolean getHighPowerPortConfigurableIbd() {
      return this.get(this.getAccessorBase().getDataPoints().getHighPowerPortConfigurableIbd());
   }

   public void setHighPowerPortConfigurableIbd(Boolean value) {
      this.set(this.getAccessorBase().getDataPoints().getHighPowerPortConfigurableIbd(), value);
   }

   @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   @Fetch(FetchMode.SUBSELECT)
   public Set<ItemNumber> getItemNumbers() {
      return this.get(this.getAccessorBase().getDataPoints().getItemNumbers());
   }

   public void setItemNumbers(Set<ItemNumber> value) {
      this.set(this.getAccessorBase().getDataPoints().getItemNumbers(), value);
   }

   @Enumerated
   public UnitEnum getLengthUnit() {
      return this.get(this.getAccessorBase().getDataPoints().getLengthUnit());
   }

   public void setLengthUnit(UnitEnum value) {
      this.set(this.getAccessorBase().getDataPoints().getLengthUnit(), value);
   }

   @Basic
   public Boolean getLightAttached() {
      return this.get(this.getAccessorBase().getDataPoints().getLightAttached());
   }

   public void setLightAttached(Boolean value) {
      this.set(this.getAccessorBase().getDataPoints().getLightAttached(), value);
   }

   @Basic
   @Nullable
   public Double getLightPower() {
      return this.get(this.getAccessorBase().getDataPoints().getLightPower());
   }

   public void setLightPower(Double value) {
      this.set(this.getAccessorBase().getDataPoints().getLightPower(), value);
   }

   @Enumerated
   public BikeLightConfigurationEnum getLightStatus() {
      return this.get(this.getAccessorBase().getDataPoints().getLightStatus());
   }

   public void setLightStatus(BikeLightConfigurationEnum value) {
      this.set(this.getAccessorBase().getDataPoints().getLightStatus(), value);
   }

   @Basic
   public Boolean getLightConfigurableIbd() {
      return this.get(this.getAccessorBase().getDataPoints().getLightConfigurableIbd());
   }

   public void setLightConfigurableIbd(Boolean value) {
      this.set(this.getAccessorBase().getDataPoints().getLightConfigurableIbd(), value);
   }

   @Enumerated
   public Configuration.PowerPortStatus getLowPowerPortStatus() {
      return this.get(this.getAccessorBase().getDataPoints().getLowPowerPortStatus());
   }

   public void setLowPowerPortStatus(Configuration.PowerPortStatus value) {
      this.set(this.getAccessorBase().getDataPoints().getLowPowerPortStatus(), value);
   }

   @Basic
   public Boolean getLowPowerPortConfigurableIbd() {
      return this.get(this.getAccessorBase().getDataPoints().getLowPowerPortConfigurableIbd());
   }

   public void setLowPowerPortConfigurableIbd(Boolean value) {
      this.set(this.getAccessorBase().getDataPoints().getLowPowerPortConfigurableIbd(), value);
   }

   @Enumerated
   public MultiPurposePortStatus getMultiPurposePortStatus() {
      return this.get(this.getAccessorBase().getDataPoints().getMultiPurposePortStatus());
   }

   public void setMultiPurposePortStatus(MultiPurposePortStatus value) {
      this.set(this.getAccessorBase().getDataPoints().getMultiPurposePortStatus(), value);
   }

   @Basic
   public Boolean getMultiPurposePortConfigurableIbd() {
      return this.get(this.getAccessorBase().getDataPoints().getMultiPurposePortConfigurableIbd());
   }

   public void setMultiPurposePortConfigurableIbd(Boolean value) {
      this.set(this.getAccessorBase().getDataPoints().getMultiPurposePortConfigurableIbd(), value);
   }

   @Basic
   @Nullable
   public Double getMaxGearTransmissionRatio() {
      return this.get(this.getAccessorBase().getDataPoints().getMaxGearTransmissionRatio());
   }

   public void setMaxGearTransmissionRatio(Double value) {
      this.set(this.getAccessorBase().getDataPoints().getMaxGearTransmissionRatio(), value);
   }

   @Basic
   @Override
   public String getRegioSpeedId() {
      return this.get(this.getAccessorBase().getDataPoints().getRegioSpeedId());
   }

   public void setRegioSpeedId(String value) {
      this.set(this.getAccessorBase().getDataPoints().getRegioSpeedId(), value);
   }

   @Basic
   public String getName() {
      return this.get(this.getAccessorBase().getDataPoints().getName());
   }

   public void setName(String value) {
      this.set(this.getAccessorBase().getDataPoints().getName(), value);
   }

   @Basic
   public String getProductionSite() {
      return this.get(this.getAccessorBase().getDataPoints().getProductionSite());
   }

   public void setProductionSite(String value) {
      this.set(this.getAccessorBase().getDataPoints().getProductionSite(), value);
   }

   @Basic
   @Override
   public String getProductApplicationId() {
      return this.get(this.getAccessorBase().getDataPoints().getProductApplicationId());
   }

   public void setProductApplicationId(String value) {
      this.set(this.getAccessorBase().getDataPoints().getProductApplicationId(), value);
   }

   @Basic
   @Nullable
   public Double getRearWheelCircumferenceOem() {
      return this.get(this.getAccessorBase().getDataPoints().getRearWheelCircumferenceOem());
   }

   public void setRearWheelCircumferenceOem(Double value) {
      this.set(this.getAccessorBase().getDataPoints().getRearWheelCircumferenceOem(), value);
   }

   @Basic
   @Nullable
   public Short getRearWheelCircumferenceChecksum() {
      return this.get(this.getAccessorBase().getDataPoints().getRearWheelCircumferenceChecksum());
   }

   public void setRearWheelCircumferenceChecksum(Short value) {
      this.set(this.getAccessorBase().getDataPoints().getRearWheelCircumferenceChecksum(), value);
   }

   @Enumerated
   public SpeedSourceConfigurationEnum getSpeedSource() {
      return this.get(this.getAccessorBase().getDataPoints().getSpeedSource());
   }

   public void setSpeedSource(SpeedSourceConfigurationEnum value) {
      this.set(this.getAccessorBase().getDataPoints().getSpeedSource(), value);
   }

   @Enumerated
   public SpeedSourceConfigurationEnum getSecondSpeedSource() {
      return this.get(this.getAccessorBase().getDataPoints().getSecondSpeedSource());
   }

   public void setSecondSpeedSource(SpeedSourceConfigurationEnum value) {
      this.set(this.getAccessorBase().getDataPoints().getSecondSpeedSource(), value);
   }

   @Enumerated
   public TimeFormatEnum getTimeFormat() {
      return this.get(this.getAccessorBase().getDataPoints().getTimeFormat());
   }

   public void setTimeFormat(TimeFormatEnum value) {
      this.set(this.getAccessorBase().getDataPoints().getTimeFormat(), value);
   }

   @Basic
   public String getBdpVersion() {
      return this.get(this.getAccessorBase().getDataPoints().getBdpVersion());
   }

   public void setBdpVersion(String value) {
      this.set(this.getAccessorBase().getDataPoints().getBdpVersion(), value);
   }

   @Basic
   public String getDongleId() {
      return this.get(this.getAccessorBase().getDataPoints().getDongleId());
   }

   public void setDongleId(String value) {
      this.set(this.getAccessorBase().getDataPoints().getDongleId(), value);
   }

   @Basic
   public Boolean getConnectBleDevices() {
      return this.get(this.getAccessorBase().getDataPoints().getConnectBleDevices());
   }

   public void setConnectBleDevices(Boolean value) {
      this.set(this.getAccessorBase().getDataPoints().getConnectBleDevices(), value);
   }

   @Basic
   public Short getNumberOfBleDevices() {
      return this.get(this.getAccessorBase().getDataPoints().getNumberOfBleDevices());
   }

   public void setNumberOfBleDevices(Short value) {
      this.set(this.getAccessorBase().getDataPoints().getNumberOfBleDevices(), value);
   }

   @Transient
   @Override
   protected Stream<? extends DatabaseObject> getDirectChildren() {
      return this.getItemNumbers().stream();
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else if (!(o instanceof ConfigurationData that)) {
         return false;
      } else {
         HashMap<String, Object> m1 = new HashMap<>(this.getDataMap());
         HashMap<String, Object> m2 = new HashMap<>(that.getDataMap());
         m1.values().removeIf(Objects::isNull);
         m2.values().removeIf(Objects::isNull);
         return m1.equals(m2);
      }
   }

   @Override
   public int hashCode() {
      HashMap<String, Object> m1 = new HashMap<>(this.getDataMap());
      m1.values().removeIf(Objects::isNull);
      return m1.hashCode();
   }

   @Override
   public String toString() {
      return "ConfigurationData{dataMap=" + this.dataMap + ", dbId=" + this.dbId + "}";
   }

   @Transient
   public Optional<Gear> getGearShift(ProductionContainerData productionContainer) {
      return getGearShift(productionContainer, this.getGearshiftTypeId());
   }

   public static Optional<Gear> getGearShift(ProductionContainerData productionContainer, String gearshiftTypeId) {
      return productionContainer != null && gearshiftTypeId != null
         ? productionContainer.getApplications().getGear().stream().filter(it -> gearshiftTypeId.equals(it.getId())).findAny()
         : Optional.empty();
   }

   @Transient
   public Optional<SpeedRegion> getSpeedRegion(ProductionContainerData productionContainer) {
      return getSpeedRegion(productionContainer, this.getRegioSpeedId());
   }

   public static Optional<SpeedRegion> getSpeedRegion(ProductionContainerData productionContainer, String speedRegionId) {
      return productionContainer != null && speedRegionId != null
         ? productionContainer.getApplications().getSpeedRegion().stream().filter(it -> speedRegionId.equals(it.getId())).findAny()
         : Optional.empty();
   }

   @Transient
   public Optional<Product> getProduct(ProductionContainerData productionContainer) {
      return getProduct(productionContainer, this.getProductApplicationId());
   }

   public static Optional<Product> getProduct(ProductionContainerData productionContainer, String productLineId) {
      return productionContainer != null && productLineId != null
         ? productionContainer.getApplications().getProduct().stream().filter(it -> productLineId.equals(it.getId())).findAny()
         : Optional.empty();
   }

   protected static ObjectMapper mkChecksumCalculator() {
      ObjectMapper mapper = DatabaseObject.mkChecksumCalculator();
      mapper.addMixIn(ConfigurationData.class, ConfigurationData.IgnoreItemNumbersAndFolder.class);
      return mapper;
   }

   @Entity
   @Proxy(lazy = false)
   @Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
   @Table(
      name = "ConfigurationData$ConfigurationDeletion",
      indexes = {@Index(name = "configdel_created_idx", columnList = "created"), @Index(name = "configdel_modified_idx", columnList = "modified")}
   )
   public static class ConfigurationDeletion extends DeletionTracker {
      public static final String TABLE_NAME = "ConfigurationData$ConfigurationDeletion";
      public static final String IDX_CREATED = "configdel_created_idx";
      public static final String IDX_MODIFIED = "configdel_modified_idx";
   }

   private interface IgnoreItemNumbersAndFolder {
      @JsonIgnore
      Set<ItemNumber> getItemNumbers();

      @JsonIgnore
      String getFolder();
   }
}
