package com.bosch.ebike.diagnostic.bdp.ui.view.login;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ObcStatus;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.google.inject.Inject;
import java.util.Objects;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoginView extends BdView<LoginViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(LoginView.class);
   public static final String LOGIN_VIEW = "loginView";
   public static final String ICO_LOGIN = "icoLogin";
   public static final String TXT_TITLE = "txtTitle";
   public static final String TXT_DESCRIPTION = "txtDescription";
   public static final String TXT_DESCRIPTION_IF_NO_LICENCE = "txtDescriptionIfNoLicense";
   public static final String LNK_PRIVACY_NOTE = "lnkPrivacyNote";
   public static final String CHK_REMAIN_SIGNED_IN = "chkRemainSignedIn";
   public static final String BTN_CANCEL = "btnCancel";
   public static final String BTN_SIGN_IN = "btnSignIn";
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private UIExecutor uiExecutor;
   @FXML
   private BdLabel txtTitle;
   @FXML
   private BdLabel txtDescription;
   @FXML
   private BdLabel txtDescriptionIfNoLicense;
   @FXML
   private BdCheckbox chkRemainSignedIn;
   @FXML
   private BdButton btnCancel;
   @FXML
   private BdButton btnSignIn;
   @FXML
   private BdLink lnkPrivacyNote;

   @Override
   protected void doInitialize() {
      this.initializeControls();
      this.uiExecutor.execute(this.btnSignIn::requestFocus);
   }

   private void showBoschServerDownPopup() {
      this.uiExecutor.execute(() -> this.popupProvider.getBoschServerDownPopup().show());
   }

   private void showProxySettingsPopup() {
      this.uiExecutor.execute(() -> this.popupProvider.getProxySettings(newProxySettingsApplied -> {
         if (Boolean.TRUE.equals(newProxySettingsApplied)) {
            this.viewModel.getObcStatus(status -> this.handleObcStatus(status, false));
         }
      }).show());
   }

   private void showLoginFailedPopup() {
      this.uiExecutor.execute(() -> {
         BdPopupControl<Void> popup = this.popupProvider.getLoginErrorOccurred();
         popup.show();
      });
   }

   public void showCancelAndSignIn() {
      this.viewModel.customizeForIBD();
   }

   public void showOnlySignIn() {
      this.viewModel.customizeForSP();
   }

   @FXML
   public void signInAction(ActionEvent event) {
      LOGGER.info("Sign in button pressed");
      if (Objects.nonNull(this.viewModel.getLoginTask())) {
         LOGGER.info("Kill already concurrently running login task");
         this.viewModel.cancelLoginTaskAndSetToNull();
      }

      this.viewModel.getObcStatus(status -> this.handleObcStatus(status, true));
   }

   private void handleObcStatus(ObcStatus obcStatus, boolean loginIfObcAvailable) {
      switch (obcStatus) {
         case DOWN:
         case TIMEOUT_BUT_ONLINE:
         case SERVER_ERROR:
            this.showBoschServerDownPopup();
            break;
         case CLIENT_ERROR:
         case TIMEOUT_AND_OFFLINE:
            this.showProxySettingsPopup();
            break;
         default:
            this.onIsObcAvailableTaskSuccess(loginIfObcAvailable);
      }
   }

   private void onIsObcAvailableTaskSuccess(boolean loginIfObcAvailable) {
      LOGGER.debug("OBC is available.");
      if (loginIfObcAvailable) {
         this.viewModel.setLoginFailedCallback(this::showLoginFailedPopup);
         this.viewModel.login(this.chkRemainSignedIn.selectedProperty().get());
      }
   }

   @FXML
   public void closeForm(ActionEvent event) {
      this.viewModel.getCancelCallback().run();
   }

   @FXML
   public void informationIconMouseAction(MouseEvent event) {
      throw new UnsupportedOperationException("InformationIconAction not implemented!");
   }

   private void initializeControls() {
      this.txtDescription.setId("lblUserInformation");
      this.chkRemainSignedIn.setId("chkRemainSignedIn");
      this.btnCancel.setId("btnCancel");
      this.btnCancel.setOnAction(this::closeForm);
      this.btnSignIn.setId("btnSignIn");
      this.btnSignIn.setOnAction(this::signInAction);
      this.txtTitle.textProperty().bind(this.viewModel.getTextProperties().txtTitle());
      this.chkRemainSignedIn.labelTextProperty().bind(this.viewModel.getTextProperties().chbRemainSignedIn());
      this.btnSignIn.labelTextProperty().bind(this.viewModel.getTextProperties().btnSignIn());
      this.btnCancel.labelTextProperty().bind(this.viewModel.getTextProperties().btnCancel());
      this.txtDescription.visibleProperty().bind(this.txtDescriptionIfNoLicense.visibleProperty().not());
      this.txtDescription.managedProperty().bind(this.txtDescription.visibleProperty());
      this.txtDescription.textProperty().bind(this.viewModel.descriptionTextProperty());
      this.txtDescriptionIfNoLicense.visibleProperty().bind(this.btnCancel.visibleProperty().not());
      this.txtDescriptionIfNoLicense.managedProperty().bind(this.txtDescriptionIfNoLicense.visibleProperty());
      this.txtDescriptionIfNoLicense.textProperty().bind(this.viewModel.descriptionIfNoValidLicenseTextProperty());
      this.lnkPrivacyNote.textProperty().bind(this.viewModel.getHelpTextProperties().privacyNotesLink());
      this.lnkPrivacyNote.setOnAction(event -> this.viewModel.openPrivacyNotesAction().execute());
      this.btnCancel.visibleProperty().bindBidirectional(this.viewModel.visibilityCancelButtonProperty());
      this.btnCancel.managedProperty().bind(this.btnCancel.visibleProperty());
      this.btnSignIn.disableProperty().bindBidirectional(this.viewModel.loginButtonDisabledProperty());
   }
}
