package com.bosch.ebike.diagnostic.bdp.ui.common.control.progressspinner;

import javafx.animation.RotateTransition;
import javafx.beans.property.BooleanProperty;

public interface ProgressSpinnerSingleIconBase {
   BooleanProperty isSpinningProperty();

   boolean isSpinning();

   void setSpinning(boolean isSpinning);

   RotateTransition getRotateTransition();
}
