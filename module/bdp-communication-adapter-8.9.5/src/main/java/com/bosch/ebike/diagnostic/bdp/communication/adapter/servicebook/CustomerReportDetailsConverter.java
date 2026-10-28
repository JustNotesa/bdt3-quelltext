package com.bosch.ebike.diagnostic.bdp.communication.adapter.servicebook;

import com.bosch.ebike.bes3.messagebus.RideStatistics;
import com.bosch.ebike.bes3.messagebus.Timestamp;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentStateWrapper;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssueMetaData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.Issue;
import com.bosch.ebike.diagnostic.base.domain.framework.util.SpecialStateUtils;
import com.bosch.ebike.diagnostic.base.domain.service.common.issues.IssueDetailsProvider;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.DeactivatedServiceBookEntries;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.CustomerReportDetails;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.BikeInformation;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.CustomerReportAdditionalInformation;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.CustomerReportBike;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.CustomerReportBikeInformation;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.CustomerReportComponent;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.CustomerReportDataPointValue;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.CustomerReportStatistics;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.CustomerReportSupportMode;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.CustomerReportSupportModeChartData;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.DeactivatedRecords;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.EntryDetails;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.EntryDetailsCustomerReport;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.EntryDetailsCustomerReportMetaData;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.NextServiceInformation;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceBookTypeVariant;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordResponseItem;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.SpecialState;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName.Given;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName.UnknownName;
import com.bosch.ebike.diagnostic.domain.reports.NextServiceData;
import com.bosch.ebike.diagnostic.domain.reports.ReportComponentData;
import com.bosch.ebike.diagnostic.domain.reports.ReportData;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.SoftwareVersion;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailsGroup;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailsGroupType;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WrappedHardwareDetailId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.GeneralStatisticsData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsDataBes3;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData.ActualAssistModeChartData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData.OffAssistModeChartData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData.OtherAssistModeChartData;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.google.common.reflect.TypeToken;
import com.google.inject.Inject;
import com.vdurmont.semver4j.Semver;
import java.io.StringReader;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00d2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 V2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001VB\u000f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\fH\u0002J\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\fH\u0002J\u0017\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002\u00a2\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\fH\u0002J\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00110\fH\u0002J\u001a\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002J \u0010*\u001a\b\u0012\u0004\u0012\u00020+0\f2\u0010\u0010,\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030-0\fH\u0002J\u0012\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010)H\u0002J\u0010\u00101\u001a\u00020)2\u0006\u00102\u001a\u000203H\u0002J*\u00104\u001a\u00020\u001c2\b\u00105\u001a\u0004\u0018\u00010\u001a2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002J\u001c\u00107\u001a\b\u0012\u0004\u0012\u00020!0\f2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\"\u00109\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030-0\f2\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010\fH\u0002J,\u0010;\u001a\b\u0012\u0002\b\u0003\u0018\u00010-\"\u0004\b\u0000\u0010<2\f\u0010=\u001a\b\u0012\u0004\u0012\u0002H<0>2\b\u0010?\u001a\u0004\u0018\u00010@H\u0002J\u0016\u0010A\u001a\b\u0012\u0002\b\u0003\u0018\u00010-2\u0006\u00102\u001a\u00020+H\u0002J\u0012\u0010B\u001a\u0002032\b\u0010C\u001a\u0004\u0018\u00010)H\u0002J\u0012\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010GH\u0002J\u0012\u0010H\u001a\u00020I2\b\u0010J\u001a\u0004\u0018\u00010KH\u0002J\u0010\u0010L\u001a\u00020\u00022\u0006\u0010M\u001a\u00020NH\u0014J\u0012\u0010O\u001a\u00020K2\b\u0010P\u001a\u0004\u0018\u00010IH\u0002J.\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010)2\b\u0010T\u001a\u0004\u0018\u00010)2\b\u0010U\u001a\u0004\u0018\u00010)H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006W",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/CustomerReportDetailsConverter;",
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/DetailsConverter;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail$CustomerReportDetails;",
         "issueDetailsProvider",
         "Lcom/bosch/ebike/diagnostic/base/domain/service/common/issues/IssueDetailsProvider;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/service/common/issues/IssueDetailsProvider;)V",
         "detailToDataPointMapper",
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/DetailToDataPointMapper;",
         "jsonLib",
         "Lcom/fasterxml/jackson/databind/ObjectMapper;",
         "kotlin.jvm.PlatformType",
         "createBdpChartData",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData;",
         "chartData",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportSupportModeChartData;",
         "createBdpComponentData",
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportComponentData;",
         "components",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportComponent;",
         "createBdpGeneralStatistics",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/GeneralStatisticsData;",
         "odometerValue",
         "",
         "(Ljava/lang/Long;)Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/GeneralStatisticsData;",
         "createBdpRideStatistics",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsData;",
         "customerReportStatistics",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportStatistics;",
         "createBdpSupportModes",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistMode;",
         "supportModes",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportSupportMode;",
         "createComponentData",
         "componentDataList",
         "createCustomerReportBike",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportBike;",
         "reportData",
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;",
         "encodedSupportModeChartImage",
         "",
         "createDatapointValues",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/CustomerReportDataPointValue;",
         "details",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
         "createMetaData",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsCustomerReportMetaData;",
         "bdpVersion",
         "createObcProductName",
         "it",
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
         "createObcStatistics",
         "rideStatistics",
         "supportModesData",
         "createObcSupportModes",
         "assistModes",
         "dataPointValuesToDiagnosticDetails",
         "datapointValues",
         "detailConvert",
         "T",
         "id",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
         "value",
         "",
         "diagnosticDetail",
         "extractProductName",
         "name",
         "getBdpTypeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "obcType",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTypeVariant;",
         "toBdpDeactivatedServiceEntries",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DeactivatedServiceBookEntries;",
         "deactivatedRecords",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/DeactivatedRecords;",
         "toBdpDetailsFromVersionOne",
         "item",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordResponseItem;",
         "toObcDeactivatedRecords",
         "deactivatedServiceBookEntries",
         "toObcDetails",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetails;",
         "entryDetails",
         "brandName",
         "oemBikeId",
         "Companion",
         "bdp-communication-adapter"
   }
)
@ExperimentalUnsignedTypes
public final class CustomerReportDetailsConverter extends DetailsConverter<CustomerReportDetails> {
   @NotNull
   public static final CustomerReportDetailsConverter.Companion Companion = new CustomerReportDetailsConverter.Companion(null);
   @NotNull
   private final IssueDetailsProvider issueDetailsProvider;
   @NotNull
   private final DetailToDataPointMapper detailToDataPointMapper;
   private final ObjectMapper jsonLib;
   @NotNull
   public static final String NOT_AVAILABLE_STRING = "-";
   @NotNull
   private static final Logger LOGGER;

