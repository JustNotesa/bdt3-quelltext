package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.certificates;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.textflow.BdTextFlow;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewBase;
import javafx.geometry.Insets;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class CertificateRenewalView extends BdSimplePopupViewBase<CertificateRenewalViewModel> {
   public static final String CERTIFICATE_RENEWAL_VIEW = "certificateRenewalView";
   public static final String TXT_EXPIRATION_STATUS = "txtExpirationStatus";
   public static final String TXT_SIGN_IN_INSTRUCTION = "txtSignInInstruction";
   public static final String TXT_WARNING = "txtWarning";
   public static final String BTN_CLOSE = "btnClose";
   public static final String BTN_CONTINUE = "btnContinue";
   private static final String FONT_SIZE_STYLE_CLASS = "bd-font-size--16";

   @Override
   protected void extend() {
      this.viewModel.idProperty().set("certificateRenewalView");
      BdTextFlow expirationStatus = new BdTextFlow();
      expirationStatus.setId("txtExpirationStatus");
      expirationStatus.getStyleClass().add("bd-font-size--16");
      this.viewModel.expirationStatusTextFlowProperty().assign(expirationStatus);
      BdLabel signInInstruction = new BdLabel();
      signInInstruction.setId("txtSignInInstruction");
      signInInstruction.getStyleClass().add("bd-font-size--16");
      this.viewModel.signInInstructionLabelProperty().assign(signInInstruction);
      BdIconView warningIcon = new BdIconView(BdIcon.ALERT_WARNING_FILLED);
      warningIcon.getStyleClass().addAll("bd-font-size--24");
      BdLabel warningText = new BdLabel();
      warningText.setId("txtWarning");
      warningText.getStyleClass().add("bd-font-size--16");
      this.viewModel.warningLabelProperty().assign(warningText);
      HBox warningBox = new HBox(warningIcon, warningText);
      warningBox.setPadding(new Insets(10.0));
      warningBox.setSpacing(10.0);
      VBox vBox = new VBox(expirationStatus, signInInstruction, warningBox);
      vBox.setSpacing(20.0);
      this.contentRegionProperty().set(vBox);
      this.viewModel.closeButtonProperty().setId("btnClose");
      this.viewModel.continueButtonProperty().setId("btnContinue");
   }
}
