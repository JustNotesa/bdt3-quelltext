package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionViewModel;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.Set;
import java.util.function.Consumer;

public class ProductionPopup extends BdViewPopup<ProductionPopupWrapperView, ProductionPopupWrapperViewModel, BikeProductionData> {
   private final ConfigurationBrowserModel configurationBrowserModel;
   private static final PopupPriority popupPriority = PopupPriority.PRODUCTION;

   @Inject
   public ProductionPopup(
      @Assisted Consumer<BikeProductionData> listener,
      @Assisted ConfigurationBrowserModel configurationBrowserModel,
      @Assisted ConfigurationDetails configurationDetails,
      @Assisted boolean editWithoutContainer,
      BdFluentViewLoader loader
   ) {
      super(listener, popupPriority.getContext(), popupPriority.getPriority(), loader);
      this.configurationBrowserModel = configurationBrowserModel;
      this.getViewModel().forceFlashModeProperty().bind(configurationBrowserModel.forceFlashModeProperty());
      boolean ignoreBduConfig = configurationBrowserModel.shouldIgnoreBduConfig();
      if (configurationDetails.getDbId() == null) {
         configurationDetails.setDbId(-1L);
      }

      this.getViewModel().setConfigureWithoutContainer(editWithoutContainer);
      this.getViewModel().setConfiguration(configurationDetails);
      this.getViewModel().setConfigurationBlacklistedComponents(ignoreBduConfig ? Set.of(DriveUnit.INSTANCE) : Set.of());
      ProductionViewModel productionViewModel = this.getViewModel().getBaseViewModel();
      productionViewModel.bikeIdInputTextProperty().set(Strings.nullToEmpty(configurationBrowserModel.getOemBikeIdFromBdu()));
      productionViewModel.notesInputTextProperty().set(Strings.nullToEmpty(configurationBrowserModel.getNoteFromBdu()));
      productionViewModel.batteryLockInputTextProperty().set(Strings.nullToEmpty(configurationBrowserModel.getBatteryLockKeyFromBdu()));
   }

   @Override
   protected void bindActions() {
      this.getViewModel().setInnerStartTransferHandler(this.getPopup());
      this.getView().getCloseIcon().setOnMouseClicked(e -> {
         this.getViewModel().unload();
         this.getPopup().popupDone(null);
      });
      Consumer<BikeProductionData> outerOnDone = this.getPopup().getOnDone();
      this.getPopup().setOnDone(outerOnDone::accept);
   }

   @Override
   public void show() {
      super.show();
      this.getViewModel().getBaseViewModel().setIgnoreBduConfiguration(this.configurationBrowserModel.shouldIgnoreBduConfig());
   }

   public interface Provider {
      ProductionPopup get(Consumer<BikeProductionData> listener, ConfigurationBrowserModel configurationBrowserModel, ConfigurationDetails configurationDetails, boolean editWithoutContainer);
   }
}
