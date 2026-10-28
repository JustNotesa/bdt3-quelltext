package com.bosch.ebike.diagnostic.base.ui.control.starttile;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "control", prefix = "StartTile")
public interface StartTileTextProperties extends TextProperties {
   StringBinding configMgmt();

   StringBinding configMgmtDescr();

   StringBinding diagnostic();

   StringBinding bct();

   StringBinding diagnosticDescr();

   StringBinding bctDescr();

   StringBinding serviceReports();

   StringBinding serviceReportDescr();

   StringBinding production();

   StringBinding productionDescr();

   StringBinding cloudServices();

   StringBinding cloudServicesDescr();

   StringBinding disabledReasonDiagnosticNoEbikeConnected();

   StringBinding disabledReasonDiagnosticNotLoggedIn();

   StringBinding disabledReasonDiagnosticNoInternetConnection();

   StringBinding disabledReasonServiceReportsNoEbikeConnected();

   StringBinding disabledReasonBctNoBctConnected();

   StringBinding disabledReasonServiceReportsNotLoggedIn();

   StringBinding disabledReasonServiceReportsNoInternetConnection();

   StringBinding disabledReasonServiceIdConflict();

   StringBinding disabledReasonDiagnosticReadBikeData();

   StringBinding disabledReasonConfigurationManagementAccessCodeRequired();

   StringBinding disabledReasonConfigurationManagementNoDongleConnected();

   StringBinding disabledReasonConfigurationManagementWrongDongleConnected();

   StringBinding disabledReasonProductionNoDongleConnected();

   StringBinding disabledReasonProductionWrongDongleConnected();

   StringBinding disabledReasonCloudServicesNotLoggedIn();

   StringBinding disabledReasonCloudServicesNoDongleConnected();

   StringBinding disabledReasonCloudServicesNotOemDongleConnected();

   StringBinding disabledReasonCloudServicesNotSpDongleConnected();

   StringBinding disabledReasonCloudServicesNoInternetConnection();

   StringBinding disabledReasonDatabaseIsInitializing();

   StringBinding disabledReasonDatabaseError();

   StringBinding disabledReasonBes2NotLoggedIn();

   StringBinding disabledActionLogin();

   StringBinding disabledActionAnalyzeConnectionProblem();

   StringBinding disabledActionCheckConnection();

   StringBinding disabledActionDatabaseProblem();

   StringBinding disabledActionPleaseWait();

   StringBinding disabledActionAnalyzeBctConnectionProblem();
}
