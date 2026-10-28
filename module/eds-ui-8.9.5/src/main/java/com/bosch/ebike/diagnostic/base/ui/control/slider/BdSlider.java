package com.bosch.ebike.diagnostic.base.ui.control.slider;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlBaseBehavior;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import javafx.beans.binding.Bindings;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.control.Slider;
import javafx.scene.layout.StackPane;

public class BdSlider extends StackPane implements BdSliderBase {
   private final ControlBaseBehavior baseData;
   private final StringProperty unitProperty = new SimpleStringProperty();
   private final DoubleProperty stepSizeProperty = new SimpleDoubleProperty(0.0);
   private final DoubleProperty valueProperty = new SimpleDoubleProperty(0.0);
   private final DoubleProperty minValueProperty = new SimpleDoubleProperty(0.0);
   private final DoubleProperty maxValueProperty = new SimpleDoubleProperty(10.0);
   private final IntegerProperty decimalProperty = new SimpleIntegerProperty(0);
   private final BooleanProperty valueLabelVisibleProperty = new SimpleBooleanProperty(true);
   private final BooleanProperty minValueLabelVisibleProperty = new SimpleBooleanProperty(true);
   private final BooleanProperty maxValueLabelVisibleProperty = new SimpleBooleanProperty(true);
   private Slider slider;

   public BdSlider() {
      this.getStyleClass().add("bd-slider");
      this.baseData = new ControlBaseBehavior(this);
      this.setAlignment(Pos.CENTER);
      this.createLayout();
      this.customPropertyBinding();
   }

   @Override
   public ControlBase getBaseImpl() {
      return this.baseData;
   }

   @Override
   public StringProperty unitProperty() {
      return this.unitProperty;
   }

   @Override
   public void setUnit(String unit) {
      this.unitProperty().set(unit);
   }

   @Override
   public String getUnit() {
      return this.unitProperty().get();
   }

   @Override
   public DoubleProperty stepSizeProperty() {
      return this.stepSizeProperty;
   }

   @Override
   public void setStepSize(double stepSize) {
      this.stepSizeProperty().set(stepSize);
   }

   @Override
   public double getStepSize() {
      return this.stepSizeProperty().get();
   }

   @Override
   public DoubleProperty minValueProperty() {
      return this.minValueProperty;
   }

   @Override
   public void setMinValue(double minValue) {
      this.minValueProperty().set(minValue);
   }

   @Override
   public double getMinValue() {
      return this.minValueProperty().getValue();
   }

   @Override
   public DoubleProperty maxValueProperty() {
      return this.maxValueProperty;
   }

   @Override
   public void setMaxValue(double maxValue) {
      this.maxValueProperty().set(maxValue);
   }

   @Override
   public double getMaxValue() {
      return this.maxValueProperty().get();
   }

   @Override
   public DoubleProperty valueProperty() {
      return this.valueProperty;
   }

   @Override
   public void setValue(double value) {
      this.valueProperty().set(value);
   }

   @Override
   public double getValue() {
      return this.valueProperty().get();
   }

   @Override
   public IntegerProperty decimalProperty() {
      return this.decimalProperty;
   }

   @Override
   public void setDecimal(int decimal) {
      this.decimalProperty().set(decimal);
   }

   @Override
   public int getDecimal() {
      return this.decimalProperty().get();
   }

   @Override
   public BooleanProperty minValueLabelVisibleProperty() {
      return this.minValueLabelVisibleProperty;
   }

   @Override
   public void setMinValueLabelVisible(boolean minValueLabelVisible) {
      this.minValueLabelVisibleProperty().set(minValueLabelVisible);
   }

   @Override
   public boolean isMinValueLabelVisible() {
      return this.minValueLabelVisibleProperty().get();
   }

   @Override
   public BooleanProperty maxValueLabelVisibleProperty() {
      return this.maxValueLabelVisibleProperty;
   }

   @Override
   public void setMaxValueLabelVisible(boolean maxValueLabelVisible) {
      this.maxValueLabelVisibleProperty().set(maxValueLabelVisible);
   }

   @Override
   public boolean isMaxValueLabelVisible() {
      return this.maxValueLabelVisibleProperty().get();
   }

   @Override
   public BooleanProperty valueLabelVisibleProperty() {
      return this.valueLabelVisibleProperty;
   }

   @Override
   public void setValueLabelVisible(boolean valueLabelVisible) {
      this.valueLabelVisibleProperty().set(valueLabelVisible);
   }

   @Override
   public boolean isValueLabelVisible() {
      return this.valueLabelVisibleProperty().get();
   }

   private void createLayout() {
      this.slider = new Slider();
      this.slider.orientationProperty().set(Orientation.HORIZONTAL);
      this.slider.setShowTickLabels(false);
      this.slider.setShowTickMarks(false);
      this.slider.setMinorTickCount(0);
      this.slider.setBlockIncrement(1.0);
      this.slider.setSkin(new BdSliderSkin(this.slider, this));
      this.getChildren().setAll(this.slider);
   }

   private void customPropertyBinding() {
      this.slider.minProperty().bindBidirectional(this.minValueProperty());
      this.slider.maxProperty().bindBidirectional(this.maxValueProperty());
      this.slider.valueProperty().bindBidirectional(this.valueProperty());
      this.slider.snapToTicksProperty().bind(Bindings.createBooleanBinding(() -> this.getStepSize() > 0.0, this.stepSizeProperty()));
      this.slider
         .majorTickUnitProperty()
         .bind(Bindings.createDoubleBinding(() -> this.getStepSize() > 0.0 ? this.getStepSize() : 1.0, this.stepSizeProperty()));
   }

   @Override
   protected double computeMaxHeight(double width) {
      return this.computePrefHeight(width);
   }

   @Override
   public void setBackgroundType(BdBackgroundType backgroundType) {
      this.backgroundTypeProperty().set(backgroundType);
   }

   @Override
   public BdBackgroundType getBackgroundType() {
      return this.backgroundTypeProperty().get();
   }
}
