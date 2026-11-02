package com.bosch.ebike.diagnostic.base.ui.control.checkbox;

import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlBaseImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlDeactivationImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlInfoImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlLabelImpl;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;

public interface BdCheckboxBase extends ControlBaseImpl, ControlInfoImpl, ControlLabelImpl, ControlDeactivationImpl {
   BooleanProperty selectedProperty();

   IntegerProperty maxLinesProperty();

   void setMaxLines(int maxLines);

   int getMaxLines();
}
