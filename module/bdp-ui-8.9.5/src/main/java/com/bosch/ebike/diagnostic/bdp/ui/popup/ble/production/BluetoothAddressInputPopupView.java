package com.bosch.ebike.diagnostic.bdp.ui.popup.ble.production;

import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewBase;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class BluetoothAddressInputPopupView extends BdSimplePopupViewBase<BluetoothAddressInputPopupViewModel> {
   @Override
   protected void extend() {
      this.getViewModel().numberOfAddressesProperty().addListener((observable, oldValue, newValue) -> this.createContent());
   }

   private void createContent() {
      HBox container = new HBox(20.0);
      VBox boxOneToFour = new VBox(20.0);
      boxOneToFour.setId("boxOneToFour");
      container.getChildren().add(boxOneToFour);
      VBox boxFiveToSeven = null;
      int numberOfAddresses = this.getViewModel().numberOfAddressesProperty().get();
      if (numberOfAddresses > 4) {
         boxFiveToSeven = new VBox(20.0);
         boxFiveToSeven.setId("boxFiveToSeven");
         container.getChildren().add(boxFiveToSeven);
      }

      for (int i = 0; i < numberOfAddresses; i++) {
         BdLabelText txtField = new BdLabelText();
         txtField.setId("txtMacAddress" + (i + 1));
         this.getViewModel().getBluetoothAddresses().get(i).assign(txtField);
         if (i < 4) {
            boxOneToFour.getChildren().add(txtField);
         } else if (boxFiveToSeven != null) {
            boxFiveToSeven.getChildren().add(txtField);
         }

         if (numberOfAddresses <= 4) {
            txtField.minWidthProperty().bind(container.widthProperty());
         } else {
            txtField.setMinWidth(350.0);
         }
      }

      this.contentRegionProperty().set(container);
      BdLabelText firstTxtField = (BdLabelText)boxOneToFour.getChildren().get(0);
      firstTxtField.requestFocus();
   }
}
