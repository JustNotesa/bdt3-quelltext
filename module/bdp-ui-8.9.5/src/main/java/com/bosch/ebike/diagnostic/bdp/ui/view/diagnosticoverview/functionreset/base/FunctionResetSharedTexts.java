package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.base;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "BikeTransferView")
public interface FunctionResetSharedTexts extends TextProperties {
   StringBinding lowBatteryCharge();

   StringBinding lowBrcCharge();
}
