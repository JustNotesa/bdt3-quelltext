package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.confirmation;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;

public class AbsConfirmationView extends BdView<AbsConfirmationViewModel> {
   public static final String ABS_CONFIRMED_VIEW = "absConfirmedView";
   public static final String TXT_HEADER = "txtHeader";
   public static final String TXT_SUB_HEADER = "txtSubHeader";
   public static final String TXT_VALUES_HEADER = "txtValuesHeader";
   public static final String CHB_PARAMETERS_CONFIRMED = "chbParametersConfirmed";
   public static final String BTN_CANCEL = "btnCancel";
   public static final String BTN_CONTINUE = "btnContinue";
   public static final String TXT_FRONT_WHEEL_CIRCUMFERENCE = "txtFrontWheelCircumference";
   public static final String TXT_FRONT_WHEEL_CIRCUMFERENCE_VALUE = "txtFrontWheelCircumferenceValue";
   public static final String TXT_REAR_WHEEL_CIRCUMFERENCE = "txtRearWheelCircumference";
   public static final String TXT_REAR_WHEEL_CIRCUMFERENCE_VALUE = "txtRearWheelCircumferenceValue";
   public static final String TXT_BIKE_CATEGORY = "txtBikeCategory";
   public static final String TXT_BIKE_CATEGORY_VALUE = "txtBikeCategoryValue";
   public static final String TXT_BRAKE_DISK_SIZE_FRONT = "txtBrakeDiscSizeFront";
   public static final String TXT_BRAKE_DISK_SIZE_FRONT_VALUE = "txtBrakeDiscSizeFrontValue";
   public static final String TXT_BRAKE_FOUNDATION_FRONT = "txtBrakeFoundationFront";
   public static final String TXT_BRAKE_FOUNDATION_FRONT_VALUE = "txtBrakeFoundationFrontValue";
   public static final String TXT_CALIBRATION_TYPE = "txtCalibrationType";
   public static final String TXT_CALIBRATION_TYPE_VALUE = "txtCalibrationTypeValue";
   public static final String BRAKE_HOSE_LENGTH_FROM_CALIPER = "brakeHoseLengthFromCaliper";
   public static final String TXT_BRAKE_HOSE_LENGTH_FROM_CALIPER = "txtBrakeHoseLengthFromCaliper";
   public static final String TXT_BRAKE_HOSE_LENGTH_FROM_CALIPER_VALUE = "txtBrakeHoseLengthFromCaliperValue";
   public static final String BRAKE_HOSE_LENGTH_FROM_MASTER_CYLINDER = "brakeHoseLengthFromMasterCylinder";
   public static final String TXT_BRAKE_HOSE_LENGTH_FROM_MASTER_CYLINDER = "txtBrakeHoseLengthFromMasterCylinder";
   public static final String TXT_BRAKE_HOSE_LENGTH_FROM_MASTER_CYLINDER_VALUE = "txtBrakeHoseLengthFromMasterCylinderValue";
   @FXML
   private BdText txtHeader;
   @FXML
   private BdText txtSubHeader;
   @FXML
   private BdText txtValuesHeader;
   @FXML
   private BdCheckbox chbParametersConfirmed;
   @FXML
   private BdButton btnCancel;
   @FXML
   private BdButton btnContinue;
   @FXML
   private BdText txtFrontWheelCircumference;
   @FXML
   private BdText txtRearWheelCircumference;
   @FXML
   private BdText txtBikeCategory;
   @FXML
   private BdText txtBrakeDiscSizeFront;
   @FXML
   private BdText txtBrakeFoundationFront;
   @FXML
   private BdText txtCalibrationType;
   @FXML
   private BdText txtFrontWheelCircumferenceValue;
   @FXML
   private BdText txtRearWheelCircumferenceValue;
   @FXML
   private BdText txtBikeCategoryValue;
   @FXML
   private BdText txtBrakeDiscSizeFrontValue;
   @FXML
   private BdText txtBrakeFoundationFrontValue;
   @FXML
   private BdText txtCalibrationTypeValue;
   @FXML
   private HBox brakeHoseLengthFromCaliper;
   @FXML
   private BdText txtBrakeHoseLengthFromCaliper;
   @FXML
   private BdText txtBrakeHoseLengthFromCaliperValue;
   @FXML
   private HBox brakeHoseLengthFromMasterCylinder;
   @FXML
   private BdText txtBrakeHoseLengthFromMasterCylinder;
   @FXML
   private BdText txtBrakeHoseLengthFromMasterCylinderValue;
   @FXML
   private BdCallout coBrakeHosesWarning;

