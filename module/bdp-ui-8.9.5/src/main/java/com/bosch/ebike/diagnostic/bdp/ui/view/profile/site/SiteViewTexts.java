package com.bosch.ebike.diagnostic.bdp.ui.view.profile.site;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "SiteView")
public interface SiteViewTexts extends TextProperties {
   StringBinding title();

   StringBinding street();

   StringBinding postcode();

   StringBinding city();

   StringBinding phoneNumber();

   StringBinding eMail();

   StringBinding webPage();
}
