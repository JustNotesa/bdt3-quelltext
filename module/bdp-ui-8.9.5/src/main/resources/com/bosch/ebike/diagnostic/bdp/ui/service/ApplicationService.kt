/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.service

import com.bosch.ebike.diagnostic.common.service.AbstractService
import com.google.inject.Singleton

/**
 * Empty service that is initialized only after the main application is up. Can be used as a dependency of UI services
 * to guarantee UI availability to show popups for example.
 */
@Singleton
class ApplicationService: AbstractService(listOf()) {
  override fun doInit() {
    // nothing to do
  }
}