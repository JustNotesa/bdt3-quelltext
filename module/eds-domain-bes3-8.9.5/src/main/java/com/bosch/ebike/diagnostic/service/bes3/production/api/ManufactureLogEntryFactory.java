package com.bosch.ebike.diagnostic.service.bes3.production.api;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.CompleteConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.EffectiveVersions;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.AssistModeData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.LogEntry;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.ManufactureComponent;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.ManufactureConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.ManufactureData;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.ByteUtils;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3ComponentAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import org.jetbrains.annotations.Nullable;

@Singleton
public class ManufactureLogEntryFactory {
   @Inject
   Bus bus;
   @Inject
   Settings settings;
   @Inject
   Bes3BusBikeInformationService bes3Bike;

   @Nullable
   public LogEntry getLogEntry(CompleteConfiguration configuration, Map<Bes3Component, EffectiveVersions> components, String hsmSerialNumber) {
      LogEntry logEntry = null;
      if (configuration != null && components != null) {
         logEntry = new LogEntry();
         Timestamp timestamp = new Timestamp(Calendar.getInstance().getTime().getTime());
         logEntry.setTimestamp(timestamp.toString());
         logEntry.setConfiguration(this.getManufactureConfiguration(configuration, timestamp));
         this.createAndFillComponents(components, logEntry);
         logEntry.setData(this.getManufactureData(configuration, hsmSerialNumber));
         logEntry.setFlashedFromProduction(configuration.getBikeProductionData().isFlashedFromProduction());
      }

      return logEntry;
   }

