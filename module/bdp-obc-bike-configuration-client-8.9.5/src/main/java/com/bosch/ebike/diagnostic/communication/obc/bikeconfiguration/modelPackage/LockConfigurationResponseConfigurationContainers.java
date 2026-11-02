package com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/LockConfigurationResponseConfigurationContainers;",
         "",
         "productCode",
         "",
         "serialNumber",
         "partNumber",
         "configuration",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getConfiguration",
         "()Ljava/lang/String;",
         "getPartNumber",
         "getProductCode",
         "getSerialNumber",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-bike-configuration-client"
   }
)
public final class LockConfigurationResponseConfigurationContainers {
   @Nullable
   private final String productCode;
   @Nullable
   private final String serialNumber;
   @Nullable
   private final String partNumber;
   @Nullable
   private final String configuration;

   public LockConfigurationResponseConfigurationContainers(
      @Json(name = "productCode") @Nullable String productCode,
      @Json(name = "serialNumber") @Nullable String serialNumber,
      @Json(name = "partNumber") @Nullable String partNumber,
      @Json(name = "configuration") @Nullable String configuration
   ) {
      this.productCode = productCode;
      this.serialNumber = serialNumber;
      this.partNumber = partNumber;
      this.configuration = configuration;
   }

   public LockConfigurationResponseConfigurationContainers(String productCode, String serialNumber, String partNumber, String configuration, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? null : productCode), ((mask & 2) != 0 ? null : serialNumber), ((mask & 4) != 0 ? null : partNumber), ((mask & 8) != 0 ? null : configuration));
   }

   @Nullable
   public final String getProductCode() {
      return this.productCode;
   }

   @Nullable
   public final String getSerialNumber() {
      return this.serialNumber;
   }

   @Nullable
   public final String getPartNumber() {
      return this.partNumber;
   }

   @Nullable
   public final String getConfiguration() {
      return this.configuration;
   }

   @Nullable
   public final String component1() {
      return this.productCode;
   }

   @Nullable
   public final String component2() {
      return this.serialNumber;
   }

   @Nullable
   public final String component3() {
      return this.partNumber;
   }

   @Nullable
   public final String component4() {
      return this.configuration;
   }

   @NotNull
   public final LockConfigurationResponseConfigurationContainers copy(
      @Json(name = "productCode") @Nullable String productCode,
      @Json(name = "serialNumber") @Nullable String serialNumber,
      @Json(name = "partNumber") @Nullable String partNumber,
      @Json(name = "configuration") @Nullable String configuration
   ) {
      return new LockConfigurationResponseConfigurationContainers(productCode, serialNumber, partNumber, configuration);
   }

   public static LockConfigurationResponseConfigurationContainers copy$default(
      LockConfigurationResponseConfigurationContainers containers, String productCode, String serialNumber, String partNumber, String configuration, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         productCode = containers.productCode;
      }

      if ((mask & 2) != 0) {
         serialNumber = containers.serialNumber;
      }

      if ((mask & 4) != 0) {
         partNumber = containers.partNumber;
      }

      if ((mask & 8) != 0) {
         configuration = containers.configuration;
      }

      return containers.copy(productCode, serialNumber, partNumber, configuration);
   }

   @NotNull
   @Override
   public String toString() {
      return "LockConfigurationResponseConfigurationContainers(productCode="
         + this.productCode
         + ", serialNumber="
         + this.serialNumber
         + ", partNumber="
         + this.partNumber
         + ", configuration="
         + this.configuration
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.productCode == null ? 0 : this.productCode.hashCode();
      result = result * 31 + (this.serialNumber == null ? 0 : this.serialNumber.hashCode());
      result = result * 31 + (this.partNumber == null ? 0 : this.partNumber.hashCode());
      return result * 31 + (this.configuration == null ? 0 : this.configuration.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof LockConfigurationResponseConfigurationContainers otherContainers)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productCode, otherContainers.productCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.serialNumber, otherContainers.serialNumber)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.partNumber, otherContainers.partNumber) ? false : Intrinsics.areEqual(this.configuration, otherContainers.configuration);
      }
   }

   public LockConfigurationResponseConfigurationContainers() {
      this(null, null, null, null, 15, null);
   }
}
