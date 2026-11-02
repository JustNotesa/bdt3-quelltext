package com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata;

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetails;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.FontFamily;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.EBikeInformationReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.PostalInformationReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportWithHeaderAndSubtitle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u00d6\u0003J\t\u0010%\u001a\u00020&H\u00d6\u0001J\t\u0010'\u001a\u00020(H\u00d6\u0001R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e\u00a8\u0006)",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/SoftwareUpdateReportData;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ReportWithHeaderAndSubtitle;",
         "entry",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
         "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;)V",
         "dealerInformationReportData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/PostalInformationReportData;",
         "getDealerInformationReportData",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/PostalInformationReportData;",
         "setDealerInformationReportData",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/PostalInformationReportData;)V",
         "details",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetails;",
         "getDetails",
         "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetails;",
         "setDetails",
         "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetails;)V",
         "eBikeInformationReportData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/EBikeInformationReportData;",
         "getEBikeInformationReportData",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/EBikeInformationReportData;",
         "setEBikeInformationReportData",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/EBikeInformationReportData;)V",
         "getEntry",
         "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
         "fontFamily",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/FontFamily;",
         "getFontFamily",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/FontFamily;",
         "setFontFamily",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/FontFamily;)V",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-ui"
   }
)
public final class SoftwareUpdateReportData extends ReportWithHeaderAndSubtitle {
   @NotNull
   private final ServiceBookEntry entry;
   @NotNull
   private FontFamily fontFamily;
   @NotNull
   private EntryDetails details;
   @NotNull
   private PostalInformationReportData dealerInformationReportData;
   @NotNull
   private EBikeInformationReportData eBikeInformationReportData;

   public SoftwareUpdateReportData(@NotNull ServiceBookEntry entry) {
      super();
      Intrinsics.checkNotNullParameter(entry, "entry");
      this.entry = entry;
      this.fontFamily = FontFamily.DEFAULT;
      this.details = this.entry.getEntryDetails();
      this.dealerInformationReportData = new PostalInformationReportData();
      this.eBikeInformationReportData = new EBikeInformationReportData();
   }

   @NotNull
   public final ServiceBookEntry getEntry() {
      return this.entry;
   }

   @NotNull
   public final FontFamily getFontFamily() {
      return this.fontFamily;
   }

   public final void setFontFamily(@NotNull FontFamily $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.fontFamily = $set$$$;
   }

   @NotNull
   public final EntryDetails getDetails() {
      return this.details;
   }

   public final void setDetails(@NotNull EntryDetails $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.details = $set$$$;
   }

   @NotNull
   public final PostalInformationReportData getDealerInformationReportData() {
      return this.dealerInformationReportData;
   }

   public final void setDealerInformationReportData(@NotNull PostalInformationReportData $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.dealerInformationReportData = $set$$$;
   }

   @NotNull
   public final EBikeInformationReportData getEBikeInformationReportData() {
      return this.eBikeInformationReportData;
   }

   public final void setEBikeInformationReportData(@NotNull EBikeInformationReportData $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.eBikeInformationReportData = $set$$$;
   }

   @NotNull
   public final ServiceBookEntry component1() {
      return this.entry;
   }

   @NotNull
   public final SoftwareUpdateReportData copy(@NotNull ServiceBookEntry entry) {
      Intrinsics.checkNotNullParameter(entry, "entry");
      return new SoftwareUpdateReportData(entry);
   }

   public static SoftwareUpdateReportData copy$default(SoftwareUpdateReportData instance, ServiceBookEntry entry, int mask, Object marker) {
      if ((mask & 1) != 0) {
         entry = instance.entry;
      }

      return instance.copy(entry);
   }

   @NotNull
   @Override
   public String toString() {
      return "SoftwareUpdateReportData(entry=" + this.entry + ")";
   }

   @Override
   public int hashCode() {
      return this.entry.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof SoftwareUpdateReportData otherSoftwareUpdateReportData) ? false : Intrinsics.areEqual(this.entry, otherSoftwareUpdateReportData.entry);
      }
   }
}
