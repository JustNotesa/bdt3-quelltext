package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.unsavedservices;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "UnsavedServicesView")
public interface UnsavedServicesViewTextProperties extends TextProperties {
   StringBinding newServices();

   StringBinding discardServices();

   StringBinding enterServices();

   StringBinding enteringServicesFailed();

   StringBinding enteringServicesSuccessful();

   StringBinding functionalityNotAvailable();
}
