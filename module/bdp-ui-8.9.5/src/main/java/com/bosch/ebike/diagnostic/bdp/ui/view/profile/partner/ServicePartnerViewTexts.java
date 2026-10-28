package com.bosch.ebike.diagnostic.bdp.ui.view.profile.partner;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ServicePartnerView")
public interface ServicePartnerViewTexts extends TextProperties {
   StringBinding servicePartner();
}
