/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.bct.view

import com.google.inject.Inject

/**
 * Simple aggregator delegating to corresponding mappers.
 */
class BctDomainElementMapper @Inject constructor(val nameMapper: BctDomainElementToNameMapper,
  val imageMapper: BctDomainElementToImageMapper,
  val bctActionStringBindingMapper: BctActionToBctActionStringBindingMapper)