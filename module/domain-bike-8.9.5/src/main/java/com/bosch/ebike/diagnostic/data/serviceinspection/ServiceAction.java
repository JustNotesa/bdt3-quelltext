package com.bosch.ebike.diagnostic.data.serviceinspection;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\b\u0086\u0001\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00014B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3\u00a8\u00065",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/ServiceAction;",
         "",
         "inspectionCategoryType",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryType;",
         "(Ljava/lang/String;ILcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryType;)V",
         "getInspectionCategoryType",
         "()Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryType;",
         "HEAD_UNIT_CHECK_DESIGN_COVER",
         "HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE",
         "HEAD_UNIT_CHECK_BUTTONS",
         "HEAD_UNIT_CHECK_CONTACTS",
         "HEAD_UNIT_CHECK_MOUNTING",
         "HEAD_UNIT_CHECK_CABLES",
         "REMOTE_CONTROL_TURN_ON_OFF",
         "REMOTE_CONTROL_CHECK_BUTTONS",
         "REMOTE_CONTROL_CHECK_MOUNTING",
         "REMOTE_CONTROL_CHECK_CABLES",
         "REMOTE_CONTROL_CHECK_DESIGN_COVER",
         "BATTERY_CHECK_MOUNTING_AND_LOCK",
         "BATTERY_CHECK_TURN_ON_OFF_BIKE",
         "BATTERY_CHECK_COVER_CAP",
         "BATTERY_CHECK_HOUSING",
         "BATTERY_CHECK_CABLES_AND_CONTACTS",
         "DRIVE_UNIT_CHECK_DESIGN_COVER",
         "DRIVE_UNIT_CHECK_MOUNTING",
         "DRIVE_UNIT_CHECK_CRANK_GUIDES",
         "DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS",
         "DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING",
         "DRIVE_UNIT_CHECK_CHAINRING_DAMAGED",
         "DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE",
         "DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION",
         "ABS_CHECK_INDICATOR_LAMP_WORKING",
         "ABS_CHECK_CONTROL_UNIT_MOUNTING",
         "ABS_CHECK_CONTROL_UNIT_DAMAGED",
         "ABS_CHECK_SPEED_SENSORS",
         "ABS_CHECK_CABLES",
         "ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE",
         "BCM_CHECK_HOUSING",
         "BCM_CHECK_MOUNTING",
         "BCM_CHECK_CABLES",
         "BCM_CHECK_CONNECTIONS",
         "BRC3300_CHECK_BUTTONS",
         "BRC3300_CHECK_MOUNTING",
         "BRC3300_CHECK_CABLES",
         "BHU3200_CHECK_HOUSING",
         "BHU3200_CHECK_CONTACTS",
         "BHU3200_CHECK_MOUNTING",
         "MISC_UPDATE_SOFTWARE",
         "MISC_PERFORM_TEST_DRIVE",
         "MISC_CHECK_WALK_ASSIST_AND_LIGHT",
         "MISC_CHECK_LIGHT",
         "MISC_UPDATE_SERVICE_INTERVAL",
         "Companion",
         "domain-bike"
   }
)
public enum ServiceAction {
   HEAD_UNIT_CHECK_DESIGN_COVER(InspectionCategoryType.HEAD_UNIT),
   HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE(InspectionCategoryType.HEAD_UNIT),
   HEAD_UNIT_CHECK_BUTTONS(InspectionCategoryType.HEAD_UNIT),
   HEAD_UNIT_CHECK_CONTACTS(InspectionCategoryType.HEAD_UNIT),
   HEAD_UNIT_CHECK_MOUNTING(InspectionCategoryType.HEAD_UNIT),
   HEAD_UNIT_CHECK_CABLES(InspectionCategoryType.HEAD_UNIT),
   REMOTE_CONTROL_TURN_ON_OFF(InspectionCategoryType.REMOTE),
   REMOTE_CONTROL_CHECK_BUTTONS(InspectionCategoryType.REMOTE),
   REMOTE_CONTROL_CHECK_MOUNTING(InspectionCategoryType.REMOTE),
   REMOTE_CONTROL_CHECK_CABLES(InspectionCategoryType.REMOTE),
   REMOTE_CONTROL_CHECK_DESIGN_COVER(InspectionCategoryType.REMOTE),
   BATTERY_CHECK_MOUNTING_AND_LOCK(InspectionCategoryType.BATTERY),
   BATTERY_CHECK_TURN_ON_OFF_BIKE(InspectionCategoryType.BATTERY),
   BATTERY_CHECK_COVER_CAP(InspectionCategoryType.BATTERY),
   BATTERY_CHECK_HOUSING(InspectionCategoryType.BATTERY),
   BATTERY_CHECK_CABLES_AND_CONTACTS(InspectionCategoryType.BATTERY),
   DRIVE_UNIT_CHECK_DESIGN_COVER(InspectionCategoryType.DRIVE_UNIT),
   DRIVE_UNIT_CHECK_MOUNTING(InspectionCategoryType.DRIVE_UNIT),
   DRIVE_UNIT_CHECK_CRANK_GUIDES(InspectionCategoryType.DRIVE_UNIT),
   DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS(InspectionCategoryType.DRIVE_UNIT),
   DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING(InspectionCategoryType.DRIVE_UNIT),
   DRIVE_UNIT_CHECK_CHAINRING_DAMAGED(InspectionCategoryType.DRIVE_UNIT),
   DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE(InspectionCategoryType.DRIVE_UNIT),
   DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION(InspectionCategoryType.DRIVE_UNIT),
   ABS_CHECK_INDICATOR_LAMP_WORKING(InspectionCategoryType.ABS),
   ABS_CHECK_CONTROL_UNIT_MOUNTING(InspectionCategoryType.ABS),
   ABS_CHECK_CONTROL_UNIT_DAMAGED(InspectionCategoryType.ABS),
   ABS_CHECK_SPEED_SENSORS(InspectionCategoryType.ABS),
   ABS_CHECK_CABLES(InspectionCategoryType.ABS),
   ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE(InspectionCategoryType.ABS),
   BCM_CHECK_HOUSING(InspectionCategoryType.BCM),
   BCM_CHECK_MOUNTING(InspectionCategoryType.BCM),
   BCM_CHECK_CABLES(InspectionCategoryType.BCM),
   BCM_CHECK_CONNECTIONS(InspectionCategoryType.BCM),
   BRC3300_CHECK_BUTTONS(InspectionCategoryType.REMOTE_BLE),
   BRC3300_CHECK_MOUNTING(InspectionCategoryType.REMOTE_BLE),
   BRC3300_CHECK_CABLES(InspectionCategoryType.REMOTE_BLE),
   BHU3200_CHECK_HOUSING(InspectionCategoryType.HEAD_UNIT_BLE),
   BHU3200_CHECK_CONTACTS(InspectionCategoryType.HEAD_UNIT_BLE),
   BHU3200_CHECK_MOUNTING(InspectionCategoryType.HEAD_UNIT_BLE),
   MISC_UPDATE_SOFTWARE(InspectionCategoryType.MISC),
   MISC_PERFORM_TEST_DRIVE(InspectionCategoryType.MISC),
   MISC_CHECK_WALK_ASSIST_AND_LIGHT(InspectionCategoryType.MISC),
   MISC_CHECK_LIGHT(InspectionCategoryType.MISC),
   MISC_UPDATE_SERVICE_INTERVAL(InspectionCategoryType.MISC);

