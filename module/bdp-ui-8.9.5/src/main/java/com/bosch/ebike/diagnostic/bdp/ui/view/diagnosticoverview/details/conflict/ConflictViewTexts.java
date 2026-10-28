package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.conflict;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ConflictView")
public interface ConflictViewTexts extends TextProperties {
   StringBinding titleConflictText();

   StringBinding titleUnconfiguredText();

   StringBinding buttonResolveConflictText();

   StringBinding buttonResolveUnconfiguredText();

   StringBinding descriptionTextConflictIbd();

   StringBinding descriptionTextConflictOem();

   StringBinding descriptionTextBduUnconfiguredIbd();
}
