package com.bosch.ebike.diagnostic.base.ui.control.textarea;

import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlBaseImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlDeactivationImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlInfoImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlInputImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlLabelImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlValidationImpl;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.StringProperty;

public interface BdTextAreaBase extends ControlBaseImpl, ControlInputImpl, ControlValidationImpl, ControlInfoImpl, ControlLabelImpl, ControlDeactivationImpl {
   StringProperty textProperty();

   BooleanProperty editableProperty();
}
