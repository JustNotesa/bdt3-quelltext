package com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile.teamviewer;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.BdControlPropertyBinder;
import javafx.fxml.FXML;

public class TeamViewerSupportTileView extends BdView<TeamViewerSupportTileViewModel> {
   public static final String TEAMVIEVER_SUPPORT_TILE_VIEW = "TeamViewerSupportTileView";
   public static final String TXT_TITLE = "txtTitle";
   public static final String ICO_RUN_TEAMVIEWER = "icoRunTeamViewer";
   public static final String LNK_RUN_TEAMVIEWER = "lnkRunTeamViewer";
   public static final String BTN_OK = "btnOk";
   @FXML
   private BdLabel txtTitle;
   @FXML
   private BdIconView icoRunTeamViewer;
   @FXML
   private BdLink lnkRunTeamViewer;

   @Override
   protected void doInitialize() {
      this.bindTexts();
      this.bindControls();
   }

   private void bindTexts() {
      this.txtTitle.textProperty().bind(this.viewModel.textProperties().heading());
   }

   private void bindControls() {
      BdControlPropertyBinder.bind(this.lnkRunTeamViewer, this.viewModel.runTeamViewerLinkProperty());
      this.icoRunTeamViewer.setOnMouseClicked(event -> this.viewModel.onRunTeamViewerButtonCLicked());
      this.lnkRunTeamViewer.setOnAction(event -> this.viewModel.onRunTeamViewerButtonCLicked());
   }
}
