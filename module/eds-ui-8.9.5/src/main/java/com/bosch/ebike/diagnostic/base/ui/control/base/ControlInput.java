package com.bosch.ebike.diagnostic.base.ui.control.base;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.StringProperty;

public interface ControlInput {
   StringProperty placeholderTextProperty();

   void setPlaceholderText(String placeholderText);

   String getPlaceholderText();

   ReadOnlyBooleanProperty placeholderProperty();

   boolean hasPlaceholder();

   default StringExpression placeholderExpression() {
      return Bindings.createStringBinding(
         () -> this.hasPlaceholder() ? "- " + this.placeholderTextProperty().get() + " -" : null, this.placeholderTextProperty()
      );
   }

   default String getPlaceholderExpression() {
      return this.placeholderExpression().getValue();
   }

   StringProperty specificationTextProperty();

   void setSpecificationText(String specificationText);

   String getSpecificationText();

   ReadOnlyBooleanProperty specificationProperty();

   boolean hasSpecification();

   default StringExpression specificationExpression() {
      return Bindings.createStringBinding(() -> this.hasSpecification() ? " (" + this.getSpecificationText() + ")" : null, this.specificationTextProperty());
   }

   default String getSpecificationExpression() {
      return this.specificationExpression().get();
   }
}
