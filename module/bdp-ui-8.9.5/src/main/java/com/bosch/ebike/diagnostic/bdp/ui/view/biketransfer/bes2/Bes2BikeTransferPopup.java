package com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.bes2;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.data.BikeTransferDetails;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;

public class Bes2BikeTransferPopup extends BdViewPopup<Bes2BikeTransferView, Bes2BikeTransferViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.BIKE_TRANSFER;

   @Inject
   public Bes2BikeTransferPopup(@Assisted SubscribableProgress progress, @Assisted BikeTransferDetails bikeTransferDetails, BdFluentViewLoader viewLoader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.getViewModel().subscribeToProgress(progress);
      this.getViewModel().transferDetailsProperty().set(bikeTransferDetails);
      this.getViewModel().closeButtonProperty().onActionProperty().set(event -> this.close(null));
   }

   public interface Provider {
      Bes2BikeTransferPopup get(SubscribableProgress progress, BikeTransferDetails bikeTransferDetails);
   }
}
