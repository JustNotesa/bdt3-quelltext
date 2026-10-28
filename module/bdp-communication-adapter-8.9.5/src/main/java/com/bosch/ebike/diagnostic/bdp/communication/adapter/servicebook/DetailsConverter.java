package com.bosch.ebike.diagnostic.bdp.communication.adapter.servicebook;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.ErroneousDetails;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.BikeInformation;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.EntryDetails;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceBookTypeVariant;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordResponseItem;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.SpecialState;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\b&\u0018\u0000  *\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0001 B\u0005\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0004J\u001c\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0004J\u000e\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010J\u0015\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0010H$\u00a2\u0006\u0002\u0010\u0012J\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0004J3\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00028\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH&\u00a2\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0004J\u0014\u0010\u001d\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0004J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002\u00a8\u0006!",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/DetailsConverter;",
         "T",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail;",
         "",
         "()V",
         "fromObcTypeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "typeVariant",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTypeVariant;",
         "getBikeDetails",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/BikeInformation;",
         "brandName",
         "",
         "oemBikeId",
         "toBdpDetails",
         "item",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordResponseItem;",
         "toBdpDetailsFromVersionOne",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordResponseItem;)Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail;",
         "toBdpSpecialState",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;",
         "specialState",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/SpecialState;",
         "toObcDetails",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetails;",
         "entryDetails",
         "bdpVersion",
         "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetails;",
         "toObcSpecialState",
         "toObcTypeVariant",
         "versionIsOneOrTwo",
         "",
         "Companion",
         "bdp-communication-adapter"
   }
)
public abstract class DetailsConverter<T extends EntryDetail> {
   @NotNull
   public static final DetailsConverter.Companion Companion = new DetailsConverter.Companion(null);
   public static final int DATA_FORMAT_VERSION = 2;
   @NotNull
   private static final Map<ComponentRuntimeState, SpecialState> bdpSpecialStateToObcSpecialState;
   @NotNull
   private static final Map<TYPE_VARIANT, ServiceBookTypeVariant> bdpTypeVariantToObcTypeVariant;

   @NotNull
   public abstract EntryDetails toObcDetails(@NotNull T var1, @Nullable String var2, @Nullable String var3, @Nullable String var4);

   @NotNull
   public final EntryDetail toBdpDetails(@NotNull ServiceRecordResponseItem item) {
      Intrinsics.checkNotNullParameter(item, "item");
      return (EntryDetail)(this.versionIsOneOrTwo(item)
         ? this.toBdpDetailsFromVersionOne(item)
         : new ErroneousDetails("Unsupported version of item from cloud"));
   }

   @NotNull
   protected abstract T toBdpDetailsFromVersionOne(@NotNull ServiceRecordResponseItem var1);

   private final boolean versionIsOneOrTwo(ServiceRecordResponseItem item) {
      return new IntRange(1, 2).contains(item.getAttributes().getDetails().getVersion());
   }

   @NotNull
   protected final BikeInformation getBikeDetails(@Nullable String brandName, @Nullable String oemBikeId) {
      return new BikeInformation(oemBikeId, brandName);
   }

   @Nullable
   protected final ServiceBookTypeVariant toObcTypeVariant(@Nullable TYPE_VARIANT typeVariant) {
      return bdpTypeVariantToObcTypeVariant.get(typeVariant);
   }

