/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee

import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.TestResultAssessment
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewTexts
import com.google.inject.Inject
import javafx.beans.binding.StringBinding

class CapacityTestAssessmentToTextMapper @Inject constructor(propertiesFactory: BdPropertiesFactory):
  (TestResultAssessment) -> Pair<StringBinding, BdCalloutBase.CalloutType> {

  private var bctOverviewTexts: BctOverviewTexts

  init {
    bctOverviewTexts = propertiesFactory.createTextProperties(BctOverviewTexts::class.java)
  }

  override fun invoke(
    capacityTestResultAssessment: TestResultAssessment): Pair<StringBinding, BdCalloutBase.CalloutType> {
    return when (capacityTestResultAssessment) {
      TestResultAssessment.INCOMPLETE_BBP_DATA -> (bctOverviewTexts.noBatteryData() to BdCalloutBase.CalloutType.WARNING)

      TestResultAssessment.NO_CAPACITY_TEST -> (bctOverviewTexts.executeMeasurement() to BdCalloutBase.CalloutType.WARNING)

      TestResultAssessment.CAPACITY_TEST_FAILED -> (bctOverviewTexts.measurementFailedNoAssessmentPossible() to BdCalloutBase.CalloutType.ERROR)

      TestResultAssessment.INCOMPLETE_BBP_DATA_AND_NO_CAPACITY_TEST -> (bctOverviewTexts.incompleteDataAndNoMeasurement() to BdCalloutBase.CalloutType.WARNING)

      TestResultAssessment.OUTSIDE_GUARANTEE -> (bctOverviewTexts.outsideGuarantee() to BdCalloutBase.CalloutType.INFO)

      TestResultAssessment.WITHIN_GUARANTEE_OUTSIDE_SPEC -> (bctOverviewTexts.withinGuaranteeOutsideSpecification() to BdCalloutBase.CalloutType.ERROR)

      TestResultAssessment.WITHIN_GUARANTEE_WITHIN_SPEC -> (bctOverviewTexts.withinGuaranteeWithinSpecification() to BdCalloutBase.CalloutType.SUCCESS)
    }
  }


}