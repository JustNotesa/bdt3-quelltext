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

import com.bosch.ebike.diagnostic.common.service.AbstractService
import com.bosch.ebike.diagnostic.common.service.IService
import com.google.inject.Inject
import com.google.inject.name.Named
import kotlinx.coroutines.CoroutineDispatcher

abstract class AbstractUiService(dependencies: List<IService> = listOf()): AbstractService(dependencies) {

  @Inject
  @Named(CoroutineUiBindings.DP_JAVAFX)
  protected lateinit var javaFx: CoroutineDispatcher
    private set

}