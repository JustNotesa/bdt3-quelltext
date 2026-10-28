package com.bosch.ebike.diagnostic.base.ui.control.datepicker;

import com.bosch.ebike.diagnostic.base.ui.control.datepicker.internal.BdDatePickerTexts;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.assistedinject.FactoryModuleBuilder;
import javax.inject.Singleton;

public class ControlModule extends AbstractModule {
   @Override
   protected void configure() {
      this.install(new FactoryModuleBuilder().build(ControlFactory.class));
   }

   @Provides
   @Singleton
   public BdDatePickerTexts bdDatePickerTexts(BdPropertiesFactory propertiesFactory) {
      return propertiesFactory.createTextProperties(BdDatePickerTexts.class);
   }
}
