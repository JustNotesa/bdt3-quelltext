/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata

/**
 * Data class with general report header texts.
 */
data class ReportHeaderTexts(val creationDateLabel: String, val creationDate: String, val toolVersionLabel: String,
  val toolVersion: String)