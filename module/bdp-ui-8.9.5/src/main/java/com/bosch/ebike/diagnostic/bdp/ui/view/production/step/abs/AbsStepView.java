package com.bosch.ebike.diagnostic.bdp.ui.view.production.step.abs;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepView;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

public class AbsStepView extends ProductionStepView<AbsStepViewModel> {
   @FXML
   private HBox boxAbsStep;
   @FXML
   private StackPane absStepState;
   @FXML
   private BdText txtAbsStepInstruction;
   @FXML
   private HBox boxFrontWssTest;
   @FXML
   private BdText txtFrontWheel;
   @FXML
   private BdText txtFrontWheelState;
   @FXML
   private HBox boxRearWssTest;
   @FXML
   private BdText txtRearWheel;
   @FXML
   private BdText txtRearWheelState;

   @Override
   public void onFocussed() {
      this.boxAbsStep.requestFocus();
      this.viewModel.startTestIfConditionsMatch();
   }

   @Override
   protected void doInitialize() {
      ProductionStepProperty stepProperty = this.viewModel.getStepProperty();
      ReadOnlyObjectProperty<ProductionStepProperty.ProductionStepState> stepStateProperty = stepProperty.stateProperty();
      this.bindProductionStepState(this.boxAbsStep, stepStateProperty);
      this.bindProductionStepState(this.absStepState, stepStateProperty);
      this.bindProductionStepState(this.txtAbsStepInstruction, stepStateProperty);
      this.initKeyAndFocusHandling(this.boxAbsStep, ProductionStepProperty.ProductionStep.ABS);
      this.setMouseFocusCatcher(this.boxAbsStep);
      this.boxFrontWssTest.visibleProperty().bind(this.viewModel.frontWssTestActiveProperty());
      this.boxFrontWssTest.managedProperty().bind(this.boxFrontWssTest.visibleProperty());
      this.txtFrontWheel.textProperty().bind(this.viewModel.frontWheelLabelProperty());
      this.txtFrontWheelState.textProperty().bind(this.viewModel.frontWssTestResultProperty());
      this.boxRearWssTest.visibleProperty().bind(this.viewModel.rearWssTestActiveProperty());
      this.boxRearWssTest.managedProperty().bind(this.boxRearWssTest.visibleProperty());
      this.txtRearWheel.textProperty().bind(this.viewModel.rearWheelLabelProperty());
      this.txtRearWheelState.textProperty().bind(this.viewModel.rearWssTestResultProperty());
      this.txtAbsStepInstruction.textProperty().bind(stepProperty.instructionProperty());
   }
}
