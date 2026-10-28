package com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.integration;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.active.ContainerImportActiveView;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.active.ContainerImportActiveViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.choose.ContainerSourceChooseView;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.choose.ContainerSourceChooseViewModel;
import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.fxml.FXML;

public class ContainerImportView extends BdView<ContainerImportViewModel> {
   public static final String TXT_TITLE = "txtTitle";
   public static final String DYNAMIC_SCHEDULED_VIEWS = "dynamicScheduledViews";
   public static final String BTN_CLOSE = "btnClose";
   @FXML
   private BdText txtTitle;
   @FXML
   private BdStackPane dynamicScheduledViews;
   @FXML
   private BdButton btnClose;

   @Override
   protected void doInitialize() {
      ViewTuple<ContainerSourceChooseView, ContainerSourceChooseViewModel> sourceChooseViewTuple = FluentViewLoader.<ContainerSourceChooseView, ContainerSourceChooseViewModel>fxmlView(
            ContainerSourceChooseView.class
         )
         .load();
      ViewTuple<ContainerImportActiveView, ContainerImportActiveViewModel> importActiveViewTuple = FluentViewLoader.<ContainerImportActiveView, ContainerImportActiveViewModel>fxmlView(
            ContainerImportActiveView.class
         )
         .load();
      sourceChooseViewTuple.getViewModel().injectContainerImportViewModel(this.getViewModel());
      importActiveViewTuple.getViewModel().injectContainerImportViewModel(this.getViewModel());
      this.getViewModel().setImportActiveViewModel(importActiveViewTuple.getViewModel());
      this.getViewModel().setSourceChooseViewModel(sourceChooseViewTuple.getViewModel());
      this.btnClose.setOnAction(event -> this.viewModel.executeCloseAction());
      this.dynamicScheduledViews.getChildren().addAll(sourceChooseViewTuple.getView(), importActiveViewTuple.getView());
      sourceChooseViewTuple.getView().visibleProperty().bind(this.viewModel.sourceChooseViewVisibilityProperty());
      importActiveViewTuple.getView().visibleProperty().bind(this.viewModel.activeViewVisibilityProperty());
      this.txtTitle.textProperty().bind(this.viewModel.getTextProperties().viewTitle());
   }
}
