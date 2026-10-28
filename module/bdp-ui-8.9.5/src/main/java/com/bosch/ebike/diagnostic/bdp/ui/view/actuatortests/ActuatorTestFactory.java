package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests;

import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.IdentityDeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestId;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestStepId;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestStepResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestResultList;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.SetStepTestResultParams;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.SetTestNoteParams;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestsServiceAddress.DataPoints.ComponentTestResults;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestsServiceAddress.Methods.SetStepTestResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestsServiceAddress.Methods.SetTestNote;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.absrear.ActuatorAbsRearSensorTable;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.absrear.ActuatorTestAbsRearSensorViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.abswss.ActuatorTestWssSensorViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.abswss.ActuatorWssSensorTable;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.abswss.ActuatorWssSensorTableRow;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.als.ActuatorAlsTable;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.als.ActuatorTestAlsSensorAdditionalContentView;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.als.ActuatorTestAlsSensorAdditionalContentViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.als.ActuatorTestAlsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller.AbsWssSensorTestController;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller.AmbientLightSensorTestController;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller.BbpLedTestController;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller.BrcLcdTestController;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller.BrcLedTestController;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller.ButtonTestController;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller.SpeedSensorTestController;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller.SpeedSensorTestControllerFactory;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.key.ActuatorKeyTable;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.key.ActuatorTestKeyViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lcd.ActuatorLcdTable;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lcd.ActuatorTestLcdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.led.ActuatorLedTable;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.led.ActuatorTestLedViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lpp.ActuatorLppSensorTable;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lpp.ActuatorTestLppSensorAdditionalContentView;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lpp.ActuatorTestLppSensorAdditionalContentViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lpp.ActuatorTestLppSensorViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.reed.ActuatorReedSensorTable;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.reed.ActuatorTestReedSensorViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.rim.ActuatorRimSensorTable;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.rim.ActuatorTestRimSensorViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorBasicTableRow;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ThreeColumnsIconTextCheckboxTableRow;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ThreeColumnsRadioRadioTableRow;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.TwoColumnsCheckboxTableRow;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.common.collect.BiMap;
import com.google.common.collect.ImmutableBiMap.Builder;
import com.google.inject.Inject;
import com.google.inject.Injector;
import de.saxsys.mvvmfx.ViewTuple;
import de.saxsys.mvvmfx.utils.commands.Action;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.stream.Stream;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.StringProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ActuatorTestFactory {
   private static final Logger LOGGER = LoggerFactory.getLogger(ActuatorTestFactory.class);
   private final List<Consumer<ActuatorBasicTableRow.TestResult>> onTestResultChangeProviderList = new ArrayList<>();
   private final List<Consumer<String>> onNoteChangeList = new ArrayList<>();
   @Inject
   private ParticipantMixin mixin;
   @Inject
   private BdPropertiesFactory bdPropertiesFactory;
   @Inject
   private LanguageWrapper language;
   @Inject
   private BdFluentViewLoader bdFxmlViewLoader;
   @Inject
   private SpeedSensorTestControllerFactory speedSensorTestControllerFactory;
   @Inject
   private ActuatorTestLppSensorAdditionalContentViewModel lppSensorAdditionalContentViewModel;
   @Inject
   private ActuatorTestAlsSensorAdditionalContentViewModel alsSensorAdditionalContentViewModel;
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private Injector injector;
   @Inject
   private Settings settings;
   private final BiMap<ActuatorBasicTableRow.TestResult, ActuatorTestStepResult> testResultToStepResult = new Builder<ActuatorBasicTableRow.TestResult, ActuatorTestStepResult>()
      .put(ActuatorBasicTableRow.TestResult.OK, ActuatorTestStepResult.SUCCESS)
      .put(ActuatorBasicTableRow.TestResult.ERROR, ActuatorTestStepResult.FAILURE)
      .put(ActuatorBasicTableRow.TestResult.INITIAL, ActuatorTestStepResult.NOT_TESTED)
      .build();

   public Optional<ViewTuple<ActuatorTestView, ActuatorTestViewModel>> createActuatorTestViewTuple(
      TYPE_VARIANT componentTypeVariant, ActuatorTestModel actuatorTestModel
   ) {
      TestTileProperty.TestTypeVariant testTypeVariant = actuatorTestModel.getTestTypeVariant();
      ActuatorTestViewModel actuatorTestViewModel = null;
      if (Objects.nonNull(testTypeVariant) && Objects.nonNull(componentTypeVariant)) {
         TYPE_VARIANT typeVariant = Objects.requireNonNullElse(actuatorTestModel.getTypeVariant(), componentTypeVariant);

         actuatorTestViewModel = switch (testTypeVariant) {
            case LED -> this.createActuatorTestLed(typeVariant, actuatorTestModel);
            case LCD -> this.createActuatorTestLcd(typeVariant, actuatorTestModel);
            case KEYS -> this.createActuatorTestKey(typeVariant, actuatorTestModel);
            case RIM_SENSOR -> this.createActuatorTestRimSensor(typeVariant, actuatorTestModel);
            case REED_SENSOR -> this.createActuatorTestReedSensor(typeVariant, actuatorTestModel);
            case LIGHT_POWER_PORT -> this.createActuatorTestLpp(typeVariant, actuatorTestModel);
            case AMBIENT_LIGHT_SENSOR -> this.createActuatorTestAls(typeVariant, actuatorTestModel);
            case ABS_REAR_SENSOR -> this.createActuatorTestAbsRearSensor(typeVariant, actuatorTestModel);
            case ABS_WSS -> this.createActuatorTestWss(typeVariant, actuatorTestModel);
         };
      }

      return Objects.nonNull(actuatorTestViewModel)
         ? Optional.ofNullable(this.bdFxmlViewLoader.load(ActuatorTestView.class, actuatorTestViewModel))
         : Optional.empty();
   }

   private ActuatorTestViewModel createActuatorTestAls(TYPE_VARIANT componentTypeVariant, ActuatorTestModel actuatorTestModel) {
      DeviceIdentifier deviceId = actuatorTestModel.getDeviceId();
      ActuatorAlsTable tableData = this.createAlsTableData();
      ActuatorTestAlsViewModel viewModel = this.createAlsViewModel(componentTypeVariant, tableData, actuatorTestModel);
      if (componentTypeVariant.getType().equals(TYPE.REMOTE_CONTROL)) {
         AmbientLightSensorTestController ambientLightSensorTestController = this.injector.getInstance(AmbientLightSensorTestController.class);
         viewModel.isTestActive().addListener((observable, oldValue, newValue) -> {
            if (Boolean.TRUE.equals(newValue)) {
               ambientLightSensorTestController.startTest();
            } else {
               ambientLightSensorTestController.stopTest();
            }
         });
         ThreeColumnsIconTextCheckboxTableRow illuminate = tableData.createTableRow(ActuatorAlsTable.TESTS.ILLUMINATE_SENSOR);
         ambientLightSensorTestController.illuminateRecognizedProperty().addListener((observable, oldValue, newValue) -> {
            if (Boolean.TRUE.equals(newValue) && illuminate.testResultProperty().get() != ActuatorBasicTableRow.TestResult.ERROR) {
               illuminate.testResultProperty().setValue(ActuatorBasicTableRow.TestResult.OK);
            }
         });
         ThreeColumnsIconTextCheckboxTableRow darken = tableData.createTableRow(ActuatorAlsTable.TESTS.DARKEN_SENSOR);
         ambientLightSensorTestController.darkenRecognizedProperty().addListener((observable, oldValue, newValue) -> {
            if (Boolean.TRUE.equals(newValue) && darken.testResultProperty().get() != ActuatorBasicTableRow.TestResult.ERROR) {
               darken.testResultProperty().setValue(ActuatorBasicTableRow.TestResult.OK);
            }
         });
         this.setCurrentNoteFromDomain(ActuatorTestId.AMBIENT_LIGHT_SENSOR_TEST, deviceId, viewModel.note().textProperty());
         this.setCurrentTestResultFromDomain(ActuatorTestStepId.ILLUMINATE_SENSOR, deviceId, illuminate);
         this.setCurrentTestResultFromDomain(ActuatorTestStepId.DARKEN_SENSOR, deviceId, darken);
         this.propagateTestNoteChangesToDomain(ActuatorTestId.AMBIENT_LIGHT_SENSOR_TEST, deviceId, viewModel.note().textProperty());
         this.propagateTestResultChangesToDomain(ActuatorTestStepId.ILLUMINATE_SENSOR, deviceId, illuminate);
         this.propagateTestResultChangesToDomain(ActuatorTestStepId.DARKEN_SENSOR, deviceId, darken);
         tableData.tableRows().addAll(illuminate, darken);
         if (this.settings.get(Setting.ShowActuatortestAlsBrightnesFeature)) {
            ViewTuple<ActuatorTestAlsSensorAdditionalContentView, ActuatorTestAlsSensorAdditionalContentViewModel> additionalContent = this.bdFxmlViewLoader
               .load(ActuatorTestAlsSensorAdditionalContentView.class, this.alsSensorAdditionalContentViewModel);
            additionalContent.getViewModel().brightnesProperty().bind(ambientLightSensorTestController.brightnesProperty());
            viewModel.nodeBetweenTestButtonAndTable().set(additionalContent.getView());
         }
      }

      viewModel.updateComponentTestStateProperty();
      return viewModel;
   }

   private ActuatorTestViewModel createActuatorTestWss(TYPE_VARIANT componentTypeVariant, ActuatorTestModel actuatorTestModel) {
      DeviceIdentifier deviceId = actuatorTestModel.getDeviceId();
      ActuatorWssSensorTable tableData = this.createWssTableData();
      ActuatorTestWssSensorViewModel viewModel = this.createWssViewModel(componentTypeVariant, tableData, actuatorTestModel);
      if (componentTypeVariant.getType().equals(TYPE.ANTI_LOCK_BRAKE_SYSTEM)) {
         ActuatorWssSensorTableRow frontRow = tableData.createTableRow(ActuatorWssSensorTable.TESTS.FRONT_WHEEL);
         ActuatorWssSensorTableRow rearRow = tableData.createTableRow(ActuatorWssSensorTable.TESTS.REAR_WHEEL);
         this.setCurrentNoteFromDomain(ActuatorTestId.ABS_WSS_TEST, deviceId, viewModel.note().textProperty());
         this.setCurrentTestResultFromDomain(ActuatorTestStepId.ABS_WSS_FRONT_WHEEL, deviceId, frontRow);
         this.setCurrentTestResultFromDomain(ActuatorTestStepId.ABS_WSS_REAR_WHEEL, deviceId, rearRow);
         this.propagateTestNoteChangesToDomain(ActuatorTestId.ABS_WSS_TEST, deviceId, viewModel.note().textProperty());
         this.propagateTestResultChangesToDomain(ActuatorTestStepId.ABS_WSS_FRONT_WHEEL, deviceId, frontRow);
         this.propagateTestResultChangesToDomain(ActuatorTestStepId.ABS_WSS_REAR_WHEEL, deviceId, rearRow);
         tableData.tableRows().addAll(frontRow, rearRow);
         AbsWssSensorTestController controller = this.injector.getInstance(AbsWssSensorTestController.class);
         viewModel.isTestActive().addListener((observable, oldValue, newValue) -> {
            if (Boolean.TRUE.equals(newValue)) {
               controller.startTest(frontRow, rearRow);
            } else {
               controller.stopTest(frontRow, rearRow);
            }
         });
      }

      viewModel.updateComponentTestStateProperty();
      return viewModel;
   }

   private ActuatorTestLedViewModel createActuatorTestLedRemoteControl(ActuatorTestModel actuatorTestModel) {
      DeviceIdentifier deviceId = actuatorTestModel.getDeviceId();
      ActuatorLedTable tableData = this.createLedTableData();
      ActuatorTestLedViewModel viewModel = this.createLedViewModel(tableData, actuatorTestModel);
      BrcLedTestController controller = this.injector.getInstance(BrcLedTestController.class);
      viewModel.isTestActive().addListener((observable, oldValue, newValue) -> {
         if (Boolean.TRUE.equals(newValue)) {
            controller.startTest(viewModel);
         } else {
            controller.stopTest();
         }
      });
      ThreeColumnsRadioRadioTableRow red = tableData.createTableRow(ActuatorLedTable.LED_TESTS.RED);
      ThreeColumnsRadioRadioTableRow green = tableData.createTableRow(ActuatorLedTable.LED_TESTS.GREEN);
      ThreeColumnsRadioRadioTableRow blue = tableData.createTableRow(ActuatorLedTable.LED_TESTS.BLUE);
      this.setCurrentNoteFromDomain(ActuatorTestId.BRC_LED_TEST, deviceId, viewModel.note().textProperty());
      this.setCurrentTestResultFromDomain(ActuatorTestStepId.BRC_LED_RED, deviceId, red);
      this.setCurrentTestResultFromDomain(ActuatorTestStepId.BRC_LED_GREEN, deviceId, green);
      this.setCurrentTestResultFromDomain(ActuatorTestStepId.BRC_LED_BLUE, deviceId, blue);
      this.propagateTestNoteChangesToDomain(ActuatorTestId.BRC_LED_TEST, deviceId, viewModel.note().textProperty());
      this.propagateTestResultChangesToDomain(ActuatorTestStepId.BRC_LED_RED, deviceId, red);
      this.propagateTestResultChangesToDomain(ActuatorTestStepId.BRC_LED_GREEN, deviceId, green);
      this.propagateTestResultChangesToDomain(ActuatorTestStepId.BRC_LED_BLUE, deviceId, blue);
      tableData.tableRows().addAll(red, green, blue);
      viewModel.updateComponentTestStateProperty();
      return viewModel;
   }

   private ActuatorTestLcdViewModel createActuatorTestLcdRemoteControl(ActuatorTestModel actuatorTestModel) {
      DeviceIdentifier deviceId = actuatorTestModel.getDeviceId();
      ActuatorLcdTable tableData = this.createLcdTableData();
      ActuatorTestLcdViewModel viewModel = this.createLcdViewModel(tableData, actuatorTestModel);
      BrcLcdTestController controller = this.injector.getInstance(BrcLcdTestController.class);
      viewModel.isTestActive().addListener((observable, oldValue, newValue) -> {
         if (Boolean.TRUE.equals(newValue)) {
            controller.startTest();
         } else {
            controller.stopTest();
         }
      });
      ThreeColumnsRadioRadioTableRow red = tableData.createTableRow(ActuatorLcdTable.LCD_TESTS.RED);
      ThreeColumnsRadioRadioTableRow green = tableData.createTableRow(ActuatorLcdTable.LCD_TESTS.GREEN);
      ThreeColumnsRadioRadioTableRow blue = tableData.createTableRow(ActuatorLcdTable.LCD_TESTS.BLUE);
      ThreeColumnsRadioRadioTableRow white = tableData.createTableRow(ActuatorLcdTable.LCD_TESTS.WHITE);
      this.setCurrentNoteFromDomain(ActuatorTestId.BRC_LCD_TEST, deviceId, viewModel.note().textProperty());
      this.setCurrentTestResultFromDomain(ActuatorTestStepId.BRC_LCD_RED, deviceId, red);
      this.setCurrentTestResultFromDomain(ActuatorTestStepId.BRC_LCD_GREEN, deviceId, green);
      this.setCurrentTestResultFromDomain(ActuatorTestStepId.BRC_LCD_BLUE, deviceId, blue);
      this.setCurrentTestResultFromDomain(ActuatorTestStepId.BRC_LCD_WHITE, deviceId, white);
      this.propagateTestNoteChangesToDomain(ActuatorTestId.BRC_LCD_TEST, deviceId, viewModel.note().textProperty());
      this.propagateTestResultChangesToDomain(ActuatorTestStepId.BRC_LCD_RED, deviceId, red);
      this.propagateTestResultChangesToDomain(ActuatorTestStepId.BRC_LCD_GREEN, deviceId, green);
      this.propagateTestResultChangesToDomain(ActuatorTestStepId.BRC_LCD_BLUE, deviceId, blue);
      this.propagateTestResultChangesToDomain(ActuatorTestStepId.BRC_LCD_WHITE, deviceId, white);
      tableData.tableRows().addAll(red, green, blue, white);
      viewModel.updateComponentTestStateProperty();
      return viewModel;
   }

   private ActuatorTestLedViewModel createActuatorTestLedBattery(ActuatorTestModel actuatorTestModel) {
      DeviceIdentifier deviceId = actuatorTestModel.getDeviceId();
      ActuatorLedTable tableData = this.createLedTableData();
      ActuatorTestLedViewModel viewModel = this.createLedViewModel(tableData, actuatorTestModel);
      BbpLedTestController controller = this.injector.getInstance(BbpLedTestController.class);
      viewModel.isTestActive().addListener((observable, oldValue, newValue) -> {
         if (actuatorTestModel.getDiagnosableDevice() instanceof Battery battery) {
            if (Boolean.TRUE.equals(newValue)) {
               controller.startTest(viewModel, battery);
            } else {
               controller.stopTest(battery);
            }
         }
      });
      ThreeColumnsRadioRadioTableRow blue = tableData.createTableRow(ActuatorLedTable.LED_TESTS.BLUE);
      this.setCurrentTestResultFromDomain(ActuatorTestStepId.BBP_LED_BLUE, deviceId, blue);
      this.setCurrentNoteFromDomain(ActuatorTestId.BBP_LED_TEST, deviceId, viewModel.note().textProperty());
      this.propagateTestResultChangesToDomain(ActuatorTestStepId.BBP_LED_BLUE, deviceId, blue);
      this.propagateTestNoteChangesToDomain(ActuatorTestId.BBP_LED_TEST, deviceId, viewModel.note().textProperty());
      tableData.tableRows().addAll(blue);
      viewModel.updateComponentTestStateProperty();
      return viewModel;
   }

   ActuatorTestLedViewModel createActuatorTestLed(TYPE_VARIANT componentTypeVariant, ActuatorTestModel actuatorTestModel) {
      ActuatorTestLedViewModel viewModel = null;
      if (componentTypeVariant.getType() == TYPE.REMOTE_CONTROL) {
         viewModel = this.createActuatorTestLedRemoteControl(actuatorTestModel);
      } else if (componentTypeVariant.getType() == TYPE.BATTERY) {
         viewModel = this.createActuatorTestLedBattery(actuatorTestModel);
      }

      return viewModel;
   }

   ActuatorTestLcdViewModel createActuatorTestLcd(TYPE_VARIANT componentTypeVariant, ActuatorTestModel actuatorTestModel) {
      ActuatorTestLcdViewModel viewModel = null;
      return this.createActuatorTestLcdRemoteControl(actuatorTestModel);
   }

   ActuatorTestKeyViewModel createActuatorTestKeyForBRC3800(ActuatorTestModel actuatorTestModel) {
      return this.createActuatorTestKeyForBRC3600(actuatorTestModel);
   }

   ActuatorTestKeyViewModel createActuatorTestKeyForBRC3600(ActuatorTestModel actuatorTestModel) {
      DeviceIdentifier deviceId = actuatorTestModel.getDeviceId();
      ActuatorKeyTable tableData = this.createKeyTableData();
      ActuatorTestKeyViewModel viewModel = this.createKeyViewModel(tableData, actuatorTestModel);
      ThreeColumnsIconTextCheckboxTableRow plus = tableData.createTableRow(ActuatorKeyTable.TESTS.PLUS);
      ThreeColumnsIconTextCheckboxTableRow minus = tableData.createTableRow(ActuatorKeyTable.TESTS.MINUS);
      ThreeColumnsIconTextCheckboxTableRow left = tableData.createTableRow(ActuatorKeyTable.TESTS.LEFT);
      ThreeColumnsIconTextCheckboxTableRow right = tableData.createTableRow(ActuatorKeyTable.TESTS.RIGHT);
      ThreeColumnsIconTextCheckboxTableRow center = tableData.createTableRow(ActuatorKeyTable.TESTS.CENTER);
      ThreeColumnsIconTextCheckboxTableRow start = tableData.createTableRow(ActuatorKeyTable.TESTS.START);
      this.setCurrentNoteFromDomain(ActuatorTestId.BRC_BUTTON_TEST, deviceId, viewModel.note().textProperty());
      this.setCurrentTestResultFromDomain(ActuatorTestStepId.BRC_BUTTON_PLUS, deviceId, plus);
      this.setCurrentTestResultFromDomain(ActuatorTestStepId.BRC_BUTTON_MINUS, deviceId, minus);
      this.setCurrentTestResultFromDomain(ActuatorTestStepId.BRC_BUTTON_LEFT, deviceId, left);
      this.setCurrentTestResultFromDomain(ActuatorTestStepId.BRC_BUTTON_RIGHT, deviceId, right);
      this.setCurrentTestResultFromDomain(ActuatorTestStepId.BRC_BUTTON_CENTER, deviceId, center);
      this.setCurrentTestResultFromDomain(ActuatorTestStepId.BRC_BUTTON_POWER, deviceId, start);
      this.propagateTestNoteChangesToDomain(ActuatorTestId.BRC_BUTTON_TEST, deviceId, viewModel.note().textProperty());
      this.propagateTestResultChangesToDomain(ActuatorTestStepId.BRC_BUTTON_PLUS, deviceId, plus);
      this.propagateTestResultChangesToDomain(ActuatorTestStepId.BRC_BUTTON_MINUS, deviceId, minus);
      this.propagateTestResultChangesToDomain(ActuatorTestStepId.BRC_BUTTON_LEFT, deviceId, left);
      this.propagateTestResultChangesToDomain(ActuatorTestStepId.BRC_BUTTON_RIGHT, deviceId, right);
      this.propagateTestResultChangesToDomain(ActuatorTestStepId.BRC_BUTTON_CENTER, deviceId, center);
      this.propagateTestResultChangesToDomain(ActuatorTestStepId.BRC_BUTTON_POWER, deviceId, start);
      tableData.tableRows().addAll(plus, minus, left, right, center, start);
      this.setBrcKeyEventAction(
         viewModel,
         plus.testResultProperty(),
         minus.testResultProperty(),
         left.testResultProperty(),
         right.testResultProperty(),
         center.testResultProperty(),
         start.testResultProperty(),
         null,
         new IdentityDeviceIdentifier(),
         false
      );
      return viewModel;
   }

   ActuatorTestKeyViewModel createActuatorTestKeyForBRC3100(ActuatorTestModel actuatorTestModel) {
      DeviceIdentifier deviceId = actuatorTestModel.getDeviceId();
      ActuatorKeyTable tableData = this.createKeyTableData();
      ActuatorTestKeyViewModel viewModel = this.createKeyViewModel(tableData, actuatorTestModel);
      ThreeColumnsIconTextCheckboxTableRow mode = tableData.createTableRow(ActuatorKeyTable.TESTS.PLUS_MINUS);
      ThreeColumnsIconTextCheckboxTableRow start = tableData.createTableRow(ActuatorKeyTable.TESTS.START);
      this.setCurrentNoteFromDomain(ActuatorTestId.BRC_BUTTON_TEST, deviceId, viewModel.note().textProperty());
      this.setCurrentTestResultFromDomain(ActuatorTestStepId.BRC_BUTTON_MODE, deviceId, mode);
      this.setCurrentTestResultFromDomain(ActuatorTestStepId.BRC_BUTTON_POWER, deviceId, start);
      this.propagateTestNoteChangesToDomain(ActuatorTestId.BRC_BUTTON_TEST, deviceId, viewModel.note().textProperty());
      this.propagateTestResultChangesToDomain(ActuatorTestStepId.BRC_BUTTON_MODE, deviceId, mode);
      this.propagateTestResultChangesToDomain(ActuatorTestStepId.BRC_BUTTON_POWER, deviceId, start);
      tableData.tableRows().addAll(mode, start);
      this.setBrcKeyEventAction(
         viewModel, null, null, null, null, null, start.testResultProperty(), mode.testResultProperty(), new IdentityDeviceIdentifier(), false
      );
      return viewModel;
   }

   ActuatorTestKeyViewModel createActuatorTestKeyForBRC3300(ActuatorTestModel actuatorTestModel) {
      DeviceIdentifier deviceId = actuatorTestModel.getDeviceId();
      ActuatorKeyTable tableData = this.createKeyTableData();
      ActuatorTestKeyViewModel viewModel = this.createKeyViewModel(tableData, actuatorTestModel);
      ThreeColumnsIconTextCheckboxTableRow plus = tableData.createTableRow(ActuatorKeyTable.TESTS.PLUS);
      ThreeColumnsIconTextCheckboxTableRow minus = tableData.createTableRow(ActuatorKeyTable.TESTS.MINUS);
      ThreeColumnsIconTextCheckboxTableRow center = tableData.createTableRow(ActuatorKeyTable.TESTS.CENTER);
      this.setCurrentNoteFromDomain(ActuatorTestId.BRC3300_BUTTON_TEST, deviceId, viewModel.note().textProperty());
      this.setCurrentTestResultFromDomain(ActuatorTestStepId.BRC_BUTTON_PLUS, deviceId, plus);
      this.setCurrentTestResultFromDomain(ActuatorTestStepId.BRC_BUTTON_MINUS, deviceId, minus);
      this.setCurrentTestResultFromDomain(ActuatorTestStepId.BRC_BUTTON_CENTER, deviceId, center);
      this.propagateTestNoteChangesToDomain(ActuatorTestId.BRC3300_BUTTON_TEST, deviceId, viewModel.note().textProperty());
      this.propagateTestResultChangesToDomain(ActuatorTestStepId.BRC_BUTTON_PLUS, deviceId, plus);
      this.propagateTestResultChangesToDomain(ActuatorTestStepId.BRC_BUTTON_MINUS, deviceId, minus);
      this.propagateTestResultChangesToDomain(ActuatorTestStepId.BRC_BUTTON_CENTER, deviceId, center);
      tableData.tableRows().addAll(plus, minus, center);
      this.setBrcKeyEventAction(
         viewModel, plus.testResultProperty(), minus.testResultProperty(), null, null, center.testResultProperty(), null, null, deviceId, true
      );
      return viewModel;
   }

   private ActuatorTestKeyViewModel createActuatorTestKeyForBattery(ActuatorTestModel actuatorTestModel) {
      Battery battery = (Battery)actuatorTestModel.getDiagnosableDevice();
      DeviceIdentifier deviceId = actuatorTestModel.getDeviceId();
      ActuatorKeyTable tableData = this.createKeyTableData();
      ActuatorTestKeyViewModel viewModel = this.createKeyViewModel(tableData, actuatorTestModel);
      ThreeColumnsIconTextCheckboxTableRow start = tableData.createTableRow(ActuatorKeyTable.TESTS.START);
      this.setCurrentNoteFromDomain(ActuatorTestId.BBP_BUTTON_TEST, deviceId, viewModel.note().textProperty());
      this.setCurrentTestResultFromDomain(ActuatorTestStepId.BBP_BUTTON_POWER, deviceId, start);
      this.propagateTestNoteChangesToDomain(ActuatorTestId.BBP_BUTTON_TEST, deviceId, viewModel.note().textProperty());
      this.propagateTestResultChangesToDomain(ActuatorTestStepId.BBP_BUTTON_POWER, deviceId, start);
      tableData.tableRows().addAll(start);
      this.setBbpKeyEventAction(viewModel, start.testResultProperty(), battery);
      return viewModel;
   }

   private ActuatorTestViewModel createActuatorTestKey(TYPE_VARIANT componentTypeVariant, ActuatorTestModel actuatorTestModel) {
      ActuatorTestKeyViewModel viewModel = null;
      TYPE_VARIANT typeVariant = Objects.requireNonNullElse(actuatorTestModel.getTypeVariant(), componentTypeVariant);
      if (typeVariant.getType().equals(TYPE.REMOTE_CONTROL)) {
         if (typeVariant.equals(TYPE_VARIANT.REMOTE_CONTROL_BRC3100)) {
            viewModel = this.createActuatorTestKeyForBRC3100(actuatorTestModel);
         } else if (typeVariant.equals(TYPE_VARIANT.REMOTE_CONTROL_BRC3800)) {
            viewModel = this.createActuatorTestKeyForBRC3800(actuatorTestModel);
         } else {
            viewModel = this.createActuatorTestKeyForBRC3600(actuatorTestModel);
         }
      } else if (List.of(TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3300, TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3310).contains(typeVariant)) {
         viewModel = this.createActuatorTestKeyForBRC3300(actuatorTestModel);
      } else if (componentTypeVariant.getType() == TYPE.BATTERY) {
         viewModel = this.createActuatorTestKeyForBattery(actuatorTestModel);
      }

      if (viewModel != null) {
         viewModel.updateComponentTestStateProperty();
      }

      return viewModel;
   }

   private void setCurrentNoteFromDomain(ActuatorTestId testId, DeviceIdentifier deviceId, StringProperty noteProperty) {
      if (noteProperty != null) {
         ActuatorTestResult testResult = this.getActuatorTestResult(testId, deviceId);
         if (testResult != null) {
            noteProperty.setValue(testResult.getNote());
         }
      }
   }

   private void setCurrentTestResultFromDomain(ActuatorTestStepId stepId, DeviceIdentifier deviceId, ActuatorBasicTableRow row) {
      if (row != null) {
         ActuatorTestStepResult stepResult = this.getActuatorTestStepResult(stepId, deviceId);
         if (stepResult != null) {
            row.testResultProperty().set(this.convertTestResult(stepResult));
         }
      }
   }

   @Nullable
   private ActuatorTestResult getActuatorTestResult(ActuatorTestId testId, DeviceIdentifier deviceId) {
      return this.getActuatorTestResultsForDevice(deviceId).filter(testResult -> testResult.getActuatorTestId() == testId).findAny().orElse(null);
   }

   @NotNull
   private Stream<ActuatorTestResult> getActuatorTestResultsForDevice(DeviceIdentifier deviceId) {
      return this.getAllComponentTestResults()
         .stream()
         .flatMap(componentTestResult -> componentTestResult.getActuatorTestResults().stream())
         .filter(testResult -> deviceId == null || deviceId.equals(testResult.getDeviceId()));
   }

   @Nullable
   private ActuatorTestStepResult getActuatorTestStepResult(ActuatorTestStepId stepId, @Nullable DeviceIdentifier deviceId) {
      return this.getActuatorTestResultsForDevice(deviceId)
         .flatMap(testResult -> testResult.getStepResults().entrySet().stream())
         .filter(entry -> entry.getKey() == stepId)
         .map(Entry::getValue)
         .findAny()
         .orElse(null);
   }

   @NotNull
   private List<ComponentTestResult> getAllComponentTestResults() {
      ComponentTestResultList componentTestResultList = this.mixin.getBus().read(ComponentTestResults.INSTANCE);
      return componentTestResultList != null ? componentTestResultList.getAllResults() : List.of();
   }

   private ActuatorBasicTableRow.TestResult convertTestResult(ActuatorTestStepResult newValue) {
      return this.testResultToStepResult.inverse().get(newValue);
   }

   private ActuatorTestStepResult convertTestResult(ActuatorBasicTableRow.TestResult newValue) {
      return this.testResultToStepResult.get(newValue);
   }

   public List<Consumer<ActuatorBasicTableRow.TestResult>> getOnTestResultChangeProviderList() {
      return this.onTestResultChangeProviderList;
   }

   private Consumer<ActuatorBasicTableRow.TestResult> onTestResultChange(ActuatorTestStepId stepId, DeviceIdentifier deviceId) {
      return testResult -> this.updateTestResultInDomain(stepId, deviceId, testResult);
   }

   private void propagateTestResultChangesToDomain(ActuatorTestStepId stepId, @Nullable DeviceIdentifier deviceId, ActuatorBasicTableRow row) {
      if (row != null && row.testResultProperty() != null) {
         Consumer<ActuatorBasicTableRow.TestResult> onTestResultChange = this.onTestResultChange(stepId, deviceId);
         this.onTestResultChangeProviderList.add(onTestResultChange);
         ListenerHandle.createWeakReadableFor(row.testResultProperty(), onTestResultChange).subscribe();
      }
   }

   private void propagateTestNoteChangesToDomain(ActuatorTestId testId, @Nullable DeviceIdentifier deviceId, StringProperty noteTextProperty) {
      Consumer<String> onNoteChange = note -> this.updateTestNoteInDomain(testId, deviceId, note);
      this.onNoteChangeList.add(onNoteChange);
      ListenerHandle.createWeakReadableFor(noteTextProperty, onNoteChange).subscribe();
   }

   private void updateTestResultInDomain(ActuatorTestStepId stepId, @Nullable DeviceIdentifier deviceId, ActuatorBasicTableRow.TestResult newValue) {
      ActuatorTestStepResult result = this.convertTestResult(newValue);
      if (stepId != null && result != null) {
         SetStepTestResultParams params = new SetStepTestResultParams(stepId, result, deviceId);
         this.mixin.getBus().rpcSync(SetStepTestResult.INSTANCE, params).observeLeft(EitherUtils.log(LOGGER));
      } else {
         LOGGER.error("Unknown step {} or result {}", stepId, newValue);
      }
   }

   private void updateTestNoteInDomain(ActuatorTestId testId, DeviceIdentifier deviceId, String note) {
      if (testId == null) {
         LOGGER.error("Could not update note for test as test id was null");
      } else {
         SetTestNoteParams params = new SetTestNoteParams(testId, note, deviceId);
         this.mixin.getBus().rpcSync(SetTestNote.INSTANCE, params).observeLeft(EitherUtils.log(LOGGER));
      }
   }

   private void setBrcKeyEventAction(
      final ActuatorTestKeyViewModel viewModel,
      @Nullable final ObjectProperty<ActuatorBasicTableRow.TestResult> plus,
      @Nullable final ObjectProperty<ActuatorBasicTableRow.TestResult> minus,
      @Nullable final ObjectProperty<ActuatorBasicTableRow.TestResult> left,
      @Nullable final ObjectProperty<ActuatorBasicTableRow.TestResult> right,
      @Nullable final ObjectProperty<ActuatorBasicTableRow.TestResult> center,
      @Nullable final ObjectProperty<ActuatorBasicTableRow.TestResult> start,
      @Nullable final ObjectProperty<ActuatorBasicTableRow.TestResult> mode,
      @NotNull final DeviceIdentifier deviceId,
      final boolean isBle
   ) {
      final ButtonTestController buttonTestController = this.injector.getInstance(ButtonTestController.class);
      viewModel.setOnTestButtonAction(new Action() {
         @Override
         protected void action() {
            if (viewModel.isTestActive().get()) {
               buttonTestController.startBrcTest(viewModel, plus, minus, left, right, center, start, mode, deviceId, isBle);
            } else {
               buttonTestController.stopTest();
            }
         }
      });
   }

   private void setBbpKeyEventAction(
      final ActuatorTestKeyViewModel viewModel, final ObjectProperty<ActuatorBasicTableRow.TestResult> power, final Battery battery
   ) {
      final ButtonTestController buttonTestController = this.injector.getInstance(ButtonTestController.class);
      viewModel.setOnTestButtonAction(new Action() {
         @Override
         protected void action() {
            if (viewModel.isTestActive().get()) {
               buttonTestController.startBbpTest(viewModel, power, battery);
            } else {
               buttonTestController.stopTest();
            }
         }
      });
   }

   private ActuatorTestViewModel createActuatorTestRimSensor(TYPE_VARIANT componentTypeVariant, ActuatorTestModel actuatorTestModel) {
      DeviceIdentifier deviceId = actuatorTestModel.getDeviceId();
      SpeedSensorTestController controller = this.speedSensorTestControllerFactory.get(SpeedSourceConfigurationEnum.RIM_MAGNET);
      ActuatorRimSensorTable tableData = this.createRimTableData();
      ActuatorTestRimSensorViewModel viewModel = this.createRimViewModel(componentTypeVariant, tableData, actuatorTestModel);
      if (componentTypeVariant.getType().equals(TYPE.DRIVE_UNIT)) {
         TwoColumnsCheckboxTableRow rotation = tableData.createTableRow(ActuatorRimSensorTable.TESTS.ROTATION_SENSOR);
         this.setCurrentTestResultFromDomain(ActuatorTestStepId.RIM_SENSOR, deviceId, rotation);
         this.setCurrentNoteFromDomain(ActuatorTestId.RIM_SPEED_SENSOR_TEST, deviceId, viewModel.note().textProperty());
         this.propagateTestNoteChangesToDomain(ActuatorTestId.RIM_SPEED_SENSOR_TEST, deviceId, viewModel.note().textProperty());
         this.propagateTestResultChangesToDomain(ActuatorTestStepId.RIM_SENSOR, deviceId, rotation);
         tableData.tableRows().addAll(rotation);
         this.createRimReedPopupHandlerControl(viewModel, controller);
      }

      viewModel.updateComponentTestStateProperty();
      return viewModel;
   }

   private ActuatorTestViewModel createActuatorTestAbsRearSensor(TYPE_VARIANT componentTypeVariant, ActuatorTestModel actuatorTestModel) {
      DeviceIdentifier deviceId = actuatorTestModel.getDeviceId();
      SpeedSensorTestController controller = this.speedSensorTestControllerFactory.get(SpeedSourceConfigurationEnum.ABS_REAR);
      ActuatorAbsRearSensorTable tableData = this.createAbsTableData();
      ActuatorTestAbsRearSensorViewModel viewModel = this.createAbsViewModel(componentTypeVariant, tableData, actuatorTestModel);
      if (componentTypeVariant.getType().equals(TYPE.ANTI_LOCK_BRAKE_SYSTEM)) {
         TwoColumnsCheckboxTableRow rotation = tableData.createTableRow(ActuatorAbsRearSensorTable.TESTS.ROTATION_SENSOR);
         this.setCurrentNoteFromDomain(ActuatorTestId.ABS_REAR_SENSOR_TEST, deviceId, viewModel.note().textProperty());
         this.setCurrentTestResultFromDomain(ActuatorTestStepId.ABS_REAR_SENSOR_STEP, deviceId, rotation);
         this.propagateTestNoteChangesToDomain(ActuatorTestId.ABS_REAR_SENSOR_TEST, deviceId, viewModel.note().textProperty());
         this.propagateTestResultChangesToDomain(ActuatorTestStepId.ABS_REAR_SENSOR_STEP, deviceId, rotation);
         tableData.tableRows().addAll(rotation);
         this.createRimReedPopupHandlerControl(viewModel, controller);
      }

      viewModel.updateComponentTestStateProperty();
      return viewModel;
   }

   private ActuatorTestViewModel createActuatorTestReedSensor(TYPE_VARIANT componentTypeVariant, ActuatorTestModel actuatorTestModel) {
      DeviceIdentifier deviceId = actuatorTestModel.getDeviceId();
      SpeedSensorTestController controller = this.speedSensorTestControllerFactory.get(SpeedSourceConfigurationEnum.REED);
      ActuatorReedSensorTable tableData = this.createReedTableData();
      ActuatorTestReedSensorViewModel viewModel = this.createReedViewModel(componentTypeVariant, tableData, actuatorTestModel);
      if (componentTypeVariant.getType().equals(TYPE.DRIVE_UNIT)) {
         TwoColumnsCheckboxTableRow rotation = tableData.createTableRow(ActuatorReedSensorTable.TESTS.ROTATION_SENSOR);
         this.setCurrentTestResultFromDomain(ActuatorTestStepId.REED_SENSOR, deviceId, rotation);
         this.setCurrentNoteFromDomain(ActuatorTestId.REED_SPEED_SENSOR_TEST, deviceId, viewModel.note().textProperty());
         this.propagateTestNoteChangesToDomain(ActuatorTestId.REED_SPEED_SENSOR_TEST, deviceId, viewModel.note().textProperty());
         this.propagateTestResultChangesToDomain(ActuatorTestStepId.REED_SENSOR, deviceId, rotation);
         tableData.tableRows().addAll(rotation);
         this.createRimReedPopupHandlerControl(viewModel, controller);
      }

      viewModel.updateComponentTestStateProperty();
      return viewModel;
   }

   protected void createRimReedPopupHandlerControl(final ActuatorTestViewModel viewModel, final SpeedSensorTestController controller) {
      viewModel.setOnTestButtonAction(
         new Action() {
            @Override
            protected void action() {
               if (viewModel.isTestActive().get()) {
                  controller.testSuccessful()
                     .addListener(
                        (observable, oldValue, newValue) -> {
                           if (Boolean.TRUE.equals(newValue) && viewModel.getActuatorTableViewModel().tableProperty().isNotNull().get()) {
                              viewModel.getActuatorTableViewModel()
                                 .tableProperty()
                                 .get()
                                 .tableRows()
                                 .get(0)
                                 .testResultProperty()
                                 .set(ActuatorBasicTableRow.TestResult.OK);
                           }
                        }
                     );
                  controller.startTest(viewModel);
               } else {
                  controller.stopTest();
               }
            }
         }
      );
   }

   private ActuatorTestViewModel createActuatorTestLpp(TYPE_VARIANT componentTypeVariant, ActuatorTestModel actuatorTestModel) {
      DeviceIdentifier deviceId = actuatorTestModel.getDeviceId();
      ActuatorLppSensorTable tableData = this.createLppTableData();
      ActuatorTestLppSensorViewModel viewModel = this.createLppViewModel(componentTypeVariant, tableData, actuatorTestModel);
      if (componentTypeVariant.getType().equals(TYPE.DRIVE_UNIT)) {
         ViewTuple<ActuatorTestLppSensorAdditionalContentView, ActuatorTestLppSensorAdditionalContentViewModel> additionalContent = this.bdFxmlViewLoader
            .load(ActuatorTestLppSensorAdditionalContentView.class, this.lppSensorAdditionalContentViewModel);
         additionalContent.getViewModel().isTestActiveProperty().bind(viewModel.isTestActive());
         ThreeColumnsRadioRadioTableRow light = tableData.createTableRow(
            ActuatorLppSensorTable.TESTS.LIGHT, additionalContent.getViewModel().switchActivatedProperty().selectedProperty()
         );
         this.setCurrentTestResultFromDomain(ActuatorTestStepId.LIGHT_POWER_PORT_STEP, deviceId, light);
         this.setCurrentNoteFromDomain(ActuatorTestId.LIGHT_POWER_PORT_TEST, deviceId, viewModel.note().textProperty());
         this.propagateTestNoteChangesToDomain(ActuatorTestId.LIGHT_POWER_PORT_TEST, deviceId, viewModel.note().textProperty());
         this.propagateTestResultChangesToDomain(ActuatorTestStepId.LIGHT_POWER_PORT_STEP, deviceId, light);
         tableData.tableRows().addAll(light);
         viewModel.nodeBetweenTestButtonAndTable().set(additionalContent.getView());
      }

      viewModel.updateComponentTestStateProperty();
      return viewModel;
   }

   protected ActuatorAlsTable createAlsTableData() {
      return new ActuatorAlsTable(this.bdPropertiesFactory, this.popupProvider);
   }

   protected ActuatorWssSensorTable createWssTableData() {
      return new ActuatorWssSensorTable(this.bdPropertiesFactory, this.popupProvider);
   }

   protected ActuatorLedTable createLedTableData() {
      return new ActuatorLedTable(this.bdPropertiesFactory, this.popupProvider);
   }

   protected ActuatorLcdTable createLcdTableData() {
      return new ActuatorLcdTable(this.bdPropertiesFactory, this.popupProvider);
   }

   protected ActuatorKeyTable createKeyTableData() {
      return new ActuatorKeyTable(this.bdPropertiesFactory, this.popupProvider);
   }

   protected ActuatorRimSensorTable createRimTableData() {
      return new ActuatorRimSensorTable(this.bdPropertiesFactory, this.popupProvider);
   }

   protected ActuatorAbsRearSensorTable createAbsTableData() {
      return new ActuatorAbsRearSensorTable(this.bdPropertiesFactory, this.popupProvider);
   }

   protected ActuatorReedSensorTable createReedTableData() {
      return new ActuatorReedSensorTable(this.bdPropertiesFactory, this.popupProvider);
   }

   protected ActuatorLppSensorTable createLppTableData() {
      return new ActuatorLppSensorTable(this.bdPropertiesFactory, this.language, this.popupProvider);
   }

   protected ActuatorTestAlsViewModel createAlsViewModel(TYPE_VARIANT componentTypeVariant, ActuatorAlsTable tableData, ActuatorTestModel actuatorTestModel) {
      ActuatorTestAlsViewModel viewModel = new ActuatorTestAlsViewModel(componentTypeVariant, tableData, this.mixin, actuatorTestModel);
      this.injector.injectMembers(viewModel);
      return viewModel;
   }

   protected ActuatorTestWssSensorViewModel createWssViewModel(
      TYPE_VARIANT componentTypeVariant, ActuatorWssSensorTable tableData, ActuatorTestModel actuatorTestModel
   ) {
      ActuatorTestWssSensorViewModel viewModel = new ActuatorTestWssSensorViewModel(componentTypeVariant, tableData, actuatorTestModel);
      this.injector.injectMembers(viewModel);
      return viewModel;
   }

   protected ActuatorTestLedViewModel createLedViewModel(ActuatorLedTable tableData, ActuatorTestModel actuatorTestModel) {
      ActuatorTestLedViewModel viewModel = new ActuatorTestLedViewModel(tableData, actuatorTestModel);
      this.injector.injectMembers(viewModel);
      return viewModel;
   }

   protected ActuatorTestLcdViewModel createLcdViewModel(ActuatorLcdTable tableData, ActuatorTestModel actuatorTestModel) {
      ActuatorTestLcdViewModel viewModel = new ActuatorTestLcdViewModel(tableData, actuatorTestModel);
      this.injector.injectMembers(viewModel);
      return viewModel;
   }

   protected ActuatorTestKeyViewModel createKeyViewModel(ActuatorKeyTable tableData, ActuatorTestModel actuatorTestModel) {
      ActuatorTestKeyViewModel viewModel = new ActuatorTestKeyViewModel(tableData, actuatorTestModel);
      this.injector.injectMembers(viewModel);
      return viewModel;
   }

   protected ActuatorTestRimSensorViewModel createRimViewModel(
      TYPE_VARIANT componentTypeVariant, ActuatorRimSensorTable tableData, ActuatorTestModel actuatorTestModel
   ) {
      ActuatorTestRimSensorViewModel viewModel = new ActuatorTestRimSensorViewModel(componentTypeVariant, tableData, actuatorTestModel);
      this.injector.injectMembers(viewModel);
      return viewModel;
   }

   protected ActuatorTestReedSensorViewModel createReedViewModel(
      TYPE_VARIANT componentTypeVariant, ActuatorReedSensorTable tableData, ActuatorTestModel actuatorTestModel
   ) {
      ActuatorTestReedSensorViewModel viewModel = new ActuatorTestReedSensorViewModel(componentTypeVariant, tableData, actuatorTestModel);
      this.injector.injectMembers(viewModel);
      return viewModel;
   }

   protected ActuatorTestAbsRearSensorViewModel createAbsViewModel(
      TYPE_VARIANT componentTypeVariant, ActuatorAbsRearSensorTable tableData, ActuatorTestModel actuatorTestModel
   ) {
      ActuatorTestAbsRearSensorViewModel viewModel = new ActuatorTestAbsRearSensorViewModel(componentTypeVariant, tableData, actuatorTestModel);
      this.injector.injectMembers(viewModel);
      return viewModel;
   }

   protected ActuatorTestLppSensorViewModel createLppViewModel(
      TYPE_VARIANT componentTypeVariant, ActuatorLppSensorTable tableData, ActuatorTestModel actuatorTestModel
   ) {
      ActuatorTestLppSensorViewModel viewModel = new ActuatorTestLppSensorViewModel(componentTypeVariant, tableData, actuatorTestModel);
      this.injector.injectMembers(viewModel);
      return viewModel;
   }
}
