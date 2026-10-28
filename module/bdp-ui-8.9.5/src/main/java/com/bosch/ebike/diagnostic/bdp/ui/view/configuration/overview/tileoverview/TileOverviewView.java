package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.tileoverview;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdswitchbutton.BdSwitchButton;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdTilesPane;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcher;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.bikeconnected.BikeConnectedView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.bikeconnected.BikeConnectedViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.abs.AbsTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.abs.AbsTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ble.BleTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ble.BleTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunit.DriveUnitTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunit.DriveUnitTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ebikesupportmode.DriveUnitSupportModeTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ebikesupportmode.DriveUnitSupportModeTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.general.oem.GeneralOemTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.general.oem.GeneralOemTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.light.LightTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.light.LightTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.remotesupportmode.RemoteSupportModeTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.remotesupportmode.RemoteSupportModeTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.system.SystemTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.system.SystemTileViewModel;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.stream.Collectors;
import javafx.beans.InvalidationListener;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.ListProperty;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.apache.commons.lang3.tuple.Pair;

public class TileOverviewView extends BdView<TileOverviewViewModel> {
   @FXML
   private VBox mainBox;
   @FXML
   private HBox headerBox;
   @FXML
   private VBox headerSubBox;
   @FXML
   private BdCallout coError;
   @FXML
   private BdCallout coPcTimeWarning;
   @FXML
   private BdCallout coWarning;
   @FXML
   private BdText txtComment;
   @FXML
   private BdText txtTitle;
   @FXML
   private BdText txtChangesDetected;
   @FXML
   private BdSwitchButton productionReleaseToggleBox;
   @FXML
   private BdTilesPane paneTiles;
   @Inject
   private UiThreadDispatcher<String> bikeCompatibilityIssueUpdater;
   @Inject
   private UiThreadDispatcher<String> bikeCompatibilityWarningUpdater;
   @Inject
   private BdFluentViewLoader bdFxmlViewLoader;
   public static final String ID_BIKE_CONNECTED = "bikeConnectedBox";

   @Override
   protected void doInitialize() {
      this.viewModel.pcTimeCalloutProperty().assign(this.coPcTimeWarning);
      this.initalizeCalloutWithList(this.viewModel.getBikeCompatibilityIssues(), this.coError, this.bikeCompatibilityIssueUpdater);
      this.initalizeCalloutWithList(this.viewModel.getBikeCompatibilityWarnings(), this.coWarning, this.bikeCompatibilityWarningUpdater);
      this.txtTitle.textProperty().bind(this.viewModel.titleTextProperty());
      this.txtChangesDetected.textProperty().bind(this.viewModel.changesDetectedTextProperty());
      this.txtChangesDetected.managedProperty().bind(this.txtChangesDetected.visibleProperty());
      this.txtChangesDetected
         .visibleProperty()
         .bind(this.viewModel.getWrapper().getModelWrapper().dirtyProperty().and(this.viewModel.limitedViewActiveProperty().not()));
      this.txtComment.visibleProperty().bind(this.viewModel.newConfigurationProperty());
      this.txtComment.managedProperty().bind(this.viewModel.newConfigurationProperty());
      this.txtComment.textProperty().bind(this.viewModel.commentTextProperty());
      this.initializeBikeConnectedBox();
      this.initializeProductionReleaseToggleBox();
      this.initializeTiles();
   }

   private void initializeProductionReleaseToggleBox() {
      this.productionReleaseToggleBox.setOffIcon(BdIcon.WATCH_OFF_DISABLED_LIGHT);
      this.productionReleaseToggleBox.setOnIcon(BdIcon.WATCH_ON);
      this.viewModel.getReleasedForProduction().assign(this.productionReleaseToggleBox);
   }

   private void initalizeCalloutWithList(ListProperty<StringExpression> listProperty, BdCallout bdCallout, UiThreadDispatcher<String> uiThreadDispatcher) {
      BooleanBinding calloutVisible = listProperty.emptyProperty().not();
      bdCallout.visibleProperty().bind(calloutVisible);
      bdCallout.managedProperty().bind(calloutVisible);
      uiThreadDispatcher.setCallback(it -> bdCallout.labelTextProperty().set(it));
      // Bytecode: ListProperty.addListener(InvalidationListener)
      listProperty.addListener(
         (InvalidationListener) observable -> uiThreadDispatcher.callOnThread(listProperty.stream().map(StringExpression::getValue).collect(Collectors.joining("\n")))
      );
   }

