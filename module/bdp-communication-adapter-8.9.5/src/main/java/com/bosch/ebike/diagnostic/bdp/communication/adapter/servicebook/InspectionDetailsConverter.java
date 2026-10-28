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
      Pair[] var1 = new Pair[]{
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
      this.bdpCategoryToObcCategory = MapsKt.mapOf(var1);
      var1 = new Pair[]{
         TuplesKt.to(ServiceActionResult.NOT_CHECKED, InspectionResult.nOTCHECKED),
         TuplesKt.to(ServiceActionResult.CHECKED_AND_OK, InspectionResult.cHECKEDANDOK),
         TuplesKt.to(ServiceActionResult.CHECKED_AND_NOT_OK, InspectionResult.cHECKEDANDNOTOK),
         TuplesKt.to(ServiceActionResult.CHECKED_AND_REPAIRED, InspectionResult.cHECKEDANDREPAIRED)
      };
      this.serviceActionResultToInspectionResult = MapsKt.mapOf(var1);
   }

   @NotNull
   public EntryDetails toObcDetails(
      @NotNull ServiceInspectionDetails entryDetails, @Nullable String bdpVersion, @Nullable String brandName, @Nullable String oemBikeId
   ) {
      Intrinsics.checkNotNullParameter(entryDetails, "entryDetails");
      Map $this$map$iv = entryDetails.getInspectionResults().getInspections();
      int $i$f$map = 0;
      Map $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList($this$map$iv.size());
      int $i$f$mapTo = 0;

      for (Object item$iv$iv0 : $this$mapTo$iv$iv.entrySet()) {
         Entry item$iv$iv = (Entry)item$iv$iv0;
         Entry entry = item$iv$iv;
         Collection var19 = destination$iv$iv;
         int $i$a$$map$InspectionDetailsConverter$toObcDetails$inspections$1 = 0;
         ServiceBookCategoryType categoryType = this.toObcCategory(((InspectionCategory)entry.getKey()).getType());
         ServiceBookTypeVariant typeVariant = this.toObcTypeVariant(((InspectionCategory)entry.getKey()).getTypeVariant());
         EntryDetailsInspectionResult var10000;
         if (categoryType == null) {
            var10000 = null;
         } else {
            EntryDetailsInspectionResultServices services = this.toObcServices((Map<ServiceAction, ? extends ServiceActionResult>)entry.getValue());
            String var18 = InspectionDetailsConverterKt.access$asString(((InspectionCategory)entry.getKey()).getCategoryName());
            var10000 = new EntryDetailsInspectionResult(categoryType, services, typeVariant, var18);
         }

         var19.add(var10000);
      }

      List inspections = CollectionsKt.filterNotNull((Iterable & List)destination$iv$iv);
      EntryDetailsInspection details = new EntryDetailsInspection(entryDetails.getInspectionResults().getNote(), inspections);
      BikeInformation var21 = this.getBikeDetails(brandName, oemBikeId);
      return new EntryDetails(2, bdpVersion, var21, null, details, null, null, null, null, 488, null);
   }

   @NotNull
   protected ServiceInspectionDetails toBdpDetailsFromVersionOne(@NotNull ServiceRecordResponseItem item) {
      String var5;
      label11: {
         Intrinsics.checkNotNullParameter(item, "item");
         EntryDetailsInspection var10000 = item.getAttributes().getDetails().getInspection();
         if (var10000 != null) {
            var5 = var10000.getNote();
            if (var5 != null) {
               break label11;
            }
         }

         var5 = "";
      }

      String note = var5;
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
      int $i$f$firstOrNull = 0;
      Iterator var4 = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (var4.hasNext()) {
            Object element$iv = var4.next();
            Entry it = (Entry)element$iv;
            int $i$a$$firstOrNull$InspectionDetailsConverter$inspectionResultToServiceActionResult$1 = 0;
            if (it.getValue() != actionResult) {
               continue;
            }

            var10000 = element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      return (Entry)var10000 != null ? (ServiceActionResult)((Entry)var10000).getKey() : null;
   }

   private final EntryDetailsInspectionResultServices toObcServices(Map<ServiceAction, ? extends ServiceActionResult> serviceActionToResult) {
      InspectionResult var2 = this.toInspectionResult(serviceActionToResult, ServiceAction.HEAD_UNIT_CHECK_DESIGN_COVER);
      InspectionResult var3 = this.toInspectionResult(serviceActionToResult, ServiceAction.HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE);
      InspectionResult var4 = this.toInspectionResult(serviceActionToResult, ServiceAction.HEAD_UNIT_CHECK_BUTTONS);
      InspectionResult var5 = this.toInspectionResult(serviceActionToResult, ServiceAction.HEAD_UNIT_CHECK_CONTACTS);
      InspectionResult var6 = this.toInspectionResult(serviceActionToResult, ServiceAction.HEAD_UNIT_CHECK_MOUNTING);
      InspectionResult var7 = this.toInspectionResult(serviceActionToResult, ServiceAction.HEAD_UNIT_CHECK_CABLES);
      InspectionResult var8 = this.toInspectionResult(serviceActionToResult, ServiceAction.REMOTE_CONTROL_TURN_ON_OFF);
      InspectionResult var9 = this.toInspectionResult(serviceActionToResult, ServiceAction.REMOTE_CONTROL_CHECK_BUTTONS);
      InspectionResult var10 = this.toInspectionResult(serviceActionToResult, ServiceAction.REMOTE_CONTROL_CHECK_MOUNTING);
      InspectionResult var11 = this.toInspectionResult(serviceActionToResult, ServiceAction.REMOTE_CONTROL_CHECK_CABLES);
      InspectionResult var12 = this.toInspectionResult(serviceActionToResult, ServiceAction.REMOTE_CONTROL_CHECK_DESIGN_COVER);
      InspectionResult var13 = this.toInspectionResult(serviceActionToResult, ServiceAction.BATTERY_CHECK_MOUNTING_AND_LOCK);
      InspectionResult var14 = this.toInspectionResult(serviceActionToResult, ServiceAction.BATTERY_CHECK_TURN_ON_OFF_BIKE);
      InspectionResult var15 = this.toInspectionResult(serviceActionToResult, ServiceAction.BATTERY_CHECK_COVER_CAP);
      InspectionResult var16 = this.toInspectionResult(serviceActionToResult, ServiceAction.BATTERY_CHECK_HOUSING);
      InspectionResult var17 = this.toInspectionResult(serviceActionToResult, ServiceAction.BATTERY_CHECK_CABLES_AND_CONTACTS);
      InspectionResult var18 = this.toInspectionResult(serviceActionToResult, ServiceAction.DRIVE_UNIT_CHECK_DESIGN_COVER);
      InspectionResult var19 = this.toInspectionResult(serviceActionToResult, ServiceAction.DRIVE_UNIT_CHECK_MOUNTING);
      InspectionResult var20 = this.toInspectionResult(serviceActionToResult, ServiceAction.DRIVE_UNIT_CHECK_CRANK_GUIDES);
      InspectionResult var21 = this.toInspectionResult(serviceActionToResult, ServiceAction.DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS);
      InspectionResult var22 = this.toInspectionResult(serviceActionToResult, ServiceAction.DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING);
      InspectionResult var23 = this.toInspectionResult(serviceActionToResult, ServiceAction.DRIVE_UNIT_CHECK_CHAINRING_DAMAGED);
      InspectionResult var24 = this.toInspectionResult(serviceActionToResult, ServiceAction.DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE);
      InspectionResult var25 = this.toInspectionResult(serviceActionToResult, ServiceAction.DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION);
      InspectionResult var26 = this.toInspectionResult(serviceActionToResult, ServiceAction.ABS_CHECK_INDICATOR_LAMP_WORKING);
      InspectionResult var27 = this.toInspectionResult(serviceActionToResult, ServiceAction.ABS_CHECK_CONTROL_UNIT_MOUNTING);
      InspectionResult var28 = this.toInspectionResult(serviceActionToResult, ServiceAction.ABS_CHECK_CONTROL_UNIT_DAMAGED);
      InspectionResult var29 = this.toInspectionResult(serviceActionToResult, ServiceAction.ABS_CHECK_SPEED_SENSORS);
      InspectionResult var30 = this.toInspectionResult(serviceActionToResult, ServiceAction.ABS_CHECK_CABLES);
      InspectionResult var31 = this.toInspectionResult(serviceActionToResult, ServiceAction.ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE);
      InspectionResult var32 = this.toInspectionResult(serviceActionToResult, ServiceAction.BCM_CHECK_HOUSING);
      InspectionResult var33 = this.toInspectionResult(serviceActionToResult, ServiceAction.BCM_CHECK_MOUNTING);
      InspectionResult var34 = this.toInspectionResult(serviceActionToResult, ServiceAction.BCM_CHECK_CABLES);
      InspectionResult var35 = this.toInspectionResult(serviceActionToResult, ServiceAction.BCM_CHECK_CONNECTIONS);
      InspectionResult var36 = this.toInspectionResult(serviceActionToResult, ServiceAction.BHU3200_CHECK_HOUSING);
      InspectionResult var37 = this.toInspectionResult(serviceActionToResult, ServiceAction.BHU3200_CHECK_CONTACTS);
      InspectionResult var38 = this.toInspectionResult(serviceActionToResult, ServiceAction.BHU3200_CHECK_MOUNTING);
      InspectionResult var39 = this.toInspectionResult(serviceActionToResult, ServiceAction.BRC3300_CHECK_BUTTONS);
      InspectionResult var40 = this.toInspectionResult(serviceActionToResult, ServiceAction.BRC3300_CHECK_MOUNTING);
      InspectionResult var41 = this.toInspectionResult(serviceActionToResult, ServiceAction.BRC3300_CHECK_CABLES);
      InspectionResult var42 = this.toInspectionResult(serviceActionToResult, ServiceAction.MISC_UPDATE_SOFTWARE);
      InspectionResult var43 = this.toInspectionResult(serviceActionToResult, ServiceAction.MISC_PERFORM_TEST_DRIVE);
      InspectionResult var44 = this.toInspectionResult(serviceActionToResult, ServiceAction.MISC_CHECK_WALK_ASSIST_AND_LIGHT);
      InspectionResult var45 = this.toInspectionResult(serviceActionToResult, ServiceAction.MISC_CHECK_LIGHT);
      InspectionResult var46 = this.toInspectionResult(serviceActionToResult, ServiceAction.MISC_UPDATE_SERVICE_INTERVAL);
      return new EntryDetailsInspectionResultServices(
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8,
         var9,
         var10,
         var11,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20,
         var21,
         var22,
         var23,
         var24,
         var25,
         var26,
         var27,
         var28,
         var29,
         var30,
         var31,
         var32,
         var33,
         var34,
         var35,
         var39,
         var40,
         var41,
         var36,
         var37,
         var38,
         var42,
         var43,
         var44,
         var45,
         var46
      );
   }

   private final ServiceBookCategoryType toObcCategory(InspectionCategoryType type) {
      return this.bdpCategoryToObcCategory.get(type);
   }

   private final InspectionCategoryType fromObcCategory(ServiceBookCategoryType type) {
      Iterable $this$firstOrNull$iv = this.bdpCategoryToObcCategory.entrySet();
      int $i$f$firstOrNull = 0;
      Iterator var4 = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (var4.hasNext()) {
            Object element$iv = var4.next();
            Entry it = (Entry)element$iv;
            int $i$a$$firstOrNull$InspectionDetailsConverter$fromObcCategory$1 = 0;
            if (it.getValue() != type) {
               continue;
            }

            var10000 = element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      return (Entry)var10000 != null ? (InspectionCategoryType)((Entry)var10000).getKey() : null;
   }

   private final Map<InspectionCategory, Map<ServiceAction, ServiceActionResult>> createInspections(ServiceRecordResponseItem item) {
      EntryDetailsInspection var10000 = item.getAttributes().getDetails().getInspection();
      if (var10000 != null) {
         List var14 = var10000.getInspections();
         if (var14 != null) {
            Iterable $this$associate$iv = var14;
            int $i$f$associate = 0;
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
            Iterable $this$associateTo$iv$iv = $this$associate$iv;
            Map destination$iv$iv = new LinkedHashMap(capacity$iv);
            int $i$f$associateTo = 0;

            for (Object element$iv$iv : $this$associateTo$iv$iv) {
               Map var10 = destination$iv$iv;
               EntryDetailsInspectionResult it = (EntryDetailsInspectionResult)element$iv$iv;
               int $i$a$$associate$InspectionDetailsConverter$createInspections$1 = 0;
               Pair var13 = this.toCategoryServiceActionsPair(it);
               var10.put(var13.getFirst(), var13.getSecond());
            }

            return destination$iv$iv;
         }
      }

      return MapsKt.emptyMap();
   }

   private final Pair<InspectionCategory, Map<ServiceAction, ServiceActionResult>> toCategoryServiceActionsPair(EntryDetailsInspectionResult inspectionResult) {
      InspectionCategoryType type = this.fromObcCategory(inspectionResult.getCategoryType());
      TYPE_VARIANT typeVariant = this.fromObcTypeVariant(inspectionResult.getTypeVariant());
      InspectionCategory var10000;
      InspectionCategoryType var10002 = type;
      if (type == null) {
         var10002 = InspectionCategoryType.MISC;
      }

      var10000 = new InspectionCategory(
         var10002, typeVariant, null, InspectionDetailsConverterKt.access$toCategoryName(inspectionResult.getProductName())
      );
      InspectionCategory category = var10000;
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
