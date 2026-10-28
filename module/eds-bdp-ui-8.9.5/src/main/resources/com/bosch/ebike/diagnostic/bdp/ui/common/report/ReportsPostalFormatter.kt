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

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem
import com.bosch.ebike.diagnostic.base.domain.framework.util.BdFiles
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.PostalInformationReportData
import com.bosch.ebike.diagnostic.bdp.ui.common.util.BdSwingFXUtils
import com.bosch.ebike.diagnostic.bdp.ui.common.util.ImageFactory
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.common.common.ErrorResult
import javafx.scene.image.Image
import org.slf4j.LoggerFactory
import java.net.MalformedURLException
import java.nio.file.LinkOption
import java.nio.file.Path
import javax.inject.Inject

@ExperimentalUnsignedTypes
class ReportsPostalFormatter @Inject private constructor(
  private val bdSwingFXUtils: BdSwingFXUtils,
  private val pngImageConverter: PngImageConverter,
  private val postalInformationReportCollector: PostalInformationReportCollector,
  private val bdFiles: BdFiles,
  private val imageFactory: ImageFactory,
  private val mixin: UiParticipantMixin, // TODO: needed for bus access, remove if possible

) {
  companion object {
    // estimated on 300 dpi print resolution
    private const val LOGO_IMAGE_WIDTH_PX = 300
    private const val LOGO_IMAGE_HEIGHT_PX = 300
  }

  private val logger = LoggerFactory.getLogger(ReportsPostalFormatter::class.java)

  fun addCustomerData(reportData: PostalInformationReportData) {
    return postalInformationReportCollector.addCustomerData(reportData)
  }

  fun addDealerInformation(reportData: PostalInformationReportData, isIbd: Boolean) {
    postalInformationReportCollector.setHeader(reportData, isIbd)
    postalInformationReportCollector.setContactInfoLabels(reportData)
    if (isIbd) { // only IBDs have a profile with address and logo
      postalInformationReportCollector.setDealerProfileAndAddress(reportData)

      val companyLogoImage: Image? = loadCompanyLogoImage()
      if (companyLogoImage != null) {
        reportData.image = pngImageConverter.createBase64String(bdSwingFXUtils.fromFXImage(companyLogoImage, null))
      } else {
        reportData.image = null
      }
    } else {
      logger.debug("Do not fill in values as use is not IBD")
    }
  }

  private fun loadCompanyLogoImage(): Image? {
    var path: Path? = null
    mixin.bus.rpcSync(Filesystem.Methods.IbdLogo).handle({ errorResult: ErrorResult ->
      logger.warn("Failed to receive location of company logo: '{}'", errorResult)
    }, { path = it })

    var image: Image? = null
    if (path != null && bdFiles.exists(path, LinkOption.NOFOLLOW_LINKS)) {
      try {
        logger.debug("Load company logo from '{}'", path)
        image = imageFactory.create(path!!.toUri().toURL().toString(), LOGO_IMAGE_WIDTH_PX.toDouble(),
          LOGO_IMAGE_HEIGHT_PX.toDouble(), true, false)
      } catch (ex: MalformedURLException) {
        logger.warn("Loading Logo failed.", ex)
      }
    }
    return image
  }
}