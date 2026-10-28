package com.bosch.ebike.diagnostic.bdp.ui.view.proxysettings;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ProxySettings")
public interface ProxySettingsText extends TextProperties {
   StringBinding popupHeader();

   StringBinding popupDescription();

   StringBinding checkboxNoProxy();

   StringBinding checkboxManualProxy();

   StringBinding labelAddress();

   StringBinding labelPort();

   StringBinding labelUser();

   StringBinding labelPassword();

   StringBinding buttonCancel();

   StringBinding buttonAccept();

   StringBinding validationErrorPort();

   StringBinding validationErrorAddress();

   StringBinding checkboxSystemProxy();
}
