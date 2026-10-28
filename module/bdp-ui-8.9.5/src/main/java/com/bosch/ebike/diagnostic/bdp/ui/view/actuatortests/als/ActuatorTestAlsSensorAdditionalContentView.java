package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.als;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import javafx.fxml.FXML;

public class ActuatorTestAlsSensorAdditionalContentView extends BdView<ActuatorTestAlsSensorAdditionalContentViewModel> {
   @FXML
   private BdText txtBrightnes;

   @Override
   protected void doInitialize() {
      this.txtBrightnes.textProperty().bind(this.viewModel.brightnesProperty());
   }
}
