/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.savedservices

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import com.google.inject.Inject
import javafx.beans.binding.Bindings
import javafx.beans.binding.StringBinding
import javafx.beans.property.BooleanProperty
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleBooleanProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.plus
import java.time.format.FormatStyle

class SavedServicesModel @Inject private constructor(private val permissionsService: PermissionsService,
  private val bus: Bus, private val formatter: BdFormatter): BdModel() {
  val mayDeleteServiceBookEntry: BooleanProperty = SimpleBooleanProperty(true)
  val isLoggedIn: BooleanProperty = SimpleBooleanProperty(true)
  val deactivatedServiceBookEntriesNextDeletionDate: ObjectProperty<StringBinding> = SimpleObjectProperty<StringBinding>()

  override fun startSubscriptions() {
    super.startSubscriptions()

    mayDeleteServiceBookEntry.value = true
    permissionsService
      .hasPermission(Permission.SERVICE_DIGITAL_SERVICE_BOOK_DELETE)
      .onEach { mayDeleteServiceBookEntry.value = it }
      .launchIn(scope + javaFx)

    bus.busFlow(UserAddress.DataPoints.IsLoggedIn).onEach { isLoggedIn.value = it }.launchIn(scope + javaFx)
    bus.busFlow(ServiceBookAddress.DataPoints.DeactivatedEntriesOfCurrentBike).onEach {
      deactivatedServiceBookEntriesNextDeletionDate.set(if ((it != null) && (it.number != null) && (0 < it.number!!)) {
        if (it.nextDeletionTime != null) {
          formatter.localizeDate(it.nextDeletionTime!!.toZonedDateTime(), FormatStyle.MEDIUM)
        } else {
          Bindings.createStringBinding({ "?" })
        }
      } else {
        null
      })
    }.launchIn(scope + javaFx)
  }
}