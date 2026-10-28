package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdatedetails;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ComponentView")
public interface ComponentUpdateDetailsViewTexts extends TextProperties {
   StringBinding updatesAvailable();

   StringBinding updateAvailable();

   StringBinding configurationRequired();

   StringBinding configurationRequiredWarning();
}
