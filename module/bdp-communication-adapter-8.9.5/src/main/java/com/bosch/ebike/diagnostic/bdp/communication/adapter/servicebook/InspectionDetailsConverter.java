package com.bosch.ebike.diagnostic.bdp.communication.adapter.servicebook;

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.ServiceInspectionDetails;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.BikeInformation;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.EntryDetails;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.EntryDetailsInspection;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.EntryDetailsInspectionResult;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.EntryDetailsInspectionResultServices;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.InspectionResult;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceBookCategoryType;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceBookTypeVariant;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordResponseItem;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategory;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategoryType;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceAction;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceActionResult;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceInspectionResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J.\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002J(\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\u0013\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u00050\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u001c\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u00052\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u0002J\u0014\u0010\u001b\u001a\u0004\u0018\u00010\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\nH\u0002J\u0014\u0010\b\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J(\u0010\u001e\u001a\u001a\u0012\u0004\u0012\u00020\u0013\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u00050\u001f2\u0006\u0010\u0010\u001a\u00020 H\u0002J&\u0010!\u001a\u0004\u0018\u00010\n2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u00052\u0006\u0010\u0011\u001a\u00020\u000fH\u0002J\u0014\u0010#\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006H\u0002J.\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010*\u001a\u0004\u0018\u00010(H\u0016J\u001c\u0010+\u001a\u00020\u00182\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u0005H\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006,",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/InspectionDetailsConverter;",
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/DetailsConverter;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail$ServiceInspectionDetails;",
         "()V",
         "bdpCategoryToObcCategory",
         "",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryType;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookCategoryType;",
         "serviceActionResultToInspectionResult",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/ServiceActionResult;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;",
         "addToMapIfPresent",
         "",
         "map",
         "",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/ServiceAction;",
         "inspectionResult",
         "action",
         "createInspections",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategory;",
         "item",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordResponseItem;",
         "createServiceActionToResultsMap",
         "services",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsInspectionResultServices;",
         "fromObcCategory",
         "type",
         "inspectionResultToServiceActionResult",
         "actionResult",
         "toBdpDetailsFromVersionOne",
         "toCategoryServiceActionsPair",
         "Lkotlin/Pair;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsInspectionResult;",
         "toInspectionResult",
         "serviceActionToResult",
         "toObcCategory",
         "toObcDetails",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetails;",
         "entryDetails",
         "bdpVersion",
         "",
         "brandName",
         "oemBikeId",
         "toObcServices",
         "bdp-communication-adapter"
   }
)
@ExperimentalUnsignedTypes
public final class InspectionDetailsConverter extends DetailsConverter<ServiceInspectionDetails> {
   @NotNull
   private final Map<InspectionCategoryType, ServiceBookCategoryType> bdpCategoryToObcCategory;
   @NotNull
   private final Map<ServiceActionResult, InspectionResult> serviceActionResultToInspectionResult;

   public InspectionDetailsConverter() {
      Pair[] pairs = new Pair[]{
         TuplesKt.to(InspectionCategoryType.REMOTE, ServiceBookCategoryType.rEMOTE),
         TuplesKt.to(InspectionCategoryType.DRIVE_UNIT, ServiceBookCategoryType.dRIVEUNIT),
         TuplesKt.to(InspectionCategoryType.BATTERY, ServiceBookCategoryType.bATTERY),
         TuplesKt.to(InspectionCategoryType.HEAD_UNIT, ServiceBookCategoryType.hEADUNIT),
         TuplesKt.to(InspectionCategoryType.ABS, ServiceBookCategoryType.aBS),
         TuplesKt.to(InspectionCategoryType.BCM, ServiceBookCategoryType.bCM),
         TuplesKt.to(InspectionCategoryType.REMOTE_BLE, ServiceBookCategoryType.rEMOTEBLE),
         TuplesKt.to(InspectionCategoryType.HEAD_UNIT_BLE, ServiceBookCategoryType.hEADUNITBLE),
         TuplesKt.to(InspectionCategoryType.MISC, ServiceBookCategoryType.mISC)
      };
      this.bdpCategoryToObcCategory = MapsKt.mapOf(pairs);
      pairs = new Pair[]{
         TuplesKt.to(ServiceActionResult.NOT_CHECKED, InspectionResult.nOTCHECKED),
         TuplesKt.to(ServiceActionResult.CHECKED_AND_OK, InspectionResult.cHECKEDANDOK),
         TuplesKt.to(ServiceActionResult.CHECKED_AND_NOT_OK, InspectionResult.cHECKEDANDNOTOK),
         TuplesKt.to(ServiceActionResult.CHECKED_AND_REPAIRED, InspectionResult.cHECKEDANDREPAIRED)
      };
      this.serviceActionResultToInspectionResult = MapsKt.mapOf(pairs);
   }

