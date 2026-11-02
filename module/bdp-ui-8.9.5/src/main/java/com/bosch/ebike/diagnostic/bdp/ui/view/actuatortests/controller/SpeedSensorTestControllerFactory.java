package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller;

import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;

public interface SpeedSensorTestControllerFactory {
   SpeedSensorTestController get(SpeedSourceConfigurationEnum speedSourceConfiguration);
}
