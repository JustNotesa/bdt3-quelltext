package com.bosch.ebike.diagnostic.base.ui.property.sizeproperties;

import javafx.beans.property.ReadOnlyDoubleProperty;

public interface HasComputedSizePropertiesImpl extends HasComputedSizeProperties {
   ComputedSizeProperties getComputedSizeProperties();

   @Override
   default ReadOnlyDoubleProperty computedMinWidthProperty() {
      return this.getComputedSizeProperties().computedMinWidthProperty();
   }

   @Override
   default ReadOnlyDoubleProperty computedMinHeightProperty() {
      return this.getComputedSizeProperties().computedMinHeightProperty();
   }

   @Override
   default ReadOnlyDoubleProperty computedPrefWidthProperty() {
      return this.getComputedSizeProperties().computedPrefWidthProperty();
   }

   @Override
   default ReadOnlyDoubleProperty computedPrefHeightProperty() {
      return this.getComputedSizeProperties().computedPrefHeightProperty();
   }

   @Override
   default ReadOnlyDoubleProperty computedMaxWidthProperty() {
      return this.getComputedSizeProperties().computedMaxWidthProperty();
   }

   @Override
   default ReadOnlyDoubleProperty computedMaxHeightProperty() {
      return this.getComputedSizeProperties().computedMaxHeightProperty();
   }
}
