package com.bosch.ebike.diagnostic.bdp.ui.view.configurationchange.request;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ConfigurationChangeRequest")
public interface ConfigurationChangeRequestViewTexts extends TextProperties {
   StringBinding title();

   StringBinding descriptionText();

   StringBinding internalReferenceHeader();

   StringBinding detailsTextAreaHeader();

   StringBinding eMailTextFieldHeader();

   StringBinding eMailOemTextFieldHeader();

   StringBinding abortButton();

   StringBinding submitButton();

   StringBinding errorReadingBikeData();

   StringBinding errorUploadingRequest();

   StringBinding chbDisclaimerText();

   StringBinding uploadingHeader();

   StringBinding uploadingBody();

   StringBinding emailValidationFailure();

   StringBinding driveUnitNotConnectedError();

   StringBinding absNotConnectedWarning();

   StringBinding internalReferenceTooLong();
}
