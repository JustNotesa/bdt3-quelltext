package com.bosch.ebike.diagnostic.bdp.communication.adapter.servicebook;

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.DealerInformation;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EBikeInformation;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetails;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryType;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.ActuatorTestDetails;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.BikeIdChangeDetails;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.CustomerReportDetails;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.ServiceInspectionDetails;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.SoftwareUpdateDetails;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.BikeInformation;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordCreateBody;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordCreateBodyData;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordCreateBodyDataAttributes;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordIbd;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordResponseItem;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordType;
import com.google.inject.Inject;
import java.time.ZonedDateTime;
import java.util.UUID;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u000e\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 ",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ServiceBookEntryConverter;",
         "",
         "inspectionDetailsConverter",
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/InspectionDetailsConverter;",
         "componentTestDetailsConverter",
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ComponentTestDetailsConverter;",
         "softwareUpdateDetailsConverter",
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/SoftwareUpdateDetailsConverter;",
         "customerReportDetailsConverter",
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/CustomerReportDetailsConverter;",
         "bikeIdChangeDetailsConverter",
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/BikeIdChangeDetailsConverter;",
         "(Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/InspectionDetailsConverter;Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ComponentTestDetailsConverter;Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/SoftwareUpdateDetailsConverter;Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/CustomerReportDetailsConverter;Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/BikeIdChangeDetailsConverter;)V",
         "extractEBikeInformation",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EBikeInformation;",
         "item",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordResponseItem;",
         "toBdpDetails",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetails;",
         "type",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryType;",
         "toCreateEntryBody",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordCreateBody;",
         "entry",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
         "toEntryType",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordType;",
         "toObcDetails",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetails;",
         "toServiceBookEntry",
         "toServiceRecordType",
         "Companion",
         "bdp-communication-adapter"
   }
)
@ExperimentalUnsignedTypes
public final class ServiceBookEntryConverter {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;
      public static final int[] $EnumSwitchMapping$1;

