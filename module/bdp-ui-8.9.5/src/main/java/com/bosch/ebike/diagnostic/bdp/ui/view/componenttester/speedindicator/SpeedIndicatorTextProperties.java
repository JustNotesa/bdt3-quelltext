package com.bosch.ebike.diagnostic.bdp.ui.view.componenttester.speedindicator;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "SpeedIndicator")
public interface SpeedIndicatorTextProperties extends TextProperties {
   StringBinding testSuccessful();
}
