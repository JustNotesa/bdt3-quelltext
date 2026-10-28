package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration.PowerPortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.production.CompatibilityKey;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.production.HasChecksums;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.Wrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared.Light;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared.System;
import java.sql.Timestamp;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.StringProperty;

public class ConfigurationDetailsWrapper extends Wrapper<ConfigurationDetails> implements CompatibilityKey, Light, System, HasChecksums {
   private final ObjectProperty<Long> dbId = this.modelWrapper.field(DatabaseObject::getDbId, DatabaseObject::setDbId, null);
   private final BooleanProperty assistModesNotConfigurableIbd = this.modelWrapper
      .field(
         configurationDetails -> Boolean.FALSE.equals(configurationDetails.getAssistModesConfigurableIbd()),
         (configurationDetails, value) -> configurationDetails.setAssistModesConfigurableIbd(Boolean.FALSE.equals(value)),
         false
      );
   private final ObjectProperty<Boolean> excludedFromProduction = this.modelWrapper
      .field(ConfigurationData::getExcludedFromProduction, ConfigurationData::setExcludedFromProduction, null);
   private final StringProperty productApplicationId = this.modelWrapper
      .field(ConfigurationData::getProductApplicationId, ConfigurationData::setProductApplicationId, null);
   private final StringProperty productionSite = this.modelWrapper.field(ConfigurationData::getProductionSite, ConfigurationData::setProductionSite, null);
   private final StringProperty name = this.modelWrapper.field(ConfigurationData::getName, ConfigurationData::setName, null);
   private final StringProperty regioSpeedId = this.modelWrapper.field(ConfigurationData::getRegioSpeedId, ConfigurationData::setRegioSpeedId, null);
   private final ObjectProperty<Double> maxGearTransmissionRatio = this.modelWrapper
      .field(ConfigurationData::getMaxGearTransmissionRatio, ConfigurationData::setMaxGearTransmissionRatio, null);
   private final StringProperty gearshiftTypeId = this.modelWrapper.field(ConfigurationData::getGearshiftTypeId, ConfigurationData::setGearshiftTypeId, "");
   private final ObjectProperty<Double> frontWheelCircumference = this.modelWrapper
      .field(ConfigurationData::getFrontWheelCircumference, ConfigurationData::setFrontWheelCircumference, null);
   private final ObjectProperty<Short> frontWheelCircumferenceChecksum = this.modelWrapper
      .field(ConfigurationData::getFrontWheelCircumferenceChecksum, ConfigurationData::setFrontWheelCircumferenceChecksum, null);
   private final ObjectProperty<Integer> frontBrakeDiscDiameter = this.modelWrapper
      .field(ConfigurationData::getFrontBrakeDiscDiameter, ConfigurationData::setFrontBrakeDiscDiameter, null);
   private final ObjectProperty<Short> frontBrakeDiscDiameterChecksum = this.modelWrapper
      .field(ConfigurationData::getFrontBrakeDiscDiameterChecksum, ConfigurationData::setFrontBrakeDiscDiameterChecksum, null);
   private final StringProperty frontBrakeDiscCalliper = this.modelWrapper
      .field(ConfigurationData::getFrontBrakeDiscCalliper, ConfigurationData::setFrontBrakeDiscCalliper, null);
   private final ObjectProperty<Short> frontBrakeDiscCalliperChecksum = this.modelWrapper
      .field(ConfigurationData::getFrontBrakeDiscCalliperChecksum, ConfigurationData::setFrontBrakeDiscCalliperChecksum, null);
   private final ObjectProperty<Long> folderId = this.modelWrapper.field(ConfigurationData::getFolderId, ConfigurationData::setFolderId, null);
   private final ObjectProperty<BikeCategoryEnum> bikeCategory = this.modelWrapper
      .field(ConfigurationData::getBikeCategory, ConfigurationData::setBikeCategory, null);
   private final ObjectProperty<Short> bikeCategoryChecksum = this.modelWrapper
      .field(ConfigurationData::getBikeCategoryChecksum, ConfigurationData::setBikeCategoryChecksum, null);
   private final StringProperty absCalibration = this.modelWrapper.field(ConfigurationData::getAbsCalibration, ConfigurationData::setAbsCalibration, null);
   private final ObjectProperty<Short> absCalibrationChecksum = this.modelWrapper
      .field(ConfigurationData::getAbsCalibrationChecksum, ConfigurationData::setAbsCalibrationChecksum, null);
   private final ObjectProperty<Integer> brakeHoseLengthFromCaliper = this.modelWrapper
      .field(ConfigurationData::getBrakeHoseLengthFromCaliper, ConfigurationData::setBrakeHoseLengthFromCaliper, null);
   private final ObjectProperty<Short> brakeHoseLengthFromCaliperChecksum = this.modelWrapper
      .field(ConfigurationData::getBrakeHoseLengthFromCaliperChecksum, ConfigurationData::setBrakeHoseLengthFromCaliperChecksum, null);
   private final ObjectProperty<Integer> brakeHoseLengthFromMasterCylinder = this.modelWrapper
      .field(ConfigurationData::getBrakeHoseLengthFromMasterCylinder, ConfigurationData::setBrakeHoseLengthFromMasterCylinder, null);
   private final ObjectProperty<Short> brakeHoseLengthFromMasterCylinderChecksum = this.modelWrapper
      .field(ConfigurationData::getBrakeHoseLengthFromMasterCylinderChecksum, ConfigurationData::setBrakeHoseLengthFromMasterCylinderChecksum, null);
   private final ObjectProperty<EConnectModuleReadiness> connectModuleReadiness = this.modelWrapper
      .field(ConfigurationData::getConnectModuleReadiness, ConfigurationData::setConnectModuleReadiness, null);
   private final ObjectProperty<Boolean> rangeExtenderReadiness = this.modelWrapper
      .field(ConfigurationData::getRangeExtenderReadiness, ConfigurationData::setRangeExtenderReadiness, null);
   private final ObjectProperty<Long> parentId = this.modelWrapper.field(ConfigurationData::getParentId, ConfigurationData::setParentId, null);
   private final ObjectProperty<TimeFormatEnum> timeFormat = this.modelWrapper.field(ConfigurationData::getTimeFormat, ConfigurationData::setTimeFormat, null);
   private final StringProperty displayLanguage = this.modelWrapper.field(ConfigurationData::getDisplayLanguage, ConfigurationData::setDisplayLanguage, null);
   private final ObjectProperty<UnitEnum> lengthUnit = this.modelWrapper.field(ConfigurationData::getLengthUnit, ConfigurationData::setLengthUnit, null);
   private final ObjectProperty<BikeLightConfigurationEnum> lightStatus = this.modelWrapper
      .field(ConfigurationData::getLightStatus, ConfigurationData::setLightStatus, null);
   private final ObjectProperty<Double> lightPower = this.modelWrapper.field(ConfigurationData::getLightPower, ConfigurationData::setLightPower, null);
   private final ObjectProperty<Double> rearWheelCircumferenceOem = this.modelWrapper
      .field(ConfigurationData::getRearWheelCircumferenceOem, ConfigurationData::setRearWheelCircumferenceOem, null);
   private final ObjectProperty<Short> rearWheelCircumferenceChecksum = this.modelWrapper
      .field(ConfigurationData::getRearWheelCircumferenceChecksum, ConfigurationData::setRearWheelCircumferenceChecksum, null);
   private final ObjectProperty<PowerPortStatus> highPowerPortStatus = this.modelWrapper
      .field(ConfigurationData::getHighPowerPortStatus, ConfigurationData::setHighPowerPortStatus, null);
   private final ObjectProperty<PowerPortStatus> lowPowerPortStatus = this.modelWrapper
      .field(ConfigurationData::getLowPowerPortStatus, ConfigurationData::setLowPowerPortStatus, null);
   private final ObjectProperty<MultiPurposePortStatus> multiPurposePortStatus = this.modelWrapper
      .field(ConfigurationData::getMultiPurposePortStatus, ConfigurationData::setMultiPurposePortStatus, null);
   private final ObjectProperty<Boolean> lowPowerPortConfigurableIbd = this.modelWrapper
      .field(ConfigurationData::getLowPowerPortConfigurableIbd, ConfigurationData::setLowPowerPortConfigurableIbd, null);
   private final ObjectProperty<Boolean> highPowerPortConfigurableIbd = this.modelWrapper
      .field(ConfigurationData::getHighPowerPortConfigurableIbd, ConfigurationData::setHighPowerPortConfigurableIbd, null);
   private final ObjectProperty<Boolean> multiPurposePortConfigurableIbd = this.modelWrapper
      .field(ConfigurationData::getMultiPurposePortConfigurableIbd, ConfigurationData::setMultiPurposePortConfigurableIbd, null);
   private final ObjectProperty<Boolean> lightConfigurableIbd = this.modelWrapper
      .field(ConfigurationData::getLightConfigurableIbd, ConfigurationData::setLightConfigurableIbd, null);
   private final BooleanProperty lightAttached = this.modelWrapper.field(ConfigurationData::getLightAttached, ConfigurationData::setLightAttached, false);
   private final ObjectProperty<Timestamp> created = this.modelWrapper.field(DatabaseObject::getCreated, DatabaseObject::setCreated);
   private final ObjectProperty<Timestamp> modified = this.modelWrapper.field(DatabaseObject::getModified, DatabaseObject::setModified);
   private final BooleanProperty absBuiltIn = this.modelWrapper.field(ConfigurationData::getAbsBuiltIn, ConfigurationData::setAbsBuiltIn, false);
   private final ObjectProperty<SpeedSourceConfigurationEnum> speedSource = this.modelWrapper
      .field(ConfigurationData::getSpeedSource, ConfigurationData::setSpeedSource, null);
   private final ObjectProperty<SpeedSourceConfigurationEnum> secondSpeedSource = this.modelWrapper
      .field(ConfigurationData::getSecondSpeedSource, ConfigurationData::setSecondSpeedSource, null);
   private final BooleanProperty connectBleDevices = this.modelWrapper
      .field(ConfigurationData::getConnectBleDevices, ConfigurationData::setConnectBleDevices, false);
   private final ObjectProperty<Short> numberOfBleDevices = this.modelWrapper
      .field(ConfigurationData::getNumberOfBleDevices, ConfigurationData::setNumberOfBleDevices);

