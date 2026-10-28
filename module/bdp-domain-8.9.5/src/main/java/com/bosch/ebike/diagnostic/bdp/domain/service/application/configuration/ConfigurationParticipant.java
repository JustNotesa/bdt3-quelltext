package com.bosch.ebike.diagnostic.bdp.domain.service.application.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration.ConfigurationDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Methods.Internal.MoveParticipant;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.ChildHoldingMixin;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DbChildClientParticipant;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Errors.UpdatedBySomeoneElse;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.AssistModeData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ItemNumber;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

public class ConfigurationParticipant extends DbChildClientParticipant<Configuration, ConfigurationData> {
   public ConfigurationParticipant(@NotNull Configuration base, @NotNull Long parentId, ChildHoldingMixin<Configuration, ConfigurationData> parent) {
      super(
         base,
         ConfigurationData.class,
         parent,
         parentId,
         List.of(
            base.getDataPoints().getAbsBuiltIn(),
            base.getDataPoints().getAbsCalibration(),
            base.getDataPoints().getAbsCalibrationChecksum(),
            base.getDataPoints().getAssistModes(),
            base.getDataPoints().getBikeCategory(),
            base.getDataPoints().getBikeCategoryChecksum(),
            base.getDataPoints().getBrakeHoseLengthFromCaliper(),
            base.getDataPoints().getBrakeHoseLengthFromCaliperChecksum(),
            base.getDataPoints().getBrakeHoseLengthFromMasterCylinder(),
            base.getDataPoints().getBrakeHoseLengthFromMasterCylinderChecksum(),
            base.getDataPoints().getConnectModuleReadiness(),
            base.getDataPoints().getRangeExtenderReadiness(),
            base.getDataPoints().getDisplayLanguage(),
            base.getDataPoints().getExcludedFromProduction(),
            base.getDataPoints().getFolderId(),
            base.getDataPoints().getFrontBrakeDiscCalliper(),
            base.getDataPoints().getFrontBrakeDiscCalliperChecksum(),
            base.getDataPoints().getFrontBrakeDiscDiameter(),
            base.getDataPoints().getFrontBrakeDiscDiameterChecksum(),
            base.getDataPoints().getFrontWheelCircumference(),
            base.getDataPoints().getFrontWheelCircumferenceChecksum(),
            base.getDataPoints().getGearshiftTypeId(),
            base.getDataPoints().getHighPowerPortStatus(),
            base.getDataPoints().getItemNumbers(),
            base.getDataPoints().getLengthUnit(),
            base.getDataPoints().getLightAttached(),
            base.getDataPoints().getLightPower(),
            base.getDataPoints().getLightStatus(),
            base.getDataPoints().getLowPowerPortStatus(),
            base.getDataPoints().getMultiPurposePortStatus(),
            base.getDataPoints().getMaxGearTransmissionRatio(),
            base.getDataPoints().getRegioSpeedId(),
            base.getDataPoints().getName(),
            base.getDataPoints().getProductionSite(),
            base.getDataPoints().getProductApplicationId(),
            base.getDataPoints().getRearWheelCircumferenceOem(),
            base.getDataPoints().getRearWheelCircumferenceChecksum(),
            base.getDataPoints().getSpeedSource(),
            base.getDataPoints().getTimeFormat(),
            base.getDataPoints().getAssistModesConfigurableIbd(),
            base.getDataPoints().getLowPowerPortConfigurableIbd(),
            base.getDataPoints().getHighPowerPortConfigurableIbd(),
            base.getDataPoints().getMultiPurposePortConfigurableIbd(),
            base.getDataPoints().getLightConfigurableIbd(),
            base.getDataPoints().getSecondSpeedSource(),
            base.getDataPoints().getBdpVersion(),
            base.getDataPoints().getDongleId(),
            base.getDataPoints().getConnectBleDevices(),
            base.getDataPoints().getNumberOfBleDevices()
         )
      );
      this.silentUpdate(base.getDataPoints().getAssistModes(), new HashSet<>());
      this.silentUpdate(base.getDataPoints().getItemNumbers(), new HashSet<>());
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.registerMethodWrapped(this.getBase().getMethods().getAddItemNumber(), this::addItemNumber);
      this.registerMethodWrapped(this.getBase().getMethods().getRemoveItemNumber(), this::removeItemNumber);
      this.registerMethodWrapped(this.getBase().getMethods().getAddOrUpdateAssistMode(), this::addOrUpdateAssistMode);
      this.registerMethodWrapped(this.getBase().getMethods().getRemoveAssistMode(), this::removeAssistMode);
   }

   protected <T> void store(ConfigurationData configurationData, DataPoint<T> dataPoint) {
      this.update(dataPoint, configurationData.get(dataPoint));
   }

