package com.bosch.ebike.diagnostic.bdp.domain.service.servicebook;

import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.SoftwareUpdateResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestResultList;
import com.bosch.ebike.diagnostic.bdp.domain.service.bikeidchange.BikeIdChangeResult;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceInspectionResult;
import com.bosch.ebike.diagnostic.domain.reports.NextServiceData;
import com.bosch.ebike.diagnostic.domain.reports.ReportData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0006\t\n\u000b\f\r\u000e\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetails;",
         "()V",
         "ActuatorTestDetails",
         "BikeIdChangeDetails",
         "CustomerReportDetails",
         "ErroneousDetails",
         "ServiceInspectionDetails",
         "SoftwareUpdateDetails",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail$ActuatorTestDetails;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail$BikeIdChangeDetails;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail$CustomerReportDetails;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail$ErroneousDetails;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail$ServiceInspectionDetails;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail$SoftwareUpdateDetails;",
         "bdp-domain"
   }
)
public abstract sealed class EntryDetail
   implements EntryDetails
   permits EntryDetail.ActuatorTestDetails,
   EntryDetail.BikeIdChangeDetails,
   EntryDetail.CustomerReportDetails,
   EntryDetail.ErroneousDetails,
   EntryDetail.ServiceInspectionDetails,
   EntryDetail.SoftwareUpdateDetails {
   private EntryDetail() {
   }

   public EntryDetail(DefaultConstructorMarker $constructor_marker) {
      this();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail$ActuatorTestDetails;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail;",
            "componentTestResultList",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestResultList;",
            "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestResultList;)V",
            "getComponentTestResultList",
            "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestResultList;",
            "bdp-domain"
      }
   )
   public static final class ActuatorTestDetails extends EntryDetail {
      @NotNull
      private final ComponentTestResultList componentTestResultList;

      public ActuatorTestDetails(@NotNull ComponentTestResultList componentTestResultList) {
         super(null);
         Intrinsics.checkNotNullParameter(componentTestResultList, "componentTestResultList");
         this.componentTestResultList = componentTestResultList;
      }

      @NotNull
      public final ComponentTestResultList getComponentTestResultList() {
         return this.componentTestResultList;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail$BikeIdChangeDetails;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail;",
            "bikeIdChangeResult",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/bikeidchange/BikeIdChangeResult;",
            "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/bikeidchange/BikeIdChangeResult;)V",
            "getBikeIdChangeResult",
            "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/bikeidchange/BikeIdChangeResult;",
            "bdp-domain"
      }
   )
   public static final class BikeIdChangeDetails extends EntryDetail {
      @NotNull
      private final BikeIdChangeResult bikeIdChangeResult;

      public BikeIdChangeDetails(@NotNull BikeIdChangeResult bikeIdChangeResult) {
         super(null);
         Intrinsics.checkNotNullParameter(bikeIdChangeResult, "bikeIdChangeResult");
         this.bikeIdChangeResult = bikeIdChangeResult;
      }

      @NotNull
      public final BikeIdChangeResult getBikeIdChangeResult() {
         return this.bikeIdChangeResult;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0013",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail$CustomerReportDetails;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail;",
            "reportData",
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;",
            "deactivatedServiceBookEntries",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DeactivatedServiceBookEntries;",
            "nextServiceData",
            "Lcom/bosch/ebike/diagnostic/domain/reports/NextServiceData;",
            "encodedSupportModeChartImage",
            "",
            "(Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DeactivatedServiceBookEntries;Lcom/bosch/ebike/diagnostic/domain/reports/NextServiceData;Ljava/lang/String;)V",
            "getDeactivatedServiceBookEntries",
            "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DeactivatedServiceBookEntries;",
            "getEncodedSupportModeChartImage",
            "()Ljava/lang/String;",
            "getNextServiceData",
            "()Lcom/bosch/ebike/diagnostic/domain/reports/NextServiceData;",
            "getReportData",
            "()Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;",
            "bdp-domain"
      }
   )
   public static final class CustomerReportDetails extends EntryDetail {
      @NotNull
      private final ReportData reportData;
      @Nullable
      private final DeactivatedServiceBookEntries deactivatedServiceBookEntries;
      @Nullable
      private final NextServiceData nextServiceData;
      @Nullable
      private final String encodedSupportModeChartImage;

      public CustomerReportDetails(
         @NotNull ReportData reportData,
         @Nullable DeactivatedServiceBookEntries deactivatedServiceBookEntries,
         @Nullable NextServiceData nextServiceData,
         @Nullable String encodedSupportModeChartImage
      ) {
         super(null);
         Intrinsics.checkNotNullParameter(reportData, "reportData");
         this.reportData = reportData;
         this.deactivatedServiceBookEntries = deactivatedServiceBookEntries;
         this.nextServiceData = nextServiceData;
         this.encodedSupportModeChartImage = encodedSupportModeChartImage;
      }

      @NotNull
      public final ReportData getReportData() {
         return this.reportData;
      }

      @Nullable
      public final DeactivatedServiceBookEntries getDeactivatedServiceBookEntries() {
         return this.deactivatedServiceBookEntries;
      }

      @Nullable
      public final NextServiceData getNextServiceData() {
         return this.nextServiceData;
      }

      @Nullable
      public final String getEncodedSupportModeChartImage() {
         return this.encodedSupportModeChartImage;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail$ErroneousDetails;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail;",
            "message",
            "",
            "(Ljava/lang/String;)V",
            "getMessage",
            "()Ljava/lang/String;",
            "bdp-domain"
      }
   )
   public static final class ErroneousDetails extends EntryDetail {
      @Nullable
      private final String message;

      public ErroneousDetails(@Nullable String message) {
         super(null);
         this.message = message;
      }

      public ErroneousDetails(String var1, int var2, DefaultConstructorMarker var3) {
         if ((var2 & 1) != 0) {
            var1 = null;
         }

         this(var1);
      }

      @Nullable
      public final String getMessage() {
         return this.message;
      }

      public ErroneousDetails() {
         this(null, 1, null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail$ServiceInspectionDetails;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail;",
            "inspectionResults",
            "Lcom/bosch/ebike/diagnostic/data/serviceinspection/ServiceInspectionResult;",
            "(Lcom/bosch/ebike/diagnostic/data/serviceinspection/ServiceInspectionResult;)V",
            "getInspectionResults",
            "()Lcom/bosch/ebike/diagnostic/data/serviceinspection/ServiceInspectionResult;",
            "bdp-domain"
      }
   )
   public static final class ServiceInspectionDetails extends EntryDetail {
      @NotNull
      private final ServiceInspectionResult inspectionResults;

      public ServiceInspectionDetails(@NotNull ServiceInspectionResult inspectionResults) {
         super(null);
         Intrinsics.checkNotNullParameter(inspectionResults, "inspectionResults");
         this.inspectionResults = inspectionResults;
      }

      @NotNull
      public final ServiceInspectionResult getInspectionResults() {
         return this.inspectionResults;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail$SoftwareUpdateDetails;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail;",
            "softwareUpdateResult",
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/SoftwareUpdateResult;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/SoftwareUpdateResult;)V",
            "getSoftwareUpdateResult",
            "()Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/SoftwareUpdateResult;",
            "bdp-domain"
      }
   )
   public static final class SoftwareUpdateDetails extends EntryDetail {
      @NotNull
      private final SoftwareUpdateResult softwareUpdateResult;

      public SoftwareUpdateDetails(@NotNull SoftwareUpdateResult softwareUpdateResult) {
         super(null);
         Intrinsics.checkNotNullParameter(softwareUpdateResult, "softwareUpdateResult");
         this.softwareUpdateResult = softwareUpdateResult;
      }

      @NotNull
      public final SoftwareUpdateResult getSoftwareUpdateResult() {
         return this.softwareUpdateResult;
      }
   }
}
