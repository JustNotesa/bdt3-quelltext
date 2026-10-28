package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView;
import javafx.fxml.FXML;

public class ComponentDetailsView extends BdView<ComponentDetailsViewModel> {
   @FXML
   protected BdText heading;
   @FXML
   protected BdDetailsView detailsView;

   @Override
   protected void doInitialize() {
      this.detailsView.detailBundlesProperty().bind(this.viewModel.detailBundlesProperty());
      this.heading.textProperty().bind(this.viewModel.headingTextProperty());
      ListenerHandle.<String>createReadableFor(this.heading.textProperty(), text -> {
         this.heading.setVisible(text != null && !text.isEmpty());
         this.heading.setManaged(text != null && !text.isEmpty());
      }).readAndSubscribe();
   }
}
