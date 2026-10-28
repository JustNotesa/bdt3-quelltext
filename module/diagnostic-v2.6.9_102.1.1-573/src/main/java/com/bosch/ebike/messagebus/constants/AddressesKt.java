package com.bosch.ebike.messagebus.constants;

import com.bosch.ebike.messagebus.internal.Address;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004",
   d2 = {
         "BoschDiagnoseAppBrokerAddress",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "getBoschDiagnoseAppBrokerAddress",
         "()Lcom/bosch/ebike/messagebus/internal/Address;",
         "MessageBus"
   }
)
public final class AddressesKt {
   @NotNull
   private static final Address BoschDiagnoseAppBrokerAddress = Address.Companion.fromRawAddress$xj2QHRw((short)3584);

   @NotNull
   public static final Address getBoschDiagnoseAppBrokerAddress() {
      return BoschDiagnoseAppBrokerAddress;
   }
}