   private void initializeBikeConnectedBox() {
      ViewTuple<BikeConnectedView, BikeConnectedViewModel> bikeConnectedTuple = this.bdFxmlViewLoader.load(BikeConnectedView.class);
      bikeConnectedTuple.getView().setId("bikeConnectedBox");
      this.headerSubBox.getChildren().add(0, bikeConnectedTuple.getView());
      this.getViewModel().getSubModels().add(bikeConnectedTuple.getViewModel());
   }

   private void initializeTiles() {
      Parent generalTile = this.generateGeneralTile();
      this.paneTiles.add(generalTile, 2);
      Parent driveUnitTile = this.generateDriveUnitTile();
      this.paneTiles.add(driveUnitTile, 1);
      Parent lightTile = this.generateLightTile();
      this.paneTiles.add(lightTile, 1);
      Parent systemTile = this.generateSystemTile();
      this.paneTiles.add(systemTile, 1);
      Parent absTile = this.generateAbsTile();
      this.paneTiles.add(absTile, 1);
      Pair<Parent, Parent> supportModeTilesPair = this.generateSupportModeTiles();
      this.paneTiles.add(supportModeTilesPair.getLeft(), 2);
      this.paneTiles.add(supportModeTilesPair.getRight(), 1);
      Parent bleTile = this.generateBleTile();
      this.paneTiles.add(bleTile, 1);
   }

   private Parent generateGeneralTile() {
      ViewTuple<GeneralOemTileView, GeneralOemTileViewModel> viewTuple = this.bdFxmlViewLoader.load(GeneralOemTileView.class);
      this.viewModel.setGeneralOemTileHolder(viewTuple.getViewModel());
      return viewTuple.getView();
   }

   private Parent generateDriveUnitTile() {
      ViewTuple<DriveUnitTileView, DriveUnitTileViewModel> viewTuple = this.bdFxmlViewLoader.load(DriveUnitTileView.class);
      this.viewModel.setDriveUnitTileHolder(viewTuple.getViewModel());
      return viewTuple.getView();
   }

   private Parent generateLightTile() {
      ViewTuple<LightTileView, LightTileViewModel> viewTuple = this.bdFxmlViewLoader.load(LightTileView.class);
      this.viewModel.setLightTileHolder(viewTuple.getViewModel());
      return viewTuple.getView();
   }

   private Parent generateSystemTile() {
      ViewTuple<SystemTileView, SystemTileViewModel> viewTuple = this.bdFxmlViewLoader.load(SystemTileView.class);
      this.viewModel.setSystemTileHolder(viewTuple.getViewModel());
      return viewTuple.getView();
   }

   private Parent generateAbsTile() {
      ViewTuple<AbsTileView, AbsTileViewModel> viewTuple = this.bdFxmlViewLoader.load(AbsTileView.class);
      this.viewModel.setAbsTileHolder(viewTuple.getViewModel());
      return viewTuple.getView();
   }

   private Pair<Parent, Parent> generateSupportModeTiles() {
      ViewTuple<DriveUnitSupportModeTileView, DriveUnitSupportModeTileViewModel> eBikeViewTuple = this.bdFxmlViewLoader
         .load(DriveUnitSupportModeTileView.class);
      ViewTuple<RemoteSupportModeTileView, RemoteSupportModeTileViewModel> remoteViewTuple = this.bdFxmlViewLoader.load(RemoteSupportModeTileView.class);
      this.viewModel.setSupportModeTileHolder(eBikeViewTuple.getViewModel(), remoteViewTuple.getViewModel());
      return Pair.of(eBikeViewTuple.getView(), remoteViewTuple.getView());
   }

   private Parent generateBleTile() {
      ViewTuple<BleTileView, BleTileViewModel> viewTuple = this.bdFxmlViewLoader.load(BleTileView.class);
      this.viewModel.setBleTileHolderAndVisibility(viewTuple);
      return viewTuple.getView();
   }
}
