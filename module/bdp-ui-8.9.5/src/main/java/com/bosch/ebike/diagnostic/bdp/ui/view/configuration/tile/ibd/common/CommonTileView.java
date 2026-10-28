package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ibd.common;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdswitch.BdSwitch;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinner;
import javafx.fxml.FXML;
import javafx.scene.layout.Region;

public class CommonTileView extends BdView<CommonTileViewModel> {
   public static final String COMMON_TILE_VIEW = "commonTileView";
   public static final String TXT_TITLE = "txtTitle";
   public static final String TXT_BATTERY_LOCK_KEY_NUMBER = "txtBatteryLockKeyNumber";
   public static final String SW_WALK_ASSIST = "swWalkAssist";
   public static final String SPN_WALK_ASSIST_SPEED = "spnWalkAssistSpeed";
   public static final String SPN_CORRECTED_WHEEL_SIZE = "spnCorrectedWheelsize";
   @FXML
   private Region commonTileView;
   @FXML
   private BdText txtTitle;
   @FXML
   private BdLabelText txtBatteryLockKeyNumber;
   @FXML
   private BdSwitch swWalkAssist;
   @FXML
   private BdSpinner<Double> spnWalkAssistSpeed;
   @FXML
   private BdSpinner<Double> spnCorrectedWheelsize;

   @Override
   protected void doInitialize() {
      this.txtBatteryLockKeyNumber.setBackgroundType(BdBackgroundType.SECONDARY);
      this.txtTitle.textProperty().bind(this.viewModel.getTextProperties().header());
      this.viewModel.getBatteryLockKeyNumber().assign(this.txtBatteryLockKeyNumber);
      this.viewModel.walkAssistSwitchProperty().labelTextProperty().bind(this.viewModel.getTextProperties().walkAssist());
      this.viewModel.walkAssistSpeedProperty().assign(this.spnWalkAssistSpeed);
      this.spnWalkAssistSpeed.prefWidthProperty().bind(this.commonTileView.widthProperty());
      this.spnCorrectedWheelsize.prefWidthProperty().bind(this.commonTileView.widthProperty());
      this.viewModel.correctedWheelSizeValueModificatorProperty().assign(this.spnCorrectedWheelsize);
      this.viewModel.walkAssistSwitchProperty().assign(this.swWalkAssist);
   }
}
