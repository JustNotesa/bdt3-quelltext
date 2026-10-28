package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.popup;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.beans.binding.ObjectExpression;
import javafx.beans.property.StringProperty;

public class ConfigurationBrowserPopup extends BdViewPopup<ConfigurationBrowserPopupView, ConfigurationBrowserPopupViewModel, ProductionConfiguration> {
   private static final PopupPriority popupPriority = PopupPriority.CONFIGURATION_BROWSER;

   @Inject
   public ConfigurationBrowserPopup(
      BdFluentViewLoader viewLoader, @Assisted Consumer<ProductionConfiguration> listener, @Assisted ConfigurationBrowserPopupConfiguration configuration
   ) {
      super(listener, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.getPopup().getFullScreenProperty().set(true);
      this.getView().setOnDone(this::close);
      switch (configuration) {
         case ConfigurationBrowserPopupConfiguration.Production p:
            this.nameFilterProperty().set(p.initialLineFilter());
            break;
         case ConfigurationBrowserPopupConfiguration.RemoteConfigChange c:
            this.getViewModel().setOfflineBike(c.bikeData(), c.bikeConfiguration());
            break;
         default:
            throw new IncompatibleClassChangeError();
      }

      this.getViewModel().setBrowserMode(configuration.getBrowserMode());
   }

   public ObjectExpression<ProductionConfiguration> selectedConfigurationExpression() {
      return this.getViewModel().getActualViewModel().selectedConfigurationExpression();
   }

   public StringProperty nameFilterProperty() {
      return this.getViewModel().getActualViewModel().nameFilterProperty().textProperty();
   }

   public interface Provider {
      ConfigurationBrowserPopup get(Consumer<ProductionConfiguration> var1, ConfigurationBrowserPopupConfiguration var2);
   }
}
