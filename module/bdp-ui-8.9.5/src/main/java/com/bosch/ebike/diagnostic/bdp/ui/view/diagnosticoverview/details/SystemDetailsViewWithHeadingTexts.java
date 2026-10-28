package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "SystemDetailsViewWithHeading")
public interface SystemDetailsViewWithHeadingTexts extends TextProperties {
   StringBinding eBikeInformation();
}
