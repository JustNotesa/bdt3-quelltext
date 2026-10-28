package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended

import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase
import javafx.beans.binding.StringBinding

data class GuaranteeResultReportUiData(var labelGuaranteeAssessmentTitle: String, var labelManufacturingDate: String,
  var manufacturingDate: String?, var labelPurchaseDate: String, var purchaseDate: String?,
  var labelBatteryUsage: String, var batteryUsage: String?, var labelGuaranteeAssessment: String,
  var guaranteeAssessment: Pair<StringBinding, BdCalloutBase.CalloutType>, var labelCapacityTestAssessment: String,
  var capacityTestAssessment: Pair<StringBinding, BdCalloutBase.CalloutType>)