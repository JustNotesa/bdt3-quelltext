package com.bosch.ebike.diagnostic.bdp.ui.view.configurationchange.success;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ConfigurationChangeTransmissionSuccessView")
public interface ConfigurationChangeTransmissionSuccessViewTexts extends TextProperties {
   StringBinding contactOemServiceIdIs();

   StringBinding closeButton();

   StringBinding eMailIsSentTo();

   StringBinding eMailIsSentToMultiple();

   StringBinding title();

   StringBinding copyTransactionId();
}
