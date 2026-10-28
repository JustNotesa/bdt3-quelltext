/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider

import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.UnitHint
import com.bosch.ebike.diagnostic.common.bus.DataPoint
import javafx.beans.binding.StringBinding
import java.util.Collections
import java.util.function.Predicate

class BdDetailInfo<T, S> internal constructor(
    val label: StringBinding,
    @Deprecated("Don't use for anything but BES3!") val dataPoint: DataPoint<T>?,
    /**
   * only called for non-null values
   */
  val converter: (T) -> S,
    val unitHint: UnitHint?,
    /**
   * the NodeID for the resulting BdDetail
   */
  val id: String,
    /**
   * use BdDetailsIdSuffix.EMPTY if you don't need a specific suffix
   */
  val idSuffix: BdDetailsIdSuffix,
    /**
   * will be called for new values. If returns false, value is not converted or shown, but "-" is shown.
   * must be able to test value = null.
   */
  val globalStateFilter: (T?) -> FilterResult,
    val tooltip: StringBinding?,
    val tooltipVisibility: Predicate<T?>,
    /**
   * must be able to test value = null.
   */
  val visibility: Predicate<T?>,
    globalStateFilterDependencies: Set<DataPoint<*>>,
    /**
   * How to format numbers, as BdFormatter accepts it.
   */
  val numberFormat: String,
    globalVisibilityDependencies: Set<DataPoint<*>>,
) {

  val globalStateFilterDependencies: Set<DataPoint<*>>

  val globalVisibilityDependencies: Set<DataPoint<*>>

  init {
    this.globalStateFilterDependencies = Collections.unmodifiableSet(HashSet(globalStateFilterDependencies))
    this.globalVisibilityDependencies = Collections.unmodifiableSet(HashSet(globalVisibilityDependencies))
  }
}