   @NotNull
   public static final ServiceAction.Companion Companion = new ServiceAction.Companion(null);
   @NotNull
   private final InspectionCategoryType inspectionCategoryType;
   private static final ServiceAction[] $VALUES = $values();

   ServiceAction(InspectionCategoryType inspectionCategoryType) {
      this.inspectionCategoryType = inspectionCategoryType;
   }

   @NotNull
   public final InspectionCategoryType getInspectionCategoryType() {
      return this.inspectionCategoryType;
   }

   private static final ServiceAction[] $values() {
      return new ServiceAction[]{
         HEAD_UNIT_CHECK_DESIGN_COVER,
         HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE,
         HEAD_UNIT_CHECK_BUTTONS,
         HEAD_UNIT_CHECK_CONTACTS,
         HEAD_UNIT_CHECK_MOUNTING,
         HEAD_UNIT_CHECK_CABLES,
         REMOTE_CONTROL_TURN_ON_OFF,
         REMOTE_CONTROL_CHECK_BUTTONS,
         REMOTE_CONTROL_CHECK_MOUNTING,
         REMOTE_CONTROL_CHECK_CABLES,
         REMOTE_CONTROL_CHECK_DESIGN_COVER,
         BATTERY_CHECK_MOUNTING_AND_LOCK,
         BATTERY_CHECK_TURN_ON_OFF_BIKE,
         BATTERY_CHECK_COVER_CAP,
         BATTERY_CHECK_HOUSING,
         BATTERY_CHECK_CABLES_AND_CONTACTS,
         DRIVE_UNIT_CHECK_DESIGN_COVER,
         DRIVE_UNIT_CHECK_MOUNTING,
         DRIVE_UNIT_CHECK_CRANK_GUIDES,
         DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS,
         DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING,
         DRIVE_UNIT_CHECK_CHAINRING_DAMAGED,
         DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE,
         DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION,
         ABS_CHECK_INDICATOR_LAMP_WORKING,
         ABS_CHECK_CONTROL_UNIT_MOUNTING,
         ABS_CHECK_CONTROL_UNIT_DAMAGED,
         ABS_CHECK_SPEED_SENSORS,
         ABS_CHECK_CABLES,
         ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE,
         BCM_CHECK_HOUSING,
         BCM_CHECK_MOUNTING,
         BCM_CHECK_CABLES,
         BCM_CHECK_CONNECTIONS,
         BRC3300_CHECK_BUTTONS,
         BRC3300_CHECK_MOUNTING,
         BRC3300_CHECK_CABLES,
         BHU3200_CHECK_HOUSING,
         BHU3200_CHECK_CONTACTS,
         BHU3200_CHECK_MOUNTING,
         MISC_UPDATE_SOFTWARE,
         MISC_PERFORM_TEST_DRIVE,
         MISC_CHECK_WALK_ASSIST_AND_LIGHT,
         MISC_CHECK_LIGHT,
         MISC_UPDATE_SERVICE_INTERVAL
      };
   }

