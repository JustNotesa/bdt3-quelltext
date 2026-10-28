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

import org.slf4j.Logger
import org.slf4j.LoggerFactory
import java.awt.image.BufferedImage
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.util.Base64
import javax.imageio.ImageIO

open class PngImageConverterImpl: PngImageConverter {
  val logger: Logger = LoggerFactory.getLogger(PngImageConverterImpl::class.java)

  /**
   * returns a ready-to-use html representation of the interned image.
   */
  override fun createBase64String(image: BufferedImage?): String? {
    var encodedImageString: String? = null
    val outputStream = ByteArrayOutputStream()
    try {
      ImageIO.write(image, "PNG", outputStream)
      val res = outputStream.toByteArray()
      encodedImageString = "data:image/png;base64," + Base64.getEncoder().encodeToString(res)
      outputStream.close()
    } catch (ioException: IOException) {
      logger.error(ioException.message)
    }
    return encodedImageString
  }
}