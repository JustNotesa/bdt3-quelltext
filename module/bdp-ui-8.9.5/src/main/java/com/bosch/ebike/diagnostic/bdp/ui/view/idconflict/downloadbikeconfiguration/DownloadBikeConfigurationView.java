package com.bosch.ebike.diagnostic.bdp.ui.view.idconflict.downloadbikeconfiguration;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
import com.bosch.ebike.diagnostic.bdp.ui.view.idconflict.ResolveIdConflictText;
import javafx.beans.property.StringProperty;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class DownloadBikeConfigurationView extends BdView<DownloadBikeConfigurationViewModel> {
   @FXML
   private ImageView imgResolveIdConflict;
   @FXML
   private BdLabel txtWarningPermanentIdOverwriting;
   @FXML
   private BdLabel txtServiceBookTransfer;
   @FXML
   private BdCallout coServiceBookDeactivation;
   @FXML
   private HBox additionalWarningBox;
   @FXML
   private BdLabel txtAdditionalWarning;
   @FXML
   private BdCheckbox chkUserAgreement;
   @FXML
   private BdButton btnStartTransfer;

   @Override
   protected void doInitialize() {
      this.initText();
      this.bindImage();
      this.bindControls();
   }

   private void initText() {
      ResolveIdConflictText textProperties = this.viewModel.getTextProperties();
      this.txtWarningPermanentIdOverwriting.textProperty().bind(textProperties.warningPermanentSystemIdChange());
      this.txtServiceBookTransfer.textProperty().bind(this.viewModel.getTextProperties().serviceBookTransfer());
      this.txtServiceBookTransfer.visibleProperty().bind(this.viewModel.serviceBookWillBeTransferred());
      this.txtServiceBookTransfer.managedProperty().bind(this.txtServiceBookTransfer.visibleProperty());
      this.viewModel.serviceBookDeactivationCalloutProperty().assign(this.coServiceBookDeactivation);
      this.additionalWarningBox.visibleProperty().bind(this.txtAdditionalWarning.textProperty().isNotEmpty());
      this.additionalWarningBox.managedProperty().bind(this.additionalWarningBox.visibleProperty());
      this.chkUserAgreement.labelTextProperty().bind(textProperties.userConfirmationPermanentSystemIdChange());
   }

   private void bindImage() {
      this.imgResolveIdConflict.setImage(new Image(this.viewModel.getImageProperties().imgResolveIdConflict()));
   }

   private void bindControls() {
      this.viewModel.userAgreementProperty().assign(this.chkUserAgreement);
      this.viewModel.startTransferProperty().assign(this.btnStartTransfer);
   }

   public StringProperty additionalWarningTextProperty() {
      return this.txtAdditionalWarning.textProperty();
   }
}
