package com.bosch.ebike.diagnostic.bdp.ui.common.control.progressspinner;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.BooleanPropertyProperty;
import javafx.animation.RotateTransition;
import javafx.beans.property.BooleanProperty;

public class ProgressSpinnerSingleIconProperty implements ProgressSpinnerSingleIconBase, ControlProperty<ProgressSpinnerSingleIcon> {
   private final BooleanPropertyProperty isSpinningProperty = new BooleanPropertyProperty();
   private RotateTransition rotateTransition = null;

   public void assign(ProgressSpinnerSingleIcon control) {
      this.isSpinningProperty.assign(control.isSpinningProperty());
      this.rotateTransition = control.getRotateTransition();
   }

   public void unassign(ProgressSpinnerSingleIcon control) {
      this.isSpinningProperty.unassign(control.isSpinningProperty());
      this.rotateTransition = null;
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
   public RotateTransition getRotateTransition() {
      if (null != this.rotateTransition) {
         throw new IllegalStateException("trying to access value before initialization...");
      } else {
         return this.rotateTransition;
      }
   }
}
