package com.bosch.ebike.diagnostic.base.ui.control;

import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.ComputedSizeProperties;
import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.HasComputedSizePropertiesImpl;
import javafx.scene.Node;
import javafx.scene.layout.HBox;

public class BdHBox extends HBox implements HasComputedSizePropertiesImpl {
   final ComputedSizeProperties computedSizeProperties = new ComputedSizeProperties(
      this,
      x$0 -> this.computeMinWidth(x$0),
      x$0 -> this.computeMinHeight(x$0),
      x$0 -> this.computePrefWidth(x$0),
      x$0 -> this.computePrefHeight(x$0),
      x$0 -> this.computeMaxWidth(x$0),
      x$0 -> this.computeMaxHeight(x$0)
   );

   public BdHBox() {
   }

   public BdHBox(Node... children) {
      this();
      this.getChildren().addAll(children);
   }

   @Override
   public ComputedSizeProperties getComputedSizeProperties() {
      return this.computedSizeProperties;
   }
}
