package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "DiagnosticOverviewViewModel")
public interface DiagnosticOverviewTexts extends TextProperties {
   StringBinding odometer();

   StringBinding update();

   StringBinding resolveConflict();

   StringBinding resetStatistics();

   StringBinding btnResetManipulation();

   StringBinding txtNotLoggedIn();

   StringBinding txtObcUnreachable();

   StringBinding txtNoManipulationDetected();

   StringBinding txtResetRideStatisticsConfirmationTitle();

   StringBinding txtResetRideStatisticsConfirmationDescription();

   StringBinding btnManageBluetoothComponents();

   StringBinding blePairingFeatureNotSupported();
}
