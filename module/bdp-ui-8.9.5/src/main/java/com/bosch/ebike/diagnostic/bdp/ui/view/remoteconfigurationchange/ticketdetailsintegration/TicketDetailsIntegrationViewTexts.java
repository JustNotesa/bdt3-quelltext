package com.bosch.ebike.diagnostic.bdp.ui.view.remoteconfigurationchange.ticketdetailsintegration;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "TicketDetailsIntegrationView")
public interface TicketDetailsIntegrationViewTexts extends TextProperties {
   StringBinding changeRequestId();

   StringBinding warningBrandChanged();

   StringBinding requestRejectErrorMessage();
}
