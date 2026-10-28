/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.common.service

import com.google.inject.AbstractModule
import com.google.inject.name.Names
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.javafx.JavaFx

class CoroutinesUiModule: AbstractModule() {

  override fun configure() {
    super.configure()

    bind(CoroutineDispatcher::class.java)
      .annotatedWith(Names.named(CoroutineUiBindings.DP_JAVAFX))
      .toInstance(Dispatchers.JavaFx)
  }

}
