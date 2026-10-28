package com.bosch.ebike.diagnostic.bdp.ui.view.remoteconfigurationchange.ticketdetailsintegration;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ButtonActionTile")
public interface ButtonActionTileTextProperties extends TextProperties {
   StringBinding updateChanges();

   StringBinding chooseConfig();

   StringBinding rejectRequest();

   StringBinding discardChanges();
}
