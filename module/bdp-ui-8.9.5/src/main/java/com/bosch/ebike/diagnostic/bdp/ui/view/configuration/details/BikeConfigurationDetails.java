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
import java.util.UUID;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import org.jetbrains.annotations.Nullable;

public class BikeConfigurationDetails extends BikeConfigurationData {
   protected final ObjectProperty<PowerPortStatus> lowPowerPortStatus = new SimpleObjectProperty<>(PowerPortStatus.DEACTIVATED);
   protected final ObjectProperty<PowerPortStatus> highPowerPortStatus = new SimpleObjectProperty<>(PowerPortStatus.DEACTIVATED);
   protected final ObjectProperty<MultiPurposePortStatus> multiPurposePortStatus = new SimpleObjectProperty<>();
   protected final ObjectProperty<Boolean> lowPowerPortConfigurableIbd = new SimpleObjectProperty<>();
   protected final ObjectProperty<Boolean> highPowerPortConfigurableIbd = new SimpleObjectProperty<>();
   protected final ObjectProperty<Boolean> multiPurposePortConfigurableIbd = new SimpleObjectProperty<>();
   protected final ObjectProperty<Boolean> lightAttached = new SimpleObjectProperty<>();
   protected final ObjectProperty<BikeLightConfigurationEnum> lightStatus = new SimpleObjectProperty<>();
   protected final ObjectProperty<Double> lightPower = new SimpleObjectProperty<>();
   protected final ObjectProperty<Boolean> lightConfigurableIbd = new SimpleObjectProperty<>();
   protected final ObjectProperty<String> displayLanguage = new SimpleObjectProperty<>();
   protected final ObjectProperty<TimeFormatEnum> timeFormat = new SimpleObjectProperty<>();
   protected final ObjectProperty<UnitEnum> lengthUnit = new SimpleObjectProperty<>();
   protected final ObjectProperty<EConnectModuleReadiness> connectModuleReadiness = new SimpleObjectProperty<>();
   protected final ObjectProperty<UUID> bikeId = new SimpleObjectProperty<>();
   protected final ObjectProperty<String> oemBikeId = new SimpleObjectProperty<>();
   protected final ObjectProperty<String> productLine = new SimpleObjectProperty<>();
   protected final ObjectProperty<BikeCategoryEnum> bikeCategory = new SimpleObjectProperty<>();
   protected final ObjectProperty<IdentifierAvailableApplication> gearshiftType = new SimpleObjectProperty<>();
   protected final ObjectProperty<Double> maxGearRatio = new SimpleObjectProperty<>();
   protected final ObjectProperty<IdentifierAvailableApplication> maxSpeed = new SimpleObjectProperty<>();
   protected final ObjectProperty<Double> rearWheelCircumferenceOem = new SimpleObjectProperty<>();
   protected final ObjectProperty<SpeedSourceConfigurationEnum> speedSource = new SimpleObjectProperty<>();
   protected final ObjectProperty<SpeedSourceConfigurationEnum> secondSpeedSource = new SimpleObjectProperty<>();
   protected final ObjectProperty<String> batteryKeyLockNumber = new SimpleObjectProperty<>();
   protected final ObjectProperty<Boolean> walkAssistanceAllowed = new SimpleObjectProperty<>();
   protected final ObjectProperty<Boolean> walkAssistanceEnabled = new SimpleObjectProperty<>();
   protected final ObjectProperty<Double> walkAssistanceMaxSpeed = new SimpleObjectProperty<>();
   protected final ObjectProperty<Double> walkAssistanceSpeed = new SimpleObjectProperty<>();
   protected final ObjectProperty<Double> curAdjustedWheelCircumference = new SimpleObjectProperty<>();
   protected final ObjectProperty<Double> minAdjustedWheelCircumference = new SimpleObjectProperty<>();
   protected final ObjectProperty<Double> maxAdjustedWheelCircumference = new SimpleObjectProperty<>();
   protected final ObjectProperty<StartAssistModePositionEnum> startupAssistMode = new SimpleObjectProperty<>();
   protected final ObjectProperty<Boolean> startupAssistModeConfigurable = new SimpleObjectProperty<>();
   protected final StringProperty bduProductCode = new SimpleStringProperty();

   public BikeConfigurationDetails(BikeConfigurationData other) {
      if (other != null) {
         this.copyFrom(other);
      }
   }

   @Nullable
   @Override
   public PowerPortStatus getLowPowerPortStatus() {
      return this.lowPowerPortStatus.get();
   }

   public ObjectProperty<PowerPortStatus> lowPowerPortStatusProperty() {
      return this.lowPowerPortStatus;
   }

   @Override
   public void setLowPowerPortStatus(PowerPortStatus lowPowerPortStatus) {
      this.lowPowerPortStatus.set(lowPowerPortStatus);
   }

