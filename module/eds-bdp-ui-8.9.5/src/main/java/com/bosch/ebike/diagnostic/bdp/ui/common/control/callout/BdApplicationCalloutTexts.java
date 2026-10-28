package com.bosch.ebike.diagnostic.bdp.ui.common.control.callout;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "StartCenter")
public interface BdApplicationCalloutTexts extends TextProperties {
   StringBinding idConflictDetected();

   StringBinding errorLogEntry();

   StringBinding incompatibleCertificates();

   StringBinding incompatibleCertificatesBikeConnected();

   StringBinding incompatibleCertificatesContainer();

   StringBinding incompatibleCertificatesContainerBikeConnected();

   StringBinding batteryInBootloaderDetected();
}
