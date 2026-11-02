package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\bN\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u00b1\u0002\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u001cJ\u000b\u00107\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00b5\u0002\u0010P\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010Q\u001a\u00020R2\b\u0010S\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010T\u001a\u00020UH\u00d6\u0001J\t\u0010V\u001a\u00020WH\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001eR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001eR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001eR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001eR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001eR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001eR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001eR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001eR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010\u001eR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010\u001e\u00a8\u0006X",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsActuatorTestStepStepResults;",
         "",
         "ABS_REAR_SENSOR_STEP",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;",
         "ABS_WSS_FRONT_WHEEL",
         "ABS_WSS_REAR_WHEEL",
         "BBP_BATTERY_BUTTON_POWER",
         "BBP_LED_BLUE",
         "BDU_RIM_SENSOR",
         "BDU_REED_SENSOR",
         "BDU_LIGHT_POWER_PORT_STEP",
         "BRC_ILLUMINATE_SENSOR",
         "BRC_DARKEN_SENSOR",
         "BRC_BUTTON_PLUS",
         "BRC_BUTTON_MODE",
         "BRC_BUTTON_MINUS",
         "BRC_BUTTON_LEFT",
         "BRC_BUTTON_RIGHT",
         "BRC_BUTTON_CENTER",
         "BRC_BUTTON_POWER",
         "BRC_LED_RED",
         "BRC_LED_GREEN",
         "BRC_LED_BLUE",
         "BRC_LED_ORANGE",
         "BRC_LCD_RED",
         "BRC_LCD_GREEN",
         "BRC_LCD_BLUE",
         "BRC_LCD_WHITE",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;)V",
         "getABS_REAR_SENSOR_STEP",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/StepResult;",
         "getABS_WSS_FRONT_WHEEL",
         "getABS_WSS_REAR_WHEEL",
         "getBBP_BATTERY_BUTTON_POWER",
         "getBBP_LED_BLUE",
         "getBDU_LIGHT_POWER_PORT_STEP",
         "getBDU_REED_SENSOR",
         "getBDU_RIM_SENSOR",
         "getBRC_BUTTON_CENTER",
         "getBRC_BUTTON_LEFT",
         "getBRC_BUTTON_MINUS",
         "getBRC_BUTTON_MODE",
         "getBRC_BUTTON_PLUS",
         "getBRC_BUTTON_POWER",
         "getBRC_BUTTON_RIGHT",
         "getBRC_DARKEN_SENSOR",
         "getBRC_ILLUMINATE_SENSOR",
         "getBRC_LCD_BLUE",
         "getBRC_LCD_GREEN",
         "getBRC_LCD_RED",
         "getBRC_LCD_WHITE",
         "getBRC_LED_BLUE",
         "getBRC_LED_GREEN",
         "getBRC_LED_ORANGE",
         "getBRC_LED_RED",
         "component1",
         "component10",
         "component11",
         "component12",
         "component13",
         "component14",
         "component15",
         "component16",
         "component17",
         "component18",
         "component19",
         "component2",
         "component20",
         "component21",
         "component22",
         "component23",
         "component24",
         "component25",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-obc-digital-service-book-client"
   }
)
public final class EntryDetailsActuatorTestStepStepResults {
   @Nullable
   private final StepResult ABS_REAR_SENSOR_STEP;
   @Nullable
   private final StepResult ABS_WSS_FRONT_WHEEL;
   @Nullable
   private final StepResult ABS_WSS_REAR_WHEEL;
   @Nullable
   private final StepResult BBP_BATTERY_BUTTON_POWER;
   @Nullable
   private final StepResult BBP_LED_BLUE;
   @Nullable
   private final StepResult BDU_RIM_SENSOR;
   @Nullable
   private final StepResult BDU_REED_SENSOR;
   @Nullable
   private final StepResult BDU_LIGHT_POWER_PORT_STEP;
   @Nullable
   private final StepResult BRC_ILLUMINATE_SENSOR;
   @Nullable
   private final StepResult BRC_DARKEN_SENSOR;
   @Nullable
   private final StepResult BRC_BUTTON_PLUS;
   @Nullable
   private final StepResult BRC_BUTTON_MODE;
   @Nullable
   private final StepResult BRC_BUTTON_MINUS;
   @Nullable
   private final StepResult BRC_BUTTON_LEFT;
   @Nullable
   private final StepResult BRC_BUTTON_RIGHT;
   @Nullable
   private final StepResult BRC_BUTTON_CENTER;
   @Nullable
   private final StepResult BRC_BUTTON_POWER;
   @Nullable
   private final StepResult BRC_LED_RED;
   @Nullable
   private final StepResult BRC_LED_GREEN;
   @Nullable
   private final StepResult BRC_LED_BLUE;
   @Nullable
   private final StepResult BRC_LED_ORANGE;
   @Nullable
   private final StepResult BRC_LCD_RED;
   @Nullable
   private final StepResult BRC_LCD_GREEN;
   @Nullable
   private final StepResult BRC_LCD_BLUE;
   @Nullable
   private final StepResult BRC_LCD_WHITE;

