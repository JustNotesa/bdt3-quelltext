package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduAbsVariantData;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduLightOutput;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduLightSwitching;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduRearWheelCircumferenceData;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeCategory;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2GearboxType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2LockStatus;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ModelYear;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2VendorId;
import com.vdurmont.semver4j.Semver;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.UShort;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00ae\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u008f\u0001\u001a\u00030\u0090\u0001H&J\n\u0010\u0091\u0001\u001a\u00030\u0090\u0001H&R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0006R\u001a\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0006R\u001a\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0006R\u001a\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u0006R\u001d\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u0006R\u001d\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b \u0010\u0006R\u001d\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b\"\u0010\u0006R\u001d\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b$\u0010\u0006R\u001d\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b&\u0010\u0006R\u001d\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b(\u0010\u0006R\u001d\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b*\u0010\u0006R\u001d\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b,\u0010\u0006R\u001d\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b.\u0010\u0006R\u001a\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b0\u0010\u0006R\u001a\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b2\u0010\u0006R\u001a\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b5\u0010\u0006R\u001a\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b7\u0010\u0006R\u001a\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b9\u0010\u0006R\u001a\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b;\u0010\u0006R\u001a\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b=\u0010\u0006R\u001a\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b?\u0010\u0006R\u001a\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\bA\u0010\u0006R\u001a\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\bC\u0010\u0006R\u001a\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\bE\u0010\u0006R\u001a\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\bG\u0010\u0006R\u001a\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\bJ\u0010\u0006R\u001a\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010L0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\bM\u0010\u0006R\u001a\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010O0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\bP\u0010\u0006R\u001a\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010R0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\bS\u0010\u0006R\u001a\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010L0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\bU\u0010\u0006R\u001a\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\bW\u0010\u0006R\u001a\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\bY\u0010\u0006R\u001a\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\\\u0010\u0006R\u001a\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b^\u0010\u0006R\u001a\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b`\u0010\u0006R\u001a\u0010a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\bc\u0010\u0006R\u001a\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\be\u0010\u0006R\u001a\u0010f\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\bg\u0010\u0006R\u001a\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\bi\u0010\u0006R\u001a\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\bk\u0010\u0006R\u001a\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010m0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\bn\u0010\u0006R\u001d\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\bp\u0010\u0006R\u001a\u0010q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\br\u0010\u0006R\u001a\u0010s\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010t0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\bu\u0010\u0006R\u001a\u0010v\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\bw\u0010\u0006R\u001a\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\by\u0010\u0006R\u001a\u0010z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010{0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b|\u0010\u0006R\u001d\u0010}\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010~0\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b\u007f\u0010\u0006R\u001f\u0010\u0080\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010~0\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010\u0006R\u001d\u0010\u0082\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u00010\u0003X\u00a6\u0004\u00a2\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010\u0006R\u001f\u0010\u0085\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010\u0006R\u001c\u0010\u0087\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u00a6\u0004\u00a2\u0006\u0007\u001a\u0005\b\u0088\u0001\u0010\u0006R\u001f\u0010\u0089\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0007\u001a\u0005\b\u008a\u0001\u0010\u0006R\u001f\u0010\u008b\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0007\u001a\u0005\b\u008c\u0001\u0010\u0006R\u001c\u0010\u008d\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0007\u001a\u0005\b\u008e\u0001\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0092\u0001",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BduAdapter;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;",
         "absVariant",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduAbsVariantData;",
         "getAbsVariant",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "applicationId",
         "",
         "getApplicationId",
         "autoDownShiftActive",
         "",
         "getAutoDownShiftActive",
         "autoGearEnable",
         "getAutoGearEnable",
         "batteryLockNumber",
         "getBatteryLockNumber",
         "bikeType",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeCategory;",
         "getBikeType",
         "defaultStartGear",
         "",
         "getDefaultStartGear",
         "detectedManipulationsCounter",
         "getDetectedManipulationsCounter",
         "disablerFunction",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2LockStatus;",
         "getDisablerFunction",
         "distanceInEcoMode",
         "Lkotlin/UInt;",
         "getDistanceInEcoMode",
         "distanceInSportOrEMtbMode",
         "getDistanceInSportOrEMtbMode",
         "distanceInTourMode",
         "getDistanceInTourMode",
         "distanceInTurboMode",
         "getDistanceInTurboMode",
         "distanceInUdam1",
         "getDistanceInUdam1",
         "distanceInUdam2",
         "getDistanceInUdam2",
         "distanceInUdam3",
         "getDistanceInUdam3",
         "distanceInUdam4",
         "getDistanceInUdam4",
         "distanceWithoutAssistance",
         "getDistanceWithoutAssistance",
         "driveOffEnabled",
         "getDriveOffEnabled",
         "eMtbModeEnabled",
         "getEMtbModeEnabled",
         "energyInEcoMode",
         "",
         "getEnergyInEcoMode",
         "energyInSportOrEMtbMode",
         "getEnergyInSportOrEMtbMode",
         "energyInTourMode",
         "getEnergyInTourMode",
         "energyInTurboMode",
         "getEnergyInTurboMode",
         "energyInUdam1",
         "getEnergyInUdam1",
         "energyInUdam2",
         "getEnergyInUdam2",
         "energyInUdam3",
         "getEnergyInUdam3",
         "energyInUdam4",
         "getEnergyInUdam4",
         "gearBoxNumberOfGears",
         "getGearBoxNumberOfGears",
         "gearBoxProductId",
         "getGearBoxProductId",
         "gearBoxSerialNumber",
         "",
         "getGearBoxSerialNumber",
         "gearBoxSoftwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "getGearBoxSoftwareVersion",
         "gearBoxType",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2GearboxType;",
         "getGearBoxType",
         "gearBoxVendorId",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2VendorId;",
         "getGearBoxVendorId",
         "gearboxHardwareVersion",
         "getGearboxHardwareVersion",
         "hppEnabled",
         "getHppEnabled",
         "lightConfigurable",
         "getLightConfigurable",
         "lightOutput",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightOutput;",
         "getLightOutput",
         "lightPower",
         "getLightPower",
         "lightSupported",
         "getLightSupported",
         "lightSwitching",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightSwitching;",
         "getLightSwitching",
         "manipulationDetected",
         "getManipulationDetected",
         "maxGearRatio",
         "getMaxGearRatio",
         "maxSpeedForAssistance",
         "getMaxSpeedForAssistance",
         "minGearRatio",
         "getMinGearRatio",
         "modelYear",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ModelYear;",
         "getModelYear",
         "odometer",
         "getOdometer",
         "oemBikeId",
         "getOemBikeId",
         "oemManufactureDate",
         "Ljava/time/LocalDate;",
         "getOemManufactureDate",
         "oemManufactureLocation",
         "getOemManufactureLocation",
         "partNumber12Digits",
         "getPartNumber12Digits",
         "productLine",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;",
         "getProductLine",
         "rearWheelCircumference",
         "Lkotlin/UShort;",
         "getRearWheelCircumference",
         "rearWheelCircumferenceCorrection",
         "getRearWheelCircumferenceCorrection",
         "rearWheelCircumferenceWithChecksum",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduRearWheelCircumferenceData;",
         "getRearWheelCircumferenceWithChecksum",
         "recoveryIdentifier",
         "getRecoveryIdentifier",
         "serialNumberLabel",
         "getSerialNumberLabel",
         "totalMotorOnTime",
         "getTotalMotorOnTime",
         "totalPowerOnTime",
         "getTotalPowerOnTime",
         "walkAssistEnabled",
         "getWalkAssistEnabled",
         "readRideStatistics",
         "",
         "resetRideStatistics",
         "eds-domain-bes2"
   }
)
public interface Bes2BduAdapter extends Bes2ComponentAdapter {
   @NotNull
   StateFlow<Boolean> getAutoGearEnable();

