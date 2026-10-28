package com.bosch.ebike.diagnostic.bdp.ui.view.checkupdate.control;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.IbdDownloadConfigurationResult;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.OemToIbdPayload;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.DataComparer;
import com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration.popups.biketransfer.BikeConfigurationTransferView;
import com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration.popups.biketransfer.BikeConfigurationTransferViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.checkupdate.request.CheckUpdateRequestView;
import com.bosch.ebike.diagnostic.bdp.ui.view.checkupdate.request.CheckUpdateRequestViewModel;
import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.ViewTuple;
import de.saxsys.mvvmfx.utils.commands.Action;
import de.saxsys.mvvmfx.utils.commands.Command;
import de.saxsys.mvvmfx.utils.commands.DelegateCommand;
import java.util.Optional;
import java.util.function.Consumer;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdUpdateRequestView extends BdView<BdUpdateRequestViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdUpdateRequestView.class);
   public static final String UPDATE_REQUEST_VIEW = "updateRequestView";
   public static final String STACK_PANE_UPDATE_REQUEST = "stackPaneupdateRequest";
   public static final String ICO_CLOSE = "icoClose";
   @FXML
   private StackPane stackPaneupdateRequest;
   @FXML
   private BdIconView icoClose;
   private Parent checkUpdateView;
   private Parent bikeTransferRegion;
   private BikeConfigurationTransferView bikeTransferView;
   private BikeConfigurationTransferViewModel bikeTransferViewModel;
   private Optional<Command> resizeCommand = Optional.empty();
   private Optional<Command> closeCommand = Optional.empty();
   private BdUpdateRequestView.UiStates uiStates = BdUpdateRequestView.UiStates.CHECK_UPDATE_REQUEST_DISPLAYED;
   private ViewTuple<CheckUpdateRequestView, CheckUpdateRequestViewModel> checkUpdateViewTuple;
   private ViewTuple<BikeConfigurationTransferView, BikeConfigurationTransferViewModel> bikeTransferViewTuple;

   @Override
   protected void doInitialize() {
      this.createInstances();
      this.checkUpdateView = this.checkUpdateViewTuple.getView();
      this.bikeTransferRegion = this.bikeTransferViewTuple.getView();
      this.bikeTransferView = this.bikeTransferViewTuple.getCodeBehind();
      this.bikeTransferViewModel = this.bikeTransferViewTuple.getViewModel();
      this.injectActions(this.checkUpdateViewTuple.getViewModel(), this.bikeTransferViewTuple.getViewModel());
      this.stackPaneupdateRequest.getChildren().add(this.checkUpdateView);
      this.icoClose.setOnMouseClicked(event -> this.viewModel.onClosePopupClicked());
   }

   private void createInstances() {
      LOGGER.debug("Create instances for configuration change view");
      this.checkUpdateViewTuple = FluentViewLoader.<CheckUpdateRequestView, CheckUpdateRequestViewModel>fxmlView(CheckUpdateRequestView.class).load();
      this.bikeTransferViewTuple = FluentViewLoader.<BikeConfigurationTransferView, BikeConfigurationTransferViewModel>fxmlView(
            BikeConfigurationTransferView.class
         )
         .load();
   }

   private void injectActions(CheckUpdateRequestViewModel checkUpdateViewModel, BikeConfigurationTransferViewModel bikeTransferViewModel) {
      checkUpdateViewModel.setSwitchToBikeTransferAction(this.createSwitchToBikeTransferAction());
      checkUpdateViewModel.setCloseAction(this.createCloseAction());
      bikeTransferViewModel.onCloseHandlerProperty().set(this.createCloseAction());
      bikeTransferViewModel.onCancelHandlerProperty().set(this.createCloseAction());
   }

   private Consumer<IbdDownloadConfigurationResult> createSwitchToBikeTransferAction() {
      return this::switchToBikeTransferView;
   }

   private void switchToBikeTransferView(IbdDownloadConfigurationResult result) {
      OemToIbdPayload payload = result.getPayload();
      this.uiStates = BdUpdateRequestView.UiStates.BIKE_TRANSFER;
      this.resizeCommand.ifPresent(Command::execute);
      this.icoClose.setVisible(false);
      this.exchangeView(this.bikeTransferRegion);
      this.bikeTransferView
         .setStartCommand(this.viewModel.getStartCommand(this.checkUpdateViewTuple.getViewModel()::createNoValidEBikeInformationPopupIfMissmatch, payload));
      ObservableList<DataComparer.BdDetailChanged<?>> changes = this.viewModel.createConfigurationChangeList(payload);
      this.bikeTransferViewModel.setBdDetailsChangedList(changes);
      this.bikeTransferViewModel.onCloseHandlerProperty().set(this.viewModel::onClosePopupClicked);
      this.bikeTransferViewModel.setInternalReference(result.getInternalReference());
   }

   private void exchangeView(Parent view) {
      this.stackPaneupdateRequest.getChildren().remove(0);
      this.stackPaneupdateRequest.getChildren().add(view);
   }

   private Action createCloseAction() {
      return new Action() {
         @Override
         protected void action() {
            BdUpdateRequestView.this.closeCommand.ifPresent(Command::execute);
         }
      };
   }

   public double getCurrentHeight() {
      return this.uiStates == BdUpdateRequestView.UiStates.CHECK_UPDATE_REQUEST_DISPLAYED
         ? ((VBox)this.checkUpdateView).getPrefHeight()
         : ((StackPane)this.bikeTransferRegion).getPrefHeight();
   }

   public double getCurrentWidth() {
      return this.uiStates == BdUpdateRequestView.UiStates.CHECK_UPDATE_REQUEST_DISPLAYED
         ? ((VBox)this.checkUpdateView).getPrefWidth()
         : ((StackPane)this.bikeTransferRegion).getPrefWidth();
   }

   public void setCloseAction(Action closeAction) {
      this.closeCommand = Optional.of(new DelegateCommand(() -> closeAction));
   }

   public void setResizeAction(Action resizeCommand) {
      this.resizeCommand = Optional.of(new DelegateCommand(() -> resizeCommand));
   }

   private enum UiStates {
      CHECK_UPDATE_REQUEST_DISPLAYED,
      BIKE_TRANSFER;
   }
}
