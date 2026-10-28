/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing

import com.google.common.base.Strings
import org.slf4j.LoggerFactory
import java.math.BigInteger
import java.security.MessageDigest
import java.security.NoSuchAlgorithmException

object ServiceCaseChecksumCalculator {

  internal val LOGGER = LoggerFactory.getLogger(ServiceCaseChecksumCalculator::class.java)

  /*
   * uuid|performed on date |with battery serial_no|this measurement result
   * measuredData < 0 indicates no measurement data
   */
  @JvmStatic
  fun calculateChecksum(boschUUID: String?, metaCreationDate: Long, serialNumber: String?, measuredData: Int): String? {
    if (Strings.isNullOrEmpty(boschUUID) || Strings.isNullOrEmpty(serialNumber) || measuredData < 0) {
      LOGGER.error("Can't calculate service case checksum")
      return null
    }
    val sb = StringBuilder()
    val textToHash = sb.append(boschUUID).append(metaCreationDate).append(serialNumber).append(measuredData).toString()
    return try {
      val md = MessageDigest.getInstance("SHA-256")
      BigInteger(1, md.digest(textToHash.toByteArray())).toString(16)
    } catch (noSuchAlgorithmException: NoSuchAlgorithmException) {
      LOGGER.error("Exception occurred! ", noSuchAlgorithmException)
      null
    }
  }
}