   @JvmStatic
   @NotNull
   public static final List<ServiceAction> getActionsForType(@NotNull InspectionCategoryType inspectionCategoryType) {
      return Companion.getActionsForType(inspectionCategoryType);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/data/serviceinspection/ServiceAction$Companion;",
            "",
            "()V",
            "getActionsForType",
            "",
            "Lcom/bosch/ebike/diagnostic/data/serviceinspection/ServiceAction;",
            "inspectionCategoryType",
            "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryType;",
            "domain-bike"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @JvmStatic
      @NotNull
      public final List<ServiceAction> getActionsForType(@NotNull InspectionCategoryType inspectionCategoryType) {
         Intrinsics.checkNotNullParameter(inspectionCategoryType, "inspectionCategoryType");
         Object var10000 = Arrays.stream(ServiceAction.values()).filter(x$0 -> ServiceAction.Companion.getActionsForType$lambda$0(inspectionCategoryType, (ServiceAction)x$0)).collect(Collectors.toList());
         Intrinsics.checkNotNullExpressionValue(var10000, "stream(values())\n       \u2026lect(Collectors.toList())");
         return (List<ServiceAction>)var10000;
      }

      private static final boolean getActionsForType$lambda$0(InspectionCategoryType $inspectionCategoryType, ServiceAction it) {
         Intrinsics.checkNotNullParameter($inspectionCategoryType, "$inspectionCategoryType");
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getInspectionCategoryType() == $inspectionCategoryType;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
