package com.bosch.ebike.diagnostic.bdp.ui.reports.componenttest;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestId;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestStepId;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestStepResult;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ComponentTestTextsProvider;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.google.inject.Inject;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

public class ActuatorTestsTextMapping {
   private final ComponentTestTextsProvider texts;
   private Map<ActuatorTestId, StringBinding> testIdToOverallTestNameMap = new HashMap<>();
   private Map<ActuatorTestId, StringBinding> testIdToTestDescriptionMap = new HashMap<>();
   private Map<ActuatorTestId, StringBinding> testIdToFirstColumnNameMap = new HashMap<>();
   private Map<ActuatorTestStepId, StringBinding> stepIdToTestNameMap = new HashMap<>();
   private Map<ActuatorTestStepId, Pair<StringBinding, StringBinding>> stepIdToTestResultTextsMap = new HashMap<>();
   private Map<Component, StringBinding> typeToNameMap = new HashMap<>();
   private Map<Component, TYPE> componentToTypeMap = new HashMap<>();
   private Map<ActuatorTestId, TestTileProperty.TestTypeVariant> testTypeVariantMap = new HashMap<>();

   @Inject
   public ActuatorTestsTextMapping(ComponentTestTextsProvider componentTestTextsProvider) {
      this.texts = componentTestTextsProvider;
      this.initMaps();
   }

   private void initMaps() {
      this.testIdToOverallTestNameMap = this.initTestIdToOverallTestNameMap();
      this.testIdToTestDescriptionMap = this.initTestIdToTestDescriptionMap();
      this.testIdToFirstColumnNameMap = this.initTestIdToFirstColumnNameMap();
      this.stepIdToTestNameMap = this.initStepIdToTestNameMap();
      this.stepIdToTestResultTextsMap = this.initStepIdToTestResultTexts();
      this.typeToNameMap = this.initTypeToNameMap();
      this.componentToTypeMap = this.initComponentToTypeMap();
      this.testTypeVariantMap = this.initTestTypeVariantMap();
   }

   public StringBinding typeToName(Component component) {
      return this.typeToNameMap.get(component);
   }

   public TYPE componentToType(Component component) {
      return this.componentToTypeMap.get(component);
   }

   public Map<ActuatorTestsTextMapping.TestDetailKeys, StringBinding> createTestDetails(ActuatorTestId actuatorTestId) {
      EnumMap<ActuatorTestsTextMapping.TestDetailKeys, StringBinding> map = new EnumMap<>(ActuatorTestsTextMapping.TestDetailKeys.class);
      map.put(ActuatorTestsTextMapping.TestDetailKeys.OVERALL_TEST_NAME, this.testIdToOverallTestNameMap.get(actuatorTestId));
      map.put(ActuatorTestsTextMapping.TestDetailKeys.TEST_DESCRIPTION, this.testIdToTestDescriptionMap.get(actuatorTestId));
      map.put(ActuatorTestsTextMapping.TestDetailKeys.FIRST_COLUMN_NAME, this.testIdToFirstColumnNameMap.get(actuatorTestId));
      return map;
   }

   public Map<ActuatorTestsTextMapping.TestStatusKeys, StringBinding> createTestStatusText(
      ActuatorTestStepId actuatorTestStepId, ActuatorTestStepResult testResult
   ) {
      HashMap<ActuatorTestsTextMapping.TestStatusKeys, StringBinding> map = new HashMap<>();
      map.put(
         ActuatorTestsTextMapping.TestStatusKeys.TEST_RESULT_TEXT,
         testResult.equals(ActuatorTestStepResult.SUCCESS)
            ? this.stepIdToTestResultTextsMap.get(actuatorTestStepId).getFirst()
            : (
               testResult.equals(ActuatorTestStepResult.FAILURE)
                  ? this.stepIdToTestResultTextsMap.get(actuatorTestStepId).getSecond()
                  : Bindings.createStringBinding(() -> "")
            )
      );
      map.put(ActuatorTestsTextMapping.TestStatusKeys.TEST_NAME, this.stepIdToTestNameMap.get(actuatorTestStepId));
      return map;
   }

   public TestTileProperty.TestTypeVariant createTestTypeVariant(ActuatorTestId actuatorTestId) {
      return this.testTypeVariantMap.get(actuatorTestId);
   }

