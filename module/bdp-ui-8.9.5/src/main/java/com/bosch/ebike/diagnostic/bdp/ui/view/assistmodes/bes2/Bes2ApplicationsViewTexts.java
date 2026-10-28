package com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes.bes2;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "Bes2Applications")
public interface Bes2ApplicationsViewTexts extends TextProperties {
   StringBinding heading();

   StringBinding info();

   StringBinding installedApplication();

   StringBinding availableApplications();

   StringBinding transfer();
}
