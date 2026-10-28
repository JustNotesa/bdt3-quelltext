package com.bosch.ebike.diagnostic.base.ui.control.slider;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlBaseProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.BooleanPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.DoublePropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.IntegerPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.StringPropertyProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.StringProperty;

public class BdSliderProperty implements BdSliderBase, ControlNodeImpl, ControlProperty<BdSlider> {
   private final ControlNodeProperty nodeProperty = new ControlNodeProperty();
   private final ControlBaseProperty baseProperty = new ControlBaseProperty();
   private final StringPropertyProperty lazyUnitProperty = new StringPropertyProperty();
   private final DoublePropertyProperty lazyStepSizeProperty = new DoublePropertyProperty();
   private final DoublePropertyProperty lazyMinValueProperty = new DoublePropertyProperty();
   private final DoublePropertyProperty lazyMaxValueProperty = new DoublePropertyProperty();
   private final DoublePropertyProperty lazyValueProperty = new DoublePropertyProperty();
   private final IntegerPropertyProperty lazyDecimalProperty = new IntegerPropertyProperty();
   private final BooleanPropertyProperty lazyMinValueLabelVisibleProperty = new BooleanPropertyProperty();
   private final BooleanPropertyProperty lazyMaxValueLabelVisibleProperty = new BooleanPropertyProperty();
   private final BooleanPropertyProperty lazyValueLabelVisibleProperty = new BooleanPropertyProperty();

   public ControlNodeProperty getNodeImpl() {
      return this.nodeProperty;
   }

   public ControlBaseProperty getBaseImpl() {
      return this.baseProperty;
   }

   @Override
   public StringProperty unitProperty() {
      return this.lazyUnitProperty.property();
   }

   @Override
   public void setUnit(String unit) {
      this.lazyUnitProperty.set(unit);
   }

   @Override
   public String getUnit() {
      return this.lazyUnitProperty.get();
   }

   @Override
   public DoubleProperty stepSizeProperty() {
      return this.lazyStepSizeProperty.property();
   }

   @Override
   public void setStepSize(double stepSize) {
      this.lazyStepSizeProperty.set(stepSize);
   }

   @Override
   public double getStepSize() {
      return this.lazyStepSizeProperty.get().doubleValue();
   }

   @Override
   public DoubleProperty minValueProperty() {
      return this.lazyMinValueProperty.property();
   }

   @Override
   public void setMinValue(double minValue) {
      this.lazyMinValueProperty.set(minValue);
   }

   @Override
   public double getMinValue() {
      return this.lazyMinValueProperty.get().doubleValue();
   }

   @Override
   public DoubleProperty maxValueProperty() {
      return this.lazyMaxValueProperty.property();
   }

   @Override
   public void setMaxValue(double maxValue) {
      this.lazyMaxValueProperty.set(maxValue);
   }

   @Override
   public double getMaxValue() {
      return this.lazyMaxValueProperty.get().doubleValue();
   }

   @Override
   public DoubleProperty valueProperty() {
      return this.lazyValueProperty.property();
   }

   @Override
   public void setValue(double value) {
      this.lazyValueProperty.set(value);
   }

   @Override
   public double getValue() {
      return this.lazyValueProperty.get().doubleValue();
   }

   @Override
   public IntegerProperty decimalProperty() {
      return this.lazyDecimalProperty.property();
   }

   @Override
   public void setDecimal(int decimal) {
      this.lazyDecimalProperty.set(decimal);
   }

   @Override
   public int getDecimal() {
      return this.lazyDecimalProperty.get().intValue();
   }

   @Override
   public BooleanProperty minValueLabelVisibleProperty() {
      return this.lazyMinValueLabelVisibleProperty.property();
   }

   @Override
   public void setMinValueLabelVisible(boolean minValueLabelVisible) {
      this.lazyMinValueLabelVisibleProperty.set(minValueLabelVisible);
   }

   @Override
   public boolean isMinValueLabelVisible() {
      return this.lazyMinValueLabelVisibleProperty.get();
   }

   @Override
   public BooleanProperty maxValueLabelVisibleProperty() {
      return this.lazyMaxValueLabelVisibleProperty.property();
   }

   @Override
   public void setMaxValueLabelVisible(boolean maxValueLabelVisible) {
      this.lazyMaxValueLabelVisibleProperty.set(maxValueLabelVisible);
   }

   @Override
   public boolean isMaxValueLabelVisible() {
      return this.lazyMaxValueLabelVisibleProperty.get();
   }

   @Override
   public BooleanProperty valueLabelVisibleProperty() {
      return this.lazyValueLabelVisibleProperty.property();
   }

   @Override
   public void setValueLabelVisible(boolean valueLabelVisible) {
      this.lazyValueLabelVisibleProperty.set(valueLabelVisible);
   }

   @Override
   public boolean isValueLabelVisible() {
      return this.lazyValueLabelVisibleProperty.get();
   }

   public void assign(BdSlider control) {
      this.nodeProperty.assign(control);
      this.baseProperty.assign(control);
      this.lazyUnitProperty.assign(control.unitProperty());
      this.lazyStepSizeProperty.assign(control.stepSizeProperty());
      this.lazyMinValueProperty.assign(control.minValueProperty());
      this.lazyMaxValueProperty.assign(control.maxValueProperty());
      this.lazyValueProperty.assign(control.valueProperty());
      this.lazyDecimalProperty.assign(control.decimalProperty());
      this.lazyMinValueLabelVisibleProperty.assign(control.minValueLabelVisibleProperty());
      this.lazyMaxValueLabelVisibleProperty.assign(control.maxValueLabelVisibleProperty());
      this.lazyValueLabelVisibleProperty.assign(control.valueLabelVisibleProperty());
   }

   public void unassign(BdSlider boundControl) {
      this.nodeProperty.unassign(boundControl);
      this.baseProperty.unassign(boundControl);
      this.lazyUnitProperty.unassign(boundControl.unitProperty());
      this.lazyStepSizeProperty.unassign(boundControl.stepSizeProperty());
      this.lazyMinValueProperty.unassign(boundControl.minValueProperty());
      this.lazyMaxValueProperty.unassign(boundControl.maxValueProperty());
      this.lazyValueProperty.unassign(boundControl.valueProperty());
      this.lazyDecimalProperty.unassign(boundControl.decimalProperty());
      this.lazyMinValueLabelVisibleProperty.unassign(boundControl.minValueLabelVisibleProperty());
      this.lazyMaxValueLabelVisibleProperty.unassign(boundControl.maxValueLabelVisibleProperty());
      this.lazyValueLabelVisibleProperty.unassign(boundControl.valueLabelVisibleProperty());
   }
}