   private ManufactureConfiguration getManufactureConfiguration(CompleteConfiguration configuration, Timestamp timestamp) {
      ManufactureConfiguration manufactureConfiguration = new ManufactureConfiguration();
      Optional.ofNullable(configuration.getBikeId()).ifPresent(systemId -> manufactureConfiguration.setSystemId(systemId.toString()));
      manufactureConfiguration.setBatLockKeyNo(configuration.getBikeProductionData().getBatteryKeyLockNumber());
      manufactureConfiguration.setOemFreeTextField(configuration.getBikeProductionData().getNote());
      manufactureConfiguration.setAbsBrakeFoundFront(configuration.getConfiguration().getFrontBrakeDiscCalliper());
      manufactureConfiguration.setAbsCalibrationType(configuration.getConfiguration().getAbsCalibration());
      Optional.ofNullable(configuration.getConfiguration().getBrakeHoseLengthFromMasterCylinder())
         .ifPresent(manufactureConfiguration::setAbsBrakeHoseLengthMaster);
      Optional.ofNullable(configuration.getConfiguration().getBrakeHoseLengthFromCaliper()).ifPresent(manufactureConfiguration::setAbsBrakeHoseLengthCaliper);
      manufactureConfiguration.setLanguage(configuration.getConfiguration().getDisplayLanguage());
      manufactureConfiguration.setLightAvailable(configuration.getConfiguration().getLightAttached());
      manufactureConfiguration.setSpeedSourceConfigCapa(Boolean.FALSE);
      manufactureConfiguration.setProductionDate(timestamp.toString().substring(0, 10));
      manufactureConfiguration.setProductionLine(this.settings.get(Setting.ProductionLocation));
      manufactureConfiguration.setProductionSite(configuration.getConfiguration().getProductionSite());
      Optional.ofNullable(configuration.getConfiguration().getAbsBuiltIn()).ifPresent(manufactureConfiguration::setAbsAssembled);
      Optional.ofNullable(configuration.getConfiguration().getSecondSpeedSource()).ifPresent(manufactureConfiguration::setSecondSpeed);
      Optional.ofNullable(configuration.getConfiguration().getBikeCategory()).ifPresent(manufactureConfiguration::setAbsBikeCategory);
      Optional.ofNullable(configuration.getConfiguration().getConnectModuleReadiness()).ifPresent(manufactureConfiguration::setConnectModuleReadiness);
      Optional.ofNullable(configuration.getConfiguration().getRangeExtenderReadiness()).ifPresent(manufactureConfiguration::setRangeExtenderReadiness);
      Optional.ofNullable(configuration.getConfiguration().getFrontBrakeDiscDiameter()).ifPresent(manufactureConfiguration::setAbsBrakeDiscSizeFront);
      Optional.ofNullable(configuration.getConfiguration().getAssistModesConfigurableIbd())
         .ifPresent(manufactureConfiguration::setAssistModeConfigurationLocked);
      Optional.ofNullable(configuration.getConfiguration().getFrontWheelCircumference()).ifPresent(manufactureConfiguration::setFrontWheelCircumference);
      Optional.ofNullable(configuration.getConfiguration().getMaxGearTransmissionRatio()).ifPresent(manufactureConfiguration::setGearRatio);
      Optional.ofNullable(configuration.getConfiguration().getHighPowerPortStatus()).ifPresent(manufactureConfiguration::setHppConfiguration);
      Optional.ofNullable(configuration.getConfiguration().getHighPowerPortConfigurableIbd())
         .ifPresent(manufactureConfiguration::setHppConfigurationCapability);
      Optional.ofNullable(configuration.getConfiguration().getLightConfigurableIbd()).ifPresent(manufactureConfiguration::setLightConfigurationCapability);
      Optional.ofNullable(configuration.getConfiguration().getLightStatus()).ifPresent(manufactureConfiguration::setLightConfiguration);
      Optional.ofNullable(configuration.getConfiguration().getLightPower()).ifPresent(manufactureConfiguration::setLightPower);
      Optional.ofNullable(configuration.getConfiguration().getLowPowerPortStatus()).ifPresent(manufactureConfiguration::setLppConfiguration);
      Optional.ofNullable(configuration.getConfiguration().getLowPowerPortConfigurableIbd()).ifPresent(manufactureConfiguration::setLppConfigurationCapability);
      Optional.ofNullable(configuration.getConfiguration().getRearWheelCircumferenceOem()).ifPresent(manufactureConfiguration::setRearWheelCircumference);
      Optional.ofNullable(configuration.getConfiguration().getSpeedSource()).ifPresent(manufactureConfiguration::setSpeedSource);
      Optional.ofNullable(configuration.getConfiguration().getTimeFormat()).ifPresent(manufactureConfiguration::setTimeFormat);
      Optional.ofNullable(configuration.getConfiguration().getLengthUnit()).ifPresent(manufactureConfiguration::setUnit);
      Optional.ofNullable(configuration.getConfiguration().getMultiPurposePortStatus()).ifPresent(manufactureConfiguration::setMultiPurposePortConfiguration);
      Optional.ofNullable(configuration.getConfiguration().getMultiPurposePortConfigurableIbd())
         .ifPresent(manufactureConfiguration::setMultiPurposePortConfigurationCapability);
      configuration.getConfiguration()
         .getGearShift(configuration.getProductionContainer())
         .ifPresent(gear -> manufactureConfiguration.setGearSystemId(gear.getId()));
      configuration.getConfiguration()
         .getGearShift(configuration.getProductionContainer())
         .ifPresent(gear -> manufactureConfiguration.setGearSystemName(gear.getName()));
      configuration.getConfiguration()
         .getSpeedRegion(configuration.getProductionContainer())
         .ifPresent(speedRegion -> manufactureConfiguration.setSpeedRegionTypeId(speedRegion.getId()));
      configuration.getConfiguration()
         .getSpeedRegion(configuration.getProductionContainer())
         .ifPresent(speedRegion -> manufactureConfiguration.setSpeedRegionTypeName(speedRegion.getName()));
      configuration.getConfiguration()
         .getProduct(configuration.getProductionContainer())
         .ifPresent(product -> manufactureConfiguration.setProductLineId(product.getId()));
      configuration.getConfiguration()
         .getProduct(configuration.getProductionContainer())
         .ifPresent(product -> manufactureConfiguration.setProductLineName(product.getName()));
      ArrayList<String> assistModeDataListBrc = this.getAssistModes(configuration, AssistModeData::isAvailableOnBrc);
      manufactureConfiguration.setAssistModesAvailBrc(assistModeDataListBrc.toString());
      ArrayList<String> assistModeDataListBdu = this.getAssistModes(configuration, AssistModeData::isAvailableOnBike);
      manufactureConfiguration.setAssistModesBdu(assistModeDataListBdu.toString());
      return manufactureConfiguration;
   }

   private ArrayList<String> getAssistModes(CompleteConfiguration configuration, Predicate<AssistModeData> onBikeOnBrcFilter) {
      ArrayList<String> assistModeDataList = new ArrayList<>();
      Optional.ofNullable(configuration.getConfiguration().getAssistModes())
         .ifPresent(
            assistModeDataSet -> assistModeDataSet.stream()
               .filter(onBikeOnBrcFilter)
               .filter(assistModeData -> assistModeData.getName() != null)
               .forEach(assistModeData -> assistModeDataList.add(assistModeData.getName()))
         );
      return assistModeDataList;
   }