   @Nullable
   @Override
   public PowerPortStatus getHighPowerPortStatus() {
      return this.highPowerPortStatus.get();
   }

   public ObjectProperty<PowerPortStatus> highPowerPortStatusProperty() {
      return this.highPowerPortStatus;
   }

   @Override
   public void setHighPowerPortStatus(PowerPortStatus highPowerPortStatus) {
      this.highPowerPortStatus.set(highPowerPortStatus);
   }

   @Override
   public MultiPurposePortStatus getMultiPurposePortStatus() {
      return this.multiPurposePortStatus.get();
   }

   public ObjectProperty<MultiPurposePortStatus> multiPurposePortStatusProperty() {
      return this.multiPurposePortStatus;
   }

   @Override
   public void setMultiPurposePortStatus(MultiPurposePortStatus multiPurposePortStatus) {
      this.multiPurposePortStatus.set(multiPurposePortStatus);
   }

   @Nullable
   @Override
   public Boolean getLowPowerPortConfigurableIbd() {
      return this.lowPowerPortConfigurableIbd.get();
   }

   public ObjectProperty<Boolean> lowPowerPortConfigurableIbdProperty() {
      return this.lowPowerPortConfigurableIbd;
   }

   @Override
   public void setLowPowerPortConfigurableIbd(Boolean lowPowerPortConfigurableIbd) {
      this.lowPowerPortConfigurableIbd.set(lowPowerPortConfigurableIbd);
   }

   @Nullable
   @Override
   public Boolean getHighPowerPortConfigurableIbd() {
      return this.highPowerPortConfigurableIbd.get();
   }

   public ObjectProperty<Boolean> highPowerPortConfigurableIbdProperty() {
      return this.highPowerPortConfigurableIbd;
   }

   @Override
   public void setHighPowerPortConfigurableIbd(Boolean highPowerPortConfigurableIbd) {
      this.highPowerPortConfigurableIbd.set(highPowerPortConfigurableIbd);
   }

   @Override
   public Boolean getMultiPurposePortConfigurableIbd() {
      return this.multiPurposePortConfigurableIbd.get();
   }

   public ObjectProperty<Boolean> multiPurposePortConfigurableIbdProperty() {
      return this.multiPurposePortConfigurableIbd;
   }

   @Override
   public void setMultiPurposePortConfigurableIbd(Boolean multiPurposePortConfigurableIbd) {
      this.multiPurposePortConfigurableIbd.set(multiPurposePortConfigurableIbd);
   }

   @Nullable
   @Override
   public Boolean getLightAttached() {
      return this.lightAttached.get();
   }

   public ObjectProperty<Boolean> lightAttachedProperty() {
      return this.lightAttached;
   }

   @Override
   public void setLightAttached(Boolean lightAttached) {
      this.lightAttached.set(lightAttached);
   }

   @Nullable
   @Override
   public BikeLightConfigurationEnum getLightStatus() {
      return this.lightStatus.get();
   }

   public ObjectProperty<BikeLightConfigurationEnum> lightStatusProperty() {
      return this.lightStatus;
   }

   @Override
   public void setLightStatus(BikeLightConfigurationEnum lightStatus) {
      this.lightStatus.set(lightStatus);
   }

   @Nullable
   @Override
   public Double getLightPower() {
      return this.lightPower.get();
   }

   public ObjectProperty<Double> lightPowerProperty() {
      return this.lightPower;
   }

   @Override
   public void setLightPower(Double lightPower) {
      this.lightPower.set(lightPower);
   }

   @Nullable
   @Override
   public Boolean getLightConfigurableIbd() {
      return this.lightConfigurableIbd.get();
   }

   public ObjectProperty<Boolean> lightConfigurableIbdProperty() {
      return this.lightConfigurableIbd;
   }

   @Override
   public void setLightConfigurableIbd(Boolean lightConfigurableIbd) {
      this.lightConfigurableIbd.set(lightConfigurableIbd);
   }

   @Nullable
   @Override
   public String getDisplayLanguage() {
      return this.displayLanguage.get();
   }

   public ObjectProperty<String> displayLanguageProperty() {
      return this.displayLanguage;
   }

   @Override
   public void setDisplayLanguage(String displayLanguage) {
      this.displayLanguage.set(displayLanguage);
   }

   @Nullable
   @Override
   public TimeFormatEnum getTimeFormat() {
      return this.timeFormat.get();
   }

   public ObjectProperty<TimeFormatEnum> timeFormatProperty() {
      return this.timeFormat;
   }

   @Override
   public void setTimeFormat(TimeFormatEnum timeFormat) {
      this.timeFormat.set(timeFormat);
   }

