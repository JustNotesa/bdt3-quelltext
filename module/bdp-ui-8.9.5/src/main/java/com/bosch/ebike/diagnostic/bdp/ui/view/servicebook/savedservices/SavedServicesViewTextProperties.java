package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.savedservices;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "SavedServicesView")
public interface SavedServicesViewTextProperties extends TextProperties {
   StringBinding savedServices();

   StringBinding deleteAllServices();

   StringBinding loadingEntriesInProgress();

   StringBinding loadingEntriesNoObc();

   StringBinding loadingEntriesOutdatedBdp();

   StringBinding loadingEntriesNoResult();

   StringBinding btnDeleteEntry();

   StringBinding btnPrintEntry();

   StringBinding btnSaveEntry();

   StringBinding warningErroneousDetails();

   StringBinding deactivatedItems();
}
