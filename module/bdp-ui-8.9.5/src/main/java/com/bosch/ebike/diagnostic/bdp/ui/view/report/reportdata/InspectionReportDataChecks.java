package com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata;

import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceActionResult;

public interface InspectionReportDataChecks {
   String getCheckText();

   ServiceActionResult getResult();
}
