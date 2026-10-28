package com.bosch.ebike.diagnostic.base.ui.control.progressbar;

import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlBaseImpl;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.StringProperty;

public interface BdProgressBarBase extends ControlBaseImpl {
   IntegerProperty percentProperty();

   StringProperty descriptionTextProperty();

   ObjectProperty<BdIcon> iconProperty();

   ObjectProperty<BdProgressBarBase.State> stateProperty();

   ObjectProperty<BdProgressBarBase.LabelMode> labelModeProperty();

   enum LabelMode {
      INNER,
      OUTER;
   }

   enum State {
      PASSIVE,
      ACTIVE,
      ERROR,
      WARNING,
      SUCCESS,
      STATIC_ACTIVE;
   }
}