   @NotNull
   public EntryDetails toObcDetails(
      @NotNull ServiceInspectionDetails entryDetails, @Nullable String bdpVersion, @Nullable String brandName, @Nullable String oemBikeId
   ) {
      Intrinsics.checkNotNullParameter(entryDetails, "entryDetails");
      Map $this$map$iv = entryDetails.getInspectionResults().getInspections();
      Map $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList($this$map$iv.size());

      for (Object item$iv$iv0 : $this$mapTo$iv$iv.entrySet()) {
         Entry item$iv$iv = (Entry)item$iv$iv0;
         Entry entry = item$iv$iv;
         Collection destination = destination$iv$iv;
         ServiceBookCategoryType categoryType = this.toObcCategory(((InspectionCategory)entry.getKey()).getType());
         ServiceBookTypeVariant typeVariant = this.toObcTypeVariant(((InspectionCategory)entry.getKey()).getTypeVariant());
         EntryDetailsInspectionResult inspectionResult;
         if (categoryType == null) {
            inspectionResult = null;
         } else {
            EntryDetailsInspectionResultServices services = this.toObcServices((Map<ServiceAction, ? extends ServiceActionResult>)entry.getValue());
            String categoryName = InspectionDetailsConverterKt.access$asString(((InspectionCategory)entry.getKey()).getCategoryName());
            inspectionResult = new EntryDetailsInspectionResult(categoryType, services, typeVariant, categoryName);
         }

         destination.add(inspectionResult);
      }

      List inspections = CollectionsKt.filterNotNull((Iterable & List)destination$iv$iv);
      EntryDetailsInspection details = new EntryDetailsInspection(entryDetails.getInspectionResults().getNote(), inspections);
      BikeInformation bikeInformation = this.getBikeDetails(brandName, oemBikeId);
      return new EntryDetails(2, bdpVersion, bikeInformation, null, details, null, null, null, null, 488, null);
   }

   @NotNull
   protected ServiceInspectionDetails toBdpDetailsFromVersionOne(@NotNull ServiceRecordResponseItem item) {
      String noteValue;
      label11: {
         Intrinsics.checkNotNullParameter(item, "item");
         EntryDetailsInspection inspection = item.getAttributes().getDetails().getInspection();
         if (inspection != null) {
            noteValue = inspection.getNote();
            if (noteValue != null) {
               break label11;
            }
         }

         noteValue = "";
      }

      String note = noteValue;
      Map inspections = this.createInspections(item);
      ServiceInspectionResult inspectionResults = new ServiceInspectionResult(note, inspections);
      return new ServiceInspectionDetails(inspectionResults);
   }

   private final InspectionResult toInspectionResult(Map<ServiceAction, ? extends ServiceActionResult> serviceActionToResult, ServiceAction action) {
      return serviceActionToResult.containsKey(action)
         ? this.serviceActionResultToInspectionResult((ServiceActionResult)serviceActionToResult.get(action))
         : null;
   }

   private final InspectionResult serviceActionResultToInspectionResult(ServiceActionResult actionResult) {
      return this.serviceActionResultToInspectionResult.get(actionResult);
   }

   private final ServiceActionResult inspectionResultToServiceActionResult(InspectionResult actionResult) {
      Iterable $this$firstOrNull$iv = this.serviceActionResultToInspectionResult.entrySet();
      Iterator iterator = $this$firstOrNull$iv.iterator();

      Object matchingEntry;
      while (true) {
         if (iterator.hasNext()) {
            Object element$iv = iterator.next();
            Entry it = (Entry)element$iv;
            if (it.getValue() != actionResult) {
               continue;
            }

            matchingEntry = element$iv;
            break;
         }

         matchingEntry = null;
         break;
      }

      return (Entry)matchingEntry != null ? (ServiceActionResult)((Entry)matchingEntry).getKey() : null;
   }

