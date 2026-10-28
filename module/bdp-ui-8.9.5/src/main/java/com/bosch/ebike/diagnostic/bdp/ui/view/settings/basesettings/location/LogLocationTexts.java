package com.bosch.ebike.diagnostic.bdp.ui.view.settings.basesettings.location;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "LogLocation")
public interface LogLocationTexts extends TextProperties {
   StringBinding locationNotFoundHeading();

   StringBinding locationNotFoundDescription();

   StringBinding locationNotFoundDescriptionToolShutdown();

   StringBinding locationNotFoundSaveBtnText();

   StringBinding locationNotFoundNotice();

   StringBinding locationNotFoundDirectoryLabelHeading();
}
