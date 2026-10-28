package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.light;

import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdswitch.BdSwitch;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDown;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinner;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerProperty;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;

public class LightTileView extends BdView<LightTileViewModel> {
   public static final String LIGHT_TILE_VIEW = "lightTileView";
   public static final String TXT_TITLE = "txtTitle";
   public static final String SW_LIGHT_BUILD_IN = "swLightBuildIn";
   public static final String DRP_LIGHT_STATE = "drpLightState";
   public static final String SPN_LIGHT_POWER = "spnLightPower";
   public static final String SW_IBD_ENABLED_SETTING = "swIbdEnabledSetting";
   public static final String TXT_LIGHT_POWER_INVALID_TOOLTIP = "txtLightPowerInvalidTooltip";
   @FXML
   private BdText txtTitle;
   @FXML
   private BdSwitch swLightBuildIn;
   @FXML
   private BdDropDown<BikeLightConfigurationEnum> drpLightState;
   @FXML
   private BdSpinner<Double> spnLightPower;
   @FXML
   private BdSwitch swIbdEnabledSetting;
   @FXML
   private HBox panDisabledInfo;
   @FXML
   private BdLabel txtDisabledInfo;
   private final BdLabel txtLightPowerInvalidTooltip = new BdLabel("");

   @Override
   protected void doInitialize() {
      this.bindControls();
      this.bindTexts();
      this.bindTooltips();
   }

   private void bindTooltips() {
      BdSpinnerProperty<Double> spinnerProperty = this.viewModel.lightPowerProperty();
      ListenerHandle.<Boolean>createReadableFor(
            spinnerProperty.validValueProperty(),
            isValid -> spinnerProperty.setErrorContent(Boolean.TRUE.equals(isValid) ? null : this.txtLightPowerInvalidTooltip)
         )
         .readAndSubscribe();
   }

   private void bindControls() {
      this.viewModel.lightBuiltInSwitchProperty().assign(this.swLightBuildIn);
      this.viewModel.lightStateDropDownProperty().assign(this.drpLightState);
      this.viewModel.lightPowerProperty().assign(this.spnLightPower);
      this.viewModel.ibdEnabledSettingSwitchProperty().assign(this.swIbdEnabledSetting);
      this.viewModel.informationLabelProperty().assign(this.txtDisabledInfo);
      this.panDisabledInfo.visibleProperty().bind(this.txtDisabledInfo.visibleProperty());
      this.panDisabledInfo.managedProperty().bind(this.panDisabledInfo.visibleProperty());
   }

   private void bindTexts() {
      this.txtTitle.textProperty().bind(this.viewModel.getTextProperties().heading());
      this.viewModel.lightBuiltInSwitchProperty().labelTextProperty().bind(this.viewModel.getTextProperties().lightBuildInSwitchDescription());
      this.viewModel.ibdEnabledSettingSwitchProperty().labelTextProperty().bind(this.viewModel.getTextProperties().ibdEnabledSettingSwitchDescription());
      this.txtLightPowerInvalidTooltip.textProperty().bind(this.viewModel.getTextProperties().lightPowerInvalid());
   }
}
