package com.bosch.ebike.diagnostic.bdp.ui.view.checkupdate.request;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import javafx.fxml.FXML;

public class CheckUpdateRequestView extends BdView<CheckUpdateRequestViewModel> {
   public static final String CHECK_UPDATE_REQUEST_VIEW = "checkUpdateRequestView";
   public static final String TXT_HEADER = "txtHeader";
   public static final String TXT_DESCRIPTION = "txtDescription";
   public static final String TXT_TRANSACTION_ID = "txtTransactionId";
   public static final String BTN_ABORT = "btnAbort";
   public static final String BTN_SUBMIT = "btnSubmit";
   public static final String BTN_OK = "btnOk";
   public static final String SUBMIT_ATTACHMENT_TRANSFER_FAILED_VIEW = "submitAttachmentTransferFailedView";
   @FXML
   private BdText txtHeader;
   @FXML
   private BdText txtDescription;
   @FXML
   private BdLabelText txtTransactionId;
   @FXML
   private BdButton btnAbort;
   @FXML
   private BdButton btnSubmit;

   @Override
   protected void doInitialize() {
      this.bindUi();
      this.registerButtonActions();
   }

   private void bindUi() {
      this.txtHeader.textProperty().bind(this.viewModel.getTextProperties().title());
      this.txtDescription.textProperty().bind(this.viewModel.getTextProperties().description());
      this.viewModel.transactionIdProperty().assign(this.txtTransactionId);
      this.viewModel.abortButtonProperty().assign(this.btnAbort);
      this.viewModel.submitButtonProperty().assign(this.btnSubmit);
   }

   private void registerButtonActions() {
      this.btnAbort.setOnAction(event -> this.viewModel.onAbortButtonClicked());
      this.btnSubmit.setOnAction(event -> this.viewModel.onSubmitButtonClicked());
   }
}
