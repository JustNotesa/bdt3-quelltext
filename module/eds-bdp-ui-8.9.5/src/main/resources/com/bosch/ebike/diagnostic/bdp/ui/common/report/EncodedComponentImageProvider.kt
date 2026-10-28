/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.common.report

import com.bosch.ebike.diagnostic.common.common.data.TypeVariant
import com.bosch.ebike.diagnostic.bdp.ui.common.util.BdSwingFXUtils
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties
import javax.inject.Inject

class EncodedComponentImageProvider @Inject private constructor(
  private val sharedProperties: SharedProperties,
  private val bdSwingFXUtils: BdSwingFXUtils,
  private val pngImageConverter: PngImageConverter,
) {
  fun typeVariantToEncodedImage(typeVariant: TypeVariant.TYPE_VARIANT): String? {
    val componentImage = sharedProperties.typeVariantToIcon(typeVariant)
    return pngImageConverter.createBase64String(bdSwingFXUtils.fromFXImage(componentImage, null))
  }
}