   @Nullable
   @Override
   public UnitEnum getLengthUnit() {
      return this.lengthUnit.get();
   }

   public ObjectProperty<UnitEnum> lengthUnitProperty() {
      return this.lengthUnit;
   }

   @Override
   public void setLengthUnit(UnitEnum lengthUnit) {
      this.lengthUnit.set(lengthUnit);
   }

   @Nullable
   @Override
   public EConnectModuleReadiness getConnectModuleReadiness() {
      return this.connectModuleReadiness.get();
   }

   public ObjectProperty<EConnectModuleReadiness> connectModuleReadinessProperty() {
      return this.connectModuleReadiness;
   }

   @Override
   public void setConnectModuleReadiness(EConnectModuleReadiness connectModuleReadiness) {
      this.connectModuleReadiness.set(connectModuleReadiness);
   }

   @Nullable
   @Override
   public UUID getBikeId() {
      return this.bikeId.get();
   }

   public ObjectProperty<UUID> bikeIdProperty() {
      return this.bikeId;
   }

   @Override
   public void setBikeId(UUID value) {
      this.bikeId.set(value);
   }

   @Nullable
   @Override
   public String getOemBikeId() {
      return this.oemBikeId.get();
   }

   public ObjectProperty<String> oemBikeIdProperty() {
      return this.oemBikeId;
   }

   @Override
   public void setOemBikeId(String value) {
      this.oemBikeId.set(value);
   }

   @Nullable
   @Override
   public String getProductLine() {
      return this.productLine.get();
   }

   public ObjectProperty<String> productLineProperty() {
      return this.productLine;
   }

   @Override
   public void setProductLine(String value) {
      this.productLine.set(value);
   }

   @Nullable
   @Override
   public BikeCategoryEnum getBikeCategory() {
      return this.bikeCategory.get();
   }

   public ObjectProperty<BikeCategoryEnum> bikeCategoryProperty() {
      return this.bikeCategory;
   }

   @Override
   public void setBikeCategory(BikeCategoryEnum value) {
      this.bikeCategory.set(value);
   }

   @Nullable
   @Override
   public IdentifierAvailableApplication getGearshiftType() {
      return this.gearshiftType.get();
   }

   public ObjectProperty<IdentifierAvailableApplication> gearshiftTypeProperty() {
      return this.gearshiftType;
   }

   @Override
   public void setGearshiftType(IdentifierAvailableApplication value) {
      this.gearshiftType.set(value);
   }

   @Nullable
   @Override
   public Double getMaxGearRatio() {
      return this.maxGearRatio.get();
   }

   public ObjectProperty<Double> maxGearRatioProperty() {
      return this.maxGearRatio;
   }

   @Override
   public void setMaxGearRatio(Double value) {
      this.maxGearRatio.set(value);
   }

   @Nullable
   @Override
   public Double getRearWheelCircumferenceOem() {
      return this.rearWheelCircumferenceOem.get();
   }

   public ObjectProperty<Double> rearWheelCircumferenceOemProperty() {
      return this.rearWheelCircumferenceOem;
   }

   @Override
   public void setRearWheelCircumferenceOem(Double value) {
      this.rearWheelCircumferenceOem.set(value);
   }

   @Nullable
   @Override
   public IdentifierAvailableApplication getMaxSpeed() {
      return this.maxSpeed.get();
   }

   public ObjectProperty<IdentifierAvailableApplication> maxSpeedProperty() {
      return this.maxSpeed;
   }

   @Override
   public void setMaxSpeed(IdentifierAvailableApplication value) {
      this.maxSpeed.set(value);
   }

   @Nullable
   @Override
   public SpeedSourceConfigurationEnum getSpeedSource() {
      return this.speedSource.get();
   }

   public ObjectProperty<SpeedSourceConfigurationEnum> speedSourceProperty() {
      return this.speedSource;
   }

   @Override
   public void setSpeedSource(SpeedSourceConfigurationEnum speedSource) {
      this.speedSource.set(speedSource);
   }

   @Nullable
   @Override
   public SpeedSourceConfigurationEnum getSecondSpeedSource() {
      return this.secondSpeedSource.get();
   }

   public ObjectProperty<SpeedSourceConfigurationEnum> secondSpeedSourceProperty() {
      return this.secondSpeedSource;
   }

   @Override
   public void setSecondSpeedSource(SpeedSourceConfigurationEnum secondSpeedSource) {
      this.secondSpeedSource.set(secondSpeedSource);
   }

   @Nullable
   @Override
   public String getBatteryKeyLockNumber() {
      return this.batteryKeyLockNumber.get();
   }

   public ObjectProperty<String> batteryKeyLockNumberProperty() {
      return this.batteryKeyLockNumber;
   }

