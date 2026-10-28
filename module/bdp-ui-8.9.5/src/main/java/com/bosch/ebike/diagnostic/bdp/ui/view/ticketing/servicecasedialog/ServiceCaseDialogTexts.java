package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.servicecasedialog;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "Ticketing")
public interface ServiceCaseDialogTexts extends TextProperties {
   StringBinding attachment();

   StringBinding attachmentComputerDetails();

   StringBinding attachmentBikeDetails();

   StringBinding attachmentBctDetails();

   StringBinding attachmentBbpDetails();

   StringBinding noBikeOrBctConnected();

   StringBinding noBatteryInformationAvailable();

   StringBinding confirmTermsAndConditions();

   StringBinding attachmentCreationFailedTitle();

   StringBinding confirm();

   StringBinding createNewServiceCaseTitle();

   StringBinding attachToServiceCaseDescriptionNewCase();

   StringBinding editServiceCaseTitle();

   StringBinding attachToServiceCaseDescriptionEditCase();

   StringBinding attachmentTransferTitle();

   StringBinding attachmentTransferDescription();

   StringBinding attachmentTransferAbort();

   StringBinding attachmentSuccessfulTitle();

   StringBinding attachmentSuccessfulDescription();

   StringBinding forwardingFailedNote();

   StringBinding dealerPortal();

   StringBinding creationFailedDescription();

   StringBinding transferFailedDescription();

   StringBinding tryAgain();

   StringBinding editServiceCaseSPTitle();

   StringBinding editServiceCaseSPDescription();

   StringBinding editServiceCaseSpLabel();

   StringBinding caseNumberNotFoundSp();

   StringBinding caseNumberInvalidSp();

   StringBinding pleaseDoAgreeFirst();

   StringBinding pleaseEnterCaseNrFirst();
}
