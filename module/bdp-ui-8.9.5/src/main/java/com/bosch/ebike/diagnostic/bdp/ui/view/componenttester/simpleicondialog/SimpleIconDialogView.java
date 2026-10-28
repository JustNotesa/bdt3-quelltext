package com.bosch.ebike.diagnostic.bdp.ui.view.componenttester.simpleicondialog;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import javafx.fxml.FXML;

public class SimpleIconDialogView extends BdView<SimpleIconDialogViewModel> {
   @FXML
   BdIconView showingIcon;

   @Override
   protected void doInitialize() {
      this.showingIcon.getStyleClass().add("bd-font-size--72");
      this.showingIcon.iconProperty().bind(this.viewModel.iconProperty());
   }
}
