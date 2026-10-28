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
import com.bosch.ebike.diagnostic.common.common.Formatting
import com.bosch.ebike.diagnostic.feature.common.detail.NamedDetailId
import javafx.beans.binding.StringBinding
import java.util.function.Predicate

@Suppress("DEPRECATION")
class BdDetailInfoBuilder<T, S> private constructor(
  private val label: StringBinding,
  private var id: String,
  @Deprecated("Don't use for anything but BES3!") private val dataPoint: DataPoint<T>?,
  private var converter: (T) -> S,
) {
  private var unitHint: UnitHint? = null
  private var idSuffix = BdDetailsIdSuffix.EMPTY
  private var globalStateFilter: (T?) -> FilterResult = { FilterResult.PASSED }
  private var globalStateFilterDependencies = setOf<DataPoint<*>>()
  private var globalVisibilityDependencies = setOf<DataPoint<*>>()
  private var tooltip: StringBinding? = null
  private var tooltipVisibility = Predicate<T?> { false }
  private var visibility = Predicate<T?> { true }
  private var numberFormat = Formatting.AT_MOST_TWO_DECIMALS

  // since S is only used in one field, converter, the following unchecked cast is safe, since we change all usages of S to S1 at once
  // if at one point there would be more than one usage, one would have to change both usages at once in this method
  // i.e. setConverterAndX(Function1<T, S1> converter, Foo<S1> x)
  fun <S1> setConverter(converter: (T) -> S1): BdDetailInfoBuilder<T, S1> {
    @Suppress("UNCHECKED_CAST") val result = this as BdDetailInfoBuilder<T, S1>
    result.converter = converter
    return result
  }

  fun setConverterBinding(converter: (T) -> StringBinding): BdDetailInfoBuilder<T, String> {
    // see above
    @Suppress("UNCHECKED_CAST") val result = this as BdDetailInfoBuilder<T, String>
    result.converter = { converter.invoke(it).get() }
    return result
  }

  fun <S1> chainConverter(newConverter: (S) -> S1): BdDetailInfoBuilder<T, S1> {
    val oldConverter = converter
    // see above
    @Suppress("UNCHECKED_CAST") val result = this as BdDetailInfoBuilder<T, S1>
    result.converter = { newConverter.invoke(oldConverter.invoke(it)) }
    return result
  }

  fun chainConverterBinding(newConverter: (S) -> StringBinding): BdDetailInfoBuilder<T, String> {
    val oldConverter = converter
    // see above
    @Suppress("UNCHECKED_CAST") val result = this as BdDetailInfoBuilder<T, String>
    result.converter = { newConverter.invoke(oldConverter.invoke(it)).get() }
    return result
  }

  fun setUnitHint(unitHint: UnitHint?): BdDetailInfoBuilder<T, S> {
    this.unitHint = unitHint
    return this
  }

  fun setId(id: String): BdDetailInfoBuilder<T, S> {
    this.id = id
    return this
  }

  fun setIdFromDataPoint(dataPoint: DataPoint<*>): BdDetailInfoBuilder<T, S> {
    id = dataPoint.getId()
    return this
  }

  fun setIdFromDetailId(detailId: NamedDetailId): BdDetailInfoBuilder<T, S> {
    id = detailId.getName()
    return this
  }

  fun setIdSuffix(idSuffix: BdDetailsIdSuffix): BdDetailInfoBuilder<T, S> {
    this.idSuffix = idSuffix
    return this
  }

  fun setGlobalStateFilter(globalStateFilter: (T?) -> FilterResult,
                           globalStateFilterDependencies: Set<DataPoint<*>>): BdDetailInfoBuilder<T, S> {
    this.globalStateFilter = globalStateFilter
    this.globalStateFilterDependencies = globalStateFilterDependencies
    return this
  }

  fun setTooltip(tooltip: StringBinding?, visibility: Predicate<T?>): BdDetailInfoBuilder<T, S> {
    this.tooltip = tooltip
    tooltipVisibility = visibility
    return this
  }

  fun setVisibility(visibility: Predicate<T?>,
                    globalVisibilityDependencies: Set<DataPoint<*>>): BdDetailInfoBuilder<T, S> {
    this.visibility = visibility
    this.globalVisibilityDependencies = globalVisibilityDependencies
    return this
  }

  fun setNumberFormat(numberFormat: String): BdDetailInfoBuilder<T, S> {
    this.numberFormat = numberFormat
    return this
  }

  fun build(): BdDetailInfo<T, S> {
    return BdDetailInfo(label, dataPoint, converter, unitHint, id, idSuffix, globalStateFilter, tooltip,
      tooltipVisibility, visibility, globalStateFilterDependencies, numberFormat, globalVisibilityDependencies)
  }

  companion object {
    private fun DataPoint<*>.getId() =
      baseAddress.path.replace("/", "")

    @JvmStatic
    fun <T> simple(label: StringBinding, dataPoint: DataPoint<T>): BdDetailInfo<T, T> {
      return BdDetailInfoBuilder(label, dataPoint.getId(), dataPoint) { it }.build()
    }

    @JvmStatic
    fun <T> create(label: StringBinding, dataPoint: DataPoint<T>?): BdDetailInfoBuilder<T, T> {
      return BdDetailInfoBuilder(label, dataPoint?.getId() ?: "", dataPoint) { it }
    }

    @JvmStatic
    fun <T> create(label: StringBinding): BdDetailInfoBuilder<T, T> {
      return create(label, null)
    }

    fun <T, S> create(label: StringBinding,
                      builder: BdDetailInfoBuilder<T, T>.() -> BdDetailInfoBuilder<T, S>
    ): BdDetailInfo<T, S> =
      builder(create(label)).build()
  }
}