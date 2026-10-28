package com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.legacynavigationtile;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.ComponentIssueDetails.Severity;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.ComponentTileIconsVisibility;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.SeverityIconVisibility;
import de.saxsys.mvvmfx.utils.commands.Command;
import java.util.ArrayList;
import java.util.function.BiConsumer;
import javafx.beans.property.BooleanProperty;
import javafx.beans.value.ObservableBooleanValue;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;

public class LegacyNavigationTileView extends BdView<LegacyNavigationTileViewModel> {
   private static final String STYLECLASS_CRITICAL = "navigation-tile-state-critical";
   private static final String STYLECLASS_ERROR = "navigation-tile-state-error";
   private static final String STYLECLASS_UPDATE = "navigation-tile-state-update";
   private static final String STYLECLASS_WARNING = "navigation-tile-state-warning";
   private static final String STYLECLASS_INFORMATION = "navigation-tile-state-information";
   private static final String STYLECLASS_OK = "navigation-tile-state-ok";
   private static final String STYLECLASS_UNPROGRAMMED = "navigation-tile-state-unprogrammed";
   private static final String STYLECLASS_REMOVE = "navigation-tile-state-remove";
   private static final String STYLECLASS_NOTCONNECTED = "navigation-tile-state-not-connected";
   private static final String ICONSIZE_PREFERRED_HEIGHT = "bd-font-size--30";
   private static final String ICONSIZE_MIN_HEIGHT = "bd-font-size--24";
   private static final String STYLECLASS_NAVIGATIONTILE_CONNECTED = "connected-state";
   private static final String STYLECLASS_NAVIGATIONTILE_ACTIVE = "active-state";
   private static final String STYLECLASS_NAVIGATIONTILE_BIKENOTCONNECTED = "bike-not-connected";
   private static final PseudoClass SELECTED_PSEUDOCLASS = PseudoClass.getPseudoClass("selected");
   private static final double MAX_HEIGHT = 65.0;
   private static final double MIN_HEIGHT = 48.0;
   @FXML
   BdIconView icoState;
   @FXML
   BdLabel title;
   @FXML
   BdLabel subTitle;
   @FXML
   private HBox panNavigationTileView;

   @Override
   protected void doInitialize() {
      this.initMouseClickedAction();
      this.initBdIcon();
      this.initTexts();
      this.initLogic();
   }

   private void setPreferedLayoutHeightMode(boolean preferredHeight) {
      if (preferredHeight) {
         this.switchLayoutToPreferredHeight();
      } else {
         this.switchLayoutToMinHeight();
      }
   }

   private void setPreferredIconHeightMode(boolean preferredHeight) {
      if (preferredHeight) {
         this.switchIconSize("bd-font-size--30", "bd-font-size--24");
      } else {
         this.switchIconSize("bd-font-size--24", "bd-font-size--30");
      }
   }

   private void switchLayoutToMinHeight() {
      this.panNavigationTileView.setPrefHeight(48.0);
      this.panNavigationTileView.setMaxHeight(48.0);
      this.panNavigationTileView.setMinHeight(48.0);
      this.subTitle.setManaged(false);
      this.subTitle.setVisible(false);
   }

   private void switchIconSize(String addedStyleClass, String removeStyleClass) {
      this.icoState.getStyleClass().add(addedStyleClass);
      this.icoState.getStyleClass().remove(removeStyleClass);
   }

   private void switchLayoutToPreferredHeight() {
      this.panNavigationTileView.setMinHeight(65.0);
      this.panNavigationTileView.setPrefHeight(65.0);
      this.panNavigationTileView.setMaxHeight(65.0);
      this.subTitle.setManaged(true);
      this.subTitle.setVisible(true);
   }

   private void initMouseClickedAction() {
      this.icoState.setOnMouseClicked(event -> this.viewModel.getTileRemovedCommand().ifPresent(Command::execute));
      this.panNavigationTileView.setOnMouseClicked(event -> this.viewModel.getTileClickedCommand().ifPresent(Command::execute));
   }

   private void initLogic() {
      this.viewModel.getSelectedProperty().addListener((observable, oldValue, newValue) -> this.setSelected(newValue));
      ListenerHandle.<Boolean>createReadableFor(this.viewModel.getConnectedProperty(), () -> this.setConnected(this.viewModel.getConnectedProperty().get()))
         .readAndSubscribe();
      ListenerHandle.<Boolean>createReadableFor(
            this.viewModel.getDeactivatedProperty(), () -> this.setDeactivated(this.viewModel.getDeactivatedProperty().get())
         )
         .readAndSubscribe();
      ListenerHandle.<Boolean>createReadableFor(
            this.viewModel.getBikeNotConnectedProperty(), () -> this.setBikeNotConnected(this.viewModel.getBikeNotConnectedProperty().get())
         )
         .readAndSubscribe();
      ListenerHandle.<Boolean>createReadableFor(
            this.viewModel.getPreferredLayoutHeightMode(), () -> this.setPreferedLayoutHeightMode(this.viewModel.getPreferredLayoutHeightMode().get())
         )
         .readAndSubscribe();
      ListenerHandle.<Boolean>createReadableFor(
            this.viewModel.getPreferredIconHeightMode(), () -> this.setPreferredIconHeightMode(this.viewModel.getPreferredIconHeightMode().get())
         )
         .readAndSubscribe();
   }

