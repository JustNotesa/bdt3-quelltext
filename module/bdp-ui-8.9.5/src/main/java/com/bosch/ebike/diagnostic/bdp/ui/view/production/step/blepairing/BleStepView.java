package com.bosch.ebike.diagnostic.bdp.ui.view.production.step.blepairing;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepView;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class BleStepView extends ProductionStepView<BleStepViewModel> {
   public static final String BOX_BLUETOOTH_DEVICE = "boxBluetoothDevice";
   public static final String TXT_BLUETOOTH_ADDRESS = "txtBluetoothAddress";
   public static final String TXT_BLUETOOTH_ADDRESS_VALUE = "txtBluetoothAddressValue";
   @FXML
   private HBox boxBleStep;
   @FXML
   private VBox boxEntryOneToFour;
   @FXML
   private VBox boxEntryFiveToSeven;
   @FXML
   private StackPane bleStepState;

   @Override
   public void onFocussed() {
      this.boxBleStep.requestFocus();
      this.viewModel.showInputPopup();
   }

   @Override
   protected void doInitialize() {
      ProductionStepProperty stepProperty = this.viewModel.getStepProperty();
      ReadOnlyObjectProperty<ProductionStepProperty.ProductionStepState> stepStateProperty = stepProperty.stateProperty();
      this.bindProductionStepState(this.boxBleStep, stepStateProperty);
      this.bindProductionStepState(this.bleStepState, stepStateProperty);
      this.initKeyAndFocusHandling(this.boxBleStep, ProductionStepProperty.ProductionStep.BLE);
      this.setMouseFocusCatcher(this.boxBleStep);
      this.viewModel.numberOfBleDevicesProperty().addListener((observable, oldValue, newValue) -> this.updatePairingAddressEntries(newValue.intValue()));
   }

   private void updatePairingAddressEntries(int numberOfEntries) {
      this.boxEntryOneToFour.getChildren().clear();
      this.boxEntryFiveToSeven.getChildren().clear();

      for (int i = 1; i <= numberOfEntries; i++) {
         this.addPairingAddressEntry(i);
      }
   }

   private void addPairingAddressEntry(int number) {
      BdText txtLabel = new BdText(this.viewModel.getBluetoothAddressLabel(number));
      txtLabel.getStyleClass().add("production-step-text");
      txtLabel.setId("txtBluetoothAddress");
      Pane boxSpace = new Pane();
      HBox.setHgrow(boxSpace, Priority.ALWAYS);
      BdText txtValue = new BdText();
      txtValue.setId("txtBluetoothAddressValue");
      txtValue.textProperty().bind(this.viewModel.getBluetoothAddressValue(number));
      txtValue.getStyleClass().addAll("production-step-text", "bd-font-weight--bold");
      HBox boxEntry = new HBox(10.0, txtLabel, boxSpace, txtValue);
      boxEntry.setId("boxBluetoothDevice" + number);
      if (number > 0 && number < 5) {
         this.boxEntryOneToFour.getChildren().add(boxEntry);
      } else if (number > 4 && number < 8) {
         this.boxEntryFiveToSeven.getChildren().add(boxEntry);
      }
   }
}
