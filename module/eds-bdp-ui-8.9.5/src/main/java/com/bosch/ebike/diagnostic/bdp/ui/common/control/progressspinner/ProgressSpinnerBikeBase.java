package com.bosch.ebike.diagnostic.bdp.ui.common.control.progressspinner;

import javafx.animation.RotateTransition;
import javafx.beans.property.BooleanProperty;

public interface ProgressSpinnerBikeBase {
   BooleanProperty isSpinningProperty();

   boolean isSpinning();

   void setSpinning(boolean isSpinning);

   RotateTransition getFrontWheelRotateTransition();

   RotateTransition getRearWheelRotateTransition();
}