   @Nullable
   protected final TYPE_VARIANT fromObcTypeVariant(@Nullable ServiceBookTypeVariant typeVariant) {
      Iterable $this$firstOrNull$iv = bdpTypeVariantToObcTypeVariant.entrySet();
      int $i$f$firstOrNull = 0;
      Iterator var4 = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (var4.hasNext()) {
            Object element$iv = var4.next();
            Entry it = (Entry)element$iv;
            int $i$a$$firstOrNull$DetailsConverter$fromObcTypeVariant$1 = 0;
            if (it.getValue() != typeVariant) {
               continue;
            }

            var10000 = element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      return (Entry)var10000 != null ? (TYPE_VARIANT)((Entry)var10000).getKey() : null;
   }

   @Nullable
   protected final SpecialState toObcSpecialState(@Nullable ComponentRuntimeState specialState) {
      return bdpSpecialStateToObcSpecialState.get(specialState);
   }

   @Nullable
   protected final ComponentRuntimeState toBdpSpecialState(@Nullable SpecialState specialState) {
      Iterable $this$firstOrNull$iv = bdpSpecialStateToObcSpecialState.entrySet();
      int $i$f$firstOrNull = 0;
      Iterator var4 = $this$firstOrNull$iv.iterator();

      Object var10000;
      while (true) {
         if (var4.hasNext()) {
            Object element$iv = var4.next();
            Entry it = (Entry)element$iv;
            int $i$a$$firstOrNull$DetailsConverter$toBdpSpecialState$1 = 0;
            if (it.getValue() != specialState) {
               continue;
            }

            var10000 = element$iv;
            break;
         }

         var10000 = null;
         break;
      }

      return (Entry)var10000 != null ? (ComponentRuntimeState)((Entry)var10000).getKey() : null;
   }

   public static final Map access$getBdpSpecialStateToObcSpecialState$cp() {
      return bdpSpecialStateToObcSpecialState;
   }

   public static final Map access$getBdpTypeVariantToObcTypeVariant$cp() {
      return bdpTypeVariantToObcTypeVariant;
   }

   static {
      Pair[] var0 = new Pair[]{
         TuplesKt.to(ComponentRuntimeState.MISSING, SpecialState.mISSING),
         TuplesKt.to(ComponentRuntimeState.RECALLED, SpecialState.rECALLED),
         TuplesKt.to(ComponentRuntimeState.STOLEN, SpecialState.sTOLEN),
         TuplesKt.to(ComponentRuntimeState.DEACTIVATED, SpecialState.dEACTIVATED),
         TuplesKt.to(ComponentRuntimeState.ID_CONFLICT, SpecialState.iDCONFLICT),
         TuplesKt.to(ComponentRuntimeState.LOCKED, SpecialState.lOCKED),
         TuplesKt.to(ComponentRuntimeState.MANIPULATED, SpecialState.mANIPULATED),
         TuplesKt.to(ComponentRuntimeState.UNPROGRAMMED, SpecialState.uNPROGRAMMED),
         TuplesKt.to(ComponentRuntimeState.NOT_CONFIGURED, SpecialState.nOTCONFIGURED),
         TuplesKt.to(ComponentRuntimeState.SAMPLE_SW, SpecialState.sAMPLESW),
         TuplesKt.to(ComponentRuntimeState.SAMPLE_HW, SpecialState.sAMPLEHW),
         TuplesKt.to(ComponentRuntimeState.NOT_ACTIVATED, SpecialState.nOTACTIVATED),
         TuplesKt.to(ComponentRuntimeState.FLIGHT_MODE, SpecialState.fLIGHTMODE),
         TuplesKt.to(ComponentRuntimeState.NONE, SpecialState.nONE)
      };
      bdpSpecialStateToObcSpecialState = MapsKt.mapOf(var0);
      var0 = new Pair[]{
         TuplesKt.to(TYPE_VARIANT.DRIVE_UNIT_ACTIVE_LINE_BDU332X, ServiceBookTypeVariant.dRIVEUNITACTIVELINEBDU332X),
         TuplesKt.to(TYPE_VARIANT.DRIVE_UNIT_ACTIVE_LINE_PLUS_BDU334X, ServiceBookTypeVariant.dRIVEUNITACTIVELINEPLUSBDU334X),
         TuplesKt.to(TYPE_VARIANT.DRIVE_UNIT_PERFORMANCE_LINE_SX_BDU314X, ServiceBookTypeVariant.dRIVEUNITPERFORMANCELINESXBDU314X),
         TuplesKt.to(TYPE_VARIANT.DRIVE_UNIT_PERFORMANCE_LINE_SPRINT_BDU318X, ServiceBookTypeVariant.dRIVEUNITPERFORMANCELINESPRINTBDU318X),
         TuplesKt.to(TYPE_VARIANT.DRIVE_UNIT_PERFORMANCE_LINE_BDU336X, ServiceBookTypeVariant.dRIVEUNITPERFORMANCELINEBDU336X),
         TuplesKt.to(TYPE_VARIANT.DRIVE_UNIT_PERFORMANCE_LINE_SPORT_BDU338X, ServiceBookTypeVariant.dRIVEUNITPERFORMANCELINESPORTBDU338X),
         TuplesKt.to(TYPE_VARIANT.DRIVE_UNIT_BDU374X_UNKNOWN_PRODUCT_ID, ServiceBookTypeVariant.dRIVEUNITBDU374XUNKNOWNPRODUCTID),
         TuplesKt.to(TYPE_VARIANT.DRIVE_UNIT_BDU384X_UNKNOWN_PRODUCT_ID, ServiceBookTypeVariant.dRIVEUNITBDU384XUNKNOWNPRODUCTID),
         TuplesKt.to(TYPE_VARIANT.DRIVE_UNIT_PERFORMANCE_LINE_CX_BDU374X, ServiceBookTypeVariant.dRIVEUNITPERFORMANCELINECXBDU374X),
         TuplesKt.to(TYPE_VARIANT.DRIVE_UNIT_PERFORMANCE_LINE_CX_BDU384X, ServiceBookTypeVariant.dRIVEUNITPERFORMANCELINECXBDU384X),
         TuplesKt.to(TYPE_VARIANT.DRIVE_UNIT_CARGO_LINE_BDU374X, ServiceBookTypeVariant.dRIVEUNITCARGOLINEBDU374X),
         TuplesKt.to(TYPE_VARIANT.DRIVE_UNIT_CARGO_LINE_BDU384X, ServiceBookTypeVariant.dRIVEUNITCARGOLINEBDU384X),
         TuplesKt.to(TYPE_VARIANT.DRIVE_UNIT_PERFORMANCE_LINE_CX_RACE_BDU376X, ServiceBookTypeVariant.dRIVEUNITPERFORMANCELINECXRACEBDU376X),
         TuplesKt.to(TYPE_VARIANT.DRIVE_UNIT_SPEED_BDU378X, ServiceBookTypeVariant.dRIVEUNITBDU378XSPEED),
         TuplesKt.to(TYPE_VARIANT.DRIVE_UNIT_PERFORMANCE_LINE_SPEED_BDU388X, ServiceBookTypeVariant.dRIVEUNITPERFORMANCELINESPEEDBDU388X),
         TuplesKt.to(TYPE_VARIANT.BATTERY_COMPACT_TUBE_400_BBP324X, ServiceBookTypeVariant.bATTERYCOMPACTTUBE400BBP324X),
         TuplesKt.to(TYPE_VARIANT.BATTERY_POWER_TUBE_500_BBP375X, ServiceBookTypeVariant.bATTERYPOWERTUBE500BBP375X),
         TuplesKt.to(TYPE_VARIANT.BATTERY_POWER_PACK_RACK_400_BBP334X, ServiceBookTypeVariant.bATTERYPOWERPACKRACK400BBP334X),
         TuplesKt.to(TYPE_VARIANT.BATTERY_POWER_PACK_RACK_500_BBP335X, ServiceBookTypeVariant.bATTERYPOWERPACKRACK500BBP335X),
         TuplesKt.to(TYPE_VARIANT.BATTERY_POWER_MORE_250_BBP362X, ServiceBookTypeVariant.bATTERYPOWERMORE250BBP362X),
         TuplesKt.to(TYPE_VARIANT.BATTERY_POWER_TUBE_625_BBP376X, ServiceBookTypeVariant.bATTERYPOWERTUBE625BBP376X),
         TuplesKt.to(TYPE_VARIANT.BATTERY_POWER_PACK_400_FRAME_BBP354X, ServiceBookTypeVariant.bATTERYPOWERPACK400FRAMEBBP354X),
         TuplesKt.to(TYPE_VARIANT.BATTERY_POWER_PACK_500_FRAME_BBP355X, ServiceBookTypeVariant.bATTERYPOWERPACK500FRAMEBBP355X),
         TuplesKt.to(TYPE_VARIANT.BATTERY_POWER_PACK_600_FRAME_BBP356X, ServiceBookTypeVariant.bATTERYPOWERPACK600FRAMEBBP356X),
         TuplesKt.to(TYPE_VARIANT.BATTERY_POWER_PACK_725_FRAME_BBP357X, ServiceBookTypeVariant.bATTERYPOWERPACK725FRAMEBBP357X),
         TuplesKt.to(TYPE_VARIANT.BATTERY_POWER_PACK_800_FRAME_BBP358X, ServiceBookTypeVariant.bATTERYPOWERPACK800FRAMEBBP358X),
         TuplesKt.to(TYPE_VARIANT.BATTERY_POWER_TUBE_750_BBP377X, ServiceBookTypeVariant.bATTERYPOWERTUBE750BBP377X),
         TuplesKt.to(TYPE_VARIANT.BATTERY_POWER_TUBE_21700_600_BBP386X, ServiceBookTypeVariant.bATTERYPOWERTUBE21700600BBP386X),
         TuplesKt.to(TYPE_VARIANT.BATTERY_POWER_TUBE_21700_800_BBP388X, ServiceBookTypeVariant.bATTERYPOWERTUBE21700800BBP388X),
         TuplesKt.to(TYPE_VARIANT.REMOTE_CONTROL_BRC3600, ServiceBookTypeVariant.rEMOTECONTROLBRC3600),
         TuplesKt.to(TYPE_VARIANT.REMOTE_CONTROL_BRC3100, ServiceBookTypeVariant.rEMOTECONTROLBRC3100),
         TuplesKt.to(TYPE_VARIANT.REMOTE_CONTROL_BRC3800, ServiceBookTypeVariant.rEMOTECONTROLBRC3800),
         TuplesKt.to(TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3300, ServiceBookTypeVariant.bOSCHBLEDEVICEBRC3300),
         TuplesKt.to(TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3310, ServiceBookTypeVariant.bOSCHBLEDEVICEBRC3310),
         TuplesKt.to(TYPE_VARIANT.DISPLAY_KIOX_300_BHU3600, ServiceBookTypeVariant.dISPLAYKIOX300BHU3600),
         TuplesKt.to(TYPE_VARIANT.DISPLAY_KIOX_500_BHU3700, ServiceBookTypeVariant.dISPLAYKIOX500BHU3700),
         TuplesKt.to(TYPE_VARIANT.DISPLAY_PURION_400_BHU3500, ServiceBookTypeVariant.dISPLAYPURION400BHU3500),
         TuplesKt.to(TYPE_VARIANT.BOSCH_BLE_DEVICE_BHU3200, ServiceBookTypeVariant.bOSCHBLEDEVICEBHU3200),
         TuplesKt.to(TYPE_VARIANT.ANTI_LOCK_BRAKE_SYSTEM_BAS32XX, ServiceBookTypeVariant.aNTILOCKBRAKESYSTEMBAS32XX),
         TuplesKt.to(TYPE_VARIANT.ANTI_LOCK_BRAKE_SYSTEM_BAS33XX, ServiceBookTypeVariant.aNTILOCKBRAKESYSTEMBAS33XX),
         TuplesKt.to(TYPE_VARIANT.CONNECT_MODULE, ServiceBookTypeVariant.cONNECTMODULE),
         TuplesKt.to(TYPE_VARIANT.CONNECT_MODULE_BCM31XX, ServiceBookTypeVariant.cONNECTMODULEBCM31XX),
         TuplesKt.to(TYPE_VARIANT.DRIVE_UNIT_UNKNOWN, ServiceBookTypeVariant.dRIVEUNITUNKNOWN),
         TuplesKt.to(TYPE_VARIANT.BATTERY_POWER_TUBE_UNKNOWN, ServiceBookTypeVariant.bATTERYPOWERTUBEUNKNOWN),
         TuplesKt.to(TYPE_VARIANT.BATTERY_POWER_PACK_FRAME_UNKNOWN, ServiceBookTypeVariant.bATTERYPOWERPACKFRAMEUNKNOWN),
         TuplesKt.to(TYPE_VARIANT.BATTERY_POWER_PACK_RACK_UNKNOWN, ServiceBookTypeVariant.bATTERYPOWERPACKRACKUNKNOWN),
         TuplesKt.to(TYPE_VARIANT.BATTERY_UNKNOWN, ServiceBookTypeVariant.bATTERYUNKNOWN),
         TuplesKt.to(TYPE_VARIANT.REMOTE_CONTROL_UNKNOWN, ServiceBookTypeVariant.rEMOTECONTROLUNKNOWN),
         TuplesKt.to(TYPE_VARIANT.DISPLAY_UNKNOWN, ServiceBookTypeVariant.dISPLAYUNKNOWN),
         TuplesKt.to(TYPE_VARIANT.ANTI_LOCK_BRAKE_SYSTEM_UNKNOWN, ServiceBookTypeVariant.aNTILOCKBRAKESYSTEMUNKNOWN),
         TuplesKt.to(TYPE_VARIANT.CONNECT_MODULE_UNKNOWN, ServiceBookTypeVariant.cONNECTMODULEUNKNOWN),
         TuplesKt.to(TYPE_VARIANT.BOSCH_BLE_DEVICE_UNKNOWN, ServiceBookTypeVariant.bOSCHBLEDEVICEUNKNOWN),
         TuplesKt.to(TYPE_VARIANT.BLE_E_SHIFT_DEVICE, ServiceBookTypeVariant.bLEESHIFTDEVICE),
         TuplesKt.to(TYPE_VARIANT.BES2_DISPLAY_BUI210_PURION, ServiceBookTypeVariant.bES2DISPLAYBUI210PURION),
         TuplesKt.to(TYPE_VARIANT.BES2_DISPLAY_BUI215_PURION, ServiceBookTypeVariant.bES2DISPLAYBUI215PURION),
         TuplesKt.to(TYPE_VARIANT.BES2_DISPLAY_BUI250_INTUVIA, ServiceBookTypeVariant.bES2DISPLAYBUI250INTUVIA),
         TuplesKt.to(TYPE_VARIANT.BES2_DISPLAY_BUI251_INTUVIA, ServiceBookTypeVariant.bES2DISPLAYBUI251INTUVIA),
         TuplesKt.to(TYPE_VARIANT.BES2_DISPLAY_BUI255_INTUVIA, ServiceBookTypeVariant.bES2DISPLAYBUI255INTUVIA),
         TuplesKt.to(TYPE_VARIANT.BES2_DISPLAY_BUI270_NYON, ServiceBookTypeVariant.bES2DISPLAYBUI270NYON),
         TuplesKt.to(TYPE_VARIANT.BES2_DISPLAY_BUI275_NYON, ServiceBookTypeVariant.bES2DISPLAYBUI275NYON),
         TuplesKt.to(TYPE_VARIANT.BES2_DISPLAY_BUI330_KIOX, ServiceBookTypeVariant.bES2DISPLAYBUI330KIOX),
         TuplesKt.to(TYPE_VARIANT.BES2_DISPLAY_BUI350_NYON, ServiceBookTypeVariant.bES2DISPLAYBUI350NYON),
         TuplesKt.to(TYPE_VARIANT.BES2_DISPLAY_CUI100_COBI, ServiceBookTypeVariant.bES2DISPLAYCUI100COBI),
         TuplesKt.to(TYPE_VARIANT.BES2_DISPLAY_UNKNOWN, ServiceBookTypeVariant.bES2DISPLAYUNKNOWN),
         TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_BDU250, ServiceBookTypeVariant.bES2MOTORPERFORMANCELINEBDU250),
         TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_BDU280, ServiceBookTypeVariant.bES2MOTORPERFORMANCELINEBDU280),
         TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_BDU290, ServiceBookTypeVariant.bES2MOTORPERFORMANCELINEBDU290),
         TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_BDU365, ServiceBookTypeVariant.bES2MOTORPERFORMANCELINEBDU365),
         TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_BDU385, ServiceBookTypeVariant.bES2MOTORPERFORMANCELINEBDU385),
         TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_BDU386, ServiceBookTypeVariant.bES2MOTORPERFORMANCELINEBDU386),
         TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_CX_BDU250, ServiceBookTypeVariant.bES2MOTORPERFORMANCELINECXBDU250),
         TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_CX_BDU280, ServiceBookTypeVariant.bES2MOTORPERFORMANCELINECXBDU280),
         TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_CX_BDU450, ServiceBookTypeVariant.bES2MOTORPERFORMANCELINECXBDU450),
         TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_CX_BDU480, ServiceBookTypeVariant.bES2MOTORPERFORMANCELINECXBDU480),
         TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_SPEED_BDU490, ServiceBookTypeVariant.bES2MOTORPERFORMANCELINESPEEDBDU490),
         TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_ACTIVE_LINE_BDU250, ServiceBookTypeVariant.bES2MOTORACTIVELINEBDU250),
         TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_ACTIVE_LINE_BDU255, ServiceBookTypeVariant.bES2MOTORACTIVELINEBDU255),
         TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_ACTIVE_LINE_BDU280, ServiceBookTypeVariant.bES2MOTORACTIVELINEBDU280),
         TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_ACTIVE_LINE_BDU310, ServiceBookTypeVariant.bES2MOTORACTIVELINEBDU310),
         TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_ACTIVE_LINE_BDU330, ServiceBookTypeVariant.bES2MOTORACTIVELINEBDU330),
         TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_ACTIVE_LINE_PLUS_BDU350, ServiceBookTypeVariant.bES2MOTORACTIVELINEPLUSBDU350),
         TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_ACTIVE_LINE_PLUS_BDU380, ServiceBookTypeVariant.bES2MOTORACTIVELINEPLUSBDU380),
         TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_UNKNOWN, ServiceBookTypeVariant.bES2MOTORUNKNOWN),
         TuplesKt.to(TYPE_VARIANT.BES2_BATTERY_RACK_400_PERFORMANCE_LINE, ServiceBookTypeVariant.bES2BATTERYRACK400PERFORMANCELINE),
         TuplesKt.to(TYPE_VARIANT.BES2_BATTERY_FRAME_400_PERFORMANCE_LINE, ServiceBookTypeVariant.bES2BATTERYFRAME400PERFORMANCELINE),
         TuplesKt.to(TYPE_VARIANT.BES2_BATTERY_POWER_TUBE_500_HORIZONTAL, ServiceBookTypeVariant.bES2BATTERYPOWERTUBE500HORIZONTAL),
         TuplesKt.to(TYPE_VARIANT.BES2_BATTERY_POWER_TUBE_500_VERTICAL, ServiceBookTypeVariant.bES2BATTERYPOWERTUBE500VERTICAL),
         TuplesKt.to(TYPE_VARIANT.BES2_BATTERY_POWER_TUBE_600_HORIZONTAL, ServiceBookTypeVariant.bES2BATTERYPOWERTUBE600HORIZONTAL),
         TuplesKt.to(TYPE_VARIANT.BES2_BATTERY_POWER_TUBE_600_VERTICAL, ServiceBookTypeVariant.bES2BATTERYPOWERTUBE600VERTICAL),
         TuplesKt.to(TYPE_VARIANT.BES2_BATTERY_UNKNOWN, ServiceBookTypeVariant.bES2BATTERYUNKNOWN),
         TuplesKt.to(TYPE_VARIANT.BES2_ANTI_LOCK_BRAKE_SYSTEM_BAS100, ServiceBookTypeVariant.bES2ANTILOCKBRAKESYSTEMBAS100),
         TuplesKt.to(TYPE_VARIANT.BES2_ANTI_LOCK_BRAKE_SYSTEM_UNKNOWN, ServiceBookTypeVariant.bES2ANTILOCKBRAKESYSTEMUNKNOWN),
         TuplesKt.to(TYPE_VARIANT.CAN_E_SHIFT_DEVICE, ServiceBookTypeVariant.cANESHIFTDEVICE),
         TuplesKt.to(TYPE_VARIANT.THIRD_PARTY_DEVICE_UNKNOWN, ServiceBookTypeVariant.tHIRDPARTYDEVICEUNKNOWN)
      };
      bdpTypeVariantToObcTypeVariant = MapsKt.mapOf(var0);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u000f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/DetailsConverter$Companion;",
            "",
            "()V",
            "DATA_FORMAT_VERSION",
            "",
            "bdpSpecialStateToObcSpecialState",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;",
            "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/SpecialState;",
            "getBdpSpecialStateToObcSpecialState",
            "()Ljava/util/Map;",
            "bdpTypeVariantToObcTypeVariant",
            "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
            "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTypeVariant;",
            "getBdpTypeVariantToObcTypeVariant",
            "bdp-communication-adapter"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Map<ComponentRuntimeState, SpecialState> getBdpSpecialStateToObcSpecialState() {
         return DetailsConverter.access$getBdpSpecialStateToObcSpecialState$cp();
      }

      @NotNull
      public final Map<TYPE_VARIANT, ServiceBookTypeVariant> getBdpTypeVariantToObcTypeVariant() {
         return DetailsConverter.access$getBdpTypeVariantToObcTypeVariant$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
