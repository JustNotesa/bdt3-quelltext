package com.bosch.ebike.diagnostic.bdp.ui.view.profile.dongle;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView.DetailBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;

public class DongleIdView extends BdView<DongleIdViewModel> {
   public static final String DONGLE_ID_VIEW = "dongleIdView";
   public static final String TXT_TITLE = "HSMSerialNumber";
   public static final String TXT_VALUE = "HSMSerialNumberValue";
   @FXML
   protected BdDetailsView detailsView;

   @Override
   protected void doInitialize() {
      ObservableList<DetailBundle> detailBundles = FXCollections.observableArrayList();
      this.detailsView.detailBundlesProperty().set(detailBundles);
      ListenerHandle.<BdDetail<String>>createReadableFor(this.viewModel.detailProperty(), detail -> detailBundles.setAll(new DetailBundle(detail)))
         .readAndSubscribe();
   }
}
