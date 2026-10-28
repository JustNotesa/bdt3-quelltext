package com.bosch.ebike.diagnostic.bdp.ui.view.report;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.EnumProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.ReportsViewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.absrear.ActuatorTableAbsRearSensorTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.abswss.ActuatorTableWssSensorTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.als.ActuatorTableAlsTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.key.ActuatorTableKeyTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lcd.ActuatorTableLcdTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.led.ActuatorTableLedTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lpp.ActuatorTableLppSensorTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.reed.ActuatorTableReedSensorTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.rim.ActuatorTableRimSensorTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.overview.ComponentTestTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.pdfpreview.ComponentTestReportPopupTexts;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;

public class ComponentTestTextsProvider {
   private final ReportsViewTexts reportsViewTexts;
   private final ComponentTestReportTexts componentTestReportTexts;
   private final ComponentTestReportPopupTexts popupTexts;
   private final ReportGeneratorSharedSystemTexts reportGeneratorSharedSystemTexts;
   private final ReportGeneratorSharedSystemWithHeadingTexts reportGeneratorSharedSystemWithHeadingTextsTexts;
   private final TxtProperties sharedTexts;
   private final EnumProperties<TestTileProperty.TestTypeVariant> enumProperties;
   private final ComponentTestTexts componentTestTexts;
   private final ActuatorTableLedTexts actuatorTableLedTexts;
   private final ActuatorTableLcdTexts actuatorTableLcdTexts;
   private final ActuatorTableAbsRearSensorTexts actuatorTableAbsRearSensorTexts;
   private final ActuatorTableAlsTexts actuatorTableAlsTexts;
   private final ActuatorTableKeyTexts actuatorTableKeyTexts;
   private final ActuatorTableLppSensorTexts actuatorTableLppSensorTexts;
   private final ActuatorTableReedSensorTexts actuatorTableReedSensorTexts;
   private final ActuatorTableRimSensorTexts actuatorTableRimSensorTexts;
   private final ActuatorTableWssSensorTexts actuatorTableWssSensorTexts;

   @Inject
   public ComponentTestTextsProvider(BdPropertiesFactory propertiesFactory) {
      this.componentTestTexts = propertiesFactory.createTextProperties(ComponentTestTexts.class);
      this.reportsViewTexts = propertiesFactory.createTextProperties(ReportsViewTexts.class);
      this.componentTestReportTexts = propertiesFactory.createTextProperties(ComponentTestReportTexts.class);
      this.reportGeneratorSharedSystemTexts = propertiesFactory.createTextProperties(ReportGeneratorSharedSystemTexts.class);
      this.reportGeneratorSharedSystemWithHeadingTextsTexts = propertiesFactory.createTextProperties(ReportGeneratorSharedSystemWithHeadingTexts.class);
      this.popupTexts = propertiesFactory.createTextProperties(ComponentTestReportPopupTexts.class);
      this.sharedTexts = propertiesFactory.createTextProperties(TxtProperties.class);
      this.enumProperties = propertiesFactory.create(TestTileProperty.TestTypeVariantProperties.class);
      this.actuatorTableLedTexts = propertiesFactory.createTextProperties(ActuatorTableLedTexts.class);
      this.actuatorTableLcdTexts = propertiesFactory.createTextProperties(ActuatorTableLcdTexts.class);
      this.actuatorTableAbsRearSensorTexts = propertiesFactory.createTextProperties(ActuatorTableAbsRearSensorTexts.class);
      this.actuatorTableAlsTexts = propertiesFactory.createTextProperties(ActuatorTableAlsTexts.class);
      this.actuatorTableKeyTexts = propertiesFactory.createTextProperties(ActuatorTableKeyTexts.class);
      this.actuatorTableLppSensorTexts = propertiesFactory.createTextProperties(ActuatorTableLppSensorTexts.class);
      this.actuatorTableReedSensorTexts = propertiesFactory.createTextProperties(ActuatorTableReedSensorTexts.class);
      this.actuatorTableRimSensorTexts = propertiesFactory.createTextProperties(ActuatorTableRimSensorTexts.class);
      this.actuatorTableWssSensorTexts = propertiesFactory.createTextProperties(ActuatorTableWssSensorTexts.class);
   }

   public TxtProperties getSharedTexts() {
      return this.sharedTexts;
   }

   public ComponentTestReportPopupTexts getPopupTexts() {
      return this.popupTexts;
   }

   public String headerTextCreated() {
      return this.reportsViewTexts.headerTextCreated().get();
   }

