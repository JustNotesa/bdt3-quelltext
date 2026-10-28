package com.bosch.ebike.diagnostic.bdp.ui.common.control.callout;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class BdApplicationCalloutView extends BdView<BdApplicationCalloutViewModel> {
   @FXML
   VBox panApplicationCallout;
   @FXML
   BdCallout coPkiWarning;
   @FXML
   BdCallout coBatteryBootloader;

   @Override
   protected void doInitialize() {
      this.panApplicationCallout.managedProperty().bind(this.panApplicationCallout.visibleProperty());
      this.panApplicationCallout.visibleProperty().bind(this.coPkiWarning.visibleProperty().or(this.coBatteryBootloader.visibleProperty()));
      this.viewModel.pkiWarningCalloutProperty().assign(this.coPkiWarning);
      this.viewModel.batteryBootloaderCalloutProperty().assign(this.coBatteryBootloader);
   }
}
