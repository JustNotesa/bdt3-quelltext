package com.bosch.ebike.diagnostic.bdp.ui.view.report;

import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import java.util.ArrayList;
import java.util.List;

public class CustomerReportView extends AbstractReportView<CustomerReportViewModel> {
   public static final String BTN_ADD_TO_SERVICE_BOOK = "btnAddToServiceBook";
   private final BdButton btnAddToServiceBook = new BdButton();

   @Override
   List<BdButton> initReportButtons() {
      List<BdButton> buttons = new ArrayList<>(super.initReportButtons());
      this.btnAddToServiceBook.setId("btnAddToServiceBook");
      this.viewModel.getAddToServiceBookButtonProperty().assign(this.btnAddToServiceBook);
      this.viewModel.bindViewIsLoadedProperty(this.getViewIsLoadedProperty());
      this.btnAddToServiceBook.managedProperty().bind(this.btnAddToServiceBook.visibleProperty());
      buttons.add(this.btnAddToServiceBook);
      return buttons;
   }
}