   private ManufactureData getManufactureData(CompleteConfiguration configuration, String hsmSerialNumber) {
      ManufactureData manufactureData = new ManufactureData();
      manufactureData.setBikeId(configuration.getBikeProductionData().getBikeId());
      manufactureData.setConfigurationName(configuration.getConfiguration().getName());
      if (configuration.getProductionContainer() != null) {
         manufactureData.setReleaseSetId(configuration.getProductionContainer().getReleaseSetId());
         manufactureData.setReleaseSetName(configuration.getProductionContainer().getReleaseSetName());
         manufactureData.setContainerBrandId(configuration.getProductionContainer().getContainerBrandId());
         manufactureData.setContainerBrandName(configuration.getProductionContainer().getContainerBrandName());
      }

      manufactureData.setDatasetId(String.valueOf(configuration.getConfiguration().getDbId()));
      manufactureData.setHsmId(hsmSerialNumber);
      manufactureData.setConfigurationModified(configuration.getBikeProductionData().isModified());
      if (Boolean.TRUE.equals(this.bus.read(RemoteControl.INSTANCE.getDataPoints().getAntiLockBrakeSystemAvailable()))) {
         Optional.ofNullable(this.bus.read(AntiLockBrakeSystem.INSTANCE.getDataPoints().getFrontWheelSpeedSensorAssemblyTest()))
            .ifPresent(assemblyTest -> manufactureData.setFrontWheelSpeedSensorAssemblyTest(assemblyTest.name()));
         Optional.ofNullable(this.bus.read(AntiLockBrakeSystem.INSTANCE.getDataPoints().getRearWheelSpeedSensorAssemblyTest()))
            .ifPresent(assemblyTest -> manufactureData.setRearWheelSpeedSensorAssemblyTest(assemblyTest.name()));
      }

      String addresses = configuration.getBikeProductionData().getBleMacAddresses().stream().map(ByteUtils::formatMacAddress).collect(Collectors.joining(","));
      manufactureData.setConnectedBleDevices(addresses);
      manufactureData.setOemBikeModelId(configuration.getBikeProductionData().getOemBikeModelId());
      manufactureData.setInstallationMethod(configuration.getBikeProductionData().getInstallationMethod().name());
      return manufactureData;
   }

   private void createAndFillComponents(Map<Bes3Component, EffectiveVersions> components, LogEntry logEntry) {
      components.forEach((component, versions) -> {
         ManufactureComponent data = this.fillComponentData(component, versions);
         if (component == Bes3Component.RemoteControl.INSTANCE) {
            logEntry.setRemoteControlComponentData(data);
         } else if (component == Bes3Component.Motor.INSTANCE) {
            logEntry.setDriveUnitComponentData(data);
         } else if (component == Bes3Component.BatteryOne.INSTANCE) {
            logEntry.setBattery1ComponentData(data);
         } else if (component == Bes3Component.BatteryTwo.INSTANCE) {
            logEntry.setBattery2ComponentData(data);
         } else if (component == Bes3Component.BatteryThree.INSTANCE) {
            logEntry.setBattery3ComponentData(data);
         } else if (component == Bes3Component.Display.INSTANCE) {
            logEntry.setDisplayComponentData(data);
         } else if (component == Bes3Component.AntiLockBrakeSystem.INSTANCE) {
            logEntry.setAntiLockBrakeSystemComponentData(data);
         } else if (component == Bes3Component.ConnectModule.INSTANCE) {
            logEntry.setConnectModuleComponentData(data);
         }
      });
   }

   private ManufactureComponent fillComponentData(Bes3Component forComponent, EffectiveVersions versions) {
      ManufactureComponent component = new ManufactureComponent();
      Bes3ComponentAdapter adapter = this.bes3Bike.getAdapter(forComponent);
      Optional.ofNullable(adapter.getManufacturingDate().getValue()).ifPresent(component::setDateOfManufacture);
      Optional.ofNullable(adapter.getHardwareVersion().getValue()).ifPresent(hardwareVersion -> component.setHwVersion(hardwareVersion.getValue()));
      Optional.ofNullable(adapter.getHardwareSoftwareVersion().getValue()).ifPresent(hwSwVersion -> component.setHwSwVersion(hwSwVersion.getValue()));
      Optional.ofNullable(adapter.getPartNumber().getValue()).ifPresent(component::setPartNumber);
      Optional.ofNullable(adapter.getProductName().getValue()).ifPresent(component::setProductName);
      Optional.ofNullable(adapter.getProductCode().getValue()).ifPresent(component::setProductCode);
      Optional.ofNullable(adapter.getSerialNumber().getValue()).ifPresent(component::setSerialNumber);
      component.setSwVersion(versions.getSwVersion().toString());
      component.setBootloaderSwVersion(versions.getBootloaderSwVersion().toString());
      return component;
   }

   public enum FLASH_RESULT {
      BIKE_SUCCESS,
      BIKE_FAILED,
      BRC_ONLY_SUCCESS,
      BRC_ONLY_FAILED,
      PARAMETER_ONLY_SUCCESS,
      PARAMETER_ONLY_FAILED,
      SUCCESS_BUT_MISS_COMPONENTS,
      ERROR_BUT_MISS_COMPONENTS,
      TRANSFER_SUCCESS;
   }
}
