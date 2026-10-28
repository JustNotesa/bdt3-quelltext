package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.dropdowntextfield.dropdown;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration;
import com.bosch.ebike.diagnostic.common.bus.Bus;

public class ConfigurationItemFactory {
   public ConfigurationItem make(Bus bus, Configuration configuration) {
      return ConfigurationItem.make(bus, configuration);
   }
}
