package com.bosch.ebike.diagnostic.bdp.ui.view.settings.dealersettings;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "DealerSettings")
public interface DealerSettingsTexts extends TextProperties {
   StringBinding dealerSettings();

   StringBinding license();

   StringBinding deviceName();

   StringBinding deviceNameInfo();

   StringBinding deviceNameAdapted();

   StringBinding deviceNameConflict();

   StringBinding deviceNameError();

   StringBinding deviceNameDeactivationWithoutLogin();

   StringBinding saveButtonDeactivationReason();

   StringBinding sendToDealerPortal();

   StringBinding dealerPortalInformation();

   StringBinding dealerPortal();
}
