package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactiontimeoutpopup;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;

public class BctActionTimeoutPopupView extends BdView<BctActionTimeoutPopupViewModel> {
   public static final String BCT_ACTION_TIMEOUT_POPUP_VIEW = "bctActionTimeoutPopupView";
   public static final String BCT_ACTION_TIMEOUT_POPUP_VIEW_TITLE = "bctActionTimeoutPopupLblTitle";
   @FXML
   private AnchorPane bctActionTimeoutPopup;
   @FXML
   private BdLabel lblRemainingTime;
   @FXML
   private BdLabel lblRemainingTimeUnit;
   @FXML
   private BdLabel lblTitle;
   @FXML
   private BdLabel lblDescription;
   @FXML
   private BdButton btnCancelNow;

   @Override
   protected void doInitialize() {
      this.bctActionTimeoutPopup.idProperty().set("bctActionTimeoutPopupView");
      this.lblTitle.idProperty().set("bctActionTimeoutPopupLblTitle");
      this.viewModel.getLblRemainingTimeProperty().assign(this.lblRemainingTime);
      this.viewModel.getLblRemainingTimeUnitProperty().assign(this.lblRemainingTimeUnit);
      this.viewModel.getLblTitleProperty().assign(this.lblTitle);
      this.viewModel.getLblDescriptionProperty().assign(this.lblDescription);
      this.viewModel.getBtnCancelNowProperty().assign(this.btnCancelNow);
   }
}
