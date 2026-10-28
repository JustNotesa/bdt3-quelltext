package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.bikeconnected;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "BikeConnected")
public interface BikeConnectedTexts extends TextProperties {
   StringBinding bikeConnected();

   StringBinding bikeBootloader();

   StringBinding bikeNotConnected();
}
