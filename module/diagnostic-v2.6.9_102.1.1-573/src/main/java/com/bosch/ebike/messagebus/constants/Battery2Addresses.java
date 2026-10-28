package com.bosch.ebike.messagebus.constants;

import com.bosch.ebike.messagebus.internal.Address;
import com.bosch.ebike.messagebus.internal.Addressable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,\u00a8\u0006-",
   d2 = {
         "Lcom/bosch/ebike/messagebus/constants/Battery2Addresses;",
         "",
         "Lcom/bosch/ebike/messagebus/internal/Addressable;",
         "address",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "(Ljava/lang/String;ILcom/bosch/ebike/messagebus/internal/Address;)V",
         "getAddress",
         "()Lcom/bosch/ebike/messagebus/internal/Address;",
         "BOOTLOADER_SOFTWARE_VERSION",
         "BUTTON_PRESSED",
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
         "SERIAL_NUMBER",
         "SOFTWARE_VERSION",
         "SO_C_LOWER_LIMIT",
         "SO_C_UPPER_LIMIT",
         "STATE_OF_CHARGE",
         "MessageBus"
   }
)
public enum Battery2Addresses implements Addressable {
   BOOTLOADER_SOFTWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)647)),
   BUTTON_PRESSED(Address.Companion.fromRawAddress$xj2QHRw((short)699)),
   COMPONENT_LOCKED(Address.Companion.fromRawAddress$xj2QHRw((short)664)),
   COMPONENT_LOCK_CONFIGURATION(Address.Companion.fromRawAddress$xj2QHRw((short)663)),
   DEACTIVATE(Address.Companion.fromRawAddress$xj2QHRw((short)666)),
   DEACTIVATION_INDICATION(Address.Companion.fromRawAddress$xj2QHRw((short)665)),
   DELIVERED_WH_OVER_LIFETIME(Address.Companion.fromRawAddress$xj2QHRw((short)668)),
   DURATION_IN_THERMAL_PROTECTION(Address.Companion.fromRawAddress$xj2QHRw((short)669)),
   ENABLE_BUTTON_TEST_MODE(Address.Companion.fromRawAddress$xj2QHRw((short)698)),
   ENABLE_LED_TEST_MODE(Address.Companion.fromRawAddress$xj2QHRw((short)696)),
   EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH(Address.Companion.fromRawAddress$xj2QHRw((short)684)),
   EXECUTE_INFORMATION_MANAGER_COMMAND_IBD(Address.Companion.fromRawAddress$xj2QHRw((short)681)),
   EXECUTE_INFORMATION_MANAGER_COMMAND_OEM(Address.Companion.fromRawAddress$xj2QHRw((short)682)),
   EXECUTE_INFORMATION_MANAGER_COMMAND_SP(Address.Companion.fromRawAddress$xj2QHRw((short)683)),
   FEATURE_PROPERTIES_RELEASE1(Address.Companion.fromRawAddress$xj2QHRw((short)702)),
   HARDWARE_SOFTWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)645)),
   HARDWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)644)),
   IN_SOFTWARE_INSTALLATION_STATE(Address.Companion.fromRawAddress$xj2QHRw((short)678)),
   IS_SAMPLE_SOFTWARE(Address.Companion.fromRawAddress$xj2QHRw((short)677)),
   LAST_END_OF_CHARGE_VOLTAGE(Address.Companion.fromRawAddress$xj2QHRw((short)670)),
   LED_TEST_PATTERN_ON(Address.Companion.fromRawAddress$xj2QHRw((short)697)),
   MANUFACTURING_DATE(Address.Companion.fromRawAddress$xj2QHRw((short)676)),
   MAXIMUM_CHARGING_CURRENT(Address.Companion.fromRawAddress$xj2QHRw((short)671)),
   MAXIMUM_PACK_TEMPERATURE(Address.Companion.fromRawAddress$xj2QHRw((short)672)),
   MINIMUM_PACK_TEMPERATURE(Address.Companion.fromRawAddress$xj2QHRw((short)673)),
   NUMBER_OF_FULL_CHARGE_CYCLES(Address.Companion.fromRawAddress$xj2QHRw((short)662)),
   PART_NUMBER(Address.Companion.fromRawAddress$xj2QHRw((short)642)),
   PRESENT_CELL_TEMPERATURE(Address.Companion.fromRawAddress$xj2QHRw((short)651)),
   PRESENT_CELL_VOLTAGE(Address.Companion.fromRawAddress$xj2QHRw((short)652)),
   PRODUCT_CODE(Address.Companion.fromRawAddress$xj2QHRw((short)643)),
   PRODUCT_NAME(Address.Companion.fromRawAddress$xj2QHRw((short)667)),
   REMAINING_ENERGY(Address.Companion.fromRawAddress$xj2QHRw((short)658)),
   SERIAL_NUMBER(Address.Companion.fromRawAddress$xj2QHRw((short)641)),
   SOFTWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)646)),
   SO_C_LOWER_LIMIT(Address.Companion.fromRawAddress$xj2QHRw((short)674)),
   SO_C_UPPER_LIMIT(Address.Companion.fromRawAddress$xj2QHRw((short)675)),
   STATE_OF_CHARGE(Address.Companion.fromRawAddress$xj2QHRw((short)648));

   @NotNull
   private final Address address;
   private static final Battery2Addresses[] $VALUES = $values();

   Battery2Addresses(Address address) {
      this.address = address;
   }

   @NotNull
   @Override
   public Address getAddress() {
      return this.address;
   }

   private static final Battery2Addresses[] $values() {
      return new Battery2Addresses[]{
         BOOTLOADER_SOFTWARE_VERSION,
         BUTTON_PRESSED,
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
         SERIAL_NUMBER,
         SOFTWARE_VERSION,
         SO_C_LOWER_LIMIT,
         SO_C_UPPER_LIMIT,
         STATE_OF_CHARGE
      };
   }
}
