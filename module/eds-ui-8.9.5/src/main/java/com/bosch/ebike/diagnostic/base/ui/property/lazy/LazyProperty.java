package com.bosch.ebike.diagnostic.base.ui.property.lazy;

import java.util.function.Supplier;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.Property;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class LazyProperty<T, P extends Property<T>> {
   protected P _property = (P)null;
   protected Supplier<P> createPropertyInstance;
   protected BooleanProperty _initializedProperty = null;

   public LazyProperty(Supplier<P> createPropertyInstance) {
      this.createPropertyInstance = createPropertyInstance;
   }

   public P property() {
      if (null == this._property) {
         this._property = this.createPropertyInstance.get();
         if (null != this._initializedProperty) {
            this._initializedProperty.set(true);
         }
      }

      return this._property;
   }

   public void set(T value) {
      this.property().setValue(value);
   }

   public T get() {
      if (!this.isInitialized()) {
         throw new IllegalStateException("trying to access value before initialization...");
      } else {
         return this.property().getValue();
      }
   }

   public ReadOnlyBooleanProperty initializedProperty() {
      if (null == this._initializedProperty) {
         this._initializedProperty = new SimpleBooleanProperty(this.isInitialized());
      }

      return this._initializedProperty;
   }

   public boolean isInitialized() {
      return null != this._property;
   }
}
