package com.bosch.ebike.diagnostic.bdp.ui.view.production.step;

import javafx.scene.input.KeyCode;

public interface ProductionStepOwner {
   void requestEnterStep(ProductionStepProperty.ProductionStep step);

   void stepDone(ProductionStepProperty.ProductionStep step);

   boolean processKeyEvent(KeyCode keyCode, boolean isShiftDown);

   void inputChanged();

   int compareStep(ProductionStepProperty.ProductionStep s1, ProductionStepProperty.ProductionStep s2);
}
