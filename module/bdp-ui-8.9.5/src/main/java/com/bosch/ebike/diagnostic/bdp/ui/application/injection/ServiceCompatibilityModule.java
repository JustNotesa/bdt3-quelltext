package com.bosch.ebike.diagnostic.bdp.ui.application.injection;

import com.bosch.ebike.diagnostic.feature.releaseset.ISoftwareUpdateResultService;
import com.bosch.ebike.diagnostic.feature.serviceinspection.ServiceInspectionService;
import com.bosch.ebike.diagnostic.feature.softwareupdate.SoftwareUpdateResultService;
import com.bosch.ebike.diagnostic.service.spec.IServiceInspectionService;
import com.google.inject.AbstractModule;

public class ServiceCompatibilityModule extends AbstractModule {
   @Override
   protected void configure() {
      super.configure();
      this.bind(IServiceInspectionService.class).to(ServiceInspectionService.class);
      this.bind(ISoftwareUpdateResultService.class).to(SoftwareUpdateResultService.class);
   }
}
