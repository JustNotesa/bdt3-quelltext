package com.bosch.ebike.diagnostic.bdp.ui.bct.view.statusarea;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.statusarea.tiles.BctComponentNavigationTileView;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.statusarea.tiles.BctComponentNavigationTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcherArgumentless;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.statusarea.StatusAreaViewHelper;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctBatterySpecialState;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainType;
import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javax.inject.Inject;

public class BctStatusAreaView extends BdView<BctStatusAreaViewModel> {
   @Inject
   protected SharedProperties properties;
   @FXML
   private VBox lstComponents;
   @FXML
   private VBox lstActions;
   @FXML
   private BdText componentsHeader;
   @FXML
   private BdText actionsHeader;
   @FXML
   private VBox lstWrapper;
   @FXML
   private VBox lstStatusArea;
   @FXML
   private BdButton btnBack;
   @Inject
   private StatusAreaViewHelper statusAreaViewHelper;
   @Inject
   private UserActionEventPublisher eventPublisher;
   @Inject
   private UiThreadDispatcherArgumentless redrawDispatcher;
   private final Map<BctDomainElement, ViewTuple<BctComponentNavigationTileView, BctComponentNavigationTileViewModel>> bctNavigationTileViewTupleMap = Collections.synchronizedMap(
      new HashMap<>()
   );

   @Override
   protected void doInitialize() {
      this.statusAreaViewHelper.init(this.lstWrapper, this.lstStatusArea);
      this.lstWrapper.prefWidthProperty().bind(this.lstStatusArea.widthProperty());
      this.configureBackToOverviewButton();
      this.configureRedraw();
      this.configureTexts();
   }

   private void configureTexts() {
      this.actionsHeader.textProperty().bind(this.viewModel.getBctOverviewTexts().actions());
      this.componentsHeader.textProperty().bind(this.viewModel.getSharedTexts().components());
   }

   private void configureRedraw() {
      this.viewModel.setOnRedraw(() -> this.redrawDispatcher.callOnThread());
      this.redrawDispatcher.setCallback(this::redraw);
      this.viewModel.selectedComponentProperty().addListener(obj -> this.redrawDispatcher.callOnThread());
   }

   private void configureBackToOverviewButton() {
      this.btnBack.labelTextProperty().bind(this.viewModel.getStatusAreaTexts().backToOverview());
      this.viewModel.getBackButtonProperty().assign(this.btnBack);
      this.btnBack.onActionProperty().set(event -> this.eventPublisher.publishEvent(MenuItem.BCT));
   }

   private void redraw() {
      this.clearNodeContainers();

      for (BctDomainElement value : BctDomainElement.values()) {
         if (value != BctDomainElement.UNKNOWN) {
            ViewTuple<BctComponentNavigationTileView, BctComponentNavigationTileViewModel> bctComponentNavigationTileViewTuple = this.bctNavigationTileViewTupleMap
               .computeIfAbsent(
                  value,
                  bctDomainComponents -> FluentViewLoader.<BctComponentNavigationTileView, BctComponentNavigationTileViewModel>fxmlView(
                        BctComponentNavigationTileView.class
                     )
                     .load()
               );
            BctComponentNavigationTileViewModel bctComponentNavigationTileViewModel = bctComponentNavigationTileViewTuple.getViewModel();
            this.configureClickedAction(value, bctComponentNavigationTileViewModel);
            this.configureTexts(value, bctComponentNavigationTileViewModel);
            this.configureStyleClasses(value, bctComponentNavigationTileViewModel);
            this.configureIsSelected(value, bctComponentNavigationTileViewModel);
            this.configureLayout(bctComponentNavigationTileViewModel);
            this.addTile(value, bctComponentNavigationTileViewTuple);
         }
      }
   }

   private void addTile(
      BctDomainElement value, ViewTuple<BctComponentNavigationTileView, BctComponentNavigationTileViewModel> bctComponentNavigationTileViewTuple
   ) {
      if (value.getBctDomainType() == BctDomainType.COMPONENT) {
         this.lstComponents.getChildren().add(bctComponentNavigationTileViewTuple.getView());
      } else if (value.getBctDomainType() == BctDomainType.ACTION) {
         this.lstActions.getChildren().add(bctComponentNavigationTileViewTuple.getView());
      }
   }

   private void clearNodeContainers() {
      this.lstComponents.getChildren().clear();
      this.lstActions.getChildren().clear();
   }

   private void configureIsSelected(BctDomainElement value, BctComponentNavigationTileViewModel bctComponentNavigationTileViewModel) {
      bctComponentNavigationTileViewModel.selectedProperty().set(value == this.viewModel.selectedComponentProperty().get());
   }

