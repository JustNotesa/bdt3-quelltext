package com.bosch.ebike.diagnostic.bdp.ui.view.report.generator;

import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.BikeIdChangeReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.CustomerReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.DealerReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.InspectionReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.InspectionReportDataCategory;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.InspectionReportDataChecks;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.SoftwareUpdateReportData;

public interface JsonReportGenerator {
   String generateCustomerReport(CustomerReportData reportData);

   String generateDealerReport(DealerReportData reportData);

   <C extends InspectionReportDataCategory, H extends InspectionReportDataChecks> String generateInspectionReport(InspectionReportData<C, H> reportData);

   String generateSoftwareUpdateReport(SoftwareUpdateReportData reportData);

   String generateBikeIdChangeReport(BikeIdChangeReportData reportData);
}