   private final EntryDetailsInspectionResultServices toObcServices(Map<ServiceAction, ? extends ServiceActionResult> serviceActionToResult) {
      InspectionResult headUnitCheckDesignCover = this.toInspectionResult(serviceActionToResult, ServiceAction.HEAD_UNIT_CHECK_DESIGN_COVER);
      InspectionResult headUnitCheckTurnOnOffBike = this.toInspectionResult(serviceActionToResult, ServiceAction.HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE);
      InspectionResult headUnitCheckButtons = this.toInspectionResult(serviceActionToResult, ServiceAction.HEAD_UNIT_CHECK_BUTTONS);
      InspectionResult headUnitCheckContacts = this.toInspectionResult(serviceActionToResult, ServiceAction.HEAD_UNIT_CHECK_CONTACTS);
      InspectionResult headUnitCheckMounting = this.toInspectionResult(serviceActionToResult, ServiceAction.HEAD_UNIT_CHECK_MOUNTING);
      InspectionResult headUnitCheckCables = this.toInspectionResult(serviceActionToResult, ServiceAction.HEAD_UNIT_CHECK_CABLES);
      InspectionResult remoteControlTurnOnOff = this.toInspectionResult(serviceActionToResult, ServiceAction.REMOTE_CONTROL_TURN_ON_OFF);
      InspectionResult remoteControlCheckButtons = this.toInspectionResult(serviceActionToResult, ServiceAction.REMOTE_CONTROL_CHECK_BUTTONS);
      InspectionResult remoteControlCheckMounting = this.toInspectionResult(serviceActionToResult, ServiceAction.REMOTE_CONTROL_CHECK_MOUNTING);
      InspectionResult remoteControlCheckCables = this.toInspectionResult(serviceActionToResult, ServiceAction.REMOTE_CONTROL_CHECK_CABLES);
      InspectionResult remoteControlCheckDesignCover = this.toInspectionResult(serviceActionToResult, ServiceAction.REMOTE_CONTROL_CHECK_DESIGN_COVER);
      InspectionResult batteryCheckMountingAndLock = this.toInspectionResult(serviceActionToResult, ServiceAction.BATTERY_CHECK_MOUNTING_AND_LOCK);
      InspectionResult batteryCheckTurnOnOffBike = this.toInspectionResult(serviceActionToResult, ServiceAction.BATTERY_CHECK_TURN_ON_OFF_BIKE);
      InspectionResult batteryCheckCoverCap = this.toInspectionResult(serviceActionToResult, ServiceAction.BATTERY_CHECK_COVER_CAP);
      InspectionResult batteryCheckHousing = this.toInspectionResult(serviceActionToResult, ServiceAction.BATTERY_CHECK_HOUSING);
      InspectionResult batteryCheckCablesAndContacts = this.toInspectionResult(serviceActionToResult, ServiceAction.BATTERY_CHECK_CABLES_AND_CONTACTS);
      InspectionResult driveUnitCheckDesignCover = this.toInspectionResult(serviceActionToResult, ServiceAction.DRIVE_UNIT_CHECK_DESIGN_COVER);
      InspectionResult driveUnitCheckMounting = this.toInspectionResult(serviceActionToResult, ServiceAction.DRIVE_UNIT_CHECK_MOUNTING);
      InspectionResult driveUnitCheckCrankGuides = this.toInspectionResult(serviceActionToResult, ServiceAction.DRIVE_UNIT_CHECK_CRANK_GUIDES);
      InspectionResult driveUnitCheckCablesAndContacts = this.toInspectionResult(serviceActionToResult, ServiceAction.DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS);
      InspectionResult driveUnitCheckChainringIntakeAndLockring = this.toInspectionResult(
         serviceActionToResult, ServiceAction.DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING
      );
      InspectionResult driveUnitCheckChainringDamaged = this.toInspectionResult(serviceActionToResult, ServiceAction.DRIVE_UNIT_CHECK_CHAINRING_DAMAGED);
      InspectionResult driveUnitCheckBearingAndUpgrade = this.toInspectionResult(serviceActionToResult, ServiceAction.DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE);
      InspectionResult driveUnitCheckSpeedSensorAndMagnetPosition = this.toInspectionResult(
         serviceActionToResult, ServiceAction.DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION
      );
      InspectionResult absCheckIndicatorLampWorking = this.toInspectionResult(serviceActionToResult, ServiceAction.ABS_CHECK_INDICATOR_LAMP_WORKING);
      InspectionResult absCheckControlUnitMounting = this.toInspectionResult(serviceActionToResult, ServiceAction.ABS_CHECK_CONTROL_UNIT_MOUNTING);
      InspectionResult absCheckControlUnitDamaged = this.toInspectionResult(serviceActionToResult, ServiceAction.ABS_CHECK_CONTROL_UNIT_DAMAGED);
      InspectionResult absCheckSpeedSensors = this.toInspectionResult(serviceActionToResult, ServiceAction.ABS_CHECK_SPEED_SENSORS);
      InspectionResult absCheckCables = this.toInspectionResult(serviceActionToResult, ServiceAction.ABS_CHECK_CABLES);
      InspectionResult absCheckBrakeSystemWaterproofErosionNoise = this.toInspectionResult(
         serviceActionToResult, ServiceAction.ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE
      );
      InspectionResult bcmCheckHousing = this.toInspectionResult(serviceActionToResult, ServiceAction.BCM_CHECK_HOUSING);
      InspectionResult bcmCheckMounting = this.toInspectionResult(serviceActionToResult, ServiceAction.BCM_CHECK_MOUNTING);
      InspectionResult bcmCheckCables = this.toInspectionResult(serviceActionToResult, ServiceAction.BCM_CHECK_CABLES);
      InspectionResult bcmCheckConnections = this.toInspectionResult(serviceActionToResult, ServiceAction.BCM_CHECK_CONNECTIONS);
      InspectionResult bhu3200CheckHousing = this.toInspectionResult(serviceActionToResult, ServiceAction.BHU3200_CHECK_HOUSING);
      InspectionResult bhu3200CheckContacts = this.toInspectionResult(serviceActionToResult, ServiceAction.BHU3200_CHECK_CONTACTS);
      InspectionResult bhu3200CheckMounting = this.toInspectionResult(serviceActionToResult, ServiceAction.BHU3200_CHECK_MOUNTING);
      InspectionResult brc3300CheckButtons = this.toInspectionResult(serviceActionToResult, ServiceAction.BRC3300_CHECK_BUTTONS);
      InspectionResult brc3300CheckMounting = this.toInspectionResult(serviceActionToResult, ServiceAction.BRC3300_CHECK_MOUNTING);
      InspectionResult brc3300CheckCables = this.toInspectionResult(serviceActionToResult, ServiceAction.BRC3300_CHECK_CABLES);
      InspectionResult miscUpdateSoftware = this.toInspectionResult(serviceActionToResult, ServiceAction.MISC_UPDATE_SOFTWARE);
      InspectionResult miscPerformTestDrive = this.toInspectionResult(serviceActionToResult, ServiceAction.MISC_PERFORM_TEST_DRIVE);
      InspectionResult miscCheckWalkAssistAndLight = this.toInspectionResult(serviceActionToResult, ServiceAction.MISC_CHECK_WALK_ASSIST_AND_LIGHT);
      InspectionResult miscCheckLight = this.toInspectionResult(serviceActionToResult, ServiceAction.MISC_CHECK_LIGHT);
      InspectionResult miscUpdateServiceInterval = this.toInspectionResult(serviceActionToResult, ServiceAction.MISC_UPDATE_SERVICE_INTERVAL);
      return new EntryDetailsInspectionResultServices(
         headUnitCheckDesignCover,
         headUnitCheckTurnOnOffBike,
         headUnitCheckButtons,
         headUnitCheckContacts,
         headUnitCheckMounting,
         headUnitCheckCables,
         remoteControlTurnOnOff,
         remoteControlCheckButtons,
         remoteControlCheckMounting,
         remoteControlCheckCables,
         remoteControlCheckDesignCover,
         batteryCheckMountingAndLock,
         batteryCheckTurnOnOffBike,
         batteryCheckCoverCap,
         batteryCheckHousing,
         batteryCheckCablesAndContacts,
         driveUnitCheckDesignCover,
         driveUnitCheckMounting,
         driveUnitCheckCrankGuides,
         driveUnitCheckCablesAndContacts,
         driveUnitCheckChainringIntakeAndLockring,
         driveUnitCheckChainringDamaged,
         driveUnitCheckBearingAndUpgrade,
         driveUnitCheckSpeedSensorAndMagnetPosition,
         absCheckIndicatorLampWorking,
         absCheckControlUnitMounting,
         absCheckControlUnitDamaged,
         absCheckSpeedSensors,
         absCheckCables,
         absCheckBrakeSystemWaterproofErosionNoise,
         bcmCheckHousing,
         bcmCheckMounting,
         bcmCheckCables,
         bcmCheckConnections,
         brc3300CheckButtons,
         brc3300CheckMounting,
         brc3300CheckCables,
         bhu3200CheckHousing,
         bhu3200CheckContacts,
         bhu3200CheckMounting,
         miscUpdateSoftware,
         miscPerformTestDrive,
         miscCheckWalkAssistAndLight,
         miscCheckLight,
         miscUpdateServiceInterval
      );
   }

