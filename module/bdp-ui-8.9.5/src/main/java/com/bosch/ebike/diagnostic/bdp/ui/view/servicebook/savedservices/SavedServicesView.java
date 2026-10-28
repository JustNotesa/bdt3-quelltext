package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.savedservices;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.table.SavedServicesTable;
import com.google.inject.Inject;
import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class SavedServicesView extends BdView<SavedServicesViewModel> {
   @FXML
   BdLabel txtHeader;
   @FXML
   StackPane panSavedServices;
   @FXML
   BdButton btnDeleteAllServices;
   @FXML
   VBox panSavedServicesBox;
   @FXML
   BdCallout coSavedServicesState;
   @Inject
   SavedServicesTable savedServicesTable;

   @Override
   protected void doInitialize() {
      this.txtHeader.textProperty().bind(this.getViewModel().textProperties().savedServices());
      ListenerHandle.<ServiceBookEntry>createReadableFor(
            this.viewModel.savedServiceBookItems(), () -> this.savedServicesTable.itemsProperty().get().setAll(this.viewModel.savedServiceBookItems())
         )
         .readAndSubscribe();
      this.panSavedServices.getChildren().add(this.savedServicesTable);
      this.savedServicesTable.compensateVerticalScrollBarWidth().set(true);
      this.getViewModel().coSavedServicesStateProperty().assign(this.coSavedServicesState);
      this.getViewModel().deleteAllServicesButtonProperty().assign(this.btnDeleteAllServices);
   }
}