   @Override
   public BikeCategoryEnum getBikeCategory() {
      return this.bikeCategoryProperty().get();
   }

   @Override
   public String getProductApplicationId() {
      return this.productApplicationIdProperty().get();
   }

   @Override
   public String getGearshiftTypeId() {
      return this.gearshiftTypeIdProperty().get();
   }

   @Override
   public String getRegioSpeedId() {
      return this.regioSpeedIdProperty().get();
   }

   public boolean isAssistModesNotConfigurableIbd() {
      return this.assistModesNotConfigurableIbd.get();
   }

   public BooleanProperty assistModesNotConfigurableIbdProperty() {
      return this.assistModesNotConfigurableIbd;
   }

   public void setAssistModesNotConfigurableIbd(boolean assistModesNotConfigurableIbd) {
      this.assistModesNotConfigurableIbd.set(assistModesNotConfigurableIbd);
   }

   public ObjectProperty<SpeedSourceConfigurationEnum> speedSourceProperty() {
      return this.speedSource;
   }

   public Boolean getExcludedFromProduction() {
      return this.excludedFromProduction.get();
   }

   public ObjectProperty<Boolean> excludedFromProductionProperty() {
      return this.excludedFromProduction;
   }

   public void setExcludedFromProduction(Boolean excludedFromProduction) {
      this.excludedFromProduction.set(excludedFromProduction);
   }

