/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct

import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.BatteryParticipant
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant
import com.bosch.ebike.diagnostic.base.domain.framework.util.ProductCodeUtils
import org.apache.commons.lang3.StringUtils

class BbpTypeVariantProvider {
  fun getBbpTypeVariant(productCode: String?): TypeVariant.TYPE_VARIANT? {
    return if (StringUtils.isNotBlank(productCode)) {
      val batteries = BatteryParticipant.getBatteryMap()
      val key = ProductCodeUtils.determineKey(productCode, batteries.keys)
      batteries[key]
    } else null
  }
}