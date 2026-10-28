package com.bosch.ebike.diagnostic.bdp.ui.view.profile.dongle;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "DongleIdView")
public interface DongleIdViewTexts extends TextProperties {
   StringBinding dongleId();
}
