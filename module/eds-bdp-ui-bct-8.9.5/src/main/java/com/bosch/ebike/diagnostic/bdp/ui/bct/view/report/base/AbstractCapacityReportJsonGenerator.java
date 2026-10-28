package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base;

import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.AbstractReportJsonGenerator;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.CommonPdfReportUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.Report;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.Header;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.batterycharge.BatteryCharge;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.batterycharge.BatteryChargeTable;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.coloredtexticon.ColoredTextIcon;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.coloredtexticon.TextIconLevel;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.ComponentContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.subheadline.SubheadlineComponentBlock;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.StringWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.TableComponentBlock;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.TableComponentBlockRow;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.innertable.InnerTable;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.innertable.InnerTableRow;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.title.TitleContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ComponentReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ErrorCodeData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ErrorCodeReportData;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.inject.Inject;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinbruecke.KotlinBruecke;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.StringEscapeUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 .*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0001.B\u0005\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aJ\u0016\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u0002H\u0002J\u0015\u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\"J\u0015\u0010#\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H&\u00a2\u0006\u0002\u0010$J \u0010%\u001a\u00020&2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000fH\u0002J\u000e\u0010)\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ\u0012\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010-R\u0012\u0010\u0005\u001a\u00020\u00068\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000\u00a8\u0006/",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportJsonGenerator;",
         "DATA",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportUiData;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/AbstractReportJsonGenerator;",
         "()V",
         "reportUtils",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/CommonPdfReportUtils;",
         "addEmptyLinesToTables",
         "",
         "innerTableLeft",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/json/component/table/innertable/InnerTable;",
         "innerTableRight",
         "createTableRowWithTwoColumns",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/json/component/table/TableComponentBlockRow;",
         "title",
         "",
         "value",
         "generateBaseReport",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/json/Report;",
         "reportData",
         "generateCapacityTestContent",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/json/component/ComponentContent;",
         "capacityData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/CapacityTestResultReportUiData;",
         "generateComponentContent",
         "componentReportData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ComponentReportData;",
         "generateErrorContent",
         "componentContent",
         "errorCodeReportData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ErrorCodeReportData;",
         "generateHeader",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/json/base/Header;",
         "generateJson",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportUiData;)Ljava/lang/String;",
         "generateReport",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportUiData;)Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/json/Report;",
         "generateTitleContent",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/json/title/TitleContent;",
         "executedOnLabel",
         "executedOnValue",
         "getDescription",
         "getTextIconLevel",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/json/coloredtexticon/TextIconLevel;",
         "calloutType",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutBase$CalloutType;",
         "Companion",
         "eds-bdp-ui-bct"
   }
)
public abstract class AbstractCapacityReportJsonGenerator<DATA extends AbstractCapacityReportUiData> extends AbstractReportJsonGenerator {
   @NotNull
   public static final AbstractCapacityReportJsonGenerator.Companion Companion = new AbstractCapacityReportJsonGenerator.Companion(null);
   @Inject
   private CommonPdfReportUtils reportUtils;
   @JvmField
   @NotNull
   public static final Logger LOGGER;

   @NotNull
   public abstract Report generateReport(@NotNull DATA var1);

   @Nullable
   public final String generateJson(@NotNull DATA reportData) {
      Intrinsics.checkNotNullParameter(reportData, "reportData");
      LOGGER.debug("Generate JSON with report data {}", reportData);
      Report report = this.generateReport((DATA)reportData);

      String json;
      try {
         json = new ObjectMapper().writeValueAsString(report);
         LOGGER.debug("Customer capacity test report json: {}", json);
         json = json;
      } catch (JsonProcessingException e) {
         LOGGER.error("Could not generate json from Report Pojo!", e);
         json = (String)null;
      }

      return json;
   }

   @NotNull
   public final Report generateBaseReport(@NotNull AbstractCapacityReportUiData reportData) {
      Intrinsics.checkNotNullParameter(reportData, "reportData");
      Header header = this.generateHeader(reportData);
      Report report = new Report(header);
      CommonPdfReportUtils var10000 = this.reportUtils;
      if (this.reportUtils == null) {
         Intrinsics.throwUninitializedPropertyAccessException("reportUtils");
         var10000 = null;
      }

      String fontFamily = var10000.getReportFontFamily().name();
      report.setFontFamily(fontFamily);
      String var10003 = reportData.getSubtitleLabel();
      if (var10003 == null) {
         var10003 = " ";
      }

      String var10004 = reportData.getSubtitleValue();
      if (var10004 == null) {
         var10004 = " ";
      }

      report.addContent(this.generateTitleContent(reportData, var10003, var10004));
      return report;
   }

   private final Header generateHeader(AbstractCapacityReportUiData reportData) {
      return new Header(
         "data:image/png;base64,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",
         this.createHeaderString(
            reportData.getReportHeaderTexts().getCreationDateLabel(),
            reportData.getReportHeaderTexts().getCreationDate(),
            reportData.getReportHeaderTexts().getToolVersionLabel(),
            reportData.getReportHeaderTexts().getToolVersion()
         )
      );
   }

