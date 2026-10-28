package com.bosch.ebike.diagnostic.bdp.ui.popup.configuration;

import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewBase;
import javafx.geometry.Pos;
import javafx.scene.layout.StackPane;

public class ConfigurationConfirmPopupView extends BdSimplePopupViewBase<ConfigurationConfirmPopupViewModel> {
   @Override
   protected void extend() {
      BdCheckbox bdCheckbox = new BdCheckbox();
      this.getViewModel().chkForAllProperty().assign(bdCheckbox);
      StackPane.setAlignment(bdCheckbox, Pos.CENTER_LEFT);
      this.contentRegionProperty().set(bdCheckbox);
   }
}