   public EntryDetailsActuatorTestStepStepResults(
      @Json(name = "ABS_REAR_SENSOR_STEP") @Nullable StepResult ABS_REAR_SENSOR_STEP,
      @Json(name = "ABS_WSS_FRONT_WHEEL") @Nullable StepResult ABS_WSS_FRONT_WHEEL,
      @Json(name = "ABS_WSS_REAR_WHEEL") @Nullable StepResult ABS_WSS_REAR_WHEEL,
      @Json(name = "BBP_BATTERY_BUTTON_POWER") @Nullable StepResult BBP_BATTERY_BUTTON_POWER,
      @Json(name = "BBP_LED_BLUE") @Nullable StepResult BBP_LED_BLUE,
      @Json(name = "BDU_RIM_SENSOR") @Nullable StepResult BDU_RIM_SENSOR,
      @Json(name = "BDU_REED_SENSOR") @Nullable StepResult BDU_REED_SENSOR,
      @Json(name = "BDU_LIGHT_POWER_PORT_STEP") @Nullable StepResult BDU_LIGHT_POWER_PORT_STEP,
      @Json(name = "BRC_ILLUMINATE_SENSOR") @Nullable StepResult BRC_ILLUMINATE_SENSOR,
      @Json(name = "BRC_DARKEN_SENSOR") @Nullable StepResult BRC_DARKEN_SENSOR,
      @Json(name = "BRC_BUTTON_PLUS") @Nullable StepResult BRC_BUTTON_PLUS,
      @Json(name = "BRC_BUTTON_MODE") @Nullable StepResult BRC_BUTTON_MODE,
      @Json(name = "BRC_BUTTON_MINUS") @Nullable StepResult BRC_BUTTON_MINUS,
      @Json(name = "BRC_BUTTON_LEFT") @Nullable StepResult BRC_BUTTON_LEFT,
      @Json(name = "BRC_BUTTON_RIGHT") @Nullable StepResult BRC_BUTTON_RIGHT,
      @Json(name = "BRC_BUTTON_CENTER") @Nullable StepResult BRC_BUTTON_CENTER,
      @Json(name = "BRC_BUTTON_POWER") @Nullable StepResult BRC_BUTTON_POWER,
      @Json(name = "BRC_LED_RED") @Nullable StepResult BRC_LED_RED,
      @Json(name = "BRC_LED_GREEN") @Nullable StepResult BRC_LED_GREEN,
      @Json(name = "BRC_LED_BLUE") @Nullable StepResult BRC_LED_BLUE,
      @Json(name = "BRC_LED_ORANGE") @Nullable StepResult BRC_LED_ORANGE,
      @Json(name = "BRC_LCD_RED") @Nullable StepResult BRC_LCD_RED,
      @Json(name = "BRC_LCD_GREEN") @Nullable StepResult BRC_LCD_GREEN,
      @Json(name = "BRC_LCD_BLUE") @Nullable StepResult BRC_LCD_BLUE,
      @Json(name = "BRC_LCD_WHITE") @Nullable StepResult BRC_LCD_WHITE
   ) {
      this.ABS_REAR_SENSOR_STEP = ABS_REAR_SENSOR_STEP;
      this.ABS_WSS_FRONT_WHEEL = ABS_WSS_FRONT_WHEEL;
      this.ABS_WSS_REAR_WHEEL = ABS_WSS_REAR_WHEEL;
      this.BBP_BATTERY_BUTTON_POWER = BBP_BATTERY_BUTTON_POWER;
      this.BBP_LED_BLUE = BBP_LED_BLUE;
      this.BDU_RIM_SENSOR = BDU_RIM_SENSOR;
      this.BDU_REED_SENSOR = BDU_REED_SENSOR;
      this.BDU_LIGHT_POWER_PORT_STEP = BDU_LIGHT_POWER_PORT_STEP;
      this.BRC_ILLUMINATE_SENSOR = BRC_ILLUMINATE_SENSOR;
      this.BRC_DARKEN_SENSOR = BRC_DARKEN_SENSOR;
      this.BRC_BUTTON_PLUS = BRC_BUTTON_PLUS;
      this.BRC_BUTTON_MODE = BRC_BUTTON_MODE;
      this.BRC_BUTTON_MINUS = BRC_BUTTON_MINUS;
      this.BRC_BUTTON_LEFT = BRC_BUTTON_LEFT;
      this.BRC_BUTTON_RIGHT = BRC_BUTTON_RIGHT;
      this.BRC_BUTTON_CENTER = BRC_BUTTON_CENTER;
      this.BRC_BUTTON_POWER = BRC_BUTTON_POWER;
      this.BRC_LED_RED = BRC_LED_RED;
      this.BRC_LED_GREEN = BRC_LED_GREEN;
      this.BRC_LED_BLUE = BRC_LED_BLUE;
      this.BRC_LED_ORANGE = BRC_LED_ORANGE;
      this.BRC_LCD_RED = BRC_LCD_RED;
      this.BRC_LCD_GREEN = BRC_LCD_GREEN;
      this.BRC_LCD_BLUE = BRC_LCD_BLUE;
      this.BRC_LCD_WHITE = BRC_LCD_WHITE;
   }

