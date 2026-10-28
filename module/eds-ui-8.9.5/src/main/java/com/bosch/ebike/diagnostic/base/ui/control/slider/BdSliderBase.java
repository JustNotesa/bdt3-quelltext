package com.bosch.ebike.diagnostic.base.ui.control.slider;

import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlBaseImpl;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.StringProperty;

public interface BdSliderBase extends ControlBaseImpl {
   StringProperty unitProperty();

   void setUnit(String var1);

   String getUnit();

   DoubleProperty stepSizeProperty();

   void setStepSize(double var1);

   double getStepSize();

   DoubleProperty minValueProperty();

   void setMinValue(double var1);

   double getMinValue();

   DoubleProperty maxValueProperty();

   void setMaxValue(double var1);

   double getMaxValue();

   DoubleProperty valueProperty();

   void setValue(double var1);

   double getValue();

   IntegerProperty decimalProperty();

   void setDecimal(int var1);

   int getDecimal();

   BooleanProperty minValueLabelVisibleProperty();

   void setMinValueLabelVisible(boolean var1);

   boolean isMinValueLabelVisible();

   BooleanProperty maxValueLabelVisibleProperty();

   void setMaxValueLabelVisible(boolean var1);

   boolean isMaxValueLabelVisible();

   BooleanProperty valueLabelVisibleProperty();

   void setValueLabelVisible(boolean var1);

   boolean isValueLabelVisible();
}
