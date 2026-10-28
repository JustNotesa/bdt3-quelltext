package com.bosch.ebike.diagnostic.bdp.ui.view.remoteconfigurationchange.ticketdetailsintegration;

import com.bosch.ebike.diagnostic.base.domain.framework.util.CollectionUtils;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdTilesPane;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.actionbar.ActionBarControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.actionbar.ActionBarView;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.abs.AbsTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.abs.AbsTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunit.DriveUnitTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunit.DriveUnitTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ebikesupportmode.DriveUnitSupportModeTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ebikesupportmode.DriveUnitSupportModeTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.general.oem.GeneralOemTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.general.oem.GeneralOemTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.light.LightTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.light.LightTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.production.data.ProductionDataTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.production.data.ProductionDataTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.remotesupportmode.RemoteSupportModeTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.remotesupportmode.RemoteSupportModeTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.system.SystemTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.system.SystemTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.remoteconfigurationchange.ticketinformation.RequestDetailsTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.remoteconfigurationchange.ticketinformation.RequestDetailsTileViewModel;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.beans.InvalidationListener;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.ListProperty;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javax.inject.Inject;

public class TicketDetailsIntegrationView extends BdModuleView<TicketDetailsIntegrationViewModel> {
   public static final String TICKET_DETAILS_INTEGRATION_VIEW = "ticketDetailsIntegrationView";
   public static final String CO_ERROR = "coError";
   public static final String TXT_TICKET_NUMBER_REQUEST = "txtTicketNumberRequest";
   public static final String TILE_PANE = "tilePane";
   public static final String ACTION_BAR_BOX = "actionBarBox";
   public static final String BTN_CLOSE = "btnClose";
   public static final String BTN_UPLOAD_CHANGES = "btnUploadChanges";
   public static final String BTN_CHOOSE_CONFIG = "btnChooseConfig";
   public static final String BTN_REJECT_REQUEST = "btnRejectRequest";
   public static final String BTN_DISCARD_CHANGES = "btnDiscardChanges";
   @Inject
   private BdFluentViewLoader bdFxmlViewLoader;
   @FXML
   private BdCallout coError;
   @FXML
   private BdCallout coWarning;
   @FXML
   private BdText txtTicketNumberRequest;
   @FXML
   private BdTilesPane tilePane;
   @FXML
   private VBox actionBarBox;
   private StringExpression lastIssueText;

   @Override
   protected void doInitialize() {
      this.initializeActionBar();
      this.initializeTitleText();
      this.initializeCallout(this.coError, this.viewModel.bikeCompatibilityErrorsProperty());
      this.initializeCallout(this.coWarning, this.viewModel.bikeCompatibilityWarningsProperty());
      this.initializeRequestDetailsTileView();
      this.initializeProductionDataTileView();
      this.initializeGeneralOEM();
      this.initializeDriveUnit();
      this.initializeLightConfiguration();
      this.initializeSystemConfiguration();
      this.initializeAbs();
      this.initializeSupportModeTiles();
   }

   private void initializeActionBar() {
      ViewTuple<ActionBarView, ActionBarControl> actionBarViewTuple = this.bdFxmlViewLoader
         .load(ActionBarView.class, this.getViewModel().getActionBarControl());
      BdButton btnClose = new BdButton();
      this.viewModel.getCloseButton().assign(btnClose);
      BdButton uploadChanges = new BdButton();
      this.viewModel.getUploadChangesButton().assign(uploadChanges);
      BdButton chooseConfig = new BdButton();
      this.viewModel.getChooseConfigButton().assign(chooseConfig);
      BdButton rejectRequest = new BdButton();
      this.viewModel.getRejectRequestButton().assign(rejectRequest);
      BdButton discardChanges = new BdButton();
      this.viewModel.getDiscardChangesButton().assign(discardChanges);
      this.actionBarBox.getChildren().clear();
      actionBarViewTuple.getViewModel().addAllCollapsibleChildren(uploadChanges, chooseConfig, rejectRequest, discardChanges);
      actionBarViewTuple.getViewModel().setServiceIntervalManagedAndVisible(false);
      this.actionBarBox.getChildren().addAll(btnClose, actionBarViewTuple.getView());
   }

