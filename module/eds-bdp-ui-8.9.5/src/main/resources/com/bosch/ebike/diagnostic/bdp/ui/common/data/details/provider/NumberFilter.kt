/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider

class NumberFilter {
  /**
   * Filter that maps negative input as [FilterResult.NOT_AVAILABLE], otherwise [FilterResult.PASSED].
   */
  fun <N: Number> getNegativeFilter(): (N?) -> FilterResult = {
    if (it == null || it.toDouble() < 0) FilterResult.NOT_AVAILABLE
    else FilterResult.PASSED
  }
}