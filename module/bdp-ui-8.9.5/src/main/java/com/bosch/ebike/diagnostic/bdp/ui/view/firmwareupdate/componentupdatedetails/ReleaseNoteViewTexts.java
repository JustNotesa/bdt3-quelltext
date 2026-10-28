package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdatedetails;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ReleaseNoteView")
public interface ReleaseNoteViewTexts extends TextProperties {
   StringBinding newSoftwareVersion();

   StringBinding newBootloaderVersion();

   StringBinding newApplicationVersion();

   StringBinding pkiInfo();

   StringBinding linkText();
}
