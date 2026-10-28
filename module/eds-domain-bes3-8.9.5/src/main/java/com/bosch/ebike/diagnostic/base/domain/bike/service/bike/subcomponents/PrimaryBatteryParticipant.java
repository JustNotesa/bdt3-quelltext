package com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents;

import com.bosch.ebike.bes3.messagebus.ServiceChargeStateEnumMessage;
import com.bosch.ebike.bes3.messagebus.Uint16NormFactor10Message;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.PrimaryBattery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.PrimaryBattery.PrimaryBatteryDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.Battery0MessageBusWrapper;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3Bbp1Adapter;
import com.google.inject.Inject;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

public class PrimaryBatteryParticipant extends BatteryParticipant<PrimaryBattery> {
   private final Battery0MessageBusWrapper messageBusWrapper;

   @Inject
   private PrimaryBatteryParticipant(Battery0MessageBusWrapper messageBusWrapper, Bes3Bbp1Adapter bbp1Adapter, ComponentAddresses componentAddresses) {
      super(PrimaryBattery.INSTANCE, bbp1Adapter, componentAddresses);
      this.messageBusWrapper = messageBusWrapper;
   }

   @Override
   protected void doInit() {
      super.doInit();
      PrimaryBatteryDataPoints dps = this.getBaseAddressBook().getDataPoints();
      Battery0MessageBusWrapper mb = this.getMessageBusWrapper();
      Set<MainUseCase> diagnosis = Set.of(MainUseCase.DIAGNOSIS);
      Set<MainUseCase> diagnosisAndProduction = Set.of(MainUseCase.DIAGNOSIS, MainUseCase.PRODUCTION);
      this.registerBikeDataPoint(true, dps.getChargerConnected(), mb.getChargerConnected());
      this.registerBikeDataPoint(diagnosisAndProduction, dps.getChargingActive(), mb.getChargingActive());
      this.registerBikeDataPoint(diagnosis, dps.getRemainingEnergyForRider(), mb.getRemainingEnergyForRider(), Uint16NormFactor10Message::getValue);
      this.registerBikeDataPoint(true, true, dps.getServiceChargeState(), mb.getServiceChargeState(), ServiceChargeStateEnumMessage::getValue);
   }

   @NotNull
   protected Battery0MessageBusWrapper getMessageBusWrapper() {
      return this.messageBusWrapper;
   }
}