   @Inject
   public CustomerReportDetailsConverter(@NotNull IssueDetailsProvider issueDetailsProvider) {
      super();
      Intrinsics.checkNotNullParameter(issueDetailsProvider, "issueDetailsProvider");
      this.issueDetailsProvider = issueDetailsProvider;
      this.detailToDataPointMapper = new DetailToDataPointMapper();
      this.jsonLib = new ObjectMapper().registerModule(new ServiceBookCustomerReportDeserializer()).registerModule(new JavaTimeModule());
   }

   private final DeactivatedRecords toObcDeactivatedRecords(DeactivatedServiceBookEntries deactivatedServiceBookEntries) {
      return new DeactivatedRecords(
         deactivatedServiceBookEntries != null ? deactivatedServiceBookEntries.getNumber() : null,
         deactivatedServiceBookEntries != null ? deactivatedServiceBookEntries.getNextDeletionTime() : null
      );
   }

   private final DeactivatedServiceBookEntries toBdpDeactivatedServiceEntries(DeactivatedRecords deactivatedRecords) {
      return new DeactivatedServiceBookEntries(
         deactivatedRecords != null ? deactivatedRecords.getNumber() : null, deactivatedRecords != null ? deactivatedRecords.getNextDeletionTimestamp() : null
      );
   }

   @NotNull
   public EntryDetails toObcDetails(
      @NotNull CustomerReportDetails entryDetails, @Nullable String bdpVersion, @Nullable String brandName, @Nullable String oemBikeId
   ) {
      Intrinsics.checkNotNullParameter(entryDetails, "entryDetails");
      EntryDetailsCustomerReportMetaData var10002 = this.createMetaData(bdpVersion);
      CustomerReportBike var10003 = this.createCustomerReportBike(entryDetails.getReportData(), entryDetails.getEncodedSupportModeChartImage());
      DeactivatedRecords var10004 = this.toObcDeactivatedRecords(entryDetails.getDeactivatedServiceBookEntries());
      NextServiceData var10007 = entryDetails.getNextServiceData();
      Long var7 = var10007 != null ? var10007.getDaysNextService() : null;
      NextServiceData var10008 = entryDetails.getNextServiceData();
      EntryDetailsCustomerReport details = new EntryDetailsCustomerReport(
         var10002, var10003, var10004, new NextServiceInformation(var7, var10008 != null ? var10008.getMetersNextService() : null)
      );
      BikeInformation var6 = this.getBikeDetails(brandName, oemBikeId);
      return new EntryDetails(2, bdpVersion, var6, null, null, null, null, details, null, 376, null);
   }