   public StringProperty productApplicationIdProperty() {
      return this.productApplicationId;
   }

   public void setProductApplicationId(String productApplicationId) {
      this.productApplicationId.set(productApplicationId);
   }

   public String getProductionSite() {
      return this.productionSite.get();
   }

   public StringProperty productionSiteProperty() {
      return this.productionSite;
   }

   public void setProductionSite(String productionSite) {
      this.productionSite.set(productionSite);
   }

   public String getName() {
      return this.name.get();
   }

   public StringProperty nameProperty() {
      return this.name;
   }

   public void setName(String name) {
      this.name.set(name);
   }

   public StringProperty regioSpeedIdProperty() {
      return this.regioSpeedId;
   }

   public void setRegioSpeedId(String regioSpeedId) {
      this.regioSpeedId.set(regioSpeedId);
   }

   public Double getMaxGearTransmissionRatio() {
      return this.maxGearTransmissionRatio.get();
   }

   public ObjectProperty<Double> maxGearTransmissionRatioProperty() {
      return this.maxGearTransmissionRatio;
   }

   public void setMaxGearTransmissionRatio(Double maxGearTransmissionRatio) {
      this.maxGearTransmissionRatio.set(maxGearTransmissionRatio);
   }

   public StringProperty gearshiftTypeIdProperty() {
      return this.gearshiftTypeId;
   }

   public void setGearshiftTypeId(String gearshiftTypeId) {
      this.gearshiftTypeId.set(gearshiftTypeId);
   }

   public ObjectProperty<Double> frontWheelCircumferenceProperty() {
      return this.frontWheelCircumference;
   }

