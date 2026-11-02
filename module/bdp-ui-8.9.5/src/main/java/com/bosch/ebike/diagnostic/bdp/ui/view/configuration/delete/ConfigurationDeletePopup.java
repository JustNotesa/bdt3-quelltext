package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.delete;

import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.List;
import java.util.function.Consumer;

public class ConfigurationDeletePopup extends BdJavaViewPopup<ConfigurationDeletePopupView, ConfigurationDeletePopupViewModel, List<ProductionConfiguration>> {
   private static final PopupPriority popupPriority = PopupPriority.DELETE_CONFIGURATION;

   @Inject
   public ConfigurationDeletePopup(@Assisted List<ProductionConfiguration> configs, @Assisted Consumer<List<ProductionConfiguration>> consumer) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority());
      this.getViewModel().configurationsToBeListed().setAll(configs);
      this.getViewModel().setOnCancelBtnClicked(() -> this.close(List.of()));
      this.getViewModel().setOnDeleteBtnClicked(() -> this.close(configs));
   }

   public interface Provider {
      ConfigurationDeletePopup get(List<ProductionConfiguration> configs, Consumer<List<ProductionConfiguration>> consumer);
   }
}
