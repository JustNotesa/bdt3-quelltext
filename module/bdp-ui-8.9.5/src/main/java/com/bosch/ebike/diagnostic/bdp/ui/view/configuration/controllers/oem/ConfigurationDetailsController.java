package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem;

import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.BaseController;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public abstract class ConfigurationDetailsController extends BaseController<ConfigurationDetails, ConfigurationDetailsWrapper> {
   protected final BooleanProperty remoteConfigChangeVariant = new SimpleBooleanProperty(false);

   public boolean getRemoteConfigChangeVariant() {
      return this.remoteConfigChangeVariant.get();
   }

   public BooleanProperty remoteConfigChangeVariantProperty() {
      return this.remoteConfigChangeVariant;
   }

   public void setRemoteConfigChangeVariant(boolean remoteConfigChangeVariant) {
      this.remoteConfigChangeVariant.set(remoteConfigChangeVariant);
   }

   @Override
   protected void initBindings() {
      super.initBindings();
      this.getChildren().forEach(it -> {
         if (it instanceof ConfigurationDetailsController c) {
            c.remoteConfigChangeVariantProperty().bind(this.remoteConfigChangeVariant);
         }
      });
   }
}