   @Override
   public Double getFrontWheelCircumference() {
      return this.frontWheelCircumferenceProperty().get();
   }

   public void setFrontWheelCircumference(Double frontWheelCircumference) {
      this.frontWheelCircumference.set(frontWheelCircumference);
   }

   public Short getFrontWheelCircumferenceChecksum() {
      return this.frontWheelCircumferenceChecksum.get();
   }

   public ObjectProperty<Short> frontWheelCircumferenceChecksumProperty() {
      return this.frontWheelCircumferenceChecksum;
   }

   @Override
   public void setFrontWheelCircumferenceChecksum(Short frontWheelCircumferenceChecksum) {
      this.frontWheelCircumferenceChecksum.set(frontWheelCircumferenceChecksum);
   }

   @Override
   public Integer getFrontBrakeDiscDiameter() {
      return this.frontBrakeDiscDiameter.get();
   }

   public ObjectProperty<Integer> frontBrakeDiscDiameterProperty() {
      return this.frontBrakeDiscDiameter;
   }

   public void setFrontBrakeDiscDiameter(Integer frontBrakeDiscDiameter) {
      this.frontBrakeDiscDiameter.set(frontBrakeDiscDiameter);
   }

   public Short getFrontBrakeDiscDiameterChecksum() {
      return this.frontBrakeDiscDiameterChecksum.get();
   }

   public ObjectProperty<Short> frontBrakeDiscDiameterChecksumProperty() {
      return this.frontBrakeDiscDiameterChecksum;
   }

   @Override
   public void setFrontBrakeDiscDiameterChecksum(Short frontBrakeDiscDiameterChecksum) {
      this.frontBrakeDiscDiameterChecksum.set(frontBrakeDiscDiameterChecksum);
   }

   @Override
   public String getFrontBrakeDiscCalliper() {
      return this.frontBrakeDiscCalliper.get();
   }

   public StringProperty frontBrakeDiscCalliperProperty() {
      return this.frontBrakeDiscCalliper;
   }

   public void setFrontBrakeDiscCalliper(String frontBrakeDiscCalliper) {
      this.frontBrakeDiscCalliper.set(frontBrakeDiscCalliper);
   }

   public Short getFrontBrakeDiscCalliperChecksum() {
      return this.frontBrakeDiscCalliperChecksum.get();
   }

   public ObjectProperty<Short> frontBrakeDiscCalliperChecksumProperty() {
      return this.frontBrakeDiscCalliperChecksum;
   }

   @Override
   public void setFrontBrakeDiscCalliperChecksum(Short frontBrakeDiscCalliperChecksum) {
      this.frontBrakeDiscCalliperChecksum.set(frontBrakeDiscCalliperChecksum);
   }

   public ObjectProperty<BikeCategoryEnum> bikeCategoryProperty() {
      return this.bikeCategory;
   }

   public void setBikeCategory(BikeCategoryEnum bikeCategory) {
      this.bikeCategory.set(bikeCategory);
   }

   public Short getBikeCategoryChecksum() {
      return this.bikeCategoryChecksum.get();
   }

   public ObjectProperty<Short> bikeCategoryChecksumProperty() {
      return this.bikeCategoryChecksum;
   }

   @Override
   public void setBikeCategoryChecksum(Short bikeCategoryChecksum) {
      this.bikeCategoryChecksum.set(bikeCategoryChecksum);
   }

   public BooleanProperty absBuiltInProperty() {
      return this.absBuiltIn;
   }

   @Override
   public String getAbsCalibration() {
      return this.absCalibration.get();
   }

   public StringProperty absCalibrationProperty() {
      return this.absCalibration;
   }

   public void setAbsCalibration(String absCalibration) {
      this.absCalibration.set(absCalibration);
   }

   public Short getAbsCalibrationChecksum() {
      return this.absCalibrationChecksum.get();
   }

   public ObjectProperty<Short> absCalibrationChecksumProperty() {
      return this.absCalibrationChecksum;
   }

   @Override
   public void setAbsCalibrationChecksum(Short absCalibrationChecksum) {
      this.absCalibrationChecksum.set(absCalibrationChecksum);
   }

   @Override
   public Integer getBrakeHoseLengthFromCaliper() {
      return this.brakeHoseLengthFromCaliper.get();
   }

   public ObjectProperty<Integer> brakeHoseLengthFromCaliperProperty() {
      return this.brakeHoseLengthFromCaliper;
   }

