package com.bosch.ebike.messagebus.constants;

import com.bosch.ebike.messagebus.internal.Address;
import com.bosch.ebike.messagebus.internal.Addressable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0\u00a8\u00061",
   d2 = {
         "Lcom/bosch/ebike/messagebus/constants/BatteryAddresses;",
         "",
         "Lcom/bosch/ebike/messagebus/internal/Addressable;",
         "address",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "(Ljava/lang/String;ILcom/bosch/ebike/messagebus/internal/Address;)V",
         "getAddress",
         "()Lcom/bosch/ebike/messagebus/internal/Address;",
         "BOOTLOADER_SOFTWARE_VERSION",
         "BUTTON_PRESSED",
         "CHARGER_CONNECTED",
         "CHARGING_ACTIVE",
         "COMPONENT_LOCKED",
         "COMPONENT_LOCK_CONFIGURATION",
         "DEACTIVATE",
         "DEACTIVATION_INDICATION",
         "DELIVERED_WH_OVER_LIFETIME",
         "DURATION_IN_THERMAL_PROTECTION",
         "ENABLE_BUTTON_TEST_MODE",
         "ENABLE_LED_TEST_MODE",
         "EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH",
         "EXECUTE_INFORMATION_MANAGER_COMMAND_IBD",
         "EXECUTE_INFORMATION_MANAGER_COMMAND_OEM",
         "EXECUTE_INFORMATION_MANAGER_COMMAND_SP",
         "FEATURE_PROPERTIES_RELEASE1",
         "HARDWARE_SOFTWARE_VERSION",
         "HARDWARE_VERSION",
         "IN_SOFTWARE_INSTALLATION_STATE",
         "IS_SAMPLE_SOFTWARE",
         "LAST_END_OF_CHARGE_VOLTAGE",
         "LED_TEST_PATTERN_ON",
         "MANUFACTURING_DATE",
         "MAXIMUM_CHARGING_CURRENT",
         "MAXIMUM_PACK_TEMPERATURE",
         "MINIMUM_PACK_TEMPERATURE",
         "NUMBER_OF_FULL_CHARGE_CYCLES",
         "PART_NUMBER",
         "PRESENT_CELL_TEMPERATURE",
         "PRESENT_CELL_VOLTAGE",
         "PRODUCT_CODE",
         "PRODUCT_NAME",
         "REMAINING_ENERGY",
         "REMAINING_ENERGY_FOR_RIDER",
         "SERIAL_NUMBER",
         "SERVICE_CHARGE_STATE",
         "SOFTWARE_VERSION",
         "SO_C_LOWER_LIMIT",
         "SO_C_UPPER_LIMIT",
         "STATE_OF_CHARGE",
         "MessageBus"
   }
)
public enum BatteryAddresses implements Addressable {
   BOOTLOADER_SOFTWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)135)),
   BUTTON_PRESSED(Address.Companion.fromRawAddress$xj2QHRw((short)187)),
   CHARGER_CONNECTED(Address.Companion.fromRawAddress$xj2QHRw((short)137)),
   CHARGING_ACTIVE(Address.Companion.fromRawAddress$xj2QHRw((short)138)),
   COMPONENT_LOCKED(Address.Companion.fromRawAddress$xj2QHRw((short)152)),
   COMPONENT_LOCK_CONFIGURATION(Address.Companion.fromRawAddress$xj2QHRw((short)151)),
   DEACTIVATE(Address.Companion.fromRawAddress$xj2QHRw((short)154)),
   DEACTIVATION_INDICATION(Address.Companion.fromRawAddress$xj2QHRw((short)153)),
   DELIVERED_WH_OVER_LIFETIME(Address.Companion.fromRawAddress$xj2QHRw((short)156)),
   DURATION_IN_THERMAL_PROTECTION(Address.Companion.fromRawAddress$xj2QHRw((short)157)),
   ENABLE_BUTTON_TEST_MODE(Address.Companion.fromRawAddress$xj2QHRw((short)186)),
   ENABLE_LED_TEST_MODE(Address.Companion.fromRawAddress$xj2QHRw((short)184)),
   EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH(Address.Companion.fromRawAddress$xj2QHRw((short)172)),
   EXECUTE_INFORMATION_MANAGER_COMMAND_IBD(Address.Companion.fromRawAddress$xj2QHRw((short)169)),
   EXECUTE_INFORMATION_MANAGER_COMMAND_OEM(Address.Companion.fromRawAddress$xj2QHRw((short)170)),
   EXECUTE_INFORMATION_MANAGER_COMMAND_SP(Address.Companion.fromRawAddress$xj2QHRw((short)171)),
   FEATURE_PROPERTIES_RELEASE1(Address.Companion.fromRawAddress$xj2QHRw((short)190)),
   HARDWARE_SOFTWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)133)),
   HARDWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)132)),
   IN_SOFTWARE_INSTALLATION_STATE(Address.Companion.fromRawAddress$xj2QHRw((short)166)),
   IS_SAMPLE_SOFTWARE(Address.Companion.fromRawAddress$xj2QHRw((short)165)),
   LAST_END_OF_CHARGE_VOLTAGE(Address.Companion.fromRawAddress$xj2QHRw((short)158)),
   LED_TEST_PATTERN_ON(Address.Companion.fromRawAddress$xj2QHRw((short)185)),
   MANUFACTURING_DATE(Address.Companion.fromRawAddress$xj2QHRw((short)164)),
   MAXIMUM_CHARGING_CURRENT(Address.Companion.fromRawAddress$xj2QHRw((short)159)),
   MAXIMUM_PACK_TEMPERATURE(Address.Companion.fromRawAddress$xj2QHRw((short)160)),
   MINIMUM_PACK_TEMPERATURE(Address.Companion.fromRawAddress$xj2QHRw((short)161)),
   NUMBER_OF_FULL_CHARGE_CYCLES(Address.Companion.fromRawAddress$xj2QHRw((short)150)),
   PART_NUMBER(Address.Companion.fromRawAddress$xj2QHRw((short)130)),
   PRESENT_CELL_TEMPERATURE(Address.Companion.fromRawAddress$xj2QHRw((short)139)),
   PRESENT_CELL_VOLTAGE(Address.Companion.fromRawAddress$xj2QHRw((short)140)),
   PRODUCT_CODE(Address.Companion.fromRawAddress$xj2QHRw((short)131)),
   PRODUCT_NAME(Address.Companion.fromRawAddress$xj2QHRw((short)155)),
   REMAINING_ENERGY(Address.Companion.fromRawAddress$xj2QHRw((short)146)),
   REMAINING_ENERGY_FOR_RIDER(Address.Companion.fromRawAddress$xj2QHRw((short)145)),
   SERIAL_NUMBER(Address.Companion.fromRawAddress$xj2QHRw((short)129)),
   SERVICE_CHARGE_STATE(Address.Companion.fromRawAddress$xj2QHRw((short)191)),
   SOFTWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)134)),
   SO_C_LOWER_LIMIT(Address.Companion.fromRawAddress$xj2QHRw((short)162)),
   SO_C_UPPER_LIMIT(Address.Companion.fromRawAddress$xj2QHRw((short)163)),
   STATE_OF_CHARGE(Address.Companion.fromRawAddress$xj2QHRw((short)136));

   @NotNull
   private final Address address;
   private static final BatteryAddresses[] $VALUES = $values();

   BatteryAddresses(Address address) {
      this.address = address;
   }

   @NotNull
   @Override
   public Address getAddress() {
      return this.address;
   }

   private static final BatteryAddresses[] $values() {
      return new BatteryAddresses[]{
         BOOTLOADER_SOFTWARE_VERSION,
         BUTTON_PRESSED,
         CHARGER_CONNECTED,
         CHARGING_ACTIVE,
         COMPONENT_LOCKED,
         COMPONENT_LOCK_CONFIGURATION,
         DEACTIVATE,
         DEACTIVATION_INDICATION,
         DELIVERED_WH_OVER_LIFETIME,
         DURATION_IN_THERMAL_PROTECTION,
         ENABLE_BUTTON_TEST_MODE,
         ENABLE_LED_TEST_MODE,
         EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH,
         EXECUTE_INFORMATION_MANAGER_COMMAND_IBD,
         EXECUTE_INFORMATION_MANAGER_COMMAND_OEM,
         EXECUTE_INFORMATION_MANAGER_COMMAND_SP,
         FEATURE_PROPERTIES_RELEASE1,
         HARDWARE_SOFTWARE_VERSION,
         HARDWARE_VERSION,
         IN_SOFTWARE_INSTALLATION_STATE,
         IS_SAMPLE_SOFTWARE,
         LAST_END_OF_CHARGE_VOLTAGE,
         LED_TEST_PATTERN_ON,
         MANUFACTURING_DATE,
         MAXIMUM_CHARGING_CURRENT,
         MAXIMUM_PACK_TEMPERATURE,
         MINIMUM_PACK_TEMPERATURE,
         NUMBER_OF_FULL_CHARGE_CYCLES,
         PART_NUMBER,
         PRESENT_CELL_TEMPERATURE,
         PRESENT_CELL_VOLTAGE,
         PRODUCT_CODE,
         PRODUCT_NAME,
         REMAINING_ENERGY,
         REMAINING_ENERGY_FOR_RIDER,
         SERIAL_NUMBER,
         SERVICE_CHARGE_STATE,
         SOFTWARE_VERSION,
         SO_C_LOWER_LIMIT,
         SO_C_UPPER_LIMIT,
         STATE_OF_CHARGE
      };
   }
}
