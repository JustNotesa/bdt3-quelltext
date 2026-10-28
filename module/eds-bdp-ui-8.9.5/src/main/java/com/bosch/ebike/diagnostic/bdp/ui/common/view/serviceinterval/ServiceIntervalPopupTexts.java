package com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ServiecintervalpopupTexts")
public interface ServiceIntervalPopupTexts extends TextProperties {
   StringBinding editServiceInterval();

   StringBinding setNextService();

   StringBinding currentKm();

   StringBinding serviceAtKmLabel();

   StringBinding days();

   StringBinding save();

   StringBinding expired();

   StringBinding invalid();
}
