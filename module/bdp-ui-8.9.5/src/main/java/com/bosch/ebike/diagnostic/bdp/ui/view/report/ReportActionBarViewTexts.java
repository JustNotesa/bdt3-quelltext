package com.bosch.ebike.diagnostic.bdp.ui.view.report;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle.Key;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ReportActionBarView")
public interface ReportActionBarViewTexts extends TextProperties {
   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding printReport();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding saveReport();

   StringBinding addToServiceBook();
}
