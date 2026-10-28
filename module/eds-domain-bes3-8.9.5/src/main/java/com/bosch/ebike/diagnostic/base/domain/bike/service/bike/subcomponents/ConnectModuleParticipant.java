package com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents;

import com.bosch.ebike.bes3.messagebus.BatteryStatusEnumMessage;
import com.bosch.ebike.bes3.messagebus.BcmAlarmFeatureSettings;
import com.bosch.ebike.bes3.messagebus.TransportationModeConfiguration;
import com.bosch.ebike.bes3.messagebus.UdsIdentificationData;
import com.bosch.ebike.diagnostic.base.domain.bike.util.mapping.ConnectModuleProductCodeTypeVariantMapper;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeDataPoint;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule.ConnectModuleSystemDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.AlarmFeatureSetting;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.AlarmFeatureSettings;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.InternalBatteryStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.ConnectModuleMessageBusWrapper;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.MessageBusConversionsKt;
import com.bosch.ebike.diagnostic.common.common.ConversionsKt;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BcmAdapter;
import com.google.inject.Inject;
import java.util.List;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConnectModuleParticipant extends ComponentParticipant<ConnectModule> {
   protected static final Logger LOGGER = LoggerFactory.getLogger(ConnectModuleParticipant.class);
   @Inject
   ConnectModuleMessageBusWrapper messageBusWrapper;
   @Inject
   Bes3BcmAdapter bcmAdapter;

   @Inject
   public ConnectModuleParticipant(ComponentAddresses componentAddresses) {
      super(ConnectModule.INSTANCE, List.of(), ConnectModuleProductCodeTypeVariantMapper.INSTANCE, componentAddresses);
   }

   @NotNull
   protected ConnectModuleMessageBusWrapper getMessageBusWrapper() {
      return this.messageBusWrapper;
   }

   @Override
   protected void doInit() {
      super.doInit();
      ConnectModuleSystemDataPoints dps = this.getBaseAddressBook().getDataPoints();
      ConnectModuleMessageBusWrapper mb = this.getMessageBusWrapper();
      this.registerBikeDataPoint(true, true, dps.getBatteryVoltage(), mb.getBatteryVoltage(), ConversionsKt.ushortToInt());
      this.registerBikeDataPoint(true, true, dps.getTransportationModeConfiguration(), mb.getTransportationModeConfiguration());
      this.registerBikeDataPoint(true, true, dps.getShippingMode(), mb.getShippingMode());
      this.registerBikeDataPoint(true, true, dps.getBatteryStatus(), mb.getBatteryStatus(), this::convertBatteryStatus);
      this.registerBikeDataPoint(true, true, dps.getLatestGnssTimestamp(), mb.getLatestGnssTimestamp(), MessageBusConversionsKt::timeStampNullableToLong);
      this.registerBikeDataPoint(
         true, true, dps.getAlarmFeatureEnabledConfiguration(), mb.getAlarmFeatureEnabledConfiguration(), MessageBusConversionsKt::alarmFeatureEnabledToBoolean
      );
      this.registerBikeDataPoint(true, true, dps.getAlarmFeatureSettings(), mb.getAlarmFeatureSettings(), this::convertBcmAlarmFeatureSettings);
      this.registerBikeDataPoint(true, true, dps.getModemFirmwareVersion(), mb.getModemFirmwareVersion(), MessageBusConversionsKt::modemFirmwareVersionToString);
   }

   @Override
   protected Flow<EConnectedState> getDelegateConnectedDataPoint() {
      return this.bcmAdapter.getConnectedState();
   }

   @Override
   protected BikeDataPoint<UdsIdentificationData> getBootloaderStateDataPoint() {
      return RemoteControl.INSTANCE.getDataPoints().getConnectModuleUdsIdentificationData();
   }

   @Override
   protected void subscribeComponentRuntimeState() {
      super.subscribeComponentRuntimeState();
      this.subscribeToDataPoint(this.getBaseAddressBook().getDataPoints().getTransportationModeConfiguration(), (java.util.function.Consumer) discard -> this.updateComponentRuntimeState());
   }

   @Override
   public boolean componentIsMissing() {
      EConnectedState connectedState = this.readOwn(this.getBaseAddressBook().getDataPoints().getConnectedState());
      boolean shouldBeConnected = Boolean.TRUE.equals(this.bus.read(RemoteControl.INSTANCE.getDataPoints().getConnectModuleAvailableAtSomePoint()));
      return shouldBeConnected && !EConnectedState.isConnected(connectedState);
   }

   @Override
   protected boolean componentIsInactive() {
      Boolean shippingMode = this.readOwn(this.getBaseAddressBook().getDataPoints().getShippingMode());
      if (shippingMode == null) {
         LOGGER.warn("Could not request shipping mode info from BCM");
      }

      return Boolean.TRUE.equals(shippingMode);
   }

   @Override
   protected boolean componentIsInFlightMode() {
      TransportationModeConfiguration transportMode = this.readOwn(this.getBaseAddressBook().getDataPoints().getTransportationModeConfiguration());
      if (transportMode == null) {
         LOGGER.warn("Could not request transport mode info from BCM");
         return false;
      } else {
         return transportMode.getTransportationMode();
      }
   }

   private InternalBatteryStatus convertBatteryStatus(BatteryStatusEnumMessage batteryStatusEnumMessage) {
      return InternalBatteryStatus.fromId(batteryStatusEnumMessage.getValue().getNumber());
   }

   private AlarmFeatureSettings convertBcmAlarmFeatureSettings(BcmAlarmFeatureSettings bcmAlarmFeatureSettings) {
      return new AlarmFeatureSettings(
         AlarmFeatureSetting.fromId(bcmAlarmFeatureSettings.getLocalAlarmOnMovementValue()),
         AlarmFeatureSetting.fromId(bcmAlarmFeatureSettings.getLocalAlarmOnSignificantMovementValue())
      );
   }
}
