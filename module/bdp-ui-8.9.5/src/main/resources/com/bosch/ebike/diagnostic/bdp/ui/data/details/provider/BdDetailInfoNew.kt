/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.data.details.provider

import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailsIdSuffix
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId
import javafx.beans.binding.StringBinding

class BdDetailInfoNew<T, S> internal constructor(
  val detailId: DiagnosticDetailId<*>,
  val label: StringBinding,
  val value: T?,
  /**
   * only called for non-null values
   */
  val converter: (T) -> S,
  val unitHint: UnitHint?,
  /**
   * the NodeID for the resulting BdDetail
   */
  val id: String,
  val idSuffix: BdDetailsIdSuffix,
  /**
   * How to format numbers, as BdFormatter accepts it.
   */
  val numberFormat: String,
) {}