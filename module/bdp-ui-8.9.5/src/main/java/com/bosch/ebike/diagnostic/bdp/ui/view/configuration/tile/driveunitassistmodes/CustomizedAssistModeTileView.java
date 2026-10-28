package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunitassistmodes;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import javafx.fxml.FXML;

public class CustomizedAssistModeTileView extends BdView<CustomizedAssistModeTileViewModel> {
   public static final String TXT_TITLE = "txtTitle";
   public static final String TXT_CUSTOMIZEDSUPPORTMODES = "txtCustomizedSupportModes";
   @FXML
   private BdText txtTitle;
   @FXML
   private BdText txtCustomizedSupportModes;

   @Override
   protected void doInitialize() {
      this.bindTexts();
   }

   private void bindTexts() {
      this.txtTitle.textProperty().bind(this.viewModel.textProperties().counterOfCustomizedModi());
      this.txtCustomizedSupportModes.textProperty().bind(this.viewModel.getCountOfUserAdjustedAssistModesStr());
   }
}
