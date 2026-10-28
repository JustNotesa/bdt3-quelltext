package com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents;

import com.bosch.ebike.bes3.messagebus.UdsIdentificationData;
import com.bosch.ebike.bes3.messagebus.Uint16NormFactor10Message;
import com.bosch.ebike.diagnostic.base.domain.bike.util.mapping.BatteryProductCodeTypeVariantMapper;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeDataPoint;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery.BatteryDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.BatteryMessageBusWrapper;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.common.ConversionsKt;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BbpAdapter;
import com.google.inject.Inject;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class BatteryParticipant<T extends Battery> extends ComponentParticipant<T> {
   private static final Logger LOGGER = LoggerFactory.getLogger(BatteryParticipant.class);
   protected final Bes3BbpAdapter bbpAdapter;
   protected final int batteryNum;

   @Inject
   protected BatteryParticipant(T base, Bes3BbpAdapter bbpAdapter, ComponentAddresses componentAddresses) {
      super(base, List.of(), BatteryProductCodeTypeVariantMapper.INSTANCE, componentAddresses);
      this.bbpAdapter = bbpAdapter;
      this.batteryNum = base.getId();
   }

   public static Map<String, TYPE_VARIANT> getBatteryMap() {
      return BatteryProductCodeTypeVariantMapper.INSTANCE.getMap();
   }

   @NotNull
   protected abstract BatteryMessageBusWrapper getMessageBusWrapper();

   @NotNull
   @Override
   protected Flow<EConnectedState> getDelegateConnectedDataPoint() {
      return this.bbpAdapter.getConnectedState();
   }

   @Nullable
   @Override
   protected BikeDataPoint<UdsIdentificationData> getBootloaderStateDataPoint() {
      return switch (this.batteryNum) {
         case 0 -> RemoteControl.INSTANCE.getDataPoints().getBattery1UdsIdentificationData();
         case 1 -> RemoteControl.INSTANCE.getDataPoints().getBattery2UdsIdentificationData();
         default -> {
            LOGGER.error("Battery not allowed: {}", this.batteryNum);
            yield null;
         }
      };
   }

   @Override
   protected void doInit() {
      super.doInit();
      BatteryDataPoints dps = this.getBaseAddressBook().getDataPoints();
      BatteryMessageBusWrapper mb = this.getMessageBusWrapper();
      Set<MainUseCase> diagnosis = Set.of(MainUseCase.DIAGNOSIS);
      this.registerBikeDataPoint(diagnosis, dps.getStateOfCharge(), mb.getStateOfCharge(), ConversionsKt.ubyteToShort());
      this.registerBikeDataPoint(diagnosis, dps.getPresentCellTemperature(), mb.getPresentCellTemperature(), ConversionsKt.scaleShortToDouble(0.1));
      this.registerBikeDataPoint(diagnosis, dps.getPresentCellVoltage(), mb.getPresentCellVoltage(), ConversionsKt.scaleUshortToDouble(0.001));
      this.registerBikeDataPoint(diagnosis, dps.getRemainingEnergy(), mb.getRemainingEnergy(), Uint16NormFactor10Message::getValue);
      this.registerBikeDataPoint(diagnosis, dps.getEnableLedTestMode(), mb.getEnableLedTestMode(), identity(), identity());
      this.registerBikeDataPoint(diagnosis, dps.getLedTestPatternOn(), mb.getLedTestPatternOn(), identity(), identity());
      this.registerBikeDataPoint(diagnosis, dps.getEnableButtonTestMode(), mb.getEnableButtonTestMode(), identity(), identity());
      this.registerBikeDataPoint(diagnosis, true, true, dps.getButtonPressed(), mb.getButtonPressed(), identity());
      this.registerBikeDataPoint(diagnosis, dps.getDeliveredWhOverLifetime(), mb.getDeliveredWhOverLifetime(), ConversionsKt.uintToLong());
      this.registerBikeDataPoint(diagnosis, dps.getDurationInThermalProtection(), mb.getDurationInThermalProtection(), ConversionsKt.uintToLong());
      this.registerBikeDataPoint(
         diagnosis,
         dps.getMaximumChargingCurrent(),
         mb.getMaximumChargingCurrent(),
         it -> com.bosch.ebike.messagebus.MessageBus.Battery.normalizeMaximumChargingCurrent(it.getValue())
      );
      this.registerBikeDataPoint(
         diagnosis,
         dps.getNumberOfFullChargeCycles(),
         mb.getNumberOfFullChargeCycles(),
         it -> com.bosch.ebike.messagebus.MessageBus.Battery.normalizeNumberOfFullChargeCycles(it.getValue())
      );
      this.registerBikeDataPoint(
         diagnosis,
         dps.getMaximumPackTemperature(),
         mb.getMaximumPackTemperature(),
         it -> com.bosch.ebike.messagebus.MessageBus.Battery.normalizeMaximumPackTemperature(it.getValue())
      );
      this.registerBikeDataPoint(
         diagnosis,
         dps.getMinimumPackTemperature(),
         mb.getMinimumPackTemperature(),
         it -> com.bosch.ebike.messagebus.MessageBus.Battery.normalizeMinimumPackTemperature(it.getValue())
      );
      this.registerBikeDataPoint(diagnosis, dps.getFeaturePropertiesRelease1(), mb.getFeaturePropertiesRelease1());
   }

   @NotNull
   @Override
   protected List<DataPoint<?>> getDataPointsForClearOnConnectionLoss() {
      List<DataPoint<?>> superList = super.getDataPointsForClearOnConnectionLoss();
      superList.add(this.getBaseAddressBook().getDataPoints().getComponentLocked());
      return superList;
   }

   @Override
   public boolean componentIsMissing() {
      EConnectedState connectedState = this.readOwn(this.getBaseAddressBook().getDataPoints().getConnectedState());
      return !EConnectedState.isConnected(connectedState);
   }
}