   public String headerTextToolVersion() {
      return this.reportsViewTexts.headerTextToolVersion().get();
   }

   public String customerDataLabel() {
      return this.reportsViewTexts.customerDataLabel().get();
   }

   public String customerNumberLabel() {
      return this.reportsViewTexts.customerNumberLabel().get();
   }

   public String dealerDataLabel() {
      return this.reportsViewTexts.dealerDataLabel().get();
   }

   public String manufacturerDataLabel() {
      return this.reportsViewTexts.manufacturerDataLabel().get();
   }

   public String dealerWebsiteLabel() {
      return this.reportsViewTexts.dealerWebsiteLabel().get();
   }

   public String eMailAdressLabel() {
      return this.reportsViewTexts.eMailAdressLabel().get();
   }

   public String phoneNumberLabel() {
      return this.reportsViewTexts.phoneNumberLabel().get();
   }

   public String eBikeStatisticTitle() {
      return this.reportsViewTexts.eBikeStatisticTitle().get();
   }

   public String applicationInformationTitle() {
      return this.reportsViewTexts.applicationInformationTitle().get();
   }

   public String applicationInformationTitleManufacturer() {
      return this.reportsViewTexts.applicationInformationTitleManufacturer().get();
   }

   public String oemBikeID() {
      return this.reportGeneratorSharedSystemTexts.oemBikeID().get();
   }

   public String oemBrandIdentifier() {
      return this.reportGeneratorSharedSystemTexts.oemBrandIdentifier().get();
   }

   public String systemID() {
      return this.reportGeneratorSharedSystemTexts.systemID().get();
   }

   public String ebikeInfoHeader() {
      return this.reportGeneratorSharedSystemWithHeadingTextsTexts.eBikeInformation().get();
   }

   public String customerReportTitle() {
      return this.reportsViewTexts.customerReportTitle().get();
   }

   public String dealerReportTitle() {
      return this.reportsViewTexts.dealerReportTitle().get();
   }

   public String testExplanationLabel() {
      return this.componentTestReportTexts.testExplanationLabel().get();
   }

   public String noteLabel() {
      return this.componentTestReportTexts.noteLabel().get();
   }

   public String notAvailable() {
      return this.sharedTexts.notAvailable().get();
   }

   public String dealerReportTitleManufacturer() {
      return this.reportsViewTexts.dealerReportTitleManufacturer().get();
   }

   public String componentTestTitle() {
      return this.componentTestReportTexts.componentTestTitle().get();
   }

   public String componentTestFileNameTitle() {
      return this.componentTestReportTexts.componentTestFileNameTitle().get();
   }

   public String testTableSecondColumn() {
      return this.componentTestReportTexts.testTableSecondColumn().get();
   }

   public String testDescriptionControlUnitKeys() {
      return this.componentTestReportTexts.testDescriptionControlUnitKeys().get();
   }

   public String testDescriptionControlUnitLEDs() {
      return this.componentTestReportTexts.testDescriptionControlUnitLEDs().get();
   }

   public String testDescriptionControlUnitLCD() {
      return this.componentTestReportTexts.testDescriptionControlUnitLCD().get();
   }

   public String testDescriptionControlUnitAmbientLightSensor() {
      return this.componentTestReportTexts.testDescriptionControlUnitAmbientLightSensor().get();
   }

   public String testDescriptionDriveUnitReedSensor() {
      return this.componentTestReportTexts.testDescriptionDriveUnitReedSensor().get();
   }

   public String testDescriptionAbsRearSensor() {
      return this.componentTestReportTexts.testDescriptionAbsRearSensor().get();
   }

   public String testDescriptionDriveUnitRimSensor() {
      return this.componentTestReportTexts.testDescriptionDriveUnitRimSensor().get();
   }

   public String testDescriptionDriveUnitLightPowerPort() {
      return this.componentTestReportTexts.testDescriptionDriveUnitLightPowerPort().get();
   }

   public String testDescriptionAbsWss() {
      return this.componentTestReportTexts.testDescriptionAbsWss().get();
   }

   public String firstColumnControlUnitKeys() {
      return this.componentTestReportTexts.firstColumnControlUnitKeys().get();
   }

   public String firstColumnControlUnitLEDs() {
      return this.componentTestReportTexts.firstColumnControlUnitLEDs().get();
   }

   public String firstColumnControlUnitLCD() {
      return this.componentTestReportTexts.firstColumnControlUnitLCD().get();
   }

