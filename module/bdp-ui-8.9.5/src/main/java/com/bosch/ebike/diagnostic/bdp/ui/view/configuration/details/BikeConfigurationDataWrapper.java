package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details;

import com.bosch.ebike.bes3.messagebus.IdentifierAvailableApplication;
import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum;
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration.PowerPortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BikeConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistModeMut;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.Wrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared.Light;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared.System;
import de.saxsys.mvvmfx.utils.mapping.accessorfunctions.ObjectGetter;
import de.saxsys.mvvmfx.utils.mapping.accessorfunctions.ObjectSetter;
import java.util.Set;
import java.util.UUID;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.StringProperty;

public class BikeConfigurationDataWrapper extends Wrapper<BikeConfigurationData> implements Light, System {
   private final ObjectProperty<PowerPortStatus> highPowerPortStatus = this.modelWrapper
      .field(BikeConfigurationData::getHighPowerPortStatus, BikeConfigurationData::setHighPowerPortStatus);
   private final ObjectProperty<PowerPortStatus> lowPowerPortStatus = this.modelWrapper
      .field(BikeConfigurationData::getLowPowerPortStatus, BikeConfigurationData::setLowPowerPortStatus);
   private final ObjectProperty<Boolean> highPowerPortConfigurableIbd = this.modelWrapper
      .field(BikeConfigurationData::getHighPowerPortConfigurableIbd, BikeConfigurationData::setHighPowerPortConfigurableIbd, null);
   private final ObjectProperty<Boolean> lowPowerPortConfigurableIbd = this.modelWrapper
      .field(BikeConfigurationData::getLowPowerPortConfigurableIbd, BikeConfigurationData::setLowPowerPortConfigurableIbd, null);
   private final ObjectProperty<MultiPurposePortStatus> multiPurposePortStatus = this.modelWrapper
      .field(BikeConfigurationData::getMultiPurposePortStatus, BikeConfigurationData::setMultiPurposePortStatus);
   private final ObjectProperty<Boolean> multiPurposePortConfigurableIbd = this.modelWrapper
      .field(BikeConfigurationData::getMultiPurposePortConfigurableIbd, BikeConfigurationData::setMultiPurposePortConfigurableIbd, null);
   private final BooleanProperty lightAttached = this.modelWrapper.field(BikeConfigurationData::getLightAttached, BikeConfigurationData::setLightAttached);
   private final ObjectProperty<BikeLightConfigurationEnum> lightStatus = this.modelWrapper
      .field(BikeConfigurationData::getLightStatus, BikeConfigurationData::setLightStatus);
   private final ObjectProperty<Double> lightPower = this.modelWrapper.field(BikeConfigurationData::getLightPower, BikeConfigurationData::setLightPower, null);
   private final ObjectProperty<Boolean> lightConfigurableIbd = this.modelWrapper
      .field(BikeConfigurationData::getLightConfigurableIbd, BikeConfigurationData::setLightConfigurableIbd, null);
   private final StringProperty displayLanguage = this.modelWrapper.field(BikeConfigurationData::getDisplayLanguage, BikeConfigurationData::setDisplayLanguage);
   private final ObjectProperty<TimeFormatEnum> timeFormat = this.modelWrapper
      .field(BikeConfigurationData::getTimeFormat, BikeConfigurationData::setTimeFormat);
   private final ObjectProperty<UnitEnum> lengthUnit = this.modelWrapper.field(BikeConfigurationData::getLengthUnit, BikeConfigurationData::setLengthUnit);
   private final ObjectProperty<EConnectModuleReadiness> connectModuleReadiness = this.modelWrapper
      .field(BikeConfigurationData::getConnectModuleReadiness, BikeConfigurationData::setConnectModuleReadiness);
   private final ObjectProperty<Boolean> rangeExtenderReadiness = this.modelWrapper
      .field(BikeConfigurationData::getRangeExtenderReadiness, BikeConfigurationData::setRangeExtenderReadiness, null);
   private final ObjectProperty<UUID> bikeId = this.modelWrapper.field(BikeConfigurationData::getBikeId, BikeConfigurationData::setBikeId);
   private final StringProperty oemBikeId = this.modelWrapper.field(BikeConfigurationData::getOemBikeId, BikeConfigurationData::setOemBikeId);
   private final StringProperty productLine = this.modelWrapper.field(BikeConfigurationData::getProductLine, BikeConfigurationData::setProductLine);
   private final StringProperty productApplicationId = this.modelWrapper
      .field(BikeConfigurationData::getProductApplicationId, BikeConfigurationData::setProductApplicationId);
   private final ObjectProperty<BikeCategoryEnum> bikeCategory = this.modelWrapper
      .field(BikeConfigurationData::getBikeCategory, BikeConfigurationData::setBikeCategory);
   private final ObjectProperty<IdentifierAvailableApplication> gearshiftType = this.modelWrapper
      .field(BikeConfigurationData::getGearshiftType, BikeConfigurationData::setGearshiftType);
   private final ObjectProperty<Double> maxGearRatio = this.modelWrapper
      .field(BikeConfigurationData::getMaxGearRatio, BikeConfigurationData::setMaxGearRatio, null);
   private final ObjectProperty<IdentifierAvailableApplication> maxSpeed = this.modelWrapper
      .field(BikeConfigurationData::getMaxSpeed, BikeConfigurationData::setMaxSpeed);
   private final ObjectProperty<Double> rearWheelCircumferenceOem = this.modelWrapper
      .field(BikeConfigurationData::getRearWheelCircumferenceOem, BikeConfigurationData::setRearWheelCircumferenceOem, null);
   private final ObjectProperty<SpeedSourceConfigurationEnum> speedSource = this.modelWrapper
      .field(BikeConfigurationData::getSpeedSource, BikeConfigurationData::setSpeedSource);
   private final ObjectProperty<SpeedSourceConfigurationEnum> secondSpeedSource = this.modelWrapper
      .field(BikeConfigurationData::getSecondSpeedSource, BikeConfigurationData::setSecondSpeedSource);
   private final StringProperty batteryKeyLockNumber = this.modelWrapper
      .field(BikeConfigurationData::getBatteryKeyLockNumber, BikeConfigurationData::setBatteryKeyLockNumber);
   private final ObjectProperty<Boolean> walkAssistanceAllowed = this.modelWrapper
      .field(BikeConfigurationData::getWalkAssistanceAllowed, BikeConfigurationData::setWalkAssistanceAllowed, null);
   private final ObjectProperty<Boolean> walkAssistanceEnabled = this.modelWrapper
      .field(BikeConfigurationData::getWalkAssistanceEnabled, BikeConfigurationData::setWalkAssistanceEnabled, null);
   private final ObjectProperty<Double> walkAssistanceSpeed = this.modelWrapper
      .field(BikeConfigurationData::getWalkAssistanceSpeed, BikeConfigurationData::setWalkAssistanceSpeed, null);
   private final ObjectProperty<Double> walkAssistanceMaxSpeed = this.modelWrapper
      .field(BikeConfigurationData::getWalkAssistanceMaximumSpeed, BikeConfigurationData::setWalkAssistanceMaximumSpeed, null);
   private final ObjectProperty<Double> curAdjustedWheelCircumference = this.modelWrapper
      .field(BikeConfigurationData::getCurAdjustedWheelCircumference, BikeConfigurationData::setCurAdjustedWheelCircumference, null);
   private final ObjectProperty<Double> minAdjustedWheelCircumference = this.modelWrapper
      .field(BikeConfigurationData::getMinAdjustedWheelCircumference, BikeConfigurationData::setMinAdjustedWheelCircumference, null);
   private final ObjectProperty<Double> maxAdjustedWheelCircumference = this.modelWrapper
      .field(BikeConfigurationData::getMaxAdjustedWheelCircumference, BikeConfigurationData::setMaxAdjustedWheelCircumference, null);
   // Bytecode: ModelWrapper.field(ObjectGetter, ObjectSetter)
   private final ObjectProperty<Set<IbdAssistModeMut>> assistModes = this.modelWrapper
      .field(
         (ObjectGetter<BikeConfigurationData, Set<IbdAssistModeMut>>) BikeConfigurationData::getAssistModes,
         (ObjectSetter<BikeConfigurationData, Set<IbdAssistModeMut>>) (model, value) -> {
            if (model.getAssistModes() != value) {
               model.getAssistModes().clear();
               model.getAssistModes().addAll(value);
            }
         }
      );
   private final ObjectProperty<StartAssistModePositionEnum> startupAssistMode = this.modelWrapper
      .field(BikeConfigurationData::getStartupAssistMode, BikeConfigurationData::setStartupAssistMode, null);
   private final ObjectProperty<Boolean> startupAssistModeConfigurable = this.modelWrapper
      .field(BikeConfigurationData::getStartupAssistModeConfigurable, BikeConfigurationData::setStartupAssistModeConfigurable, null);
   private final StringProperty bduProductCode = this.modelWrapper.field(BikeConfigurationData::getBduProductCode, BikeConfigurationData::setBduProductCode);

