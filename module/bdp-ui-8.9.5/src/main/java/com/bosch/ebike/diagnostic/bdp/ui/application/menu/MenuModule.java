package com.bosch.ebike.diagnostic.bdp.ui.application.menu;

import com.google.inject.AbstractModule;

public class MenuModule extends AbstractModule {
   @Override
   protected void configure() {
      this.bind(Menu.class).to(ApplicationMenuViewModel.class);
   }
}
