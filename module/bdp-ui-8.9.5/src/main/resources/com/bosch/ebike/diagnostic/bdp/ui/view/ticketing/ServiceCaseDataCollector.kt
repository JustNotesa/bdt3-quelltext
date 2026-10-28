/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProfileAddress
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken
import com.bosch.ebike.diagnostic.bdp.domain.service.servicecase.ServiceCaseAttachmentGenerator
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctMeasurementModel
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.UnitHint
import com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter.ReportsFormatter
import com.bosch.ebike.diagnostic.bdp.ui.view.report.generator.JsonReportGenerator
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage
import com.bosch.ebike.diagnostic.common.common.settings.Setting
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus
import com.bosch.ebike.diagnostic.domain.reports.ReportData
import com.bosch.ebike.diagnostic.domain.reports.ReportService
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context
import com.bosch.ebike.diagnostic.service.GenerationService
import com.google.common.base.Strings
import com.google.inject.Inject
import javafx.beans.property.BooleanProperty
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleBooleanProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import org.slf4j.LoggerFactory
import java.time.Instant

@ExperimentalUnsignedTypes
class ServiceCaseDataCollector @Inject constructor(
  private val bus: Bus,
  private val reportService: ReportService,
  private val reportsFormatter: ReportsFormatter,
  private val jsonGenerator: JsonReportGenerator,
  private val bctMeasurementModel: BctMeasurementModel,
  private val settings: Settings,
  private val generation: GenerationService,
): BdModel() {

  companion object {
    /**
     * Useful to create a JSON-like object with an extra "value" field
     *
     * <code>{ "fieldName": { "value": fieldValue } }</code>
     *
     * instead of a simple key/value pair:
     *
     * <code>{ "fieldName": fieldValue }</code>.
     */
    fun newValueField(fieldName: String, fieldValue: Any?) = Pair(fieldName, mapOf(Pair("value", fieldValue)))

    private val LOGGER = LoggerFactory.getLogger(ServiceCaseDataCollector::class.java)
  }

  val bctBbpDataProperty: ObjectProperty<Map<String, Any>> = SimpleObjectProperty(mapOf())
  val metaDataProperty: ObjectProperty<Map<String, Any>> = SimpleObjectProperty(mapOf())
  private val isBctConnected: BooleanProperty = SimpleBooleanProperty(false)
  private val dealerReportDataProperty: ObjectProperty<ReportData?> = SimpleObjectProperty()

  override fun startSubscriptions() {
    super.startSubscriptions()

    val bctDetailsFlow = bus.busFlow(BctAddress.DataPoints.BctDetails)
    val bctStatusFlow = bus.busFlow(BctAddress.DataPoints.Status).distinctUntilChanged()
    val bctIssuesFlow = bus.busFlow(BctAddress.DataPoints.Issues).distinctUntilChanged()

    val bbpDetailsFlow = bus.busFlow(BctAddress.DataPoints.BbpDetails)
    val bctNumberFlow = bus.busFlow(BctAddress.DataPoints.NumberOfBcts)
    val tokenFlow = bus.busFlow(Authentication.DataPoints.AccessToken)
    val measuredCapacityFlow = bctMeasurementModel.getCappedMeasuredCapacityFlow()


    scope.launch {
      combine(
        combine(bctDetailsFlow, bctStatusFlow, bctIssuesFlow, ::Triple),
        combine(measuredCapacityFlow, bbpDetailsFlow, tokenFlow, ::Triple),
      ) { f1, f2 ->
        val creationDate = Instant.now().epochSecond
        Pair(
          mapBctDetails(f1.first, f1.second, f1.third, f2.first, f2.second, f2.third, creationDate),
          mapMetaData(creationDate),
        )
      }.conflate().onEach {
        bctBbpDataProperty.value = it.first
        metaDataProperty.value = it.second
      }.launchIn(this)
      bctNumberFlow.onEach { isBctConnected.set(it == 1) }.launchIn(this)
      combine(reportService.dealerReportFlow, generation.generation) { reportData, bikeGeneration ->
        when (bikeGeneration) {
          BikeGeneration.BES2, BikeGeneration.BES3 -> reportData
          BikeGeneration.NONE, BikeGeneration.AMBIGUOUS -> null
        }
      }.onEach {
        dealerReportDataProperty.value = it
      }.launchIn(this)
    }
  }


  private fun mapMetaData(creationDate: Long): Map<String, Any> {
    val userMail = bus.read(UserAddress.DataPoints.UserName)

    val userLanguage = settings.get<BdLanguage>(Setting.Language).languageTag

    val userName = determineUserName()

    return mapOf<String, Any>(
      Pair(ServiceCaseAttachmentGenerator.META_DATA_USER_MAIL, userMail ?: ""),
      Pair(ServiceCaseAttachmentGenerator.META_DATA_USER_NAME, userName ?: ""),
      Pair(ServiceCaseAttachmentGenerator.META_DATA_USER_LANGUAGE, userLanguage ?: ""),
      Pair(ServiceCaseAttachmentGenerator.META_DATA_CREATION_DATE, creationDate),
    )
  }

  private fun mapBctDetails(bctDetails: BctDetails?, bctStatusInfo: BctStatusInfo?, bctIssues: List<BctIssue>?,
    measuredCapacity: Int, bbpDetails: BbpDetails?, accessToken: AccessToken?, creationDate: Long): Map<String, Any> {

    val capacityTesterData = mutableMapOf<String, Any>()

    if (isBctConnected.value) {
      capacityTesterData["generation"] = BikeGeneration.BES3.name
      capacityTesterData["bct"] = getBctJsonDetails(bctDetails, bctIssues)
      capacityTesterData["battery1"] = getBbpJsonDetails(bbpDetails)

      capacityTesterData.putAll(mapOf(
        getBbpMeasurementData(bctStatusInfo, measuredCapacity),
        getBbpDischargeData(bctStatusInfo, bbpDetails?.soc),
      ))

      if (bctStatusInfo?.operationStatus == BctOperationStatus.MEASUREMENT_FINISHED && !Strings.isNullOrEmpty(
          bbpDetails?.serialNumber)) {
        val uuid: String? = accessToken?.boschUUID
        val checksum = ServiceCaseChecksumCalculator.calculateChecksum(uuid, creationDate, bbpDetails?.serialNumber,
          measuredCapacity)
        if (checksum != null) {
          capacityTesterData["checksum"] = checksum
        }
      }
    }
    return capacityTesterData
  }

  private fun getBctJsonDetails(bctDetails: BctDetails?, bctIssues: List<BctIssue>?): Map<String, Any> {
    return if (bctDetails == null) {
      mapOf()
    } else {
      mapOf(
        newValueField("partNumber", bctDetails.partNumber),
        newValueField("productCode", bctDetails.productCode),
        newValueField("productName", bctDetails.productName),
        newValueField("serialNumber", bctDetails.serialNumber),
        newValueField("hardwareVersion", bctDetails.hwVersion),
        newValueField("softwareVersion", bctDetails.swVersion),
        getBctIssues(bctIssues),
      )
    }
  }

  private fun getBbpJsonDetails(bbpDetails: BbpDetails?): Map<String, Any> {
    return if (bbpDetails == null) {
      mapOf()
    } else {
      mapOf(
        newValueField("partNumber", bbpDetails.partNumber),
        newValueField("productCode", bbpDetails.productCode),
        newValueField("productName", bbpDetails.productName),
        newValueField("serialNumber", bbpDetails.serialNumber),
        newValueField("hardwareVersion", bbpDetails.hwVersion),
        newValueField("softwareVersion", bbpDetails.swVersion),
        newValueField("bootloaderSoftwareVersion", bbpDetails.bootloaderVersion),
        newValueField("manufacturingDate", bbpDetails.manufacturingDate),
        Pair("nominalCapacity", getBbpNominalCapacity(bbpDetails.nominalCapacity)),
        newValueField("numberOfCumulatedChargeCycles", bbpDetails.fullChargeCycles),
      )
    }
  }

  private fun getBbpNominalCapacity(capacity: Int?): Map<String, Any?> {
    return mapOf(Pair("value", capacity), Pair("unitHint", UnitHint.WATT_HOURS.unitString))
  }

  private fun getBbpMeasurementData(bctStatusInfo: BctStatusInfo?, capacity: Int): Pair<String, Map<String, Any>> {
    val operationStatus = bctStatusInfo?.operationStatus
    return if (BctOperationStatus.MEASUREMENT_STATES.contains(
        operationStatus) && operationStatus != BctOperationStatus.DISCHARGE_RUNNING) {
      Pair("measurementData", mapOf(
        Pair("measuredCapacity", mapOf(Pair("value", capacity), Pair("unitHint", UnitHint.WATT_HOURS.unitString))),
        Pair("result", generateDischargeOrMeasurementResultMap(bctStatusInfo))))
    } else {
      Pair("measurementData", mapOf())
    }
  }

  private fun getBbpDischargeData(bctStatusInfo: BctStatusInfo?, stateOfCharge: Int?): Pair<String, Map<String, Any>> {
    val operationStatus = bctStatusInfo?.operationStatus
    return if (BctOperationStatus.DISCHARGE_STATES.contains(
        operationStatus) && operationStatus != BctOperationStatus.DISCHARGE_RUNNING) {
      Pair("dischargeData", mapOf(Pair("stateOfChargeAfterDischarge",
        mapOf(Pair("value", stateOfCharge), Pair("unitHint", UnitHint.PERCENT.unitString))),
        Pair("result", generateDischargeOrMeasurementResultMap(bctStatusInfo))))
    } else {
      Pair("dischargeData", mapOf())
    }
  }

  private fun generateDischargeOrMeasurementResultMap(bctStatusInfo: BctStatusInfo?): Map<String, String?> {
    val issues = loadBctTestIssues(bctStatusInfo)
    val resultMap = mutableMapOf(Pair("operationStatus", bctStatusInfo?.operationStatus?.name))
    issues.forEach {
      resultMap[it.issueId] = it.description
    }
    return resultMap
  }

  private fun getBctIssues(issues: List<BctIssue>?): Pair<String, Array<Map<String, Any>>> {
    val mappedIssues = issues?.map { issue ->
      mapOf(
        newValueField("issueId", issue.issueId),
        newValueField("numberOfOccurrences", issue.noOccurrences),
        newValueField("lastOccurrence", issue.lastOccurrence),
      )
    }
    return if (mappedIssues == null) Pair("issues", arrayOf())
    else Pair("issues", mappedIssues.toTypedArray())
  }

  private fun loadBctTestIssues(status: BctStatusInfo?): List<BctIssue> {
    return if (status == null) listOf() else bus
      .rpcSync(BctAddress.Methods.MapStatusToBctActionIssues, status)
      .observeLeft(
        EitherUtils.log(LOGGER, "Could not fetch discharge/measurement issues for BCT service case attachment"))
      .orElse(listOf())
  }

  fun getDealerReportJsonString(): String? {
    val dealerReport = dealerReportDataProperty.value
    return if (dealerReport != null) {
      val formattedDealerReport = reportsFormatter.formatDealerReport(dealerReport, Context.IBD)
      jsonGenerator.generateDealerReport(formattedDealerReport)
    } else null
  }

  private fun determineUserName(): String? {
    val userProfileData = bus.read(ProfileAddress.DataPoints.Profile)
    if (userProfileData != null && userProfileData.ibd != null) {
      val (firstName, lastName) = userProfileData.ibd.loggedInUser
      return String.format("%s %s", firstName, lastName)
    }
    return null
  }
}