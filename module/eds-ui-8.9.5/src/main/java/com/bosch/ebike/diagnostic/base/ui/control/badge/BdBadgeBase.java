package com.bosch.ebike.diagnostic.base.ui.control.badge;

import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlInfoImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlLabelImpl;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;

public interface BdBadgeBase extends ControlLabelImpl, ControlInfoImpl {
   DoubleProperty indentXProperty();

   void setIndentX(double var1);

   double getIndentX();

   DoubleProperty indentYProperty();

   void setIndentY(double var1);

   double getIndentY();

   DoubleProperty radiusPaddingProperty();

   void setRadiusPadding(double var1);

   double getRadiusPadding();

   ReadOnlyBooleanProperty showingProperty();

   boolean isShowing();
}
