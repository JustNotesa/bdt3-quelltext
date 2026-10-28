package com.bosch.ebike.messagebus.constants;

import com.bosch.ebike.messagebus.internal.Address;
import com.bosch.ebike.messagebus.internal.Addressable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/messagebus/constants/BoschDiagnoseAppGatewaysAddresses;",
         "",
         "Lcom/bosch/ebike/messagebus/internal/Addressable;",
         "address",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "(Ljava/lang/String;ILcom/bosch/ebike/messagebus/internal/Address;)V",
         "getAddress",
         "()Lcom/bosch/ebike/messagebus/internal/Address;",
         "E_BIKE",
         "INTERNAL_GATEWAY",
         "LBTP",
         "UI",
         "MessageBus"
   }
)
public enum BoschDiagnoseAppGatewaysAddresses implements Addressable {
   E_BIKE(Address.Companion.fromRawAddress$xj2QHRw((short)3616)),
   INTERNAL_GATEWAY(Address.Companion.fromRawAddress$xj2QHRw((short)3600)),
   LBTP(Address.Companion.fromRawAddress$xj2QHRw((short)3648)),
   UI(Address.Companion.fromRawAddress$xj2QHRw((short)3632));

   @NotNull
   private final Address address;
   private static final BoschDiagnoseAppGatewaysAddresses[] $VALUES = $values();

   BoschDiagnoseAppGatewaysAddresses(Address address) {
      this.address = address;
   }

   @NotNull
   @Override
   public Address getAddress() {
      return this.address;
   }

   private static final BoschDiagnoseAppGatewaysAddresses[] $values() {
      return new BoschDiagnoseAppGatewaysAddresses[]{E_BIKE, INTERNAL_GATEWAY, LBTP, UI};
   }
}
