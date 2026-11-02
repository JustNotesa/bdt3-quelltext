package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\u0006\u0010\r\u001a\u00020\u0001J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\t\u0010\u0018\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/CanDeviceIdentifier;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;",
         "diagnosable",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;",
         "serialNumber",
         "",
         "productCode",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;Ljava/lang/String;Ljava/lang/String;)V",
         "getDiagnosable",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;",
         "getProductCode",
         "()Ljava/lang/String;",
         "getSerialNumber",
         "clearProductCode",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "",
         "hashCode",
         "",
         "toString",
         "domain-framework"
   }
)
public final class CanDeviceIdentifier implements DeviceIdentifier {
   @NotNull
   private final Diagnosable diagnosable;
   @NotNull
   private final String serialNumber;
   @NotNull
   private final String productCode;

   public CanDeviceIdentifier(@NotNull Diagnosable diagnosable, @NotNull String serialNumber, @NotNull String productCode) {
      super();
      Intrinsics.checkNotNullParameter(diagnosable, "diagnosable");
      Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      this.diagnosable = diagnosable;
      this.serialNumber = serialNumber;
      this.productCode = productCode;
   }

   @NotNull
   public final Diagnosable getDiagnosable() {
      return this.diagnosable;
   }

   @NotNull
   public final String getSerialNumber() {
      return this.serialNumber;
   }

   @NotNull
   public final String getProductCode() {
      return this.productCode;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      }

      if (!Intrinsics.areEqual(this.getClass(), other != null ? other.getClass() : null)) {
         return false;
      }

      Intrinsics.checkNotNull(
         other, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.CanDeviceIdentifier"
      );
      return !Intrinsics.areEqual(this.serialNumber, ((CanDeviceIdentifier)other).serialNumber)
         ? false
         : Intrinsics.areEqual(this.productCode, ((CanDeviceIdentifier)other).productCode);
   }

   @Override
   public int hashCode() {
      int result = this.serialNumber.hashCode();
      return 31 * result + this.productCode.hashCode();
   }

   @NotNull
   public final DeviceIdentifier clearProductCode() {
      return copy$default(this, null, null, "", 3, null);
   }

   @NotNull
   public final Diagnosable component1() {
      return this.diagnosable;
   }

   @NotNull
   public final String component2() {
      return this.serialNumber;
   }

   @NotNull
   public final String component3() {
      return this.productCode;
   }

   @NotNull
   public final CanDeviceIdentifier copy(@NotNull Diagnosable diagnosable, @NotNull String serialNumber, @NotNull String productCode) {
      Intrinsics.checkNotNullParameter(diagnosable, "diagnosable");
      Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      return new CanDeviceIdentifier(diagnosable, serialNumber, productCode);
   }

   public static CanDeviceIdentifier copy$default(
      CanDeviceIdentifier this$0, Diagnosable diagnosable, String serialNumber, String productCode, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         diagnosable = this$0.diagnosable;
      }

      if ((mask & 2) != 0) {
         serialNumber = this$0.serialNumber;
      }

      if ((mask & 4) != 0) {
         productCode = this$0.productCode;
      }

      return this$0.copy(diagnosable, serialNumber, productCode);
   }

   @NotNull
   @Override
   public String toString() {
      return "CanDeviceIdentifier(diagnosable=" + this.diagnosable + ", serialNumber=" + this.serialNumber + ", productCode=" + this.productCode + ")";
   }
}
