package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionView;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionViewModel;
import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;

public class ProductionPopupWrapperView extends BdView<ProductionPopupWrapperViewModel> {
   public static final String PAN_PRODUCTION_POPUP_WRAPPER_VIEW = "panProductionPopupWrapperView";
   public static final String ICO_CLOSE = "icoClose";
   public static final String HEADING_BANNER = "headingBanner";
   public static final String ICO_HEADING = "icoHeading";
   public static final String TXT_HEADING = "txtHeading";
   @FXML
   protected AnchorPane panProductionPopupWrapperView;
   @FXML
   private BdIconView icoClose;
   @FXML
   protected Pane headingBanner;
   @FXML
   protected BdIconView icoHeading;
   @FXML
   protected BdText txtHeading;
   private ProductionView baseView;

   @Override
   protected void doInitialize() {
      this.txtHeading.textProperty().bind(this.viewModel.headingTextProperty());
      ViewTuple<ProductionView, ProductionViewModel> viewTuple = FluentViewLoader.<ProductionView, ProductionViewModel>fxmlView(ProductionView.class).load();
      this.baseView = viewTuple.getCodeBehind();
      ProductionViewModel baseViewModel = viewTuple.getViewModel();
      this.getViewModel().setBaseViewModel(baseViewModel);
      Parent node = viewTuple.getView();
      this.panProductionPopupWrapperView.getChildren().add(node);
      AnchorPane.setTopAnchor(node, this.headingBanner.getPrefHeight() + 20.0);
      AnchorPane.setLeftAnchor(node, 50.0);
      AnchorPane.setRightAnchor(node, 50.0);
      this.panProductionPopupWrapperView.setPadding(new Insets(0.0, 0.0, 30.0, 0.0));
      this.baseView.getTxtConfigurationStepInstruction().textProperty().bind(Bindings.createStringBinding(() -> {
         ConfigurationDetails config = this.viewModel.getConfigToTransfer();
         return config == null ? "" : config.getName();
      }, this.viewModel.configToTransferProperty()));
   }

   public BdIconView getCloseIcon() {
      return this.icoClose;
   }

   public ProductionView getBaseView() {
      return this.baseView;
   }
}
