package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunit;

import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdswitch.BdSwitch;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDown;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinner;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerProperty;
import javafx.fxml.FXML;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class DriveUnitTileView extends BdView<DriveUnitTileViewModel> {
   public static final String DRIVE_UNIT_TILE_VIEW = "regDriveUnitTile";
   public static final String TXT_TITLE = "txtTitle";
   public static final String SPN_MAXIMUM_GEAR_RATIO = "spnMaximumGearRatio";
   public static final String DRP_SPEED_SENSOR = "drpSpeedSensor";
   public static final String DRP_SECOND_SPEED_SENSOR = "drpSecondSpeedSensor";
   public static final String SW_LOW_POWER_PORT_ACTIVE = "swLowPowerPortActive";
   public static final String SW_LOW_POWER_PORT_IBD_ENABLE = "swLowPowerPortIbdEnable";
   public static final String SW_HIGH_POWER_PORT_ACTIVE = "swHighPowerPortActive";
   public static final String SW_HIGH_POWER_PORT_IBD_ENABLE = "swHighPowerPortIbdEnable";
   public static final String TXT_MAXIMUM_GEAR_RATIO_INVALID_TOOLTIP = "txtMaximumGearRatioInvalidTooltip";
   public static final String PAN_MANDATORY_HINT = "panHint";
   @FXML
   private Region regDriveUnitTile;
   @FXML
   private BdText txtTitle;
   @FXML
   private BdSpinner<Double> spnMaximumGearRatio;
   @FXML
   private BdDropDown<SpeedSourceConfigurationEnum> drpSpeedSensor;
   @FXML
   private BdDropDown<SpeedSourceConfigurationEnum> drpSecondSpeedSensor;
   @FXML
   private BdSwitch swLowPowerPortActive;
   @FXML
   private BdSwitch swLowPowerPortIbdEnable;
   @FXML
   private BdSwitch swHighPowerPortActive;
   @FXML
   private BdSwitch swHighPowerPortIbdEnable;
   @FXML
   private BdDropDown<MultiPurposePortStatus> dropMultiPurposePortSetting;
   @FXML
   private BdSwitch swMultiPurposePortIbdEnable;
   @FXML
   VBox panHint;
   @FXML
   private BdLabel txtMandatoryFields;
   private final BdLabel txtMaximumGearRatioInvalidTooltip = new BdLabel("");

   @Override
   protected void doInitialize() {
      this.bindControls();
      this.bindTexts();
      this.bindTooltips();
      this.adaptDropDownStretchBehaviour();
   }

   private void bindTooltips() {
      BdSpinnerProperty<Double> spinnerProperty = this.viewModel.maximumGearRatioProperty();
      ListenerHandle.<Boolean>createReadableFor(
            spinnerProperty.validValueProperty(),
            isValid -> spinnerProperty.setErrorContent(Boolean.TRUE.equals(isValid) ? null : this.txtMaximumGearRatioInvalidTooltip)
         )
         .readAndSubscribe();
   }

   private void bindControls() {
      this.viewModel.maximumGearRatioProperty().assign(this.spnMaximumGearRatio);
      this.viewModel.speedSensorDropDownProperty().assign(this.drpSpeedSensor);
      this.viewModel.secondSpeedSensorDropDownProperty().assign(this.drpSecondSpeedSensor);
      this.viewModel.lowPowerPortActiveSwitchProperty().assign(this.swLowPowerPortActive);
      this.viewModel.lowPowerPortIbdEnableSwitchProperty().assign(this.swLowPowerPortIbdEnable);
      this.viewModel.highPowerPortActiveSwitchProperty().assign(this.swHighPowerPortActive);
      this.viewModel.highPowerPortIbdEnableSwitchProperty().assign(this.swHighPowerPortIbdEnable);
      this.viewModel.multiPurposePortDropDownProperty().assign(this.dropMultiPurposePortSetting);
      this.viewModel.multiPurposePortIbdEnableSwitchProperty().assign(this.swMultiPurposePortIbdEnable);
      this.viewModel.mandatoryFieldLabelProperty().assign(this.txtMandatoryFields);
      this.panHint.visibleProperty().bind(this.txtMandatoryFields.visibleProperty());
      this.panHint.managedProperty().bind(this.panHint.visibleProperty());
   }

   private void bindTexts() {
      this.txtTitle.textProperty().bind(this.viewModel.getTextProperties().heading());
      this.viewModel.lowPowerPortActiveSwitchProperty().labelTextProperty().bind(this.viewModel.getTextProperties().lowPowerPortActiveSwitchDescription());
      this.viewModel
         .lowPowerPortIbdEnableSwitchProperty()
         .labelTextProperty()
         .bind(this.viewModel.getTextProperties().lowPowerPortIbdEnableSwitchDescription());
      this.viewModel.highPowerPortActiveSwitchProperty().labelTextProperty().bind(this.viewModel.getTextProperties().highPowerPortActiveSwitchDescription());
      this.viewModel
         .highPowerPortIbdEnableSwitchProperty()
         .labelTextProperty()
         .bind(this.viewModel.getTextProperties().highPowerPortIbdEnableSwitchDescription());
      this.txtMaximumGearRatioInvalidTooltip.textProperty().bind(this.viewModel.getTextProperties().maxGearRatioInvalid());
   }

   private void adaptDropDownStretchBehaviour() {
      this.txtMaximumGearRatioInvalidTooltip.prefWidthProperty().bind(this.regDriveUnitTile.widthProperty());
      this.drpSpeedSensor.prefWidthProperty().bind(this.regDriveUnitTile.widthProperty());
      this.drpSecondSpeedSensor.prefWidthProperty().bind(this.regDriveUnitTile.widthProperty());
   }
}
