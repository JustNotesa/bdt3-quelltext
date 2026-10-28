package com.bosch.ebike.diagnostic.bdp.ui.view.idconflict;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ResolveIdConflict")
public interface ResolveIdConflictText extends TextProperties {
   StringBinding headerText();

   StringBinding idConflictDownloadBikeConfigurationHeaderText();

   StringBinding idConflictStartTransfer();

   StringBinding downloadFailed();

   StringBinding idConflictSuccessHeaderText();

   StringBinding idConflictFailedHeaderText();

   StringBinding warningDisconnectingBike();

   StringBinding warningDeactivatedServiceBooks();

   StringBinding infoIdChangeAndServiceBookTransfer();

   StringBinding infoIdChangeAndServiceBookDeactivation();

   StringBinding buttonTransfer();

   StringBinding buttonClose();

   StringBinding idConflictActualisationHeader();

   StringBinding idConflictComponentsHeader();

   StringBinding idConflictChangesHeader();

   StringBinding idConflictBoschSystemIdHeader();

   StringBinding warningPermanentSystemIdChange();

   StringBinding warningUnsavedServiceBookEntriesWillBeDeleted();

   StringBinding userConfirmationPermanentSystemIdChange();

   StringBinding serviceBookTransfer();

   StringBinding serviceBookDeactivationWarning();

   StringBinding oldFromBrc();

   StringBinding newFromBdu();
}
