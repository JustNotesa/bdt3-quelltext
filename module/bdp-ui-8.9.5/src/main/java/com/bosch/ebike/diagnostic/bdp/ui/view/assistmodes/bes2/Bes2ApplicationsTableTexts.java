package com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes.bes2;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "Bes2ApplicationsTable")
public interface Bes2ApplicationsTableTexts extends TextProperties {
   StringBinding headingId();

   StringBinding headingName();

   StringBinding headingDescription();

   StringBinding headingSelection();

   StringBinding placeholderInstalled();

   StringBinding placeholderAvailable();
}
