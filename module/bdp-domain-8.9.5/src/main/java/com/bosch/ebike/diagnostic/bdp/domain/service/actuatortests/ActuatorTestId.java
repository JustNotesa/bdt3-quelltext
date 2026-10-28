package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestId;",
         "",
         "(Ljava/lang/String;I)V",
         "BRC_BUTTON_TEST",
         "BRC_LED_TEST",
         "BRC_LCD_TEST",
         "AMBIENT_LIGHT_SENSOR_TEST",
         "BRC3300_BUTTON_TEST",
         "BBP_BUTTON_TEST",
         "BBP_LED_TEST",
         "LIGHT_POWER_PORT_TEST",
         "REED_SPEED_SENSOR_TEST",
         "RIM_SPEED_SENSOR_TEST",
         "ABS_REAR_SENSOR_TEST",
         "ABS_WSS_TEST",
         "bdp-domain"
   }
)
public enum ActuatorTestId {
   BRC_BUTTON_TEST,
   BRC_LED_TEST,
   BRC_LCD_TEST,
   AMBIENT_LIGHT_SENSOR_TEST,
   BRC3300_BUTTON_TEST,
   BBP_BUTTON_TEST,
   BBP_LED_TEST,
   LIGHT_POWER_PORT_TEST,
   REED_SPEED_SENSOR_TEST,
   RIM_SPEED_SENSOR_TEST,
   ABS_REAR_SENSOR_TEST,
   ABS_WSS_TEST;

   private static final ActuatorTestId[] $VALUES = $values();

   private static final ActuatorTestId[] $values() {
      return new ActuatorTestId[]{
         BRC_BUTTON_TEST,
         BRC_LED_TEST,
         BRC_LCD_TEST,
         AMBIENT_LIGHT_SENSOR_TEST,
         BRC3300_BUTTON_TEST,
         BBP_BUTTON_TEST,
         BBP_LED_TEST,
         LIGHT_POWER_PORT_TEST,
         REED_SPEED_SENSOR_TEST,
         RIM_SPEED_SENSOR_TEST,
         ABS_REAR_SENSOR_TEST,
         ABS_WSS_TEST
      };
   }
}