   @NotNull
   StateFlow<Boolean> getAutoDownShiftActive();

   @NotNull
   StateFlow<Byte> getDefaultStartGear();

   @NotNull
   StateFlow<Bes2DuProductLine> getProductLine();

   @NotNull
   StateFlow<String> getPartNumber12Digits();

   @NotNull
   StateFlow<String> getSerialNumberLabel();

   @NotNull
   StateFlow<String> getApplicationId();

   @NotNull
   StateFlow<LocalDate> getOemManufactureDate();

   @NotNull
   StateFlow<String> getOemManufactureLocation();

   @NotNull
   StateFlow<String> getOemBikeId();

   @NotNull
   StateFlow<String> getBatteryLockNumber();

   @NotNull
   StateFlow<Double> getMaxGearRatio();

   @NotNull
   StateFlow<Double> getMinGearRatio();

   @NotNull
   StateFlow<UShort> getRearWheelCircumference();

   @NotNull
   StateFlow<Bes2BduRearWheelCircumferenceData> getRearWheelCircumferenceWithChecksum();

   @NotNull
   StateFlow<UShort> getRearWheelCircumferenceCorrection();

   @NotNull
   StateFlow<Boolean> getLightSupported();

   @NotNull
   StateFlow<Bes2BduLightOutput> getLightOutput();

