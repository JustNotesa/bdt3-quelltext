package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import javafx.fxml.FXML;

public class SystemDetailsView extends BdView<SystemDetailsViewModel> {
   @FXML
   protected BdText heading;
   @FXML
   protected BdDetailsView detailsView;
   @InjectTexts
   protected SystemDetailsViewWithHeadingTexts textProperties;

   @Override
   protected void doInitialize() {
      this.detailsView.detailBundlesProperty().bind(this.viewModel.detailBundlesProperty());
      this.heading.textProperty().bind(this.textProperties.eBikeInformation());
   }
}
