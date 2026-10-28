package com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile.changerequest;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleView;
import javafx.fxml.FXML;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ChangeRequestTileView extends BdModuleView<ChangeRequestTileViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ChangeRequestTileView.class);
   public static final String CHANGE_REQUEST_TILE_VIEW = "changeRequestTileView";
   public static final String TXT_TITLE = "txtTitle";
   public static final String TXT_CASE_NUMBER_LABEL = "txtCaseNumberLabel";
   public static final String BTN_LOAD_REQUEST = "btnLoadRequest";
   public static final String ICO_INFO = "icoInfo";
   public static final String TXT_INFO = "txtInfo";
   public static final String BTN_OK = "btnOk";
   @FXML
   private BdLabel txtTitle;
   @FXML
   private BdLabelText txtCaseNumberLabel;
   @FXML
   private BdButton btnLoadRequest;
   @FXML
   private BdIconView icoInfo;
   @FXML
   private BdText txtInfo;

   @Override
   protected void doInitialize() {
      this.bindTexts();
      this.bindControls();
      this.configureControls();
      this.registerButtonActions();
   }

   private void bindTexts() {
      this.txtTitle.textProperty().bind(this.viewModel.textProperties().changeRequest());
      this.txtInfo.textProperty().bind(this.viewModel.textProperties().config());
   }

   private void bindControls() {
      this.viewModel.caseNumberLabelTextProperty().assign(this.txtCaseNumberLabel);
      this.viewModel.downloadButtonProperty().assign(this.btnLoadRequest);
   }

   private void configureControls() {
      this.txtCaseNumberLabel.setBackgroundType(BdBackgroundType.SECONDARY);
   }

   private void registerButtonActions() {
      this.btnLoadRequest.setOnAction(event -> {
         LOGGER.info("Load request button clicked");
         this.viewModel.onLoadRequestButtonClicked();
         this.txtCaseNumberLabel.requestFocus();
      });
   }
}
