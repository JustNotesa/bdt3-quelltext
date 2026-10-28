package com.bosch.ebike.diagnostic.bdp.ui.view.checkupdate.request;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "CheckUpdateRequest")
public interface CheckUpdateRequestTexts extends TextProperties {
   StringBinding title();

   StringBinding description();

   StringBinding processNumberTextFieldHeader();

   StringBinding abortButton();

   StringBinding submitButton();

   StringBinding notCompatibleBikeHeadline();

   StringBinding downloadingHeader();

   StringBinding downloadingBody();

   StringBinding componentIsFailingOrMissing();

   StringBinding titleRequestedNumberNotExist();

   StringBinding descriptionRequestedNumberNotExist();

   StringBinding titleRequestedNumberNotProcessed();

   StringBinding descriptionRequestedNumberNotProcessed();

   StringBinding internalReference();
}
