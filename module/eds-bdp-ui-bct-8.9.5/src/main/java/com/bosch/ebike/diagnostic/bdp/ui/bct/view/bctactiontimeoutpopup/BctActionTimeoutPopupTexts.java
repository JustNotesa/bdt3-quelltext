package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactiontimeoutpopup;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "bct", prefix = "BctActionTimeoutPopupTexts")
public interface BctActionTimeoutPopupTexts extends TextProperties {
   StringBinding title();

   StringBinding description();

   StringBinding cancelActionNow();
}
