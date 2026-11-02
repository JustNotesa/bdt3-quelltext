package com.bosch.ebike.diagnostic.base.ui.control.slider;

import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlBaseImpl;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.StringProperty;

public interface BdSliderBase extends ControlBaseImpl {
   StringProperty unitProperty();

   void setUnit(String unit);

   String getUnit();

   DoubleProperty stepSizeProperty();

   void setStepSize(double stepSize);

   double getStepSize();

   DoubleProperty minValueProperty();

   void setMinValue(double minValue);

   double getMinValue();

   DoubleProperty maxValueProperty();

   void setMaxValue(double maxValue);

   double getMaxValue();

   DoubleProperty valueProperty();

   void setValue(double value);

   double getValue();

   IntegerProperty decimalProperty();

   void setDecimal(int decimal);

   int getDecimal();

   BooleanProperty minValueLabelVisibleProperty();

   void setMinValueLabelVisible(boolean minValueLabelVisible);

   boolean isMinValueLabelVisible();

   BooleanProperty maxValueLabelVisibleProperty();

   void setMaxValueLabelVisible(boolean maxValueLabelVisible);

   boolean isMaxValueLabelVisible();

   BooleanProperty valueLabelVisibleProperty();

   void setValueLabelVisible(boolean valueLabelVisible);

   boolean isValueLabelVisible();
}