   private Map<ActuatorTestStepId, StringBinding> initStepIdToTestNameMap() {
      Map<ActuatorTestStepId, StringBinding> map = new HashMap<>();
      map.put(ActuatorTestStepId.BRC_BUTTON_PLUS, this.texts.keyPlusBinding());
      map.put(ActuatorTestStepId.BRC_BUTTON_MODE, this.texts.keyPlusMinusBinding());
      map.put(ActuatorTestStepId.BRC_BUTTON_MINUS, this.texts.keyMinusBinding());
      map.put(ActuatorTestStepId.BRC_BUTTON_LEFT, this.texts.keyLeftBinding());
      map.put(ActuatorTestStepId.BRC_BUTTON_RIGHT, this.texts.keyRightBinding());
      map.put(ActuatorTestStepId.BRC_BUTTON_CENTER, this.texts.keyCenterBinding());
      map.put(ActuatorTestStepId.BRC_BUTTON_POWER, this.texts.keyStartBinding());
      map.put(ActuatorTestStepId.ILLUMINATE_SENSOR, this.texts.alsSensorIlluminateBinding());
      map.put(ActuatorTestStepId.DARKEN_SENSOR, this.texts.alsSensorDarkenBinding());
      map.put(ActuatorTestStepId.BRC_LED_RED, this.texts.ledTestRedBinding());
      map.put(ActuatorTestStepId.BRC_LED_GREEN, this.texts.ledTestGreenBinding());
      map.put(ActuatorTestStepId.BRC_LED_BLUE, this.texts.ledTestBlueBinding());
      map.put(ActuatorTestStepId.BRC_LED_ORANGE, this.texts.ledTestOrangeBinding());
      map.put(ActuatorTestStepId.BRC_LCD_RED, this.texts.lcdTestRedBinding());
      map.put(ActuatorTestStepId.BRC_LCD_GREEN, this.texts.lcdTestGreenBinding());
      map.put(ActuatorTestStepId.BRC_LCD_BLUE, this.texts.lcdTestBlueBinding());
      map.put(ActuatorTestStepId.BRC_LCD_WHITE, this.texts.lcdTestWhiteBinding());
      map.put(ActuatorTestStepId.RIM_SENSOR, Bindings.createStringBinding(() -> ""));
      map.put(ActuatorTestStepId.REED_SENSOR, Bindings.createStringBinding(() -> ""));
      map.put(ActuatorTestStepId.LIGHT_POWER_PORT_STEP, Bindings.createStringBinding(() -> ""));
      map.put(ActuatorTestStepId.BBP_BUTTON_POWER, this.texts.keyStartBinding());
      map.put(ActuatorTestStepId.BBP_LED_BLUE, this.texts.ledTestBlueBinding());
      map.put(ActuatorTestStepId.ABS_WSS_FRONT_WHEEL, this.texts.wssFrontWheelBinding());
      map.put(ActuatorTestStepId.ABS_WSS_REAR_WHEEL, this.texts.wssRearWheelBinding());
      map.put(ActuatorTestStepId.ABS_REAR_SENSOR_STEP, Bindings.createStringBinding(() -> ""));
      return map;
   }

