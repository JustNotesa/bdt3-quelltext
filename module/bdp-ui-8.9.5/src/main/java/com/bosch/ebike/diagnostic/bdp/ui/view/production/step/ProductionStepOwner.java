package com.bosch.ebike.diagnostic.bdp.ui.view.production.step;

import javafx.scene.input.KeyCode;

public interface ProductionStepOwner {
   void requestEnterStep(ProductionStepProperty.ProductionStep var1);

   void stepDone(ProductionStepProperty.ProductionStep var1);

   boolean processKeyEvent(KeyCode var1, boolean var2);

   void inputChanged();

   int compareStep(ProductionStepProperty.ProductionStep var1, ProductionStepProperty.ProductionStep var2);
}