   public EntryDetailsActuatorTestStepStepResults(
      StepResult ABS_REAR_SENSOR_STEP,
      StepResult ABS_WSS_FRONT_WHEEL,
      StepResult ABS_WSS_REAR_WHEEL,
      StepResult BBP_BATTERY_BUTTON_POWER,
      StepResult BBP_LED_BLUE,
      StepResult BDU_RIM_SENSOR,
      StepResult BDU_REED_SENSOR,
      StepResult BDU_LIGHT_POWER_PORT_STEP,
      StepResult BRC_ILLUMINATE_SENSOR,
      StepResult BRC_DARKEN_SENSOR,
      StepResult BRC_BUTTON_PLUS,
      StepResult BRC_BUTTON_MODE,
      StepResult BRC_BUTTON_MINUS,
      StepResult BRC_BUTTON_LEFT,
      StepResult BRC_BUTTON_RIGHT,
      StepResult BRC_BUTTON_CENTER,
      StepResult BRC_BUTTON_POWER,
      StepResult BRC_LED_RED,
      StepResult BRC_LED_GREEN,
      StepResult BRC_LED_BLUE,
      StepResult BRC_LED_ORANGE,
      StepResult BRC_LCD_RED,
      StepResult BRC_LCD_GREEN,
      StepResult BRC_LCD_BLUE,
      StepResult BRC_LCD_WHITE,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(((mask & 1) != 0 ? null : ABS_REAR_SENSOR_STEP), ((mask & 2) != 0 ? null : ABS_WSS_FRONT_WHEEL), ((mask & 4) != 0 ? null : ABS_WSS_REAR_WHEEL), ((mask & 8) != 0 ? null : BBP_BATTERY_BUTTON_POWER), ((mask & 16) != 0 ? null : BBP_LED_BLUE), ((mask & 32) != 0 ? null : BDU_RIM_SENSOR), ((mask & 64) != 0 ? null : BDU_REED_SENSOR), ((mask & 128) != 0 ? null : BDU_LIGHT_POWER_PORT_STEP), ((mask & 256) != 0 ? null : BRC_ILLUMINATE_SENSOR), ((mask & 512) != 0 ? null : BRC_DARKEN_SENSOR), ((mask & 1024) != 0 ? null : BRC_BUTTON_PLUS), ((mask & 2048) != 0 ? null : BRC_BUTTON_MODE), ((mask & 4096) != 0 ? null : BRC_BUTTON_MINUS), ((mask & 8192) != 0 ? null : BRC_BUTTON_LEFT), ((mask & 16384) != 0 ? null : BRC_BUTTON_RIGHT), ((mask & 32768) != 0 ? null : BRC_BUTTON_CENTER), ((mask & 65536) != 0 ? null : BRC_BUTTON_POWER), ((mask & 131072) != 0 ? null : BRC_LED_RED), ((mask & 262144) != 0 ? null : BRC_LED_GREEN), ((mask & 524288) != 0 ? null : BRC_LED_BLUE), ((mask & 1048576) != 0 ? null : BRC_LED_ORANGE), ((mask & 2097152) != 0 ? null : BRC_LCD_RED), ((mask & 4194304) != 0 ? null : BRC_LCD_GREEN), ((mask & 8388608) != 0 ? null : BRC_LCD_BLUE), ((mask & 16777216) != 0 ? null : BRC_LCD_WHITE));
   }

   @Nullable
   public final StepResult getABS_REAR_SENSOR_STEP() {
      return this.ABS_REAR_SENSOR_STEP;
   }

   @Nullable
   public final StepResult getABS_WSS_FRONT_WHEEL() {
      return this.ABS_WSS_FRONT_WHEEL;
   }

   @Nullable
   public final StepResult getABS_WSS_REAR_WHEEL() {
      return this.ABS_WSS_REAR_WHEEL;
   }

   @Nullable
   public final StepResult getBBP_BATTERY_BUTTON_POWER() {
      return this.BBP_BATTERY_BUTTON_POWER;
   }

   @Nullable
   public final StepResult getBBP_LED_BLUE() {
      return this.BBP_LED_BLUE;
   }

   @Nullable
   public final StepResult getBDU_RIM_SENSOR() {
      return this.BDU_RIM_SENSOR;
   }

   @Nullable
   public final StepResult getBDU_REED_SENSOR() {
      return this.BDU_REED_SENSOR;
   }

   @Nullable
   public final StepResult getBDU_LIGHT_POWER_PORT_STEP() {
      return this.BDU_LIGHT_POWER_PORT_STEP;
   }

   @Nullable
   public final StepResult getBRC_ILLUMINATE_SENSOR() {
      return this.BRC_ILLUMINATE_SENSOR;
   }

   @Nullable
   public final StepResult getBRC_DARKEN_SENSOR() {
      return this.BRC_DARKEN_SENSOR;
   }

