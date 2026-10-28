package com.bosch.ebike.diagnostic.bdp.ui.bct.view;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdScrollPane;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdTilesPane;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.bct.control.bct.BctOverviewTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.control.bct.BctTileView;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel.BctDetailsView;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel.BctDetailsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleView;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BctOverviewView extends BdModuleView<BctOverviewViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(BctOverviewView.class);
   public static final String BCT_DETAILS_TILE = "bctDetailsTile";
   public static final String BCT_BBP_DETAILS_TILE = "bctBbpDetailsTile";
   public static final String BCT_CAPACITY_TEST_TILE = "bctCapacityTestTile";
   public static final String BCT_WINTER_STORAGE_TILE = "bctWinterStorageTile";
   @FXML
   private BdStackPane bctOverviewViewPane;
   @FXML
   private BdTilesPane componentTilesPane;
   @FXML
   private BdStackPane componentDetails;
   @FXML
   private BdTilesPane actionTilesPane;
   @FXML
   private BdText txtComponentsHeader;
   @FXML
   private BdText txtActionsHeader;
   @FXML
   private BdScrollPane overviewScrollPane;
   @FXML
   private BdScrollPane detailsScrollPane;
   @FXML
   private BdButton btnClose;
   @Inject
   private BdFluentViewLoader viewLoader;
   @InjectTexts
   private TxtProperties sharedTexts;
   @InjectTexts
   private BctOverviewTexts bctOverviewTexts;

   @Override
   protected void doInitialize() {
      this.getViewModel().statusAreaManagedProperty().set(true);
      this.initActionBar();
      this.txtComponentsHeader.textProperty().bind(this.sharedTexts.components());
      this.txtActionsHeader.textProperty().bind(this.bctOverviewTexts.actions());
      ViewTuple<BctTileView, BctOverviewTileViewModel> bctTileViewTuple = this.addBctTile(this.viewModel.getBctViewModel(), "bctDetailsTile");
      ViewTuple<BctTileView, BctOverviewTileViewModel> bbpTileViewTuple = this.addBctTile(this.viewModel.getBbpViewModel(), "bctBbpDetailsTile");
      ViewTuple<BctTileView, BctOverviewTileViewModel> capacityTestTileViewTuple = this.addBctTile(
         this.viewModel.getCapacityTestViewModel(), "bctCapacityTestTile"
      );
      ViewTuple<BctTileView, BctOverviewTileViewModel> winterStorageTileViewTuple = this.addBctTile(
         this.viewModel.getWinterStorageViewModel(), "bctWinterStorageTile"
      );
      this.componentTilesPane.add(bctTileViewTuple.getView(), 1);
      this.componentTilesPane.add(bbpTileViewTuple.getView(), 1);
      this.actionTilesPane.add(capacityTestTileViewTuple.getView(), 1);
      this.actionTilesPane.add(winterStorageTileViewTuple.getView(), 1);
      ViewTuple<BctDetailsView, BctDetailsViewModel> bctDetailsViewTuple = this.viewLoader.load(BctDetailsView.class, this.viewModel.getBctDetailsViewModel());
      this.componentDetails.getChildren().add(bctDetailsViewTuple.getView());
      this.overviewScrollPane.managedProperty().bind(this.overviewScrollPane.visibleProperty());
      this.detailsScrollPane.visibleProperty().bind(this.overviewScrollPane.visibleProperty().not());
      this.detailsScrollPane.managedProperty().bind(this.detailsScrollPane.visibleProperty());
      this.viewModel.overviewVisibleProperty().bindBidirectional(this.overviewScrollPane.visibleProperty());
      this.btnClose.setOnAction(e -> {
         LOGGER.debug("Close button clicked");
         this.viewModel.onButtonClose();
      });
      ListenerHandle.<Boolean>createReadableFor(this.viewModel.overviewVisibleProperty(), newValue -> this.bctOverviewViewPane.requestFocus())
         .readAndSubscribe();
   }

   private void initActionBar() {
      this.getViewModel().getActionBarControl().clearCollapsibleChildren();
      this.getViewModel().getActionBarControl().setServiceIntervalManagedAndVisible(false);
      this.getViewModel().getActionBarControl().setManagedAndVisible(true);
      BdButton btnReinitBattery = this.initResetSavedDataButton();
      BdButton btnReloadBbpData = this.initReloadBbpDataButton();
      BdButton btnCreateServiceCaseButton = this.initCreateServiceCaseButton();
      BdButton btnUpdateServiceCaseButton = this.initUpdateServiceCaseButton();
      this.getViewModel()
         .getActionBarControl()
         .addAllCollapsibleChildren(List.of(btnReloadBbpData, btnReinitBattery, btnCreateServiceCaseButton, btnUpdateServiceCaseButton));
   }

   private BdButton initResetSavedDataButton() {
      BdButton btnReinitBattery = new BdButton();
      this.viewModel.getResetSavedDataButtonProperty().assign(btnReinitBattery);
      return btnReinitBattery;
   }

   private BdButton initReloadBbpDataButton() {
      BdButton btnReloadBbpData = new BdButton();
      this.viewModel.getReloadBbpDataButtonProperty().assign(btnReloadBbpData);
      return btnReloadBbpData;
   }

   private BdButton initCreateServiceCaseButton() {
      BdButton btnCreateServiceCase = new BdButton();
      this.viewModel.getCreateServiceCaseButtonProperty().assign(btnCreateServiceCase);
      return btnCreateServiceCase;
   }

   private BdButton initUpdateServiceCaseButton() {
      BdButton btnUpdateServiceCase = new BdButton();
      this.viewModel.getUpdateServiceCaseButtonProperty().assign(btnUpdateServiceCase);
      return btnUpdateServiceCase;
   }

   private ViewTuple<BctTileView, BctOverviewTileViewModel> addBctTile(BctOverviewTileViewModel componentTileViewModel, String nodeId) {
      ViewTuple<BctTileView, BctOverviewTileViewModel> bctTileTuple = this.viewLoader.load(BctTileView.class, componentTileViewModel);
      BctTileView bctTileView = bctTileTuple.getCodeBehind();
      bctTileView.getMainPane().idProperty().set(nodeId);
      Parent node = bctTileTuple.getView();
      node.setOnMouseClicked(mouseEvent -> {
         LOGGER.debug("Triggered '{}' tile (ID '{}')", bctTileView.getTxtTitle().getText(), nodeId);
         this.viewModel.onComponentSelected(componentTileViewModel.getBctDomainElement());
      });
      componentTileViewModel.load();
      return bctTileTuple;
   }
}
