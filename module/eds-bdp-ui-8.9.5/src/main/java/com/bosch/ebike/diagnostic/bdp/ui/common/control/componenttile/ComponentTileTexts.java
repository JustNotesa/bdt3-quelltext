package com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ComponentTile")
public interface ComponentTileTexts extends TextProperties {
   StringBinding tooltipStatusOkay();

   StringBinding tooltipStatusInformation();

   StringBinding tooltipStatusWarning();

   StringBinding tooltipStatusUpdate();

   StringBinding tooltipStatusError();

   StringBinding tooltipStatusCriticalError();

   StringBinding missing();

   StringBinding recalled();

   StringBinding stolen();

   StringBinding deactivated();

   StringBinding locked();

   StringBinding manipulated();

   StringBinding unprogrammed();

   StringBinding notConfigured();

   StringBinding testCompleted();

   StringBinding notTested();

   StringBinding sampleSoftware();

   StringBinding sampleHardware();

   StringBinding notActivated();

   StringBinding flightMode();

   StringBinding remove();

   StringBinding updates();

   StringBinding idConflict();

   StringBinding testRunning();

   StringBinding assistance();

   StringBinding bluetoothGuide();

   StringBinding notExecuted();

   StringBinding executed();

   StringBinding canceled();
}
