package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ActuatorTestBasic")
public interface ActuatorTestTexts extends TextProperties {
   StringBinding note();

   StringBinding tooltipDisabledStartTestButton();

   StringBinding tooltipComponentNotAvailable();

   StringBinding generalWarningPopupTitleTestCouldNotStart();

   StringBinding generalWarningPopupTextTestCouldNotStart();

   StringBinding generalWarningPopupButtonTextTestCouldNotStart();
}
