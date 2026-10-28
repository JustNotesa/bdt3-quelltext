package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle.Key;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ServiceBookView")
public interface ServiceBookViewTextProperties extends TextProperties {
   StringBinding digitalServiceBook();

   StringBinding consentDescription();

   StringBinding consentAgreement();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding privacy();

   StringBinding confirm();

   StringBinding reloadSavedEntries();

   StringBinding systemIdProblemDetected();
}
