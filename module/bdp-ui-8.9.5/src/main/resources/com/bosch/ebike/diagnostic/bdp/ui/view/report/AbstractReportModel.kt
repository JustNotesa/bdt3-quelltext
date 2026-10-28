/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.report

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProfileAddress
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.UserProfileData
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress
import com.bosch.ebike.diagnostic.bdp.ui.common.service.UiFlowUtils.asFlow
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.ReportData
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage
import com.bosch.ebike.diagnostic.common.common.settings.Setting
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.bosch.ebike.diagnostic.common.common.settings.data.UnitSystem
import javafx.beans.property.BooleanProperty
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleBooleanProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext
import java.util.function.Consumer

@ExperimentalUnsignedTypes
abstract class AbstractReportModel<DATA: ReportData> constructor(
  private val languageWrapper: LanguageWrapper,
  private val settings: Settings,
  private val bus: Bus,
): BdModel() {
  private val unitSystemListener = Consumer<UnitSystem> { unitFlow.value = it }
  lateinit var unitFlow: MutableStateFlow<UnitSystem>

  lateinit var languageFlow: Flow<BdLanguage>

  val hasIdConflictProperty: BooleanProperty = SimpleBooleanProperty(false)
  val profileProperty: ObjectProperty<UserProfileData?> = SimpleObjectProperty()

  var reportData: ObjectProperty<DATA?> = SimpleObjectProperty()
  var hasReportPermission: BooleanProperty = SimpleBooleanProperty(true)

  @OptIn(ExperimentalCoroutinesApi::class)
  override fun startSubscriptions() {
    super.startSubscriptions()

    unitFlow = MutableStateFlow(settings[Setting.UnitSystem])
    settings.subscribe(Setting.UnitSystem, unitSystemListener)

    languageFlow = languageWrapper.selectedLanguageProperty().asFlow()

    val idConflictFlow = bus.busFlow(ServiceBookAddress.DataPoints.IdConflict)
    val profileFlow = bus.busFlow(ProfileAddress.DataPoints.Profile)


    idConflictFlow.onEach { withContext(javaFx) { hasIdConflictProperty.value = it } }.launchIn(scope)
    profileFlow.onEach { withContext(javaFx) { profileProperty.value = it } }.launchIn(scope)

  }

  override fun stopSubscriptions() {
    super.stopSubscriptions()

    settings.unsubscribe(Setting.UnitSystem, unitSystemListener)
  }

  fun readOemBikeId(): String? {
    return bus.read(Components.DriveUnit.DataPoints.OemBikeId)
  }
}