   @NotNull
   protected CustomerReportDetails toBdpDetailsFromVersionOne(@NotNull ServiceRecordResponseItem item) {
      CustomerReportBike bike;
      List var14;
      label72: {
         Intrinsics.checkNotNullParameter(item, "item");
         EntryDetailsCustomerReport var10000 = item.getAttributes().getDetails().getCustomerReport();
         bike = var10000 != null ? var10000.getBike() : null;
         if (bike != null) {
            CustomerReportBikeInformation var10001 = bike.getBikeInformation();
            if (var10001 != null) {
               var14 = var10001.getDatapointValues();
               break label72;
            }
         }

         var14 = null;
      }

      List systemDetails;
      label67: {
         systemDetails = this.dataPointValuesToDiagnosticDetails(var14);
         if (bike != null) {
            CustomerReportAdditionalInformation var15 = bike.getAdditionalInformation();
            if (var15 != null) {
               var14 = var15.getDatapointValues();
               break label67;
            }
         }

         var14 = null;
      }

      List dependencyList;
      RideStatisticsData rideStatistics;
      List componentDataList;
      Set supportModes;
      label61: {
         dependencyList = this.dataPointValuesToDiagnosticDetails(var14);
         rideStatistics = this.createBdpRideStatistics(bike != null ? bike.getStatistics() : null);
         componentDataList = this.createBdpComponentData(bike != null ? bike.getComponents() : null);
         supportModes = this.createBdpSupportModes(bike != null ? bike.getSupportModes() : null);
         if (bike != null) {
            CustomerReportStatistics var17 = bike.getStatistics();
            if (var17 != null) {
               var14 = var17.getChartData();
               break label61;
            }
         }

         var14 = null;
      }

      List chartData;
      GeneralStatisticsData generalStatistics;
      DeactivatedRecords deactivatedRecords;
      NextServiceData var13;
      Long var20;
      label55: {
         chartData = this.createBdpChartData(var14);
         generalStatistics = this.createBdpGeneralStatistics(item.getAttributes().getOdometerValue());
         EntryDetailsCustomerReport var12 = item.getAttributes().getDetails().getCustomerReport();
         deactivatedRecords = var12 != null ? var12.getDeactivatedRecords() : null;

         EntryDetailsCustomerReport var10002 = item.getAttributes().getDetails().getCustomerReport();
         if (var10002 != null) {
            NextServiceInformation var19 = var10002.getNextServiceInformation();
            if (var19 != null) {
               var20 = var19.getDaysNextService();
               break label55;
            }
         }

         var20 = null;
      }

      Long var22;
      label50: {
         EntryDetailsCustomerReport var10003 = item.getAttributes().getDetails().getCustomerReport();
         if (var10003 != null) {
            NextServiceInformation var21 = var10003.getNextServiceInformation();
            if (var21 != null) {
               var22 = var21.getMetersNextService();
               break label50;
            }
         }

         var22 = null;
      }

      var13 = new NextServiceData(var20, var22, null, 4, null);
      NextServiceData nextServiceData = var13;
      return new CustomerReportDetails(
         new ReportData(systemDetails, componentDataList, supportModes, generalStatistics, rideStatistics, chartData, null, dependencyList),
         this.toBdpDeactivatedServiceEntries(deactivatedRecords),
         nextServiceData,
         null
      );
   }

   private final Set<IbdAssistMode> createBdpSupportModes(List<CustomerReportSupportMode> supportModes) {
      if (supportModes != null) {
         Iterable $this$map$iv = supportModes;
         int $i$f$map = 0;
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
         int $i$f$mapTo = 0;

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            CustomerReportSupportMode it = (CustomerReportSupportMode)item$iv$iv;
            Collection var17 = destination$iv$iv;
            int $i$a$$map$CustomerReportDetailsConverter$createBdpSupportModes$1 = 0;
            Boolean var10000 = it.isActive();
            boolean var11 = var10000 != null ? var10000 : false;
            String var18 = it.getId();
            if (var18 == null) {
               var18 = "-";
            }

            String var12 = var18;
            Integer var19 = it.getVersion();
            int var13 = var19 != null ? var19 : 0;
            String var20 = it.getShortName();
            if (var20 == null) {
               var20 = "-";
            }

            String var14 = var20;
            String var21 = it.getLongName();
            if (var21 == null) {
               var21 = "-";
            }

            String var15 = var21;
            var10000 = it.isUserAdjusted();
            boolean var16 = var10000 != null ? var10000 : false;
            var17.add(new IbdAssistMode(var12, var13, var15, var14, 0, var11, var16, 0, 0));
         }

         Set var23 = CollectionsKt.toSet((Iterable & List)destination$iv$iv);
         if (var23 != null) {
            return var23;
         }
      }

