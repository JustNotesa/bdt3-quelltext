package com.bosch.ebike.diagnostic.bdp.ui.common.control.progressspinner;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.BooleanPropertyProperty;
import javafx.animation.RotateTransition;
import javafx.beans.property.BooleanProperty;

public class ProgressSpinnerBikeProperty implements ProgressSpinnerBikeBase, ControlProperty<ProgressSpinnerBike> {
   private final BooleanPropertyProperty isSpinningProperty = new BooleanPropertyProperty();
   private RotateTransition frontWheelRotateTransition = null;
   private RotateTransition rearWheelRotateTransition = null;

   public void assign(ProgressSpinnerBike control) {
      this.isSpinningProperty.assign(control.isSpinningProperty());
      this.frontWheelRotateTransition = control.getFrontWheelRotateTransition();
      this.rearWheelRotateTransition = control.getRearWheelRotateTransition();
   }

   public void unassign(ProgressSpinnerBike control) {
      this.isSpinningProperty.unassign(control.isSpinningProperty());
      this.frontWheelRotateTransition = null;
      this.rearWheelRotateTransition = null;
   }

   @Override
   public BooleanProperty isSpinningProperty() {
      return this.isSpinningProperty.property();
   }

   @Override
   public boolean isSpinning() {
      return this.isSpinningProperty.get();
   }

   @Override
   public void setSpinning(boolean isSpinning) {
      this.isSpinningProperty.set(isSpinning);
   }

   @Override
   public RotateTransition getFrontWheelRotateTransition() {
      if (null != this.frontWheelRotateTransition) {
         throw new IllegalStateException("trying to access value before initialization...");
      } else {
         return this.frontWheelRotateTransition;
      }
   }

   @Override
   public RotateTransition getRearWheelRotateTransition() {
      if (null != this.rearWheelRotateTransition) {
         throw new IllegalStateException("trying to access value before initialization...");
      } else {
         return this.rearWheelRotateTransition;
      }
   }
}
