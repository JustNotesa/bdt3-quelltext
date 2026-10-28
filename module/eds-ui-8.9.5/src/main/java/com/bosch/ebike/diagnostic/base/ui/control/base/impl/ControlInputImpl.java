package com.bosch.ebike.diagnostic.base.ui.control.base.impl;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInput;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.StringProperty;

public interface ControlInputImpl extends ControlInput {
   @Override
   default StringProperty placeholderTextProperty() {
      return this.getInputImpl().placeholderTextProperty();
   }

   @Override
   default void setPlaceholderText(String placeholderText) {
      this.getInputImpl().setPlaceholderText(placeholderText);
   }

   @Override
   default String getPlaceholderText() {
      return this.getInputImpl().getPlaceholderText();
   }

   @Override
   default ReadOnlyBooleanProperty placeholderProperty() {
      return this.getInputImpl().placeholderProperty();
   }

   @Override
   default boolean hasPlaceholder() {
      return this.getInputImpl().hasPlaceholder();
   }

   @Override
   default StringProperty specificationTextProperty() {
      return this.getInputImpl().specificationTextProperty();
   }

   @Override
   default void setSpecificationText(String specificationText) {
      this.getInputImpl().setSpecificationText(specificationText);
   }

   @Override
   default String getSpecificationText() {
      return this.getInputImpl().getSpecificationText();
   }

   @Override
   default ReadOnlyBooleanProperty specificationProperty() {
      return this.getInputImpl().specificationProperty();
   }

   @Override
   default boolean hasSpecification() {
      return this.getInputImpl().hasSpecification();
   }

   ControlInput getInputImpl();
}