   @Nullable
   public final StepResult getBRC_BUTTON_PLUS() {
      return this.BRC_BUTTON_PLUS;
   }

   @Nullable
   public final StepResult getBRC_BUTTON_MODE() {
      return this.BRC_BUTTON_MODE;
   }

   @Nullable
   public final StepResult getBRC_BUTTON_MINUS() {
      return this.BRC_BUTTON_MINUS;
   }

   @Nullable
   public final StepResult getBRC_BUTTON_LEFT() {
      return this.BRC_BUTTON_LEFT;
   }

   @Nullable
   public final StepResult getBRC_BUTTON_RIGHT() {
      return this.BRC_BUTTON_RIGHT;
   }

   @Nullable
   public final StepResult getBRC_BUTTON_CENTER() {
      return this.BRC_BUTTON_CENTER;
   }

   @Nullable
   public final StepResult getBRC_BUTTON_POWER() {
      return this.BRC_BUTTON_POWER;
   }

   @Nullable
   public final StepResult getBRC_LED_RED() {
      return this.BRC_LED_RED;
   }

   @Nullable
   public final StepResult getBRC_LED_GREEN() {
      return this.BRC_LED_GREEN;
   }

   @Nullable
   public final StepResult getBRC_LED_BLUE() {
      return this.BRC_LED_BLUE;
   }

   @Nullable
   public final StepResult getBRC_LED_ORANGE() {
      return this.BRC_LED_ORANGE;
   }

   @Nullable
   public final StepResult getBRC_LCD_RED() {
      return this.BRC_LCD_RED;
   }

   @Nullable
   public final StepResult getBRC_LCD_GREEN() {
      return this.BRC_LCD_GREEN;
   }

   @Nullable
   public final StepResult getBRC_LCD_BLUE() {
      return this.BRC_LCD_BLUE;
   }

   @Nullable
   public final StepResult getBRC_LCD_WHITE() {
      return this.BRC_LCD_WHITE;
   }

   @Nullable
   public final StepResult component1() {
      return this.ABS_REAR_SENSOR_STEP;
   }

   @Nullable
   public final StepResult component2() {
      return this.ABS_WSS_FRONT_WHEEL;
   }

   @Nullable
   public final StepResult component3() {
      return this.ABS_WSS_REAR_WHEEL;
   }

   @Nullable
   public final StepResult component4() {
      return this.BBP_BATTERY_BUTTON_POWER;
   }

   @Nullable
   public final StepResult component5() {
      return this.BBP_LED_BLUE;
   }

   @Nullable
   public final StepResult component6() {
      return this.BDU_RIM_SENSOR;
   }

   @Nullable
   public final StepResult component7() {
      return this.BDU_REED_SENSOR;
   }

   @Nullable
   public final StepResult component8() {
      return this.BDU_LIGHT_POWER_PORT_STEP;
   }

   @Nullable
   public final StepResult component9() {
      return this.BRC_ILLUMINATE_SENSOR;
   }

   @Nullable
   public final StepResult component10() {
      return this.BRC_DARKEN_SENSOR;
   }

   @Nullable
   public final StepResult component11() {
      return this.BRC_BUTTON_PLUS;
   }

   @Nullable
   public final StepResult component12() {
      return this.BRC_BUTTON_MODE;
   }

   @Nullable
   public final StepResult component13() {
      return this.BRC_BUTTON_MINUS;
   }

   @Nullable
   public final StepResult component14() {
      return this.BRC_BUTTON_LEFT;
   }

   @Nullable
   public final StepResult component15() {
      return this.BRC_BUTTON_RIGHT;
   }

   @Nullable
   public final StepResult component16() {
      return this.BRC_BUTTON_CENTER;
   }

   @Nullable
   public final StepResult component17() {
      return this.BRC_BUTTON_POWER;
   }

   @Nullable
   public final StepResult component18() {
      return this.BRC_LED_RED;
   }

   @Nullable
   public final StepResult component19() {
      return this.BRC_LED_GREEN;
   }

   @Nullable
   public final StepResult component20() {
      return this.BRC_LED_BLUE;
   }

   @Nullable
   public final StepResult component21() {
      return this.BRC_LED_ORANGE;
   }

   @Nullable
   public final StepResult component22() {
      return this.BRC_LCD_RED;
   }

   @Nullable
   public final StepResult component23() {
      return this.BRC_LCD_GREEN;
   }

   @Nullable
   public final StepResult component24() {
      return this.BRC_LCD_BLUE;
   }

   @Nullable
   public final StepResult component25() {
      return this.BRC_LCD_WHITE;
   }