   public String firstColumnControlUnitAmbientLightSensor() {
      return this.componentTestReportTexts.firstColumnControlUnitAmbientLightSensor().get();
   }

   public String firstColumnAbsWssSensor() {
      return this.componentTestReportTexts.firstColumnAbsWssSensor().get();
   }

   public String translate(TestTileProperty.TestTypeVariant testTypeVariant) {
      return this.enumProperties.translate(testTypeVariant).get();
   }

   public String txtHeaderBatteryPack1() {
      return this.componentTestTexts.txtHeaderBatteryPack1().get();
   }

   public String txtHeaderDriveUnit() {
      return this.componentTestTexts.txtHeaderDriveUnit().get();
   }

   public String txtHeaderRemote() {
      return this.componentTestTexts.txtHeaderRemote().get();
   }

   public String txtHeaderAbs() {
      return this.componentTestTexts.txtHeaderAbs().get();
   }

   public String keyLeft() {
      return this.actuatorTableKeyTexts.keyLeft().get();
   }

   public String keyRight() {
      return this.actuatorTableKeyTexts.keyRight().get();
   }

   public String keyPlus() {
      return this.actuatorTableKeyTexts.keyPlus().get();
   }

   public String keyPlusMinus() {
      return this.actuatorTableKeyTexts.keyPlusMinus().get();
   }

   public String keyMinus() {
      return this.actuatorTableKeyTexts.keyMinus().get();
   }

   public String keyCenter() {
      return this.actuatorTableKeyTexts.keyCenter().get();
   }

   public String keyStart() {
      return this.actuatorTableKeyTexts.keyStart().get();
   }

   public String keyStateOk() {
      return this.actuatorTableKeyTexts.stateOk().get();
   }

   public String keyStateError() {
      return this.actuatorTableKeyTexts.stateError().get();
   }

   public String alsStateOk() {
      return this.actuatorTableAlsTexts.stateOk().get();
   }

   public String alsStateError() {
      return this.actuatorTableAlsTexts.stateError().get();
   }

   public String alsSensorDarken() {
      return this.actuatorTableAlsTexts.sensorDarken().get();
   }

   public String alsSensorIlluminate() {
      return this.actuatorTableAlsTexts.sensorIlluminate().get();
   }

   public String ledTestBlue() {
      return this.actuatorTableLedTexts.testBlue().get();
   }

   public String ledTestBlueOptionOne() {
      return this.actuatorTableLedTexts.testBlueOptionOne().get();
   }

   public String ledTestBlueOptionTwo() {
      return this.actuatorTableLedTexts.testBlueOptionTwo().get();
   }

   public String ledTestGreen() {
      return this.actuatorTableLedTexts.testGreen().get();
   }

   public String ledTestGreenOptionOne() {
      return this.actuatorTableLedTexts.testGreenOptionOne().get();
   }

   public String ledTestGreenOptionTwo() {
      return this.actuatorTableLedTexts.testGreenOptionTwo().get();
   }

   public String ledTestRed() {
      return this.actuatorTableLedTexts.testRed().get();
   }

   public String ledTestRedOptionOne() {
      return this.actuatorTableLedTexts.testRedOptionOne().get();
   }

   public String ledTestRedOptionTwo() {
      return this.actuatorTableLedTexts.testRedOptionTwo().get();
   }

   public String ledTestOrange() {
      return this.actuatorTableLedTexts.testOrange().get();
   }

   public String ledTestOrangeOptionOne() {
      return this.actuatorTableLedTexts.testOrangeOptionOne().get();
   }

   public String ledTestOrangeOptionTwo() {
      return this.actuatorTableLedTexts.testOrangeOptionTwo().get();
   }

   public String lcdTestBlue() {
      return this.actuatorTableLcdTexts.testBlue().get();
   }

   public String lcdTestBlueOptionOne() {
      return this.actuatorTableLcdTexts.testBlueOptionOne().get();
   }

   public String lcdTestOptionTwo() {
      return this.actuatorTableLcdTexts.testOptionTwo().get();
   }

   public String lcdTestGreen() {
      return this.actuatorTableLcdTexts.testGreen().get();
   }

   public String lcdTestGreenOptionOne() {
      return this.actuatorTableLcdTexts.testGreenOptionOne().get();
   }

   public String lcdTestRed() {
      return this.actuatorTableLcdTexts.testRed().get();
   }

   public String lcdTestRedOptionOne() {
      return this.actuatorTableLcdTexts.testRedOptionOne().get();
   }

