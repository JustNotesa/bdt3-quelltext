package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ibd.component;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdswitch.BdSwitch;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.slider.BdSlider;
import javafx.fxml.FXML;

public class ComponentTileView extends BdView<ComponentTileViewModel> {
   public static final String COMPONENT_TILE_VIEW = "componentTileView";
   public static final String TXT_TITLE = "txtTitle";
   public static final String TXT_BRIGHTNESS_HEAD_UNIT = "txtBrightnessHeadUnit";
   public static final String SLD_BRIGHTNESS_HEAD_UNIT = "sldBrightnessHeadUnit";
   public static final String SW_BRIGHTNESS_HEAD_UNIT_AUTOMATIC = "swBrightnessHeadUnitAutomatic";
   public static final String TXT_BRIGHTNESS_CONTROL_UNIT = "txtBrightnessControlUnit";
   public static final String SLD_BRIGHTNESS_CONTROL_UNIT = "sldBrightnessControlUnit";
   public static final String SW_BRIGHTNESS_CONTROL_UNIT_AUTOMATIC = "swBrightnessControlUnitAutomatic";
   @FXML
   private BdText txtTitle;
   @FXML
   private BdText txtBrightnessHeadUnit;
   @FXML
   private BdSlider sldBrightnessHeadUnit;
   @FXML
   private BdSwitch swBrightnessHeadUnitAutomatic;
   @FXML
   private BdText txtBrightnessControlUnit;
   @FXML
   private BdSlider sldBrightnessControlUnit;
   @FXML
   private BdSwitch swBrightnessControlUnitAutomatic;

   @Override
   protected void doInitialize() {
      this.bindControls();
      this.bindTexts();
      this.configureSliders();
   }

   private void bindTexts() {
      this.txtTitle.textProperty().bind(this.viewModel.getTextProperties().heading());
      this.txtBrightnessHeadUnit.textProperty().bind(this.viewModel.getTextProperties().brightnessHeadUnitSliderText());
      this.txtBrightnessControlUnit.textProperty().bind(this.viewModel.getTextProperties().brightnessControlUnitSliderText());
      this.viewModel.brightnessHeadUnitSwitchProperty().labelTextProperty().bind(this.viewModel.getTextProperties().brightnessHeadUnitAutomaticText());
      this.viewModel.brightnessControlUnitSwitchProperty().labelTextProperty().bind(this.viewModel.getTextProperties().brightnessControlUnitAutomaticText());
   }

   private void configureSliders() {
      this.viewModel.brightnessControlUnitSliderProperty().assign(this.sldBrightnessControlUnit);
      this.viewModel.brightnessHeadUnitSliderProperty().assign(this.sldBrightnessHeadUnit);
   }

   private void bindControls() {
      this.viewModel.brightnessHeadUnitSwitchProperty().assign(this.swBrightnessHeadUnitAutomatic);
      this.viewModel.brightnessControlUnitSwitchProperty().assign(this.swBrightnessControlUnitAutomatic);
   }
}
