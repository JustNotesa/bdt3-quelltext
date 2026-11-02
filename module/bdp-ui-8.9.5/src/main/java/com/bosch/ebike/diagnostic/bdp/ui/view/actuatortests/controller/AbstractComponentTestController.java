package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller;

import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.ActuatorTestViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.google.inject.Inject;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public abstract class AbstractComponentTestController {
   @Inject
   protected Bus bus;
   protected BooleanProperty isActive = new SimpleBooleanProperty();

   public abstract void startTest(ActuatorTestViewModel viewModel);

   public abstract void stopTest();

   public ReadOnlyBooleanProperty isActiveProperty() {
      return this.isActive;
   }

   public boolean isActive() {
      return this.isActive.get();
   }
}
