package com.bosch.ebike.diagnostic.bdp.ui.view.configurationchange.popup;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configurationchange.request.ConfigurationChangeRequestView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configurationchange.request.ConfigurationChangeRequestViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configurationchange.success.ConfigurationChangeTransmissionSuccessView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configurationchange.success.ConfigurationChangeTransmissionSuccessViewModel;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.function.BiConsumer;
import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class ConfigurationChangeView extends BdView<ConfigurationChangeViewModel> {
   static final double HEIGHT_REQUEST_VIEW_ERROR_CALLOUT = 60.0;
   @FXML
   StackPane configurationChangePane;
   @Inject
   private BdFluentViewLoader fxmlViewLoader;
   private VBox successView;
   private VBox requestView;
   private BiConsumer<Double, Double> resizeCommand = (x, y) -> {};

   @Override
   protected void doInitialize() {
      ViewTuple<ConfigurationChangeRequestView, ConfigurationChangeRequestViewModel> requestViewTuple = this.fxmlViewLoader
         .load(ConfigurationChangeRequestView.class);
      ViewTuple<ConfigurationChangeTransmissionSuccessView, ConfigurationChangeTransmissionSuccessViewModel> successViewTuple = this.fxmlViewLoader
         .load(ConfigurationChangeTransmissionSuccessView.class);
      this.configurationChangePane.getChildren().add(requestViewTuple.getView());
      this.requestView = (VBox)requestViewTuple.getView();
      this.successView = (VBox)successViewTuple.getView();
      ConfigurationChangeRequestViewModel requestViewModel = requestViewTuple.getViewModel();
      ConfigurationChangeTransmissionSuccessViewModel successViewModel = successViewTuple.getViewModel();
      this.viewModel.setChildModels(requestViewModel, successViewModel);
      this.viewModel.setViewOnError(this::onError);
      this.viewModel.setViewOnSwitchToSuccess(this::onSwitchToSuccess);
   }

   private void onError() {
      this.resizeCommand.accept(this.requestView.getPrefWidth(), this.requestView.getPrefHeight());
   }

   private void onSwitchToSuccess() {
      this.resizeCommand.accept(this.successView.getPrefWidth(), this.successView.getPrefHeight());
      this.configurationChangePane.getChildren().remove(0);
      this.configurationChangePane.getChildren().add(0, this.successView);
   }

   public void setResizeAction(BiConsumer<Double, Double> resizeCommand) {
      this.resizeCommand = resizeCommand;
      resizeCommand.accept(this.requestView.getPrefWidth(), this.requestView.getPrefHeight() - 60.0);
   }

   public void setOnCloseAction(Runnable closeAction) {
      this.viewModel.setOnCloseAction(closeAction);
   }
}
