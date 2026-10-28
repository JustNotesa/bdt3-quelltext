package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended

import com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.TestResultAssessment
import com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api.BatteryUsage

data class GuaranteeResultReportCumulatedData(
  var manufacturingDate: String?,
  var purchaseDate: String?,
  var batteryUsage: BatteryUsage?,
  var guaranteeAssessment: Boolean,
  var capacityAssessment: TestResultAssessment,
)