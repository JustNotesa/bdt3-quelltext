package com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration.popups.biketransfer;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "BikeTransferViewTexts")
public interface BikeTransferTexts extends TextProperties {
   StringBinding transferFailed();

   StringBinding closeWindow();

   StringBinding transferToBike();

   StringBinding startTransferToBike();

   StringBinding transferSuccessful();

   StringBinding doNotDisconnectBike();

   StringBinding configChanges();
}
