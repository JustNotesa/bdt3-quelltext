package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle.Key;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "bct", prefix = "BctCapacityReportView")
public interface CapacityReportTexts extends TextProperties {
   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding printReport();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding saveReport();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding nominalValue();

   StringBinding capacityReportTitle();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding numberOfChargeCycles();

   StringBinding availableCapacity();

   StringBinding capacityTestCanceled();

   StringBinding bctInformationTitle();

   StringBinding testCanceledMeasuredCapacity();

   StringBinding purchaseDate();

   StringBinding usage();

   StringBinding withinGuaranteeOutsideSpecNoServiceCase();

   @Key(tag = "bct", prefix = "BctOverview")
   StringBinding customerReport();

   @Key(tag = "bct", prefix = "BctOverview")
   StringBinding extendedReport();

   @Key(tag = "bct", prefix = "BctOverview")
   StringBinding testResultTitle();

   @Key(tag = "bct", prefix = "BctOverview")
   StringBinding bctMeasurementErrorResult();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding battery();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding nominalCapacity();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding partNumber();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding productCode();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding serialNumber();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding dateOfManufacture();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding swVersion();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding blSwVersion();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding hwVersion();

   @Key(tag = "bct", prefix = "BctOverview")
   StringBinding headerActionProblems();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding diagnostic();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding code();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding description();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding title();

   @Key(tag = "bct", prefix = "BctOverview")
   StringBinding guaranteeAssessment();

   @Key(tag = "bct", prefix = "BctOverview")
   StringBinding privateUsage();

   @Key(tag = "bct", prefix = "BctOverview")
   StringBinding commercialUsage();

   @Key(tag = "bct", prefix = "BctOverview")
   StringBinding assessmentResult();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding reportGenerationProgressHeader();
}
