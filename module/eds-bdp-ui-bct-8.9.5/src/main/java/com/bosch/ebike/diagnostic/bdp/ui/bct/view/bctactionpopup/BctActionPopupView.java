package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactionpopup;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBar;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javax.inject.Inject;

public class BctActionPopupView extends BdView<BctActionPopupViewModel> {
   public static final String BCT_ACTION_POPUP_VIEW = "bctActionPopupView";
   public static final String BCT_ACTION_POPUP_TITLE = "bctActionPopupTitle";
   public static final String BCT_ACTION_POPUP_BTN_CLOSE = "bctActionPopupButtonClose";
   public static final String BCT_ACTION_POPUP_BTN_CANCEL = "bctActionPopupButtonCancel";
   @FXML
   private BdIconView icoBctActionPopup;
   @FXML
   private BdLabel lblPopupTitle;
   @FXML
   private BdProgressBar progressBar;
   @FXML
   private BdButton btnClose;
   @FXML
   private BdButton btnCancel;
   @FXML
   private BdLabel lblRemainingTime;
   @FXML
   private StackPane calloutsPane;
   @FXML
   private AnchorPane bctActionPopupView;
   @Inject
   private SharedProperties sharedProperties;
   @InjectTexts
   private BctOverviewTexts bctOverviewTexts;

   @Override
   protected void doInitialize() {
      this.bctActionPopupView.idProperty().set("bctActionPopupView");
      this.lblPopupTitle.idProperty().set("bctActionPopupTitle");
      this.btnClose.idProperty().set("bctActionPopupButtonClose");
      this.btnCancel.idProperty().set("bctActionPopupButtonCancel");
      this.bindText();
      this.bindControlProperties();
      ListenerHandle.createReadableFor(this.viewModel.getBctActionCalloutProperties(), this::createBctActionCallouts).readAndSubscribe();
   }

   private void createBctActionCallouts() {
      VBox vboxCallouts = new VBox();
      vboxCallouts.setSpacing(8.0);
      this.calloutsPane.getChildren().clear();
      vboxCallouts.getChildren().clear();
      List<BdCallout> bctActionCallouts = this.viewModel.getBctActionCalloutProperties().stream().map(bdCalloutProperty -> {
         BdCallout callout = new BdCallout();
         bdCalloutProperty.assign(callout);
         return callout;
      }).toList();
      vboxCallouts.getChildren().addAll(bctActionCallouts);
      this.calloutsPane.getChildren().addAll(vboxCallouts);
   }

   private void bindText() {
      this.viewModel.getPopupTitleProperty().assign(this.lblPopupTitle);
      this.viewModel.getTitleIconProperty().assign(this.icoBctActionPopup);
      this.btnClose.labelTextProperty().bind(this.sharedProperties.getTextProperty().close());
      this.btnCancel.iconProperty().set(BdIcon.STOP_FRAME);
   }

   private void bindControlProperties() {
      this.viewModel.progressBarProperty().assign(this.progressBar);
      this.viewModel.closeButtonProperty().assign(this.btnClose);
      this.viewModel.cancelButtonProperty().assign(this.btnCancel);
      this.viewModel.getLblRemainingTimeProperty().assign(this.lblRemainingTime);
   }
}
