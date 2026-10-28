/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist

import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategory
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategoryName
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategoryType
import com.google.inject.Inject
import javafx.beans.binding.Bindings
import javafx.beans.value.ObservableStringValue

class InspectionCategoryModelFactory @Inject constructor(
  propertiesFactory: BdPropertiesFactory,
  private val sharedProperties: SharedProperties,
) {
  companion object {
    private val DEFAULT_TEXT = Bindings.createStringBinding({ "" })
  }

  private val inspectionCategoryTexts: InspectionCategoryTexts


  init {
    inspectionCategoryTexts = propertiesFactory.createTextProperties(InspectionCategoryTexts::class.java)
  }

  fun createInstanceFor(inspectionCategory: InspectionCategory): InspectionCategoryModel {
    if (inspectionCategory.type === InspectionCategoryType.MISC) {
      return InspectionCategoryModel(inspectionCategory, null, getTextForInspectionCategory(inspectionCategory))
    }
    val image = sharedProperties.typeVariantToIcon(inspectionCategory.typeVariant)
    return InspectionCategoryModel(inspectionCategory, image, getTextForInspectionCategory(inspectionCategory))
  }

  fun createInstanceFor(type: InspectionCategoryType, typeVariant: TYPE_VARIANT?,
    serialNumber: String?): InspectionCategoryModel {
    val category = InspectionCategory(type, typeVariant, serialNumber, InspectionCategoryName.Empty)
    return createInstanceFor(category)
  }

  fun getTextForInspectionCategory(inspectionCategory: InspectionCategory?): ObservableStringValue {
    if (inspectionCategory == null) {
      return DEFAULT_TEXT
    }
    val categoryText = when (inspectionCategory.type) {
      InspectionCategoryType.HEAD_UNIT -> inspectionCategoryTexts.display()
      InspectionCategoryType.BATTERY -> inspectionCategoryTexts.battery()
      InspectionCategoryType.DRIVE_UNIT -> inspectionCategoryTexts.driveUnit()
      InspectionCategoryType.ABS -> inspectionCategoryTexts.abs()
      InspectionCategoryType.BCM -> inspectionCategoryTexts.bcm()
      InspectionCategoryType.MISC -> inspectionCategoryTexts.misc()
      InspectionCategoryType.REMOTE -> inspectionCategoryTexts.remote()
      InspectionCategoryType.REMOTE_BLE -> inspectionCategoryTexts.remote()
      InspectionCategoryType.HEAD_UNIT_BLE -> inspectionCategoryTexts.display()
      else -> DEFAULT_TEXT
    }
    val productName = getTextForProductName(inspectionCategory)
    return Bindings.concat(categoryText, " ", productName)
  }

  private fun getTextForProductName(inspectionCategory: InspectionCategory): String {
    return when (val p = inspectionCategory.categoryName) {
      is InspectionCategoryName.Given -> p.name
      InspectionCategoryName.NotAvailable -> sharedProperties.textProperty.notAvailable().get()
      InspectionCategoryName.UnknownName -> sharedProperties.textProperty.unknownName().get()
      InspectionCategoryName.Empty -> ""
    }
  }
}