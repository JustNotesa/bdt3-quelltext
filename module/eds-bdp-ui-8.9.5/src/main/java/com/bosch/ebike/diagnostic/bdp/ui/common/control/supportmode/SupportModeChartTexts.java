package com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "SupportModeChart")
public interface SupportModeChartTexts extends TextProperties {
   StringBinding other();

   StringBinding otherTooltip();

   StringBinding off();
}
