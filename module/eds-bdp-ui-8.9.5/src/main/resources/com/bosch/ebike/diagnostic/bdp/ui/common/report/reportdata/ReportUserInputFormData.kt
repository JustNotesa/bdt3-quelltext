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

data class ReportUserInputFormData(
  var name: String? = null,
  var street: String? = null,
  var city: String? = null,
  var telephone: String? = null,
  var email: String? = null,
  var website: String? = null,
  var customerNumber: String? = null,
)