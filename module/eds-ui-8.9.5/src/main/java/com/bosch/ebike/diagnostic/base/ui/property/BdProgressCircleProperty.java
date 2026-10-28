package com.bosch.ebike.diagnostic.base.ui.property;

import com.bosch.ebike.diagnostic.base.ui.control.progresscircle.BdProgressCircle;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;

public class BdProgressCircleProperty extends BdPropertyBase {
   private final ObjectProperty<BdProgressCircle.State> stateProperty;
   private final IntegerProperty progressProperty;

   public BdProgressCircleProperty() {
      this.stateProperty = new SimpleObjectProperty<>();
      this.progressProperty = new SimpleIntegerProperty();
   }

   public BdProgressCircleProperty(BdProgressCircle.State state, int progress) {
      this.stateProperty = new SimpleObjectProperty<>(state);
      this.progressProperty = new SimpleIntegerProperty(progress);
   }

   public ObjectProperty<BdProgressCircle.State> stateProperty() {
      return this.stateProperty;
   }

   public IntegerProperty progressProperty() {
      return this.progressProperty;
   }

   public void assign(BdProgressCircle control) {
      control.stateProperty().bind(this.stateProperty());
      control.progressProperty().bind(this.progressProperty());
      control.visibleProperty().bindBidirectional(this.visibleProperty());
      control.disableProperty().bindBidirectional(this.disableProperty());
      control.managedProperty().bindBidirectional(this.managedProperty());
   }
}
