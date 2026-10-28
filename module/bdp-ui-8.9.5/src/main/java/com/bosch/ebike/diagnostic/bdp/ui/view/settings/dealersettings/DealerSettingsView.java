package com.bosch.ebike.diagnostic.bdp.ui.view.settings.dealersettings;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javax.inject.Inject;

public class DealerSettingsView extends BdView<DealerSettingsViewModel> {
   @Inject
   private BdPropertiesFactory propertiesFactory;
   @FXML
   VBox panDealerSettings;
   @FXML
   BdText txtDealerSettings;
   @FXML
   BdText txtLicenseAssignment;
   @FXML
   BdLabelText deviceNameLabelText;
   @FXML
   BdButton btnSendToDealerPortal;
   @FXML
   BdLabel dealerPortalInformationLabel;
   @FXML
   BdLink dealerPortalLink;

   @Override
   public void doInitialize() {
      this.bindTexts();
      this.bindVisibility();
      this.setupClickDealerPortalHandler();
   }

   private void setupClickDealerPortalHandler() {
      this.dealerPortalLink.setOnMouseClicked(e -> this.viewModel.goToDealerPortal());
   }

   protected void bindVisibility() {
      this.panDealerSettings.visibleProperty().bind(this.viewModel.visibleProperty());
      this.panDealerSettings.managedProperty().bind(this.panDealerSettings.visibleProperty());
      this.dealerPortalLink.disableProperty().bind(this.viewModel.isOnlineIbdProperty().not());
   }

   protected void bindTexts() {
      this.txtDealerSettings.textProperty().bind(this.viewModel.dealerSettingsSectionText());
      this.txtLicenseAssignment.textProperty().bind(this.viewModel.licenseAssignmentText());
      this.viewModel.deviceNameLabelTextProperty().assign(this.deviceNameLabelText);
      this.viewModel.sendToPortalButtonProperty().assign(this.btnSendToDealerPortal);
      this.dealerPortalInformationLabel.textProperty().bind(this.viewModel.dealerPortalInfoText());
      this.dealerPortalLink.textProperty().bind(this.viewModel.dealerPortalLinkText());
      this.dealerPortalLink.setOnAction(e -> this.viewModel.goToDealerPortal());
   }
}
