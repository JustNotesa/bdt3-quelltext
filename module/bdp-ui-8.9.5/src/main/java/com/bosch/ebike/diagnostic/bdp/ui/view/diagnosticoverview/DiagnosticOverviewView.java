package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview;

import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdScrollPane;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdTilesPane;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleView;
import com.bosch.ebike.diagnostic.bdp.ui.control.componenttile2.ComponentTile2View;
import com.bosch.ebike.diagnostic.bdp.ui.control.componenttile2.ComponentTile2ViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.DiagnosticDetailsView;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.DiagnosticDetailsViewModel;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.binding.Bindings;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DiagnosticOverviewView extends BdModuleView<DiagnosticOverviewViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(DiagnosticOverviewView.class);
   @FXML
   private BdStackPane panDiagnosticOverview;
   @FXML
   private BdTilesPane boschComponentTilePane;
   private final List<BdViewModel> boschComponentTilePaneViewModels = new ArrayList<>();
   @FXML
   private BdScrollPane overviewPane;
   @FXML
   private VBox overviewVBox;
   @FXML
   private BdScrollPane detailsPane;
   @FXML
   private BdStackPane componentDetails;
   @FXML
   private BdButton btnClose;
   private BdButton btnFirmwareUpdate;
   private BdButton btnResetStatistics;
   private BdButton btnResetBikeLock;
   private BdButton btnResetManipulation;
   private BdButton btnCreateServiceCase;
   private BdButton btnManageBluetoothComponents;
   private BdButton btnEditServiceCase;
   private SystemOverviewTile systemOverviewTile = new SystemOverviewTile();
   @Inject
   private BdFluentViewLoader viewLoader;

   @Override
   protected void doInitialize() {
      this.getViewModel().getComponentTileViewModelList().addListener((ListChangeListener<ComponentTile2ViewModel>)obs -> this.createComponentTiles());
      this.getViewModel().enableModuleSwitchProperty().set(true);
      this.getViewModel().statusAreaManagedProperty().set(true);
      this.getViewModel().statusAreaVisibleProperty().set(false);
      this.initializeActionBarElements();
      ListenerHandle.<Boolean>createReadableFor(this.getViewModel().overviewVisibleProperty(), newValue -> {
         if (Boolean.TRUE.equals(newValue)) {
            this.initializeActionBarOverview();
            this.panDiagnosticOverview.requestFocus();
            this.viewModel.getDiagnosticDetailRootViewModel().unload();
         } else {
            this.viewModel.getDiagnosticDetailRootViewModel().load();
         }
      }).readAndSubscribe();
      this.initSystemTile(this.boschComponentTilePane.colsWidthProperty());
      ViewTuple<DiagnosticDetailsView, DiagnosticDetailsViewModel> configViewTuple = this.viewLoader
         .load(DiagnosticDetailsView.class, this.viewModel.getDiagnosticDetailRootViewModel());
      this.componentDetails.getChildren().add(configViewTuple.getView());
      this.overviewPane.managedProperty().bind(this.overviewPane.visibleProperty());
      this.detailsPane.visibleProperty().bind(this.overviewPane.visibleProperty().not());
      this.detailsPane.managedProperty().bind(this.detailsPane.visibleProperty());
      this.btnClose.setOnAction(e -> {
         LOGGER.debug("Close button clicked");
         this.viewModel.onButtonClose();
      });
      this.viewModel.overviewVisibleProperty().bindBidirectional(this.overviewPane.visibleProperty());
   }

   private void initializeActionBarElements() {
      this.btnFirmwareUpdate = new BdButton();
      this.viewModel.btnFirmwareUpdateProperty().assign(this.btnFirmwareUpdate);
      this.btnResetStatistics = new BdButton();
      this.viewModel.btnResetStatisticProperty().assign(this.btnResetStatistics);
      this.btnResetBikeLock = new BdButton();
      this.viewModel.getBtnResetBikeLockProperty().assign(this.btnResetBikeLock);
      this.btnResetManipulation = new BdButton();
      this.viewModel.btnResetManipulationProperty().assign(this.btnResetManipulation);
      this.btnCreateServiceCase = new BdButton();
      this.viewModel.btnCreateServiceCaseProperty().assign(this.btnCreateServiceCase);
      this.btnManageBluetoothComponents = new BdButton();
      this.viewModel.btnManageBluetoothComponentsProperty().assign(this.btnManageBluetoothComponents);
      this.btnEditServiceCase = new BdButton();
      this.viewModel.btnEditServiceCaseProperty().assign(this.btnEditServiceCase);
   }

   private void initializeActionBarOverview() {
      this.viewModel.getActionBarControl().setServiceIntervalManagedAndVisible(true);
      this.viewModel.getActionBarControl().clearCollapsibleChildren();
      this.viewModel
         .getActionBarControl()
         .addAllCollapsibleChildren(this.btnFirmwareUpdate, this.btnManageBluetoothComponents, this.btnCreateServiceCase, this.btnEditServiceCase);
      this.viewModel.initDebugButtons();
   }

   private void initializeActionBarDetails() {
      this.viewModel.getActionBarControl().setServiceIntervalManagedAndVisible(false);
      this.viewModel.getActionBarControl().clearCollapsibleChildren();
      this.viewModel
         .getActionBarControl()
         .addAllCollapsibleChildren(
            this.btnFirmwareUpdate,
            this.btnResetStatistics,
            this.btnResetBikeLock,
            this.btnResetManipulation,
            this.btnCreateServiceCase,
            this.btnEditServiceCase
         );
   }

   private void initSystemTile(ReadOnlyDoubleProperty widthProperty) {
      this.systemOverviewTile.titleTextProperty().bind(this.viewModel.getSystemHeadingProperty());
      this.systemOverviewTile.subtitleTextProperty().bind(this.viewModel.getOdometerBinding());
      this.systemOverviewTile.maxWidthProperty().bind(widthProperty);
      this.systemOverviewTile
         .visibleProperty()
         .bind(Bindings.createBooleanBinding(this::computeSystemComponentTileVisibility, this.boschComponentTilePane.getChildren()));
      this.systemOverviewTile.managedProperty().bind(this.systemOverviewTile.visibleProperty());
      this.systemOverviewTile.setOnMouseClicked(event -> {
         this.viewModel.onSystemTileClicked();
         this.initActionBarDetails();
      });
      this.systemOverviewTile.isUpdateIconVisibleProperty().bind(this.viewModel.isUpdateAvailableForSystem());
      this.overviewVBox.getChildren().add(0, this.systemOverviewTile);
   }

   private void onTileClicked(ComponentTile2View componentTileView) {
      this.viewModel.onComponentTileClicked(componentTileView);
      this.initActionBarDetails();
   }

   private void initActionBarDetails() {
      if (!this.viewModel.overviewVisibleProperty().get()) {
         this.initializeActionBarDetails();
      }
   }

   private Boolean computeSystemComponentTileVisibility() {
      return !this.boschComponentTilePane.getChildren().isEmpty();
   }

   private void createComponentTiles() {
      if (this.boschComponentTilePane.getChildren() != null) {
         this.boschComponentTilePaneViewModels.forEach(BdViewModel::unload);
         this.boschComponentTilePaneViewModels.clear();
         this.boschComponentTilePane.getChildren().clear();
      }

      this.viewModel.getComponentTileViewModelList().stream().map(this::createComponentTile).forEach(componentTileViewTuple -> {
         this.boschComponentTilePane.getChildren().add(componentTileViewTuple.getView());
         this.boschComponentTilePaneViewModels.add(componentTileViewTuple.getViewModel());
      });
   }

   private ViewTuple<ComponentTile2View, ComponentTile2ViewModel> createComponentTile(ComponentTile2ViewModel compTileViewModel) {
      ViewTuple<ComponentTile2View, ComponentTile2ViewModel> componentTileTuple = this.viewLoader.load(ComponentTile2View.class, compTileViewModel);
      ComponentTile2View componentTileView = componentTileTuple.getCodeBehind();
      Parent view = componentTileTuple.getView();
      view.getStyleClass().addAll("comp-tile");
      this.customizeComponentTileAppearance(componentTileView);
      view.setOnMouseClicked(mouseEvent -> this.onTileClicked(componentTileView));
      componentTileView.getRemoveBtn().setOnMouseClicked(event -> {
         LOGGER.info("Remove component button for component '{}' (ID '{}') triggered", componentTileView.getComponentTitle().getText(), view.getId());
         this.removeComponent(componentTileView);
         event.consume();
      });
      componentTileView.getAssistanceBtn().setOnMouseClicked(event -> {
         LOGGER.info("Assistance button for component '{}' (ID '{}') triggered", componentTileView.getComponentTitle().getText(), view.getId());
         TYPE_VARIANT componentType = componentTileView.getViewModel().tileProperty().componentTypeVariantProperty().get();
         this.viewModel.onAssistanceBtnClicked(componentType.getType());
         event.consume();
      });
      compTileViewModel.load();
      return componentTileTuple;
   }

   private void removeComponent(ComponentTile2View componentTileView) {
      this.viewModel.removeComponent(componentTileView.getViewModel(), componentTileView.visibleProperty(), componentTileView.managedProperty());
   }

   private void customizeComponentTileAppearance(ComponentTile2View componentTileView) {
      componentTileView.getComponentImage().setFitWidth(120.0);
      AnchorPane.setBottomAnchor(componentTileView.getStatePane(), 15.0);
   }
}
