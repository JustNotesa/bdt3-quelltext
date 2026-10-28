package com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.callout;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "UpdateAvailableCallout")
public interface UpdateAvailableCalloutTexts extends TextProperties {
   StringBinding startCenterText();

   StringBinding ibdFirmwareUpdateText();
}
