package com.bosch.ebike.diagnostic.bdp.ui.view.help;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle.Key;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "HelpView")
public interface HelpViewTexts extends TextProperties {
   StringBinding helpViewHeading();

   StringBinding searchSectionHeading();

   StringBinding searchButton();

   StringBinding searchInformation();

   StringBinding manualSectionHeading();

   StringBinding manualFileName();

   StringBinding errorCodeOverviewSectionHeading();

   StringBinding errorCodeOverviewFileName();

   StringBinding logFileSectionHeading();

   StringBinding teamViewerSectionHeading();

   StringBinding logFileSave();

   StringBinding teamViewerOpen();

   StringBinding errorCodeOverviewFileLanguage();

   StringBinding legalNotesSectionHeading();

   StringBinding legalNotesLink();

   StringBinding privacyNotesSectionHeading();

   StringBinding privacyNotesLink();

   StringBinding couldNotOpenUserManual();

   StringBinding couldNotOpenIssueOverview();

   @Key(tag = "diagnostic", prefix = "LoginStateView")
   StringBinding youAreNotLoggedIn();
}