   private void setDeactivated(boolean deactivate) {
      if (deactivate) {
         this.panNavigationTileView.getStyleClass().remove("active-state");
      } else {
         this.panNavigationTileView.getStyleClass().add("active-state");
      }
   }

   private void setConnected(boolean connect) {
      if (connect) {
         this.panNavigationTileView.getStyleClass().add("connected-state");
      } else {
         this.panNavigationTileView.getStyleClass().remove("connected-state");
      }
   }

   private void setBikeNotConnected(boolean bikeNotConnected) {
      if (bikeNotConnected) {
         this.panNavigationTileView.getStyleClass().add("bike-not-connected");
      } else {
         this.panNavigationTileView.getStyleClass().remove("bike-not-connected");
      }
   }

   private void setSelected(Boolean newValue) {
      if (Boolean.TRUE.equals(newValue)) {
         this.panNavigationTileView.pseudoClassStateChanged(SELECTED_PSEUDOCLASS, true);
      } else if (Boolean.FALSE.equals(newValue)) {
         this.panNavigationTileView.pseudoClassStateChanged(SELECTED_PSEUDOCLASS, false);
      }
   }

   private void initTexts() {
      this.title.textProperty().bind(this.viewModel.getTitleProperty());
      this.subTitle.textProperty().bind(this.viewModel.getSubTitleProperty());
      this.subTitle.setPreferNoEllipsis(false);
      this.subTitle.setMaxLines(1);
   }

   public void evaluateStyleClasses() {
      ArrayList<String> addedClasses = new ArrayList<>();
      ArrayList<String> removedClasses = new ArrayList<>();
      BiConsumer<ObservableBooleanValue, String> addOrRemove = (obs, clazz) -> {
         if (obs.get()) {
            addedClasses.add(clazz);
         } else {
            removedClasses.add(clazz);
         }
      };
      BooleanProperty connected = this.viewModel.getConnectedProperty();
      ComponentTileIconsVisibility componentTileIconsVisibility = this.viewModel.getComponentTileIconsVisibility();
      addOrRemove.accept(
         connected.and(componentTileIconsVisibility.getUnprogrammedIconVisible().not())
            .and(this.viewModel.getUpdateIconVisible())
            .and(this.viewModel.isLoggedInIbdProperty()),
         "navigation-tile-state-update"
      );
      SeverityIconVisibility severityIconVisibility = componentTileIconsVisibility.getSeverityIconVisibility();
      addOrRemove.accept(connected.and(componentTileIconsVisibility.getOkIconVisible()), "navigation-tile-state-ok");
      addOrRemove.accept(connected.and(componentTileIconsVisibility.getUnprogrammedIconVisible()), "navigation-tile-state-unprogrammed");
      addOrRemove.accept(connected.and(severityIconVisibility.getIconVisibility(Severity.CRITICAL_ERROR)), "navigation-tile-state-critical");
      addOrRemove.accept(connected.and(severityIconVisibility.getIconVisibility(Severity.ERROR)), "navigation-tile-state-error");
      addOrRemove.accept(connected.and(severityIconVisibility.getIconVisibility(Severity.WARNING)), "navigation-tile-state-warning");
      addOrRemove.accept(connected.and(severityIconVisibility.getIconVisibility(Severity.INFO)), "navigation-tile-state-information");
      addOrRemove.accept(this.viewModel.getRemoveProperty(), "navigation-tile-state-remove");
      addOrRemove.accept(this.viewModel.getNotConnectedIconVisible(), "navigation-tile-state-not-connected");
      this.icoState.getStyleClass().removeAll(removedClasses);
      this.icoState.getStyleClass().addAll(addedClasses);
   }

   private void initBdIcon() {
      ListenerHandle.createReadableFor(this.viewModel.getIconProperty(), this.icoState::setIcon).readAndSubscribe();
      this.viewModel.getIconColorProperty().addListener((observable, oldValue, newValue) -> this.changeIconStyleClass(oldValue, newValue));
   }

   private void changeIconStyleClass(String oldValue, String newValue) {
      if (oldValue != null) {
         this.icoState.getStyleClass().remove(oldValue);
      }

      if (newValue != null) {
         this.icoState.getStyleClass().add(newValue);
      }
   }

   public HBox getRoot() {
      return this.panNavigationTileView;
   }
}
