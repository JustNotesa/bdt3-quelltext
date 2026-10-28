/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata

/**
 * Representing the details of an error item of a component.
 */
data class ErrorCodeData(val code: String, val title: String, val description: String,
  var additionalData: String? = null)