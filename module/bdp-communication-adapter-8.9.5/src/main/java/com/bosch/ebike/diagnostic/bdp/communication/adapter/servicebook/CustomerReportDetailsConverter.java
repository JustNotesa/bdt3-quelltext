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
      EntryDetailsCustomerReportMetaData metaData = this.createMetaData(bdpVersion);
      CustomerReportBike customerReportBike = this.createCustomerReportBike(entryDetails.getReportData(), entryDetails.getEncodedSupportModeChartImage());
      DeactivatedRecords deactivatedRecords = this.toObcDeactivatedRecords(entryDetails.getDeactivatedServiceBookEntries());
      NextServiceData nextServiceDataForDays = entryDetails.getNextServiceData();
      Long daysNextService = nextServiceDataForDays != null ? nextServiceDataForDays.getDaysNextService() : null;
      NextServiceData nextServiceDataForMeters = entryDetails.getNextServiceData();
      EntryDetailsCustomerReport details = new EntryDetailsCustomerReport(
         metaData, customerReportBike, deactivatedRecords, new NextServiceInformation(daysNextService, nextServiceDataForMeters != null ? nextServiceDataForMeters.getMetersNextService() : null)
      );
      BikeInformation bikeInformation = this.getBikeDetails(brandName, oemBikeId);
      return new EntryDetails(2, bdpVersion, bikeInformation, null, null, null, null, details, null, 376, null);
   }

   @NotNull
   protected CustomerReportDetails toBdpDetailsFromVersionOne(@NotNull ServiceRecordResponseItem item) {
      CustomerReportBike bike;
      List rawList;
      label72: {
         Intrinsics.checkNotNullParameter(item, "item");
         EntryDetailsCustomerReport customerReportWithBike = item.getAttributes().getDetails().getCustomerReport();
         bike = customerReportWithBike != null ? customerReportWithBike.getBike() : null;
         if (bike != null) {
            CustomerReportBikeInformation bikeInformation = bike.getBikeInformation();
            if (bikeInformation != null) {
               rawList = bikeInformation.getDatapointValues();
               break label72;
            }
         }

         rawList = null;
      }

      List systemDetails;
      label67: {
         systemDetails = this.dataPointValuesToDiagnosticDetails(rawList);
         if (bike != null) {
            CustomerReportAdditionalInformation additionalInformation = bike.getAdditionalInformation();
            if (additionalInformation != null) {
               rawList = additionalInformation.getDatapointValues();
               break label67;
            }
         }

         rawList = null;
      }

      List dependencyList;
      RideStatisticsData rideStatistics;
      List componentDataList;
      Set supportModes;
      label61: {
         dependencyList = this.dataPointValuesToDiagnosticDetails(rawList);
         rideStatistics = this.createBdpRideStatistics(bike != null ? bike.getStatistics() : null);
         componentDataList = this.createBdpComponentData(bike != null ? bike.getComponents() : null);
         supportModes = this.createBdpSupportModes(bike != null ? bike.getSupportModes() : null);
         if (bike != null) {
            CustomerReportStatistics statistics = bike.getStatistics();
            if (statistics != null) {
               rawList = statistics.getChartData();
               break label61;
            }
         }

         rawList = null;
      }

      List chartData;
      GeneralStatisticsData generalStatistics;
      DeactivatedRecords deactivatedRecords;
      NextServiceData newNextServiceData;
      Long daysNextService;
      label55: {
         chartData = this.createBdpChartData(rawList);
         generalStatistics = this.createBdpGeneralStatistics(item.getAttributes().getOdometerValue());
         EntryDetailsCustomerReport customerReport = item.getAttributes().getDetails().getCustomerReport();
         deactivatedRecords = customerReport != null ? customerReport.getDeactivatedRecords() : null;

         EntryDetailsCustomerReport customerReportForNextService = item.getAttributes().getDetails().getCustomerReport();
         if (customerReportForNextService != null) {
            NextServiceInformation nextServiceInformation = customerReportForNextService.getNextServiceInformation();
            if (nextServiceInformation != null) {
               daysNextService = nextServiceInformation.getDaysNextService();
               break label55;
            }
         }

         daysNextService = null;
      }

      Long metersNextService;
      label50: {
         EntryDetailsCustomerReport customerReportForMeters = item.getAttributes().getDetails().getCustomerReport();
         if (customerReportForMeters != null) {
            NextServiceInformation metersNextServiceInformation = customerReportForMeters.getNextServiceInformation();
            if (metersNextServiceInformation != null) {
               metersNextService = metersNextServiceInformation.getMetersNextService();
               break label50;
            }
         }

         metersNextService = null;
      }

      newNextServiceData = new NextServiceData(daysNextService, metersNextService, null, 4, null);
      NextServiceData nextServiceData = newNextServiceData;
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
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            CustomerReportSupportMode it = (CustomerReportSupportMode)item$iv$iv;
            Collection destination = destination$iv$iv;
            Boolean rawBoolean = it.isActive();
            boolean active = rawBoolean != null ? rawBoolean : false;
            String rawId = it.getId();
            if (rawId == null) {
               rawId = "-";
            }

            String id = rawId;
            Integer rawVersion = it.getVersion();
            int version = rawVersion != null ? rawVersion : 0;
            String rawShortName = it.getShortName();
            if (rawShortName == null) {
               rawShortName = "-";
            }

            String shortName = rawShortName;
            String rawLongName = it.getLongName();
            if (rawLongName == null) {
               rawLongName = "-";
            }

            String longName = rawLongName;
            rawBoolean = it.isUserAdjusted();
            boolean userAdjusted = rawBoolean != null ? rawBoolean : false;
            destination.add(new IbdAssistMode(id, version, longName, shortName, 0, active, userAdjusted, 0, 0));
         }

         Set ibdAssistModes = CollectionsKt.toSet((Iterable & List)destination$iv$iv);
         if (ibdAssistModes != null) {
            return ibdAssistModes;
         }
      }

      return SetsKt.emptySet();
   }

   private final List<ReportComponentData> createBdpComponentData(List<CustomerReportComponent> components) {
      List issues;
      if (components != null) {
         Iterable $this$map$iv = components;
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            CustomerReportComponent it = (CustomerReportComponent)item$iv$iv;
            Collection destination = destination$iv$iv;
            TYPE_VARIANT typeVariant = this.getBdpTypeVariant(it.getTypeVariant());
            issues = it.getIssues();
            if (issues == null) {
               issues = CollectionsKt.emptyList();
            } else {
               Iterable $this$map$ivx = issues;
               Iterable $this$mapTo$iv$ivx = $this$map$ivx;
               var destination$iv$ivx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivx, 10));

               for (Object item$iv$ivx : $this$mapTo$iv$ivx) {
                  String id = (String)item$iv$ivx;
                  Collection issueDestination = destination$iv$ivx;
                  issueDestination.add(this.issueDetailsProvider.createBikeComponentIssue(Context.IBD, new BikeComponentIssueMetaData(id, null, 0, null, null, 30, null)));
               }

               issues = (List)destination$iv$ivx;
            }

            List mappedIssues = issues;
            List specialStates = CollectionsKt.listOfNotNull(this.toBdpSpecialState(it.getHighestSpecialState()));
            List detailGroups = it.getDatapointValues() != null
               ? CollectionsKt.listOf(
                  new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.COMPONENT_INFORMATION, this.dataPointValuesToDiagnosticDetails(it.getDatapointValues()))
               )
               : CollectionsKt.emptyList();
            Boolean rawConnected = it.getConnected();
            boolean connected = rawConnected != null ? rawConnected : false;
            ProductName productName = this.extractProductName(it.getProductName());
            destination.add(new ReportComponentData(typeVariant, detailGroups, productName, specialStates, mappedIssues, false, connected));
         }

         issues = (List)destination$iv$iv;
      } else {
         issues = CollectionsKt.emptyList();
      }

      return issues;
   }

   private final TYPE_VARIANT getBdpTypeVariant(ServiceBookTypeVariant obcType) {
      TYPE_VARIANT typeVariant = this.fromObcTypeVariant(obcType);
      if (obcType != null && typeVariant == null) {
         LOGGER.error("Unknown component type variant from OBC: " + obcType.getValue());
      }

      TYPE_VARIANT resultTypeVariant = typeVariant;
      if (typeVariant == null) {
         resultTypeVariant = TYPE_VARIANT.REMOTE_CONTROL_UNKNOWN;
      }

      return resultTypeVariant;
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

      Object rideStatsElement;
      RideStatistics parsedRideStats;
      label62: {
         List rideStatsDatapointValues = customerReportStatistics.getDatapointValues();
         if (rideStatsDatapointValues != null) {
            Iterable $this$firstOrNull$iv = rideStatsDatapointValues;
            Iterator it = $this$firstOrNull$iv.iterator();

            while (true) {
               if (!it.hasNext()) {
                  rideStatsElement = null;
                  break;
               }

               Object element$iv = it.next();
               CustomerReportDataPointValue itx = (CustomerReportDataPointValue)element$iv;
               if (Intrinsics.areEqual(itx.getId(), "DriveUnit/RideStatistics")) {
                  rideStatsElement = element$iv;
                  break;
               }
            }

            CustomerReportDataPointValue rideStatsDataPoint = (CustomerReportDataPointValue)rideStatsElement;
            if ((CustomerReportDataPointValue)rideStatsElement != null) {
               CustomerReportDataPointValue itx = rideStatsDataPoint;
               StringReader rideStatsReader;
               String rideStatsJson = itx.getValue();
               if (rideStatsJson == null) {
                  rideStatsJson = "";
               }

               rideStatsReader = new StringReader(rideStatsJson);
               StringReader reader = rideStatsReader;
               try {
                  parsedRideStats = this.jsonLib.readValue(reader, RideStatistics.class);
               } catch (java.io.IOException $e) {
                  throw CustomerReportDetailsConverter.<RuntimeException>$sneakyThrow($e);
               }
               break label62;
            }
         }

         parsedRideStats = null;
      }

      RideStatistics rideStats;
      Object averageCadenceElement;
      Short parsedAverageCadence;
      label50: {
         rideStats = parsedRideStats;
         List averageCadenceDatapointValues = customerReportStatistics.getDatapointValues();
         if (averageCadenceDatapointValues != null) {
            Iterable averageCadenceIterable = averageCadenceDatapointValues;
            Iterator averageCadenceIterator = averageCadenceIterable.iterator();

            while (true) {
               if (!averageCadenceIterator.hasNext()) {
                  averageCadenceElement = null;
                  break;
               }

               Object element$iv = averageCadenceIterator.next();
               CustomerReportDataPointValue it = (CustomerReportDataPointValue)element$iv;
               if (Intrinsics.areEqual(it.getId(), "DriveUnit/AverageRiderCadence")) {
                  averageCadenceElement = element$iv;
                  break;
               }
            }

            CustomerReportDataPointValue averageCadenceDataPoint = (CustomerReportDataPointValue)averageCadenceElement;
            if (averageCadenceDataPoint != null) {
               CustomerReportDataPointValue it = averageCadenceDataPoint;
               StringReader averageCadenceReader;
               String averageCadenceJson = it.getValue();
               if (averageCadenceJson == null) {
                  averageCadenceJson = "";
               }

               averageCadenceReader = new StringReader(averageCadenceJson);
               StringReader reader = averageCadenceReader;
               try {
                  parsedAverageCadence = this.jsonLib.readValue(reader, short.class);
               } catch (java.io.IOException $e) {
                  throw CustomerReportDetailsConverter.<RuntimeException>$sneakyThrow($e);
               }
               break label50;
            }
         }

         parsedAverageCadence = null;
      }

      Short averageCadence = parsedAverageCadence;
      if (rideStats != null && averageCadence != null) {
         int consumedEnergyMotorSupport = rideStats.getConsumedEnergyMotorSupport();
         int consumedEnergyOthers = rideStats.getConsumedEnergyOthers();
         Instant lastResetTimestamp = Instant.ofEpochSecond(rideStats.getLastResetTimestamp().getValue());
         Intrinsics.checkNotNullExpressionValue(lastResetTimestamp, "ofEpochSecond(rideStats.lastResetTimestamp.value)");
         return new RideStatisticsDataBes3(consumedEnergyMotorSupport, consumedEnergyOthers, lastResetTimestamp, rideStats.getTotalDistance(), rideStats.getTotalDistanceInOffMode(), averageCadence);
      } else {
         return null;
      }
   }

   private final List<AssistModeChartData> createBdpChartData(List<CustomerReportSupportModeChartData> chartData) {
      List chartDataList;
      if (chartData != null) {
         Iterable $this$map$iv = chartData;
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            CustomerReportSupportModeChartData it = (CustomerReportSupportModeChartData)item$iv$iv;
            Collection destination = destination$iv$iv;
            AssistModeChartData assistModeChartData;
            if (it.getDisplayName() != null) {
               ActualAssistModeChartData actualChartData;
               Integer distanceValue = it.getDistanceValue();
               int distance = distanceValue != null ? distanceValue : 0;
               Integer energyValue = it.getEnergyValue();
               int energy = energyValue != null ? energyValue : 0;
               String displayName = it.getDisplayName();
               if (displayName == null) {
                  displayName = "";
               }

               String tooltipName = it.getTooltipName();
               if (tooltipName == null) {
                  tooltipName = "";
               }

               actualChartData = new ActualAssistModeChartData(distance, energy, displayName, tooltipName);
               assistModeChartData = actualChartData;
            } else if (it.getEnergyValue() != null) {
               Integer otherDistanceValue = it.getDistanceValue();
               int otherDistance = otherDistanceValue != null ? otherDistanceValue : 0;
               Integer otherEnergyValue = it.getEnergyValue();
               assistModeChartData = new OtherAssistModeChartData(otherDistance, otherEnergyValue != null ? otherEnergyValue : 0);
            } else {
               Integer offDistanceValue = it.getDistanceValue();
               assistModeChartData = new OffAssistModeChartData(offDistanceValue != null ? offDistanceValue : 0);
            }

            destination.add(assistModeChartData);
         }

         chartDataList = (List)destination$iv$iv;
      } else {
         chartDataList = CollectionsKt.emptyList();
      }

      return chartDataList;
   }

   private final List<DiagnosticDetail<?>> dataPointValuesToDiagnosticDetails(List<CustomerReportDataPointValue> datapointValues) {
      List diagnosticDetails;
      if (datapointValues != null) {
         Iterable $this$mapNotNull$iv = datapointValues;
         Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
         var destination$iv$iv = new ArrayList();
         Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;

         for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
            Object element$iv$iv = element$iv$iv$iv;
            CustomerReportDataPointValue it = (CustomerReportDataPointValue)element$iv$iv;
            DiagnosticDetail detail = this.diagnosticDetail(it);
            if (detail != null) {
               Object it$iv$iv = detail;
               destination$iv$iv.add(it$iv$iv);
            }
         }

         diagnosticDetails = (List)destination$iv$iv;
      } else {
         diagnosticDetails = CollectionsKt.emptyList();
      }

      return diagnosticDetails;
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
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         ReportComponentData it = (ReportComponentData)item$iv$iv;
         Collection destination = destination$iv$iv;
         ServiceBookTypeVariant typeVariant = this.toObcTypeVariant(it.getTypeVariant());
         ComponentStateWrapper worstComponentState = SpecialStateUtils.getWorstComponentState(it.getRuntimeStates());
         SpecialState specialState = this.toObcSpecialState(worstComponentState != null ? worstComponentState.getComponentRuntimeState() : null);
         String productName = this.createObcProductName(it.getProductName());
         boolean connected = it.getConnected();
         Iterable $this$map$ivx = it.getIssues();
         Iterable $i$f$flatMap = $this$map$ivx;
         var destination$iv$ivx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivx, 10));

         for (Object item$iv$ivx : $i$f$flatMap) {
            Issue element$iv$iv = (Issue)item$iv$ivx;
            Collection issueIdsDestination = destination$iv$ivx;
            issueIdsDestination.add(element$iv$iv.getIssueId());
         }

         List issueIds = (List)destination$iv$ivx;
         Iterable $this$flatMap$iv = it.getContentList();
         Iterable contentList = $this$flatMap$iv;
         var destination$iv$ivxx = new ArrayList();

         for (Object element$iv$iv : contentList) {
            DiagnosticDetailsGroup group = (DiagnosticDetailsGroup)element$iv$iv;
            Iterable list$iv$iv = this.createDatapointValues(group.getDetails());
            CollectionsKt.addAll(destination$iv$ivxx, list$iv$iv);
         }

         List datapointValues = (List)destination$iv$ivxx;
         destination.add(new CustomerReportComponent(typeVariant, specialState, connected, productName, issueIds, datapointValues));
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
      Iterable $this$mapTo$iv$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();

      for (Object element$iv$iv : $this$mapTo$iv$iv) {
         AssistModeChartData it = (AssistModeChartData)element$iv$iv;
         if (it.getEnergyValue() >= 0 && it.getDistanceValue() >= 0) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$filter$iv = (Iterable & List)destination$iv$iv;
      $this$mapTo$iv$iv = $this$filter$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$filter$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         AssistModeChartData chartDataItem = (AssistModeChartData)item$iv$iv;
         Collection destination = destination$iv$iv;
         AssistModeChartData chartDataValue = chartDataItem;
         CustomerReportSupportModeChartData supportModeChartData;
         if (chartDataValue instanceof ActualAssistModeChartData) {
            supportModeChartData = new CustomerReportSupportModeChartData(
               chartDataItem.getDistanceValue(),
               chartDataItem.getEnergyValue(),
               ((ActualAssistModeChartData)chartDataItem).getDisplayName(),
               ((ActualAssistModeChartData)chartDataItem).getTooltipName()
            );
         } else if (chartDataValue instanceof OtherAssistModeChartData) {
            supportModeChartData = new CustomerReportSupportModeChartData(chartDataItem.getDistanceValue(), chartDataItem.getEnergyValue(), null, null, 12, null);
         } else {
            if (!(chartDataValue instanceof OffAssistModeChartData)) {
               throw new NoWhenBranchMatchedException();
            }

            supportModeChartData = new CustomerReportSupportModeChartData(chartDataItem.getDistanceValue(), null, null, null, 14, null);
         }

         destination.add(supportModeChartData);
      }

      List chartData = (List)destination$iv$iv;
      return new CustomerReportStatistics(chartData, datapointValues, encodedSupportModeChartImage);
   }

   private final List<CustomerReportSupportMode> createObcSupportModes(Set<IbdAssistMode> assistModes) {
      Iterable $this$map$iv = assistModes;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         IbdAssistMode it = (IbdAssistMode)item$iv$iv;
         Collection destination = destination$iv$iv;
         destination.add(
            new CustomerReportSupportMode(
               it.getActive(), it.getId(), it.getVersion(), it.getShortName(), it.getLongName(), null, it.getUserAdjusted(), 32, null
            )
         );
      }

      return (List<CustomerReportSupportMode>)destination$iv$iv;
   }

   private final List<CustomerReportDataPointValue> createDatapointValues(List<? extends DiagnosticDetail<?>> details) {
      Iterable $this$mapNotNull$iv = details;
      Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
      var destination$iv$iv = new ArrayList();
      Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;

      for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
         Object element$iv$iv = element$iv$iv$iv;
         DiagnosticDetail diagnosticDetail = (DiagnosticDetail)element$iv$iv;
         String it = this.detailToDataPointMapper.detailIdToCloudModelId(diagnosticDetail.getDetail());
         CustomerReportDataPointValue dataPointValue;
         if (it == null) {
            dataPointValue = null;
         } else {
            String serializedValue;
            try {
               serializedValue = this.jsonLib.writeValueAsString(diagnosticDetail.getValue());
            } catch (com.fasterxml.jackson.core.JsonProcessingException $e) {
               throw CustomerReportDetailsConverter.<RuntimeException>$sneakyThrow($e);
            }
            dataPointValue = new CustomerReportDataPointValue(it, serializedValue);
         }

         if (dataPointValue != null) {
            Object it$iv$iv = dataPointValue;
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

      DetailToDataPointMapper mapper = this.detailToDataPointMapper;
      String cloudModelId = it.getId();
      Intrinsics.checkNotNull(cloudModelId);
      DiagnosticDetailId mappedDetailId = mapper.cloudModelIdToDetailId(cloudModelId);
      if (mappedDetailId == null) {
         return null;
      }

      DiagnosticDetailId detailId = mappedDetailId;
      TypeToken type = detailId.getType();
      StringReader valueReader;
      String valueOrEmpty = it.getValue();
      if (valueOrEmpty == null) {
         valueOrEmpty = "";
      }

      valueReader = new StringReader(valueOrEmpty);
      StringReader reader = valueReader;
      Object parsedValue;
      if (Intrinsics.areEqual(detailId, new WrappedHardwareDetailId<>(SoftwareVersion.INSTANCE))) {
         try {
            parsedValue = this.jsonLib.readValue(reader, Semver.class);
         } catch (java.io.IOException $e) {
            throw CustomerReportDetailsConverter.<RuntimeException>$sneakyThrow($e);
         }
      } else {
         JavaType javaType = this.jsonLib.getTypeFactory().constructType(type.getType());
         try {
            parsedValue = this.jsonLib.readValue(reader, javaType);
         } catch (java.io.IOException $e) {
            throw CustomerReportDetailsConverter.<RuntimeException>$sneakyThrow($e);
         }
      }

      Object parsed = parsedValue;
      return this.detailConvert(detailId, parsed);
   }

   static {
      Logger logger = LoggerFactory.getLogger(CustomerReportDetailsConverter.class);
      Intrinsics.checkNotNullExpressionValue(logger, "getLogger(CustomerReport\u2026ilsConverter::class.java)");
      LOGGER = logger;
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
