/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter

import com.bosch.ebike.diagnostic.common.common.data.TypeVariant
import com.bosch.ebike.diagnostic.base.domain.framework.util.SpecialStateUtils
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.ComponentTileTexts
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ComponentReportData
import com.bosch.ebike.diagnostic.bdp.ui.common.util.BdSwingFXUtils
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.ComponentStateTextWrapper
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoNew
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailVisibilityDefinition
import com.bosch.ebike.diagnostic.bdp.ui.view.common.details.formatter.HardwareDetailFormatterNew
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.formatter.DiagnosticDetailFormatterListNew
import com.bosch.ebike.diagnostic.bdp.ui.view.report.PngChartConverter
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName
import com.bosch.ebike.diagnostic.domain.reports.ReportData
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail
import javax.inject.Inject

@ExperimentalUnsignedTypes
class ReportsValuesFormatter @Inject private constructor(
  private val hardwareDetailFormatter: HardwareDetailFormatterNew,
  private val errorCodesFormatter: ReportsErrorCodesFormatter,
  private val detailList: DiagnosticDetailFormatterListNew,
  private val sharedProperties: SharedProperties,
  private val bdSwingFXUtils: BdSwingFXUtils,
  private val pngChartConverter: PngChartConverter,
  private val settings: Settings,
  propertiesFactory: BdPropertiesFactory,
) {
  private var componentTileTexts: ComponentTileTexts = propertiesFactory.createTextProperties(
    ComponentTileTexts::class.java)

  fun getComponentReportData(reportData: ReportData, isCustomerReport: Boolean,
    context: Context): List<ComponentReportData> {
    val result = mutableListOf<ComponentReportData>()

    val componentStateTextWrapper = ComponentStateTextWrapper(componentTileTexts)
    reportData.componentDataList.forEach {

      // component name
      val productName = (it.productName as? ProductName.Given)?.name ?: ""
      val typeVariantName = getTypeVariantName(it.typeVariant, productName.isNotBlank())
      val componentName = "$typeVariantName $productName".trim()
      val componentReportData = ComponentReportData(componentName)

      // component data
      if (it.connected) {
        componentReportData.componentDataMap.putAll(
          formatDetailList(it.contentList.stream().flatMap { group -> group.details.stream() }.toList(),
            reportData.dependencyList, isCustomerReport, context))
      }

      // component image
      val typeVariant = it.typeVariant
      val componentImage = sharedProperties.typeVariantToIcon(typeVariant)
      componentReportData.encodedComponentImage = pngChartConverter.createBase64String(
        bdSwingFXUtils.fromFXImage(componentImage, null))

      // update available
      componentReportData.updateAvailable = if (it.updateAvailable) componentTileTexts.updates().get() else ""

      // special state
      val worstComponentState = SpecialStateUtils.getWorstComponentState(it.runtimeStates)
      var componentStateText = ""
      if (worstComponentState != null) {
        val componentStateTextBinding = componentStateTextWrapper.stateToTextBinding(worstComponentState)
        if (componentStateTextBinding != null) {
          componentStateText = componentStateTextBinding.get()
        }
      }
      componentReportData.specialState = componentStateText

      // error codes
      componentReportData.errorCodeReportData = errorCodesFormatter.createErrorCodeData(it.issues, isCustomerReport,
        context)

      result.add(componentReportData)
    }

    return result
  }

  private fun getTypeVariantName(typeVariant: TypeVariant.TYPE_VARIANT, hasProductName: Boolean): String {
    return if (hasProductName && typeVariant == TypeVariant.TYPE_VARIANT.BOSCH_BLE_DEVICE_UNKNOWN) {
      ""
    } else {
      sharedProperties.typeToProperty(typeVariant).get()
    }
  }

  fun getEBikeInformationMap(data: ReportData, isCustomerReport: Boolean, context: Context): Map<String, String> {
    val eBikeInformationMap = LinkedHashMap<String, String>()
    eBikeInformationMap.putAll(formatDetailList(data.systemDataList, data.dependencyList, isCustomerReport, context))
    return eBikeInformationMap
  }

  private fun formatDetailList(details: List<DiagnosticDetail<*>>, dependencies: List<DiagnosticDetail<*>>,
    isCustomerReport: Boolean, context: Context): List<Pair<String, String>> {
    return details
      .stream()
      .filter { BdDetailVisibilityDefinition.isDetailVisible(it.detail, details, isCustomerReport, context, settings) }
      .map { detailList.getDetailInfo(it) }
      .map { formatDetail(it, details, dependencies) }
      .toList()
  }

  private fun <T> formatDetail(detailInfo: BdDetailInfoNew<T, *>, details: List<DiagnosticDetail<*>>,
    dependencies: List<DiagnosticDetail<*>>): Pair<String, String> {
    val labelText = hardwareDetailFormatter.getDescription(detailInfo)
    val formattedValue = hardwareDetailFormatter.formatDetailInfo(detailInfo, details, dependencies)
    return Pair(labelText, formattedValue)
  }
}