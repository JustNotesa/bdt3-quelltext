/*
 *  Copyright 2021 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model

import com.bosch.ebike.bes3.messagebus.BleConnectionStateEnumType.BleConnectionStateEnum
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BleDeviceIdentifier
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.CanDeviceIdentifier
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTest
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestId
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestsServiceAddress
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.DeviceIdentifierFactory
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.SetProductNameParams
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty
import com.bosch.ebike.diagnostic.bdp.ui.service.productname.DiagnosableProductNameProvider
import com.bosch.ebike.diagnostic.bdp.ui.service.productname.ProductNameService
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils
import com.google.inject.Inject
import com.google.inject.assistedinject.Assisted
import javafx.beans.binding.Bindings
import javafx.beans.property.BooleanProperty
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleBooleanProperty
import javafx.beans.property.SimpleObjectProperty
import javafx.beans.property.SimpleStringProperty
import javafx.beans.property.StringProperty
import javafx.beans.value.ObservableStringValue
import org.apache.commons.lang3.StringUtils
import org.slf4j.LoggerFactory
import java.util.Objects

/**
 * Model class for an actuator test.
 */
@OptIn(ExperimentalUnsignedTypes::class)
class ActuatorTestModel @Inject private constructor(
  @Assisted val testTypeVariant: TestTileProperty.TestTypeVariant,
  @Assisted val actuatorTest: ActuatorTest,
  private val mixin: ParticipantMixin,
  private val deviceIdentifierFactory: DeviceIdentifierFactory,
  diagnosableProductNameProvider: DiagnosableProductNameProvider,
  propertiesFactory: BdPropertiesFactory,
) {
  val testStatusProperty: ObjectProperty<ComponentTestState> = SimpleObjectProperty(ComponentTestState.NOT_YET_TESTED)
  private val testStatusText: StringProperty = SimpleStringProperty()
  val isComponentConnectedProperty: BooleanProperty = SimpleBooleanProperty()
  private val productNameObservable: StringProperty = SimpleStringProperty("")
  private val productNameService: ProductNameService?
  private val sharedPropertiesTexts: TxtProperties

  interface Provider {
    operator fun get(testTypeVariant: TestTileProperty.TestTypeVariant?, actuatorTest: ActuatorTest): ActuatorTestModel
  }

  init {
    sharedPropertiesTexts = propertiesFactory.createTextProperties(TxtProperties::class.java)
    productNameService = diagnosableProductNameProvider[getDiagnosableDevice()]
    startSubscriptions()
  }

  val testTypeVariantName: String
    get() = testTypeVariant.name
  val typeVariant: TypeVariant.TYPE_VARIANT?
    get() = actuatorTest.typeVariant
  val actuatorTestId: ActuatorTestId
    get() = actuatorTest.id

  override fun equals(other: Any?): Boolean {
    if (this === other) {
      return true
    }
    if (other == null || javaClass != other.javaClass) {
      return false
    }
    val actuatorTestModel = other as ActuatorTestModel
    return testTypeVariant == actuatorTestModel.testTypeVariant && testStatusProperty.get() == actuatorTestModel.testStatusProperty.get()
  }

  override fun hashCode(): Int {
    return Objects.hash(testTypeVariant, testStatusProperty.get())
  }

  val isTestFailed: Boolean
    get() = testStatusProperty.get() == ComponentTestState.TEST_FAILED
  val isTestSuccessful: Boolean
    get() = testStatusProperty.get() == ComponentTestState.TEST_SUCCESSFUL
  val isTestRunning: Boolean
    get() = testStatusProperty.get() == ComponentTestState.TEST_RUNNING
  val isNotYetTested: Boolean
    get() = testStatusProperty.get() == ComponentTestState.NOT_YET_TESTED

  fun testStatusTextProperty(): StringProperty {
    return testStatusText
  }

  enum class ComponentTestState {
    NOT_YET_TESTED, TEST_SUCCESSFUL, TEST_FAILED, TEST_RUNNING
  }

  val deviceId: DeviceIdentifier?
    get() = actuatorTest.deviceId

  private val bus: Bus
    get() = mixin.bus

  fun getDiagnosableDevice(): Diagnosable? {
    val deviceId = deviceId
    return when (deviceId) {
      is CanDeviceIdentifier -> {
        val diagnosable: Diagnosable = deviceId.diagnosable
        // stored diagnosables with ids, such as batteries and ble devices, have to be resolved again in order to
        // read their values from bus
        when (diagnosable) {
          is Components.Battery -> {
            val batteries = listOf(Components.Battery(diagnosable.id), Components.Battery(1 - diagnosable.id))
            val result = batteries.find { deviceIdentifierFactory.createDeviceIdentifier(it) == deviceId }
            if (result == null) {
              LOGGER.error("No battery matches device {}", deviceId)
            }
            result
          }

          else -> diagnosable
        }
      }

      is BleDeviceIdentifier -> {
        val bleDevices = bus.read(Components.RemoteControl.DataPoints.BleDevices) ?: listOf()
        val matchingDevices = bleDevices.filter { bleDevice ->
          deviceIdentifierFactory.createDeviceIdentifier(bleDevice) == deviceId
        }
        if (matchingDevices.isEmpty()) {
          LOGGER.warn("No matching bleDevice found for {}", deviceId)
        } else if (matchingDevices.size > 1) {
          LOGGER.warn("Ambiguous bleDevices found for {}", deviceId)
        } else {
          return matchingDevices[0]
        }
        return null
      }

      else -> {
        null
      }
    }
  }

  fun isComponentConnected(): Boolean {
    return isComponentConnectedProperty.get()
  }

  fun productNameObservable(): ObservableStringValue {
    return productNameObservable
  }

  private fun startSubscriptions() {
    when (val diagnosableDevice = getDiagnosableDevice()) {
      is Component -> {
        subscribeConnectionStateForComponent(diagnosableDevice)
      }

      is BleDevice -> {
        subscribeConnectionStateForBleDevice(diagnosableDevice)
      }

      null -> {
        LOGGER.error("Diagnosable is null")
        isComponentConnectedProperty.set(false)
      }

      else -> {
        LOGGER.error("Unexpected diagnosable {}", diagnosableDevice)
        isComponentConnectedProperty.set(false)
      }
    }
    productNameObservable.addListener { _, _, nv ->
      propagateProductNameToDomain(nv)
    }
    if (productNameService != null) {
      productNameService.startSubscriptions()
      productNameObservable.bind(Bindings
        .`when`(isComponentConnectedProperty)
        .then(productNameService.productName())
        .otherwise(sharedPropertiesTexts.unknownName()))
    }
  }

  private fun subscribeConnectionStateForBleDevice(boschBleDevice: BleDevice) {
    mixin.subscribeToDataPointAndRead(boschBleDevice.DataPoints.ConnectionState) { bleConnectedState ->
      isComponentConnectedProperty.set(BleConnectionStateEnum.BLE_CONNECTED == bleConnectedState)
    }
  }

  private fun subscribeConnectionStateForComponent(component: Component) {
    mixin.subscribeToDataPointAndRead(component.DataPoints.ComponentConnectedAndFullyReadOut) { connectedAndReadOut ->
      if (connectedAndReadOut != true) {
        isComponentConnectedProperty.set(false)
      } else {
        // when a component is connected we need to check the serial number
        when (val deviceId = deviceId) {
          is CanDeviceIdentifier -> {
            val serialNumber = bus.read(component.DataPoints.SerialNumber)
            if (deviceId.serialNumber == serialNumber) {
              isComponentConnectedProperty.set(true)
            }
          }

          else -> {
            // device id cannot be checked --> fallback case
            isComponentConnectedProperty.set(true)
          }
        }
      }
    }
  }

  fun stopSubscriptions() {
    mixin.allOpenSubscriptions.forEach { mixin.unsubscribeAll(it) }
    productNameService?.stopSubscriptions()
  }

  private fun propagateProductNameToDomain(productName: String?) {
    if (StringUtils.isNotBlank(productName)) {
      val testId = actuatorTestId
      val deviceId = deviceId
      val params = SetProductNameParams(testId, productName, deviceId)
      bus.rpcSync(ComponentTestsServiceAddress.Methods.SetProductName, params).observeLeft(EitherUtils.log(LOGGER))
    }
  }

  companion object {
    private val LOGGER = LoggerFactory.getLogger(ActuatorTestModel::class.java)
  }
}
