package com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration.workshopconfiguration;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdTilesPane;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunit.DriveUnitTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunit.DriveUnitTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ibd.common.CommonTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ibd.common.CommonTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.light.LightTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.light.LightTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.remotesupportmode.RemoteSupportModeTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.remotesupportmode.RemoteSupportModeTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.system.SystemTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.system.SystemTileViewModel;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.fxml.FXML;
import javafx.scene.Parent;

public class WorkshopConfigurationView extends BdView<WorkshopConfigurationViewModel> {
   public static final String WORKSHOP_CONFIGURATION_VIEW = "workshopConfigurationView";
   public static final String TXT_WORKSHOP_CONFIGURATION_HEADER = "txtWorkshopConfigurationHeader";
   public static final String TXT_WORKSHOP_CONFIGURATION_UNSAVED_CHANGES = "txtWorkshopConfigurationUnsavedChanges";
   public static final String BD_TILES_PANE = "bdTilesPane";
   @FXML
   private BdText txtWorkshopConfigurationHeader;
   @FXML
   private BdText txtWorkshopConfigurationUnsavedChanges;
   @FXML
   private BdTilesPane bdTilesPane;
   @Inject
   private BdFluentViewLoader fxmlViewLoader;

   @Override
   protected void doInitialize() {
      this.txtWorkshopConfigurationHeader.textProperty().bind(this.viewModel.getProps().headerText());
      this.txtWorkshopConfigurationUnsavedChanges.textProperty().bind(this.viewModel.getProps().unsavedChangesText());
      this.txtWorkshopConfigurationUnsavedChanges.visibleProperty().bind(this.viewModel.modelIsDirtyProperty());
      this.loadTiles();
      this.viewModel.setTilesToIbd();
      this.viewModel.bindTilesToProperties();
   }

   private void loadTiles() {
      this.loadCommonTile();
      this.loadDriveUnitTile();
      this.loadLightTile();
      this.loadSystemTile();
      this.loadSupportModeTiles();
   }

   private void loadLightTile() {
      ViewTuple<LightTileView, LightTileViewModel> tuple = this.fxmlViewLoader.load(LightTileView.class);
      this.viewModel.setLightTileViewModel(tuple.getViewModel());
      this.addTileToView(tuple.getView());
   }

   private void loadSystemTile() {
      ViewTuple<SystemTileView, SystemTileViewModel> tuple = this.fxmlViewLoader.load(SystemTileView.class);
      this.viewModel.setSystemTileViewModel(tuple.getViewModel());
      this.addTileToView(tuple.getView());
   }

   private void loadDriveUnitTile() {
      ViewTuple<DriveUnitTileView, DriveUnitTileViewModel> tuple = this.fxmlViewLoader.load(DriveUnitTileView.class);
      this.viewModel.setDriveUnitTileViewModel(tuple.getViewModel());
      this.addTileToView(tuple.getView());
   }

   private void loadCommonTile() {
      ViewTuple<CommonTileView, CommonTileViewModel> tuple = this.fxmlViewLoader.load(CommonTileView.class);
      this.viewModel.setCommonTileViewModel(tuple.getViewModel());
      this.addTileToView(tuple.getView());
   }

   private void loadSupportModeTiles() {
      ViewTuple<RemoteSupportModeTileView, RemoteSupportModeTileViewModel> remoteViewTuple = this.fxmlViewLoader.load(RemoteSupportModeTileView.class);
      this.viewModel.setSupportModeTileViewModels(remoteViewTuple.getViewModel());
      this.addTileToView(remoteViewTuple.getView());
   }

   private void addTileToView(Parent node) {
      this.bdTilesPane.add(node, 1);
   }
}
