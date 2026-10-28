package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.callout;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "PcTimeCallout")
public interface PcTimeCalloutTexts extends TextProperties {
   StringBinding timeMissmatch();
}
