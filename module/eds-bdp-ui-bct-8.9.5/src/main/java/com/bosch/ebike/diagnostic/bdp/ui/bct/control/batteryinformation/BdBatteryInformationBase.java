package com.bosch.ebike.diagnostic.bdp.ui.bct.control.batteryinformation;

import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlBaseImpl;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;

public interface BdBatteryInformationBase extends ControlBaseImpl {
   IntegerProperty percentProperty();

   IntegerProperty capacityProperty();

   BooleanProperty isGreyProperty();
}
