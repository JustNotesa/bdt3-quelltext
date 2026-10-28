package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.popup;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationBrowserMode;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationBrowserViewModel;
import java.util.Map;

public class ConfigurationBrowserPopupViewModel implements BdViewModel {
   ConfigurationBrowserViewModel actualViewModel;

   @Override
   public void load() {
      BdViewModel.super.load();
      this.actualViewModel.load();
   }

   @Override
   public void unload() {
      this.actualViewModel.unload();
      BdViewModel.super.unload();
   }

   public ConfigurationBrowserViewModel getActualViewModel() {
      return this.actualViewModel;
   }

   public void setActualViewModel(ConfigurationBrowserViewModel actualViewModel) {
      this.actualViewModel = actualViewModel;
   }

   public void setBrowserMode(ConfigurationBrowserMode mode) {
      this.actualViewModel.setBrowserMode(mode);
   }

   public void setOfflineBike(Map<Component, IdentificationData> bikeData, ConfigurationData bikeConfiguration) {
      this.actualViewModel.setOfflineBike(bikeData, bikeConfiguration);
   }
}
