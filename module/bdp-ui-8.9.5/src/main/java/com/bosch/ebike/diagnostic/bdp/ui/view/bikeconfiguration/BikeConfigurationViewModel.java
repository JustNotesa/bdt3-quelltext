package com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BikeConfigurationData;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.DataComparer;
import com.bosch.ebike.diagnostic.bdp.ui.view.actionarea.CommonActions;
import com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration.workshopconfiguration.WorkshopConfigurationViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.BikeConfigurationComparer;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.BikeConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.helper.TestableConfigurationDetailsHelper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.oemconfiguration.OemConfigurationViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.ObservableList;

public class BikeConfigurationViewModel extends BdModuleViewModel {
   public static final String RELOAD_MODEL_DISCARD = "reloadModelDiscard";
   public static final String UI_SWITCH_DISCARD = "uiSwitchDiscard";
   private final BooleanProperty configCanBeTransferred = new SimpleBooleanProperty();
   private WorkshopConfigurationViewModel workshopConfigurationViewModel = null;
   private OemConfigurationViewModel manufacturerConfigurationModel = null;
   private final BooleanProperty bikeConnected = new SimpleBooleanProperty();
   private final BooleanProperty brcConnected = new SimpleBooleanProperty();
   private final BooleanProperty bduConnected = new SimpleBooleanProperty();
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private BikeConfigurationComparer dataComparer;
   @Inject
   private TaskFactory taskFactory;
   @Inject
   private TestableConfigurationDetailsHelper configurationDetailsHelper;
   @Inject
   private BdPropertiesFactory propertiesFactory;
   @Inject
   private CommonActions commonActions;
   private final BdButtonProperty transferToBikeButtonProperty = new BdButtonProperty();
   private BikeConfigurationViewModel.ConfigurationTexts configurationTexts;

   @Override
   public void afterShow() {
      this.workshopConfigurationViewModel.afterShow();
   }

   public void setWorkshopConfigurationViewModel(WorkshopConfigurationViewModel workshopConfigurationViewModel) {
      this.workshopConfigurationViewModel = workshopConfigurationViewModel;
      this.configCanBeTransferred.bind(workshopConfigurationViewModel.configIsValidProperty().and(this.brcConnected).and(this.bduConnected));
   }

   public void setManufacturerConfigurationModel(OemConfigurationViewModel manufacturerConfigurationModel) {
      this.manufacturerConfigurationModel = manufacturerConfigurationModel;
   }

   @Inject
   public BikeConfigurationViewModel(Bus bus, UIExecutor uiExecutor) {
      super(bus, uiExecutor, ModuleId.BIKE_CONFIGURATION);
   }

   @Override
   public void init() {
      super.init();
      this.configurationTexts = this.propertiesFactory.createTextProperties(BikeConfigurationViewModel.ConfigurationTexts.class);
      this.enableModuleSwitchProperty().set(true);
      this.statusAreaManagedProperty().set(true);
      this.statusAreaVisibleProperty().set(true);
      this.getActionBarControl().setManagedAndVisible(true);
      this.getActionBarControl().setServiceIntervalManagedAndVisible(true);
   }

   @Override
   public void unload() {
      super.unload();
      this.manufacturerConfigurationModel.unload();
      this.workshopConfigurationViewModel.unload();
   }

   @Override
   public void load() {
      super.load();
      this.getParticipant()
         .subscribeToDataPointAndReadFromUi(
            Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut(), isBikeConnected -> this.bikeConnected.set(Boolean.TRUE.equals(isBikeConnected))
         );
      this.workshopConfigurationViewModel.load();
      this.manufacturerConfigurationModel.load();
      this.taskFactory.<BikeConfigurationData>createFromSupplier(() -> {
         this.getBus().rpcSync(Bike.INSTANCE.getMethods().getSetMainUseCaseAndWait(), MainUseCase.DIAGNOSIS);
         return this.configurationDetailsHelper.getBikeConfiguration(this.getBus());
      }).onDoneUI((ibd, e) -> this.setDataToUi(ibd)).execute();
      this.getParticipant()
         .subscribeToDataPointAndReadFromUi(
            RemoteControl.INSTANCE.getDataPoints().getConnectedState(), value -> this.brcConnected.set(value == EConnectedState.APPLICATION)
         );
      this.getParticipant()
         .subscribeToDataPointAndReadFromUi(
            DriveUnit.INSTANCE.getDataPoints().getConnectedState(), value -> this.bduConnected.set(value == EConnectedState.APPLICATION)
         );
      this.initTransferConfigToBikeButton();
   }

