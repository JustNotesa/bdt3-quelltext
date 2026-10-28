package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updatecheckview.ComponentUpdateCheckView;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updatecheckview.ComponentUpdateCheckViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updateview.ComponentUpdateStepView;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updateview.ComponentUpdateStepViewModel;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;

public class ComponentUpdateView extends BdView<ComponentUpdateViewModel> {
   public static final String COMPONENT_UPDATE_VIEW = "componentUpdateView";
   public static final String TXT_TOOLBAR_TITLE = "txtToolbarTitle";
   public static final String BTN_TOOLBAR_CLOSE = "btnToolbarClose";
   public static final String COMPONENT_LIST_RIGHT = "componentListRight";
   public static final String CONNECT_BIKE_HINT = "connectBikeHint";
   public static final String BTN_ERROR_EXIT = "btnErrorExit";
   public static final String BTN_COMPLETE_EXIT = "btnCompleteExit";
   public static final String BTN_START_UPDATE = "btnStartUpdate";
   public static final String ICO_WARNING_PASSIVE = "icoWarningPassive";
   public static final String ICO_WARNING_COMPLETE = "icoWarningComplete";
   public static final String TXT_CONNECT_BIKE_HINT = "txtConnectBikeHint";
   public static final String ICO_CONNECT_BIKE_HINT = "icoConnectBikeHint";
   public static final String PRG_INDICATOR = "prgIndicator";
   public static final String COMPONENT_LIST_MINIFIED = "componentListMinified";
   @FXML
   private BdText txtToolbarTitle;
   @FXML
   private BdButton btnToolbarClose;
   @FXML
   private StackPane componentOverviewPanel;
   @FXML
   private StackPane componentUpdateStepPanel;
   @Inject
   BdFluentViewLoader fxmlViewLoader;

   @Override
   protected void doInitialize() {
      this.bindText();
      this.bindLayouts();
      this.bindControlProperties();
   }

   private void bindLayouts() {
      this.componentUpdateStepPanel.visibleProperty().set(false);
      this.componentUpdateStepPanel.managedProperty().bind(this.componentUpdateStepPanel.visibleProperty());
      this.viewModel.getComponentUpdateCheckViewModel().addOnContinueAction(() -> this.componentUpdateStepPanel.setVisible(true));
      this.componentOverviewPanel.visibleProperty().bind(this.componentUpdateStepPanel.visibleProperty().not());
      ViewTuple<ComponentUpdateCheckView, ComponentUpdateCheckViewModel> componentUpdateCheckViewTuple = this.fxmlViewLoader
         .load(ComponentUpdateCheckView.class, this.viewModel.getComponentUpdateCheckViewModel());
      this.componentOverviewPanel.getChildren().add(componentUpdateCheckViewTuple.getView());
      ViewTuple<ComponentUpdateStepView, ComponentUpdateStepViewModel> componentUpdateStepViewTuple = this.fxmlViewLoader
         .load(ComponentUpdateStepView.class, this.viewModel.getComponentUpdateStepViewModel());
      componentUpdateStepViewTuple.getView().maxHeight(Double.NEGATIVE_INFINITY);
      this.componentUpdateStepPanel.getChildren().add(componentUpdateStepViewTuple.getView());
   }

   private void bindText() {
      this.txtToolbarTitle.textProperty().bind(this.viewModel.textProperties().toolbarTitle());
   }

   private void bindControlProperties() {
      this.viewModel.closeButtonProperty().assign(this.btnToolbarClose);
   }
}
