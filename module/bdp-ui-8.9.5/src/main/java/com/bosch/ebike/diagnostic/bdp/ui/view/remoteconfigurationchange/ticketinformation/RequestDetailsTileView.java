package com.bosch.ebike.diagnostic.bdp.ui.view.remoteconfigurationchange.ticketinformation;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.textarea.BdTextArea;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class RequestDetailsTileView extends BdView<RequestDetailsTileViewModel> {
   @FXML
   private VBox panRequestDetailsTile;
   @FXML
   private BdText titleText;
   @FXML
   private BdText dateText;
   @FXML
   private BdTextArea detailsTextArea;

   @Override
   protected void doInitialize() {
      this.bindControls();
      this.bindTexts();
   }

   private void bindControls() {
      this.dateText.textProperty().bind(this.viewModel.dateStringProperty());
      this.viewModel.detailsTextAreaProperty().assign(this.detailsTextArea);
      this.detailsTextArea.textProperty().bindBidirectional(this.viewModel.detailsTextAreaTextProperty());
      this.detailsTextArea.prefHeightProperty().bind(this.panRequestDetailsTile.heightProperty());
   }

   private void bindTexts() {
      this.titleText.textProperty().bind(this.viewModel.textProperties().heading());
   }
}
