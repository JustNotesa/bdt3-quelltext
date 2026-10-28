package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared;

import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.StringProperty;

public interface System {
   StringProperty displayLanguageProperty();

   ObjectProperty<TimeFormatEnum> timeFormatProperty();

   ObjectProperty<UnitEnum> lengthUnitProperty();

   ObjectProperty<EConnectModuleReadiness> connectModuleReadinessProperty();

   ObjectProperty<Boolean> rangeExtenderReadinessProperty();
}