   @Override
   public void setBatteryKeyLockNumber(String batteryKeyLockNumber) {
      this.batteryKeyLockNumber.set(batteryKeyLockNumber);
   }

   @Nullable
   @Override
   public Boolean getWalkAssistanceAllowed() {
      return this.walkAssistanceAllowed.get();
   }

   public ObjectProperty<Boolean> walkAssistanceAllowedProperty() {
      return this.walkAssistanceAllowed;
   }

   @Override
   public void setWalkAssistanceAllowed(Boolean walkAssistanceAllowed) {
      this.walkAssistanceAllowed.set(walkAssistanceAllowed);
   }

   @Nullable
   @Override
   public Boolean getWalkAssistanceEnabled() {
      return this.walkAssistanceEnabled.get();
   }

   public ObjectProperty<Boolean> walkAssistanceEnabledProperty() {
      return this.walkAssistanceEnabled;
   }

   @Override
   public void setWalkAssistanceEnabled(Boolean walkAssistanceEnabled) {
      this.walkAssistanceEnabled.set(walkAssistanceEnabled);
   }

   @Nullable
   @Override
   public Double getWalkAssistanceMaximumSpeed() {
      return this.walkAssistanceMaxSpeed.get();
   }

   public ObjectProperty<Double> walkAssistanceMaxSpeedProperty() {
      return this.walkAssistanceMaxSpeed;
   }

   @Override
   public void setWalkAssistanceMaximumSpeed(Double walkAssistanceMaxSpeed) {
      this.walkAssistanceMaxSpeed.set(walkAssistanceMaxSpeed);
   }

   @Nullable
   @Override
   public Double getWalkAssistanceSpeed() {
      return this.walkAssistanceSpeed.get();
   }

   public ObjectProperty<Double> walkAssistanceSpeedProperty() {
      return this.walkAssistanceSpeed;
   }

   @Override
   public void setWalkAssistanceSpeed(Double walkAssistanceSpeed) {
      this.walkAssistanceSpeed.set(walkAssistanceSpeed);
   }

   @Nullable
   @Override
   public Double getCurAdjustedWheelCircumference() {
      return this.curAdjustedWheelCircumference.get();
   }

   public ObjectProperty<Double> curAdjustedWheelCircumferenceProperty() {
      return this.curAdjustedWheelCircumference;
   }

   @Override
   public void setCurAdjustedWheelCircumference(Double curAdjustedWheelCircumference) {
      this.curAdjustedWheelCircumference.set(curAdjustedWheelCircumference);
   }

   @Nullable
   @Override
   public Double getMinAdjustedWheelCircumference() {
      return this.minAdjustedWheelCircumference.get();
   }

   public ObjectProperty<Double> minAdjustedWheelCircumferenceProperty() {
      return this.minAdjustedWheelCircumference;
   }

   @Override
   public void setMinAdjustedWheelCircumference(Double minAdjustedWheelCircumference) {
      this.minAdjustedWheelCircumference.set(minAdjustedWheelCircumference);
   }

   @Nullable
   @Override
   public Double getMaxAdjustedWheelCircumference() {
      return this.maxAdjustedWheelCircumference.get();
   }

   public ObjectProperty<Double> maxAdjustedWheelCircumferenceProperty() {
      return this.maxAdjustedWheelCircumference;
   }

   @Override
   public void setMaxAdjustedWheelCircumference(Double maxAdjustedWheelCircumference) {
      this.maxAdjustedWheelCircumference.set(maxAdjustedWheelCircumference);
   }

   @Nullable
   @Override
   public StartAssistModePositionEnum getStartupAssistMode() {
      return this.startupAssistMode.get();
   }

   public ObjectProperty<StartAssistModePositionEnum> startupAssistModeProperty() {
      return this.startupAssistMode;
   }

   @Override
   public void setStartupAssistMode(StartAssistModePositionEnum startupAssistMode) {
      this.startupAssistMode.set(startupAssistMode);
   }

   @Nullable
   @Override
   public Boolean getStartupAssistModeConfigurable() {
      return this.startupAssistModeConfigurable.get();
   }

   public ObjectProperty<Boolean> startupAssistModeConfigurableProperty() {
      return this.startupAssistModeConfigurable;
   }

   @Override
   public void setStartupAssistModeConfigurable(Boolean startupAssistModeConfigurable) {
      this.startupAssistModeConfigurable.set(startupAssistModeConfigurable);
   }

   @Override
   public String getBduProductCode() {
      return this.bduProductCode.get();
   }

   public StringProperty bduProductCodeProperty() {
      return this.bduProductCode;
   }

   @Override
   public void setBduProductCode(String bduProductCode) {
      this.bduProductCode.set(bduProductCode);
   }
}
