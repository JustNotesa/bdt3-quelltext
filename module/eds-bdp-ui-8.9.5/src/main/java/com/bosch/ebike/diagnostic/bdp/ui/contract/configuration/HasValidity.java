package com.bosch.ebike.diagnostic.bdp.ui.contract.configuration;

import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.value.ObservableValue;

public interface HasValidity {
   ReadOnlyObjectProperty<Boolean> validityProperty(ObservableValue<?> field);
}
