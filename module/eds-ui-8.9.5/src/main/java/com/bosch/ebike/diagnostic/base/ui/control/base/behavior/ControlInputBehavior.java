package com.bosch.ebike.diagnostic.base.ui.control.base.behavior;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInput;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.css.PseudoClass;
import javafx.scene.Node;

public class ControlInputBehavior implements ControlInput {
   protected static final PseudoClass PSEUDO_CLASS_PLACEHOLDER = PseudoClass.getPseudoClass("placeholder");
   protected static final PseudoClass PSEUDO_CLASS_SPECIFICATION = PseudoClass.getPseudoClass("specification");
   protected final Node control;
   protected StringProperty _placeholderTextProperty = null;
   protected BooleanProperty _placeholderProperty = null;
   protected StringProperty _specificationTextProperty = null;
   protected BooleanProperty _specificationProperty = null;

   public ControlInputBehavior(Node control) {
      this.control = control;
   }

   public Node getControl() {
      return this.control;
   }

   @Override
   public StringProperty placeholderTextProperty() {
      if (null == this._placeholderTextProperty) {
         this._placeholderTextProperty = new SimpleStringProperty(null);
         ListenerHandle.createReadableFor(this._placeholderTextProperty, this::onPlaceholderTextChanged).subscribe();
      }

      return this._placeholderTextProperty;
   }

   @Override
   public void setPlaceholderText(String placeholderText) {
      this.placeholderTextProperty().set(placeholderText);
   }

   @Override
   public String getPlaceholderText() {
      return null != this._placeholderTextProperty ? this.placeholderTextProperty().get() : null;
   }

   protected void onPlaceholderTextChanged() {
      boolean hasPlaceholder = this.hasPlaceholder();
      this.control.pseudoClassStateChanged(PSEUDO_CLASS_PLACEHOLDER, hasPlaceholder);
      if (null != this._placeholderProperty) {
         this._placeholderProperty.set(hasPlaceholder);
      }
   }

   @Override
   public ReadOnlyBooleanProperty placeholderProperty() {
      if (null == this._placeholderProperty) {
         this._placeholderProperty = new SimpleBooleanProperty(this.hasPlaceholder());
      }

      return this._placeholderProperty;
   }

   @Override
   public boolean hasPlaceholder() {
      return null != this.getPlaceholderText();
   }

   @Override
   public StringProperty specificationTextProperty() {
      if (null == this._specificationTextProperty) {
         this._specificationTextProperty = new SimpleStringProperty(null);
         ListenerHandle.createReadableFor(this._specificationTextProperty, this::onSpecificationTextChanged).subscribe();
      }

      return this._specificationTextProperty;
   }

   @Override
   public void setSpecificationText(String specificationText) {
      this.specificationTextProperty().set(specificationText);
   }

   @Override
   public String getSpecificationText() {
      return null != this._specificationTextProperty ? this.specificationTextProperty().get() : null;
   }

   protected void onSpecificationTextChanged() {
      boolean isSpecified = this.hasSpecification();
      this.control.pseudoClassStateChanged(PSEUDO_CLASS_SPECIFICATION, isSpecified);
      if (null != this._specificationProperty) {
         this._specificationProperty.set(isSpecified);
      }
   }

   @Override
   public ReadOnlyBooleanProperty specificationProperty() {
      if (null == this._specificationProperty) {
         this._specificationProperty = new SimpleBooleanProperty(this.hasSpecification());
      }

      return this._specificationProperty;
   }

   @Override
   public boolean hasSpecification() {
      return null != this.getSpecificationText();
   }
}
