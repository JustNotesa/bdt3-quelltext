package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ble;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdswitch.BdSwitch;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinner;
import javafx.fxml.FXML;

public class BleTileView extends BdView<BleTileViewModel> {
   @FXML
   private BdText txtTitle;
   @FXML
   private BdSwitch swConnectBleDevices;
   @FXML
   private BdSpinner<Short> spnNumberOfBleDevices;
   @FXML
   private BdLabel txtMaxNumberOfBleDevices;

   @Override
   protected void doInitialize() {
      this.bindControls();
      this.bindTexts();
   }

   private void bindControls() {
      this.viewModel.getConnectBleDevicesSwitchProperty().assign(this.swConnectBleDevices);
      this.viewModel.getNumberOfBleDevicesProperty().assign(this.spnNumberOfBleDevices);
   }

   private void bindTexts() {
      this.txtTitle.textProperty().bind(this.viewModel.getTextProperties().heading());
      this.viewModel.getMaxNumberOfBleDevicesLabelProperty().assign(this.txtMaxNumberOfBleDevices);
   }
}
