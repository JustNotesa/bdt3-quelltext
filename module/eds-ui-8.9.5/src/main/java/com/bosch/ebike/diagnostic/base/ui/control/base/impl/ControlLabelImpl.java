package com.bosch.ebike.diagnostic.base.ui.control.base.impl;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLabel;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.StringProperty;

public interface ControlLabelImpl extends ControlLabel {
   @Override
   default StringProperty labelTextProperty() {
      return this.getLabelImpl().labelTextProperty();
   }

   @Override
   default void setLabelText(String labelText) {
      this.getLabelImpl().setLabelText(labelText);
   }

   @Override
   default String getLabelText() {
      return this.getLabelImpl().getLabelText();
   }

   @Override
   default ReadOnlyBooleanProperty labelProperty() {
      return this.getLabelImpl().labelProperty();
   }

   @Override
   default boolean hasLabel() {
      return this.getLabelImpl().hasLabel();
   }

   @Override
   default StringProperty asteriskTextProperty() {
      return this.getLabelImpl().asteriskTextProperty();
   }

   @Override
   default void setAsteriskText(String asteriskText) {
      this.getLabelImpl().setAsteriskText(asteriskText);
   }

   @Override
   default String getAsteriskText() {
      return this.getLabelImpl().getAsteriskText();
   }

   @Override
   default ReadOnlyBooleanProperty asteriskProperty() {
      return this.getLabelImpl().asteriskProperty();
   }

   @Override
   default boolean hasAsterisk() {
      return this.getLabelImpl().hasAsterisk();
   }

   ControlLabel getLabelImpl();
}