   public ObjectProperty<PowerPortStatus> highPowerPortStatusProperty() {
      return this.highPowerPortStatus;
   }

   public ObjectProperty<PowerPortStatus> lowPowerPortStatusProperty() {
      return this.lowPowerPortStatus;
   }

   @Override
   public ObjectProperty<MultiPurposePortStatus> multiPurposePortStatusProperty() {
      return this.multiPurposePortStatus;
   }

   public ObjectProperty<Boolean> lowPowerPortConfigurableIbdProperty() {
      return this.lowPowerPortConfigurableIbd;
   }

   public ObjectProperty<Boolean> highPowerPortConfigurableIbdProperty() {
      return this.highPowerPortConfigurableIbd;
   }

   @Override
   public BooleanProperty lightAttachedProperty() {
      return this.lightAttached;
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
   public ObjectProperty<Boolean> lightConfigurableIbdProperty() {
      return this.lightConfigurableIbd;
   }

   @Override
   public StringProperty displayLanguageProperty() {
      return this.displayLanguage;
   }

   @Override
   public ObjectProperty<TimeFormatEnum> timeFormatProperty() {
      return this.timeFormat;
   }

   @Override
   public ObjectProperty<UnitEnum> lengthUnitProperty() {
      return this.lengthUnit;
   }

   @Override
   public ObjectProperty<EConnectModuleReadiness> connectModuleReadinessProperty() {
      return this.connectModuleReadiness;
   }

   @Override
   public ObjectProperty<Boolean> rangeExtenderReadinessProperty() {
      return this.rangeExtenderReadiness;
   }

   public String getBatteryKeyLockNumber() {
      return this.batteryKeyLockNumber.get();
   }

   public StringProperty batteryKeyLockNumberProperty() {
      return this.batteryKeyLockNumber;
   }

   public void setBatteryKeyLockNumber(String batteryKeyLockNumber) {
      this.batteryKeyLockNumber.set(batteryKeyLockNumber);
   }

   public Boolean getWalkAssistanceAllowed() {
      return this.walkAssistanceAllowed.get();
   }

   public ObjectProperty<Boolean> walkAssistanceAllowedProperty() {
      return this.walkAssistanceAllowed;
   }

   public void setWalkAssistanceAllowed(Boolean walkAssistanceAllowed) {
      this.walkAssistanceAllowed.set(walkAssistanceAllowed);
   }

   public Boolean getWalkAssistanceEnabled() {
      return this.walkAssistanceEnabled.get();
   }

   public ObjectProperty<Boolean> walkAssistanceEnabledProperty() {
      return this.walkAssistanceEnabled;
   }

   public void setWalkAssistanceEnabled(Boolean walkAssistanceEnabled) {
      this.walkAssistanceEnabled.set(walkAssistanceEnabled);
   }

   public Double getWalkAssistanceSpeed() {
      return this.walkAssistanceSpeed.get();
   }

   public ObjectProperty<Double> walkAssistanceSpeedProperty() {
      return this.walkAssistanceSpeed;
   }

   public void setWalkAssistanceSpeed(Double walkAssistanceSpeed) {
      this.walkAssistanceSpeed.set(walkAssistanceSpeed);
   }

   public Double getWalkAssistanceMaxSpeed() {
      return this.walkAssistanceMaxSpeed.get();
   }

   public ObjectProperty<Double> walkAssistanceMaxSpeedProperty() {
      return this.walkAssistanceMaxSpeed;
   }

   public void setWalkAssistanceMaxSpeed(Double walkAssistanceMaxSpeed) {
      this.walkAssistanceMaxSpeed.set(walkAssistanceMaxSpeed);
   }

   public Double getCurAdjustedWheelCircumference() {
      return this.curAdjustedWheelCircumference.get();
   }

   public ObjectProperty<Double> curAdjustedWheelCircumferenceProperty() {
      return this.curAdjustedWheelCircumference;
   }

   public void setCurAdjustedWheelCircumference(Double curAdjustedWheelCircumference) {
      this.curAdjustedWheelCircumference.set(curAdjustedWheelCircumference);
   }

   public Double getMinAdjustedWheelCircumference() {
      return this.minAdjustedWheelCircumference.get();
   }

   public ObjectProperty<Double> minAdjustedWheelCircumferenceProperty() {
      return this.minAdjustedWheelCircumference;
   }

   public void setMinAdjustedWheelCircumference(Double minAdjustedWheelCircumference) {
      this.minAdjustedWheelCircumference.set(minAdjustedWheelCircumference);
   }

   public Double getMaxAdjustedWheelCircumference() {
      return this.maxAdjustedWheelCircumference.get();
   }

   public ObjectProperty<Double> maxAdjustedWheelCircumferenceProperty() {
      return this.maxAdjustedWheelCircumference;
   }

   public void setMaxAdjustedWheelCircumference(Double maxAdjustedWheelCircumference) {
      this.maxAdjustedWheelCircumference.set(maxAdjustedWheelCircumference);
   }

   public Set<IbdAssistModeMut> getAssistModes() {
      return this.assistModes.get();
   }

   public ObjectProperty<Set<IbdAssistModeMut>> assistModesProperty() {
      return this.assistModes;
   }

   public StartAssistModePositionEnum getStartupAssistMode() {
      return this.startupAssistMode.get();
   }

   public ObjectProperty<StartAssistModePositionEnum> startupAssistModeProperty() {
      return this.startupAssistMode;
   }

   public void setStartupAssistMode(StartAssistModePositionEnum startupAssistMode) {
      this.startupAssistMode.set(startupAssistMode);
   }

   public Boolean getStartupAssistModeConfigurable() {
      return this.startupAssistModeConfigurable.get();
   }

   public ObjectProperty<Boolean> startupAssistModeConfigurableProperty() {
      return this.startupAssistModeConfigurable;
   }

   public void setStartupAssistModeConfigurable(Boolean startupAssistModeConfigurable) {
      this.startupAssistModeConfigurable.set(startupAssistModeConfigurable);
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

   @Override
   public MultiPurposePortStatus getMultiPurposePortStatus() {
      return this.multiPurposePortStatus.get();
   }

   @Override
   public void setMultiPurposePortStatus(MultiPurposePortStatus multiPurposePortStatus) {
      this.multiPurposePortStatus.set(multiPurposePortStatus);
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

   public String getBduProductCode() {
      return this.bduProductCode.get();
   }

   public StringProperty bduProductCodeProperty() {
      return this.bduProductCode;
   }

   public void setBduProductCode(String bduProductCode) {
      this.bduProductCode.set(bduProductCode);
   }

   public SpeedSourceConfigurationEnum getSpeedSource() {
      return this.speedSource.get();
   }

   public ObjectProperty<SpeedSourceConfigurationEnum> speedSourceProperty() {
      return this.speedSource;
   }

   public void setSpeedSource(SpeedSourceConfigurationEnum speedSource) {
      this.speedSource.set(speedSource);
   }

   public SpeedSourceConfigurationEnum getSecondSpeedSource() {
      return this.secondSpeedSource.get();
   }

   public ObjectProperty<SpeedSourceConfigurationEnum> secondSpeedSourceProperty() {
      return this.secondSpeedSource;
   }

   public void setSecondSpeedSource(SpeedSourceConfigurationEnum secondSpeedSource) {
      this.secondSpeedSource.set(secondSpeedSource);
   }
}
