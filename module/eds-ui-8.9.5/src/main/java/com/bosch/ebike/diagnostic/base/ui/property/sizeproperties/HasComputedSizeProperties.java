package com.bosch.ebike.diagnostic.base.ui.property.sizeproperties;

import javafx.beans.property.ReadOnlyDoubleProperty;

public interface HasComputedSizeProperties {
   ReadOnlyDoubleProperty computedMinWidthProperty();

   ReadOnlyDoubleProperty computedMinHeightProperty();

   ReadOnlyDoubleProperty computedPrefWidthProperty();

   ReadOnlyDoubleProperty computedPrefHeightProperty();

   ReadOnlyDoubleProperty computedMaxWidthProperty();

   ReadOnlyDoubleProperty computedMaxHeightProperty();
}