   public void setBrakeHoseLengthFromCaliper(Integer brakeHoseLengthFromCaliper) {
      this.brakeHoseLengthFromCaliper.set(brakeHoseLengthFromCaliper);
   }

   public Short getBrakeHoseLengthFromCaliperChecksum() {
      return this.brakeHoseLengthFromCaliperChecksum.get();
   }

   public ObjectProperty<Short> brakeHoseLengthFromCaliperChecksumProperty() {
      return this.brakeHoseLengthFromCaliperChecksum;
   }

   @Override
   public void setBrakeHoseLengthFromCaliperChecksum(Short brakeHoseLengthFromCaliperChecksum) {
      this.brakeHoseLengthFromCaliperChecksum.set(brakeHoseLengthFromCaliperChecksum);
   }

   @Override
   public Integer getBrakeHoseLengthFromMasterCylinder() {
      return this.brakeHoseLengthFromMasterCylinder.get();
   }

   public ObjectProperty<Integer> brakeHoseLengthFromMasterCylinderProperty() {
      return this.brakeHoseLengthFromMasterCylinder;
   }

   public void setBrakeHoseLengthFromMasterCylinder(Integer brakeHoseLengthFromMasterCylinder) {
      this.brakeHoseLengthFromMasterCylinder.set(brakeHoseLengthFromMasterCylinder);
   }

   public Short getBrakeHoseLengthFromMasterCylinderChecksum() {
      return this.brakeHoseLengthFromMasterCylinderChecksum.get();
   }

   public ObjectProperty<Short> brakeHoseLengthFromMasterCylinderChecksumProperty() {
      return this.brakeHoseLengthFromMasterCylinderChecksum;
   }

   @Override
   public void setBrakeHoseLengthFromMasterCylinderChecksum(Short brakeHoseLengthFromMasterCylinderChecksum) {
      this.brakeHoseLengthFromMasterCylinderChecksum.set(brakeHoseLengthFromMasterCylinderChecksum);
   }

   @Override
   public ObjectProperty<EConnectModuleReadiness> connectModuleReadinessProperty() {
      return this.connectModuleReadiness;
   }

   @Override
   public ObjectProperty<Boolean> rangeExtenderReadinessProperty() {
      return this.rangeExtenderReadiness;
   }

   public Long getParentId() {
      return this.parentId.get();
   }

   public ObjectProperty<Long> parentIdProperty() {
      return this.parentId;
   }

   public void setParentId(Long parentId) {
      this.parentId.set(parentId);
   }

   @Override
   public ObjectProperty<TimeFormatEnum> timeFormatProperty() {
      return this.timeFormat;
   }

   @Override
   public StringProperty displayLanguageProperty() {
      return this.displayLanguage;
   }

   @Override
   public ObjectProperty<UnitEnum> lengthUnitProperty() {
      return this.lengthUnit;
   }

   @Override
   public ObjectProperty<BikeLightConfigurationEnum> lightStatusProperty() {
      return this.lightStatus;
   }

   @Override
   public ObjectProperty<Double> lightPowerProperty() {
      return this.lightPower;
   }

   @Override
   public Double getRearWheelCircumferenceOem() {
      return this.rearWheelCircumferenceOem.get();
   }

   public ObjectProperty<Double> rearWheelCircumferenceOemProperty() {
      return this.rearWheelCircumferenceOem;
   }

   public void setRearWheelCircumferenceOem(Double rearWheelCircumferenceOem) {
      this.rearWheelCircumferenceOem.set(rearWheelCircumferenceOem);
   }

   public Short getRearWheelCircumferenceChecksum() {
      return this.rearWheelCircumferenceChecksum.get();
   }

   public ObjectProperty<Short> rearWheelCircumferenceChecksumProperty() {
      return this.rearWheelCircumferenceChecksum;
   }

   @Override
   public void setRearWheelCircumferenceChecksum(Short rearWheelCircumferenceChecksum) {
      this.rearWheelCircumferenceChecksum.set(rearWheelCircumferenceChecksum);
   }

   public ObjectProperty<PowerPortStatus> highPowerPortStatusProperty() {
      return this.highPowerPortStatus;
   }

   public ObjectProperty<PowerPortStatus> lowPowerPortStatusProperty() {
      return this.lowPowerPortStatus;
   }

   public ObjectProperty<Boolean> lowPowerPortConfigurableIbdProperty() {
      return this.lowPowerPortConfigurableIbd;
   }

