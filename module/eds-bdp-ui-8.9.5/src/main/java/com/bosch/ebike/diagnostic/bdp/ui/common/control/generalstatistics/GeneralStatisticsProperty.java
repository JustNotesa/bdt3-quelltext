package com.bosch.ebike.diagnostic.bdp.ui.common.control.generalstatistics;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class GeneralStatisticsProperty {
   private final StringProperty manipulationDetectionCounter = new SimpleStringProperty();
   private final ObjectProperty<Long> totalDistance = new SimpleObjectProperty<>();
   private final StringProperty powerOnTime = new SimpleStringProperty();
   private final StringProperty powerOnTimeWithDriveUnit = new SimpleStringProperty();
   private final BooleanProperty manipulationDetectionCounterVisible = new SimpleBooleanProperty();

   public boolean isManipulationDetectionCounterVisible() {
      return this.manipulationDetectionCounterVisible.get();
   }

   public BooleanProperty manipulationDetectionCounterVisibleProperty() {
      return this.manipulationDetectionCounterVisible;
   }

   public void setManipulationDetectionCounterVisible(boolean manipulationDetectionCounterVisible) {
      this.manipulationDetectionCounterVisible.set(manipulationDetectionCounterVisible);
   }

   public StringProperty manipulationDetectionCounterProperty() {
      return this.manipulationDetectionCounter;
   }

   public ObjectProperty<Long> totalDistanceProperty() {
      return this.totalDistance;
   }

   public StringProperty powerOnTimeProperty() {
      return this.powerOnTime;
   }

   public StringProperty powerOnTimeWithDriveUnitProperty() {
      return this.powerOnTimeWithDriveUnit;
   }
}
