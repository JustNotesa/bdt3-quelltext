package com.bosch.ebike.diagnostic.bdp.ui.view.startcenter;

import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.container.StartTilePane;
import com.bosch.ebike.diagnostic.base.ui.control.starttile.StartTile;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleView;
import java.util.List;
import javafx.fxml.FXML;

public class StartCenterView extends BdModuleView<StartCenterViewModel> {
   public static final String START_CENTER_ROOT = "startCenterRoot";
   public static final String PRODUCTION_TILE = "PRODUCTION";
   public static final String CONFIGURATION_TILE = "CONFIG_MANAGEMENT";
   public static final String DIAGNOSTIC_TILE = "DIAGNOSTIC";
   public static final String SERVICE_TILE = "SERVICE_REPORTS";
   public static final String CLOUD_SERVICES_TILE = "CLOUD_SERVICES";
   public static final String BCT_TILE = "BCT";
   public static final String CO_ID_CONFLICT = "coIdConflict";
   public static final String CO_LOG_ENTRY_WARNING = "coLogEntryWarning";
   public static final String CO_UPDATE_AVAILABLE = "coUpdateAvailable";
   @FXML
   private StartTilePane startCenterRoot;
   @FXML
   private BdCallout coIdConflict;
   @FXML
   private BdCallout coLogEntryWarning;
   @FXML
   private BdCallout coUpdateAvailable;
   protected StartTile configMgmtTile = new StartTile();
   protected StartTile diagnosticTile = new StartTile();
   protected StartTile productionTile = new StartTile();
   protected StartTile cloudServicesTile = new StartTile();
   protected StartTile serviceReportsTile = new StartTile();
   protected StartTile bctTile = new StartTile();

   @Override
   protected void doInitialize() {
      this.initializeStartTiles();
      this.initializeCallouts();
   }

   private void initializeCallouts() {
      this.viewModel.bdCalloutPropertyBikeIdConflict().assign(this.coIdConflict);
      this.viewModel.logEntryCalloutProperty().assign(this.coLogEntryWarning);
      this.viewModel.updateAvailableCalloutProperty().assign(this.coUpdateAvailable);
   }

   private void initializeStartTiles() {
      this.productionTile.setId("PRODUCTION");
      this.viewModel.getProductionTileStateManager().assign(this.productionTile);
      this.configMgmtTile.setId("CONFIG_MANAGEMENT");
      this.viewModel.getConfigMgmtTileStateManager().assign(this.configMgmtTile);
      this.diagnosticTile.setId("DIAGNOSTIC");
      this.viewModel.getDiagnosticTileStateManager().assign(this.diagnosticTile);
      this.serviceReportsTile.setId("SERVICE_REPORTS");
      this.viewModel.getServiceReportsTileStateManager().assign(this.serviceReportsTile);
      this.cloudServicesTile.setId("CLOUD_SERVICES");
      this.viewModel.getCloudServicesTileStateManager().assign(this.cloudServicesTile);
      this.bctTile.setId("BCT");
      this.viewModel.getBctTileStateManager().assign(this.bctTile);
      List.of(this.productionTile, this.configMgmtTile, this.diagnosticTile, this.serviceReportsTile, this.cloudServicesTile, this.bctTile)
         .forEach(startTile -> startTile.setOnAction(event -> this.viewModel.fireStartTileSelectedEvent(startTile.getId())));
      this.startCenterRoot.getChildren().add(this.productionTile);
      this.startCenterRoot.getChildren().add(this.configMgmtTile);
      this.startCenterRoot.getChildren().add(this.diagnosticTile);
      this.startCenterRoot.getChildren().add(this.serviceReportsTile);
      this.startCenterRoot.getChildren().add(this.cloudServicesTile);
      if (this.viewModel.isBctEnabled()) {
         this.startCenterRoot.getChildren().add(this.bctTile);
      }
   }
}
