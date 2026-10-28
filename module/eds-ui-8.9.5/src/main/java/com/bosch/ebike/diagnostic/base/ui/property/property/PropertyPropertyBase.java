package com.bosch.ebike.diagnostic.base.ui.property.property;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.property.lazy.LazyObjectProperty;
import java.util.function.Supplier;
import javafx.beans.property.Property;

public class PropertyPropertyBase<T, P extends Property<T>> extends LazyObjectProperty<T, P> implements ControlProperty<P> {
   public PropertyPropertyBase(Supplier<P> createPropertyInstance) {
      super(createPropertyInstance);
   }

   public void assign(P partnerProperty) {
      if (this.isInitialized()) {
         partnerProperty.bindBidirectional(this.property());
      } else {
         this.property().bindBidirectional(partnerProperty);
      }
   }

   public void unassign(P partnerProperty) {
      this.property().unbindBidirectional(partnerProperty);
   }
}