   @Override
   protected void doInitialize() {
      this.txtHeader.textProperty().bind(this.viewModel.getTexts().headerText());
      this.txtSubHeader.textProperty().bind(this.viewModel.getTexts().headerSubText());
      this.txtValuesHeader.textProperty().bind(this.viewModel.getTexts().values());
      this.chbParametersConfirmed.labelTextProperty().bind(this.viewModel.getTexts().checkboxText());
      this.btnCancel.labelTextProperty().bind(this.viewModel.getTexts().cancelText());
      this.btnContinue.labelTextProperty().bind(this.viewModel.getTexts().continueText());
      this.btnContinue.disableProperty().bind(this.chbParametersConfirmed.selectedProperty().not());
      this.txtFrontWheelCircumference.textProperty().bind(this.viewModel.getTexts().frontWheelCircumference());
      this.txtRearWheelCircumference.textProperty().bind(this.viewModel.getTexts().rearWheelCircumference());
      this.txtBikeCategory.textProperty().bind(this.viewModel.getTexts().bikeCategory());
      this.txtBrakeDiscSizeFront.textProperty().bind(this.viewModel.getTexts().brakeDiscSizeFront());
      this.txtBrakeFoundationFront.textProperty().bind(this.viewModel.getTexts().brakeFoundationFront());
      this.txtCalibrationType.textProperty().bind(this.viewModel.getTexts().calibrationType());
      this.txtBrakeHoseLengthFromCaliper.textProperty().bind(this.viewModel.getTexts().brakeHoseLengthFromCaliper());
      this.txtBrakeHoseLengthFromMasterCylinder.textProperty().bind(this.viewModel.getTexts().brakeHoseLengthFromMasterCylinder());
      this.txtFrontWheelCircumferenceValue.textProperty().bind(this.viewModel.frontWheelCircumferenceProperty());
      this.txtRearWheelCircumferenceValue.textProperty().bind(this.viewModel.rearWheelCircumferenceProperty());
      this.txtBikeCategoryValue.textProperty().bind(this.viewModel.bikeCategoryProperty());
      this.txtBrakeDiscSizeFrontValue.textProperty().bind(this.viewModel.brakeDiscSizeFrontProperty());
      this.txtBrakeFoundationFrontValue.textProperty().bind(this.viewModel.brakeFoundationFrontProperty());
      this.txtCalibrationTypeValue.textProperty().bind(this.viewModel.calibrationTypeProperty());
      this.txtBrakeHoseLengthFromCaliperValue.textProperty().bind(this.viewModel.brakeHoseLengthFromCaliperProperty());
      this.txtBrakeHoseLengthFromMasterCylinderValue.textProperty().bind(this.viewModel.brakeHoseLengthFromMasterCylinderProperty());
      this.brakeHoseLengthFromCaliper.visibleProperty().bind(this.txtBrakeHoseLengthFromCaliperValue.textProperty().isNotEmpty());
      this.brakeHoseLengthFromCaliper.managedProperty().bind(this.brakeHoseLengthFromCaliper.visibleProperty());
      this.brakeHoseLengthFromMasterCylinder.visibleProperty().bind(this.txtBrakeHoseLengthFromMasterCylinderValue.textProperty().isNotEmpty());
      this.brakeHoseLengthFromMasterCylinder.managedProperty().bind(this.brakeHoseLengthFromMasterCylinder.visibleProperty());
      this.coBrakeHosesWarning.labelTextProperty().bind(this.viewModel.getAbsTileViewTexts().brakeHoseCalloutText());
      this.coBrakeHosesWarning.visibleProperty().bind(this.brakeHoseLengthFromCaliper.visibleProperty());
      this.coBrakeHosesWarning.managedProperty().bind(this.coBrakeHosesWarning.visibleProperty());
   }

   protected BdButton getBtnCancel() {
      return this.btnCancel;
   }

   protected BdButton getBtnContinue() {
      return this.btnContinue;
   }
}
