package com.bosch.ebike.diagnostic.base.ui.control.icon;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.scene.paint.Paint;
import javafx.scene.text.Font;

public interface BdIconViewBase {
   ObjectProperty<Paint> fillProperty();

   void setFill(Paint fill);

   Paint getFill();

   ObjectProperty<Font> fontProperty();

   double getSize();

   ObjectProperty<BdIcon> iconProperty();

   void setIcon(BdIcon icon);

   BdIcon getIcon();

   DoubleProperty svgRefSizeProperty();

   void setSvgRefSize(double svgRefSize);

   double getSvgRefSize();
}
