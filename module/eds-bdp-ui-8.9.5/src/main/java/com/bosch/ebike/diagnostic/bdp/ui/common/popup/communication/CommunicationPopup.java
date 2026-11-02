package com.bosch.ebike.diagnostic.bdp.ui.common.popup.communication;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ReadOnlyIntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javax.annotation.Nullable;

public class CommunicationPopup extends BdViewPopup<CommunicationView, CommunicationViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.BIKE_COMMUNICATION;

   @Inject
   public CommunicationPopup(
      @Assisted @Nullable ReadOnlyIntegerProperty remainingRequestsProperty, @Assisted StringBinding headerText, BdFluentViewLoader loader
   ) {
      super(discard -> {}, popupPriority.getContext(), popupPriority.getPriority(), loader);
      this.getViewModel().getNoProgressMode().set(remainingRequestsProperty == null);
      this.getViewModel().remainingRequestsProperty().bind(remainingRequestsProperty == null ? new SimpleIntegerProperty(0) : remainingRequestsProperty);
      this.getViewModel().getHeaderTextProperty().bind(headerText);
   }

   @Override
   protected void bindActions() {
   }

   public void close(@Nullable Void result) {
      super.close(result);
      this.getView().startStopAnimation(false);
   }

   @Bundle(tag = "diagnostic", prefix = "BctCommunicationView")
   public interface BctProperties extends TextProperties {
      StringBinding header();
   }

   @Bundle(tag = "diagnostic", prefix = "BikeCommunicationView")
   public interface BikeCommunicationViewPopupTexts extends TextProperties {
      StringBinding header();
   }

   public interface Provider {
      CommunicationPopup get(@Nullable ReadOnlyIntegerProperty remainingRequestsProperty, StringBinding headerText);
   }
}
