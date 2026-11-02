package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BleDeviceIdentifier;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;",
         "macAddress",
         "",
         "([B)V",
         "getMacAddress",
         "()[B",
         "equals",
         "",
         "other",
         "",
         "hashCode",
         "",
         "toString",
         "",
         "domain-framework"
   }
)
public final class BleDeviceIdentifier implements DeviceIdentifier {
   @NotNull
   private final byte[] macAddress;

   public BleDeviceIdentifier(@NotNull byte[] macAddress) {
      super();
      Intrinsics.checkNotNullParameter(macAddress, "macAddress");
      this.macAddress = macAddress;
   }

   @NotNull
   public final byte[] getMacAddress() {
      return this.macAddress;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof BleDeviceIdentifier) ? false : Arrays.equals(this.macAddress, ((BleDeviceIdentifier)other).macAddress);
      }
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(this.macAddress);
   }

   @NotNull
   @Override
   public String toString() {
      String macAddressText = Arrays.toString(this.macAddress);
      Intrinsics.checkNotNullExpressionValue(macAddressText, "toString(this)");
      return "BleDeviceIdentifier(macAddress=" + macAddressText + ")";
   }
}
