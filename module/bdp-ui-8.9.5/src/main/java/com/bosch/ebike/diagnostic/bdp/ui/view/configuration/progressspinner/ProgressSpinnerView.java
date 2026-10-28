package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.progressspinner;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.progressspinner.ProgressSpinnerBike;
import com.bosch.ebike.diagnostic.bdp.ui.contract.progress.ProgressSpinnerTexts;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.google.inject.Inject;
import javafx.beans.binding.Bindings;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.fxml.FXML;

public class ProgressSpinnerView extends BdView<ProgressSpinnerViewModel> {
   @FXML
   private BdText header;
   @FXML
   private BdLabel txtProgress;
   @FXML
   private ProgressSpinnerBike progressSpinnerBike;
   @Inject
   private BdPropertiesFactory propertiesFactory;

   @Override
   protected void doInitialize() {
      this.progressSpinnerBike.setSpinning(true);
   }

   public void bindTexts(ProgressSpinnerTexts texts, SubscribableProgress progress) {
      this.header.textProperty().bind(texts.header());
      String progressFormat = texts.progress().get();
      if (progressFormat != null) {
         IntegerProperty percent = new SimpleIntegerProperty(0);
         progress.subscribeAndReadProgress(p -> percent.set((int)(p * 100.0)));
         this.txtProgress.textProperty().bind(Bindings.format(progressFormat, percent));
      } else {
         this.txtProgress.textProperty().bind(texts.progress());
      }
   }

   public void destroyAnimation() {
      this.progressSpinnerBike.setSpinning(false);
   }
}