   private Map<ActuatorTestStepId, Pair<StringBinding, StringBinding>> initStepIdToTestResultTexts() {
      Map<ActuatorTestStepId, Pair<StringBinding, StringBinding>> map = new HashMap<>();
      map.put(
         ActuatorTestStepId.BRC_BUTTON_PLUS,
         new Pair<>(this.getKeyResultText(ActuatorTestStepResult.SUCCESS), this.getKeyResultText(ActuatorTestStepResult.FAILURE))
      );
      map.put(
         ActuatorTestStepId.BRC_BUTTON_MINUS,
         new Pair<>(this.getKeyResultText(ActuatorTestStepResult.SUCCESS), this.getKeyResultText(ActuatorTestStepResult.FAILURE))
      );
      map.put(
         ActuatorTestStepId.BRC_BUTTON_LEFT,
         new Pair<>(this.getKeyResultText(ActuatorTestStepResult.SUCCESS), this.getKeyResultText(ActuatorTestStepResult.FAILURE))
      );
      map.put(
         ActuatorTestStepId.BRC_BUTTON_RIGHT,
         new Pair<>(this.getKeyResultText(ActuatorTestStepResult.SUCCESS), this.getKeyResultText(ActuatorTestStepResult.FAILURE))
      );
      map.put(
         ActuatorTestStepId.BRC_BUTTON_CENTER,
         new Pair<>(this.getKeyResultText(ActuatorTestStepResult.SUCCESS), this.getKeyResultText(ActuatorTestStepResult.FAILURE))
      );
      map.put(
         ActuatorTestStepId.BRC_BUTTON_POWER,
         new Pair<>(this.getKeyResultText(ActuatorTestStepResult.SUCCESS), this.getKeyResultText(ActuatorTestStepResult.FAILURE))
      );
      map.put(
         ActuatorTestStepId.BRC_BUTTON_MODE,
         new Pair<>(this.getKeyResultText(ActuatorTestStepResult.SUCCESS), this.getKeyResultText(ActuatorTestStepResult.FAILURE))
      );
      map.put(ActuatorTestStepId.ILLUMINATE_SENSOR, new Pair<>(this.texts.alsStateOkBinding(), this.texts.alsStateErrorBinding()));
      map.put(ActuatorTestStepId.DARKEN_SENSOR, new Pair<>(this.texts.alsStateOkBinding(), this.texts.alsStateErrorBinding()));
      map.put(ActuatorTestStepId.BRC_LED_BLUE, new Pair<>(this.texts.ledTestBlueOptionOneBinding(), this.texts.ledTestBlueOptionTwoBinding()));
      map.put(ActuatorTestStepId.BRC_LED_GREEN, new Pair<>(this.texts.ledTestGreenOptionOneBinding(), this.texts.ledTestGreenOptionTwoBinding()));
      map.put(ActuatorTestStepId.BRC_LED_RED, new Pair<>(this.texts.ledTestRedOptionOneBinding(), this.texts.ledTestRedOptionTwoBinding()));
      map.put(ActuatorTestStepId.BRC_LED_ORANGE, new Pair<>(this.texts.ledTestOrangeOptionOneBinding(), this.texts.ledTestOrangeOptionTwoBinding()));
      map.put(ActuatorTestStepId.BRC_LCD_BLUE, new Pair<>(this.texts.lcdTestBlueOptionOneBinding(), this.texts.lcdTestOptionTwoBinding()));
      map.put(ActuatorTestStepId.BRC_LCD_GREEN, new Pair<>(this.texts.lcdTestGreenOptionOneBinding(), this.texts.lcdTestOptionTwoBinding()));
      map.put(ActuatorTestStepId.BRC_LCD_RED, new Pair<>(this.texts.lcdTestRedOptionOneBinding(), this.texts.lcdTestOptionTwoBinding()));
      map.put(ActuatorTestStepId.BRC_LCD_WHITE, new Pair<>(this.texts.lcdTestWhiteOptionOneBinding(), this.texts.lcdTestOptionTwoBinding()));
      map.put(ActuatorTestStepId.RIM_SENSOR, new Pair<>(this.texts.rimSensorStateOkBinding(), this.texts.rimSensorStateErrorBinding()));
      map.put(ActuatorTestStepId.REED_SENSOR, new Pair<>(this.texts.reedSensorStateOkBinding(), this.texts.reedSensorStateErrorBinding()));
      map.put(ActuatorTestStepId.LIGHT_POWER_PORT_STEP, new Pair<>(this.texts.lppStateOkBinding(), this.texts.lppStateErrorBinding()));
      map.put(ActuatorTestStepId.BBP_BUTTON_POWER, new Pair<>(this.texts.keyStateOkBinding(), this.texts.keyStateErrorBinding()));
      map.put(ActuatorTestStepId.BBP_LED_BLUE, new Pair<>(this.texts.ledTestBlueOptionOneBinding(), this.texts.ledTestBlueOptionTwoBinding()));
      map.put(ActuatorTestStepId.ABS_WSS_FRONT_WHEEL, new Pair<>(this.texts.wssStateOkBinding(), this.texts.wssStateErrorBinding()));
      map.put(ActuatorTestStepId.ABS_WSS_REAR_WHEEL, new Pair<>(this.texts.wssStateOkBinding(), this.texts.wssStateErrorBinding()));
      map.put(ActuatorTestStepId.ABS_REAR_SENSOR_STEP, new Pair<>(this.texts.absRearStateOkBinding(), this.texts.absRearStateErrorBinding()));
      return map;
   }