   @NotNull
   public final EntryDetailsActuatorTestStepStepResults copy(
      @Json(name = "ABS_REAR_SENSOR_STEP") @Nullable StepResult ABS_REAR_SENSOR_STEP,
      @Json(name = "ABS_WSS_FRONT_WHEEL") @Nullable StepResult ABS_WSS_FRONT_WHEEL,
      @Json(name = "ABS_WSS_REAR_WHEEL") @Nullable StepResult ABS_WSS_REAR_WHEEL,
      @Json(name = "BBP_BATTERY_BUTTON_POWER") @Nullable StepResult BBP_BATTERY_BUTTON_POWER,
      @Json(name = "BBP_LED_BLUE") @Nullable StepResult BBP_LED_BLUE,
      @Json(name = "BDU_RIM_SENSOR") @Nullable StepResult BDU_RIM_SENSOR,
      @Json(name = "BDU_REED_SENSOR") @Nullable StepResult BDU_REED_SENSOR,
      @Json(name = "BDU_LIGHT_POWER_PORT_STEP") @Nullable StepResult BDU_LIGHT_POWER_PORT_STEP,
      @Json(name = "BRC_ILLUMINATE_SENSOR") @Nullable StepResult BRC_ILLUMINATE_SENSOR,
      @Json(name = "BRC_DARKEN_SENSOR") @Nullable StepResult BRC_DARKEN_SENSOR,
      @Json(name = "BRC_BUTTON_PLUS") @Nullable StepResult BRC_BUTTON_PLUS,
      @Json(name = "BRC_BUTTON_MODE") @Nullable StepResult BRC_BUTTON_MODE,
      @Json(name = "BRC_BUTTON_MINUS") @Nullable StepResult BRC_BUTTON_MINUS,
      @Json(name = "BRC_BUTTON_LEFT") @Nullable StepResult BRC_BUTTON_LEFT,
      @Json(name = "BRC_BUTTON_RIGHT") @Nullable StepResult BRC_BUTTON_RIGHT,
      @Json(name = "BRC_BUTTON_CENTER") @Nullable StepResult BRC_BUTTON_CENTER,
      @Json(name = "BRC_BUTTON_POWER") @Nullable StepResult BRC_BUTTON_POWER,
      @Json(name = "BRC_LED_RED") @Nullable StepResult BRC_LED_RED,
      @Json(name = "BRC_LED_GREEN") @Nullable StepResult BRC_LED_GREEN,
      @Json(name = "BRC_LED_BLUE") @Nullable StepResult BRC_LED_BLUE,
      @Json(name = "BRC_LED_ORANGE") @Nullable StepResult BRC_LED_ORANGE,
      @Json(name = "BRC_LCD_RED") @Nullable StepResult BRC_LCD_RED,
      @Json(name = "BRC_LCD_GREEN") @Nullable StepResult BRC_LCD_GREEN,
      @Json(name = "BRC_LCD_BLUE") @Nullable StepResult BRC_LCD_BLUE,
      @Json(name = "BRC_LCD_WHITE") @Nullable StepResult BRC_LCD_WHITE
   ) {
      return new EntryDetailsActuatorTestStepStepResults(
         ABS_REAR_SENSOR_STEP,
         ABS_WSS_FRONT_WHEEL,
         ABS_WSS_REAR_WHEEL,
         BBP_BATTERY_BUTTON_POWER,
         BBP_LED_BLUE,
         BDU_RIM_SENSOR,
         BDU_REED_SENSOR,
         BDU_LIGHT_POWER_PORT_STEP,
         BRC_ILLUMINATE_SENSOR,
         BRC_DARKEN_SENSOR,
         BRC_BUTTON_PLUS,
         BRC_BUTTON_MODE,
         BRC_BUTTON_MINUS,
         BRC_BUTTON_LEFT,
         BRC_BUTTON_RIGHT,
         BRC_BUTTON_CENTER,
         BRC_BUTTON_POWER,
         BRC_LED_RED,
         BRC_LED_GREEN,
         BRC_LED_BLUE,
         BRC_LED_ORANGE,
         BRC_LCD_RED,
         BRC_LCD_GREEN,
         BRC_LCD_BLUE,
         BRC_LCD_WHITE
      );
   }

   public static EntryDetailsActuatorTestStepStepResults copy$default(
      EntryDetailsActuatorTestStepStepResults instance,
      StepResult ABS_REAR_SENSOR_STEP,
      StepResult ABS_WSS_FRONT_WHEEL,
      StepResult ABS_WSS_REAR_WHEEL,
      StepResult BBP_BATTERY_BUTTON_POWER,
      StepResult BBP_LED_BLUE,
      StepResult BDU_RIM_SENSOR,
      StepResult BDU_REED_SENSOR,
      StepResult BDU_LIGHT_POWER_PORT_STEP,
      StepResult BRC_ILLUMINATE_SENSOR,
      StepResult BRC_DARKEN_SENSOR,
      StepResult BRC_BUTTON_PLUS,
      StepResult BRC_BUTTON_MODE,
      StepResult BRC_BUTTON_MINUS,
      StepResult BRC_BUTTON_LEFT,
      StepResult BRC_BUTTON_RIGHT,
      StepResult BRC_BUTTON_CENTER,
      StepResult BRC_BUTTON_POWER,
      StepResult BRC_LED_RED,
      StepResult BRC_LED_GREEN,
      StepResult BRC_LED_BLUE,
      StepResult BRC_LED_ORANGE,
      StepResult BRC_LCD_RED,
      StepResult BRC_LCD_GREEN,
      StepResult BRC_LCD_BLUE,
      StepResult BRC_LCD_WHITE,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         ABS_REAR_SENSOR_STEP = instance.ABS_REAR_SENSOR_STEP;
      }

