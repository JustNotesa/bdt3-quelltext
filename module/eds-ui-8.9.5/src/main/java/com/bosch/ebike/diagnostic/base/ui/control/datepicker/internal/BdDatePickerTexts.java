package com.bosch.ebike.diagnostic.base.ui.control.datepicker.internal;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "control", prefix = "BdDatePickerTexts")
public interface BdDatePickerTexts extends TextProperties {
   StringBinding date();
}
