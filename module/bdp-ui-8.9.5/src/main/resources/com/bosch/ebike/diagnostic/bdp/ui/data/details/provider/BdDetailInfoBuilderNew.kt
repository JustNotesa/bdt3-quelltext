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
import com.bosch.ebike.diagnostic.common.common.Formatting
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId
import javafx.beans.binding.StringBinding

@ExperimentalUnsignedTypes
class BdDetailInfoBuilderNew<T, S> private constructor(
  private val detailId: DiagnosticDetailId<*>,
  private val label: StringBinding,
  private val value: T?,
  private var converter: (T) -> S,
) {
  private var unitHint: UnitHint? = null
  private var id = detailId.getName()
  private var idSuffix = BdDetailsIdSuffix.EMPTY
  private var numberFormat = Formatting.AT_MOST_TWO_DECIMALS

  // since S is only used in one field, converter, the following unchecked cast is safe, since we change all usages of S to S1 at once
  // if at one point there would be more than one usage, one would have to change both usages at once in this method
  // i.e. setConverterAndX(Function1<T, S1> converter, Foo<S1> x)
  fun <S1> setConverter(converter: (T) -> S1): BdDetailInfoBuilderNew<T, S1> {
    @Suppress("UNCHECKED_CAST") val result = this as BdDetailInfoBuilderNew<T, S1>
    result.converter = converter
    return result
  }

  fun setConverterBinding(converter: (T) -> StringBinding): BdDetailInfoBuilderNew<T, String> {
    // see above
    @Suppress("UNCHECKED_CAST") val result = this as BdDetailInfoBuilderNew<T, String>
    result.converter = { converter.invoke(it).get() }
    return result
  }

  fun <S1> chainConverter(newConverter: (S) -> S1): BdDetailInfoBuilderNew<T, S1> {
    val oldConverter = converter
    // see above
    @Suppress("UNCHECKED_CAST") val result = this as BdDetailInfoBuilderNew<T, S1>
    result.converter = { newConverter.invoke(oldConverter.invoke(it)) }
    return result
  }

  fun chainConverterBinding(newConverter: (S) -> StringBinding): BdDetailInfoBuilderNew<T, String> {
    val oldConverter = converter
    // see above
    @Suppress("UNCHECKED_CAST") val result = this as BdDetailInfoBuilderNew<T, String>
    result.converter = { newConverter.invoke(oldConverter.invoke(it)).get() }
    return result
  }

  fun setUnitHint(unitHint: UnitHint?): BdDetailInfoBuilderNew<T, S> {
    this.unitHint = unitHint
    return this
  }

  fun setId(id: String): BdDetailInfoBuilderNew<T, S> {
    this.id = id
    return this
  }

  fun setIdSuffix(idSuffix: BdDetailsIdSuffix): BdDetailInfoBuilderNew<T, S> {
    this.idSuffix = idSuffix
    return this
  }

  fun setNumberFormat(numberFormat: String): BdDetailInfoBuilderNew<T, S> {
    this.numberFormat = numberFormat
    return this
  }

  fun build(): BdDetailInfoNew<T, S> {
    return BdDetailInfoNew(detailId, label, value, converter, unitHint, id, idSuffix, numberFormat)
  }

  companion object {
    @JvmStatic
    fun <T> simple(detailId: DiagnosticDetailId<*>, label: StringBinding, value: T?): BdDetailInfoNew<T, T> {
      return BdDetailInfoBuilderNew(detailId, label, value) { it }.build()
    }

    @JvmStatic
    fun <T> create(detailId: DiagnosticDetailId<*>, label: StringBinding, value: T?): BdDetailInfoBuilderNew<T, T> {
      return BdDetailInfoBuilderNew(detailId, label, value) { it }
    }

    fun <T, S> create(detailId: DiagnosticDetailId<*>, label: StringBinding, value: T?,
      builder: BdDetailInfoBuilderNew<T, T>.() -> BdDetailInfoBuilderNew<T, S>): BdDetailInfoNew<T, S> =
      builder(create(detailId, label, value)).build()

  }
}