/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.customer

import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportJsonGenerator
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.Report

class CustomerCapacityReportJsonGenerator: AbstractCapacityReportJsonGenerator<CustomerCapacityReportUiData>() {
  override fun generateReport(reportData: CustomerCapacityReportUiData): Report {
    val report = generateBaseReport(reportData)

    report.addContent(
      generateDealerAndCustomerAddressTableContent(reportData.dealerInformation, reportData.customerInformation, true,
        true))

    reportData.bbpComponentReportData?.let {
      report.addContent(generateComponentContent(it))
    }

    reportData.capacityTestResultReportData?.let {
      report.addContent(generateCapacityTestContent(it))
    }

    return report
  }
}