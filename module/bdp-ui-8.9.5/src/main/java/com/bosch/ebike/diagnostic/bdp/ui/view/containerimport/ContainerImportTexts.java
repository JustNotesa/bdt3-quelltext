package com.bosch.ebike.diagnostic.bdp.ui.view.containerimport;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ContainerImport")
public interface ContainerImportTexts extends TextProperties {
   StringBinding configuration();
}
