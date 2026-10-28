package com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.bes2;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdScrollPane;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBar;
import com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.BikeTransferDetailsBox;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class Bes2BikeTransferView extends BdView<Bes2BikeTransferViewModel> {
   @FXML
   private BdText txtToolbarTitle;
   @FXML
   private VBox panTransferProgress;
   @FXML
   private BdScrollPane panDetails;
   @FXML
   private BikeTransferDetailsBox panDetailsBox;
   @FXML
   private BdProgressBar progressBar;
   @FXML
   private BdCallout coInfoText;
   @FXML
   private BdButton btnClosePopup;

   @Override
   protected void doInitialize() {
      this.initTitle();
      this.initUpdatePane();
      this.initDetails();
      this.initButtonBar();
   }

   private void initTitle() {
      this.txtToolbarTitle.textProperty().bind(this.viewModel.titleProperty());
   }

   private void initUpdatePane() {
      this.viewModel.progressBarProperty().assign(this.progressBar);
      this.viewModel.infoTextCalloutProperty().assign(this.coInfoText);
   }

   private void initDetails() {
      this.panDetailsBox.getBikeTransferDetailsProperty().bind(this.viewModel.transferDetailsProperty());
   }

   private void initButtonBar() {
      this.viewModel.closeButtonProperty().assign(this.btnClosePopup);
   }
}
