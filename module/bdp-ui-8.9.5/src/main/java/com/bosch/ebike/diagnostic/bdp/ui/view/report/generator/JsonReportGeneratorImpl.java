package com.bosch.ebike.diagnostic.bdp.ui.view.report.generator;

import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.BikeIdChangeReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.CustomerReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.DealerReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.InspectionReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.InspectionReportDataCategory;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.InspectionReportDataChecks;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.SoftwareUpdateReportData;
import com.google.inject.Inject;

public class JsonReportGeneratorImpl implements JsonReportGenerator {
   @Inject
   private DealerJsonReportGenerator dealerJsonReportGenerator;
   @Inject
   private CustomerJsonReportGenerator customerJsonReportGenerator;
   @Inject
   private InspectionJsonReportGenerator inspectionJsonReportGenerator;
   @Inject
   private SoftwareUpdateJsonReportGenerator softwareUpdateJsonReportGenerator;
   @Inject
   private BikeIdChangeJsonReportGenerator bikeIdChangeJsonReportGenerator;

   @Override
   public String generateDealerReport(DealerReportData reportData) {
      return this.dealerJsonReportGenerator.generateDealerReport(reportData);
   }

   @Override
   public String generateCustomerReport(CustomerReportData reportData) {
      return this.customerJsonReportGenerator.generateCustomerReport(reportData);
   }

   @Override
   public <C extends InspectionReportDataCategory, H extends InspectionReportDataChecks> String generateInspectionReport(InspectionReportData<C, H> reportData) {
      return this.inspectionJsonReportGenerator.generateInspectionReport(reportData);
   }

   @Override
   public String generateSoftwareUpdateReport(SoftwareUpdateReportData reportData) {
      return this.softwareUpdateJsonReportGenerator.generateSoftwareUpdateReport(reportData);
   }

   @Override
   public String generateBikeIdChangeReport(BikeIdChangeReportData reportData) {
      return this.bikeIdChangeJsonReportGenerator.generateBikeIdChangeReport(reportData);
   }
}
