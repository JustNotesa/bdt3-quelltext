package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdswitch.BdSwitch;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.generalstatistics.GeneralStatistics;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.control.componenttile2.ComponentTile2View;
import com.bosch.ebike.diagnostic.bdp.ui.control.componenttile2.ComponentTile2ViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.control.ridestatistics.RideStatisticsView;
import com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable.SupportModeTable;
import com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable.additionalinfotable.AdditionalSupportModeInfo;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.SystemDetailsView;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.SystemDetailsViewModel;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.List;
import java.util.stream.Collectors;
import javafx.collections.ListChangeListener;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class BdSystemView extends BdView<BdSystemViewModel> {
   public static final String SYSTEM_VIEW = "systemView";
   public static final String COMPONENT_TILE_CONTAINER = "componentTileContainer";
   public static final String IMG_SYSTEM = "imgSystem";
   public static final String SYSTEM_DETAILS_VIEW_BOX = "systemDetailsViewBox";
   public static final String SUPPORT_MODE_TABLE_WRAPPER = "supportModeTableWrapper";
   public static final String SUPPORT_MODE_TABLE_CONTAINER = "supportModeTableContainer";
   public static final String GENERAL_STATISTICS_CONTAINER = "generalStatisticsContainer";
   public static final String ADDITIONAL_SUPPORT_MODE_CONTAINER = "additionalSupportModeContainer";
   public static final String RIDE_STATISTICS_CONTAINER = "rideStatisticsContainer";
   public static final String SW_INACTIVE_MODES = "swInactiveModes";
   public static final String TXT_SUPPORT_MODES = "txtSupportModeHeading";
   public static final String TXT_INACTIVE_MODES = "txtInactiveModes";
   public static final String TXT_SUPPORT_MODE_MODIFIED = "txtSupportModeModified";
   public static final String TBL_SUPPORT_MODES = "tblSupportModes";
   @FXML
   private VBox systemView;
   @FXML
   private StackPane componentTileContainer;
   @FXML
   private ImageView imgSystem;
   @FXML
   private VBox systemDetailsViewBox;
   @FXML
   private VBox supportModeTableContainer;
   @FXML
   private VBox supportModeTableWrapper;
   @FXML
   private StackPane generalStatisticsContainer;
   @FXML
   private StackPane additionalSupportModeContainer;
   @FXML
   private StackPane rideStatisticsContainer;
   @FXML
   private BdSwitch swInactiveModes;
   @FXML
   private BdLabel txtSupportModeHeading;
   @FXML
   private BdText txtInactiveModes;
   @FXML
   private BdText txtSupportModeModified;
   @Inject
   private BdPropertiesFactory propertiesFactory;
   @Inject
   private KilometerMilesUnitSystemWrapper kmMilesUnitWrapper;
   @Inject
   private BdFluentViewLoader viewLoader;
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private SharedProperties sharedProperties;
   private SupportModeTable tblAssistModes;

   @Override
   protected void doInitialize() {
      this.imgSystem.imageProperty().bind(this.viewModel.systemImageProperty());
      this.initComponentTile();
      this.initSystemDetailsView();
      this.initSupportModeTable();
      this.initGeneralStatistics();
      this.initSupportModeAdditionalInfos();
      this.initRideStatistics();
      this.systemView.widthProperty().addListener((observable, oldValue, newValue) -> {
         double leftPadding = this.systemView.getInsets().getLeft();
         double rightPadding = this.systemView.getInsets().getRight();
         double width = newValue.doubleValue() - leftPadding - rightPadding;
         this.componentTileContainer.setPrefWidth(width);
      });
   }

   private void initComponentTile() {
      ViewTuple<ComponentTile2View, ComponentTile2ViewModel> componentTileViewTuple = this.viewLoader
         .load(ComponentTile2View.class, this.viewModel.componentTileViewModel());
      this.exchangeComponentTileTitleText();
      ComponentTile2View componentTileView = componentTileViewTuple.getCodeBehind();
      componentTileView.setMinWidth(200.0);
      componentTileView.setMaxWidth(Double.MAX_VALUE);
      componentTileView.setMinHeight(120.0);
      componentTileView.setPrefHeight(120.0);
      componentTileView.setMaxHeight(120.0);
      componentTileView.prefWidthProperty().bind(this.componentTileContainer.widthProperty());
      componentTileViewTuple.getView().pseudoClassStateChanged(PseudoClass.getPseudoClass("detailview"), true);
      this.viewModel
         .componentTileViewModel()
         .getStatusUpdateButtonProperty()
         .setOnAction(event -> this.popupProvider.getComponentUpdate(accepted -> {}).show());
      this.componentTileContainer.getChildren().add(componentTileViewTuple.getView());
   }

   private void exchangeComponentTileTitleText() {
      this.viewModel.componentTileViewModel().getTitleProperty().textProperty().bind(this.viewModel.systemHeadingProperty());
   }

   private void initSystemDetailsView() {
      ViewTuple<SystemDetailsView, SystemDetailsViewModel> viewTuple = this.viewLoader.load(SystemDetailsView.class);
      this.systemDetailsViewBox.getChildren().add(viewTuple.getView());
      SystemDetailsViewModel systemDetailsViewModel = viewTuple.getViewModel();
      systemDetailsViewModel.isBoschSystemIdErroneousProperty().bind(this.viewModel.systemDetailsViewBoschSystemIdErroneousProperty());
      this.viewModel.addSubModel(systemDetailsViewModel);
   }

   private void initSupportModeTable() {
      this.tblAssistModes = new SupportModeTable(this.propertiesFactory);
      this.tblAssistModes.prefWidthProperty().bind(this.supportModeTableContainer.widthProperty());
      this.tblAssistModes.setId("tblSupportModes");
      this.supportModeTableContainer.getChildren().add(this.tblAssistModes);
      this.supportModeTableWrapper.visibleProperty().bind(this.viewModel.getBikeGeneration().isNotEqualTo(BikeGeneration.BES2));
      this.supportModeTableWrapper.managedProperty().bind(this.viewModel.getBikeGeneration().isNotEqualTo(BikeGeneration.BES2));
      this.txtSupportModeHeading.textProperty().bind(this.tblAssistModes.getHeaderText());
      this.swInactiveModes.selectedProperty().addListener((observable, oldValue, newValue) -> this.updateSupportModeTable());
      this.viewModel.getAllAssistModes().addListener((ListChangeListener<IbdAssistMode>)c -> this.updateSupportModeTable());
      this.txtInactiveModes.textProperty().bind(this.viewModel.supportModeSwitchLabel());
      this.updateSupportModeTable();
      this.txtSupportModeModified.textProperty().bind(this.viewModel.getSharedTexts().supportModeModified());
   }

   private void updateSupportModeTable() {
      List<IbdAssistMode> activeModes = this.viewModel
         .getAllAssistModes()
         .stream()
         .filter(mode -> mode.getActive() || this.swInactiveModes.isSelected())
         .sorted(IbdAssistMode.getMinToMaxStrengthThenNameComparer())
         .collect(Collectors.toList());
      this.tblAssistModes.getItems().setAll(activeModes);
      boolean atLeastOneUserAdjusted = activeModes.stream().anyMatch(IbdAssistMode::getUserAdjusted);
      this.txtSupportModeModified.managedProperty().set(atLeastOneUserAdjusted);
      this.txtSupportModeModified.visibleProperty().set(atLeastOneUserAdjusted);
   }

   private void initGeneralStatistics() {
      GeneralStatistics node = new GeneralStatistics(this.viewModel.generalStatisticsProperty(), this.propertiesFactory, this.kmMilesUnitWrapper);
      this.generalStatisticsContainer.getChildren().add(node);
   }

   private void initSupportModeAdditionalInfos() {
      AdditionalSupportModeInfo node = new AdditionalSupportModeInfo(this.viewModel.getAdditionSupportModeInfoProperty(), this.propertiesFactory);
      this.additionalSupportModeContainer.getChildren().add(node);
   }

   private void initRideStatistics() {
      RideStatisticsView node = new RideStatisticsView(
         this.viewModel.rideStatisticsTableProperty(), this.viewModel.supportModeChartProperty(), this.propertiesFactory, this.viewModel.getLanguage()
      );
      this.rideStatisticsContainer.getChildren().add(node);
      node.maxWidthProperty().bind(this.systemView.maxWidthProperty());
   }
}
