package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.popup;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationBrowserMode;
import java.util.Map;

public sealed interface ConfigurationBrowserPopupConfiguration
   permits ConfigurationBrowserPopupConfiguration.Production,
   ConfigurationBrowserPopupConfiguration.RemoteConfigChange {
   ConfigurationBrowserMode getBrowserMode();

   record Production(String initialLineFilter) implements ConfigurationBrowserPopupConfiguration {
      @Override
      public ConfigurationBrowserMode getBrowserMode() {
         return ConfigurationBrowserMode.PRODUCTION;
      }
   }

   record RemoteConfigChange(Map<Component, IdentificationData> bikeData, ConfigurationData bikeConfiguration)
      implements ConfigurationBrowserPopupConfiguration {
      @Override
      public ConfigurationBrowserMode getBrowserMode() {
         return ConfigurationBrowserMode.REMOTE_CONFIG_CHANGE;
      }
   }
}