   public String lcdTestWhite() {
      return this.actuatorTableLcdTexts.testWhite().get();
   }

   public String lcdTestWhiteOptionOne() {
      return this.actuatorTableLcdTexts.testWhiteOptionOne().get();
   }

   public String rimSensorStateOk() {
      return this.actuatorTableRimSensorTexts.stateOk().get();
   }

   public String rimSensorStateError() {
      return this.actuatorTableRimSensorTexts.stateError().get();
   }

   public String reedSensorStateOk() {
      return this.actuatorTableReedSensorTexts.stateOk().get();
   }

   public String reedSensorStateError() {
      return this.actuatorTableReedSensorTexts.stateError().get();
   }

   public String lppStateOk() {
      return this.actuatorTableLppSensorTexts.resultOk().get();
   }

   public String lppStateError() {
      return this.actuatorTableLppSensorTexts.resultError().get();
   }

   public String wssFrontWheel() {
      return this.actuatorTableWssSensorTexts.frontWheel().get();
   }

   public String wssRearWheel() {
      return this.actuatorTableWssSensorTexts.rearWheel().get();
   }

   public String wssStateOk() {
      return this.actuatorTableWssSensorTexts.stateOk().get();
   }

   public String wssStateError() {
      return this.actuatorTableWssSensorTexts.stateError().get();
   }

   public String absRearStateOk() {
      return this.actuatorTableAbsRearSensorTexts.stateOk().get();
   }

   public String absRearStateError() {
      return this.actuatorTableAbsRearSensorTexts.stateError().get();
   }

   public StringBinding headerTextCreatedBinding() {
      return this.reportsViewTexts.headerTextCreated();
   }

   public StringBinding headerTextToolVersionBinding() {
      return this.reportsViewTexts.headerTextToolVersion();
   }

   public StringBinding customerDataLabelBinding() {
      return this.reportsViewTexts.customerDataLabel();
   }

   public StringBinding customerNumberLabelBinding() {
      return this.reportsViewTexts.customerNumberLabel();
   }

   public StringBinding dealerDataLabelBinding() {
      return this.reportsViewTexts.dealerDataLabel();
   }

   public StringBinding manufacturerDataLabelBinding() {
      return this.reportsViewTexts.manufacturerDataLabel();
   }

   public StringBinding dealerWebsiteLabelBinding() {
      return this.reportsViewTexts.dealerWebsiteLabel();
   }

   public StringBinding eMailAdressLabelBinding() {
      return this.reportsViewTexts.eMailAdressLabel();
   }

   public StringBinding phoneNumberLabelBinding() {
      return this.reportsViewTexts.phoneNumberLabel();
   }

   public StringBinding eBikeStatisticTitleBinding() {
      return this.reportsViewTexts.eBikeStatisticTitle();
   }

   public StringBinding applicationInformationTitleBinding() {
      return this.reportsViewTexts.applicationInformationTitle();
   }

   public StringBinding applicationInformationTitleManufacturerBinding() {
      return this.reportsViewTexts.applicationInformationTitleManufacturer();
   }

   public StringBinding oemBikeIDBinding() {
      return this.reportGeneratorSharedSystemTexts.oemBikeID();
   }

   public StringBinding oemBrandIdentifierBinding() {
      return this.reportGeneratorSharedSystemTexts.oemBrandIdentifier();
   }

   public StringBinding systemIDBinding() {
      return this.reportGeneratorSharedSystemTexts.systemID();
   }

   public StringBinding ebikeInfoHeaderBinding() {
      return this.reportGeneratorSharedSystemWithHeadingTextsTexts.eBikeInformation();
   }

   public StringBinding customerReportTitleBinding() {
      return this.reportsViewTexts.customerReportTitle();
   }

   public StringBinding dealerReportTitleBinding() {
      return this.reportsViewTexts.dealerReportTitle();
   }

   public StringBinding testExplanationLabelBinding() {
      return this.componentTestReportTexts.testExplanationLabel();
   }

   public StringBinding noteLabelBinding() {
      return this.componentTestReportTexts.noteLabel();
   }

   public StringBinding dealerReportTitleManufacturerBinding() {
      return this.reportsViewTexts.dealerReportTitleManufacturer();
   }

   public StringBinding componentTestTitleBinding() {
      return this.componentTestReportTexts.componentTestTitle();
   }

   public StringBinding componentTestFileNameTitleBinding() {
      return this.componentTestReportTexts.componentTestFileNameTitle();
   }

