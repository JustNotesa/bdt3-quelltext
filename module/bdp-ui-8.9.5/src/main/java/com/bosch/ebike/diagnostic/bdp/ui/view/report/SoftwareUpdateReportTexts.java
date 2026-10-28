package com.bosch.ebike.diagnostic.bdp.ui.view.report;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "SoftwareUpdateReport")
public interface SoftwareUpdateReportTexts extends TextProperties {
   StringBinding oldSoftwareVersion();

   StringBinding newSoftwareVersion();

   StringBinding oldBootloaderVersion();

   StringBinding newBootloaderVersion();

   StringBinding softwareUpdateDoneWithFlowApp();

   StringBinding oldVersionNumber();

   StringBinding newVersionNumber();

   StringBinding applicationId();

   StringBinding componentVersionWithFbl();
}
