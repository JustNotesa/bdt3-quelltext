package com.bosch.ebike.diagnostic.bdp.ui.view.componenttester.speedindicator;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;

public class SpeedIndicatorView extends BdView<SpeedIndicatorViewModel> {
   @FXML
   HBox testSuccessfulContainer;
   @FXML
   BdText testSuccessfulText;
   @FXML
   BdText speedText;
   @FXML
   BdText speedUnityMeasureText;
   @FXML
   BdButton btnPopupClose;

   @Override
   protected void doInitialize() {
      this.bindTextProperties();
      this.testSuccessfulContainer.visibleProperty().bind(this.viewModel.testSuccessful());
      this.viewModel.getCloseButtonProperty().assign(this.btnPopupClose);
   }

   private void bindTextProperties() {
      this.testSuccessfulText.textProperty().bind(this.viewModel.textProperties().testSuccessful());
      this.speedText.textProperty().bind(this.viewModel.speedText());
      this.speedUnityMeasureText.textProperty().bind(this.viewModel.speedUnitText());
   }
}