   public StringBinding testTableSecondColumnBinding() {
      return this.componentTestReportTexts.testTableSecondColumn();
   }

   public StringBinding testDescriptionControlUnitKeysBinding() {
      return this.componentTestReportTexts.testDescriptionControlUnitKeys();
   }

   public StringBinding testDescriptionControlUnitLEDsBinding() {
      return this.componentTestReportTexts.testDescriptionControlUnitLEDs();
   }

   public StringBinding testDescriptionControlUnitLCDsBinding() {
      return this.componentTestReportTexts.testDescriptionControlUnitLCD();
   }

   public StringBinding testDescriptionControlUnitLCDBinding() {
      return this.componentTestReportTexts.testDescriptionControlUnitLCD();
   }

   public StringBinding testDescriptionControlUnitAmbientLightSensorBinding() {
      return this.componentTestReportTexts.testDescriptionControlUnitAmbientLightSensor();
   }

   public StringBinding testDescriptionDriveUnitReedSensorBinding() {
      return this.componentTestReportTexts.testDescriptionDriveUnitReedSensor();
   }

   public StringBinding testDescriptionAbsRearSensorBinding() {
      return this.componentTestReportTexts.testDescriptionAbsRearSensor();
   }

   public StringBinding testDescriptionDriveUnitRimSensorBinding() {
      return this.componentTestReportTexts.testDescriptionDriveUnitRimSensor();
   }

   public StringBinding testDescriptionDriveUnitLightPowerPortBinding() {
      return this.componentTestReportTexts.testDescriptionDriveUnitLightPowerPort();
   }

   public StringBinding testDescriptionAbsWssBinding() {
      return this.componentTestReportTexts.testDescriptionAbsWss();
   }

   public StringBinding firstColumnControlUnitKeysBinding() {
      return this.componentTestReportTexts.firstColumnControlUnitKeys();
   }

   public StringBinding firstColumnControlUnitLEDsBinding() {
      return this.componentTestReportTexts.firstColumnControlUnitLEDs();
   }

   public StringBinding firstColumnControlUnitLCDBinding() {
      return this.componentTestReportTexts.firstColumnControlUnitLCD();
   }

   public StringBinding firstColumnControlUnitAmbientLightSensorBinding() {
      return this.componentTestReportTexts.firstColumnControlUnitAmbientLightSensor();
   }

   public StringBinding firstColumnAbsWssSensorBinding() {
      return this.componentTestReportTexts.firstColumnAbsWssSensor();
   }

   public StringBinding translateBinding(TestTileProperty.TestTypeVariant testTypeVariant) {
      return this.enumProperties.translate(testTypeVariant);
   }

   public StringBinding txtHeaderBatteryPack1Binding() {
      return this.componentTestTexts.txtHeaderBatteryPack1();
   }

   public StringBinding txtHeaderDriveUnitBinding() {
      return this.componentTestTexts.txtHeaderDriveUnit();
   }

   public StringBinding txtHeaderRemoteBinding() {
      return this.componentTestTexts.txtHeaderRemote();
   }

   public StringBinding txtHeaderAbsBinding() {
      return this.componentTestTexts.txtHeaderAbs();
   }

   public StringBinding keyLeftBinding() {
      return this.actuatorTableKeyTexts.keyLeft();
   }

   public StringBinding keyRightBinding() {
      return this.actuatorTableKeyTexts.keyRight();
   }

   public StringBinding keyPlusBinding() {
      return this.actuatorTableKeyTexts.keyPlus();
   }

   public StringBinding keyPlusMinusBinding() {
      return this.actuatorTableKeyTexts.keyPlusMinus();
   }

   public StringBinding keyMinusBinding() {
      return this.actuatorTableKeyTexts.keyMinus();
   }

   public StringBinding keyCenterBinding() {
      return this.actuatorTableKeyTexts.keyCenter();
   }

   public StringBinding keyStartBinding() {
      return this.actuatorTableKeyTexts.keyStart();
   }

   public StringBinding keyStateOkBinding() {
      return this.actuatorTableKeyTexts.stateOk();
   }

   public StringBinding keyStateErrorBinding() {
      return this.actuatorTableKeyTexts.stateError();
   }

   public StringBinding alsStateOkBinding() {
      return this.actuatorTableAlsTexts.stateOk();
   }

   public StringBinding alsStateErrorBinding() {
      return this.actuatorTableAlsTexts.stateError();
   }

   public StringBinding alsSensorDarkenBinding() {
      return this.actuatorTableAlsTexts.sensorDarken();
   }