   private final ServiceBookCategoryType toObcCategory(InspectionCategoryType type) {
      return this.bdpCategoryToObcCategory.get(type);
   }

   private final InspectionCategoryType fromObcCategory(ServiceBookCategoryType type) {
      Iterable $this$firstOrNull$iv = this.bdpCategoryToObcCategory.entrySet();
      Iterator iterator = $this$firstOrNull$iv.iterator();

      Object matchingEntry;
      while (true) {
         if (iterator.hasNext()) {
            Object element$iv = iterator.next();
            Entry it = (Entry)element$iv;
            if (it.getValue() != type) {
               continue;
            }

            matchingEntry = element$iv;
            break;
         }

         matchingEntry = null;
         break;
      }

      return (Entry)matchingEntry != null ? (InspectionCategoryType)((Entry)matchingEntry).getKey() : null;
   }

   private final Map<InspectionCategory, Map<ServiceAction, ServiceActionResult>> createInspections(ServiceRecordResponseItem item) {
      EntryDetailsInspection inspection = item.getAttributes().getDetails().getInspection();
      if (inspection != null) {
         List inspectionResults = inspection.getInspections();
         if (inspectionResults != null) {
            Iterable $this$associate$iv = inspectionResults;
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
            Iterable $this$associateTo$iv$iv = $this$associate$iv;
            Map destination$iv$iv = new LinkedHashMap(capacity$iv);

            for (Object element$iv$iv : $this$associateTo$iv$iv) {
               Map destination = destination$iv$iv;
               EntryDetailsInspectionResult it = (EntryDetailsInspectionResult)element$iv$iv;
               Pair categoryServiceActions = this.toCategoryServiceActionsPair(it);
               destination.put(categoryServiceActions.getFirst(), categoryServiceActions.getSecond());
            }

            return destination$iv$iv;
         }
      }

      return MapsKt.emptyMap();
   }