   protected ItemNumber addItemNumber(String s) {
      ItemNumber item = new ItemNumber();
      item.setValue(s);
      this.modify(this.getBase().getDataPoints().getItemNumbers(), items -> {
         items.add(item);
         item.setParentId(this.getBase().getId());
         return items;
      });
      this.pushChangesToDb();
      return item;
   }

   protected Unit removeItemNumber(ItemNumber itemNumber) {
      this.modify(this.getBase().getDataPoints().getItemNumbers(), items -> {
         items.removeIf(it -> it.equals(itemNumber));
         return items;
      });
      this.pushChangesToDb();
      return Unit.INSTANCE;
   }

   protected Unit addOrUpdateAssistMode(AssistModeData assistMode) {
      this.modify(this.getBase().getDataPoints().getAssistModes(), assistModes -> {
         assistModes.removeIf(it -> it.getDbId().equals(assistMode.getDbId()));
         assistMode.setParentId(this.getBase().getId());
         assistModes.add(assistMode);
         return assistModes;
      });
      this.pushChangesToDb();
      return Unit.INSTANCE;
   }

   protected Unit removeAssistMode(AssistModeData assistMode) {
      this.modify(this.getBase().getDataPoints().getAssistModes(), assistModes -> {
         assistModes.removeIf(it -> it.equals(assistMode));
         return assistModes;
      });
      this.pushChangesToDb();
      return Unit.INSTANCE;
   }

   @Override
   public void removeAllChildren() {
   }

   protected void loadBean(ConfigurationData bean) {
      super.loadBean(bean);
      ConfigurationDataPoints dataPoints = this.base.getDataPoints();
      this.store(bean, dataPoints.getAbsBuiltIn());
      this.store(bean, dataPoints.getAbsCalibration());
      this.store(bean, dataPoints.getAbsCalibrationChecksum());
      this.store(bean, dataPoints.getAssistModes());
      this.store(bean, dataPoints.getBikeCategory());
      this.store(bean, dataPoints.getBikeCategoryChecksum());
      this.store(bean, dataPoints.getBrakeHoseLengthFromCaliper());
      this.store(bean, dataPoints.getBrakeHoseLengthFromCaliperChecksum());
      this.store(bean, dataPoints.getBrakeHoseLengthFromMasterCylinder());
      this.store(bean, dataPoints.getBrakeHoseLengthFromMasterCylinderChecksum());
      this.store(bean, dataPoints.getConnectModuleReadiness());
      this.store(bean, dataPoints.getRangeExtenderReadiness());
      this.store(bean, dataPoints.getDisplayLanguage());
      this.store(bean, dataPoints.getExcludedFromProduction());
      this.store(bean, dataPoints.getFolderId());
      this.store(bean, dataPoints.getFrontBrakeDiscCalliper());
      this.store(bean, dataPoints.getFrontBrakeDiscCalliperChecksum());
      this.store(bean, dataPoints.getFrontBrakeDiscDiameter());
      this.store(bean, dataPoints.getFrontBrakeDiscDiameterChecksum());
      this.store(bean, dataPoints.getFrontWheelCircumference());
      this.store(bean, dataPoints.getFrontWheelCircumferenceChecksum());
      this.store(bean, dataPoints.getGearshiftTypeId());
      this.store(bean, dataPoints.getHighPowerPortStatus());
      this.store(bean, dataPoints.getItemNumbers());
      this.store(bean, dataPoints.getLengthUnit());
      this.store(bean, dataPoints.getLightAttached());
      this.store(bean, dataPoints.getLightPower());
      this.store(bean, dataPoints.getLightStatus());
      this.store(bean, dataPoints.getLowPowerPortStatus());
      this.store(bean, dataPoints.getMultiPurposePortStatus());
      this.store(bean, dataPoints.getMaxGearTransmissionRatio());
      this.store(bean, dataPoints.getRegioSpeedId());
      this.store(bean, dataPoints.getName());
      this.store(bean, dataPoints.getProductionSite());
      this.store(bean, dataPoints.getProductApplicationId());
      this.store(bean, dataPoints.getRearWheelCircumferenceOem());
      this.store(bean, dataPoints.getRearWheelCircumferenceChecksum());
      this.store(bean, dataPoints.getSpeedSource());
      this.store(bean, dataPoints.getTimeFormat());
      this.store(bean, dataPoints.getAssistModesConfigurableIbd());
      this.store(bean, dataPoints.getLowPowerPortConfigurableIbd());
      this.store(bean, dataPoints.getHighPowerPortConfigurableIbd());
      this.store(bean, dataPoints.getMultiPurposePortConfigurableIbd());
      this.store(bean, dataPoints.getLightConfigurableIbd());
      this.store(bean, dataPoints.getSecondSpeedSource());
      this.store(bean, dataPoints.getBdpVersion());
      this.store(bean, dataPoints.getDongleId());
      this.store(bean, dataPoints.getConnectBleDevices());
      this.store(bean, dataPoints.getNumberOfBleDevices());
   }

