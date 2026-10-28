package com.bosch.ebike.diagnostic.bdp.ui.bct.view.statusarea.tiles;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class BctComponentNavigationTileViewModel implements BdViewModel {
   public static final String STYLECLASS_CRITICAL = "navigation-tile-state-critical";
   public static final String STYLECLASS_ERROR = "navigation-tile-state-error";
   public static final String STYLECLASS_WARNING = "navigation-tile-state-warning";
   public static final String STYLECLASS_INFORMATION = "navigation-tile-state-information";
   public static final String STYLECLASS_OK = "navigation-tile-state-ok";
   public static final String STYLECLASS_STATE_IDLE = "navigation-tile-state-idle";
   public static final String STYLECLASS_STATE_SUCCESS = "navigation-tile-state-finished";
   public static final String STYLECLASS_STATE_ERROR = "navigation-tile-state-error";
   public static final String STYLECLASS_STATE_RUNNING = "navigation-tile-state-running";
   private final StringProperty iconProperty = new SimpleStringProperty();
   private final StringProperty iconColorProperty = new SimpleStringProperty();
   private final BooleanProperty updateAvailable = new SimpleBooleanProperty();
   private final ObservableList<String> stateIconStyleClasses = FXCollections.observableArrayList();
   private final StringProperty titleProperty = new SimpleStringProperty();
   private final StringProperty subTitleProperty = new SimpleStringProperty();
   private final BooleanProperty preferredLayoutHeightMode = new SimpleBooleanProperty(true);
   private final BooleanProperty preferredIconHeightMode = new SimpleBooleanProperty(true);
   private final BooleanProperty selectedProperty = new SimpleBooleanProperty();
   private final BooleanProperty deactivatedProperty = new SimpleBooleanProperty(false);
   private Runnable tileClickedCommand = () -> {};

   public void setTileClickedAction(Runnable action) {
      this.tileClickedCommand = action;
   }

   public StringProperty iconProperty() {
      return this.iconProperty;
   }

   public StringProperty iconColorProperty() {
      return this.iconColorProperty;
   }

   public StringProperty titleProperty() {
      return this.titleProperty;
   }

   public StringProperty subtitleProperty() {
      return this.subTitleProperty;
   }

   public BooleanProperty selectedProperty() {
      return this.selectedProperty;
   }

   public BooleanProperty getDeactivatedProperty() {
      return this.deactivatedProperty;
   }

   public Runnable getTileClickedCommand() {
      return this.tileClickedCommand;
   }

   public BooleanProperty getPreferredLayoutHeightMode() {
      return this.preferredLayoutHeightMode;
   }

   public BooleanProperty getPreferredIconHeightMode() {
      return this.preferredIconHeightMode;
   }

   public boolean isUpdateAvailable() {
      return this.updateAvailable.get();
   }

   public BooleanProperty updateAvailableProperty() {
      return this.updateAvailable;
   }

   public ObservableList<String> getStateIconStyleClasses() {
      return this.stateIconStyleClasses;
   }
}