   private void initializeTitleText() {
      this.updateTitleText();
      this.viewModel.changeRequestIdProperty().addListener((observable, oldValue, newValue) -> this.updateTitleText());
   }

   private void initializeCallout(BdCallout callout, ListProperty<StringExpression> issuesProperty) {
      BooleanBinding calloutVisible = issuesProperty.emptyProperty().not();
      callout.visibleProperty().bind(calloutVisible);
      callout.managedProperty().bind(calloutVisible);
      StringBinding newline = Bindings.createStringBinding(() -> "\n");
      issuesProperty.get().addListener((InvalidationListener)observable -> {
         StringExpression concat = Bindings.concat(CollectionUtils.intercalate(issuesProperty.get(), newline).toArray(StringExpression[]::new));
         this.lastIssueText = concat;
         callout.labelTextProperty().bind(concat);
      });
   }

   private void updateTitleText() {
      String text = this.viewModel.textProperties().changeRequestId().get() + " " + this.viewModel.changeRequestIdProperty().get();
      this.txtTicketNumberRequest.textProperty().set(text);
   }

   private void initializeRequestDetailsTileView() {
      ViewTuple<RequestDetailsTileView, RequestDetailsTileViewModel> viewTuple = this.bdFxmlViewLoader
         .load(RequestDetailsTileView.class, this.viewModel.requestDetailsTileViewModel());
      this.tilePane.add(viewTuple.getView(), 1);
   }

   private void initializeProductionDataTileView() {
      ViewTuple<ProductionDataTileView, ProductionDataTileViewModel> viewTuple = this.bdFxmlViewLoader
         .load(ProductionDataTileView.class, this.viewModel.productionDataTileViewModel());
      this.tilePane.add(viewTuple.getView(), 1);
   }

   private void initializeGeneralOEM() {
      ViewTuple<GeneralOemTileView, GeneralOemTileViewModel> tuple = this.bdFxmlViewLoader
         .load(GeneralOemTileView.class, this.viewModel.generalOemTileViewModel());
      this.tilePane.add(tuple.getView(), 2);
   }

   private void initializeDriveUnit() {
      ViewTuple<DriveUnitTileView, DriveUnitTileViewModel> tuple = this.bdFxmlViewLoader.load(DriveUnitTileView.class, this.viewModel.driveUnitTileViewModel());
      this.tilePane.add(tuple.getView(), 1);
   }

   private void initializeAbs() {
      ViewTuple<AbsTileView, AbsTileViewModel> tuple = this.bdFxmlViewLoader.load(AbsTileView.class, this.viewModel.absTileViewModel());
      this.tilePane.add(tuple.getView(), 1);
   }

   private void initializeSystemConfiguration() {
      ViewTuple<SystemTileView, SystemTileViewModel> tuple = this.bdFxmlViewLoader.load(SystemTileView.class, this.viewModel.systemTileViewModel());
      this.tilePane.add(tuple.getView(), 1);
   }

   private void initializeLightConfiguration() {
      ViewTuple<LightTileView, LightTileViewModel> tuple = this.bdFxmlViewLoader.load(LightTileView.class, this.viewModel.lightTileViewModel());
      this.tilePane.add(tuple.getView(), 1);
   }

   private void initializeSupportModeTiles() {
      ViewTuple<DriveUnitSupportModeTileView, DriveUnitSupportModeTileViewModel> eBikeViewTuple = this.bdFxmlViewLoader
         .load(DriveUnitSupportModeTileView.class, this.viewModel.eBikeSupportModeTileViewModel());
      ViewTuple<RemoteSupportModeTileView, RemoteSupportModeTileViewModel> remoteViewTuple = this.bdFxmlViewLoader
         .load(RemoteSupportModeTileView.class, this.viewModel.remoteSupportModeTileViewModel());
      this.tilePane.add(eBikeViewTuple.getView(), 2);
      this.tilePane.add(remoteViewTuple.getView(), 1);
   }
}
