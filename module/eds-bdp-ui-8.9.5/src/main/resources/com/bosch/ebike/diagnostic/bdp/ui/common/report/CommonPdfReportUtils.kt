/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.common.report

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.BasicReportData
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportFooterTexts
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportHeaderTexts
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage
import com.google.inject.Inject
import com.google.inject.Singleton
import com.vdurmont.semver4j.Semver
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleObjectProperty
import org.apache.commons.lang3.StringUtils
import java.time.OffsetDateTime
import java.time.ZonedDateTime
import java.time.format.FormatStyle

@Singleton
class CommonPdfReportUtils @Inject constructor(
  private val propertiesFactory: BdPropertiesFactory,
  private val languageWrapper: LanguageWrapper,
  private val formatter: BdFormatter,
  private val kilometerMilesUnitSystemWrapper: KilometerMilesUnitSystemWrapper,
) {
  companion object {
    const val NOT_AVAILABLE_PLACEHOLDER = "-"
  }

  val reportsViewTexts: ReportsViewTexts = this.propertiesFactory.createTextProperties(ReportsViewTexts::class.java)
  val inspectionViewTexts: InspectionViewTexts = this.propertiesFactory.createTextProperties(
    InspectionViewTexts::class.java)

  /**
   * selects the font family dependend to the selected language
   *
   * @return font family for the json report generator
   */
  fun getReportFontFamily() = when (languageWrapper.selectedLanguageProperty().get()) {
    BdLanguage.JAPANESE -> FontFamily.JAPANESE
    BdLanguage.CHINESE -> FontFamily.CHINESE
    BdLanguage.TAIWANESE -> FontFamily.TAIWANESE
    BdLanguage.KOREAN -> FontFamily.KOREAN
    else -> FontFamily.DEFAULT
  }

  fun getFormattedDate(): String {
    return getFormattedDate(OffsetDateTime.now().toZonedDateTime())
  }

  fun getFormattedDate(zonedDateTime: ZonedDateTime): String {
    return formatter.formatDate(zonedDateTime, FormatStyle.SHORT)
  }

  /**
   * creates a report data object with the following information:
   *
   *  * creationDateLabel
   *  * creationDate
   *  * toolVersionLabel
   *  * toolVersion
   *
   */
  fun getReportHeaderTexts(currentVersion: Semver?): ReportHeaderTexts {
    return getServiceBookReportHeaderTexts(OffsetDateTime.now().toZonedDateTime(), currentVersion?.toString())
  }

  /**
   * creates a report data object with the following information:
   *
   *  * creationDateLabel
   *  * creationDate
   *  * toolVersionLabel
   *  * toolVersion
   *
   */
  fun getServiceBookReportHeaderTexts(date: ZonedDateTime?, toolVersion: String?): ReportHeaderTexts {
    val versionString = if (StringUtils.isBlank(toolVersion)) NOT_AVAILABLE_PLACEHOLDER else toolVersion!!
    val formattedDate: String = if (date == null) NOT_AVAILABLE_PLACEHOLDER else getFormattedDate(date)
    return ReportHeaderTexts(reportsViewTexts.headerTextCreated().get(), formattedDate,
      reportsViewTexts.headerTextToolVersion().get(), versionString)
  }

  /**
   * creates a report data object with the following information:
   *
   *  * footer heading
   *  * footer text
   *
   */
  fun getReportFooterTexts(): ReportFooterTexts {
    return ReportFooterTexts(reportsViewTexts.footerHeading().get(), reportsViewTexts.footerText().get())
  }

  /**
   * fills the given report data object with the following information:
   *
   *  * title: with given title
   *  * subtitle1: executed on title, if creation date and odometer are not null
   *  * subtitle2: creation date and odometer value
   *
   *
   * @param reportData to be filled report data object
   * @param title      title for the report object
   * @param odometer
   */
  fun addTitleWithExecutedOnInSubtitle(reportData: BasicReportData, title: String?, dateTime: ZonedDateTime?,
    odometer: Long?) {
    reportData.title = title
    val executedOn: String = createExecutedOnText(dateTime, odometer)
    if (StringUtils.isNotBlank(executedOn)) {
      reportData.subtitleLabel = reportsViewTexts.executedOnLabel().get()
      reportData.subtitleValue = executedOn
    }
  }

  fun createExecutedOnText(executedOnDate: ZonedDateTime?, executedOnOdometer: Long?): String {
    val executedOnTextBuilder = StringBuilder()
    if (executedOnDate != null) {
      val executedOnDateFormatted: String = getFormattedDate(executedOnDate)
      executedOnTextBuilder.append(String.format("%s", executedOnDateFormatted))
    }
    if (executedOnDate != null && executedOnOdometer != null) {
      executedOnTextBuilder.append(" ")
    }
    if (executedOnOdometer != null) {
      executedOnTextBuilder.append("(")
      val executedOnOdometerProperty: ObjectProperty<Long> = SimpleObjectProperty(executedOnOdometer)
      val executedOnOdometerFormatted: String = kilometerMilesUnitSystemWrapper
        .getFormattedLongBinding(executedOnOdometerProperty, 1000.0, "")
        .get()
      executedOnTextBuilder.append(executedOnOdometerFormatted)
      executedOnTextBuilder.append(")")
    }
    return executedOnTextBuilder.toString()
  }
}