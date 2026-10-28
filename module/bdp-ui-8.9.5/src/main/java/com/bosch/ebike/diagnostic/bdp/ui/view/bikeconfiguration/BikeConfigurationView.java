package com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlCollapse;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleView;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.actionarea.CommonActions;
import com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration.workshopconfiguration.WorkshopConfigurationView;
import com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration.workshopconfiguration.WorkshopConfigurationViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.oemconfiguration.OemConfigurationView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.oemconfiguration.OemConfigurationViewModel;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.ArrayList;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class BikeConfigurationView extends BdModuleView<BikeConfigurationViewModel> {
   public static final String BIKE_CONFIGURATION_VIEW = "bikeConfigurationView";
   public static final String BIKE_CONFIGURATION_SECTIONS = "bikeConfigurationSections";
   public static final String BTN_TRANSFER_TO_BIKE_CONFIG_ACTION = "btnTransferToBikeConfigAction";
   public static final String BTN_RELOAD_FROM_BIKE_CONFIG_ACTION = "btnReloadFromBikeConfigAction";
   @FXML
   private VBox bikeConfigurationSections;
   @Inject
   private CommonActions commonActions;
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private UIExecutor uiExecutor;
   @Inject
   private BdFluentViewLoader viewLoader;
   private final List<ControlCollapse> actions = new ArrayList<>();

   @Override
   protected void doInitialize() {
      this.getViewModel().enableModuleSwitchProperty().set(true);
      this.getViewModel().statusAreaManagedProperty().set(true);
      this.getViewModel().statusAreaVisibleProperty().set(true);
      this.subscribeDiscardEvent();
      this.initActionBar();
      this.setActionBar();
      ViewTuple<WorkshopConfigurationView, WorkshopConfigurationViewModel> garageConfig = this.viewLoader.load(WorkshopConfigurationView.class);
      ViewTuple<OemConfigurationView, OemConfigurationViewModel> ibdConfig = this.viewLoader.load(OemConfigurationView.class);
      this.bikeConfigurationSections.getChildren().add(garageConfig.getView());
      this.bikeConfigurationSections.getChildren().add(ibdConfig.getView());
      this.viewModel.setWorkshopConfigurationViewModel(garageConfig.getViewModel());
      this.viewModel.setManufacturerConfigurationModel(ibdConfig.getViewModel());
   }

   private void initActionBar() {
      BdButton transferToBikeAction = new BdButton();
      transferToBikeAction.setId("btnTransferToBikeConfigAction");
      transferToBikeAction.labelTextProperty().bind(this.commonActions.getProps().descriptionTransferToBike());
      transferToBikeAction.setIcon(BdIcon.BICYCLE_E_ARROWS_TOWARDS);
      transferToBikeAction.setType(ButtonType.TERTIARY);
      transferToBikeAction.setOnAction(event -> this.viewModel.transferToBikeCallback());
      this.viewModel.getTransferToBikeButtonProperty().assign(transferToBikeAction);
      BdButton reloadFromBike = new BdButton();
      reloadFromBike.setId("btnReloadFromBikeConfigAction");
      reloadFromBike.labelTextProperty().bind(this.commonActions.getProps().reload());
      reloadFromBike.setIcon(BdIcon.BICYCLE_E_ARROWS_AWAY);
      reloadFromBike.setType(ButtonType.TERTIARY);
      reloadFromBike.setOnAction(event -> this.viewModel.reloadFromBikeButtonAction());
      reloadFromBike.disableProperty().bind(this.viewModel.bikeConnectedProperty().not());
      this.actions.addAll(List.of(reloadFromBike, transferToBikeAction));
   }

   private void subscribeDiscardEvent() {
      this.viewModel.subscribe("uiSwitchDiscard", (key, payload) -> this.createDiscardPopupAndShow(() -> ((Runnable)payload[0]).run()));
      this.viewModel.subscribe("reloadModelDiscard", (key, payload) -> this.createDiscardPopupAndShow(this::loadModelFromBike));
   }

   private void loadModelFromBike() {
      this.viewModel.reloadData();
   }

   private void createDiscardPopupAndShow(Runnable discardAction) {
      this.popupProvider.getBikeConfigurationDiscardPopup(discardAction).show();
   }

   private void setActionBar() {
      this.viewModel.getActionBarControl().clearCollapsibleChildren();
      this.viewModel.getActionBarControl().setServiceIntervalManagedAndVisible(true);
      this.viewModel.getActionBarControl().addAllCollapsibleChildren(this.actions);
   }
}
