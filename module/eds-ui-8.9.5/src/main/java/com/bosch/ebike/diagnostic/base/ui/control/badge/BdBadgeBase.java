package com.bosch.ebike.diagnostic.base.ui.control.badge;

import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlInfoImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlLabelImpl;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;

public interface BdBadgeBase extends ControlLabelImpl, ControlInfoImpl {
   DoubleProperty indentXProperty();

   void setIndentX(double indentX);

   double getIndentX();

   DoubleProperty indentYProperty();

   void setIndentY(double indentY);

   double getIndentY();

   DoubleProperty radiusPaddingProperty();

   void setRadiusPadding(double radiusPadding);

   double getRadiusPadding();

   ReadOnlyBooleanProperty showingProperty();

   boolean isShowing();
}
