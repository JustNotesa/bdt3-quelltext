package com.bosch.ebike.diagnostic.bdp.ui.popup.configuration;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ConfirmationTexts")
public interface ConfigurationConfirmPopupConfirmationTexts extends TextProperties {
   StringBinding titleText();

   StringBinding dontAskAgain();
}