   public ObjectProperty<Boolean> highPowerPortConfigurableIbdProperty() {
      return this.highPowerPortConfigurableIbd;
   }

   public ObjectProperty<SpeedSourceConfigurationEnum> secondSpeedSourceProperty() {
      return this.secondSpeedSource;
   }

   @Override
   public MultiPurposePortStatus getMultiPurposePortStatus() {
      return this.multiPurposePortStatus.get();
   }

   @Override
   public ObjectProperty<MultiPurposePortStatus> multiPurposePortStatusProperty() {
      return this.multiPurposePortStatus;
   }

   @Override
   public void setMultiPurposePortStatus(MultiPurposePortStatus multiPurposePortStatus) {
      this.multiPurposePortStatus.set(multiPurposePortStatus);
   }

   @Override
   public Boolean isMultiPurposePortConfigurableIbd() {
      return this.multiPurposePortConfigurableIbd.get();
   }

   @Override
   public ObjectProperty<Boolean> multiPurposePortConfigurableIbdProperty() {
      return this.multiPurposePortConfigurableIbd;
   }

   @Override
   public void setMultiPurposePortConfigurableIbd(Boolean multiPurposePortConfigurableIbd) {
      this.multiPurposePortConfigurableIbd.set(multiPurposePortConfigurableIbd);
   }

   @Override
   public ObjectProperty<Boolean> lightConfigurableIbdProperty() {
      return this.lightConfigurableIbd;
   }

   @Override
   public BooleanProperty lightAttachedProperty() {
      return this.lightAttached;
   }

   public PowerPortStatus getHighPowerPortStatus() {
      return this.highPowerPortStatusProperty().get();
   }

   public void setHighPowerPortStatus(PowerPortStatus highPowerPortStatus) {
      this.highPowerPortStatusProperty().set(highPowerPortStatus);
   }

   public PowerPortStatus getLowPowerPortStatus() {
      return this.lowPowerPortStatusProperty().get();
   }

   public void setLowPowerPortStatus(PowerPortStatus lowPowerPortStatus) {
      this.lowPowerPortStatusProperty().set(lowPowerPortStatus);
   }

   public Boolean getLowPowerPortConfigurableIbd() {
      return this.lowPowerPortConfigurableIbdProperty().get();
   }

   public void setLowPowerPortConfigurableIbd(Boolean lowPowerPortConfigurableIbd) {
      this.lowPowerPortConfigurableIbdProperty().set(lowPowerPortConfigurableIbd);
   }

   public Boolean getHighPowerPortConfigurableIbd() {
      return this.highPowerPortConfigurableIbdProperty().get();
   }

   public void setHighPowerPortConfigurableIbd(Boolean highPowerPortConfigurableIbd) {
      this.highPowerPortConfigurableIbdProperty().set(highPowerPortConfigurableIbd);
   }

   public SpeedSourceConfigurationEnum getSpeedSource() {
      return this.speedSourceProperty().get();
   }

   public void setSpeedSource(SpeedSourceConfigurationEnum speedSource) {
      this.speedSourceProperty().set(speedSource);
   }

   public SpeedSourceConfigurationEnum getSecondSpeedSource() {
      return this.secondSpeedSourceProperty().get();
   }

   public void setSecondSpeedSource(SpeedSourceConfigurationEnum secondSpeedSource) {
      this.secondSpeedSourceProperty().set(secondSpeedSource);
   }

   @Override
   public boolean isAbsBuiltIn() {
      return this.absBuiltInProperty().get();
   }

   public void setAbsBuiltIn(boolean absBuiltIn) {
      this.absBuiltInProperty().set(absBuiltIn);
   }

   public Long getDbId() {
      return this.dbId.get();
   }

   public ObjectProperty<Long> dbIdProperty() {
      return this.dbId;
   }

   public void setDbId(Long dbId) {
      this.dbId.set(dbId);
   }

   public boolean isConnectBleDevices() {
      return this.connectBleDevices.get();
   }

   public BooleanProperty connectBleDevicesProperty() {
      return this.connectBleDevices;
   }

   public void setConnectBleDevices(boolean connectBleDevices) {
      this.connectBleDevices.set(connectBleDevices);
   }

   public Short getNumberOfBleDevices() {
      return this.numberOfBleDevices.get();
   }

   public ObjectProperty<Short> numberOfBleDevicesProperty() {
      return this.numberOfBleDevices;
   }

   public void setNumberOfBleDevices(Short numberOfBleDevices) {
      this.numberOfBleDevices.set(numberOfBleDevices);
   }
}
