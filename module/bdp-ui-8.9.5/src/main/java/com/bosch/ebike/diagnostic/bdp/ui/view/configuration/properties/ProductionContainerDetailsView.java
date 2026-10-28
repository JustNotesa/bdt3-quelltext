package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.properties;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLayout.Frequency;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.BdControlPropertyBinder;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.layout.StackPane;

public class ProductionContainerDetailsView extends BdView<ProductionContainerDetailsViewModel> {
   @FXML
   private BdStackPane rootPane;
   @FXML
   private BdStackPane contentPane;
   @FXML
   private BdLabel brandName;
   @FXML
   private BdLabel releaseSetName;
   @FXML
   private BdDetailsView headerDetailsView;
   @FXML
   private BdDetailsView detailsView;
   @FXML
   private BdIconView closeIcon;

   @Override
   protected void doInitialize() {
      this.brandName.textProperty().bind(this.getViewModel().brandNameProperty());
      this.releaseSetName.textProperty().bind(this.getViewModel().releaseSetNameProperty());
      BdControlPropertyBinder.bind(this.headerDetailsView, this.getViewModel().getHeaderDetailsViewProperty());
      BdControlPropertyBinder.bind(this.detailsView, this.getViewModel().detailsViewProperty());
      StackPane.setAlignment(this.closeIcon, Pos.TOP_RIGHT);
      this.closeIcon.visibleProperty().bind(this.getViewModel().closeActionProperty().isNotNull());
      this.closeIcon.managedProperty().bind(this.closeIcon.visibleProperty());
      this.closeIcon.setOnMouseClicked(e -> {
         Runnable closeAction = this.getViewModel().closeActionProperty().get();
         if (closeAction != null) {
            closeAction.run();
         }
      });
      this.contentPane.addPostLayoutAction(() -> {
         double minHeight = this.contentPane.minHeight(this.contentPane.getWidth());
         this.rootPane.setMinHeight(minHeight);
         this.rootPane.setPrefHeight(minHeight);
      }, Frequency.ALWAYS);
   }
}
