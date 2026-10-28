package com.bosch.ebike.diagnostic.bdp.ui.bct.view.details;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView;
import javafx.fxml.FXML;
import org.apache.commons.lang3.StringUtils;

public class BctComponentDetailsView extends BdView<BctComponentDetailsViewModel> {
   @FXML
   protected BdText heading;
   @FXML
   protected BdDetailsView bctDetailsView;
   public static final String SOC_TOOL_TIP = "SocToolTip";

   @Override
   protected void doInitialize() {
      this.bctDetailsView.detailBundlesProperty().bind(this.viewModel.detailBundlesProperty());
      this.bctDetailsView.maxColumnsProperty().bind(this.viewModel.detailBundlesProperty().sizeProperty());
      this.heading.textProperty().bind(this.viewModel.headingTextProperty());
      ListenerHandle.<String>createReadableFor(this.heading.textProperty(), text -> {
         boolean visible = StringUtils.isNotEmpty(text);
         this.heading.setVisible(visible);
         this.heading.setManaged(visible);
      }).readAndSubscribe();
   }
}
