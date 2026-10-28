package com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes.bes3;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdUpdateReleaseSetBes3;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.badge.BdBadge;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdTilesPane;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDown;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistMode;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunitassistmodes.ActiveAssistModeTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunitassistmodes.ActiveAssistModeTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunitassistmodes.CustomizedAssistModeTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunitassistmodes.CustomizedAssistModeTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunitassistmodes.DriveUnitAssistModeTextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunitassistmodes.InstalledAssistModeTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunitassistmodes.InstalledAssistModeTileViewModel;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

public class Bes3AssistModeDetailsView extends BdView<Bes3AssistModeDetailsViewModel> {
   public static final String TXT_BIKE_ASSIST_MODES_DETAILS_HEADER = "txtBikeAssistModesDetailsHeader";
   public static final String BD_TILES_PANE = "bdTilesPane";
   public static final String TXT_ADDITIONAL_ASSISTMODES = "txtAdditionalAssistModes";
   public static final String TXT_ADDITIONAL_ASSISTMODESHINT = "txtAdditionalAssistModesHint";
   public static final String TXT_INSTALLED_ASSISTMODES = "txtInstalledAssistModes";
   public static final String TXT_NO_INSTALLEDASSISTMODES_AVAILABLE = "txtNoInstalledAssistModesAvailable";
   public static final String TXT_NO_ADDITIONAL_MODIAVAILABLE = "txtNoAdditionalModiAvailable";
   public static final String PAN_AVAILABLE_ASSISTMODES = "panAvailableAssistModes";
   public static final String PAN_INSTALLED_ASSISTMODES = "panInstalledAssistModes";
   public static final String TXT_AVAILABLE_ASSISTMODES = "txtAvailableAssistModes";
   public static final String BTN_TRANSFERTOBIKER = "btnTransferToBiker";
   public static final String TXT_NOINSTALLED_ASSISTMODESAVAILABLE = "txtNoInstalledAssistModesAvailable";
   public static final String TBL_REMOVABLEASSISTMODES = "tblRemovableAssistModes";
   public static final String TBL_OBCAVAILABLE_ASSISTMODES = "tblAdditionalOBCAvailableAssistModes";
   public static final String BD_CALLOUT_WARNING_CLOUD_NOT_REACHABLE = "warningCloudNotReachable";
   public static final String BD_CALLOUT_WARNING_MAX_ASSIST_MODES_EXCEEDED = "warningMaxAssistModesExceeded";
   @FXML
   private BdText txtBikeAssistModesDetailsHeader;
   @FXML
   private BdDropDown<IbdUpdateReleaseSetBes3> drpReleaseSetChooser;
   @FXML
   private BdTilesPane bdTilesPane;
   @FXML
   private BdText txtAdditionalAssistModes;
   @FXML
   private BdBadge badgeInstallableAssistModes;
   @FXML
   private BdText txtAdditionalAssistModesHint;
   @FXML
   private BdText txtInstalledAssistModes;
   @FXML
   private BdText txtNoInstalledAssistModesAvailable;
   @FXML
   private BdText txtNoAdditionalModiAvailable;
   @FXML
   StackPane panAvailableAssistModes;
   @FXML
   StackPane panInstalledAssistModes;
   @FXML
   private BdText txtAvailableAssistModes;
   @FXML
   private BdButton btnTransferToBiker;
   @Inject
   private BdFluentViewLoader fxmlViewLoader;
   @Inject
   private BdPropertiesFactory propertiesFactory;
   @FXML
   private HBox hintNoInstalledAssistModesAvailable;
   @FXML
   private HBox hintNoAdditionalModiAvailable;
   @Inject
   private Bes3AssistModesTable tblRemovableAssistModes;
   @Inject
   private Bes3AssistModesTable tblAdditionalOBCAvailableAssistModes;
   @FXML
   private BdCallout warningCloudNotReachable;
   @FXML
   private BdCallout warningMaxAssistModesExceeded;

   @Override
   protected void doInitialize() {
      this.tblRemovableAssistModes.alignColumns(this.tblAdditionalOBCAvailableAssistModes);
      DriveUnitAssistModeTextProperties viewModelProps = this.viewModel.getProps();
      this.txtBikeAssistModesDetailsHeader.textProperty().bind(viewModelProps.header());
      this.txtAdditionalAssistModes.textProperty().bind(viewModelProps.additionalSupportModi());
      this.txtAdditionalAssistModesHint.textProperty().bind(this.viewModel.getTxtAdditionalAssistModesHint());
      this.txtInstalledAssistModes.textProperty().bind(viewModelProps.installedModi());
      this.txtNoInstalledAssistModesAvailable.textProperty().bind(viewModelProps.noInstalledModiAvailable());
      this.txtNoAdditionalModiAvailable.textProperty().bind(viewModelProps.noAdditionalModiAvailable());
      this.txtAvailableAssistModes.textProperty().bind(viewModelProps.notInstalledModi());
      this.getViewModel().getInstallableAssistModesBadge().assign(this.badgeInstallableAssistModes);
      this.loadSupportModeTiles();
      this.initInstalledAdditionalSupportModiTable();
      this.initOBCAvailableAdditionalSupportModiTable();
      this.hintNoInstalledAssistModesAvailable.visibleProperty().bind(this.viewModel.showBikeRemovableAssistModesTableProperty().not());
      this.hintNoInstalledAssistModesAvailable.managedProperty().bind(this.viewModel.showBikeRemovableAssistModesTableProperty().not());
      this.hintNoAdditionalModiAvailable.visibleProperty().bind(this.viewModel.showHintNoAdditionalModiAvailableProperty());
      this.hintNoAdditionalModiAvailable.managedProperty().bind(this.viewModel.showHintNoAdditionalModiAvailableProperty());
      this.initButtons();
      this.initWarnings();
      this.viewModel.availableReleaseSetsDropDownProperty().assign(this.drpReleaseSetChooser);
   }

