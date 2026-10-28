package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.properties;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ProductionContainerDetailsView")
public interface ProductionContainerDetailsViewTexts extends TextProperties {
   StringBinding releaseSetId();

   StringBinding minimumBdpVersion();

   StringBinding releaseSetCreatedAt();

   StringBinding productCode();

   StringBinding bootloaderVersion();

   StringBinding softwareVersion();

   StringBinding hardwareSoftwareVersion();

   StringBinding isSample();

   StringBinding minimumRequiredOemBootloaderVersion();

   StringBinding minimumRequiredOemSoftwareVersion();

   StringBinding pki();

   StringBinding absVersion();
}
