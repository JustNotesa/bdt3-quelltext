package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunitassistmodes;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import javafx.fxml.FXML;

public class ActiveAssistModeTileView extends BdView<ActiveAssistModeTileViewModel> {
   public static final String TXT_TITLE = "txtTitle";
   public static final String TXT_ACTIVE_SUPPORTMODES = "txtActiveSupportModes";
   @FXML
   private BdText txtTitle;
   @FXML
   private BdText txtActiveSupportModes;

   @Override
   protected void doInitialize() {
      this.bindTexts();
   }

   private void bindTexts() {
      this.txtTitle.textProperty().bind(this.viewModel.textProperties().counterOfActiveModi());
      this.txtActiveSupportModes.textProperty().bind(this.viewModel.getActiveSupportModes());
   }
}