   private Map<ActuatorTestId, StringBinding> initTestIdToOverallTestNameMap() {
      Map<ActuatorTestId, StringBinding> map = new HashMap<>();
      map.put(ActuatorTestId.BRC_BUTTON_TEST, this.texts.translateBinding(TestTileProperty.TestTypeVariant.KEYS));
      map.put(ActuatorTestId.BRC3300_BUTTON_TEST, this.texts.translateBinding(TestTileProperty.TestTypeVariant.KEYS));
      map.put(ActuatorTestId.BRC_LED_TEST, this.texts.translateBinding(TestTileProperty.TestTypeVariant.LED));
      map.put(ActuatorTestId.BRC_LCD_TEST, this.texts.translateBinding(TestTileProperty.TestTypeVariant.LCD));
      map.put(ActuatorTestId.AMBIENT_LIGHT_SENSOR_TEST, this.texts.translateBinding(TestTileProperty.TestTypeVariant.AMBIENT_LIGHT_SENSOR));
      map.put(ActuatorTestId.REED_SPEED_SENSOR_TEST, this.texts.translateBinding(TestTileProperty.TestTypeVariant.REED_SENSOR));
      map.put(ActuatorTestId.RIM_SPEED_SENSOR_TEST, this.texts.translateBinding(TestTileProperty.TestTypeVariant.RIM_SENSOR));
      map.put(ActuatorTestId.LIGHT_POWER_PORT_TEST, this.texts.translateBinding(TestTileProperty.TestTypeVariant.LIGHT_POWER_PORT));
      map.put(ActuatorTestId.BBP_BUTTON_TEST, this.texts.translateBinding(TestTileProperty.TestTypeVariant.KEYS));
      map.put(ActuatorTestId.BBP_LED_TEST, this.texts.translateBinding(TestTileProperty.TestTypeVariant.LED));
      map.put(ActuatorTestId.ABS_WSS_TEST, this.texts.translateBinding(TestTileProperty.TestTypeVariant.ABS_WSS));
      map.put(ActuatorTestId.ABS_REAR_SENSOR_TEST, this.texts.translateBinding(TestTileProperty.TestTypeVariant.ABS_REAR_SENSOR));
      return map;
   }

   private Map<ActuatorTestId, StringBinding> initTestIdToFirstColumnNameMap() {
      Map<ActuatorTestId, StringBinding> map = new HashMap<>();
      map.put(ActuatorTestId.BRC_BUTTON_TEST, this.texts.firstColumnControlUnitKeysBinding());
      map.put(ActuatorTestId.BRC3300_BUTTON_TEST, this.texts.firstColumnControlUnitKeysBinding());
      map.put(ActuatorTestId.BRC_LED_TEST, this.texts.firstColumnControlUnitLEDsBinding());
      map.put(ActuatorTestId.BRC_LCD_TEST, this.texts.firstColumnControlUnitLCDBinding());
      map.put(ActuatorTestId.AMBIENT_LIGHT_SENSOR_TEST, this.texts.firstColumnControlUnitAmbientLightSensorBinding());
      map.put(ActuatorTestId.REED_SPEED_SENSOR_TEST, Bindings.createStringBinding(() -> ""));
      map.put(ActuatorTestId.RIM_SPEED_SENSOR_TEST, Bindings.createStringBinding(() -> ""));
      map.put(ActuatorTestId.LIGHT_POWER_PORT_TEST, Bindings.createStringBinding(() -> ""));
      map.put(ActuatorTestId.BBP_BUTTON_TEST, this.texts.firstColumnControlUnitKeysBinding());
      map.put(ActuatorTestId.BBP_LED_TEST, this.texts.firstColumnControlUnitLEDsBinding());
      map.put(ActuatorTestId.ABS_WSS_TEST, this.texts.firstColumnAbsWssSensorBinding());
      map.put(ActuatorTestId.ABS_REAR_SENSOR_TEST, Bindings.createStringBinding(() -> ""));
      return map;
   }

   private Map<ActuatorTestId, StringBinding> initTestIdToTestDescriptionMap() {
      Map<ActuatorTestId, StringBinding> map = new HashMap<>();
      map.put(ActuatorTestId.BRC_BUTTON_TEST, this.texts.testDescriptionControlUnitKeysBinding());
      map.put(ActuatorTestId.BRC3300_BUTTON_TEST, this.texts.testDescriptionControlUnitKeysBinding());
      map.put(ActuatorTestId.BRC_LED_TEST, this.texts.testDescriptionControlUnitLEDsBinding());
      map.put(ActuatorTestId.BRC_LCD_TEST, this.texts.testDescriptionControlUnitLCDBinding());
      map.put(ActuatorTestId.AMBIENT_LIGHT_SENSOR_TEST, this.texts.testDescriptionControlUnitAmbientLightSensorBinding());
      map.put(ActuatorTestId.REED_SPEED_SENSOR_TEST, this.texts.testDescriptionDriveUnitReedSensorBinding());
      map.put(ActuatorTestId.RIM_SPEED_SENSOR_TEST, this.texts.testDescriptionDriveUnitRimSensorBinding());
      map.put(ActuatorTestId.LIGHT_POWER_PORT_TEST, this.texts.testDescriptionDriveUnitLightPowerPortBinding());
      map.put(ActuatorTestId.BBP_BUTTON_TEST, Bindings.createStringBinding(() -> " "));
      map.put(ActuatorTestId.BBP_LED_TEST, Bindings.createStringBinding(() -> " "));
      map.put(ActuatorTestId.ABS_WSS_TEST, this.texts.testDescriptionAbsWssBinding());
      map.put(ActuatorTestId.ABS_REAR_SENSOR_TEST, this.texts.testDescriptionAbsRearSensorBinding());
      return map;
   }

