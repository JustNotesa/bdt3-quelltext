package com.bosch.ebike.diagnostic.bdp.ui.view.production.step.batterylocknumber;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepView;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

public class BatteryLockStepView extends ProductionStepView<BatteryLockStepViewModel> {
   @FXML
   private HBox boxBatteryLockKeyStep;
   @FXML
   private StackPane batteryLockKeyStepState;
   @FXML
   private BdLabelText txtBatteryLockKey;
   @FXML
   private BdText txtBatteryLockKeyStepInstruction;

   @Override
   protected void doInitialize() {
      ProductionStepProperty batteryLockKeyProperties = this.viewModel.getStepProperty();
      ReadOnlyObjectProperty<ProductionStepProperty.ProductionStepState> myStepStateProperty = batteryLockKeyProperties.stateProperty();
      this.bindProductionStepState(this.boxBatteryLockKeyStep, myStepStateProperty);
      this.bindProductionStepState(this.batteryLockKeyStepState, myStepStateProperty);
      this.bindProductionStepState(this.txtBatteryLockKeyStepInstruction, myStepStateProperty);
      this.setMouseFocusCatcher(this.boxBatteryLockKeyStep);
      this.txtBatteryLockKey.textProperty().bindBidirectional(this.getViewModel().batteryLockInputTextProperty());
      this.txtBatteryLockKey.disableProperty().bind(this.getViewModel().inputDisabledProperty());
      this.txtBatteryLockKeyStepInstruction.textProperty().bind(batteryLockKeyProperties.instructionProperty());
      this.initKeyAndFocusHandling(this.txtBatteryLockKey.getTextField(), ProductionStepProperty.ProductionStep.BATTERY_LOCK_KEY);
   }

   @Override
   public void onFocussed() {
      this.txtBatteryLockKey.requestFocus();
   }
}
