package com.bosch.ebike.diagnostic.bdp.ui.view.deepsleep;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "DeepSleepDetected")
public interface DeepSleepDetectedTexts extends TextProperties {
   StringBinding title();

   StringBinding description();

   StringBinding close();
}
