package com.bosch.ebike.diagnostic.bdp.ui.service.logentry;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "LogEntryUploadError")
public interface LogEntryUploadErrorTexts extends TextProperties {
   StringBinding mainText();

   StringBinding cancel();

   StringBinding proceed();
}