   private final Pair<InspectionCategory, Map<ServiceAction, ServiceActionResult>> toCategoryServiceActionsPair(EntryDetailsInspectionResult inspectionResult) {
      InspectionCategoryType type = this.fromObcCategory(inspectionResult.getCategoryType());
      TYPE_VARIANT typeVariant = this.fromObcTypeVariant(inspectionResult.getTypeVariant());
      InspectionCategory categoryValue;
      InspectionCategoryType categoryType = type;
      if (type == null) {
         categoryType = InspectionCategoryType.MISC;
      }

      categoryValue = new InspectionCategory(
         categoryType, typeVariant, null, InspectionDetailsConverterKt.access$toCategoryName(inspectionResult.getProductName())
      );
      InspectionCategory category = categoryValue;
      Map serviceActionToResults = this.createServiceActionToResultsMap(inspectionResult.getServices());
      return new Pair<>(category, serviceActionToResults);
   }

   private final Map<ServiceAction, ServiceActionResult> createServiceActionToResultsMap(EntryDetailsInspectionResultServices services) {
      Map result = new LinkedHashMap();
      this.addToMapIfPresent(result, services.getHEAD_UNIT_CHECK_DESIGN_COVER(), ServiceAction.HEAD_UNIT_CHECK_DESIGN_COVER);
      this.addToMapIfPresent(result, services.getHEAD_UNIT_CHECK_TURN_ON_OFF_BIKE(), ServiceAction.HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE);
      this.addToMapIfPresent(result, services.getHEAD_UNIT_CHECK_BUTTONS(), ServiceAction.HEAD_UNIT_CHECK_BUTTONS);
      this.addToMapIfPresent(result, services.getHEAD_UNIT_CHECK_CONTACTS(), ServiceAction.HEAD_UNIT_CHECK_CONTACTS);
      this.addToMapIfPresent(result, services.getHEAD_UNIT_CHECK_MOUNTING(), ServiceAction.HEAD_UNIT_CHECK_MOUNTING);
      this.addToMapIfPresent(result, services.getHEAD_UNIT_CHECK_CABLES(), ServiceAction.HEAD_UNIT_CHECK_CABLES);
      this.addToMapIfPresent(result, services.getREMOTE_CONTROL_TURN_ON_OFF(), ServiceAction.REMOTE_CONTROL_TURN_ON_OFF);
      this.addToMapIfPresent(result, services.getREMOTE_CONTROL_CHECK_BUTTONS(), ServiceAction.REMOTE_CONTROL_CHECK_BUTTONS);
      this.addToMapIfPresent(result, services.getREMOTE_CONTROL_CHECK_MOUNTING(), ServiceAction.REMOTE_CONTROL_CHECK_MOUNTING);
      this.addToMapIfPresent(result, services.getREMOTE_CONTROL_CHECK_CABLES(), ServiceAction.REMOTE_CONTROL_CHECK_CABLES);
      this.addToMapIfPresent(result, services.getREMOTE_CONTROL_CHECK_DESIGN_COVER(), ServiceAction.REMOTE_CONTROL_CHECK_DESIGN_COVER);
      this.addToMapIfPresent(result, services.getBATTERY_CHECK_MOUNTING_AND_LOCK(), ServiceAction.BATTERY_CHECK_MOUNTING_AND_LOCK);
      this.addToMapIfPresent(result, services.getBATTERY_CHECK_TURN_ON_OFF_BIKE(), ServiceAction.BATTERY_CHECK_TURN_ON_OFF_BIKE);
      this.addToMapIfPresent(result, services.getBATTERY_CHECK_COVER_CAP(), ServiceAction.BATTERY_CHECK_COVER_CAP);
      this.addToMapIfPresent(result, services.getBATTERY_CHECK_HOUSING(), ServiceAction.BATTERY_CHECK_HOUSING);
      this.addToMapIfPresent(result, services.getBATTERY_CHECK_CABLES_AND_CONTACTS(), ServiceAction.BATTERY_CHECK_CABLES_AND_CONTACTS);
      this.addToMapIfPresent(result, services.getDRIVE_UNIT_CHECK_DESIGN_COVER(), ServiceAction.DRIVE_UNIT_CHECK_DESIGN_COVER);
      this.addToMapIfPresent(result, services.getDRIVE_UNIT_CHECK_MOUNTING(), ServiceAction.DRIVE_UNIT_CHECK_MOUNTING);
      this.addToMapIfPresent(result, services.getDRIVE_UNIT_CHECK_CRANK_GUIDES(), ServiceAction.DRIVE_UNIT_CHECK_CRANK_GUIDES);
      this.addToMapIfPresent(result, services.getDRIVE_UNIT_CHECK_CABLES_AND_CONTACTS(), ServiceAction.DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS);
      this.addToMapIfPresent(result, services.getDRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING(), ServiceAction.DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING);
      this.addToMapIfPresent(result, services.getDRIVE_UNIT_CHECK_CHAINRING_DAMAGED(), ServiceAction.DRIVE_UNIT_CHECK_CHAINRING_DAMAGED);
      this.addToMapIfPresent(result, services.getDRIVE_UNIT_CHECK_BEARING_AND_UPGRADE(), ServiceAction.DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE);
      this.addToMapIfPresent(
         result, services.getDRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION(), ServiceAction.DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION
      );
      this.addToMapIfPresent(result, services.getABS_CHECK_INDICATOR_LAMP_WORKING(), ServiceAction.ABS_CHECK_INDICATOR_LAMP_WORKING);
      this.addToMapIfPresent(result, services.getABS_CHECK_CONTROL_UNIT_MOUNTING(), ServiceAction.ABS_CHECK_CONTROL_UNIT_MOUNTING);
      this.addToMapIfPresent(result, services.getABS_CHECK_CONTROL_UNIT_DAMAGED(), ServiceAction.ABS_CHECK_CONTROL_UNIT_DAMAGED);
      this.addToMapIfPresent(result, services.getABS_CHECK_SPEED_SENSORS(), ServiceAction.ABS_CHECK_SPEED_SENSORS);
      this.addToMapIfPresent(result, services.getABS_CHECK_CABLES(), ServiceAction.ABS_CHECK_CABLES);
      this.addToMapIfPresent(
         result, services.getABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE(), ServiceAction.ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE
      );
      this.addToMapIfPresent(result, services.getBCM_CHECK_HOUSING(), ServiceAction.BCM_CHECK_HOUSING);
      this.addToMapIfPresent(result, services.getBCM_CHECK_MOUNTING(), ServiceAction.BCM_CHECK_MOUNTING);
      this.addToMapIfPresent(result, services.getBCM_CHECK_CABLES(), ServiceAction.BCM_CHECK_CABLES);
      this.addToMapIfPresent(result, services.getBCM_CHECK_CONNECTIONS(), ServiceAction.BCM_CHECK_CONNECTIONS);
      this.addToMapIfPresent(result, services.getBRC3300_CHECK_BUTTONS(), ServiceAction.BRC3300_CHECK_BUTTONS);
      this.addToMapIfPresent(result, services.getBRC3300_CHECK_MOUNTING(), ServiceAction.BRC3300_CHECK_MOUNTING);
      this.addToMapIfPresent(result, services.getBRC3300_CHECK_CABLES(), ServiceAction.BRC3300_CHECK_CABLES);
      this.addToMapIfPresent(result, services.getBHU3200_CHECK_HOUSING(), ServiceAction.BHU3200_CHECK_HOUSING);
      this.addToMapIfPresent(result, services.getBHU3200_CHECK_CONTACTS(), ServiceAction.BHU3200_CHECK_CONTACTS);
      this.addToMapIfPresent(result, services.getBHU3200_CHECK_MOUNTING(), ServiceAction.BHU3200_CHECK_MOUNTING);
      this.addToMapIfPresent(result, services.getMISC_UPDATE_SOFTWARE(), ServiceAction.MISC_UPDATE_SOFTWARE);
      this.addToMapIfPresent(result, services.getMISC_PERFORM_TEST_DRIVE(), ServiceAction.MISC_PERFORM_TEST_DRIVE);
      this.addToMapIfPresent(result, services.getMISC_CHECK_WALK_ASSIST_AND_LIGHT(), ServiceAction.MISC_CHECK_WALK_ASSIST_AND_LIGHT);
      this.addToMapIfPresent(result, services.getMISC_CHECK_LIGHT(), ServiceAction.MISC_CHECK_LIGHT);
      this.addToMapIfPresent(result, services.getMISC_UPDATE_SERVICE_INTERVAL(), ServiceAction.MISC_UPDATE_SERVICE_INTERVAL);
      return result;
   }

   private final void addToMapIfPresent(Map<ServiceAction, ServiceActionResult> map, InspectionResult inspectionResult, ServiceAction action) {
      if (inspectionResult != null) {
         ServiceActionResult result = this.inspectionResultToServiceActionResult(inspectionResult);
         if (result != null) {
            map.put(action, result);
         }
      }
   }
}
