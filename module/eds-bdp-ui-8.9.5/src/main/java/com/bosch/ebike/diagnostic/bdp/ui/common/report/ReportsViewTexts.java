package com.bosch.ebike.diagnostic.bdp.ui.common.report;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle.Key;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ReportsView")
public interface ReportsViewTexts extends TextProperties {
   StringBinding headerTextCreated();

   StringBinding headerTextToolVersion();

   StringBinding footerHeading();

   StringBinding footerText();

   StringBinding customerReportTitle();

   StringBinding dealerReportTitle();

   StringBinding inspectionReportTitle();

   StringBinding softwareUpdateReportTitle();

   StringBinding bikeIdChangeTitle();

   StringBinding inspectionReportTableSubtitle();

   StringBinding nextServiceSubtitle();

   StringBinding customerDataLabel();

   StringBinding customerNumberLabel();

   StringBinding dealerDataLabel();

   StringBinding manufacturerDataLabel();

   StringBinding dealerWebsiteLabel();

   StringBinding eMailAdressLabel();

   StringBinding phoneNumberLabel();

   StringBinding eBikeStatisticTitle();

   StringBinding applicationInformationTitle();

   StringBinding applicationInformationTitleManufacturer();

   StringBinding dealerReportTitleManufacturer();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding title();

   StringBinding dealerComponentErrorTableOccurenceCounter();

   StringBinding executedOnLabel();

   StringBinding updateAvailableLabel();

   StringBinding snapshotDataLabel();
}
