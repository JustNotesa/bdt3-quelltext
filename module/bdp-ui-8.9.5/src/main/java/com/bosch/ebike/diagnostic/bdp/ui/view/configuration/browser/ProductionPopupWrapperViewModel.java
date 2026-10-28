package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ForceFlashController.ForceFlashMode;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdPopup;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration.popups.biketransfer.BikeTransferTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionViewModel;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.google.inject.Inject;
import java.util.Objects;
import java.util.Set;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import org.jetbrains.annotations.NotNull;

public class ProductionPopupWrapperViewModel implements BdViewModel {
   @Inject
   protected BdPropertiesFactory bdPropertiesFactory;
   private final ObjectProperty<ConfigurationDetails> configToTransfer = new SimpleObjectProperty<>();
   protected ProductionViewModel baseViewModel;
   protected boolean configureWithoutContainer = false;
   private Set<Component> configurationBlacklistedComponents = Set.of();
   protected BikeTransferTexts bikeTransferTexts = null;

   public ProductionViewModel getBaseViewModel() {
      return this.baseViewModel;
   }

   public void setBaseViewModel(ProductionViewModel viewModel) {
      this.baseViewModel = viewModel;
      this.getBaseViewModel().setPopupInConfigurationBrowser(true);
      this.getBaseViewModel().setConfigureWithoutContainer(this.configureWithoutContainer);
   }

   public void setInnerStartTransferHandler(BdPopup<BikeProductionData> popup) {
      this.getBaseViewModel().setStartTransfer(() -> {
         BikeProductionData transferData = this.getConfigurationContainerData();
         this.unload();
         popup.popupDone(transferData);
      });
   }

   @Override
   public void load() {
      this.getBaseViewModel().load();
   }

   @Override
   public void unload() {
      this.getBaseViewModel().unload();
   }

   protected BikeProductionData getConfigurationContainerData() {
      String oemBikeModelId = this.getBaseViewModel().articleNumberInputProperty().get();
      String bikeId = this.getBaseViewModel().bikeIdInputTextProperty().get();
      String note = this.getBaseViewModel().notesInputTextProperty().get();
      String batteryKeyLockNumber = this.getBaseViewModel().batteryLockInputTextProperty().get();
      ConfigurationDetails configData = this.configToTransfer.get();
      BikeProductionData result = new BikeProductionData(
         configData,
         Bike.getNowAsDateDDMMYYYY(),
         oemBikeModelId,
         bikeId,
         note,
         batteryKeyLockNumber,
         configData.isDirty(),
         this.configureWithoutContainer,
         this.getBaseViewModel().getForceFlashMode()
      );
      result.setBlacklistedComponentsConfiguration(this.configurationBlacklistedComponents);
      return result;
   }

   public void setConfiguration(ConfigurationDetails configuration) {
      this.configToTransfer.set(configuration);
      this.getBaseViewModel().getConfigurationStepViewModel().selectedConfigurationProperty().set(Either.left(new ProductionConfiguration(configuration)));
   }

   protected BikeTransferTexts getBikeTransferTexts() {
      if (this.bikeTransferTexts == null) {
         this.bikeTransferTexts = this.bdPropertiesFactory.createTextProperties(BikeTransferTexts.class);
      }

      return this.bikeTransferTexts;
   }

   public StringBinding headingTextProperty() {
      return this.getBikeTransferTexts().transferToBike();
   }

   public ConfigurationDetails getConfigToTransfer() {
      return this.configToTransfer.get();
   }

   public ObjectProperty<ConfigurationDetails> configToTransferProperty() {
      return this.configToTransfer;
   }

   public void setConfigureWithoutContainer(boolean configureWithoutContainer) {
      this.configureWithoutContainer = configureWithoutContainer;
      if (this.getBaseViewModel() != null) {
         this.getBaseViewModel().setConfigureWithoutContainer(configureWithoutContainer);
      }
   }

   public void setConfigurationBlacklistedComponents(Set<Component> configurationBlacklistedComponents) {
      if (Objects.isNull(configurationBlacklistedComponents)) {
         configurationBlacklistedComponents = Set.of();
      }

      this.configurationBlacklistedComponents = configurationBlacklistedComponents;
   }

   public ForceFlashMode getForceFlashMode() {
      return this.getBaseViewModel().getForceFlashMode();
   }

   public ObjectProperty<ForceFlashMode> forceFlashModeProperty() {
      return this.getBaseViewModel().forceFlashModeProperty();
   }

   public void setForceFlashMode(@NotNull ForceFlashMode forceFlashMode) {
      this.getBaseViewModel().setForceFlashMode(forceFlashMode);
   }
}