      return SetsKt.emptySet();
   }

   private final List<ReportComponentData> createBdpComponentData(List<CustomerReportComponent> components) {
      List var30;
      if (components != null) {
         Iterable $this$map$iv = components;
         int $i$f$map = 0;
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
         int $i$f$mapTo = 0;

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            CustomerReportComponent it = (CustomerReportComponent)item$iv$iv;
            Collection var25 = destination$iv$iv;
            int $i$a$$map$CustomerReportDetailsConverter$createBdpComponentData$1 = 0;
            TYPE_VARIANT var11 = this.getBdpTypeVariant(it.getTypeVariant());
            var30 = it.getIssues();
            if (var30 == null) {
               var30 = CollectionsKt.emptyList();
            } else {
               Iterable $this$map$ivx = var30;
               int $i$f$mapx = 0;
               Iterable $this$mapTo$iv$ivx = $this$map$ivx;
               var destination$iv$ivx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivx, 10));
               int $i$f$mapTox = 0;

               for (Object item$iv$ivx : $this$mapTo$iv$ivx) {
                  String id = (String)item$iv$ivx;
                  Collection var20 = destination$iv$ivx;
                  int $i$a$$map$CustomerReportDetailsConverter$createBdpComponentData$1$1 = 0;
                  var20.add(this.issueDetailsProvider.createBikeComponentIssue(Context.IBD, new BikeComponentIssueMetaData(id, null, 0, null, null, 30, null)));
               }

               var30 = (List)destination$iv$ivx;
            }

            List var22 = var30;
            List var23 = CollectionsKt.listOfNotNull(this.toBdpSpecialState(it.getHighestSpecialState()));
            List var24 = it.getDatapointValues() != null
               ? CollectionsKt.listOf(
                  new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.COMPONENT_INFORMATION, this.dataPointValuesToDiagnosticDetails(it.getDatapointValues()))
               )
               : CollectionsKt.emptyList();
            Boolean var29 = it.getConnected();
            boolean var26 = var29 != null ? var29 : false;
            ProductName var27 = this.extractProductName(it.getProductName());
            var25.add(new ReportComponentData(var11, var24, var27, var23, var22, false, var26));
         }

         var30 = (List)destination$iv$iv;
      } else {
         var30 = CollectionsKt.emptyList();
      }

      return var30;
   }

   private final TYPE_VARIANT getBdpTypeVariant(ServiceBookTypeVariant obcType) {
      TYPE_VARIANT typeVariant = this.fromObcTypeVariant(obcType);
      if (obcType != null && typeVariant == null) {
         LOGGER.error("Unknown component type variant from OBC: " + obcType.getValue());
      }

      TYPE_VARIANT var10000 = typeVariant;
      if (typeVariant == null) {
         var10000 = TYPE_VARIANT.REMOTE_CONTROL_UNKNOWN;
      }

      return var10000;
   }

   private final ProductName extractProductName(String name) {
      return name != null ? new Given(name) : UnknownName.INSTANCE;
   }

   private final GeneralStatisticsData createBdpGeneralStatistics(Long odometerValue) {
      return new GeneralStatisticsData(null, false, odometerValue, null, null);
   }

   private final RideStatisticsData createBdpRideStatistics(CustomerReportStatistics customerReportStatistics) {
      if (customerReportStatistics == null) {
         return null;
      }

      Object var24;
      RideStatistics var26;
      label62: {
         List var10000 = customerReportStatistics.getDatapointValues();
         if (var10000 != null) {
            Iterable $this$firstOrNull$iv = var10000;
            int $i$f$firstOrNull = 0;
            Iterator it = $this$firstOrNull$iv.iterator();

            while (true) {
               if (!it.hasNext()) {
                  var24 = null;
                  break;
               }

               Object element$iv = it.next();
               CustomerReportDataPointValue itx = (CustomerReportDataPointValue)element$iv;
               int $i$a$$firstOrNull$CustomerReportDetailsConverter$createBdpRideStatistics$rideStats$1 = 0;
               if (Intrinsics.areEqual(itx.getId(), "DriveUnit/RideStatistics")) {
                  var24 = element$iv;
                  break;
               }
            }

            CustomerReportDataPointValue var25 = (CustomerReportDataPointValue)var24;
            if ((CustomerReportDataPointValue)var24 != null) {
               CustomerReportDataPointValue itx = var25;
               int $i$a$$let$CustomerReportDetailsConverter$createBdpRideStatistics$rideStats$2 = 0;
               StringReader var27;
               String var10002 = itx.getValue();
               if (var10002 == null) {
                  var10002 = "";
               }

               var27 = new StringReader(var10002);
               StringReader reader = var27;
               try {
                  var26 = this.jsonLib.readValue(reader, RideStatistics.class);
               } catch (java.io.IOException $e) {
                  throw CustomerReportDetailsConverter.<RuntimeException>$sneakyThrow($e);
               }
               break label62;
            }
         }

         var26 = null;
      }

      RideStatistics rideStats;
      Object var28;
      Short var29;
      label50: {
         rideStats = var26;
         List var4 = customerReportStatistics.getDatapointValues();
         if (var4 != null) {
            Iterable var14 = var4;
            int $i$f$firstOrNull = 0;
            Iterator var19 = var14.iterator();

            while (true) {
               if (!var19.hasNext()) {
                  var28 = null;
                  break;
               }

               Object element$iv = var19.next();
               CustomerReportDataPointValue it = (CustomerReportDataPointValue)element$iv;
               int $i$a$$firstOrNull$CustomerReportDetailsConverter$createBdpRideStatistics$averageCadence$1 = 0;
               if (Intrinsics.areEqual(it.getId(), "DriveUnit/AverageRiderCadence")) {
                  var28 = element$iv;
                  break;
               }
            }

            CustomerReportDataPointValue var12 = (CustomerReportDataPointValue)var28;
            if (var12 != null) {
               CustomerReportDataPointValue it = var12;
               int $i$a$$let$CustomerReportDetailsConverter$createBdpRideStatistics$averageCadence$2 = 0;
               StringReader var30;
               String var31 = it.getValue();
               if (var31 == null) {
                  var31 = "";
               }

               var30 = new StringReader(var31);
               StringReader reader = var30;
               try {
                  var29 = this.jsonLib.readValue(reader, short.class);
               } catch (java.io.IOException $e) {
                  throw CustomerReportDetailsConverter.<RuntimeException>$sneakyThrow($e);
               }
               break label50;
            }
         }

         var29 = null;
      }

      Short averageCadence = var29;
      if (rideStats != null && averageCadence != null) {
         int var32 = rideStats.getConsumedEnergyMotorSupport();
         int var10003 = rideStats.getConsumedEnergyOthers();
         Instant var10004 = Instant.ofEpochSecond(rideStats.getLastResetTimestamp().getValue());
         Intrinsics.checkNotNullExpressionValue(var10004, "ofEpochSecond(rideStats.lastResetTimestamp.value)");
         return new RideStatisticsDataBes3(var32, var10003, var10004, rideStats.getTotalDistance(), rideStats.getTotalDistanceInOffMode(), averageCadence);
      } else {
         return null;
      }
   }

   private final List<AssistModeChartData> createBdpChartData(List<CustomerReportSupportModeChartData> chartData) {
      List var13;
      if (chartData != null) {
         Iterable $this$map$iv = chartData;
         int $i$f$map = 0;
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
         int $i$f$mapTo = 0;

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            CustomerReportSupportModeChartData it = (CustomerReportSupportModeChartData)item$iv$iv;
            Collection var11 = destination$iv$iv;
            int $i$a$$map$CustomerReportDetailsConverter$createBdpChartData$1 = 0;
            AssistModeChartData var12;
            if (it.getDisplayName() != null) {
               ActualAssistModeChartData var10000;
               Integer var10002 = it.getDistanceValue();
               int var14 = var10002 != null ? var10002 : 0;
               Integer var10003 = it.getEnergyValue();
               int var18 = var10003 != null ? var10003 : 0;
               String var10004 = it.getDisplayName();
               if (var10004 == null) {
                  var10004 = "";
               }

               String var10005 = it.getTooltipName();
               if (var10005 == null) {
                  var10005 = "";
               }

               var10000 = new ActualAssistModeChartData(var14, var18, var10004, var10005);
               var12 = var10000;
            } else if (it.getEnergyValue() != null) {
               Integer var15 = it.getDistanceValue();
               int var16 = var15 != null ? var15 : 0;
               Integer var19 = it.getEnergyValue();
               var12 = new OtherAssistModeChartData(var16, var19 != null ? var19 : 0);
            } else {
               Integer var17 = it.getDistanceValue();
               var12 = new OffAssistModeChartData(var17 != null ? var17 : 0);
            }

            var11.add(var12);
         }

         var13 = (List)destination$iv$iv;
      } else {
         var13 = CollectionsKt.emptyList();
      }

      return var13;
   }

   private final List<DiagnosticDetail<?>> dataPointValuesToDiagnosticDetails(List<CustomerReportDataPointValue> datapointValues) {
      List var17;
      if (datapointValues != null) {
         Iterable $this$mapNotNull$iv = datapointValues;
         int $i$f$mapNotNull = 0;
         Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
         var destination$iv$iv = new ArrayList();
         int $i$f$mapNotNullTo = 0;
         Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
         int $i$f$forEach = 0;

         for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
            Object element$iv$iv = element$iv$iv$iv;
            int $i$a$$forEach$CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = 0;
            CustomerReportDataPointValue it = (CustomerReportDataPointValue)element$iv$iv;
            int $i$a$$mapNotNull$CustomerReportDetailsConverter$dataPointValuesToDiagnosticDetails$1 = 0;
            DiagnosticDetail var10000 = this.diagnosticDetail(it);
            if (var10000 != null) {
               Object it$iv$iv = var10000;
               int $i$a$$let$CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = 0;
               destination$iv$iv.add(it$iv$iv);
            }
         }

         var17 = (List)destination$iv$iv;
      } else {
         var17 = CollectionsKt.emptyList();
      }

      return var17;
   }

   private final CustomerReportBike createCustomerReportBike(ReportData reportData, String encodedSupportModeChartImage) {
      return new CustomerReportBike(
         new CustomerReportBikeInformation(this.createDatapointValues(reportData.getSystemDataList())),
         new CustomerReportAdditionalInformation(this.createDatapointValues(reportData.getDependencyList())),
         this.createObcSupportModes(reportData.getAssistModes()),
         this.createObcStatistics(reportData.getRideStatistics(), reportData.getAssistModeChart(), encodedSupportModeChartImage),
         this.createComponentData(reportData.getComponentDataList())
      );
   }

   private final List<CustomerReportComponent> createComponentData(List<ReportComponentData> componentDataList) {
      Iterable $this$map$iv = componentDataList;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         ReportComponentData it = (ReportComponentData)item$iv$iv;
         Collection var27 = destination$iv$iv;
         int $i$a$$map$CustomerReportDetailsConverter$createComponentData$1 = 0;
         ServiceBookTypeVariant var11 = this.toObcTypeVariant(it.getTypeVariant());
         ComponentStateWrapper var10001 = SpecialStateUtils.getWorstComponentState(it.getRuntimeStates());
         SpecialState var12 = this.toObcSpecialState(var10001 != null ? var10001.getComponentRuntimeState() : null);
         String var13 = this.createObcProductName(it.getProductName());
         boolean var14 = it.getConnected();
         Iterable $this$map$ivx = it.getIssues();
         int $i$f$mapx = 0;
         Iterable $i$f$flatMap = $this$map$ivx;
         var destination$iv$ivx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivx, 10));
         int $i$f$mapTox = 0;

         for (Object item$iv$ivx : $i$f$flatMap) {
            Issue element$iv$iv = (Issue)item$iv$ivx;
            Collection var23 = destination$iv$ivx;
            int $i$a$$map$CustomerReportDetailsConverter$createComponentData$1$1 = 0;
            var23.add(element$iv$iv.getIssueId());
         }

         List var25 = (List)destination$iv$ivx;
         Iterable $this$flatMap$iv = it.getContentList();
         int $i$f$flatMapx = 0;
         Iterable var31 = $this$flatMap$iv;
         var destination$iv$ivxx = new ArrayList();
         int $i$f$flatMapTo = 0;

         for (Object element$iv$iv : var31) {
            DiagnosticDetailsGroup group = (DiagnosticDetailsGroup)element$iv$iv;
            int $i$a$$flatMap$CustomerReportDetailsConverter$createComponentData$1$2 = 0;
            Iterable list$iv$iv = this.createDatapointValues(group.getDetails());
            CollectionsKt.addAll(destination$iv$ivxx, list$iv$iv);
         }

         List var32 = (List)destination$iv$ivxx;
         var27.add(new CustomerReportComponent(var11, var12, var14, var13, var25, var32));
      }

      return (List<CustomerReportComponent>)destination$iv$iv;
   }

   private final String createObcProductName(ProductName it) {
      return it instanceof Given ? ((Given)it).getName() : "";
   }

   private final CustomerReportStatistics createObcStatistics(
      RideStatisticsData rideStatistics, List<? extends AssistModeChartData> supportModesData, String encodedSupportModeChartImage
   ) {
      List datapointValues = new ArrayList();
      if (rideStatistics instanceof RideStatisticsDataBes3) {
         RideStatistics rideStatsBike = RideStatistics.newBuilder()
            .setConsumedEnergyMotorSupport(((RideStatisticsDataBes3)rideStatistics).getConsumedEnergyMotorSupportWh())
            .setConsumedEnergyOthers(((RideStatisticsDataBes3)rideStatistics).getConsumedEnergyOthersWh())
            .setTotalDistance(((RideStatisticsDataBes3)rideStatistics).getTotalDistanceMeter())
            .setLastResetTimestamp(Timestamp.newBuilder().setValue(((RideStatisticsDataBes3)rideStatistics).getLastReset().getEpochSecond()).build())
            .setTotalDistanceInOffMode(((RideStatisticsDataBes3)rideStatistics).getTotalDistanceInOffModeMeter())
            .build();
         String serializedRideStatsValue;
         try {
            serializedRideStatsValue = this.jsonLib.writeValueAsString(rideStatsBike);
         } catch (com.fasterxml.jackson.core.JsonProcessingException $e) {
            throw CustomerReportDetailsConverter.<RuntimeException>$sneakyThrow($e);
         }
         String serializedAverageCadenceValue;
         try {
            serializedAverageCadenceValue = this.jsonLib.writeValueAsString(((RideStatisticsDataBes3)rideStatistics).getAverageRiderCadence());
         } catch (com.fasterxml.jackson.core.JsonProcessingException $e) {
            throw CustomerReportDetailsConverter.<RuntimeException>$sneakyThrow($e);
         }
         datapointValues.add(new CustomerReportDataPointValue("DriveUnit/RideStatistics", serializedRideStatsValue));
         datapointValues.add(new CustomerReportDataPointValue("DriveUnit/AverageRiderCadence", serializedAverageCadenceValue));
      }

      Iterable $this$filter$iv = supportModesData;
      int $i$f$filter = 0;
      Iterable $this$mapTo$iv$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$mapTo$iv$iv) {
         AssistModeChartData it = (AssistModeChartData)element$iv$iv;
         int $i$a$$filter$CustomerReportDetailsConverter$createObcStatistics$chartData$1 = 0;
         if (it.getEnergyValue() >= 0 && it.getDistanceValue() >= 0) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$filter$iv = (Iterable & List)destination$iv$iv;
      $i$f$filter = 0;
      $this$mapTo$iv$iv = $this$filter$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$filter$iv, 10));
      $i$f$filterTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         AssistModeChartData var27 = (AssistModeChartData)item$iv$iv;
         Collection var16 = destination$iv$iv;
         int $i$a$$map$CustomerReportDetailsConverter$createObcStatistics$chartData$2 = 0;
         AssistModeChartData var15 = var27;
         CustomerReportSupportModeChartData var10000;
         if (var15 instanceof ActualAssistModeChartData) {
            var10000 = new CustomerReportSupportModeChartData(
               var27.getDistanceValue(),
               var27.getEnergyValue(),
               ((ActualAssistModeChartData)var27).getDisplayName(),
               ((ActualAssistModeChartData)var27).getTooltipName()
            );
         } else if (var15 instanceof OtherAssistModeChartData) {
            var10000 = new CustomerReportSupportModeChartData(var27.getDistanceValue(), var27.getEnergyValue(), null, null, 12, null);
         } else {
            if (!(var15 instanceof OffAssistModeChartData)) {
               throw new NoWhenBranchMatchedException();
            }

            var10000 = new CustomerReportSupportModeChartData(var27.getDistanceValue(), null, null, null, 14, null);
         }

         var16.add(var10000);
      }

      List chartData = (List)destination$iv$iv;
      return new CustomerReportStatistics(chartData, datapointValues, encodedSupportModeChartImage);
   }

   private final List<CustomerReportSupportMode> createObcSupportModes(Set<IbdAssistMode> assistModes) {
      Iterable $this$map$iv = assistModes;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         IbdAssistMode it = (IbdAssistMode)item$iv$iv;
         Collection var11 = destination$iv$iv;
         int $i$a$$map$CustomerReportDetailsConverter$createObcSupportModes$1 = 0;
         var11.add(
            new CustomerReportSupportMode(
               it.getActive(), it.getId(), it.getVersion(), it.getShortName(), it.getLongName(), null, it.getUserAdjusted(), 32, null
            )
         );
      }

      return (List<CustomerReportSupportMode>)destination$iv$iv;
   }

   private final List<CustomerReportDataPointValue> createDatapointValues(List<? extends DiagnosticDetail<?>> details) {
      Iterable $this$mapNotNull$iv = details;
      int $i$f$mapNotNull = 0;
      Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$mapNotNullTo = 0;
      Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
      int $i$f$forEach = 0;

      for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
         Object element$iv$iv = element$iv$iv$iv;
         int $i$a$$forEach$CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = 0;
         DiagnosticDetail diagnosticDetail = (DiagnosticDetail)element$iv$iv;
         int $i$a$$mapNotNull$CustomerReportDetailsConverter$createDatapointValues$1 = 0;
         String it = this.detailToDataPointMapper.detailIdToCloudModelId(diagnosticDetail.getDetail());
         int $i$a$$let$CustomerReportDetailsConverter$createDatapointValues$1$1 = 0;
         CustomerReportDataPointValue var10000;
         if (it == null) {
            var10000 = null;
         } else {
            String serializedValue;
            try {
               serializedValue = this.jsonLib.writeValueAsString(diagnosticDetail.getValue());
            } catch (com.fasterxml.jackson.core.JsonProcessingException $e) {
               throw CustomerReportDetailsConverter.<RuntimeException>$sneakyThrow($e);
            }
            var10000 = new CustomerReportDataPointValue(it, serializedValue);
         }

         if (var10000 != null) {
            Object it$iv$iv = var10000;
            int $i$a$$let$CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = 0;
            destination$iv$iv.add(it$iv$iv);
         }
      }

      return CollectionsKt.toList(destination$iv$iv);
   }

   private final EntryDetailsCustomerReportMetaData createMetaData(String bdpVersion) {
      return new EntryDetailsCustomerReportMetaData(OffsetDateTime.now(), bdpVersion, "102.1.1");
   }

   private final <T> DiagnosticDetail<?> detailConvert(DiagnosticDetailId<T> id, Object value) {
      return value != null && id.getType().getRawType().isInstance(value) ? new DiagnosticDetail(id, value) : (DiagnosticDetail)null;
   }

   private final DiagnosticDetail<?> diagnosticDetail(CustomerReportDataPointValue it) {
      if (it.getId() == null) {
         return null;
      }

      DetailToDataPointMapper var10000 = this.detailToDataPointMapper;
      String var10001 = it.getId();
      Intrinsics.checkNotNull(var10001);
      DiagnosticDetailId var7 = var10000.cloudModelIdToDetailId(var10001);
      if (var7 == null) {
         return null;
      }

      DiagnosticDetailId detailId = var7;
      TypeToken type = detailId.getType();
      StringReader var8;
      String var10002 = it.getValue();
      if (var10002 == null) {
         var10002 = "";
      }

      var8 = new StringReader(var10002);
      StringReader reader = var8;
      Object var9;
      if (Intrinsics.areEqual(detailId, new WrappedHardwareDetailId<>(SoftwareVersion.INSTANCE))) {
         try {
            var9 = this.jsonLib.readValue(reader, Semver.class);
         } catch (java.io.IOException $e) {
            throw CustomerReportDetailsConverter.<RuntimeException>$sneakyThrow($e);
         }
      } else {
         JavaType javaType = this.jsonLib.getTypeFactory().constructType(type.getType());
         try {
            var9 = this.jsonLib.readValue(reader, javaType);
         } catch (java.io.IOException $e) {
            throw CustomerReportDetailsConverter.<RuntimeException>$sneakyThrow($e);
         }
      }

      Object parsed = var9;
      return this.detailConvert(detailId, parsed);
   }

   static {
      Logger var10000 = LoggerFactory.getLogger(CustomerReportDetailsConverter.class);
      Intrinsics.checkNotNullExpressionValue(var10000, "getLogger(CustomerReport\u2026ilsConverter::class.java)");
      LOGGER = var10000;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/CustomerReportDetailsConverter$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "NOT_AVAILABLE_STRING",
            "",
            "bdp-communication-adapter"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException $sneakyThrow(Throwable t) throws T {
      throw (T)t; // Kotlin kennt keine geprüften Ausnahmen: unverändert weiterwerfen
   }
}
