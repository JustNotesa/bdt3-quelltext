package com.bosch.ebike.diagnostic.bdp.communication.adapter.servicebook;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011",
   d2 = {
         "AVAILABLE_ASSIST_MODES",
         "",
         "BIKE_LIGHT_SUPPLIER",
         "COMPONENT_LOCKING_SUPPORT",
         "CONSUMED_ENERGY_MOTOR_SUPPORT",
         "CONSUMED_ENERGY_OTHERS",
         "CRASH_DETECTION",
         "LAST_RESET",
         "NONCE",
         "PRODUCT_LINE",
         "SELECTED_ASSIST_MODE",
         "SYSTEM_LOCKING",
         "TOTAL_DISTANCE",
         "TOTAL_DISTANCE_OFF_MODE",
         "TRANSPORTATION_MODE",
         "USER_DATA_STORAGE",
         "WALK_ASSIST",
         "bdp-communication-adapter"
   }
)
public final class ServiceBookCustomerReportDeserializerKt {
   @NotNull
   private static final String CONSUMED_ENERGY_MOTOR_SUPPORT = "consumedEnergyMotorSupportWh";
   @NotNull
   private static final String CONSUMED_ENERGY_OTHERS = "consumedEnergyOthersWh";
   @NotNull
   private static final String TOTAL_DISTANCE = "totalDistanceMeter";
   @NotNull
   private static final String TOTAL_DISTANCE_OFF_MODE = "totalDistanceInOffModeMeter";
   @NotNull
   private static final String LAST_RESET = "lastReset";
   @NotNull
   private static final String WALK_ASSIST = "walkAssist";
   @NotNull
   private static final String COMPONENT_LOCKING_SUPPORT = "componentLockingSupport";
   @NotNull
   private static final String BIKE_LIGHT_SUPPLIER = "bikeLightSupplier";
   @NotNull
   private static final String USER_DATA_STORAGE = "userDataStorage";
   @NotNull
   private static final String CRASH_DETECTION = "crashDetection";
   @NotNull
   private static final String SYSTEM_LOCKING = "systemLocking";
   @NotNull
   private static final String AVAILABLE_ASSIST_MODES = "availableAssistModes";
   @NotNull
   private static final String SELECTED_ASSIST_MODE = "selectedAssistMode";
   @NotNull
   private static final String PRODUCT_LINE = "productLine";
   @NotNull
   private static final String TRANSPORTATION_MODE = "transportationMode";
   @NotNull
   private static final String NONCE = "nonce";
}
