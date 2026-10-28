package com.bosch.ebike.diagnostic.bdp.ui.view.profile.details.oem;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ManufacturerDetailsView")
public interface ManufacturerDetailsViewTexts extends TextProperties {
   StringBinding manufacturerDetails();
}
