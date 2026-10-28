package com.bosch.ebike.diagnostic.base.ui.control.base.property;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInput;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.StringPropertyProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.StringProperty;

public class ControlInputProperty implements ControlInput, ControlProperty<ControlInput> {
   StringPropertyProperty placeholderTextPropertyProperty = new StringPropertyProperty();
   BooleanProperty placeholderProperty = new SimpleBooleanProperty();
   StringPropertyProperty specificationTextPropertyProperty = new StringPropertyProperty();
   BooleanProperty specificationProperty = new SimpleBooleanProperty();

   @Override
   public StringProperty placeholderTextProperty() {
      return this.placeholderTextPropertyProperty.property();
   }

   @Override
   public void setPlaceholderText(String placeholderText) {
      this.placeholderTextPropertyProperty.set(placeholderText);
   }

   @Override
   public String getPlaceholderText() {
      return this.placeholderTextPropertyProperty.get();
   }

   @Override
   public ReadOnlyBooleanProperty placeholderProperty() {
      return this.placeholderProperty;
   }

   @Override
   public boolean hasPlaceholder() {
      return this.placeholderProperty().get();
   }

   @Override
   public StringProperty specificationTextProperty() {
      return this.specificationTextPropertyProperty.property();
   }

   @Override
   public void setSpecificationText(String specificationText) {
      this.specificationTextPropertyProperty.set(specificationText);
   }

   @Override
   public String getSpecificationText() {
      return this.specificationTextPropertyProperty.get();
   }

   @Override
   public ReadOnlyBooleanProperty specificationProperty() {
      return this.specificationProperty;
   }

   @Override
   public boolean hasSpecification() {
      return this.specificationProperty().get();
   }

   public void assign(ControlInput control) {
      this.placeholderTextPropertyProperty.assign(control.placeholderTextProperty());
      this.placeholderProperty.bind(control.placeholderProperty());
      this.specificationTextPropertyProperty.assign(control.specificationTextProperty());
      this.specificationProperty.bind(control.specificationProperty());
   }

   public void unassign(ControlInput boundControl) {
      this.placeholderTextPropertyProperty.unassign(boundControl.placeholderTextProperty());
      this.placeholderProperty.unbind();
      this.specificationTextPropertyProperty.unassign(boundControl.specificationTextProperty());
      this.specificationProperty.unbind();
   }
}