   private final TitleContent generateTitleContent(AbstractCapacityReportUiData reportData, String executedOnLabel, String executedOnValue) {
      TitleContent titleContent = new TitleContent(this.getNonNullValue(reportData.getTitle()));
      titleContent.setSubtitle1(executedOnLabel);
      titleContent.setSubtitle2(executedOnValue);
      return titleContent;
   }

   @NotNull
   public final ComponentContent generateCapacityTestContent(@NotNull CapacityTestResultReportUiData capacityData) {
      Intrinsics.checkNotNullParameter(capacityData, "capacityData");
      ComponentContent component = new ComponentContent();
      component.addProperty(new SubheadlineComponentBlock(capacityData.getLabelCapacityTest(), "continuous"));
      TableComponentBlock table = new TableComponentBlock();
      table.addRow(this.createTableRowWithTwoColumns(capacityData.getLabelFullChargeCycles(), capacityData.getFullChargeCycles()));
      table.addRow(this.createTableRowWithTwoColumns(capacityData.getLabelNominalEnergyCapacity(), capacityData.getNominalEnergyCapacity()));
      TableComponentBlockRow row = new TableComponentBlockRow();
      row.addColumn(new StringWrapper(capacityData.getLabelAvailableCapacity()));
      if (capacityData.getErrorText() != null) {
         row.addColumn(new ColoredTextIcon(capacityData.getErrorText(), TextIconLevel.ERROR));
      } else {
         BatteryCharge nominalCharge = new BatteryCharge(capacityData.getLabelNominalValue(), 100, capacityData.getNominalEnergyCapacity(), true);
         Integer var10003 = capacityData.getMeasuredCapacityPercentage();
         BatteryCharge measuredCharge = new BatteryCharge(
            capacityData.getLabelTestResult(), var10003 != null ? var10003 : 0, capacityData.getMeasuredEnergyCapacity(), false
         );
         BatteryCharge[] var8 = new BatteryCharge[]{nominalCharge, measuredCharge};
         BatteryChargeTable chargeTable = new BatteryChargeTable(CollectionsKt.listOf(var8));
         row.addColumn(chargeTable);
      }

      row.setMoreWidth(true);
      table.addRow(row);
      component.addProperty(table);
      return component;
   }

   @NotNull
   public final TableComponentBlockRow createTableRowWithTwoColumns(@NotNull String title, @Nullable String value) {
      Intrinsics.checkNotNullParameter(title, "title");
      TableComponentBlockRow row = new TableComponentBlockRow();
      row.addColumn(new StringWrapper(title));
      row.addColumn(new StringWrapper(value));
      row.setMoreWidth(true);
      return row;
   }

   @Nullable
   public final TextIconLevel getTextIconLevel(@Nullable CalloutType calloutType) {
      return CalloutType.SUCCESS == calloutType ? TextIconLevel.SUCCESS : (CalloutType.ERROR == calloutType ? TextIconLevel.ERROR : null);
   }

   @NotNull
   public final ComponentContent generateComponentContent(@NotNull ComponentReportData componentReportData) {
      Intrinsics.checkNotNullParameter(componentReportData, "componentReportData");
      ComponentContent componentContent = new ComponentContent();
      SubheadlineComponentBlock subHeadlineComponent = new SubheadlineComponentBlock(this.getNonNullValue(componentReportData.getComponentName()), "continuous");
      subHeadlineComponent.setImageLeft(componentReportData.getEncodedComponentImage());
      Map componentData = componentReportData.getComponentDataMap();
      InnerTable innerTableComponentLeft = new InnerTable();
      InnerTable innerTableComponentRight = new InnerTable();
      Intrinsics.checkNotNullExpressionValue(componentData, "componentData");
      Map<?, ?> $this$forEach$iv = componentData;
      int $i$f$forEach = 0;

      for (Entry element$iv : $this$forEach$iv.entrySet()) {
         Entry it = element$iv;
         int $i$a$$forEach$AbstractCapacityReportJsonGenerator$generateComponentContent$1 = 0;
         String key = (String)it.getKey();
         String value = (String)it.getValue();
         InnerTableRow innerTableRow = new InnerTableRow();
         innerTableRow.addColumn(this.getNonNullValue(key));
         innerTableRow.addColumn(this.getNonNullValue(value));
         innerTableComponentLeft.addRow(innerTableRow);
      }

      this.addEmptyLinesToTables(innerTableComponentLeft, innerTableComponentRight);
      TableComponentBlockRow rowComponent = new TableComponentBlockRow();
      rowComponent.addColumn(innerTableComponentLeft);
      rowComponent.addColumn(innerTableComponentRight);
      TableComponentBlock tableComponent = new TableComponentBlock();
      tableComponent.addRow(rowComponent);
      componentContent.addProperty(subHeadlineComponent);
      componentContent.addProperty(tableComponent);
      ErrorCodeReportData var10000 = componentReportData.getErrorCodeReportData();
      if (var10000 != null) {
         ErrorCodeReportData it = var10000;
         int $i$a$$let$AbstractCapacityReportJsonGenerator$generateComponentContent$2 = 0;
         this.generateErrorContent(componentContent, it);
      }

      return componentContent;
   }

