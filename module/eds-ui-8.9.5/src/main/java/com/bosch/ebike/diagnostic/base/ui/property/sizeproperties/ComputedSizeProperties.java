package com.bosch.ebike.diagnostic.base.ui.property.sizeproperties;

import com.bosch.ebike.diagnostic.base.ui.property.lazy.LazyProperty;
import java.util.function.Function;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.geometry.Orientation;
import javafx.scene.layout.Region;
import org.jetbrains.annotations.NotNull;

public class ComputedSizeProperties {
   final LazyProperty<Number, DoubleProperty> lazyComputedMinWidthProperty;
   final LazyProperty<Number, DoubleProperty> lazyComputedMinHeightProperty;
   final LazyProperty<Number, DoubleProperty> lazyComputedPrefWidthProperty;
   final LazyProperty<Number, DoubleProperty> lazyComputedPrefHeightProperty;
   final LazyProperty<Number, DoubleProperty> lazyComputedMaxWidthProperty;
   final LazyProperty<Number, DoubleProperty> lazyComputedMaxHeightProperty;

   public ComputedSizeProperties(
      @NotNull Region owner,
      @NotNull Function<Double, Double> computeMinWidth,
      @NotNull Function<Double, Double> computeMinHeight,
      @NotNull Function<Double, Double> computePrefWidth,
      @NotNull Function<Double, Double> computePrefHeight,
      @NotNull Function<Double, Double> computeMaxWidth,
      @NotNull Function<Double, Double> computeMaxHeight
   ) {
      ReadOnlyDoubleProperty forWidthProperty = owner.getContentBias() == Orientation.VERTICAL
         ? SizeProperties.USE_COMPUTED_SIZE_PROPERTY
         : owner.widthProperty();
      ReadOnlyDoubleProperty forHeightProperty = owner.getContentBias() == Orientation.HORIZONTAL
         ? SizeProperties.USE_COMPUTED_SIZE_PROPERTY
         : owner.heightProperty();
      this.lazyComputedMinWidthProperty = new LazyProperty<>(
         () -> (DoubleProperty)SizeProperties.computedSizeProperty(owner, computeMinWidth, forHeightProperty)
      );
      this.lazyComputedMinHeightProperty = new LazyProperty<>(
         () -> (DoubleProperty)SizeProperties.computedSizeProperty(owner, computeMinHeight, forWidthProperty)
      );
      this.lazyComputedPrefWidthProperty = new LazyProperty<>(
         () -> (DoubleProperty)SizeProperties.computedSizeProperty(owner, computePrefWidth, forHeightProperty)
      );
      this.lazyComputedPrefHeightProperty = new LazyProperty<>(
         () -> (DoubleProperty)SizeProperties.computedSizeProperty(owner, computePrefHeight, forWidthProperty)
      );
      this.lazyComputedMaxWidthProperty = new LazyProperty<>(
         () -> (DoubleProperty)SizeProperties.computedSizeProperty(owner, computeMaxWidth, forHeightProperty)
      );
      this.lazyComputedMaxHeightProperty = new LazyProperty<>(
         () -> (DoubleProperty)SizeProperties.computedSizeProperty(owner, computeMaxHeight, forWidthProperty)
      );
   }

   public ReadOnlyDoubleProperty computedMinWidthProperty() {
      return this.lazyComputedMinWidthProperty.property();
   }

   public ReadOnlyDoubleProperty computedMinHeightProperty() {
      return this.lazyComputedMinHeightProperty.property();
   }

   public ReadOnlyDoubleProperty computedPrefWidthProperty() {
      return this.lazyComputedPrefWidthProperty.property();
   }

   public ReadOnlyDoubleProperty computedPrefHeightProperty() {
      return this.lazyComputedPrefHeightProperty.property();
   }

   public ReadOnlyDoubleProperty computedMaxWidthProperty() {
      return this.lazyComputedMaxWidthProperty.property();
   }

   public ReadOnlyDoubleProperty computedMaxHeightProperty() {
      return this.lazyComputedMaxHeightProperty.property();
   }
}
