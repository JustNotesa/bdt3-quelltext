package com.bosch.ebike.diagnostic.bdp.ui.view.production.step.bikeid;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepView;
import javafx.beans.property.ObjectProperty;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

public class BikeIdStepView extends ProductionStepView<BikeIdStepViewModel> {
   @FXML
   private HBox boxBikeIdStep;
   @FXML
   private StackPane bikeIdStepState;
   @FXML
   private BdLabelText txtBikeId;
   @FXML
   private BdText txtBikeIdStepInstruction;

   @Override
   protected void doInitialize() {
      ProductionStepProperty bikeIdProperties = this.viewModel.getStepProperty();
      ObjectProperty<ProductionStepProperty.ProductionStepState> stepStateProperty = bikeIdProperties.stateProperty();
      this.bindProductionStepState(this.boxBikeIdStep, stepStateProperty);
      this.bindProductionStepState(this.bikeIdStepState, stepStateProperty);
      this.bindProductionStepState(this.txtBikeIdStepInstruction, stepStateProperty);
      this.setMouseFocusCatcher(this.boxBikeIdStep);
      this.txtBikeId.textProperty().bindBidirectional(this.getViewModel().bikeIdInputTextProperty());
      this.txtBikeId.disableProperty().bind(this.getViewModel().inputDisabledProperty());
      this.txtBikeIdStepInstruction.textProperty().bind(bikeIdProperties.instructionProperty());
      this.initKeyAndFocusHandling(this.txtBikeId.getTextField(), ProductionStepProperty.ProductionStep.BIKE_ID);
   }

   @Override
   public void onFocussed() {
      this.txtBikeId.requestFocus();
   }

   public StackPane getBikeIdStepState() {
      return this.bikeIdStepState;
   }

   public BdLabelText getTxtBikeId() {
      return this.txtBikeId;
   }
}