   private void initTransferConfigToBikeButton() {
      ListenerHandle.<Boolean>createReadableFor(this.configCanBeTransferred, newValue -> {
         if (Boolean.TRUE.equals(newValue)) {
            this.transferToBikeButtonProperty.deactivationTextProperty().unbind();
            this.transferToBikeButtonProperty.deactivationTextProperty().set(null);
         } else {
            this.transferToBikeButtonProperty.deactivationTextProperty().bind(this.configurationTexts.hintIncompatibleConfiguration());
         }
      }).readAndSubscribe();
   }

   @Override
   public boolean isViewSwitchAllowed(Runnable handler) {
      if (this.workshopConfigurationViewModel != null
         && this.workshopConfigurationViewModel.isDifferent()
         && EConnectedState.APPLICATION == this.getBus().read(RemoteControl.INSTANCE.getDataPoints().getConnectedState())) {
         this.publishDiscardPopupEvent("uiSwitchDiscard", handler);
         return false;
      } else {
         return true;
      }
   }

   private void publishDiscardPopupEvent(String messageName, Runnable handler) {
      this.publish(messageName, handler);
   }

   private void publishDiscardPopupEvent(String messageName) {
      this.publish(messageName);
   }

   public void reloadData() {
      this.getUIExecutor().execute(() -> this.setDataToUi(this.configurationDetailsHelper.getBikeConfiguration(this.getBus())));
   }

   public void transferToBikeCallback() {
      if (this.bikeConnected.get()) {
         BikeConfigurationDetails oldConfig = new BikeConfigurationDetails(this.configurationDetailsHelper.getBikeConfiguration(this.getBus()));
         BikeConfigurationDetails config = new BikeConfigurationDetails(this.workshopConfigurationViewModel.extractModel());
         ObservableList<DataComparer.BdDetailChanged<?>> changes = this.dataComparer.compare(oldConfig, config);
         BdPopupControl<Boolean> bikeTransferPopup = this.popupProvider.getBikeConfigurationTransfer(this::discardAndReloadFromBike, config, changes);
         bikeTransferPopup.show();
      }
   }

   private void discardAndReloadFromBike(Boolean discardAndReloadFromBike) {
      if (Boolean.TRUE.equals(discardAndReloadFromBike)) {
         this.taskFactory
            .<BikeConfigurationData>createFromSupplier(() -> this.configurationDetailsHelper.getBikeConfiguration(this.getBus()))
            .onDoneUI((ibd, e) -> this.setDataToUi(ibd))
            .execute();
      }
   }

   private void publishDiscardPopupEventIfDifference(String messageName) {
      if (this.workshopConfigurationViewModel.isDifferent()) {
         this.publishDiscardPopupEvent(messageName);
      }
   }

   public void reloadFromBikeButtonAction() {
      if (this.workshopConfigurationViewModel.isDifferent()) {
         this.publishDiscardPopupEventIfDifference("reloadModelDiscard");
      } else {
         this.reloadData();
      }
   }

   private void setDataToUi(BikeConfigurationData ibdConfigurationDetails) {
      BikeConfigurationDetails details = new BikeConfigurationDetails(ibdConfigurationDetails);
      this.manufacturerConfigurationModel.setModel(details);
      this.workshopConfigurationViewModel.setModel(ibdConfigurationDetails);
   }

   public boolean getConfigCanBeTransferred() {
      return this.configCanBeTransferred.get();
   }

   public BooleanProperty configCanBeTransferredProperty() {
      return this.configCanBeTransferred;
   }

   public Boolean getBikeConnected() {
      return this.bikeConnected.get();
   }

   public BdButtonProperty getTransferToBikeButtonProperty() {
      return this.transferToBikeButtonProperty;
   }

   public BooleanProperty bikeConnectedProperty() {
      return this.bikeConnected;
   }

   @Bundle(tag = "diagnostic", prefix = "ConfigurationBrowserView")
   public interface ConfigurationTexts extends TextProperties {
      StringBinding hintIncompatibleConfiguration();
   }
}
