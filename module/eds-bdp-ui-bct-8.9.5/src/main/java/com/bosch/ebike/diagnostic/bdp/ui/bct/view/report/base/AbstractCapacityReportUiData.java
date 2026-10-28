package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ComponentReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.PostalInformationReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportWithHeaderAndSubtitle;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportUiData;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ReportWithHeaderAndSubtitle;",
         "()V",
         "bbpComponentReportData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ComponentReportData;",
         "getBbpComponentReportData",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ComponentReportData;",
         "setBbpComponentReportData",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ComponentReportData;)V",
         "capacityTestResultReportData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/CapacityTestResultReportUiData;",
         "getCapacityTestResultReportData",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/CapacityTestResultReportUiData;",
         "setCapacityTestResultReportData",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/CapacityTestResultReportUiData;)V",
         "dealerInformation",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/PostalInformationReportData;",
         "getDealerInformation",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/PostalInformationReportData;",
         "fontFamily",
         "",
         "getFontFamily",
         "()Ljava/lang/String;",
         "setFontFamily",
         "(Ljava/lang/String;)V",
         "eds-bdp-ui-bct"
   }
)
public abstract class AbstractCapacityReportUiData extends ReportWithHeaderAndSubtitle {
   @Nullable
   private String fontFamily;
   @NotNull
   private final PostalInformationReportData dealerInformation = new PostalInformationReportData();
   @Nullable
   private CapacityTestResultReportUiData capacityTestResultReportData;
   @Nullable
   private ComponentReportData bbpComponentReportData;

   @Nullable
   public final String getFontFamily() {
      return this.fontFamily;
   }

   public final void setFontFamily(@Nullable String $set$$$) {
      this.fontFamily = $set$$$;
   }

   @NotNull
   public final PostalInformationReportData getDealerInformation() {
      return this.dealerInformation;
   }

   @Nullable
   public final CapacityTestResultReportUiData getCapacityTestResultReportData() {
      return this.capacityTestResultReportData;
   }

   public final void setCapacityTestResultReportData(@Nullable CapacityTestResultReportUiData $set$$$) {
      this.capacityTestResultReportData = $set$$$;
   }

   @Nullable
   public final ComponentReportData getBbpComponentReportData() {
      return this.bbpComponentReportData;
   }

   public final void setBbpComponentReportData(@Nullable ComponentReportData $set$$$) {
      this.bbpComponentReportData = $set$$$;
   }
}
