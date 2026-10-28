package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunitassistmodes;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.BdTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import javafx.fxml.FXML;

public class InstalledAssistModeTileView extends BdView<InstalledAssistModeTileViewModel> {
   public static final String TXT_TITLE = "txtTitle";
   public static final String TXT_INSTALLED_SUPPORTMODES = "txtInstalledSupportModes";
   @FXML
   private BdText txtTitle;
   @FXML
   private BdText txtInstalledSupportModes;
   public static final String BD_STANDARD_TXT_FONT = "bd-font-size--20";
   public static final String BD_SLOT_FULL_TXT_FONT = "bd-fill--red";

   @Override
   protected void doInitialize() {
      this.bindTexts();
   }

   private void bindTexts() {
      this.txtTitle.textProperty().bind(this.viewModel.textProperties().counterOfInstalledModi());
      this.txtInstalledSupportModes.textProperty().bind(this.viewModel.getInstalledSupportModes());
      this.txtInstalledSupportModes.getStyleClass().setAll("bd-font-size--20");
      ListenerHandle.<Boolean>createReadableFor(this.viewModel.isSlotFullProperty(), isSlotFull -> {
         if (isSlotFull) {
            this.txtInstalledSupportModes.getStyleClass().add("bd-fill--red");
         } else {
            this.txtInstalledSupportModes.getStyleClass().remove("bd-fill--red");
         }
      }).readAndSubscribe();
      BdTooltip tooltip = new BdTooltip();
      tooltip.textProperty().bind(this.viewModel.textProperties().tooltipOfInstalledModi());
      tooltip.install(this.txtInstalledSupportModes);
   }
}