      if ((mask & 2) != 0) {
         ABS_WSS_FRONT_WHEEL = instance.ABS_WSS_FRONT_WHEEL;
      }

      if ((mask & 4) != 0) {
         ABS_WSS_REAR_WHEEL = instance.ABS_WSS_REAR_WHEEL;
      }

      if ((mask & 8) != 0) {
         BBP_BATTERY_BUTTON_POWER = instance.BBP_BATTERY_BUTTON_POWER;
      }

      if ((mask & 16) != 0) {
         BBP_LED_BLUE = instance.BBP_LED_BLUE;
      }

      if ((mask & 32) != 0) {
         BDU_RIM_SENSOR = instance.BDU_RIM_SENSOR;
      }

      if ((mask & 64) != 0) {
         BDU_REED_SENSOR = instance.BDU_REED_SENSOR;
      }

      if ((mask & 128) != 0) {
         BDU_LIGHT_POWER_PORT_STEP = instance.BDU_LIGHT_POWER_PORT_STEP;
      }

      if ((mask & 256) != 0) {
         BRC_ILLUMINATE_SENSOR = instance.BRC_ILLUMINATE_SENSOR;
      }

      if ((mask & 512) != 0) {
         BRC_DARKEN_SENSOR = instance.BRC_DARKEN_SENSOR;
      }

      if ((mask & 1024) != 0) {
         BRC_BUTTON_PLUS = instance.BRC_BUTTON_PLUS;
      }

      if ((mask & 2048) != 0) {
         BRC_BUTTON_MODE = instance.BRC_BUTTON_MODE;
      }

      if ((mask & 4096) != 0) {
         BRC_BUTTON_MINUS = instance.BRC_BUTTON_MINUS;
      }

      if ((mask & 8192) != 0) {
         BRC_BUTTON_LEFT = instance.BRC_BUTTON_LEFT;
      }

      if ((mask & 16384) != 0) {
         BRC_BUTTON_RIGHT = instance.BRC_BUTTON_RIGHT;
      }

      if ((mask & 32768) != 0) {
         BRC_BUTTON_CENTER = instance.BRC_BUTTON_CENTER;
      }

      if ((mask & 65536) != 0) {
         BRC_BUTTON_POWER = instance.BRC_BUTTON_POWER;
      }

      if ((mask & 131072) != 0) {
         BRC_LED_RED = instance.BRC_LED_RED;
      }

      if ((mask & 262144) != 0) {
         BRC_LED_GREEN = instance.BRC_LED_GREEN;
      }

      if ((mask & 524288) != 0) {
         BRC_LED_BLUE = instance.BRC_LED_BLUE;
      }

      if ((mask & 1048576) != 0) {
         BRC_LED_ORANGE = instance.BRC_LED_ORANGE;
      }

      if ((mask & 2097152) != 0) {
         BRC_LCD_RED = instance.BRC_LCD_RED;
      }

      if ((mask & 4194304) != 0) {
         BRC_LCD_GREEN = instance.BRC_LCD_GREEN;
      }

      if ((mask & 8388608) != 0) {
         BRC_LCD_BLUE = instance.BRC_LCD_BLUE;
      }

      if ((mask & 16777216) != 0) {
         BRC_LCD_WHITE = instance.BRC_LCD_WHITE;
      }

