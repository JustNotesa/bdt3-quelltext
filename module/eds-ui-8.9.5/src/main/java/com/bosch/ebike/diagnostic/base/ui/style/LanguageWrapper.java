package com.bosch.ebike.diagnostic.base.ui.style;

import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import javafx.beans.property.ObjectProperty;

public interface LanguageWrapper {
   ObjectProperty<BdLanguage> selectedLanguageProperty();
}