   private Map<Component, StringBinding> initTypeToNameMap() {
      Map<Component, StringBinding> map = new HashMap<>();
      map.put(Components.INSTANCE.Battery(0), this.texts.txtHeaderBatteryPack1Binding());
      map.put(Components.INSTANCE.Battery(1), this.texts.txtHeaderBatteryPack1Binding());
      map.put(Components.INSTANCE.Battery(2), this.texts.txtHeaderBatteryPack1Binding());
      map.put(DriveUnit.INSTANCE, this.texts.txtHeaderDriveUnitBinding());
      map.put(RemoteControl.INSTANCE, this.texts.txtHeaderRemoteBinding());
      map.put(AntiLockBrakeSystem.INSTANCE, this.texts.txtHeaderAbsBinding());
      return map;
   }

   private Map<Component, TYPE> initComponentToTypeMap() {
      Map<Component, TYPE> map = new HashMap<>();
      map.put(Components.INSTANCE.Battery(0), TYPE.BATTERY);
      map.put(Components.INSTANCE.Battery(1), TYPE.BATTERY);
      map.put(Components.INSTANCE.Battery(2), TYPE.BATTERY);
      map.put(DriveUnit.INSTANCE, TYPE.DRIVE_UNIT);
      map.put(RemoteControl.INSTANCE, TYPE.REMOTE_CONTROL);
      map.put(AntiLockBrakeSystem.INSTANCE, TYPE.ANTI_LOCK_BRAKE_SYSTEM);
      map.put(ConnectModule.INSTANCE, TYPE.CONNECT_MODULE);
      return map;
   }

   private Map<ActuatorTestId, TestTileProperty.TestTypeVariant> initTestTypeVariantMap() {
      Map<ActuatorTestId, TestTileProperty.TestTypeVariant> map = new HashMap<>();
      map.put(ActuatorTestId.BRC_BUTTON_TEST, TestTileProperty.TestTypeVariant.KEYS);
      map.put(ActuatorTestId.BRC3300_BUTTON_TEST, TestTileProperty.TestTypeVariant.KEYS);
      map.put(ActuatorTestId.BRC_LED_TEST, TestTileProperty.TestTypeVariant.LED);
      map.put(ActuatorTestId.BRC_LCD_TEST, TestTileProperty.TestTypeVariant.LCD);
      map.put(ActuatorTestId.AMBIENT_LIGHT_SENSOR_TEST, TestTileProperty.TestTypeVariant.AMBIENT_LIGHT_SENSOR);
      map.put(ActuatorTestId.BBP_BUTTON_TEST, TestTileProperty.TestTypeVariant.KEYS);
      map.put(ActuatorTestId.BBP_LED_TEST, TestTileProperty.TestTypeVariant.LED);
      map.put(ActuatorTestId.REED_SPEED_SENSOR_TEST, TestTileProperty.TestTypeVariant.REED_SENSOR);
      map.put(ActuatorTestId.RIM_SPEED_SENSOR_TEST, TestTileProperty.TestTypeVariant.RIM_SENSOR);
      map.put(ActuatorTestId.LIGHT_POWER_PORT_TEST, TestTileProperty.TestTypeVariant.LIGHT_POWER_PORT);
      map.put(ActuatorTestId.ABS_REAR_SENSOR_TEST, TestTileProperty.TestTypeVariant.ABS_REAR_SENSOR);
      map.put(ActuatorTestId.ABS_WSS_TEST, TestTileProperty.TestTypeVariant.ABS_WSS);
      return map;
   }

   @NotNull
   private StringBinding getKeyResultText(ActuatorTestStepResult testResult) {
      return ActuatorTestStepResult.SUCCESS.equals(testResult)
         ? this.texts.keyStateOkBinding()
         : (ActuatorTestStepResult.FAILURE.equals(testResult) ? this.texts.keyStateErrorBinding() : Bindings.createStringBinding(() -> ""));
   }

   public enum TestDetailKeys {
      OVERALL_TEST_NAME,
      TEST_DESCRIPTION,
      FIRST_COLUMN_NAME;
   }

   public enum TestStatusKeys {
      TEST_RESULT_TEXT,
      TEST_NAME;
   }
}
