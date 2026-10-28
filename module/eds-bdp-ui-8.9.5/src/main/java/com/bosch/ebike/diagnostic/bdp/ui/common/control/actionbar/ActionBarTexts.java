package com.bosch.ebike.diagnostic.bdp.ui.common.control.actionbar;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ActionBar")
public interface ActionBarTexts extends TextProperties {
   StringBinding btnTextExpand();

   StringBinding btnTextCollapse();
}