   @NotNull
   StateFlow<Double> getLightPower();

   @NotNull
   StateFlow<Boolean> getLightConfigurable();

   @NotNull
   StateFlow<Bes2BduLightSwitching> getLightSwitching();

   @NotNull
   StateFlow<Bes2BduAbsVariantData> getAbsVariant();

   @NotNull
   StateFlow<Boolean> getHppEnabled();

   @NotNull
   StateFlow<Boolean> getWalkAssistEnabled();

   @NotNull
   StateFlow<Boolean> getDriveOffEnabled();

   @NotNull
   StateFlow<Bes2BikeCategory> getBikeType();

   @NotNull
   StateFlow<Double> getMaxSpeedForAssistance();

   @NotNull
   StateFlow<Bes2ModelYear> getModelYear();

   @NotNull
   StateFlow<UInt> getRecoveryIdentifier();

   @NotNull
   StateFlow<Bes2LockStatus> getDisablerFunction();

   @NotNull
   StateFlow<Semver> getGearboxHardwareVersion();

   @NotNull
   StateFlow<Byte> getGearBoxProductId();

   @NotNull
   StateFlow<byte[]> getGearBoxSerialNumber();

   @NotNull
   StateFlow<Semver> getGearBoxSoftwareVersion();

   @NotNull
   StateFlow<Bes2VendorId> getGearBoxVendorId();

   @NotNull
   StateFlow<Bes2GearboxType> getGearBoxType();

   @NotNull
   StateFlow<Byte> getGearBoxNumberOfGears();

   @NotNull
   StateFlow<UInt> getOdometer();

   @NotNull
   StateFlow<UInt> getTotalMotorOnTime();

   @NotNull
   StateFlow<UInt> getTotalPowerOnTime();

   @NotNull
   StateFlow<Boolean> getManipulationDetected();

   @NotNull
   StateFlow<Byte> getDetectedManipulationsCounter();

   @NotNull
   StateFlow<Boolean> getEMtbModeEnabled();

   @NotNull
   StateFlow<UInt> getDistanceInTurboMode();

   @NotNull
   StateFlow<UInt> getDistanceInSportOrEMtbMode();

   @NotNull
   StateFlow<UInt> getDistanceInTourMode();

   @NotNull
   StateFlow<UInt> getDistanceInEcoMode();

   @NotNull
   StateFlow<UInt> getDistanceWithoutAssistance();

   @NotNull
   StateFlow<UInt> getDistanceInUdam1();

   @NotNull
   StateFlow<UInt> getDistanceInUdam2();

   @NotNull
   StateFlow<UInt> getDistanceInUdam3();

   @NotNull
   StateFlow<UInt> getDistanceInUdam4();

   @NotNull
   StateFlow<Double> getEnergyInTurboMode();

   @NotNull
   StateFlow<Double> getEnergyInSportOrEMtbMode();

   @NotNull
   StateFlow<Double> getEnergyInTourMode();

   @NotNull
   StateFlow<Double> getEnergyInEcoMode();

   @NotNull
   StateFlow<Double> getEnergyInUdam1();

   @NotNull
   StateFlow<Double> getEnergyInUdam2();

   @NotNull
   StateFlow<Double> getEnergyInUdam3();

   @NotNull
   StateFlow<Double> getEnergyInUdam4();

   void resetRideStatistics();

   void readRideStatistics();
}