      return instance.copy(
         ABS_REAR_SENSOR_STEP,
         ABS_WSS_FRONT_WHEEL,
         ABS_WSS_REAR_WHEEL,
         BBP_BATTERY_BUTTON_POWER,
         BBP_LED_BLUE,
         BDU_RIM_SENSOR,
         BDU_REED_SENSOR,
         BDU_LIGHT_POWER_PORT_STEP,
         BRC_ILLUMINATE_SENSOR,
         BRC_DARKEN_SENSOR,
         BRC_BUTTON_PLUS,
         BRC_BUTTON_MODE,
         BRC_BUTTON_MINUS,
         BRC_BUTTON_LEFT,
         BRC_BUTTON_RIGHT,
         BRC_BUTTON_CENTER,
         BRC_BUTTON_POWER,
         BRC_LED_RED,
         BRC_LED_GREEN,
         BRC_LED_BLUE,
         BRC_LED_ORANGE,
         BRC_LCD_RED,
         BRC_LCD_GREEN,
         BRC_LCD_BLUE,
         BRC_LCD_WHITE
      );
   }

   @NotNull
   @Override
   public String toString() {
      return "EntryDetailsActuatorTestStepStepResults(ABS_REAR_SENSOR_STEP="
         + this.ABS_REAR_SENSOR_STEP
         + ", ABS_WSS_FRONT_WHEEL="
         + this.ABS_WSS_FRONT_WHEEL
         + ", ABS_WSS_REAR_WHEEL="
         + this.ABS_WSS_REAR_WHEEL
         + ", BBP_BATTERY_BUTTON_POWER="
         + this.BBP_BATTERY_BUTTON_POWER
         + ", BBP_LED_BLUE="
         + this.BBP_LED_BLUE
         + ", BDU_RIM_SENSOR="
         + this.BDU_RIM_SENSOR
         + ", BDU_REED_SENSOR="
         + this.BDU_REED_SENSOR
         + ", BDU_LIGHT_POWER_PORT_STEP="
         + this.BDU_LIGHT_POWER_PORT_STEP
         + ", BRC_ILLUMINATE_SENSOR="
         + this.BRC_ILLUMINATE_SENSOR
         + ", BRC_DARKEN_SENSOR="
         + this.BRC_DARKEN_SENSOR
         + ", BRC_BUTTON_PLUS="
         + this.BRC_BUTTON_PLUS
         + ", BRC_BUTTON_MODE="
         + this.BRC_BUTTON_MODE
         + ", BRC_BUTTON_MINUS="
         + this.BRC_BUTTON_MINUS
         + ", BRC_BUTTON_LEFT="
         + this.BRC_BUTTON_LEFT
         + ", BRC_BUTTON_RIGHT="
         + this.BRC_BUTTON_RIGHT
         + ", BRC_BUTTON_CENTER="
         + this.BRC_BUTTON_CENTER
         + ", BRC_BUTTON_POWER="
         + this.BRC_BUTTON_POWER
         + ", BRC_LED_RED="
         + this.BRC_LED_RED
         + ", BRC_LED_GREEN="
         + this.BRC_LED_GREEN
         + ", BRC_LED_BLUE="
         + this.BRC_LED_BLUE
         + ", BRC_LED_ORANGE="
         + this.BRC_LED_ORANGE
         + ", BRC_LCD_RED="
         + this.BRC_LCD_RED
         + ", BRC_LCD_GREEN="
         + this.BRC_LCD_GREEN
         + ", BRC_LCD_BLUE="
         + this.BRC_LCD_BLUE
         + ", BRC_LCD_WHITE="
         + this.BRC_LCD_WHITE
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.ABS_REAR_SENSOR_STEP == null ? 0 : this.ABS_REAR_SENSOR_STEP.hashCode();
      result = result * 31 + (this.ABS_WSS_FRONT_WHEEL == null ? 0 : this.ABS_WSS_FRONT_WHEEL.hashCode());
      result = result * 31 + (this.ABS_WSS_REAR_WHEEL == null ? 0 : this.ABS_WSS_REAR_WHEEL.hashCode());
      result = result * 31 + (this.BBP_BATTERY_BUTTON_POWER == null ? 0 : this.BBP_BATTERY_BUTTON_POWER.hashCode());
      result = result * 31 + (this.BBP_LED_BLUE == null ? 0 : this.BBP_LED_BLUE.hashCode());
      result = result * 31 + (this.BDU_RIM_SENSOR == null ? 0 : this.BDU_RIM_SENSOR.hashCode());
      result = result * 31 + (this.BDU_REED_SENSOR == null ? 0 : this.BDU_REED_SENSOR.hashCode());
      result = result * 31 + (this.BDU_LIGHT_POWER_PORT_STEP == null ? 0 : this.BDU_LIGHT_POWER_PORT_STEP.hashCode());
      result = result * 31 + (this.BRC_ILLUMINATE_SENSOR == null ? 0 : this.BRC_ILLUMINATE_SENSOR.hashCode());
      result = result * 31 + (this.BRC_DARKEN_SENSOR == null ? 0 : this.BRC_DARKEN_SENSOR.hashCode());
      result = result * 31 + (this.BRC_BUTTON_PLUS == null ? 0 : this.BRC_BUTTON_PLUS.hashCode());
      result = result * 31 + (this.BRC_BUTTON_MODE == null ? 0 : this.BRC_BUTTON_MODE.hashCode());
      result = result * 31 + (this.BRC_BUTTON_MINUS == null ? 0 : this.BRC_BUTTON_MINUS.hashCode());
      result = result * 31 + (this.BRC_BUTTON_LEFT == null ? 0 : this.BRC_BUTTON_LEFT.hashCode());
      result = result * 31 + (this.BRC_BUTTON_RIGHT == null ? 0 : this.BRC_BUTTON_RIGHT.hashCode());
      result = result * 31 + (this.BRC_BUTTON_CENTER == null ? 0 : this.BRC_BUTTON_CENTER.hashCode());
      result = result * 31 + (this.BRC_BUTTON_POWER == null ? 0 : this.BRC_BUTTON_POWER.hashCode());
      result = result * 31 + (this.BRC_LED_RED == null ? 0 : this.BRC_LED_RED.hashCode());
      result = result * 31 + (this.BRC_LED_GREEN == null ? 0 : this.BRC_LED_GREEN.hashCode());
      result = result * 31 + (this.BRC_LED_BLUE == null ? 0 : this.BRC_LED_BLUE.hashCode());
      result = result * 31 + (this.BRC_LED_ORANGE == null ? 0 : this.BRC_LED_ORANGE.hashCode());
      result = result * 31 + (this.BRC_LCD_RED == null ? 0 : this.BRC_LCD_RED.hashCode());
      result = result * 31 + (this.BRC_LCD_GREEN == null ? 0 : this.BRC_LCD_GREEN.hashCode());
      result = result * 31 + (this.BRC_LCD_BLUE == null ? 0 : this.BRC_LCD_BLUE.hashCode());
      return result * 31 + (this.BRC_LCD_WHITE == null ? 0 : this.BRC_LCD_WHITE.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof EntryDetailsActuatorTestStepStepResults otherEntryDetailsActuatorTestStepStepResults)) {
         return false;
      } else if (this.ABS_REAR_SENSOR_STEP != otherEntryDetailsActuatorTestStepStepResults.ABS_REAR_SENSOR_STEP) {
         return false;
      } else if (this.ABS_WSS_FRONT_WHEEL != otherEntryDetailsActuatorTestStepStepResults.ABS_WSS_FRONT_WHEEL) {
         return false;
      } else if (this.ABS_WSS_REAR_WHEEL != otherEntryDetailsActuatorTestStepStepResults.ABS_WSS_REAR_WHEEL) {
         return false;
      } else if (this.BBP_BATTERY_BUTTON_POWER != otherEntryDetailsActuatorTestStepStepResults.BBP_BATTERY_BUTTON_POWER) {
         return false;
      } else if (this.BBP_LED_BLUE != otherEntryDetailsActuatorTestStepStepResults.BBP_LED_BLUE) {
         return false;
      } else if (this.BDU_RIM_SENSOR != otherEntryDetailsActuatorTestStepStepResults.BDU_RIM_SENSOR) {
         return false;
      } else if (this.BDU_REED_SENSOR != otherEntryDetailsActuatorTestStepStepResults.BDU_REED_SENSOR) {
         return false;
      } else if (this.BDU_LIGHT_POWER_PORT_STEP != otherEntryDetailsActuatorTestStepStepResults.BDU_LIGHT_POWER_PORT_STEP) {
         return false;
      } else if (this.BRC_ILLUMINATE_SENSOR != otherEntryDetailsActuatorTestStepStepResults.BRC_ILLUMINATE_SENSOR) {
         return false;
      } else if (this.BRC_DARKEN_SENSOR != otherEntryDetailsActuatorTestStepStepResults.BRC_DARKEN_SENSOR) {
         return false;
      } else if (this.BRC_BUTTON_PLUS != otherEntryDetailsActuatorTestStepStepResults.BRC_BUTTON_PLUS) {
         return false;
      } else if (this.BRC_BUTTON_MODE != otherEntryDetailsActuatorTestStepStepResults.BRC_BUTTON_MODE) {
         return false;
      } else if (this.BRC_BUTTON_MINUS != otherEntryDetailsActuatorTestStepStepResults.BRC_BUTTON_MINUS) {
         return false;
      } else if (this.BRC_BUTTON_LEFT != otherEntryDetailsActuatorTestStepStepResults.BRC_BUTTON_LEFT) {
         return false;
      } else if (this.BRC_BUTTON_RIGHT != otherEntryDetailsActuatorTestStepStepResults.BRC_BUTTON_RIGHT) {
         return false;
      } else if (this.BRC_BUTTON_CENTER != otherEntryDetailsActuatorTestStepStepResults.BRC_BUTTON_CENTER) {
         return false;
      } else if (this.BRC_BUTTON_POWER != otherEntryDetailsActuatorTestStepStepResults.BRC_BUTTON_POWER) {
         return false;
      } else if (this.BRC_LED_RED != otherEntryDetailsActuatorTestStepStepResults.BRC_LED_RED) {
         return false;
      } else if (this.BRC_LED_GREEN != otherEntryDetailsActuatorTestStepStepResults.BRC_LED_GREEN) {
         return false;
      } else if (this.BRC_LED_BLUE != otherEntryDetailsActuatorTestStepStepResults.BRC_LED_BLUE) {
         return false;
      } else if (this.BRC_LED_ORANGE != otherEntryDetailsActuatorTestStepStepResults.BRC_LED_ORANGE) {
         return false;
      } else if (this.BRC_LCD_RED != otherEntryDetailsActuatorTestStepStepResults.BRC_LCD_RED) {
         return false;
      } else if (this.BRC_LCD_GREEN != otherEntryDetailsActuatorTestStepStepResults.BRC_LCD_GREEN) {
         return false;
      } else {
         return this.BRC_LCD_BLUE != otherEntryDetailsActuatorTestStepStepResults.BRC_LCD_BLUE ? false : this.BRC_LCD_WHITE == otherEntryDetailsActuatorTestStepStepResults.BRC_LCD_WHITE;
      }
   }

   public EntryDetailsActuatorTestStepStepResults() {
      this(
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         33554431,
         null
      );
   }
}
