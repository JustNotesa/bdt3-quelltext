package com.bosch.ebike.diagnostic.bdp.ui.view.report;

import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.BdDetailDataWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.ReportData;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import java.util.LinkedHashMap;
import java.util.List;

public class EBikeInformationReportDataGenerator {
   protected void createEBikeInformationForReport(ReportData reportData, BdDetailDataWrapper dataWrapper, RoleType currentRole, Boolean isCustomerReport) {
      List<BdDetail<?>> bdDetailList = dataWrapper.getBdDetailsList(null, currentRole, isCustomerReport).getFirst();
      LinkedHashMap<String, String> eBikeInformationsMap = new LinkedHashMap<>();
      bdDetailList.forEach(bdDetail -> {
         if (bdDetail.getVisible()) {
            eBikeInformationsMap.put(bdDetail.keyProperty().getValue(), bdDetail.getDisplayValue());
         }
      });
      reportData.setEBikeInformationsMap(eBikeInformationsMap);
   }
}
