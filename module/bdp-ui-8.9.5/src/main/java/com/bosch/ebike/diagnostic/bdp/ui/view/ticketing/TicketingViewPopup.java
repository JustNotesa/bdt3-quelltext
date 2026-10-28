package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;
import javafx.geometry.Pos;

public class TicketingViewPopup extends BdViewPopup<TicketingView, TicketingViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.TICKETING;

   @Inject
   public TicketingViewPopup(BdFluentViewLoader loader) {
      super(unused -> {}, popupPriority.getContext(), popupPriority.getPriority(), loader);
   }

   @Override
   protected void bindActions() {
      this.getViewModel().closeButtonProperty().setOnAction(event -> this.close(null));
      this.getPopup().alignmentProperty().set(Pos.TOP_RIGHT);
   }

   public interface Provider {
      TicketingViewPopup get();
   }
}
