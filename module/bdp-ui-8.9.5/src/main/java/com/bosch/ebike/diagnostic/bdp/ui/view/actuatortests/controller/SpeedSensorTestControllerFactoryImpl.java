package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller;

import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.google.inject.assistedinject.Assisted;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;

public class SpeedSensorTestControllerFactoryImpl implements SpeedSensorTestControllerFactory {
   private final SpeedSensorTestControllerFactory delegate;
   private final Map<SpeedSourceConfigurationEnum, SpeedSensorTestController> controllerMap = Collections.synchronizedMap(new HashMap<>());

   @Inject
   public SpeedSensorTestControllerFactoryImpl(@Assisted SpeedSensorTestControllerFactory delegate) {
      this.delegate = delegate;
   }

   @Override
   public SpeedSensorTestController get(SpeedSourceConfigurationEnum speedSourceConfiguration) {
      return this.controllerMap.computeIfAbsent(speedSourceConfiguration, this.delegate::get);
   }
}
