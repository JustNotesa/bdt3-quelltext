package com.bosch.ebike.diagnostic.bdp.ui.view.multipledevices;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "MultipleDevices")
public interface MultipleDevicesConnectedPopupTexts extends TextProperties {
   StringBinding twoBikes();

   StringBinding twoBct();

   StringBinding bikeAndBct();
}