   private void configureLayout(BctComponentNavigationTileViewModel bctComponentNavigationTileViewModel) {
      bctComponentNavigationTileViewModel.getPreferredLayoutHeightMode().bind(this.statusAreaViewHelper.getPreferredLayoutHeigthModeProperty());
      bctComponentNavigationTileViewModel.getPreferredIconHeightMode().bind(this.statusAreaViewHelper.getPreferredIconHeigthModeProperty());
   }

   private void configureClickedAction(BctDomainElement value, BctComponentNavigationTileViewModel bctComponentNavigationTileViewModel) {
      bctComponentNavigationTileViewModel.setTileClickedAction(() -> {
         if (!bctComponentNavigationTileViewModel.getDeactivatedProperty().get()) {
            this.viewModel.setSelectedComponent(value);
         }
      });
   }

   protected void configureTexts(BctDomainElement value, BctComponentNavigationTileViewModel bctComponentNavigationTileViewModel) {
      switch (value) {
         case BCT:
            bctComponentNavigationTileViewModel.titleProperty().bind(this.viewModel.getSharedTexts().bct());
            bctComponentNavigationTileViewModel.subtitleProperty().set("BCT3990");
            break;
         case BATTERY:
            bctComponentNavigationTileViewModel.titleProperty().bind(this.viewModel.getSharedTexts().battery());
            bctComponentNavigationTileViewModel.subtitleProperty().bind(this.viewModel.getBbpProductCode());
            break;
         case CAPACITY_TEST:
            bctComponentNavigationTileViewModel.titleProperty().bind(this.viewModel.getBctOverviewTexts().batteryCapacityTest());
            bctComponentNavigationTileViewModel.subtitleProperty().bind(this.viewModel.getBbpProductCode());
            break;
         case WINTER_STORAGE:
            bctComponentNavigationTileViewModel.titleProperty().bind(this.viewModel.getBctOverviewTexts().prepareWinterStorage());
            bctComponentNavigationTileViewModel.subtitleProperty().bind(this.viewModel.getBbpProductCode());
         case UNKNOWN:
      }
   }

   protected void configureStyleClasses(BctDomainElement value, BctComponentNavigationTileViewModel bctComponentNavigationTileViewModel) {
      switch (value) {
         case BCT:
            bctComponentNavigationTileViewModel.getStateIconStyleClasses().setAll(this.viewModel.getStateIconStyleClasses());
            break;
         case BATTERY:
            if (this.viewModel.getBatterySpecialStates() == BctBatterySpecialState.NOT_CONNECTED
               || this.viewModel.getBatterySpecialStates() == BctBatterySpecialState.LIVE_DATA) {
               bctComponentNavigationTileViewModel.getStateIconStyleClasses().remove(BdIcon.SAVE.getStyleClass());
            }

            if (this.viewModel.getBatterySpecialStates() == BctBatterySpecialState.STORED_DATA) {
               bctComponentNavigationTileViewModel.getStateIconStyleClasses().setAll(BdIcon.SAVE.getStyleClass());
            }
            break;
         case CAPACITY_TEST:
            switch (this.viewModel.getOperationState()) {
               case MEASUREMENT_ERROR:
               case MEASUREMENT_INTERRUPTED:
                  bctComponentNavigationTileViewModel.getStateIconStyleClasses().setAll("navigation-tile-state-error");
                  return;
               case MEASUREMENT_FINISHED:
                  bctComponentNavigationTileViewModel.getStateIconStyleClasses().setAll("navigation-tile-state-finished");
                  return;
               case MEASUREMENT_RUNNING:
                  bctComponentNavigationTileViewModel.getStateIconStyleClasses().setAll("navigation-tile-state-running");
                  return;
               default:
                  bctComponentNavigationTileViewModel.getStateIconStyleClasses().setAll("navigation-tile-state-idle");
                  return;
            }
         case WINTER_STORAGE:
            switch (this.viewModel.getOperationState()) {
               case DISCHARGE_ERROR:
               case DISCHARGE_INTERRUPTED:
                  bctComponentNavigationTileViewModel.getStateIconStyleClasses().setAll("navigation-tile-state-error");
                  break;
               case DISCHARGE_FINISHED:
                  bctComponentNavigationTileViewModel.getStateIconStyleClasses().setAll("navigation-tile-state-finished");
                  break;
               case DISCHARGE_RUNNING:
                  bctComponentNavigationTileViewModel.getStateIconStyleClasses().setAll("navigation-tile-state-running");
                  break;
               default:
                  bctComponentNavigationTileViewModel.getStateIconStyleClasses().setAll("navigation-tile-state-idle");
            }
      }
   }
}
