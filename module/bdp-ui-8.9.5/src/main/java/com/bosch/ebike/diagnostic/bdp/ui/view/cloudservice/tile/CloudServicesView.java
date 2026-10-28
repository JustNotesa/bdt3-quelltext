package com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdTilesPane;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleView;
import com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile.changerequest.ChangeRequestTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile.changerequest.ChangeRequestTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile.teamviewer.TeamViewerSupportTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile.teamviewer.TeamViewerSupportTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile.upload.ProductionDataUploadTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile.upload.ProductionDataUploadTileViewModel;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.fxml.FXML;

public class CloudServicesView extends BdModuleView<CloudServicesViewModel> {
   public static final String CLOUD_SERVICES_VIEW = "cloudServicesView";
   public static final String TXT_TITLE = "txtTitle";
   public static final String TILES_PANE = "tilesPane";
   @Inject
   private BdFluentViewLoader viewLoader;
   @Inject
   protected Settings settings;
   @FXML
   private BdText txtTitle;
   @FXML
   private BdTilesPane tilesPane;

   @Override
   protected void doInitialize() {
      this.initTitleText();
      this.addEmbeddedTiles();
   }

   private void addEmbeddedTiles() {
      ViewTuple<ChangeRequestTileView, ChangeRequestTileViewModel> changeRequestTileViewTuple = this.viewLoader
         .load(ChangeRequestTileView.class, this.viewModel.changeRequestTileViewModel());
      changeRequestTileViewTuple.getView().visibleProperty().bind(this.viewModel.mayReplyToRemoteConfigChangeRequests());
      changeRequestTileViewTuple.getView().managedProperty().bind(changeRequestTileViewTuple.getView().visibleProperty());
      this.tilesPane.add(changeRequestTileViewTuple.getView(), 1);
      ViewTuple<TeamViewerSupportTileView, TeamViewerSupportTileViewModel> teamViewerSupportTileViewTuple = this.viewLoader
         .load(TeamViewerSupportTileView.class, this.viewModel.teamViewerSupportTileViewModel());
      this.tilesPane.add(teamViewerSupportTileViewTuple.getView(), 1);
      Boolean showProductionDataUploadFeature = this.settings.get(Setting.ShowProductionDataUploadFeature);
      if (showProductionDataUploadFeature) {
         ViewTuple<ProductionDataUploadTileView, ProductionDataUploadTileViewModel> productionDataUploadTileViewTuple = this.viewLoader
            .load(ProductionDataUploadTileView.class, this.viewModel.productionDataUploadTileViewModel());
         this.tilesPane.add(productionDataUploadTileViewTuple.getView(), 1);
      }
   }

   private void initTitleText() {
      this.txtTitle.textProperty().bind(this.viewModel.textProperties().heading());
   }
}
