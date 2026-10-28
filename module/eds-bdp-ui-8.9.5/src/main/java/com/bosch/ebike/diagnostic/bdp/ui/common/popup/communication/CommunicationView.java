package com.bosch.ebike.diagnostic.bdp.ui.common.popup.communication;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.progressspinner.ProgressSpinnerBike;
import com.google.inject.Inject;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.fxml.FXML;

public class CommunicationView extends BdView<CommunicationViewModel> {
   public static final String COMMUNICATION_VIEW = "bikeCommunicationView";
   public static final String TXT_HEADER = "txtHeader";
   public static final String TXT_PROGRESS = "txtProgress";
   public static final String ICO_ON_GOING = "icoOnGoing";
   @FXML
   private BdText txtHeader;
   @FXML
   private BdText txtProgress;
   @FXML
   private ProgressSpinnerBike progressSpinnerBike;
   @Inject
   private BdPropertiesFactory propertiesFactory;

   @Override
   protected void doInitialize() {
      CommunicationView.CommunicationViewTexts properties = this.propertiesFactory.createTextProperties(CommunicationView.CommunicationViewTexts.class);
      this.txtHeader.textProperty().bind(this.viewModel.getHeaderTextProperty());
      this.txtProgress.textProperty().bind(Bindings.concat(properties.progress(), " ", this.viewModel.percentRequestsProperty(), " %"));
      this.txtProgress.visibleProperty().bind(this.getViewModel().getNoProgressMode().not());
      this.txtProgress.managedProperty().bind(this.txtProgress.visibleProperty());
      this.progressSpinnerBike.setSpinning(true);
   }

   public void startStopAnimation(boolean shouldRun) {
      this.progressSpinnerBike.setSpinning(shouldRun);
   }

   @Bundle(tag = "diagnostic", prefix = "CommunicationView")
   public interface CommunicationViewTexts extends TextProperties {
      StringBinding progress();
   }
}
