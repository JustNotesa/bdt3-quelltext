package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "TicketingView")
public interface TicketingViewTexts extends TextProperties {
   StringBinding headlineBoschServices();

   StringBinding serviceCaseState();

   StringBinding startTeamViewer();

   StringBinding createNewServiceCaseDeactivationText();

   StringBinding updateServiceCaseDeactivationText();
}
