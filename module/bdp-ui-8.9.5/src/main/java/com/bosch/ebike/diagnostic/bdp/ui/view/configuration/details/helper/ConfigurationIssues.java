package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.helper;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ConfigurationIssues")
public interface ConfigurationIssues extends TextProperties {
   StringBinding errorBootloaderRequiredButMissing();

   StringBinding errorIncompatibleBootloaderVersion();

   StringBinding errorIncompatibleConfiguration();

   StringBinding errorIncompatibleHardwareSoftwareVersion();

   StringBinding errorIncompatibleSoftwareVersion();

   StringBinding errorIncompatibleBootloaderSoftwareVersion();

   StringBinding errorIncompleteConfiguration();

   StringBinding errorNoContainer();

   StringBinding errorReadingBikeDetails();

   StringBinding errorUnavailableSoftware();

   StringBinding errorIncompatibleProductApplication();

   StringBinding errorIncompatibleGearShiftApplication();

   StringBinding errorIncompatibleSpeedRegionApplication();

   StringBinding errorIncompatibleAssistModeApplication();

   StringBinding noBikeConnected();

   StringBinding errorManipulatedConfiguration();

   StringBinding errorInvalidConfiguration();

   StringBinding errorIncompatibleAbs();

   StringBinding hintConnectModulConfiguredAsReadyAndAssembledButNotConnected();

   StringBinding hintConnectModulConfiguredAsReadyAndNotAssembledButConnected();

   StringBinding hintConnectModulNotConfiguredButConnected();

   StringBinding hintAbsConfiguredButNotConnected();

   StringBinding hintAbsNotConfiguredButConnected();

   StringBinding errorRangeExtenderDetectedButNotConfigured();
}