      static {
         int[] entryTypeMapping = new int[com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryType.values().length];
         entryTypeMapping[com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryType.SERVICE_INSPECTION.ordinal()] = 1;
         entryTypeMapping[com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryType.COMPONENT_TEST.ordinal()] = 2;
         entryTypeMapping[com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryType.SOFTWARE_UPDATE.ordinal()] = 3;
         entryTypeMapping[com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryType.CUSTOMER_REPORT.ordinal()] = 4;
         entryTypeMapping[com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryType.BIKE_ID_CHANGE.ordinal()] = 5;
         $EnumSwitchMapping$0 = entryTypeMapping;
         int[] serviceRecordTypeMapping = new int[com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordType.values().length];
         serviceRecordTypeMapping[com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordType.inspection.ordinal()] = 1;
         serviceRecordTypeMapping[com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordType.actuatorMinusTest.ordinal()] = 2;
         serviceRecordTypeMapping[com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordType.softwareMinusUpdate.ordinal()] = 3;
         serviceRecordTypeMapping[com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordType.customerMinusReport.ordinal()] = 4;
         serviceRecordTypeMapping[com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordType.bikeMinusIdMinusChange.ordinal()] = 5;
         $EnumSwitchMapping$1 = serviceRecordTypeMapping;
      }
   }

   @NotNull
   public static final ServiceBookEntryConverter.Companion Companion = new ServiceBookEntryConverter.Companion(null);
   @NotNull
   private final InspectionDetailsConverter inspectionDetailsConverter;
   @NotNull
   private final ComponentTestDetailsConverter componentTestDetailsConverter;
   @NotNull
   private final SoftwareUpdateDetailsConverter softwareUpdateDetailsConverter;
   @NotNull
   private final CustomerReportDetailsConverter customerReportDetailsConverter;
   @NotNull
   private final BikeIdChangeDetailsConverter bikeIdChangeDetailsConverter;
   @NotNull
   public static final String FALLBACK_STRINGS = "";

   @Inject
   public ServiceBookEntryConverter(
      @NotNull InspectionDetailsConverter inspectionDetailsConverter,
      @NotNull ComponentTestDetailsConverter componentTestDetailsConverter,
      @NotNull SoftwareUpdateDetailsConverter softwareUpdateDetailsConverter,
      @NotNull CustomerReportDetailsConverter customerReportDetailsConverter,
      @NotNull BikeIdChangeDetailsConverter bikeIdChangeDetailsConverter
   ) {
      super();
      Intrinsics.checkNotNullParameter(inspectionDetailsConverter, "inspectionDetailsConverter");
      Intrinsics.checkNotNullParameter(componentTestDetailsConverter, "componentTestDetailsConverter");
      Intrinsics.checkNotNullParameter(softwareUpdateDetailsConverter, "softwareUpdateDetailsConverter");
      Intrinsics.checkNotNullParameter(customerReportDetailsConverter, "customerReportDetailsConverter");
      Intrinsics.checkNotNullParameter(bikeIdChangeDetailsConverter, "bikeIdChangeDetailsConverter");
      this.inspectionDetailsConverter = inspectionDetailsConverter;
      this.componentTestDetailsConverter = componentTestDetailsConverter;
      this.softwareUpdateDetailsConverter = softwareUpdateDetailsConverter;
      this.customerReportDetailsConverter = customerReportDetailsConverter;
      this.bikeIdChangeDetailsConverter = bikeIdChangeDetailsConverter;
   }

   @NotNull
   public final ServiceBookEntry toServiceBookEntry(@NotNull ServiceRecordResponseItem item) {
      Intrinsics.checkNotNullParameter(item, "item");
      EntryType type = this.toEntryType(item.getType());
      ZonedDateTime createdAt = item.getAttributes().getCreatedAt().toZonedDateTime();
      Long odometer = item.getAttributes().getOdometerValue();
      ServiceRecordIbd ibd = item.getAttributes().getIbd();
      String dealerName = ibd != null ? ibd.getName() : null;
      ServiceRecordIbd streetIbd = item.getAttributes().getIbd();
      String dealerStreet = streetIbd != null ? streetIbd.getStreet() : null;
      ServiceRecordIbd cityIbd = item.getAttributes().getIbd();
      DealerInformation dealerInformation = new DealerInformation(dealerName, dealerStreet, cityIbd != null ? cityIbd.getCity() : null);
      EntryDetails details = this.toBdpDetails(type, item);
      EBikeInformation eBikeInformation = this.extractEBikeInformation(item);
      String toolVersion = item.getAttributes().getDetails().getToolVersion();
      UUID entryId = item.getId();
      return new ServiceBookEntry(type, createdAt, odometer, dealerInformation, eBikeInformation, toolVersion, details, entryId);
   }

   @NotNull
   public final ServiceRecordCreateBody toCreateEntryBody(@NotNull ServiceBookEntry entry) {
      Intrinsics.checkNotNullParameter(entry, "entry");
      ServiceRecordType type = this.toServiceRecordType(entry.getEntryType());
      com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.EntryDetails details = this.toObcDetails(entry);
      String dealerName = entry.getDealerInformation().getName();
      if (dealerName == null) {
         dealerName = "";
      }

      String odometerValue = dealerName;
      String attributes = entry.getDealerInformation().getCity();
      String data = entry.getDealerInformation().getStreet();
      ServiceRecordIbd ibdData = new ServiceRecordIbd(odometerValue, data, attributes);
      Long odometerValuex = entry.getOdometer();
      ServiceRecordCreateBodyDataAttributes attributesx = new ServiceRecordCreateBodyDataAttributes(details, odometerValuex, ibdData);
      ServiceRecordCreateBodyData datax = new ServiceRecordCreateBodyData(type, attributesx);
      return new ServiceRecordCreateBody(datax);
   }

   private final EBikeInformation extractEBikeInformation(ServiceRecordResponseItem item) {
      BikeInformation bike = item.getAttributes().getDetails().getBike();
      String oemBikeId = bike != null ? bike.getOemBikeId() : null;
      bike = item.getAttributes().getDetails().getBike();
      String brandName = bike != null ? bike.getBrandId() : null;
      String bikeIdString = item.getAttributes().getBikeId().toString();
      Intrinsics.checkNotNullExpressionValue(bikeIdString, "item.attributes.bikeId.toString()");
      String systemId = bikeIdString;
      return new EBikeInformation(oemBikeId, brandName, systemId);
   }

   private final com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.EntryDetails toObcDetails(ServiceBookEntry entry) {
      String oemBikeId = entry.getEbikeInformation().getOemBikeId();
      String brandName = entry.getEbikeInformation().getBrandName();
      String bdpVersion = entry.getToolVersion();
      EntryDetails details = entry.getEntryDetails();
      com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.EntryDetails obcDetails;
      if (details instanceof ActuatorTestDetails) {
         obcDetails = this.componentTestDetailsConverter.toObcDetails((ActuatorTestDetails)details, bdpVersion, brandName, oemBikeId);
      } else if (details instanceof ServiceInspectionDetails) {
         obcDetails = this.inspectionDetailsConverter.toObcDetails((ServiceInspectionDetails)details, bdpVersion, brandName, oemBikeId);
      } else if (details instanceof SoftwareUpdateDetails) {
         obcDetails = this.softwareUpdateDetailsConverter.toObcDetails((SoftwareUpdateDetails)details, bdpVersion, brandName, oemBikeId);
      } else if (details instanceof CustomerReportDetails) {
         obcDetails = this.customerReportDetailsConverter.toObcDetails((CustomerReportDetails)details, bdpVersion, brandName, oemBikeId);
      } else {
         if (!(details instanceof BikeIdChangeDetails)) {
            throw new IllegalArgumentException("Given class is unknown: " + entry.getClass());
         }

         obcDetails = this.bikeIdChangeDetailsConverter.toObcDetails((BikeIdChangeDetails)details, bdpVersion, brandName, oemBikeId);
      }

      return obcDetails;
   }

   private final ServiceRecordType toServiceRecordType(EntryType type) {
      return switch (ServiceBookEntryConverter.WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
         case 1 -> ServiceRecordType.inspection;
         case 2 -> ServiceRecordType.actuatorMinusTest;
         case 3 -> ServiceRecordType.softwareMinusUpdate;
         case 4 -> ServiceRecordType.customerMinusReport;
         case 5 -> ServiceRecordType.bikeMinusIdMinusChange;
         default -> {
            String message = "type " + type + " not yet implemented";
            throw new NotImplementedError("An operation is not implemented: " + message);
         }
      };
   }

   private final EntryType toEntryType(ServiceRecordType type) {
      return switch (ServiceBookEntryConverter.WhenMappings.$EnumSwitchMapping$1[type.ordinal()]) {
         case 1 -> EntryType.SERVICE_INSPECTION;
         case 2 -> EntryType.COMPONENT_TEST;
         case 3 -> EntryType.SOFTWARE_UPDATE;
         case 4 -> EntryType.CUSTOMER_REPORT;
         case 5 -> EntryType.BIKE_ID_CHANGE;
         default -> {
            String message = "type " + type + " not yet implemented";
            throw new NotImplementedError("An operation is not implemented: " + message);
         }
      };
   }

   private final EntryDetails toBdpDetails(EntryType type, ServiceRecordResponseItem item) {
      return switch (ServiceBookEntryConverter.WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
         case 1 -> (EntryDetails)this.inspectionDetailsConverter.toBdpDetails(item);
         case 2 -> (EntryDetails)this.componentTestDetailsConverter.toBdpDetails(item);
         case 3 -> (EntryDetails)this.softwareUpdateDetailsConverter.toBdpDetails(item);
         case 4 -> (EntryDetails)this.customerReportDetailsConverter.toBdpDetails(item);
         case 5 -> (EntryDetails)this.bikeIdChangeDetailsConverter.toBdpDetails(item);
         default -> {
            String message = "type " + type + " not yet implemented";
            throw new NotImplementedError("An operation is not implemented: " + message);
         }
      };
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ServiceBookEntryConverter$Companion;",
            "",
            "()V",
            "FALLBACK_STRINGS",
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
}
