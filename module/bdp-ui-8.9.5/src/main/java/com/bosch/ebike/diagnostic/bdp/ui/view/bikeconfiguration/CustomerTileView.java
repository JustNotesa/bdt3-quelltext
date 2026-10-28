package com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import de.saxsys.mvvmfx.FxmlView;
import de.saxsys.mvvmfx.InjectViewModel;
import javafx.fxml.FXML;

public class CustomerTileView implements FxmlView<CustomerTileViewModel> {
   @InjectViewModel
   private CustomerTileViewModel viewModel;
   @FXML
   private BdText txtCustomer;
   @FXML
   private BdText txtCustomerName;

   @FXML
   protected void initialize() {
      this.txtCustomer.textProperty().bind(this.viewModel.getLblCustomer());
      this.txtCustomerName.textProperty().bind(this.viewModel.getTxtCustomer());
   }
}
