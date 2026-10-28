package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lpp;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdswitch.BdSwitch;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import javafx.fxml.FXML;

public class ActuatorTestLppSensorAdditionalContentView extends BdView<ActuatorTestLppSensorAdditionalContentViewModel> {
   @FXML
   private BdSwitch btnSwitchActivated;
   @FXML
   private BdLabel txtSwitchActivatedText;

   @Override
   protected void doInitialize() {
      this.viewModel.switchActivatedProperty().assign(this.btnSwitchActivated);
      this.txtSwitchActivatedText.textProperty().bind(this.viewModel.switchActivatedText());
      this.txtSwitchActivatedText
         .disableProperty()
         .bind(this.viewModel.switchActivatedProperty().disabledProperty().or(this.viewModel.switchActivatedProperty().deactivatedProperty()));
   }
}
