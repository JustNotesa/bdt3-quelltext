package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.abs;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdswitch.BdSwitch;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDown;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinner;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class AbsTileView extends BdView<AbsTileViewModel> {
   public static final String ABS_TILE_VIEW = "absTileView";
   public static final String TXT_TITLE = "txtTitle";
   public static final String SW_ABS_BUILD_IN = "swAbsBuildIn";
   public static final String DRP_ABS_CALIBRATION = "drpAbsCalibration";
   public static final String DRP_ABS_BREAK_DISK_SIZE_FRONT = "drpAbsBreakDiscSizeFront";
   public static final String DRP_ABS_BREAK_BASE_FRONT = "drpAbsBreakBaseFront";
   public static final String SPN_WHEEL_SIZE_FRONT = "spnWheelSizeFront";
   public static final String SPN_BRAKE_HOSE_LENGTH_FROM_CALIPER = "spnBrakeHoseLengthFromCaliper";
   public static final String SPN_BRAKE_HOSE_LENGTH_FROM_MASTER_CYLINDER = "spnBrakeHoseLengthFromMasterCylinder";
   @FXML
   private BdText txtTitle;
   @FXML
   private BdSwitch swAbsBuildIn;
   @FXML
   private BdDropDown<String> drpAbsCalibration;
   @FXML
   private BdDropDown<Integer> drpAbsBreakDiscSizeFront;
   @FXML
   private BdDropDown<String> drpAbsBreakBaseFront;
   @FXML
   private BdSpinner<Double> spnWheelSizeFront;
   @FXML
   private BdSpinner<Integer> spnBrakeHoseLengthFromCaliper;
   @FXML
   private BdSpinner<Integer> spnBrakeHoseLengthFromMasterCylinder;
   @FXML
   private BdCallout coBrakeHosesWarning;
   @FXML
   private HBox panImageContainer;
   @FXML
   private ImageView imgBrakeHose;

   @Override
   protected void doInitialize() {
      this.bindControls();
      this.bindTexts();
   }

   private void bindControls() {
      this.viewModel.absBuiltInSwitchProperty().assign(this.swAbsBuildIn);
      this.viewModel.absCalibrationDropDownProperty().assign(this.drpAbsCalibration);
      this.viewModel.absBreakDiscSizeFrontDropDownProperty().assign(this.drpAbsBreakDiscSizeFront);
      this.viewModel.absBreakBaseFrontDropDownProperty().assign(this.drpAbsBreakBaseFront);
      this.viewModel.wheelSizeFrontProperty().assign(this.spnWheelSizeFront);
      this.viewModel.getBrakeHoseLengthFromCaliperProperty().assign(this.spnBrakeHoseLengthFromCaliper);
      this.viewModel.getBrakeHoseLengthFromMasterCylinderProperty().assign(this.spnBrakeHoseLengthFromMasterCylinder);
      this.coBrakeHosesWarning.visibleProperty().bind(this.spnBrakeHoseLengthFromCaliper.disableProperty().not());
      this.coBrakeHosesWarning.managedProperty().bind(this.coBrakeHosesWarning.visibleProperty());
      this.imgBrakeHose.visibleProperty().bind(this.spnBrakeHoseLengthFromCaliper.disableProperty().not());
      this.imgBrakeHose.managedProperty().bind(this.imgBrakeHose.visibleProperty());
      this.imgBrakeHose.setImage(new Image(this.viewModel.getAbsTileViewImages().absBrakeLength()));
      this.imgBrakeHose.fitWidthProperty().bind(this.panImageContainer.widthProperty());
      this.imgBrakeHose.fitHeightProperty().bind(this.panImageContainer.heightProperty());
      this.drpAbsCalibration.itemsProperty().set(null);
      this.drpAbsCalibration.itemsProperty().set(FXCollections.observableArrayList());
      this.drpAbsBreakDiscSizeFront.itemsProperty().set(null);
      this.drpAbsBreakDiscSizeFront.itemsProperty().set(FXCollections.observableArrayList());
      this.drpAbsBreakBaseFront.itemsProperty().set(null);
      this.drpAbsBreakBaseFront.itemsProperty().set(FXCollections.observableArrayList());
   }

   private void bindTexts() {
      this.txtTitle.textProperty().bind(this.viewModel.getTextProperties().heading());
      this.coBrakeHosesWarning.labelTextProperty().bind(this.viewModel.getTextProperties().brakeHoseCalloutText());
      this.viewModel.absBuiltInSwitchProperty().labelTextProperty().bind(this.viewModel.getTextProperties().absBuildInSwitchDescription());
   }
}
