package com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.overview;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdScrollPane;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdTilesPane;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.system.CustomFileChooser;
import com.bosch.ebike.diagnostic.base.ui.system.FileChooserFactory;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEvent;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionListener;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleView;
import com.bosch.ebike.diagnostic.bdp.ui.control.componenttile.ComponentTileView;
import com.bosch.ebike.diagnostic.bdp.ui.control.componenttile.ComponentTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.ActuatorTestFactory;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.ActuatorTestView;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.ActuatorTestViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.details.navigation.TestNavigationViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import de.saxsys.mvvmfx.utils.commands.Action;
import java.io.File;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.value.ChangeListener;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Window;
import javafx.stage.FileChooser.ExtensionFilter;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ComponentTestView extends BdModuleView<ComponentTestViewModel> implements UserActionListener {
   private static final Logger LOGGER = LoggerFactory.getLogger(ComponentTestView.class);
   public static final String COMPONENT_TEST_VIEW = "panComponentTest";
   public static final String REMOTE_TILES_PANE = "remoteTilesPane";
   public static final String DRIVE_UNIT_TILES_PANE = "driveUnitTilesPane";
   public static final String BATTERY_PACK_1_TILES_PANE = "batteryPack1TilesPane";
   public static final String BATTERY_PACK_2_TILES_PANE = "batteryPack2TilesPane";
   public static final String ABS_TILES_PANE = "absTilesPane";
   public static final String CONNECTIVITY_MODULE_TILES_PANE = "connectivityModuleTilesPane";
   public static final String TXT_HEADER_REMOTE = "txtHeaderRemote";
   public static final String TXT_HEADER_DRIVE_UNIT = "txtHeaderDriveUnit";
   public static final String TXT_HEADER_BATTERY_PACK_1 = "txtHeaderBatteryPack1";
   public static final String TXT_HEADER_BATTERY_PACK_2 = "txtHeaderBatteryPack2";
   public static final String TXT_HEADER_ABS = "txtHeaderAbs";
   public static final String TXT_HEADER_CONNECTIVITY_MODULE = "txtHeaderConnectivityModule";
   public static final String LST_REMOTE = "lstRemote";
   public static final String LST_DRIVE_UNIT = "lstDriveUnit";
   public static final String LST_BATTERY_PACK_1 = "lstBatteryPack1";
   public static final String LST_BATTERY_PACK_2 = "lstBatteryPack2";
   public static final String LST_ABS = "lstAbs";
   public static final String LST_CONNECTIVITY_MODULE = "lstConnectivityModule";
   public static final String BTN_SAVE_TEST = "btnSaveTest";
   public static final String BTN_PRINT_TEST = "btnPrintTest";
   public static final String BTN_CREATE_SERVICE_CASE = "btnCreateServiceCase";
   public static final String DETAILS_SCROLL_PANE = "detailsScrollPane";
   public static final String OVERVIEW_SCROLL_PANE = "overviewScrollPane";
   public static final String LST_COMPONENT_TEST = "lstComponentTest";
   public static final String BTN_SAVE_COMPONENT_TEST = "btnSaveComponentTest";
   public static final String BTN_PRINT_COMPONENT_TEST = "btnPrintComponentTest";
   public static final String BTN_RESET_TEST_RESULTS = "btnResetTestResults";
   public static final String PREFIX_TEST = "test_";
   public static final String PREFIX_DETAILS = "details_";
   public static final String REMOTE_CONTROL_KEYS = "remoteControl_KEYS";
   public static final String TEST_REMOTE_CONTROL_KEYS = "test_remoteControl_KEYS";
   public static final String TEST_DETAILS_REMOTE_CONTROL_KEYS = "test_details_remoteControl_KEYS";
   public static final String PREFIX_COMPONENT_TILE = "componentTile_";
   public static final String COMPONENT_TILE_REMOTE_CONTROL_KEYS = "componentTile_remoteControl_KEYS";
   @FXML
   private BdStackPane panComponentTest;
   @FXML
   private BdTilesPane remoteTilesPane;
   @FXML
   private BdTilesPane driveUnitTilesPane;
   @FXML
   private BdTilesPane batteryPack1TilesPane;
   @FXML
   private BdTilesPane batteryPack2TilesPane;
   @FXML
   private BdTilesPane absTilesPane;
   @FXML
   private BdTilesPane connectivityModuleTilesPane;
   @FXML
   private BdText txtHeaderRemote;
   @FXML
   private BdText txtHeaderDriveUnit;
   @FXML
   private BdText txtHeaderBatteryPack1;
   @FXML
   private BdText txtHeaderBatteryPack2;
   @FXML
   private BdText txtHeaderAbs;
   @FXML
   private BdText txtHeaderConnectivityModule;
   @FXML
   private VBox lstRemote;
   @FXML
   private VBox lstDriveUnit;
   @FXML
   private VBox lstBatteryPack1;
   @FXML
   private VBox lstBatteryPack2;
   @FXML
   private VBox lstAbs;
   @FXML
   private VBox lstConnectivityModule;
   private BdButton btnSaveTest;
   private BdButton btnPrintTest;
   private BdButton btnResetTestResults;
   private BdButton btnCreateServiceCase;
   @FXML
   private BdScrollPane detailsScrollPane;
   @FXML
   VBox lstDetailView;
   @FXML
   private BdScrollPane overviewScrollPane;
   @FXML
   private VBox lstComponentTest;
   @Inject
   private TestNavigationViewModel testNavigationViewModel;
   @Inject
   private UIExecutor executor;
   @Inject
   private ActuatorTestFactory actuatorTestFactory;
   @Inject
   private UserActionEventPublisher eventPublisher;
   @Inject
   private FileChooserFactory fileChooserFactory;
   @Inject
   private BdFluentViewLoader viewLoader;
   private ChangeListener<Boolean> actuatorTestViewActiveListener;
   private CustomFileChooser reportFileChooser;
   private static final String FILE_EXTENSION_DESCRIPTION_PDF = "PDF files (*.pdf)";
   private static final String FILE_EXTENSION_PDF = "*.pdf";
   private final Action closeAction = new Action() {
      @Override
      protected void action() {
         ComponentTestView.this.detailsViewCloseAction();
      }
   };

   @Override
   protected final void doInitialize() {
      this.getViewModel().enableModuleSwitchProperty().set(true);
      this.getViewModel().statusAreaManagedProperty().set(true);
      this.getViewModel().getActionBarControl().setManagedAndVisible(true);
      this.btnSaveTest = new BdButton();
      this.btnSaveTest.setId("btnSaveComponentTest");
      this.viewModel.getSaveComponentTestButtonProperty().assign(this.btnSaveTest);
      this.btnPrintTest = new BdButton();
      this.btnPrintTest.setId("btnPrintComponentTest");
      this.viewModel.getPrintComponentTestButtonProperty().assign(this.btnPrintTest);
      this.btnPrintTest.onActionProperty().set(e -> this.viewModel.printComponentTestReportAction(this.getOwnerWindow()));
      this.btnResetTestResults = new BdButton();
      this.btnResetTestResults.setId("btnResetTestResults");
      this.viewModel.getResetTestResultsButtonProperty().assign(this.btnResetTestResults);
      this.btnCreateServiceCase = new BdButton();
      this.viewModel.getCreateNewServicecaseButtonProperty().assign(this.btnCreateServiceCase);
      this.viewModel.setSaveFileSupplier(this::getReportSaveFileFromUser);
      this.actuatorTestViewActiveListener = (observable, oldValue, isTestActive) -> this.handleSomeTestActive(isTestActive);
      this.eventPublisher.registerForUserActionEvents(this);
      this.setActionBarComponents();
      this.initTexts();
      this.addListeners();
      this.bindComponentContainerAndDetailViewVisibility();
      this.displayDetailViewOnClick();
      this.selectNavigationTileOnScroll();
      this.installNavigationBackButtonBehaviour();
      this.bindScrollPosition();
      this.manageButtons();
   }

   private void selectNavigationTileOnScroll() {
      this.detailsScrollPane.vvalueProperty().addListener((observable, oldScrollVvalue, newScrollVvalue) -> {
         if (Objects.nonNull(this.lstDetailView.sceneProperty().get()) && Objects.nonNull(this.detailsScrollPane.getViewportBounds())) {
            this.detailsScrollPane.getVvalue();
            this.calculateSelectedNavigationTile(newScrollVvalue);
         }
      });
   }

   private void bindScrollPosition() {
      this.viewModel.verticalValueDetailsScrollPaneProperty().bindBidirectional(this.detailsScrollPane.vvalueProperty());
      this.viewModel.verticalValueOverviewScrollPaneProperty().bindBidirectional(this.overviewScrollPane.vvalueProperty());
   }

   void manageButtonActivation(BdButtonProperty buttonProperty, BooleanBinding activate, StringBinding deactivationText) {
      buttonProperty.deactivationTextProperty()
         .bind(BindingUtils.createStringBindingBinding(() -> activate.get() ? Bindings.createStringBinding(() -> null) : deactivationText, activate));
   }

   private void manageButtons() {
      BooleanBinding activateButtons = Bindings.createBooleanBinding(
         () -> this.viewModel.oneTestFinishProperty().get() && !this.viewModel.oneTestRunningProperty().get(),
         this.viewModel.oneTestRunningProperty(),
         this.viewModel.oneTestFinishProperty()
      );
      this.manageButtonActivation(this.viewModel.getSaveComponentTestButtonProperty(), activateButtons, this.viewModel.textProperties().btnSaveTest());
      this.manageButtonActivation(this.viewModel.getPrintComponentTestButtonProperty(), activateButtons, this.viewModel.textProperties().btnPrintTest());
   }

   void calculateSelectedNavigationTile(Number newScrollVvalue) {
      if (!this.lstDetailView.getChildren().isEmpty()) {
         double scrollPositionY = newScrollVvalue.doubleValue() * (this.lstDetailView.getHeight() - this.detailsScrollPane.getViewportBounds().getHeight());
         double paddingTop = this.lstDetailView.getBoundsInParent().getMinY();
         Node selectNode = this.lstDetailView.getChildren().get(this.lstDetailView.getChildren().size() - 1);
         if (newScrollVvalue.doubleValue() < 1.0) {
            for (Node node : this.lstDetailView.getChildren()) {
               double nodeMaxYposition = node.getBoundsInParent().getMaxY() - 20.0;
               if (paddingTop + nodeMaxYposition > scrollPositionY) {
                  selectNode = node;
                  break;
               }
            }
         }

         Pair<TYPE_VARIANT, ActuatorTestModel> pair = (Pair<TYPE_VARIANT, ActuatorTestModel>)selectNode.getUserData();
         this.testNavigationViewModel.setTileSelected(pair.getRight());
      }
   }

   private void createDetailViews(TYPE_VARIANT typeVariant, List<ActuatorTestModel> actuatorTestModelList) {
      actuatorTestModelList.forEach(actuatorTestModel -> {
         ViewTuple<ActuatorTestView, ActuatorTestViewModel> viewTuple = this.getDetailView(typeVariant, actuatorTestModel);
         if (viewTuple != null) {
            Node node = viewTuple.getView();
            ActuatorTestViewModel vm = viewTuple.getViewModel();
            vm.load();
            this.lstDetailView.getChildren().add(node);
         }
      });
   }

   private void displayDetailViewOnClick() {
      this.testNavigationViewModel.addTestTileSelectedListener(this::jumpToPosition);
   }

   private void jumpToPosition(ActuatorTestModel actuatorTestModel) {
      if (Objects.nonNull(this.detailsScrollPane.getViewportBounds())) {
         this.detailsScrollPane.getVvalue();
         ObservableList<Node> children = this.lstDetailView.getChildren();
         double nodeMaxY = 0.0;

         for (int i = 1; i < children.size(); i++) {
            Node node = children.get(i);
            Pair<TYPE_VARIANT, ActuatorTestModel> userData = (Pair<TYPE_VARIANT, ActuatorTestModel>)node.getUserData();
            if (userData.getRight().getTypeVariant() == actuatorTestModel.getTypeVariant() && userData.getRight() == actuatorTestModel) {
               nodeMaxY = children.get(i - 1).getBoundsInParent().getMaxY();
               break;
            }
         }

         double detailContainerTopPosition = this.lstDetailView.getBoundsInParent().getMinY();
         double maxY = nodeMaxY - 20.0;
         double scrollPositionY = detailContainerTopPosition + maxY;
         this.detailsScrollPane.setVvalue(scrollPositionY / (this.lstDetailView.getHeight() - this.detailsScrollPane.getViewportBounds().getHeight()));
         this.panComponentTest.requestFocus();
      }
   }

   private void detailsViewCloseAction() {
      this.viewModel.getStatusAreaVisibility().set(false);
      this.viewModel.getLstComponentTestVisibility().set(true);
      this.panComponentTest.requestFocus();
   }

   @Override
   public void onUserAction(UserActionEvent event) {
      LOGGER.trace("Received '{}'", event);
      MenuItem item = event.getClickedMenuButton();
      if (item == MenuItem.DIAGNOSTIC_PROBLEM) {
         this.detailsViewCloseAction();
      }
   }

   private ViewTuple<ActuatorTestView, ActuatorTestViewModel> getDetailView(TYPE_VARIANT typeVariant, ActuatorTestModel actuatorTestModel) {
      ViewTuple<ActuatorTestView, ActuatorTestViewModel> viewTupleValue = null;
      Optional<ViewTuple<ActuatorTestView, ActuatorTestViewModel>> viewTuple = this.actuatorTestFactory
         .createActuatorTestViewTuple(typeVariant, actuatorTestModel);
      if (viewTuple.isPresent()) {
         viewTupleValue = viewTuple.get();
         this.viewModel.getActuatorTestViewModels().add(viewTupleValue.getViewModel());
         viewTupleValue.getViewModel().setOnCloseAction(this.closeAction);
         Parent detailView = viewTupleValue.getView();
         actuatorTestModel.getTestStatusProperty().unbind();
         actuatorTestModel.getTestStatusProperty().bind(viewTupleValue.getViewModel().getComponentTestStateProperty());
         viewTupleValue.getViewModel().isTestActive().addListener(this.actuatorTestViewActiveListener);
         detailView.setUserData(Pair.of(typeVariant, actuatorTestModel));
         String id = this.createId("details_", actuatorTestModel.getTestTypeVariantName(), Objects.toString(actuatorTestModel.getDiagnosableDevice()));
         detailView.setId(id);
      }

      return viewTupleValue;
   }

   private void handleSomeTestActive(Boolean isTestActive) {
      this.viewModel.getActuatorTestViewModels().forEach(vm -> vm.someTestIsActiveProperty().set(isTestActive));
   }

   private void bindComponentContainerAndDetailViewVisibility() {
      this.overviewScrollPane.managedProperty().bind(this.viewModel.getLstComponentTestVisibility());
      this.overviewScrollPane.visibleProperty().bind(this.viewModel.getLstComponentTestVisibility());
   }

   private void initTexts() {
      this.txtHeaderRemote.textProperty().bind(this.viewModel.textProperties().txtHeaderRemote());
      this.txtHeaderDriveUnit.textProperty().bind(this.viewModel.textProperties().txtHeaderDriveUnit());
      this.txtHeaderBatteryPack1.textProperty().bind(this.viewModel.textProperties().txtHeaderBatteryPack1());
      this.txtHeaderBatteryPack2.textProperty().bind(this.viewModel.textProperties().txtHeaderBatteryPack2());
      this.txtHeaderAbs.textProperty().bind(this.viewModel.textProperties().txtHeaderAbs());
      this.txtHeaderConnectivityModule.textProperty().bind(this.viewModel.textProperties().txtHeaderConnectivityModule());
   }

   private void initBdTiles(BdTilesPane tilesPane, ObservableList<ComponentTileViewModel> componentTileViewModels) {
      tilesPane.getChildren().clear();
      componentTileViewModels.stream().map(this::createAndConfigureComponentTile).forEach(viewTuple -> {
         Parent componentTileView = viewTuple.getView();
         ListenerHandle.<TYPE_VARIANT>createReadableFor(viewTuple.getViewModel().tileProperty().componentTypeVariantProperty(), typeVariant -> {
            if (typeVariant != null) {
               this.setTileId(viewTuple, componentTileView, "");
            }
         }).readAndSubscribe();
         tilesPane.add(componentTileView, 1);
      });
   }

   private void setTileId(ViewTuple<ComponentTileView, ComponentTileViewModel> viewTuple, Parent componentTileView, @Nullable String prefix) {
      String id = viewTuple.getViewModel().tileProperty().componentIdProperty().get();
      String testTypeVariantName = ((ActuatorTestModel)viewTuple.getViewModel().additionalDataProperty().get()).getTestTypeVariantName();
      componentTileView.setId(this.createId(prefix, testTypeVariantName, id));
   }

   @NotNull
   private String createId(@Nullable String prefix, String testTypeVariantName, String id) {
      String insertedPrefix = StringUtils.isBlank(prefix) ? "" : prefix;
      return "test_" + insertedPrefix + id + "_" + testTypeVariantName;
   }

   private void initBindingsForBdTiles(VBox vBoxTilesPane, BdTilesPane tilesPane, BdText textHeader) {
      vBoxTilesPane.visibleProperty().bind(Bindings.createBooleanBinding(() -> !tilesPane.getChildren().isEmpty(), tilesPane.getChildren()));
      vBoxTilesPane.maxHeightProperty()
         .bind(Bindings.createDoubleBinding(() -> !tilesPane.getChildren().isEmpty() ? Double.NEGATIVE_INFINITY : 0.0, tilesPane.getChildren()));
      vBoxTilesPane.prefHeightProperty()
         .bind(Bindings.createDoubleBinding(() -> !tilesPane.getChildren().isEmpty() ? Double.NEGATIVE_INFINITY : 0.0, tilesPane.getChildren()));
      vBoxTilesPane.minHeightProperty().bind(Bindings.createDoubleBinding(() -> !tilesPane.getChildren().isEmpty() ? -1.0 : 0.0, tilesPane.getChildren()));
      textHeader.managedProperty().bind(tilesPane.visibleProperty());
      textHeader.visibleProperty().bind(tilesPane.visibleProperty());
   }

   private ViewTuple<ComponentTileView, ComponentTileViewModel> createAndConfigureComponentTile(ComponentTileViewModel compTileViewModel) {
      ViewTuple<ComponentTileView, ComponentTileViewModel> componentTileViewTuple = this.viewLoader.load(ComponentTileView.class, compTileViewModel);
      ComponentTileView componentTileView = componentTileViewTuple.getCodeBehind();
      Parent node = componentTileViewTuple.getView();
      this.customizeComponentTileAppearance(componentTileView);
      node.setOnMouseClicked(mouseEvent -> {
         LOGGER.info("Triggered '{}' tile (ID '{}')", componentTileView.getComponentTitle().getText(), node.getId());
         this.viewModel.getStatusAreaVisibility().set(true);
         this.viewModel.getLstComponentTestVisibility().set(false);
         this.testNavigationViewModel.selectTestNavigationTileAndFireEvent((ActuatorTestModel)compTileViewModel.additionalDataProperty().get());
      });
      return componentTileViewTuple;
   }

   private void customizeComponentTileAppearance(ComponentTileView componentTileView) {
      componentTileView.setMinWidth(430.0);
      componentTileView.setPrefWidth(430.0);
      componentTileView.setMaxHeight(220.0);
      componentTileView.setPrefHeight(220.0);
      AnchorPane.setBottomAnchor(componentTileView.getStatePane(), 15.0);
      componentTileView.getComponentTitle().getStyleClass().setAll("bd-font-size--20", "bd-font-weight--light");
      componentTileView.getComponentSubtitle().getStyleClass().setAll("bd-font-size--14", "bd-font-weight--light");
   }

   private void addListeners() {
      this.getViewModel()
         .getRemoteTileProperties()
         .addListener((ListChangeListener<ComponentTileViewModel>)obs -> this.initBdTiles(this.remoteTilesPane, this.viewModel.getRemoteTileProperties()));
      this.getViewModel()
         .getDriveUnitTileProperties()
         .addListener((ListChangeListener<ComponentTileViewModel>)obs -> this.initBdTiles(this.driveUnitTilesPane, this.viewModel.getDriveUnitTileProperties()));
      this.getViewModel()
         .getBatteryPack1TileProperties()
         .addListener((ListChangeListener<ComponentTileViewModel>)obs -> this.initBdTiles(this.batteryPack1TilesPane, this.viewModel.getBatteryPack1TileProperties()));
      this.getViewModel()
         .getBatteryPack2TileProperties()
         .addListener((ListChangeListener<ComponentTileViewModel>)obs -> this.initBdTiles(this.batteryPack2TilesPane, this.viewModel.getBatteryPack2TileProperties()));
      this.getViewModel()
         .getAbsTileProperties()
         .addListener((ListChangeListener<ComponentTileViewModel>)obs -> this.initBdTiles(this.absTilesPane, this.viewModel.getAbsTileProperties()));
      this.initBindingsForBdTiles(this.lstRemote, this.remoteTilesPane, this.txtHeaderRemote);
      this.initBindingsForBdTiles(this.lstDriveUnit, this.driveUnitTilesPane, this.txtHeaderDriveUnit);
      this.initBindingsForBdTiles(this.lstBatteryPack1, this.batteryPack1TilesPane, this.txtHeaderBatteryPack1);
      this.initBindingsForBdTiles(this.lstBatteryPack2, this.batteryPack2TilesPane, this.txtHeaderBatteryPack2);
      this.initBindingsForBdTiles(this.lstAbs, this.absTilesPane, this.txtHeaderAbs);
      this.initBindingsForBdTiles(this.lstConnectivityModule, this.connectivityModuleTilesPane, this.txtHeaderConnectivityModule);
      this.componentTestToDetailView();
   }

   private void componentTestToDetailView() {
      this.getViewModel()
         .getComponentTestsModel()
         .componentTestListProperty()
         .addListener((observable, oldValue, newValue) -> this.executor.execute(this::createDetailsViews));
      this.createDetailsViews();
   }

   private void createDetailsViews() {
      this.viewModel.getActuatorTestViewModels().forEach(vm -> {
         vm.isTestActive().removeListener(this.actuatorTestViewActiveListener);
         if (vm.isTestActive().get()) {
            vm.onTest();
         }
      });
      this.viewModel.getActuatorTestViewModels().forEach(BdViewModel::unload);
      this.viewModel.getActuatorTestViewModels().clear();
      this.lstDetailView.getChildren().clear();
      this.getViewModel()
         .getComponentTestsModel()
         .componentTestListProperty()
         .forEach(componentTest -> this.createDetailViews(componentTest.getSubtypeVariant(), componentTest.getActuatorTestModelList()));
   }

   private void installNavigationBackButtonBehaviour() {
      this.testNavigationViewModel.getShowBackButtonProperty().bind(this.viewModel.getStatusAreaVisibility());
      this.testNavigationViewModel.setBackButtonPressedCommand(new Action() {
         @Override
         protected void action() {
            ComponentTestView.this.detailsViewCloseAction();
         }
      });
   }

   protected void setActionBarComponents() {
      this.viewModel.getActionBarControl().clearCollapsibleChildren();
      this.viewModel.getActionBarControl().addCollapsibleChild(this.btnSaveTest);
      this.viewModel.getActionBarControl().addCollapsibleChild(this.btnPrintTest);
      this.viewModel.getActionBarControl().addCollapsibleChild(this.btnResetTestResults);
      this.viewModel.getActionBarControl().addCollapsibleChild(this.btnCreateServiceCase);
      this.viewModel.getActionBarControl().setServiceIntervalManagedAndVisible(true);
   }

   protected File getReportSaveFileFromUser() {
      return this.getSaveFileChooser().showSaveDialog(this.getOwnerWindow());
   }

   CustomFileChooser getSaveFileChooser() {
      if (this.reportFileChooser == null) {
         this.reportFileChooser = this.fileChooserFactory.getFileChooserInstance();
      }

      this.reportFileChooser.setInitialFileName(this.viewModel.getDefaultReportName());
      this.reportFileChooser.getExtensionFilters().add(new ExtensionFilter("PDF files (*.pdf)", "*.pdf"));
      File initialDir = this.viewModel.getReportDirectory();
      if (initialDir != null) {
         this.reportFileChooser.setInitialDirectory(initialDir);
      }

      return this.reportFileChooser;
   }

   private Window getOwnerWindow() {
      return this.panComponentTest.getScene() != null ? this.panComponentTest.getScene().getWindow() : null;
   }
}
