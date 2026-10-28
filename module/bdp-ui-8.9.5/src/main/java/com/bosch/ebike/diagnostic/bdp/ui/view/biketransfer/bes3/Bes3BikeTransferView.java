package com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.bes3;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdScrollPane;
import com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.BikeTransferDetailsBox;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updateview.ComponentUpdateStepView;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updateview.ComponentUpdateStepViewModel;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.function.Consumer;
import javafx.beans.property.BooleanProperty;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;

public class Bes3BikeTransferView extends BdView<Bes3BikeTransferViewModel> implements Consumer<BooleanProperty> {
   public static final String BIKE_TRANSFER_VIEW = "bikeTransferView";
   public static final String PAN_DETAILS = "panDetails";
   public static final String TXT_TOOLBAR_TITLE = "txtToolbarTitle";
   public static final String BTN_TOOLBAR_CLOSE = "btnToolbarClose";
   public static final String PAN_COMPONENT_UPDATE_STEP = "componentUpdateStepPanel";
   @FXML
   private BdText txtToolbarTitle;
   @FXML
   private BdButton btnToolbarClose;
   @FXML
   private StackPane componentUpdateStepPanel;
   @FXML
   private BikeTransferDetailsBox panDetailsBox;
   @FXML
   private BdScrollPane panDetails;
   private BdButton componentUpdateStepCloseBtn;
   @Inject
   BdFluentViewLoader fxmlViewLoader;

   @Override
   protected void doInitialize() {
      this.initTitle();
      this.initComponentUpdateStepPanel();
      this.initDetails();
   }

   private void initTitle() {
      this.txtToolbarTitle.textProperty().bind(this.viewModel.txtToolbarTitleProperty());
      this.viewModel.closeButtonProperty().assign(this.btnToolbarClose);
   }

   private void initComponentUpdateStepPanel() {
      ViewTuple<ComponentUpdateStepView, ComponentUpdateStepViewModel> componentUpdateStepViewTuple = this.fxmlViewLoader
         .load(ComponentUpdateStepView.class, this.viewModel.getComponentUpdateStepViewModel());
      this.componentUpdateStepCloseBtn = componentUpdateStepViewTuple.getCodeBehind().getCloseButton();
      componentUpdateStepViewTuple.getView().maxHeight(Double.NEGATIVE_INFINITY);
      this.componentUpdateStepPanel.getChildren().add(componentUpdateStepViewTuple.getView());
      this.componentUpdateStepPanel.managedProperty().bind(this.componentUpdateStepPanel.visibleProperty());
   }

   private void initDetails() {
      this.panDetailsBox.getBikeTransferDetailsProperty().bind(this.viewModel.getTransferDetailsProperty());
   }

   public void accept(BooleanProperty booleanProperty) {
   }

   Node getCloseButton() {
      return this.componentUpdateStepCloseBtn;
   }
}
