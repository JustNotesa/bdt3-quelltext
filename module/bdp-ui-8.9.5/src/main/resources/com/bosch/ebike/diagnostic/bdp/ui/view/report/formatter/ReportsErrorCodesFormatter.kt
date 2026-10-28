/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssue
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.Issue
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.IssueMetaData
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter
import com.bosch.ebike.diagnostic.bdp.ui.common.report.ReportsViewTexts
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ErrorCodeData
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ErrorCodeReportData
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context
import java.time.Instant
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.FormatStyle
import javax.inject.Inject

class ReportsErrorCodesFormatter @Inject constructor(
  private val bdFormatter: BdFormatter,
  propertiesFactory: BdPropertiesFactory,
) {
  companion object {
    val YEAR_2000: Instant = Instant.ofEpochSecond(946684800)
    const val NO_CONTENT_PLACEHOLDER = "-"
  }

  private val sharedTexts = propertiesFactory.createTextProperties(SharedProperties.TxtProperties::class.java)
  private val reportsViewTexts = propertiesFactory.createTextProperties(ReportsViewTexts::class.java)

  fun createErrorCodeData(issues: List<Issue<out IssueMetaData>>, isCustomerReport: Boolean,
    context: Context): ErrorCodeReportData {
    val errorCodeReportData = ErrorCodeReportData()
    val errorCodeDataList: MutableList<ErrorCodeData> = ArrayList()

    issues.sortedBy { obj: Issue<out IssueMetaData> -> obj.severity }.forEach { issue ->
      val errorCodeData = ErrorCodeData(issue.issueId, issue.name, issue.description)
      if (!isCustomerReport) {
        errorCodeData.additionalData = buildAdditionalDataFromIssue(issue, context)
      }
      errorCodeDataList.add(errorCodeData)
    }

    errorCodeReportData.errorCodeDataList = errorCodeDataList
    errorCodeReportData.header = sharedTexts.diagnostic().get()
    errorCodeReportData.errorCodeHeader = sharedTexts.code().get()
    errorCodeReportData.errorCodeDescriptionHeader = sharedTexts.description().get()
    errorCodeReportData.errorCodeTitleHeader = reportsViewTexts.title().get()

    return errorCodeReportData
  }

  private fun buildAdditionalDataFromIssue(issue: Issue<*>, context: Context): String {
    val issueAdditionalDataBuilder = StringBuilder()
    issueAdditionalDataBuilder.append(sharedTexts.lastOccurrenceLabel().get() + " ")
    if (issue.lastOccurrence == null || issue.lastOccurrence?.isBefore(YEAR_2000) == true) {
      issueAdditionalDataBuilder.append(NO_CONTENT_PLACEHOLDER + "\n")
    } else {
      val dateTime = ZonedDateTime.ofInstant(issue.lastOccurrence, ZoneId.systemDefault())
      issueAdditionalDataBuilder.append(bdFormatter.localizeDateAndTime(dateTime, FormatStyle.SHORT).get() + "\n")
    }
    issueAdditionalDataBuilder.append(
      reportsViewTexts.dealerComponentErrorTableOccurenceCounter().get() + " " + issue.noOccurrences)
    if (issue is BikeComponentIssue && (context == Context.OEM || context == Context.SP)) {
      val snapshotDataContent = issue.metaData.snapshot.ifBlank { NO_CONTENT_PLACEHOLDER }
      issueAdditionalDataBuilder.append(
        "\n" + reportsViewTexts.snapshotDataLabel().get() + Typography.nbsp + snapshotDataContent)
    }
    return issueAdditionalDataBuilder.toString()
  }
}