   protected <T> void load(ConfigurationData configurationData, DataPoint<T> dataPoint) {
      configurationData.set(dataPoint, this.readOwn(dataPoint));
   }

   protected ConfigurationData createEmptyBean() {
      return new ConfigurationData();
   }

   protected ConfigurationData getBean() {
      ConfigurationData configurationData = (ConfigurationData)super.getBean();
      ConfigurationDataPoints dataPoints = this.base.getDataPoints();
      this.load(configurationData, dataPoints.getAbsBuiltIn());
      this.load(configurationData, dataPoints.getAbsCalibration());
      this.load(configurationData, dataPoints.getAbsCalibrationChecksum());
      this.load(configurationData, dataPoints.getAssistModes());
      this.load(configurationData, dataPoints.getBikeCategory());
      this.load(configurationData, dataPoints.getBikeCategoryChecksum());
      this.load(configurationData, dataPoints.getBrakeHoseLengthFromCaliper());
      this.load(configurationData, dataPoints.getBrakeHoseLengthFromCaliperChecksum());
      this.load(configurationData, dataPoints.getBrakeHoseLengthFromMasterCylinder());
      this.load(configurationData, dataPoints.getBrakeHoseLengthFromMasterCylinderChecksum());
      this.load(configurationData, dataPoints.getConnectModuleReadiness());
      this.load(configurationData, dataPoints.getRangeExtenderReadiness());
      this.load(configurationData, dataPoints.getDisplayLanguage());
      this.load(configurationData, dataPoints.getExcludedFromProduction());
      this.load(configurationData, dataPoints.getFolderId());
      this.load(configurationData, dataPoints.getFrontBrakeDiscCalliper());
      this.load(configurationData, dataPoints.getFrontBrakeDiscCalliperChecksum());
      this.load(configurationData, dataPoints.getFrontBrakeDiscDiameter());
      this.load(configurationData, dataPoints.getFrontBrakeDiscDiameterChecksum());
      this.load(configurationData, dataPoints.getFrontWheelCircumference());
      this.load(configurationData, dataPoints.getFrontWheelCircumferenceChecksum());
      this.load(configurationData, dataPoints.getGearshiftTypeId());
      this.load(configurationData, dataPoints.getHighPowerPortStatus());
      this.load(configurationData, dataPoints.getItemNumbers());
      this.load(configurationData, dataPoints.getLengthUnit());
      this.load(configurationData, dataPoints.getLightAttached());
      this.load(configurationData, dataPoints.getLightPower());
      this.load(configurationData, dataPoints.getLightStatus());
      this.load(configurationData, dataPoints.getLowPowerPortStatus());
      this.load(configurationData, dataPoints.getMultiPurposePortStatus());
      this.load(configurationData, dataPoints.getMaxGearTransmissionRatio());
      this.load(configurationData, dataPoints.getRegioSpeedId());
      this.load(configurationData, dataPoints.getName());
      this.load(configurationData, dataPoints.getProductionSite());
      this.load(configurationData, dataPoints.getProductApplicationId());
      this.load(configurationData, dataPoints.getRearWheelCircumferenceOem());
      this.load(configurationData, dataPoints.getRearWheelCircumferenceChecksum());
      this.load(configurationData, dataPoints.getSpeedSource());
      this.load(configurationData, dataPoints.getTimeFormat());
      this.load(configurationData, dataPoints.getAssistModesConfigurableIbd());
      this.load(configurationData, dataPoints.getLowPowerPortConfigurableIbd());
      this.load(configurationData, dataPoints.getHighPowerPortConfigurableIbd());
      this.load(configurationData, dataPoints.getMultiPurposePortConfigurableIbd());
      this.load(configurationData, dataPoints.getLightConfigurableIbd());
      this.load(configurationData, dataPoints.getSecondSpeedSource());
      this.load(configurationData, dataPoints.getBdpVersion());
      this.load(configurationData, dataPoints.getDongleId());
      this.load(configurationData, dataPoints.getConnectBleDevices());
      this.load(configurationData, dataPoints.getNumberOfBleDevices());
      return configurationData;
   }

   @Override
   protected void handleRejectedWithNewer(ErrorResult errorResult) {
      Long oldParentId = this.readOwn(this.getBase().getDataPoints().getParentId());
      super.handleRejectedWithNewer(errorResult);
      if (errorResult instanceof UpdatedBySomeoneElse) {
         ConfigurationData obj = this.beanTypeClass.cast(((UpdatedBySomeoneElse)errorResult).getNewValue());
         if (!Objects.equals(obj.getParentId(), oldParentId)) {
            this.bus.rpcSync(MoveParticipant.INSTANCE, new Pair<>(oldParentId, obj));
         }
      }
   }
}
