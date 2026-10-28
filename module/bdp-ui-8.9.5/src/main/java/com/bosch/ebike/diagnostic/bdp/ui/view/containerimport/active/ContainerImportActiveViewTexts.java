package com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.active;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ContainerImportActiveView")
public interface ContainerImportActiveViewTexts extends TextProperties {
   StringBinding operationSuccess();

   StringBinding operationFailure();

   StringBinding incompatibleBdpVersion();

   StringBinding closeButton();

   StringBinding closeButtonSuccess();

   StringBinding abortButton();
}
