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
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewTexts
import com.google.inject.Inject
import javafx.beans.binding.StringBinding

class GuaranteeResultToTextMapper @Inject constructor(propertiesFactory: BdPropertiesFactory):
  (Boolean?) -> Pair<StringBinding, BdCalloutBase.CalloutType> {

  private var bctOverviewTexts: BctOverviewTexts

  init {
    bctOverviewTexts = propertiesFactory.createTextProperties(BctOverviewTexts::class.java)
  }

  override fun invoke(isInGuarantee: Boolean?): Pair<StringBinding, BdCalloutBase.CalloutType> {
    return if (isInGuarantee == null) {
      bctOverviewTexts.noBatteryData() to BdCalloutBase.CalloutType.WARNING
    } else if (isInGuarantee) {
      bctOverviewTexts.guaranteeAssessmentSuccess() to BdCalloutBase.CalloutType.SUCCESS
    } else {
      bctOverviewTexts.guaranteeAssessmentFailure() to BdCalloutBase.CalloutType.ERROR
    }
  }
}