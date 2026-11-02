package com.bosch.ebike.diagnostic.base.ui.control.base;

import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import javafx.beans.property.ObjectProperty;

public interface ControlBase {
   ObjectProperty<BdBackgroundType> backgroundTypeProperty();

   void setBackgroundType(BdBackgroundType backgroundType);

   BdBackgroundType getBackgroundType();
}
