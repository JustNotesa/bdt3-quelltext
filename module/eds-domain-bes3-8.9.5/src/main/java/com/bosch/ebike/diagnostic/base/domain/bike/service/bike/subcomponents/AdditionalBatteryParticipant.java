package com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.BatteryMessageBusWrapper;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BbpAdapter;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import org.jetbrains.annotations.NotNull;

public class AdditionalBatteryParticipant extends BatteryParticipant<Battery> {
   private final BatteryMessageBusWrapper messageBusWrapper;

   @Inject
   private AdditionalBatteryParticipant(
      @Assisted Battery base, @Assisted BatteryMessageBusWrapper messageBusWrapper, @Assisted Bes3BbpAdapter bbpAdapter, ComponentAddresses componentAddresses
   ) {
      super(base, bbpAdapter, componentAddresses);
      this.messageBusWrapper = messageBusWrapper;
   }

   @NotNull
   @Override
   public BatteryMessageBusWrapper getMessageBusWrapper() {
      return this.messageBusWrapper;
   }

   public interface Provider {
      AdditionalBatteryParticipant get(Battery base, BatteryMessageBusWrapper messageBusWrapper, Bes3BbpAdapter bbpAdapter);
   }
}
