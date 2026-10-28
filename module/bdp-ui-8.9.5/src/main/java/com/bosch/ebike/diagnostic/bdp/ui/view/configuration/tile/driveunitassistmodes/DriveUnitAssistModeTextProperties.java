package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunitassistmodes;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "DriveUnitSupportModiText")
public interface DriveUnitAssistModeTextProperties extends TextProperties {
   StringBinding additionalSupportModi();

   StringBinding additionalSupportModiLabel();

   StringBinding cloudNotReachable();

   StringBinding counterOfInstalledModi();

   StringBinding counterOfCustomizedModi();

   StringBinding counterOfActiveModi();

   StringBinding header();

   StringBinding tooltipOfInstalledModi();

   StringBinding addingAssistModesLocked();

   StringBinding notInstalledModi();

   StringBinding installedModi();

   StringBinding noInstalledModiAvailable();

   StringBinding noAdditionalModiAvailable();

   StringBinding maxInstallNumberOfAssistModesExceeded();

   StringBinding loadingAssistModesTitle();

   StringBinding loadingAssistModesDescription();

   StringBinding additionalAssistModesAvailable();
}
