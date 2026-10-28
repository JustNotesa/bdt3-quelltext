package com.bosch.ebike.diagnostic.bdp.ui.view.license;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class LicensePopUpView extends BdView<LicensePopUpViewModel> {
   public static final String LICENSE_POPUP_VIEW = "licensePopupView";
   public static final String TXT_TITLE = "txtTitle";
   public static final String TXT_DESCRIPTION = "txtDescription";
   public static final String TXT_LINE_TWO = "txtLineTwo";
   public static final String TXT_FIELD_INPUT = "txtFieldInput";
   public static final String LST_REASONS = "lstReasons";
   public static final String TXT_REASON_ONE = "txtReasonOne";
   public static final String TXT_REASON_TWO = "txtReasonTwo";
   public static final String TXT_INFO = "txtInfo";
   public static final String LNK_INFO = "lnkInfo";
   public static final String BTN_SHUTDOWN = "btnShutdown";
   public static final String BTN_OK = "btnOk";
   public static final String BTN_LOGOUT = "btnLogout";
   @FXML
   private BdLabel txtTitle;
   @FXML
   private BdLabel txtDescription;
   @FXML
   private BdLabel txtLineTwo;
   @FXML
   private BdLabelText txtFieldInput;
   @FXML
   private VBox lstReasons;
   @FXML
   private BdLabel txtReasonOne;
   @FXML
   private BdLabel txtReasonTwo;
   @FXML
   private BdLabel txtInfo;
   @FXML
   private BdLink lnkInfo;
   @FXML
   private BdButton btnShutdown;
   @FXML
   private BdButton btnOk;
   @FXML
   private BdButton btnLogout;

   @Override
   protected void doInitialize() {
      this.initText();
      this.viewModel.deviceNameLabelProperty().assign(this.txtFieldInput);
      this.lstReasons.visibleProperty().bind(this.viewModel.deviceNameLabelProperty().visibleProperty().not());
      this.lstReasons.managedProperty().bind(this.lstReasons.visibleProperty());
      this.btnOk.disableProperty().bind(this.viewModel.btnOkDisabledProperty());
      this.btnOk.visibleProperty().bind(this.viewModel.deviceNameLabelProperty().visibleProperty());
      this.btnOk.managedProperty().bind(this.btnOk.visibleProperty());
      this.btnShutdown.managedProperty().bind(this.btnShutdown.visibleProperty());
      this.btnLogout.visibleProperty().bind(this.viewModel.deviceNameLabelProperty().visibleProperty().not());
      this.btnLogout.managedProperty().bind(this.btnLogout.visibleProperty());
      this.btnLogout.setIconRight(BdIcon.FORWARD_RIGHT);
      this.lnkInfo.setOnAction(e -> this.viewModel.openDealerPortal());
      this.btnShutdown.setOnAction(e -> this.viewModel.closeTool());
      this.btnLogout.setOnAction(e -> this.viewModel.logout());
      this.btnOk.setOnAction(e -> {
         String systemAlias = this.viewModel.deviceNameLabelProperty().textProperty().get();
         this.viewModel.updateSystemAlias(systemAlias);
      });
   }

   private void initText() {
      this.txtTitle.textProperty().bind(this.viewModel.title());
      this.txtDescription.textProperty().bind(this.viewModel.description());
      this.txtLineTwo.textProperty().bind(this.viewModel.subDescription());
      this.txtReasonOne.textProperty().bind(this.viewModel.reasonsList().get(0));
      this.txtReasonTwo.textProperty().bind(this.viewModel.reasonsList().get(1));
      this.lnkInfo.textProperty().bind(this.viewModel.infoLink());
      this.txtInfo.textProperty().bind(this.viewModel.info());
      this.btnOk.labelTextProperty().bind(this.viewModel.buttonCheckText());
      this.btnShutdown.labelTextProperty().bind(this.viewModel.buttonShutdownText());
      this.btnLogout.labelTextProperty().bind(this.viewModel.buttonLogoutText());
   }
}
