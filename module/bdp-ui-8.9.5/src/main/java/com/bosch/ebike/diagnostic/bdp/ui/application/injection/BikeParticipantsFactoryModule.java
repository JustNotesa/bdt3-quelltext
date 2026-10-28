package com.bosch.ebike.diagnostic.bdp.ui.application.injection;

import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.AdditionalBatteryParticipant;
import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.AdditionalBatteryParticipant.Provider;
import com.bosch.ebike.diagnostic.common.common.inject.FactoryModule;

public class BikeParticipantsFactoryModule extends FactoryModule {
   @Override
   protected void configure() {
      super.configure();
      this.installFactory(AdditionalBatteryParticipant.class, Provider.class);
   }
}
