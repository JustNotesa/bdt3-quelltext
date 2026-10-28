package com.bosch.ebike.diagnostic.bdp.ui.view.remoteconfigurationchange.ticketinformation;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "RequestDetailsTileView")
public interface RequestDetailsTileViewTexts extends TextProperties {
   StringBinding heading();
}
