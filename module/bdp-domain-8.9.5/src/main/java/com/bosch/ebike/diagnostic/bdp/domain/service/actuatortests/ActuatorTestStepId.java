package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b\u00a8\u0006\u001c",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestStepId;",
         "",
         "(Ljava/lang/String;I)V",
         "BRC_BUTTON_PLUS",
         "BRC_BUTTON_MINUS",
         "BRC_BUTTON_LEFT",
         "BRC_BUTTON_RIGHT",
         "BRC_BUTTON_CENTER",
         "BRC_BUTTON_POWER",
         "BRC_BUTTON_MODE",
         "ILLUMINATE_SENSOR",
         "DARKEN_SENSOR",
         "BRC_LED_RED",
         "BRC_LED_GREEN",
         "BRC_LED_BLUE",
         "BRC_LED_ORANGE",
         "BRC_LCD_RED",
         "BRC_LCD_GREEN",
         "BRC_LCD_BLUE",
         "BRC_LCD_WHITE",
         "BBP_LED_BLUE",
         "LIGHT_POWER_PORT_STEP",
         "REED_SENSOR",
         "RIM_SENSOR",
         "BBP_BUTTON_POWER",
         "ABS_REAR_SENSOR_STEP",
         "ABS_WSS_FRONT_WHEEL",
         "ABS_WSS_REAR_WHEEL",
         "bdp-domain"
   }
)
public enum ActuatorTestStepId {
   BRC_BUTTON_PLUS,
   BRC_BUTTON_MINUS,
   BRC_BUTTON_LEFT,
   BRC_BUTTON_RIGHT,
   BRC_BUTTON_CENTER,
   BRC_BUTTON_POWER,
   BRC_BUTTON_MODE,
   ILLUMINATE_SENSOR,
   DARKEN_SENSOR,
   BRC_LED_RED,
   BRC_LED_GREEN,
   BRC_LED_BLUE,
   BRC_LED_ORANGE,
   BRC_LCD_RED,
   BRC_LCD_GREEN,
   BRC_LCD_BLUE,
   BRC_LCD_WHITE,
   BBP_LED_BLUE,
   LIGHT_POWER_PORT_STEP,
   REED_SENSOR,
   RIM_SENSOR,
   BBP_BUTTON_POWER,
   ABS_REAR_SENSOR_STEP,
   ABS_WSS_FRONT_WHEEL,
   ABS_WSS_REAR_WHEEL;

   private static final ActuatorTestStepId[] $VALUES = $values();

   private static final ActuatorTestStepId[] $values() {
      return new ActuatorTestStepId[]{
         BRC_BUTTON_PLUS,
         BRC_BUTTON_MINUS,
         BRC_BUTTON_LEFT,
         BRC_BUTTON_RIGHT,
         BRC_BUTTON_CENTER,
         BRC_BUTTON_POWER,
         BRC_BUTTON_MODE,
         ILLUMINATE_SENSOR,
         DARKEN_SENSOR,
         BRC_LED_RED,
         BRC_LED_GREEN,
         BRC_LED_BLUE,
         BRC_LED_ORANGE,
         BRC_LCD_RED,
         BRC_LCD_GREEN,
         BRC_LCD_BLUE,
         BRC_LCD_WHITE,
         BBP_LED_BLUE,
         LIGHT_POWER_PORT_STEP,
         REED_SENSOR,
         RIM_SENSOR,
         BBP_BUTTON_POWER,
         ABS_REAR_SENSOR_STEP,
         ABS_WSS_FRONT_WHEEL,
         ABS_WSS_REAR_WHEEL
      };
   }
}
