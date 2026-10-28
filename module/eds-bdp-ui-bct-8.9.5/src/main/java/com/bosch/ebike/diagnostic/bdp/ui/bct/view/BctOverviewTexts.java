package com.bosch.ebike.diagnostic.bdp.ui.bct.view;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "bct", prefix = "BctOverview")
public interface BctOverviewTexts extends TextProperties {
   StringBinding actions();

   StringBinding batteryCapacityTest();

   StringBinding batteryCapacityTestDescription();

   StringBinding winterStorageDescription();

   StringBinding prepareWinterStorage();

   StringBinding prepareWinterStorageTitle();

   StringBinding startNewTest();

   StringBinding startNewWinterStorage();

   StringBinding testResultTitle();

   StringBinding testResultNotPresent();

   StringBinding winterStorageResultNotPresent();

   StringBinding resetSavedData();

   StringBinding bctMeasurementRunningHint();

   StringBinding bctMeasurementRunningPowerWarning();

   StringBinding bctMeasurementRunningBatteryWarning();

   StringBinding bctMeasurementRunningTitle();

   StringBinding bctMeasurementCancelTest();

   StringBinding bctMeasurementCancelWarning();

   StringBinding bctMeasurementProceedTest();

   StringBinding bctMeasurementFinishedHint();

   StringBinding bctDischargeFinishedHint();

   StringBinding bctMeasurementFinishedWarn();

   StringBinding bctMeasurementError();

   StringBinding bctMeasurementErrorResult();

   StringBinding bctDischargeErrorResult();

   StringBinding dischargeRunningBatteryWarning();

   StringBinding dischargeCancel();

   StringBinding bctDischargeCancelWarning();

   StringBinding bctDischargeContinueProcess();

   StringBinding lastMeasurement();

   StringBinding availableCapacity();

   StringBinding capacityTestResultNotPresent();

   StringBinding bctNotResponsiveTitle();

   StringBinding bctNotResponsiveDescription();

   StringBinding customerReport();

   StringBinding extendedReport();

   StringBinding bctNoBatteryConnected();

   StringBinding bctSocUnknown();

   StringBinding bctSocOkForWinterStorage();

   StringBinding bctSocTooHighForWinterStorage();

   StringBinding bctSocTooLowForWinterStorage();

   StringBinding batteryStateOfCharge();

   StringBinding headerActionProblems();

   StringBinding bctEolModeMessage();

   StringBinding bctMemoryFaultMessage();

   StringBinding bctWatchdogResetMessage();

   StringBinding bctCapacityTestFinished();

   StringBinding bctCapacityTestFinishedValue();

   StringBinding guaranteeCheck();

   StringBinding guaranteeBbpData();

   StringBinding guaranteeBbpText();

   StringBinding guaranteeAssessment();

   StringBinding noBatteryData();

   StringBinding guaranteeConditions();

   StringBinding executeMeasurement();

   StringBinding measurementFailedNoAssessmentPossible();

   StringBinding incompleteDataAndNoMeasurement();

   StringBinding outsideGuarantee();

   StringBinding withinGuaranteeOutsideSpecification();

   StringBinding withinGuaranteeWithinSpecification();

   StringBinding assessmentResult();

   StringBinding privateUsage();

   StringBinding commercialUsage();

   StringBinding guaranteeBbpDataTooltip();

   StringBinding bbpPurchaseDate();

   StringBinding guaranteeAssessmentFailure();

   StringBinding guaranteeAssessmentSuccess();

   StringBinding socAfterDischargeTootTip();

   StringBinding guaranteeBbpPurchaseDateTooltip();
}
