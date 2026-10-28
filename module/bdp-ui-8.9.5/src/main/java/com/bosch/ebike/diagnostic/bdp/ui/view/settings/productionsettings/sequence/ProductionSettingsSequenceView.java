package com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings.sequence;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDown;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepProperty;
import com.bosch.ebike.diagnostic.common.common.settings.data.BikeFlashAutomatism;
import com.bosch.ebike.diagnostic.common.common.settings.data.ProductionStepNecessity;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class ProductionSettingsSequenceView extends BdView<ProductionSettingsSequenceViewModel> {
   @FXML
   private VBox boxProductionSettingsSequence;
   @FXML
   private BdText txtProductionStepOrder;
   @FXML
   private BdDropDown<ProductionStepProperty.ProductionStep> drpStepThree;
   @FXML
   private BdDropDown<ProductionStepNecessity> drpStepThreeOption;
   @FXML
   private BdDropDown<ProductionStepProperty.ProductionStep> drpStepFour;
   @FXML
   private BdDropDown<ProductionStepNecessity> drpStepFourOption;
   @FXML
   private BdText txtTransferToBike;
   @FXML
   private BdDropDown<BikeFlashAutomatism> drpTransferMode;

   @Override
   public void doInitialize() {
      this.txtProductionStepOrder.textProperty().bind(this.viewModel.headingTextProperty());
      this.txtProductionStepOrder.wrappingWidthProperty().bind(this.boxProductionSettingsSequence.widthProperty().subtract(40));
      this.viewModel.stepThreeDropDownProperty().assign(this.drpStepThree);
      this.viewModel.stepThreeOptionDropDownProperty().assign(this.drpStepThreeOption);
      this.viewModel.stepFourDropDownProperty().assign(this.drpStepFour);
      this.viewModel.stepFourOptionDropDownProperty().assign(this.drpStepFourOption);
      this.txtTransferToBike.textProperty().bind(this.viewModel.transferToBikeTextProperty());
      this.txtTransferToBike.wrappingWidthProperty().bind(this.boxProductionSettingsSequence.widthProperty().subtract(240));
      this.viewModel.transferToBikeOptionDropDownProperty().assign(this.drpTransferMode);
   }
}
