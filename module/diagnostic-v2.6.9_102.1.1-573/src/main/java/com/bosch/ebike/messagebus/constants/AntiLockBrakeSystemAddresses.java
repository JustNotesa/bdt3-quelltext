package com.bosch.ebike.messagebus.constants;

import com.bosch.ebike.messagebus.internal.Address;
import com.bosch.ebike.messagebus.internal.Addressable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*\u00a8\u0006+",
   d2 = {
         "Lcom/bosch/ebike/messagebus/constants/AntiLockBrakeSystemAddresses;",
         "",
         "Lcom/bosch/ebike/messagebus/internal/Addressable;",
         "address",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "(Ljava/lang/String;ILcom/bosch/ebike/messagebus/internal/Address;)V",
         "getAddress",
         "()Lcom/bosch/ebike/messagebus/internal/Address;",
         "ABS_CALIBRATION_TYPE",
         "ABS_MODE",
         "ABS_RELEASED_AFTER_ASSEMBLY",
         "ANTI_LOCK_BRAKE_SYSTEM_FEATURE_PROPERTIES_RELEASE3",
         "AVAILABLE_ABS_MODES",
         "BOOTLOADER_SOFTWARE_VERSION",
         "BRAKE_HOSE_LENGTH_FROM_FRONT_ANTI_LOCK_BRAKE_SYSTEM_TO_WHEEL_CALIPER",
         "BRAKE_HOSE_LENGTH_FROM_MASTER_CYLINDER_TO_FRONT_ANTI_LOCK_BRAKE_SYSTEM",
         "COMPONENT_LOCKED",
         "COMPONENT_LOCK_CONFIGURATION",
         "EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH",
         "EXECUTE_INFORMATION_MANAGER_COMMAND_IBD",
         "EXECUTE_INFORMATION_MANAGER_COMMAND_OEM",
         "EXECUTE_INFORMATION_MANAGER_COMMAND_SP",
         "FRONT_BRAKE_DISC_SIZE",
         "FRONT_BRAKE_FOUNDATION",
         "FRONT_WHEEL_CIRCUMFERENCE",
         "FRONT_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST_RESULT",
         "HARDWARE_SOFTWARE_VERSION",
         "HARDWARE_VERSION",
         "IN_SOFTWARE_INSTALLATION_STATE",
         "IS_SAMPLE_SOFTWARE",
         "IS_TWO_CHANNEL_SYSTEM",
         "MANUFACTURING_DATE",
         "NUMBER_OF_SOFTWARE_UPDATES",
         "PART_NUMBER",
         "PRODUCT_CODE",
         "PRODUCT_NAME",
         "REAR_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST_RESULT",
         "RESET_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST_RESULT",
         "SERIAL_NUMBER",
         "SIGNAL_LAMP_CONTROL",
         "SOFTWARE_VERSION",
         "TRIGGER_FRONT_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST",
         "TRIGGER_REAR_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST",
         "MessageBus"
   }
)
public enum AntiLockBrakeSystemAddresses implements Addressable {
   ABS_CALIBRATION_TYPE(Address.Companion.fromRawAddress$xj2QHRw((short)2328)),
   ABS_MODE(Address.Companion.fromRawAddress$xj2QHRw((short)2313)),
   ABS_RELEASED_AFTER_ASSEMBLY(Address.Companion.fromRawAddress$xj2QHRw((short)2325)),
   ANTI_LOCK_BRAKE_SYSTEM_FEATURE_PROPERTIES_RELEASE3(Address.Companion.fromRawAddress$xj2QHRw((short)2323)),
   AVAILABLE_ABS_MODES(Address.Companion.fromRawAddress$xj2QHRw((short)2314)),
   BOOTLOADER_SOFTWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)2311)),
   BRAKE_HOSE_LENGTH_FROM_FRONT_ANTI_LOCK_BRAKE_SYSTEM_TO_WHEEL_CALIPER(Address.Companion.fromRawAddress$xj2QHRw((short)2349)),
   BRAKE_HOSE_LENGTH_FROM_MASTER_CYLINDER_TO_FRONT_ANTI_LOCK_BRAKE_SYSTEM(Address.Companion.fromRawAddress$xj2QHRw((short)2348)),
   COMPONENT_LOCKED(Address.Companion.fromRawAddress$xj2QHRw((short)2321)),
   COMPONENT_LOCK_CONFIGURATION(Address.Companion.fromRawAddress$xj2QHRw((short)2322)),
   EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH(Address.Companion.fromRawAddress$xj2QHRw((short)2340)),
   EXECUTE_INFORMATION_MANAGER_COMMAND_IBD(Address.Companion.fromRawAddress$xj2QHRw((short)2337)),
   EXECUTE_INFORMATION_MANAGER_COMMAND_OEM(Address.Companion.fromRawAddress$xj2QHRw((short)2338)),
   EXECUTE_INFORMATION_MANAGER_COMMAND_SP(Address.Companion.fromRawAddress$xj2QHRw((short)2339)),
   FRONT_BRAKE_DISC_SIZE(Address.Companion.fromRawAddress$xj2QHRw((short)2332)),
   FRONT_BRAKE_FOUNDATION(Address.Companion.fromRawAddress$xj2QHRw((short)2331)),
   FRONT_WHEEL_CIRCUMFERENCE(Address.Companion.fromRawAddress$xj2QHRw((short)2330)),
   FRONT_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST_RESULT(Address.Companion.fromRawAddress$xj2QHRw((short)2327)),
   HARDWARE_SOFTWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)2309)),
   HARDWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)2308)),
   IN_SOFTWARE_INSTALLATION_STATE(Address.Companion.fromRawAddress$xj2QHRw((short)2315)),
   IS_SAMPLE_SOFTWARE(Address.Companion.fromRawAddress$xj2QHRw((short)2317)),
   IS_TWO_CHANNEL_SYSTEM(Address.Companion.fromRawAddress$xj2QHRw((short)2316)),
   MANUFACTURING_DATE(Address.Companion.fromRawAddress$xj2QHRw((short)2320)),
   NUMBER_OF_SOFTWARE_UPDATES(Address.Companion.fromRawAddress$xj2QHRw((short)2324)),
   PART_NUMBER(Address.Companion.fromRawAddress$xj2QHRw((short)2306)),
   PRODUCT_CODE(Address.Companion.fromRawAddress$xj2QHRw((short)2307)),
   PRODUCT_NAME(Address.Companion.fromRawAddress$xj2QHRw((short)2319)),
   REAR_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST_RESULT(Address.Companion.fromRawAddress$xj2QHRw((short)2326)),
   RESET_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST_RESULT(Address.Companion.fromRawAddress$xj2QHRw((short)2347)),
   SERIAL_NUMBER(Address.Companion.fromRawAddress$xj2QHRw((short)2305)),
   SIGNAL_LAMP_CONTROL(Address.Companion.fromRawAddress$xj2QHRw((short)2312)),
   SOFTWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)2310)),
   TRIGGER_FRONT_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST(Address.Companion.fromRawAddress$xj2QHRw((short)2344)),
   TRIGGER_REAR_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST(Address.Companion.fromRawAddress$xj2QHRw((short)2345));

   @NotNull
   private final Address address;
   private static final AntiLockBrakeSystemAddresses[] $VALUES = $values();

   AntiLockBrakeSystemAddresses(Address address) {
      this.address = address;
   }

   @NotNull
   @Override
   public Address getAddress() {
      return this.address;
   }

   private static final AntiLockBrakeSystemAddresses[] $values() {
      return new AntiLockBrakeSystemAddresses[]{
         ABS_CALIBRATION_TYPE,
         ABS_MODE,
         ABS_RELEASED_AFTER_ASSEMBLY,
         ANTI_LOCK_BRAKE_SYSTEM_FEATURE_PROPERTIES_RELEASE3,
         AVAILABLE_ABS_MODES,
         BOOTLOADER_SOFTWARE_VERSION,
         BRAKE_HOSE_LENGTH_FROM_FRONT_ANTI_LOCK_BRAKE_SYSTEM_TO_WHEEL_CALIPER,
         BRAKE_HOSE_LENGTH_FROM_MASTER_CYLINDER_TO_FRONT_ANTI_LOCK_BRAKE_SYSTEM,
         COMPONENT_LOCKED,
         COMPONENT_LOCK_CONFIGURATION,
         EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH,
         EXECUTE_INFORMATION_MANAGER_COMMAND_IBD,
         EXECUTE_INFORMATION_MANAGER_COMMAND_OEM,
         EXECUTE_INFORMATION_MANAGER_COMMAND_SP,
         FRONT_BRAKE_DISC_SIZE,
         FRONT_BRAKE_FOUNDATION,
         FRONT_WHEEL_CIRCUMFERENCE,
         FRONT_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST_RESULT,
         HARDWARE_SOFTWARE_VERSION,
         HARDWARE_VERSION,
         IN_SOFTWARE_INSTALLATION_STATE,
         IS_SAMPLE_SOFTWARE,
         IS_TWO_CHANNEL_SYSTEM,
         MANUFACTURING_DATE,
         NUMBER_OF_SOFTWARE_UPDATES,
         PART_NUMBER,
         PRODUCT_CODE,
         PRODUCT_NAME,
         REAR_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST_RESULT,
         RESET_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST_RESULT,
         SERIAL_NUMBER,
         SIGNAL_LAMP_CONTROL,
         SOFTWARE_VERSION,
         TRIGGER_FRONT_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST,
         TRIGGER_REAR_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST
      };
   }
}
