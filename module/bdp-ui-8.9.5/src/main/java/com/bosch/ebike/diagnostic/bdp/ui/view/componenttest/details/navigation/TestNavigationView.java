package com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.details.navigation;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.statusarea.StatusAreaViewHelper;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ComponentTest;
import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.legacynavigationtile.LegacyNavigationTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.legacynavigationtile.LegacyNavigationTileViewModel;
import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.ViewTuple;
import de.saxsys.mvvmfx.utils.commands.Action;
import javafx.beans.InvalidationListener;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TestNavigationView extends BdView<TestNavigationViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(TestNavigationView.class);
   @FXML
   VBox tileContainer;
   @FXML
   VBox lstTestNavigationView;
   @FXML
   BdButton btnBack;
   @Inject
   StatusAreaViewHelper statusAreaViewHelper;
   @Inject
   UIExecutor uiExecutor;
   @Inject
   SharedProperties sharedProperties;

   @Override
   protected void doInitialize() {
      this.statusAreaViewHelper.init(this.tileContainer, this.lstTestNavigationView);
      // Bytecode: ObservableList.addListener(InvalidationListener)
      this.viewModel.getComponentTestsModel().componentTestListProperty().get().addListener((InvalidationListener) c -> this.renderTiles());
      this.viewModel.getBackButtonProperty().assign(this.btnBack);
      this.renderTiles();
   }

   private void renderTiles() {
      this.uiExecutor.execute(() -> {
         this.tileContainer.getChildren().clear();
         this.viewModel.getTestTileViewModelList().clear();
         this.viewModel.getComponentTestsModel().componentTestListProperty().get().forEach(componentTest -> {
            VBox headerBox = this.createHeaderTile(componentTest);
            this.tileContainer.getChildren().add(headerBox);
            this.addTests(componentTest);
         });
      });
   }

   private void addTests(ComponentTest componentTest) {
      componentTest.getActuatorTestModelList()
         .forEach(
            actuatorTest -> {
               ViewTuple<LegacyNavigationTileView, LegacyNavigationTileViewModel> viewTupleTestNavigationTile = FluentViewLoader.<LegacyNavigationTileView, LegacyNavigationTileViewModel>fxmlView(
                     LegacyNavigationTileView.class
                  )
                  .load();
               this.configureTilesTestNavigationMode(viewTupleTestNavigationTile);
               this.addTestIdentificationData(componentTest, actuatorTest, viewTupleTestNavigationTile);
               viewTupleTestNavigationTile.getViewModel().getPreferredLayoutHeightMode().bind(this.statusAreaViewHelper.getPreferredLayoutHeigthModeProperty());
               viewTupleTestNavigationTile.getViewModel().getPreferredIconHeightMode().bind(this.statusAreaViewHelper.getPreferredIconHeigthModeProperty());
               this.addTileClickedAction(actuatorTest, viewTupleTestNavigationTile);
               viewTupleTestNavigationTile.getViewModel().getSelectedProperty().set(false);
               viewTupleTestNavigationTile.getViewModel().getTestStatusProperty().bind(actuatorTest.getTestStatusProperty());
               this.addTitleAndSubtitle(actuatorTest, viewTupleTestNavigationTile);
               this.tileContainer.getChildren().add(viewTupleTestNavigationTile.getView());
               this.viewModel.getTestTileViewModelList().add(viewTupleTestNavigationTile.getViewModel());
            }
         );
   }

   private void addTitleAndSubtitle(
      ActuatorTestModel actuatorTestModel, ViewTuple<LegacyNavigationTileView, LegacyNavigationTileViewModel> viewTupleTestNavigationTile
   ) {
      viewTupleTestNavigationTile.getViewModel()
         .getTitleProperty()
         .bind(this.viewModel.getTestTypeVariantProperties().translate(actuatorTestModel.getTestTypeVariant()));
      viewTupleTestNavigationTile.getViewModel().getSubTitleProperty().bind(actuatorTestModel.productNameObservable());
   }

   private void addTileClickedAction(
      final ActuatorTestModel actuatorTestModel, final ViewTuple<LegacyNavigationTileView, LegacyNavigationTileViewModel> viewTupleTestNavigationTile
   ) {
      viewTupleTestNavigationTile.getViewModel()
         .setTileClickedAction(
            new Action() {
               @Override
               protected void action() {
                  if (viewTupleTestNavigationTile.getViewModel().getConnectedProperty().get()
                     && !viewTupleTestNavigationTile.getViewModel().getDeactivatedProperty().get()) {
                     TestNavigationView.LOGGER
                        .info(
                           "Triggered '{}' tile for '{}'",
                           actuatorTestModel.getTestTypeVariantName(),
                           viewTupleTestNavigationTile.getViewModel().getSubTitleProperty().get()
                        );
                     TestNavigationView.this.viewModel.selectTestNavigationTileAndFireEvent(actuatorTestModel);
                  }
               }
            }
         );
   }

   private void addTestIdentificationData(
      ComponentTest componentTest,
      ActuatorTestModel actuatorTestModel,
      ViewTuple<LegacyNavigationTileView, LegacyNavigationTileViewModel> viewTupleTestNavigationTile
   ) {
      viewTupleTestNavigationTile.getViewModel().setActuatorTestModel(actuatorTestModel);
      viewTupleTestNavigationTile.getViewModel().setTypeVariant(componentTest.getSubtypeVariant());
   }

   private void configureTilesTestNavigationMode(ViewTuple<LegacyNavigationTileView, LegacyNavigationTileViewModel> viewTupleTestNavigationTile) {
      viewTupleTestNavigationTile.getViewModel().getDeactivatedProperty().set(false);
      viewTupleTestNavigationTile.getViewModel().getConnectedProperty().set(true);
   }

   private VBox createHeaderTile(ComponentTest componentTest) {
      VBox headerBox = new VBox();
      headerBox.getStyleClass().add("statusarea-header-container");
      headerBox.setAlignment(Pos.CENTER_LEFT);
      BdLabel title = new BdLabel();
      title.textProperty().bind(this.sharedProperties.typeToProperty(componentTest.getSubtypeVariant()));
      title.getStyleClass().add("bd-font-size--16");
      title.getStyleClass().add("statusarea-header");
      title.setPreferNoEllipsis(false);
      headerBox.getChildren().add(title);
      return headerBox;
   }
}
