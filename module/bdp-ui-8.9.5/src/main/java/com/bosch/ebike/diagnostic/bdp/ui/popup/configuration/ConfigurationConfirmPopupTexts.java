package com.bosch.ebike.diagnostic.bdp.ui.popup.configuration;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ConfigurationConfirmPopup")
public interface ConfigurationConfirmPopupTexts extends TextProperties {
   StringBinding confirmationText();

   StringBinding replace();

   StringBinding skip();

   StringBinding rename();
}
