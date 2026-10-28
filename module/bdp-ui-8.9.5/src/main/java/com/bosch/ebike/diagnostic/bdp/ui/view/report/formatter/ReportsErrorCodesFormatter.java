package com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.Issue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.IssueMetaData;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.ReportsViewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ErrorCodeData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ErrorCodeReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\f\u001a\u00020\r2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J,\u0010\u0012\u001a\u00020\u00132\u0014\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u000f0\u00152\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \t*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsErrorCodesFormatter;",
         "",
         "bdFormatter",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;)V",
         "reportsViewTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/ReportsViewTexts;",
         "kotlin.jvm.PlatformType",
         "sharedTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;",
         "buildAdditionalDataFromIssue",
         "",
         "issue",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/Issue;",
         "context",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
         "createErrorCodeData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ErrorCodeReportData;",
         "issues",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/IssueMetaData;",
         "isCustomerReport",
         "",
         "Companion",
         "bdp-ui"
   }
)
public final class ReportsErrorCodesFormatter {
   @NotNull
   public static final ReportsErrorCodesFormatter.Companion Companion = new ReportsErrorCodesFormatter.Companion(null);
   @NotNull
   private final BdFormatter bdFormatter;
   private final TxtProperties sharedTexts;
   private final ReportsViewTexts reportsViewTexts;
   @NotNull
   private static final Instant YEAR_2000;
   @NotNull
   public static final String NO_CONTENT_PLACEHOLDER = "-";

   @Inject
   public ReportsErrorCodesFormatter(@NotNull BdFormatter bdFormatter, @NotNull BdPropertiesFactory propertiesFactory) {
      super();
      Intrinsics.checkNotNullParameter(bdFormatter, "bdFormatter");
      Intrinsics.checkNotNullParameter(propertiesFactory, "propertiesFactory");
      this.bdFormatter = bdFormatter;
      this.sharedTexts = propertiesFactory.createTextProperties(TxtProperties.class);
      this.reportsViewTexts = propertiesFactory.createTextProperties(ReportsViewTexts.class);
   }

   @NotNull
   public final ErrorCodeReportData createErrorCodeData(
      @NotNull List<? extends Issue<? extends IssueMetaData>> issues, boolean isCustomerReport, @NotNull Context context
   ) {
      Intrinsics.checkNotNullParameter(issues, "issues");
      Intrinsics.checkNotNullParameter(context, "context");
      ErrorCodeReportData errorCodeReportData = new ErrorCodeReportData();
      List errorCodeDataList = new ArrayList();
      Iterable $this$sortedBy$iv = issues;
      int $i$f$sortedBy = 0;
      $this$sortedBy$iv = CollectionsKt.sortedWith($this$sortedBy$iv, new ReportsErrorCodesFormatter$createErrorCodeData$$inlined$sortedBy$1());
      $i$f$sortedBy = 0;

      for (Object element$iv : $this$sortedBy$iv) {
         Issue issue = (Issue)element$iv;
         int $i$a$$forEach$ReportsErrorCodesFormatter$createErrorCodeData$2 = 0;
         ErrorCodeData errorCodeData = new ErrorCodeData(issue.getIssueId(), issue.getName(), issue.getDescription(), null, 8, null);
         if (!isCustomerReport) {
            errorCodeData.setAdditionalData(this.buildAdditionalDataFromIssue(issue, context));
         }

         errorCodeDataList.add(errorCodeData);
      }

      errorCodeReportData.setErrorCodeDataList(errorCodeDataList);
      errorCodeReportData.setHeader(this.sharedTexts.diagnostic().get());
      errorCodeReportData.setErrorCodeHeader(this.sharedTexts.code().get());
      errorCodeReportData.setErrorCodeDescriptionHeader(this.sharedTexts.description().get());
      errorCodeReportData.setErrorCodeTitleHeader(this.reportsViewTexts.title().get());
      return errorCodeReportData;
   }

   private final String buildAdditionalDataFromIssue(Issue<?> issue, Context context) {
      StringBuilder issueAdditionalDataBuilder;
      label35: {
         issueAdditionalDataBuilder = new StringBuilder();
         issueAdditionalDataBuilder.append(this.sharedTexts.lastOccurrenceLabel().get() + " ");
         if (issue.getLastOccurrence() != null) {
            Instant var10000 = issue.getLastOccurrence();
            if (var10000 != null ? !var10000.isBefore(YEAR_2000) : true) {
               ZonedDateTime dateTime = ZonedDateTime.ofInstant(issue.getLastOccurrence(), ZoneId.systemDefault());
               issueAdditionalDataBuilder.append(this.bdFormatter.localizeDateAndTime(dateTime, FormatStyle.SHORT).get() + "\n");
               break label35;
            }
         }

         issueAdditionalDataBuilder.append("-\n");
      }

      issueAdditionalDataBuilder.append(this.reportsViewTexts.dealerComponentErrorTableOccurenceCounter().get() + " " + issue.getNoOccurrences());
      if (issue instanceof BikeComponentIssue && (context == Context.OEM || context == Context.SP)) {
         CharSequence var5 = ((BikeComponentIssue)issue).getMetaData().getSnapshot();
         CharSequence var8;
         if (StringsKt.isBlank(var5)) {
            int $i$a$$ifBlank$ReportsErrorCodesFormatter$buildAdditionalDataFromIssue$snapshotDataContent$1 = 0;
            var8 = "-";
         } else {
            var8 = var5;
         }

         String snapshotDataContent = (String)var8;
         issueAdditionalDataBuilder.append("\n" + this.reportsViewTexts.snapshotDataLabel().get() + "\u00a0" + snapshotDataContent);
      }

      String var9 = issueAdditionalDataBuilder.toString();
      Intrinsics.checkNotNullExpressionValue(var9, "issueAdditionalDataBuilder.toString()");
      return var9;
   }

   public static final Instant access$getYEAR_2000$cp() {
      return YEAR_2000;
   }

   static {
      Instant var10000 = Instant.ofEpochSecond(946684800L);
      Intrinsics.checkNotNullExpressionValue(var10000, "ofEpochSecond(946684800)");
      YEAR_2000 = var10000;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsErrorCodesFormatter$Companion;",
            "",
            "()V",
            "NO_CONTENT_PLACEHOLDER",
            "",
            "YEAR_2000",
            "Ljava/time/Instant;",
            "getYEAR_2000",
            "()Ljava/time/Instant;",
            "bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Instant getYEAR_2000() {
         return ReportsErrorCodesFormatter.access$getYEAR_2000$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
