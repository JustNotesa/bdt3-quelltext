package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.unsavedservices;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.badge.BdBadge;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.table.UnsavedServicesTable;
import com.google.inject.Inject;
import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;

public class UnsavedServicesView extends BdView<UnsavedServicesViewModel> {
   @FXML
   BdLabel txtHeader;
   @FXML
   BdBadge txtHeaderBadge;
   @FXML
   StackPane panUnsavedServices;
   @FXML
   BdButton btnDiscardServices;
   @FXML
   BdButton btnEnterServices;
   @Inject
   UnsavedServicesTable unsavedServicesTable;

   @Override
   protected void doInitialize() {
      this.txtHeader.textProperty().bind(this.getViewModel().textProperties().newServices());
      this.getViewModel().badgeProperty().assign(this.txtHeaderBadge);
      ListenerHandle.<ServiceBookEntry>createReadableFor(
            this.viewModel.unsavedServiceBookItems(), () -> this.unsavedServicesTable.getItems().setAll(this.viewModel.unsavedServiceBookItems())
         )
         .readAndSubscribe();
      ListenerHandle.<ServiceBookEntry>createReadableFor(
            this.unsavedServicesTable.selectedItems(), () -> this.viewModel.selectedServiceBookItems().setAll(this.unsavedServicesTable.selectedItems())
         )
         .readAndSubscribe();
      this.panUnsavedServices.getChildren().add(this.unsavedServicesTable);
      this.getViewModel().discardServicesButtonProperty().assign(this.btnDiscardServices);
      this.getViewModel().enterServicesButtonProperty().assign(this.btnEnterServices);
   }
}
