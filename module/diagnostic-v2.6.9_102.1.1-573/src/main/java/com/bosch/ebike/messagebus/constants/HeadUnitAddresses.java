package com.bosch.ebike.messagebus.constants;

import com.bosch.ebike.messagebus.internal.Address;
import com.bosch.ebike.messagebus.internal.Addressable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/messagebus/constants/HeadUnitAddresses;",
         "",
         "Lcom/bosch/ebike/messagebus/internal/Addressable;",
         "address",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "(Ljava/lang/String;ILcom/bosch/ebike/messagebus/internal/Address;)V",
         "getAddress",
         "()Lcom/bosch/ebike/messagebus/internal/Address;",
         "BOOTLOADER_SOFTWARE_VERSION",
         "COMPONENT_LOCKED",
         "COMPONENT_LOCK_CONFIGURATION",
         "DISPLAY_BRIGHTNESS_CONFIGURATION",
         "EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH",
         "EXECUTE_INFORMATION_MANAGER_COMMAND_IBD",
         "EXECUTE_INFORMATION_MANAGER_COMMAND_OEM",
         "EXECUTE_INFORMATION_MANAGER_COMMAND_SP",
         "HARDWARE_SOFTWARE_VERSION",
         "HARDWARE_VERSION",
         "HEAD_UNIT_FEATURE_PROPERTIES_RELEASE1",
         "HEAD_UNIT_FEATURE_PROPERTIES_RELEASE2",
         "HEAD_UNIT_FEATURE_PROPERTIES_RELEASE3",
         "IN_SOFTWARE_INSTALLATION_STATE",
         "IS_SAMPLE_SOFTWARE",
         "MANUFACTURING_DATE",
         "PART_NUMBER",
         "PRODUCT_CODE",
         "PRODUCT_NAME",
         "SERIAL_NUMBER",
         "SIGNAL_LAMP_HASH_WITH_ALIVE_COUNTER",
         "SOFTWARE_VERSION",
         "UI_PRIORITY",
         "MessageBus"
   }
)
public enum HeadUnitAddresses implements Addressable {
   BOOTLOADER_SOFTWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)3335)),
   COMPONENT_LOCKED(Address.Companion.fromRawAddress$xj2QHRw((short)3344)),
   COMPONENT_LOCK_CONFIGURATION(Address.Companion.fromRawAddress$xj2QHRw((short)3345)),
   DISPLAY_BRIGHTNESS_CONFIGURATION(Address.Companion.fromRawAddress$xj2QHRw((short)3346)),
   EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH(Address.Companion.fromRawAddress$xj2QHRw((short)3095)),
   EXECUTE_INFORMATION_MANAGER_COMMAND_IBD(Address.Companion.fromRawAddress$xj2QHRw((short)3092)),
   EXECUTE_INFORMATION_MANAGER_COMMAND_OEM(Address.Companion.fromRawAddress$xj2QHRw((short)3093)),
   EXECUTE_INFORMATION_MANAGER_COMMAND_SP(Address.Companion.fromRawAddress$xj2QHRw((short)3094)),
   HARDWARE_SOFTWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)3333)),
   HARDWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)3332)),
   HEAD_UNIT_FEATURE_PROPERTIES_RELEASE1(Address.Companion.fromRawAddress$xj2QHRw((short)3349)),
   HEAD_UNIT_FEATURE_PROPERTIES_RELEASE2(Address.Companion.fromRawAddress$xj2QHRw((short)3353)),
   HEAD_UNIT_FEATURE_PROPERTIES_RELEASE3(Address.Companion.fromRawAddress$xj2QHRw((short)3357)),
   IN_SOFTWARE_INSTALLATION_STATE(Address.Companion.fromRawAddress$xj2QHRw((short)3348)),
   IS_SAMPLE_SOFTWARE(Address.Companion.fromRawAddress$xj2QHRw((short)3338)),
   MANUFACTURING_DATE(Address.Companion.fromRawAddress$xj2QHRw((short)3336)),
   PART_NUMBER(Address.Companion.fromRawAddress$xj2QHRw((short)3330)),
   PRODUCT_CODE(Address.Companion.fromRawAddress$xj2QHRw((short)3331)),
   PRODUCT_NAME(Address.Companion.fromRawAddress$xj2QHRw((short)3337)),
   SERIAL_NUMBER(Address.Companion.fromRawAddress$xj2QHRw((short)3329)),
   SIGNAL_LAMP_HASH_WITH_ALIVE_COUNTER(Address.Companion.fromRawAddress$xj2QHRw((short)3350)),
   SOFTWARE_VERSION(Address.Companion.fromRawAddress$xj2QHRw((short)3334)),
   UI_PRIORITY(Address.Companion.fromRawAddress$xj2QHRw((short)3339));

   @NotNull
   private final Address address;
   private static final HeadUnitAddresses[] $VALUES = $values();

   HeadUnitAddresses(Address address) {
      this.address = address;
   }

   @NotNull
   @Override
   public Address getAddress() {
      return this.address;
   }

   private static final HeadUnitAddresses[] $values() {
      return new HeadUnitAddresses[]{
         BOOTLOADER_SOFTWARE_VERSION,
         COMPONENT_LOCKED,
         COMPONENT_LOCK_CONFIGURATION,
         DISPLAY_BRIGHTNESS_CONFIGURATION,
         EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH,
         EXECUTE_INFORMATION_MANAGER_COMMAND_IBD,
         EXECUTE_INFORMATION_MANAGER_COMMAND_OEM,
         EXECUTE_INFORMATION_MANAGER_COMMAND_SP,
         HARDWARE_SOFTWARE_VERSION,
         HARDWARE_VERSION,
         HEAD_UNIT_FEATURE_PROPERTIES_RELEASE1,
         HEAD_UNIT_FEATURE_PROPERTIES_RELEASE2,
         HEAD_UNIT_FEATURE_PROPERTIES_RELEASE3,
         IN_SOFTWARE_INSTALLATION_STATE,
         IS_SAMPLE_SOFTWARE,
         MANUFACTURING_DATE,
         PART_NUMBER,
         PRODUCT_CODE,
         PRODUCT_NAME,
         SERIAL_NUMBER,
         SIGNAL_LAMP_HASH_WITH_ALIVE_COUNTER,
         SOFTWARE_VERSION,
         UI_PRIORITY
      };
   }
}
