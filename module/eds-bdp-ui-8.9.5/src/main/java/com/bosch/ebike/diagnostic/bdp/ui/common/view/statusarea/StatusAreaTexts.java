package com.bosch.ebike.diagnostic.bdp.ui.common.view.statusarea;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "StatusAreaView")
public interface StatusAreaTexts extends TextProperties {
   StringBinding boschComponents();

   StringBinding backToOverview();
}