   public StringBinding alsSensorIlluminateBinding() {
      return this.actuatorTableAlsTexts.sensorIlluminate();
   }

   public StringBinding ledTestBlueBinding() {
      return this.actuatorTableLedTexts.testBlue();
   }

   public StringBinding lcdTestBlueBinding() {
      return this.actuatorTableLcdTexts.testBlue();
   }

   public StringBinding ledTestBlueOptionOneBinding() {
      return this.actuatorTableLedTexts.testBlueOptionOne();
   }

   public StringBinding lcdTestBlueOptionOneBinding() {
      return this.actuatorTableLcdTexts.testBlueOptionOne();
   }

   public StringBinding ledTestBlueOptionTwoBinding() {
      return this.actuatorTableLedTexts.testBlueOptionTwo();
   }

   public StringBinding lcdTestOptionTwoBinding() {
      return this.actuatorTableLcdTexts.testOptionTwo();
   }

   public StringBinding ledTestGreenBinding() {
      return this.actuatorTableLedTexts.testGreen();
   }

   public StringBinding lcdTestGreenBinding() {
      return this.actuatorTableLcdTexts.testGreen();
   }

   public StringBinding ledTestGreenOptionOneBinding() {
      return this.actuatorTableLedTexts.testGreenOptionOne();
   }

   public StringBinding lcdTestGreenOptionOneBinding() {
      return this.actuatorTableLcdTexts.testGreenOptionOne();
   }

   public StringBinding ledTestGreenOptionTwoBinding() {
      return this.actuatorTableLedTexts.testGreenOptionTwo();
   }

   public StringBinding ledTestRedBinding() {
      return this.actuatorTableLedTexts.testRed();
   }

   public StringBinding lcdTestRedBinding() {
      return this.actuatorTableLcdTexts.testRed();
   }

   public StringBinding ledTestRedOptionOneBinding() {
      return this.actuatorTableLedTexts.testRedOptionOne();
   }

   public StringBinding lcdTestRedOptionOneBinding() {
      return this.actuatorTableLcdTexts.testRedOptionOne();
   }

   public StringBinding ledTestRedOptionTwoBinding() {
      return this.actuatorTableLedTexts.testRedOptionTwo();
   }

   public StringBinding ledTestOrangeBinding() {
      return this.actuatorTableLedTexts.testOrange();
   }

   public StringBinding lcdTestWhiteBinding() {
      return this.actuatorTableLcdTexts.testWhite();
   }

   public StringBinding ledTestOrangeOptionOneBinding() {
      return this.actuatorTableLedTexts.testOrangeOptionOne();
   }

   public StringBinding lcdTestWhiteOptionOneBinding() {
      return this.actuatorTableLcdTexts.testWhiteOptionOne();
   }

   public StringBinding ledTestOrangeOptionTwoBinding() {
      return this.actuatorTableLedTexts.testOrangeOptionTwo();
   }

   public StringBinding rimSensorStateOkBinding() {
      return this.actuatorTableRimSensorTexts.stateOk();
   }

   public StringBinding rimSensorStateErrorBinding() {
      return this.actuatorTableRimSensorTexts.stateError();
   }

   public StringBinding reedSensorStateOkBinding() {
      return this.actuatorTableReedSensorTexts.stateOk();
   }

   public StringBinding reedSensorStateErrorBinding() {
      return this.actuatorTableReedSensorTexts.stateError();
   }

   public StringBinding lppStateOkBinding() {
      return this.actuatorTableLppSensorTexts.resultOk();
   }

   public StringBinding lppStateErrorBinding() {
      return this.actuatorTableLppSensorTexts.resultError();
   }

   public StringBinding wssFrontWheelBinding() {
      return this.actuatorTableWssSensorTexts.frontWheel();
   }

   public StringBinding wssRearWheelBinding() {
      return this.actuatorTableWssSensorTexts.rearWheel();
   }

   public StringBinding wssStateOkBinding() {
      return this.actuatorTableWssSensorTexts.stateOk();
   }

   public StringBinding wssStateErrorBinding() {
      return this.actuatorTableWssSensorTexts.stateError();
   }

   public StringBinding absRearStateOkBinding() {
      return this.actuatorTableAbsRearSensorTexts.stateOk();
   }

   public StringBinding absRearStateErrorBinding() {
      return this.actuatorTableAbsRearSensorTexts.stateError();
   }

   public StringBinding executedOnLabel() {
      return this.reportsViewTexts.executedOnLabel();
   }
}
