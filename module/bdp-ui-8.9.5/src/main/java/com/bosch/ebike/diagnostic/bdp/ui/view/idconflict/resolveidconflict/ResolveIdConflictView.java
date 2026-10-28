package com.bosch.ebike.diagnostic.bdp.ui.view.idconflict.resolveidconflict;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBar;
import com.bosch.ebike.diagnostic.bdp.ui.view.idconflict.ResolveIdConflictText;
import javafx.fxml.FXML;

public class ResolveIdConflictView extends BdView<ResolveIdConflictViewModel> {
   public static final String RESOLVE_CONFLICT_VIEW = "resolveConflictView";
   public static final String PROGRESS_BAR = "progressBar";
   public static final String BTN_CLOSE = "btnClose";
   public static final String BOX_ID_CONFLICT_WARNING_DISCONNECTION_CONTAINER = "boxIdConflictWarningDisconnectionContainer";
   public static final String CO_ID_CONFLICT_WARNING_DISCONNECTION = "coIdConflictWarningDisconnection";
   public static final String CO_ID_CONFLICT_WARNING_RECOVER_SERVICE_BOOKS = "coWarningRecoverServiceBooks";
   public static final String CO_ID_CONFLICT_INFO_ID_CHANGE_AND_SERVICE_BOOK_TRANSFER = "coInfoIdChangeAndServiceBookTransfer";
   public static final String CO_ID_CONFLICT_INFO_ID_CHANGE_AND_SERVICE_BOOK_DEACTIVATION = "coInfoIdChangeAndServiceBookDeactivation";
   public static final String CO_ID_CONFLICT_RESOLVE_SUCCESS = "coInfoCompletion";
   public static final String CO_ID_CONFLICT_RESOLVE_FAILURE = "coInfoFailure";
   @FXML
   private BdProgressBar progressBar;
   @FXML
   private BdButton btnClose;
   @FXML
   public BdCallout coInfoIdChangeAndServiceBookTransfer;
   @FXML
   public BdCallout coInfoIdChangeAndServiceBookDeactivation;
   @FXML
   public BdCallout coIdConflictWarningDisconnection;
   @FXML
   public BdCallout coWarningRecoverServiceBooks;
   @FXML
   public BdCallout coInfoCompletion;
   @FXML
   public BdCallout coInfoFailure;

   @Override
   protected void doInitialize() {
      this.initProgressBar();
      this.initOnDoneControls();
   }

   private void initProgressBar() {
      this.viewModel.progressBarProperty().assign(this.progressBar);
   }

   private void initOnDoneControls() {
      ResolveIdConflictText properties = this.viewModel.getTextProperties();
      this.viewModel.infoIdChangeAndServiceBookTransfer().assign(this.coInfoIdChangeAndServiceBookTransfer);
      this.viewModel.infoIdChangeAndServiceBookDeactivation().assign(this.coInfoIdChangeAndServiceBookDeactivation);
      this.viewModel.warningDisconnection().assign(this.coIdConflictWarningDisconnection);
      this.viewModel.warningDeactivatedServiceBooks().assign(this.coWarningRecoverServiceBooks);
      this.viewModel.infoCompletion().assign(this.coInfoCompletion);
      this.viewModel.errorFailure().assign(this.coInfoFailure);
      this.btnClose.labelTextProperty().bind(properties.buttonClose());
      this.btnClose.setOnAction(e -> this.viewModel.onClose());
      this.btnClose.visibleProperty().bind(this.viewModel.isDone());
      this.btnClose.managedProperty().bind(this.viewModel.isDone());
   }
}