   private void loadSupportModeTiles() {
      ViewTuple<InstalledAssistModeTileView, InstalledAssistModeTileViewModel> installedSupportModeTileViewModelViewTuple = this.fxmlViewLoader
         .load(InstalledAssistModeTileView.class);
      if (installedSupportModeTileViewModelViewTuple != null) {
         this.addTileToView(installedSupportModeTileViewModelViewTuple.getView(), true);
      }

      ViewTuple<ActiveAssistModeTileView, ActiveAssistModeTileViewModel> activeSupportModeTileViewModelViewTuple = this.fxmlViewLoader
         .load(ActiveAssistModeTileView.class);
      if (activeSupportModeTileViewModelViewTuple != null) {
         this.addTileToView(activeSupportModeTileViewModelViewTuple.getView(), false);
      }

      ViewTuple<CustomizedAssistModeTileView, CustomizedAssistModeTileViewModel> customizedSupportModeTileViewModelViewTuple = this.fxmlViewLoader
         .load(CustomizedAssistModeTileView.class);
      if (customizedSupportModeTileViewModelViewTuple != null) {
         this.addTileToView(customizedSupportModeTileViewModelViewTuple.getView(), false);
      }
   }

   private void addTileToView(Parent node, boolean shouldVisible) {
      node.visibleProperty().set(shouldVisible);
      this.bdTilesPane.add(node, 1);
   }

   private void initInstalledAdditionalSupportModiTable() {
      this.panInstalledAssistModes.visibleProperty().bind(this.viewModel.showBikeRemovableAssistModesTableProperty());
      this.panInstalledAssistModes.managedProperty().bind(this.viewModel.showBikeRemovableAssistModesTableProperty());
      this.tblRemovableAssistModes.setId("tblRemovableAssistModes");
      this.tblRemovableAssistModes.setColumnActionCheckBoxTxt(this.viewModel.getSupportModeTableTexts().deinstall());
      ListenerHandle.<AssistMode>createReadableFor(
            this.viewModel.getBikeRemovableAssistModes(), () -> this.tblRemovableAssistModes.getItems().setAll(this.viewModel.getBikeRemovableAssistModes())
         )
         .readAndSubscribe();
      ListenerHandle.<AssistMode>createReadableFor(
            this.tblRemovableAssistModes.selectedItems(), () -> this.viewModel.setSelectedAssistModeItemsRemove(this.tblRemovableAssistModes.selectedItems())
         )
         .readAndSubscribe();
      this.panInstalledAssistModes.getChildren().add(this.tblRemovableAssistModes);
   }

   private void initOBCAvailableAdditionalSupportModiTable() {
      this.panAvailableAssistModes.visibleProperty().bind(this.viewModel.showInstallableAssistModesTableProperty());
      this.panAvailableAssistModes.managedProperty().bind(this.viewModel.showInstallableAssistModesTableProperty());
      this.tblAdditionalOBCAvailableAssistModes.setId("tblAdditionalOBCAvailableAssistModes");
      this.tblAdditionalOBCAvailableAssistModes.setColumnActionCheckBoxTxt(this.viewModel.getSupportModeTableTexts().install());
      ListenerHandle.<AssistMode>createReadableFor(
            this.viewModel.getInstallableAssistModesFromObc(),
            () -> this.tblAdditionalOBCAvailableAssistModes.getItems().setAll(this.viewModel.getInstallableAssistModesFromObc())
         )
         .readAndSubscribe();
      ListenerHandle.<AssistMode>createReadableFor(
            this.tblAdditionalOBCAvailableAssistModes.selectedItems(),
            () -> this.viewModel.setSelectedAssistModeItemsInstall(this.tblAdditionalOBCAvailableAssistModes.selectedItems())
         )
         .readAndSubscribe();
      this.panAvailableAssistModes.getChildren().add(this.tblAdditionalOBCAvailableAssistModes);
   }

   private void initButtons() {
      this.getViewModel().getTransferToBikeButtonProperty().assign(this.btnTransferToBiker);
   }

   private void initWarnings() {
      this.getViewModel().getWarningMaxAssistModesExceededProperty().assign(this.warningMaxAssistModesExceeded);
      this.getViewModel().getWarningCloudNotreachableProperty().assign(this.warningCloudNotReachable);
   }
}
