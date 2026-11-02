package com.bosch.ebike.diagnostic.bdp.ui.view.remoteconfigurationchange.ticketdetailsintegrationpopup;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.OemDownloadConfigurationResult;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.view.remoteconfigurationchange.ticketdetailsintegration.TicketDetailsIntegrationView;
import com.bosch.ebike.diagnostic.bdp.ui.view.remoteconfigurationchange.ticketdetailsintegration.TicketDetailsIntegrationViewModel;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.time.LocalDateTime;
import java.time.ZoneId;

public class TicketDetailsIntegrationPopup extends BdViewPopup<TicketDetailsIntegrationView, TicketDetailsIntegrationViewModel, Boolean> {
   private static final PopupPriority popupPriority = PopupPriority.TICKET_DETAILS_INTEGRATION;

   @Inject
   public TicketDetailsIntegrationPopup(BdFluentViewLoader viewLoader, @Assisted String caseId, @Assisted OemDownloadConfigurationResult data) {
      super(it -> {}, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.setServiceCase(caseId, data);
   }

   @Override
   protected void bindActions() {
      this.getPopup().getFullScreenProperty().set(true);
      this.getViewModel().setCloseCommand(() -> this.close(false));
   }

   public void setServiceCase(String caseId, OemDownloadConfigurationResult data) {
      this.getViewModel().changeRequestIdProperty().set(caseId);
      LocalDateTime createdAt = data.getCreatedAt();
      if (createdAt != null) {
         this.getViewModel().requestDetailsTileViewModel().dateProperty().set(createdAt.atZone(ZoneId.systemDefault()));
      }

      this.getViewModel().requestDetailsTileViewModel().detailsTextAreaTextProperty().set(data.getDescription());
      this.getViewModel().setModel(data.getPayload());
   }

   public interface Provider {
      TicketDetailsIntegrationPopup get(String caseId, OemDownloadConfigurationResult data);
   }
}
