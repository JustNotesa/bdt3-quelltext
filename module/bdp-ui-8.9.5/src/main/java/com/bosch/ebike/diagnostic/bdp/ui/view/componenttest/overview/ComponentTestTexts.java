package com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.overview;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ComponentTest")
public interface ComponentTestTexts extends TextProperties {
   StringBinding txtHeaderRemote();

   StringBinding txtHeaderDriveUnit();

   StringBinding txtHeaderBatteryPack1();

   StringBinding txtHeaderBatteryPack2();

   StringBinding txtHeaderAbs();

   StringBinding txtHeaderConnectivityModule();

   StringBinding btnSaveTest();

   StringBinding btnPrintTest();

   StringBinding btnResetTestResults();
}
