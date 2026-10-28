package com.bosch.ebike.diagnostic.bdp.ui.view.report.generator;

import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.BikeIdChangeReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.CustomerReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.DealerReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.InspectionReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.InspectionReportDataCategory;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.InspectionReportDataChecks;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.SoftwareUpdateReportData;

public interface JsonReportGenerator {
   String generateCustomerReport(CustomerReportData var1);

   String generateDealerReport(DealerReportData var1);

   <C extends InspectionReportDataCategory, H extends InspectionReportDataChecks> String generateInspectionReport(InspectionReportData<C, H> var1);

   String generateSoftwareUpdateReport(SoftwareUpdateReportData var1);

   String generateBikeIdChangeReport(BikeIdChangeReportData var1);
}