   public final void generateErrorContent(@NotNull ComponentContent componentContent, @NotNull ErrorCodeReportData errorCodeReportData) {
      Intrinsics.checkNotNullParameter(componentContent, "componentContent");
      Intrinsics.checkNotNullParameter(errorCodeReportData, "errorCodeReportData");
      List var10000 = errorCodeReportData.getErrorCodeDataList();
      Intrinsics.checkNotNullExpressionValue(var10000, "errorCodeReportData.errorCodeDataList");
      if (!var10000.isEmpty()) {
         List errorCodeDataList = errorCodeReportData.getErrorCodeDataList();
         SubheadlineComponentBlock tableErrorCodeSubHeadline = new SubheadlineComponentBlock(errorCodeReportData.getHeader(), "continuous");
         TableComponentBlock var14 = new TableComponentBlock();
         String[] $this$forEach$iv = new String[]{
            errorCodeReportData.getErrorCodeHeader(), errorCodeReportData.getErrorCodeTitleHeader(), errorCodeReportData.getErrorCodeDescriptionHeader()
         };
         TableComponentBlock tableErrorCode = var14.setHeader(CollectionsKt.listOf($this$forEach$iv));
         Intrinsics.checkNotNullExpressionValue(errorCodeDataList, "errorCodeDataList");
         Iterable $this$forEach$ivx = errorCodeDataList;
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$ivx) {
            ErrorCodeData it = (ErrorCodeData)element$iv;
            int $i$a$$forEach$AbstractCapacityReportJsonGenerator$generateErrorContent$1 = 0;
            TableComponentBlockRow tableComponentErrorRow = new TableComponentBlockRow();
            tableComponentErrorRow.addColumn(new StringWrapper(this.getNonNullValue(it.getCode())));
            tableComponentErrorRow.addColumn(new StringWrapper(this.getNonNullValue(it.getTitle())));
            tableComponentErrorRow.addColumn(new StringWrapper(this.getDescription(it.getDescription())));
            tableErrorCode.addRow(tableComponentErrorRow);
         }

         componentContent.addProperty(tableErrorCodeSubHeadline);
         componentContent.addProperty(tableErrorCode);
      }
   }

   @NotNull
   public final String getDescription(@NotNull String value) {
      Intrinsics.checkNotNullParameter(value, "value");
      String returnValue = " ";
      if (StringUtils.isNotEmpty(value)) {
         String $this$trim$iv = value;
         Regex $i$f$trim = new Regex("\\</?\\w+\\s*/?\\>");
         String $this$trim$iv$iv = " ";
         String valueWithoutHtmlTags = $i$f$trim.replace($this$trim$iv, $this$trim$iv$iv);
         String var10000 = StringEscapeUtils.unescapeHtml4(valueWithoutHtmlTags);
         Intrinsics.checkNotNullExpressionValue(var10000, "unescapeHtml4(valueWithoutHtmlTags)");
         $this$trim$iv = KotlinBruecke.StringsKt_replace$default(var10000, "\n", " ", false, 4, null);
         int $i$f$trimx = 0;
         CharSequence $this$trim$iv$ivx = $this$trim$iv;
         int $i$f$trimxx = 0;
         int startIndex$iv$iv = 0;
         int endIndex$iv$iv = $this$trim$iv$ivx.length() - 1;
         boolean startFound$iv$iv = false;

         while (startIndex$iv$iv <= endIndex$iv$iv) {
            int index$iv$iv = !startFound$iv$iv ? startIndex$iv$iv : endIndex$iv$iv;
            char it = $this$trim$iv$ivx.charAt(index$iv$iv);
            int $i$a$$trim$AbstractCapacityReportJsonGenerator$getDescription$1 = 0;
            boolean match$iv$iv = Intrinsics.compare(it, 32) <= 0;
            if (!startFound$iv$iv) {
               if (!match$iv$iv) {
                  startFound$iv$iv = true;
               } else {
                  startIndex$iv$iv++;
               }
            } else {
               if (!match$iv$iv) {
                  break;
               }

               endIndex$iv$iv--;
            }
         }

         returnValue = $this$trim$iv$ivx.subSequence(startIndex$iv$iv, endIndex$iv$iv + 1).toString();
      }

      return returnValue;
   }

   private final void addEmptyLinesToTables(InnerTable innerTableLeft, InnerTable innerTableRight) {
      InnerTableRow emptyLines = new InnerTableRow();
      emptyLines.addColumn(this.getNonNullValue("  "));
      emptyLines.addColumn(this.getNonNullValue("  "));
      innerTableLeft.addRow(emptyLines);
      innerTableRight.addRow(emptyLines);
   }

   static {
      Logger var10000 = LoggerFactory.getLogger(AbstractCapacityReportJsonGenerator.class);
      Intrinsics.checkNotNullExpressionValue(var10000, "getLogger(AbstractCapaci\u2026sonGenerator::class.java)");
      LOGGER = var10000;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportJsonGenerator$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "eds-bdp-ui-bct"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
