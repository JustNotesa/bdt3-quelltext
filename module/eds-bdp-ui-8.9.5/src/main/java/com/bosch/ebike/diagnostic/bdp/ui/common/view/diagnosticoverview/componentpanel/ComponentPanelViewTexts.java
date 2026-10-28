package com.bosch.ebike.diagnostic.bdp.ui.common.view.diagnosticoverview.componentpanel;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ComponentPanelView")
public interface ComponentPanelViewTexts extends TextProperties {
   StringBinding bleDetails();

   StringBinding activateBcmViaApp();
}
