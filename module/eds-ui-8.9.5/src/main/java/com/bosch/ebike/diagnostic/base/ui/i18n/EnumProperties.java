package com.bosch.ebike.diagnostic.base.ui.i18n;

import javafx.beans.binding.StringBinding;

public interface EnumProperties<T extends Enum<T>> extends BdProperties {
   StringBinding translate(T value);
}
