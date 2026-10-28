package com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl;

import com.bosch.ebike.diagnostic.common.common.inject.OverridableModule;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.api.McspService;
import com.google.inject.assistedinject.FactoryModuleBuilder;

public class McspUsbModule extends OverridableModule {
   public McspUsbModule() {
      super(UsbCommunicator.class);
   }

   @Override
   protected void configure() {
      super.configure();
      this.install(new FactoryModuleBuilder().implement(UsbCommunicator.class, UsbCommunicatorImpl.class).build(UsbCommunicator.Factory.class));
      this.bind(McspService.class).to(McspServiceImpl.class);
   }
}
