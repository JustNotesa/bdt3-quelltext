package com.bosch.ebike.diagnostic.bdp.ui.view.report.generator;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.AbstractReportJsonGenerator;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.Report;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.EditableText;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.ComponentContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.subheadline.SubheadlineComponentBlock;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.StringWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.TableComponentBlock;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.TableComponentBlockRow;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.innertable.InnerTable;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.innertable.InnerTableRow;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.note.TextNoteContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.statistics.StatisticsContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.statistics.chart.StatisticsChart;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.statistics.subheadline.StatisticsSubheadline;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.statistics.table.StatisticsTable;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.statistics.table.StatisticsTableRow;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.supportmode.SupportModeContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.title.TitleContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.BasicReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ComponentReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ErrorCodeData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ErrorCodeReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.DealerReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.HtmlChartData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.ReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.SupportModeData;
import com.google.common.base.Strings;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.StringEscapeUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JsonBikeReportGenerator extends AbstractReportJsonGenerator {
   private static final Logger LOGGER = LoggerFactory.getLogger(JsonBikeReportGenerator.class);

   protected void splitComponentDataMap(Map<String, String> map, LinkedHashMap<String, String> mapLeft, LinkedHashMap<String, String> mapRight) {
      int mapEntry = 0;

      for (Entry<String, String> e : map.entrySet()) {
         (mapEntry % 2 == 0 ? mapLeft : mapRight).put(e.getKey(), e.getValue());
         mapEntry++;
      }
   }

   protected void addEmptyLinesToTables(InnerTable innerTableLeft, InnerTable innerTableRight) {
      InnerTableRow emptyLines = new InnerTableRow();
      emptyLines.addColumn(this.getNonNullValue("  "));
      emptyLines.addColumn(this.getNonNullValue("  "));
      innerTableLeft.addRow(emptyLines);
      innerTableRight.addRow(emptyLines);
   }

   protected void generateStatisticsContent(ReportData reportData, Report report) {
      StatisticsSubheadline subheadlineStatistics = new StatisticsSubheadline(
         this.getNonNullValue(reportData.getStatisticsTitle()) + Strings.nullToEmpty(reportData.getLastResetDateText()), "continuous"
      );
      StatisticsTable tableStatistics = new StatisticsTable();
      StatisticsTableRow rowStatisticsKm = new StatisticsTableRow();
      rowStatisticsKm.addColumn(this.getNonNullValue(reportData.getStatisticsTotalKmLabel()));
      rowStatisticsKm.addColumn(this.getNonNullValue(reportData.getStatisticsTotalKm()));
      StatisticsTableRow rowStatisticsEnergy = new StatisticsTableRow();
      rowStatisticsEnergy.addColumn(this.getNonNullValue(reportData.getStatisticsTotalEnergyLabel()));
      rowStatisticsEnergy.addColumn(this.getNonNullValue(reportData.getStatisticsTotalEnergy()));
      StatisticsTableRow rowStatisticsEnergyWithMotor = new StatisticsTableRow();
      rowStatisticsEnergyWithMotor.addColumn(this.getNonNullValue(reportData.getStatisticsEnergyWithMotorLabel()));
      rowStatisticsEnergyWithMotor.addColumn(this.getNonNullValue(reportData.getStatisticsEnergyWithMotor()));
      StatisticsTableRow rowStatisticsEnergyWithoutMotor = new StatisticsTableRow();
      rowStatisticsEnergyWithoutMotor.addColumn(this.getNonNullValue(reportData.getStatisticsEnergyWithoutMotorLabel()));
      rowStatisticsEnergyWithoutMotor.addColumn(this.getNonNullValue(reportData.getStatisticsEnergyWithoutMotor()));
      tableStatistics.addRow(rowStatisticsKm);
      tableStatistics.addRow(rowStatisticsEnergy);
      tableStatistics.addRow(rowStatisticsEnergyWithMotor);
      tableStatistics.addRow(rowStatisticsEnergyWithoutMotor);
      if (StringUtils.isNotEmpty(reportData.getStatisticsAverageRiderCadence())) {
         StatisticsTableRow rowStatisticsAverageRiderCadence = new StatisticsTableRow();
         rowStatisticsAverageRiderCadence.addColumn(this.getNonNullValue(reportData.getStatisticsAverageRiderCadenceLabel()));
         rowStatisticsAverageRiderCadence.addColumn(this.getNonNullValue(reportData.getStatisticsAverageRiderCadence()));
         tableStatistics.addRow(rowStatisticsAverageRiderCadence);
      }

      StatisticsChart chart = this.getStatisticChart(reportData);
      StatisticsContent statisticsContent = new StatisticsContent(subheadlineStatistics, chart);
      statisticsContent.setTable(tableStatistics);
      report.addContent(statisticsContent);
   }

   private StatisticsChart getStatisticChart(ReportData reportData) {
      StatisticsChart chart = new StatisticsChart();
      HtmlChartData chartData = reportData.getSupportModeChartData();
      chart.setImageHeight(chartData.getHeight() >> 1);
      chart.setImageWidth(chartData.getWidth() >> 1);
      String pictureBase64 = chartData.getHtmlImageString();
      chart.setImageBase64(pictureBase64);
      return chart;
   }

   protected void generateSupportModesContent(ReportData reportData, Report report, boolean isDealerReport) {
      if (reportData.getSupportModesList() != null && !reportData.getSupportModesList().isEmpty()) {
         SupportModeContent supportModesContent = new SupportModeContent();
         SubheadlineComponentBlock subheadlineSupportModes = new SubheadlineComponentBlock(
            this.getNonNullValue(reportData.getSupportModeHeader()), "continuous"
         );
         TableComponentBlock tableSupportModes = new TableComponentBlock();
         String columnHeaderApplicationNr = " ";
         if (isDealerReport) {
            columnHeaderApplicationNr = reportData.getSupportModesApplicationHeader();
         }

         tableSupportModes.setHeader(
            Arrays.asList(
               this.getNonNullValue(reportData.getSupportModesSettingHeader()),
               this.getNonNullValue(reportData.getSupportModesShortNameHeader()),
               this.getNonNullValue(reportData.getSupportModesLongNameHeader()),
               this.getNonNullValue(columnHeaderApplicationNr)
            )
         );

         for (SupportModeData supportModeData : reportData.getSupportModesList()) {
            TableComponentBlockRow tableRow = new TableComponentBlockRow();
            tableRow.addColumn(new StringWrapper(supportModeData.getSetting()));
            tableRow.addColumn(new StringWrapper(this.getNonNullValue(supportModeData.getShortName())));
            tableRow.addColumn(new StringWrapper(this.getNonNullValue(supportModeData.getLongName())));
            if (isDealerReport) {
               tableRow.addColumn(new StringWrapper(this.getNonNullValue(supportModeData.getApplication())));
            } else {
               tableRow.addColumn(new StringWrapper(" "));
            }

            tableSupportModes.addRow(tableRow);
         }

         supportModesContent.addSupportModeTable(subheadlineSupportModes);
         supportModesContent.addSupportModeTable(tableSupportModes);
         if (isDealerReport) {
            supportModesContent.addMiscellaneous(this.createStatisticsTable((DealerReportData)reportData));
         }

         if (StringUtils.isNotEmpty(reportData.getSupportModeReportData().getSupportModeModifiedText())) {
            TextNoteContent text = new TextNoteContent(new EditableText(reportData.getSupportModeReportData().getSupportModeModifiedText(), false));
            supportModesContent.setSupportModeTextNote(text);
         }

         report.addContent(supportModesContent);
      }
   }

   private TableComponentBlock createStatisticsTable(DealerReportData reportData) {
      InnerTable innerTableLeft = new InnerTable();
      InnerTable innerTableRight = new InnerTable();
      InnerTableRow innerTableRowLeft = new InnerTableRow();
      innerTableRowLeft.addColumn(this.getNonNullValue(reportData.getAddingAssistModesLockedLabel()));
      innerTableRowLeft.addColumn(this.getNonNullValue(reportData.getAddingAssistModesLocked()));
      innerTableLeft.addRow(innerTableRowLeft);
      InnerTableRow innerTableRowRight = new InnerTableRow();
      innerTableRowRight.addColumn(" ");
      innerTableRowRight.addColumn(" ");
      innerTableRight.addRow(innerTableRowRight);
      innerTableRowLeft = new InnerTableRow();
      innerTableRowLeft.addColumn(this.getNonNullValue(reportData.getStartAssistanceModeLabel()));
      innerTableRowLeft.addColumn(this.getNonNullValue(reportData.getStartAssistanceMode()));
      innerTableLeft.addRow(innerTableRowLeft);
      innerTableRowRight = new InnerTableRow();
      innerTableRowRight.addColumn(" ");
      innerTableRowRight.addColumn(" ");
      innerTableRight.addRow(innerTableRowRight);
      innerTableRowLeft = new InnerTableRow();
      innerTableRowLeft.addColumn(this.getNonNullValue(reportData.getAssistanceModeConfigLockedLabel()));
      innerTableRowLeft.addColumn(this.getNonNullValue(reportData.getAssistanceModeConfigLocked()));
      innerTableLeft.addRow(innerTableRowLeft);
      innerTableRowRight = new InnerTableRow();
      innerTableRowRight.addColumn(" ");
      innerTableRowRight.addColumn(" ");
      innerTableRight.addRow(innerTableRowRight);
      TableComponentBlockRow statisticsRow = new TableComponentBlockRow();
      statisticsRow.addColumn(innerTableLeft);
      statisticsRow.addColumn(innerTableRight);
      TableComponentBlock statisticsTable = new TableComponentBlock();
      statisticsTable.addRow(statisticsRow);
      return statisticsTable;
   }

   protected void generateErrorContent(ComponentContent componentContent, ComponentReportData componentReportData) {
      ErrorCodeReportData errorCodeReportData = componentReportData.getErrorCodeReportData();
      if (errorCodeReportData != null && !errorCodeReportData.getErrorCodeDataList().isEmpty()) {
         List<ErrorCodeData> errorCodeDataList = errorCodeReportData.getErrorCodeDataList();
         SubheadlineComponentBlock tableErrorCodeSubheadline = new SubheadlineComponentBlock(errorCodeReportData.getHeader(), "continuous");
         TableComponentBlock tableErrorCode = new TableComponentBlock()
            .setHeader(
               Arrays.asList(
                  errorCodeReportData.getErrorCodeHeader(), errorCodeReportData.getErrorCodeTitleHeader(), errorCodeReportData.getErrorCodeDescriptionHeader()
               )
            );

         for (ErrorCodeData errorCodeData : errorCodeDataList) {
            TableComponentBlockRow tableComponentErrorRow = new TableComponentBlockRow();
            tableComponentErrorRow.addColumn(new StringWrapper(this.getNonNullValue(errorCodeData.getCode())));
            tableComponentErrorRow.addColumn(new StringWrapper(this.getNonNullValue(errorCodeData.getTitle())));
            StringBuilder descriptionContent = new StringBuilder(this.getDescription(errorCodeData.getDescription()));
            if (errorCodeData.getAdditionalData() != null) {
               descriptionContent.append("\n" + errorCodeData.getAdditionalData());
            }

            tableComponentErrorRow.addColumn(new StringWrapper(descriptionContent.toString()));
            tableErrorCode.addRow(tableComponentErrorRow);
         }

         componentContent.addProperty(tableErrorCodeSubheadline);
         componentContent.addProperty(tableErrorCode);
      }
   }

   String getDescription(String value) {
      String returnValue = " ";
      if (StringUtils.isNotEmpty(value)) {
         String valueWithoutHtmlTags = value.replaceAll("\\</?\\w+\\s*/?\\>", " ");
         returnValue = StringEscapeUtils.unescapeHtml4(valueWithoutHtmlTags).replace("\n", " ").trim();
      }

      return returnValue;
   }

   protected TitleContent generateTitleContent(BasicReportData reportData) {
      TitleContent title = new TitleContent(this.getNonNullValue(reportData.getTitle()));
      title.setSubtitle1(this.getNonNullValue(reportData.getSubtitleLabel()));
      title.setSubtitle2(this.getNonNullValue(reportData.getSubtitleValue()));
      return title;
   }

   protected void generateEbikeInformationContent(ReportData reportData, Report report) {
      ComponentContent eBikeInformationComponentContent = new ComponentContent();
      SubheadlineComponentBlock subheadlineInformation = new SubheadlineComponentBlock(reportData.getEbikeInformationHeader(), "continuous");
      Map<String, String> eBikeInformationsMap = reportData.getEBikeInformationsMap();
      LinkedHashMap<String, String> eBikeInformationsMapLeft = new LinkedHashMap<>();
      LinkedHashMap<String, String> eBikeInformationsMapRight = new LinkedHashMap<>();
      this.splitMapInHalf(eBikeInformationsMap, eBikeInformationsMapLeft, eBikeInformationsMapRight);
      InnerTable innerTableInfoLeft = new InnerTable();
      if (!eBikeInformationsMapLeft.isEmpty()) {
         eBikeInformationsMapLeft.entrySet().forEach(map -> {
            InnerTableRow innerTableRow = new InnerTableRow();
            innerTableRow.addColumn(this.getNonNullValue(map.getKey()));
            innerTableRow.addColumn(this.getNonNullValue(map.getValue()));
            innerTableInfoLeft.addRow(innerTableRow);
         });
      } else {
         LOGGER.warn("Left map is empty, will fall back to empty column");
         InnerTableRow innerTableRow = new InnerTableRow();
         innerTableRow.addColumn(" ");
         innerTableRow.addColumn(" ");
         innerTableInfoLeft.addRow(innerTableRow);
      }

      InnerTable innerTableInfoRight = new InnerTable();
      if (!eBikeInformationsMapRight.isEmpty()) {
         eBikeInformationsMapRight.entrySet().forEach(map -> {
            InnerTableRow innerTableRow = new InnerTableRow();
            innerTableRow.addColumn(this.getNonNullValue(map.getKey()));
            innerTableRow.addColumn(this.getNonNullValue(map.getValue()));
            innerTableInfoRight.addRow(innerTableRow);
         });
      } else {
         LOGGER.warn("Right map is empty, will fall back to empty column");
         InnerTableRow innerTableRow = new InnerTableRow();
         innerTableRow.addColumn(" ");
         innerTableRow.addColumn(" ");
         innerTableInfoRight.addRow(innerTableRow);
      }

      TableComponentBlockRow rowEbikeInformations = new TableComponentBlockRow();
      rowEbikeInformations.addColumn(innerTableInfoLeft);
      rowEbikeInformations.addColumn(innerTableInfoRight);
      TableComponentBlock table = new TableComponentBlock();
      table.addRow(rowEbikeInformations);
      eBikeInformationComponentContent.addProperty(subheadlineInformation);
      eBikeInformationComponentContent.addProperty(table);
      report.addContent(eBikeInformationComponentContent);
   }

   protected void splitMapInHalf(Map<String, String> map, LinkedHashMap<String, String> mapLeft, LinkedHashMap<String, String> mapRight) {
      boolean oddNumber = map.size() % 2 == 0;
      int halfTheDetails = oddNumber ? map.size() / 2 : map.size() / 2 + 1;
      int i = 0;

      for (Entry<String, String> e : map.entrySet()) {
         (i++ < halfTheDetails ? mapLeft : mapRight).put(e.getKey(), e.getValue());
      }
   }
}
