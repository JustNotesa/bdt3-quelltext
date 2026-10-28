package com.bosch.ebike.messagebus.constants;

import com.bosch.ebike.messagebus.internal.Address;
import com.bosch.ebike.messagebus.internal.Addressable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"\u00a8\u0006#",
   d2 = {
         "Lcom/bosch/ebike/messagebus/constants/ConnectModuleAddresses;",
         "",
         "Lcom/bosch/ebike/messagebus/internal/Addressable;",
         "address",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "(Ljava/lang/String;ILcom/bosch/ebike/messagebus/internal/Address;)V",
         "getAddress",
         "()Lcom/bosch/ebike/messagebus/internal/Address;",
         "ALARM_FEATURE_ENABLED_CONFIGURATION",
         "ALARM_FEATURE_SETTINGS",
         "BATTERY_STATUS",
         "BATTERY_VOLTAGE",
         "BOOTLOADER_SOFTWARE_VERSION",
         "COMPONENT_LOCKED",
         "COMPONENT_LOCK_CONFIGURATION",
         "EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH",
         "EXECUTE_INFORMATION_MANAGER_COMMAND_IBD",
         "EXECUTE_INFORMATION_MANAGER_COMMAND_OEM",
         "EXECUTE_INFORMATION_MANAGER_COMMAND_SP",
         "HARDWARE_SOFTWARE_VERSION",
         "HARDWARE_VERSION",
         "IN_SOFTWARE_INSTALLATION_STATE",
         "IS_SAMPLE_SOFTWARE",
         "LATEST_GNSS_TIMESTAMP",
         "MANUFACTURING_DATE",
         "MODEM_FIRMWARE_VERSION",
         "PART_NUMBER",
         "PRODUCTION_LINE",
         "PRODUCTION_PLANT_CODE",
         "PRODUCT_CODE",
         "PRODUCT_NAME",
         "SERIAL_NUMBER",
         "SHIPPING_MODE",
         "SOFTWARE_VERSION",
         "TRANSPORTATION_MODE_CONFIGURATION",
         "MessageBus"
   }
)
public enum ConnectModuleAddresses implements Addressable {
   ALARM_FEATURE_ENABLED_CONFIGURATION(Address.Companion.fromRawAddress$xj2QHRw((short)2857)),
   ALARM_FEATURE_SETTINGS(Address.Companion.fromRawAddress$xj2QHRw((short)2858)),
   BATTERY_STATUS(Address.Companion.fromRawAddress$xj2QHRw((short)2860)),
   BATTERY_VOLTAGE(Address.Companion.fromRawAddress$xj2QHRw((short)2841)),
   BOOTLOADER_SOFTWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)2833)),
   COMPONENT_LOCKED(Address.Companion.fromRawAddress$xj2QHRw((short)2849)),
   COMPONENT_LOCK_CONFIGURATION(Address.Companion.fromRawAddress$xj2QHRw((short)2850)),
   EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH(Address.Companion.fromRawAddress$xj2QHRw((short)2583)),
   EXECUTE_INFORMATION_MANAGER_COMMAND_IBD(Address.Companion.fromRawAddress$xj2QHRw((short)2580)),
   EXECUTE_INFORMATION_MANAGER_COMMAND_OEM(Address.Companion.fromRawAddress$xj2QHRw((short)2581)),
   EXECUTE_INFORMATION_MANAGER_COMMAND_SP(Address.Companion.fromRawAddress$xj2QHRw((short)2582)),
   HARDWARE_SOFTWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)2820)),
   HARDWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)2819)),
   IN_SOFTWARE_INSTALLATION_STATE(Address.Companion.fromRawAddress$xj2QHRw((short)2853)),
   IS_SAMPLE_SOFTWARE(Address.Companion.fromRawAddress$xj2QHRw((short)2862)),
   LATEST_GNSS_TIMESTAMP(Address.Companion.fromRawAddress$xj2QHRw((short)2861)),
   MANUFACTURING_DATE(Address.Companion.fromRawAddress$xj2QHRw((short)2822)),
   MODEM_FIRMWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)2865)),
   PART_NUMBER(Address.Companion.fromRawAddress$xj2QHRw((short)2818)),
   PRODUCTION_LINE(Address.Companion.fromRawAddress$xj2QHRw((short)2824)),
   PRODUCTION_PLANT_CODE(Address.Companion.fromRawAddress$xj2QHRw((short)2823)),
   PRODUCT_CODE(Address.Companion.fromRawAddress$xj2QHRw((short)2821)),
   PRODUCT_NAME(Address.Companion.fromRawAddress$xj2QHRw((short)2835)),
   SERIAL_NUMBER(Address.Companion.fromRawAddress$xj2QHRw((short)2817)),
   SHIPPING_MODE(Address.Companion.fromRawAddress$xj2QHRw((short)2863)),
   SOFTWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)2827)),
   TRANSPORTATION_MODE_CONFIGURATION(Address.Companion.fromRawAddress$xj2QHRw((short)2840));

   @NotNull
   private final Address address;
   private static final ConnectModuleAddresses[] $VALUES = $values();

   ConnectModuleAddresses(Address address) {
      this.address = address;
   }

   @NotNull
   @Override
   public Address getAddress() {
      return this.address;
   }

   private static final ConnectModuleAddresses[] $values() {
      return new ConnectModuleAddresses[]{
         ALARM_FEATURE_ENABLED_CONFIGURATION,
         ALARM_FEATURE_SETTINGS,
         BATTERY_STATUS,
         BATTERY_VOLTAGE,
         BOOTLOADER_SOFTWARE_VERSION,
         COMPONENT_LOCKED,
         COMPONENT_LOCK_CONFIGURATION,
         EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH,
         EXECUTE_INFORMATION_MANAGER_COMMAND_IBD,
         EXECUTE_INFORMATION_MANAGER_COMMAND_OEM,
         EXECUTE_INFORMATION_MANAGER_COMMAND_SP,
         HARDWARE_SOFTWARE_VERSION,
         HARDWARE_VERSION,
         IN_SOFTWARE_INSTALLATION_STATE,
         IS_SAMPLE_SOFTWARE,
         LATEST_GNSS_TIMESTAMP,
         MANUFACTURING_DATE,
         MODEM_FIRMWARE_VERSION,
         PART_NUMBER,
         PRODUCTION_LINE,
         PRODUCTION_PLANT_CODE,
         PRODUCT_CODE,
         PRODUCT_NAME,
         SERIAL_NUMBER,
         SHIPPING_MODE,
         SOFTWARE_VERSION,
         TRANSPORTATION_MODE_CONFIGURATION
      };
   }
}
