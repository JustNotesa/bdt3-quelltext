package com.bosch.ebike.diagnostic.bdp.ui.service.productname;

import com.bosch.ebike.diagnostic.common.common.inject.FactoryModule;

public class ProductNameServiceModule extends FactoryModule {
   @Override
   protected void configure() {
      super.configure();
      this.installFactory(BleProductNameService.class, BleProductNameService.Provider.class);
      this.installFactory(BoschBleProductNameService.class, BoschBleProductNameService.Provider.class);
      this.installFactory(ComponentProductNameService.class, ComponentProductNameService.Provider.class);
      this.installFactory(DriveUnitProductNameService.class, DriveUnitProductNameService.Provider.class);
      this.installFactory(NoDiagnosableProductNameService.class, NoDiagnosableProductNameService.Provider.class);
      this.installFactory(DiagnosticOverviewComponentProductNameService.class, DiagnosticOverviewComponentProductNameService.Provider.class);
   }
}
