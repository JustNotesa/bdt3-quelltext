package com.bosch.ebike.diagnostic.base.ui.property.lazy;

import java.util.function.Supplier;
import javafx.beans.property.Property;

public class LazyObjectProperty<T, P extends Property<T>> extends LazyProperty<T, P> {
   public LazyObjectProperty(Supplier<P> createPropertyInstance) {
      super(createPropertyInstance);
   }
}
