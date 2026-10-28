package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.dropdowntextfield.dropdown;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ConfigurationDropdownView")
public interface ConfigurationDropdownViewTexts extends TextProperties {
   StringBinding noMatchesHead();

   StringBinding topMatchesHead();

   StringBinding lastUsedHead();

   StringBinding detailSearch();
}
