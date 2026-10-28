package com.bosch.ebike.diagnostic.bdp.ui.control.componenttile2;

import com.bosch.ebike.diagnostic.common.common.inject.FactoryModule;

public class ComponentTile2Module extends FactoryModule {
   @Override
   protected void configure() {
      super.configure();
      this.installFactory(ComponentTile2ViewModel.class, ComponentTile2ViewModel.Provider.class);
   }
}
